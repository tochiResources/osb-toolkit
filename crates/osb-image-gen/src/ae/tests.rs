use osb_api::after_effects::{
    AeEffect, AeItem, AeLayer, AeLayerStyle, AeLayerType, AeMask, AePrimitive3d, AeShape, AeText,
    AeTextAnimator, AeTextSelector,
};

use super::*;

fn rect_shape(color: &str) -> AeShape {
    AeShape {
        shape_type: "rect".to_string(),
        pos_offset_x: Some(0.0),
        pos_offset_y: Some(0.0),
        shape_size_x: Some(40.0),
        shape_size_y: Some(20.0),
        has_fill: true,
        fill_color: Some(color.to_string()),
        fill_opacity: Some(100.0),
        ..AeShape::default()
    }
}

#[test]
fn renders_shape_layer_with_styles_and_masks() {
    let comp = AeItem {
        width: 640,
        height: 480,
        ..AeItem::default()
    };
    let mut layer = AeLayer {
        layer_type: AeLayerType::Shape,
        shapes: vec![rect_shape("#ff0000")],
        ..AeLayer::default()
    };
    layer.layer_styles.push(AeLayerStyle {
        name: "Drop Shadow".to_string(),
        properties: Some(serde_json::json!({
            "ADBE Drop Shadow-0001": 45.0,
            "ADBE Drop Shadow-0002": 80.0
        })),
    });
    let settings = AeRenderSettings::default();
    let output = render_layer(&layer, &comp, &settings).unwrap();
    let (width, height) = output.image.dimensions();
    assert!(width >= 50 && width == height);
    let center = output.image.get_pixel(width / 2, height / 2);
    assert!(center[0] > 200 && center[1] < 60 && center[3] == 255);
    // The shadow adds semi-transparent dark pixels around the rectangle.
    assert!(output
        .image
        .pixels()
        .any(|pixel| pixel[3] > 20 && pixel[3] < 240 && pixel[0] < 120));

    let mask = AeMask {
        name: Some("Mask".to_string()),
        mode: "add".to_string(),
        inverted: true,
        opacity: 100.0,
        path: Some(serde_json::json!({
            "closed": true,
            "vertices": [
                { "position": [-1000.0, -1000.0] },
                { "position": [1000.0, -1000.0] },
                { "position": [1000.0, 1000.0] },
                { "position": [-1000.0, 1000.0] }
            ]
        })),
        ..AeMask::default()
    };
    layer.layer_styles.clear();
    layer.masks.push(mask);
    let masked = render_layer(&layer, &comp, &settings).unwrap();
    let (mw, mh) = masked.image.dimensions();
    assert_eq!(masked.image.get_pixel(mw / 2, mh / 2)[3], 0);
}

#[test]
fn renders_whole_and_per_glyph_text_with_animators() {
    let comp = AeItem {
        width: 640,
        height: 480,
        ..AeItem::default()
    };
    let text = AeText {
        input: "AB".to_string(),
        font_size: Some(32.0),
        color: Some("#ff0000".to_string()),
        has_color_fill: true,
        animators: vec![AeTextAnimator {
            name: "Animator 1".to_string(),
            properties: Some(serde_json::json!({
                "ADBE Text Position 3D": [10.0, 0.0, 0.0],
                "ADBE Text Opacity": 50.0
            })),
            selectors: vec![AeTextSelector {
                shape: "rampUp".to_string(),
                based_on: "characters".to_string(),
                ..AeTextSelector::default()
            }],
        }],
        ..AeText::default()
    };
    let layer = AeLayer {
        layer_type: AeLayerType::Text,
        text: Some(text),
        ..AeLayer::default()
    };
    let whole = render_layer(&layer, &comp, &AeRenderSettings::default()).unwrap();
    assert!(whole.glyphs.is_empty());
    let (width, height) = whole.image.dimensions();
    assert!(width > 16 && height > 16);
    assert!(whole
        .image
        .pixels()
        .any(|pixel| pixel[3] > 100 && pixel[0] > 150));

    let per_glyph = render_layer(
        &layer,
        &comp,
        &AeRenderSettings {
            time_ms: 0.0,
            per_glyph_text: true,
            supersample: 1,
            animator_expression_weights: &[],
            ..AeRenderSettings::default()
        },
    )
    .unwrap();
    assert_eq!(per_glyph.glyphs.len(), 2);
    let first = &per_glyph.glyphs[0];
    let second = &per_glyph.glyphs[1];
    assert_eq!(first.color, "#ff0000");
    assert!(!first.image.pixels().all(|pixel| pixel[3] == 0));
    // Per-glyph textures are rendered white and tinted by the C command.
    assert!(first
        .image
        .pixels()
        .any(|pixel| pixel[3] > 100 && pixel[0] > 200 && pixel[1] > 200 && pixel[2] > 200));
    assert!(second.center.x > first.center.x);
    assert!(second.opacity < first.opacity + 1e-9);
}

