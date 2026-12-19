use super::*;

#[test]
fn groups_live_rows_into_compositions_and_channels() {
    let snapshot: AeLiveSnapshot = serde_json::from_value(serde_json::json!({
        "compositions": [{ "id": 1, "name": "Main", "comp_id": 7, "width": 854, "height": 480 }],
        "layers": [
            { "id": 3, "comp_id": 1, "name": "bg.png", "layer_name": "bg", "layer_type": "Image",
              "layer_kind": "Background", "start_ms": 0, "end_ms": 1000, "path": "assets/bg.png" },
            { "id": 4, "comp_id": 2, "name": "orphan", "layer_name": "", "layer_type": "Audio",
              "start_ms": 500, "end_ms": 600 }
        ],
        "keyframes": [
            { "layer_id": 3, "property": "opacity", "key_index": 1, "time_ms": 1000, "value_num": 1 },
            { "layer_id": 3, "property": "opacity", "key_index": 0, "time_ms": 0, "value_num": 0,
              "easing": "OutQuad", "ae_easing_x1": 0.3, "ae_easing_y1": 0, "ae_easing_x2": 0.7, "ae_easing_y2": 1 },
            { "layer_id": 3, "property": "position", "axis": "x", "key_index": 0, "time_ms": 0, "value_num": 320 }
        ]
    }))
    .unwrap();
    let project = AeProject::from_live(&snapshot, &AeParseOptions::default());
    let bezier = project.items[0].layers[0]
        .channels
        .iter()
        .find_map(|channel| channel.keyframes.iter().find_map(|key| key.bezier))
        .unwrap();
    assert_eq!(bezier.intensity, AE_EASING_INTENSITY);
    let plain = AeProject::from_live(
        &snapshot,
        &AeParseOptions {
            custom_easing: Some(false),
            ..AeParseOptions::default()
        },
    );
    assert!(plain.items[0].layers[0]
        .channels
        .iter()
        .all(|channel| channel.keyframes.iter().all(|key| key.bezier.is_none())));
    assert_eq!(project.items.len(), 2);
    let main = &project.items[0];
    assert_eq!(main.name, "Main");
    let layer = &main.layers[0];
    assert_eq!(layer.name, "bg");
    assert_eq!(layer.osb_layer, Some(OsbLayer::Background));
    assert_eq!(layer.channels.len(), 2);
    let opacity = &layer.channels[0];
    assert_eq!(opacity.property, "opacity");
    assert_eq!(opacity.keyframes[0].time, 0.0);
    assert_eq!(opacity.keyframes[0].easing, OsbEasing::OutQuad);
    assert!(opacity.keyframes[0].bezier.is_some());
    assert_eq!(project.items[1].layers[0].name, "orphan");
    assert_eq!(project.items[1].layers[0].layer_type, AeLayerType::Audio);
}

#[test]
fn maps_composition_pixels_onto_the_playfield() {
    let field = Field::for_composition(1920, 1080);
    let x = 960.0 * field.scale - field.offset_x;
    assert!((x - 320.0).abs() < 1e-9);
    assert!((540.0 * field.scale - 240.0).abs() < 1e-9);
}
