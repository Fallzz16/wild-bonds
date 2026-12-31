#version 150
#moj_import <light.glsl>
#moj_import <fog.glsl>

uniform mat4 ModelViewMat, ProjMat;
uniform vec3 Light0_Direction, Light1_Direction;
uniform sampler2D Sampler1, Sampler2;
uniform int FogShape;
in vec3 Position, Normal;
in vec4 Color;
in vec2 UV0;
in ivec2 UV1, UV2;
out vec2 uv;
out vec4 lit, flash, sky;
out float distanceToCamera;
flat out float hue;

void main(){
    gl_Position = ProjMat * (ModelViewMat * vec4(Position,1.0));
    uv = UV0;
    distanceToCamera = fog_distance(Position,FogShape);
    lit = minecraft_mix_light(Light0_Direction,Light1_Direction,Normal,Color);
    sky = texelFetch(Sampler2,UV2 / 16,0);
    flash = texelFetch(Sampler1,ivec2(UV1.x & 15,UV1.y),0);
    hue = float(UV1.x >> 4) / 60.0;
}
