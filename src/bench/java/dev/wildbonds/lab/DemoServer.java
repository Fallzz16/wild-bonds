package dev.wildbonds.lab;

import dev.wildbonds.core.WildBonds;
import dev.wildbonds.persistence.WorldBondIndex;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.item.*;
import net.minecraft.world.GameMode;
import java.nio.file.*;
import java.io.IOException;

/** Relógio e critérios da demonstração. O vínculo é criado pelo cliente via interação normal. */
final class DemoServer {
    static final boolean REOPEN=System.getProperty("wb.lab.demo").equals("resume");
    static volatile int cowId=-1, age;
    static volatile boolean valid;
    private static CowEntity cow;
    private static final Path SAVED=Path.of("demo-identity.txt");
    static void register() {
        ServerTickEvents.END_SERVER_TICK.register(s->{
            if(s.getCurrentPlayerCount()!=1 || valid) return;
            var w=s.getOverworld();
            var player=s.getPlayerManager().getPlayerList().getFirst();
            int y=w.getBottomY()+4;
            int t=++age;
            if(t==1) {
                player.changeGameMode(GameMode.SURVIVAL);
                player.teleport(w,0.5,y,-2.2,0,14);
            }
            if(t==40) {
                if(!REOPEN) {
                    cow=EntityType.COW.create(w);
                    cow.refreshPositionAndAngles(.5,y,.5,180,0);
                    cow.setHeadYaw(180);
                    cow.setBodyYaw(180);
                    cow.setAiDisabled(true);
                    if(!w.spawnEntity(cow)) throw new IllegalStateException("Falha no spawn de teste");
                    player.getInventory().selectedSlot=0;
                    player.getInventory().setStack(0,new ItemStack(Items.WHEAT,2));
                } else {
                    cow=w.getEntitiesByClass(CowEntity.class,player.getBoundingBox().expand(6),
                        c->WildBonds.storage().read(c).isPresent()).getFirst();
                }
                cowId=cow.getId();
                System.out.println("WB-DEMO cow="+cowId+" reload="+REOPEN);
            }
            if(cow!=null && t%40==0) {
                System.out.println("WB-DEMO ticks="+t+" wheat="+player.getMainHandStack().getCount()+
                        " sneaking="+player.isSneaking()+" bound="+WildBonds.storage().read(cow).isPresent());
            }
            if(t>520) throw new IllegalStateException("Tempo excedido na demonstração");
            if(cow==null || t<80 || WildBonds.storage().read(cow).isEmpty()) return;
            var record=WildBonds.storage().read(cow).orElseThrow();
            var index=WorldBondIndex.of(w);
            if(!player.getMainHandStack().isEmpty() || !record.ownerId().equals(player.getUuid())
               || index.count(player.getUuid())!=1 || !index.matches(cow,record))
                throw new IllegalStateException("Dono, consumo ou índice divergente");
            try {
                String identity=cow.getUuid()+" "+record.creatureId()+" "+record.ownerId()+" "+record.revision();
                if(REOPEN) {
                    if(!Files.readString(SAVED).equals(identity)) throw new IllegalStateException("Identidade divergente");
                } else Files.writeString(SAVED,identity,StandardOpenOption.CREATE_NEW);
                s.saveAll(false,true,true);
                System.out.println("WB-DEMO PASS "+(REOPEN?"REOPEN":"CREATE")+" entity="+cow.getUuid()+" bond="+record.creatureId()
                    +" revision="+record.revision()+" owned=1 wheat=0");
                valid=true;
            } catch(IOException e) {throw new IllegalStateException(e);}
        });
    }
}
