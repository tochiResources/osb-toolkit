//! Canonical image library.
//!
//! Decodes and encodes images (PNG/JPEG/BMP/GIF/WebP/TGA), and applies
//! fine-grained processing - resize, crop, arbitrary rotation/flip,
//! grayscale/invert, brightness/contrast/blur/sharpen, median/edge/morphology
//! filters, noise/pixelate/posterize/threshold - plus compositing effects
//! (gradient maps, patterns, bevel, outline, glow, drop shadow) through
//! [`process`]. Images cross the bridge by file path so the JSON contract stays
//! small.

pub mod types;

pub use types::{
    ImageBevel, ImageColor, ImageCrop, ImageDropShadow, ImageGlow, ImageGradientMap, ImageInfo,
    ImageOptions, ImageOutline, ImagePattern, ImagePatternKind, ImageProcessRequest,
};

use image::imageops::FilterType;
use image::DynamicImage;

fn load_image(path: &str) -> Result<DynamicImage, String> {
    let bytes = osb_core::io::read(path).map_err(|error| error.to_string())?;
    image::load_from_memory(&bytes).map_err(|error| error.to_string())
}

fn save_image(image: &DynamicImage, output: &str) -> Result<(), String> {
    let format = image::ImageFormat::from_path(output).map_err(|error| error.to_string())?;
    let mut bytes = Vec::new();
    image
        .write_to(&mut std::io::Cursor::new(&mut bytes), format)
        .map_err(|error| error.to_string())?;
    osb_core::io::write(output, bytes)
        .map(|_| ())
        .map_err(|error| error.to_string())
}

/// Reads an image's metadata.
pub fn image_info(path: &str) -> Result<ImageInfo, String> {
    let image = load_image(path)?;
    Ok(info(&image, path))
}

/// Reads `path`, applies `options`, writes `output`, and returns the result's
/// metadata.
pub fn process(path: &str, output: &str, options: &ImageOptions) -> Result<ImageInfo, String> {
    let mut image = load_image(path)?;
    image = apply(image, options);
    if let Some(parent) = std::path::Path::new(output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }
    save_image(&image, output)?;
    Ok(info(&image, output))
}

/// Applies `options` to an in-memory image (the same pipeline as [`process`]).
pub fn apply_options(image: DynamicImage, options: &ImageOptions) -> DynamicImage {
    apply(image, options)
}

/// Writes an in-memory image to `output`, creating its folder (the extension selects the format).
pub fn write_image(image: &DynamicImage, output: &str) -> Result<(), String> {
    if let Some(parent) = std::path::Path::new(output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }
    save_image(image, output)
}

fn apply(mut image: DynamicImage, options: &ImageOptions) -> DynamicImage {
    image = resize(image, options.resize_width, options.resize_height);
    if let Some(crop) = options.crop {
        let x = crop.x.min(image.width().saturating_sub(1));
        let y = crop.y.min(image.height().saturating_sub(1));
        let width = crop.width.min(image.width() - x).max(1);
        let height = crop.height.min(image.height() - y).max(1);
        image = image.crop_imm(x, y, width, height);
    }
    if let Some(degrees) = options.rotate {
        let quarter = (degrees / 90.0).round();
        if (degrees - quarter * 90.0).abs() < 1e-9 {
            image = match (quarter as i64).rem_euclid(4) {
                1 => image.rotate90(),
                2 => image.rotate180(),
                3 => image.rotate270(),
                _ => image,
            };
        } else if degrees.rem_euclid(360.0) != 0.0 {
            image = rotate_arbitrary(&image, degrees);
        }
    }
    if options.flip_horizontal.unwrap_or(false) {
        image = image.fliph();
    }
    if options.flip_vertical.unwrap_or(false) {
        image = image.flipv();
    }
    if options.grayscale.unwrap_or(false) {
        image = image.grayscale();
    }
    if options.invert.unwrap_or(false) {
        image.invert();
    }
    if let Some(brightness) = options.brightness {
        image = image.brighten((brightness.clamp(-1.0, 1.0) * 255.0) as i32);
    }
    if let Some(contrast) = options.contrast {
        image = image.adjust_contrast(contrast.clamp(-1.0, 1.0) as f32);
    }
    if let Some(sigma) = options.blur {
        if sigma > 0.0 {
            image = image.blur(sigma as f32);
        }
    }
    if let Some(sigma) = options.sharpen {
        if sigma > 0.0 {
            image = image.unsharpen(sigma as f32, 1);
        }
    }
    let image = pixel_ops(image, options);
    apply_effects(image, options)
}

