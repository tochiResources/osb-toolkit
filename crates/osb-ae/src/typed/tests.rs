use super::*;
use crate::tree::{AepFile, Body, Chunk, TreeIndex};

pub(super) fn data(id: &[u8; 4], bytes: impl Into<Vec<u8>>) -> Chunk {
    Chunk::data(*id, bytes.into())
}

pub(super) fn list(list_type: &[u8; 4], children: Vec<Chunk>) -> Chunk {
    Chunk::list(*list_type, children)
}

pub(super) fn nested(id: &[u8; 4], children: Vec<Chunk>) -> Chunk {
    Chunk {
        id: *id,
        body: Body::Chunks(children),
        pad: None,
    }
}

pub(super) fn text_chunk(id: &[u8; 4], text: &str) -> Chunk {
    data(id, text.as_bytes().to_vec())
}

pub(super) fn tdmn(name: &str) -> Chunk {
    let mut bytes = name.as_bytes().to_vec();
    bytes.resize(40, 0);
    data(b"tdmn", bytes)
}

pub(super) fn tdsn(name: &str) -> Chunk {
    nested(b"tdsn", vec![text_chunk(b"Utf8", name)])
}

fn prop_header(dims: u16, animated: bool, spatial: bool, time_scale: u32) -> Vec<u8> {
    let mut bytes = vec![0u8; 124];
    bytes[2..4].copy_from_slice(&dims.to_be_bytes());
    let mut flags = 0u16;
    if !animated {
        flags |= 0x0001;
    }
    if spatial {
        flags |= 0x0008;
    }
    bytes[4..6].copy_from_slice(&flags.to_be_bytes());
    bytes[7] = u8::from(spatial);
    bytes[12..16].copy_from_slice(&time_scale.to_be_bytes());
    bytes
}

pub(super) fn property(
    values: &[f64],
    animated: bool,
    spatial: bool,
    time_scale: u32,
    records: Option<(u32, Vec<u8>)>,
) -> Chunk {
    let mut children = vec![data(
        b"tdb4",
        prop_header(values.len() as u16, animated, spatial, time_scale),
    )];
    if let Some((size, records)) = records {
        let mut lhd3 = vec![0u8; 52];
        lhd3[8..12].copy_from_slice(&(records.len() as u32 / size.max(1)).to_be_bytes());
        lhd3[16..20].copy_from_slice(&size.to_be_bytes());
        children.push(list(
            b"list",
            vec![data(b"lhd3", lhd3), data(b"ldat", records)],
        ));
    } else {
        let mut cdat = Vec::with_capacity(values.len() * 8);
        for value in values {
            cdat.extend_from_slice(&value.to_be_bytes());
        }
        children.push(data(b"cdat", cdat));
    }
    children.push(data(b"tdsb", 1u32.to_be_bytes().to_vec()));
    list(b"tdbs", children)
}

pub(super) fn tdgp(entries: Vec<(&str, Chunk)>, extra: Vec<Chunk>) -> Chunk {
    let mut children = Vec::new();
    for (name, node) in entries {
        children.push(tdmn(name));
        children.push(node);
    }
    children.extend(extra);
    list(b"tdgp", children)
}

fn process_key(time_units: i32, value: f64) -> Vec<u8> {
    let mut record = vec![0u8; 48];
    record[0..4].copy_from_slice(&time_units.to_be_bytes());
    record[4] = 1;
    record[5] = 2;
    record[6..8].copy_from_slice(&0x0040u16.to_be_bytes());
    record[8..16].copy_from_slice(&value.to_be_bytes());
    record[16..24].copy_from_slice(&0.0f64.to_be_bytes());
    record[24..32].copy_from_slice(&0.5f64.to_be_bytes());
    record[32..40].copy_from_slice(&2.0f64.to_be_bytes());
    record[40..48].copy_from_slice(&0.25f64.to_be_bytes());
    record
}

fn spatial_key(time_units: i32, value: [f64; 3]) -> Vec<u8> {
    let mut record = vec![0u8; 128];
    record[0..4].copy_from_slice(&time_units.to_be_bytes());
    record[4] = 1;
    record[5] = 2;
    record[6..8].copy_from_slice(&0x0060u16.to_be_bytes());
    record[8..12].copy_from_slice(&1u32.to_be_bytes());
    record[16..24].copy_from_slice(&12.5f64.to_be_bytes());
    record[24..32].copy_from_slice(&1.0f64.to_be_bytes());
    record[32..40].copy_from_slice(&0.33f64.to_be_bytes());
    record[40..48].copy_from_slice(&2.0f64.to_be_bytes());
    record[48..56].copy_from_slice(&0.66f64.to_be_bytes());
    for (index, component) in value.iter().enumerate() {
        record[56 + index * 8..64 + index * 8].copy_from_slice(&component.to_be_bytes());
        record[80 + index * 8..88 + index * 8].copy_from_slice(&(-3.0f64).to_be_bytes());
        record[104 + index * 8..112 + index * 8].copy_from_slice(&(4.0f64).to_be_bytes());
    }
    record
}

