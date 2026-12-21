use super::*;

fn test_dir() -> osb_core::io::TempDir {
    osb_core::io::temp_dir_guard("osbtk-image-tests").unwrap()
}

fn write_sample(path: &std::path::Path) {
    let image = DynamicImage::new_rgba8(64, 32);
    image.save(path).unwrap();
}

#[test]
fn reads_metadata() {
    let dir = test_dir();
    let path = dir.join("sample.png");
    write_sample(&path);
    let info = image_info(path.to_str().unwrap()).unwrap();
    assert_eq!(info.width, 64);
    assert_eq!(info.height, 32);
    assert_eq!(info.format, "PNG");
}

#[test]
fn resizes_crops_and_transforms() {
    let dir = test_dir();
    let path = dir.join("sample.png");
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

#[test]
fn applies_filters_and_effects() {
    let dir = test_dir();
    let path = dir.join("gradient-effects.png");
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
    let dir = test_dir();
    let path = dir.join("gradient-threshold.png");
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
    let dir = test_dir();
    let path = dir.join("gradient-edge.png");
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
    let dir = test_dir();
    let path = dir.join("gradient-meta.png");
    write_gradient(&path);
    let info = image_info(path.to_str().unwrap()).unwrap();
    assert_eq!(info.format, "PNG");
    assert!(info.alpha);
    assert_eq!(info.frames, 1);
    assert_eq!(info.color, "Rgba8");
}

#[test]
fn maps_luminance_between_two_colours() {
    let dir = test_dir();
    let path = dir.join("gradient-map.png");
    let mut image = image::RgbaImage::new(2, 1);
    image.put_pixel(0, 0, image::Rgba([0, 0, 0, 255]));
    image.put_pixel(1, 0, image::Rgba([255, 255, 255, 255]));
    DynamicImage::ImageRgba8(image).save(&path).unwrap();
    let output = dir.join("gradient-map-out.png");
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
    let dir = test_dir();
    let path = dir.join("pattern.png");
    let mut image = image::RgbaImage::new(8, 8);
    for pixel in image.pixels_mut() {
        *pixel = image::Rgba([255, 255, 255, 255]);
    }
    image.put_pixel(7, 7, image::Rgba([0, 0, 0, 0]));
    DynamicImage::ImageRgba8(image).save(&path).unwrap();
    let output = dir.join("pattern-out.png");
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
    let dir = test_dir();
    let path = dir.join("square.png");
    write_centered_square(&path, 32, 4);
    let output = dir.join("square-outline.png");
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

    let shadow_output = dir.join("square-shadow.png");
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

    let glow_output = dir.join("square-glow.png");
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
    let dir = test_dir();
    let path = dir.join("rotate.png");
    write_centered_square(&path, 8, 8);
    let output = dir.join("rotate-out.png");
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
