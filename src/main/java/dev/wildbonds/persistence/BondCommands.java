package dev.wildbonds.persistence;

import dev.wildbonds.core.WildBonds;
import dev.wildbonds.network.GuideCard;
import net.fabricmc.fabric.api.networking.v1.*;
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
import com.mojang.brigadier.arguments.*;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Formatting;
import static net.minecraft.server.command.CommandManager.*;

final class BondCommands {
    static void register() {
        FieldTips.register();
        PayloadTypeRegistry.playS2C().register(GuideCard.ID,GuideCard.CODEC);
        CommandRegistrationCallback.EVENT.register((d,registries,env)-> {
            var root=literal("vinculos").executes(c->list(c.getSource(),1))
                .then(literal("chamar").executes(c->CompanionOrders.nearby(c.getSource().getPlayerOrThrow(),false)))
            .then(literal("ficar_em_casa").executes(c->CompanionOrders.nearby(c.getSource().getPlayerOrThrow(),true)))
            .then(literal("pescar").executes(c->FarmWork.command(c.getSource().getPlayerOrThrow(),"pescar")))
            .then(literal("pastar").executes(c->FarmWork.command(c.getSource().getPlayerOrThrow(),"pastar")))
            .then(literal("coletar").executes(c->FarmWork.command(c.getSource().getPlayerOrThrow(),"coletar")))
            .then(literal("parar").executes(c->FarmWork.command(c.getSource().getPlayerOrThrow(),"parar")))
            .then(literal("ponto").executes(c->CompanionOrders.route(c.getSource().getPlayerOrThrow(),"ponto")))
            .then(literal("patrulhar").executes(c->CompanionOrders.route(c.getSource().getPlayerOrThrow(),"patrulhar")))
            .then(literal("limpar_rota").executes(c->CompanionOrders.route(c.getSource().getPlayerOrThrow(),"limpar_rota")))
            .then(literal("carinho").executes(c->CompanionLife.interact(c.getSource().getPlayerOrThrow(),false)))
            .then(literal("alimentar").executes(c->CompanionLife.interact(c.getSource().getPlayerOrThrow(),true)))
            .then(literal("ajuda").executes(c->FieldTips.replay(c.getSource().getPlayerOrThrow())))
                .then(literal("dna").executes(c->{
                    var player=c.getSource().getPlayerOrThrow();
                    return Genome.card(player,player.getVehicle() instanceof MobEntity ridden ? ridden : CompanionOrders.visibleTarget(player));
                }))
                .then(literal("ficha").executes(c->inspect(c.getSource().getPlayerOrThrow())))
                .then(literal("guia").executes(c->list(c.getSource(),1))
                    .then(argument("pagina",IntegerArgumentType.integer(1))
                        .executes(c->list(c.getSource(),IntegerArgumentType.getInteger(c,"pagina")))))
                .then(literal("especie").then(argument("id",StringArgumentType.word())
                    .suggests((c,b)->CommandSource.suggestMatching(
                        java.util.stream.Stream.concat(WildBonds.PROFILES.current().profiles().keySet().stream().map(k->k.substring(10)),
                            java.util.stream.Stream.concat(Arrays.stream(Mutation.values()).map(v->v.id),java.util.stream.Stream.of(IronSpider.ID))),b))
                    .executes(c->detail(c.getSource(),StringArgumentType.getString(c,"id")))));
            for(boolean grant:new boolean[]{true,false}) {
                root.then(literal(grant?"autorizar":"revogar").then(argument("jogador",EntityArgumentType.player())
                    .executes(c->care(c.getSource().getPlayerOrThrow(),EntityArgumentType.getPlayer(c,"jogador"),grant))));
            }
            root.then(literal("garupa").executes(c->SharedRide.invite(c.getSource().getPlayerOrThrow(),null))
                .then(argument("jogador",EntityArgumentType.player()).executes(c->
                    SharedRide.invite(c.getSource().getPlayerOrThrow(),EntityArgumentType.getPlayer(c,"jogador")))));
            root.then(literal("trocar").executes(c->SharedRide.swap(c.getSource().getPlayerOrThrow())));
            root.then(literal("transferir").then(argument("jogador",EntityArgumentType.player()).executes(c->
                Family.transfer(c.getSource().getPlayerOrThrow(),EntityArgumentType.getPlayer(c,"jogador")))));
            d.register(root);
            d.register(literal("wildbonds").then(TestSpawns.command()));
        });
    }
    private static int list(ServerCommandSource src,int page) {
        var set=WildBonds.PROFILES.current().profiles();
        var catalog=new ArrayList<>(set.keySet().stream().sorted().toList());
        catalog.add("wildbonds:"+IronSpider.ID);
        for (var mutation:Mutation.values()) catalog.add("wildbonds:"+mutation.id);
        int pages=(catalog.size()+7)/8;
        if(page>pages) {
            src.sendError(Text.literal("Escolha uma página entre 1 e "+pages+"."));
            return 0;
        }
        var entries=catalog.stream().skip((page-1)*8L).limit(8).toList();
        src.sendFeedback(()->Text.translatable("wildbonds.guide",page,pages).formatted(Formatting.GOLD),false);
        for(var key:entries) {
            var profile=set.get(key);
            String id=key.substring(10);
            var title=profile==null?"entity.wildbonds."+id:profile.translationKey();
            var line=Text.literal("  ").append(Text.translatable(title).formatted(profile==null?Formatting.GOLD:Formatting.GREEN))
                .append(Text.literal("  "+id).formatted(Formatting.GRAY))
                .styled(s->s.withClickEvent(new net.minecraft.text.ClickEvent(
                    net.minecraft.text.ClickEvent.Action.RUN_COMMAND,"/vinculos especie "+id)));
            src.sendFeedback(()->line,false);
        }
        return entries.size();
    }
    private static int inspect(ServerPlayerEntity player) {
        var m=player.getVehicle() instanceof MobEntity ridden ? ridden : CompanionOrders.visibleTarget(player);
        if (m==null) { player.sendMessage(Text.translatable("wildbonds.card.aim"),true); return 0; }
        var form=Mutation.of(m);
        return card(player.getCommandSource(),form!=null?form.id:IronSpider.is(m)?IronSpider.ID:Bonds.species(m),m);
    }