pub(super) fn layer_ldta() -> Vec<u8> {
    let mut ldta = vec![0u8; 164];
    ldta[0..4].copy_from_slice(&5u32.to_be_bytes());
    ldta[5] = 2; // best
    ldta[8..12].copy_from_slice(&(-1i32).to_be_bytes());
    ldta[12..16].copy_from_slice(&1i32.to_be_bytes());
    ldta[16..20].copy_from_slice(&30u32.to_be_bytes());
    ldta[20..24].copy_from_slice(&2i32.to_be_bytes());
    ldta[24..28].copy_from_slice(&30u32.to_be_bytes());
    ldta[28..32].copy_from_slice(&8i32.to_be_bytes());
    ldta[32..36].copy_from_slice(&30u32.to_be_bytes());
    ldta[37] = 0x02; // guide
    ldta[38] = 0x04 | 0x40; // 3d and auto-oriented
    ldta[39] = 0x01 | 0x02 | 0x08; // video, audio, motion blur
    ldta[40..44].copy_from_slice(&7u32.to_be_bytes());
    ldta[61] = 5;
    ldta[64..69].copy_from_slice(b"Layer");
    ldta[99] = 4; // Add
    ldta[107] = 1; // alpha matte
    ldta[108..112].copy_from_slice(&2u32.to_be_bytes());
    ldta[132..136].copy_from_slice(&0u32.to_be_bytes());
    ldta[136..140].copy_from_slice(&2u32.to_be_bytes());
    ldta[160..164].copy_from_slice(&99u32.to_be_bytes());
    ldta
}

pub(super) fn comp_cdta() -> Vec<u8> {
    let mut cdta = vec![0u8; 204];
    cdta[4..8].copy_from_slice(&1001u32.to_be_bytes());
    cdta[8..12].copy_from_slice(&30000u32.to_be_bytes());
    cdta[28..32].copy_from_slice(&10u32.to_be_bytes());
    cdta[36..40].copy_from_slice(&u32::MAX.to_be_bytes());
    cdta[44..48].copy_from_slice(&1500u32.to_be_bytes());
    cdta[48..52].copy_from_slice(&30000u32.to_be_bytes());
    cdta[52..55].copy_from_slice(&[10, 20, 30]);
    cdta[139] = 0x08;
    cdta[140..142].copy_from_slice(&640u16.to_be_bytes());
    cdta[142..144].copy_from_slice(&480u16.to_be_bytes());
    cdta[144..148].copy_from_slice(&1u32.to_be_bytes());
    cdta[148..152].copy_from_slice(&1u32.to_be_bytes());
    cdta[156..160].copy_from_slice(&(30000u32 << 16 | 1001).to_be_bytes());
    cdta[164..168].copy_from_slice(&0u32.to_be_bytes());
    cdta[168..172].copy_from_slice(&1u32.to_be_bytes());
    cdta[172..176].copy_from_slice(&180u32.to_be_bytes());
    cdta[180..184].copy_from_slice(&(-90i32).to_be_bytes());
    cdta
}

pub(super) fn idta(kind: u16, id: u32) -> Chunk {
    let mut bytes = vec![0u8; 64];
    bytes[0..2].copy_from_slice(&kind.to_be_bytes());
    bytes[16..20].copy_from_slice(&id.to_be_bytes());
    bytes[58] = 9;
    data(b"idta", bytes)
}

fn shap() -> Chunk {
    let mut shph = vec![0u8; 21];
    shph[3] = 0x01; // closed
    shph[4..8].copy_from_slice(&0.2f32.to_be_bytes());
    shph[8..12].copy_from_slice(&0.3f32.to_be_bytes());
    shph[12..16].copy_from_slice(&0.8f32.to_be_bytes());
    shph[16..20].copy_from_slice(&0.7f32.to_be_bytes());
    shph[20] = 1;
    let mut lhd3 = vec![0u8; 52];
    lhd3[8..12].copy_from_slice(&3u32.to_be_bytes());
    lhd3[16..20].copy_from_slice(&8u32.to_be_bytes());
    let mut ldat = Vec::new();
    for pair in [[0.5f32, 0.5], [0.5, 0.6], [0.4, 0.4]] {
        ldat.extend_from_slice(&pair[0].to_be_bytes());
        ldat.extend_from_slice(&pair[1].to_be_bytes());
    }
    list(
        b"shap",
        vec![
            data(b"shph", shph),
            list(b"list", vec![data(b"lhd3", lhd3), data(b"ldat", ldat)]),
        ],
    )
}

