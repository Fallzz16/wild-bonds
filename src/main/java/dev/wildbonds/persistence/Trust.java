package dev.wildbonds.persistence;

import com.mojang.serialization.*;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.*;
import static dev.wildbonds.persistence.BondRules.Rule;

/** Tempo em ticks do mundo. Só a amostragem de convivência aumenta o tempo ativo. */
public record Trust(UUID player, int active, int offers, long next, long calmUntil, long last, long resistedUntil) {
    private static final Codec<Long> TIME = Codec.LONG.validate(t->t>=0 ? DataResult.success(t) : DataResult.error(()->"Tempo negativo"));
    static final Codec<Trust> CODEC = RecordCodecBuilder.create(i -> i.group(
            BondRecord.ID.fieldOf("player").forGetter(Trust::player),
            Codec.intRange(0,1200000).fieldOf("active").forGetter(Trust::active),
            Codec.intRange(0,200).fieldOf("offers").forGetter(Trust::offers),
            TIME.fieldOf("next").forGetter(Trust::next),
            TIME.fieldOf("calm_until").forGetter(Trust::calmUntil),
            TIME.fieldOf("last").forGetter(Trust::last),
            TIME.fieldOf("resist_until").forGetter(Trust::resistedUntil)
    ).apply(i,Trust::new));
    static Trust start(UUID id, long now) { return new Trust(id,0,0,0,0,now,0); }
    int score(Rule r) {
        return Math.min(60,active*60/r.ticks()) + Math.min(40,offers*40/r.gifts());
    }
    String phase(Rule r) {
        int s=score(r);
        return s==0 ? "wild" : s<20 ? "wary" : s<60 ? "close" : s<100 ? "used" : "ready";
    }
    boolean calming(long now) { return calmUntil>now && resistedUntil<=now; }
    boolean expired(long now) { return now-last>7L*24000; }
    boolean canOffer(Rule r,long now) {
        return now>=next && now>=resistedUntil && (offers<r.gifts() || r.hostile() && calmUntil-now<=r.cooldown());
    }
    Trust gift(Rule r,long now) {
        if (!canOffer(r,now)) return this;
        return new Trust(player,active,Math.min(r.gifts(),offers+1),now+r.cooldown(),
            r.hostile()?now+r.calm():0,now,0);
    }
    Trust visit(Rule r,long now) {
        if (now-last<20 || offers==0 || now<resistedUntil || expired(now) || (r.hostile() && !calming(now))) return this;
        return new Trust(player,Math.min(r.ticks(),active+20),offers,next,calmUntil,now,resistedUntil);
    }
    Trust fail(long now) {
        if (resistedUntil>now) return this;
        return new Trust(player,Math.max(0,active-1200),Math.max(0,offers-1),now+200,0,now,now+200);
    }
    public record Book(int schema,List<Trust> entries) {
        public static final Book EMPTY = new Book(1,List.of());
        static final Codec<Book> CODEC = RecordCodecBuilder.<Book>create(i -> i.group(
            Codec.intRange(1,1).fieldOf("schema").forGetter(Book::schema),
            Trust.CODEC.listOf(0,8).fieldOf("entries").forGetter(Book::entries)
        ).apply(i,Book::new)).validate(b -> b.entries.stream().map(Trust::player).distinct().count()==b.entries.size()
                ? DataResult.success(b) : DataResult.error(()->"Candidato repetido"));
        public Book { entries=List.copyOf(entries); }
        Trust get(UUID id,long now) {
            for(var t:entries) if(t.player.equals(id) && !t.expired(now)) return t;
            return Trust.start(id,now);
        }
        boolean hasSpace(UUID id,int limit,long now) {
            int used=0;
            for(var t:entries) if(!t.expired(now)) {
                if(t.player.equals(id)) return true;
                used++;
            }
            return used<limit;
        }
        Book with(Trust entry,long now) {
            var list=new ArrayList<Trust>();
            for (var t:entries) if(!t.player.equals(entry.player) && !t.expired(now)) list.add(t);
            list.add(entry);
            if(list.size()>8) throw new IllegalStateException("Limite de candidatos");
            return new Book(1,list);
        }
    }
}
