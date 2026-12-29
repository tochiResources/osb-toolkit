struct Globals {
    resolution: vec2<f32>,
    pad: vec2<f32>,
};

@group(0) @binding(0) var<uniform> globals: Globals;
@group(1) @binding(0) var sprite_tex: texture_2d<f32>;
@group(1) @binding(1) var sprite_sampler: sampler;

struct VSOut {
    @builtin(position) position: vec4<f32>,
    @location(0) uv: vec2<f32>,
    @location(1) color: vec4<f32>,
};

@vertex
fn vs_main(
    @builtin(vertex_index) vertex_index: u32,
    @location(0) position: vec2<f32>,
    @location(1) scale: vec2<f32>,
    @location(2) anchor: vec2<f32>,
    @location(3) color: vec4<f32>,
    @location(4) rotation: f32,
    @location(5) flags: u32,
    @location(6) tex_size: vec2<f32>,
) -> VSOut {
    var corners = array<vec2<f32>, 6>(
        vec2<f32>(0.0, 0.0),
        vec2<f32>(1.0, 0.0),
        vec2<f32>(0.0, 1.0),
        vec2<f32>(0.0, 1.0),
        vec2<f32>(1.0, 0.0),
        vec2<f32>(1.0, 1.0),
    );
    let corner = corners[vertex_index];
    let local = (corner * tex_size - anchor) * scale;
    let s = sin(rotation);
    let c = cos(rotation);
    let rotated = vec2<f32>(local.x * c - local.y * s, local.x * s + local.y * c);
    let osu = position + rotated;
    let clip = vec2<f32>(
        osu.x / globals.resolution.x * 2.0 - 1.0,
        1.0 - osu.y / globals.resolution.y * 2.0,
    );
    var out: VSOut;
    out.position = vec4<f32>(clip, 0.0, 1.0);
    var uv = corner;
    if ((flags & 1u) != 0u) {
        uv.x = 1.0 - uv.x;
    }
    if ((flags & 2u) != 0u) {
        uv.y = 1.0 - uv.y;
    }
    out.uv = uv;
    out.color = color;
    return out;
}

@fragment
fn fs_main(in: VSOut) -> @location(0) vec4<f32> {
    let sampled = textureSample(sprite_tex, sprite_sampler, in.uv);
    let alpha = sampled.a * in.color.a;
    if (alpha <= 0.0) {
        discard;
    }
    return vec4<f32>(sampled.rgb * in.color.rgb, alpha);
}
