use super::*;
use crate::rifx::Data;
use std::borrow::Cow;

fn block(id: &str, data: Vec<u8>) -> Block<'static> {
    Block {
        id: Cow::Owned(id.to_string()),
        size: data.len() as u32,
        data: Data::Bytes(Cow::Owned(data)),
    }
}

fn list(id: &str, blocks: Vec<Block<'static>>) -> Block<'static> {
    Block {
        id: Cow::Borrowed("LIST"),
        size: 0,
        data: Data::List(List {
            identifier: Cow::Owned(id.to_string()),
            blocks,
        }),
    }
}

fn put_f64(data: &mut [u8], offset: usize, value: f64) {
    data[offset..offset + 8].copy_from_slice(&value.to_be_bytes());
}

fn tdb4(dimensions: u16, flags: u16, has_expression: bool) -> Vec<u8> {
    let mut bytes = vec![0u8; 124];
    bytes[2..4].copy_from_slice(&dimensions.to_be_bytes());
    bytes[4..6].copy_from_slice(&flags.to_be_bytes());
    bytes[0x0C..0x10].copy_from_slice(&24576u32.to_be_bytes());
    if has_expression {
        bytes[0x78..0x7C].copy_from_slice(&0x0100_0000u32.to_be_bytes());
    }
    bytes
}

#[test]
fn parses_a_spatial_keyframe_with_expression() {
    let mut item = vec![0u8; 128];
    item[0..4].copy_from_slice(&0i32.to_be_bytes());
    item[4] = 2; // in Bezier
    item[5] = 2; // out Bezier
    item[6..8].copy_from_slice(&0x0008u16.to_be_bytes()); // temporal continuous
    item[8..12].copy_from_slice(&1u32.to_be_bytes()); // spatial continuous
    put_f64(&mut item, 0x10, 0.0); // segment length
    put_f64(&mut item, 0x18, 0.5); // in speed
    put_f64(&mut item, 0x20, 0.33); // in influence
    put_f64(&mut item, 0x28, 0.7); // out speed
    put_f64(&mut item, 0x30, 0.2); // out influence
    put_f64(&mut item, 0x38, 100.0);
    put_f64(&mut item, 0x40, 200.0);
    put_f64(&mut item, 0x48, 0.0);
    put_f64(&mut item, 0x50, -5.0); // in tangent x
    put_f64(&mut item, 0x68, 5.0); // out tangent x

    let mut lhd3 = vec![0u8; 52];
    lhd3[0x08..0x0C].copy_from_slice(&1u32.to_be_bytes());
    lhd3[0x10..0x14].copy_from_slice(&128u32.to_be_bytes());

    let tdbs = List {
        identifier: "tdbs".into(),
        blocks: vec![
            block("tdb4", tdb4(3, 0x000E, true)),
            list("list", vec![block("lhd3", lhd3), block("ldat", item)]),
            block("Utf8", b"wiggle(1,10)".to_vec()),
        ],
    };

    let prop = parse_stream(&tdbs, "ADBE Position");
    let stream = prop.stream.expect("stream");
    assert!(stream.animated);
    assert!(stream.spatial);
    assert_eq!(stream.dimensions, 3);
    assert_eq!(stream.time_base, 24576);
    assert_eq!(stream.expression.as_deref(), Some("wiggle(1,10)"));
    assert!(stream.expression_enabled);

    assert_eq!(stream.keyframes.len(), 1);
    let keyframe = &stream.keyframes[0];
    assert_eq!(keyframe.time_seconds, 0.0);
    assert_eq!(keyframe.in_interpolation, Interpolation::Bezier);
    assert_eq!(keyframe.out_interpolation, Interpolation::Bezier);
    assert!(keyframe.temporal_continuous);
    assert!(keyframe.spatial_continuous);
    assert_eq!(keyframe.value.as_slice(), &[100.0, 200.0, 0.0]);
    assert_eq!(keyframe.in_tangent.as_slice(), &[-5.0, 0.0, 0.0]);
    assert_eq!(keyframe.out_tangent.as_slice(), &[5.0, 0.0, 0.0]);
    assert_eq!(keyframe.in_speed.as_slice(), &[0.5]);
    assert_eq!(keyframe.in_influence.as_slice(), &[0.33]);
}

#[test]
fn parses_a_static_numeric_value() {
    let mut cdat = vec![0u8; 40];
    put_f64(&mut cdat, 0, 42.0);

    let tdbs = List {
        identifier: "tdbs".into(),
        blocks: vec![block("tdb4", tdb4(1, 0x0001, false)), block("cdat", cdat)],
    };

    let prop = parse_stream(&tdbs, "ADBE Opacity");
    let stream = prop.stream.expect("stream");
    assert!(!stream.animated);
    assert!(stream.expression.is_none());
    assert_eq!(stream.static_value, vec![42.0]);
    assert!(stream.keyframes.is_empty());
}

#[test]
fn parses_a_numeric_keyframe_with_per_dimension_ease() {
    let mut item = vec![0u8; 48];
    item[0..4].copy_from_slice(&24576i32.to_be_bytes()); // 1 second
    item[4] = 1;
    item[5] = 1;
    put_f64(&mut item, 0x08, 60.0); // value
    put_f64(&mut item, 0x10, 1.0); // in speed
    put_f64(&mut item, 0x18, 0.166_666_666_67); // in influence
    put_f64(&mut item, 0x20, 2.0); // out speed
    put_f64(&mut item, 0x28, 0.75); // out influence

    let mut lhd3 = vec![0u8; 52];
    lhd3[0x08..0x0C].copy_from_slice(&1u32.to_be_bytes());
    lhd3[0x10..0x14].copy_from_slice(&48u32.to_be_bytes());

    let tdbs = List {
        identifier: "tdbs".into(),
        blocks: vec![
            block("tdb4", tdb4(1, 0x0000, false)),
            list("list", vec![block("lhd3", lhd3), block("ldat", item)]),
        ],
    };

    let prop = parse_stream(&tdbs, "ADBE Opacity");
    let stream = prop.stream.expect("stream");
    assert!(stream.animated);
    assert!(!stream.spatial);
    let keyframe = &stream.keyframes[0];
    assert_eq!(keyframe.time_units, 24576);
    assert_eq!(keyframe.time_seconds, 1.0);
    assert_eq!(keyframe.in_interpolation, Interpolation::Linear);
    assert_eq!(keyframe.value.as_slice(), &[60.0]);
    assert_eq!(keyframe.in_speed.as_slice(), &[1.0]);
    assert_eq!(keyframe.out_influence.as_slice(), &[0.75]);
}

#[test]
fn parses_markers_and_text_documents() {
    let mut tdb4 = vec![0u8; 124];
    tdb4[2..4].copy_from_slice(&1u16.to_be_bytes());
    tdb4[0x0C..0x10].copy_from_slice(&25600u32.to_be_bytes());
    let lhd3 = {
        let mut bytes = vec![0u8; 52];
        bytes[0x08..0x0C].copy_from_slice(&2u32.to_be_bytes());
        bytes[0x10..0x14].copy_from_slice(&16u32.to_be_bytes());
        bytes
    };
    let mut ldat = vec![0u8; 32];
    ldat[0..4].copy_from_slice(&(172i32 * 256).to_be_bytes());
    ldat[5] = 3;
    ldat[16..20].copy_from_slice(&(364i32 * 256).to_be_bytes());
    ldat[21] = 3;
    let nmrd = |comment: &str| {
        list(
            "Nmrd",
            vec![
                block("NmHd", vec![0u8; 20]),
                block("Utf8", comment.as_bytes().to_vec()),
            ],
        )
    };
    let mrst = List {
        identifier: "mrst".into(),
        blocks: vec![
            list(
                "tdbs",
                vec![
                    block("tdb4", tdb4),
                    list("list", vec![block("lhd3", lhd3), block("ldat", ldat)]),
                ],
            ),
            list("mrky", vec![nmrd("c"), nmrd("group;hero;")]),
        ],
    };
    let property = parse_property(PropInput::List(&mrst), "ADBE Marker").unwrap();
    assert_eq!(property.markers.len(), 2);
    assert_eq!(property.markers[0].comment, "c");
    assert!((property.markers[0].time_seconds - 1.72).abs() < 1e-9);
    assert_eq!(property.markers[1].comment, "group;hero;");
    assert!((property.markers[1].time_seconds - 3.64).abs() < 1e-9);

    let mut doc = Vec::new();
    doc.extend_from_slice(b" /98 << /0 << /99 /CoolTypeFont /0 << /0 (");
    doc.extend_from_slice(&[0xFE, 0xFF]);
    for unit in "ArialMT".encode_utf16() {
        doc.extend_from_slice(&unit.to_be_bytes());
    }
    doc.extend_from_slice(b") >> >> /1 [ << /0 << /0 (");
    doc.extend_from_slice(&[0xFE, 0xFF]);
    for unit in "Hello\\r".encode_utf16() {
        doc.extend_from_slice(&unit.to_be_bytes());
    }
    doc.extend_from_slice(b") /5 << >> >> ] >>");
    let btds = List {
        identifier: "btds".into(),
        blocks: vec![list("btdk", vec![block("ANON", doc)])],
    };
    let property = parse_property(PropInput::List(&btds), "ADBE Text Document").unwrap();
    let text = property.text_document.expect("text document");
    assert_eq!(text.input, "Hello");
    assert_eq!(text.font_name.as_deref(), Some("ArialMT"));
}
