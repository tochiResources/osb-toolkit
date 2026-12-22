use super::*;

fn run(name: &str, input: Value) -> Value {
    let request = json!({ "name": name, "input": input });
    serde_json::from_str(&helper(&request)).unwrap()
}

fn channel(keys: Value) -> Value {
    json!({ "keys": keys })
}

#[test]
fn keyframe_helpers_work_for_2d_and_3d_channels() {
    // 2D channel (no Z): Z is optional.
    let value = run(
        "keyframe.scaleKeyframes",
        json!({
            "channel": channel(json!([
                { "time": 0.0, "value": [1.0, 2.0] },
                { "time": 100.0, "value": [3.0, 4.0] }
            ])),
            "factor": 2.0
        }),
    );
    assert_eq!(value["value"]["keys"][1]["value"][0], 6.0);
    assert_eq!(value["value"]["keys"][1]["value"][1], 8.0);

    // 3D channel.
    let value = run(
        "keyframe.offsetKeyframes",
        json!({
            "channel": channel(json!([{ "time": 0.0, "value": [1.0, 2.0, 3.0] }])),
            "delta": 1.0
        }),
    );
    assert_eq!(value["value"]["keys"][0]["value"][2], 4.0);
}

#[test]
fn keyframe_helpers_bridge_2d_command_channels() {
    let commands = json!([
        { "kind": "fade", "startTime": 0.0, "endTime": 100.0, "easing": "None",
          "start": { "kind": "scalar", "value": 0.0 }, "end": { "kind": "scalar", "value": 1.0 } },
        { "kind": "fade", "startTime": 100.0, "endTime": 200.0, "easing": "None",
          "start": { "kind": "scalar", "value": 1.0 }, "end": { "kind": "scalar", "value": 0.0 } }
    ]);
    // Flatten the Fade command channel to a constant (mean = 0.5).
    let value = run(
        "keyframe.flatten",
        json!({ "commands": commands, "kind": "fade", "mode": "mean" }),
    );
    let result = value["value"].as_array().unwrap();
    // A single command spanning [0, 200] with value 0.5.
    assert_eq!(result.len(), 1);
    assert_eq!(result[0]["kind"], "fade");
    assert_eq!(result[0]["startTime"], 0.0);
    assert_eq!(result[0]["endTime"], 200.0);
}

#[test]
fn scene3d_and_origin_helpers() {
    let orbit = run("scene3d.orbit", json!({ "radius": 10.0, "count": 5 }));
    assert_eq!(orbit["value"]["keys"].as_array().unwrap().len(), 5);

    let origin = run(
        "origin.getOriginVector",
        json!({ "origin": "Centre", "width": 100.0, "height": 100.0 }),
    );
    assert_eq!(origin["value"]["x"], 50.0);

    let resolved = run(
        "origin.resolveAnchor",
        json!({ "origin": "Centre", "anchor": { "x": 10.0, "y": -5.0 }, "width": 100.0, "height": 100.0 }),
    );
    assert_eq!(resolved["value"]["x"], 60.0);
    assert_eq!(resolved["value"]["y"], 45.0);
}

#[test]
fn command_helpers_and_legacy_names() {
    let commands = json!([
        { "kind": "fade", "startTime": 0.0, "endTime": 100.0, "easing": "None",
          "start": { "kind": "scalar", "value": 0.0 }, "end": { "kind": "scalar", "value": 1.0 } }
    ]);
    // Legacy unprefixed name resolves to command.*.
    let value = run(
        "shiftCommands",
        json!({ "commands": commands, "delta": 50.0 }),
    );
    assert_eq!(value["value"][0]["startTime"], 50.0);
}

#[test]
fn rejects_unknown_helpers() {
    assert!(run("keyframe.nope", json!({})).get("error").is_some());
    assert!(run("nope.thing", json!({})).get("error").is_some());
}

