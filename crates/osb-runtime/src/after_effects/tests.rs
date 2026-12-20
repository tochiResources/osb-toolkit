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

#[test]
fn maps_live_markers_details_and_audio_levels() {
    let snapshot: AeLiveSnapshot = serde_json::from_value(serde_json::json!({
        "compositions": [{ "id": 1, "name": "Main", "comp_id": 7, "width": 854, "height": 480, "within_composition": false }],
        "layers": [
            { "id": 10, "comp_id": 1, "layer_index": 1, "name": "box.png", "layer_name": "box", "layer_type": "Shape",
              "layer_kind": null, "path": "assets/box.png", "start_ms": 0, "end_ms": 1000, "additive": true, "origin": "Centre" },
            { "id": 11, "comp_id": 1, "layer_index": 2, "name": "song.mp3", "layer_name": "song", "layer_type": "Audio",
              "start_ms": 0, "end_ms": 5000, "audio_enabled": true, "audio_level_left": -6.0, "audio_level_right": -6.0 }
        ],
        "keyframes": [],
        "markers": [
            { "id": 1, "comp_id": 1, "layer_id": 10, "time_ms": 0, "comment": "fg", "kind": "layer" },
            { "id": 2, "comp_id": 1, "layer_id": 10, "time_ms": 0, "comment": "tl", "kind": "origin" },
            { "id": 3, "comp_id": 1, "layer_id": 10, "time_ms": 0, "comment": "group;hero;", "kind": "group" }
        ],
        "effects": [
            { "id": 1, "layer_id": 10, "effect_index": 1, "match_name": "ADBE Fill", "effect_type": "fill",
              "params_json": "{\"color\":[{\"time\":0,\"value\":\"#112233\",\"easing\":\"OutQuad\"}]}" }
        ],
        "shape": [{ "layer_id": 10, "shape_type": "rect", "shape_size_x": 100.0, "shape_size_y": 50.0, "has_fill": true }],
        "text": [{ "layer_id": 11, "input": "hi", "has_color_fill": true, "color": "#ff0000" }],
        "solid": [{ "layer_id": 11, "bitmap_width": 10, "bitmap_height": 20, "color": "#00ff00" }]
    })).unwrap();
    let project = AeProject::from_live(&snapshot, &AeParseOptions::default());
    let layer = &project.items[0].layers[0];
    assert_eq!(layer.osb_layer, Some(OsbLayer::Foreground));
    assert_eq!(layer.origin, OsbOrigin::TopLeft);
    assert_eq!(layer.layer_group.as_deref(), Some("group;hero;"));
    assert_eq!(layer.blending_mode, "Add");
    assert_eq!(layer.markers.len(), 3);
    assert_eq!(layer.effects.len(), 1);
    assert_eq!(layer.shapes.len(), 1);
    assert_eq!(layer.shapes[0].shape_type, "rect");
    let fill = layer
        .channels
        .iter()
        .find(|c| c.property == "fillColor")
        .unwrap();
    assert_eq!(fill.keyframes[0].text.as_deref(), Some("#112233"));
    let audio = &project.items[0].layers[1];
    assert_eq!(audio.audio_level_left, Some(-6.0));
    assert_eq!(audio.audio_level_right, Some(-6.0));
    assert_eq!(audio.text.as_ref().unwrap().input, "hi");
    assert_eq!(audio.solid.as_ref().unwrap().color, "#00ff00");
    assert!(audio.channels.iter().any(|c| c.property == "fillColor"));
    assert!(!audio.channels.iter().any(|c| c.property == "strokeColor"));
}

