use super::*;
use serde_json::json;

fn run(op: fn(&Value) -> String, value: Value) -> Value {
    serde_json::from_str(&op(&value)).unwrap()
}

fn osu(version: &str, beat_ms: i32) -> ApiBeatmap {
    let text = format!(
        "osu file format v14\n\n[General]\nAudioFilename: audio.mp3\n[Metadata]\nTitle:Song\nArtist:Artist\nCreator:Mapper\nVersion:{version}\n[Difficulty]\nHPDrainRate:5\nCircleSize:4\nOverallDifficulty:6\nApproachRate:8\nSliderMultiplier:1.4\nSliderTickRate:1\n[TimingPoints]\n0,{beat_ms},4,1,1,100,1,0\n[HitObjects]\n256,192,1000,1,0,0:0:0:0:\n"
    );
    let beatmap = osb_runtime::mapset::parse_osu(&text).unwrap();
    ApiBeatmap::from(&beatmap)
}

#[test]
fn world_normalizes_hosted_node_and_camera_child_indexes() {
    let created: Value = serde_json::from_str(&world_create_with(
        &json!({
            "children": [
                { "index": 9, "name": "a", "children": [{ "index": 9, "name": "nested" }] },
                { "index": 4, "name": "b" }
            ]
        }),
        Some(DimensionKind::TwoD),
    ))
    .unwrap();
    assert_eq!(created["children"][0]["index"], 0);
    assert_eq!(created["children"][0]["children"][0]["index"], 0);
    assert_eq!(created["children"][1]["index"], 1);
    assert_eq!(created["scenes"][0]["scene2d"]["root"]["index"], 0);

    let with_camera = run(
        world_add_camera,
        json!({
            "world": created,
            "camera": {
                "camera2d": {
                    "children": [{ "index": 5, "name": "cam-child" }]
                }
            }
        }),
    );
    assert_eq!(
        with_camera["cameras"][0]["camera2d"]["children"][0]["index"],
        0
    );
}

#[test]
fn world_space_only_exposes_scale_size_identity_and_matrix() {
    let created = run(world_create, json!({ "name": "main" }));
    assert!(created["space"].is_object());
    let space = run(world_space, json!({ "world": created }));
    let keys: Vec<&str> = space
        .as_object()
        .unwrap()
        .keys()
        .map(String::as_str)
        .collect();
    assert_eq!(keys, vec!["identity", "matrix", "scale", "size"]);
    let scale = space["scale"].as_f64().unwrap();
    assert!((10.0..=50.0).contains(&scale), "scale = {scale}");
    assert!(space["size"]["x"].as_f64().unwrap() >= 854.0 * 10.0);
    assert_eq!(
        space["identity"],
        json!({ "m": [
            1.0, 0.0, 0.0, 0.0,
            0.0, 1.0, 0.0, 0.0,
            0.0, 0.0, 1.0, 0.0,
            0.0, 0.0, 0.0, 1.0
        ]})
    );
    assert_eq!(
        space["matrix"],
        json!({ "m": [
            scale, 0.0, 0.0, 0.0,
            0.0, scale, 0.0, 0.0,
            0.0, 0.0, scale, 0.0,
            0.0, 0.0, 0.0, 1.0
        ]})
    );
}

#[test]
fn camera_sampling_uses_camera_parameters_not_world_space() {
    let camera = json!({
        "position": [{ "time": 0, "value": [0, 0, 5] }],
        "dofFocus": [{ "time": 0, "value": 5.0 }],
        "dofRange": [{ "time": 0, "value": 2.0 }],
        "dofMaxBlur": [{ "time": 0, "value": 8.0 }]
    });
    let sharp = run(
        camera3d_dof_at,
        json!({ "camera": camera, "distance": 5.0 }),
    );
    assert_eq!(sharp["opacity"], 1.0);
    assert_eq!(sharp["blurPx"], 0.0);
    let blurred = run(
        camera3d_dof_at,
        json!({ "camera": camera, "distance": 9.0 }),
    );
    assert_eq!(blurred["opacity"], 0.0);
    assert_eq!(blurred["blurPx"], 8.0);

    let near = run(
        camera3d_lod_at,
        json!({ "camera": camera, "distance": 0.0 }),
    );
    let far = run(
        camera3d_lod_at,
        json!({ "camera": camera, "distance": 10_000.0 }),
    );
    assert!(far["level"].as_u64().unwrap() > near["level"].as_u64().unwrap());
    assert!(far["detailScale"].as_f64().unwrap() < near["detailScale"].as_f64().unwrap());
}

