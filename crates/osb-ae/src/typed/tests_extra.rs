use super::tests::{
    comp_cdta, data, file_with_layers, idta, layer_ldta, list, nested, property, tdgp, tdmn, tdsn,
    text_chunk,
};
use super::*;
use crate::tree::Chunk;

fn utf16_string(text: &str) -> Vec<u8> {
    let mut out = b"(\xfe\xff".to_vec();
    for unit in text.encode_utf16() {
        out.extend_from_slice(&unit.to_be_bytes());
    }
    out.push(b')');
    out
}

fn text_dict_doc() -> Vec<u8> {
    let mut doc = Vec::new();
    doc.extend_from_slice(
        b" \
/0 << /1 << /0 [ << /0 << /0 << /0 ",
    );
    doc.extend_from_slice(&utf16_string("MyriadPro-Regular"));
    doc.extend_from_slice(b" >> >> >> ] >> /8 << /0 [ << /0 << /2 << /0 1 /1 2 >> /1 << /0 [0 0 10 0 10 5 0 5] >> >> >> ] >> >> \
/1 << /1 [ << /0 << /0 ");
    doc.extend_from_slice(&utf16_string("Hello\r"));
    doc.extend_from_slice(b" /5 << /0 [ << /1 6 /0 << /0 << /5 << /0 2 >> >> >> >> ] >> /6 << /0 [ << /1 6 /0 << /0 << /0 << /6 << /0 0 /1 72 /53 << /0 << /1 [1 0.5 0.25 0.75] >> >> /8 100 /2 true /3 true /4 false /5 98 /6 0.9 /7 1.5 /9 41 /11 1 /12 2 /13 1 /18 true /35 2 /36 0.5 /52 true /56 true /57 true /58 false /62 1 /63 5 /70 1 >> >> >> >> >> ] >> /8 << /0 [ << /1 2 /0 << /0 50 >> >> ] >> >> >> ] >>");
    doc
}

#[test]
fn text_dictionary_and_document_are_read() {
    let dict = parse_text_dict(b"/a 1 /b << /c ");
    assert!(matches!(dict, TextValue::Dict(_)));
    let dict = parse_text_dict(b"/a 1 /b << /c 2 >> /d [true false 3.5]");
    assert_eq!(dict.get("a").and_then(TextValue::as_i64), Some(1));
    assert_eq!(
        dict.get("b")
            .and_then(|v| v.get("c"))
            .and_then(TextValue::as_i64),
        Some(2)
    );
    assert_eq!(dict.get("d").and_then(|v| v.at(3)), None);

    let doc = TextDocument::parse(&text_dict_doc()).expect("text document");
    assert_eq!(doc.text, "Hello");
    assert_eq!(doc.raw_text, "Hello\r");
    assert_eq!(doc.font_size, 72.0);
    assert_eq!(doc.fill_argb, [1.0, 0.5, 0.25, 0.75]);
    assert_eq!(doc.fill_rgb(), [0.5, 0.25, 0.75]);
    assert_eq!(doc.font_index, 0);
    assert_eq!(doc.font.as_deref(), Some("MyriadPro-Regular"));
    assert_eq!(doc.paragraphs.len(), 1);
    assert_eq!(doc.paragraphs[0].length, 6);
    assert_eq!(doc.paragraphs[0].justification, Justification::Center);
    assert_eq!(doc.style_runs.len(), 1);
    let run = &doc.style_runs[0];
    assert_eq!(run.font_size, 72.0);
    assert_eq!(run.tracking, 100.0);
    assert!(run.faux_bold && run.faux_italic);
    assert_eq!(run.caps, Caps::All);
    assert_eq!(run.baseline, FontBaseline::Superscript);
    assert_eq!(run.baseline_shift, 41.0);
    assert_eq!(run.horizontal_scale, 0.9);
    assert_eq!(run.vertical_scale, 1.5);
    assert_eq!(run.auto_kern, AutoKern::Metrics);
    assert_eq!(run.stroke_width, 5.0);
    assert_eq!(run.digit_set, 1);
    assert_eq!(
        doc.font_of(run).map(str::to_string).as_deref(),
        Some("MyriadPro-Regular")
    );
    let box_ = doc.text_box.unwrap();
    assert_eq!(
        (box_.x, box_.y, box_.width, box_.height),
        (0.0, 0.0, 10.0, 5.0)
    );
    assert_eq!(doc.line_orientation, Some(2));
    assert_eq!(
        doc.kerning,
        vec![KernRun {
            length: 2,
            amount: Some(50.0)
        }]
    );
    assert_eq!(doc.paragraph_texts(), vec!["Hello"]);
}

