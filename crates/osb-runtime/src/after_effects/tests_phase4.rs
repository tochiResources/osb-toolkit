use osb_ae::build::*;

use super::*;

fn rich_document_bytes() -> Vec<u8> {
    let mut builder = DocumentBuilder::new();
    let mut image = LayerSpec::new(30, "bg");
    image.source_id = Some(10);
    image.masks.push(MaskSpec {
        name: "Mask 1".to_string(),
        mode: MaskMode::Subtract,
        inverted: true,
        feather: [10.0, 20.0],
        opacity_percent: 75.0,
        expansion: 4.0,
        path: PathSpec::rect(0.2, 0.3, 0.8, 0.7),
    });
    image.layer_styles = default_layer_styles();
    let mut effect = EffectInstance::new("ADBE Test", "Test Effect");
    effect.definitions = vec![
        EffectParamDefinition::new("ADBE Test-0001", "Amount", EffectParamKind::FloatSlider),
        EffectParamDefinition::new("ADBE Test-0003", "Data", EffectParamKind::ArbitraryData),
    ];
    effect.params = vec![
        EffectParamValue::new("ADBE Test-0001", vec![40.0]),
        EffectParamValue::new("ADBE Test-0002", vec![1.0]),
        EffectParamValue {
            match_name: "ADBE Test-0003".to_string(),
            values: vec![0.0],
            keyframes: Vec::new(),
            expression: None,
            arbitrary: Some(vec![7u8; 180]),
        },
    ];
    image.effects.push(effect);

    let mut shape = LayerSpec::new(31, "box");
    shape.kind = LayerKind::Shape;
    shape.parent_id = Some(30);
    shape.track_matte = Some(TrackMatteSpec {
        layer_id: 30,
        alpha: true,
        inverted: false,
        luma: false,
    });
    let mut group = ShapeGroupSpec::new(ShapeGeometry::Rect {
        name: Some("Rect 1".to_string()),
        size: [100.0, 50.0],
        position: [5.0, 6.0],
        roundness: Some(4.0),
    });
    group.name = Some("Group 1".to_string());
    group.position = [10.0, 20.0];
    group.scale = [200.0, 300.0];
    group.rotation = 45.0;
    group.opacity = 50.0;
    group.paints.push(ShapePaint::Fill {
        name: Some("Fill 1".to_string()),
        color: [1.0, 0.5, 0.0, 1.0],
        opacity: Some(0.5),
    });
    group.operators.push(ShapeOperator::TrimPaths {
        name: Some("Trim 1".to_string()),
        start: 10.0,
        end: 90.0,
        offset: 0.0,
    });
    group.operators.push(ShapeOperator::Repeater {
        name: Some("Repeater 1".to_string()),
        copies: 3.0,
        offset: [10.0, 0.0],
    });
    shape.shape_groups.push(group);

    let mut text = LayerSpec::new(32, "Title");
    text.kind = LayerKind::Text;
    text.text = Some(TextDocumentSpec {
        text: "Hello".to_string(),
        font: "MyriadPro-Regular".to_string(),
        font_size: 72.0,
        fill_argb: [1.0, 0.5, 0.25, 0.75],
        tracking: 100.0,
        justification: 2,
        leading: 98.0,
        faux_bold: true,
        faux_italic: true,
        caps: 2,
        baseline: 1,
        baseline_shift: 41.0,
        horizontal_scale: 0.9,
        vertical_scale: 1.5,
        tsume: 0.5,
        text_box: Some([0.0, 0.0, 10.0, 5.0]),
        kerning: vec![(2, 50.0)],
    });

    let mut camera = LayerSpec::new(33, "Camera 1");
    camera.kind = LayerKind::Camera;
    camera.camera = Some(CameraSpec {
        position: [0.0, 0.0, -1000.0],
        point_of_interest: [320.0, 240.0, 0.0],
        zoom: 1000.0,
        auto_focus: true,
        focus_distance: Some(1000.0),
        aperture: Some(5.0),
        blur_level: Some(50.0),
        depth_of_field: true,
    });

    let mut light = LayerSpec::new(34, "Light 1");
    light.kind = LayerKind::Light;
    light.light = Some(LightSpec {
        kind: LightKind::Spot,
        position: [0.0, 0.0, 0.0],
        intensity: 50.0,
        color: [1.0, 1.0, 1.0, 1.0],
        radius: 20.0,
        falloff: 50.0,
        casts_shadows: true,
        shadow_darkness: 40.0,
        shadow_diffusion: 8.0,
    });

    let comp = CompositionSpec {
        width: 640,
        height: 480,
        timebase: Timebase::from_frame_rate(30.0).unwrap(),
        duration_ms: 2000.0,
        work_area_start_ms: 0.0,
        work_area_end_ms: None,
        background: [0, 0, 0],
        motion_blur: false,
        shutter_angle: 180.0,
        pixel_aspect: (1, 1),
        display_start_ms: None,
        renderer: None,
        layers: vec![image, shape, text, camera, light],
        markers: Vec::new(),
    };
    builder.add_composition(20, "Main", comp);
    builder.build().unwrap().write_aep().unwrap()
}