#[test]
fn color_helpers_cover_spaces_and_gradients() {
    // A CSS-style lighten in HSL.
    let lightened = run(
        "color.apply",
        json!({ "color": { "r": 0.5, "g": 0.5, "b": 0.5, "a": 1.0 }, "op": "lighten", "amount": 0.25 }),
    );
    assert!((lightened["value"]["r"].as_f64().unwrap() - 0.75).abs() < 1e-6);

    // Offset in HSB (brightness +0.2).
    let offset = run(
        "color.offset",
        json!({ "color": { "r": 0.2, "g": 0.2, "b": 0.2, "a": 1.0 }, "space": "hsb", "delta": [0.0, 0.0, 0.2, 0.0] }),
    );
    assert!(offset["value"]["r"].as_f64().unwrap() > 0.3);

    // A color command channel flattens through the shared keyframe helper.
    let commands = json!([
        { "kind": "color", "startTime": 0.0, "endTime": 100.0, "easing": "None",
          "start": { "kind": "color", "value": { "r": 0.0, "g": 0.0, "b": 0.0, "a": 1.0 } },
          "end": { "kind": "color", "value": { "r": 1.0, "g": 1.0, "b": 1.0, "a": 1.0 } } }
    ]);
    let flattened = run(
        "keyframe.flatten",
        json!({ "commands": commands, "kind": "color", "mode": "mean" }),
    );
    let mean = flattened["value"][0]["start"]["value"]["r"]
        .as_f64()
        .unwrap();
    assert!((mean - 0.5).abs() < 1e-6, "mean = {mean}");

    // A gradient channel has 4-component keys.
    let gradient = run(
        "color.gradientChannel",
        json!({ "stops": [
            { "offset": 0.0, "color": { "r": 0.0, "g": 0.0, "b": 0.0, "a": 1.0 } },
            { "offset": 1.0, "color": { "r": 1.0, "g": 1.0, "b": 1.0, "a": 1.0 } }
        ], "count": 5, "start": 0.0, "end": 100.0 }),
    );
    assert_eq!(gradient["value"]["keys"].as_array().unwrap().len(), 5);
    assert_eq!(
        gradient["value"]["keys"][2]["value"]
            .as_array()
            .unwrap()
            .len(),
        4
    );
}

#[test]
fn easing_and_timeline_helpers() {
    // InQuad at 0.5 is 0.25; amplifying about linear gives 0.5 + (0.25-0.5)*2.
    let value = run(
        "easing.amplifyEasing",
        json!({ "easing": "InQuad", "t": 0.5, "amount": 2.0 }),
    );
    assert!(value["value"].as_f64().unwrap().abs() < 1e-6);
    let samples = run(
        "easing.sampleEasing",
        json!({ "easing": "OutQuad", "count": 5 }),
    );
    assert_eq!(samples["value"].as_array().unwrap().len(), 5);

    let timeline = json!({ "clips": [
        { "start": 0.0, "channel": { "keys": [
            { "time": 0.0, "value": [0.0] }, { "time": 100.0, "value": [1.0] } ] } },
        { "start": 200.0, "channel": { "keys": [
            { "time": 0.0, "value": [0.0] }, { "time": 100.0, "value": [1.0] } ] } }
    ] });
    let duration = run("timeline.durationOf", json!({ "timeline": timeline }));
    assert_eq!(duration["value"], 300.0);
    let flushed = run("timeline.flushTimeline", json!({ "timeline": timeline }));
    assert_eq!(
        flushed["value"]["clips"][1]["channel"]["keys"][0]["time"],
        200.0
    );
    let merged = run(
        "timeline.mergeTimelines",
        json!({ "timeline": timeline, "other": timeline }),
    );
    assert_eq!(merged["value"]["clips"].as_array().unwrap().len(), 4);

    let anchor = run(
        "origin.resolveAnchor3d",
        json!({ "origin": "Centre", "anchor": { "x": 10.0, "y": -5.0, "z": 42.0 }, "width": 100.0, "height": 100.0 }),
    );
    assert_eq!(anchor["value"]["z"], 42.0);
}

