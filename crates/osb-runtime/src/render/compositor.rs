use std::collections::HashMap;

use rayon::prelude::*;

use crate::assets::TextureStore;
use crate::common::StoryboardField;
use crate::math::Vec2;
use crate::storyboarding::{OsbOrigin, Storyboard};

/// How the compositor parallelizes a frame.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum Concurrency {
    /// Use all available parallelism (default), clamped to the frame height.
    #[default]
    Auto,
    /// Use exactly this many worker bands (at least 1).
    Fixed(usize),
    /// Render single-threaded.
    Off,
}

/// Parameters for a single composited frame.
#[derive(Debug, Clone)]
pub struct RenderOptions {
    pub width: u32,
    pub height: u32,
    /// Playfield time in milliseconds.
    pub time: f64,
    /// Concurrency policy; defaults to [`Concurrency::Auto`].
    pub concurrency: Concurrency,
    /// GPU compositing options. `None` (the default) renders on the CPU; `Some` uses the GPU
    /// when a hardware adapter is available and falls back to the CPU otherwise.
    pub gpu: Option<osb_gpu::GpuOptions>,
}

impl RenderOptions {
    pub fn new(width: u32, height: u32, time: f64) -> Self {
        RenderOptions {
            width,
            height,
            time,
            concurrency: Concurrency::Auto,
            gpu: None,
        }
    }

    pub fn with_gpu(mut self, gpu: Option<osb_gpu::GpuOptions>) -> Self {
        self.gpu = gpu;
        self
    }
}

/// One flattened rendering group for [`render_passes`]: every sprite of
/// `storyboard` is composited together first, then the group's resulting
/// image is blended at `opacity`.
pub struct RenderPass<'a> {
    pub storyboard: &'a Storyboard,
    pub opacity: f64,
}

impl<'a> RenderPass<'a> {
    pub fn new(storyboard: &'a Storyboard, opacity: f64) -> Self {
        RenderPass {
            storyboard,
            opacity,
        }
    }
}