    private static int detail(ServerCommandSource src,String id) {
        return card(src,id,null);
    }

    private static int card(ServerCommandSource src,String form,MobEntity m) {
        var mutation=Mutation.byId(form);
        String id=mutation!=null ? Registries.ENTITY_TYPE.getId(mutation.base).getPath()
            : form.equals(IronSpider.ID) ? "spider" : form;
        var profile=WildBonds.PROFILES.current().profiles().get("minecraft:"+id);
        if (profile==null) { src.sendError(Text.translatable("wildbonds.missing")); return 0; }
        var type=Registries.ENTITY_TYPE.get(Identifier.ofVanilla(id));
        boolean mount=dev.wildbonds.mount.GroundSeat.forType(type)!=null
            || Set.of("camel","horse","pig","strider").contains(id);
        var rule=Bonds.rules.species().get(id);
        Text status=rule!=null ? Text.translatable("wildbonds.guide."+id,rule.gifts(),rule.ticks()/20,
            rule.health(),rule.cooldown()/20,rule.calm()/20)
            : Text.translatable("wildbonds.guide."+("camel".equals(id)?"camel":"X".equals(profile.mode())?"excluded":
                BondRules.VANILLA.contains(id)?"vanilla":"planned"));
        var diet=Lineages.diet(id);
        if(diet!=null&&!id.equals("allay")&&!id.equals("donkey")) status=Text.literal("Agache e clique com "+diet.count()+" × ")
            .append(diet.food().getName()).append(" na mão principal. Mão vazia consulta a dieta.");
        Text name=m!=null?m.getName():Text.translatable(id.equals(form)?profile.translationKey():"entity.wildbonds."+form);
        if (diet==null && rule!=null && MountBenefits.cooldown(id,1)>0)
            status=Text.translatable("wildbonds.card.air_gifts",rule.gifts(),Text.translatable("wildbonds.card.food."+id),
                (rule.ticks()+19)/20,(rule.cooldown()+19)/20);
        if (!id.equals(form)) status=Text.translatable("wildbonds.card.mutant",Text.translatable(profile.translationKey()));
        var lineage=Lineages.byId(form);
        if(lineage!=null){
            status=Text.literal("Cruze ").append(Registries.ENTITY_TYPE.get(Identifier.ofVanilla(lineage.a())).getName())
                .append(" com ").append(Registries.ENTITY_TYPE.get(Identifier.ofVanilla(lineage.b())).getName())
                .append(lineage.wet()?". Piscina com pepinos-do-mar.":". Cercado com feno ou musgo.")
                .append(" Dias de gestação, incubação e crescimento — "+BreedingPace.days(BreedingPace.server().lay(lineage.gestation()))+", "+BreedingPace.days(BreedingPace.server().hatch(lineage.incubation()))+" e "+lineage.growth()+".");
            var marine=MarineEpic.byId(form);
            if(marine!=null) status=status.copy().append(" Antes da cruza, dê "+MarineEpic.cost(marine.offering)+" × ")
                .append(marine.offering.getName()).append(" ao golfinho.");
            var variant=Lineages.variant(form);
            if(variant!=null) status=status.copy().append(" Natural — "+variant.name(true)+". Para "+variant.name(false)+", dê "+variant.cost()+" × ")
                .append(variant.gift().getName()).append(" ao ").append(Registries.ENTITY_TYPE.get(Identifier.ofVanilla(variant.parent())).getName())
                .append(" antes da cruza.");
        } else if(mutation==Mutation.FERRABRAS) status=Text.literal("Mecha • não participa de cruzas.");
        if (!(src.getEntity() instanceof ServerPlayerEntity p) || !ServerPlayNetworking.canSend(p,GuideCard.ID)) {
            src.sendFeedback(()->name,false);
            Text description=status;
            src.sendFeedback(()->description,false);
            return 1;
        }
        int level=0;
        boolean shared=id.equals(form) && Set.of("ravager","iron_golem","sniffer").contains(id);
        Text stats=mount ? Text.translatable("wildbonds.card.seat",id.equals("camel") || shared ? 2 : 1,(mutation==Mutation.EREMITA?54:MountCargo.capacity(id)))
            : Text.translatable("wildbonds.card.catalog");
        Text progress=Text.empty();
        if (m!=null) {
            stats=Text.translatable("wildbonds.card.stats",(int)Math.ceil(m.getHealth()),(int)Math.ceil(m.getMaxHealth()),
                m.getArmor(),BondGrowth.label(m));
            long now=p.getWorld().getTime();
            if (MountSkills.owns(p,m)) {
                level=MountCargo.level(m);
                if(mount && !Family.young(m)) stats=stats.copy().append(" • "+MountCargo.occupied(m)+
                    " espaços ocupados");
                long wait=Math.max(0,m.getAttachedOrElse(GroundMounts.TRAIN_AFTER,0L)-now);
                progress=Text.translatable(!mount?"wildbonds.card.bonded":level>=5?"wildbonds.card.max":
                    wait>0?"wildbonds.card.wait":"wildbonds.card.ready",(wait+19)/20);
                if(mount && level<5 && !Family.young(m)) progress=progress.copy().append(" • "+Training.portions(id,level)+"×");
            } else if (rule!=null && !Bonds.bonded(m)) {
                var t=m.getAttachedOrElse(Bonds.TRUST,Trust.Book.EMPTY).get(p.getUuid(),now);
                progress=Text.translatable("wildbonds.card.offer",t.offers(),rule.gifts(),
                    Math.max(0,(rule.ticks()-t.active()+19)/20),Math.max(0,(t.next()-now+19)/20));
            }
        }
        if(m!=null&&Family.young(m)){
            var n=m.getAttached(Family.DATA);
            status=Text.literal("Filhote • clique com a mão vazia para pegar no colo. Shift + clique para soltar.");
            progress=Text.literal(Family.sex(m)+" • "+n.getInt("grow")/20+" s de crescimento restantes • colo +5 min/dia");
        } else if(m!=null && Breeding.hybrid(m) && Bonds.bonded(m)){
            status=Text.literal(Breeding.summary(m,m.getAttachedOrElse(Family.DATA,new net.minecraft.nbt.NbtCompound())));
        } else if(m!=null&&diet!=null&&id.equals(form)){
            var n=m.getAttachedOrElse(Family.DATA,new net.minecraft.nbt.NbtCompound());
            if(n.contains("stun")) progress=Text.literal(Family.sex(m)+" • "+n.getInt("ate")+"/"+Taming.required(n,diet)+" • prazo de "+n.getInt("stun")/20+" s");
            else if(Bonds.bonded(m)) {
                status=Text.literal(Breeding.summary(m,n));
                if(n.contains("pregnant")) {
                    var pair=Lineages.byId(n.getCompound("pregnant").getString("form"));
                    if(pair!=null) status=status.copy().append(pair.wet()?" • prepare uma piscina 5×5×5":" • prepare um cercado 7×7");
                }
            }
            else progress=Text.literal("Após a queda, outro golpe pode matar.");
        }
        if (shared && (m==null || dev.wildbonds.mount.SeatDefinition.Pair.of(m)!=null)) {
            if (m!=null) stats=stats.copy().append(" • "+m.getPassengerList().size()+"/2 lugares");
            if (m==null || MountSkills.owns(p,m)) status=status.copy().append(" • /vinculos garupa Nome"+
                (id.equals("iron_golem")?" • /vinculos trocar":""));
        }
        if(m!=null) status=status.copy().append(" • /vinculos dna");
        ServerPlayNetworking.send(p,new GuideCard(id,form,level,mount && (m==null || !Family.young(m))?(mutation==Mutation.EREMITA?54:MountCargo.capacity(id)):0,name,status,stats,progress));
        return 1;
    }

