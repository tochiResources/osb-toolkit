use super::*;

fn run(runtime: &mut OsbTKRuntime, request: Value) -> Value {
    serde_json::from_str(&runtime_exec(runtime, &request.to_string())).unwrap()
}

#[test]
fn exposes_storyboard_layer_sprite_and_info_indexes() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let mut foreground = 0;
    for (path_index, path) in ["sb/a.png", "sb/b.png"].into_iter().enumerate() {
        let handle = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer.createSprite",
                "layer": "Foreground",
                "path": path
            }),
        );
        assert_eq!(handle["sprite"], path_index as u64);
        foreground = handle["layer"].as_u64().unwrap();
    }
    run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer.createSprite",
            "layer": "Background",
            "path": "sb/bg.png"
        }),
    );
    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.storyboard" }),
    );
    let layers = storyboard["layers"].as_array().unwrap();
    for (layer_index, layer) in layers.iter().enumerate() {
        assert_eq!(layer["index"], layer_index as u64);
        for (sprite_index, sprite) in layer["sprites"].as_array().unwrap().iter().enumerate() {
            assert_eq!(sprite["index"], sprite_index as u64);
        }
    }
    let listed = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.sprites", "layer": foreground }),
    );
    assert_eq!(listed["sprites"][0]["index"], 0);
    assert_eq!(listed["sprites"][1]["index"], 1);
    assert_eq!(listed["sprites"][1]["sprite"], 1);
    let info = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.info", "layer": foreground, "sprite": 1 }),
    );
    assert_eq!(info["index"], 1);
    assert_eq!(info["sprite"], 1);
}

#[test]
fn builds_and_samples_a_sprite() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let handle = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/dot.png" }),
    );
    let (layer, sprite) = (
        handle["layer"].as_u64().unwrap(),
        handle["sprite"].as_u64().unwrap(),
    );

    run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.command", "kind": "move", "layer": layer, "sprite": sprite,
            "startTime": 0, "endTime": 1000,
            "start": { "x": 0, "y": 0 }, "end": { "x": 100, "y": 0 }
        }),
    );
    let state = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.stateAt", "layer": layer, "sprite": sprite, "time": 500 }),
    );
    assert_eq!(state["position"]["x"], 50.0);
}

#[test]
fn creates_text_groups_and_switches_textures() {
    let mapset = osb_core::io::temp_dir_guard("osbtk-text-runtime").unwrap();
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    runtime
        .context
        .set_asset_root(mapset.to_string_lossy().to_string());
    let layer = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer", "name": "Foreground" }),
    );
    let text = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer.createText",
            "layer": layer["layer"],
            "text": "hi hi",
            "position": { "x": 320, "y": 240 },
            "style": { "size": 16 }
        }),
    );
    let listed = run(
        &mut runtime,
        serde_json::json!({ "op": "Group.sprites", "layer": text["layer"] }),
    );
    let sprites = listed["sprites"].as_array().expect("sprites");
    assert_eq!(sprites.len(), 4, "{listed}");
    assert_eq!(sprites[0]["texturePath"], sprites[2]["texturePath"]);
    let path = sprites[0]["texturePath"].as_str().unwrap();
    assert!(path.starts_with("sb/text/text-"), "{path}");
    assert!(mapset.join(path).exists());
    let sprite = run(
        &mut runtime,
        serde_json::json!({ "op": "Group.getSprite", "layer": text["layer"], "index": 0 }),
    );
    let sprite = &sprite;
    run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.command", "layer": sprite["layer"], "sprite": sprite["sprite"],
            "kind": "fade", "startTime": 0, "endTime": 1000,
            "start": { "kind": "scalar", "value": 0 }, "end": { "kind": "scalar", "value": 1 }
        }),
    );
    let switched = run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.switchTexture", "layer": sprite["layer"], "sprite": sprite["sprite"],
            "time": 500, "texturePath": "sb/other.png"
        }),
    );
    assert_eq!(switched["layer"], sprite["layer"]);
}

#[test]
fn generates_objects_in_layer_sprite_start_time_order_with_options() {
    let mapset = osb_core::io::temp_dir_guard("osbtk-generate").unwrap();
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    runtime
        .context
        .set_asset_root(mapset.to_string_lossy().to_string());
    let layer = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
    );
    let first = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer2d.createSprite", "layer": layer, "texturePath": "sb/a.png" }),
    );
    let text = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer2d.createText", "layer": layer, "text": "ab", "unit": "Letter",
            "position": { "x": 100, "y": 100 }, "style": { "size": 16 }
        }),
    );
    let last = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer2d.createSprite", "layer": layer, "texturePath": "sb/b.png" }),
    );
    for (object, start) in [(&first, 0), (&last, 0)] {
        let moved = run(
            &mut runtime,
            serde_json::json!({ "op": "Node2d.move", "object": object, "startTime": start,
                "endTime": 1000, "start": { "x": 0, "y": 0 }, "end": { "x": 100, "y": 0 } }),
        );
        assert_eq!(moved["ok"], true, "{moved}");
    }
    let moved = run(
        &mut runtime,
        serde_json::json!({ "op": "Node2d.move", "object": text, "easing": "OutCubic",
            "startTime": 0, "endTime": 1000,
            "start": { "x": 100, "y": 100 }, "end": { "x": 300, "y": 200 } }),
    );
    assert_eq!(moved["ok"], true, "{moved}");
    // The text starts at its in point (an After Effects-style layer cut).
    let configured = run(
        &mut runtime,
        serde_json::json!({ "op": "Object2d.configure", "object": text,
            "activeSpans": [{ "inPoint": 250 }] }),
    );
    assert!(configured.get("error").is_none(), "{configured}");

    let textures = |storyboard: &Value| -> Vec<String> {
        storyboard["layers"]
            .as_array()
            .unwrap()
            .iter()
            .find(|layer| layer["identifier"] == "Foreground")
            .unwrap()["sprites"]
            .as_array()
            .unwrap()
            .iter()
            .filter(|sprite| sprite["exclude"] != true)
            .map(|sprite| sprite["texturePath"].as_str().unwrap_or("").to_string())
            .collect()
    };
    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.generate" }),
    );
    let order = textures(&storyboard);
    assert_eq!(order.len(), 4, "{order:?}");
    assert_eq!(order.first().map(String::as_str), Some("sb/a.png"));
    assert_eq!(order.last().map(String::as_str), Some("sb/b.png"));
    let letter = &storyboard["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["identifier"] == "Foreground")
        .unwrap()["sprites"][1];
    let start = letter["commands"]
        .as_array()
        .unwrap()
        .iter()
        .map(|command| command["startTime"].as_f64().unwrap())
        .fold(f64::INFINITY, f64::min);
    assert_eq!(start, 250.0, "{letter}");

    // Easing-fit sampling turns the eased move into one eased command.
    let sampling = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.createSamplingMove", "algorithm": "EasingFit",
            "tolerance": 0.5 }),
    );
    let exclude = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.createGenerateFilter", "texturePaths": ["sb/b.png"] }),
    );
    let offset = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.createCommandOffset", "offset": 1000 }),
    );
    let wrap = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.createCommandLoop", "count": 2, "kinds": ["fade"] }),
    );
    let options = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.createGenerateOptions",
            "sampling": { "move": sampling }, "exclude": exclude,
            "offsets": [offset], "loops": [wrap] }),
    );
    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.generate", "options": options }),
    );
    let order = textures(&storyboard);
    assert_eq!(order.len(), 3, "{order:?}");
    let letter = &storyboard["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["identifier"] == "Foreground")
        .unwrap()["sprites"][1];
    let moves: Vec<&Value> = letter["commands"]
        .as_array()
        .unwrap()
        .iter()
        .filter(|command| command["kind"] == "move")
        .collect();
    assert!(moves.len() <= 2, "{moves:?}");
    assert_eq!(moves[0]["startTime"], 1250.0, "{moves:?}");
    assert_ne!(moves[0]["easing"], "None", "{moves:?}");
}

