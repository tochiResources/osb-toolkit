//! Builders for the WGSL kernel pass layouts in `shaders/gpu.wgsl`.

use crate::{GpuEffect, GpuPass};

pub const OP_INVERT: u32 = 0;
pub const OP_FILL: u32 = 1;
pub const OP_TINT: u32 = 2;
pub const OP_BRIGHTNESS_CONTRAST: u32 = 3;
pub const OP_EXPOSURE: u32 = 4;
pub const OP_LEVELS: u32 = 5;
pub const OP_HUE_SATURATION: u32 = 6;
pub const OP_VIGNETTE: u32 = 7;
pub const OP_THRESHOLD: u32 = 8;
pub const OP_POSTERIZE: u32 = 9;
pub const OP_BLUR_H: u32 = 10;
pub const OP_BLUR_V: u32 = 11;
pub const OP_LENS_FLARE: u32 = 12;
pub const OP_LIGHT_RAYS: u32 = 13;
pub const OP_LIGHT_SWEEP: u32 = 14;
pub const OP_LIGHTNING: u32 = 15;
pub const OP_ANAGLYPH: u32 = 16;
pub const OP_NOISE: u32 = 17;
pub const OP_SHARPEN: u32 = 18;
pub const OP_LUMETRI: u32 = 19;
pub const OP_GLITCH: u32 = 20;

fn put_float(pass: &mut GpuPass, index: usize, value: f32) {
    pass.floats[index] = value;
}

pub fn effect(name: &str, passes: Vec<GpuPass>) -> GpuEffect {
    GpuEffect {
        name: name.to_string(),
        passes,
    }
}

pub fn invert(blend: f32) -> GpuPass {
    GpuPass::new(OP_INVERT).float(0, blend)
}

pub fn fill(color: [f32; 4], opacity: f32) -> GpuPass {
    let mut pass = GpuPass::new(OP_FILL);
    for (i, value) in color.iter().enumerate() {
        pass.floats[i] = *value;
    }
    pass.floats[3] = opacity;
    pass
}

pub fn tint(black: [f32; 3], white: [f32; 3], amount: f32) -> GpuPass {
    let mut pass = GpuPass::new(OP_TINT);
    pass.floats[..3].copy_from_slice(&black);
    pass.floats[4..7].copy_from_slice(&white);
    pass.floats[8] = amount;
    pass
}

pub fn brightness_contrast(offset: f32, factor: f32) -> GpuPass {
    GpuPass::new(OP_BRIGHTNESS_CONTRAST)
        .float(0, offset)
        .float(1, factor)
}

pub fn exposure(factor: f32, offset: f32, gamma: f32) -> GpuPass {
    GpuPass::new(OP_EXPOSURE)
        .float(0, factor)
        .float(1, offset)
        .float(2, gamma)
}

pub fn levels(
    input_black: f32,
    input_white: f32,
    gamma: f32,
    output_black: f32,
    output_white: f32,
) -> GpuPass {
    let mut pass = GpuPass::new(OP_LEVELS);
    for (i, value) in [input_black, input_white, gamma, output_black, output_white]
        .iter()
        .enumerate()
    {
        pass.floats[i] = *value;
    }
    pass
}

pub fn hue_saturation(hue_shift: f32, saturation_shift: f32, light_shift: f32) -> GpuPass {
    GpuPass::new(OP_HUE_SATURATION)
        .float(0, hue_shift)
        .float(1, saturation_shift)
        .float(2, light_shift)
}

pub fn vignette(amount: f32, midpoint: f32, roundness: f32, feather: f32) -> GpuPass {
    GpuPass::new(OP_VIGNETTE)
        .float(0, amount)
        .float(1, midpoint)
        .float(2, roundness)
        .float(3, feather)
}

pub fn threshold(level: f32, softness: f32) -> GpuPass {
    GpuPass::new(OP_THRESHOLD)
        .float(0, level)
        .float(1, softness)
}

