use super::*;

#[test]
fn converts_a_generic_sprite_to_a_2d_sprite_node() {
    let value = serde_json::json!({
        "texturePath": "sb/dot.png",
        "origin": "Centre",
        "position": { "x": 10, "y": 20 },
        "opacity": 0.5,
        "commands": [{
            "kind": "move",
            "startTime": 0,
            "endTime": 100,
            "easing": "OutQuad",
            "start": { "kind": "vector2", "value": { "x": 10, "y": 20 } },
            "end": { "kind": "vector2", "value": { "x": 110, "y": 20 } }
        }]
    });
    let child: Node2dChild = serde_json::from_value(value).unwrap();
    let node = convert_node2d_child(child);
    assert_eq!(node.index, 0);
    let sprite = node.sprite.unwrap();
    assert_eq!(sprite.texture_path, "sb/dot.png");
    assert_eq!(sprite.origin, OsbOrigin::Centre);
    let transform = node.transform.unwrap();
    let position = transform.position.unwrap();
    assert_eq!(position.keys.len(), 2);
    assert_eq!(position.keys[0].value, vec![10.0, 20.0]);
    assert_eq!(position.keys[0].easing, Some(OsbEasing::OutQuad));
    assert_eq!(position.keys[1].value, vec![110.0, 20.0]);
    assert_eq!(transform.opacity.unwrap().keys[0].value, vec![0.5]);
    assert!(sprite.commands.is_empty());
}

#[test]
fn converts_a_generic_sprite_to_a_3d_sprite_node() {
    let value = serde_json::json!({
        "texturePath": "sb/f.png",
        "origin": "BottomCentre",
        "position": { "x": 10, "y": 20 },
        "scale": { "x": 2, "y": 3 },
        "rotation": 0.5,
        "additive": true,
        "animation": { "frames": 3, "frameDelay": 40, "loopType": "LoopForever" },
        "commands": [{
            "kind": "fade",
            "startTime": 0,
            "endTime": 100,
            "easing": "None",
            "start": { "kind": "scalar", "value": 1 },
            "end": { "kind": "scalar", "value": 0 }
        }]
    });
    let child: Node3dChild = serde_json::from_value(value).unwrap();
    let node = convert_node3d_child(child);
    assert_eq!(node.kind, Some(Node3dKind::Sprite));
    assert_eq!(node.sprite, "sb/f.png");
    assert_eq!(node.origin, Some(OsbOrigin::BottomCentre.osb_id()));
    assert_eq!(node.additive, Some(true));
    assert_eq!(node.rotation_mode, Some(crate::object3d::LegacyAxis::Fixed));
    assert_eq!(node.use_distance_fade, Some(false));
    assert_eq!(node.position[0].value, [10.0, 20.0, 0.0]);
    assert_eq!(node.sprite_scale[0].value, [2.0, 3.0]);
    assert_eq!(node.sprite_rotation[0].value, 0.5);
    assert_eq!(node.opacity.len(), 2);
    assert_eq!(node.opacity[1].value, 0.0);
    assert_eq!(node.frames, vec!["sb/f0.png", "sb/f1.png", "sb/f2.png"]);
    assert_eq!(node.frame_delay, Some(40.0));
}

#[test]
fn converts_a_storyboard_layer_to_group_nodes_with_children() {
    let layer = StoryboardLayer {
        index: 4,
        identifier: "Group".to_string(),
        osb_layer: OsbLayer::Overlay,
        reverse_depth: true,
        effects: Vec::new(),
        sprites: vec![
            StoryboardSprite {
                index: 0,
                name: "first".to_string(),
                texture_path: "sb/first.png".to_string(),
                origin: OsbOrigin::Centre,
                initial: crate::model::SpriteState {
                    anchor: Vector2::ZERO,
                    position: Vector2::ZERO,
                    scale: Vector2::ONE,
                    rotation: 0.0,
                    opacity: 1.0,
                    color: Color4::WHITE,
                    additive: false,
                    flip_h: false,
                    flip_v: false,
                },
                exclude: false,
                command_split_threshold: 0.0,
                animation: None,
                commands: Vec::new(),
                loops: Vec::new(),
                triggers: Vec::new(),
                effects: Vec::new(),
            },
            StoryboardSprite {
                index: 1,
                name: "second".to_string(),
                texture_path: "sb/second.png".to_string(),
                origin: OsbOrigin::Centre,
                initial: crate::model::SpriteState {
                    anchor: Vector2::ZERO,
                    position: Vector2::ZERO,
                    scale: Vector2::ONE,
                    rotation: 0.0,
                    opacity: 1.0,
                    color: Color4::WHITE,
                    additive: false,
                    flip_h: false,
                    flip_v: false,
                },
                exclude: false,
                command_split_threshold: 0.0,
                animation: None,
                commands: Vec::new(),
                loops: Vec::new(),
                triggers: Vec::new(),
                effects: Vec::new(),
            },
        ],
        samples: Vec::new(),
    };
    let node = layer_to_node2d(&layer);
    assert_eq!(node.name.as_deref(), Some("Group"));
    assert_eq!(node.layer, Some(OsbLayer::Overlay));
    assert_eq!(node.children.len(), 2);
    assert_eq!(node.children[0].index, 0);
    assert_eq!(node.children[1].index, 1);
    assert_eq!(
        node.children[0].sprite.as_ref().unwrap().texture_path,
        "sb/second.png"
    );
    assert_eq!(
        node.children[1].sprite.as_ref().unwrap().texture_path,
        "sb/first.png"
    );

    let node3d = layer_to_node3d(&layer);
    assert_eq!(node3d.kind, Some(Node3dKind::Group));
    assert_eq!(node3d.layer, Some(OsbLayer::Overlay));
    assert_eq!(node3d.children_inherit_layer, Some(true));
    assert_eq!(node3d.children.len(), 2);
    assert_eq!(node3d.children[0].sprite, "sb/second.png");
}

#[test]
fn flattens_loop_and_trigger_commands_into_node_channels() {
    let value = serde_json::json!({
        "texturePath": "sb/dot.png",
        "origin": "Centre",
        "loops": [{
            "startTime": 0,
            "endTime": 200,
            "loopType": "LoopOnce",
            "count": 2,
            "commands": [{
                "kind": "move",
                "startTime": 0,
                "endTime": 100,
                "easing": "None",
                "start": { "kind": "vector2", "value": { "x": 0, "y": 0 } },
                "end": { "kind": "vector2", "value": { "x": 100, "y": 0 } }
            }]
        }],
        "triggers": [{
            "name": "Hit",
            "startTime": 0,
            "endTime": 50,
            "group": 0,
            "commands": [{
                "kind": "fade",
                "startTime": 0,
                "endTime": 50,
                "easing": "None",
                "start": { "kind": "scalar", "value": 0 },
                "end": { "kind": "scalar", "value": 1 }
            }]
        }]
    });
    let child: Node2dChild = serde_json::from_value(value).unwrap();
    let node = convert_node2d_child(child);
    let transform = node.transform.unwrap();
    let position = transform.position.unwrap();
    assert_eq!(position.keys.len(), 3);
    assert_eq!(position.keys[1].time, 100.0);
    assert_eq!(position.keys[2].time, 200.0);
    assert_eq!(transform.opacity.unwrap().keys.len(), 2);
}