#[test]
fn apply_generate_processes_the_stored_layer_objects() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let layer = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
    );
    let text = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer2d.createText", "layer": layer, "text": "ab", "unit": "Letter",
            "position": { "x": 100, "y": 100 }, "style": { "size": 16 }
        }),
    );
    let moved = run(
        &mut runtime,
        serde_json::json!({ "op": "Node2d.move", "object": text, "startTime": 0, "endTime": 1000,
            "start": { "x": 100, "y": 100 }, "end": { "x": 300, "y": 100 } }),
    );
    assert_eq!(moved["ok"], true, "{moved}");
    let configured = run(
        &mut runtime,
        serde_json::json!({ "op": "Object2d.configure", "object": text,
            "activeSpans": [{ "inPoint": 250, "outPoint": 750 }] }),
    );
    assert!(configured.get("error").is_none(), "{configured}");
    let applied = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.applyGenerate", "options": {
            "offsets": [{ "offset": 1000 }],
            "loops": [{ "count": 2 }]
        } }),
    );
    assert_eq!(applied["ok"], true, "{applied}");
    // The stored keyframes are clipped to 250..750, shifted by 1000 and
    // repeated once more; the points moved with them.
    let id = text["id"].as_u64().unwrap();
    let node = runtime
        .generator_nodes2d
        .iter()
        .find(|node| node.id == Some(id))
        .unwrap();
    let keys = &node
        .transform
        .as_ref()
        .unwrap()
        .position
        .as_ref()
        .unwrap()
        .keys;
    let times: Vec<f64> = keys.iter().map(|key| key.time).collect();
    assert_eq!(times, vec![1250.0, 1750.0, 2250.0], "{keys:?}");
    assert_eq!(node.active_spans, vec![ActiveSpan::between(1250.0, 1750.0)]);
    assert!((keys[0].value[0] - 150.0).abs() < 1e-6, "{keys:?}");
}

#[test]
fn writes_layer_objects_and_applies_their_commands() {
    let mapset = osb_core::io::temp_dir_guard("osbtk-layer-objects").unwrap();
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    runtime
        .context
        .set_asset_root(mapset.to_string_lossy().to_string());
    let layer = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
    );
    // A plain sprite is backed by a storyboard sprite: its commands are exact.
    let sprite = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer2d.createSprite", "layer": layer, "texturePath": "sb/dot.png" }),
    );
    assert!(sprite["id"].is_u64(), "{sprite}");
    for request in [
        serde_json::json!({ "op": "Node2d.move", "object": sprite, "easing": "OutQuad",
            "startTime": 0, "endTime": 1000, "start": { "x": 0, "y": 0 }, "end": { "x": 100, "y": 50 } }),
        serde_json::json!({ "op": "Object2d.fade", "object": sprite,
            "startTime": 0, "endTime": 500, "start": 0, "end": 1 }),
        serde_json::json!({ "op": "Node2d.scaleX", "object": sprite,
            "startTime": 0, "endTime": 500, "start": 1, "end": 2 }),
        serde_json::json!({ "op": "Node2d.additive", "object": sprite,
            "startTime": 0, "endTime": 1000 }),
    ] {
        let result = run(&mut runtime, request);
        assert_eq!(result["ok"], true, "{result}");
    }
    let unsupported = run(
        &mut runtime,
        serde_json::json!({ "op": "Node2d.rotateX", "object": sprite,
            "startTime": 0, "endTime": 1, "start": 0, "end": 1 }),
    );
    assert!(unsupported["error"].is_string(), "{unsupported}");
    // The client's stale value reads the stored object's commands.
    let commands = run(
        &mut runtime,
        serde_json::json!({ "op": "Node2d.commands", "object": sprite }),
    );
    assert_eq!(
        commands["commands"].as_array().map(Vec::len),
        Some(4),
        "{commands}"
    );

    // A text is a group: its commands become keyframes, baked when read.
    let text = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer2d.createText", "layer": layer, "text": "ab", "unit": "Letter",
            "position": { "x": 100, "y": 100 }, "style": { "size": 16 }
        }),
    );
    let moved = run(
        &mut runtime,
        serde_json::json!({ "op": "Node2d.move", "object": text, "startTime": 1000, "endTime": 2000,
            "start": { "x": 100, "y": 100 }, "end": { "x": 300, "y": 100 } }),
    );
    assert_eq!(moved["ok"], true, "{moved}");
    let letter = run(
        &mut runtime,
        serde_json::json!({ "op": "Object2d.getChild", "object": text, "index": 0 }),
    );
    let faded = run(
        &mut runtime,
        serde_json::json!({ "op": "Object2d.fade", "object": letter, "startTime": 1000, "endTime": 1500,
            "start": 0, "end": 1 }),
    );
    assert_eq!(faded["ok"], true, "{faded}");
    let stored = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer2d.getSprite", "layer": layer, "index": 0 }),
    );
    assert_eq!(stored["id"], sprite["id"]);

    // A 3D object records keyframes too.
    let layer3d = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer3d", "name": "Overlay" }),
    );
    let sprite3d = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer3d.createSprite", "layer": layer3d, "texturePath": "sb/dot.png" }),
    );
    for request in [
        serde_json::json!({ "op": "Node3d.move", "object": sprite3d, "easing": "InSine",
            "startTime": 0, "endTime": 1000, "start": { "x": 0, "y": 0, "z": 0 }, "end": { "x": 50, "y": 0, "z": 0 } }),
        serde_json::json!({ "op": "Object3d.fade", "object": sprite3d,
            "startTime": 0, "endTime": 1000, "start": 1, "end": 1 }),
    ] {
        let result = run(&mut runtime, request);
        assert_eq!(result["ok"], true, "{result}");
    }
    let stored3d = &runtime.generator_nodes3d[runtime.layer_nodes3d[0].index];
    assert!(stored3d.position.len() > 2, "eased keys are sampled");

    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.storyboard" }),
    );
    let layers = storyboard["layers"].as_array().expect("layers");
    let sprites = |osb_layer: &str| -> Vec<serde_json::Value> {
        layers
            .iter()
            .filter(|layer| layer["osbLayer"] == osb_layer)
            .flat_map(|layer| layer["sprites"].as_array().cloned().unwrap_or_default())
            .collect()
    };
    let foreground = sprites("Foreground");
    assert_eq!(foreground.len(), 3, "{storyboard}");
    let plain = &foreground[0];
    assert_eq!(plain["texturePath"], "sb/dot.png");
    let kinds: Vec<_> = plain["commands"]
        .as_array()
        .unwrap()
        .iter()
        .map(|command| command["kind"].as_str().unwrap_or("").to_string())
        .collect();
    assert!(kinds.contains(&"move".to_string()), "{plain}");
    assert!(kinds.contains(&"scaleVec".to_string()), "{plain}");
    let letters = &foreground[1..];
    assert!(letters.iter().all(|letter| letter["texturePath"]
        .as_str()
        .unwrap()
        .starts_with("sb/text/")));
    assert_eq!(sprites("Overlay").len(), 1, "{storyboard}");
    // Reading the storyboard does not change it.
    let count = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.spriteCount" }),
    );
    assert_eq!(count["spriteCount"], 4, "{count}");
    assert_eq!(runtime.storyboard.sprite_count(), 1);
}

