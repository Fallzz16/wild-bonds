package dev.wildbonds.persistence;

import com.mojang.serialization.*;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.*;

public record Progress(int version, int friendship, List<UUID> carers) {
    static final Progress INITIAL=new Progress(1,1,List.of());
    public Progress { carers=List.copyOf(carers); }
    static final Codec<Progress> CODEC=RecordCodecBuilder.create(i->i.group(
        Codec.intRange(1,1).fieldOf("version").forGetter(Progress::version),
        Codec.intRange(1,20).fieldOf("friendship").forGetter(Progress::friendship),
        BondRecord.ID.listOf(0,16).fieldOf("carers").forGetter(Progress::carers)
    ).apply(i,Progress::new));
    Progress care(UUID id,boolean grant) {
        var next=new LinkedHashSet<>(carers);
        if(grant) next.add(id); else next.remove(id);
        if(next.size()>16) return this;
        return new Progress(version,friendship,List.copyOf(next));
    }
}