fn pixel_ops(image: DynamicImage, options: &ImageOptions) -> DynamicImage {
    let mut rgba = image.to_rgba8();
    let (width, height) = rgba.dimensions();
    if let Some(gamma) = options.gamma {
        if gamma > 0.0 {
            for pixel in rgba.pixels_mut() {
                for channel in 0..3 {
                    let value = pixel[channel] as f64 / 255.0;
                    pixel[channel] = (value.powf(gamma) * 255.0).clamp(0.0, 255.0) as u8;
                }
            }
        }
    }
    if let Some(threshold) = options.threshold {
        let threshold = (threshold.clamp(0.0, 1.0) * 255.0) as u8;
        for pixel in rgba.pixels_mut() {
            let luma = luma(pixel);
            let value = if luma >= threshold { 255 } else { 0 };
            pixel[0] = value;
            pixel[1] = value;
            pixel[2] = value;
        }
    }
    if let Some(levels) = options.posterize.filter(|levels| *levels > 1) {
        let levels = levels.min(255);
        for pixel in rgba.pixels_mut() {
            for channel in 0..3 {
                let value = pixel[channel] as u32 * levels / 255;
                pixel[channel] = (value * 255 / (levels - 1)).min(255) as u8;
            }
        }
    }
    if let Some(block) = options.pixelate.filter(|block| *block > 1) {
        let block = block.max(1);
        for by in (0..height).step_by(block as usize) {
            for bx in (0..width).step_by(block as usize) {
                let mut sums = [0u32; 4];
                let mut count = 0u32;
                for y in by..(by + block).min(height) {
                    for x in bx..(bx + block).min(width) {
                        let pixel = rgba.get_pixel(x, y);
                        for channel in 0..4 {
                            sums[channel] += pixel[channel] as u32;
                        }
                        count += 1;
                    }
                }
                if count == 0 {
                    continue;
                }
                let average = [
                    (sums[0] / count) as u8,
                    (sums[1] / count) as u8,
                    (sums[2] / count) as u8,
                    (sums[3] / count) as u8,
                ];
                for y in by..(by + block).min(height) {
                    for x in bx..(bx + block).min(width) {
                        rgba.put_pixel(x, y, image::Rgba(average));
                    }
                }
            }
        }
    }
    if let Some(amount) = options.noise.filter(|amount| *amount > 0.0) {
        let amount = amount.clamp(0.0, 1.0) * 255.0;
        for (x, y, pixel) in rgba.enumerate_pixels_mut() {
            let mut seed = (y * width + x)
                .wrapping_mul(1_103_515_245)
                .wrapping_add(12_345);
            seed ^= seed >> 16;
            let noise = ((seed % 255) as f64 / 255.0 - 0.5) * amount;
            for channel in 0..3 {
                pixel[channel] = (pixel[channel] as f64 + noise).clamp(0.0, 255.0) as u8;
            }
        }
    }
    if let Some(radius) = options.median.filter(|radius| *radius > 0) {
        rgba = median_filter(&rgba, radius);
    }
    if let Some(radius) = options.dilate.filter(|radius| *radius > 0) {
        rgba = morph_filter(&rgba, radius, true);
    }
    if let Some(radius) = options.erode.filter(|radius| *radius > 0) {
        rgba = morph_filter(&rgba, radius, false);
    }
    if options.edge.unwrap_or(false) {
        rgba = edge_filter(&rgba);
    }
    DynamicImage::ImageRgba8(rgba)
}