fn shape_layer() -> Chunk {
    let rect = tdgp(
        vec![
            (
                "ADBE Vector Rect Size",
                property(&[100.0, 50.0], false, false, 30, None),
            ),
            (
                "ADBE Vector Rect Position",
                property(&[5.0, 6.0], false, false, 30, None),
            ),
            (
                "ADBE Vector Rect Roundness",
                property(&[4.0], false, false, 30, None),
            ),
        ],
        vec![tdsn("Rect 1")],
    );
    let fill = tdgp(
        vec![
            (
                "ADBE Vector Fill Color",
                property(&[255.0, 128.0, 0.0, 255.0], false, false, 30, None),
            ),
            (
                "ADBE Vector Fill Opacity",
                property(&[0.5], false, false, 30, None),
            ),
        ],
        vec![tdsn("Fill 1")],
    );
    let star = tdgp(
        vec![
            (
                "ADBE Vector Star Type",
                property(&[2.0], false, false, 30, None),
            ),
            (
                "ADBE Vector Star Points",
                property(&[6.0], false, false, 30, None),
            ),
            (
                "ADBE Vector Star Outer Radius",
                property(&[80.0], false, false, 30, None),
            ),
        ],
        vec![],
    );
    let contents = tdgp(
        vec![
            ("ADBE Vector Shape - Rect", rect),
            ("ADBE Vector Graphic - Fill", fill),
            ("ADBE Vector Shape - Star", star),
        ],
        vec![],
    );
    let transform = tdgp(
        vec![
            (
                "ADBE Vector Position",
                property(&[10.0, 20.0], false, false, 30, None),
            ),
            (
                "ADBE Vector Anchor",
                property(&[1.0, 2.0], false, false, 30, None),
            ),
            (
                "ADBE Vector Scale",
                property(&[200.0, 300.0], false, false, 30, None),
            ),
            (
                "ADBE Vector Rotation",
                property(&[45.0], false, false, 30, None),
            ),
            (
                "ADBE Vector Group Opacity",
                property(&[50.0], false, false, 30, None),
            ),
        ],
        vec![],
    );
    let group = tdgp(
        vec![
            ("ADBE Vectors Group", contents),
            ("ADBE Vector Transform Group", transform),
        ],
        vec![tdsn("Group 1")],
    );
    let vectors = tdgp(vec![("ADBE Vector Group", group)], vec![]);
    let root = tdgp(vec![("ADBE Root Vectors Group", vectors)], vec![]);
    list(
        b"Layr",
        vec![
            text_chunk(b"Utf8", "Shape"),
            data(b"ldta", layer_ldta()),
            root,
        ],
    )
}

#[test]
fn shape_groups_geometry_fill_and_transform_are_typed() {
    let file = file_with_layers(vec![shape_layer()]);
    let project = Project::new(&file).unwrap();
    let layer = project
        .items()
        .next()
        .unwrap()
        .comp()
        .unwrap()
        .layers()
        .next()
        .unwrap();
    let groups = layer.shape_groups();
    assert_eq!(groups.len(), 1);
    let group = &groups[0];
    assert_eq!(group.name.as_deref(), Some("Group 1"));
    assert_eq!(group.position.value, [10.0, 20.0]);
    assert_eq!(group.anchor.value, [1.0, 2.0]);
    assert_eq!(group.scale.value, [200.0, 300.0]);
    assert_eq!(group.rotation.value, 45.0);
    assert_eq!(group.opacity.value, 50.0);
    assert_eq!(group.items.len(), 3);
    match &group.items[0] {
        ShapeItem::Rect {
            name,
            size,
            position,
            roundness,
        } => {
            assert_eq!(name.as_deref(), Some("Rect 1"));
            assert_eq!(size.unwrap().value, [100.0, 50.0]);
            assert_eq!(position.value, [5.0, 6.0]);
            assert_eq!(roundness.unwrap().value, 4.0);
        }
        other => panic!("unexpected item {other:?}"),
    }
    match &group.items[1] {
        ShapeItem::Fill {
            name,
            color,
            opacity,
            ..
        } => {
            assert_eq!(name.as_deref(), Some("Fill 1"));
            let color = color.unwrap().value;
            assert_eq!(color[0], 1.0);
            assert!((color[1] - 128.0 / 255.0).abs() < 1e-9);
            assert_eq!(color[2], 0.0);
            assert_eq!(opacity.unwrap().value, 0.5);
        }
        other => panic!("unexpected item {other:?}"),
    }
    match &group.items[2] {
        ShapeItem::Polystar {
            star_type,
            points,
            outer_radius,
            inner_radius,
            rotation,
            ..
        } => {
            assert_eq!(star_type.value, PolystarType::Polygon);
            assert_eq!(points.value, 6.0);
            assert_eq!(outer_radius.value, 80.0);
            assert_eq!(inner_radius.value, 50.0);
            assert_eq!(rotation.value, 0.0);
        }
        other => panic!("unexpected item {other:?}"),
    }
}

