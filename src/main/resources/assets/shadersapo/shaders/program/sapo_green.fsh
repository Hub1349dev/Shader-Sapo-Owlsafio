#version 150

uniform sampler2D DiffuseSampler;
in vec2 texCoord;
in vec2 oneTexel;

out vec4 fragColor;

const vec3 colorDark  = vec3(0.17, 0.35, 0.23);
const vec3 colorMid   = vec3(0.29, 0.54, 0.37);
const vec3 colorLight = vec3(0.64, 0.97, 0.72);

void main() {
    vec4 blur = vec4(0.0);
    float blurSize = 12.0;
    int samples = 0;

    for(float x = -blurSize; x <= blurSize; x += 2.0) {
        for(float y = -blurSize; y <= blurSize; y += 2.0) {
            blur += texture(DiffuseSampler, texCoord + vec2(x, y) * oneTexel * 2.0);
            samples++;
        }
    }
    blur /= float(samples);

    float luminance = dot(blur.rgb, vec3(0.299, 0.587, 0.114));

    float smoothness = 0.03;

    float midBlend = smoothstep(0.35 - smoothness, 0.35 + smoothness, luminance);
    vec3 finalColor = mix(colorDark, colorMid, midBlend);

    float lightBlend = smoothstep(0.65 - smoothness, 0.65 + smoothness, luminance);
    finalColor = mix(finalColor, colorLight, lightBlend);

    fragColor = vec4(finalColor, 1.0);
}