#[test]
fn applies_cpu_effects_adjustments_and_puppet() {
    let comp = AeItem {
        width: 640,
        height: 480,
        ..AeItem::default()
    };
    let mut layer = AeLayer {
        layer_type: AeLayerType::Shape,
        effects_enabled: true,
        shapes: vec![rect_shape("#ff0000")],
        ..AeLayer::default()
    };
    layer.effects.push(AeEffect {
        effect_index: 1,
        match_name: "ADBE Invert".to_string(),
        effect_type: "invert".to_string(),
        params: Some(serde_json::json!({ "blend": 100.0 })),
        enabled: true,
        ..Default::default()
    });
    let rendered = render_layer(&layer, &comp, &AeRenderSettings::default()).unwrap();
    let (width, height) = rendered.image.dimensions();
    let center = rendered.image.get_pixel(width / 2, height / 2);
    assert!(center[0] < 40, "{center:?}");
    assert!(center[1] > 200 && center[2] > 200, "{center:?}");
    assert!(rendered.warnings.is_empty(), "{:?}", rendered.warnings);

    // An adjustment layer above the shape applies its effect to the shape.
    let mut adjustment = AeLayer {
        id: 2,
        index: 1,
        layer_type: AeLayerType::Adjustment,
        adjustment: true,
        effects_enabled: true,
        visible: true,
        ..AeLayer::default()
    };
    adjustment.effects.push(AeEffect {
        effect_index: 1,
        match_name: "ADBE Invert".to_string(),
        effect_type: "invert".to_string(),
        params: Some(serde_json::json!({ "blend": 100.0 })),
        enabled: true,
        ..Default::default()
    });
    let mut adjusted_layer = layer.clone();
    adjusted_layer.index = 2;
    adjusted_layer.effects.clear();
    let mut adjusted_comp = comp.clone();
    adjusted_comp.layers = vec![adjustment.clone(), adjusted_layer.clone()];
    let adjusted = render_layer(
        &adjusted_layer,
        &adjusted_comp,
        &AeRenderSettings::default(),
    )
    .unwrap();
    let (width, height) = adjusted.image.dimensions();
    let center = adjusted.image.get_pixel(width / 2, height / 2);
    assert!(
        center[0] < 40 && center[1] > 200 && center[2] > 200,
        "adjustment should invert red: {center:?}"
    );

    // Puppet pins displace content without needing a renderer.
    let mut puppet = AeLayer {
        layer_type: AeLayerType::Shape,
        shapes: vec![rect_shape("#00ff00")],
        ..AeLayer::default()
    };
    puppet.puppet = Some(osb_api::after_effects::AePuppet {
        enabled: true,
        pins: vec![osb_api::after_effects::AePuppetPin {
            name: Some("pin".to_string()),
            position: vec![0.25, 0.25],
            rest_position: Some(vec![0.5, 0.5]),
            starch: 10.0,
            bend: 25.0,
            ..Default::default()
        }],
        mesh: None,
    });
    let deformed = render_layer(&puppet, &comp, &AeRenderSettings::default()).unwrap();
    assert!(deformed
        .image
        .pixels()
        .any(|pixel| pixel[3] > 200 && pixel[1] > 180));
}

