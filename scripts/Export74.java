package dev.wildbonds.client;

import java.io.*;

public class Export74 {
    public static void main(String[] args) throws Exception {
        var in=new BufferedReader(new InputStreamReader(System.in));
        for(String row;(row=in.readLine())!=null;){
            var id=row.split(" ");
            var atlas=new HeritageShape.Atlas();
            new HeritageShape(id[1],id[2],false,atlas);
            new HeritageShape(id[1],id[2],true,atlas);
            var result=new StringBuilder(id[0]);
            atlas.slots.forEach((r,uv)->result.append(" ").append(r.group()).append(",").append(r.color())
                .append(",").append(r.w()).append(",").append(r.h()).append(",").append(r.d())
                .append(",").append(uv.u()).append(",").append(uv.v()));
            System.out.println(result);
        }
    }
}
