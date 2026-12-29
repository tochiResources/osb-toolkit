use crate::typed::{self, PropNode};
use crate::*;

fn property_number(group: &typed::PropGroup<'_, '_>, name: &str) -> Option<f64> {
    match group.get(name)? {
        PropNode::Property(property) => property
            .static_value()
            .and_then(|values| values.first().copied()),
        _ => None,
    }
}

#[test]
fn timebase_snaps_common_rates_and_rationals() {
    let ntsc = Timebase::from_frame_rate(29.97).unwrap();
    assert_eq!(ntsc.timescale, 30_000);
    assert_eq!(ntsc.frame_duration, 1001);
    assert!((ntsc.frame_rate() - 30_000.0 / 1001.0).abs() < 1e-9);
    let film = Timebase::from_frame_rate(23.976).unwrap();
    assert_eq!((film.timescale, film.frame_duration), (24_000, 1001));
    let pal = Timebase::from_frame_rate(59.94).unwrap();
    assert_eq!((pal.timescale, pal.frame_duration), (60_000, 1001));
    let whole = Timebase::from_frame_rate(30.0).unwrap();
    assert_eq!((whole.timescale, whole.frame_duration), (30, 1));
    let custom = Timebase::from_frame_rate(12.5).unwrap();
    assert_eq!((custom.timescale, custom.frame_duration), (25, 2));
    assert_eq!(whole.units(1000.0), 30);
    assert!((whole.snap_ms(1007.0) - 1000.0).abs() < 1e-6);
    assert!(Timebase::from_frame_rate(0.0).is_err());
}

#[test]
fn authored_icc_profiles_are_v4_with_descriptions() {
    for (profile, description) in [
        (IccProfile::Srgb, "sRGB IEC61966-2.1"),
        (IccProfile::Rec709, "Rec.709"),
        (IccProfile::Rec709Gamma24, "Rec.709 Gamma 2.4"),
    ] {
        let bytes = profile.bytes().expect("authored profile");
        let size = u32::from_be_bytes(bytes[0..4].try_into().unwrap()) as usize;
        assert_eq!(size, bytes.len());
        assert_eq!(&bytes[8..12], &0x0430_0000u32.to_be_bytes());
        assert_eq!(&bytes[12..16], b"mntr");
        assert_eq!(&bytes[36..40], b"acsp");
        assert_eq!(profile.description(), Some(description));
        assert!(bytes
            .windows(description.len())
            .any(|window| window == description.as_bytes()));
    }
    assert!(IccProfile::None.bytes().is_none());

    let mut builder = DocumentBuilder::new();
    for profile in [
        IccProfile::None,
        IccProfile::Srgb,
        IccProfile::Rec709,
        IccProfile::Rec709Gamma24,
    ] {
        builder.config = ProjectConfig {
            working_space: profile,
            ..ProjectConfig::default()
        };
        let document = builder.build().unwrap();
        let parsed = AeDocument::parse_aep(&document.write_aep().unwrap()).unwrap();
        let settings = parsed.settings();
        match profile {
            IccProfile::None => assert_eq!(settings.working_space, Some(typed::WorkingSpace::None)),
            IccProfile::Srgb => assert_eq!(
                settings.working_space,
                Some(typed::WorkingSpace::Profile(
                    "sRGB IEC61966-2.1".to_string()
                ))
            ),
            IccProfile::Rec709 => assert_eq!(
                settings.working_space,
                Some(typed::WorkingSpace::Profile("Rec.709".to_string()))
            ),
            IccProfile::Rec709Gamma24 => assert_eq!(
                settings.working_space,
                Some(typed::WorkingSpace::Profile(
                    "Rec.709 Gamma 2.4".to_string()
                ))
            ),
        }
    }
}