#[test]
fn renders_parametric_3d_primitives_and_animated_masks() {
    let comp = AeItem {
        width: 640,
        height: 480,
        ..AeItem::default()
    };
    for kind in ["cube", "sphere", "plane", "torus", "cone", "cylinder"] {
        let layer = AeLayer {
            layer_type: AeLayerType::ThreeD,
            primitive: Some(AePrimitive3d {
                kind: kind.to_string(),
                size_x: 60.0,
                size_y: 60.0,
                size_z: 60.0,
                segments: 12,
                rings: 8,
                color: Some("#33ccff".to_string()),
                rotation_x: 20.0,
                rotation_y: 35.0,
                ..Default::default()
            }),
            ..AeLayer::default()
        };
        let rendered = render_layer(&layer, &comp, &AeRenderSettings::default()).unwrap();
        assert!(
            rendered
                .image
                .pixels()
                .any(|pixel| pixel[3] > 200 && pixel[2] > 100),
            "{kind} did not render"
        );
    }
    let mask = AeMask {
        name: Some("Animated".to_string()),
        mode: "add".to_string(),
        opacity: 100.0,
        path_keys: vec![
            osb_api::after_effects::AeMaskPathKey {
                time: 0.0,
                value: Some(serde_json::json!({
                    "closed": true,
                    "vertices": [
                        { "position": [-100.0, -100.0] },
                        { "position": [100.0, -100.0] },
                        { "position": [100.0, 100.0] },
                        { "position": [-100.0, 100.0] }
                    ]
                })),
                ..Default::default()
            },
            osb_api::after_effects::AeMaskPathKey {
                time: 100.0,
                value: Some(serde_json::json!({
                    "closed": true,
                    "vertices": [
                        { "position": [-1.0, -1.0] },
                        { "position": [1.0, -1.0] },
                        { "position": [1.0, 1.0] },
                        { "position": [-1.0, 1.0] }
                    ]
                })),
                ..Default::default()
            },
        ],
        ..Default::default()
    };
    let mut layer = AeLayer {
        layer_type: AeLayerType::Shape,
        shapes: vec![rect_shape("#ffffff")],
        masks: vec![mask],
        ..Default::default()
    };
    layer.shapes[0].shape_size_x = Some(160.0);
    layer.shapes[0].shape_size_y = Some(160.0);
    let start = render_layer(&layer, &comp, &AeRenderSettings::default()).unwrap();
    let end = render_layer(
        &layer,
        &comp,
        &AeRenderSettings {
            time_ms: 100.0,
            ..AeRenderSettings::default()
        },
    )
    .unwrap();
    let opaque = |image: &image::RgbaImage| image.pixels().filter(|pixel| pixel[3] > 128).count();
    assert!(opaque(&start.image) > opaque(&end.image));
}