/// Applies the compositing effects (gradient map, pattern, bevel, outline,
/// glow, drop shadow).
fn apply_effects(image: DynamicImage, options: &ImageOptions) -> DynamicImage {
    let mut rgba = image.to_rgba8();
    if let Some(map) = options.gradient_map {
        map_gradient(&mut rgba, map);
    }
    if let Some(pattern) = options.pattern {
        blend_pattern(&mut rgba, pattern);
    }
    if let Some(bevel) = options.bevel {
        bevel_in_place(&mut rgba, bevel);
    }
    if let Some(outline) = options.outline.filter(|outline| outline.width > 0) {
        let ring = outline_mask(&rgba, outline.width);
        let layer = colorize(&ring, outline.color);
        rgba = composite(&layer, &rgba);
    }
    if let Some(glow) = options.glow.filter(|glow| glow.radius > 0) {
        let mut mask = alpha_mask(&rgba);
        if glow.radius > 0 {
            mask = image::imageops::blur(&mask, glow.radius as f32);
        }
        let layer = colorize(&mask, glow.color);
        rgba = composite(&layer, &rgba);
    }
    if let Some(shadow) = options.drop_shadow {
        let mut mask = alpha_mask(&rgba);
        if shadow.blur > 0 {
            mask = image::imageops::blur(&mask, shadow.blur as f32);
        }
        let shifted = shift_mask(&mask, shadow.offset_x, shadow.offset_y);
        let layer = colorize(&shifted, shadow.color);
        rgba = composite(&layer, &rgba);
    }
    DynamicImage::ImageRgba8(rgba)
}

fn rotate_arbitrary(image: &DynamicImage, degrees: f64) -> DynamicImage {
    let source = image.to_rgba8();
    let (width, height) = source.dimensions();
    let radians = degrees.to_radians();
    let (sin, cos) = radians.sin_cos();
    let out_width = (width as f64 * cos.abs() + height as f64 * sin.abs())
        .ceil()
        .max(1.0) as u32;
    let out_height = (width as f64 * sin.abs() + height as f64 * cos.abs())
        .ceil()
        .max(1.0) as u32;
    let mut out = image::RgbaImage::new(out_width, out_height);
    let source_cx = width as f64 / 2.0;
    let source_cy = height as f64 / 2.0;
    let out_cx = out_width as f64 / 2.0;
    let out_cy = out_height as f64 / 2.0;
    for y in 0..out_height {
        for x in 0..out_width {
            let dx = x as f64 + 0.5 - out_cx;
            let dy = y as f64 + 0.5 - out_cy;
            let sx = cos * dx + sin * dy + source_cx - 0.5;
            let sy = -sin * dx + cos * dy + source_cy - 0.5;
            out.put_pixel(x, y, sample_bilinear(&source, sx, sy));
        }
    }
    DynamicImage::ImageRgba8(out)
}

fn sample_bilinear(source: &image::RgbaImage, x: f64, y: f64) -> image::Rgba<u8> {
    let (width, height) = source.dimensions();
    if x < -1.0 || y < -1.0 || x > width as f64 || y > height as f64 {
        return image::Rgba([0, 0, 0, 0]);
    }
    let x0 = x.floor() as i64;
    let y0 = y.floor() as i64;
    let fx = x - x0 as f64;
    let fy = y - y0 as f64;
    let fetch = |px: i64, py: i64| -> [f64; 4] {
        if px < 0 || py < 0 || px >= width as i64 || py >= height as i64 {
            [0.0, 0.0, 0.0, 0.0]
        } else {
            let pixel = source.get_pixel(px as u32, py as u32);
            [
                pixel[0] as f64,
                pixel[1] as f64,
                pixel[2] as f64,
                pixel[3] as f64,
            ]
        }
    };
    let top_left = fetch(x0, y0);
    let top_right = fetch(x0 + 1, y0);
    let bottom_left = fetch(x0, y0 + 1);
    let bottom_right = fetch(x0 + 1, y0 + 1);
    let mut out = [0u8; 4];
    for (channel, slot) in out.iter_mut().enumerate() {
        let top = top_left[channel] * (1.0 - fx) + top_right[channel] * fx;
        let bottom = bottom_left[channel] * (1.0 - fx) + bottom_right[channel] * fx;
        *slot = (top * (1.0 - fy) + bottom * fy).clamp(0.0, 255.0) as u8;
    }
    image::Rgba(out)
}

fn alpha_mask(image: &image::RgbaImage) -> image::GrayImage {
    image::GrayImage::from_fn(image.width(), image.height(), |x, y| {
        image::Luma([image.get_pixel(x, y)[3]])
    })
}