#[test]
fn static_document_normalizes_rich_models_like_live_enrichment() {
    let bytes = rich_document_bytes();
    let document = osb_ae::AeDocument::parse_aep(&bytes).unwrap();
    let project = AeProject::from_document(&document, &AeParseOptions::default());
    let comp = project.compositions().next().expect("Main comp");
    assert_eq!(comp.name, "Main");
    assert_eq!(comp.width, 640);
    assert_eq!(comp.height, 480);
    let layers = &comp.layers;
    assert_eq!(layers.len(), 5);
    let image = layers.iter().find(|layer| layer.name == "bg").unwrap();
    assert_eq!(image.masks.len(), 1);
    let mask = &image.masks[0];
    assert_eq!(mask.name.as_deref(), Some("Mask 1"));
    assert_eq!(mask.mode, "subtract");
    assert!(mask.inverted);
    assert_eq!(mask.feather_x, 10.0);
    assert_eq!(mask.feather_y, 20.0);
    assert_eq!(mask.opacity, 75.0);
    assert_eq!(mask.expansion, 4.0);
    assert!(mask.path.is_some());
    assert_eq!(image.layer_styles.len(), 9);
    assert!(image
        .layer_styles
        .iter()
        .any(|style| style.name == "Drop Shadow" && style.properties.is_some()));
    assert_eq!(image.effects.len(), 1);
    let effect = &image.effects[0];
    assert_eq!(effect.match_name, "ADBE Test");
    assert_eq!(effect.display_name.as_deref(), Some("Test Effect"));
    assert_eq!(effect.definition_source.as_deref(), Some("instance"));
    assert!(effect.defaults.is_some());
    assert!(effect.param_definitions.is_some());
    assert_eq!(effect.effect_index, 1);

    let shape_layer = layers.iter().find(|layer| layer.name == "box").unwrap();
    assert_eq!(shape_layer.parent_id, Some(30));
    assert_eq!(shape_layer.shapes.len(), 1);
    let shape = &shape_layer.shapes[0];
    assert_eq!(shape.shape_type, "rect");
    assert_eq!(shape.fill_color.as_deref(), Some("#ff8000"));
    assert_eq!(shape.fill_opacity, Some(50.0));
    assert_eq!(shape.fill_composite.as_deref(), Some("nonzero"));
    assert_eq!(shape.group_position_x, Some(10.0));
    assert_eq!(shape.group_position_y, Some(20.0));
    assert_eq!(shape.group_scale_x, Some(200.0));
    assert_eq!(shape.group_rotation, Some(45.0));
    assert_eq!(shape.group_opacity, Some(50.0));
    assert_eq!(shape.trim_start, Some(10.0));
    assert_eq!(shape.trim_end, Some(90.0));
    assert_eq!(shape.repeater_copies, Some(3.0));
    let matte = shape_layer.matte.as_ref().expect("track matte");
    assert_eq!(matte.mode, "alpha");
    assert_eq!(matte.ae_layer_id, Some(30));
    assert_eq!(matte.layer_id, Some(30));
    assert_eq!(matte.layer_name.as_deref(), Some("bg"));

    let text_layer = layers.iter().find(|layer| layer.name == "Title").unwrap();
    let text = text_layer.text.as_ref().expect("text");
    assert_eq!(text.input, "Hello");
    assert_eq!(text.font_name.as_deref(), Some("MyriadPro-Regular"));
    assert_eq!(text.font_size, Some(72.0));
    assert_eq!(text.color.as_deref(), Some("#8040bf"));
    assert_eq!(
        text.fonts,
        vec![
            "Myriad-Roman".to_string(),
            "MyriadPro-Regular".to_string(),
            "AdobeInvisFont".to_string()
        ]
    );
    assert_eq!(text.style_runs.len(), 1);
    let run = &text.style_runs[0];
    assert!(run.faux_bold && run.faux_italic);
    assert_eq!(run.fill_color.as_deref(), Some("#8040bf"));
    assert_eq!(run.tracking, Some(100.0));
    assert_eq!(run.baseline.as_deref(), Some("superscript"));
    assert_eq!(run.horizontal_scale, Some(0.9));
    assert_eq!(run.vertical_scale, Some(1.5));
    assert_eq!(run.baseline_shift, Some(41.0));
    assert_eq!(run.stroke_width, Some(1.0));
    assert_eq!(text.paragraph_runs.len(), 1);
    assert_eq!(
        text.paragraph_runs[0].justification.as_deref(),
        Some("center")
    );
    assert_eq!(text.kerning.len(), 1);
    assert_eq!(text.kerning[0].amount, Some(50.0));
    let frame = text.box_frame.as_ref().expect("box");
    assert_eq!(frame.width, 10.0);
    assert_eq!(frame.height, 5.0);
    assert_eq!(text.justification.as_deref(), Some("center"));

    let camera = layers
        .iter()
        .find(|layer| layer.name == "Camera 1")
        .unwrap();
    let camera_info = camera.camera.as_ref().expect("camera");
    assert_eq!(camera_info.zoom, Some(1000.0));
    // Real After Effects stores no camera Auto Focus property.
    assert!(!camera_info.auto_focus);
    assert!(camera_info.depth_of_field);
    assert_eq!(camera_info.aperture, Some(5.0));
    assert_eq!(camera_info.blur_level, Some(50.0));
    assert_eq!(
        camera_info.position,
        Some(serde_json::json!([0.0, 0.0, -1000.0]))
    );

    let light = layers.iter().find(|layer| layer.name == "Light 1").unwrap();
    let light_info = light.light.as_ref().expect("light");
    assert_eq!(light_info.light_type, "spot");
    assert_eq!(light_info.intensity, Some(50.0));
    assert_eq!(light_info.color.as_deref(), Some("#ffffff"));
    assert_eq!(light_info.radius, Some(20.0));
    assert_eq!(light_info.falloff, Some(50.0));
    assert!(light_info.casts_shadows);
    assert_eq!(light_info.shadow_darkness, Some(40.0));
    assert_eq!(light_info.shadow_diffusion, Some(8.0));
}