    private static int care(ServerPlayerEntity player,ServerPlayerEntity other,boolean grant) {
        var w=player.getServerWorld();
        var eye=player.getEyePos();
        var end=eye.add(player.getRotationVec(1).multiply(player.getEntityInteractionRange()));
        var hit=net.minecraft.entity.projectile.ProjectileUtil.raycast(player,eye,end,
            player.getBoundingBox().stretch(end.subtract(eye)).expand(1),
            e->e instanceof MobEntity && e.isAlive(),eye.squaredDistanceTo(end));
        if(hit!=null && hit.getEntity() instanceof MobEntity mob && player!=other && Approach.eligible(w,player,mob)) {
            var r=mob.getAttached(RECORD);
            if(r!=null && r.ownerId().equals(player.getUuid()) && Bonds.consistent(w,mob,r)) {
                var before=mob.getAttachedOrElse(Bonds.PROGRESS,Progress.INITIAL);
                var after=before.care(other.getUuid(),grant);
                if(!before.equals(after)) {
                    mob.setAttached(Bonds.PROGRESS,after);
                    player.sendMessage(Text.translatable(grant?"wildbonds.grant":"wildbonds.revoke",other.getName()),false);
                    return 1;
                }
            }
        }
        player.sendMessage(Text.translatable("wildbonds.care_fail"),false);
        return 0;
    }
}