#[test]
fn renders_lumetri_and_reports_gpu_only_effects_in_cpu_mode() {
    let comp = AeItem {
        width: 640,
        height: 480,
        ..AeItem::default()
    };
    let mut layer = AeLayer {
        layer_type: AeLayerType::Shape,
        effects_enabled: true,
        shapes: vec![rect_shape("#ff0000")],
        ..AeLayer::default()
    };
    layer.effects.push(AeEffect {
        effect_index: 1,
        match_name: "ADBE Lumetri".to_string(),
        effect_type: "lumetri".to_string(),
        params: Some(serde_json::json!({
            "ADBE Lumetri-0020": 0.0,
            "ADBE Lumetri-0011": 1.0,
        })),
        enabled: true,
        ..Default::default()
    });
    let rendered = render_layer(&layer, &comp, &AeRenderSettings::default()).unwrap();
    let (width, height) = rendered.image.dimensions();
    let center = rendered.image.get_pixel(width / 2, height / 2);
    // Saturation 0 + one stop exposure turns red into a brighter neutral grey.
    assert!(
        (center[0] as i32 - center[1] as i32).abs() <= 2
            && center[0] > 100
            && center[0] == center[2],
        "{center:?}"
    );

    let mut flare = AeLayer {
        layer_type: AeLayerType::Shape,
        effects_enabled: true,
        shapes: vec![rect_shape("#00ff00")],
        ..AeLayer::default()
    };
    flare.effects.push(AeEffect {
        effect_index: 1,
        match_name: "ADBE Lens Flare".to_string(),
        effect_type: "lens flare".to_string(),
        enabled: true,
        ..Default::default()
    });
    let cpu_settings = AeRenderSettings {
        gpu_only_skip_reason: Some("GPU-only effect skipped in CPU mode".to_string()),
        ..AeRenderSettings::default()
    };
    let skipped = render_layer(&flare, &comp, &cpu_settings).unwrap();
    assert!(skipped.warnings.is_empty(), "{:?}", skipped.warnings);
    assert!(skipped
        .skipped
        .iter()
        .any(|reason| reason.contains("ADBE Lens Flare")));
    assert!(skipped
        .image
        .pixels()
        .any(|pixel| pixel[3] > 200 && pixel[1] > 180));

    // If a hardware adapter is present, GPU mode renders the same invert effect.
    if osb_gpu::probe(&osb_gpu::GpuOptions::default()).is_some() {
        let mut gpu_layer = AeLayer {
            layer_type: AeLayerType::Shape,
            effects_enabled: true,
            shapes: vec![rect_shape("#ff0000")],
            ..AeLayer::default()
        };
        gpu_layer.effects.push(AeEffect {
            effect_index: 1,
            match_name: "ADBE Invert".to_string(),
            effect_type: "invert".to_string(),
            params: Some(serde_json::json!({ "blend": 100.0 })),
            enabled: true,
            ..Default::default()
        });
        let gpu_settings = AeRenderSettings {
            use_gpu: true,
            ..AeRenderSettings::default()
        };
        let gpu = render_layer(&gpu_layer, &comp, &gpu_settings).unwrap();
        let (w, h) = gpu.image.dimensions();
        let pixel = gpu.image.get_pixel(w / 2, h / 2);
        assert!(
            pixel[0] < 40 && pixel[1] > 200 && pixel[2] > 200,
            "{pixel:?}"
        );
        assert!(gpu.warnings.is_empty(), "{:?}", gpu.warnings);
    }
}

#[test]
fn loads_exr_layers_through_the_image_pipeline() {
    let directory = osb_core::io::temp_dir_guard("osbtk-exr-test").unwrap();
    let path = directory.join("plate.exr");
    let mut pixels = Vec::new();
    for _ in 0..16 {
        pixels.extend_from_slice(&[1.0f32, 0.25, 0.0, 1.0]);
    }
    let buffer = image::Rgba32FImage::from_raw(4, 4, pixels).unwrap();
    let dynamic = image::DynamicImage::ImageRgba32F(buffer);
    let mut bytes = std::io::Cursor::new(Vec::new());
    dynamic
        .write_to(&mut bytes, image::ImageFormat::OpenExr)
        .unwrap();
    std::fs::write(&path, bytes.into_inner()).unwrap();
    let comp = AeItem {
        width: 640,
        height: 480,
        ..AeItem::default()
    };
    let layer = AeLayer {
        layer_type: AeLayerType::Image,
        path: Some(path.to_string_lossy().to_string()),
        ..AeLayer::default()
    };
    let rendered = render_layer(&layer, &comp, &AeRenderSettings::default()).unwrap();
    let (w, h) = rendered.image.dimensions();
    let center = rendered.image.get_pixel(w / 2, h / 2);
    assert!(
        center[0] > 200 && center[1] < 100 && center[3] > 200,
        "{center:?}"
    );
}