#[test]
fn creates_axis_texts_with_unit_children() {
    let mapset = osb_core::io::temp_dir_guard("osbtk-text-axis").unwrap();
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    runtime
        .context
        .set_asset_root(mapset.to_string_lossy().to_string());
    let layer = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
    );
    let text = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer2d.createText", "layer": layer, "text": "hi hi", "name": "title",
            "position": { "x": 320, "y": 240 }, "anchor": "Centre", "style": { "size": 16 }
        }),
    );
    let children = text["children"].as_array().expect("children");
    assert_eq!(children.len(), 4, "{text}");
    assert_eq!(text["name"], "title");
    assert_eq!(
        text["transform"]["position"]["keys"][0]["value"],
        serde_json::json!([320.0, 240.0])
    );
    let first = run(
        &mut runtime,
        serde_json::json!({ "op": "Object2d.getChild", "object": text, "index": 0 }),
    );
    let path = first["sprite"]["texturePath"]
        .as_str()
        .expect("texture")
        .to_string();
    assert!(path.starts_with("sb/text/text-"), "{first}");
    assert!(mapset.join(&path).exists());
    assert_eq!(children[2]["sprite"]["texturePath"], path.as_str());
    let missing = run(
        &mut runtime,
        serde_json::json!({ "op": "Object2d.getChild", "object": text, "index": 9 }),
    );
    assert!(missing["error"].is_string());

    let layer3d = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer3d", "name": "Foreground" }),
    );
    let text3d = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer3d.createText", "layer": layer3d, "text": "ab", "unit": "Letter",
            "position": { "x": 0, "y": 0, "z": 10 }, "style": { "size": 16 }
        }),
    );
    assert_eq!(
        text3d["children"].as_array().map(Vec::len),
        Some(2),
        "{text3d}"
    );
    let unit = run(
        &mut runtime,
        serde_json::json!({ "op": "Object3d.getChild", "object": text3d, "index": 1 }),
    );
    assert_eq!(unit["kind"], "sprite", "{unit}");
    // Y-up: a unit left of centre on one line sits at y = 0, the second to the right.
    assert!(
        unit["position"][0]["value"][0].as_f64().unwrap() > 0.0,
        "{unit}"
    );
}

#[test]
fn creates_axis_objects_on_layers() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let layer = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.getLayer2d",
            "name": "Lyrics",
            "osbLayer": "Overlay"
        }),
    );
    assert_eq!(layer["name"], "Lyrics");
    assert_eq!(layer["osbLayer"], "Overlay");
    let sprite = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer2d.createSprite",
            "layer": layer,
            "name": "dot",
            "texturePath": "sb/dot.png"
        }),
    );
    assert_eq!(sprite["layer"], "Overlay", "{sprite}");
    let found = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer2d.getSprite", "layer": layer, "name": "dot" }),
    );
    assert_eq!(found["name"], "dot");
    let other = run(
        &mut runtime,
        serde_json::json!({ "op": "StoryboardObjectGenerator.getLayer3d", "name": "Other" }),
    );
    let missing = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer3d.getSprite", "layer": other, "index": 0 }),
    );
    assert!(missing["error"].is_string());
    let line = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer3d.createLineEx",
            "layer": other,
            "texturePath": "sb/body.png",
            "edgeSprite": "sb/edge.png"
        }),
    );
    assert_eq!(line["kind"], "lineEx", "{line}");
    let world = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.createWorld3d" }),
    );
    assert!(world["scenes"][0]["scene3d"].is_object(), "{world}");
}

#[test]
fn resolves_layers_through_get_layer() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let created = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.getLayer",
            "name": "Lyrics",
            "osbLayer": "Overlay"
        }),
    );
    let handle = created["layer"].as_u64().unwrap();
    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.storyboard" }),
    );
    let lyrics = storyboard["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["identifier"] == "Lyrics")
        .expect("created layer in storyboard");
    assert_eq!(lyrics["osbLayer"], "Overlay");

    let again = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.getLayer",
            "name": "Lyrics",
            "osbLayer": "Background"
        }),
    );
    assert_eq!(again["layer"], handle);
    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.storyboard" }),
    );
    let lyrics = storyboard["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["identifier"] == "Lyrics")
        .expect("resolved layer in storyboard");
    assert_eq!(lyrics["osbLayer"], "Overlay");

    let ensured = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.getLayer",
            "name": "Hud",
            "osbLayer": "Pass"
        }),
    );
    let ensured_again = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.getLayer",
            "name": "Hud",
            "osbLayer": "Fail"
        }),
    );
    assert_eq!(ensured["layer"], ensured_again["layer"]);
    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.storyboard" }),
    );
    let hud = storyboard["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["identifier"] == "Hud")
        .expect("resolved layer in storyboard");
    assert_eq!(hud["osbLayer"], "Pass");

    let background = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer", "index": 0 }),
    );
    let background_by_name = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer", "name": "Background" }),
    );
    assert_eq!(background["layer"], background_by_name["layer"]);
    let foreground = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.getLayer",
            "index": 0,
            "osbLayer": "Foreground"
        }),
    );
    let foreground_by_name = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer", "name": "Foreground" }),
    );
    assert_eq!(foreground["layer"], foreground_by_name["layer"]);
    assert_eq!(created["layer"], handle);
}

#[test]
fn finds_storyboard_and_scene_objects_with_generator_getters() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.createScene2d",
            "name": "main",
            "index": 7
        }),
    );
    let scene_by_name = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getScene", "name": "main" }),
    );
    assert_eq!(scene_by_name["scene2d"]["name"], "main");
    let scene_by_index = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getScene", "index": 0 }),
    );
    assert_eq!(scene_by_index, scene_by_name);
    let scene_by_meta = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getScene", "index": 7 }),
    );
    assert_eq!(scene_by_meta, scene_by_name);

    let camera = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.createCamera2d",
            "name": "cam"
        }),
    );
    let got_camera = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getCamera", "name": "cam" }),
    );
    assert_eq!(got_camera["camera2d"], camera);
    assert_eq!(
        run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getCamera", "index": 0 })
        ),
        got_camera
    );
}

#[test]
fn animates_and_samples_a_sprite_anchor() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let handle = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/dot.png" }),
    );
    let (layer, sprite) = (
        handle["layer"].as_u64().unwrap(),
        handle["sprite"].as_u64().unwrap(),
    );
    run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.command", "kind": "anchor", "layer": layer, "sprite": sprite,
            "startTime": 0, "endTime": 1000,
            "start": { "x": 0, "y": 0 }, "end": { "x": 100, "y": 50 }
        }),
    );
    let state = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.stateAt", "layer": layer, "sprite": sprite, "time": 500 }),
    );
    assert_eq!(state["anchor"]["x"], 50.0);
    assert_eq!(state["anchor"]["y"], 25.0);
}