fn pard_float(name: &str, default: f64, min: f32, max: f32) -> Vec<u8> {
    let mut pard = vec![0u8; 148];
    pard[12..16].copy_from_slice(&10u32.to_be_bytes());
    pard[16..16 + name.len()].copy_from_slice(name.as_bytes());
    pard[56..64].copy_from_slice(&default.to_be_bytes());
    pard[104..108].copy_from_slice(&min.to_be_bytes());
    pard[108..112].copy_from_slice(&max.to_be_bytes());
    pard[112..116].copy_from_slice(&0.0f32.to_be_bytes());
    pard[116..120].copy_from_slice(&100.0f32.to_be_bytes());
    pard
}

fn pard_checkbox(name: &str, default: bool) -> Vec<u8> {
    let mut pard = vec![0u8; 148];
    pard[12..16].copy_from_slice(&4u32.to_be_bytes());
    pard[16..16 + name.len()].copy_from_slice(name.as_bytes());
    pard[56..60].copy_from_slice(&u32::from(default).to_be_bytes());
    pard
}

fn effect_layer() -> Chunk {
    let mut hue_sat = vec![0u8; 180];
    hue_sat[0..4].copy_from_slice(&90i32.to_be_bytes());
    hue_sat[4..8].copy_from_slice(&50i32.to_be_bytes());
    hue_sat[8..12].copy_from_slice(&(-30i32).to_be_bytes());
    for (range, points) in HueSaturationData::DEFAULT_RANGES.iter().enumerate() {
        let base = 12 + range * 28;
        for (slot, point) in points.iter().enumerate() {
            hue_sat[base + slot * 4..base + slot * 4 + 4].copy_from_slice(&point.to_be_bytes());
        }
    }
    let tdgp_values = list(
        b"tdgp",
        vec![
            data(b"tdsb", 1u32.to_be_bytes().to_vec()),
            tdmn("ADBE Gaussian Blur 2-0001"),
            property(&[40.0], false, false, 30, None),
            tdmn("ADBE Gaussian Blur 2-0002"),
            property(&[1.0], false, false, 30, None),
            tdmn("ADBE HUE SATURATION-0003"),
            property(&[0.0], false, false, 30, None),
            list(b"aRbs", vec![data(b"aRbp", hue_sat)]),
        ],
    );
    let par_t = list(
        b"parT",
        vec![
            data(b"parn", 3u32.to_be_bytes().to_vec()),
            tdmn("ADBE Gaussian Blur 2-0001"),
            data(b"pard", pard_float("Blurriness", 25.0, 0.1, 30_000.0)),
            tdmn("ADBE Gaussian Blur 2-0002"),
            data(b"pard", pard_checkbox("Repeat Edge Pixels", true)),
            tdmn("ADBE Effect Built In Params"),
            data(b"pard", {
                let mut pard = vec![0u8; 148];
                pard[12..16].copy_from_slice(&9u32.to_be_bytes());
                pard
            }),
        ],
    );
    let sspc = list(
        b"sspc",
        vec![
            nested(b"fnam", vec![text_chunk(b"Utf8", "Gaussian Blur")]),
            par_t,
            tdgp_values,
        ],
    );
    let root = tdgp(
        vec![(
            "ADBE Effect Parade",
            tdgp(vec![("ADBE Gaussian Blur 2", sspc)], vec![]),
        )],
        vec![],
    );
    list(
        b"Layr",
        vec![text_chunk(b"Utf8", "FX"), data(b"ldta", layer_ldta()), root],
    )
}

