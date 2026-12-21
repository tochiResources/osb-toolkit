//! 3D Channel extract, depth matte, depth of field and Fog 3D.

use image::RgbaImage;
use osb_api::after_effects::AeEffect;

use super::aux_channels::{AuxChannels, BACKGROUND_DEPTH};
use super::channel3d::{
    aux_index_at, blur_rgba, from_float, pixel_aux, premul, to_float, unpremul,
};
use super::effects::{param_bool, param_color, param_enum, param_number};

const EXTRACT_CHANNELS: [&str; 8] = [
    "Z-Depth",
    "Object ID",
    "Texture UV",
    "Surface Normals",
    "Coverage",
    "Background RGB",
    "Unclamped RGB",
    "Material ID",
];

fn channel_extract_at(
    effect: &AeEffect,
    time_ms: f64,
    image: &RgbaImage,
    aux: &AuxChannels,
    scale: f64,
    subsamples: &[(f64, f64)],
) -> Option<Vec<[f32; 4]>> {
    let black = param_number(
        effect,
        &["blackpoint", "black point", "0002"],
        None,
        time_ms,
        0.0,
    ) as f32;
    let white = param_number(
        effect,
        &["whitepoint", "white point", "0003"],
        None,
        time_ms,
        10000.0,
    ) as f32;
    let clamp = param_bool(
        effect,
        &["clampoutput", "clamp output", "0004"],
        time_ms,
        true,
    );
    let invert = param_bool(
        effect,
        &["invertdepthmap", "invert depth", "0005"],
        time_ms,
        false,
    );
    let channel = param_enum(
        effect,
        &["3dchannel", "3d channel", "channel", "0001"],
        time_ms,
        &EXTRACT_CHANNELS,
        0,
    );
    let lv = |value: f32| -> f32 {
        let mapped = if white >= black {
            (value - black) / (white - black).abs().max(1e-9)
        } else {
            1.0 - (value - white) / (black - white).max(1e-9)
        };
        let mapped = if clamp {
            mapped.clamp(0.0, 1.0)
        } else {
            mapped
        };
        if invert {
            1.0 - mapped
        } else {
            mapped
        }
    };
    let (width, height) = image.dimensions();
    let mut out = vec![[0.0f32; 4]; (width * height) as usize];
    let get3 = |names: [&[&str]; 3]| -> Option<[&[f32]; 3]> {
        Some([
            aux.find(names[0])?,
            aux.find(names[1])?,
            aux.find(names[2])?,
        ])
    };
    let planes: Option<[&[f32]; 3]> = match channel {
        0 => aux.depth().map(|p| [p, p, p]),
        1 => aux.object_id().map(|p| [p, p, p]),
        7 => aux.material_id().map(|p| [p, p, p]),
        4 => aux.coverage().map(|p| [p, p, p]),
        2 => get3([
            &["UV.U", "U", "uv.x"],
            &["UV.V", "V", "uv.y"],
            &["UV.W", "W", "uv.z"],
        ])
        .or_else(|| {
            let u = aux.find(&["UV.U", "U", "uv.x"])?;
            let v = aux.find(&["UV.V", "V", "uv.y"])?;
            Some([u, v, v])
        }),
        3 => get3([
            &["N.X", "Normal.X", "normals.x"],
            &["N.Y", "Normal.Y", "normals.y"],
            &["N.Z", "Normal.Z", "normals.z"],
        ]),
        5 => get3([
            &["BG.R", "Background.R"],
            &["BG.G", "Background.G"],
            &["BG.B", "Background.B"],
        ]),
        _ => get3([&["R"], &["G"], &["B"]]),
    };
    let planes = planes?;
    for (index, target) in out.iter_mut().enumerate() {
        let x = (index as u32) % width;
        let y = (index as u32) / width;
        let mut accum = [0.0f32; 4];
        let mut count = 0.0f32;
        for (sx, sy) in subsamples {
            let aux_index = aux_index_at(aux, scale, f64::from(x) + sx, f64::from(y) + sy);
            let Some(aux_index) = aux_index else { continue };
            let c = match channel {
                0 | 1 | 7 | 4 => {
                    let v = lv(planes[0].get(aux_index).copied().unwrap_or(0.0));
                    [v, v, v]
                }
                2 => [
                    lv(planes[0].get(aux_index).copied().unwrap_or(0.0)),
                    lv(planes[1].get(aux_index).copied().unwrap_or(0.0)),
                    0.0,
                ],
                3 => [
                    lv(planes[0].get(aux_index).copied().unwrap_or(0.0) * 0.5 + 0.5),
                    lv(planes[1].get(aux_index).copied().unwrap_or(0.0) * 0.5 + 0.5),
                    lv(planes[2].get(aux_index).copied().unwrap_or(0.0) * 0.5 + 0.5),
                ],
                5 => [
                    lv(planes[0].get(aux_index).copied().unwrap_or(0.0)),
                    lv(planes[1].get(aux_index).copied().unwrap_or(0.0)),
                    lv(planes[2].get(aux_index).copied().unwrap_or(0.0)),
                ],
                _ => [
                    planes[0].get(aux_index).copied().unwrap_or(0.0),
                    planes[1].get(aux_index).copied().unwrap_or(0.0),
                    planes[2].get(aux_index).copied().unwrap_or(0.0),
                ],
            };
            accum[0] += c[0];
            accum[1] += c[1];
            accum[2] += c[2];
            accum[3] += 1.0;
            count += 1.0;
        }
        if count > 0.0 {
            *target = [accum[0] / count, accum[1] / count, accum[2] / count, 1.0];
        }
    }
    Some(out)
}