#[test]
fn timeline_hierarchy_cascades_and_flushes() {
    let child = json!({ "clips": [
        { "start": 100.0, "channel": { "keys": [
            { "time": 0.0, "value": [0.0] }, { "time": 100.0, "value": [1.0] } ] } }
    ] });
    let timeline = json!({
        "clips": [
            { "start": 0.0, "channel": { "keys": [
                { "time": 0.0, "value": [0.0] }, { "time": 100.0, "value": [1.0] } ] } }
        ],
        "children": [ child ]
    });
    // A parent shift moves the nested child too.
    let shifted = run(
        "timeline.shiftTimeline",
        json!({ "timeline": timeline, "delta": 1000.0 }),
    );
    assert_eq!(shifted["value"]["children"][0]["clips"][0]["start"], 1100.0);
    assert_eq!(
        run("timeline.clipCount", json!({ "timeline": timeline }))["value"],
        2
    );
    // Flushing flattens the tree.
    let flushed = run("timeline.flushTimeline", json!({ "timeline": timeline }));
    assert!(flushed["value"]["children"].as_array().unwrap().is_empty());
    assert_eq!(flushed["value"]["clips"].as_array().unwrap().len(), 2);
}

#[test]
fn scene2d_resolves_and_controls_from_the_top() {
    let scene = json!({
        "root": {
            "name": "root",
            "children": [
                {
                    "name": "group",
                    "transform": {
                        "position": { "keys": [
                            { "time": 0.0, "value": [0.0, 0.0] },
                            { "time": 100.0, "value": [0.0, 50.0] } ] }
                    },
                    "children": [
                        {
                            "name": "leaf",
                            "sprite": {
                                "texturePath": "sb/dot.png",
                                "origin": "Centre",
                                "transform": { "position": { "keys": [
                                    { "time": 0.0, "value": [0.0, 0.0] },
                                    { "time": 100.0, "value": [100.0, 0.0] } ] } }
                            }
                        }
                    ]
                }
            ]
        }
    });
    let resolved = run("scene2d.resolve", json!({ "scene": scene }));
    let sprites = resolved["value"].as_array().unwrap();
    assert_eq!(sprites.len(), 1);
    assert_eq!(sprites[0]["texturePath"], "sb/dot.png");
    // The resolved command set includes a move (or split moveX/moveY), a scale
    // (uniform `scale` or per-axis `scaleVec`), rotate, fade and color.
    let kinds: Vec<&str> = sprites[0]["commands"]
        .as_array()
        .unwrap()
        .iter()
        .map(|c| c["kind"].as_str().unwrap())
        .collect();
    assert!(
        kinds.iter().any(|kind| kind.starts_with("move")),
        "{kinds:?}"
    );
    assert!(
        kinds.iter().any(|kind| kind.starts_with("scale")),
        "{kinds:?}"
    );

    // A top-down translate cascades into the nested leaf.
    let moved = run(
        "scene2d.translate",
        json!({ "scene": scene, "delta": [10.0, 20.0] }),
    );
    let resolved = run(
        "scene2d.resolve",
        json!({ "scene": moved["value"].clone() }),
    );
    let move_command = resolved["value"][0]["commands"]
        .as_array()
        .unwrap()
        .iter()
        .find(|c| c["kind"] == "move")
        .unwrap();
    let start = &move_command["start"]["value"];
    assert_eq!(start["x"], 10.0);
    assert_eq!(start["y"], 20.0);
}

