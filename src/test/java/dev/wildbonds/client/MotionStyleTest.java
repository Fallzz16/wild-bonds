package dev.wildbonds.client;

import dev.wildbonds.client.MotionStyle.Anatomy;
import dev.wildbonds.client.MotionStyle.Accent;
import org.junit.jupiter.api.Test;

import java.util.Locale;
import java.util.HashSet;
import static org.junit.jupiter.api.Assertions.*;

class MotionStyleTest {
    @Test void registryNamesResolve() {
        for(var base:Anatomy.values())
            assertSame(base,Anatomy.of(base.name().toLowerCase(Locale.ROOT)));
    }

    @Test void allParentPairsStayInRange() {
        for(var body:Anatomy.values())for(var other:Anatomy.values()) {
            var adult=new MotionStyle(body,other,"cross",false,false);
            var young=new MotionStyle(body,other,"cross",false,true);
            assertTrue(young.tempo>adult.tempo && young.span<adult.span && young.lift>adult.lift);
            assertSame(other.gesture,adult.gesture);
            assertTrue(.61+adult.contact<.75);
            assertTrue(.409+young.contact>.34);
        }
    }

    @Test void gesturesBlendToRestAndMirror() {
        var left=new Accent();
        var right=new Accent();
        for(var base:Anatomy.values())for(boolean juvenile:new boolean[]{false,true}) {
            var style=new MotionStyle(base,base,"form",false,juvenile);
            double max=0;
            for(int i=0;i<=200;i++) {
                float u=i/200f;
                float last=left.pitch;
                left.sample(style,u,-1,1);
                right.sample(style,u,1,1);
                assertEquals(left.pitch,right.pitch,1e-6);
                assertEquals(left.roll,-right.roll,1e-6);
                assertEquals(left.yaw,-right.yaw,1e-6);
                assertTrue(Math.abs(last-left.pitch)<.04f);
                double magnitude=Math.abs(left.pitch)+Math.abs(left.roll)+Math.abs(left.yaw);
                assertTrue(magnitude<.76 && Math.abs(left.stretch)<1);
                max=Math.max(max,magnitude);
                if(i==0 || i==200)assertEquals(0,magnitude,1e-6);
            }
            assertTrue(max>.04);
            left.sample(style,.27f,1,0);
            assertEquals(0,left.pitch+left.yaw+left.roll+left.stretch,1e-6);
        }
    }

    @Test void gallopHasFourBeatsAndTrotHasTwo() {
        for(boolean lead:new boolean[]{false,true})for(var base:new Anatomy[]{Anatomy.HORSE,Anatomy.CAMEL}) {
            var style=new MotionStyle(base,Anatomy.GOAT,"horse",false,false);
            var beats=new HashSet<Long>();
            for(boolean front:new boolean[]{false,true})for(boolean left:new boolean[]{false,true}) {
                double phase=style.offset(front,left,0,lead);
                for(int i=1;i<=200;i++) {
                    double next=style.offset(front,left,i/200.0,lead);
                    assertTrue(Math.abs(next-phase)<.01);
                    phase=next;
                }
                beats.add(Math.floorMod(Math.round(phase*100),100L));
            }
            assertEquals(base==Anatomy.HORSE?4:2,beats.size());
        }
    }

    @Test void naturalAndYoungHaveIndependentMovement() {
        var normal=new Accent();
        var alternate=new Accent();
        var young=new Accent();
        for(var body:Anatomy.values()) {
            var a=new MotionStyle(body,body,"form",false,false);
            var b=new MotionStyle(body,body,"form",true,false);
            var c=new MotionStyle(body,body,"form",false,true);
            normal.sample(a,.19f,1,1);
            alternate.sample(b,.19f,1,1);
            young.sample(c,.19f,1,1);
            assertTrue(b.tempo>a.tempo);
            assertEquals(normal.pitch*.66,alternate.pitch,1e-6);
            assertNotEquals(normal.roll,young.roll,1e-3);
        }
    }
}