pub(super) fn channel_extract(
    image: &mut RgbaImage,
    effect: &AeEffect,
    time_ms: f64,
    scale: f64,
    aux: Option<&AuxChannels>,
) {
    let Some(aux) = aux else {
        return;
    };
    let antialias = param_bool(effect, &["antialias", "anti-alias", "0006"], time_ms, false);
    let subsamples: &[(f64, f64)] = if antialias {
        &[(0.25, 0.25), (0.75, 0.25), (0.25, 0.75), (0.75, 0.75)]
    } else {
        &[(0.5, 0.5)]
    };
    if let Some(out) = channel_extract_at(effect, time_ms, image, aux, scale, subsamples) {
        let (width, height) = image.dimensions();
        *image = from_float(&out, width, height);
    }
}

pub(super) fn depth_matte(
    image: &mut RgbaImage,
    effect: &AeEffect,
    time_ms: f64,
    scale: f64,
    aux: Option<&AuxChannels>,
) {
    let Some(aux) = aux else { return };
    let Some(depth) = aux.depth() else { return };
    let threshold = param_number(effect, &["depth", "0001"], None, time_ms, 0.0) as f32;
    let feather = param_number(effect, &["feather", "0002"], None, time_ms, 0.0).max(0.0) as f32;
    let invert = param_bool(effect, &["invert", "0003"], time_ms, false);
    let (width, height) = image.dimensions();
    let mut data = to_float(image);
    for y in 0..height {
        for x in 0..width {
            let z = pixel_aux(aux, scale, x, y)
                .and_then(|index| depth.get(index).copied())
                .unwrap_or(BACKGROUND_DEPTH);
            let mut k = if feather > 0.0 {
                ((z - threshold) / feather + 0.5).clamp(0.0, 1.0)
            } else if z >= threshold {
                1.0
            } else {
                0.0
            };
            if invert {
                k = 1.0 - k;
            }
            let px = &mut data[(y * width + x) as usize];
            for channel in px.iter_mut() {
                *channel *= k;
            }
        }
    }
    *image = from_float(&data, width, height);
}

pub(crate) fn dof_radius(z: f32, focal: f32, thickness: f32, max_radius: f32, bias: f32) -> f32 {
    let d = ((z - focal).abs() - thickness * 0.5).max(0.0);
    let range = focal.abs().max(1.0);
    let n = (d / range).min(1.0);
    let gamma = 2.0f32.powf((50.0 - bias) / 25.0);
    max_radius * n.powf(gamma)
}

