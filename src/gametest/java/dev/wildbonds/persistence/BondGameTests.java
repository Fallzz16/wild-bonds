package dev.wildbonds.persistence;

import dev.wildbonds.core.WildBonds;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import java.util.*;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;
import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.block.Blocks;
import dev.wildbonds.mount.*;
import net.minecraft.util.math.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.test.*;
import net.minecraft.world.GameMode;
import static dev.wildbonds.persistence.Bonds.*;

public class BondGameTests implements FabricGameTest {
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void craftingLedger131(TestContext ctx){
        var player=ctx.createMockPlayer(GameMode.SURVIVAL);
        var table=new net.minecraft.screen.CraftingScreenHandler(1,player.getInventory());
        var grid=new net.minecraft.inventory.CraftingInventory(table,3,3);
        var result=new net.minecraft.inventory.CraftingResultInventory();
        var slot=new net.minecraft.screen.slot.CraftingResultSlot(player,grid,result,0,0,0);
        Item[] items={Items.OBSIDIAN,Items.REDSTONE,Items.OBSIDIAN,Items.DIAMOND,Items.PAPER,Items.DIAMOND,
            Items.OBSIDIAN,Items.EMERALD,Items.OBSIDIAN};
        int[] cost={4,1,4,15,1,15,4,25,4};
        for(int i=0;i<9;i++)grid.setStack(i,new ItemStack(items[i],cost[i]));
        var w=ctx.getWorld();
        for(int i=0;i<9;i++){
            grid.setStack(i,new ItemStack(items[i],cost[i]-1));
            ctx.assertTrue(!LedgerRecipe.valid(grid.createRecipeInput()),"Aceitou falta na casa "+i);
            grid.setStack(i,new ItemStack(items[i],cost[i]));
        }
        for(int extra=1;extra>=0;extra--){
            for(int i=0;i<9;i++)grid.setStack(i,new ItemStack(items[i],cost[i]+extra));
            var in=grid.createRecipeInput();
            var recipe=w.getRecipeManager().getFirstMatch(net.minecraft.recipe.RecipeType.CRAFTING,in,w).orElseThrow();
            var output=recipe.value().craft(in,w.getRegistryManager());
            ctx.assertTrue(output.isOf(Atlas.LEDGER),"Receita da prancheta");
            slot.onTakeItem(player,extra==0?output:ItemStack.EMPTY);
            for(int i=0;i<9;i++)ctx.assertTrue(grid.getStack(i).getCount()==extra,"Consumo incorreto na casa "+i);
        }
        ctx.complete();
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void fieldCatalog130(TestContext ctx){
        var forms=new HashSet<String>();
        var types=new HashSet<EntityType<? extends MobEntity>>();
        for(var egg:HybridEgg.all()){
            var stack=FieldCatalog.brood(egg);
            var id=FieldCatalog.form(stack);
            ctx.assertTrue(forms.add(id)&&Lineages.byId(id)==egg.cross(),"Ovo sem linhagem única • "+id);
            var form=Mutation.byId(id);
            types.add(form==null?EntityType.SPIDER:form.base);
        }
        ctx.assertTrue(forms.size()==Lineages.ALL.size()+Lineages.EXCLUSIVE.size()+1+MarineEpic.ALL.size(),"Catálogo incompleto");
        var p=ctx.createMockPlayer(GameMode.CREATIVE);
        var armor=Registries.ITEM.get(Identifier.of("wildbonds","flex_armor_iron"));
        for(var type:types){
            var mob=type.create(ctx.getWorld());
            var before=mob.getArmor();
            p.setStackInHand(Hand.MAIN_HAND,armor.getDefaultStack());
            MountArmor.interact(p,mob);
            ctx.assertTrue(MountArmor.actual(mob)==armor&&mob.getArmor()==Math.min(30,before+8),"Placas • "+type);
            MountArmor.refresh(mob);
            ctx.assertTrue(mob.getArmor()==Math.min(30,before+8),"Bônus duplicado • "+type);
            p.setSneaking(true);
            p.setStackInHand(Hand.MAIN_HAND,Items.IRON_NUGGET.getDefaultStack());
            MountArmor.interact(p,mob);
            ctx.assertTrue(MountArmor.equipped(mob)==null&&mob.getArmor()==before,"Retirada • "+type);
            p.setSneaking(false);
        }
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void rareCoats126(TestContext ctx){
        var w=ctx.getWorld();
        var m=EntityType.WOLF.create(w);
        var dna=new byte[33];
        Arrays.fill(dna,(byte)120);
        dna[Genome.WHITE]=dna[16+Genome.WHITE]=2;
        dna[32]=64;
        Genome.preview(m,dna.clone());
        ctx.assertTrue(Genome.of(m).pigment()==Genome.Pigment.ALBINO,"Albino da prévia 125");
        dna[32]=96;
        Genome.preview(m,dna.clone());
        ctx.assertTrue(Genome.of(m).pigment()==Genome.Pigment.FROST&&Genome.of(m).rarity()==4,"Albino glacial");
        dna[Genome.WHITE]=7;
        Genome.preview(m,dna.clone());
        ctx.assertTrue(Genome.of(m).pigment()==Genome.Pigment.PEARL&&Genome.of(m).hue()==0,"Albino pérola");
        for(var id:List.of("bond","birth","twins","pet","snack","snow","birthday","gift"))
            ctx.assertTrue(w.getServer().getAdvancementLoader().get(Identifier.of("wildbonds","family/"+id))!=null,"Avanço "+id);
        ctx.assertTrue(CompanionLife.distance(Vec3d.ZERO,new Vec3d(3,0,4),10)==500,"Distância");
        ctx.assertTrue(CompanionLife.distance(Vec3d.ZERO,new Vec3d(90,0,0),10)==0,"Salto de posição");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void resources128(TestContext ctx){
        floor(ctx);
        var w=ctx.getWorld();
        var p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(UUID.randomUUID(),"WBCare"));
        p.changeGameMode(GameMode.SURVIVAL);
        var pos=ctx.getAbsolutePos(new BlockPos(3,2,3));
        p.setPosition(Vec3d.ofBottomCenter(pos));
        var tools=new Item[]{Items.SHEARS,Items.BUCKET,Items.GLASS_BOTTLE};
        var ids=new String[]{"veludo","boiadeiro",Lineages.cross("bee","horse").id()};
        for(int i=0;i<3;i++){
            var form=Mutation.byId(ids[i]);
            var m=form.base.create(w);
            form.mark(m);
            m.setPosition(Vec3d.ofBottomCenter(pos.south(2)));
            ctx.assertTrue(w.spawnEntity(m)&&Family.bond(w,m,p.getUuid(),UUID.randomUUID()),"Vínculo "+ids[i]);
            hand(p,tools[i]);
            ctx.assertTrue(use(p,m)==ActionResult.SUCCESS,"Coleta "+ids[i]);
            ctx.assertTrue(i==0?p.getMainHandStack().getDamage()==1:p.getMainHandStack().isOf(i==1?Items.MILK_BUCKET:Items.HONEY_BOTTLE),"Produto "+ids[i]);
            hand(p,tools[i]);
            ctx.assertTrue(use(p,m)==ActionResult.FAIL,"Intervalo "+ids[i]);
            m.discard();
        }
        var m=EntityType.COW.create(w);
        m.setPosition(Vec3d.ofBottomCenter(pos));
        var d=CompanionLife.memory(m);
        w.setBlockState(pos.east(),AnimalCare.food.getDefaultState().with(AnimalCare.PORTIONS,2));
        w.setBlockState(pos.west(),AnimalCare.water.getDefaultState().with(AnimalCare.PORTIONS,3));
        w.setBlockState(pos.south(),AnimalCare.bed.getDefaultState());
        for(int i=0;i<2;i++)AnimalCare.amenities(w,m,d,w.getTime(),true);
        ctx.assertTrue(d.getInt("comfort")>=80&&w.getBlockState(pos.east()).get(AnimalCare.PORTIONS)==1
            &&w.getBlockState(pos.west()).get(AnimalCare.PORTIONS)==2,"Conforto e consumo");
        ctx.assertTrue(AnimalCare.bonus(AnimalCare.straw.getDefaultState())==4&&AnimalCare.bonus(AnimalCare.moss.getDefaultState())==6,"Ninhos");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void orders126(TestContext ctx){
        floor(ctx);
        var w=ctx.getWorld();
        var owner=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(UUID.randomUUID(),"WBLife"));
        var base=Vec3d.ofBottomCenter(ctx.getAbsolutePos(new BlockPos(1,2,3)));
        owner.setPosition(base);owner.setYaw(0);owner.setPitch(18);
        var pet=EntityType.COW.create(w);
        pet.setPosition(base.add(0,0,2));
        ctx.assertTrue(w.spawnEntity(pet)&&Family.bond(w,pet,owner.getUuid(),UUID.randomUUID()),"Novo vínculo");
        owner.setStackInHand(Hand.MAIN_HAND,new ItemStack(Items.WHEAT,2));
        owner.changeGameMode(GameMode.SURVIVAL);
        pet.setHealth(5);
        ctx.assertTrue(CompanionLife.interact(owner,true)==1&&owner.getMainHandStack().getCount()==1&&pet.getHealth()==6,"Alimentar");
        ctx.assertTrue(CompanionLife.interact(owner,true)==0&&owner.getMainHandStack().getCount()==1,"Intervalo");
        ctx.assertTrue(CompanionLife.interact(owner,false)==1,"Carinho");
        var life=CompanionLife.memory(pet);
        ctx.assertTrue(life.getInt("trust")>=6,"Laço");
        CompanionOrders.route(owner,"ponto");
        CompanionOrders.route(owner,"ponto");
        ctx.assertTrue(life.getLongArray("route").length==1,"Ponto duplicado");
        owner.setPosition(base.add(4,0,0));pet.setPosition(base.add(4,0,2));pet.setOnGround(true);
        ctx.assertTrue(CompanionOrders.aimed(owner)==pet,"Mira no ponto 2");
        CompanionOrders.route(owner,"ponto");
        CompanionOrders.route(owner,"patrulhar");
        ctx.assertTrue(life.getLongArray("route").length==2,"Ponto 2");
        ctx.assertTrue(!CompanionOrders.free(pet),"Ordem de patrulha");
        ctx.assertTrue(CompanionOrders.tick(pet)&&!pet.getNavigation().isIdle(),"Caminho da patrulha");
        CompanionOrders.route(owner,"limpar_rota");
        ctx.assertTrue(!life.contains("route")&&CompanionOrders.free(pet),"Fim da rota");
        owner.setPosition(base);pet.setPosition(base.add(0,0,2));
        ctx.assertTrue(CompanionOrders.nearby(owner,true)==1&&CompanionOrders.tick(pet),"Casa");
        ctx.waitAndRun(7,()->{
            ctx.assertTrue(CompanionOrders.nearby(owner,false)==1,"Chamada local");
            ctx.complete();
        });
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void fieldNotes125(TestContext ctx){
        var w=ctx.getWorld();
        var m=EntityType.COW.create(w);
        var id=new UUID(6,7);
        BreedingPace.nameNew(m,id);
        ctx.assertTrue(m.hasCustomName()&&m.getName().getString().equals(BreedingPace.name(id)),"Nome estável");
        m.setCustomName(net.minecraft.text.Text.literal("Avelã"));
        BreedingPace.nameNew(m,new UUID(8,9));
        ctx.assertTrue(m.getName().getString().equals("Avelã"),"Nome do jogador preservado");
        var dna=new byte[33];
        java.util.Arrays.fill(dna,(byte)120);
        dna[Genome.TRIM]=dna[Genome.TRIM+16]=1;
        dna[32]=0;
        Genome.preview(m,dna.clone());
        ctx.assertTrue(Genome.of(m).pigment()==Genome.Pigment.NORMAL&&Genome.of(m).frame()==1,"Pelagem anterior");
        dna[32]=64;
        dna[Genome.SIZE]=dna[Genome.SIZE+16]=(byte)255;
        Genome.preview(m,dna.clone());
        ctx.assertTrue(Genome.of(m).pigment()==Genome.Pigment.SLATE&&Genome.of(m).rarity()==2,"Ardósia");
        dna[Genome.TRIM]=120;
        dna[Genome.POINTS]=dna[Genome.POINTS+16]=0;
        Genome.preview(m,dna);
        Genome.applyFrame(m);
        Genome.applyFrame(m);
        ctx.assertTrue(Genome.of(m).pigment()==Genome.Pigment.SAGE&&Math.abs(m.getScale()-1.025)<.0001,"Sálvia e porte sem acúmulo");
        ctx.assertTrue(Genome.archive(m).getIntArray("genes").length==8,"Oito traços");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void recipes125(TestContext ctx){
        var w=ctx.getWorld();
        Item[][] groups={{Items.BAMBOO,Items.BAMBOO,Items.BAMBOO,Items.BAMBOO,Items.LEATHER,Items.STRING,Items.STRING,Items.AIR,Items.AIR},
            {Items.PAPER,Items.STRING,Items.POPPY},{Items.FEATHER,Items.INK_SAC,Items.COPPER_INGOT}};
        Item[] products={Nursery.BASKET,Atlas.ITEMS[18],Atlas.ITEMS[18]};
        for(int i=0;i<groups.length;i++){
            var grid=net.minecraft.recipe.input.CraftingRecipeInput.create(3,groups[i].length/3,
                java.util.Arrays.stream(groups[i]).map(Item::getDefaultStack).toList());
            var recipe=w.getRecipeManager().getFirstMatch(net.minecraft.recipe.RecipeType.CRAFTING,grid,w).orElseThrow();
            ctx.assertTrue(recipe.value().craft(grid,w.getRegistryManager()).isOf(products[i]),"Receita alternativa "+i);
        }
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void fieldLibrary(TestContext ctx) {
        var world=ctx.getWorld();
        var manager=world.getRecipeManager();
        Item[][] extra={
            {Items.FEATHER,Items.CLAY_BALL},{Items.DANDELION,Items.WHEAT_SEEDS},{Items.BONE,Items.LEATHER},
            {Items.COPPER_INGOT,Items.LAPIS_LAZULI},{Items.WHEAT,Items.EGG},{Items.FLINT,Items.LEATHER},
            {Items.INK_SAC,Items.PAPER},{Items.KELP,Items.COD},{Items.BRICK,Items.STICK}
        };
        for(int i=0;i<=Atlas.VOLUMES;i++){
            var stacks=List.of(extra[i][1].getDefaultStack(),ItemStack.EMPTY,Items.BOOK.getDefaultStack(),extra[i][0].getDefaultStack());
            var grid=net.minecraft.recipe.input.CraftingRecipeInput.create(2,2,stacks);
            var found=manager.getFirstMatch(net.minecraft.recipe.RecipeType.CRAFTING,grid,world).orElseThrow();
            ctx.assertTrue(found.value().craft(grid,world.getRegistryManager()).isOf(Atlas.ITEMS[i]),"Grade 2x2 "+Atlas.IDS[i]);
            var reduced=net.minecraft.recipe.input.CraftingRecipeInput.create(2,1,List.of(stacks.get(2),stacks.get(3)));
            ctx.assertTrue(!found.value().matches(reduced,world),"Falta material "+Atlas.IDS[i]);
        }
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void epicFootprints(TestContext ctx){
        var w=ctx.getWorld();
        var pos=ctx.getAbsolutePos(new BlockPos(2,2,2));
        var mount=EntityType.POLAR_BEAR.create(w);
        Mutation.URSABRASA.mark(mount);
        mount.setPosition(Vec3d.ofBottomCenter(pos));mount.setOnGround(true);
        mount.setAttached(GroundMounts.SADDLE,Items.SADDLE.getDefaultStack());
        GroundMounts.loaded(mount);
        var rider=ctx.createMockCreativeServerPlayerInWorld();
        ctx.assertTrue(rider.startRiding(mount,true),"Montar no Ursabrasa");
        ctx.assertTrue(mount.getPassengerRidingPos(rider).y-mount.getY()>1.8*mount.getScale(),"Piloto acima da juba");
        rider.stopRiding();
        w.setBlockState(pos.down(),net.minecraft.block.Blocks.GRAVEL.getDefaultState());
        w.setBlockState(pos.down().east(),net.minecraft.block.Blocks.BARREL.getDefaultState());
        w.setBlockState(pos.down(2),net.minecraft.block.Blocks.STONE.getDefaultState());
        int n=GlacierIce.cover(rider,mount,2,GlacierIce.CHAR);
        ctx.assertTrue(n>0&&w.getBlockState(pos.down()).isOf(GlacierIce.CHAR),"Carvão de impacto");
        ctx.assertTrue(w.getBlockState(pos.down().east()).isOf(net.minecraft.block.Blocks.BARREL),"Contêiner intacto");
        GlacierIce.CHAR.scheduledTick(w.getBlockState(pos.down()),w,pos.down(),w.random);
        ctx.assertTrue(w.getBlockState(pos.down()).isOf(net.minecraft.block.Blocks.GRAVEL),"Cascalho restaurado");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void glacierMount(TestContext ctx){
        var world=ctx.getWorld();
        var rider=ctx.createMockCreativeServerPlayerInWorld();
        var mount=EntityType.POLAR_BEAR.create(world);
        var origin=ctx.getAbsolutePos(new BlockPos(3,2,3));
        mount.setPosition(Vec3d.ofBottomCenter(origin));
        Mutation.GLACIARCA.mark(mount);
        mount.setAttached(GroundMounts.SADDLE,Items.SADDLE.getDefaultStack());
        GroundMounts.loaded(mount);
        ctx.assertTrue(FrostFrame.is(mount)&&Math.abs(mount.getScale()-1.15)<.001,"Escala épica");
        ctx.assertTrue(rider.startRiding(mount,true),"Montar no Glaciarca");
        for(double factor:new double[]{1,1.25,1.5,2,2.5}){
            Nursery.size(mount,1.15*factor);
            for(int i=0;i<8;i++){
                mount.setBodyYaw(i*45);
                var soles=mount.getPassengerRidingPos(rider).subtract(rider.getVehicleAttachmentPos(mount)).subtract(mount.getPos());
                var seat=new Vec3d(0,24,3).multiply(1.2*1.15*factor/16).rotateY(-i*(float)Math.PI/4);
                ctx.assertTrue(soles.squaredDistanceTo(seat)<.00001,"Pés na plataforma "+factor+" "+i);
            }
            var last=FrostFrame.STILL;
            for(int step=0;step<=FrostFrame.END*8;step++){
                var current=FrostFrame.at(step/8f);
                ctx.assertTrue(Math.abs(current.angle()-last.angle())<.04f,"Descontinuidade do dorso");
                ctx.assertTrue(current.lift()>=0&&current.lift()<=1,"Apoio da pata");
                last=current;
            }
        }
        ctx.assertTrue(FrostFrame.at(FrostFrame.IMPACT).lift()==0 && FrostFrame.at(FrostFrame.ROAR).jaw()>.5f,"Urro e impacto");
        rider.stopRiding();
        var n=new NbtCompound();n.putBoolean("natural",true);
        var bear=Atlas.portrait(world,"glaciarca",n,false,UUID.randomUUID());
        ctx.assertTrue(!FrostFrame.is(bear) && bear.getScale()==1 && Mutation.adultScale(bear)==1,"Urso-montês inalterado");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void winterShotTargetsHostiles(TestContext ctx){
        // Simulate the shooter without connecting an unmodded client to the handshake.
        var player=new net.minecraft.server.network.ServerPlayerEntity(ctx.getWorld().getServer(),ctx.getWorld(),
            new com.mojang.authlib.GameProfile(UUID.randomUUID(),"Arremesso"),
            net.minecraft.network.packet.c2s.common.SyncedClientOptions.createDefault());
        var snow=ctx.spawnEntity(EntityType.IRON_GOLEM,3,2,1);
        Mutation.NEVASTRO.mark(snow);
        var first=ctx.spawnEntity(EntityType.HUSK,3,2,6);
        var near=ctx.spawnEntity(EntityType.HUSK,5,2,6);
        var cow=ctx.spawnEntity(EntityType.COW,1,2,6);
        for(var mob:List.<MobEntity>of(first,near,cow,snow)){
            mob.setAiDisabled(true);mob.setNoGravity(true);
        }
        ctx.runAtTick(2,()->{
            player.setPosition(snow.getPos());
            ctx.assertTrue(player.isAlive()&&Powers.enemy(player,snow,first),"Atirador ou alvo indisponível");
            WinterShot.fireAt(player,snow,first.getBoundingBox().getCenter());
        });
        ctx.runAtTick(12,()->{
            ctx.assertTrue(!first.isAlive(),"Impacto direto "+first.getHealth()+" / "+near.getHealth());
            ctx.assertTrue(near.getHealth()<near.getMaxHealth()&&near.getFrozenTicks()>0,"Gelo em área");
            ctx.assertTrue(cow.getHealth()==cow.getMaxHealth()&&cow.getFrozenTicks()==0,"Animal atingido");
            ctx.complete();
        });
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void threeExclusivePairs(TestContext ctx){
        var w=ctx.getWorld();
        ctx.assertTrue(Lineages.EXCLUSIVE.size()==3,"Somente três receitas");
        for(var pair:Lineages.EXCLUSIVE){
            var adult=(MobEntity)Registries.ENTITY_TYPE.get(Identifier.ofVanilla(pair.a())).create(w);
            var guest=(MobEntity)Registries.ENTITY_TYPE.get(Identifier.ofVanilla(pair.b())).create(w);
            ctx.assertTrue(Family.normal(guest)&&Breeding.pairing(adult,guest)==pair&&Breeding.pairing(guest,adult)==pair,pair.id());
            for(var key:Lineages.DIETS.keySet())if(!key.equals(pair.a()))
                ctx.assertTrue(Lineages.cross(pair.b(),key)==null,"Par indesejado "+key);
            for(var other:Lineages.EXCLUSIVE)ctx.assertTrue(Lineages.cross(pair.b(),other.b())==null,"Convidados");
            var form=Mutation.byId(pair.id());
            var child=form.base.create(w);
            form.mark(child);
            ctx.assertTrue(child.getScale()>1.3 && Lineages.byId(pair.id())==pair,"Escala e linhagem");
            if(form==Mutation.NEVASTRO){
                var player=ctx.createMockCreativeServerPlayerInWorld();
                var origin=ctx.getAbsolutePos(new BlockPos(3,16,3));
                child.setPosition(Vec3d.ofBottomCenter(origin));
                child.setAttached(GroundMounts.SADDLE,Items.SADDLE.getDefaultStack());
                GroundMounts.loaded(child);
                ctx.assertTrue(Math.abs(child.getHeight()-7.344)<.001,"Altura de Nevastro "+child.getHeight());
                ctx.assertTrue(player.startRiding(child,true),"Montar sobre a abóbora");
                for(int i=0;i<8;i++){
                    child.setBodyYaw(i*45);
                    var seat=child.getPassengerRidingPos(player).subtract(child.getPos());
                    ctx.assertTrue(seat.squaredDistanceTo(new Vec3d(0,child.getHeight(),0))<.00001,"Topo "+i+" "+seat);
                }
                ctx.assertTrue(RidingSpace.fits(child,player,GroundSeat.IRON_GOLEM),"Topo sem obstrução");
                var roof=origin.up(8);
                var original=w.getBlockState(roof);
                try{
                    w.setBlockState(roof,Blocks.STONE.getDefaultState());
                    ctx.assertTrue(!RidingSpace.fits(child,player,GroundSeat.IRON_GOLEM),"Teto sobre o passageiro");
                }finally{ w.setBlockState(roof,original); }
                player.stopRiding();
                player.setPosition(Vec3d.ofBottomCenter(origin.down(8)));
                Nursery.size(child,1.54);
                child.age=Math.floorMod(-child.getId(),20);
                roof=origin.up(6);
                original=w.getBlockState(roof);
                try{
                    w.setBlockState(roof,Blocks.STONE.getDefaultState());
                    BondGrowth.retry(child);
                    ctx.assertTrue(Math.abs(child.getScale()-1.54)<.001 && BondGrowth.fits(child),"Crescimento sob teto");
                }finally{ w.setBlockState(roof,original); }
                BondGrowth.retry(child);
                ctx.assertTrue(Math.abs(child.getScale()-Mutation.NEVASTRO_SCALE)<.001,"Atualizar adulto em área livre");
            }
            if(form==Mutation.MORTE){
                ctx.assertTrue(Math.abs(child.getHeight()-7)<.001,"Altura da Morte");
                var player=ctx.createMockCreativeServerPlayerInWorld();
                child.refreshPositionAndAngles(player.getX(),player.getY(),player.getZ(),0,0);
                child.setAttached(GroundMounts.SADDLE,net.minecraft.item.Items.SADDLE.getDefaultStack());
                GroundMounts.loaded(child);
                ctx.assertTrue(player.startRiding(child,true),"Montar na palma");
                for(int i=0;i<8;i++){
                    child.setBodyYaw(i*45);
                    var actual=child.getPassengerRidingPos(player).subtract(child.getPos());
                    var expected=new net.minecraft.util.math.Vec3d(14*.68/16,27*.88/16,13*.76/16).multiply(child.getScale()).rotateY(-i*(float)Math.PI/4);
                    ctx.assertTrue(actual.squaredDistanceTo(expected)<.00001,"Assento da Morte "+i+" "+actual);
                }
                player.stopRiding();
            }
            if(form==Mutation.VIGILIA){
                child.damage(w.getDamageSources().generic(),500);
                ctx.assertTrue(child.isAlive()&&child.getHealth()>0,"Imortalidade");
            }
        }
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void completeHeritage(TestContext ctx) {
        var species=Lineages.DIETS.keySet();
        ctx.assertTrue(species.size()==35 && Lineages.ALL.size()==595,"Tabela triangular");
        var ids=new HashSet<String>();
        for(String a:species) for(String b:species) {
            var line=Lineages.cross(a,b);
            ctx.assertTrue(line!=null && line==Lineages.cross(b,a),"Par ausente "+a+" "+b);
            if(a.equals(b)){
                ctx.assertTrue(line.id().isEmpty()&&!line.laysEgg(),"Espécie comum alterada "+a);
                continue;
            }
            if(a.compareTo(b)>0) continue;
            String id=line.id();
            ctx.assertTrue(ids.add(id) && Lineages.byId(id)==line,"ID duplicado "+id);
            var egg=Registries.ITEM.get(Identifier.of("wildbonds",id+"_spawn_egg"));
            ctx.assertTrue(egg instanceof HybridEgg,"Falta ovo "+id);
            if(!line.expanded())continue;
            var form=Mutation.byId(id);
            var child=form.base.create(ctx.getWorld());
            form.mark(child);
            ctx.assertTrue(Mutation.of(child)==form && !Family.normal(child),"Forma "+id);
            ctx.assertTrue(Talents.get(id)!=null && !Talents.trait(a,5).isEmpty() && !Talents.trait(b,5).isEmpty(),"Talento "+id);
            ctx.assertTrue(line.wet()==(form.base==EntityType.DOLPHIN),"Habitat "+id);
        }
        ctx.assertTrue(HybridEgg.all().size()==604,"Ovos de linhagem e épicos");
        var catalog=new ArrayList<>(Lineages.ALL);
        catalog.addAll(Lineages.EXCLUSIVE);
        catalog.add(Lineages.SOLARCA);
        for(var epic:MarineEpic.values())catalog.add(epic.lineage);
        for(var line:catalog){
            var form=Mutation.byId(line.id());
            var type=form==null?EntityType.SPIDER:form.base;
            var a=type.create(ctx.getWorld());
            var b=type.create(ctx.getWorld());
            if(form==null){IronSpider.mark(a);IronSpider.mark(b);}
            else{form.mark(a);form.mark(b);}
            ctx.assertTrue(Breeding.hybrid(a)&&Breeding.pairing(a,b)==line,"Par de mesma espécie "+line.id());
            ctx.assertTrue(line.laysEgg()&&line.gestation()>0&&line.incubation()>0,"Ciclo do ovo "+line.id());
        }
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void heritageLifeCycle(TestContext ctx) {
        floor(ctx);
        var w=ctx.getWorld();
        var center=ctx.getAbsolutePos(new BlockPos(3,2,3));
        for(boolean wet:new boolean[]{false,true}){
            if(wet)for(int x=1;x<=5;x++)for(int y=2;y<=4;y++)for(int z=1;z<=5;z++)
                ctx.setBlockState(x,y,z,Blocks.WATER);
            for(var line:Lineages.ALL) {
                if(!line.expanded() || line.wet()!=wet)continue;
                var data=new NbtCompound();
                var owner=UUID.randomUUID();
                data.putString("form",line.id());
                data.putUuid("id",UUID.randomUUID());
                data.putUuid("owner",owner);
                data.putInt("grow",20);data.putInt("duration",20);
                ctx.assertTrue(Nursery.birth(w,center,data,null),"Nascimento "+line.id());
                var m=w.getEntitiesByClass(MobEntity.class,new Box(center).expand(3),
                    e->line.id().equals(Powers.form(e))).getFirst();
                var scene=FirstSteps.of(m);
                ctx.assertTrue(MountSkills.valid(m) && Family.young(m) && scene!=null && scene.egg()
                    && scene.wet()==wet && m.getScale()<.7,"Dono ou nascimento "+line.id());
                var n=m.getAttachedOrThrow(Family.DATA);
                Nursery.grow(w,m,n);
                Family.sync(m,n);
                var mature=FirstSteps.of(m);
                ctx.assertTrue(!Family.young(m) && mature!=null && mature.growing() && MountSkills.valid(m)
                    && line.id().equals(Powers.form(m)),"Crescimento "+line.id());
                m.discard();
            }
        }
        ctx.complete();
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void individualHue(TestContext ctx) {
        var a=Genome.founder(new UUID(1,2));
        var b=Genome.founder(new UUID(3,4));
        int near=0,tail=0,normal=0,sum=0;
        var offsets=new HashSet<Integer>();
        for(int i=0;i<10000;i++){
            var id=new UUID(80,i);
            var g=a.cross(b,id);
            ctx.assertTrue(g.hue()==a.cross(b,id).hue()&&Math.abs(g.hue())<=28,"Matiz instável ou extrema");
            var f=Genome.founder(id);
            ctx.assertTrue(Math.abs(f.hue())<=28,"Fundador extremo");
            int shift=f.individualHue();
            switch(f.pigment()){
                case ALBINO,LEUCISTIC,MELANIC -> ctx.assertTrue(f.hue()==0,"Pigmento especial");
                case GOLD,RUSSET -> ctx.assertTrue(Math.abs(shift)<=5,"Desvio de cor rara");
                default -> {
                    normal++;sum+=shift;
                    if(Math.abs(shift)<=3)near++;
                    if(Math.abs(shift)>=8)tail++;
                    if(f.inheritedHue()==0)offsets.add(shift);
                }
            }
        }
        ctx.assertTrue(normal>7000 && near>normal/2 && tail<normal/8 && Math.abs(sum)<normal/4 && offsets.size()>12,"Distribuição de matizes");
        ctx.complete();
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void vanillaPairKeepsDirectBirth(TestContext ctx){
        var owner=breeder(ctx,"WBVanilla");
        var mom=breedingParent(ctx,owner,EntityType.COW,2,true);
        var dad=breedingParent(ctx,owner,EntityType.COW,4,false);
        mom.setAiDisabled(true);dad.setAiDisabled(true);
        use(owner,mom);use(owner,dad);
        ctx.waitAndRun(82,()->{
            var babies=ctx.getWorld().getEntitiesByClass(CowEntity.class,mom.getBoundingBox().expand(5),
                m->Family.young(m)&&m.getAttachedOrThrow(RECORD).ownerId().equals(owner.getUuid()));
            ctx.assertTrue(owner.getMainHandStack().isEmpty()&&babies.size()==1,"Nasceu um bezerro");
            var family=mom.getAttachedOrThrow(Family.DATA);
            ctx.assertTrue(!family.contains("pregnant")&&!family.contains("brood")&&!FirstSteps.of(babies.getFirst()).egg(),
                "Mesmo par vanilla sem ninho");
            ctx.complete();
        });
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void sameHybridFamily(TestContext ctx) { family126(ctx,false); }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void twins126(TestContext ctx) { family126(ctx,true); }

    private void family126(TestContext ctx,boolean twins) {
        floor(ctx);
        var world=ctx.getWorld();
        var owner=net.fabricmc.fabric.api.entity.FakePlayer.get(world,new com.mojang.authlib.GameProfile(UUID.randomUUID(),"WBGenes"));
        owner.changeGameMode(GameMode.SURVIVAL);
        owner.setSneaking(false);
        var center=ctx.getAbsolutePos(new BlockPos(3,2,3));
        owner.setPosition(Vec3d.ofBottomCenter(center));
        var mom=EntityType.WOLF.create(world);
        var dad=EntityType.WOLF.create(world);
        for(var m:List.of(mom,dad)){
            var id=UUID.randomUUID();
            m.setUuid(new UUID(id.getMostSignificantBits(),(id.getLeastSignificantBits()&~1L)|(m==mom?0:1)));
            m.setPosition(Vec3d.ofBottomCenter(center.add(m==mom?-1:1,0,0)));
            m.setAiDisabled(true);
            Mutation.GUARA.mark(m);
            ctx.assertTrue(world.spawnEntity(m)&&Family.bond(world,m,owner.getUuid(),UUID.randomUUID()),"Pais vinculados");
        }
        var plain=EntityType.WOLF.create(world);
        ctx.assertTrue(Breeding.pairing(mom,plain)==null,"Guará e lobo");
        Mutation.LINCE.mark(plain);
        ctx.assertTrue(Breeding.pairing(mom,plain)==null,"Híbridos com a mesma base");
        var first=EntityType.HORSE.create(world);
        var second=EntityType.HORSE.create(world);
        Mutation.ALTANEIRO.mark(first);Mutation.ALTANEIRO.mark(second);
        var natural=new NbtCompound();natural.putBoolean("natural",true);
        Family.sync(first,natural);
        ctx.assertTrue(Breeding.pairing(first,second)==null,"Serrano e Altaneiro");
        Family.sync(second,natural.copy());
        ctx.assertTrue(Breeding.pairing(first,second)!=null,"Serranos");
        Genome.breed(first,second,mom);
        hand(owner,Items.BEEF);
        use(owner,mom);use(owner,dad);
        ctx.assertTrue(owner.getMainHandStack().getCount()==1&&Breeding.ready(mom,owner),"Não gastar a única porção");
        owner.setStackInHand(Hand.MAIN_HAND,new ItemStack(Items.BEEF,2));
        use(owner,dad);
        ctx.assertTrue(owner.getMainHandStack().getCount()==2,"Porções reservadas durante o encontro");
        ctx.waitAndRun(86,()->{
            ctx.assertTrue(owner.getMainHandStack().isEmpty(),"Consumo das duas porções");
            var family=mom.getAttachedOrThrow(Family.DATA);
            var pregnancy=family.getCompound("pregnant");
            ctx.assertTrue("guara".equals(pregnancy.getString("form")) && pregnancy.getInt("lay")>0
                && pregnancy.getInt("hatch")==Lineages.DAY,"Gestação e incubação do guará");
            pregnancy.remove("twins");pregnancy.remove("twin");
            if(twins)Breeding.twins(pregnancy,mom,dad);
            UUID child=pregnancy.getUuid("id");
            java.util.function.Supplier<List<MobEntity>> children=()->world.getEntitiesByClass(MobEntity.class,new Box(center).expand(5),
                m->Family.young(m)&&Mutation.of(m)==Mutation.GUARA&&m.getAttachedOrThrow(RECORD).ownerId().equals(owner.getUuid()));
            ctx.assertTrue(children.get().isEmpty(),"Filhote antes da postura");
            // Avance somente os relógios da família de teste até a última etapa.
            pregnancy.putInt("lay",20);
            Breeding.tick(world,mom,family);
            Family.sync(mom,family);
            ctx.assertTrue(!family.contains("pregnant")&&child.equals(family.getUuid("brood")),"Postura única");
            java.util.function.Supplier<net.minecraft.entity.decoration.ArmorStandEntity> egg=()->world.getEntitiesByClass(
                net.minecraft.entity.decoration.ArmorStandEntity.class,new Box(center).expand(6),
                e->(Family.pose(e)&Family.EGG)!=0&&child.equals(e.getAttachedOrThrow(Family.DATA).getCompound("egg").getUuid("id"))).getFirst();
            var laid=egg.get();
            var basket=new ItemStack(Nursery.BASKET);
            Nursery.pick(owner,laid,basket);
            ctx.assertTrue(laid.isRemoved()&&children.get().isEmpty(),"Ovo na cesta");
            for(int x=-3;x<=3;x++)for(int z=-3;z<=3;z++)if(Math.abs(x)==3||Math.abs(z)==3)
                world.setBlockState(center.add(x,0,z),Blocks.OAK_FENCE.getDefaultState());
            world.setBlockState(center.down(),Blocks.HAY_BLOCK.getDefaultState());
            Nursery.place(owner,basket,center);
            var nest=egg.get();
            var state=nest.getAttachedOrThrow(Family.DATA);
            var chick=state.getCompound("egg");
            ctx.assertTrue(state.getBoolean("nested")&&nest.getBlockPos().equals(center),"Instalação do ovo");
            chick.putInt("hatch",40);
            Nursery.tick(world,nest,state);
            ctx.assertTrue(chick.getInt("hatch")==20&&children.get().isEmpty(),"Incubação com a mãe "+state.getString("status"));
            Nursery.tick(world,nest,state);
            var babies=children.get();
            if(twins){
                ctx.assertTrue(babies.size()==1&&!nest.isRemoved(),"Primeiro gêmeo");
                var other=state.getCompound("egg");
                var sibling=other.getUuid("id");
                ctx.assertTrue(!child.equals(sibling)&&sibling.equals(family.getUuid("brood")),"Segundo vínculo reservado");
                ctx.assertTrue(!other.contains("twin")&&!babies.getFirst().getAttachedOrThrow(Family.DATA).contains("twin"),"Sem recursão");
                for(int i=0;i<4;i++)Nursery.tick(world,nest,state);
                ctx.assertTrue(children.get().size()==1,"Espera de eclosão");
                Nursery.tick(world,nest,state);
                ctx.assertTrue(nest.isRemoved()&&children.get().size()==2&&!family.contains("brood"),"Concluir gêmeos");
                var secondCub=children.get().stream().filter(c->c.getAttachedOrThrow(RECORD).creatureId().equals(sibling)).findFirst().orElseThrow();
                var copy=new NbtCompound();
                CompanionLife.describe(secondCub,copy);
                ctx.assertTrue(copy.getCompound("life").getBoolean("second")&&CompanionLife.parent(world,secondCub)!=null,"Registro de gêmeos e pais");
            }else ctx.assertTrue(babies.size()==1&&nest.isRemoved()&&!family.contains("brood"),"Eclosão única do guará");
            var cub=babies.getFirst();
            ctx.assertTrue(FirstSteps.of(cub).egg()&&child.equals(cub.getAttachedOrThrow(RECORD).creatureId()),"Eclosão com identidade preservada");
            var data=cub.getAttachedOrThrow(Family.DATA);
            var expected=Genome.of(mom).cross(Genome.of(dad),data.getUuid("id"));
            ctx.assertTrue(Genome.inherited(cub)!=null&&Genome.of(cub).hue()==expected.hue(),"Matiz herdada");
            for(int i=0;i<16;i++)ctx.assertTrue(Genome.of(cub).value(i)==expected.value(i),"Herança "+i);
            ctx.assertTrue(!Breeding.ready(cub,owner)&&!Breeding.ready(mom,owner)&&!Breeding.ready(dad,owner),"Idade e descanso");
            var next=new NbtCompound();next.putUuid("id",UUID.randomUUID());
            Genome.conceive(next,cub,dad);
            ctx.assertTrue(next.getCompound("pedigree").getInt("generation")==4,"Parentesco preservado");
            ctx.complete();
        });
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void foxAndWolfOffers(TestContext ctx) {
        floor(ctx);
        var world=ctx.getWorld();
        // O mock criativo do GameTest não negocia o protocolo do cliente e sempre retorna isCreative().
        var profile=new com.mojang.authlib.GameProfile(UUID.randomUUID(),"WBTeste");
        var owner=net.fabricmc.fabric.api.entity.FakePlayer.get(world,profile);
        owner.changeGameMode(GameMode.SURVIVAL);
        ctx.assertTrue(!owner.isCreative(),"Teste de consumo exige sobrevivência");
        var center=ctx.getAbsolutePos(new BlockPos(3,2,3));
        var fox=EntityType.FOX.create(world);
        var wolf=EntityType.WOLF.create(world);
        owner.setPosition(Vec3d.ofBottomCenter(center));
        int side=1;
        for(var m:List.of(fox,wolf)){
            var uuid=UUID.randomUUID();
            m.setUuid(new UUID(uuid.getMostSignificantBits(),(uuid.getLeastSignificantBits()&~1L)|(m==wolf?1:0)));
            m.setPosition(Vec3d.ofBottomCenter(center.add(side,0,0)));
            side=-1;
            ctx.assertTrue(world.spawnEntity(m) && Family.bond(world,m,owner.getUuid(),UUID.randomUUID()),"Vínculo inicial");
        }
        owner.setSneaking(false);
        for(var m:List.of(fox,wolf)){
            ctx.assertTrue(Breeding.ready(m,owner),"Indisponível "+species(m)+" idade "+m.getBreedingAge()+" consistente "+consistent(world,m,m.getAttached(RECORD)));
            ctx.assertTrue(owner.canModifyBlocks() && world.canPlayerModifyAt(owner,m.getBlockPos()),"Região protegida");
        }
        ctx.assertTrue(!Family.full(world,owner.getUuid()) && !owner.isDisconnected(),"Dono indisponível");
        var inv=owner.getInventory();
        inv.selectedSlot=0;
        hand(owner,Items.SWEET_BERRIES);
        ctx.assertTrue(use(owner,fox)==ActionResult.SUCCESS,"Oferta da raposa");
        inv.selectedSlot=1;
        hand(owner,Items.BEEF);
        ctx.assertTrue(use(owner,wolf)==ActionResult.SUCCESS,"Oferta do lobo");
        ctx.assertTrue(!inv.getStack(0).isEmpty()&&!inv.getStack(1).isEmpty(),"Aproximação sem consumo antecipado");
        ctx.waitAndRun(86,()->{
            ctx.assertTrue(fox.isAlive()&&wolf.isAlive()&&fox.squaredDistanceTo(wolf)<6,"Raposa e lobo juntos com IA ativa");
            ctx.assertTrue(fox.hasAttached(Family.DATA),"Gestação ausente com "+inv.getStack(0)+" e "+inv.getStack(1));
            var pregnancy=fox.getAttachedOrThrow(Family.DATA).getCompound("pregnant");
            ctx.assertTrue(pregnancy.getByteArray("genes77v1").length==33,"DNA da gestação");
            var cub=EntityType.WOLF.create(world);
            Genome.hatch(cub,pregnancy.copy());
            var expected=Genome.of(fox).cross(Genome.of(wolf),pregnancy.getUuid("id"));
            ctx.assertTrue(Genome.inherited(cub)!=null,"DNA do filhote");
            var saved=new NbtCompound();
            cub.writeNbt(saved);
            var restored=EntityType.WOLF.create(world);
            restored.readNbt(saved);
            ctx.assertTrue(Genome.inherited(restored)!=null,"Persistência do DNA");
            ctx.assertTrue(Genome.of(restored).hue()==expected.hue(),"Matiz após recarga");
            var legacy=pregnancy.copy();
            legacy.putByteArray("genes77v1",Arrays.copyOf(legacy.getByteArray("genes77v1"),32));
            var original=EntityType.WOLF.create(world);
            Genome.hatch(original,legacy);
            ctx.assertTrue(Genome.inherited(original)!=null && Genome.of(original).inheritedHue()==expected.inheritedHue(),"Ovo da prévia 79");
            for(int i=0;i<16;i++)ctx.assertTrue(Genome.of(restored).value(i)==expected.value(i),"Gene "+i);
            var grandchild=EntityType.WOLF.create(world);
            Genome.breed(restored,wolf,grandchild);
            var next=new NbtCompound();
            next.putUuid("id",UUID.randomUUID());
            Genome.conceive(next,grandchild,wolf);
            ctx.assertTrue(next.getCompound("pedigree").getInt("generation")==4,"Quatro gerações");
            var tree=next.getCompound("pedigree");
            ctx.assertTrue(tree.getCompound("aFace").getByteArray("dna").length==33
                    && tree.getCompound("aAFace").getByteArray("dna").length==33
                    && !tree.contains("aAAFace"),"Retratos até os avós, sem histórico recursivo");
            ctx.assertTrue(pregnancy.getString("form").equals("guara") && pregnancy.getUuid("father").equals(wolf.getUuid())
                    && pregnancy.getUuid("owner").equals(owner.getUuid()),"Guará ausente");
            ctx.assertTrue(inv.getStack(0).isEmpty() && inv.getStack(1).isEmpty(),"Consumo da cruza");
            ctx.assertTrue(!Breeding.ready(fox,owner)&&!Breeding.ready(wolf,owner),"Descanso do par ausente");
            ctx.complete();
        });
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void newParents(TestContext ctx) {
        var p=ctx.createMockCreativeServerPlayerInWorld();
        var owner=p.getUuid();
        for(String key:List.of("wolf","cat","fox","rabbit","chicken","bee","armadillo","parrot","llama","ocelot","bat","frog","cave_spider")){
            var mob=(MobEntity)Registries.ENTITY_TYPE.get(Identifier.ofVanilla(key)).create(ctx.getWorld());
            Family.nativeBond(mob,owner);
            ctx.assertTrue(Family.normal(mob) && Approach.isGift(key,Lineages.ingredient(key).getDefaultStack()),"Dieta "+key);
            if(BondRules.VANILLA.contains(key))ctx.assertTrue(owner.equals(nativeOwner(mob)),"Dono "+key);
            ctx.assertTrue(Lineages.cross(key,"dolphin").dryBank(mob),"Borda "+key);
        }
        ctx.complete();
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void seaHuntHitsOnlyHostilesAndHealsOnKill(TestContext ctx) {
        for(int x=1;x<=6;x++) for(int y=1;y<=5;y++) for(int z=1;z<=6;z++)
            ctx.setBlockState(x,y,z,Blocks.WATER);
        var p=ctx.createMockCreativeServerPlayerInWorld();
        var m=ctx.spawnEntity(EntityType.DOLPHIN,3,2,1);
        MarineEpic.RASGAMAR.form.mark(m);
        m.setAiDisabled(true);
        m.setNoGravity(true);
        var prey=ctx.spawnEntity(EntityType.DROWNED,3,2,6);
        var other=ctx.spawnEntity(EntityType.DROWNED,4,2,5);
        var fish=ctx.spawnEntity(EntityType.COD,3,2,5);
        for(var mob:List.<MobEntity>of(prey,other,fish)) {
            mob.setAiDisabled(true);
            mob.setNoGravity(true);
        }
        ctx.runAtTick(3,()->{
            m.setYaw(0);
            m.setPitch(0);
            m.setHealth(m.getMaxHealth()-10);
            var before=m.getHealth();
            prey.setHealth(1);
            other.setPosition(m.getPos().add(1,0,2));
            var vortex=new SeaHunt();
            vortex.shark(p,m,0,5);
            ctx.assertTrue(!prey.isAlive() && m.getHealth()==before+6,"Mordida ou cura incorreta");
            ctx.assertTrue(fish.isAlive() && fish.getHealth()==fish.getMaxHealth(),"O vórtice atingiu um aliado");
            var arms=new SeaHunt();
            arms.squid(p,m,0,5);
            arms.squid(p,m,SeaHunt.THROW,5);
            ctx.assertTrue(!other.isAlive() && other.getVelocity().z>2,"Arremesso sem dano ou direção");
            ctx.assertTrue(fish.getHealth()==fish.getMaxHealth(),"A onda atingiu um peixe");
            ctx.complete();
        });
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void shellDimensionResource(TestContext ctx) {
        // O servidor de GameTest usa o preset de teste. A ida e a volta são exercitadas no WB-A01.
        var file=net.minecraft.util.Identifier.of("wildbonds","dimension/conchas.json");
        ctx.assertTrue(ctx.getWorld().getServer().getResourceManager().getResource(file).isPresent(),"Recurso da concha ausente");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void marineEpicRegistryAndBirth(TestContext ctx) {
        var w = ctx.getWorld();
        var center = ctx.getAbsolutePos(new BlockPos(3, 3, 3));
        for (int x = 1; x <= 5; x++) for (int y = 2; y <= 5; y++) for (int z = 1; z <= 5; z++)
            ctx.setBlockState(x, y, z, Blocks.WATER);
        for (var epic : MarineEpic.ALL) {
            var id = epic.form.id;
            var line=epic.lineage;
            ctx.assertTrue(line.gestation()+line.incubation()+line.growth()==12,"Duração do épico "+id);
            ctx.assertTrue(MarineEpic.cost(epic.offering)<=epic.offering.getMaxCount(),"Oferta impossível "+id);
            var normal = Lineages.cross("dolphin", epic.lineage.b());
            ctx.assertTrue(normal != null && !normal.id().equals(id) && Lineages.byId(id) == epic.lineage,
                "A cruza normal mudou: " + id);
            ctx.assertTrue(MarineEpic.choose(id, epic.lineage.b(), normal) == epic.lineage
                && MarineEpic.choose(id, "goat", normal) == normal, "Reserva aplicada a par incorreto");
            var egg = Registries.ITEM.get(net.minecraft.util.Identifier.of("wildbonds", id + "_spawn_egg"));
            ctx.assertTrue(egg instanceof HybridEgg && HybridEgg.all().contains(egg), "Ovo ausente " + id);

            var adult = EntityType.DOLPHIN.create(w);
            epic.form.mark(adult);
            double expected=switch(epic){
                case MOSASSAURO -> 3.85*.90;
                case CACHARONTE -> 4.25*.90;
                case ARACNOLULA -> 3.15*.90;
                case RASGAMAR -> 3.60*1.15;
                case NAUTILARCA -> 3.50*1.15;
            };
            ctx.assertTrue(MarineEpic.of(adult) == epic && Math.abs(adult.getScale()-expected)<.001
                && BondGrowth.fits(adult) && Math.abs(adult.getMaxHealth()-(48+8*epic.originalScale))<.001 && adult.getHealth()>65, "Escala, vida ou sela inválida " + id);
            adult.discard();

            var data = new NbtCompound();
            var childId = UUID.randomUUID();
            data.putString("form", id);
            data.putUuid("id", childId);
            data.putUuid("owner", UUID.randomUUID());
            data.putInt("grow", 20);
            data.putInt("duration", 20);
            ctx.assertTrue(Nursery.birth(w, center, data, null), "Falha ao nascer " + id);
            var child = w.getEntitiesByClass(DolphinEntity.class, new Box(center).expand(3),
                m -> MarineEpic.of(m) == epic).getFirst();
            ctx.assertTrue(Family.young(child) && child.getScale() < .7, "Filhote sem escala própria");
            var scene=FirstSteps.of(child);
            ctx.assertTrue(scene!=null && scene.egg() && scene.wet() && scene.time(child,0)<0,
                "Faltou a eclosão aquática de " + id);
            float beforeGrowth=child.getScale();
            Nursery.grow(w, child, child.getAttachedOrThrow(Family.DATA));
            var growth=FirstSteps.of(child);
            ctx.assertTrue(growth!=null && growth.growing() && growth.juvenileScale()==beforeGrowth,
                "O crescimento perdeu a escala juvenil de " + id);
            ctx.assertTrue(Math.abs(child.getScale() - epic.scale) < .001, "Escala adulta perdida " + id);
            child.discard();
        }
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void marineOfferingSelectsOnlyMatchingPair(TestContext ctx) {
        floor(ctx);
        var w = ctx.getWorld();
        var dolphin = ctx.spawnEntity(EntityType.DOLPHIN, 2, 2, 2);
        var turtle = EntityType.TURTLE.create(w);
        turtle.setPosition(Vec3d.ofBottomCenter(ctx.getAbsolutePos(new BlockPos(4, 2, 2))));
        var pilot = ctx.createMockCreativeServerPlayerInWorld();
        pilot.changeGameMode(GameMode.SURVIVAL);
        pilot.setPosition(dolphin.getPos().add(0, 0, 1));
        if (Family.female(dolphin) == Family.female(turtle)) {
            var uuid = turtle.getUuid();
            turtle.setUuid(new UUID(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits() ^ 1L));
        }
        ctx.assertTrue(w.spawnEntity(turtle), "Tartaruga ausente");
        ctx.assertTrue(Family.bond(w, dolphin, pilot.getUuid(), UUID.randomUUID())
            && Family.bond(w, turtle, pilot.getUuid(), UUID.randomUUID()), "Pais sem vínculo");
        var epic = MarineEpic.NAUTILARCA;
        int cost = MarineEpic.cost(epic.offering);
        pilot.setSneaking(false);
        var offering = new ItemStack(epic.offering, cost + 1);
        pilot.setStackInHand(Hand.MAIN_HAND, offering);
        use(pilot, dolphin);
        ctx.assertTrue(offering.getCount() == 1, "Oferta não registrada ou quantidade incorreta");
        var reserve = dolphin.getAttachedOrThrow(Family.DATA).getString("epicFor");
        var regular = Lineages.cross("dolphin", "turtle");
        ctx.assertTrue(MarineEpic.choose(reserve, "turtle", regular) == epic.lineage
            && MarineEpic.choose(reserve, "goat", regular) == regular, "Seleção incompatível com a oferta");
        var otherGift = new ItemStack(Items.HEART_OF_THE_SEA);
        pilot.setStackInHand(Hand.MAIN_HAND, otherGift);
        use(pilot, dolphin);
        ctx.assertTrue(otherGift.getCount() == 1
            && dolphin.getAttachedOrThrow(Family.DATA).getString("epicFor").equals(reserve),
            "Reserva substituída ou segunda oferta consumida");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void ownerLimitBeforeConsumption(TestContext ctx) {
        var w=ctx.getWorld();
        var cow=ctx.spawnEntity(EntityType.COW,1,1,1);
        var p=player(ctx,cow);
        var idx=WorldBondIndex.of(w);
        int limit=rules.limitFor(p.getUuid());
        for(int i=0;i<limit;i++) {
            var entry=new BondRecord(1,UUID.randomUUID(),p.getUuid(),1);
            ctx.assertTrue(idx.create(EntityType.COW.create(w),entry,limit),"Falha ao preparar o limite");
        }
        give(p,Items.WHEAT);
        use(p,cow);
        ctx.assertTrue(p.getMainHandStack().getCount()==4 && !cow.hasAttached(TRUST),"Oferta consumida além do limite");
        var wolf=ctx.spawnEntity(EntityType.WOLF,1,1,1);
        wolf.setOwner(p);
        p.setStackInHand(Hand.MAIN_HAND,ItemStack.EMPTY);
        // createMockPlayer não faz login. Checar a identidade persistida antes e depois.
        ctx.assertTrue(wolf.isTamed() && p.getUuid().equals(wolf.getOwnerUuid()),"Dono ausente no preparo");
        ctx.assertTrue(Approach.eligible(w,p,wolf) && Approach.gesture(p,wolf,Hand.MAIN_HAND),"Gesto inválido");
        use(p,wolf);
        ctx.assertTrue(!wolf.hasAttached(RECORD) && idx.count(p.getUuid())==limit,"Importação excedeu limite");
        ctx.assertTrue(wolf.isTamed() && p.getUuid().equals(wolf.getOwnerUuid()),"Propriedade Vanilla alterada");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void delegatedCare(TestContext ctx) {
        var m=ctx.spawnEntity(EntityType.COW,1,1,1);
        var p=player(ctx,m);
        var r=complete(ctx,p,m);
        var q=player(ctx,m);
        give(q,Items.WHEAT);
        m.setHealth(5);
        m.setAttached(PROGRESS,Progress.INITIAL.care(q.getUuid(),true));
        use(q,m); use(q,m);
        ctx.assertTrue(m.getHealth()==6 && q.getMainHandStack().getCount()==3,"Cuidado duplicado");
        m.setAttached(PROGRESS,Progress.INITIAL);
        m.removeAttached(CARE_AFTER);
        use(q,m);
        ctx.assertTrue(q.getMainHandStack().getCount()==3 && m.getHealth()==6,"Revogação ignorada");
        ctx.assertTrue(m.getAttachedOrThrow(RECORD).equals(r),"Alterou proprietário");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void conversion(TestContext ctx) {
        var z=ctx.spawnEntity(EntityType.ZOMBIE,1,1,1);
        z.setBaby(false);
        z.setHealth(4);
        var p=player(ctx,z);
        var r=complete(ctx,p,z);
        var d=z.convertTo(EntityType.DROWNED,true);
        ctx.assertTrue(d!=null && d.hasAttached(RECORD) && d.getAttachedOrThrow(RECORD).equals(r),"Vínculo perdido na conversão");
        var idx=WorldBondIndex.of(ctx.getWorld());
        ctx.assertTrue(idx.matches(d,r) && !idx.matches(z,r) && idx.count(p.getUuid())==1,"Índice divergente na conversão");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void noBypass(TestContext ctx) {
        var m=ctx.spawnEntity(EntityType.COW,1,1,1);
        var p=player(ctx,m);
        give(p,Items.WHEAT);
        m.setBaby(true); use(p,m);
        ctx.assertTrue(!m.hasAttached(TRUST),"Filhote");
        m.setBaby(false); p.setPosition(m.getPos().add(15,0,0)); use(p,m);
        ctx.assertTrue(!m.hasAttached(TRUST) && p.getMainHandStack().getCount()==4,"Fora do alcance");
        p.setPosition(m.getPos().add(0,0,1));
        use(p,m);
        p.setStackInHand(Hand.MAIN_HAND,ItemStack.EMPTY);
        use(p,m);
        ctx.assertTrue(!m.hasAttached(TRUST) && !m.hasAttached(RECORD),"Sem atordoamento");
        ctx.complete();
    }
    private PlayerEntity player(TestContext ctx, MobEntity mob) {
        var p=ctx.createMockPlayer(GameMode.SURVIVAL);
        p.setUuid(UUID.randomUUID());
        p.setPosition(mob.getPos().add(0,0,1));
        p.setSneaking(true);
        return p;
    }
    private ActionResult use(PlayerEntity p,MobEntity m) {
        return UseEntityCallback.EVENT.invoker().interact(p,m.getWorld(),Hand.MAIN_HAND,m,null);
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void gentleTaming(TestContext ctx){
        var m=ctx.spawnEntity(EntityType.COW,1,1,1);
        var user=player(ctx,m);
        user.setStackInHand(Hand.MAIN_HAND,new ItemStack(Items.WHEAT,5));
        use(user,m);
        ctx.assertTrue(!m.hasAttached(RECORD)&&user.getMainHandStack().getCount()==5,"Oferta incompleta");
        user.setStackInHand(Hand.MAIN_HAND,new ItemStack(Items.WHEAT,7));
        use(user,m);
        ctx.assertTrue(m.hasAttached(RECORD)&&user.getMainHandStack().getCount()==1&&m.getHealth()==m.getMaxHealth()&&!Family.hold(m),"Vínculo sem dano");
        for(int tone:new int[]{0,255}){
            var dna=new byte[33];Arrays.fill(dna,(byte)125);dna[32]=0;
            dna[Genome.TONE]=dna[Genome.TONE+16]=(byte)tone;
            Genome.preview(m,dna);
            ctx.assertTrue(Genome.of(m).pigment()==Genome.Pigment.NORMAL&&Math.abs(Genome.of(m).hue())==18,"Só matiz");
        }
        ctx.complete();
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void survivalEconomy(TestContext ctx) {
        for(var block:java.util.List.of(Blocks.SAND,Blocks.OAK_LOG,Blocks.NETHERRACK,Blocks.COBBLESTONE,Blocks.GRAVEL)) {
            ctx.assertTrue(Harvest.yieldRate(block.getDefaultState(),new ItemStack(block),2.5)==1,"Ciclo de coleta "+block);
        }
        ctx.assertTrue(Harvest.yieldRate(Blocks.STONE.getDefaultState(),new ItemStack(Blocks.COBBLESTONE),2.5)==2.5,"Pedra sem bônus");
        ctx.assertTrue(Harvest.yieldRate(Blocks.DIAMOND_ORE.getDefaultState(),new ItemStack(Items.DIAMOND),2.5)==1,"Minério com bônus");
        var n=new NbtCompound();
        ctx.assertTrue(Taming.required(n,Lineages.DIETS.get("panda"))==10,"Doma antiga encareceu");
        n.putInt("ration",16);
        ctx.assertTrue(Taming.required(n,Lineages.DIETS.get("panda"))==16,"Doma nova sem preço");
        for(var line:Lineages.ALL) {
            int days=line.gestation()+line.incubation()+line.growth();
            ctx.assertTrue(days>=4 && days<=10 && line.gestation()>0 && line.incubation()>0 && line.growth()>0,"Prazos de "+line.id());
        }
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void sharedGuardSearch(TestContext ctx) {
        floor(ctx);
        var owner=ctx.createMockCreativeServerPlayerInWorld();
        owner.changeGameMode(GameMode.SURVIVAL);
        var first=ctx.spawnEntity(EntityType.COW,2,2,2);
        var second=ctx.spawnEntity(EntityType.PIG,2,2,3);
        owner.setPosition(first.getPos());
        var attacker=ctx.spawnEntity(EntityType.ZOMBIE,4,2,2);
        var backup=ctx.spawnEntity(EntityType.ZOMBIE,5,2,2);
        attacker.setTarget(owner);
        backup.setTarget(owner);
        long now=ctx.getWorld().getTime();
        ctx.assertTrue(CompanionOrders.nearestThreat(first,owner,now)==attacker,"Guarda não escolheu a ameaça mais próxima");
        attacker.setTarget(null);
        ctx.assertTrue(CompanionOrders.nearestThreat(second,owner,now)==backup,"Alvo antigo foi compartilhado");
        second.setPosition(owner.getPos().add(20,0,0));
        ctx.assertTrue(CompanionOrders.nearestThreat(second,owner,now)==null,"Guarda distante usou ataque de outro animal");
        ctx.assertTrue(CompanionOrders.nearestThreat(first,owner,now)==backup,"Distância de um guarda afetou o outro");
        ctx.complete();
    }

    private void give(PlayerEntity p,Item item) { p.setStackInHand(Hand.MAIN_HAND,new ItemStack(item,4)); }
    // Simula só as janelas longas de convivência já transcorridas.
    private BondRecord complete(TestContext ctx,PlayerEntity p,MobEntity m) {
        if(Family.normal(m)) {
            // Inicia no atordoamento, com a bolsa já aberta. Executa cada intervalo de alimentação.
            var diet=Lineages.DIETS.get(species(m));
            var data=m.getAttachedOrElse(Family.DATA,new NbtCompound());
            data.putInt("stun",6000);
            data.putInt("ration",diet.count());
            data.putBoolean("spent",true);
            data.putUuid("trainer",p.getUuid());
            Family.sync(m,data);
            var bag=Taming.bag(m,data);
            bag.setStack(0,new ItemStack(diet.food(),diet.count()));
            for(int i=0;i<diet.count()*5;i++){
                ctx.assertTrue(!m.hasAttached(RECORD),"Vínculo prematuro");
                Taming.tick(ctx.getWorld(),m,data);
            }
            Family.sync(m,data);
            ctx.assertTrue(!data.contains("stun") && !data.contains("trainer") && bag.isEmpty(),"Doma incompleta");
            p.setStackInHand(Hand.MAIN_HAND,ItemStack.EMPTY);
        } else {
            var rule=rules.species().get(species(m));
            long n=ctx.getWorld().getTime();
            var ready=new Trust(p.getUuid(),rule.ticks(),rule.gifts(),n,n+rule.calm(),n,0);
            m.setAttached(TRUST,Trust.Book.EMPTY.with(ready,n));
            p.setStackInHand(Hand.MAIN_HAND,ItemStack.EMPTY);
            use(p,m);
        }
        ctx.assertTrue(m.hasAttached(RECORD),"Vínculo ausente "+species(m));
        var r=m.getAttachedOrThrow(RECORD);
        ctx.assertTrue(r.ownerId().equals(p.getUuid()) && !m.hasAttached(TRUST),"Identidade ou candidatos");
        ctx.assertTrue(m.getAttachedOrThrow(PROGRESS).friendship()==1,"Nível fora de faixa");
        ctx.assertTrue(WorldBondIndex.of(ctx.getWorld()).matches(m,r),"Índice divergente");
        return r;
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void cowAndRival(TestContext ctx) {
        var m=ctx.spawnEntity(EntityType.COW,1,1,1);
        var p=player(ctx,m);
        var q=player(ctx,m);
        give(p,Items.CARROT);
        ctx.assertTrue(use(p,m)==ActionResult.PASS && !m.hasAttached(TRUST),"Alimento incorreto");
        give(p,Items.WHEAT);
        p.setSneaking(false);
        ctx.assertTrue(use(p,m)==ActionResult.PASS && !m.hasAttached(TRUST),"Interferência Vanilla");
        p.setSneaking(true);
        use(p,m); use(p,m);
        give(q,Items.WHEAT);
        use(q,m);
        ctx.assertTrue(p.getMainHandStack().getCount()==4 && q.getMainHandStack().getCount()==4 &&
            !m.hasAttached(TRUST) && !m.hasAttached(RECORD),"Oferta direta contornou a doma");
        var copy=EntityType.COW.create(ctx.getWorld());
        var r=complete(ctx,p,m);
        use(q,m);
        ctx.assertTrue(q.getMainHandStack().getCount()==4 && m.getAttachedOrThrow(RECORD).equals(r),"Roubo ou consumo");
        copy.readNbt(m.writeNbt(new NbtCompound()));
        ctx.assertTrue(consistent(ctx.getWorld(),copy,r),"Recarga");
        copy.setUuid(UUID.randomUUID());
        ctx.assertTrue(!consistent(ctx.getWorld(),copy,r),"Identidade copiada");
        ctx.complete();
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void rivalTrust(TestContext ctx) {
        var m=ctx.spawnEntity(EntityType.ZOMBIE,1,1,1);
        m.setBaby(false);
        m.setHealth(4);
        var p=player(ctx,m);
        var q=player(ctx,m);
        give(p,Items.ROTTEN_FLESH);
        give(q,Items.ROTTEN_FLESH);
        use(p,m); use(p,m); use(q,m);
        ctx.assertTrue(p.getMainHandStack().getCount()==3 && q.getMainHandStack().getCount()==3,"Consumo incorreto");
        ctx.assertTrue(m.getAttachedOrThrow(TRUST).entries().size()==2,"Candidatos misturados");
        var copy=EntityType.ZOMBIE.create(ctx.getWorld());
        copy.readNbt(m.writeNbt(new NbtCompound()));
        ctx.assertTrue(m.getAttachedOrThrow(TRUST).equals(copy.getAttachedOrThrow(TRUST)),"Confiança perdida");
        ctx.complete();
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void vanillaWolf(TestContext ctx) {
        var m=ctx.spawnEntity(EntityType.WOLF,1,1,1);
        var p=player(ctx,m);
        give(p,Items.BONE);
        ctx.assertTrue(use(p,m)==ActionResult.PASS && !m.hasAttached(RECORD),"Bloqueou osso");
        m.setOwner(p);
        use(player(ctx,m),m);
        ctx.assertTrue(!m.hasAttached(RECORD),"Importação por terceiro");
        p.setStackInHand(Hand.MAIN_HAND,ItemStack.EMPTY);
        use(p,m); use(p,m);
        ctx.assertTrue(m.hasAttached(RECORD) && WorldBondIndex.of(ctx.getWorld()).count(p.getUuid())==1,"Importação repetida");
        m.setOwnerUuid(UUID.randomUUID());
        ctx.assertTrue(!consistent(ctx.getWorld(),m,m.getAttachedOrThrow(RECORD)),"Conflito Vanilla ignorado");
        ctx.complete();
    }
    private void hostile(TestContext ctx,MobEntity m,Item gift) {
        var p=player(ctx,m);
        give(p,gift);
        use(p,m);
        if(Family.normal(m)) {
            ctx.assertTrue(!m.hasAttached(TRUST) && p.getMainHandStack().getCount()==4,"Doma direta");
            m.setHealth(4);
            use(p,m);
            ctx.assertTrue(!m.hasAttached(TRUST) && p.getMainHandStack().getCount()==4,"Doma sem atordoamento");
        } else {
            ctx.assertTrue(m.getHealth()==m.getMaxHealth(),"Oferta sem dano");
            ctx.assertTrue(p.getMainHandStack().getCount()==3 && m.getTarget()==null && !m.canTarget(p),"Calma ausente");
        }
        var q=player(ctx,m);
        m.setTarget(q);
        ctx.assertTrue(m.getTarget()==q,"Calma indevida de outro candidato");
        complete(ctx,p,m);
        m.setTarget(q);
        ctx.assertTrue(m.getTarget()==null && !m.canTarget(p) && !m.canTarget(q),"Ataque a jogador");
        float hp=p.getHealth();
        p.damage(m.getDamageSources().mobAttack(m),2);
        ctx.assertTrue(hp==p.getHealth(),"Dano final não filtrado");
        ctx.complete();
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void zombie(TestContext ctx) { var z=ctx.spawnEntity(EntityType.ZOMBIE,1,1,1); z.setBaby(false); hostile(ctx,z,Items.ROTTEN_FLESH); }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void spider(TestContext ctx) { hostile(ctx,ctx.spawnEntity(EntityType.SPIDER,1,1,1),Items.SPIDER_EYE); }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void golem(TestContext ctx) {
        var m=ctx.spawnEntity(EntityType.IRON_GOLEM,1,1,1);
        var p=player(ctx,m); give(p,Items.IRON_INGOT); use(p,m);
        ctx.assertTrue(!m.hasAttached(TRUST),"Golem da vila");
        m.setPlayerCreated(true); m.setHealth(50); use(p,m);
        ctx.assertTrue(!m.hasAttached(TRUST) && m.getHealth()==50,"Reparo indevido");
        complete(ctx,p,m);
        ctx.assertTrue(m.getHealth()==90,"Recuperação após a doma");
        ctx.complete();
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void dolphin(TestContext ctx) {
        var m=ctx.spawnEntity(EntityType.DOLPHIN,1,1,1);
        var p=player(ctx,m);
        give(p,Items.COD); use(p,m);
        ctx.assertTrue(!m.hasAttached(TRUST),"Vínculo em terra");
        ctx.setBlockState(1,1,1,Blocks.WATER); ctx.setBlockState(1,1,2,Blocks.WATER);
        m.baseTick(); p.baseTick();
        use(p,m);
        ctx.assertTrue(!m.hasAttached(TRUST) && p.getMainHandStack().getCount()==4,"Doma direta na água");
        complete(ctx,p,m); ctx.complete();
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void capacityAndDeath(TestContext ctx) {
        var w=ctx.getWorld();
        var m=ctx.spawnEntity(EntityType.COW,1,1,1);
        var p=player(ctx,m);
        var idx=WorldBondIndex.of(w);
        var r=complete(ctx,p,m);
        var second=ctx.spawnEntity(EntityType.COW,1,1,2);
        var newer=new BondRecord(1,UUID.randomUUID(),p.getUuid(),1);
        ctx.assertTrue(!idx.create(second,newer,1),"Limite contornado");
        ctx.assertTrue(!idx.create(second,r,16),"ID duplicado");
        m.kill();
        ctx.assertTrue(idx.count(p.getUuid())==0 && !idx.free(m.getUuid()),"Morte e reserva de UUID");
        ctx.assertTrue(!idx.create(second,r,16),"Ressurreição");
        ctx.complete();
    }

    private MobEntity breedingParent(TestContext ctx,PlayerEntity owner,EntityType<? extends MobEntity> type,int x,boolean female){
        var w=ctx.getWorld();
        var m=type.create(w);
        var id=UUID.randomUUID();
        m.setUuid(new UUID(id.getMostSignificantBits(),(id.getLeastSignificantBits()&~1L)|(female?0:1)));
        m.setPosition(Vec3d.ofBottomCenter(ctx.getAbsolutePos(new BlockPos(x,2,3))));
        ctx.assertTrue(w.spawnEntity(m)&&Family.bond(w,m,owner.getUuid(),UUID.randomUUID()),"Vínculo da dupla");
        return m;
    }

    private net.minecraft.server.network.ServerPlayerEntity breeder(TestContext ctx,String name){
        floor(ctx);
        var owner=net.fabricmc.fabric.api.entity.FakePlayer.get(ctx.getWorld(),new com.mojang.authlib.GameProfile(UUID.randomUUID(),name));
        owner.changeGameMode(GameMode.SURVIVAL);
        owner.setSneaking(false);
        owner.setPosition(Vec3d.ofBottomCenter(ctx.getAbsolutePos(new BlockPos(3,2,2))));
        owner.setStackInHand(Hand.MAIN_HAND,new ItemStack(Items.WHEAT,2));
        return owner;
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE,tickLimit=180)
    public void pairWalksAndStaysVisible(TestContext ctx){
        var p=breeder(ctx,"WBCortejo");
        var a=breedingParent(ctx,p,EntityType.COW,1,true);
        var b=breedingParent(ctx,p,EntityType.SHEEP,5,false);
        var start=a.getPos();
        use(p,a);
        ctx.waitAndRun(15,()->{
            ctx.assertTrue(a.getPos().distanceTo(start)<.25 && CompanionOrders.courtship(a)==CompanionOrders.INVITED,"Primeiro animal aguardou");
            use(p,b);
            use(p,b);
            ctx.assertTrue(p.getMainHandStack().getCount()==2,"Clique repetido não consome");
        });
        for(int tick:new int[]{14,35,65,95,122})ctx.waitAndRun(tick,()->
            System.out.println("WBCortejo tick="+tick+" A="+a.getPos().subtract(start)+" B="+b.getPos().subtract(start)
                +" state="+CompanionOrders.courtship(a)+"/"+CompanionOrders.courtship(b)+" visible="+a.canSee(b)
                +" paid="+p.getMainHandStack().isEmpty()));
        ctx.waitAndRun(125,()->{
            var w=ctx.getWorld();
            ctx.assertTrue(w.getEntity(a.getUuid())==a&&w.getEntity(b.getUuid())==b&&!a.isInvisible()&&!b.isInvisible(),"Os dois adultos originais continuam presentes");
            ctx.assertTrue(a.getPos().distanceTo(start)>.1,"Aproximação com IA ativa");
            ctx.assertTrue(p.getMainHandStack().isEmpty()&&a.getAttachedOrElse(Family.DATA,new NbtCompound()).contains("pregnant"),"Cruza após a caminhada");
            ctx.assertTrue(CompanionOrders.courtship(a)==0&&CompanionOrders.courtship(b)==0&&!a.isAiDisabled()&&!b.isAiDisabled(),"IA devolvida");
            ctx.complete();
        });
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void wallAndLostOfferCancelCleanly(TestContext ctx){
        var p=breeder(ctx,"WBBarreira");
        var a=breedingParent(ctx,p,EntityType.COW,2,true);
        var b=breedingParent(ctx,p,EntityType.SHEEP,4,false);
        for(int z=1;z<=5;z++)for(int y=2;y<=4;y++)ctx.setBlockState(3,y,z,Blocks.STONE);
        p.setPosition(a.getPos().add(0,0,-1));
        use(p,a); use(p,a);
        ctx.assertTrue(CompanionOrders.courtship(a)==0,"Retirar a primeira oferta");
        use(p,a); use(p,b);
        ctx.waitAndRun(54,()->{
            ctx.assertTrue(CompanionOrders.courtship(a)==CompanionOrders.APPROACH&&p.getMainHandStack().getCount()==2,"Parede bloqueia o encontro");
            ctx.assertTrue(Breeding.ready(a,p)&&Breeding.ready(b,p),"Sem gestação ou descanso pela parede");
            p.getMainHandStack().decrement(1);
        });
        ctx.waitAndRun(59,()->{
            ctx.assertTrue(p.getMainHandStack().getCount()==1&&CompanionOrders.courtship(a)==0&&CompanionOrders.courtship(b)==0,"A falta da segunda porção libera ambos sem cobrar");
            ctx.complete();
        });
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void shorePairWithTwoOwners(TestContext ctx){
        var first=breeder(ctx,"WBMargem");
        var second=breeder(ctx,"WBAgua");
        hand(first,Items.WHEAT);
        hand(second,Items.COD);
        for(int x=3;x<=5;x++)for(int z=1;z<=5;z++){
            ctx.setBlockState(x,0,z,Blocks.STONE);
            ctx.setBlockState(x,1,z,Blocks.WATER);
        }
        var cow=breedingParent(ctx,first,EntityType.COW,2,true);
        var dolphin=breedingParent(ctx,second,EntityType.DOLPHIN,3,false);
        dolphin.setPosition(dolphin.getPos().add(1.45,-.65,0));
        double initial=cow.distanceTo(dolphin);
        use(first,cow); use(second,dolphin);
        ctx.waitAndRun(84,()->{
            var n=cow.getAttachedOrElse(Family.DATA,new NbtCompound()).getCompound("pregnant");
            ctx.assertTrue(n.containsUuid("owner")&&n.getUuid("owner").equals(first.getUuid()),"O primeiro tutor fica com o filhote");
            ctx.assertTrue(first.getMainHandStack().isEmpty()&&second.getMainHandStack().isEmpty(),"Cada tutor usou uma porção");
            ctx.assertTrue(cow.distanceTo(dolphin)<initial-.25,"O par se aproximou na margem");
            ctx.assertTrue(dolphin.isTouchingWater()&&!cow.isTouchingWater(),"Cada um do seu lado da margem");
            ctx.complete();
        });
    }

    private void floor(TestContext ctx) {
        for(int x=1;x<=5;x++) for(int z=1;z<=5;z++) ctx.setBlockState(x,1,z,Blocks.STONE);
    }
    private static void hand(PlayerEntity p,Item item) {
        p.setStackInHand(Hand.MAIN_HAND,item==Items.AIR ? ItemStack.EMPTY : new ItemStack(item));
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void saddleAndAccess(TestContext ctx) {
        floor(ctx);
        var m=ctx.spawnEntity(EntityType.COW,3,2,3);
        var p=player(ctx,m);
        complete(ctx,p,m);
        p.setSneaking(false);
        hand(p,Items.SADDLE); use(p,m);
        ctx.assertTrue(GroundMounts.saddled(m) && p.getMainHandStack().isEmpty(),"Sela no nível 1");
        use(p,m);
        ctx.assertTrue(p.getVehicle()==m,"Montaria no nível 1");
        p.stopRiding();
        p.setSneaking(true);
        give(p,Items.WHEAT);
        use(p,m); use(p,m);
        ctx.assertTrue(p.getMainHandStack().getCount()==3 && m.getAttachedOrThrow(PROGRESS).friendship()==2,
            "Treino duplicado");
        ctx.assertTrue(m.getAttachedOrThrow(GroundMounts.TRAIN_AFTER)==ctx.getWorld().getTime()+1200,"Intervalo do primeiro treino");
        for(int lv=2;lv<5;lv++) {
            m.removeAttached(GroundMounts.TRAIN_AFTER);
            var food=new ItemStack(Items.WHEAT,lv-1);
            p.setStackInHand(Hand.MAIN_HAND,food);
            use(p,m);
            ctx.assertTrue(m.getAttachedOrThrow(PROGRESS).friendship()==lv && food.getCount()==lv-1
                && !m.hasAttached(GroundMounts.TRAIN_AFTER),"Treino sem saldo");
            food.increment(1);
            use(p,m);
            ctx.assertTrue(food.isEmpty() && m.getAttachedOrThrow(PROGRESS).friendship()==lv+1,"Preço de treino incorreto");
        }
        ctx.assertTrue(m.getAttachedOrThrow(PROGRESS).friendship()==5,"Treino incompleto");
        p.setSneaking(false);
        p.setStackInHand(Hand.MAIN_HAND,ItemStack.EMPTY);
        ctx.assertTrue(GroundMounts.saddled(m),"Sela perdida durante o treino");
        var copy=EntityType.COW.create(ctx.getWorld());
        copy.readNbt(m.writeNbt(new NbtCompound()));
        GroundMounts.loaded(copy);
        ctx.assertTrue(GroundMounts.saddled(copy) && copy.getAttachedOrThrow(GroundMounts.SADDLE).getCount()==1,
            "Recarga de sela");
        var q=player(ctx,m);
        m.setAttached(PROGRESS,m.getAttachedOrThrow(PROGRESS).care(q.getUuid(),true));
        hand(q,Items.SHEARS); use(q,m);
        q.setSneaking(false); hand(q,Items.AIR); use(q,m);
        ctx.assertTrue(!m.hasPassengers() && GroundMounts.saddled(m),"Cuidador tomou a sela");
        ctx.setBlockState(3,4,3,Blocks.STONE);
        use(p,m);
        ctx.assertTrue(!p.hasVehicle(),"Piloto entrou sob teto baixo");
        ctx.setBlockState(3,4,3,Blocks.AIR);
        use(p,m);
        ctx.assertTrue(p.getVehicle()==m && GroundMounts.active(m),"O dono não conseguiu montar");
        m.updatePassengerPosition(p);
        GroundMounts.input(q,1,1,true);
        GroundMounts.drive(m);
        ctx.assertTrue(m.forwardSpeed==0 && m.sidewaysSpeed==0,"Comando de terceiro");
        ctx.setBlockState(3,4,4,Blocks.STONE);
        double z=m.getZ();
        m.move(MovementType.SELF,new Vec3d(0,0,.8));
        ctx.assertTrue(m.getZ()-z<.4,"Piloto atravessou a viga");
        ctx.setBlockState(3,4,4,Blocks.AIR);
        ctx.assertTrue(RidingSpace.exit(m,p)!=null,"Área de saída livre não detectada");
        p.stopRiding();
        ctx.assertTrue(!m.hasPassengers() && !GroundMounts.active(m) && !m.getBoundingBox().intersects(p.getBoundingBox()),
            "Saída ou limpeza da sessão");
        p.setSneaking(true); hand(p,Items.SHEARS); use(p,m); use(p,m);
        ctx.assertTrue(!GroundMounts.saddled(m) && p.getInventory().count(Items.SADDLE)==1,"Devolução duplicada");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void terrestrialPilots(TestContext ctx) {
        floor(ctx);
        for(var type:List.of(EntityType.COW,EntityType.PANDA,EntityType.HOGLIN,EntityType.SPIDER)) {
            MobEntity m=ctx.spawnEntity(type,3,2,3);
            if(m instanceof HoglinEntity h) h.setImmuneToZombification(true); // Arena fora do Nether
            if(m instanceof HostileEntity || m instanceof HoglinEntity) m.setHealth(4);
            var p=player(ctx,m);
            complete(ctx,p,m);
            if(m instanceof HoglinEntity) ctx.assertTrue(!m.tryAttack(p),"Hoglin atacou o dono");
            m.setAttached(PROGRESS,new Progress(1,5,List.of()));
            p.setSneaking(false);
            hand(p,Items.SADDLE);
            use(p,m); use(p,m);
            ctx.assertTrue(p.getVehicle()==m && m.getFirstPassenger()==p,"Assento "+type);
            if(m instanceof SpiderEntity spider) {
                spider.setClimbingWall(true);
                ctx.assertTrue(!spider.isClimbing(),"Escalada automática do piloto");
            }
            m.setOnGround(true);
            m.setVelocity(Vec3d.ZERO);
            m.setYaw(0); p.setYaw(0);
            var pos=m.getPos();
            GroundMounts.input(p,0,1,true);
            m.tickMovement();
            ctx.assertTrue(m.getY()>pos.y+.25 && m.getZ()>pos.z,"Física ou salto "+type+" "+m.getPos().subtract(pos));
            p.stopRiding();
            m.discard();
        }
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void largeGroundPilots(TestContext ctx) {
        floor(ctx);
        for (var type : List.of(EntityType.RAVAGER, EntityType.IRON_GOLEM, EntityType.SNIFFER)) {
            MobEntity m = ctx.spawnEntity(type, 3, 2, 3);
            if (m instanceof IronGolemEntity golem) golem.setPlayerCreated(true);
            if (m instanceof RavagerEntity) m.setHealth(15);
            var p = player(ctx, m);
            complete(ctx, p, m);
            m.setAttached(PROGRESS, new Progress(1, GroundSeat.LEVEL, List.of()));
            p.setSneaking(false);
            hand(p, Items.SADDLE);
            use(p, m);
            ctx.assertTrue(GroundMounts.saddled(m) && p.getMainHandStack().isEmpty(), "Sela " + type);
            m.setBodyYaw(0);
            use(p, m);
            ctx.assertTrue(m.getFirstPassenger() == p && GroundMounts.active(m), "Piloto " + type);
            m.updatePassengerPosition(p);
            Vec3d anchor = m.getPassengerRidingPos(p).subtract(m.getPos());
            if (m instanceof IronGolemEntity) {
                ctx.assertTrue(anchor.x > .55 && Math.abs(anchor.z) < .01, "Piloto fora do ombro");
                m.setBodyYaw(90);
                Vec3d turn = m.getPassengerRidingPos(p).subtract(m.getPos());
                ctx.assertTrue(turn.z > .55 && Math.abs(turn.x) < .01, "Ombro não acompanhou a curva");
            }
            if (m instanceof RavagerEntity r)
                ctx.assertTrue(!r.canJoinRaid() && !r.tryAttack(p), "Devastador ainda hostil");
            m.setOnGround(true);
            m.setVelocity(Vec3d.ZERO);
            m.setYaw(0);
            p.setYaw(0);
            double z = m.getZ();
            GroundMounts.input(p, 0, 1, false);
            m.tickMovement();
            ctx.assertTrue(m.getZ() > z, "Sem movimento " + type);
            ctx.assertTrue(RidingSpace.exit(m, p) != null, "Saída bloqueada " + type);
            p.stopRiding();
            ctx.assertTrue(!GroundMounts.active(m), "Sessão mantida " + type);
            m.discard();
        }
        ctx.assertTrue(GroundSeat.forType(EntityType.CAMEL) == null, "Controle nativo do camelo substituído");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void privateRearSeat(TestContext ctx) {
        floor(ctx);
        for (var type:List.of(EntityType.RAVAGER,EntityType.SNIFFER,EntityType.IRON_GOLEM)) {
            MobEntity m=ctx.spawnEntity(type,3,2,3);
            if (m instanceof IronGolemEntity g) g.setPlayerCreated(true);
            var p=player(ctx,m);
            var q=player(ctx,m);
            var third=player(ctx,m);
            var record=complete(ctx,p,m);
            p.setSneaking(false);
            q.setSneaking(false);
            third.setSneaking(false);
            hand(p,Items.SADDLE);
            use(p,m);
            use(p,m);
            ctx.assertTrue(p.getVehicle()==m,"Entrada do piloto");
            MountCargo.of(m).setStack(0,new ItemStack(Items.WHEAT,17));
            use(q,m);
            ctx.assertTrue(!q.hasVehicle(),"Garupa sem convite");
            ctx.assertTrue(SharedRide.invite(p,q)==1 && SharedRide.invite(p,null)==1,"Reserva");
            use(q,m);
            ctx.assertTrue(!q.hasVehicle(),"Reserva cancelada aceita");
            SharedRide.invite(p,q);
            use(third,m);
            ctx.assertTrue(!third.hasVehicle(),"Terceiro usou convite alheio");
            ctx.setBlockState(3,5,3,Blocks.STONE);
            use(q,m);
            ctx.assertTrue(!q.hasVehicle(),"Garupa sob teto baixo");
            ctx.setBlockState(3,5,3,Blocks.AIR);
            use(q,m);
            ctx.assertTrue(q.getVehicle()==m && SharedRide.guest(m,q),"Sem garupa "+type);
            ctx.assertTrue(SharedRide.invite(q,third)==0 && SharedRide.invite(p,third)==0,"Reserva sobre ocupante");
            use(third,m);
            ctx.assertTrue(!third.hasVehicle() && m.getPassengerList().size()==2,"Terceiro passageiro");
            for (int yaw=0;yaw<360;yaw+=15) {
                m.setBodyYaw(yaw);
                m.updatePassengerPosition(p);
                m.updatePassengerPosition(q);
                ctx.assertTrue(!p.getBoundingBox().intersects(q.getBoundingBox()),"Sobreposição "+type+" a "+yaw);
            }
            GroundMounts.input(q,1,1,true);
            GroundMounts.drive(m);
            ctx.assertTrue(m.forwardSpeed==0 && m.sidewaysSpeed==0,"Garupa dirigiu");
            m.setBodyYaw(0);
            m.setOnGround(true);
            m.setVelocity(Vec3d.ZERO);
            ctx.assertTrue(SharedRide.swap(q)==0,"Garupa trocou sem permissão");
            if (m instanceof IronGolemEntity) {
                ctx.assertTrue(SharedRide.swap(p)==1 && SharedRide.swap(p)==0,"Troca ou intervalo do ombro");
                ctx.assertTrue(m.getPassengerRidingPos(p).x<m.getX() && m.getPassengerRidingPos(q).x>m.getX(),"Ombros");
            } else ctx.assertTrue(SharedRide.swap(p)==0,"Troca fora do golem");
            var before=m.getPassengerRidingPos(q);
            p.stopRiding();
            ctx.assertTrue(SharedRide.pilot(m)==null && q.getVehicle()==m && before.equals(m.getPassengerRidingPos(q)),
                "Promoção ou mudança de lugar ao sair");
            m.setVelocity(.2,0,.2);
            GroundMounts.drive(m);
            ctx.assertTrue(m.getVelocity().horizontalLengthSquared()==0,"Deslocamento sem piloto");
            p.setPosition(m.getPos().add(0,0,1));
            use(p,m);
            ctx.assertTrue(SharedRide.pilot(m)==p && GroundMounts.active(m),"Dono não reassumiu");
            GroundMounts.input(p,0,1,false);
            GroundMounts.drive(m);
            ctx.assertTrue(m.forwardSpeed>0,"Sem controle ao voltar");
            q.stopRiding();
            ctx.assertTrue(GroundMounts.active(m) && !SharedRide.guest(m,q),"Garupa encerrou a pilotagem");
            use(q,m);
            ctx.assertTrue(!q.hasVehicle(),"Reutilizou convite");
            p.stopRiding();
            ctx.assertTrue(m.getAttachedOrThrow(RECORD).equals(record) && MountCargo.of(m).getStack(0).getCount()==17,
                "Alteração de vínculo ou carga");
            m.discard();
        }
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void seatReservationEndsWithTrip(TestContext ctx) {
        floor(ctx);
        var m=ctx.spawnEntity(EntityType.IRON_GOLEM,3,2,3);
        m.setPlayerCreated(true);
        var p=player(ctx,m);
        var first=player(ctx,m);
        var second=player(ctx,m);
        complete(ctx,p,m);
        for (var rider:List.of(p,first,second)) rider.setSneaking(false);
        hand(p,Items.SADDLE);
        use(p,m);
        use(p,m);
        ctx.assertTrue(SharedRide.invite(p,first)==1 && SharedRide.invite(p,second)==1,"Substituição da reserva");
        use(first,m);
        ctx.assertTrue(!first.hasVehicle(),"Reserva substituída funcionou");
        p.stopRiding();
        var pilot=player(ctx,m);
        pilot.setUuid(p.getUuid());
        pilot.setSneaking(false);
        use(pilot,m);
        ctx.assertTrue(pilot.getVehicle()==m,"Piloto não voltou");
        use(second,m);
        ctx.assertTrue(!second.hasVehicle(),"Convite anterior à saída do dono");
        second.setPosition(m.getPos().add(17,0,0));
        ctx.assertTrue(SharedRide.invite(pilot,second)==0,"Convite fora de alcance");
        second.setPosition(m.getPos().add(0,0,1));
        ctx.assertTrue(SharedRide.invite(pilot,second)==1,"Convite em nova viagem");
        use(second,m);
        ctx.assertTrue(second.getVehicle()==m,"Entrada em nova viagem");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void seatExclusions(TestContext ctx) {
        for (var pair:SeatDefinition.Pair.values()) {
            ctx.assertTrue(pair.clears(.95f,.6f,.6f),"Sem espaço na diagonal "+pair);
            ctx.assertTrue(!pair.clears(1f,1.4f,1.4f),"Dois ocupantes grandes demais "+pair);
        }
        var golem=ctx.spawnEntity(EntityType.IRON_GOLEM,2,2,3);
        Mutation.FERRABRAS.mark(golem);
        var baby=ctx.spawnEntity(EntityType.SNIFFER,3,2,3);
        baby.setBaby(true);
        var hybrid=ctx.spawnEntity(EntityType.RAVAGER,4,2,3);
        Mutation.BASTIAO.mark(hybrid);
        for (MobEntity m:List.of(golem,baby,hybrid,ctx.spawnEntity(EntityType.CAMEL,2,2,4),
                ctx.spawnEntity(EntityType.SPIDER,3,2,4)))
            ctx.assertTrue(SeatDefinition.Pair.of(m)==null,"Disposição indevida "+m.getType());
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void familyMountPaths(TestContext ctx){
        var rider=ctx.createMockPlayer(GameMode.SURVIVAL);
        var seen=EnumSet.noneOf(RideForm.class);
        for(var mutation:Mutation.values()){
            var mount=mutation.base.create(ctx.getWorld());
            mutation.mark(mount);
            if(!MountStep.nativeMount(mount) && GroundSeat.forType(mount.getType())==null)continue;
            checkPath(ctx,rider,mount,seen);
        }
        for(var type:List.of(EntityType.IRON_GOLEM,EntityType.ALLAY,EntityType.PHANTOM,EntityType.GHAST))
            checkPath(ctx,rider,(MobEntity)type.create(ctx.getWorld()),seen);
        var missing=EnumSet.allOf(RideForm.class);
        missing.removeAll(seen);
        ctx.assertTrue(missing.isEmpty(),"Trajetórias sem cobertura "+missing);
        ctx.complete();
    }

    private void checkPath(TestContext ctx,PlayerEntity rider,MobEntity m,Set<RideForm> seen){
        var form=RideForm.of(m);
        seen.add(form);
        ctx.assertTrue(form.up>0 && form.up<40 && form.down>0 && form.down<40,"Duração inválida "+form);
        m.setPosition(13,64,-12);
        m.setBodyYaw(127);
        var seat=GroundSeat.forType(m.getType());
        var rest=(seat==null?m.getPassengerRidingPos(rider):m.getPos().add(RidingSpace.anchor(m,seat,rider)))
            .subtract(rider.getVehicleAttachmentPos(m));
        for(int side:new int[]{1,-1}){
            var floor=m.getPos().add(MountStep.across(m).multiply(side*(m.getWidth()*.5+.45)));
            var s=new MountStep(m.getId(),0,side,floor,m.getPos(),rest.subtract(m.getPos()),0,MountStep.END,form.up);
            Vec3d last=floor;
            for(int i=0;i<=4*MountStep.END;i++){
                var point=s.feet(m,rest,i*.25f);
                if(!(point.squaredDistanceTo(last)<1))ctx.assertTrue(false,"Salto na trajetória "+Mutation.of(m)+" "+form+" "+i);
                last=point;
            }
            ctx.assertTrue(last.equals(rest) && s.feet(m,rest,0).equals(floor),"Contato incorreto "+form);
        }
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void wallPilot(TestContext ctx) {
        floor(ctx);
        var spider = ctx.spawnEntity(EntityType.SPIDER, 3, 2, 3);
        spider.setHealth(4);
        var p = player(ctx, spider);
        complete(ctx, p, spider);
        spider.setAttached(PROGRESS, new Progress(1, 5, List.of()));
        p.setSneaking(false);
        hand(p, Items.SADDLE);
        use(p, spider);
        use(p, spider);
        ctx.assertTrue(p.getVehicle() == spider, "Falha ao montar na aranha");

        for (int x = 2; x <= 4; x++) for (int y = 2; y <= 4; y++)
            ctx.setBlockState(x, y, 5, Blocks.STONE);
        var wall = ctx.getAbsolutePos(new BlockPos(3, 2, 5));
        spider.setPosition(wall.getX() + .5, wall.getY(), wall.getZ() - spider.getWidth() * .5);
        spider.setOnGround(true);
        spider.setVelocity(Vec3d.ZERO);
        spider.setYaw(0);
        p.setYaw(0);
        spider.updatePassengerPosition(p);
        GroundMounts.input(p, 0, 1, false);
        for (int i = 0; i < 12; i++) spider.tickMovement();
        WallPose pose = WallPose.get(spider);
        ctx.assertTrue(pose != null && pose.tilt == 90 && spider.getY() > wall.getY() + .5,
            "Não subiu a parede com o corpo paralelo à face");
        ctx.assertTrue(spider.getBoundingBox().maxZ <= wall.getZ() + .0001, "Atravessou a parede");

        // Cada nova amostra de direção precisa de um tick de mundo distinto.
        ctx.waitAndRun(1, () -> {
            GroundMounts.input(p, 0, 0, false);
            double y = spider.getY();
            for (int i = 0; i < 4; i++) spider.tickMovement();
            ctx.assertTrue(Math.abs(spider.getY() - y) < .001, "Escorregou sem comando");
            ctx.waitAndRun(1, () -> {
                GroundMounts.input(p, 0, -1, false);
                for (int i = 0; i < 8; i++) spider.tickMovement();
                ctx.assertTrue(spider.getY() < y - .2 && p.getVehicle() == spider, "Não desceu com o piloto");
                p.stopRiding();
                ctx.assertTrue(!GroundMounts.active(spider), "Sessão de escalada mantida após a saída");
                ctx.complete();
            });
        });
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void spiderInnerCorner(TestContext ctx) { corner(ctx,true); }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void spiderOuterCorner(TestContext ctx) { corner(ctx,false); }

    private final class ClimbTrial {
        final SpiderEntity spider;
        final PlayerEntity rider;
        final SpiderClimb controller=new SpiderClimb();
        final Steering input=new Steering();
        final BlockPos wall;
        int tick;
        ClimbTrial(TestContext ctx) {
            floor(ctx);
            spider=ctx.spawnEntity(EntityType.SPIDER,3,2,3);
            rider=player(ctx,spider);
            complete(ctx,rider,spider);
            rider.setSneaking(false);
            hand(rider,Items.SADDLE);
            use(rider,spider);
            use(rider,spider);
            ctx.assertTrue(rider.getVehicle()==spider,"Sem piloto");
            wall=ctx.getAbsolutePos(new BlockPos(3,2,5));
            spider.setPosition(wall.getX()+.5,wall.getY(),wall.getZ()-spider.getWidth()*.5);
            spider.setVelocity(Vec3d.ZERO);
            spider.setOnGround(true);
            rider.setYaw(0);
            spider.setYaw(0);
            spider.updatePassengerPosition(rider);
        }
        boolean step(float side,float ahead,boolean jump) {
            input.sample(++tick,side,ahead,jump);
            input.advance(tick);
            if(!controller.update(spider,rider,input,tick))return false;
            spider.move(MovementType.SELF,spider.getVelocity());
            spider.updatePassengerPosition(rider);
            return true;
        }
        void ascend(TestContext ctx) {
            for(int i=0;i<13;i++)ctx.assertTrue(step(0,1,false),"Perdeu a parede");
            ctx.assertTrue(WallPose.get(spider).tilt==90 && spider.getY()>wall.getY()+.75,"Subida");
        }
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void spiderFollowsAimOnWall(TestContext ctx) {
        var t = new ClimbTrial(ctx);
        for (int x = 0; x <= 7; x++) for (int y = 2; y <= 7; y++)
            ctx.setBlockState(x, y, 5, Blocks.STONE);
        t.ascend(ctx);
        var start = t.spider.getPos();
        t.rider.setYaw(-90);
        t.rider.setPitch(-35);
        for (int i = 0; i < 6; i++) ctx.assertTrue(t.step(0, 1, false), "Perdeu apoio na diagonal");
        var pose = WallPose.get(t.spider);
        ctx.assertTrue(t.spider.getX() > start.x + .5 && t.spider.getY() > start.y + .35,
            "W não acompanhou a mira diagonal na parede");
        ctx.assertTrue(pose != null && pose.forward.x > .7 && pose.forward.y > .4,
            "O corpo não virou na direção da mira");
        start = t.spider.getPos();
        t.rider.setPitch(35);
        for (int i = 0; i < 6; i++) ctx.assertTrue(t.step(0, 1, false), "Perdeu apoio ao virar para baixo");
        ctx.assertTrue(t.spider.getX() > start.x + .5 && t.spider.getY() < start.y - .35,
            "W não virou para baixo com a mira");
        start = t.spider.getPos();
        for (int i = 0; i < 6; i++) ctx.assertTrue(t.step(0, -1, false), "Perdeu apoio em ré");
        ctx.assertTrue(t.spider.getX() < start.x - .25 && t.spider.getY() > start.y + .2,
            "S não andou para trás em relação à mira");
        ctx.assertTrue(t.rider.getVehicle() == t.spider && t.spider.getBoundingBox().maxZ <= t.wall.getZ() + .001,
            "Piloto perdido ou parede atravessada");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void spiderFollowsAimOnCeiling(TestContext ctx) {
        var t = new ClimbTrial(ctx);
        for (int x = 0; x <= 7; x++) {
            for (int y = 2; y <= 6; y++) ctx.setBlockState(x, y, 5, Blocks.STONE);
            for (int z = 0; z < 5; z++) ctx.setBlockState(x, 6, z, Blocks.STONE);
        }
        t.ascend(ctx);
        t.rider.setPitch(-89);
        for (int i = 0; i < 45 && Math.abs(WallPose.get(t.spider).tilt) < 180; i++)
            ctx.assertTrue(t.step(0, 1, false), "Perdeu apoio na transição para o teto");
        var pose = WallPose.get(t.spider);
        ctx.assertTrue(pose != null && Math.abs(pose.tilt) == 180, "Não chegou ao teto");
        var start = t.spider.getPos();
        t.rider.setYaw(140);
        t.rider.setPitch(0);
        for (int i = 0; i < 10; i++) ctx.assertTrue(t.step(0, 1, false), "Perdeu apoio na primeira diagonal");
        ctx.assertTrue(t.spider.getX() < start.x - .55 && t.spider.getZ() < start.z - .65,
            "W não seguiu a primeira diagonal no teto");
        start = t.spider.getPos();
        t.rider.setYaw(-90);
        for (int i = 0; i < 10; i++) ctx.assertTrue(t.step(0, 1, false), "Perdeu apoio ao virar no teto");
        pose = WallPose.get(t.spider);
        ctx.assertTrue(t.spider.getX() > start.x + .9 && Math.abs(t.spider.getY() - start.y) < .001,
            "A virada no teto alterou a altura ou ignorou a mira");
        ctx.assertTrue(pose != null && pose.forward.x > .98 && t.rider.getVehicle() == t.spider,
            "A aranha não virou o corpo no teto ou perdeu o piloto");
        ctx.complete();
    }

    private void corner(TestContext ctx,boolean inside) {
        var t=new ClimbTrial(ctx);
        for(int y=2;y<=5;y++) {
            ctx.setBlockState(3,y,5,Blocks.STONE);
            if(inside) {
                ctx.setBlockState(4,y,5,Blocks.STONE);
                for(int z=2;z<=5;z++)ctx.setBlockState(5,y,z,Blocks.STONE);
            }
        }
        t.ascend(ctx);
        Direction goal=inside?Direction.EAST:Direction.WEST;
        for(int i=0;i<26;i++) {
            ctx.assertTrue(t.step(1,0,false),"Perda de apoio na quina "+i);
            var pose=WallPose.get(t.spider);
            ctx.assertTrue(pose!=null && pose.tilt==90 && t.rider.getVehicle()==t.spider,"Piloto na curva");
            ctx.assertTrue(ctx.getWorld().isSpaceEmpty(t.spider,t.spider.getBoundingBox().contract(.001))
                && ctx.getWorld().isSpaceEmpty(t.rider,t.rider.getBoundingBox().contract(.001)),"Colisão na curva");
            if(Math.abs(MathHelper.wrapDegrees(pose.yaw-goal.asRotation()))<.01) {
                ctx.assertTrue(t.step(0,1,false),"Sem apoio após a curva");
                ctx.complete();
                return;
            }
        }
        ctx.assertTrue(false,"Não completou a curva "+goal+" em "+t.spider.getPos());
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void spiderContactAndRelease(TestContext ctx) {
        var t=new ClimbTrial(ctx);
        for(int y=2;y<=5;y++)ctx.setBlockState(3,y,5,Blocks.STONE_SLAB);
        ctx.assertTrue(!t.step(0,1,false),"Laje tratada como parede inteira");
        for(int y=2;y<=5;y++)ctx.setBlockState(3,y,5,Blocks.STONE);
        t.ascend(ctx);
        for(int i=0;i<3;i++)ctx.assertTrue(t.step(0,0,true) && WallPose.get(t.spider)!=null,"Salto repetido ao segurar");
        t.step(0,0,false);
        t.step(0,0,true);
        ctx.assertTrue(WallPose.get(t.spider)==null && t.spider.getVelocity().z<0,"Não soltou ao toque duplo");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void spiderLosesSupport(TestContext ctx) {
        var t=new ClimbTrial(ctx);
        for(int y=2;y<=5;y++)ctx.setBlockState(3,y,5,Blocks.STONE);
        t.ascend(ctx);
        for(int y=2;y<=5;y++)ctx.setBlockState(3,y,5,Blocks.AIR);
        ctx.assertTrue(!t.step(0,1,false) && WallPose.get(t.spider)==null,"Escalou no ar");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void spiderWaterBreaksGrip(TestContext ctx) {
        var t=new ClimbTrial(ctx);
        for(int y=2;y<=5;y++)ctx.setBlockState(3,y,5,Blocks.STONE);
        t.ascend(ctx);
        for(int y=2;y<=4;y++)ctx.setBlockState(3,y,4,Blocks.WATER);
        t.spider.baseTick();
        ctx.assertTrue(t.spider.isTouchingWater(),"Preparação da água");
        ctx.assertTrue(!t.step(0,1,false) && WallPose.get(t.spider)==null,"Continuou preso na água");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void spiderBackOverEdge(TestContext ctx) {
        floor(ctx);
        var spider = ctx.spawnEntity(EntityType.SPIDER, 3, 2, 3);
        spider.setHealth(4);
        var p = player(ctx, spider);
        complete(ctx, p, spider);
        spider.setAttached(PROGRESS, new Progress(1, 5, List.of()));
        p.setSneaking(false);
        hand(p, Items.SADDLE);
        use(p, spider);
        use(p, spider);
        ctx.assertTrue(p.getVehicle() == spider, "Falha ao montar na aranha");

        var edge = ctx.getAbsolutePos(new BlockPos(3, 4, 4));
        spider.setPosition(edge.getX() + .5, edge.getY(), edge.getZ() + .15);
        spider.updatePassengerPosition(p);
        for (int x = 2; x <= 4; x++) for (int y = 2; y <= 3; y++)
            ctx.setBlockState(x, y, 4, Blocks.STONE);
        for (boolean forward : new boolean[]{false, true}) {
            spider.setPosition(edge.getX() + .5, edge.getY(), edge.getZ() + .15);
            spider.setVelocity(Vec3d.ZERO);
            spider.setOnGround(true);
            spider.setYaw(forward ? 180 : 0);
            p.setYaw(spider.getYaw());
            spider.updatePassengerPosition(p);
            // O controlador recebe intenções locais e colide com os blocos reais da estrutura.
            var controller = new SpiderClimb();
            var input = new Steering();
            for (int t = 0; t < 15; t++) {
                input.sample(t, 0, t < 12 ? (forward ? 1 : -1) : 0, false);
                input.advance(t);
                double y = spider.getY();
                ctx.assertTrue(controller.update(spider, p, input, t), "Perdeu o apoio na borda");
                spider.move(MovementType.SELF, spider.getVelocity());
                spider.updatePassengerPosition(p);
                ctx.assertTrue(y - spider.getY() <= (t < 12 ? .161 : .0001), "Queda ou deslizamento");
            }
            WallPose pose = WallPose.get(spider);
            ctx.assertTrue(pose != null && pose.tilt == (forward ? -90 : 90)
                && spider.getBoundingBox().maxZ <= edge.getZ() && spider.getY() < edge.getY() - .3,
                "Não retomou a parede pelo topo");
            WallPose.clear(spider);
        }
        p.stopRiding();
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void vanillaSaddles(TestContext ctx) {
        for(var type:List.of(EntityType.PIG,EntityType.STRIDER,EntityType.HORSE)) {
            MobEntity m=ctx.spawnEntity(type,2,2,2);
            var p=player(ctx,m);
            if(m instanceof AbstractHorseEntity horse) horse.setTame(true);
            else complete(ctx,p,m);
            p.setSneaking(false);
            hand(p,Items.SADDLE);
            ctx.assertTrue(use(p,m)==ActionResult.PASS && GroundSeat.forType(type)==null,"Sela interceptada "+type);
            var nativeSeat=(Saddleable)m;
            nativeSeat.saddle(p.getMainHandStack(),null);
            ctx.assertTrue(nativeSeat.isSaddled() && !GroundMounts.saddled(m),"Sela nativa "+type);
            ctx.assertTrue(p.startRiding(m) && !GroundMounts.drive(m),"Piloto nativo "+type);
            p.stopRiding(); m.discard();
        }
        ctx.complete();
    }
}