#[test]
fn renders_extended_transition_plate_and_color_effects() {
    let wipe = AeEffect {
        match_name: "ADBE Linear Wipe".to_string(),
        effect_type: "linear wipe".to_string(),
        params: Some(serde_json::json!({ "transition completion": 50.0 })),
        enabled: true,
        ..Default::default()
    };
    let mut image = RgbaImage::from_pixel(8, 8, image::Rgba([255, 0, 0, 255]));
    assert!(extended_effects::apply_extended_cpu(
        &mut image,
        &wipe,
        "adbe linear wipe linear wipe",
        0.0
    ));
    assert_eq!(image.get_pixel(1, 4)[3], 255);
    assert_eq!(image.get_pixel(7, 4)[3], 0);

    let vignette = AeEffect {
        match_name: "ADBE Vignette".to_string(),
        effect_type: "vignette".to_string(),
        params: Some(serde_json::json!({
            "amount": 100.0,
            "midpoint": 20.0,
            "feather": 80.0
        })),
        enabled: true,
        ..Default::default()
    };
    let mut plate = RgbaImage::from_pixel(9, 9, image::Rgba([255, 255, 255, 255]));
    assert!(plate_effects::apply_plate_cpu(
        &mut plate,
        &vignette,
        "adbe vignette vignette",
        0.0
    ));
    let center = plate.get_pixel(4, 4)[0];
    let corner = plate.get_pixel(0, 0)[0];
    assert!(center > corner && corner < 200, "{center} {corner}");

    let balance = AeEffect {
        match_name: "ADBE Color Balance".to_string(),
        effect_type: "color balance".to_string(),
        params: Some(serde_json::json!({
            "shadow red balance": 50.0,
            "highlight blue balance": -40.0
        })),
        enabled: true,
        ..Default::default()
    };
    let mut neutral = RgbaImage::from_pixel(2, 2, image::Rgba([0, 0, 0, 255]));
    assert!(plate_effects::apply_plate_cpu(
        &mut neutral,
        &balance,
        "adbe color balance color balance",
        0.0
    ));
    let pixel = neutral.get_pixel(0, 0);
    assert!(pixel[0] > 50, "{pixel:?}");
}

fn synthetic_aux_exr(directory: &std::path::Path) -> std::path::PathBuf {
    use super::aux_channels::{crypto_float, crypto_hash};
    use exr::prelude::*;
    let path = directory.join("channels.exr");
    let (w, h) = (4usize, 4usize);
    let n = w * h;
    let color = vec![0.25f32; n];
    let alpha = vec![1.0f32; n];
    let depth: Vec<f32> = (0..n)
        .map(|i| if i % w < 2 { 100.0 } else { 500.0 })
        .collect();
    let ids: Vec<f32> = (0..n).map(|i| if i % w < 2 { 1.0 } else { 2.0 }).collect();
    let (left, right) = (crypto_hash("left"), crypto_hash("right"));
    let crypto_id: Vec<f32> = (0..n)
        .map(|i| crypto_float(if i % w < 2 { left } else { right }))
        .collect();
    let channels = AnyChannels::sort(
        vec![
            AnyChannel::new("R", FlatSamples::F32(color.clone())),
            AnyChannel::new("G", FlatSamples::F32(color.clone())),
            AnyChannel::new("B", FlatSamples::F32(color)),
            AnyChannel::new("A", FlatSamples::F32(alpha)),
            AnyChannel::new("Z", FlatSamples::F32(depth)),
            AnyChannel::new("ObjectID", FlatSamples::F32(ids)),
            AnyChannel::new("CryptoObject00.R", FlatSamples::F32(crypto_id)),
            AnyChannel::new("CryptoObject00.G", FlatSamples::F32(vec![1.0; n])),
        ]
        .into(),
    );
    let mut layer = Layer::new(
        (w, h),
        LayerAttributes::default(),
        Encoding::FAST_LOSSLESS,
        channels,
    );
    layer.attributes.other.insert(
        Text::from("cryptomatte/abc1234/name"),
        AttributeValue::Text(Text::from("CryptoObject")),
    );
    layer.attributes.other.insert(
        Text::from("cryptomatte/abc1234/manifest"),
        AttributeValue::Text(Text::new_or_panic(format!(
            r#"{{"left":"{left:08x}","right":"{right:08x}"}}"#
        ))),
    );
    let image = Image::from_layer(layer);
    let mut bytes = std::io::Cursor::new(Vec::new());
    image.write().to_buffered(&mut bytes).unwrap();
    std::fs::write(&path, bytes.into_inner()).unwrap();
    path
}

