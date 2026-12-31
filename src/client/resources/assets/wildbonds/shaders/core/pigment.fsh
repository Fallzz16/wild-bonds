#version 150
#moj_import <fog.glsl>
uniform sampler2D Sampler0;
uniform vec4 ColorModulator, FogColor;
uniform float FogStart, FogEnd;
in vec2 uv;
in vec4 lit, flash, sky;
in float distanceToCamera;
flat in float hue;
out vec4 fragColor;

// Rotate the hue in six sectors, keeping the original minimum and maximum channels.
vec3 pigment(vec3 c){
    float hi = max(max(c.r,c.g),c.b);
    float lo = min(min(c.r,c.g),c.b);
    float span = hi-lo;
    if (hue==0.0 || span<0.004) return c;
    float angle = hi==c.r ? (c.g-c.b)/span :
        hi==c.g ? 2.0+(c.b-c.r)/span : 4.0+(c.r-c.g)/span;
    vec3 phase = mod(vec3(0.0,4.0,2.0)+angle+hue,6.0);
    return lo + span * clamp(abs(phase-3.0)-1.0,0.0,1.0);
}

void main(){
    vec4 pixel = texture(Sampler0,uv);
    if(pixel.a<0.1) discard;
    // The Atlas passes solid black for undiscovered silhouettes, including the overlay.
    if(all(equal(ColorModulator.rgb,vec3(0.0)))){
        fragColor=vec4(0.0,0.0,0.0,1.0);
        return;
    }
    vec4 shaded = vec4(pigment(pixel.rgb),pixel.a) * lit * ColorModulator;
    shaded.rgb = mix(flash.rgb,shaded.rgb,flash.a);
    fragColor = linear_fog(shaded*sky,distanceToCamera,FogStart,FogEnd,FogColor);
}
