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

/// Reads an image's metadata from its header, without decoding the pixels
/// (an animated GIF still decodes its frames to count them).
pub fn image_info(path: &str) -> Result<ImageInfo, String> {
    use image::ImageDecoder;

    let bytes = osb_core::io::read(path).map_err(|error| error.to_string())?;
    let decoder = image::ImageReader::new(std::io::Cursor::new(&bytes))
        .with_guessed_format()
        .map_err(|error| error.to_string())?
        .into_decoder()
        .map_err(|error| error.to_string())?;
    let (width, height) = decoder.dimensions();
    let color: image::ColorType = decoder.color_type();
    Ok(info_from(width, height, color, path, Some(&bytes)))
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

/// Scales `other` to match `target` on the axis whose `source` counterpart is
/// `source`, preserving aspect ratio.
fn derived(other: u32, source: u32, target: u32) -> u32 {
    if source == 0 {
        return target.max(1);
    }
    ((other as f64 * target as f64 / source as f64).round() as u32).max(1)
}

fn info(image: &DynamicImage, path: &str) -> ImageInfo {
    info_from(image.width(), image.height(), image.color(), path, None)
}

/// Builds [`ImageInfo`]; `bytes` are the file's contents when already read.
fn info_from(
    width: u32,
    height: u32,
    color: image::ColorType,
    path: &str,
    bytes: Option<&[u8]>,
) -> ImageInfo {
    let format = std::path::Path::new(path)
        .extension()
        .and_then(|extension| extension.to_str())
        .map(|extension| extension.to_ascii_uppercase())
        .unwrap_or_default();
    let frames = if format == "GIF" {
        bytes
            .map(<[u8]>::to_vec)
            .or_else(|| osb_core::io::read(path).ok())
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
        width,
        height,
        format,
        color: format!("{color:?}"),
        alpha: color.has_alpha(),
        frames,
    }
}

#[cfg(test)]
mod tests;

mod filters;
use filters::*;