#[test]
fn renders_3d_channel_effects_from_exr_auxiliary_channels() {
    let directory = osb_core::io::temp_dir_guard("osbtk-aux-exr").unwrap();
    let path = synthetic_aux_exr(directory.path());
    let comp = AeItem {
        width: 640,
        height: 480,
        ..AeItem::default()
    };
    let render_effect = |match_name: &str, effect_type: &str, params: serde_json::Value| {
        let mut layer = AeLayer {
            layer_type: AeLayerType::Image,
            path: Some(path.to_string_lossy().to_string()),
            effects_enabled: true,
            ..AeLayer::default()
        };
        layer.effects.push(AeEffect {
            effect_index: 1,
            match_name: match_name.to_string(),
            effect_type: effect_type.to_string(),
            params: Some(params),
            enabled: true,
            ..Default::default()
        });
        render_layer(&layer, &comp, &AeRenderSettings::default())
            .unwrap()
            .image
    };
    let extract = render_effect(
        "ADBE 3D Channel Extract",
        "3d channel extract",
        serde_json::json!({
            "3D Channel": "Z-Depth",
            "Black Point": 0.0,
            "White Point": 1000.0,
            "Clamp Output": true
        }),
    );
    assert!(extract.dimensions() == (4, 4));
    let left = extract.get_pixel(0, 0);
    let right = extract.get_pixel(3, 0);
    assert!(
        (i32::from(left[0]) - 26).abs() <= 1 && left[3] == 255,
        "{left:?}"
    );
    assert!((i32::from(right[0]) - 128).abs() <= 1, "{right:?}");

    let matte = render_effect(
        "ADBE Depth Matte",
        "depth matte",
        serde_json::json!({ "Depth": 300.0 }),
    );
    assert_eq!(matte.get_pixel(0, 0)[3], 0);
    assert_eq!(matte.get_pixel(3, 0)[3], 255);

    let identifier = render_effect(
        "ADBE IDentifier",
        "identifier",
        serde_json::json!({ "Display": "Luma Matte", "ID": 1.0 }),
    );
    assert!(identifier.get_pixel(0, 0)[0] > 240);
    assert!(identifier.get_pixel(3, 0)[0] < 10);

    let extractor = render_effect(
        "ADBE EXtractoR",
        "extractor",
        serde_json::json!({
            "Red": "Z",
            "Green": "R",
            "Blue": "B",
            "Alpha": "A",
            "White Point": 1000.0
        }),
    );
    assert!((i32::from(extractor.get_pixel(0, 0)[0]) - 26).abs() <= 1);
    assert!((i32::from(extractor.get_pixel(3, 0)[0]) - 128).abs() <= 1);

    let crypto = render_effect(
        "ADBE Cryptomatte",
        "cryptomatte",
        serde_json::json!({
            "Selection": "left",
            "Display": "Matte",
            "Matte Only": true
        }),
    );
    assert_eq!(crypto.get_pixel(0, 0)[0], 255);
    assert_eq!(crypto.get_pixel(0, 0)[3], 255);
    assert_eq!(crypto.get_pixel(3, 0)[0], 0);
    assert_eq!(crypto.get_pixel(3, 0)[3], 255);
}