fn colorize(mask: &image::GrayImage, color: ImageColor) -> image::RgbaImage {
    image::RgbaImage::from_fn(mask.width(), mask.height(), |x, y| {
        let alpha = mask.get_pixel(x, y)[0] as u16 * color.a as u16 / 255;
        image::Rgba([color.r, color.g, color.b, alpha as u8])
    })
}

/// Source-over compositing: draws `top` over `bottom`.
fn composite(bottom: &image::RgbaImage, top: &image::RgbaImage) -> image::RgbaImage {
    let (width, height) = top.dimensions();
    image::RgbaImage::from_fn(width, height, |x, y| {
        let top = top.get_pixel(x, y);
        let bottom = bottom.get_pixel(x, y);
        let top_alpha = top[3] as f64 / 255.0;
        let bottom_alpha = bottom[3] as f64 / 255.0;
        let alpha = top_alpha + bottom_alpha * (1.0 - top_alpha);
        if alpha <= 0.0 {
            return image::Rgba([0, 0, 0, 0]);
        }
        let mut out = [0u8; 4];
        for channel in 0..3 {
            let value = (top[channel] as f64 * top_alpha
                + bottom[channel] as f64 * bottom_alpha * (1.0 - top_alpha))
                / alpha;
            out[channel] = value.clamp(0.0, 255.0) as u8;
        }
        out[3] = (alpha * 255.0).clamp(0.0, 255.0) as u8;
        image::Rgba(out)
    })
}

fn shift_mask(mask: &image::GrayImage, offset_x: i32, offset_y: i32) -> image::GrayImage {
    let (width, height) = mask.dimensions();
    image::GrayImage::from_fn(width, height, |x, y| {
        let sx = x as i64 - offset_x as i64;
        let sy = y as i64 - offset_y as i64;
        if sx < 0 || sy < 0 || sx >= width as i64 || sy >= height as i64 {
            image::Luma([0])
        } else {
            *mask.get_pixel(sx as u32, sy as u32)
        }
    })
}

fn outline_mask(image: &image::RgbaImage, width: u32) -> image::GrayImage {
    let source = alpha_mask(image);
    let (image_width, image_height) = source.dimensions();
    let radius = width as i64;
    image::GrayImage::from_fn(image_width, image_height, |x, y| {
        let original = source.get_pixel(x, y)[0];
        if original == 255 {
            return image::Luma([0]);
        }
        let mut dilated = 0u8;
        for dy in -radius..=radius {
            for dx in -radius..=radius {
                let sx = x as i64 + dx;
                let sy = y as i64 + dy;
                if sx < 0 || sy < 0 || sx >= image_width as i64 || sy >= image_height as i64 {
                    continue;
                }
                dilated = dilated.max(source.get_pixel(sx as u32, sy as u32)[0]);
            }
        }
        image::Luma([dilated.saturating_sub(original)])
    })
}

fn map_gradient(image: &mut image::RgbaImage, map: ImageGradientMap) {
    for pixel in image.pixels_mut() {
        let t = luma(pixel) as f64 / 255.0;
        for channel in 0..3 {
            let value = map.black.as_array()[channel] as f64 * (1.0 - t)
                + map.white.as_array()[channel] as f64 * t;
            pixel[channel] = value.clamp(0.0, 255.0) as u8;
        }
    }
}

fn blend_pattern(image: &mut image::RgbaImage, pattern: ImagePattern) {
    let size = pattern.size.max(1);
    let opacity = pattern.opacity.clamp(0.0, 1.0);
    let color = pattern.color;
    for (x, y, pixel) in image.enumerate_pixels_mut() {
        if pixel[3] == 0 {
            continue;
        }
        let in_pattern = match pattern.kind {
            ImagePatternKind::Checker => (x / size + y / size).is_multiple_of(2),
            ImagePatternKind::Grid => x % size == 0 || y % size == 0,
            ImagePatternKind::Dots => {
                let cell = size / 2;
                let dx = (x % size) as i64 - cell as i64;
                let dy = (y % size) as i64 - cell as i64;
                dx * dx + dy * dy <= (size as i64 / 4).max(1).pow(2)
            }
            ImagePatternKind::Stripes => ((x + y) / size).is_multiple_of(2),
        };
        if !in_pattern {
            continue;
        }
        for channel in 0..3 {
            let base = pixel[channel] as f64;
            let blend = color.as_array()[channel] as f64;
            pixel[channel] = (base * (1.0 - opacity) + blend * opacity).clamp(0.0, 255.0) as u8;
        }
    }
}