pub fn posterize(levels: f32) -> GpuPass {
    GpuPass::new(OP_POSTERIZE).float(0, levels)
}

pub fn blur(radius: f32, vertical: bool) -> GpuPass {
    GpuPass::new(if vertical { OP_BLUR_V } else { OP_BLUR_H }).float(0, radius)
}

pub fn lens_flare(center: [f32; 2], radius: f32, color: [f32; 3], intensity: f32) -> GpuPass {
    let mut pass = GpuPass::new(OP_LENS_FLARE);
    put_float(&mut pass, 0, center[0]);
    put_float(&mut pass, 1, center[1]);
    put_float(&mut pass, 2, radius);
    pass.floats[3..6].copy_from_slice(&color);
    pass.floats[6] = intensity;
    pass
}

pub fn light_rays(center: [f32; 2], strength: f32, color: [f32; 3]) -> GpuPass {
    let mut pass = GpuPass::new(OP_LIGHT_RAYS);
    put_float(&mut pass, 0, center[0]);
    put_float(&mut pass, 1, center[1]);
    put_float(&mut pass, 2, strength);
    pass.floats[3..6].copy_from_slice(&color);
    pass
}

pub fn light_sweep(
    position: f32,
    width: f32,
    angle_radians: f32,
    color: [f32; 3],
    intensity: f32,
) -> GpuPass {
    let mut pass = GpuPass::new(OP_LIGHT_SWEEP);
    put_float(&mut pass, 0, position);
    put_float(&mut pass, 1, width);
    put_float(&mut pass, 2, angle_radians);
    pass.floats[3..6].copy_from_slice(&color);
    pass.floats[6] = intensity;
    pass
}

pub fn lightning(time: f32, seed: u32, color: [f32; 3], intensity: f32) -> GpuPass {
    let mut pass = GpuPass::new(OP_LIGHTNING);
    put_float(&mut pass, 0, time);
    put_float(&mut pass, 2, seed as f32);
    pass.ints[2] = seed;
    pass.floats[3..6].copy_from_slice(&color);
    pass.floats[6] = intensity;
    pass
}

pub fn anaglyph(offset: f32, strength: f32) -> GpuPass {
    GpuPass::new(OP_ANAGLYPH)
        .float(0, offset)
        .float(1, strength)
}

pub fn noise(seed: u32, amount: f32, monochrome: bool) -> GpuPass {
    GpuPass::new(OP_NOISE)
        .int(0, seed)
        .int(1, u32::from(monochrome))
        .float(1, amount)
}

pub fn sharpen(amount: f32) -> GpuPass {
    GpuPass::new(OP_SHARPEN).float(0, amount)
}

/// Simplified Lumetri Color grading pass.
#[derive(Debug, Clone, Default, PartialEq)]
pub struct LumetriPass {
    pub hdr: bool,
    pub hdr_white: f32,
    pub hdr_specular: f32,
    pub temperature: f32,
    pub tint: f32,
    pub exposure: f32,
    pub contrast: f32,
    pub highlights: f32,
    pub shadows: f32,
    pub whites: f32,
    pub blacks: f32,
    pub saturation: f32,
    pub look: u32,
    pub look_intensity: f32,
    pub faded_film: f32,
    pub vibrance: f32,
    pub creative_saturation: f32,
    pub tint_balance: f32,
    pub shadow_tint: [f32; 3],
    pub highlight_tint: [f32; 3],
    pub shadows_wheel: [f32; 3],
    pub midtones_wheel: [f32; 3],
    pub highlights_wheel: [f32; 3],
    pub vignette_amount: f32,
    pub vignette_midpoint: f32,
    pub vignette_roundness: f32,
    pub vignette_feather: f32,
    /// Optional 4 x 256 RGB master/red/green/blue LUT.
    pub curves: Option<Vec<f32>>,
    /// HSL Secondary key controls and mask display.
    pub hue_enabled: bool,
    pub hue_center: f32,
    pub hue_range: f32,
    pub hue_softness: f32,
    pub saturation_enabled: bool,
    pub saturation_low: f32,
    pub saturation_high: f32,
    pub saturation_softness: f32,
    pub lightness_enabled: bool,
    pub lightness_low: f32,
    pub lightness_high: f32,
    pub lightness_softness: f32,
    pub show_mask: bool,
    pub mask_style: u32,
    pub invert_mask: bool,
    pub secondary_temperature: f32,
    pub secondary_tint: f32,
    pub secondary_contrast: f32,
    pub secondary_saturation: f32,
    pub secondary_wheel: [f32; 3],
}