#[test]
fn effects_parameters_and_arbitrary_data_are_typed() {
    let file = file_with_layers(vec![effect_layer()]);
    let project = Project::new(&file).unwrap();
    let layer = project
        .items()
        .next()
        .unwrap()
        .comp()
        .unwrap()
        .layers()
        .next()
        .unwrap();
    let effects = layer.effects();
    assert_eq!(effects.len(), 1);
    let fx = &effects[0];
    assert_eq!(fx.match_name(), "ADBE Gaussian Blur 2");
    assert_eq!(fx.name().as_deref(), Some("Gaussian Blur"));
    assert_eq!(fx.display_name().as_deref(), Some("Gaussian Blur"));
    assert_eq!(fx.enabled(), Some(true));
    assert_eq!(fx.declared_param_count(), Some(3));
    assert!(fx.has_own_definitions());
    assert_eq!(
        fx.value_record_names(),
        vec![
            "ADBE Gaussian Blur 2-0001".to_string(),
            "ADBE Gaussian Blur 2-0002".to_string(),
            "ADBE HUE SATURATION-0003".to_string()
        ]
    );
    let params = fx.params();
    assert_eq!(params.len(), 3);
    let first = &params[0];
    assert_eq!(first.kind, ParamKind::FloatSlider);
    assert_eq!(first.name, "Blurriness");
    assert_eq!(first.pard_default(), Some(ParamValue::Number(25.0)));
    assert_eq!(first.value(), Some(ParamValue::Number(40.0)));
    assert_eq!(first.valid_min(), Some(0.10000000149011612));
    assert_eq!(first.valid_max(), Some(30_000.0));
    assert_eq!(first.slider_range(), Some((0.0, 100.0)));
    assert_eq!(first.is_default(), Some(false));
    assert!(first.stored().is_some());
    let second = &params[1];
    assert_eq!(second.kind, ParamKind::Checkbox);
    assert_eq!(second.pard_default(), Some(ParamValue::Bool(true)));
    assert_eq!(second.value(), Some(ParamValue::Bool(true)));
    assert_eq!(second.is_default(), Some(true));
    let third = &params[2];
    assert_eq!(third.kind, ParamKind::NoData);

    let data = fx.arbitrary_data("ADBE HUE SATURATION-0003").unwrap();
    let hs = HueSaturationData::parse(data).unwrap();
    assert_eq!(hs.master, [90, 50, -30]);
    assert!(hs.ranges_are_default());

    let mut levels = vec![0u8; 108];
    levels[0..4].copy_from_slice(&0x000f_10a7u32.to_be_bytes());
    levels[4..8].copy_from_slice(&1u32.to_be_bytes());
    for channel in 0..5 {
        for (slot, value) in LevelsData::DEFAULT_CHANNEL.iter().enumerate() {
            let at = 8 + channel * 20 + slot * 4;
            levels[at..at + 4].copy_from_slice(&value.to_be_bytes());
        }
    }
    let parsed = LevelsData::parse(&levels).unwrap();
    assert_eq!(parsed.header, [0x000f_10a7, 1]);
    assert_eq!(parsed.channels[0], LevelsData::DEFAULT_CHANNEL);

    let mut curves = vec![0u8; 1644];
    for curve in 0..5 {
        let base = 1284 + curve * 72;
        curves[base..base + 4].copy_from_slice(&[0, 0, 0, 0]);
        curves[base + 4..base + 8].copy_from_slice(&[0, 255, 0, 255]);
        curves[base + 64..base + 68].copy_from_slice(&2u32.to_be_bytes());
    }
    let parsed = CurvesData::parse(&curves).unwrap();
    assert!(parsed.is_default());
    assert_eq!(curve_lut(&CURVE_IDENTITY).unwrap()[128], 128);

    let mut mesh = Vec::new();
    mesh.extend_from_slice(&2u32.to_be_bytes());
    mesh.extend_from_slice(&2u32.to_be_bytes());
    mesh.extend_from_slice(&[0u8; 12]);
    for _ in 0..4 {
        for slot in 0..5 {
            mesh.extend_from_slice(&(slot as f32).to_be_bytes());
            mesh.extend_from_slice(&0.0f32.to_be_bytes());
        }
    }
    let parsed = MeshData::parse(&mesh).unwrap();
    assert_eq!((parsed.columns, parsed.rows), (1, 1));
    assert_eq!(parsed.vertices.len(), 4);

    let mut crypto = b"cry1".to_vec();
    crypto.resize(32, 0);
    crypto.extend_from_slice(b"Layer_A");
    crypto.resize(96, 0);
    crypto.extend_from_slice(&1u32.to_le_bytes());
    crypto.extend_from_slice(&[0; 4]);
    let selection = b"<00000001>";
    crypto.extend_from_slice(&((selection.len() + 1) as u32).to_le_bytes());
    crypto.extend_from_slice(&[0; 4]);
    crypto.push(0);
    crypto.extend_from_slice(selection);
    crypto.push(0);
    let parsed = CryptomatteData::parse(&crypto).unwrap();
    assert_eq!(parsed.layer, "Layer_A");
    assert_eq!(parsed.selection, "<00000001>");
    assert_eq!(
        identifier_channel_type(
            &[0u8; 19]
                .into_iter()
                .chain(b"Z\0".iter().copied())
                .collect::<Vec<_>>()
        ),
        Some("Z")
    );
}