#[test]
fn reads_back_the_built_storyboard() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let handle = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/dot.png", "origin": "Centre" }),
    );
    let (layer, sprite) = (
        handle["layer"].as_u64().unwrap(),
        handle["sprite"].as_u64().unwrap(),
    );
    run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.command", "kind": "move", "layer": layer, "sprite": sprite,
            "startTime": 0, "endTime": 1000,
            "start": { "x": 0, "y": 0 }, "end": { "x": 100, "y": 0 }
        }),
    );
    run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.command", "kind": "fade", "layer": layer, "sprite": sprite,
            "startTime": 0, "endTime": 500, "start": 0, "end": 1
        }),
    );
    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.storyboard" }),
    );
    let foreground = storyboard["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|entry| entry["identifier"] == "Foreground")
        .expect("foreground layer");
    assert_eq!(foreground["sprites"][0]["texturePath"], "sb/dot.png");
    let commands = foreground["sprites"][0]["commands"].as_array().unwrap();
    assert_eq!(commands.len(), 2);
    let move_command = commands
        .iter()
        .find(|command| command["kind"] == "move")
        .expect("move command");
    assert_eq!(move_command["start"]["kind"], "vector2");
    assert!(commands.iter().any(|command| command["kind"] == "fade"));
}

#[test]
fn parameter_command_kinds_default_to_matching_parameters() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let handle = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/dot.png" }),
    );
    let (layer, sprite) = (
        handle["layer"].as_u64().unwrap(),
        handle["sprite"].as_u64().unwrap(),
    );
    run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.command", "kind": "additive", "layer": layer, "sprite": sprite,
            "startTime": 0, "endTime": 100, "easing": "None", "start": 1, "end": 1
        }),
    );
    run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.command", "kind": "flipV", "layer": layer, "sprite": sprite,
            "startTime": 0, "endTime": 100, "easing": "None", "start": 1, "end": 1
        }),
    );
    let state = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.stateAt", "layer": layer, "sprite": sprite, "time": 50 }),
    );
    assert_eq!(state["additive"], true);
    assert_eq!(state["flipH"], false);
    assert_eq!(state["flipV"], true);
    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.storyboard" }),
    );
    let commands = storyboard["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|entry| entry["identifier"] == "Foreground")
        .unwrap()["sprites"][0]["commands"]
        .as_array()
        .unwrap();
    assert!(commands
        .iter()
        .any(|command| { command["start"]["value"]["additive"].is_number() }));
    assert!(commands
        .iter()
        .any(|command| { command["start"]["value"]["flipVertical"].is_number() }));
}

#[test]
fn accepts_string_and_legacy_numeric_origins() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let named = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "a.png", "origin": "BottomLeft" }),
    );
    let info = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.info", "layer": named["layer"], "sprite": named["sprite"] }),
    );
    assert_eq!(info["origin"], "BottomLeft");

    let numeric = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "b.png", "origin": 6 }),
    );
    let info = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.info", "layer": numeric["layer"], "sprite": numeric["sprite"] }),
    );
    assert_eq!(info["origin"], "BottomLeft");
}

#[test]
fn imports_an_osb() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let directory = osb_core::io::temp_dir_guard("osbtk_import_osb_test").unwrap();
    let osb_path = directory.join("import.osb");
    std::fs::write(
        &osb_path,
        "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n",
    )
    .unwrap();
    let value = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.importOsb",
            "path": osb_path.to_string_lossy()
        }),
    );
    assert_eq!(value["spriteCount"], 1);
}

#[test]
fn creates_an_animation_and_loops() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let handle = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer.createAnimation", "layer": "Foreground", "path": "sb/frame.png",
            "frames": 4, "frameDelay": 50.0, "loopType": "LoopForever", "origin": "Centre"
        }),
    );
    let (layer, sprite) = (
        handle["layer"].as_u64().unwrap(),
        handle["sprite"].as_u64().unwrap(),
    );
    run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.startLoopGroup", "layer": layer, "sprite": sprite, "startTime": 0, "count": 3 }),
    );
    run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.command", "kind": "fade", "layer": layer, "sprite": sprite,
            "startTime": 0, "endTime": 100, "start": 0, "end": 1
        }),
    );
    run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.endGroup", "layer": layer, "sprite": sprite }),
    );
    let info = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.info", "layer": layer, "sprite": sprite }),
    );
    assert_eq!(info["animation"]["frames"], 4);
    assert_eq!(info["animation"]["loopType"], "LoopForever");
    assert_eq!(info["loopCount"], 1);
}

#[test]
fn exposes_animation_metadata_and_frames() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let handle = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer.createAnimation", "layer": "Foreground", "path": "sb/frame.png",
            "frames": 4, "frameDelay": 50.0, "loopType": "LoopForever", "origin": "Centre",
            "position": { "x": 0, "y": 0 }
        }),
    );
    let layer = handle["layer"].as_u64().unwrap();
    let sprite = handle["sprite"].as_u64().unwrap();
    let info = run(
        &mut runtime,
        serde_json::json!({ "op": "Animation.info", "layer": layer, "sprite": sprite }),
    );
    assert_eq!(info["animation"]["frames"], 4);
    let frame = run(
        &mut runtime,
        serde_json::json!({ "op": "Animation.frameAt", "layer": layer, "sprite": sprite, "time": 75 }),
    );
    assert_eq!(frame["frame"], 1);

    let loop_duration = run(
        &mut runtime,
        serde_json::json!({ "op": "Animation.loopDuration", "layer": layer, "sprite": sprite }),
    );
    assert_eq!(loop_duration["value"], 200.0);
    let end_time = run(
        &mut runtime,
        serde_json::json!({ "op": "Animation.endTime", "layer": layer, "sprite": sprite }),
    );
    assert_eq!(end_time["value"], 0.0);
    let texture = run(
        &mut runtime,
        serde_json::json!({ "op": "Animation.texturePathAt", "layer": layer, "sprite": sprite, "time": 100 }),
    );
    assert_eq!(texture["value"], "sb/frame2.png");
    let sprites = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.sprites", "layer": layer }),
    );
    assert_eq!(sprites["sprites"][0]["layer"], layer);
    assert_eq!(sprites["sprites"][0]["sprite"], sprite);
    assert_eq!(sprites["sprites"][0]["texturePath"], "sb/frame.png");

    let sample = run(
        &mut runtime,
        serde_json::json!({ "op": "Sample.create", "layer": "Pass", "path": "audio/hit.wav", "time": 100, "volume": 80 }),
    );
    assert_eq!(sample["sample"], 0);
    assert_eq!(runtime.storyboard.layer("Pass").samples().len(), 1);
    let sample_info = run(
        &mut runtime,
        serde_json::json!({ "op": "Sample.info", "layer": sample["layer"], "sample": sample["sample"] }),
    );
    assert_eq!(sample_info["path"], "audio/hit.wav");
    assert_eq!(sample_info["volume"], 80.0);
    assert_eq!(sample_info["exclude"], false);
    run(
        &mut runtime,
        serde_json::json!({ "op": "Sample.setExclude", "layer": sample["layer"], "sample": sample["sample"], "exclude": true }),
    );
    let samples = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.samples", "layer": sample["layer"] }),
    );
    assert_eq!(samples["samples"][0]["exclude"], true);
}