impl LumetriPass {
    pub fn into_pass(self) -> GpuPass {
        let mut pass = GpuPass::new(OP_LUMETRI);
        pass.ints[0] = u32::from(self.hdr);
        pass.ints[1] = self.look;
        pass.floats[0] = self.temperature;
        pass.floats[1] = self.tint;
        pass.floats[2] = self.exposure;
        pass.floats[3] = self.contrast;
        pass.floats[4] = self.highlights;
        pass.floats[5] = self.shadows;
        pass.floats[6] = self.whites;
        pass.floats[7] = self.blacks;
        pass.floats[8] = self.saturation;
        pass.floats[9] = self.look_intensity;
        pass.floats[10] = self.faded_film;
        pass.floats[11] = self.vibrance;
        pass.floats[12] = self.creative_saturation;
        pass.floats[13] = self.vignette_amount;
        pass.floats[14] = self.vignette_midpoint;
        pass.floats[15] = self.vignette_roundness;
        pass.floats[16] = self.vignette_feather;
        pass.floats[19] = self.tint_balance;
        pass.floats[20] = self.hdr_white;
        pass.floats[21] = self.hdr_specular;
        for i in 0..3 {
            pass.floats[24 + i] = self.shadow_tint[i];
            pass.floats[27 + i] = self.highlight_tint[i];
            pass.floats[30 + i] = self.shadows_wheel[i];
            pass.floats[33 + i] = self.midtones_wheel[i];
            pass.floats[36 + i] = self.highlights_wheel[i];
        }
        pass.ints[2] = u32::from(self.hue_enabled);
        pass.ints[3] = u32::from(self.saturation_enabled);
        pass.ints[4] = u32::from(self.lightness_enabled);
        pass.ints[5] = u32::from(self.show_mask);
        pass.ints[6] = self.mask_style;
        pass.ints[7] = u32::from(self.invert_mask);
        pass.floats[39] = self.hue_center;
        pass.floats[40] = self.hue_range;
        pass.floats[41] = self.hue_softness;
        pass.floats[42] = self.saturation_low;
        pass.floats[43] = self.saturation_high;
        pass.floats[44] = self.saturation_softness;
        pass.floats[45] = self.lightness_low;
        pass.floats[46] = self.lightness_high;
        pass.floats[47] = self.lightness_softness;
        pass.floats[48] = self.secondary_temperature;
        pass.floats[49] = self.secondary_tint;
        pass.floats[50] = self.secondary_contrast;
        pass.floats[51] = self.secondary_saturation;
        for i in 0..3 {
            pass.floats[52 + i] = self.secondary_wheel[i];
        }
        pass.table = self.curves.unwrap_or_default();
        pass
    }
}

/// GPU-only stylised effects: these have no CPU implementation, so CPU mode
/// reports them as skipped.
pub const GPU_ONLY_EFFECT_IDS: &[&str] = &[
    "lens-flare",
    "light-rays",
    "light-sweep",
    "lightning",
    "glitch",
];

pub fn is_gpu_only(name: &str) -> bool {
    let lower = name.to_ascii_lowercase();
    GPU_ONLY_EFFECT_IDS.iter().any(|id| lower.contains(id))
        || lower.contains("lens flare")
        || lower.contains("light rays")
        || lower.contains("light sweep")
        || lower.contains("advanced lightning")
        || lower.contains("3d glasses")
}