pub(super) fn mask_parade() -> Chunk {
    let mut mkif = vec![0u8; 16];
    mkif[0] = 1;
    mkif[4..8].copy_from_slice(&1u32.to_be_bytes());
    mkif[8..12].copy_from_slice(&1u32.to_be_bytes());
    let oms = list(
        b"om-s",
        vec![
            property(&[0.0], false, false, 30, None),
            list(b"omks", vec![shap()]),
        ],
    );
    let atom = tdgp(
        vec![
            (
                "ADBE Mask Feather",
                property(&[10.0, 20.0], false, false, 30, None),
            ),
            (
                "ADBE Mask Opacity",
                property(&[1.0], false, false, 30, None),
            ),
            ("ADBE Mask Shape", oms),
        ],
        vec![tdsn("Mask 1")],
    );
    list(
        b"tdgp",
        vec![tdmn("ADBE Mask Atom"), data(b"mkif", mkif), atom],
    )
}

pub(super) fn marker_list() -> Chunk {
    let mut record = vec![0u8; 16];
    record[0..4].copy_from_slice(&30i32.to_be_bytes());
    record[4] = 3;
    record[5] = 3;
    let key_list = property(&[0.0], true, false, 30, Some((16, record)));
    let mut header = vec![0u8; 20];
    header[0..4].copy_from_slice(&4u32.to_be_bytes());
    header[4..8].copy_from_slice(&2u32.to_be_bytes());
    header[8..12].copy_from_slice(&600u32.to_be_bytes());
    header[12..16].copy_from_slice(&600u32.to_be_bytes());
    header[16] = 3;
    let nmrd = list(
        b"Nmrd",
        vec![
            data(b"NmHd", header),
            text_chunk(b"Utf8", "hit"),
            text_chunk(b"Utf8", "chapter"),
            text_chunk(b"Utf8", "https://x"),
            text_chunk(b"Utf8", "frame"),
            text_chunk(b"Utf8", "cue"),
            text_chunk(b"Utf8", "k1"),
            text_chunk(b"Utf8", "v1"),
            text_chunk(b"Utf8", "k2"),
            text_chunk(b"Utf8", "v2"),
        ],
    );
    list(b"mrst", vec![key_list, list(b"mrky", vec![nmrd])])
}

pub(super) fn layer_chunk() -> Chunk {
    let transform = tdgp(
        vec![
            (
                "ADBE Position",
                property(
                    &[100.0, 200.0, 0.0],
                    true,
                    true,
                    30,
                    Some((
                        128,
                        [
                            spatial_key(0, [100.0, 200.0, 0.0]),
                            spatial_key(30, [300.0, 400.0, 0.0]),
                        ]
                        .concat(),
                    )),
                ),
            ),
            (
                "ADBE Scale",
                property(&[50.0, 75.0, 0.0], false, false, 30, None),
            ),
            (
                "ADBE Rotate Z",
                property(
                    &[0.0],
                    true,
                    false,
                    30,
                    Some((48, [process_key(0, 0.0), process_key(30, 90.0)].concat())),
                ),
            ),
            (
                "ADBE Orientation",
                list(
                    b"otst",
                    vec![
                        property(&[0.0], false, false, 30, None),
                        list(
                            b"otky",
                            vec![data(
                                b"otda",
                                [10.0f64, 20.0, 30.0]
                                    .iter()
                                    .flat_map(|v| v.to_be_bytes())
                                    .collect::<Vec<_>>(),
                            )],
                        ),
                    ],
                ),
            ),
        ],
        vec![],
    );
    tdgp(
        vec![
            ("ADBE Transform Group", transform),
            ("ADBE Mask Parade", mask_parade()),
        ],
        vec![marker_list()],
    )
}

