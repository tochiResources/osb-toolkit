struct Params {
    ints: array<vec4<u32>, 4>,
    floats: array<vec4<f32>, 16>,
    info: vec4<u32>,
}

@group(0) @binding(0) var<uniform> P: Params;
@group(0) @binding(1) var src: texture_2d<f32>;
@group(0) @binding(2) var dst: texture_storage_2d<rgba8unorm, write>;
@group(0) @binding(3) var<storage, read> table: array<f32>;

fn f(i: u32) -> f32 { return P.floats[i / 4u][i % 4u]; }
fn u(i: u32) -> u32 { return P.ints[i / 4u][i % 4u]; }

fn source_size() -> vec2<i32> {
    return vec2<i32>(textureDimensions(src));
}

fn load_clamped(p: vec2<i32>) -> vec4<f32> {
    let dims = source_size();
    return textureLoad(src, clamp(p, vec2<i32>(0), dims - vec2<i32>(1)), 0);
}

fn load_texel(p: vec2<i32>) -> vec4<f32> {
    let dims = source_size();
    if (p.x < 0 || p.y < 0 || p.x >= dims.x || p.y >= dims.y) {
        return vec4<f32>(0.0);
    }
    return textureLoad(src, p, 0);
}

fn sample_bilinear(p: vec2<f32>) -> vec4<f32> {
    let base = p - vec2<f32>(0.5);
    let i = floor(base);
    let t = base - i;
    let x = i32(i.x);
    let y = i32(i.y);
    let a = load_texel(vec2<i32>(x, y));
    let b = load_texel(vec2<i32>(x + 1, y));
    let c = load_texel(vec2<i32>(x, y + 1));
    let d = load_texel(vec2<i32>(x + 1, y + 1));
    return mix(mix(a, b, t.x), mix(c, d, t.x), t.y);
}

fn luma(c: vec3<f32>) -> f32 {
    return dot(c, vec3<f32>(0.2126, 0.7152, 0.0722));
}

fn rgb_to_hsl(c: vec3<f32>) -> vec3<f32> {
    let mx = max(c.r, max(c.g, c.b));
    let mn = min(c.r, min(c.g, c.b));
    let l = (mx + mn) * 0.5;
    if (mx - mn < 1e-7) {
        return vec3<f32>(0.0, 0.0, l);
    }
    let d = mx - mn;
    let s = select(d / (2.0 - mx - mn), d / (mx + mn), l <= 0.5);
    var h = 0.0;
    if (mx == c.r) {
        h = (c.g - c.b) / d + select(0.0, 6.0, c.g < c.b);
    } else if (mx == c.g) {
        h = (c.b - c.r) / d + 2.0;
    } else {
        h = (c.r - c.g) / d + 4.0;
    }
    return vec3<f32>(h / 6.0, s, l);
}

fn hue_channel(p: f32, q: f32, t: f32) -> f32 {
    let u = fract(t);
    if (u < 1.0 / 6.0) { return p + (q - p) * 6.0 * u; }
    if (u < 0.5) { return q; }
    if (u < 2.0 / 3.0) { return p + (q - p) * (2.0 / 3.0 - u) * 6.0; }
    return p;
}

fn hsl_to_rgb(c: vec3<f32>) -> vec3<f32> {
    let h = c.x;
    let s = c.y;
    let l = c.z;
    if (s < 1e-7) {
        return vec3<f32>(l);
    }
    let q = select(l + s - l * s, l * (1.0 + s), l < 0.5);
    let p = 2.0 * l - q;
    return vec3<f32>(
        hue_channel(p, q, h + 1.0 / 3.0),
        hue_channel(p, q, h),
        hue_channel(p, q, h - 1.0 / 3.0),
    );
}

fn hash_noise(seed: u32, p: vec2<u32>) -> f32 {
    var v = seed ^ (p.x * 0x9e3779b9u) ^ (p.y * 0x85ebca6bu);
    v ^= v >> 16u;
    v *= 0x7feb352du;
    v ^= v >> 15u;
    v *= 0x846ca68bu;
    v ^= v >> 16u;
    return f32(v & 0xffffu) / 65535.0;
}

fn smoothstep01(a: f32, b: f32, x: f32) -> f32 {
    let t = clamp((x - a) / max(b - a, 1e-6), 0.0, 1.0);
    return t * t * (3.0 - 2.0 * t);
}

