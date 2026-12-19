use super::*;

fn run(runtime: &mut OsbTKRuntime, request: Value) -> Value {
    serde_json::from_str(&runtime_exec(runtime, &request.to_string())).unwrap()
}

fn sprite_count(runtime: &mut OsbTKRuntime) -> u64 {
    run(
        runtime,
        serde_json::json!({ "op": "Generator.spriteCount" }),
    )["spriteCount"]
        .as_u64()
        .unwrap()
}

#[test]
fn rollback_restores_the_storyboard_and_commit_keeps_it() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.beginTransaction" }),
    );
    run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/a.png" }),
    );
    assert_eq!(sprite_count(&mut runtime), 1);
    let rolled_back = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.rollbackTransaction" }),
    );
    assert_eq!(rolled_back["value"], true);
    assert_eq!(sprite_count(&mut runtime), 0);

    run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.beginTransaction" }),
    );
    run(
        &mut runtime,
        serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/b.png" }),
    );
    run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.commitTransaction" }),
    );
    assert_eq!(sprite_count(&mut runtime), 1);
}
#[test]
fn loads_mapsets_and_queries_beatmap_lists() {
    let dir = std::env::temp_dir().join("osbtk_g3_mapset_test");
    let _ = std::fs::remove_dir_all(&dir);
    std::fs::create_dir_all(&dir).unwrap();
    let template = |version: &str| {
        format!(
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n[Metadata]\nTitle:T\nArtist:A\nCreator:C\nVersion:{version}\n[TimingPoints]\n0,500,4,2,1,100,1,0\n2000,250,4,2,1,100,1,0\n2500,-50,4,2,1,100,0,0\n[HitObjects]\n100,100,1000,1,0\n200,200,1500,1,0\n"
        )
    };
    std::fs::write(dir.join("a.osu"), template("Easy")).unwrap();
    std::fs::write(dir.join("b.osu"), template("Hard")).unwrap();
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let loaded = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.loadMapset", "path": dir.to_string_lossy() }),
    );
    assert_eq!(loaded["count"], 2);
    let names: Vec<&str> = loaded["beatmaps"]
        .as_array()
        .unwrap()
        .iter()
        .map(|beatmap| beatmap["version"].as_str().unwrap())
        .collect();
    assert!(names.contains(&"Easy"));
    assert!(names.contains(&"Hard"));
    let count = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.beatmapCount" }),
    );
    assert_eq!(count["value"], 2.0);
    let hard = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getBeatmap", "name": "Hard" }),
    );
    assert_eq!(hard["version"], "Hard");
    let missing = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getBeatmap", "name": "Missing" }),
    );
    assert!(missing.is_null());
    let selected = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.selectBeatmap", "name": "Hard" }),
    );
    assert_eq!(selected["value"], true);
    let current = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.beatmap" }),
    );
    assert_eq!(current["version"], "Hard");
    let hit_objects = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.hitObjects" }),
    );
    assert_eq!(hit_objects["hitObjects"].as_array().unwrap().len(), 2);
    let control_points = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.controlPoints" }),
    );
    assert_eq!(control_points["controlPoints"].as_array().unwrap().len(), 3);
    let timing_points = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.timingPoints" }),
    );
    assert_eq!(timing_points["timingPoints"].as_array().unwrap().len(), 2);
    let ticks = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.timingTicks",
            "startTime": 0,
            "endTime": 2200,
            "snapDivisor": 1
        }),
    );
    assert!(!ticks["ticks"].as_array().unwrap().is_empty());

    let single = dir.join("a.osu");
    let file_loaded = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.loadBeatmapFile", "path": single.to_string_lossy() }),
    );
    assert_eq!(file_loaded["hitObjects"], 2);
    let current = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.beatmap" }),
    );
    assert_eq!(current["version"], "Easy");
    let _ = std::fs::remove_dir_all(&dir);
}
#[test]
fn edits_sprite_commands_state_and_bounds() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let handle = run(
        &mut runtime,
        serde_json::json!({
            "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/dot.png",
            "origin": "Centre", "position": { "x": 320, "y": 240 }
        }),
    );
    let layer = handle["layer"].as_u64().unwrap();
    let sprite = handle["sprite"].as_u64().unwrap();
    run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.command", "kind": "move", "layer": layer, "sprite": sprite,
            "startTime": 0, "endTime": 1000, "easing": "None",
            "startValue": { "kind": "vector2", "value": { "x": 0, "y": 0 } },
            "endValue": { "kind": "vector2", "value": { "x": 100, "y": 0 } }
        }),
    );
    run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.command", "kind": "fade", "layer": layer, "sprite": sprite,
            "startTime": 0, "endTime": 1000,
            "start": 0, "end": 1,
            "easing": [0.42, 0.0, 0.58, 1.0]
        }),
    );
    let state = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.stateAt", "layer": layer, "sprite": sprite, "time": 500 }),
    );
    assert_eq!(state["position"]["x"], 50.0);
    assert!((state["opacity"].as_f64().unwrap() - 0.5).abs() < 0.15);

    let commands = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.commands", "layer": layer, "sprite": sprite }),
    );
    assert_eq!(commands["commands"].as_array().unwrap().len(), 2);
    let fade = commands["commands"]
        .as_array()
        .unwrap()
        .iter()
        .find(|command| command["kind"] == "fade")
        .unwrap();
    assert_eq!(
        fade["easing"],
        serde_json::json!({ "x1": 0.42, "y1": 0.0, "x2": 0.58, "y2": 1.0 })
    );
    assert_eq!(fade["start"]["kind"], "scalar");

    let stats = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.commandStats", "layer": layer, "sprite": sprite }),
    );
    assert_eq!(stats["commandCount"], 2);
    assert_eq!(stats["commandCost"], 2.0);
    assert_eq!(stats["startTime"], 0.0);
    assert_eq!(stats["endTime"], 1000.0);
    assert_eq!(stats["hasMoveCommand"], true);
    assert_eq!(stats["hasFadeCommand"], true);
    assert_eq!(stats["hasIncompatibleCommands"], false);
    assert_eq!(stats["hasOverlappedCommands"], false);
    let active = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.isActive", "layer": layer, "sprite": sprite, "time": 500 }),
    );
    assert_eq!(active["value"], true);
    let inactive = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.isActive", "layer": layer, "sprite": sprite, "time": 1500 }),
    );
    assert_eq!(inactive["value"], false);
    let range = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.timeRange", "layer": layer, "sprite": sprite }),
    );
    assert_eq!(range["start"], 0.0);
    assert_eq!(range["end"], 1000.0);
    let bounds = run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.inScreenBounds", "layer": layer, "sprite": sprite,
            "time": 500, "size": { "x": 100, "y": 100 }
        }),
    );
    assert_eq!(bounds["value"], true);

    let updated = run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.setInitialState", "layer": layer, "sprite": sprite,
            "name": "Dot", "texturePath": "sb/new.png", "position": { "x": 10, "y": 20 },
            "exclude": true, "commandSplitThreshold": 5, "opacity": 0.5
        }),
    );
    assert_eq!(updated["name"], "Dot");
    assert_eq!(updated["texturePath"], "sb/new.png");
    assert_eq!(updated["position"]["x"], 10.0);
    assert_eq!(updated["exclude"], true);
    assert_eq!(updated["commandSplitThreshold"], 5.0);
    assert_eq!(updated["opacity"], 0.5);
    run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.setName", "layer": layer, "sprite": sprite, "name": "Renamed" }),
    );
    run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.setExclude", "layer": layer, "sprite": sprite, "exclude": false }),
    );
    let info = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.info", "layer": layer, "sprite": sprite }),
    );
    assert_eq!(info["name"], "Renamed");
    assert_eq!(info["exclude"], false);

    let cleared = run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.clearCommands", "layer": layer, "sprite": sprite,
            "kind": "fade", "fromTime": 200, "toTime": 800, "cleanCut": true
        }),
    );
    assert_eq!(cleared["value"], true);
    let stats = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.commandStats", "layer": layer, "sprite": sprite }),
    );
    let fade_stats = stats["byKind"]
        .as_array()
        .unwrap()
        .iter()
        .find(|entry| entry["kind"] == "fade")
        .unwrap();
    assert_eq!(fade_stats["count"], 2);
    let cleared_all = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.clearAllCommands", "layer": layer, "sprite": sprite }),
    );
    assert_eq!(cleared_all["value"], true);
    let empty = run(
        &mut runtime,
        serde_json::json!({ "op": "Sprite.commands", "layer": layer, "sprite": sprite }),
    );
    assert!(empty["commands"].as_array().unwrap().is_empty());
}
fn write_test_wav(path: &std::path::Path, sample_rate: u32) {
    let samples = sample_rate;
    let data_len = samples * 2;
    let mut bytes = Vec::with_capacity(44 + data_len as usize);
    bytes.extend_from_slice(b"RIFF");
    bytes.extend_from_slice(&(36 + data_len).to_le_bytes());
    bytes.extend_from_slice(b"WAVEfmt ");
    bytes.extend_from_slice(&16u32.to_le_bytes());
    bytes.extend_from_slice(&1u16.to_le_bytes());
    bytes.extend_from_slice(&1u16.to_le_bytes());
    bytes.extend_from_slice(&sample_rate.to_le_bytes());
    bytes.extend_from_slice(&(sample_rate * 2).to_le_bytes());
    bytes.extend_from_slice(&2u16.to_le_bytes());
    bytes.extend_from_slice(&16u16.to_le_bytes());
    bytes.extend_from_slice(b"data");
    bytes.extend_from_slice(&data_len.to_le_bytes());
    for index in 0..samples {
        let phase = 2.0 * std::f32::consts::PI * 440.0 * index as f32 / sample_rate as f32;
        let sample = (phase.sin() * 16000.0) as i16;
        bytes.extend_from_slice(&sample.to_le_bytes());
    }
    std::fs::write(path, bytes).unwrap();
}

