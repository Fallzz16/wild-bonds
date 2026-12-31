package dev.wildbonds.persistence;

import java.util.*;
import net.fabricmc.fabric.api.event.lifecycle.v1.*;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.block.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.nbt.*;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.registry.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.*;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;

public final class Atlas extends PersistentState {
    public static final String[] IDS={"atlas","manual","bestiario","genetica","compendio","montarias","diario","primordiais","manejo","lupa","lente","bussola","certificado","pena","ovoscopio","regua","estojo","marcador","prancheta","bancada"};
    public static final String[] NAMES={"Atlas de Wild Bonds","Manual do Naturalista","Bestiário","Tratado de Genética","Compêndio do Criador","Montaria e Combate","Diário de Campo","Criaturas Primordiais","Construção e Manejo","Lupa do Naturalista","Lente Genética","Bússola de Vínculo","Certificado de Linhagem","Pena de Campo","Ovoscópio","Régua do Criador","Estojo do Naturalista","Marcador de Página","Prancheta de Manejo","Bancada do Naturalista"};
    public static final Item[] ITEMS=new Item[IDS.length];
    private static final net.fabricmc.fabric.api.attachment.v1.AttachmentType<Boolean> COMPANION=
        net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry.<Boolean>builder()
            .syncWith(net.minecraft.network.codec.PacketCodecs.BOOL,net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate.all())
            .buildAndRegister(Identifier.of("wildbonds","named_companion"));
    static void markCompanion(MobEntity m){if(!m.hasAttached(COMPANION))m.setAttached(COMPANION,true);}
    public static boolean companion(MobEntity m){return m.hasAttached(COMPANION);}
    private static Identifier key(String id){return Identifier.of("wildbonds",id);}
    public record Query(int page,String key,String value) implements CustomPayload{
        public static final Id<Query> ID=new Id<>(Atlas.key("atlas_request"));
        static final PacketCodec<RegistryByteBuf,Query> CODEC=PacketCodec.ofStatic((b,q)->{
            b.writeVarInt(q.page);b.writeString(q.key,80);b.writeString(q.value,240);
        },b->new Query(b.readVarInt(),b.readString(80),b.readString(240)));
        public Id<Query> getId(){return ID;}
    }
    public record Data(NbtCompound n) implements CustomPayload{
        public static final Id<Data> ID=new Id<>(key("atlas_page"));
        static final PacketCodec<RegistryByteBuf,Data> CODEC=PacketCodec.ofStatic((b,q)->b.writeNbt(q.n),b->new Data(Objects.requireNonNull(b.readNbt())));
        public Id<Data> getId(){return ID;}
    }
    private static final Type<Atlas> TYPE=new Type<>(Atlas::new,(n,r)->new Atlas(n),null);
    private final NbtCompound root;
    private Atlas(){this(new NbtCompound());}
    private Atlas(NbtCompound n){root=n;}
    @Override public NbtCompound writeNbt(NbtCompound n,RegistryWrapper.WrapperLookup r){return n.copyFrom(root);}
    private static Atlas of(ServerWorld w){return w.getServer().getOverworld().getPersistentStateManager().getOrCreate(TYPE,"wildbonds_atlas");}
    private NbtCompound journal(UUID owner){
        String k="p"+owner;
        if(!root.contains(k))root.put(k,new NbtCompound());
        return root.getCompound(k);
    }
    private static NbtCompound details(MobEntity m){
        var n=Genome.archive(m);
        CompanionLife.describe(m,n);
        String form=Powers.form(m);
        n.putString("form",form==null?Bonds.species(m):form);
        n.putString("sex",Family.sex(m));
        n.putBoolean("natural",Family.natural(m));
        n.putBoolean("baby",Family.young(m)||m.isBaby());
        var data=m.getAttachedOrElse(Family.DATA,new NbtCompound());
        n.putInt("grow",data.getInt("grow"));
        n.putInt("duration",data.getInt("duration"));
        n.putInt("pattern",data.getInt("pattern"));
        if(Breeding.hybrid(m)||Family.normal(m))n.putString("care",Breeding.summary(m,data));
        var gear=new StringJoiner(", ");
        for(var s:m.getArmorItems())if(!s.isEmpty())gear.add(s.getName().getString());
        if(GroundMounts.saddled(m)||m instanceof net.minecraft.entity.Saddleable s && s.isSaddled())gear.add("Sela");
        var plating=MountArmor.actual(m);
        if(plating!=null)gear.add(plating.getName().getString());
        n.putInt("used",MountCargo.occupied(m));
        n.putInt("slots",Mutation.of(m)==Mutation.EREMITA?54:MountCargo.capacity(Bonds.species(m)));
        n.putString("gear",gear.toString());
        n.putInt("armor",m.getArmor());n.putInt("modelId",m.getId());
        return n;
    }
    static void event(MobEntity m,String message){
        if(m.getWorld() instanceof ServerWorld w)event(m,m.getAttached(RECORD),message,w);
    }
    private static void event(MobEntity m,BondRecord r,String message,ServerWorld w){
        if(r==null)return;
        var a=of(w);
        var log=a.journal(r.ownerId());
        var history=log.getList("history",8);
        String name=m.getName().getString();
        if(name.length()>64)name=name.substring(0,64);
        history.add(0,NbtString.of("Dia "+(w.getTime()/24000+1)+" • "+name+" • "+message));
        while(history.size()>64)history.removeLast();
        log.put("history",history);a.markDirty();
        var player=w.getServer().getPlayerManager().getPlayer(r.ownerId());
        if(player!=null&&ServerPlayNetworking.canSend(player,Data.ID)){
            var note=new NbtCompound();note.putString("title",message);note.putString("animal",name);
            ServerPlayNetworking.send(player,new Data(note));
        }
    }
    static void remember(MobEntity m,BondRecord r){
        if(!(m.getWorld() instanceof ServerWorld w)||r==null)return;
        var store=of(w);
        var n=details(m);
        store.root.put("m"+r.creatureId(),n);
        var log=store.journal(r.ownerId());
        String id=n.getString("form");
        log.putInt("d."+id,Math.max(log.getInt("d."+id),n.getInt("gen")>1?4:3));
        String date="since."+r.creatureId();
        if(!log.contains(date)){
            log.putLong(date,w.getTime());
            boolean baby=n.getBoolean("baby");
            if(baby&&n.getCompound("life").contains("birth")){
                var births=log.getList("births",8);
                var tree=n.getCompound("tree");
                String family=tree.contains("a")?" • "+tree.getString("a")+" × "+tree.getString("b"):"";
                String animal=m.getName().getString();
                births.add(0,NbtString.of("Dia "+(w.getTime()/24000+1)+" • "+animal.substring(0,Math.min(48,animal.length()))+
                    " • G"+n.getInt("gen")+family+(n.getCompound("life").getBoolean("twin")?" • gêmeos":"")));
                while(births.size()>48)births.removeLast();
                log.put("births",births);
            }
            event(m,r,baby?"Filhote registrado":"Vínculo registrado",w);
            var owner=w.getServer().getPlayerManager().getPlayer(r.ownerId());
            if(owner!=null){
                var message=baby?" nasceu na sua família.":" agora confia em você.";
                owner.sendMessage(Text.empty().append(m.getName()).append(message),false);
                m.playSound(net.minecraft.sound.SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME,.43f,baby?1.4f:1.05f);
            }
        }
        store.markDirty();
    }
    public static final int VOLUMES=8;
    public static boolean learned(NbtCompound journal,int volume){
        return volume>=0&&volume<=VOLUMES&&journal.getBoolean("book."+IDS[volume]);
    }
    // Apenas o resultado real de fabricação ou o uso do item pelo servidor registra o livro.
    private static void learn(ServerPlayerEntity player,int volume){
        if(volume<0||volume>VOLUMES||player.isSpectator())return;
        var store=of(player.getServerWorld());
        var log=store.journal(player.getUuid());
        if(learned(log,volume))return;
        log.putBoolean("book."+IDS[volume],true);
        store.markDirty();
        player.sendMessage(Text.literal("Biblioteca • "+NAMES[volume]+" registrado"),true);
    }
    public static final net.fabricmc.fabric.api.attachment.v1.AttachmentType<Long> READING=
        net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry.<Long>builder()
            .syncWith(net.minecraft.network.codec.PacketCodecs.VAR_LONG,net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate.all())
            .buildAndRegister(key("reading_board"));
    public static final Item LEDGER=new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE)){
        @Override public TypedActionResult<ItemStack> use(World w,PlayerEntity user,Hand hand){
            if(user instanceof ServerPlayerEntity p&&!p.isSpectator())open(p,new Query(18,"ledger",""),null);
            return TypedActionResult.success(user.getStackInHand(hand),w.isClient);
        }
    };
    private static void useItem(ServerPlayerEntity player,int page,Entity target){
        if(page>=9 && page<=18){
            if(target==null)target=CompanionOrders.visibleTarget(player);
            if(target!=null && !player.canInteractWithEntity(target,1))return;
            if(target!=null && (Family.pose(target)&Family.EGG)!=0){
                var egg=target.getAttachedOrThrow(Family.DATA);
                var baby=egg.getCompound("egg");
                player.sendMessage(Text.literal(Lineages.offspring(baby)+" • "+baby.getInt("hatch")/20+" s • "+egg.getString("status")),false);
                return;
            }
            if(!(target instanceof MobEntity)||!player.canSee(target)){
                player.sendMessage(Text.literal("Aponte a prancheta para um animal próximo."),true);return;
            }
            page=18;
        }
        learn(player,page);
        open(player,new Query(page,page<=VOLUMES?"volume":"",""),target);
    }
    private static final Map<ServerPlayerEntity,Integer> recent=new WeakHashMap<>();
    static void register(){
        LedgerRecipe.register();
        Registry.register(Registries.ITEM,key("prancheta_atualizada"),LEDGER);
        NestPlan.register();
        PayloadTypeRegistry.playC2S().register(Query.ID,Query.CODEC);
        PayloadTypeRegistry.playS2C().register(Data.ID,Data.CODEC);
        ServerPlayConnectionEvents.JOIN.register((handler,sender,server)->{
            if(ServerPlayNetworking.canSend(handler.player,Data.ID)){
                var n=new NbtCompound();
                n.putString("pace",BreedingPace.server().name());
                ServerPlayNetworking.send(handler.player,new Data(n));
            }
        });
        ServerPlayNetworking.registerGlobalReceiver(Query.ID,(q,ctx)->{
            var p=ctx.player();
            if(q.page<0||q.page>=ITEMS.length)return;
            if(q.page==18&&q.key.equals("lower")){
                if(p.hasAttached(READING))p.setAttached(READING,-1-p.getWorld().getTime());
                return;
            }
            if(Objects.equals(recent.put(p,p.age),p.age))return;
            if(q.key.equals("mounted")){
                if(p.getVehicle() instanceof MobEntity m&&m.hasAttached(RECORD)&&m.getAttachedOrThrow(RECORD).ownerId().equals(p.getUuid())){
                    var state=new NbtCompound();
                    state.putInt("mount",m.getId());
                    state.putInt("level",MountCargo.level(m));
                    state.putInt("used",MountCargo.occupied(m));
                    state.putInt("capacity",Mutation.of(m)==Mutation.EREMITA?54:MountCargo.capacity(Bonds.species(m)));
                    ServerPlayNetworking.send(p,new Data(state));
                }
                return;
            }
            if(q.key.equals("carry")){
                if(p.isSpectator()||!p.isAlive())return;
                if(Family.carrying(p)!=null)Nursery.putDown(p,false);
                else{
                    var child=CompanionOrders.visibleTarget(p);
                    if(child!=null&&Family.young(child)&&p.canInteractWithEntity(child,0)&&p.getMainHandStack().isEmpty())
                        Nursery.child(p,child,ItemStack.EMPTY);
                    else p.sendMessage(Text.literal("Aproxime-se do filhote com a mão vazia."),true);
                }
                return;
            }
            if(q.key.equals("talent")){Physique.learn(p,q.value);return;}
            if(q.key.equals("rescue")){CompanionOrders.rescue(p,q.value);return;}
            if(q.key.equals("seen")){
                var m=CompanionOrders.visibleTarget(p);
                if(m!=null&&Powers.form(m)!=null){
                    var a=of(p.getServerWorld());
                    var log=a.journal(p.getUuid());
                    String id="d."+Powers.form(m);
                    if(!log.contains(id)){log.putInt(id,1);a.markDirty();}
                }
                return;
            }
            if(!q.key.equals("ledger"))open(p,q,null);
        });
        ServerEntityEvents.ENTITY_UNLOAD.register((e,w)->{
            if(e instanceof MobEntity m && m.hasAttached(RECORD)){
                var r=m.getAttached(RECORD);
                if(m.isDead()){var a=of(w);a.root.remove("m"+r.creatureId());a.markDirty();}
                else if(WorldBondIndex.of(w).matches(m,r))remember(m,r);
            }
        });
        for(int i=0;i<19;i++){
            int page=i;
            ITEMS[i]=Registry.register(Registries.ITEM,key(IDS[i]),new Item(new Item.Settings().maxCount(1)){
                @Override public void onCraftByPlayer(ItemStack stack,World world,PlayerEntity user){
                    super.onCraftByPlayer(stack,world,user);
                    if(user instanceof ServerPlayerEntity p)learn(p,page);
                }
                @Override public TypedActionResult<ItemStack> use(World w,PlayerEntity user,Hand hand){
                    if(user instanceof ServerPlayerEntity p){
                        if(page==16&&p.isSneaking())store(p,hand);
                        else useItem(p,page,null);
                    }
                    return TypedActionResult.success(user.getStackInHand(hand),w.isClient);
                }
            });
        }
        var table=Registry.register(Registries.BLOCK,key(IDS[19]),new Block(AbstractBlock.Settings.copy(Blocks.CARTOGRAPHY_TABLE).nonOpaque()){
            @Override protected ActionResult onUse(BlockState state,World w,BlockPos pos,PlayerEntity player,BlockHitResult hit){
                if(player instanceof ServerPlayerEntity p){
                    w.playSound(null,pos,net.minecraft.sound.SoundEvents.ITEM_BOOK_PAGE_TURN,net.minecraft.sound.SoundCategory.BLOCKS,.65f,.96f);
                    if(p.isSneaking())p.openHandledScreen(new net.minecraft.screen.SimpleNamedScreenHandlerFactory(
                        (sync,inv,user)->new net.minecraft.screen.CraftingScreenHandler(sync,inv,net.minecraft.screen.ScreenHandlerContext.create(w,pos)){
                            @Override public boolean canUse(PlayerEntity who){return w.getBlockState(pos).isOf(state.getBlock())&&who.canInteractWithBlockAt(pos,4.0);}
                        },Text.literal(NAMES[19])));
                    else open(p,new Query(19,"",""),null);
                }
                return ActionResult.SUCCESS;
            }
        });
        ITEMS[19]=Registry.register(Registries.ITEM,key(IDS[19]),new BlockItem(table,new Item.Settings()));
        UseEntityCallback.EVENT.register((player,w,h,e,hit)->{
            if(player.getStackInHand(h).isOf(LEDGER)&&!player.isSpectator()){
                if(player instanceof ServerPlayerEntity p)open(p,new Query(18,"ledger",""),e);
                return ActionResult.SUCCESS;
            }
            int i=Arrays.asList(ITEMS).indexOf(player.getStackInHand(h).getItem());
            if(i<0||i==19||player.isSpectator())return ActionResult.PASS;
            if(player instanceof ServerPlayerEntity p)useItem(p,i,e);
            return ActionResult.SUCCESS;
        });
    }
    private static void store(ServerPlayerEntity p,Hand hand){
        var bag=p.getStackInHand(hand);
        Hand other=hand==Hand.MAIN_HAND?Hand.OFF_HAND:Hand.MAIN_HAND;
        var tool=p.getStackInHand(other);
        var type=net.minecraft.component.DataComponentTypes.CONTAINER;
        var list=new ArrayList<>(bag.getOrDefault(type,net.minecraft.component.type.ContainerComponent.DEFAULT).stream().filter(s->!s.isEmpty()).toList());
        int i=Arrays.asList(ITEMS).indexOf(tool.getItem());
        if(tool.isEmpty()&&!list.isEmpty())p.setStackInHand(other,list.removeLast());
        else if(i>=0&&i<19&&i!=16&&list.size()<18)list.add(tool.split(1));
        else {p.sendMessage(Text.literal("Segure o instrumento na outra mão. Mão vazia retira o último."),true);return;}
        bag.set(type,net.minecraft.component.type.ContainerComponent.fromStacks(list));
        p.sendMessage(Text.literal("Estojo • "+list.size()+" / 18"),true);
    }
    private static void open(ServerPlayerEntity p,Query q,Entity clicked){
        if(!ServerPlayNetworking.canSend(p,Data.ID))return;
        var w=p.getServerWorld();
        var store=of(w);
        var log=store.journal(p.getUuid());
        var out=new NbtCompound();
        boolean volume=q.page>0&&q.page<=VOLUMES&&q.key.equals("volume");
        out.putBoolean("volume",volume);
        out.putInt("page",q.page);
        boolean ledger=q.page==18&&q.key.equals("ledger")&&p.isHolding(LEDGER);
        boolean board=ledger||q.page==18&&clicked instanceof MobEntity&&p.canInteractWithEntity(clicked,1);
        out.putBoolean("ledger",ledger);
        out.putBoolean("board",board);
        if(!learned(log,0)&&!board){
            // A oficina só recebe o acervo. Atalhos, bancada e instrumentos não abrem o Atlas.
            var shelf=new NbtCompound();
            for(int i=1;i<=VOLUMES;i++)if(learned(log,i))shelf.putBoolean("book."+IDS[i],true);
            if(learned(log,6)){
                if(log.contains("history"))shelf.put("history",log.getList("history",8).copy());
                if(log.contains("births"))shelf.put("births",log.getList("births",8).copy());
            }
            out.put("log",shelf);
            if(!volume&&q.page<=VOLUMES)out.putInt("page",0);
            ServerPlayNetworking.send(p,new Data(out));
            return;
        }
        out.putLong("now",w.getTime());
        Entity focus=clicked!=null?clicked:Family.carrying(p)!=null?Family.carrying(p):p.getVehicle() instanceof MobEntity?p.getVehicle():CompanionOrders.visibleTarget(p);
        if(focus instanceof MobEntity m){
            String id=Powers.form(m);
            if(id==null)id=Bonds.species(m);
            out.putString("focus",id);
            out.putString("target",m.getUuidAsString());
            if(!id.isBlank()&&log.getInt("d."+id)<2){
                log.putInt("d."+id,2);store.markDirty();out.putBoolean("discovery",true);
            }
        }
        if(focus!=null && (Family.pose(focus)&Family.EGG)!=0){
            var egg=focus.getAttachedOrThrow(Family.DATA);
            var baby=egg.getCompound("egg");
            out.putString("egg",Lineages.offspring(baby)+" • "+baby.getInt("hatch")/20+" s • "+egg.getString("status"));
        }
        var rows=new NbtList();
        boolean allowed=Lineages.byId(q.key)!=null||q.key.equals("ferrabras");
        Set<String> owned=new HashSet<>();
        for(var entry:WorldBondIndex.of(w).owned(p.getUuid())){
            if(board&&!ledger&&!entry.entity().equals(clicked.getUuid()))continue;
            var r=entry.record();
            String k=r.creatureId().toString();
            owned.add(k);
            if(k.equals(q.key))allowed=true;
            var world=w.getServer().getWorld(RegistryKey.of(RegistryKeys.WORLD,Identifier.of(entry.dimension())));
            var live=world==null?null:world.getEntity(entry.entity());
            var n=store.root.getCompound("m"+k).copy();
            if(live instanceof MobEntity mob && WorldBondIndex.of(w).matches(mob,r)){
                WorldBondIndex.of(w).update(mob,r,false);
                entry=WorldBondIndex.Entry.snapshot(mob,r,false);
                n=details(mob);
                if(!n.equals(store.root.getCompound("m"+k))||!log.contains("since."+k))remember(mob,r);
                n.putBoolean("live",true);

            }
            n.putString("key",k);n.putString("entity",entry.entity().toString());
            n.putString("base",entry.type());
            n.putString("name",entry.name().length()>80?entry.name().substring(0,80):entry.name());
            n.putString("dim",entry.dimension());n.putLong("pos",entry.position());
            n.putLong("seen",entry.seen());n.putFloat("hp",entry.health());n.putFloat("max",entry.max());
            n.putInt("level",entry.level());rows.add(n);
        }
        if(board && !ledger && clicked instanceof MobEntity m && rows.stream().noneMatch(row->((NbtCompound)row).getString("entity").equals(m.getUuidAsString()))){
            // Só o retrato e as informações do espécime visível. Nenhuma permissão de manejo é concedida.
            var n=details(m);
            n.putString("key","view_"+m.getId());n.putString("entity",m.getUuidAsString());
            n.putString("name",m.getName().getString());n.putBoolean("observed",true);
            n.putBoolean("live",true);n.putBoolean("epicTree",false);
            n.putString("dim",w.getRegistryKey().getValue().toString());n.putLong("pos",m.getBlockPos().asLong());
            n.putFloat("hp",m.getHealth());n.putFloat("max",m.getMaxHealth());
            n.remove("used");n.remove("slots");n.remove("tree");
            var life=n.getCompound("life");
            // Não expor rotas, funis, amigos, anotações ou inventário de outros tutores.
            var visible=new NbtCompound();
            var genes=Physique.genes(m);
            int[] scores=new int[5];
            for(int i=0;i<5;i++)scores[i]=Physique.express(genes[2*i],genes[2*i+1]);
            visible.putIntArray("ability",scores);
            visible.putIntArray("physical",genes);
            var practice=life.getIntArray("practice");
            visible.putIntArray("practice",practice.length==5?practice:new int[5]);
            visible.putFloat("protection",life.getFloat("protection"));
            visible.putFloat("endurance",life.contains("endurance")?life.getFloat("endurance"):1);
            n.put("life",visible);
            rows.add(n);
        }
        if(board){
            var selected=new NbtCompound();
            for(var row:rows){
                String k=((NbtCompound)row).getString("key");
                if(log.contains("since."+k))selected.putLong("since."+k,log.getLong("since."+k));
                if(log.contains("n."+k))selected.putString("n."+k,log.getString("n."+k));
            }
            p.setAttached(READING,1+w.getTime());
            out.put("rows",rows);out.put("log",selected);
            ServerPlayNetworking.send(p,new Data(out));
            return;
        }
        if(allowed&&!q.key.isEmpty()){
            if(q.value.equals("*"))log.putBoolean("f."+q.key,!log.getBoolean("f."+q.key));
            else if(q.value.startsWith("="))log.putString("n."+q.key,q.value.substring(1));
            store.markDirty();
            out.putString("selected",q.key);
        }
        var view=log.copy();
        if(!learned(log,6)){view.remove("history");view.remove("births");}
        for(String key:log.getKeys())if(key.startsWith("since.")||key.startsWith("n.")||key.startsWith("f.")){
            String suffix=key.substring(key.indexOf('.')+1);
            if(suffix.length()==36 && !owned.contains(suffix))view.remove(key);
        }
        out.put("rows",rows);out.put("log",view);
        ServerPlayNetworking.send(p,new Data(out));
    }
    public static MobEntity portrait(World world,String id,NbtCompound row,boolean baby,UUID seed){
        var mutation=Mutation.byId(id);
        var type=mutation!=null?mutation.base:id.equals("aracnogolem")?net.minecraft.entity.EntityType.SPIDER:
            Registries.ENTITY_TYPE.get(Identifier.ofVanilla(id));
        if(!(type.create(world) instanceof MobEntity m))return null;
        m.setUuid(seed);
        if(mutation!=null)mutation.mark(m);
        else if(id.equals("aracnogolem"))IronSpider.mark(m);
        m.setCustomName(null);
        m.setAttached(Family.POSE,(baby?Family.YOUNG:0)|(Math.max(1,row.getInt("pattern"))<<4)|(row.getBoolean("natural")?64:0));
        Genome.preview(m,row.getByteArray("dna"));
        // O renderizador de inventário já compensa a escala do mundo. Use dimensões
        // unitárias na cópia para que o Atlas meça apenas a malha dos épicos.
        if(MarineEpic.byId(id)!=null)Nursery.size(m,1);
        else if(Family.natural(m) && !baby)Nursery.size(m,1);
        else if(baby)Nursery.size(m,.56);
        return m;
    }
}
