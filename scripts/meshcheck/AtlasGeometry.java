package dev.wildbonds.client;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class AtlasGeometry {
    public static void main(String[] args)throws Exception{
        var reader=new BufferedReader(new InputStreamReader(System.in));
        for(String line;(line=reader.readLine())!=null;){
            var v=line.split(" ");
            var atlas=new HeritageShape.Atlas();
            try(var out=Files.newBufferedWriter(Path.of(args[0],v[0]+".json"))){
                out.write("{\n");
                for(boolean young:new boolean[]{false,true}){
                    var shape=new HeritageShape(v[1],v[2],young,atlas);

                    out.write(young?",\n  \"filhote\":[":"  \"adulto\":[");
                    boolean first=true;
                    for(var p:shape.pieces){
                        var slot=p.spot();
                        boolean film=shape.has("bee")&&(p.part().equals("wing")||p.part().equals("rearWing"));
                        boolean lens=p.part().equals("eyes")||p.part().equals("iris");
                        if(!first)out.write(",");
                        first=false;
                        out.write("\n    [\""+p.part()+"\","+slot.u()+","+slot.v()+","+p.w()+","+p.h()+","+p.d()+","
                            +p.x()+","+p.y()+","+p.z()+","+p.pitch()+","+p.yaw()+","+p.roll()+","+p.sx()+","+p.sy()+","+p.sz()+",\""+(film?"membrana":lens?"olho":"cubo")+"\"]");
                    }
                    out.write("\n  ]");
                }
                out.write("\n}\n");
            }
        }
    }
}