fn footage_item() -> Chunk {
    let mut sspc = vec![0u8; 220];
    sspc[22..26].copy_from_slice(b"png!");
    sspc[30..34].copy_from_slice(&1920u32.to_be_bytes());
    sspc[34..38].copy_from_slice(&1080u32.to_be_bytes());
    sspc[38..42].copy_from_slice(&3u32.to_be_bytes());
    sspc[42..46].copy_from_slice(&30u32.to_be_bytes());
    sspc[56..60].copy_from_slice(&30u32.to_be_bytes());
    sspc[60..64].copy_from_slice(&32u32.to_be_bytes());
    sspc[160..168].copy_from_slice(&48000.0f64.to_be_bytes());
    sspc[172..176].copy_from_slice(&101u32.to_be_bytes());
    sspc[176..180].copy_from_slice(&103u32.to_be_bytes());
    sspc[180..184].copy_from_slice(&3u32.to_be_bytes());
    sspc[208..212].copy_from_slice(&504u32.to_be_bytes());
    let mut opti = vec![0u8; 602];
    opti[58..58 + 8].copy_from_slice(b"shot.png");
    let alas = r#"{"ascendcount_base":1,"fullpath":"C:\\dir\\shot_","target_is_folder":true}"#;
    let pin = list(
        b"Pin ",
        vec![
            data(b"sspc", sspc),
            list(b"Als2", vec![data(b"alas", alas.as_bytes().to_vec())]),
            text_chunk(b"Utf8", "shot_"),
            text_chunk(b"Utf8", ".png"),
            data(b"opti", opti),
        ],
    );
    list(b"Item", vec![text_chunk(b"Utf8", ""), idta(7, 7), pin])
}

#[test]
fn footage_psd_aliases_and_sequences_are_typed() {
    let file = file_with_layers(vec![]);
    // Append a footage item to the root folder.
    let mut file = file;
    let fold_index = file
        .chunks
        .iter()
        .position(|chunk| chunk.list_type() == Some(*b"Fold"))
        .unwrap();
    if let crate::tree::Body::List { children, .. } = &mut file.chunks[fold_index].body {
        children.push(footage_item());
    }
    let project = Project::new(&file).unwrap();
    let item = project.items().nth(1).unwrap();
    assert_eq!(item.kind(), Some(ItemKind::Footage));
    let footage = item.footage().unwrap();
    assert_eq!(footage.file_type, "png!");
    assert_eq!((footage.width, footage.height), (1920, 1080));
    assert_eq!(footage.name.as_deref(), Some("shot.png"));
    assert_eq!(footage.path.as_deref(), Some(r"C:\dir\shot_"));
    assert!(footage.is_sequence);
    assert_eq!(footage.duration.unwrap().to_f64(), Some(0.1));
    assert_eq!(footage.native_frame_rate, 30);
    assert_eq!(footage.bits_per_pixel, 32);
    assert_eq!(footage.file_size, 504);
    assert_eq!(footage.audio_sample_rate, Some(48000.0));
    let sequence = item.sequence_info().unwrap();
    assert_eq!(sequence.prefix, "shot_");
    assert_eq!(sequence.suffix, ".png");
    assert_eq!(sequence.frame_count(), 3);
    assert_eq!(sequence.nth_file_name(1).as_deref(), Some("shot_102.png"));
    assert_eq!(item.display_name().as_deref(), Some("shot.png"));

    let mut psd_opti = vec![0u8; 602];
    psd_opti[..4].copy_from_slice(b"8BPS");
    psd_opti[14..18].copy_from_slice(&7i32.to_be_bytes());
    psd_opti[32..36].copy_from_slice(&800u32.to_le_bytes());
    psd_opti[36..40].copy_from_slice(&1000u32.to_le_bytes());
    for (index, value) in [749i32, 800, 764, 848].iter().enumerate() {
        psd_opti[78 + index * 4..82 + index * 4].copy_from_slice(&value.to_le_bytes());
    }
    psd_opti[344..349].copy_from_slice(b"layer");
    let layer = PsdLayer::read(&psd_opti).unwrap();
    assert_eq!(layer.index, 7);
    assert_eq!(layer.name, "layer");
    assert_eq!(layer.size(), Some((48, 15)));
    assert!(layer.document_is((1000, 800)));
}