#[test]
fn scene2d_sprite_transform_is_applied() {
    let scene = json!({
        "root": {
            "children": [{
                "sprite": {
                    "texturePath": "sb/dot.png",
                    "origin": "Centre",
                    "transform": { "position": { "keys": [
                        { "time": 0.0, "value": [0.0, 0.0] },
                        { "time": 100.0, "value": [100.0, 0.0] } ] } }
                }
            }]
        }
    });
    let resolved = run(
        "scene2d.resolve",
        json!({ "scene": scene, "options": { "startTime": 0, "endTime": 100, "timeStep": 100 } }),
    );
    let move_command = resolved["value"][0]["commands"]
        .as_array()
        .unwrap()
        .iter()
        .find(|command| command["kind"] == "moveX")
        .unwrap();
    // Only x changes, so the bake writes a moveX (plus an instant moveY).
    assert_eq!(move_command["start"]["value"], 0.0);
    assert_eq!(move_command["end"]["value"], 100.0);
}

#[test]
fn scene2d_node_timeline_composes_and_round_trips() {
    // The root's timeline adds +40x in local space on top of its static +10x.
    let scene = json!({
        "root": {
            "transform": { "position": { "keys": [
                { "time": 0.0, "value": [10.0, 0.0] } ] } },
            "timeline": {
                "position": { "clips": [{ "start": 0.0, "channel": { "keys": [
                    { "time": 0.0, "value": [0.0, 0.0] },
                    { "time": 100.0, "value": [40.0, 0.0] } ] } }] }
            },
            "children": [{ "sprite": { "texturePath": "sb/dot.png", "origin": "Centre" } }]
        }
    });
    let resolved = run("scene2d.resolve", json!({ "scene": scene.clone() }));
    let move_command = resolved["value"][0]["commands"]
        .as_array()
        .unwrap()
        .iter()
        .find(|command| command["kind"] == "moveX")
        .unwrap();
    assert_eq!(move_command["start"]["value"], 10.0);
    assert_eq!(move_command["end"]["value"], 50.0);

    // `scene2d.timeline` reads the root's timeline; `setTimeline` replaces it.
    let read = run("scene2d.timeline", json!({ "scene": scene.clone() }));
    assert!(read["value"]["position"]["clips"].is_array());
    let replaced = run(
        "scene2d.setTimeline",
        json!({ "scene": scene, "timeline": {
            "rotation": { "clips": [{ "start": 0.0, "channel": { "keys": [
                { "time": 0.0, "value": [1.0] } ] } }] } } }),
    );
    assert!(replaced["value"]["root"]["timeline"]["rotation"]["clips"].is_array());
    assert!(replaced["value"]["root"]["timeline"]["position"]["clips"]
        .as_array()
        .unwrap()
        .is_empty());
}

