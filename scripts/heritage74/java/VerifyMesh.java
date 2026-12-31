package dev.wildbonds.client;
import dev.wildbonds.persistence.Lineages;
public class VerifyMesh {
    public static void run(){
        int n=0;
        var rm=net.minecraft.client.MinecraftClient.getInstance().getResourceManager();
        for(var pair:Lineages.ALL) if(pair.expanded()){
            var texture=net.minecraft.util.Identifier.of("wildbonds","textures/entity/mutations/"+pair.id()+".png");
            if(rm.getResource(texture).isEmpty())throw new AssertionError(pair.id());
            for(boolean cub:new boolean[]{false,true}){
                var b=HeritagePose.mesh(pair,cub);
                for(String part:java.util.List.of("head","body","eyes","iris","hind","fore"))
                    if(!b.parts.hasChild(part))throw new AssertionError(pair.id()+" "+part);
                if(b.web&&!b.parts.hasChild("knee") || b.water&&!b.parts.hasChild("fin") || b.air&&!b.parts.hasChild("wing"))
                    throw new AssertionError(pair.id());
                EyeCheck.test(b,pair.id());
                n++;
            }
        }
        if(n!=920) throw new AssertionError(n);
        EyeCheck.report();
        System.out.println("GALLERY PASS "+n);
    }
}