#[test]
fn creates_groups_and_discards_sprites() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let group = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer", "name": "Group" }),
    );
    let group_id = group["layer"].as_u64().unwrap();
    let group = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.createGroup", "layer": group_id }),
    );
    let group_id = group["layer"].as_u64().unwrap();

    let handle = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.createSprite", "layerHandle": group_id, "path": "sb/dot.png" }),
    );
    run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.command", "kind": "fade", "layer": handle["layer"], "sprite": handle["sprite"],
            "startTime": 0, "endTime": 100, "start": 0, "end": 1
        }),
    );
    let count = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.spriteCount" }),
    );
    assert_eq!(count["spriteCount"], 1);

    run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.reverseDepth", "layer": group_id, "value": true }),
    );
    run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.addIndex", "layer": group_id, "index": 3 }),
    );
    let indexes = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.indexes", "layer": group_id }),
    );
    assert_eq!(indexes["indexes"][0], 3.0);
    assert_eq!(indexes["highest"], 3.0);

    let discarded = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer.discardSprite", "layer": handle["layer"], "sprite": handle["sprite"]
        }),
    );
    assert_eq!(discarded["value"], true);
    let count = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.spriteCount" }),
    );
    assert_eq!(count["spriteCount"], 0);
}

#[test]
fn loads_and_queries_a_beatmap() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.loadBeatmap",
            "text": "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n\
                     [TimingPoints]\n0,500,4,2,1,100,1,0\n\
                     [HitObjects]\n256,192,1000,1,0\n"
        }),
    );
    let point = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.timingPointAt", "time": 1500 }),
    );
    assert_eq!(point["bpm"], 120.0);
    let beatmap = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.beatmap" }),
    );
    assert_eq!(beatmap["audioFilename"], "song.mp3");
    assert_eq!(beatmap["hitObjects"][0]["kind"], "Circle");
}

#[test]
fn applies_easing_by_name_and_id() {
    let mut runtime = OsbTKRuntime::new(1.0, 1.0);
    let named = run(
        &mut runtime,
        serde_json::json!({ "op": "Easing.applyEasing", "easing": "InQuad", "t": 0.5 }),
    );
    assert!((named["value"].as_f64().unwrap() - 0.25).abs() < 1e-6);

    let numeric = run(
        &mut runtime,
        serde_json::json!({ "op": "Easing.applyEasing", "id": 3, "t": 0.5 }),
    );
    assert!((numeric["value"].as_f64().unwrap() - 0.25).abs() < 1e-6);
}

#[test]
fn easing_at_samples_cubic_bezier_and_named_progress() {
    use osb_runtime::animations::CubicBezierEasing;
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let handle = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/dot.png" }),
    );
    let (layer, sprite) = (
        handle["layer"].as_u64().unwrap(),
        handle["sprite"].as_u64().unwrap(),
    );
    let curve = CubicBezierEasing::new(0.42, 0.0, 0.58, 1.0);
    for request in [
        serde_json::json!({
            "op": "Sprite.command", "kind": "fade", "layer": layer, "sprite": sprite,
            "startTime": 0, "endTime": 1000, "easing": [0.42, 0.0, 0.58, 1.0],
            "start": 0, "end": 1
        }),
        serde_json::json!({
            "op": "Sprite.command", "kind": "rotate", "layer": layer, "sprite": sprite,
            "startTime": 0, "endTime": 1000, "easing": "OutQuad",
            "start": 0, "end": 1
        }),
    ] {
        let result = run(&mut runtime, request);
        assert_eq!(result["ok"], true, "{result}");
    }
    let fade = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.fadeEasingAt", "layer": layer, "sprite": sprite, "time": 250 }),
    );
    let expected = curve.apply(0.25);
    assert!(
        (fade["value"].as_f64().unwrap() - expected).abs() < 1e-6,
        "{fade}"
    );
    let rotate = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.rotateEasingAt", "layer": layer, "sprite": sprite, "time": 500 }),
    );
    assert!(
        (rotate["value"].as_f64().unwrap() - 0.75).abs() < 1e-6,
        "{rotate}"
    );

    // A Layer2d sprite value records commands on its backing sprite and
    // exposes the same easing progress through Node2d/Object2d operations.
    let layer2d = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
    );
    let object = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer2d.createSprite", "layer": layer2d, "texturePath": "sb/dot.png" }),
    );
    let moved = run(
        &mut runtime,
        serde_json::json!({
            "op": "Node2d.move", "object": object, "easing": "OutQuad",
            "startTime": 0, "endTime": 1000, "start": { "x": 0, "y": 0 }, "end": { "x": 100, "y": 0 }
        }),
    );
    assert_eq!(moved["ok"], true, "{moved}");
    let move_progress = run(
        &mut runtime,
        serde_json::json!({ "op": "Node2d.moveEasingAt", "object": object, "time": 500 }),
    );
    assert!(
        (move_progress["value"].as_f64().unwrap() - 0.75).abs() < 1e-6,
        "{move_progress}"
    );
}

#[test]
fn apply_generate_bakes_easings_into_linear_commands() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let handle = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/dot.png" }),
    );
    let (layer, sprite) = (
        handle["layer"].as_u64().unwrap(),
        handle["sprite"].as_u64().unwrap(),
    );
    let added = run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.command", "kind": "fade", "layer": layer, "sprite": sprite,
            "startTime": 0, "endTime": 1000, "easing": "OutQuad", "start": 0, "end": 1
        }),
    );
    assert_eq!(added["ok"], true, "{added}");
    let applied = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.applyGenerate",
            "options": { "sampling": { "easingBake": { "mode": "named", "kinds": ["fade"], "timeStep": 100 } } }
        }),
    );
    assert_eq!(applied["ok"], true, "{applied}");
    let commands = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.commands", "layer": layer, "sprite": sprite }),
    );
    let fades: Vec<&Value> = commands["commands"]
        .as_array()
        .unwrap()
        .iter()
        .filter(|command| command["kind"] == "fade")
        .collect();
    assert!(fades.len() >= 4, "{fades:?}");
    assert!(
        fades.iter().all(|command| command["easing"] == "None"),
        "{fades:?}"
    );
    let state = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.stateAt", "layer": layer, "sprite": sprite, "time": 500 }),
    );
    assert!(
        (state["opacity"].as_f64().unwrap() - 0.75).abs() < 1e-6,
        "{state}"
    );
}

#[test]
fn generate_options_default_to_multithreaded() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let default = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.createGenerateOptions" }),
    );
    assert_eq!(default["multithreaded"], true, "{default}");
    let serial = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.createGenerateOptions", "multithreaded": false }),
    );
    assert_eq!(serial["multithreaded"], false, "{serial}");
    let alias = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.createGenerateOptions", "multithread": false }),
    );
    assert_eq!(alias["multithreaded"], false, "{alias}");
    let info = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.contextInfo" }),
    );
    assert_eq!(info["multithreaded"], true, "{info}");
    let configured = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.configureContext", "multithreaded": false }),
    );
    assert_eq!(configured["multithreaded"], false, "{configured}");
}

