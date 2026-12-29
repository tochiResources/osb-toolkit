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

#[test]
fn curved_spatial_paths_are_sampled_into_shared_axis_keys() {
    use osb_ae::{Item, ItemType, Keyframe as AeKey, Layer, Project, Property, Stream};
    let mut keys = vec![
        AeKey {
            time_seconds: 0.0,
            time_units: 0,
            value: osb_ae::smallvec::smallvec![0.0, 0.0, 0.0],
            in_interpolation: osb_ae::Interpolation::Linear,
            out_interpolation: osb_ae::Interpolation::Linear,
            spatial_auto_bezier: true,
            ..Default::default()
        },
        AeKey {
            time_seconds: 1.0,
            time_units: 1,
            value: osb_ae::smallvec::smallvec![10.0, 10.0, 0.0],
            in_interpolation: osb_ae::Interpolation::Linear,
            out_interpolation: osb_ae::Interpolation::Linear,
            spatial_auto_bezier: true,
            ..Default::default()
        },
        AeKey {
            time_seconds: 2.0,
            time_units: 2,
            value: osb_ae::smallvec::smallvec![20.0, 0.0, 0.0],
            in_interpolation: osb_ae::Interpolation::Linear,
            out_interpolation: osb_ae::Interpolation::Linear,
            spatial_auto_bezier: true,
            ..Default::default()
        },
    ];
    keys[1].roving = true;
    let position = Property {
        match_name: "ADBE Position".into(),
        name: "Position".into(),
        stream: Some(Stream {
            dimensions: 3,
            animated: true,
            spatial: true,
            time_base: 1,
            keyframes: keys,
            ..Default::default()
        }),
        ..Default::default()
    };
    let layer = Layer {
        id: 1,
        index: 1,
        name: "layer".into(),
        video_enabled: true,
        properties: vec![Property {
            match_name: "ADBE Transform Group".into(),
            properties: vec![position],
            ..Default::default()
        }],
        ..Default::default()
    };
    let comp = Item {
        id: 2,
        name: "Main".into(),
        item_type: ItemType::Composition,
        footage_dimensions: [640, 480],
        composition_layers: vec![layer],
        ..Default::default()
    };
    let project = Project {
        expression_engine: String::new(),
        depth: osb_ae::Bpc::Eight,
        root_folder: Item {
            id: 0,
            name: "root".into(),
            item_type: ItemType::Folder,
            folder_contents: vec![comp],
            ..Default::default()
        },
    };
    let parsed = AeProject::from_parsed(&project, &AeParseOptions::default());
    let baked = &parsed.compositions().next().unwrap().layers[0];
    let x = baked
        .channels
        .iter()
        .find(|c| c.property == "position" && c.axis == "x")
        .unwrap();
    let y = baked
        .channels
        .iter()
        .find(|c| c.property == "position" && c.axis == "y")
        .unwrap();
    assert!(x.keyframes.len() > 100, "expected 60 Hz samples");
    assert_eq!(x.keyframes.len(), y.keyframes.len());
    assert!(x
        .keyframes
        .iter()
        .zip(&y.keyframes)
        .all(|(a, b)| (a.time - b.time).abs() < 1e-9));
    assert_eq!(x.keyframes[0].time, 0.0);
    assert!(x.keyframes[0].value.abs() < 1e-9);
    assert!(y.keyframes[0].value.abs() < 1e-9);
    let last_x = x.keyframes.last().unwrap();
    let last_y = y.keyframes.last().unwrap();
    assert!((last_x.value - 20.0).abs() < 1e-6);
    assert!(last_y.value.abs() < 1e-6);
    // The curved path is not the chord: the first second bulges above y = x.
    let bulges = x
        .keyframes
        .iter()
        .zip(&y.keyframes)
        .any(|(kx, ky)| ky.value - kx.value > 0.1);
    assert!(bulges, "expected the curved motion path to leave the chord");
    assert!(x
        .keyframes
        .windows(2)
        .all(|pair| pair[0].time <= pair[1].time));
    assert!(x
        .keyframes
        .iter()
        .all(|key| key.bezier.is_none() && key.easing == OsbEasing::None));
}