fn blur_h(src_px: vec2<i32>, radius: i32) -> vec4<f32> {
    var sum = vec4<f32>(0.0);
    let count = f32(radius * 2 + 1);
    for (var i = -radius; i <= radius; i += 1) {
        sum += load_clamped(src_px + vec2<i32>(i, 0));
    }
    return sum / count;
}

fn blur_v(src_px: vec2<i32>, radius: i32) -> vec4<f32> {
    var sum = vec4<f32>(0.0);
    let count = f32(radius * 2 + 1);
    for (var i = -radius; i <= radius; i += 1) {
        sum += load_clamped(src_px + vec2<i32>(0, i));
    }
    return sum / count;
}

fn lut_at(off: u32, v: f32) -> f32 {
    let x = clamp(v, 0.0, 1.0) * 255.0;
    let i0 = u32(floor(x));
    let i1 = min(i0 + 1u, 255u);
    let t = x - f32(i0);
    return mix(table[off + i0], table[off + i1], t);
}

fn lumetri_grade(c_in: vec3<f32>, alpha: f32, px: vec2<f32>) -> vec3<f32> {
    var c = c_in;
    let hdr = u(0) != 0u;
    let hdr_white = select(1.0, max(f(20), 0.01), hdr);
    let hdr_spec = select(0.0, f(21), hdr);
    let temp = f(0);
    let tint = f(1);
    let exposure = f(2);
    let contrast = f(3);
    let highlights = f(4);
    let shadows = f(5);
    let whites = f(6);
    let blacks = f(7);
    let saturation = f(8);
    let look_intensity = f(9);
    let faded = f(10);
    let vibrance = f(11);
    let creative_sat = f(12);
    let vignette = f(13);
    let vignette_mid = f(14);
    let vignette_round = f(15);
    let vignette_feather = f(16);
    let look = u(1);
    if (hdr_white != 1.0) { c = c / hdr_white; }
    if (abs(temp) > 1e-6 || abs(tint) > 1e-6) {
        c = vec3<f32>(
            c.r * (1.0 + 0.25 * temp),
            c.g * (1.0 - 0.25 * tint),
            c.b * (1.0 - 0.25 * temp),
        );
    }
    if (abs(exposure - 1.0) > 1e-6) { c *= exposure; }
    if (abs(contrast) > 1e-6) { c = (c - vec3<f32>(0.5)) * (1.0 + contrast) + vec3<f32>(0.5); }
    if (abs(highlights) + abs(shadows) + abs(whites) + abs(blacks) > 1e-6) {
        let l = max(luma(c), 0.0);
        let lt = min(l, 1.0);
        let d = 0.25 * highlights * smoothstep01(0.5, 1.0, lt)
            + 0.25 * shadows * (1.0 - smoothstep01(0.0, 0.5, lt))
            + 0.2 * whites * lt * lt
            + 0.2 * blacks * (1.0 - lt) * (1.0 - lt);
        c += vec3<f32>(d);
    }
    if (abs(hdr_spec) > 1e-6) {
        let k = max(1.0 + hdr_spec, 0.0);
        c = vec3<f32>(
            select(c.r, 1.0 + (c.r - 1.0) * k, c.r > 1.0),
            select(c.g, 1.0 + (c.g - 1.0) * k, c.g > 1.0),
            select(c.b, 1.0 + (c.b - 1.0) * k, c.b > 1.0),
        );
    }
    if (hdr_white != 1.0) { c *= hdr_white; }
    let l0 = luma(c);
    if (abs(saturation - 1.0) > 1e-6) { c = mix(vec3<f32>(l0), c, saturation); }

    let shadow_tint = vec3<f32>(f(24), f(25), f(26));
    let highlight_tint = vec3<f32>(f(27), f(28), f(29));
    let has_tints = dot(shadow_tint, shadow_tint) + dot(highlight_tint, highlight_tint) > 1e-8;
    if (look_intensity > 1e-6 && (look >= 2u || abs(faded) + abs(vibrance) + abs(creative_sat - 1.0) + select(0.0, 1.0, has_tints) > 1e-6)) {
        var d = c;
        if (look == 2u) {
            d = vec3<f32>(d.r * 1.06 + 0.015, d.g * 1.01 + 0.01, d.b * 0.88);
        } else if (look == 3u) {
            d = vec3<f32>(d.r * 0.82, d.g * 0.92, d.b * 1.08 + 0.02) * 0.92;
        } else if (look == 4u) {
            let ll = luma(d);
            let desat = mix(vec3<f32>(ll), d, 0.45);
            let overlay = select(1.0 - 2.0 * (1.0 - desat) * (1.0 - ll), 2.0 * desat * ll, desat < vec3<f32>(0.5));
            d = mix(desat, overlay, 0.5);
        } else if (look == 5u) {
            let ll = luma(d);
            let t = ll - 0.5;
            d += vec3<f32>(0.18 * t, 0.03 * t, -0.16 * t);
        } else if (look == 6u) {
            let ll = luma(d);
            d = mix(vec3<f32>(ll), vec3<f32>(0.08) + d * 0.84, 0.8);
        } else if (look == 7u) {
            d = vec3<f32>(luma(d));
        }
        if (abs(faded) > 1e-6) { d = d * (1.0 - 0.25 * faded) + vec3<f32>(0.12 * faded); }
        let lv = luma(d);
        if (abs(vibrance) > 1e-6) {
            let mx = max(d.r, max(d.g, d.b));
            let mn = min(d.r, min(d.g, d.b));
            let s = select(0.0, (mx - mn) / mx, mx > 1e-6);
            let k = 1.0 + vibrance * (1.0 - clamp(s, 0.0, 1.0));
            d = mix(vec3<f32>(lv), d, k);
        }
        if (abs(creative_sat - 1.0) > 1e-6) { d = mix(vec3<f32>(lv), d, creative_sat); }
        let pivot = clamp(0.5 + 0.25 * f(19), 0.05, 0.95);
        let lt = clamp(lv, 0.0, 1.0);
        let wsh = 1.0 - smoothstep01(0.0, pivot, lt);
        let whi = smoothstep01(pivot, 1.0, lt);
        d += 0.5 * (shadow_tint * wsh + highlight_tint * whi);
        c = mix(c, d, look_intensity);
    }
    // Optional RGB/tone curves in the storage table: 4 x 256 LUTs (master, r, g, b).
    if (arrayLength(&table) >= 1024u) {
        let r0 = lut_at(0u, clamp(c.r, 0.0, 1.0));
        let g0 = lut_at(0u, clamp(c.g, 0.0, 1.0));
        let b0 = lut_at(0u, clamp(c.b, 0.0, 1.0));
        c = vec3<f32>(lut_at(256u, r0), lut_at(512u, g0), lut_at(768u, b0));
    }
    // Color wheels: shadows/midtones/highlights offsets (f30..38).
    let ws = vec3<f32>(f(30), f(31), f(32));
    let wm = vec3<f32>(f(33), f(34), f(35));
    let wh = vec3<f32>(f(36), f(37), f(38));
    if (dot(ws, ws) + dot(wm, wm) + dot(wh, wh) > 1e-8) {
        let lt = clamp(luma(c), 0.0, 1.0);
        let a = 1.0 - smoothstep01(0.0, 0.5, lt);
        let z = smoothstep01(0.5, 1.0, lt);
        let m = 1.0 - a - z;
        c += 0.5 * (ws * a + wm * m + wh * z);
    }
    // HSL Secondary key, show-mask styles and correction.
    let hue_on = u(2) != 0u;
    let sat_on = u(3) != 0u;
    let light_on = u(4) != 0u;
    let show_mask = u(5) != 0u;
    let mask_style = u(6);
    let invert_mask = u(7) != 0u;
    let hue_center = f(39);
    let hue_range = f(40);
    let hue_soft = f(41);
    let sec_temp = f(48);
    let sec_tint = f(49);
    let sec_contrast = f(50);
    let sec_sat = f(51);
    let sec_wheel = vec3<f32>(f(52), f(53), f(54));
    let secondary_active = show_mask
        || abs(sec_temp) > 1e-6 || abs(sec_tint) > 1e-6
        || abs(sec_contrast) > 1e-6 || abs(sec_sat - 1.0) > 1e-6
        || dot(sec_wheel, sec_wheel) > 1e-8;
    if (secondary_active) {
        let hsl = rgb_to_hsl(clamp(c, vec3<f32>(0.0), vec3<f32>(1.0)));
        var k = 1.0;
        if (hue_on && hue_range < 180.0) {
            let hue = hsl.x * 360.0;
            let raw = abs(hue - hue_center);
            let wrapped = raw - floor(raw / 360.0) * 360.0;
            let d = min(wrapped, 360.0 - wrapped);
            var hw = 0.0;
            if (d <= hue_range) { hw = 1.0; }
            else if (hue_soft > 0.0) { hw = max(1.0 - (d - hue_range) / hue_soft, 0.0); }
            k *= hw * min(hsl.y * 20.0, 1.0);
        }
        if (sat_on) {
            let lo = min(f(42), f(43));
            let hi = max(f(42), f(43));
            let soft = f(44);
            var d = 0.0;
            if (hsl.y < lo) { d = lo - hsl.y; }
            else if (hsl.y > hi) { d = hsl.y - hi; }
            var bw = 1.0;
            if (d > 0.0) { bw = select(0.0, max(1.0 - d / soft, 0.0), soft > 0.0); }
            k *= bw;
        }
        if (light_on) {
            let lo = min(f(45), f(46));
            let hi = max(f(45), f(46));
            let soft = f(47);
            var d = 0.0;
            if (hsl.z < lo) { d = lo - hsl.z; }
            else if (hsl.z > hi) { d = hsl.z - hi; }
            var bw = 1.0;
            if (d > 0.0) { bw = select(0.0, max(1.0 - d / soft, 0.0), soft > 0.0); }
            k *= bw;
        }
        if (invert_mask) { k = 1.0 - k; }
        if (show_mask) {
            if (mask_style == 0u) {
                let grey = clamp(luma(c), 0.0, 1.0) * 0.2 + 0.4;
                c = mix(vec3<f32>(grey), c, k);
            } else if (mask_style == 1u) {
                c *= k;
            } else {
                c = vec3<f32>(k);
            }
        } else if (k > 0.0) {
            var d = c;
            if (abs(sec_temp) > 1e-6 || abs(sec_tint) > 1e-6) {
                d = vec3<f32>(
                    d.r * (1.0 + 0.25 * sec_temp),
                    d.g * (1.0 - 0.25 * sec_tint),
                    d.b * (1.0 - 0.25 * sec_temp),
                );
            }
            if (abs(sec_contrast) > 1e-6) {
                d = (d - vec3<f32>(0.5)) * (1.0 + sec_contrast) + vec3<f32>(0.5);
            }
            let l = luma(d);
            if (abs(sec_sat - 1.0) > 1e-6) { d = mix(vec3<f32>(l), d, sec_sat); }
            d += 0.5 * sec_wheel;
            c = mix(c, d, k);
        }
    }
    if (!show_mask && abs(vignette) > 1e-6) {
        let dims = vec2<f32>(source_size());
        let n = (px - dims * 0.5) / max(dims * 0.5, vec2<f32>(1.0));
        let q = abs(n);
        let pw = 2.0 + max(-vignette_round, 0.0) * 6.0;
        let r = pow(pow(q.x, pw) + pow(q.y, pw), 1.0 / pw) / 1.41421356;
        let start = vignette_mid * 0.9;
        let band = smoothstep01(start, start + 0.05 + vignette_feather * (1.05 - start), r);
        if (vignette < 0.0) {
            c *= max(1.0 + vignette * 0.2 * band, 0.0);
        } else {
            c += (vec3<f32>(1.0) - c) * min(vignette * 0.2 * band, 1.0);
        }
    }
    return max(c, vec3<f32>(0.0));
}