#[test]
fn layer3d_children_added_to_a_node_are_not_baked_standalone() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let layer = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer3d", "name": "Foreground" }),
    );
    let sprite = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer3d.createSprite",
            "layer": layer,
            "texturePath": "sb/dot.png"
        }),
    );
    assert_eq!(runtime.layer_nodes3d.len(), 1);
    let parent = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.createNode3d",
            "name": "root",
            "layer": "Foreground"
        }),
    );
    let added = run(
        &mut runtime,
        serde_json::json!({
            "op": "Object3d.addChildren",
            "object": parent,
            "children": [sprite]
        }),
    );
    assert!(added.get("error").is_none(), "{added}");
    assert_eq!(runtime.layer_nodes3d.len(), 0);
    // The child stays addressable through the parent after being attached.
    let moved = run(
        &mut runtime,
        serde_json::json!({
            "op": "Node3d.move",
            "object": sprite,
            "startTime": 0,
            "endTime": 1000,
            "start": { "x": 0, "y": 0, "z": 0 },
            "end": { "x": 10, "y": 0, "z": 0 }
        }),
    );
    assert_eq!(moved["ok"], true, "{moved}");
    let child = run(
        &mut runtime,
        serde_json::json!({ "op": "Object3d.getChild", "object": parent, "index": 0 }),
    );
    assert_eq!(
        child["position"].as_array().map(Vec::len),
        Some(2),
        "{child}"
    );
    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.storyboard" }),
    );
    let sprites: usize = storyboard["layers"]
        .as_array()
        .unwrap()
        .iter()
        .map(|layer| layer["sprites"].as_array().map(Vec::len).unwrap_or(0))
        .sum();
    assert_eq!(sprites, 0, "{storyboard}");
}

fn build_parallel_test_runtime() -> OsbTKRuntime {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let layer = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
    );
    for index in 0..4 {
        let sprite = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer2d.createSprite", "layer": layer,
                "texturePath": format!("sb/p{index}.png")
            }),
        );
        let added = run(
            &mut runtime,
            serde_json::json!({
                "op": "Node2d.move", "object": sprite, "easing": "OutCubic",
                "startTime": index as f64 * 100.0, "endTime": 1000.0,
                "start": { "x": 100.0 + index as f64, "y": 100.0 },
                "end": { "x": 300.0, "y": 200.0 + index as f64 }
            }),
        );
        assert_eq!(added["ok"], true, "{added}");
        let faded = run(
            &mut runtime,
            serde_json::json!({
                "op": "Object2d.fade", "object": sprite,
                "startTime": 0.0, "endTime": 1000.0, "start": 0.0, "end": 1.0
            }),
        );
        assert_eq!(faded["ok"], true, "{faded}");
    }
    let text = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer2d.createText", "layer": layer, "text": "ab", "unit": "Letter",
            "position": { "x": 100, "y": 100 }, "style": { "size": 16 }
        }),
    );
    let moved = run(
        &mut runtime,
        serde_json::json!({
            "op": "Node2d.move", "object": text, "easing": "OutCubic",
            "startTime": 0.0, "endTime": 1000.0,
            "start": { "x": 100, "y": 100 }, "end": { "x": 300, "y": 200 }
        }),
    );
    assert_eq!(moved["ok"], true, "{moved}");
    let layer3d = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer3d", "name": "Overlay" }),
    );
    for index in 0..3 {
        let sprite = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer3d.createSprite", "layer": layer3d,
                "texturePath": format!("sb/d{index}.png")
            }),
        );
        let added = run(
            &mut runtime,
            serde_json::json!({
                "op": "Node3d.move", "object": sprite, "easing": "InOutSine",
                "startTime": 0.0, "endTime": 1000.0,
                "start": { "x": 0.0, "y": 0.0, "z": 0.0 },
                "end": { "x": index as f64, "y": 0.0, "z": 0.0 }
            }),
        );
        assert_eq!(added["ok"], true, "{added}");
    }
    runtime
}

#[test]
fn parallel_generation_and_apply_generate_match_single_threaded() {
    let mut serial = build_parallel_test_runtime();
    let mut parallel = build_parallel_test_runtime();
    let options = |multithreaded: bool| {
        serde_json::json!({
            "multithreaded": multithreaded,
            "offsets": [{ "offset": 250.0 }],
            "loops": [{ "count": 2, "kinds": ["fade"] }]
        })
    };
    let serial_storyboard = run(
        &mut serial,
        serde_json::json!({ "op": "Generator.generate", "options": options(false) }),
    );
    let parallel_storyboard = run(
        &mut parallel,
        serde_json::json!({ "op": "Generator.generate", "options": options(true) }),
    );
    assert_eq!(parallel_storyboard, serial_storyboard);

    let serial_applied = run(
        &mut serial,
        serde_json::json!({ "op": "Generator.applyGenerate", "options": options(false) }),
    );
    let parallel_applied = run(
        &mut parallel,
        serde_json::json!({ "op": "Generator.applyGenerate", "options": options(true) }),
    );
    assert_eq!(parallel_applied, serial_applied);
    assert_eq!(
        run(
            &mut parallel,
            serde_json::json!({ "op": "Generator.storyboard" })
        ),
        run(
            &mut serial,
            serde_json::json!({ "op": "Generator.storyboard" })
        )
    );
}

#[test]
fn apply_generate_cuts_commands_crossing_a_loop_start() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let handle = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/dot.png" }),
    );
    let (layer, sprite) = (
        handle["layer"].as_u64().unwrap(),
        handle["sprite"].as_u64().unwrap(),
    );
    let added = run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.command", "kind": "move", "layer": layer, "sprite": sprite,
            "startTime": 0, "endTime": 1000, "easing": "None",
            "start": { "x": 0, "y": 0 }, "end": { "x": 100, "y": 0 }
        }),
    );
    assert_eq!(added["ok"], true, "{added}");
    let applied = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.applyGenerate",
            "options": { "loops": [{ "count": 2, "startTime": 500, "kinds": ["move"] }] }
        }),
    );
    assert_eq!(applied["ok"], true, "{applied}");
    let commands = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.commands", "layer": layer, "sprite": sprite }),
    );
    let top = commands["commands"].as_array().unwrap();
    let head = top
        .iter()
        .find(|command| command["kind"] == "move")
        .unwrap();
    assert_eq!(head["startTime"], 0.0, "{head}");
    assert_eq!(head["endTime"], 500.0, "{head}");
    assert_eq!(head["end"]["value"]["x"], 50.0, "{head}");
    let loops = commands["loops"].as_array().unwrap();
    assert_eq!(loops.len(), 1, "{loops:?}");
    let body = loops[0]["commands"]
        .as_array()
        .unwrap()
        .iter()
        .find(|command| command["kind"] == "move")
        .unwrap();
    assert_eq!(body["startTime"], 0.0, "{body}");
    assert_eq!(body["endTime"], 500.0, "{body}");
    assert_eq!(body["start"]["value"]["x"], 50.0, "{body}");
    assert_eq!(body["end"]["value"]["x"], 100.0, "{body}");
}

static CACHE_TEST_LOCK: std::sync::Mutex<()> = std::sync::Mutex::new(());

fn cached_apply_runtime() -> (OsbTKRuntime, Value) {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let layer = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
    );
    let text = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer2d.createText", "layer": layer, "text": "ab", "unit": "Letter",
            "position": { "x": 100, "y": 100 }, "style": { "size": 16 }
        }),
    );
    let moved = run(
        &mut runtime,
        serde_json::json!({ "op": "Node2d.move", "object": text, "startTime": 0, "endTime": 1000,
            "start": { "x": 100, "y": 100 }, "end": { "x": 300, "y": 100 } }),
    );
    assert_eq!(moved["ok"], true, "{moved}");
    let configured = run(
        &mut runtime,
        serde_json::json!({ "op": "Object2d.configure", "object": text,
            "activeSpans": [{ "inPoint": 250, "outPoint": 750 }] }),
    );
    assert!(configured.get("error").is_none(), "{configured}");
    (runtime, text)
}

fn cache_files(directory: &std::path::Path) -> usize {
    std::fs::read_dir(directory)
        .map(|entries| entries.flatten().count())
        .unwrap_or(0)
}