#[test]
fn normalizes_extended_live_rows_into_the_shared_project() {
    let snapshot: AeLiveSnapshot = serde_json::from_value(serde_json::json!({
        "schemaVersion": 2,
        "sourceFile": "project.aep",
        "sourceMtimeMs": 1000.0,
        "sourceChecksum": "abc",
        "sourceVersion": "26.2",
        "compositions": [{
            "id": 1, "name": "Main", "comp_id": 7, "width": 854, "height": 480,
            "frame_rate": 60.0, "duration_ms": 1000, "time_scale": 30000,
            "frame_duration": 1001, "pixel_aspect_x": 1.0, "pixel_aspect_y": 1.0,
            "work_area_start_ms": 0.0, "work_area_end_ms": 900.0, "shutter_angle": 180.0,
            "motion_blur": true, "background_color": "#0a141e", "renderer": "CLASSIC 3D"
        }],
        "layers": [{
            "id": 10, "comp_id": 1, "layer_index": 1, "name": "box.png", "layer_name": "box",
            "layer_type": "Shape", "start_ms": 0.0, "end_ms": 1000.0, "path": "assets/box.png",
            "ae_layer_id": 50, "source_item_id": 8, "stretch": 100.0, "quality": "best",
            "sampling": "bicubic", "frame_blending": "frameMix", "motion_blur": true,
            "adjustment_layer": false, "guide_layer": true, "collapse_transformations": true,
            "shy": true, "locked": true, "solo": true, "effects_enabled": true, "label": 5,
            "time_remap_json": "{\"enabled\":true,\"keys\":[{\"time\":0,\"value\":0}]}"
        }],
        "keyframes": [],
        "effects": [{
            "id": 4, "layer_id": 10, "effect_index": 1, "match_name": "ADBE Levels",
            "effect_type": "levels", "params_json": "{\"inputBlack\":0}",
            "display_name": "Levels", "category": "Color Correction", "enabled": true,
            "definition_source": "project", "defaults_json": "{\"inputBlack\":0}",
            "param_definitions_json": "[{\"name\":\"Input Black\",\"kind\":\"floatSlider\"}]",
            "arbitrary_json": "{\"kind\":\"levels\",\"data\":{\"header\":[1,2],\"channels\":[[0,1,1,0,1]]}}"
        }],
        "expressions": [
            { "id": 1, "layer_id": 10, "property": "opacity", "axis": "", "match_name": "ADBE Opacity",
              "source": "loopOut()", "enabled": true, "disabled": false },
            { "id": 2, "layer_id": 10, "effect_id": 4, "property": "ADBE Levels-0001", "axis": "",
              "source": "value + 1", "enabled": false, "disabled": true }
        ],
        "masks": [{
            "id": 1, "layer_id": 10, "mask_index": 1, "name": "Mask 1", "mode": "subtract",
            "inverted": true, "feather_x": 4.0, "feather_y": 5.0, "opacity": 75.0,
            "expansion": 2.0, "path_json": "{\"closed\":true}",
            "path_keys_json": "[{\"time\":1000,\"value\":{\"closed\":true}},{\"time\":0,\"value\":{\"closed\":false}}]"
        }],
        "mattes": [{
            "id": 1, "layer_id": 10, "mode": "alpha", "inverted": false, "linked": true,
            "matte_layer_id": 10, "matte_layer_index": 1.0, "matte_layer_name": "box",
            "matte_ae_layer_id": 50
        }],
        "cameras": [{
            "layer_id": 10, "zoom": 1000.0, "position": "[0,0,-1000]",
            "point_of_interest": "[320,240,0]", "orientation": "[0,0,0]",
            "auto_focus": true, "focus_distance": 1000.0, "aperture": 5.0,
            "blur_level": 50.0, "depth_of_field": true, "properties_json": "{\"extra\":1}"
        }],
        "lights": [{
            "layer_id": 10, "light_type": "spot", "intensity": 75.0, "color": "#ffffff",
            "radius": 20.0, "falloff": 50.0, "casts_shadows": true,
            "shadow_darkness": 40.0, "shadow_diffusion": 8.0, "properties_json": "{\"extra\":2}"
        }],
        "shape": [{
            "layer_id": 10, "shape_type": "rect", "shape_size_x": 100.0, "shape_size_y": 50.0,
            "has_fill": true, "group_path": "Group 1/Rect 1", "fill_opacity": 80.0,
            "trim_start": 10.0, "trim_end": 90.0, "trim_offset": -5.0,
            "repeater_copies": 3.0, "repeater_offset_x": 4.0, "repeater_offset_y": 5.0,
            "repeater_rotation": 15.0, "repeater_scale": 120.0, "round_radius": 6.0,
            "pucker_amount": 12.0, "twist_angle": 30.0, "wiggle_amount": 2.0,
            "wiggle_frequency": 3.0, "zigzag_size": 7.0, "zigzag_ridges": 4.0,
            "operators_json": "{\"vendor\":\"op\"}"
        }],
        "text": [{
            "layer_id": 10, "input": "Hello", "font_name": "MyriadPro-Regular",
            "font_size": 72.0, "has_color_fill": true, "color": "#ff8040",
            "box_json": "{\"x\":10,\"y\":20,\"width\":300,\"height\":100}",
            "fonts_json": "[\"MyriadPro-Regular\"]", "font_index": 0,
            "style_runs_json": "[{\"length\":5,\"fontSize\":72,\"fauxBold\":true,\"caps\":\"all\"}]",
            "paragraph_runs_json": "[{\"length\":5,\"justification\":\"center\"}]",
            "kerning_json": "[{\"length\":2,\"amount\":-10}]",
            "justification": "center", "faux_bold": true, "faux_italic": true,
            "apply_fill": true, "apply_stroke": true, "stroke_over_fill": false,
            "line_orientation": "horizontal", "text_composer": "Latin"
        }]
    }))
    .unwrap();
    assert_eq!(snapshot.schema_version, Some(2));
    assert_eq!(snapshot.source_file.as_deref(), Some("project.aep"));
    let project = AeProject::from_live(&snapshot, &AeParseOptions::default());
    let comp = &project.items[0];
    assert_eq!(comp.ae_item_id, Some(7));
    assert_eq!(comp.time_scale, Some(30000));
    assert_eq!(comp.frame_duration, Some(1001));
    assert_eq!(comp.work_area_end, Some(900.0));
    assert!(comp.motion_blur);
    assert_eq!(comp.background_color.as_deref(), Some("#0a141e"));
    let layer = &comp.layers[0];
    assert_eq!(layer.ae_layer_id, Some(50));
    assert_eq!(layer.source_ae_item_id, Some(8));
    assert_eq!(layer.stretch, Some(100.0));
    assert_eq!(layer.quality.as_deref(), Some("best"));
    assert!(layer.motion_blur && layer.guide && layer.collapse_transformations);
    assert!(layer.shy && layer.locked && layer.solo);
    assert_eq!(layer.label, Some(5));
    assert!(layer.time_remap.is_some());
    assert_eq!(layer.expressions.len(), 1);
    assert_eq!(layer.expressions[0].source, "loopOut()");
    assert_eq!(layer.masks.len(), 1);
    assert_eq!(layer.masks[0].mode, "subtract");
    assert!(layer.masks[0].inverted);
    assert_eq!(layer.masks[0].path_keys.len(), 2);
    assert_eq!(layer.masks[0].path_keys[0].time, 0.0);
    assert_eq!(layer.matte.as_ref().unwrap().mode, "alpha");
    assert_eq!(layer.camera.as_ref().unwrap().zoom, Some(1000.0));
    assert!(layer.camera.as_ref().unwrap().depth_of_field);
    assert_eq!(layer.light.as_ref().unwrap().light_type, "spot");
    assert_eq!(layer.light.as_ref().unwrap().shadow_darkness, Some(40.0));
    let effect = &layer.effects[0];
    assert_eq!(effect.display_name.as_deref(), Some("Levels"));
    assert_eq!(effect.definition_source.as_deref(), Some("project"));
    assert!(effect.defaults.is_some());
    assert!(effect.param_definitions.is_some());
    assert_eq!(effect.levels.as_ref().unwrap().header, vec![1, 2]);
    assert_eq!(effect.expressions.len(), 1);
    assert_eq!(effect.expressions[0].effect_index, Some(1));
    assert!(!effect.expressions[0].enabled && effect.expressions[0].disabled);
    let shape = &layer.shapes[0];
    assert_eq!(shape.group_path.as_deref(), Some("Group 1/Rect 1"));
    assert_eq!(shape.fill_opacity, Some(80.0));
    assert_eq!(shape.trim_start, Some(10.0));
    assert_eq!(shape.repeater_copies, Some(3.0));
    assert_eq!(shape.pucker_amount, Some(12.0));
    assert!(shape.operators.is_some());
    let text = layer.text.as_ref().unwrap();
    assert_eq!(text.box_frame.as_ref().unwrap().width, 300.0);
    assert_eq!(text.fonts, vec!["MyriadPro-Regular".to_string()]);
    assert_eq!(text.style_runs[0].length, 5);
    assert!(text.style_runs[0].faux_bold);
    assert_eq!(
        text.paragraph_runs[0].justification.as_deref(),
        Some("center")
    );
    assert_eq!(text.kerning[0].amount, Some(-10.0));
    assert!(text.faux_bold && text.faux_italic && text.apply_fill && text.apply_stroke);
    assert!(!text.stroke_over_fill);
    assert_eq!(text.text_composer.as_deref(), Some("Latin"));
}