#[test]
fn configures_generator_context_random_fft_and_paths() {
    let dir = std::env::temp_dir().join("osbtk_g6_context_test");
    let _ = std::fs::remove_dir_all(&dir);
    let project = dir.join("project");
    let mapset = dir.join("mapset");
    std::fs::create_dir_all(&project).unwrap();
    std::fs::create_dir_all(&mapset).unwrap();
    std::fs::write(project.join("notes.txt"), "project text").unwrap();
    std::fs::write(mapset.join("map.txt"), "mapset text").unwrap();
    write_test_wav(&mapset.join("song.wav"), 8000);
    let png: [u8; 69] = [
        137, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82, 0, 0, 0, 1, 0, 0, 0, 1, 8, 6,
        0, 0, 0, 31, 21, 196, 137, 0, 0, 0, 13, 73, 68, 65, 84, 120, 156, 99, 248, 255, 255, 63, 0,
        5, 254, 2, 254, 168, 103, 53, 223, 0, 0, 0, 0, 73, 69, 78, 68, 174, 66, 96, 130,
    ];
    std::fs::write(mapset.join("dot.png"), png).unwrap();

    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let info = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.configureContext",
            "name": "Effect",
            "baseName": "effect",
            "projectPath": project.to_string_lossy(),
            "mapsetPath": mapset.to_string_lossy(),
            "storyboardFolder": "sb",
            "multithreaded": true,
            "randomSeed": 42
        }),
    );
    assert_eq!(info["name"], "Effect");
    assert_eq!(info["baseName"], "effect");
    assert_eq!(info["storyboardFolder"], "sb");
    assert_eq!(info["multithreaded"], true);
    assert_eq!(info["randomSeed"], 42);
    assert_eq!(info["mapsetPath"], mapset.to_string_lossy().as_ref());
    assert_eq!(info["projectPath"], project.to_string_lossy().as_ref());

    let seeded = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.seed", "seed": 1234 }),
    );
    assert_eq!(seeded["seed"], 1234);
    let seed = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.randomSeed" }),
    );
    assert_eq!(seed["seed"], 1234);
    let first = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.random", "min": 0, "max": 1 }),
    )["value"]
        .as_f64()
        .unwrap();
    let first_int = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.randomInt", "min": 5, "max": 10 }),
    )["value"]
        .as_i64()
        .unwrap();
    assert!((5..10).contains(&first_int));
    run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.seed", "seed": 1234 }),
    );
    let repeated = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.random", "min": 0, "max": 1 }),
    )["value"]
        .as_f64()
        .unwrap();
    assert_eq!(first, repeated);
    let repeated_int = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.randomInt", "min": 5, "max": 10 }),
    )["value"]
        .as_i64()
        .unwrap();
    assert_eq!(first_int, repeated_int);

    let duration = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.loadAudio", "path": mapset.join("song.wav").to_string_lossy() }),
    );
    assert!((duration["audioDuration"].as_f64().unwrap() - 1000.0).abs() < 1.0);
    let frequency = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getFftFrequency" }),
    );
    assert_eq!(frequency["value"], 8000.0);
    let custom = run(
        &mut runtime,
        serde_json::json!({ "op": "Audio.getFftFrequency", "customFrequency": 1000 }),
    );
    assert_eq!(custom["value"], 1000.0);
    let legacy_fft = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getFft", "time": 0, "magnitudes": 8 }),
    );
    assert_eq!(legacy_fft["magnitudes"].as_array().unwrap().len(), 8);
    let advanced_fft = run(
        &mut runtime,
        serde_json::json!({
            "op": "Generator.getFft", "time": 0, "magnitudes": 8,
            "floatingPointValues": 64, "lengthMultiplier": 2,
            "frequencyCutoff": 2000, "easing": "None"
        }),
    );
    assert_eq!(advanced_fft["magnitudes"].as_array().unwrap().len(), 16);
    assert!(advanced_fft["magnitudes"]
        .as_array()
        .unwrap()
        .iter()
        .any(|value| value.as_f64().unwrap() > 0.0));

    run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.addDependency", "path": "notes.txt" }),
    );
    let watched = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.isWatched", "path": "notes.txt" }),
    );
    assert_eq!(watched["value"], true);
    let not_watched = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.isWatched", "path": "missing.txt" }),
    );
    assert_eq!(not_watched["value"], false);
    run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.log", "text": "one" }),
    );
    run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.log", "text": "two" }),
    );
    let log = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.logText" }),
    );
    assert_eq!(log["value"], "one\ntwo\n");
    run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.setLog", "text": "reset" }),
    );
    let log = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.logText" }),
    );
    assert_eq!(log["value"], "reset\n");

    let project_text = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.readProjectFile", "path": "notes.txt" }),
    );
    assert_eq!(project_text["value"], "project text");
    let mapset_text = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.readMapsetFile", "path": "map.txt" }),
    );
    assert_eq!(mapset_text["value"], "mapset text");
    let bitmap = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getMapsetBitmap", "path": "dot.png" }),
    );
    assert_eq!(bitmap["found"], true);
    assert_eq!(bitmap["width"], 1.0);
    assert_eq!(bitmap["height"], 1.0);
    let project_bitmap = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getProjectBitmap", "path": "notes.txt" }),
    );
    assert_eq!(project_bitmap["found"], false);
    let any_bitmap = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.getBitmap", "path": mapset.join("dot.png").to_string_lossy() }),
    );
    assert_eq!(any_bitmap["found"], true);

    let context = run(
        &mut runtime,
        serde_json::json!({ "op": "Generator.contextInfo" }),
    );
    assert_eq!(context["log"], "reset\n");
    assert_eq!(context["dependencies"][0], "notes.txt");
    assert_eq!(context["audioSampleRate"], 8000.0);
    assert_eq!(context["randomSeed"], 1234);
    let _ = std::fs::remove_dir_all(&dir);
}