@compute @workgroup_size(16, 16)
fn main(@builtin(global_invocation_id) gid: vec3<u32>) {
    let dims = source_size();
    let p = vec2<i32>(gid.xy);
    if (p.x >= dims.x || p.y >= dims.y) { return; }
    let op = P.info.x;
    let src_px = textureLoad(src, p, 0);
    var c = src_px.rgb;
    var a = src_px.a;
    let pf = vec2<f32>(p) + vec2<f32>(0.5);
    let dims_f = vec2<f32>(dims);

    if (op == 0u) {
        let blend = clamp(f(0), 0.0, 1.0);
        c = mix(c, vec3<f32>(1.0) - c, blend);
    } else if (op == 1u) {
        if (a > 0.0) {
            let k = clamp(f(3), 0.0, 1.0);
            c = mix(c, vec3<f32>(f(0), f(1), f(2)), k);
        }
    } else if (op == 2u) {
        let black = vec3<f32>(f(0), f(1), f(2));
        let white = vec3<f32>(f(4), f(5), f(6));
        let amount = clamp(f(8), 0.0, 1.0);
        let l = luma(c);
        let mapped = black + (white - black) * l;
        c = mix(c, mapped, amount);
    } else if (op == 3u) {
        let off = vec3<f32>(f(0));
        let factor = f(1);
        c = (c + off - vec3<f32>(0.5)) * factor + vec3<f32>(0.5);
    } else if (op == 4u) {
        let exposure = f(0);
        let offset = f(1);
        let gamma = max(f(2), 0.01);
        c = pow(max(c * exposure + vec3<f32>(offset), vec3<f32>(0.0)), vec3<f32>(1.0 / gamma));
    } else if (op == 5u) {
        let ib = f(0); let iw = max(f(1), ib + 1e-6); let gamma = max(f(2), 0.01);
        let ob = f(3); let ow = f(4);
        c = clamp((c - vec3<f32>(ib)) / (iw - ib), vec3<f32>(0.0), vec3<f32>(1.0));
        c = pow(c, vec3<f32>(1.0 / gamma));
        c = vec3<f32>(ob) + (vec3<f32>(ow) - vec3<f32>(ob)) * c;
    } else if (op == 6u) {
        let hue_shift = f(0);
        let sat_shift = f(1);
        let light_shift = f(2);
        let hsl = rgb_to_hsl(clamp(c, vec3<f32>(0.0), vec3<f32>(1.0)));
        let adjusted = vec3<f32>(
            fract(hsl.x + hue_shift / 360.0),
            clamp(hsl.y * (1.0 + sat_shift / 100.0), 0.0, 1.0),
            clamp(hsl.z + light_shift / 100.0, 0.0, 1.0),
        );
        c = hsl_to_rgb(adjusted);
    } else if (op == 7u) {
        let amount = f(0);
        let mid = f(1);
        let round = f(2);
        let feather = f(3);
        let n = (pf - dims_f * 0.5) / max(dims_f * 0.5, vec2<f32>(1.0));
        let aspect = dims_f.x / max(dims_f.y, 1.0);
        var q = n;
        if (round > 0.0) {
            q.x *= mix(1.0, max(aspect, 1.0), round);
            q.y *= mix(1.0, max(1.0 / aspect, 1.0), round);
        }
        let pw = 2.0 + max(-round, 0.0) * 6.0;
        let r = pow(pow(abs(q.x), pw) + pow(abs(q.y), pw), 1.0 / pw) / 1.41421356;
        let start = mid * 0.9;
        let band = smoothstep01(start, start + 0.05 + feather * (1.05 - start), r);
        if (amount < 0.0) {
            c *= max(1.0 + amount * 0.2 * band, 0.0);
        } else {
            c += (vec3<f32>(1.0) - c) * min(amount * 0.2 * band, 1.0);
        }
    } else if (op == 8u) {
        let level = f(0);
        let soft = max(f(1), 1e-4);
        let l = luma(c);
        let t = smoothstep(level - soft, level + soft, l);
        c = vec3<f32>(t);
    } else if (op == 9u) {
        let levels = max(floor(f(0)), 2.0);
        c = floor(clamp(c, vec3<f32>(0.0), vec3<f32>(1.0)) * levels) / (levels - 1.0);
    } else if (op == 10u) {
        let radius = i32(min(f(0), 64.0));
        let out = blur_h(p, max(radius, 0));
        c = out.rgb;
        a = out.a;
    } else if (op == 11u) {
        let radius = i32(min(f(0), 64.0));
        let out = blur_v(p, max(radius, 0));
        c = out.rgb;
        a = out.a;
    } else if (op == 12u) {
        // Lens flare: a bright core and soft halo.
        let center = vec2<f32>(f(0), f(1)) * dims_f;
        let radius = max(f(2), 0.5);
        let d = distance(pf, center) / radius;
        let core = exp(-d * d * 5.0);
        let halo = exp(-d * 1.4) * 0.35;
        let k = (core + halo) * f(6);
        c += vec3<f32>(f(3), f(4), f(5)) * k;
    } else if (op == 13u) {
        // Light rays: radial samples from a source point.
        let center = vec2<f32>(f(0), f(1)) * dims_f;
        let dir = pf - center;
        let samples = 12u;
        var sum = vec3<f32>(0.0);
        for (var i = 1u; i <= samples; i += 1u) {
            let t = f32(i) / f32(samples);
            let q = pf - dir * (0.15 * t);
            sum += sample_bilinear(q).rgb;
        }
        c = mix(c, sum / f32(samples) * vec3<f32>(f(3), f(4), f(5)), clamp(f(2), 0.0, 1.0));
    } else if (op == 14u) {
        // Light sweep: moving diagonal highlight band.
        let position = f(0);
        let width = max(f(1), 0.001);
        let angle = f(2);
        let n = pf / vec2<f32>(dims_f.x, dims_f.y);
        let coord = n.x * cos(angle) + n.y * sin(angle);
        let band = smoothstep(position - width, position, coord) * (1.0 - smoothstep(position, position + width, coord));
        c += vec3<f32>(f(3), f(4), f(5)) * band * f(6);
    } else if (op == 15u) {
        // Lightning / plasma: deterministic noise pulse.
        let time = f(0);
        let seed = u(2);
        let n1 = hash_noise(seed, vec2<u32>(u32(p.x) / 4u, u32(p.y) / 4u));
        let n2 = hash_noise(seed + 17u, vec2<u32>(u32(p.x) / 16u, u32(p.y) / 16u));
        let bolt = pow(max(sin((f32(p.x) * 0.06) + n1 * 4.0 + time * 6.0) * 0.5 + 0.5, 0.0), 8.0) * n2;
        c += vec3<f32>(f(3), f(4), f(5)) * bolt * f(6);
    } else if (op == 16u) {
        // 3D Glasses: channel shift anaglyph.
        let offset = f(0);
        let strength = clamp(f(1), 0.0, 1.0);
        let left = sample_bilinear(pf + vec2<f32>(-offset, 0.0));
        let right = sample_bilinear(pf + vec2<f32>(offset, 0.0));
        c = vec3<f32>(mix(c.r, left.r, strength), c.g, mix(c.b, right.b, strength));
    } else if (op == 17u) {
        let seed = u(0);
        let amount = clamp(f(1), 0.0, 1.0);
        let mono = u(1) != 0u;
        let n = hash_noise(seed, vec2<u32>(u32(p.x), u32(p.y))) - 0.5;
        if (mono) {
            c += vec3<f32>(n * amount * 2.0);
        } else {
            c.r += (hash_noise(seed ^ 1u, vec2<u32>(u32(p.x), u32(p.y))) - 0.5) * amount * 2.0;
            c.g += (hash_noise(seed ^ 2u, vec2<u32>(u32(p.x), u32(p.y))) - 0.5) * amount * 2.0;
            c.b += (hash_noise(seed ^ 3u, vec2<u32>(u32(p.x), u32(p.y))) - 0.5) * amount * 2.0;
        }
    } else if (op == 18u) {
        let amount = f(0);
        let neighbors = (load_texel(p + vec2<i32>(-1, 0)) + load_texel(p + vec2<i32>(1, 0))
            + load_texel(p + vec2<i32>(0, -1)) + load_texel(p + vec2<i32>(0, 1))) * 0.25;
        c = c + (c - neighbors.rgb) * amount;
    } else if (op == 19u) {
        c = lumetri_grade(c, a, pf);
    } else if (op == 20u) {
        // RGB split glitch.
        let shift = f(0);
        let left = sample_bilinear(pf - vec2<f32>(shift, 0.0));
        let right = sample_bilinear(pf + vec2<f32>(shift, 0.0));
        c = vec3<f32>(left.r, c.g, right.b);
    }
    c = clamp(c, vec3<f32>(0.0), vec3<f32>(1.0));
    a = clamp(a, 0.0, 1.0);
    textureStore(dst, p, vec4<f32>(c, a));
}