#[test]
fn apply_generate_uses_shared_cache_and_releases_it_on_clear_and_drop() {
    let _guard = CACHE_TEST_LOCK
        .lock()
        .unwrap_or_else(|error| error.into_inner());
    let directory = osb_core::io::temp_dir_guard("osbtk-apply-generate-cache").unwrap();
    let options = serde_json::json!({
        "offsets": [{ "offset": 1000 }],
        "diskCache": true,
        "cacheDirectories": [directory.to_string_lossy()]
    });
    let (mut first, _) = cached_apply_runtime();
    let applied = run(
        &mut first,
        serde_json::json!({ "op": "Generator.applyGenerate", "options": options }),
    );
    assert_eq!(applied["ok"], true, "{applied}");
    assert!(first.cache.writes() >= 1);
    assert_eq!(cache_files(&directory), 1);

    // A second identical runtime reuses the cached result.
    let (mut second, text) = cached_apply_runtime();
    let applied = run(
        &mut second,
        serde_json::json!({ "op": "Generator.applyGenerate", "options": options }),
    );
    assert_eq!(applied["ok"], true, "{applied}");
    assert!(
        second.cache.hits() >= 1,
        "hits={} misses={} writes={} files={}",
        second.cache.hits(),
        second.cache.misses(),
        second.cache.writes(),
        cache_files(&directory)
    );
    let id = text["id"].as_u64().unwrap();
    let node = second
        .generator_nodes2d
        .iter()
        .find(|node| node.id == Some(id))
        .unwrap();
    let times: Vec<f64> = node
        .transform
        .as_ref()
        .unwrap()
        .position
        .as_ref()
        .unwrap()
        .keys
        .iter()
        .map(|key| key.time)
        .collect();
    assert_eq!(times, vec![1250.0, 1750.0], "{times:?}");

    let cleared = run(
        &mut second,
        serde_json::json!({ "op": "Generator.clearCache" }),
    );
    assert_eq!(cleared["ok"], true, "{cleared}");
    assert_eq!(cache_files(&directory), 0);

    // Runtime release removes the entries it wrote.
    let (mut third, _) = cached_apply_runtime();
    let applied = run(
        &mut third,
        serde_json::json!({ "op": "Generator.applyGenerate", "options": options }),
    );
    assert_eq!(applied["ok"], true, "{applied}");
    assert_eq!(cache_files(&directory), 1);
    drop(third);
    assert_eq!(cache_files(&directory), 0);

    // Caching can be disabled, and no cache artifacts are written.
    let (mut uncached, _) = cached_apply_runtime();
    let mut no_cache = options.clone();
    no_cache["cache"] = Value::Bool(false);
    let applied = run(
        &mut uncached,
        serde_json::json!({ "op": "Generator.applyGenerate", "options": no_cache }),
    );
    assert_eq!(applied["ok"], true, "{applied}");
    assert_eq!(uncached.cache.writes(), 0);
    assert_eq!(cache_files(&directory), 0);
}

#[test]
fn after_effects_clear_cache_clears_shared_cache_artifacts() {
    let _guard = CACHE_TEST_LOCK
        .lock()
        .unwrap_or_else(|error| error.into_inner());
    let directory = osb_core::io::temp_dir_guard("osbtk-ae-clear-cache").unwrap();
    let options = serde_json::json!({
        "offsets": [{ "offset": 500 }],
        "diskCache": true,
        "cacheDirectories": [directory.to_string_lossy()]
    });
    let (mut runtime, _) = cached_apply_runtime();
    let applied = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.applyGenerate", "options": options }),
    );
    assert_eq!(applied["ok"], true, "{applied}");
    assert_eq!(cache_files(&directory), 1);
    let response: Value =
        serde_json::from_str(&crate::exec::exec(r#"{"op":"AfterEffects.clearCache"}"#)).unwrap();
    assert_eq!(response["ok"], true, "{response}");
    assert_eq!(cache_files(&directory), 0);
}

#[test]
fn layer_sprite_lod_dof_fallbacks_swap_texture_and_report_state() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let layer = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
    );
    let sprite = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer2d.createSprite",
            "layer": layer,
            "texturePath": "sb/base.png",
            "dofLevel": 1,
            "lodLevel": 1,
            "dofSprites": [
                { "level": 1, "texturePath": "sb/dof.png", "opacity": 0.5 }
            ],
            "lodSprites": [
                { "level": 1, "texturePath": "sb/lod.png", "opacity": 0.75 }
            ]
        }),
    );
    assert!(sprite.get("error").is_none(), "{sprite}");
    let info = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite2d.info", "object": sprite }),
    );
    assert_eq!(info["dofSprites"].as_array().unwrap().len(), 1, "{info}");
    assert_eq!(info["lodSprites"].as_array().unwrap().len(), 1, "{info}");
    let state = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite2d.stateAt", "object": sprite, "time": 0 }),
    );
    assert_eq!(state["texturePath"], "sb/dof.png", "{state}");
    assert_eq!(state["dof"]["texturePath"], "sb/dof.png", "{state}");
    assert!(
        (state["opacity"].as_f64().unwrap() - 0.5).abs() < 1e-9,
        "{state}"
    );
    let lod = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite2d.lodAt", "object": sprite, "time": 0 }),
    );
    assert_eq!(lod["texturePath"], "sb/lod.png", "{lod}");
    let dof = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite2d.dofAt", "object": sprite, "time": 0 }),
    );
    assert_eq!(dof["texturePath"], "sb/dof.png", "{dof}");
    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.generate" }),
    );
    let foreground = storyboard["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["identifier"] == "Foreground")
        .unwrap();
    assert_eq!(
        foreground["sprites"][0]["texturePath"], "sb/dof.png",
        "{foreground}"
    );
    let disabled = run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite2d.configure", "object": sprite, "dofDisabled": true
        }),
    );
    assert_eq!(disabled["dofDisabled"], true, "{disabled}");
    let state = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite2d.stateAt", "object": sprite, "time": 0 }),
    );
    assert_eq!(state["texturePath"], "sb/lod.png", "{state}");
    assert!(
        (state["opacity"].as_f64().unwrap() - 0.75).abs() < 1e-9,
        "{state}"
    );
}

#[test]
fn layer3d_sprite_lod_dof_fallbacks_use_fallback_texture_in_bake() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let layer = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer3d", "name": "Foreground" }),
    );
    let sprite = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer3d.createSprite",
            "layer": layer,
            "texturePath": "sb/base.png",
            "dofLevel": 1,
            "lodLevel": 1,
            "lodSprites": [
                { "level": 1, "texturePath": "sb/lod.png", "opacity": 0.75 }
            ],
            "dofSprites": [
                { "level": 1, "texturePath": "sb/dof.png", "opacity": 0.5 }
            ]
        }),
    );
    assert!(sprite.get("error").is_none(), "{sprite}");
    let state = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite3d.stateAt", "object": sprite, "time": 0 }),
    );
    assert_eq!(state["texturePath"], "sb/dof.png", "{state}");
    assert_eq!(state["dof"]["texturePath"], "sb/dof.png", "{state}");
    let configured = run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite3d.configure", "object": sprite, "dofDisabled": true
        }),
    );
    assert_eq!(configured["dofDisabled"], true, "{configured}");
    let state = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite3d.stateAt", "object": sprite, "time": 0 }),
    );
    assert_eq!(state["texturePath"], "sb/lod.png", "{state}");
    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.generate" }),
    );
    let foreground = storyboard["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["identifier"] == "Foreground")
        .unwrap();
    assert_eq!(
        foreground["sprites"][0]["texturePath"], "sb/lod.png",
        "{foreground}"
    );
}