#[test]
fn scene2d_and_scene3d_bake_a_storyboard() {
    // A 2D scene bakes to a storyboard with one layer carrying the sprite.
    let scene = json!({
        "root": {
            "children": [{
                "layer": "Foreground",
                "sprite": { "texturePath": "sb/dot.png", "origin": "Centre" }
            }]
        }
    });
    let baked = run("scene2d.bake", json!({ "scene": scene }));
    let layers = baked["value"]["layers"].as_array().unwrap();
    let foreground = layers
        .iter()
        .find(|layer| layer["osbLayer"] == "Foreground")
        .unwrap();
    assert_eq!(foreground["sprites"].as_array().unwrap().len(), 1);

    // A 3D world bakes too.
    let world = json!({
        "nodes": [{ "sprite": "sb/3d.png" }],
        "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
        "options": { "endTime": 0 }
    });
    let baked = run("scene3d.bakeWorld", json!({ "world": world.clone() }));
    assert!(baked["value"]["layers"].is_array(), "{baked}");
    // Its one sprite, at the camera's centre, moves.
    let sprite = baked["value"]["layers"]
        .as_array()
        .unwrap()
        .iter()
        .flat_map(|layer| layer["sprites"].as_array().cloned().unwrap_or_default())
        .find(|sprite| sprite.to_string().contains("sb/3d.png"))
        .expect("the 3D sprite is baked");
    assert!(
        sprite.to_string().contains("\"move\"") || sprite.to_string().contains("\"Move\""),
        "{sprite}"
    );

    // A unified scene bakes 2D + 3D into one storyboard.
    let combined = run(
        "scene3d.bakeScene",
        json!({
            "worlds2d": [scene],
            "worlds3d": [{ "nodes": [{ "sprite": "sb/3d.png" }], "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] } }],
            "options": { "endTime": 0 },
            "options2d": { "startTime": 0, "endTime": 100 }
        }),
    );
    let total: usize = combined["value"]["layers"]
        .as_array()
        .unwrap()
        .iter()
        .map(|layer| layer["sprites"].as_array().map(Vec::len).unwrap_or(0))
        .sum();
    assert_eq!(total, 2);
}

#[test]
fn text_helper_lays_out_glyphs() {
    let value = run(
        "scene3d.text",
        json!({
            "text": "AB A",
            "atlas": {
                "lineHeight": 16,
                "glyphs": {
                    "A": { "sprite": "sb/a.png", "advance": 10, "width": 8, "height": 12 },
                    "B": { "sprite": "sb/b.png", "advance": 9, "width": 8, "height": 12 },
                    " ": { "sprite": "", "advance": 5, "width": 5, "height": 12 }
                }
            }
        }),
    );
    let glyphs = value["value"]["glyphs"].as_array().unwrap();
    assert_eq!(glyphs.len(), 3);
    assert_eq!(glyphs[1]["character"], "B");
    assert_eq!(glyphs[1]["position"][0], 10.0);
}

#[test]
fn look_at_billboard_and_trail_helpers() {
    let look = run(
        "scene3d.lookAt",
        json!({ "eye": [0, 0, 0], "target": [0, 0, 10], "up": [0, 1, 0] }),
    );
    assert_eq!(look["value"], json!([0.0, 0.0, 0.0]));

    let positions = channel(json!([
        { "time": 0.0, "value": [0.0, 0.0, 0.0] },
        { "time": 100.0, "value": [10.0, 0.0, 0.0] }
    ]));
    let look_channel = run(
        "scene3d.lookAtChannel",
        json!({ "positions": positions.clone(), "target": [0, 0, 10] }),
    );
    assert_eq!(look_channel["value"]["keys"].as_array().unwrap().len(), 2);

    let billboard = run(
        "scene3d.billboard",
        json!({ "position": [0, 0, 0], "camera": [0, 0, 5] }),
    );
    assert_eq!(billboard["value"], json!([0.0, 0.0, 0.0]));

    let billboard_channel = run(
        "scene3d.billboardChannel",
        json!({
            "positions": positions.clone(),
            "camera": channel(json!([
                { "time": 0.0, "value": [0.0, 0.0, 5.0] },
                { "time": 100.0, "value": [10.0, 0.0, 5.0] }
            ]))
        }),
    );
    assert_eq!(
        billboard_channel["value"]["keys"].as_array().unwrap().len(),
        2
    );

    let trail = run(
        "scene3d.trail",
        json!({ "channel": positions, "count": 3, "spacing": 100 }),
    );
    let trails = trail["value"].as_array().unwrap();
    assert_eq!(trails.len(), 3);
    assert_eq!(trails[2]["keys"][0]["time"], 200.0);
}

#[test]
fn scene3d_easing_and_retime_walk_the_whole_scene() {
    let scene = json!({
        "nodes": [{
            "sprite": "sb/dot.png",
            "position": [
                { "time": 0, "value": [0, 0, 0] },
                { "time": 100, "value": [100, 0, 0] }
            ],
            "children": [{
                "sprite": "sb/child.png",
                "zDepth": [
                    { "time": 0, "value": 0 },
                    { "time": 100, "value": 10 }
                ]
            }]
        }],
        "camera": {
            "position": [
                { "time": 0, "value": [0, 0, 5] },
                { "time": 100, "value": [0, 0, 10] }
            ]
        }
    });
    let eased = run(
        "scene3d.applyEasing",
        json!({ "scene": scene.clone(), "easing": "InQuad", "samples": 4 }),
    );
    assert!(
        eased["value"]["nodes"][0]["children"][0]["zDepth"]
            .as_array()
            .unwrap()
            .len()
            > 2,
        "{eased}"
    );
    assert!(
        eased["value"]["camera"]["position"]
            .as_array()
            .unwrap()
            .len()
            > 2,
        "{eased}"
    );

    let mut roundtripped = eased["value"].clone();
    roundtripped["nodes"][0]["dofLevel"] = json!(0.0);
    roundtripped["nodes"][0]["lodLevel"] = json!(0.0);
    let retimed = run(
        "scene3d.retime",
        json!({ "scene": roundtripped, "factor": 2.0 }),
    );
    let last_time = |path: &Value| path.as_array().unwrap().last().unwrap()["time"].as_f64();
    assert_eq!(
        last_time(&retimed["value"]["nodes"][0]["position"]),
        Some(200.0)
    );
    assert_eq!(
        last_time(&retimed["value"]["camera"]["position"]),
        Some(200.0)
    );

    let bezier = run(
        "scene3d.applyBezier",
        json!({ "scene": scene, "samples": 4, "x1": 0.42, "y1": 0.0, "x2": 0.58, "y2": 1.0 }),
    );
    assert!(
        bezier["value"]["nodes"][0]["position"]
            .as_array()
            .unwrap()
            .len()
            > 2,
        "{bezier}"
    );
}

#[test]
fn command_easing_helpers_preserve_easing() {
    let commands = json!([
        { "kind": "fade", "startTime": 0.0, "endTime": 100.0, "easing": "None",
          "start": { "kind": "scalar", "value": 0.0 }, "end": { "kind": "scalar", "value": 1.0 } },
        { "kind": "fade", "startTime": 100.0, "endTime": 200.0, "easing": "None",
          "start": { "kind": "scalar", "value": 1.0 }, "end": { "kind": "scalar", "value": 0.0 } }
    ]);
    let set = run(
        "command.setEasing",
        json!({ "commands": commands, "easing": "InQuad" }),
    );
    assert_eq!(set["value"][0]["easing"], "InQuad");

    // A keyframe transform preserves the input easing on the resolved output.
    let flattened = run(
        "keyframe.flatten",
        json!({ "commands": set["value"].clone(), "kind": "fade", "mode": "last" }),
    );
    assert_eq!(flattened["value"][0]["easing"], "InQuad");

    // Re-easing resolves the channel into several commands.
    let applied = run(
        "command.applyEasing",
        json!({ "commands": commands, "kind": "fade", "easing": "InQuad", "samples": 4 }),
    );
    assert!(applied["value"].as_array().unwrap().len() > 1);
}

#[test]
fn scene3d_bake_helpers_embed_scene2d_subtrees() {
    let world = json!({
        "nodes": [{
            "sprite": "sb/3d.png",
            "scene2d": {
                "root": {
                    "children": [{
                        "sprite": { "texturePath": "sb/2d.png", "origin": "Centre" }
                    }]
                }
            }
        }],
        "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
        "options": { "endTime": 0 }
    });
    let baked = run("scene3d.bakeWorld", json!({ "world": world.clone() }));
    let serialized = baked["value"].to_string();
    assert!(serialized.contains("sb/3d.png"), "{serialized}");
    assert!(serialized.contains("sb/2d.png"), "{serialized}");

    let scene = run(
        "scene3d.bakeScene",
        json!({ "worlds3d": [world], "options": { "endTime": 0 } }),
    );
    let serialized = scene["value"].to_string();
    assert!(serialized.contains("sb/2d.png"), "{serialized}");

    let invalid = run(
        "scene3d.bakeWorld",
        json!({
            "world": {
                "nodes": [{ "sprite": "sb/3d.png", "scene2d": { "root": { "children": "bad" } } }]
            }
        }),
    );
    assert!(invalid["error"].is_string(), "{invalid}");
}