pub(super) fn depth_of_field(
    image: &mut RgbaImage,
    effect: &AeEffect,
    time_ms: f64,
    scale: f64,
    aux: Option<&AuxChannels>,
) {
    let Some(aux) = aux else { return };
    let Some(depth) = aux.depth() else { return };
    let max_radius = (param_number(
        effect,
        &["maximumradius", "maximum radius", "0002"],
        None,
        time_ms,
        0.0,
    )
    .max(0.0)
        * scale) as f32;
    if max_radius <= 0.0 {
        return;
    }
    let focal = param_number(
        effect,
        &["focalplane", "focal plane", "0001"],
        None,
        time_ms,
        0.0,
    ) as f32;
    let thickness = param_number(
        effect,
        &["focalplanethickness", "focal plane thickness", "0003"],
        None,
        time_ms,
        0.0,
    )
    .max(0.0) as f32;
    let bias = param_number(
        effect,
        &["focalbias", "focal bias", "0004"],
        None,
        time_ms,
        50.0,
    ) as f32;
    let (width, height) = image.dimensions();
    let (wu, hu) = (width as usize, height as usize);
    let source = to_float(image);
    let mut stack: Vec<Vec<[f32; 4]>> = Vec::with_capacity(5);
    for level in 0..5 {
        let radius = max_radius * level as f32 / 4.0;
        if radius < 0.3 {
            stack.push(source.clone());
        } else {
            stack.push(blur_rgba(&source, wu, hu, radius));
        }
    }
    let mut out = vec![[0.0f32; 4]; wu * hu];
    for y in 0..height {
        for x in 0..width {
            let index = (y * width + x) as usize;
            let z = pixel_aux(aux, scale, x, y)
                .and_then(|aux_index| depth.get(aux_index).copied())
                .unwrap_or(BACKGROUND_DEPTH);
            let radius = dof_radius(z, focal, thickness, max_radius, bias);
            let f = (radius / max_radius * 4.0).clamp(0.0, 4.0);
            let k0 = (f.floor() as usize).min(3);
            let t = f - k0 as f32;
            let (a0, a1) = (stack[k0][index], stack[k0 + 1][index]);
            out[index] = [
                a0[0] + (a1[0] - a0[0]) * t,
                a0[1] + (a1[1] - a0[1]) * t,
                a0[2] + (a1[2] - a0[2]) * t,
                a0[3] + (a1[3] - a0[3]) * t,
            ];
        }
    }
    *image = from_float(&out, width, height);
}

pub(super) fn fog_3d(
    image: &mut RgbaImage,
    effect: &AeEffect,
    time_ms: f64,
    scale: f64,
    aux: Option<&AuxChannels>,
) {
    let Some(aux) = aux else { return };
    let Some(depth) = aux.depth() else { return };
    let fog = param_color(effect, &["fogcolor", "fog color"], time_ms, [1.0; 4]);
    let fog = [fog[0] as f32, fog[1] as f32, fog[2] as f32];
    let start = param_number(
        effect,
        &["fogstartdepth", "fog start depth"],
        None,
        time_ms,
        0.0,
    ) as f32;
    let end = param_number(
        effect,
        &["fogenddepth", "fog end depth"],
        None,
        time_ms,
        3000.0,
    ) as f32;
    let opacity =
        param_number(effect, &["fogopacity", "fog opacity"], None, time_ms, 100.0) as f32 / 100.0;
    let density = param_number(
        effect,
        &["scatteringdensity", "scattering density"],
        None,
        time_ms,
        50.0,
    ) as f32
        / 100.0;
    let foggy_background = param_bool(
        effect,
        &["foggybackground", "foggy background"],
        time_ms,
        true,
    );
    let (width, height) = image.dimensions();
    let mut data = to_float(image);
    for y in 0..height {
        for x in 0..width {
            let index = (y * width + x) as usize;
            let z = pixel_aux(aux, scale, x, y)
                .and_then(|aux_index| depth.get(aux_index).copied())
                .unwrap_or(BACKGROUND_DEPTH);
            let background = z >= BACKGROUND_DEPTH * 0.5;
            let mut factor: f32 = if background {
                if foggy_background {
                    1.0
                } else {
                    0.0
                }
            } else {
                let t: f32 = ((z - start) / (end - start).abs().max(1e-6)).clamp(0.0, 1.0);
                1.0 - (1.0 - t).powf(1.0 + density * 3.0)
            };
            factor = (factor * opacity).clamp(0.0, 1.0);
            let (color, alpha) = unpremul(data[index]);
            let out_alpha = if background && foggy_background {
                alpha + (1.0 - alpha) * factor
            } else {
                alpha
            };
            let out_color = [
                color[0] + (fog[0] - color[0]) * factor,
                color[1] + (fog[1] - color[1]) * factor,
                color[2] + (fog[2] - color[2]) * factor,
            ];
            data[index] = premul(out_color, out_alpha);
        }
    }
    // Our pipeline stores straight RGBA; convert the premultiplied result back.
    for px in &mut data {
        let (color, alpha) = unpremul(*px);
        *px = [color[0], color[1], color[2], alpha];
    }
    *image = from_float(&data, width, height);
}