fn bevel_in_place(image: &mut image::RgbaImage, bevel: ImageBevel) {
    let (width, height) = image.dimensions();
    let alpha = alpha_mask(image);
    let strength = bevel.strength as f64 / 255.0;
    for (x, y, pixel) in image.enumerate_pixels_mut() {
        if pixel[3] == 0 {
            continue;
        }
        let sample = |dx: i64, dy: i64| -> f64 {
            let sx = (x as i64 + dx).clamp(0, width as i64 - 1) as u32;
            let sy = (y as i64 + dy).clamp(0, height as i64 - 1) as u32;
            alpha.get_pixel(sx, sy)[0] as f64
        };
        let gradient_x = sample(1, 0) - sample(-1, 0);
        let gradient_y = sample(0, 1) - sample(0, -1);
        let light = (-gradient_x - gradient_y) * strength;
        let color = if light > 0.0 {
            bevel.highlight
        } else {
            bevel.shadow
        };
        let amount = (light.abs() / 255.0).clamp(0.0, 1.0);
        for channel in 0..3 {
            let base = pixel[channel] as f64;
            let blend = color.as_array()[channel] as f64;
            pixel[channel] = (base * (1.0 - amount) + blend * amount).clamp(0.0, 255.0) as u8;
        }
    }
}

fn luma(pixel: &image::Rgba<u8>) -> u8 {
    (pixel[0] as f64 * 0.299 + pixel[1] as f64 * 0.587 + pixel[2] as f64 * 0.114) as u8
}

fn median_filter(source: &image::RgbaImage, radius: u32) -> image::RgbaImage {
    let (width, height) = source.dimensions();
    let mut out = source.clone();
    for y in 0..height {
        for x in 0..width {
            let mut channels: [Vec<u8>; 3] = [Vec::new(), Vec::new(), Vec::new()];
            for dy in -(radius as i64)..=radius as i64 {
                for dx in -(radius as i64)..=radius as i64 {
                    let sx = (x as i64 + dx).clamp(0, width as i64 - 1) as u32;
                    let sy = (y as i64 + dy).clamp(0, height as i64 - 1) as u32;
                    let pixel = source.get_pixel(sx, sy);
                    for channel in 0..3 {
                        channels[channel].push(pixel[channel]);
                    }
                }
            }
            let median = |values: &mut Vec<u8>| {
                values.sort_unstable();
                values[values.len() / 2]
            };
            out.put_pixel(
                x,
                y,
                image::Rgba([
                    median(&mut channels[0]),
                    median(&mut channels[1]),
                    median(&mut channels[2]),
                    source.get_pixel(x, y)[3],
                ]),
            );
        }
    }
    out
}

fn morph_filter(source: &image::RgbaImage, radius: u32, dilate: bool) -> image::RgbaImage {
    let (width, height) = source.dimensions();
    let mut out = source.clone();
    for y in 0..height {
        for x in 0..width {
            let mut result = [0u8, 0, 0, source.get_pixel(x, y)[3]];
            for (channel, slot) in result.iter_mut().enumerate().take(3) {
                let mut value = if dilate { 0u8 } else { 255u8 };
                for dy in -(radius as i64)..=radius as i64 {
                    for dx in -(radius as i64)..=radius as i64 {
                        let sx = (x as i64 + dx).clamp(0, width as i64 - 1) as u32;
                        let sy = (y as i64 + dy).clamp(0, height as i64 - 1) as u32;
                        let sample = source.get_pixel(sx, sy)[channel];
                        value = if dilate {
                            value.max(sample)
                        } else {
                            value.min(sample)
                        };
                    }
                }
                *slot = value;
            }
            out.put_pixel(x, y, image::Rgba(result));
        }
    }
    out
}