#[test]
fn static_sequence_layers_keep_animation_metadata_and_path() {
    let mut builder = DocumentBuilder::new();
    let mut sequence = FootageSpec::image("assets/frame_", 32, 32);
    sequence.file_type = "png!".to_string();
    sequence.name = Some("frame_0001.png".to_string());
    sequence.native_frame_rate = 24;
    sequence.conform_frame_rate = Some(24);
    sequence.duration = Some((3, 24));
    sequence.sequence = Some(SequenceSpec {
        prefix: "frame_".to_string(),
        suffix: ".png".to_string(),
        start: 1,
        end: 3,
        digits: 4,
        files: Vec::new(),
    });
    builder.add_item(ProjectItem::folder(
        1,
        "Assets",
        vec![ProjectItem::footage(11, "frame_0001.png", sequence)],
    ));
    let mut image = LayerSpec::new(30, "seq");
    image.source_id = Some(11);
    let composition = CompositionSpec {
        width: 640,
        height: 480,
        timebase: Timebase::from_frame_rate(30.0).unwrap(),
        duration_ms: 1000.0,
        layers: vec![image],
        ..CompositionSpec::default()
    };
    builder.add_composition(20, "Main", composition);
    let bytes = builder.build().unwrap().write_aep().unwrap();
    let document = osb_ae::AeDocument::parse_aep(&bytes).unwrap();
    let project = AeProject::from_document(&document, &AeParseOptions::default());
    let layer = &project
        .compositions()
        .find(|comp| comp.name == "Main")
        .unwrap()
        .layers[0];
    assert_eq!(layer.layer_type, AeLayerType::Sequence);
    assert!(layer.auto_gen);
    assert_eq!(layer.frame_rate, Some(24.0));
    assert_eq!(layer.path.as_deref(), Some("assets/frame_.png"));

    let (storyboard, _) = crate::import::from_ae_project_with(
        &project,
        &crate::import::AeStoryboardOptions::default(),
        None,
    )
    .unwrap();
    let sprites: Vec<_> = storyboard
        .layers()
        .flat_map(|layer| layer.sprites())
        .collect();
    assert_eq!(sprites.len(), 1);
    assert_eq!(sprites[0].texture_path, "assets/frame_.png");
    let animation = sprites[0].animation.expect("sequence animation");
    assert_eq!(animation.frame_delay, 1000.0 / 24.0);
    assert_eq!(animation.frame_count, 24);
}