#[test]
fn camera2d_sampling_stays_available_without_world_space() {
    let camera = json!({ "position": { "keys": [{ "time": 0, "value": [0, 0] }] } });
    let dof = run(
        camera2d_dof_at,
        json!({ "camera": camera, "distance": 50.0 }),
    );
    assert_eq!(dof["opacity"], 1.0);
    assert_eq!(dof["blurPx"], 0.0);
    let lod = run(
        camera2d_lod_at,
        json!({ "camera": camera, "distance": 50.0 }),
    );
    assert_eq!(lod["level"].as_u64().unwrap(), 4);
}

#[test]
fn active_camera_is_the_active_command_camera_with_largest_index() {
    let animated_camera = |index: i64, name: &str, start: f64, end: f64| {
        json!({
            "camera2d": {
                "name": name,
                "index": index,
                "position": { "keys": [
                    { "time": start, "value": [0, 0] },
                    { "time": end, "value": [100, 0] }
                ]}
            }
        })
    };
    let world = json!({
        "cameras": [
            animated_camera(2, "low", 0.0, 100.0),
            animated_camera(9, "high", 0.0, 100.0),
            animated_camera(20, "inactive-window", 500.0, 600.0),
            { "camera2d": { "name": "static", "index": 50, "position": { "keys": [{ "time": 0, "value": [0, 0] }] } } }
        ]
    });
    let active = run(world_active_camera, json!({ "world": world, "time": 50 }));
    assert_eq!(active["found"], true);
    assert_eq!(active["name"], "high");
    assert_eq!(active["index"], 9);
    assert_eq!(active["position"], 1);
}

#[test]
fn active_scene_uses_the_same_largest_index_rule() {
    let scene = |index: i64, name: &str| {
        json!({
            "scene2d": {
                "name": name,
                "index": index,
                "root": {
                    "transform": {
                        "position": { "keys": [
                            { "time": 0, "value": [0, 0] },
                            { "time": 100, "value": [50, 0] }
                        ]}
                    }
                }
            }
        })
    };
    let world = json!({
        "scenes": [scene(1, "first"), scene(6, "second"), scene(3, "third")]
    });
    let active = run(world_active_scene, json!({ "world": world, "time": 50 }));
    assert_eq!(active["found"], true);
    assert_eq!(active["name"], "second");
    assert_eq!(active["index"], 6);
    assert_eq!(active["dimension"], "2d");
}

#[test]
fn timeline_context_switches_mapsets_and_difficulties_and_exposes_active_beatmap() {
    let timeline = run(timeline_create, json!({ "name": "speed" }));
    let easy = osu("Easy", 500);
    let hard = osu("Hard", 400);
    let timeline = run(
        timeline_assign_mapset,
        json!({
            "timeline": timeline,
            "mapset": { "name": "set-a", "beatmaps": [easy, hard] }
        }),
    );
    let set_b = run(
        timeline_assign_mapset,
        json!({
            "timeline": timeline,
            "mapset": { "name": "set-b", "beatmaps": [osu("Insane", 300)] },
            "select": false
        }),
    );
    assert_eq!(set_b["activeMapset"], "set-a");
    let selected = run(
        timeline_select_difficulty,
        json!({ "timeline": set_b, "difficulty": "Hard" }),
    );
    assert_eq!(selected["activeDifficulty"], "Hard");
    let active = run(timeline_active_beatmap_op, json!({ "timeline": selected }));
    assert_eq!(active["beatmap"]["version"], "Hard");
    let info = run(
        timeline_context_info_op,
        json!({ "timeline": selected, "time": 0 }),
    );
    assert_eq!(info["activeDifficulty"], "Hard");
    assert!((info["bpm"].as_f64().unwrap() - 150.0).abs() < 1e-6);
    let switched = run(
        timeline_select_difficulty,
        json!({ "timeline": selected, "difficulty": "Easy" }),
    );
    let info = run(
        timeline_context_info_op,
        json!({ "timeline": switched, "time": 0 }),
    );
    assert!((info["bpm"].as_f64().unwrap() - 120.0).abs() < 1e-6);
    assert_eq!(info["difficultyCount"], 2);
}

