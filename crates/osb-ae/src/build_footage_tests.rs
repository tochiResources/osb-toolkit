//! Footage option blocks checked against bytes After Effects writes.

use super::*;

#[test]
fn jpeg_sequences_use_after_effects_zpeg_option_block() {
    let mut footage = FootageSpec::image("assets/anim0.jpg", 64, 64);
    footage.file_type = "ZPEG".to_string();
    footage.sequence = Some(SequenceSpec {
        prefix: "anim".to_string(),
        suffix: ".jpg".to_string(),
        start: 0,
        end: 2,
        digits: 1,
        files: Vec::new(),
    });
    // The JPEG option block from an After Effects-saved project.
    let expected = "5a50454700050000003a00000000000000000000000000000000000000004745504a\
                    ffffffff6a70656701000000010000000000000000000000";
    let hex: String = footage
        .opti()
        .iter()
        .map(|byte| format!("{byte:02x}"))
        .collect();
    assert_eq!(hex, expected);
}

#[test]
fn unconstrained_scale_writes_the_unlinked_flag() {
    let flags = |unconstrained: bool| {
        let mut layer = LayerSpec::new(10, "scaled");
        layer.transform.scale_unconstrained = unconstrained;
        let composition = CompositionSpec {
            width: 64,
            height: 64,
            timebase: Timebase::from_frame_rate(30.0).unwrap(),
            duration_ms: 1000.0,
            layers: vec![layer],
            ..CompositionSpec::default()
        };
        let mut builder = DocumentBuilder::new();
        builder.add_composition(20, "Scaled", composition);
        let bytes = builder.build().unwrap().write_aep().unwrap();
        let parsed = AeDocument::parse_aep(&bytes).unwrap();
        let project = crate::from_file(parsed.file()).unwrap();
        let comp = project.items().find(|item| item.name == "Scaled").unwrap();
        fn find(props: &[crate::Property], name: &str) -> Option<u32> {
            props.iter().find_map(|p| {
                (p.match_name == name)
                    .then_some(p.flags)
                    .or_else(|| find(&p.properties, name))
            })
        }
        find(&comp.composition_layers[0].properties, "ADBE Scale").unwrap()
    };
    // After Effects saves a linked Scale as 0x0003 and an unlinked one as 0x2001.
    assert_eq!(flags(false) & crate::Property::FLAG_UNCONSTRAINED, 0);
    assert_eq!(flags(true), 0x2001);
}

#[test]
fn compact_builds_write_the_same_bytes() {
    let composition = |id: u32| {
        let mut layer = LayerSpec::new(id, "layer");
        layer.transform.scale_keys = vec![
            KeyframeSpec::linear(0.0, [100.0, 100.0, 100.0]),
            KeyframeSpec::linear(500.0, [50.0, 200.0, 100.0]),
        ];
        CompositionSpec {
            width: 64,
            height: 64,
            timebase: Timebase::from_frame_rate(30.0).unwrap(),
            duration_ms: 1000.0,
            layers: vec![layer],
            ..CompositionSpec::default()
        }
    };
    let mut builder = DocumentBuilder::new();
    builder.add_footage(2, "a.png", FootageSpec::image("a.png", 8, 8));
    builder.add_composition(3, "Top", composition(10));
    builder.add_item(ProjectItem {
        id: 4,
        name: "Folder".to_string(),
        label: 0,
        content: ItemContent::Folder(vec![ProjectItem {
            id: 5,
            name: "Nested".to_string(),
            label: 0,
            content: ItemContent::Composition(composition(11)),
        }]),
    });
    let expected = builder.build().unwrap().write_aep().unwrap();
    let compact = builder.build_compact().unwrap();
    let mut streamed = Vec::new();
    compact.write_aep_to(&mut streamed).unwrap();
    assert_eq!(streamed, expected);
}