#[test]
fn lumetri_hsl_secondary_keys_shows_masks_and_corrects() {
    use super::lumetri::LumetriSettings;
    let image = RgbaImage::from_fn(2, 1, |x, _| {
        if x == 0 {
            image::Rgba([230, 20, 20, 255])
        } else {
            image::Rgba([20, 20, 230, 255])
        }
    });
    let base = |extra: serde_json::Value| -> serde_json::Map<String, serde_json::Value> {
        let mut map = serde_json::json!({
            "hslSecondary/key/hueEnabled": true,
            "hslSecondary/key/hueCenter": 0.0,
            "hslSecondary/key/hueRange": 20.0,
            "hslSecondary/key/hueSoftness": 10.0,
            "hslSecondary/key/saturationEnabled": true,
            "hslSecondary/key/lightnessEnabled": true,
            "hslSecondary/correction/saturation": 100.0
        })
        .as_object()
        .unwrap()
        .clone();
        if let Some(extra) = extra.as_object() {
            for (key, value) in extra {
                map.insert(key.clone(), value.clone());
            }
        }
        map
    };
    let effect = |params: serde_json::Value| AeEffect {
        match_name: "ADBE Lumetri".to_string(),
        effect_type: "lumetri".to_string(),
        params: Some(params),
        enabled: true,
        ..Default::default()
    };
    // Desaturate only the red hue region.
    let mut corrected = image.clone();
    let desaturate = effect(serde_json::Value::Object(base(serde_json::json!({
        "hslSecondary/correction/saturation": 0.0
    }))));
    super::lumetri::apply_cpu(&mut corrected, &LumetriSettings::parse(&desaturate, 0.0));
    let red = *corrected.get_pixel(0, 0);
    let blue = *corrected.get_pixel(1, 0);
    assert!(
        (i32::from(red[0]) - i32::from(red[1])).abs() <= 2,
        "{red:?}"
    );
    assert!(blue[2] > 200 && blue[0] < 40, "{blue:?}");

    // Show Mask White/Black exposes the key matte.
    let mut mask = image.clone();
    let show = effect(serde_json::Value::Object(base(serde_json::json!({
        "hslSecondary/key/showMask": true,
        "hslSecondary/key/maskStyle": "White/Black"
    }))));
    super::lumetri::apply_cpu(&mut mask, &LumetriSettings::parse(&show, 0.0));
    assert!(mask.get_pixel(0, 0)[0] > 240);
    assert!(mask.get_pixel(1, 0)[0] < 10);

    // Invert Mask flips the matte.
    let mut inverted = image.clone();
    let invert = effect(serde_json::Value::Object(base(serde_json::json!({
        "hslSecondary/key/showMask": true,
        "hslSecondary/key/maskStyle": "White/Black",
        "hslSecondary/key/invertMask": true
    }))));
    super::lumetri::apply_cpu(&mut inverted, &LumetriSettings::parse(&invert, 0.0));
    assert!(inverted.get_pixel(0, 0)[0] < 10);
    assert!(inverted.get_pixel(1, 0)[0] > 240);

    // Refinement blur/denoise forces the CPU path for the GPU pass.
    let refine = effect(serde_json::Value::Object(base(serde_json::json!({
        "hslSecondary/refine/blur": 50.0
    }))));
    let settings = LumetriSettings::parse(&refine, 0.0);
    assert!(settings.requires_cpu_fallback());
    let plain = LumetriSettings::parse(&desaturate, 0.0);
    assert!(!plain.requires_cpu_fallback());
    assert_eq!(corrected.get_pixel(1, 0)[2], blue[2]);
}

#[test]
fn primitive_perspective_projection_changes_the_rendered_mesh() {
    let comp = AeItem {
        width: 640,
        height: 480,
        ..AeItem::default()
    };
    let layer = AeLayer {
        layer_type: AeLayerType::ThreeD,
        primitive: Some(AePrimitive3d {
            kind: "cube".to_string(),
            size_x: 100.0,
            size_y: 100.0,
            size_z: 100.0,
            segments: 12,
            rings: 8,
            rotation_x: 20.0,
            rotation_y: 35.0,
            color: Some("#33ccff".to_string()),
            ..Default::default()
        }),
        ..AeLayer::default()
    };
    let ortho = render_layer(&layer, &comp, &AeRenderSettings::default()).unwrap();
    let perspective = render_layer(
        &layer,
        &comp,
        &AeRenderSettings {
            primitive_distance: Some(180.0),
            ..AeRenderSettings::default()
        },
    )
    .unwrap();
    assert!(ortho.image.pixels().any(|pixel| pixel[3] > 200));
    assert!(perspective.image.pixels().any(|pixel| pixel[3] > 200));
    assert_ne!(ortho.image, perspective.image);
}