#[test]
fn timeline_hosts_scenes_and_world_hosts_timelines() {
    let timeline = run(timeline_create, json!({ "name": "tl" }));
    let timeline = run(
        timeline_add_scene,
        json!({ "timeline": timeline, "scene": { "scene2d": { "name": "hosted" } } }),
    );
    assert_eq!(timeline["scenes"].as_array().unwrap().len(), 1);
    assert!(timeline.get("cameras").is_none());
    let world = run(
        world_add_timeline,
        json!({ "world": { "space": {} }, "timeline": timeline }),
    );
    assert_eq!(world["timelines"].as_array().unwrap().len(), 1);
}

#[test]
fn world_bake_selects_active_camera_and_scene() {
    let world = json!({
        "space": {},
        "scenes": [{
            "scene2d": {
                "name": "main",
                "index": 1,
                "root": { "children": [{ "sprite": { "texturePath": "sb/dot.png", "origin": "Centre" } }] }
            }
        }],
        "cameras": [
            { "camera2d": { "name": "low", "index": 1, "position": { "keys": [{ "time": 0, "value": [0, 0] }, { "time": 100, "value": [0, 0] }] }, "zoom": { "keys": [{ "time": 0, "value": [1, 1] }, { "time": 100, "value": [1, 1] }] } } },
            { "camera2d": { "name": "high", "index": 5, "position": { "keys": [{ "time": 0, "value": [0, 0] }, { "time": 100, "value": [100, 0] }] }, "zoom": { "keys": [{ "time": 0, "value": [2, 2] }, { "time": 100, "value": [2, 2] }] } } }
        ],
        "options": { "startTime": 0, "endTime": 100 }
    });
    let baked = run(
        world_generate,
        json!({ "world": world, "options": { "startTime": 0, "endTime": 100 } }),
    );
    assert!(baked["layers"].is_array(), "baked = {baked}");
    let output = baked.to_string();
    assert!(output.contains("sb/dot.png"), "output = {output}");
}

#[test]
fn world_generate_applies_request_bake_options_to_scene3d() {
    let world = json!({
        "space": {},
        "scenes": [{
            "scene3d": {
                "nodes": [{
                    "kind": "sprite",
                    "sprite": "sb/dot.png",
                    "origin": 4,
                    "layer": "Background",
                    "position": [
                        { "time": 0, "value": [0, 0, 0] },
                        { "time": 1000, "value": [100, 0, 0] }
                    ],
                    "opacity": [
                        { "time": 0, "value": 0 },
                        { "time": 1000, "value": 1 }
                    ]
                }]
            }
        }],
        "cameras": [{ "camera3d": { "position": [{ "time": 0, "value": [0, 0, 500] }] } }]
    });
    let baked = run(
        world_generate,
        json!({
            "world": world,
            "options": {
                "startTime": 0,
                "endTime": 500,
                "timeStep": 250,
                "adaptiveSampling": false,
                "tolerance2d": 0.01,
                "tolerance1d": 0.001
            }
        }),
    );
    let commands: Vec<&Value> = baked["layers"]
        .as_array()
        .unwrap()
        .iter()
        .flat_map(|layer| layer["sprites"].as_array().unwrap())
        .flat_map(|sprite| sprite["commands"].as_array().unwrap())
        .collect();
    assert!(!commands.is_empty(), "{baked}");
    for command in commands {
        let end = command["endTime"].as_f64().unwrap();
        assert!(end <= 500.0 + 1e-6, "{command} in {baked}");
    }
}

