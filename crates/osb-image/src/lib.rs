//! Canonical image library.
//!
//! Decodes and encodes images (PNG/JPEG/BMP/GIF), and applies fine-grained
//! processing - resize, crop, rotate/flip, grayscale/invert, brightness,
//! contrast and Gaussian blur - through [`process`]. Images cross the bridge by
//! file path so the JSON contract stays small.

pub mod types;

pub use types::{ImageCrop, ImageInfo, ImageOptions, ImageProcessRequest};

use image::imageops::FilterType;
use image::DynamicImage;

/// Reads an image's metadata.
pub fn image_info(path: &str) -> Result<ImageInfo, String> {
    let image = image::open(path).map_err(|error| error.to_string())?;
    Ok(info(&image, path))
}

/// Reads `path`, applies `options`, writes `output`, and returns the result's
/// metadata.
pub fn process(path: &str, output: &str, options: &ImageOptions) -> Result<ImageInfo, String> {
    let mut image = image::open(path).map_err(|error| error.to_string())?;
    image = apply(image, options);
    if let Some(parent) = std::path::Path::new(output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }
    image.save(output).map_err(|error| error.to_string())?;
    Ok(info(&image, output))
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
        image = match (degrees.round() as i64).rem_euclid(360) {
            90 => image.rotate90(),
            180 => image.rotate180(),
            270 => image.rotate270(),
            _ => image,
        };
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
    pixel_ops(image, options)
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
    ImageInfo {
        width: image.width(),
        height: image.height(),
        format,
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
}