fn static_data(id: &[u8; 4], bytes: impl Into<Vec<u8>>) -> osb_ae::tree::Chunk {
    osb_ae::tree::Chunk::data(*id, bytes)
}

fn static_list(list_type: &[u8; 4], children: Vec<osb_ae::tree::Chunk>) -> osb_ae::tree::Chunk {
    osb_ae::tree::Chunk::list(*list_type, children)
}

fn static_tdmn(name: &str) -> osb_ae::tree::Chunk {
    let mut bytes = name.as_bytes().to_vec();
    bytes.resize(40, 0);
    static_data(b"tdmn", bytes)
}

fn static_tdsn(name: &str) -> osb_ae::tree::Chunk {
    osb_ae::tree::Chunk {
        id: *b"tdsn",
        body: osb_ae::tree::Body::Chunks(vec![static_data(b"Utf8", name.as_bytes().to_vec())]),
        pad: None,
    }
}

fn static_prop(values: &[f64], expression: Option<&str>) -> osb_ae::tree::Chunk {
    let mut header = vec![0u8; 124];
    header[2..4].copy_from_slice(&(values.len() as u16).to_be_bytes());
    header[4..6].copy_from_slice(&1u16.to_be_bytes());
    header[12..16].copy_from_slice(&30u32.to_be_bytes());
    if expression.is_some() {
        header[120] = 1;
    }
    let cdat: Vec<u8> = values
        .iter()
        .flat_map(|value| value.to_be_bytes())
        .collect();
    let mut children = vec![
        static_data(b"tdb4", header),
        static_data(b"cdat", cdat),
        static_data(b"tdsb", 1u32.to_be_bytes().to_vec()),
    ];
    if let Some(expression) = expression {
        children.push(static_data(b"Utf8", expression.as_bytes().to_vec()));
    }
    static_list(b"tdbs", children)
}