#[test]
fn world_space_explicit_size_is_unbounded_and_scale_is_clamped() {
    let huge = run(
        world_create,
        json!({
            "space": { "size": { "x": 1_000_000.0, "y": 2_000_000.0, "z": 3_000_000.0 } }
        }),
    );
    let space = run(world_space, json!({ "world": huge }));
    assert_eq!(space["size"]["x"].as_f64(), Some(1_000_000.0));
    assert_eq!(space["size"]["y"].as_f64(), Some(2_000_000.0));
    assert_eq!(space["size"]["z"].as_f64(), Some(3_000_000.0));
    assert_eq!(space["scale"].as_f64(), Some(20.0));

    let clamped = run(world_create, json!({ "space": { "scale": 500.0 } }));
    let clamped_space = run(world_space, json!({ "world": clamped }));
    assert_eq!(clamped_space["scale"].as_f64(), Some(50.0));

    let custom_matrix = json!({
        "m": [
            2.0, 0.0, 0.0, 0.0,
            0.0, 2.0, 0.0, 0.0,
            0.0, 0.0, 2.0, 0.0,
            0.0, 0.0, 0.0, 1.0
        ]
    });
    let custom = run(
        world_create,
        json!({
            "space": {
                "identity": custom_matrix,
                "matrix": custom_matrix
            }
        }),
    );
    let custom_space = run(world_space, json!({ "world": custom }));
    assert_eq!(custom_space["identity"], custom_matrix);
    assert_eq!(custom_space["matrix"], custom_matrix);
}

#[test]
fn world_space_ignores_camera_clip_fields() {
    let world = json!({
        "space": { "scale": 20.0 },
        "cameras": [{
            "camera3d": {
                "position": [{ "time": 0, "value": [0, 0, 5] }],
                "nearClip": [{ "time": 0, "value": 0.1 }],
                "farClip": [{ "time": 0, "value": 1_000_000.0 }]
            }
        }]
    });
    let space = run(world_space, json!({ "world": world }));
    assert!(space.get("nearClip").is_none());
    assert!(space.get("farClip").is_none());
    assert_eq!(space["scale"], 20.0);
}

#[test]
fn world_node_transform_transforms_elements_but_not_world_space() {
    let sprite_world = |x: f64| {
        json!({
            "position": [{ "time": 0.0, "value": [x, 0.0, 0.0] }],
            "scenes": [{
                "scene2d": {
                    "root": { "children": [{ "sprite": { "texturePath": "sb/dot.png", "origin": "Centre" } }] }
                }
            }],
            "options": { "startTime": 0, "endTime": 0 }
        })
    };
    let at_origin = run(
        world_generate,
        json!({ "world": sprite_world(0.0), "options": { "startTime": 0, "endTime": 0 } }),
    );
    let translated = run(
        world_generate,
        json!({ "world": sprite_world(100.0), "options": { "startTime": 0, "endTime": 0 } }),
    );
    let x = |baked: &Value| {
        baked["layers"][0]["sprites"][0]["commands"]
            .as_array()
            .unwrap()
            .iter()
            .find(|command| command["kind"] == "move")
            .unwrap()["start"]["value"]["x"]
            .as_f64()
            .unwrap()
    };
    assert!((x(&translated) - x(&at_origin) - 100.0).abs() < 1e-6);

    let world = sprite_world(100.0);
    let space = run(world_space, json!({ "world": world }));
    assert_eq!(space["size"]["x"].as_f64().unwrap(), 854.0 * 20.0);
    assert_eq!(space["scale"].as_f64().unwrap(), 20.0);

    // World children are elements in the world too and inherit the world
    // node transform; a hosted camera is supplied only by the world.
    let child_world = |x: f64| {
        json!({
            "position": [{ "time": 0.0, "value": [x, 0.0, 0.0] }],
            "cameras": [{
                "camera3d": { "position": [{ "time": 0.0, "value": [0.0, 0.0, 5.0] }] }
            }],
            "children": [{ "sprite": "sb/3d.png", "origin": 4 }]
        })
    };
    let child_origin = run(
        world_generate,
        json!({ "world": child_world(0.0), "options": { "startTime": 0, "endTime": 0 } }),
    );
    let child_translated = run(
        world_generate,
        json!({ "world": child_world(100.0), "options": { "startTime": 0, "endTime": 0 } }),
    );
    assert_eq!(
        child_origin["layers"]
            .as_array()
            .unwrap()
            .iter()
            .map(|layer| layer["sprites"].as_array().unwrap().len())
            .sum::<usize>(),
        1
    );
    let move_x = |baked: &Value| {
        baked["layers"]
            .as_array()
            .unwrap()
            .iter()
            .flat_map(|layer| layer["sprites"].as_array().unwrap())
            .flat_map(|sprite| sprite["commands"].as_array().unwrap())
            .find(|command| command["kind"] == "move")
            .unwrap()["start"]["value"]["x"]
            .as_f64()
            .unwrap()
    };
    assert!((move_x(&child_translated) - move_x(&child_origin)).abs() > 1.0);
}