#[test]
fn writes_sprites_and_samples_as_osb_with_settings() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let layer = runtime
        .storyboard
        .ensure_layer(osb_runtime::storyboarding::OsbLayer::Foreground);
    let sprite = runtime
        .storyboard
        .layer(osb_runtime::storyboarding::OsbLayer::Foreground)
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.initial_position = Vec2::new(10.26, 40.74);
    sprite.command_split_threshold = 2.0;
    for index in 0..3 {
        let start = index as f64 * 100.0;
        sprite.fade(
            start,
            start + 100.0,
            0.0,
            1.0,
            osb_runtime::animations::OsbEasing::None,
        );
    }
    let sample_layer = runtime
        .storyboard
        .layer(osb_runtime::storyboarding::OsbLayer::Foreground);
    sample_layer.create_sample("audio/hit.wav", 100.4, 80.0);

    let written = run(
        &mut runtime,
        serde_json::json!({
            "op": "Sprite.writeOsb",
            "layer": layer,
            "sprite": 0,
            "exportSettings": {
                "useFloatForTime": false,
                "numberPrecision": 1
            }
        }),
    );
    let text = written["value"].as_str().unwrap();
    assert_eq!(text.matches("Sprite,Foreground").count(), 2, "{text}");
    assert!(
        text.contains("Sprite,Foreground,Centre,\"sb/dot.png\",10.3,40.7"),
        "{text}"
    );
    assert!(text.contains("F,0,0,100,0,1"), "{text}");

    let sample = run(
        &mut runtime,
        serde_json::json!({
            "op": "Sample.writeOsb",
            "layer": layer,
            "sample": 0,
            "exportSettings": { "useFloatForTime": false }
        }),
    );
    assert_eq!(
        sample["value"].as_str().unwrap(),
        "Sample,100,Foreground,\"audio/hit.wav\",80\n"
    );
}