fn static_tdgp(
    entries: Vec<(&str, osb_ae::tree::Chunk)>,
    extra: Vec<osb_ae::tree::Chunk>,
) -> osb_ae::tree::Chunk {
    let mut children = Vec::new();
    for (name, node) in entries {
        children.push(static_tdmn(name));
        children.push(node);
    }
    children.extend(extra);
    static_list(b"tdgp", children)
}

fn static_utf16(text: &str) -> Vec<u8> {
    let mut out = b"(\xfe\xff".to_vec();
    for unit in text.encode_utf16() {
        out.extend_from_slice(&unit.to_be_bytes());
    }
    out.push(b')');
    out
}

fn static_text_dict() -> Vec<u8> {
    let mut doc = Vec::new();
    doc.extend_from_slice(b" /0 << /1 << /0 [ << /0 << /0 << /0 ");
    doc.extend_from_slice(&static_utf16("MyriadPro-Regular"));
    doc.extend_from_slice(b" >> >> >> ] >> /8 << /0 [ << /0 << /2 << /0 1 /1 2 >> /1 << /0 [0 0 10 0 10 5 0 5] >> >> >> ] >> >> /1 << /1 [ << /0 << /0 ");
    doc.extend_from_slice(&static_utf16("Hello\r"));
    doc.extend_from_slice(b" /5 << /0 [ << /1 6 /0 << /0 << /5 << /0 2 >> >> >> >> ] >> /6 << /0 [ << /1 6 /0 << /0 << /0 << /6 << /0 0 /1 72 /53 << /0 << /1 [1 0.5 0.25 0.75] >> >> /8 100 /2 true /3 true /4 false /5 98 /6 0.9 /7 1.5 /9 41 /11 1 /12 2 /13 1 /18 true /35 2 /36 0.5 /52 true /56 true /57 true /58 false /62 1 /63 5 /70 1 >> >> >> >> >> ] >> /8 << /0 [ << /1 2 /0 << /0 50 >> >> ] >> >> >> ] >>");
    doc
}

