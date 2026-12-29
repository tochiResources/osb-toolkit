use super::*;
use serde_json::json;

fn runtime_call(runtime: &mut OsbTKRuntime, value: Value) -> Value {
    serde_json::from_str(&runtime_exec(runtime, &value.to_string())).unwrap()
}

fn osu(version: &str, beat_ms: i32) -> Value {
    let text = format!(
        "osu file format v14\n\n[General]\nAudioFilename: audio.mp3\n[Metadata]\nTitle:Song\nArtist:Artist\nCreator:Mapper\nVersion:{version}\n[Difficulty]\nHPDrainRate:5\nCircleSize:4\nOverallDifficulty:6\nApproachRate:8\nSliderMultiplier:1.4\nSliderTickRate:1\n[TimingPoints]\n0,{beat_ms},4,1,1,100,1,0\n[HitObjects]\n256,192,1000,1,0,0:0:0:0:\n"
    );
    serde_json::to_value(Beatmap::from(&parse_osu(&text).unwrap())).unwrap()
}

#[test]
fn runtime_allows_many_scenes_but_only_one_world() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    let first = runtime_call(&mut runtime, json!({ "op": "Generator.createScene2d" }));
    assert!(first["isObject"] != true);
    assert!(first["root"].is_object());
    let world = runtime_call(
        &mut runtime,
        json!({ "op": "Generator.createWorld", "name": "main" }),
    );
    assert_eq!(world["name"], "main");
    let second = runtime_call(&mut runtime, json!({ "op": "Generator.createScene3d" }));
    assert!(second["nodes"].is_array());
    let scenes = runtime_call(&mut runtime, json!({ "op": "Generator.scenes" }));
    assert_eq!(scenes["count"], 2);
    let duplicate = runtime_call(&mut runtime, json!({ "op": "Generator.createWorld" }));
    assert!(duplicate["error"].is_string(), "duplicate = {duplicate}");
    let world_now = runtime_call(&mut runtime, json!({ "op": "Generator.world" }));
    assert_eq!(world_now["world"]["scenes"].as_array().unwrap().len(), 2);
}

#[test]
fn generator_queries_follow_active_timeline_mapset_and_difficulty() {
    let mut runtime = OsbTKRuntime::new(640.0, 480.0);
    runtime_call(&mut runtime, json!({ "op": "Generator.createWorld" }));
    let timeline = runtime_call(
        &mut runtime,
        json!({ "op": "Generator.createTimeline", "name": "context" }),
    );
    assert_eq!(timeline["name"], "context");
    let assigned = runtime_call(
        &mut runtime,
        json!({
            "op": "Generator.assignMapset",
            "mapset": { "name": "set", "beatmaps": [osu("Easy", 500), osu("Hard", 400)] }
        }),
    );
    assert_eq!(assigned["activeMapset"], "set");
    assert_eq!(assigned["activeDifficulty"], "Easy");
    assert_eq!(
        runtime_call(&mut runtime, json!({ "op": "Generator.bpmAt", "time": 0 }))["value"],
        120.0
    );
    let selected = runtime_call(
        &mut runtime,
        json!({ "op": "Generator.selectDifficulty", "difficulty": "Hard" }),
    );
    assert_eq!(selected["value"], true);
    assert_eq!(
        runtime_call(&mut runtime, json!({ "op": "Generator.bpmAt", "time": 0 }))["value"],
        150.0
    );
    let beatmap = runtime_call(&mut runtime, json!({ "op": "Generator.beatmap" }));
    assert_eq!(beatmap["version"], "Hard");
    assert_eq!(beatmap["title"], "Song");
    let info = runtime_call(
        &mut runtime,
        json!({ "op": "Generator.activeContext", "time": 0 }),
    );
    assert_eq!(info["activeDifficulty"], "Hard");
    assert!((info["bpm"].as_f64().unwrap() - 150.0).abs() < 1e-6);
    let existing = runtime_call(
        &mut runtime,
        json!({ "op": "Generator.selectBeatmap", "name": "Easy" }),
    );
    assert_eq!(existing["value"], true);
    assert_eq!(
        runtime_call(&mut runtime, json!({ "op": "Generator.bpmAt", "time": 0 }))["value"],
        120.0
    );
}