#[test]
fn normalizes_static_markers_shapes_solids_and_paths() {
    use osb_ae::{FootageType, Item, ItemType, Layer, Marker, Project, Property};
    let mut shape_color = Property {
        match_name: "ADBE Vector Fill Color".into(),
        name: "Fill Color".into(),
        stream: Some(osb_ae::Stream {
            static_value: vec![255.0, 0.0, 0.0, 0.0],
            ..Default::default()
        }),
        ..Default::default()
    };
    shape_color.index = 1;
    let mut vector_group = Property {
        match_name: "ADBE Vector Group".into(),
        name: "Group".into(),
        ..Default::default()
    };
    let mut contents = Property {
        match_name: "ADBE Vectors Group".into(),
        name: "Contents".into(),
        ..Default::default()
    };
    let mut paint = Property {
        match_name: "ADBE Vector Graphic - Fill".into(),
        name: "Fill".into(),
        properties: vec![shape_color],
        ..Default::default()
    };
    paint.index = 1;
    let mut geometry = Property {
        match_name: "ADBE Vector Shape - Rect".into(),
        name: "Rectangle".into(),
        ..Default::default()
    };
    geometry.properties.push(Property {
        match_name: "ADBE Vector Rect Size".into(),
        name: "Size".into(),
        stream: Some(osb_ae::Stream {
            static_value: vec![100.0, 50.0],
            ..Default::default()
        }),
        ..Default::default()
    });
    contents.properties = vec![geometry, paint];
    vector_group.properties.push(contents);
    let root = Property {
        match_name: "ADBE Root Vectors Group".into(),
        name: "Root".into(),
        properties: vec![vector_group],
        ..Default::default()
    };
    let layer = Layer {
        id: 1,
        index: 1,
        name: "box".to_string(),
        layer_type: 4,
        blending_mode: 4,
        video_enabled: true,
        markers: vec![
            Marker {
                time_seconds: 0.0,
                comment: "fg".into(),
            },
            Marker {
                time_seconds: 0.0,
                comment: "bl".into(),
            },
        ],
        properties: vec![root],
        ..Default::default()
    };
    let comp = Item {
        id: 2,
        name: "Main".to_string(),
        item_type: ItemType::Composition,
        footage_dimensions: [854, 480],
        composition_layers: vec![layer],
        ..Default::default()
    };
    let source = Item {
        id: 3,
        name: "bg.jpg".to_string(),
        item_type: ItemType::Footage,
        footage_type: FootageType::Other,
        footage_dimensions: [100, 100],
        file_path: Some("D:/project/assets/bg.jpg".into()),
        ..Default::default()
    };
    let solid = Item {
        id: 4,
        name: "Red".to_string(),
        item_type: ItemType::Footage,
        footage_type: FootageType::Solid,
        footage_dimensions: [20, 10],
        solid_color: Some([255, 0, 0]),
        ..Default::default()
    };
    let mut image_layer = Layer {
        id: 2,
        index: 2,
        name: "bg".to_string(),
        source_id: 3,
        video_enabled: true,
        ..Default::default()
    };
    image_layer.properties.push(Property {
        match_name: "ADBE Transform Group".into(),
        properties: vec![Property {
            match_name: "ADBE Anchor Point".into(),
            stream: Some(osb_ae::Stream {
                static_value: vec![0.0, 0.0, 0.0],
                ..Default::default()
            }),
            ..Default::default()
        }],
        ..Default::default()
    });
    let comp_with_image = Item {
        composition_layers: vec![image_layer],
        ..comp.clone()
    };
    let root_folder = Item {
        id: 0,
        name: "root".to_string(),
        item_type: ItemType::Folder,
        folder_contents: vec![comp, comp_with_image, source, solid],
        ..Default::default()
    };
    let project = Project {
        expression_engine: String::new(),
        depth: osb_ae::Bpc::Eight,
        root_folder,
    };
    let options = AeParseOptions {
        project_root: Some("D:/project".into()),
        ..Default::default()
    };
    let parsed = AeProject::from_parsed(&project, &options);
    let shape_comp = parsed.compositions().next().unwrap();
    let layers = &shape_comp.layers;
    let shape_layer = &layers[0];
    assert_eq!(shape_layer.osb_layer, Some(OsbLayer::Foreground));
    assert_eq!(shape_layer.origin, OsbOrigin::BottomLeft);
    assert!(shape_layer.additive);
    assert_eq!(shape_layer.blending_mode, "Add");
    assert_eq!(shape_layer.shapes.len(), 1);
    assert_eq!(shape_layer.shapes[0].fill_color.as_deref(), Some("#ff0000"));
    assert!(shape_layer
        .channels
        .iter()
        .any(|c| c.property == "fillColor"));
    let image_comp = parsed
        .compositions()
        .find(|item| item.layers.iter().any(|layer| layer.name == "bg"))
        .unwrap();
    let image = &image_comp.layers[0];
    assert_eq!(image.path.as_deref(), Some("assets/bg.jpg"));
    assert_eq!(image.origin, OsbOrigin::TopLeft);
}