fn static_enrichment_bytes() -> Vec<u8> {
    use osb_ae::tree::{AepFile, Body, Chunk, LIST_ID};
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
    cdta[172..176].copy_from_slice(&180u32.to_be_bytes());

    let mut ldta = vec![0u8; 164];
    ldta[0..4].copy_from_slice(&5u32.to_be_bytes());
    ldta[5] = 2;
    ldta[8..12].copy_from_slice(&1i32.to_be_bytes());
    ldta[16..20].copy_from_slice(&1u32.to_be_bytes());
    ldta[24..28].copy_from_slice(&1u32.to_be_bytes());
    ldta[28..32].copy_from_slice(&1i32.to_be_bytes());
    ldta[32..36].copy_from_slice(&1u32.to_be_bytes());
    ldta[38] = 0x04;
    ldta[39] = 0x01 | 0x04 | 0x08;
    ldta[40..44].copy_from_slice(&8u32.to_be_bytes());
    ldta[61] = 5;
    ldta[64..69].copy_from_slice(b"Layer");
    ldta[99] = 4;
    ldta[107] = 1;
    ldta[108..112].copy_from_slice(&1u32.to_be_bytes());
    ldta[136..140].copy_from_slice(&0u32.to_be_bytes());
    ldta[160..164].copy_from_slice(&99u32.to_be_bytes());

    let mut idta = vec![0u8; 60];
    idta[0..2].copy_from_slice(&4u16.to_be_bytes());
    idta[16..20].copy_from_slice(&7u32.to_be_bytes());

    let rect = static_tdgp(
        vec![
            ("ADBE Vector Rect Size", static_prop(&[100.0, 50.0], None)),
            ("ADBE Vector Rect Position", static_prop(&[5.0, 6.0], None)),
        ],
        vec![static_tdsn("Rect 1")],
    );
    let fill = static_tdgp(
        vec![
            (
                "ADBE Vector Fill Color",
                static_prop(&[255.0, 128.0, 0.0, 255.0], None),
            ),
            ("ADBE Vector Fill Opacity", static_prop(&[0.5], None)),
        ],
        vec![static_tdsn("Fill 1")],
    );
    let contents = static_tdgp(
        vec![
            ("ADBE Vector Shape - Rect", rect),
            ("ADBE Vector Graphic - Fill", fill),
        ],
        vec![],
    );
    let group_transform = static_tdgp(
        vec![("ADBE Vector Position", static_prop(&[10.0, 20.0], None))],
        vec![],
    );
    let group = static_tdgp(
        vec![
            ("ADBE Vectors Group", contents),
            ("ADBE Vector Transform Group", group_transform),
        ],
        vec![static_tdsn("Group 1")],
    );
    let vectors = static_tdgp(vec![("ADBE Vector Group", group)], vec![]);

    let btdk = Chunk {
        id: LIST_ID,
        body: Body::OpaqueList {
            list_type: *b"btdk",
            data: static_text_dict(),
        },
        pad: None,
    };
    let btds = static_list(b"btds", vec![btdk]);
    let text_group = static_list(b"tdgp", vec![static_tdmn("ADBE Text Document"), btds]);
    let fnam = Chunk {
        id: *b"fnam",
        body: Body::Chunks(vec![static_data(b"Utf8", b"Fill".to_vec())]),
        pad: None,
    };
    let sspc = static_list(
        b"sspc",
        vec![
            fnam,
            static_list(b"parT", vec![]),
            static_list(
                b"tdgp",
                vec![static_data(b"tdsb", 1u32.to_be_bytes().to_vec())],
            ),
        ],
    );
    let parade = static_tdgp(vec![("ADBE Fill", sspc)], vec![]);
    let root = static_tdgp(
        vec![
            ("ADBE Transform Group", static_tdgp(vec![], vec![])),
            ("ADBE Opacity", static_prop(&[50.0], Some("loopOut()"))),
            ("ADBE Root Vectors Group", vectors),
            ("ADBE Text Properties", text_group),
            ("ADBE Effect Parade", parade),
        ],
        vec![],
    );
    let layer = static_list(
        b"Layr",
        vec![
            static_data(b"Utf8", b"Layer".to_vec()),
            static_data(b"ldta", ldta),
            root,
        ],
    );
    let comp = static_list(
        b"Item",
        vec![
            static_data(b"Utf8", b"Main".to_vec()),
            static_data(b"idta", idta),
            static_data(b"cdta", cdta),
            layer,
        ],
    );
    let mut nhed = vec![0u8; 16];
    nhed[14] = 2;
    let file = AepFile {
        chunks: vec![static_data(b"nhed", nhed), static_list(b"Fold", vec![comp])],
        trailer: Vec::new(),
    };
    osb_ae::AeDocument::from_file(file)
        .write_aep()
        .expect("static document")
}