fn sample_builder() -> DocumentBuilder {
    let mut config = ProjectConfig {
        version: typed::AeVersion {
            major: 25,
            minor: 4,
            bugfix: 1,
            stage: 0,
            build: 0,
            raw: 0,
        },
        bit_depth: 16,
        expression_engine: "extendscript".to_string(),
        time_display: typed::TimeDisplay::Frames,
        frame_start: 1,
        linearize: true,
        blend_linear: true,
        working_gamma_24: true,
        scene_compensation: false,
        ..ProjectConfig::default()
    };
    config.effect_definitions.push(EffectDefinition {
        match_name: "ADBE Test".to_string(),
        display_name: "Test Effect".to_string(),
        params: vec![
            {
                let mut param = EffectParamDefinition::new(
                    "ADBE Test-0001",
                    "Amount",
                    EffectParamKind::FloatSlider,
                );
                param.default = EffectParamDefault::Float(25.0);
                param.min = Some(0.0);
                param.max = Some(100.0);
                param
            },
            {
                let mut param = EffectParamDefinition::new(
                    "ADBE Test-0002",
                    "Enabled",
                    EffectParamKind::Checkbox,
                );
                param.default = EffectParamDefault::Bool(true);
                param
            },
            EffectParamDefinition::new("ADBE Test-0003", "LUT", EffectParamKind::ArbitraryData),
        ],
    });

    let mut builder = DocumentBuilder::new();
    builder.config = config;

    let mut sequence = FootageSpec::image("assets/frame_", 32, 32);
    sequence.file_type = "png!".to_string();
    sequence.name = Some("frame_0001.png".to_string());
    sequence.sequence = Some(SequenceSpec {
        prefix: "frame_".to_string(),
        suffix: ".png".to_string(),
        start: 1,
        end: 3,
        digits: 4,
        files: Vec::new(),
    });
    sequence.duration = Some((1, 30));
    let mut psd = FootageSpec::image("assets/doc.psd", 1000, 800);
    psd.psd_layer = Some(PsdLayerSpec {
        index: 7,
        name: "layer".to_string(),
        bounds: [0, 0, 15, 48],
        document: [1000, 800],
    });
    builder.add_item(ProjectItem::folder(
        1,
        "Assets",
        vec![
            ProjectItem::footage(10, "bg.png", FootageSpec::image("assets/bg.png", 100, 50)),
            ProjectItem::footage(11, "frame_0001.png", sequence),
            ProjectItem::footage(12, "doc.psd", psd),
            ProjectItem::footage(
                13,
                "Red Solid",
                FootageSpec::solid("Red Solid", 20, 10, [1.0, 1.0, 0.0, 0.0]),
            ),
        ],
    ));

    let mut image = LayerSpec::new(30, "bg");
    image.source_id = Some(10);
    image.transform.position = [100.0, 200.0, 0.0];
    image.transform.anchor_fraction = [0.0, 0.0, 0.0];
    image.transform.scale_percent = [50.0, 75.0, 100.0];
    image.transform.opacity = 50.0;
    image.transform.opacity_expression = Some("loopOut()".to_string());
    image.masks.push(MaskSpec {
        name: "Mask 1".to_string(),
        mode: MaskMode::Subtract,
        inverted: true,
        feather: [10.0, 20.0],
        opacity_percent: 75.0,
        expansion: 4.0,
        path: PathSpec::rect(0.2, 0.3, 0.8, 0.7),
    });
    image.markers.push({
        let mut marker = MarkerSpec::new(1000.0, "hit");
        marker.duration_ms = 500.0;
        marker.chapter = "chapter".to_string();
        marker.url = "https://example.com".to_string();
        marker.frame_target = "frame".to_string();
        marker.cue_point_name = "cue".to_string();
        marker.label = 3;
        marker.cue_type = 4;
        marker.cue_params.push(("k1".to_string(), "v1".to_string()));
        marker
    });
    image.layer_styles = default_layer_styles();
    let mut effect = EffectInstance::new("ADBE Test", "Test Effect");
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
    shape.collapse_transformations = true;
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
    text.text_animators.push(TextAnimatorSpec {
        name: "Animator 1".to_string(),
        properties: vec![("ADBE Text Position 3D".to_string(), vec![1.0, 2.0, 3.0])],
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

    let mut comp = CompositionSpec {
        width: 640,
        height: 480,
        timebase: Timebase::from_frame_rate(29.97).unwrap(),
        duration_ms: 2000.0,
        work_area_start_ms: 0.0,
        work_area_end_ms: Some(1500.0),
        background: [10, 20, 30],
        motion_blur: true,
        shutter_angle: 180.0,
        pixel_aspect: (1, 1),
        display_start_ms: Some(0.0),
        renderer: Some(("ADBE Classic 3D".to_string(), "Classic 3D".to_string())),
        layers: vec![image, shape, text, camera, light],
        markers: vec![{
            let mut marker = MarkerSpec::new(0.0, "AeToOsb.imported");
            marker.cue_params = vec![("mapset".into(), "C:/Songs/1 A - B".into())];
            marker
        }],
    };
    comp.layers[0].parent_id = None;
    builder.add_composition(20, "Main", comp);
    builder
}

fn collect_pin_children<'a>(
    chunks: &'a [crate::tree::Chunk],
    out: &mut Vec<&'a [crate::tree::Chunk]>,
) {
    for chunk in chunks {
        if chunk.list_type() == Some(*b"Pin ") {
            out.push(chunk.children());
        }
        collect_pin_children(chunk.children(), out);
    }
}

#[test]
fn sequence_and_audio_footage_use_after_effects_native_blocks() {
    let mut builder = DocumentBuilder::new();
    let mut sequence = FootageSpec::image("assets/frame_0001.png", 320, 180);
    sequence.file_type = "png!".to_string();
    sequence.name = Some("frame_0001.png".to_string());
    sequence.native_frame_rate = 24;
    sequence.duration = Some((3, 24));
    sequence.file_size = 12345;
    sequence.sequence = Some(SequenceSpec {
        prefix: "frame_".to_string(),
        suffix: ".png".to_string(),
        start: 1,
        end: 3,
        digits: 4,
        files: vec![
            "frame_0001.png".to_string(),
            "frame_0002.png".to_string(),
            "frame_0003.png".to_string(),
        ],
    });
    let mut audio = FootageSpec::image("assets/audio.mp3", 0, 0);
    audio.file_type = "MP3A".to_string();
    audio.name = Some("audio.mp3".to_string());
    audio.bits_per_pixel = 0;
    audio.audio_sample_rate = Some(44100.0);
    audio.duration = Some((100, 44100));
    audio.file_size = 4321;
    builder.add_footage(10, "frame_0001.png", sequence);
    builder.add_footage(11, "audio.mp3", audio);

    let bytes = builder.build().unwrap().write_aep().unwrap();
    let file = crate::tree::parse(&bytes).unwrap();
    let mut pins = Vec::new();
    collect_pin_children(&file.chunks, &mut pins);

    let sequence_pin = pins
        .iter()
        .find(|children| {
            children
                .iter()
                .find(|c| c.id == *b"sspc")
                .and_then(|c| match &c.body {
                    crate::tree::Body::Data(data) => data.get(22..26),
                    _ => None,
                })
                == Some(b"png!")
        })
        .expect("sequence pin");
    let sspc = match &sequence_pin.iter().find(|c| c.id == *b"sspc").unwrap().body {
        crate::tree::Body::Data(data) => data,
        _ => panic!("sspc"),
    };
    assert_eq!(int_be(sspc, 168), 2);
    assert_eq!(int_be(sspc, 172), 1);
    assert_eq!(int_be(sspc, 176), 3);
    assert_eq!(int_be(sspc, 180), 4);
    assert_eq!(&sspc[184..188], &[1, 0, 1, 1]);
    assert_eq!(sspc[114], 0x08);
    assert_eq!(&sspc[196..204], &[0; 8]);
    let opti = match &sequence_pin.iter().find(|c| c.id == *b"opti").unwrap().body {
        crate::tree::Body::Data(data) => data,
        _ => panic!("opti"),
    };
    assert_eq!(opti.len(), 322);
    assert_eq!(&opti[0..4], b"png!");
    assert_eq!(u16::from_be_bytes([opti[8], opti[9]]), 322);
    assert_eq!(u16::from_be_bytes([opti[20], opti[21]]), 320);
    assert_eq!(u16::from_be_bytes([opti[24], opti[25]]), 180);
    assert_eq!(u16::from_be_bytes([opti[52], opti[53]]), 1280);
    assert_eq!(&opti[58..72], b"frame_0001.png");
    assert!(!sequence_pin.iter().any(|c| c.list_type() == Some(*b"StVc")));

    let audio_pin = pins
        .iter()
        .find(|children| {
            children
                .iter()
                .find(|c| c.id == *b"sspc")
                .and_then(|c| match &c.body {
                    crate::tree::Body::Data(data) => data.get(22..26),
                    _ => None,
                })
                == Some(b"MP3A")
        })
        .expect("audio pin");
    let sspc = match &audio_pin.iter().find(|c| c.id == *b"sspc").unwrap().body {
        crate::tree::Body::Data(data) => data,
        _ => panic!("audio sspc"),
    };
    assert_eq!(sspc[112], 0x08);
    assert_eq!(sspc[115], 1);
    assert_eq!(sspc[159], 0x08);
    assert_eq!(sspc[199], 1);
    assert_eq!(int_be(sspc, 208), 4321);
    let opti = match &audio_pin.iter().find(|c| c.id == *b"opti").unwrap().body {
        crate::tree::Body::Data(data) => data,
        _ => panic!("audio opti"),
    };
    assert_eq!(opti.len(), 58);
    assert_eq!(&opti[0..4], b"MP3A");
    assert_eq!(&opti[30..34], b"GEPM");
    assert_eq!(&opti[34..42], &[0xff, 0xff, 0xff, 0xff, 0, 0, 0, 0]);
    assert_eq!(opti[42], 0);
    assert_eq!(opti[46], 1);
}

fn int_be(bytes: &[u8], offset: usize) -> u32 {
    u32::from_be_bytes(bytes[offset..offset + 4].try_into().unwrap())
}

#[test]
fn builds_project_tree_footage_layers_content_and_roundtrips() {
    let builder = sample_builder();
    let mut document = builder.build().unwrap();
    let bytes = document.write_aep().unwrap();
    let parsed = AeDocument::parse_aep(&bytes).unwrap();
    assert_eq!(parsed.file().file_version().unwrap().text(), "25.4.1x0");
    let settings = parsed.settings();
    assert_eq!(settings.bits_per_channel, Some(16));
    assert_eq!(settings.frame_start, Some(1));
    assert_eq!(settings.expression_engine.as_deref(), Some("extendscript"));
    assert_eq!(settings.time_display, Some(typed::TimeDisplay::Frames));
    assert!(settings.linearize && settings.blend_linear);
    assert_eq!(settings.working_gamma_24, Some(true));
    assert_eq!(settings.scene_compensation, Some(false));

    let view = parsed.view().unwrap();
    let folder = view
        .items()
        .find(|item| item.name().as_deref() == Some("Assets"))
        .unwrap();
    assert_eq!(folder.kind(), Some(typed::ItemKind::Folder));
    assert_eq!(folder.children().count(), 4);
    let image_item = view.item_by_id(10).unwrap();
    let image_footage = image_item.footage().unwrap();
    assert_eq!((image_footage.width, image_footage.height), (100, 50));
    assert_eq!(image_footage.path.as_deref(), Some("assets/bg.png"));
    let sequence_item = view.item_by_id(11).unwrap();
    let sequence = sequence_item.sequence_info().unwrap();
    assert_eq!(sequence.prefix, "frame_");
    assert_eq!(sequence.suffix, ".png");
    assert_eq!((sequence.start, sequence.end, sequence.digits), (1, 3, 4));
    assert_eq!(sequence.nth_file_name(1).as_deref(), Some("frame_0002.png"));
    let psd_item = view.item_by_id(12).unwrap();
    let psd = psd_item.footage().unwrap().psd_layer.unwrap();
    assert_eq!(psd.index, 7);
    assert_eq!(psd.name, "layer");
    assert_eq!(psd.size(), Some((48, 15)));
    let solid = view.item_by_id(13).unwrap().footage().unwrap();
    assert!(solid.is_solid);
    assert_eq!(solid.solid_rgb(), Some([1.0, 0.0, 0.0]));

    let comp_item = view.item_by_id(20).unwrap();
    assert_eq!(comp_item.kind(), Some(typed::ItemKind::Composition));
    let comp = comp_item.comp().unwrap();
    let header = comp.header().unwrap();
    assert_eq!((header.width, header.height), (640, 480));
    assert!((header.time_base.frame_rate().unwrap() - 29.97).abs() < 1e-6);
    assert_eq!(header.background, [10, 20, 30]);
    let comp_markers = comp.markers();
    assert_eq!(comp_markers.len(), 1);
    assert_eq!(comp_markers[0].comment, "AeToOsb.imported");
    assert_eq!(comp_markers[0].time_seconds, 0.0);
    assert_eq!(
        comp_markers[0].cue_params,
        vec![("mapset".into(), "C:/Songs/1 A - B".into())]
    );
    assert!(header.motion_blur);
    assert_eq!(header.work_area_end_units, Some(35_964));
    let renderer = comp.renderer().unwrap();
    assert_eq!(renderer.match_name, "ADBE Classic 3D");
    assert_eq!(renderer.display_name, "Classic 3D");

    let layers: Vec<_> = comp.layers().collect();
    assert_eq!(layers.len(), 5);
    let bg = layers
        .iter()
        .find(|layer| layer.name().as_deref() == Some("bg"))
        .unwrap();
    let bg_header = bg.header().unwrap();
    assert_eq!(bg_header.id, 30);
    assert_eq!(bg_header.source_id, Some(10));
    assert_eq!(bg_header.quality, typed::Quality::Best);
    assert!(bg_header.is_video_enabled());
    let transform = bg.transform(640, 480).unwrap();
    assert_eq!(transform.position.value, [100.0, 200.0, 0.0]);
    assert_eq!(transform.anchor_fraction.value, [0.0, 0.0, 0.0]);
    assert_eq!(transform.scale_percent.value, [50.0, 75.0, 100.0]);
    assert_eq!(transform.opacity_percent.value, 50.0);
    let transform_group = match bg
        .properties()
        .unwrap()
        .get("ADBE Transform Group")
        .unwrap()
    {
        PropNode::Group(group) => group,
        _ => panic!("transform group"),
    };
    let opacity_property = match transform_group.get("ADBE Opacity").unwrap() {
        PropNode::Property(property) => property,
        _ => panic!("opacity property"),
    };
    assert_eq!(opacity_property.expression().as_deref(), Some("loopOut()"));
    assert_eq!(opacity_property.expression_enabled(), Some(true));

    let masks = bg.masks();
    assert_eq!(masks.len(), 1);
    assert_eq!(masks[0].name.as_deref(), Some("Mask 1"));
    assert_eq!(masks[0].mode, Some(typed::MaskMode::Subtract));
    assert_eq!(masks[0].inverted, Some(true));
    assert_eq!(masks[0].feather.value, [10.0, 20.0]);
    assert!((masks[0].opacity_percent.value - 75.0).abs() < 1e-9);
    assert_eq!(masks[0].expansion.value, 4.0);
    assert_eq!(masks[0].shapes.len(), 1);
    assert_eq!(masks[0].shapes[0].vertex_count(), 4);

    let markers = bg.markers();
    assert_eq!(markers.len(), 1);
    assert_eq!(markers[0].comment, "hit");
    assert_eq!(markers[0].duration_seconds, Some(0.5));
    assert_eq!(markers[0].chapter, "chapter");
    assert_eq!(markers[0].cue_params, vec![("k1".into(), "v1".into())]);

    let effects = bg.effects();
    assert_eq!(effects.len(), 1);
    let fx = &effects[0];
    assert_eq!(fx.match_name(), "ADBE Test");
    assert_eq!(fx.display_name().as_deref(), Some("Test Effect"));
    assert_eq!(
        view.definition_source(fx),
        typed::DefinitionSource::Instance
    );
    let params = view.effect_params(fx);
    assert_eq!(params.len(), 4);
    assert_eq!(params[0].name, "Amount");
    assert_eq!(
        params[0].pard_default(),
        Some(typed::ParamValue::Number(25.0))
    );
    assert_eq!(params[0].value(), Some(typed::ParamValue::Number(40.0)));
    assert_eq!(params[1].value(), Some(typed::ParamValue::Bool(true)));
    assert_eq!(fx.arbitrary_data("ADBE Test-0003"), Some(&[7u8; 180][..]));
    assert_eq!(view.effect_definitions().len(), 1);

    let shape = layers
        .iter()
        .find(|layer| layer.name().as_deref() == Some("box"))
        .unwrap();
    let shape_header = shape.header().unwrap();
    assert_eq!(shape_header.parent_id, Some(30));
    assert!(shape_header.collapses_transformations());
    let matte = shape.track_matte().unwrap();
    assert_eq!(matte.mode, typed::MatteMode::Alpha);
    assert_eq!(matte.layer, Some(30));
    let groups = shape.shape_groups();
    assert_eq!(groups.len(), 1);
    let group = &groups[0];
    assert_eq!(group.name.as_deref(), Some("Group 1"));
    assert!(matches!(&group.items[0], typed::ShapeItem::Rect { .. }));
    assert!(matches!(&group.items[1], typed::ShapeItem::Fill { .. }));
    assert!(matches!(
        &group.items[2],
        typed::ShapeItem::TrimPaths { .. }
    ));
    assert!(matches!(&group.items[3], typed::ShapeItem::Repeater { .. }));

    let text = layers
        .iter()
        .find(|layer| layer.name().as_deref() == Some("Title"))
        .unwrap();
    assert!(text.text_document().is_some());
    let text_doc = text.text_document().unwrap();
    assert_eq!(text_doc.text, "Hello");
    assert_eq!(text_doc.font.as_deref(), Some("MyriadPro-Regular"));
    assert_eq!(text_doc.font_size, 72.0);
    assert_eq!(text_doc.fill_argb, [1.0, 0.5, 0.25, 0.75]);
    assert_eq!(text_doc.style_runs[0].length, 6);
    assert_eq!(
        text_doc.paragraphs[0].justification,
        typed::Justification::Center
    );
    assert_eq!(text_doc.text_box.unwrap().width, 10.0);
    assert_eq!(text_doc.kerning[0].amount, Some(50.0));
    assert!(text_doc.style_runs[0].faux_bold && text_doc.style_runs[0].faux_italic);

    let camera = layers
        .iter()
        .find(|layer| layer.name().as_deref() == Some("Camera 1"))
        .unwrap();
    assert_eq!(
        camera.header().unwrap().layer_type,
        typed::LayerType::Camera
    );
    let camera_position = camera.camera_position().unwrap();
    assert_eq!(camera_position.stored, [0.0, 0.0, -1000.0]);
    let camera_root = camera.properties().unwrap();
    let camera_transform = match camera_root.get("ADBE Transform Group").unwrap() {
        PropNode::Group(group) => group,
        _ => panic!("camera transform"),
    };
    assert_eq!(
        property_number(&camera_transform, "ADBE Envir Appear in Reflect"),
        Some(1.0)
    );
    let camera_options = match camera_root.get("ADBE Camera Options Group").unwrap() {
        PropNode::Group(group) => group,
        _ => panic!("camera options"),
    };
    assert_eq!(
        property_number(&camera_options, "ADBE Camera Zoom"),
        Some(1000.0)
    );
    assert_eq!(
        property_number(&camera_options, "ADBE Camera Focus Distance"),
        Some(1000.0)
    );
    assert_eq!(
        property_number(&camera_options, "ADBE Camera Aperture"),
        Some(5.0)
    );
    assert_eq!(
        property_number(&camera_options, "ADBE Camera Blur Level"),
        Some(50.0)
    );
    assert_eq!(
        property_number(&camera_options, "ADBE Camera Depth of Field"),
        Some(1.0)
    );
    let light = layers
        .iter()
        .find(|layer| layer.name().as_deref() == Some("Light 1"))
        .unwrap();
    let light_header = light.header().unwrap();
    assert_eq!(light_header.light_type(), Some(typed::LightType::Spot));

    // Raw tree still exposes the builder's effect definitions and layer styles.
    let fold = parsed
        .file()
        .chunks
        .iter()
        .find(|c| c.list_type() == Some(*b"Fold"))
        .unwrap();
    assert!(parsed
        .file()
        .chunks
        .iter()
        .any(|c| c.list_type() == Some(*b"EfdG")));
    assert!(fold.children().iter().any(|item| item
        .children()
        .iter()
        .any(|child| child.list_type() == Some(*b"Layr"))));
    assert!(document.write_aepx_with_report().unwrap().1.is_lossless());
    let xml = parsed.write_aepx(true).unwrap();
    let reparsed_xml = AeDocument::parse_aepx(&xml).unwrap();
    assert_eq!(reparsed_xml.file(), parsed.file());
    document.file_mut().chunks.clear();
}

#[test]
fn builder_produces_the_repaired_ae_skeleton_and_view_layers() {
    let builder = sample_builder();
    let document = builder.build().unwrap();
    let chunks = document.chunks();
    let label = |chunk: &Chunk| -> String {
        if chunk.id == *b"LIST" {
            String::from_utf8_lossy(&chunk.list_type().unwrap_or(*b"LIST")).into_owned()
        } else {
            String::from_utf8_lossy(&chunk.id).into_owned()
        }
    };
    let labels: Vec<String> = chunks.iter().map(label).collect();
    for required in [
        "svap", "head", "nhed", "nnhd", "adfr", "qtlg", "mrid", "acer", "cpid", "dwga", "pcms",
        "PwCs", "pdvc", "ExEn", "wsns", "wsnm", "fcid", "oacc", "LSIf", "LRdr",
    ] {
        assert!(
            labels.iter().any(|id| id == required),
            "missing {required}: {labels:?}"
        );
    }
    assert_eq!(labels.first().map(String::as_str), Some("svap"));
    let fold = labels.iter().position(|id| id == "Fold").unwrap();
    let exen = labels.iter().position(|id| id == "ExEn").unwrap();
    let wsns = labels.iter().position(|id| id == "wsns").unwrap();
    assert!(exen < fold && fold < wsns);

    let text = |id: &[u8; 4]| -> String {
        let chunk = chunks
            .iter()
            .find(|chunk| &chunk.id == id)
            .unwrap_or_else(|| panic!("missing {}", String::from_utf8_lossy(id)));
        String::from_utf8_lossy(chunk.bytes().unwrap_or_default()).into_owned()
    };
    let _ = text;
    let chunk = |name: &[u8; 4]| {
        chunks
            .iter()
            .find(|chunk| &chunk.id == name)
            .unwrap_or_else(|| panic!("missing {}", String::from_utf8_lossy(name)))
    };
    let head = chunk(b"head").bytes().unwrap();
    assert_eq!(head.len(), 20);
    assert_ne!(head[1], 0);
    assert_eq!(head[8], 0x80);
    assert!(u32::from_be_bytes(head[12..16].try_into().unwrap()) >= 0x1c);
    assert_eq!(&head[16..20], &1u32.to_be_bytes());
    assert_eq!(&chunk(b"svap").bytes().unwrap()[..3], &[0x0f, 0x10, 0x06]);
    assert_eq!(chunk(b"nhed").bytes().unwrap().len(), 32);
    assert_eq!(chunk(b"nnhd").bytes().unwrap().len(), 40);
    assert_eq!(chunk(b"adfr").bytes().unwrap().len(), 8);

    let fold_chunk = chunks
        .iter()
        .find(|chunk| chunk.list_type() == Some(*b"Fold"))
        .unwrap();
    assert_eq!(fold_chunk.children()[0].id, *b"fdta");
    assert_eq!(fold_chunk.children()[0].bytes().unwrap().len(), 14);

    let comp = document
        .file()
        .chunks
        .iter()
        .filter(|chunk| chunk.id == *b"LIST")
        .flat_map(|chunk| chunk.children())
        .find(|item| {
            item.list_type() == Some(*b"Item")
                && item.children().iter().any(|child| {
                    child.id == *b"idta"
                        && child.bytes().is_some_and(|bytes| {
                            bytes.len() >= 2 && u16::from_be_bytes([bytes[0], bytes[1]]) == 4
                        })
                })
        })
        .expect("composition item");
    let comp_children: Vec<String> = comp.children().iter().map(label).collect();
    assert_eq!(
        &comp_children[..8],
        ["iide", "idpc", "idta", "Utf8", "dats", "cdta", "cdrp", "comr"]
    );
    let comp_lists: Vec<String> = comp
        .children()
        .iter()
        .filter_map(|child| child.list_type())
        .map(|kind| String::from_utf8_lossy(&kind).into_owned())
        .collect();
    assert!(comp_lists.iter().any(|kind| kind == "PRin"));
    for view in ["DLay", "SLay", "CLay", "SecL", "Gide"] {
        assert!(comp_lists.iter().any(|kind| kind == view), "missing {view}");
    }
    let view_count = comp
        .children()
        .iter()
        .filter(|child| {
            matches!(
                child.list_type(),
                Some(kind) if matches!(&kind, b"DLay" | b"SLay" | b"CLay" | b"SecL")
            )
        })
        .count();
    assert_eq!(view_count, 11);
    let ewst_count = comp
        .children()
        .iter()
        .filter(|child| child.list_type() == Some(*b"Ewst"))
        .count();
    assert!(ewst_count >= 11, "expected Ewst per layer and viewer layer");
}

#[test]
fn builds_animated_multiaxis_transform_keyframes() {
    let timebase = Timebase::from_frame_rate(30.0).unwrap();
    let mut layer = LayerSpec::new(10, "animated");
    layer.transform.position_keys = vec![
        KeyframeSpec::linear(0.0, [10.0, 20.0, 0.0]),
        KeyframeSpec::bezier(
            1000.0,
            [110.0, 70.0, 0.0],
            vec![0.5],
            vec![33.0],
            vec![0.7],
            vec![66.0],
        )
        .with_spatial_continuous(true),
    ];
    layer.transform.anchor_keys = vec![
        KeyframeSpec::linear(0.0, [0.5, 0.5, 0.0]),
        KeyframeSpec::linear(500.0, [0.25, 0.75, 0.0]),
    ];
    layer.transform.scale_keys = vec![
        KeyframeSpec::linear(0.0, [100.0, 100.0, 100.0]),
        KeyframeSpec::bezier(
            1000.0,
            [200.0, 50.0, 100.0],
            vec![0.1, 0.2, 0.0],
            vec![10.0, 20.0, 10.0],
            vec![0.3, 0.4, 0.0],
            vec![30.0, 40.0, 30.0],
        ),
    ];
    layer.transform.rotation_keys = vec![
        KeyframeSpec::linear(0.0, [0.0]),
        KeyframeSpec::linear(500.0, [45.0]),
        KeyframeSpec::hold(1000.0, [90.0]),
    ];
    layer.transform.opacity_keys = vec![
        KeyframeSpec::linear(0.0, [100.0]),
        KeyframeSpec::linear(1000.0, [25.0]),
    ];
    let composition = CompositionSpec {
        width: 320,
        height: 180,
        timebase,
        duration_ms: 2000.0,
        layers: vec![layer],
        ..CompositionSpec::default()
    };
    let mut builder = DocumentBuilder::new();
    builder.add_composition(20, "Animated", composition);
    let document = builder.build().unwrap();
    let bytes = document.write_aep().unwrap();
    let parsed = AeDocument::parse_aep(&bytes).unwrap();
    let view = parsed.view().unwrap();
    let comp_item = view.item_by_id(20).unwrap();
    let comp = comp_item.comp().unwrap();
    let layer = comp.layers().next().unwrap();
    let group = match layer
        .properties()
        .unwrap()
        .get("ADBE Transform Group")
        .unwrap()
    {
        typed::PropNode::Group(group) => group,
        _ => panic!("transform group"),
    };
    let property = |name: &str| match group.get(name).unwrap() {
        typed::PropNode::Property(property) => property,
        _ => panic!("property {name}"),
    };

    let position = property("ADBE Position");
    assert!(position.is_animated());
    assert_eq!(position.dims(), Some(3));
    assert!(position.expression().is_none());
    let keys = position.keys().unwrap();
    let position_keys: Vec<_> = keys.keyframes().collect();
    assert_eq!(position_keys.len(), 2);
    assert_eq!(position_keys[0].value().unwrap(), vec![10.0, 20.0, 0.0]);
    assert_eq!(position_keys[1].value().unwrap(), vec![110.0, 70.0, 0.0]);
    assert!(position_keys[0].spatial().is_some());
    assert!(position_keys[0].spatial().unwrap().segment_length > 100.0);
    let position_second = position_keys[1].spatial().unwrap();
    assert!(position_second.auto_bezier_flag & 1 != 0);
    assert!((position_second.ease[0] - 0.5).abs() < 1e-9);
    assert!((position_second.ease[1] - 33.0).abs() < 1e-9);
    assert!((position_second.ease[2] - 0.7).abs() < 1e-9);
    assert!((position_second.ease[3] - 66.0).abs() < 1e-9);
    assert_eq!(position_second.segment_length, 0.0);
    assert_eq!(position_second.value, vec![110.0, 70.0, 0.0]);

    let scale = property("ADBE Scale");
    assert!(scale.is_animated());
    assert_eq!(scale.dims(), Some(3));
    let scale_keys: Vec<_> = scale.keys().unwrap().keyframes().collect();
    assert_eq!(scale_keys.len(), 2);
    assert_eq!(scale_keys[0].value().unwrap(), vec![1.0, 1.0, 1.0]);
    assert_eq!(scale_keys[1].value().unwrap(), vec![2.0, 0.5, 1.0]);
    let scale_ease = scale_keys[1].ease_component(1).unwrap();
    assert!((scale_ease.in_speed - 0.002).abs() < 1e-9);
    assert!((scale_ease.in_influence - 20.0).abs() < 1e-9);
    assert!((scale_ease.out_speed - 0.004).abs() < 1e-9);
    assert!((scale_ease.out_influence - 40.0).abs() < 1e-9);

    let anchor = property("ADBE Anchor Point");
    assert_eq!(anchor.keys().unwrap().keyframes().count(), 2);
    let rotation = property("ADBE Rotate Z");
    let rotation_keys: Vec<_> = rotation.keys().unwrap().keyframes().collect();
    assert_eq!(rotation_keys.len(), 3);
    assert_eq!(
        rotation_keys[2].interpolation_out(),
        Some(typed::Interpolation::Hold)
    );
    assert_eq!(rotation_keys[2].value().unwrap(), vec![90.0]);
    let opacity = property("ADBE Opacity");
    let opacity_keys: Vec<_> = opacity.keys().unwrap().keyframes().collect();
    assert_eq!(opacity_keys[1].value().unwrap(), vec![0.25]);
    let transform = layer.transform(320, 180).unwrap();
    assert_eq!(transform.position.value, [10.0, 20.0, 0.0]);
    assert_eq!(transform.scale_percent.value, [100.0, 100.0, 100.0]);
    assert_eq!(transform.rotation_degrees.value, 0.0);
    assert_eq!(transform.opacity_percent.value, 100.0);
    assert!(document.write_aepx_with_report().unwrap().1.is_lossless());
}

#[test]
fn builder_validation_and_defaults() {
    let mut builder = DocumentBuilder::new();
    let document = builder.build().unwrap();
    let bytes = document.write_aep().unwrap();
    let parsed = AeDocument::parse_aep(&bytes).unwrap();
    assert_eq!(
        parsed.settings().working_space,
        Some(typed::WorkingSpace::Profile("Rec.709 Gamma 2.4".into()))
    );
    assert_eq!(parsed.settings().scene_compensation, Some(true));
    assert!(parsed.settings().linearize);
    builder.config = ProjectConfig {
        bit_depth: 12,
        ..ProjectConfig::default()
    };
    assert!(builder.build().is_err());
    assert!(EffectInstance::new("a", "b").enabled);
    assert_eq!(TextDocumentSpec::default().text, "Text");
    assert_eq!(default_layer_styles().len(), 9);
}

/// Every `mrst` in `chunks` (recursively) with the chunk ids around it.
fn marker_streams(chunks: &[crate::tree::Chunk], found: &mut Vec<(Vec<[u8; 4]>, usize)>) {
    for (index, chunk) in chunks.iter().enumerate() {
        if chunk.list_type() == Some(*b"mrst") {
            found.push((chunks.iter().map(|c| c.id).collect(), index));
        }
        if let crate::tree::Body::List { children, .. } = &chunk.body {
            marker_streams(children, found);
        }
    }
}

#[test]
fn markers_are_the_first_property_announced_by_adbe_marker() {
    // After Effects drops markers written anywhere else (found by importing
    // a built project and saving it): layer and composition markers must be
    // the property group's first entry, right after `tdsb`/`tdsn`.
    let builder = sample_builder();
    let document = builder.build().unwrap();
    let bytes = document.write_aep().unwrap();
    let parsed = AeDocument::parse_aep(&bytes).unwrap();
    let mut found = Vec::new();
    marker_streams(&parsed.file().chunks, &mut found);
    assert!(!found.is_empty(), "no marker streams written");
    for (ids, index) in &found {
        assert_eq!(
            *index,
            3,
            "{:?}",
            ids.iter()
                .map(|id| String::from_utf8_lossy(id).into_owned())
                .collect::<Vec<_>>()
        );
        assert_eq!(&ids[..3], &[*b"tdsb", *b"tdsn", *b"tdmn"]);
    }
}
