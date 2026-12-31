package dev.wildbonds.mount;

import dev.wildbonds.persistence.Lineages;
import dev.wildbonds.persistence.Mutation;
import net.minecraft.entity.mob.MobEntity;

/** Shared construction measurements. The rider attachment sits below the rendered hip. */
public final class BackSupport {
    private BackSupport(){}
    private static class Frames {
        static final HeritageFrame[] ALL=java.util.Arrays.stream(Mutation.values()).map(form->{
            var line=Lineages.expanded(form.id);
            return line==null?null:new HeritageFrame(line.a(),line.b(),false);
        }).toArray(HeritageFrame[]::new);
    }
    public static HeritageFrame frame(MobEntity mob){
        Mutation form=Mutation.of(mob);
        return form==null || mob.isBaby()?null:Frames.ALL[form.ordinal()];
    }
    public static double level(MobEntity mob,double fallback){
        var shape=frame(mob);
        if(shape==null)return fallback;
        double pixel=shape.meshScale(mob.getType().getHeight())*mob.getScale()/16.;
        // The vanilla player anchor is 0.60 above the soles. A low shell
        // needs room for the compression at the end of the mounting arc.
        double level=shape.cushion()*pixel-.085;
        return shape.swimmer?Math.max(.66,level):level;
    }
    public static float halfWidth(MobEntity mob,HeritageFrame shape){
        return shape.width*.5f*shape.meshScale(mob.getType().getHeight())*mob.getScale();
    }
}