#[test]
fn effect_parameter_sampling_honors_easing_bezier_and_hold() {
    let keyed = serde_json::json!([
        { "time": 0.0, "value": 0.0, "easing": "OutQuad" },
        { "time": 100.0, "value": 100.0, "bezier": { "x1": 0.25, "y1": 0.1, "x2": 0.25, "y2": 1.0 } },
        { "time": 200.0, "value": 200.0, "hold": true },
        { "time": 300.0, "value": 300.0 }
    ]);
    let at = |time: f64| super::effects::sample_param(&keyed, time).as_f64().unwrap();
    assert!((at(50.0) - 75.0).abs() < 1e-6);
    assert!(at(150.0) > 160.0 && at(150.0) < 200.0);
    assert!((at(250.0) - 200.0).abs() < 1e-6);
}

#[test]
fn renders_fill_and_tint_with_native_and_semantic_parameters() {
    let comp = AeItem {
        width: 640,
        height: 480,
        ..AeItem::default()
    };
    let render = |base: &str, match_name: &str, effect_type: &str, params: serde_json::Value| {
        let mut layer = AeLayer {
            layer_type: AeLayerType::Shape,
            effects_enabled: true,
            shapes: vec![rect_shape(base)],
            ..AeLayer::default()
        };
        layer.effects.push(AeEffect {
            effect_index: 1,
            match_name: match_name.to_string(),
            effect_type: effect_type.to_string(),
            params: Some(params),
            enabled: true,
            ..Default::default()
        });
        render_layer(&layer, &comp, &AeRenderSettings::default())
            .unwrap()
            .image
    };
    let center = |image: &RgbaImage| {
        let (width, height) = image.dimensions();
        *image.get_pixel(width / 2, height / 2)
    };

    let semantic_fill = render(
        "#00ff00",
        "ADBE Fill",
        "fill",
        serde_json::json!({ "color": "#ff0000", "opacity": 50.0 }),
    );
    let pixel = center(&semantic_fill);
    assert!((i32::from(pixel[0]) - 128).abs() <= 1, "{pixel:?}");
    assert!((i32::from(pixel[1]) - 128).abs() <= 1, "{pixel:?}");
    assert_eq!(pixel[2], 0);

    let native_fill = render(
        "#00ff00",
        "ADBE Fill",
        "fill",
        serde_json::json!({
            "ADBE Fill-0002": "#ff0000",
            "ADBE Fill-0005": 50.0
        }),
    );
    let pixel = center(&native_fill);
    assert!((i32::from(pixel[0]) - 128).abs() <= 1, "{pixel:?}");
    assert!((i32::from(pixel[1]) - 128).abs() <= 1, "{pixel:?}");

    for params in [
        serde_json::json!({
            "black": "#000000",
            "white": "#ff0000",
            "amount": 100.0
        }),
        serde_json::json!({
            "ADBE Tint-0001": "#000000",
            "ADBE Tint-0002": "#ff0000",
            "ADBE Tint-0003": 100.0
        }),
    ] {
        let tinted = render("#ffffff", "ADBE Tint", "tint", params);
        let pixel = center(&tinted);
        assert_eq!(pixel, image::Rgba([255, 0, 0, 255]), "{pixel:?}");
    }

    let gamma = render(
        "#ffffff",
        "ADBE Gamma/Pedestal/Gain2",
        "fill",
        serde_json::json!({
            "ADBE Gamma/Pedestal/Gain2-0002": 0.0,
            "ADBE Gamma/Pedestal/Gain2-0005": 0.25,
            "color": "#ff0000"
        }),
    );
    let pixel = center(&gamma);
    assert_eq!(pixel, image::Rgba([255, 0, 0, 255]), "{pixel:?}");
}