#[test]
fn effect_layer_operations_attach_recursively() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let layer = run(
        &mut runtime,
        serde_json::json!({ "op": "StoryboardObjectGenerator.createEffectLayer2d", "name": "Adjustments", "osbLayer": "Foreground" }),
    );
    assert_eq!(layer["name"], "Adjustments");
    let effect = serde_json::json!({
        "id": "ec.blur.gaussian",
        "name": "Gaussian Blur",
        "category": "Blur & Sharpen",
        "params": { "blurriness": 12.0 }
    });
    let added = run(
        &mut runtime,
        serde_json::json!({ "op": "EffectLayer2d.addEffect", "layer": layer, "effect": effect }),
    );
    assert_eq!(added["name"], "Gaussian Blur");
    assert_eq!(added["params"]["blurriness"], 12.0);
    let sprite = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer2d.createSprite", "layer": layer, "texturePath": "sb/dot.png" }),
    );
    assert_eq!(sprite["effects"][0]["name"], "Gaussian Blur");
    let effects = run(
        &mut runtime,
        serde_json::json!({ "op": "EffectLayer2d.getEffects", "layer": layer }),
    );
    assert_eq!(effects["effects"].as_array().unwrap().len(), 1);
    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.generate" }),
    );
    let adjustment = storyboard["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["identifier"] == "Adjustments")
        .unwrap();
    assert_eq!(adjustment["effects"][0]["name"], "Gaussian Blur");
    assert_eq!(
        adjustment["sprites"][0]["effects"][0]["name"],
        "Gaussian Blur"
    );
    let removed = run(
        &mut runtime,
        serde_json::json!({ "op": "EffectLayer2d.removeEffect", "layer": layer, "index": 0 }),
    );
    assert_eq!(removed["name"], "Gaussian Blur");
}

#[test]
fn effect_factory_operations_return_configured_effects() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let effect = run(
        &mut runtime,
        serde_json::json!({ "op": "BlurSharpenEffects.createGaussianBlur", "blurriness": 24.0, "dimensions": 1, "repeatEdge": false }),
    );
    assert_eq!(effect["id"], "ec.blur.gaussian");
    assert_eq!(effect["name"], "Gaussian Blur");
    assert_eq!(effect["category"], "Blur & Sharpen");
    assert_eq!(effect["params"]["blurriness"], 24.0);
    assert_eq!(effect["params"]["dimensions"], 1);
    assert_eq!(effect["params"]["repeatEdge"], false);
    let glow = run(
        &mut runtime,
        serde_json::json!({ "op": "StylizeEffects.createGlow" }),
    );
    assert_eq!(glow["id"], "ec.stylize.glow");
    assert!(glow["params"].is_object());
}

#[test]
fn camera3d_configure_merges_occlusion_options() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let info = run(
        &mut runtime,
        serde_json::json!({
            "op": "Camera3d.configure",
            "object": { "name": "cam" },
            "occlusion": { "method": "zBuffer", "frontFaceCulling": true, "3d": { "backfaceCulling": false } }
        }),
    );
    assert_eq!(info["occlusion"]["method"], "zBuffer");
    assert_eq!(info["occlusion"]["frontFaceCulling"], true);
}

#[test]
fn effect_layer_updates_refresh_existing_sprites_without_duplicates() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let _world = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.createWorld" }),
    );
    let layer = run(
        &mut runtime,
        serde_json::json!({ "op": "StoryboardObjectGenerator.createEffectLayer2d", "name": "Adjustments", "osbLayer": "Foreground" }),
    );
    let _sprite = run(
        &mut runtime,
        serde_json::json!({ "op": "Layer2d.createSprite", "layer": layer, "texturePath": "sb/dot.png" }),
    );
    let blur = serde_json::json!({ "id": "ec.blur.gaussian", "name": "Gaussian Blur", "category": "Blur & Sharpen", "params": { "blurriness": 12.0 } });
    let glow = serde_json::json!({ "id": "ec.stylize.glow", "name": "Glow", "category": "Stylize", "params": { "radius": 10.0 } });
    run(
        &mut runtime,
        serde_json::json!({ "op": "EffectLayer2d.addEffect", "layer": layer, "effect": blur }),
    );
    run(
        &mut runtime,
        serde_json::json!({ "op": "EffectLayer2d.addEffects", "layer": layer, "effects": [glow] }),
    );
    run(
        &mut runtime,
        serde_json::json!({ "op": "EffectLayer2d.removeEffect", "layer": layer, "index": 0 }),
    );
    let storyboard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.generate" }),
    );
    let adjustment = storyboard["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["identifier"] == "Adjustments")
        .unwrap();
    assert_eq!(adjustment["effects"].as_array().unwrap().len(), 1);
    assert_eq!(
        adjustment["sprites"][0]["effects"]
            .as_array()
            .unwrap()
            .len(),
        1
    );
}

/// Runs a request through the binary runtime entry and returns its result.
fn run_binary(runtime: &mut OsbTKRuntime, request: Value) -> Value {
    let bytes = crate::wire::encode_value_bytes(&request).unwrap();
    let frames = runtime_exec_binary(runtime, &bytes);
    assert_eq!(frames[0], crate::wire::FRAME_RESULT);
    crate::wire::decode_value(&frames[5..]).unwrap()
}

#[test]
fn binary_runtime_entry_matches_the_json_entry() {
    let osu = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n[Difficulty]\nSliderMultiplier: 1\n[TimingPoints]\n0,500,4,2,1,100,1,0\n[HitObjects]\n100,100,1000,1,0\n";
    let beatmap: Value = serde_json::from_str(&crate::exec::exec(
        &serde_json::json!({ "op": "Parsing.parseOsu", "text": osu }).to_string(),
    ))
    .unwrap();
    assert!(!needs_runtime("Beatmap.bpmAt"));
    assert!(needs_runtime("Layer2d.createSprite"));
    assert!(needs_runtime("Sprite2d.move"));
    assert!(needs_runtime("Generator.getLayer2d"));

    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    // A pure operation goes straight to typed dispatch, by name or by id.
    let by_name = serde_json::json!({ "op": "Beatmap.bpmAt", "beatmap": beatmap, "time": 10.0 });
    let by_id = serde_json::json!({
        "opId": crate::op_ids::OP_BEATMAP_BPM_AT,
        "beatmap": beatmap,
        "time": 10.0
    });
    let expected = run(&mut runtime, by_name.clone());
    assert_eq!(expected["value"], 120.0);
    assert_eq!(run_binary(&mut runtime, by_name), expected);
    assert_eq!(run_binary(&mut runtime, by_id), expected);

    // Runtime operations still reach the runtime state.
    let layer = run_binary(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
    );
    let sprite = run_binary(
        &mut runtime,
        serde_json::json!({ "op": "Layer2d.createSprite", "layer": layer, "texturePath": "sb/a.png" }),
    );
    assert!(sprite.get("error").is_none(), "{sprite}");
    assert_eq!(
        run_binary(&mut runtime, serde_json::json!({ "op": "Nope.missing" }))["error"]
            .as_str()
            .map(|error| error.contains("unknown")),
        Some(true)
    );
}