fn remap_key(time: i32, value: f64) -> Vec<u8> {
    let mut record = vec![0u8; 48];
    record[0..4].copy_from_slice(&time.to_be_bytes());
    record[4] = 1;
    record[5] = 1;
    record[8..16].copy_from_slice(&value.to_be_bytes());
    record
}

#[test]
fn camera_position_time_remap_and_damaged_data() {
    let mut position_pard = vec![0u8; 124];
    position_pard[2..4].copy_from_slice(&3u16.to_be_bytes());
    position_pard[4..6].copy_from_slice(&1u16.to_be_bytes());
    position_pard[12..16].copy_from_slice(&30u32.to_be_bytes());
    position_pard[76] = 1;
    position_pard[77] = 1;
    let position = list(
        b"tdbs",
        vec![
            data(b"tdb4", position_pard),
            data(
                b"cdat",
                [0.0f64, 0.0, -2666.67]
                    .iter()
                    .flat_map(|value| value.to_be_bytes())
                    .collect::<Vec<_>>(),
            ),
            data(b"tdsb", 1u32.to_be_bytes().to_vec()),
        ],
    );
    let time_remap = property(
        &[0.0],
        true,
        false,
        30,
        Some((48, [remap_key(0, 0.0), remap_key(30, 5.0)].concat())),
    );
    let transform = tdgp(vec![("ADBE Position", position)], vec![]);
    let root = tdgp(
        vec![
            ("ADBE Transform Group", transform),
            ("ADBE Time Remapping", time_remap),
        ],
        vec![],
    );
    let layer = list(
        b"Layr",
        vec![
            text_chunk(b"Utf8", "Camera"),
            data(b"ldta", layer_ldta()),
            root,
        ],
    );
    let file = file_with_layers(vec![layer]);
    let project = Project::new(&file).unwrap();
    let layer = project
        .items()
        .next()
        .unwrap()
        .comp()
        .unwrap()
        .layers()
        .next()
        .unwrap();
    let camera = layer.camera_position().unwrap();
    assert_eq!(camera.stored, [0.0, 0.0, -2666.67]);
    assert!(camera.auto_state);
    let remap = layer.time_remap().unwrap();
    assert!(remap.enabled);
    assert_eq!(remap.keys.len(), 2);
    assert_eq!(remap.keys[0].time_seconds, Some(0.0));
    assert_eq!(remap.keys[1].time_seconds, Some(1.0));
    assert_eq!(remap.keys[1].value_seconds, 5.0);
    let _ = DEFAULT_CAMERA_ZOOM;

    // Damage never panics: wrong list types, empty bodies and truncation.
    let broken = crate::tree::AepFile {
        chunks: vec![
            Chunk::list(
                *b"Fold",
                vec![Chunk::list(*b"Item", vec![data(b"idta", vec![0u8; 2])])],
            ),
            Chunk::list(*b"ExEn", vec![]),
        ],
        trailer: Vec::new(),
    };
    let project = Project::new(&broken).unwrap();
    assert!(project.items().next().unwrap().comp().is_none());
    assert_eq!(project.settings().bits_per_channel, None);
    assert!(project.raw().xmp().is_none());
    assert!(CompHeader::parse(&[]).is_none());
    assert!(LayerHeader::parse(&[]).is_none());
    assert!(Rational::new(1, 0).is_none());
    // Suppress warnings for helpers kept for symmetry.
    let _ = comp_cdta();
}

#[test]
fn text_cos_template_roundtrips() {
    let raw = include_bytes!("../../assets/text_cos_template.cos");
    let value = parse_text_dict(raw);
    let out = crate::typed::serialize_text_dict(&value);
    assert_eq!(out.len(), raw.len());
    assert_eq!(out.as_slice(), raw.as_slice());
}