fn edge_filter(source: &image::RgbaImage) -> image::RgbaImage {
    let (width, height) = source.dimensions();
    let mut out = source.clone();
    let luma_at = |x: i64, y: i64| -> f64 {
        let x = x.clamp(0, width as i64 - 1) as u32;
        let y = y.clamp(0, height as i64 - 1) as u32;
        luma(source.get_pixel(x, y)) as f64
    };
    for y in 0..height as i64 {
        for x in 0..width as i64 {
            let gx = -luma_at(x - 1, y - 1) - 2.0 * luma_at(x - 1, y) - luma_at(x - 1, y + 1)
                + luma_at(x + 1, y - 1)
                + 2.0 * luma_at(x + 1, y)
                + luma_at(x + 1, y + 1);
            let gy = -luma_at(x - 1, y - 1) - 2.0 * luma_at(x, y - 1) - luma_at(x + 1, y - 1)
                + luma_at(x - 1, y + 1)
                + 2.0 * luma_at(x, y + 1)
                + luma_at(x + 1, y + 1);
            let magnitude = (gx * gx + gy * gy).sqrt().min(255.0) as u8;
            let alpha = source.get_pixel(x as u32, y as u32)[3];
            out.put_pixel(
                x as u32,
                y as u32,
                image::Rgba([magnitude, magnitude, magnitude, alpha]),
            );
        }
    }
    out
}

fn resize(image: DynamicImage, width: Option<u32>, height: Option<u32>) -> DynamicImage {
    match (width, height) {
        (Some(width), Some(height)) => {
            image.resize(width.max(1), height.max(1), FilterType::Lanczos3)
        }
        (Some(width), None) => {
            let width = width.max(1);
            let height = derived(image.height(), image.width(), width);
            image.resize(width, height, FilterType::Lanczos3)
        }
        (None, Some(height)) => {
            let height = height.max(1);
            let width = derived(image.width(), image.height(), height);
            image.resize(width, height, FilterType::Lanczos3)
        }
        (None, None) => image,
    }
}

/// Scales `other` to match `target` on the axis whose `source` counterpart is
/// `source`, preserving aspect ratio.
fn derived(other: u32, source: u32, target: u32) -> u32 {
    if source == 0 {
        return target.max(1);
    }
    ((other as f64 * target as f64 / source as f64).round() as u32).max(1)
}