#[test]
fn static_documents_detect_adobe_disk_cache_metadata() {
    let json = br#"{"adobeDiskCache":{"directory":"D:/ae-cache","frames":[{"composition":"Main","timeMs":250,"file":"frame.aecache","width":640,"height":480}]}}"#;
    let document = osb_ae::AeDocument::from_chunks(
        vec![osb_ae::Chunk::data(*b"Utf8", json.to_vec())],
        Vec::new(),
    );
    let project = AeProject::from_document(&document, &AeParseOptions::default());
    let cache = project.adobe_cache.as_ref().expect("cache metadata");
    assert_eq!(cache.directory.as_deref(), Some("D:/ae-cache"));
    assert_eq!(cache.frames.len(), 1);
    assert_eq!(cache.frames[0].composition.as_deref(), Some("Main"));
    assert_eq!(cache.frames[0].time, Some(250.0));
    assert_eq!(cache.frames[0].file, "frame.aecache");

    let plain = osb_ae::AeDocument::from_chunks(
        vec![osb_ae::Chunk::data(*b"Utf8", br#"{"live":true}"#.to_vec())],
        Vec::new(),
    );
    let project = AeProject::from_document(&plain, &AeParseOptions::default());
    assert!(project.adobe_cache.is_none());
}

#[test]
fn selector_expression_evaluates_against_text_position_globals() {
    use crate::after_effects::expressions::{evaluate_selector_expression, ExprLimits};
    let limits = ExprLimits::default();
    let value = evaluate_selector_expression(
        "textIndex % 2 == 0 ? 100 : 0",
        0.0,
        "Layer",
        "Main",
        2,
        4,
        0.0,
        &limits,
    )
    .unwrap();
    assert_eq!(value, 100.0);
    let ramped = evaluate_selector_expression(
        "selectorValue + (textIndex - 1) / (textTotal - 1) * 50",
        0.0,
        "Layer",
        "Main",
        3,
        3,
        10.0,
        &limits,
    )
    .unwrap();
    assert!((ramped - 60.0).abs() < 1e-9);
    assert!(evaluate_selector_expression(
        "this is not valid +",
        0.0,
        "Layer",
        "Main",
        1,
        1,
        0.0,
        &limits
    )
    .is_err());
}

#[test]
fn static_effects_parse_fill_opacity_and_tint_parameters() {
    let color_definition = |name: &str, default: [f64; 4]| EffectParamDefinition {
        match_name: name.to_string(),
        name: "Color".to_string(),
        kind: EffectParamKind::Color,
        default: EffectParamDefault::Color(default),
        min: None,
        max: None,
    };
    let fixed_definition = |name: &str, label: &str, default: f64| EffectParamDefinition {
        match_name: name.to_string(),
        name: label.to_string(),
        kind: EffectParamKind::FixedSlider,
        default: EffectParamDefault::Fixed(default),
        min: None,
        max: None,
    };
    let mut layer = LayerSpec::new(40, "fx");
    let mut fill = EffectInstance::new("ADBE Fill", "Fill");
    fill.definitions = vec![
        color_definition("ADBE Fill-0002", [1.0, 1.0, 1.0, 1.0]),
        fixed_definition("ADBE Fill-0005", "Opacity", 1.0),
    ];
    fill.params = vec![
        EffectParamValue::new("ADBE Fill-0002", vec![255.0, 255.0, 0.0, 0.0]),
        EffectParamValue::new("ADBE Fill-0005", vec![50.0]),
    ];
    layer.effects.push(fill);
    let mut tint = EffectInstance::new("ADBE Tint", "Tint");
    tint.definitions = vec![
        color_definition("ADBE Tint-0001", [0.0, 0.0, 0.0, 1.0]),
        color_definition("ADBE Tint-0002", [1.0, 1.0, 1.0, 1.0]),
        fixed_definition("ADBE Tint-0003", "Amount to Tint", 100.0),
    ];
    tint.params = vec![
        EffectParamValue::new("ADBE Tint-0001", vec![255.0, 0.0, 0.0, 0.0]),
        EffectParamValue::new("ADBE Tint-0002", vec![255.0, 255.0, 255.0, 255.0]),
        EffectParamValue::new("ADBE Tint-0003", vec![50.0]),
    ];
    layer.effects.push(tint);
    let comp = CompositionSpec {
        width: 640,
        height: 480,
        timebase: Timebase::from_frame_rate(30.0).unwrap(),
        duration_ms: 1000.0,
        layers: vec![layer],
        ..CompositionSpec::default()
    };
    let mut builder = DocumentBuilder::new();
    builder.add_composition(20, "Main", comp);
    let bytes = builder.build().unwrap().write_aep().unwrap();
    let document = osb_ae::AeDocument::parse_aep(&bytes).unwrap();
    let project = AeProject::from_document(&document, &AeParseOptions::default());
    let layer = &project.compositions().next().unwrap().layers[0];
    assert_eq!(layer.effects.len(), 2);
    let fill = &layer.effects[0];
    assert_eq!(fill.match_name, "ADBE Fill");
    assert_eq!(fill.effect_type, "fill");
    let color_value = |value: &serde_json::Value| -> String {
        value
            .as_str()
            .or_else(|| {
                value
                    .get(0)
                    .and_then(|first| first.get("value"))
                    .and_then(serde_json::Value::as_str)
            })
            .unwrap_or_default()
            .to_string()
    };
    let fill_params = fill.params.as_ref().unwrap();
    assert_eq!(color_value(&fill_params["ADBE Fill-0002"]), "#ff0000");
    assert_eq!(fill_params["ADBE Fill-0005"], 50.0);
    let tint = &layer.effects[1];
    assert_eq!(tint.match_name, "ADBE Tint");
    assert_eq!(tint.effect_type, "tint");
    let tint_params = tint.params.as_ref().unwrap();
    assert_eq!(color_value(&tint_params["ADBE Tint-0001"]), "#000000");
    assert_eq!(color_value(&tint_params["ADBE Tint-0002"]), "#ffffff");
    assert_eq!(tint_params["ADBE Tint-0003"], 50.0);
}
