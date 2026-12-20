#[allow(unused_imports)]
use super::*;

pub(super) fn rotate_arbitrary(image: &DynamicImage, degrees: f64) -> DynamicImage {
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

pub(super) fn sample_bilinear(source: &image::RgbaImage, x: f64, y: f64) -> image::Rgba<u8> {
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

pub(super) fn alpha_mask(image: &image::RgbaImage) -> image::GrayImage {
    image::GrayImage::from_fn(image.width(), image.height(), |x, y| {
        image::Luma([image.get_pixel(x, y)[3]])
    })
}

pub(super) fn colorize(mask: &image::GrayImage, color: ImageColor) -> image::RgbaImage {
    image::RgbaImage::from_fn(mask.width(), mask.height(), |x, y| {
        let alpha = mask.get_pixel(x, y)[0] as u16 * color.a as u16 / 255;
        image::Rgba([color.r, color.g, color.b, alpha as u8])
    })
}

/// Source-over compositing: draws `top` over `bottom`.
pub(super) fn composite(bottom: &image::RgbaImage, top: &image::RgbaImage) -> image::RgbaImage {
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

pub(super) fn shift_mask(
    mask: &image::GrayImage,
    offset_x: i32,
    offset_y: i32,
) -> image::GrayImage {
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

pub(super) fn outline_mask(image: &image::RgbaImage, width: u32) -> image::GrayImage {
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

pub(super) fn map_gradient(image: &mut image::RgbaImage, map: ImageGradientMap) {
    for pixel in image.pixels_mut() {
        let t = luma(pixel) as f64 / 255.0;
        for channel in 0..3 {
            let value = map.black.as_array()[channel] as f64 * (1.0 - t)
                + map.white.as_array()[channel] as f64 * t;
            pixel[channel] = value.clamp(0.0, 255.0) as u8;
        }
    }
}

pub(super) fn blend_pattern(image: &mut image::RgbaImage, pattern: ImagePattern) {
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

pub(super) fn bevel_in_place(image: &mut image::RgbaImage, bevel: ImageBevel) {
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

pub(super) fn luma(pixel: &image::Rgba<u8>) -> u8 {
    (pixel[0] as f64 * 0.299 + pixel[1] as f64 * 0.587 + pixel[2] as f64 * 0.114) as u8
}

pub(super) fn median_filter(source: &image::RgbaImage, radius: u32) -> image::RgbaImage {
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

pub(super) fn morph_filter(
    source: &image::RgbaImage,
    radius: u32,
    dilate: bool,
) -> image::RgbaImage {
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

pub(super) fn edge_filter(source: &image::RgbaImage) -> image::RgbaImage {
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

pub(super) fn resize(image: DynamicImage, width: Option<u32>, height: Option<u32>) -> DynamicImage {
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
