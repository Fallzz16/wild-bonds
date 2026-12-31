package dev.wildbonds.client;

import java.util.*;
import java.nio.file.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FrogMotionTest {
    @Test void matchesPhotoAudit() throws Exception {
        var row=Files.readAllLines(Path.of("scripts/familyaudit/grupos.txt")).stream()
            .filter(s->s.startsWith("frog ")).findFirst().orElseThrow().split(" ");
        assertEquals(Set.copyOf(Arrays.asList(row).subList(1,row.length)),FrogLeap.FORMS);
        assertEquals(18,FrogLeap.FORMS.size());
        for(String other:List.of("pantano","oasis_verde","girassol","lima","vitoria"))
            assertFalse(FrogLeap.matches(other));
    }

    private static List<Float> values(FrogClips.Pose v){
        return List.of(v.lower,v.advance,v.lean,v.twist,v.nod,v.look,v.cant,v.open,v.puff,v.blink,v.paw,v.spread,v.squeeze,v.trail);
    }
    @Test void fiveShuffledQueuesOfTenDifferentCurves(){
        var signatures=new HashSet<List<Float>>();
        var bank=new FrogClips(1337,false);
        var neutral=values(new FrogClips.Pose());
        assertEquals(50,FrogClips.LENGTH.length);
        for(int g=0;g<5;g++){
            Set<Integer> seen=new HashSet<>();
            for(int k=0;k<10;k++){
                int id=bank.next(g);
                assertEquals(g,id/10);assertTrue(seen.add(id));
                var shape=new ArrayList<Float>();
                for(int i=0;i<=60;i++){
                    var pose=new FrogClips.Pose();
                    FrogClips.curve(pose,id,i/60f,1);
                    var point=values(pose);
                    assertTrue(point.stream().allMatch(Float::isFinite));
                    if(i==0||i==60)assertTrue(point.stream().allMatch(x->Math.abs(x)<.00001));
                    shape.addAll(point);
                }
                assertTrue(signatures.add(shape));
                bank.play(id,1);bank.sample(0);
                for(int t=0;t<100;t++)bank.tick();
                bank.sample(1);assertEquals(neutral,values(bank.pose));
            }
        }
    }
    @Test void interruptionKeepsPose(){
        var bank=new FrogClips(9,true);
        bank.play(24,1);
        for(int i=0;i<19;i++)bank.tick();
        bank.sample(1);var prior=values(bank.pose);
        bank.tick();bank.play(41,-1);bank.sample(0);
        var current=values(bank.pose);
        for(int i=0;i<prior.size();i++)assertEquals(prior.get(i),current.get(i),.00001);
    }
    @Test void interruptionCarriesMomentumAcrossASecondCut(){
        var bank=new FrogClips(51,false);
        bank.play(35,1);
        for(int i=0;i<12;i++)bank.tick();
        for(int slot:new int[]{24,42,-1}){
            bank.sample(-.03125f);
            float first=bank.pose.look;
            bank.sample(0);
            float now=bank.pose.look;
            float incoming=(now-first)*32;
            if(slot==24)assertTrue(Math.abs(incoming)>.01f);
            bank.play(slot,-1);
            bank.sample(.001f);
            assertEquals(incoming,(bank.pose.look-now)*1000,.002f);
            bank.tick();
        }
    }

    @Test void anticipationExtensionAndSoftLanding(){
        for(String id:FrogLeap.FORMS)for(boolean baby:new boolean[]{true,false}){
            for(float speed:new float[]{.062f,.14f,.32f}){
                var jump=new FrogLeap(id,baby);
                int load=-1,stretch=-1,apex=-1,land=-1,settle=-1;
                float high=0,deep=0;
                for(int i=0;i<32;i++){
                    jump.tick(i<4?speed:0,0,true,false,false);
                    for(int frame=0;frame<20;frame++){
                        int time=i*20+frame;
                        jump.sample(frame/20f,0,0,0);
                        if(jump.squash>.95f && jump.drive<-1 && jump.hindLock>.99f)load=time;
                        if(jump.reach>.075f && jump.squash<-.49f)stretch=time;
                        if(jump.lift>high){high=jump.lift;apex=time;}
                        if(jump.foreLock>.99f && jump.squash>1 && jump.drive>0)land=time;
                        if(land>=0 && jump.squash<-.15f)settle=time;
                        deep=Math.max(deep,jump.squash);
                    }
                }
                assertTrue(load>0 && load<stretch && stretch<apex && apex<land && land<settle,id);
                assertTrue(high>.65f && deep>=1);
                assertEquals(0,jump.squash);assertEquals(0,jump.follow);assertEquals(0,jump.reach);
            }
        }
    }

    @Test void cadenceDoesNotDependOnFrameRate(){
        var slow=new FrogLeap("charco",false);
        var fast=new FrogLeap("charco",false);
        for(int i=0;i<120;i++){
            for(var leap:List.of(slow,fast))leap.tick(.14f,0,true,false,false);
            for(int f=0;f<12;f++)fast.sample(f/12f,0,0,0);
            for(int j=0;j<4;j++)assertEquals(slow.planted(j),fast.planted(j));
            slow.sample(.62f,0,0,0);fast.sample(.62f,0,0,0);
            assertEquals(slow.drive,fast.drive);assertEquals(slow.lift,fast.lift);
        }
    }

    @Test void quietMotionLandingAndRelease(){
        for(String id:FrogLeap.FORMS)for(boolean baby:new boolean[]{true,false}){
            var jump=new FrogLeap(id,baby);
            for(int i=0;i<40;i++)jump.tick(.009f,0,true,false,false);
            jump.sample(.8f,0,0,0);assertEquals(0,jump.lift);
            int peak=0;boolean lead=false;
            float highest=0;
            for(int i=0;i<26;i++){
                jump.tick(i<4?.16f:0,0,true,false,false);
                for(int j=0;j<=10;j++){
                    jump.sample(j*.1f,0,0,0);
                    float lift=jump.lift;
                    jump.sample(j*.1f,0,0,0);assertEquals(lift,jump.lift);
                    if(lift>highest){highest=lift;peak=i;}
                    if(lift>.57f){assertEquals(0,jump.foreLock,.001);assertEquals(0,jump.hindLock,.001);}
                    if(highest>.5f && jump.foreLock>jump.hindLock+.1)lead=true;
                }
            }
            assertTrue(peak>=4&&peak<=10,id);assertTrue(lead,id);
            assertEquals(0,jump.lift);assertEquals(1,jump.hindLock);assertEquals(1,jump.foreLock);
            for(int i=0;i<21;i++)jump.tick(.15f,0,false,true,false);
            jump.sample(1,1,.7f,0);assertEquals(0,jump.lift,.001);
            assertEquals(0,jump.hindLock,.001);assertEquals(0,jump.foreLock,.001);
        }
    }
}