fn info(image: &DynamicImage, path: &str) -> ImageInfo {
    let format = std::path::Path::new(path)
        .extension()
        .and_then(|extension| extension.to_str())
        .map(|extension| extension.to_ascii_uppercase())
        .unwrap_or_default();
    let color = image.color();
    let frames = if format == "GIF" {
        osb_core::io::read(path)
            .ok()
            .and_then(|bytes| image::codecs::gif::GifDecoder::new(std::io::Cursor::new(bytes)).ok())
            .map(|decoder| {
                use image::AnimationDecoder;
                decoder.into_frames().count() as u32
            })
            .unwrap_or(1)
    } else {
        1
    };
    ImageInfo {
        width: image.width(),
        height: image.height(),
        format,
        color: format!("{color:?}"),
        alpha: color.has_alpha(),
        frames,
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    fn sample_path() -> std::path::PathBuf {
        let directory = osb_core::io::temp_dir().join("osbtk-image-tests");
        osb_core::io::create_dir_all(&directory).unwrap();
        directory.join("sample.png")
    }

    fn write_sample(path: &std::path::Path) {
        let image = DynamicImage::new_rgba8(64, 32);
        image.save(path).unwrap();
    }

    #[test]
    fn reads_metadata() {
        let path = sample_path();
        write_sample(&path);
        let info = image_info(path.to_str().unwrap()).unwrap();
        assert_eq!(info.width, 64);
        assert_eq!(info.height, 32);
        assert_eq!(info.format, "PNG");
    }

    #[test]
    fn resizes_crops_and_transforms() {
        let path = sample_path();
        write_sample(&path);
        let output = path.with_file_name("out.png");
        let info = process(
            path.to_str().unwrap(),
            output.to_str().unwrap(),
            &ImageOptions {
                resize_width: Some(32),
                crop: Some(ImageCrop {
                    x: 0,
                    y: 0,
                    width: 16,
                    height: 16,
                }),
                grayscale: Some(true),
                rotate: Some(90.0),
                ..Default::default()
            },
        )
        .unwrap();
        assert_eq!(info.width, 16);
        assert_eq!(info.height, 16);
        assert_eq!(info.format, "PNG");
    }

    #[test]
    fn rejects_missing_files() {
        assert!(image_info("does-not-exist.png").is_err());
    }

    fn write_gradient(path: &std::path::Path) {
        let mut image = image::RgbaImage::new(16, 16);
        for (x, y, pixel) in image.enumerate_pixels_mut() {
            *pixel = image::Rgba([(x * 16) as u8, (y * 16) as u8, 128, 255]);
        }
        DynamicImage::ImageRgba8(image).save(path).unwrap();
    }

    fn gradient_path(name: &str) -> std::path::PathBuf {
        sample_path().with_file_name(name)
    }

    #[test]
    fn applies_filters_and_effects() {
        let path = gradient_path("gradient-effects.png");
        write_gradient(&path);
        let output = path.with_file_name("effects.png");
        let info = process(
            path.to_str().unwrap(),
            output.to_str().unwrap(),
            &ImageOptions {
                gamma: Some(2.0),
                sharpen: Some(1.0),
                median: Some(1),
                dilate: Some(1),
                erode: Some(1),
                pixelate: Some(2),
                noise: Some(0.1),
                ..Default::default()
            },
        )
        .unwrap();
        assert_eq!((info.width, info.height), (16, 16));
        assert_eq!(info.format, "PNG");
    }

    #[test]
    fn thresholds_and_posterizes() {
        let path = gradient_path("gradient-threshold.png");
        write_gradient(&path);
        let output = path.with_file_name("threshold.png");
        process(
            path.to_str().unwrap(),
            output.to_str().unwrap(),
            &ImageOptions {
                threshold: Some(0.5),
                ..Default::default()
            },
        )
        .unwrap();
        let image = image::open(&output).unwrap().to_rgba8();
        for pixel in image.pixels() {
            assert!(pixel[0] == 0 || pixel[0] == 255);
            assert_eq!(pixel[0], pixel[1]);
            assert_eq!(pixel[1], pixel[2]);
        }
    }

    #[test]
    fn edge_filter_preserves_alpha() {
        let path = gradient_path("gradient-edge.png");
        write_gradient(&path);
        let output = path.with_file_name("edge.png");
        process(
            path.to_str().unwrap(),
            output.to_str().unwrap(),
            &ImageOptions {
                edge: Some(true),
                ..Default::default()
            },
        )
        .unwrap();
        let image = image::open(&output).unwrap().to_rgba8();
        assert!(image.pixels().all(|pixel| pixel[3] == 255));
    }

    fn write_centered_square(path: &std::path::Path, size: u32, square: u32) {
        let mut image = image::RgbaImage::new(size, size);
        let offset = (size - square) / 2;
        for y in offset..offset + square {
            for x in offset..offset + square {
                image.put_pixel(x, y, image::Rgba([255, 255, 255, 255]));
            }
        }
        DynamicImage::ImageRgba8(image).save(path).unwrap();
    }

    fn run(input: &std::path::Path, output: &std::path::Path, options: ImageOptions) {
        process(input.to_str().unwrap(), output.to_str().unwrap(), &options).unwrap();
    }

    #[test]
    fn reports_colour_alpha_and_frames() {
        let path = gradient_path("gradient-meta.png");
        write_gradient(&path);
        let info = image_info(path.to_str().unwrap()).unwrap();
        assert_eq!(info.format, "PNG");
        assert!(info.alpha);
        assert_eq!(info.frames, 1);
        assert_eq!(info.color, "Rgba8");
    }

    #[test]
    fn maps_luminance_between_two_colours() {
        let path = gradient_path("gradient-map.png");
        let mut image = image::RgbaImage::new(2, 1);
        image.put_pixel(0, 0, image::Rgba([0, 0, 0, 255]));
        image.put_pixel(1, 0, image::Rgba([255, 255, 255, 255]));
        DynamicImage::ImageRgba8(image).save(&path).unwrap();
        let output = gradient_path("gradient-map-out.png");
        run(
            &path,
            &output,
            ImageOptions {
                gradient_map: Some(ImageGradientMap {
                    black: ImageColor {
                        r: 0,
                        g: 0,
                        b: 255,
                        a: 255,
                    },
                    white: ImageColor {
                        r: 255,
                        g: 0,
                        b: 0,
                        a: 255,
                    },
                }),
                ..Default::default()
            },
        );
        let image = image::open(&output).unwrap().to_rgba8();
        assert_eq!(image.get_pixel(0, 0).0, [0, 0, 255, 255]);
        assert_eq!(image.get_pixel(1, 0).0, [255, 0, 0, 255]);
    }

    #[test]
    fn blends_patterns_only_on_visible_pixels() {
        let path = gradient_path("pattern.png");
        let mut image = image::RgbaImage::new(8, 8);
        for pixel in image.pixels_mut() {
            *pixel = image::Rgba([255, 255, 255, 255]);
        }
        image.put_pixel(7, 7, image::Rgba([0, 0, 0, 0]));
        DynamicImage::ImageRgba8(image).save(&path).unwrap();
        let output = gradient_path("pattern-out.png");
        run(
            &path,
            &output,
            ImageOptions {
                pattern: Some(ImagePattern {
                    kind: ImagePatternKind::Checker,
                    size: 2,
                    color: ImageColor {
                        r: 0,
                        g: 0,
                        b: 0,
                        a: 255,
                    },
                    opacity: 1.0,
                }),
                ..Default::default()
            },
        );
        let image = image::open(&output).unwrap().to_rgba8();
        assert_eq!(image.get_pixel(0, 0).0, [0, 0, 0, 255]);
        assert_eq!(image.get_pixel(2, 0).0, [255, 255, 255, 255]);
        assert_eq!(image.get_pixel(7, 7)[3], 0);
    }

    #[test]
    fn draws_outline_glow_and_shadow_behind_the_image() {
        let path = gradient_path("square.png");
        write_centered_square(&path, 32, 4);
        let output = gradient_path("square-outline.png");
        run(
            &path,
            &output,
            ImageOptions {
                outline: Some(ImageOutline {
                    width: 2,
                    color: ImageColor {
                        r: 255,
                        g: 0,
                        b: 0,
                        a: 255,
                    },
                }),
                ..Default::default()
            },
        );
        let image = image::open(&output).unwrap().to_rgba8();
        assert_eq!(image.get_pixel(14, 16)[3], 255);
        assert_eq!(image.get_pixel(0, 0)[3], 0);

        let shadow_output = gradient_path("square-shadow.png");
        run(
            &path,
            &shadow_output,
            ImageOptions {
                drop_shadow: Some(ImageDropShadow {
                    offset_x: 6,
                    offset_y: 6,
                    blur: 0,
                    color: ImageColor {
                        r: 0,
                        g: 0,
                        b: 0,
                        a: 255,
                    },
                }),
                ..Default::default()
            },
        );
        let shadow = image::open(&shadow_output).unwrap().to_rgba8();
        assert_eq!(shadow.get_pixel(22, 22)[3], 255);

        let glow_output = gradient_path("square-glow.png");
        run(
            &path,
            &glow_output,
            ImageOptions {
                glow: Some(ImageGlow {
                    radius: 3,
                    color: ImageColor {
                        r: 0,
                        g: 255,
                        b: 0,
                        a: 255,
                    },
                }),
                ..Default::default()
            },
        );
        let glow = image::open(&glow_output).unwrap().to_rgba8();
        assert!(glow.get_pixel(13, 16)[3] > 0);
    }

    #[test]
    fn rotates_by_arbitrary_angles() {
        let path = gradient_path("rotate.png");
        write_centered_square(&path, 8, 8);
        let output = gradient_path("rotate-out.png");
        run(
            &path,
            &output,
            ImageOptions {
                rotate: Some(45.0),
                ..Default::default()
            },
        );
        let image = image::open(&output).unwrap().to_rgba8();
        assert!(image.width() > 8 && image.height() > 8);
        assert!(image.pixels().any(|pixel| pixel[3] > 0));
    }
}