#[test]
fn enriches_live_rows_from_a_static_project_and_keeps_live_values() {
    let bytes = static_enrichment_bytes();
    let snapshot: AeLiveSnapshot = serde_json::from_value(serde_json::json!({
        "sourceChecksum": "abc",
        "compositions": [{ "id": 1, "name": "Main", "comp_id": 7 }],
        "layers": [{
            "id": 10, "comp_id": 1, "layer_index": 1, "name": "Layer",
            "layer_type": "Image", "start_ms": 0.0, "end_ms": 1000.0
        }],
        "keyframes": [{
            "id": 1, "layer_id": 10, "property": "opacity", "key_index": 0,
            "time_ms": 0.0, "value_num": 0.25
        }]
    }))
    .unwrap();
    let enrichment = AeLiveEnrichment {
        bytes: bytes.clone(),
        checksum: Some("abc".to_string()),
        ..AeLiveEnrichment::default()
    };
    let project = AeProject::from_live_enriched(&snapshot, &AeParseOptions::default(), &enrichment);
    let comp = &project.items[0];
    assert_eq!(comp.ae_item_id, Some(7));
    assert_eq!(comp.width, 640);
    assert_eq!(comp.height, 480);
    assert_eq!(comp.time_scale, Some(30000));
    assert_eq!(comp.frame_duration, Some(1001));
    assert!((comp.frame_rate - 30000.0 / 1001.0).abs() < 1e-9);
    assert!(comp.motion_blur);
    assert_eq!(comp.background_color.as_deref(), Some("#0a141e"));
    let layer = &comp.layers[0];
    assert_eq!(layer.ae_layer_id, Some(5));
    assert_eq!(layer.source_ae_item_id, Some(8));
    assert_eq!(layer.stretch, Some(100.0));
    assert_eq!(layer.quality.as_deref(), Some("best"));
    assert_eq!(layer.blending_mode, "Add");
    assert!(layer.additive && layer.motion_blur && layer.three_d && layer.effects_enabled);
    assert_eq!(layer.label, Some(5));
    assert_eq!(layer.matte.as_ref().unwrap().mode, "alpha");
    assert_eq!(layer.matte.as_ref().unwrap().ae_layer_id, Some(99));
    // Live keyframes are untouched.
    assert_eq!(layer.channels.len(), 1);
    assert_eq!(layer.channels[0].keyframes[0].value, 0.25);
    // Structural metadata missing from the live rows is merged.
    assert_eq!(layer.expressions.len(), 1);
    assert_eq!(layer.expressions[0].source, "loopOut()");
    assert!(layer.expressions[0].enabled);
    assert_eq!(layer.shapes.len(), 1);
    assert_eq!(layer.shapes[0].shape_type, "rect");
    assert_eq!(layer.shapes[0].fill_color.as_deref(), Some("#ff8000"));
    assert!((layer.shapes[0].fill_opacity.unwrap() - 50.0).abs() < 1e-9);
    let text = layer.text.as_ref().expect("box text");
    assert_eq!(text.input, "Hello");
    assert_eq!(text.fonts, vec!["MyriadPro-Regular".to_string()]);
    assert_eq!(text.style_runs[0].length, 6);
    assert_eq!(text.style_runs[0].fill_color.as_deref(), Some("#8040bf"));
    assert!(text.box_frame.is_some());
    assert_eq!(layer.effects.len(), 1);
    assert_eq!(layer.effects[0].match_name, "ADBE Fill");
    assert_eq!(layer.effects[0].display_name.as_deref(), Some("Fill"));
    assert!(project
        .diagnostics
        .iter()
        .any(|diagnostic| diagnostic.kind == "merged-layer-metadata"));

    // A mismatching checksum trips the stale guard and merges nothing.
    let stale = AeLiveEnrichment {
        bytes,
        checksum: Some("other".to_string()),
        ..AeLiveEnrichment::default()
    };
    let stale_project =
        AeProject::from_live_enriched(&snapshot, &AeParseOptions::default(), &stale);
    let stale_layer = &stale_project.items[0].layers[0];
    assert!(stale_layer.ae_layer_id.is_none());
    assert!(stale_layer.shapes.is_empty());
    assert!(stale_project
        .diagnostics
        .iter()
        .any(|diagnostic| diagnostic.kind == "stale-static-source"));
}