pub(super) fn file_with_layers(layers: Vec<Chunk>) -> AepFile {
    let mut item_children = vec![
        text_chunk(b"Utf8", "Main"),
        idta(4, 1),
        data(b"cdta", comp_cdta()),
    ];
    item_children.extend(layers);
    let comp = list(b"Item", item_children);
    let mut head = vec![0u8; 8];
    head[4..8].copy_from_slice(&0x0f11_0e02u32.to_be_bytes());
    let svap = 0x0f11_0e02u32.to_be_bytes().to_vec();
    let mut nhed = vec![0u8; 16];
    nhed[14] = 2;
    AepFile {
        chunks: vec![
            data(b"head", head),
            data(b"svap", svap),
            data(b"nhed", nhed),
            data(b"dwga", 1u32.to_be_bytes().to_vec()),
            data(b"lnrp", vec![1]),
            list(b"ExEn", vec![text_chunk(b"Utf8", "javascript-1.0")]),
            data(b"PwCs", Vec::new()),
            text_chunk(b"Utf8", r#"{"colorProfileName":"sRGB IEC61966-2.1"}"#),
            list(b"Fold", vec![comp]),
        ],
        trailer: b"<?xpacket begin=''?><x:xmpmeta/><?xpacket end='w'?>".to_vec(),
    }
}

#[test]
fn settings_versions_and_raw_access_match_owned_and_index() {
    let file = project_file();
    let index = TreeIndex::from_file(&file).unwrap();
    let owned = Project::new(&file).unwrap();
    let indexed = Project::from_index(&index).unwrap();
    assert_eq!(owned.settings(), indexed.settings());
    let settings = owned.settings();
    assert_eq!(settings.bits_per_channel, Some(8));
    assert_eq!(
        settings.expression_engine.as_deref(),
        Some("javascript-1.0")
    );
    assert_eq!(
        settings.working_space,
        Some(WorkingSpace::Profile("sRGB IEC61966-2.1".into()))
    );
    assert_eq!(settings.working_gamma_24, Some(true));
    assert!(settings.linearize);
    assert_eq!(settings.frame_start, Some(0));
    assert_eq!(file.file_version().unwrap().text(), "26.2.1x2");
    assert_eq!(file.saved_by_version().unwrap().text(), "26.2.1x2");
    assert_eq!(index.file_version(), Some(file.file_version().unwrap()));
    assert!(owned.raw().xmp().is_some());
    assert_eq!(owned.all_items().len(), 1);
}

#[test]
fn items_layers_headers_transforms_and_keys() {
    let file = project_file();
    let index = TreeIndex::from_file(&file).unwrap();
    let project = Project::from_index(&index).unwrap();
    let item = project.items().next().unwrap();
    assert_eq!(item.kind(), Some(ItemKind::Composition));
    assert_eq!(item.name().as_deref(), Some("Main"));
    assert_eq!(item.id(), Some(1));
    let comp = item.comp().unwrap();
    let header = comp.header().unwrap();
    assert_eq!((header.width, header.height), (640, 480));
    assert_eq!(header.time_base.frame_rate().unwrap(), 30000.0 / 1001.0);
    assert_eq!(
        comp.duration_ratio().unwrap().reduced(),
        Rational::new(1500, 30000)
    );
    assert_eq!(header.background, [10, 20, 30]);
    assert!(header.motion_blur);
    assert_eq!(header.shutter_phase, Some(-90));
    let layer = comp.layers().next().unwrap();
    assert_eq!(layer.name().as_deref(), Some("Layer"));
    let layer_header = layer.header().unwrap();
    assert_eq!(layer_header.id, 5);
    assert_eq!(layer_header.blend_mode, BlendMode::Add);
    assert_eq!(layer_header.stretch, -1);
    assert_eq!(layer_header.stretch_ratio(), Rational::new(-1, 2));
    assert_eq!(layer_header.in_point(), Rational::new(0, 1));
    assert_eq!(layer_header.out_point(), Rational::new(-1, 10));
    assert!(layer_header.is_guide());
    assert!(layer_header.is_three_d());
    assert!(layer_header.is_auto_oriented());
    assert!(layer_header.is_video_enabled());
    assert!(layer_header.is_audio_enabled());
    assert!(layer_header.is_motion_blur());
    assert_eq!(layer_header.source_id, Some(7));
    let matte = layer.track_matte().unwrap();
    assert_eq!(matte.mode, MatteMode::Alpha);
    assert_eq!(matte.layer, Some(99));

    let transform = layer.transform(640, 480).unwrap();
    assert_eq!(transform.position.source, ValueSource::Keyframed);
    assert_eq!(transform.position.value, [100.0, 200.0, 0.0]);
    assert_eq!(transform.scale_percent.value, [50.0, 75.0, 0.0]);
    assert_eq!(transform.anchor_fraction.source, ValueSource::Default);
    assert_eq!(transform.anchor_fraction.value, [0.5, 0.5, 0.0]);
    assert_eq!(transform.opacity_percent.value, 100.0);
    assert_eq!(transform.rotation_degrees.value, 0.0);

    let root = layer.properties().unwrap();
    let Some(PropNode::Group(transform_group)) = root.get("ADBE Transform Group") else {
        panic!("transform group");
    };
    let Some(PropNode::Property(position)) = transform_group.get("ADBE Position") else {
        panic!("position");
    };
    assert_eq!(position.dims(), Some(3));
    assert!(position.is_animated());
    let keys = position.keys().unwrap();
    assert_eq!(keys.keyframes().count(), 2);
    let first = keys.keyframes().next().unwrap();
    assert_eq!(first.time_units(), Some(0));
    assert_eq!(first.interpolation_out(), Some(Interpolation::Bezier));
    assert_eq!(first.label(), Some(1));
    assert!(first.is_roving().unwrap());
    let spatial = first.spatial().unwrap();
    assert_eq!(spatial.segment_length, 12.5);
    assert_eq!(spatial.value, vec![100.0, 200.0, 0.0]);
    assert_eq!(spatial.in_tangent, vec![-3.0; 3]);
    assert_eq!(spatial.out_tangent, vec![4.0; 3]);
    assert_eq!(spatial.ease, [1.0, 0.33, 2.0, 0.66]);

    let Some(PropNode::Group(transform_group)) = root.get("ADBE Transform Group") else {
        unreachable!()
    };
    let Some(PropNode::Property(rotation)) = transform_group.get("ADBE Rotate Z") else {
        panic!("rotation");
    };
    let spec = evals_rotation(&rotation);
    assert_eq!(spec, 90.0);

    let orientation = layer.orientation().unwrap();
    assert_eq!(orientation.degrees, [10.0, 20.0, 30.0]);
    assert!(!orientation.animated);
    assert_eq!(layer.orientation_keys().len(), 0);
}

fn evals_rotation(property: &Property<'_, '_>) -> f64 {
    let keys = property.keys().unwrap();
    let key = keys.keyframes().nth(1).unwrap();
    let ease = key.ease().unwrap();
    assert_eq!((ease.in_speed, ease.out_influence), (0.0, 0.25));
    let first = keys.keyframes().next().unwrap();
    assert_eq!(first.scalar_value(), Some(0.0));
    let _ = first.ease_component(0).unwrap();
    key.scalar_value().unwrap()
}

#[test]
fn masks_paths_markers_are_typed() {
    let file = project_file();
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
    let masks = layer.masks();
    assert_eq!(masks.len(), 1);
    let mask = &masks[0];
    assert_eq!(mask.name.as_deref(), Some("Mask 1"));
    assert_eq!(mask.mode, Some(MaskMode::Add));
    assert_eq!(mask.inverted, Some(true));
    assert_eq!(mask.feather.value, [10.0, 20.0]);
    assert!((mask.opacity_percent.value - 100.0).abs() < 1e-9);
    assert_eq!(mask.shapes.len(), 1);
    let path = &mask.shapes[0];
    assert_eq!(path.vertex_count(), 1);
    assert!(!path.open);
    let vertices = path.vertices((100.0, 100.0));
    assert_eq!(vertices.len(), 1);
    assert!((vertices[0].position[0] - 50.0).abs() < 1e-6);
    assert!((vertices[0].position[1] - 50.0).abs() < 1e-6);

    let markers = layer.markers();
    assert_eq!(markers.len(), 1);
    let marker = &markers[0];
    assert_eq!(marker.time_seconds, 1.0);
    assert_eq!(marker.comment, "hit");
    assert_eq!(marker.chapter, "chapter");
    assert_eq!(marker.url, "https://x");
    assert_eq!(marker.frame_target, "frame");
    assert_eq!(marker.cue_point_name, "cue");
    assert_eq!(marker.label, Some(3));
    assert_eq!(marker.cue_type, Some(CueType::Event));
    assert_eq!(marker.duration_seconds, Some(1.0));
    assert_eq!(
        marker.cue_params,
        vec![("k1".into(), "v1".into()), ("k2".into(), "v2".into())]
    );
}

pub(super) fn project_file() -> AepFile {
    let layer = list(
        b"Layr",
        vec![
            text_chunk(b"Utf8", "Layer"),
            data(b"ldta", layer_ldta()),
            layer_chunk(),
        ],
    );
    file_with_layers(vec![layer])
}