/// Renders several flattened groups in order, blending each group's composite
/// at its own opacity. This keeps translucent groups from showing through
/// their own overlapping sprites (unlike multiplying each sprite's alpha).
pub fn render_passes(
    passes: &[RenderPass<'_>],
    resolution: Vec2,
    textures: &TextureStore,
    options: RenderOptions,
) -> Vec<u8> {
    let width = options.width as usize;
    let height = options.height as usize;
    if width == 0 || height == 0 {
        return Vec::new();
    }
    let mut output = vec![0u8; width * height * 4];
    let mut has_content = false;
    for pass in passes {
        let opacity = pass.opacity.clamp(0.0, 1.0);
        if opacity <= 0.0 || !opacity.is_finite() {
            continue;
        }
        let source = render(pass.storyboard, resolution, textures, options.clone());
        if !has_content && opacity >= 1.0 {
            output = source;
            has_content = true;
            continue;
        }
        blend_over(&mut output, &source, opacity);
        has_content = true;
    }
    output
}

/// Source-over blends a non-premultiplied RGBA `source` frame over `output`
/// with the source alpha multiplied by `opacity`.
fn blend_over(output: &mut [u8], source: &[u8], opacity: f64) {
    for index in (0..output.len().min(source.len())).step_by(4) {
        let dst = &mut output[index..index + 4];
        let src = &source[index..index + 4];
        let source_alpha = src[3] as f64 / 255.0 * opacity;
        if source_alpha <= 0.0 {
            continue;
        }
        let dst_alpha = dst[3] as f64 / 255.0;
        let inv = 1.0 - source_alpha;
        let out_alpha = source_alpha + dst_alpha * inv;
        if out_alpha <= 0.0 {
            dst.copy_from_slice(&[0, 0, 0, 0]);
            continue;
        }
        let dst_weight = dst_alpha * inv;
        for channel in 0..3 {
            let src_c = src[channel] as f64 / 255.0;
            let dst_c = dst[channel] as f64 / 255.0;
            dst[channel] = clamp8((src_c * source_alpha + dst_c * dst_weight) / out_alpha);
        }
        dst[3] = clamp8(out_alpha);
    }
}

/// Composites every visible sprite of `storyboard` into an RGBA8 frame at
/// `options.time`, uniformly scaling the storyboard `resolution` field to fit
/// the output while preserving aspect ratio.
///
/// Storyboard coordinates are always centered on [`StoryboardField::CENTRE`]
/// (`320, 240`). A `640x480` compact field spans `0..640 x 0..480`; the default
/// `854x480` widescreen field spans `(-107, 0)..(747, 480)`, so widescreen
/// content fills a 16:9 output without stretching.
///
/// The frame is split into horizontal bands that render concurrently; each
/// band draws every sprite clipped to its rows, matching single-threaded output.
pub fn render(
    storyboard: &Storyboard,
    resolution: Vec2,
    textures: &TextureStore,
    options: RenderOptions,
) -> Vec<u8> {
    let width = options.width as usize;
    let height = options.height as usize;
    if width == 0 || height == 0 {
        return Vec::new();
    }
    let (scale, offset) = view_transform(resolution, options.width, options.height);
    if let Some(gpu_options) = &options.gpu {
        if let Ok(Some(frame)) =
            render_gpu(storyboard, textures, &options, gpu_options, scale, offset)
        {
            return frame;
        }
    }
    let mut frame = vec![0u8; width * height * 4];

    let bands = resolve_bands(options.concurrency, height);
    let rows_per_band = height.div_ceil(bands);
    let bytes_per_band = rows_per_band * width * 4;

    frame
        .par_chunks_mut(bytes_per_band)
        .enumerate()
        .for_each(|(index, chunk)| {
            let row_start = index * rows_per_band;
            let band_rows = chunk.len() / (width * 4);
            for layer in storyboard.layers() {
                for sprite in layer.sprites() {
                    if sprite.exclude || !sprite.is_alive_at(options.time) {
                        continue;
                    }
                    let animation_path = sprite.animation_texture_path_at(options.time);
                    let (key, texture) = match animation_path
                        .as_deref()
                        .and_then(|path| textures.get(path).map(|texture| (path, texture)))
                    {
                        Some(found) => found,
                        None => match textures.get(&sprite.texture_path) {
                            Some(texture) => (sprite.texture_path.as_str(), texture),
                            None => continue,
                        },
                    };
                    draw_sprite(
                        chunk,
                        width,
                        row_start,
                        band_rows,
                        &options,
                        sprite,
                        texture,
                        textures.is_smooth(key),
                        scale,
                        offset,
                    );
                }
            }
        });

    frame
}

/// Uniform scale and output-space offset for a playfield `resolution`: the
/// storyboard stays aspect-correct, centered in the output frame.
fn view_transform(resolution: Vec2, width: u32, height: u32) -> (f64, Vec2) {
    let field_x = if resolution.x.is_finite() && resolution.x > 0.0 {
        resolution.x
    } else {
        width as f64
    };
    let field_y = if resolution.y.is_finite() && resolution.y > 0.0 {
        resolution.y
    } else {
        height as f64
    };
    let scale = (width as f64 / field_x).min(height as f64 / field_y);
    // The canonical widescreen field (854x480) is centered on the storyboard
    // centre (320, 240), so its bounds span -107..747 in x. Other/custom field
    // sizes keep a zero-based coordinate domain centered on their own half size.
    let (center_x, center_y) = if (field_x - StoryboardField::SIZE_WIDESCREEN.x).abs() < 0.5
        && (field_y - StoryboardField::HEIGHT).abs() < 0.5
    {
        (StoryboardField::CENTRE.x, StoryboardField::CENTRE.y)
    } else {
        (field_x * 0.5, field_y * 0.5)
    };
    let offset = Vec2::new(
        width as f64 * 0.5 - center_x * scale,
        height as f64 * 0.5 - center_y * scale,
    );
    (scale, offset)
}

#[allow(clippy::too_many_arguments)]
fn render_gpu(
    storyboard: &Storyboard,
    textures: &TextureStore,
    options: &RenderOptions,
    gpu_options: &osb_gpu::GpuOptions,
    view_scale: f64,
    offset: Vec2,
) -> Result<Option<Vec<u8>>, osb_gpu::GpuError> {
    let mut texture_indices: HashMap<String, usize> = HashMap::new();
    let mut gpu_textures: Vec<osb_gpu::SpriteTexture<'_>> = Vec::new();
    let mut gpu_sprites: Vec<osb_gpu::RenderSprite> = Vec::new();
    for layer in storyboard.layers() {
        for sprite in layer.sprites() {
            if sprite.exclude || !sprite.is_alive_at(options.time) {
                continue;
            }
            let animation_path = sprite.animation_texture_path_at(options.time);
            let (key, texture) = match animation_path
                .as_deref()
                .and_then(|path| textures.get(path).map(|texture| (path, texture)))
            {
                Some(found) => found,
                None => match textures.get(&sprite.texture_path) {
                    Some(texture) => (sprite.texture_path.as_str(), texture),
                    None => continue,
                },
            };
            let opacity = sprite.opacity_at(options.time);
            if opacity <= 0.0 {
                continue;
            }
            let scale = sprite.scale_at(options.time);
            if scale.x == 0.0 || scale.y == 0.0 {
                continue;
            }
            let Some((cache_name, _)) = textures.get_entry(key) else {
                continue;
            };
            let index = match texture_indices.get(key) {
                Some(&index) => index,
                None => {
                    let index = gpu_textures.len();
                    texture_indices.insert(key.to_string(), index);
                    // Uploaded once per texture store, not on every frame.
                    let mut uploaded =
                        osb_gpu::SpriteTexture::new(texture.width, texture.height, &texture.pixels)
                            .cached(textures.id(), cache_name);
                    if textures.is_smooth(key) {
                        uploaded = uploaded.smooth();
                    }
                    gpu_textures.push(uploaded);
                    index
                }
            };
            let position = sprite.position_at(options.time);
            let rotation = sprite.rotation_at(options.time);
            let color = sprite.color_at(options.time);
            let anchor_vec = crate::storyboarding::OsbSprite::get_origin_vector(
                sprite.origin,
                texture.width as f64,
                texture.height as f64,
            ) + sprite.anchor_at(options.time);
            let screen_position = Vec2::new(
                offset.x + position.x * view_scale,
                offset.y + position.y * view_scale,
            );
            gpu_sprites.push(osb_gpu::RenderSprite {
                texture: index,
                position: [screen_position.x as f32, screen_position.y as f32],
                scale: [(scale.x * view_scale) as f32, (scale.y * view_scale) as f32],
                anchor: [anchor_vec.x as f32, anchor_vec.y as f32],
                rotation: rotation as f32,
                color: [
                    color.r as f32,
                    color.g as f32,
                    color.b as f32,
                    (opacity * color.a) as f32,
                ],
                additive: sprite.additive_at(options.time),
                flip_h: sprite.flip_h_at(options.time),
                flip_v: sprite.flip_v_at(options.time),
            });
        }
    }
    // Sprites were transformed into output pixel space above, so the GPU
    // viewport resolution is the output size itself.
    let viewport = [options.width as f32, options.height as f32];
    osb_gpu::render_sprites(
        gpu_options,
        options.width,
        options.height,
        viewport,
        &gpu_textures,
        &gpu_sprites,
    )
}

fn resolve_bands(concurrency: Concurrency, height: usize) -> usize {
    let requested = match concurrency {
        Concurrency::Off => 1,
        Concurrency::Fixed(count) => count.max(1),
        Concurrency::Auto => std::thread::available_parallelism()
            .map(|count| count.get())
            .unwrap_or(1),
    };
    requested.clamp(1, height.max(1)).min(64)
}

#[allow(clippy::too_many_arguments)]
fn draw_sprite(
    frame: &mut [u8],
    frame_width: usize,
    row_start: usize,
    band_rows: usize,
    options: &RenderOptions,
    sprite: &crate::storyboarding::OsbSprite,
    texture: &crate::assets::Texture,
    smooth: bool,
    view_scale: f64,
    offset: Vec2,
) {
    if !sprite.is_alive_at(options.time) {
        return;
    }
    let opacity = sprite.opacity_at(options.time);
    if opacity <= 0.0 {
        return;
    }
    let position = sprite.position_at(options.time);
    let scale = sprite.scale_at(options.time);
    if scale.x == 0.0 || scale.y == 0.0 {
        return;
    }
    let rotation = sprite.rotation_at(options.time);
    let color = sprite.color_at(options.time);
    let additive = sprite.additive_at(options.time);
    let flip_h = sprite.flip_h_at(options.time);
    let flip_v = sprite.flip_v_at(options.time);

    let size = Vec2::new(
        texture.width as f64 * scale.x,
        texture.height as f64 * scale.y,
    );
    // The effective anchor is the enum origin offset plus the animatable anchor
    // channel, both in texture pixels; scaled into the sprite's local space.
    let anchor_vec = crate::storyboarding::OsbSprite::get_origin_vector(
        sprite.origin,
        texture.width as f64,
        texture.height as f64,
    ) + sprite.anchor_at(options.time);
    let anchor = Vec2::new(anchor_vec.x * scale.x, anchor_vec.y * scale.y);
    let (sin, cos) = (-rotation).sin_cos();

    let to_texel = |output_x: f64, output_y: f64| -> Option<Vec2> {
        let osu = Vec2::new(
            (output_x - offset.x) / view_scale,
            (output_y - offset.y) / view_scale,
        );
        let v = osu - position;
        let u = Vec2::new(v.x * cos - v.y * sin, v.x * sin + v.y * cos);
        let local = Vec2::new(u.x + anchor.x, u.y + anchor.y);
        let texel = Vec2::new(local.x / scale.x, local.y / scale.y);
        if texel.x < 0.0
            || texel.y < 0.0
            || texel.x >= texture.width as f64
            || texel.y >= texture.height as f64
        {
            None
        } else {
            Some(texel)
        }
    };

    let corners = [
        Vec2::new(-anchor.x, -anchor.y),
        Vec2::new(size.x - anchor.x, -anchor.y),
        Vec2::new(-anchor.x, size.y - anchor.y),
        Vec2::new(size.x - anchor.x, size.y - anchor.y),
    ];
    let (rot_sin, rot_cos) = (rotation).sin_cos();
    let mut min_x = f64::MAX;
    let mut min_y = f64::MAX;
    let mut max_x = f64::MIN;
    let mut max_y = f64::MIN;
    for corner in corners {
        let rotated = Vec2::new(
            corner.x * rot_cos - corner.y * rot_sin,
            corner.x * rot_sin + corner.y * rot_cos,
        );
        let output = Vec2::new(
            offset.x + (position.x + rotated.x) * view_scale,
            offset.y + (position.y + rotated.y) * view_scale,
        );
        min_x = min_x.min(output.x);
        min_y = min_y.min(output.y);
        max_x = max_x.max(output.x);
        max_y = max_y.max(output.y);
    }

    // Clip the sprite's bounding box to this band's rows.
    let band_top = row_start as f64;
    let band_bottom = (row_start + band_rows) as f64;
    let x0 = min_x.floor().max(0.0) as usize;
    let y0 = min_y.floor().max(band_top).max(0.0) as usize;
    let x1 = max_x.ceil().min(options.width as f64) as usize;
    let y1 = max_y.ceil().min(band_bottom).min(options.height as f64) as usize;
    if y1 <= y0 || x1 <= x0 {
        return;
    }

    for y in y0..y1 {
        for x in x0..x1 {
            let Some(texel) = to_texel(x as f64 + 0.5, y as f64 + 0.5) else {
                continue;
            };
            let [r, g, b, a] = if smooth {
                let sample_x = if flip_h {
                    texture.width as f64 - texel.x
                } else {
                    texel.x
                };
                let sample_y = if flip_v {
                    texture.height as f64 - texel.y
                } else {
                    texel.y
                };
                texture.sample_linear(sample_x, sample_y)
            } else {
                let sample_x = if flip_h {
                    texture.width as f64 - 1.0 - texel.x.floor()
                } else {
                    texel.x
                };
                let sample_y = if flip_v {
                    texture.height as f64 - 1.0 - texel.y.floor()
                } else {
                    texel.y
                };
                texture.sample(sample_x.floor(), sample_y.floor())
            };
            let alpha = (a as f64 / 255.0) * opacity * color.a;
            if alpha <= 0.0 {
                continue;
            }
            let index = ((y - row_start) * frame_width + x) * 4;
            let src_r = (r as f64 / 255.0) * color.r;
            let src_g = (g as f64 / 255.0) * color.g;
            let src_b = (b as f64 / 255.0) * color.b;
            if additive {
                frame[index] = clamp8(frame[index] as f64 / 255.0 + src_r * alpha);
                frame[index + 1] = clamp8(frame[index + 1] as f64 / 255.0 + src_g * alpha);
                frame[index + 2] = clamp8(frame[index + 2] as f64 / 255.0 + src_b * alpha);
                frame[index + 3] = clamp8(frame[index + 3] as f64 / 255.0 + alpha);
            } else {
                let inv = 1.0 - alpha;
                frame[index] = clamp8(src_r * alpha + (frame[index] as f64 / 255.0) * inv);
                frame[index + 1] = clamp8(src_g * alpha + (frame[index + 1] as f64 / 255.0) * inv);
                frame[index + 2] = clamp8(src_b * alpha + (frame[index + 2] as f64 / 255.0) * inv);
                frame[index + 3] = clamp8(alpha + (frame[index + 3] as f64 / 255.0) * inv);
            }
        }
    }
}

fn clamp8(value: f64) -> u8 {
    (value.clamp(0.0, 1.0) * 255.0).round() as u8
}

/// Convenience: the anchor origin of a sprite (used by tests and adapters).
pub fn origin_anchor(origin: OsbOrigin) -> (f64, f64) {
    origin.anchor()
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::assets::Texture;
    use crate::storyboarding::{OsbLayer, OsbOrigin, Storyboard};

    fn solid_frame(concurrency: Concurrency) -> Vec<u8> {
        let mut storyboard = Storyboard::new();
        storyboard
            .layer(OsbLayer::Background)
            .create_sprite_at("sb/white.png", OsbOrigin::TopLeft, Vec2::ZERO)
            .fade(0.0, 1.0, 1.0, 1.0, crate::animations::OsbEasing::None);
        let mut textures = TextureStore::new();
        textures.insert(
            "sb/white.png",
            Texture::new(2, 2, [255, 0, 0, 255].repeat(4)),
        );
        render(
            &storyboard,
            Vec2::new(2.0, 2.0),
            &textures,
            RenderOptions {
                width: 2,
                height: 2,
                time: 0.0,
                concurrency,
                gpu: None,
            },
        )
    }

    #[test]
    fn sprites_are_not_drawn_outside_their_command_lifetime() {
        let mut storyboard = Storyboard::new();
        storyboard
            .layer(OsbLayer::Background)
            .create_sprite_at("sb/white.png", OsbOrigin::TopLeft, Vec2::ZERO)
            .fade(0.0, 100.0, 1.0, 1.0, crate::animations::OsbEasing::None);
        let mut textures = TextureStore::new();
        textures.insert(
            "sb/white.png",
            Texture::new(2, 2, [255, 0, 0, 255].repeat(4)),
        );
        let options = |time: f64| RenderOptions {
            width: 2,
            height: 2,
            time,
            concurrency: Concurrency::Off,
            gpu: None,
        };
        let inside = render(&storyboard, Vec2::new(2.0, 2.0), &textures, options(50.0));
        assert_eq!(&inside[0..4], &[255, 0, 0, 255]);
        let after = render(&storyboard, Vec2::new(2.0, 2.0), &textures, options(500.0));
        assert!(after.iter().all(|&byte| byte == 0));
    }

    #[test]
    fn solid_sprite_fills_expected_region() {
        let frame = solid_frame(Concurrency::Off);
        assert_eq!(&frame[0..4], &[255, 0, 0, 255]);
    }

    fn square_sprite(origin: OsbOrigin, position: Vec2, side: u32) -> (Storyboard, TextureStore) {
        let mut storyboard = Storyboard::new();
        storyboard
            .layer(OsbLayer::Foreground)
            .create_sprite_at("sb/square.png", origin, position);
        let mut textures = TextureStore::new();
        let mut pixels = Vec::new();
        for _ in 0..side * side {
            pixels.extend_from_slice(&[255, 0, 0, 255]);
        }
        textures.insert("sb/square.png", Texture::new(side, side, pixels));
        (storyboard, textures)
    }

    fn red_bounds(frame: &[u8], width: u32, height: u32) -> Option<(u32, u32, u32, u32)> {
        let mut bounds: Option<(u32, u32, u32, u32)> = None;
        for y in 0..height {
            for x in 0..width {
                let index = ((y * width + x) * 4) as usize;
                if frame[index] > 200 && frame[index + 3] > 0 {
                    bounds = Some(match bounds {
                        Some((min_x, min_y, max_x, max_y)) => {
                            (min_x.min(x), min_y.min(y), max_x.max(x), max_y.max(y))
                        }
                        None => (x, y, x, y),
                    });
                }
            }
        }
        bounds
    }

    #[test]
    fn render_preserves_aspect_ratio_and_centers_the_playfield() {
        let (storyboard, textures) = square_sprite(OsbOrigin::TopLeft, Vec2::ZERO, 32);
        let frame = render(
            &storyboard,
            Vec2::new(640.0, 480.0),
            &textures,
            RenderOptions::new(640, 360, 0.0),
        );
        let Some((min_x, min_y, max_x, max_y)) = red_bounds(&frame, 640, 360) else {
            panic!("sprite was not drawn");
        };
        // A 640x480 playfield fits a 640x360 frame at 0.75 scale with an
        // 80px horizontal margin: the 32px square stays 24x24 at (80, 0).
        assert_eq!(
            (min_x, min_y, max_x - min_x + 1, max_y - min_y + 1),
            (80, 0, 24, 24)
        );

        let (storyboard, textures) = square_sprite(OsbOrigin::Centre, Vec2::new(320.0, 240.0), 32);
        let frame = render(
            &storyboard,
            Vec2::new(640.0, 480.0),
            &textures,
            RenderOptions::new(640, 360, 0.0),
        );
        let Some((min_x, min_y, max_x, max_y)) = red_bounds(&frame, 640, 360) else {
            panic!("centred sprite was not drawn");
        };
        assert_eq!(
            (min_x, min_y, max_x - min_x + 1, max_y - min_y + 1),
            (308, 168, 24, 24)
        );

        // The widescreen field spans x = -107..747 around the same centre.
        let (storyboard, textures) = square_sprite(OsbOrigin::TopLeft, Vec2::new(-107.0, 0.0), 32);
        let frame = render(
            &storyboard,
            StoryboardField::SIZE_WIDESCREEN,
            &textures,
            RenderOptions::new(640, 360, 0.0),
        );
        let Some((min_x, min_y, max_x, max_y)) = red_bounds(&frame, 640, 360) else {
            panic!("widescreen sprite was not drawn");
        };
        assert_eq!(
            (min_x, min_y, max_x - min_x + 1, max_y - min_y + 1),
            (0, 0, 24, 24)
        );

        let (storyboard, textures) = square_sprite(OsbOrigin::Centre, Vec2::new(320.0, 240.0), 32);
        let gpu_frame = render(
            &storyboard,
            Vec2::new(640.0, 480.0),
            &textures,
            RenderOptions::new(640, 360, 0.0).with_gpu(Some(osb_gpu::GpuOptions::default())),
        );
        let Some((min_x, min_y, max_x, max_y)) = red_bounds(&gpu_frame, 640, 360) else {
            panic!("gpu or fallback sprite was not drawn");
        };
        assert_eq!(
            (min_x, min_y, max_x - min_x + 1, max_y - min_y + 1),
            (308, 168, 24, 24)
        );
    }

    #[test]
    fn parallel_matches_single_threaded() {
        assert_eq!(
            solid_frame(Concurrency::Off),
            solid_frame(Concurrency::Fixed(4))
        );
        assert_eq!(
            solid_frame(Concurrency::Off),
            solid_frame(Concurrency::Auto)
        );
    }

    #[test]
    fn missing_texture_is_skipped() {
        let mut storyboard = Storyboard::new();
        storyboard
            .layer(OsbLayer::Background)
            .create_sprite("sb/missing.png", OsbOrigin::Centre);
        let textures = TextureStore::new();
        let frame = render(
            &storyboard,
            Vec2::new(4.0, 4.0),
            &textures,
            RenderOptions::new(4, 4, 0.0),
        );
        assert!(frame.iter().all(|&byte| byte == 0));
    }

    fn top_left_red_frame(anchor: Vec2) -> Vec<u8> {
        let mut storyboard = Storyboard::new();
        let sprite = storyboard.layer(OsbLayer::Background).create_sprite_at(
            "sb/corner.png",
            OsbOrigin::TopLeft,
            Vec2::ZERO,
        );
        sprite.set_anchor(anchor);
        let mut textures = TextureStore::new();
        // A 2x2 texture with only the top-left texel opaque red.
        textures.insert(
            "sb/corner.png",
            Texture::new(
                2,
                2,
                vec![255, 0, 0, 255, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
            ),
        );
        render(
            &storyboard,
            Vec2::new(4.0, 4.0),
            &textures,
            RenderOptions::new(4, 4, 0.0),
        )
    }

    #[test]
    fn grouped_passes_blend_whole_composites_at_their_opacity() {
        let mut textures = TextureStore::new();
        textures.insert("sb/red.png", Texture::new(2, 2, [255, 0, 0, 255].repeat(4)));
        textures.insert(
            "sb/blue.png",
            Texture::new(2, 2, [0, 0, 255, 255].repeat(4)),
        );
        let mut first = Storyboard::new();
        first.layer(OsbLayer::Foreground).create_sprite_at(
            "sb/red.png",
            OsbOrigin::TopLeft,
            Vec2::ZERO,
        );
        first.layer(OsbLayer::Foreground).create_sprite_at(
            "sb/blue.png",
            OsbOrigin::TopLeft,
            Vec2::ZERO,
        );
        let options = RenderOptions {
            width: 2,
            height: 2,
            time: 0.0,
            concurrency: Concurrency::Off,
            gpu: None,
        };
        let frame = render_passes(
            &[RenderPass::new(&first, 0.5)],
            Vec2::new(2.0, 2.0),
            &textures,
            options.clone(),
        );
        // The blue sprite hides the red sprite inside the group; the group
        // itself is then half-transparent, so no red bleeds through.
        assert_eq!(&frame[0..4], &[0, 0, 255, 128]);

        let mut second = Storyboard::new();
        second.layer(OsbLayer::Foreground).create_sprite_at(
            "sb/red.png",
            OsbOrigin::TopLeft,
            Vec2::ZERO,
        );
        let mut third = Storyboard::new();
        third.layer(OsbLayer::Foreground).create_sprite_at(
            "sb/blue.png",
            OsbOrigin::TopLeft,
            Vec2::ZERO,
        );
        let frame = render_passes(
            &[RenderPass::new(&second, 1.0), RenderPass::new(&third, 0.5)],
            Vec2::new(2.0, 2.0),
            &textures,
            options,
        );
        // Half-opaque blue over opaque red blends the two passes over each other.
        assert_eq!(&frame[0..4], &[128, 0, 128, 255]);
    }

    fn ramp_frame(smooth: bool) -> Vec<u8> {
        let mut storyboard = Storyboard::new();
        let sprite = storyboard.layer(OsbLayer::Foreground).create_sprite_at(
            "sb/ramp.png",
            OsbOrigin::TopLeft,
            Vec2::ZERO,
        );
        sprite.initial_scale = Vec2::new(2.0, 2.0);
        let mut textures = TextureStore::new();
        let ramp = Texture::new(2, 1, vec![0, 0, 0, 255, 255, 255, 255, 255]);
        if smooth {
            textures.insert_smooth("sb/ramp.png", ramp);
        } else {
            textures.insert("sb/ramp.png", ramp);
        }
        render(
            &storyboard,
            Vec2::new(4.0, 2.0),
            &textures,
            RenderOptions {
                width: 4,
                height: 2,
                time: 0.0,
                concurrency: Concurrency::Off,
                gpu: None,
            },
        )
    }

    #[test]
    fn storyboard_sprites_keep_nearest_sampling() {
        let frame = ramp_frame(false);
        let row: Vec<u8> = (0..4).map(|x| frame[x * 4]).collect();
        assert_eq!(row, vec![0, 0, 255, 255]);
    }

    #[test]
    fn smooth_textures_are_bilinear_filtered() {
        let frame = ramp_frame(true);
        let row: Vec<u8> = (0..4).map(|x| frame[x * 4]).collect();
        assert_eq!(row, vec![0, 64, 191, 255]);
        let alpha: Vec<u8> = (0..4).map(|x| frame[x * 4 + 3]).collect();
        assert_eq!(alpha, vec![255; 4]);
    }

    #[test]
    fn animated_anchor_offsets_the_sprite() {
        // With no anchor offset the opaque texel lands on output pixel (0, 0).
        assert_eq!(&top_left_red_frame(Vec2::ZERO)[0..4], &[255, 0, 0, 255]);
        // Offsetting the anchor by one texture pixel shifts the sprite content
        // one pixel up/left, so pixel (0, 0) becomes transparent.
        assert_eq!(
            &top_left_red_frame(Vec2::new(1.0, 0.0))[0..4],
            &[0, 0, 0, 0]
        );
    }
}
