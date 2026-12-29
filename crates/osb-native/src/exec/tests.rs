use super::*;

#[test]
fn reports_the_version() {
    let value: Value = serde_json::from_str(&exec(r#"{"op":"Engine.version"}"#)).unwrap();
    assert_eq!(value["version"], env!("CARGO_PKG_VERSION"));
}

#[test]
fn exposes_storyboard_field_and_playfield_conventions() {
    let call = |op: &str| -> Value {
        serde_json::from_str(&exec(&serde_json::json!({ "op": op }).to_string())).unwrap()
    };
    let compact = call("StoryboardField.getSizeCompact");
    assert_eq!(compact["x"], 640.0);
    assert_eq!(compact["y"], 480.0);
    let widescreen = call("StoryboardField.getSizeWidescreen");
    assert_eq!(widescreen["x"], 854.0);
    assert_eq!(widescreen["y"], 480.0);
    let bounds = call("StoryboardField.getBoundsWidescreen");
    assert_eq!(bounds["min"]["x"], -107.0);
    assert_eq!(bounds["max"]["x"], 747.0);

    let playfield = call("OsuPlayfield.getSize");
    assert_eq!(playfield["x"], 512.0);
    assert_eq!(playfield["y"], 384.0);
    let storyboard = call("OsuPlayfield.getStoryboardSize");
    assert_eq!(storyboard["x"], 640.0);
    assert_eq!(storyboard["y"], 480.0);
    let storyboard_widescreen = call("OsuPlayfield.getStoryboardWidescreenSize");
    assert_eq!(storyboard_widescreen["x"], 854.0);
    assert_eq!(storyboard_widescreen["y"], 480.0);
    let offset = call("OsuPlayfield.getStoryboardOffset");
    assert_eq!(offset["x"], 64.0);
    assert_eq!(offset["y"], 56.0);
    assert_eq!(
        call("OsuPlayfield.getHitobjectStackingOffset")["value"],
        6.4
    );
    assert_eq!(call("OsuPlayfield.getObjectRadius")["value"], 64.0);
    let bounds = call("OsuPlayfield.getStoryboardWidescreenBounds");
    assert_eq!(bounds["min"]["x"], -107.0);
    assert_eq!(bounds["max"]["x"], 747.0);
}

#[test]
fn parses_a_beatmap_summary() {
    let request = serde_json::json!({
        "op": "Parsing.parseOsu",
        "text": "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n\
                 [TimingPoints]\n0,500,4,2,1,100,1,0\n\
                 [HitObjects]\n256,192,1000,1,0\n"
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(value["audioFilename"], "song.mp3");
    assert_eq!(value["timingPoints"][0]["beatDuration"], 500.0);
    assert_eq!(value["timingPoints"][0]["bpm"], 120.0);
    assert_eq!(value["hitObjects"][0]["kind"], "Circle");
    assert_eq!(value["sliderMultiplier"], 1.4);
}

#[test]
fn parses_multi_segment_slider_segments_through_wire() {
    let request = serde_json::json!({
        "op": "Parsing.parseOsu",
        "text": "osu file format v128\n\n[HitObjects]\n63,301,1000,6,0,P|224:57|B|439:298|131:316|322:169|155:194,1,1040\n"
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    let slider = &value["hitObjects"][0]["slider"];
    assert_eq!(slider["curveType"], "perfect");
    assert_eq!(slider["segments"][0]["startIndex"], 0);
    assert_eq!(slider["segments"][0]["curveType"], "perfect");
    assert_eq!(slider["segments"][1]["startIndex"], 2);
    assert_eq!(slider["segments"][1]["curveType"], "bezier");
}

#[test]
fn parses_an_osb_summary() {
    let request = serde_json::json!({
        "op": "Parsing.parseOsb",
        "text": "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n"
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(value["spriteCount"], 1);
}

#[test]
fn forwards_progress_events_for_import_and_export() {
    use std::sync::{Arc, Mutex};
    let events = Arc::new(Mutex::new(Vec::<osb_core::progress::ProgressEvent>::new()));
    let sink = Arc::clone(&events);
    let request = serde_json::json!({
        "op": "IO.exportOsb",
        "text": "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,1000,1,1\n"
    })
    .to_string();
    let response = exec_with_progress(&request, move |event| {
        sink.lock()
            .unwrap()
            .push(serde_json::from_str(event).unwrap());
    });
    let value: Value = serde_json::from_str(&response).unwrap();
    assert!(value["value"]
        .as_str()
        .unwrap()
        .contains("Sprite,Foreground"));
    let events = events.lock().unwrap();
    assert_eq!(events.first().unwrap().phase, "start");
    assert_eq!(events.first().unwrap().operation, "IO.exportOsb");
    assert!(events.iter().any(|event| event.phase == "parse"));
    assert!(events.iter().any(|event| event.phase == "export"));
    assert!(events.iter().any(|event| {
        event.phase == "export"
            && event.message.as_deref().is_some_and(|message| {
                message.contains("layer Foreground") && message.contains("sb/dot.png")
            })
    }));
    let last = events.last().unwrap();
    assert_eq!(last.phase, "complete");
    assert!(last.done);
    assert_eq!(last.fraction, Some(1.0));
}

#[test]
fn progress_messages_name_planned_layers_and_compositions() {
    use std::sync::{Arc, Mutex};
    let osb = "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,1000,1,1\n";
    let storyboard: Value = serde_json::from_str(&exec(
        &serde_json::json!({ "op": "Parsing.parseStoryboard", "text": osb }).to_string(),
    ))
    .unwrap();

    let events = Arc::new(Mutex::new(Vec::<osb_core::progress::ProgressEvent>::new()));
    let sink = Arc::clone(&events);
    let request = serde_json::json!({
        "op": "ImportPlan.create",
        "storyboard": storyboard,
    })
    .to_string();
    let response = exec_with_progress(&request, move |event| {
        sink.lock()
            .unwrap()
            .push(serde_json::from_str(event).unwrap());
    });
    let value: Value = serde_json::from_str(&response).unwrap();
    assert_eq!(value["layers"].as_array().unwrap().len(), 1);
    let events = events.lock().unwrap();
    assert!(events.iter().any(|event| {
        event.phase == "plan"
            && event.message.as_deref().is_some_and(|message| {
                message.contains("layer Foreground") && message.contains("sb/dot.png")
            })
    }));
    assert!(events.iter().any(|event| {
        event.phase == "structure"
            && event
                .message
                .as_deref()
                .is_some_and(|message| message.contains("composition (Main)"))
    }));
    assert!(events.iter().any(|event| {
        event.phase == "structure"
            && event
                .message
                .as_deref()
                .is_some_and(|message| message.contains("composition (Foreground)"))
    }));
}

#[test]
fn rejects_unknown_operations() {
    let value: Value = serde_json::from_str(&exec(r#"{"op":"nope"}"#)).unwrap();
    assert!(value["error"].is_string());
}

#[test]
fn rejects_sprite_creation_outside_generators_layers_and_groups() {
    for op in [
        "Scene2d.createSprite",
        "Scene3d.createSprite",
        "Sprite2d.create",
        "Sprite3d.create",
    ] {
        let request = serde_json::json!({ "op": op }).to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert!(
            value["error"].is_string(),
            "{op} should be rejected: {value}"
        );
    }
}

#[test]
fn measures_a_curve() {
    let request = serde_json::json!({
        "op": "Curve.length",
        "curve": { "kind": "Linear", "points": [{ "x": 0.0, "y": 0.0 }, { "x": 100.0, "y": 0.0 }] }
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(value["value"], 100.0);

    let request = serde_json::json!({
        "op": "Curve.boundingBox",
        "curve": { "kind": "Quadratic", "points": [
            { "x": 0.0, "y": 0.0 }, { "x": 50.0, "y": 100.0 }, { "x": 100.0, "y": 0.0 }
        ] }
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(value["min"]["x"], 0.0);
    assert_eq!(value["max"]["x"], 100.0);
    assert!((value["max"]["y"].as_f64().unwrap() - 50.0).abs() < 1e-6);
}

#[test]
fn queries_and_samples_a_curve() {
    let curve = serde_json::json!({ "kind": "Linear", "points": [
        { "x": 0.0, "y": 0.0 }, { "x": 100.0, "y": 0.0 }
    ] });

    let request = serde_json::json!({ "op": "Curve.point", "curve": curve, "t": 0.5 }).to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(value["x"], 50.0);
    assert_eq!(value["y"], 0.0);

    let request =
        serde_json::json!({ "op": "Curve.tangent", "curve": curve, "t": 0.5 }).to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert!((value["x"].as_f64().unwrap() - 1.0).abs() < 1e-6);

    let request =
        serde_json::json!({ "op": "Curve.sample", "curve": curve, "count": 3 }).to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(value["points"].as_array().unwrap().len(), 3);
    assert_eq!(value["points"][2]["x"], 100.0);
}

#[test]
fn simplifies_a_polyline() {
    let request = serde_json::json!({
        "op": "Curve.simplify",
        "points": [
            { "x": 0.0, "y": 0.0 }, { "x": 1.0, "y": 0.05 },
            { "x": 2.0, "y": 0.0 }, { "x": 3.0, "y": 0.0 }
        ],
        "tolerance": 0.1
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(value["points"].as_array().unwrap().len(), 2);
    assert_eq!(value["points"][1]["x"], 3.0);
}

#[test]
fn reports_curve_normal_curvature_distance_and_offset() {
    let curve = serde_json::json!({ "kind": "Linear", "points": [
        { "x": 0.0, "y": 0.0 }, { "x": 100.0, "y": 0.0 }
    ] });

    let request = serde_json::json!({ "op": "Curve.normal", "curve": curve, "t": 0.5 }).to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert!(value["x"].as_f64().unwrap().abs() < 1e-6);
    assert!((value["y"].as_f64().unwrap().abs() - 1.0).abs() < 1e-6);

    let request =
        serde_json::json!({ "op": "Curve.curvature", "curve": curve, "t": 0.5 }).to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert!(value["value"].as_f64().unwrap().abs() < 1e-6);

    let request = serde_json::json!({
        "op": "Curve.distanceTo",
        "curve": curve,
        "point": { "x": 50.0, "y": 10.0 }
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert!((value["value"].as_f64().unwrap() - 10.0).abs() < 1e-6);

    let request =
        serde_json::json!({ "op": "Curve.offset", "curve": curve, "distance": 5.0 }).to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(value["points"].as_array().unwrap().len(), 2);
    assert!((value["points"][0]["y"].as_f64().unwrap().abs() - 5.0).abs() < 1e-6);
}

#[test]
fn diagnoses_artifacts() {
    let request = serde_json::json!({
        "op": "Diagnostics.diagnoseOsb",
        "text": "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,100,0,1\n"
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert!(value["diagnostics"].is_array());
    assert!(value["errorCount"].is_number());

    let request = serde_json::json!({
        "op": "Diagnostics.diagnoseOsu",
        "text": "osu file format v14\n\n[General]\nAudioFilename: \nMode: 0\n"
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert!(value["diagnostics"].is_array());
    assert!(value["errorCount"].as_u64().unwrap() >= 1);
}

#[test]
fn builds_scene_objects_and_generates_a_scene() {
    let sprite: Value = serde_json::from_str(&crate::scene_ops::scene3d_create_sprite(
        &serde_json::json!({ "texturePath": "sb/dot.png", "origin": 4 }),
    ))
    .unwrap();
    assert_eq!(sprite["kind"], "sprite", "{sprite}");
    let sprite = sprite.clone();

    let request = serde_json::json!({
        "op": "Object3d.addChild",
        "object": { "kind": "group", "name": "root" },
        "child": sprite
    })
    .to_string();
    let node: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(node["children"].as_array().unwrap().len(), 1);

    let request = serde_json::json!({
        "op": "Generator.generateScene",
        "scene": {
            "scene3d": {
                "nodes": [node],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
                "options": { "endTime": 0 }
            }
        }
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert!(value["layers"].is_array(), "{value}");
    let sprites = value["layers"]
        .as_array()
        .unwrap()
        .iter()
        .flat_map(|layer| layer["sprites"].as_array().unwrap())
        .count();
    assert_eq!(sprites, 1);
}

#[test]
fn parses_meshes_and_lays_out_text() {
    let request = serde_json::json!({
        "op": "Parsing.parseObj",
        "text": "v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n",
        "parseOptions": { "spritePath": "sb/tri.png", "bitmapSize": [64, 64] }
    })
    .to_string();
    let attr: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(attr["kind"], "mesh");
    assert_eq!(attr["vertices"].as_array().unwrap().len(), 3);
    assert_eq!(attr["faces"][0]["indices"], serde_json::json!([0, 1, 2]));

    let request = serde_json::json!({
        "op": "Text.layout",
        "text": "ab",
        "atlas": {
            "lineHeight": 10,
            "glyphs": {
                "a": { "sprite": "sb/a.png", "width": 10, "height": 10 },
                "b": { "sprite": "sb/b.png", "width": 10, "height": 10 }
            }
        }
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(value["glyphs"].as_array().unwrap().len(), 2);
    assert_eq!(value["glyphs"][1]["position"][0], 10.0);
}

#[test]
fn samples_scene_cameras_and_objects() {
    let request = serde_json::json!({
        "op": "Camera3d.stateAt",
        "camera": {
            "kind": "orthographic",
            "position": [{ "time": 0, "value": [0, 0, 5] }],
            "viewHeight": [{ "time": 0, "value": 480 }]
        },
        "time": 0
    })
    .to_string();
    let state: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert!((state["focusDistance"].as_f64().unwrap() - 1.6).abs() < 1e-6);

    let request = serde_json::json!({
        "op": "Object3d.stateAt",
        "node": {
            "kind": "group",
            "position": [{ "time": 0, "value": [2, 3, 4] }],
            "color": [{ "time": 0, "value": [1, 0.5, 0.25, 1] }]
        },
        "time": 0
    })
    .to_string();
    let state: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(state["worldTransform"]["m"][12], 2.0);
    assert_eq!(state["color"]["g"], 0.5);
}

#[test]
fn reads_beatmap_values() {
    let beatmap = serde_json::json!({
        "formatVersion": 14,
        "id": 0,
        "audioFilename": "song.mp3",
        "title": "T",
        "artist": "A",
        "creator": "C",
        "version": "V",
        "mode": 0,
        "approachRate": 5,
        "circleSize": 5,
        "overallDifficulty": 5,
        "hpDrainRate": 5,
        "sliderMultiplier": 1.4,
        "sliderTickRate": 1,
        "stackLeniency": 0.7,
        "comboColors": [],
        "backgroundPath": null,
        "bookmarks": [],
        "breaks": [],
        "timingPoints": [{ "time": 0, "beatDuration": 500, "speedMultiplier": 1, "bpm": 120, "beatPerMeasure": 4, "sampleSet": "Normal", "customSampleSet": 0, "volume": 100, "timingChange": true, "isKiai": false, "omitFirstBarLine": false, "effectFlags": 0 }],
        "hitObjects": []
    });
    let request = serde_json::json!({
        "op": "Beatmap.bpmAt",
        "beatmap": beatmap,
        "time": 100
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(value["value"], 120.0);
}

#[test]
fn optimizes_a_storyboard() {
    let request = serde_json::json!({
        "op": "Optimize.optimizeOsb",
        "text": "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n F,0,0,100,0,1\n",
        "options": { "deduplicate": true }
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    assert_eq!(value["stats"]["deduplicated"], 1);
    assert!(value["osb"].as_str().unwrap().contains("Sprite,Foreground"));
}
#[test]
fn every_openapi_operation_is_dispatched() {
    let spec: Value = std::thread::Builder::new()
        .stack_size(32 * 1024 * 1024)
        .spawn(|| serde_json::from_str::<Value>(&osb_api::openapi_json()).unwrap())
        .unwrap()
        .join()
        .unwrap();
    let mut runtime = crate::runtime::OsbTKRuntime::new(640.0, 480.0);
    let mut openapi_ops = std::collections::BTreeSet::new();
    for (_path, item) in spec["paths"].as_object().unwrap() {
        let op = item["post"]["operationId"].as_str().unwrap();
        openapi_ops.insert(op.to_string());
        // Cache clear operations are covered by dedicated tests; running them
        // here would clear the shared cache of tests running in parallel.
        // File/folder pickers would open an interactive native dialog.
        if matches!(op, "Generator.clearCache" | "AfterEffects.clearCache")
            || op.starts_with("IO.pick")
            || op.starts_with("IO.save")
        {
            continue;
        }
        // An empty `Sqlite.open` is valid and would create the default database
        // in the working directory; read-only, it only reports it missing.
        let request = if op == "Sqlite.open" {
            serde_json::json!({ "op": op, "readonly": true })
        } else {
            serde_json::json!({ "op": op })
        }
        .to_string();
        let mut response = exec(&request);
        if response.contains("unknown op") {
            response = crate::runtime::runtime_exec(&mut runtime, &request);
        }
        assert!(
            !response.contains("unknown op") && !response.contains("unknown runtime op"),
            "OpenAPI operation is not dispatched: {op} -> {response}"
        );
    }

    let mut dispatched = std::collections::BTreeSet::new();
    // The dispatchers: `exec` and `runtime`, as files or split modules.
    fn dispatcher_sources(path: &std::path::Path, out: &mut Vec<String>) {
        if path.is_dir() {
            let mut entries: Vec<_> = std::fs::read_dir(path)
                .unwrap()
                .map(|entry| entry.unwrap().path())
                .collect();
            entries.sort();
            for entry in entries {
                dispatcher_sources(&entry, out);
            }
        } else if path.extension().is_some_and(|ext| ext == "rs")
            && !path
                .file_stem()
                .is_some_and(|stem| stem.to_string_lossy().ends_with("tests"))
        {
            out.push(std::fs::read_to_string(path).unwrap());
        }
    }
    let src = std::path::Path::new(env!("CARGO_MANIFEST_DIR")).join("src");
    let mut sources = Vec::new();
    for name in ["exec", "runtime"] {
        for candidate in [src.join(format!("{name}.rs")), src.join(name)] {
            if candidate.exists() {
                dispatcher_sources(&candidate, &mut sources);
            }
        }
    }
    for source in &sources {
        for line in source
            .lines()
            .take_while(|line| !line.contains("#[cfg(test)]"))
        {
            if !line.contains("=>") && !line.contains(" | ") {
                continue;
            }
            let mut quoted = false;
            for part in line.split('"').skip(1).step_by(2) {
                quoted = !quoted;
                if quoted
                    && part.contains('.')
                    && !part.bytes().any(|byte| byte.is_ascii_whitespace())
                {
                    dispatched.insert(part.to_string());
                }
            }
        }
    }
    const INTERNAL_PROTOCOL_OPS: [&str; 4] = [
        "Engine.wireProtocol",
        "call.open",
        "call.next",
        "call.close",
    ];
    let missing_from_openapi: Vec<_> = dispatched
        .iter()
        .filter(|op| !INTERNAL_PROTOCOL_OPS.contains(&op.as_str()) && !openapi_ops.contains(*op))
        .cloned()
        .collect();
    assert!(
        missing_from_openapi.is_empty(),
        "native operations missing from OpenAPI: {missing_from_openapi:?}"
    );
}

#[test]
fn parses_a_beatmap_file() {
    let directory = osb_core::io::temp_dir_guard("osbtk_parse_osu_file_test").unwrap();
    let path = directory.join("parse.osu");
    std::fs::write(
        &path,
        "osu file format v14\n\n[General]\nAudioFilename: file.mp3\n[Metadata]\nTitle:File\nArtist:Artist\nCreator:Creator\nVersion:Hard\n[TimingPoints]\n0,500,4,2,1,100,1,0\n[HitObjects]\n100,100,1000,1,0\n",
    )
    .unwrap();
    let response = exec(
        &serde_json::json!({ "op": "IO.importOsu", "path": path.to_string_lossy() }).to_string(),
    );
    let _ = std::fs::remove_file(&path);
    let value: Value = serde_json::from_str(&response).unwrap();
    assert_eq!(value["audioFilename"], "file.mp3");
    assert_eq!(value["title"], "File");
}

#[test]
fn parses_resolves_and_detects_source_operations() {
    let orientation = exec(
        &serde_json::json!({
            "op": "Orientation.resolve",
            "orientation": { "mode": "legacy", "axis": "unitX" },
            "context": {
                "wvp": { "m": [1.0,0.0,0.0,0.0, 0.0,1.0,0.0,0.0, 0.0,0.0,1.0,0.0, 0.0,0.0,0.0,1.0] },
                "camera": {
                    "viewProjection": { "m": [1.0,0.0,0.0,0.0, 0.0,1.0,0.0,0.0, 0.0,0.0,1.0,0.0, 0.0,0.0,0.0,1.0] },
                    "aspectRatio": 1.0,
                    "focusDistance": 1.0,
                    "resolutionScale": 1.0,
                    "nearClip": 0.0,
                    "nearFade": 0.0,
                    "farFade": 100.0,
                    "farClip": 100.0,
                    "dofFocus": 0.0,
                    "dofRange": 0.0,
                    "dofMaxBlur": 0.0
                },
                "spriteScale": { "x": 1.0, "y": 1.0 },
                "worldScale": { "x": 1.0, "y": 1.0, "z": 1.0 },
                "rotationXyz": { "x": 0.0, "y": 0.0, "z": 0.0 },
                "w": 1.0
            }
        })
        .to_string(),
    );
    let orientation: Value = serde_json::from_str(&orientation).unwrap();
    assert!(!orientation["rotation"].is_null(), "{orientation}");

    let loop_result = exec(
        &serde_json::json!({
            "op": "Loop.detect",
            "samples": [
                { "time": 0.0, "value": 0.0 },
                { "time": 10.0, "value": 0.0 },
                { "time": 20.0, "value": 0.0 },
                { "time": 30.0, "value": 0.0 }
            ],
            "minPeriod": 10.0,
            "maxPeriod": 40.0,
            "tolerance": 0.001
        })
        .to_string(),
    );
    let loop_result: Value = serde_json::from_str(&loop_result).unwrap();
    assert_eq!(loop_result["detection"]["period"], 10.0);
}
#[test]
fn queries_beatmap_lists_difficulty_and_ticks() {
    let beatmap = serde_json::json!({
        "formatVersion": 14,
        "id": 0,
        "audioFilename": "song.mp3",
        "title": "T",
        "artist": "A",
        "creator": "C",
        "version": "V",
        "mode": 0,
        "approachRate": 9,
        "circleSize": 5,
        "overallDifficulty": 5,
        "hpDrainRate": 5,
        "sliderMultiplier": 1.4,
        "sliderTickRate": 1,
        "stackLeniency": 0.7,
        "comboColors": [],
        "backgroundPath": null,
        "bookmarks": [],
        "breaks": [],
        "timingPoints": [
            { "time": 0, "beatDuration": 500, "speedMultiplier": 1, "bpm": 120, "beatPerMeasure": 4, "sampleSet": "Normal", "customSampleSet": 0, "volume": 100, "timingChange": true, "isKiai": false, "omitFirstBarLine": false, "effectFlags": 0 },
            { "time": 1000, "beatDuration": 0, "speedMultiplier": 2, "bpm": 0, "beatPerMeasure": 4, "sampleSet": "Normal", "customSampleSet": 0, "volume": 100, "timingChange": false, "isKiai": false, "omitFirstBarLine": false, "effectFlags": 0 }
        ],
        "hitObjects": []
    });
    let difficulty = exec(
        &serde_json::json!({
            "op": "Beatmap.difficultyRange",
            "difficulty": 9,
            "min": 1800,
            "mid": 1200,
            "max": 450
        })
        .to_string(),
    );
    let difficulty: Value = serde_json::from_str(&difficulty).unwrap();
    assert_eq!(difficulty["value"], 600.0);
    let info = exec(&serde_json::json!({ "op": "Beatmap.info", "beatmap": beatmap }).to_string());
    let info: Value = serde_json::from_str(&info).unwrap();
    assert_eq!(info["version"], "V");
    let controls =
        exec(&serde_json::json!({ "op": "Beatmap.controlPoints", "beatmap": beatmap }).to_string());
    let controls: Value = serde_json::from_str(&controls).unwrap();
    assert_eq!(controls["controlPoints"].as_array().unwrap().len(), 2);
    let timing =
        exec(&serde_json::json!({ "op": "Beatmap.timingPoints", "beatmap": beatmap }).to_string());
    let timing: Value = serde_json::from_str(&timing).unwrap();
    assert_eq!(timing["timingPoints"].as_array().unwrap().len(), 1);
    let ticks = exec(
        &serde_json::json!({
            "op": "Beatmap.timingTicks",
            "beatmap": beatmap,
            "startTime": 0,
            "endTime": 1000,
            "snapDivisor": 1
        })
        .to_string(),
    );
    let ticks: Value = serde_json::from_str(&ticks).unwrap();
    assert_eq!(ticks["ticks"].as_array().unwrap().len(), 2);
}
#[test]
fn runs_typed_helper_operations() {
    let scaled = exec(
        &serde_json::json!({
            "op": "Keyframe.scaleKeyframes",
            "channel": { "keys": [
                { "time": 0, "value": [1] },
                { "time": 100, "value": [2] }
            ] },
            "factor": 3
        })
        .to_string(),
    );
    let scaled: Value = serde_json::from_str(&scaled).unwrap();
    assert_eq!(scaled["value"]["keys"][0]["value"][0], 3.0);
    assert_eq!(scaled["value"]["keys"][1]["value"][0], 6.0);

    let flattened = exec(
        &serde_json::json!({
            "op": "Keyframe.flatten",
            "channel": { "keys": [
                { "time": 0, "value": [0, 2] },
                { "time": 100, "value": [2, 4] }
            ] },
            "mode": "mean"
        })
        .to_string(),
    );
    let flattened: Value = serde_json::from_str(&flattened).unwrap();
    assert_eq!(
        flattened["value"]["keys"][0]["value"],
        serde_json::json!([1.0, 3.0])
    );

    let shifted = exec(
        &serde_json::json!({
            "op": "Command.shiftCommands",
            "commands": [{
                "kind": "fade",
                "startTime": 0,
                "endTime": 100,
                "easing": "None",
                "start": { "kind": "scalar", "value": 0 },
                "end": { "kind": "scalar", "value": 1 }
            }],
            "delta": 100
        })
        .to_string(),
    );
    let shifted: Value = serde_json::from_str(&shifted).unwrap();
    assert_eq!(shifted["value"][0]["startTime"], 100.0);
    assert_eq!(shifted["value"][0]["endTime"], 200.0);

    let lightened = exec(
        &serde_json::json!({
            "op": "Color.lighten",
            "color": { "r": 0.5, "g": 0.5, "b": 0.5, "a": 1.0 },
            "amount": 0.1
        })
        .to_string(),
    );
    let lightened: Value = serde_json::from_str(&lightened).unwrap();
    assert!(lightened["value"]["r"].as_f64().unwrap() > 0.5);

    let anchor = exec(
        &serde_json::json!({
            "op": "Origin.resolveAnchor",
            "origin": "Centre",
            "anchor": { "x": 10, "y": -5, "z": 0 },
            "width": 100,
            "height": 100
        })
        .to_string(),
    );
    let anchor: Value = serde_json::from_str(&anchor).unwrap();
    assert_eq!(anchor["value"]["x"], 60.0);
    assert_eq!(anchor["value"]["y"], 45.0);

    let eased = exec(
        &serde_json::json!({
            "op": "Easing.stretchEasing",
            "easing": "InQuad",
            "t": 50,
            "from": 0,
            "to": 100
        })
        .to_string(),
    );
    let eased: Value = serde_json::from_str(&eased).unwrap();
    assert!((eased["value"].as_f64().unwrap() - 0.25).abs() < 1e-6);

    let shifted_timeline = exec(
        &serde_json::json!({
            "op": "Timeline.shift",
            "timeline": { "clips": [{
                "start": 0,
                "channel": { "keys": [{ "time": 0, "value": [0] }] }
            }] },
            "delta": 100
        })
        .to_string(),
    );
    let shifted_timeline: Value = serde_json::from_str(&shifted_timeline).unwrap();
    assert_eq!(shifted_timeline["value"]["clips"][0]["start"], 100.0);
}

#[test]
fn supports_g8_3d_rotation_sorting_lineex_and_camera_helpers() {
    let line = crate::scene_ops::line3d_ex_create(&serde_json::json!({
        "texturePath": "sb/body.png",
        "edgeSprite": "sb/edge.png",
        "capSprite": "sb/cap.png",
        "startThickness": 1.0,
        "endThickness": 3.0,
        "orientedCaps": true
    }));
    let line: Value = serde_json::from_str(&line).unwrap();
    assert_eq!(line["kind"], "lineEx");
    assert_eq!(line["index"], 0);
    assert_eq!(line["edgeSprite"], "sb/edge.png");
    assert_eq!(line["capSprite"], "sb/cap.png");
    assert_eq!(line["startThickness"][0]["value"], 1.0);
    assert_eq!(line["endThickness"][0]["value"], 3.0);

    let state = exec(
        &serde_json::json!({
            "op": "Object3d.stateAt",
            "time": 500.0,
            "node": {
                "sprite": "sb/dot.png",
                "rotationX": [
                    { "time": 0.0, "value": 0.0 },
                    { "time": 1000.0, "value": 1.0 }
                ],
                "orientation": [
                    { "time": 0.0, "value": [0.0, 0.0, 0.0, 1.0] }
                ],
                "sorter": "byIndex",
                "drawBelowParent": true
            }
        })
        .to_string(),
    );
    let state: Value = serde_json::from_str(&state).unwrap();
    assert_eq!(state["time"], 500.0);
    assert!((state["rotationXyz"]["x"].as_f64().unwrap() - 0.5).abs() < 1e-6);
    let before = state["rotationBefore"]["x"].as_f64().unwrap();
    assert!((before - 0.4667).abs() < 1e-3, "before = {before}");

    let flipped = exec(
        &serde_json::json!({
            "op": "Mesh3d.rotationFlip",
            "state": state,
            "flip": true
        })
        .to_string(),
    );
    let flipped: Value = serde_json::from_str(&flipped).unwrap();
    assert!((flipped["rotationXyz"]["x"].as_f64().unwrap() + 0.5).abs() < 1e-6);

    let camera_input = serde_json::json!({
        "position": [{ "time": 0.0, "value": [0.0, 0.0, 5.0] }],
        "nearClip": [{ "time": 0.0, "value": 1.0 }],
        "farClip": [{ "time": 0.0, "value": 10.0 }]
    });
    let camera = exec(
        &serde_json::json!({
            "op": "Camera3d.stateAt",
            "time": 0.0,
            "camera": camera_input
        })
        .to_string(),
    );
    let camera: Value = serde_json::from_str(&camera).unwrap();
    let projected = exec(
        &serde_json::json!({
            "op": "Camera3d.toScreenSpace",
            "camera": camera,
            "transform": camera["viewProjection"],
            "point": { "x": 0.0, "y": 0.0, "z": 0.0 }
        })
        .to_string(),
    );
    let projected: Value = serde_json::from_str(&projected).unwrap();
    assert!((projected["x"].as_f64().unwrap() - 427.0).abs() < 1.0);
    assert!((projected["y"].as_f64().unwrap() - 240.0).abs() < 1.0);

    let linear = exec(
        &serde_json::json!({
            "op": "Camera3d.linearizeZ",
            "camera": camera,
            "z": 0.5
        })
        .to_string(),
    );
    let linear: Value = serde_json::from_str(&linear).unwrap();
    let expected = (2.0 * 1.0) / (10.0 + 1.0 - 0.5 * (10.0 - 1.0));
    assert!((linear["value"].as_f64().unwrap() - expected).abs() < 1e-6);

    let opacity = exec(
        &serde_json::json!({
            "op": "Camera3d.opacityAt",
            "camera": camera_input,
            "time": 0.0
        })
        .to_string(),
    );
    let opacity: Value = serde_json::from_str(&opacity).unwrap();
    assert!((opacity["value"].as_f64().unwrap() - 1.0).abs() < 1e-6);
}

#[test]
fn exports_osb_with_writer_settings_and_direct_model_ops() {
    let text = "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",10.26,40.74\n M,0,0,100.4,10.55,20.45,30.25,40.75\n";
    let request = serde_json::json!({
        "op": "IO.exportOsb",
        "text": text,
        "exportSettings": {
            "useFloatForMove": false,
            "useFloatForTime": false,
            "numberPrecision": 1
        }
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    let osb = value["value"].as_str().unwrap();
    assert!(
        osb.contains("Sprite,Foreground,Centre,\"sb/dot.png\",10.3,40.7"),
        "{osb}"
    );
    assert!(osb.contains("M,0,0,100,11,20,30,41"), "{osb}");

    let optimized = serde_json::json!({
        "op": "Optimize.optimizeOsb",
        "text": text,
        "options": { "deduplicate": true },
        "exportSettings": { "numberFormat": "F2", "useFloatForTime": false }
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&optimized)).unwrap();
    let osb = value["osb"].as_str().unwrap();
    assert!(osb.contains("10.26,40.74"), "{osb}");
    assert!(osb.contains("M,0,0,100,10.55,20.45,30.25,40.75"), "{osb}");
}

#[test]
fn io_write_operations_return_content_and_filepath() {
    let root = osb_core::io::temp_dir_guard("osbtk-io-exec").unwrap();
    let file = root.join("a.txt");
    let filepath = file.to_string_lossy().to_string();
    let root_path = root.to_string_lossy().to_string();
    let created: Value = serde_json::from_str(&exec(
        &serde_json::json!({ "op": "IO.createDirAll", "path": root_path }).to_string(),
    ))
    .unwrap();
    assert_eq!(created["ok"], true);

    let written: Value = serde_json::from_str(&exec(
        &serde_json::json!({
            "op": "IO.writeString",
            "path": filepath,
            "content": "hello"
        })
        .to_string(),
    ))
    .unwrap();
    assert_eq!(written["content"], "hello");
    assert_eq!(written["filepath"], filepath);
    assert_eq!(written["written"], true);

    let bytes: Value = serde_json::from_str(&exec(
        &serde_json::json!({
            "op": "IO.write",
            "path": format!("{filepath}.bin"),
            "content": [1, 2, 3]
        })
        .to_string(),
    ))
    .unwrap();
    assert_eq!(bytes["content"], serde_json::json!([1, 2, 3]));
    assert_eq!(bytes["filepath"], format!("{filepath}.bin"));

    let read: Value = serde_json::from_str(&exec(
        &serde_json::json!({ "op": "IO.readString", "path": filepath }).to_string(),
    ))
    .unwrap();
    assert_eq!(read["value"], "hello");

    let listed: Value = serde_json::from_str(&exec(
        &serde_json::json!({ "op": "IO.list", "path": root_path }).to_string(),
    ))
    .unwrap();
    assert_eq!(listed["entries"], serde_json::json!(["a.txt", "a.txt.bin"]));

    let call =
        |request: Value| -> Value { serde_json::from_str(&exec(&request.to_string())).unwrap() };
    let stat = call(serde_json::json!({ "op": "IO.stat", "path": filepath }));
    assert_eq!(stat["isFile"], true);
    assert_eq!(stat["isDir"], false);
    assert_eq!(stat["size"], 5.0);
    assert!(stat["modifiedMs"].as_f64().unwrap() > 1.6e12);

    let set = call(
        serde_json::json!({ "op": "IO.setModifiedTime", "path": filepath, "modifiedMs": 1.0e12 }),
    );
    assert_eq!(set["ok"], true);
    let modified = call(serde_json::json!({ "op": "IO.modifiedTime", "path": filepath }));
    assert_eq!(modified["value"].as_f64().unwrap().round(), 1.0e12);

    call(serde_json::json!({ "op": "IO.appendString", "path": filepath, "content": "!" }));
    call(serde_json::json!({ "op": "IO.append", "path": filepath, "content": [63] }));
    let appended = call(serde_json::json!({ "op": "IO.readString", "path": filepath }));
    assert_eq!(appended["value"], "hello!?");

    let touched =
        call(serde_json::json!({ "op": "IO.touch", "path": format!("{root_path}/sub-touch") }));
    assert_eq!(touched["ok"], true);
    let entries =
        call(serde_json::json!({ "op": "IO.listEntries", "path": root_path, "recursive": true }));
    let paths: Vec<&str> = entries["entries"]
        .as_array()
        .unwrap()
        .iter()
        .map(|e| e["path"].as_str().unwrap())
        .collect();
    assert_eq!(paths, vec!["a.txt", "a.txt.bin", "sub-touch"]);
    assert_eq!(entries["entries"][0]["stat"]["size"], 7.0);

    let absolute = call(serde_json::json!({ "op": "IO.absolute", "path": filepath }));
    assert!(absolute["value"].as_str().unwrap().ends_with("a.txt"));
    let missing =
        call(serde_json::json!({ "op": "IO.stat", "path": format!("{root_path}/missing") }));
    assert!(missing.get("error").is_some(), "{missing}");

    let _ = exec(&serde_json::json!({ "op": "IO.removeDirAll", "path": root_path }).to_string());

    let memory_path = format!("{root_path}-memory.txt");
    let memory_written: Value = serde_json::from_str(&exec(
        &serde_json::json!({
            "op": "IO.writeString",
            "path": memory_path,
            "content": "in-memory",
            "filesystem": "memory"
        })
        .to_string(),
    ))
    .unwrap();
    assert_eq!(memory_written["written"], false);
    assert_eq!(memory_written["content"], "in-memory");
    assert!(!std::path::Path::new(&memory_path).exists());
    let memory_read: Value = serde_json::from_str(&exec(
        &serde_json::json!({
            "op": "IO.readString",
            "path": memory_path,
            "filesystem": "memory"
        })
        .to_string(),
    ))
    .unwrap();
    assert_eq!(memory_read["value"], "in-memory");
    assert!(!std::path::Path::new(&memory_path).exists());
}

#[test]
fn raw_io_operations_keep_payload_out_of_metadata() {
    let root = osb_core::io::temp_dir_guard("osbtk-raw-io-exec").unwrap();
    let file = root.join("a.bin");
    let filepath = file.to_string_lossy().to_string();

    let (meta, bytes) = exec_blob(
        &serde_json::json!({ "op": "IO.writeSync", "path": filepath }).to_string(),
        &[1, 2, 3],
    );
    let written: Value = serde_json::from_str(&meta).unwrap();
    assert_eq!(written["written"], true);
    assert_eq!(written["filepath"], filepath);
    assert_eq!(bytes, vec![1, 2, 3]);

    let (meta, bytes) = exec_blob(
        &serde_json::json!({ "op": "IO.appendSync", "path": filepath }).to_string(),
        &[9],
    );
    let appended: Value = serde_json::from_str(&meta).unwrap();
    assert_eq!(appended["ok"], true);
    assert!(bytes.is_empty());

    let (meta, bytes) = exec_blob(
        &serde_json::json!({ "op": "IO.readBlobSync", "path": filepath }).to_string(),
        &[],
    );
    let blob: Value = serde_json::from_str(&meta).unwrap();
    assert_eq!(blob["mimeType"], "application/octet-stream");
    assert_eq!(bytes, vec![1, 2, 3, 9]);

    let memory_path = format!("{filepath}-memory");
    let (meta, bytes) = exec_blob(
        &serde_json::json!({
            "op": "IO.writeSync",
            "path": memory_path,
            "filesystem": "memory"
        })
        .to_string(),
        &[7],
    );
    let memory_written: Value = serde_json::from_str(&meta).unwrap();
    assert_eq!(memory_written["written"], false);
    assert_eq!(bytes, vec![7]);
    let (_, bytes) = exec_blob(
        &serde_json::json!({
            "op": "IO.readSync",
            "path": memory_path,
            "filesystem": "memory"
        })
        .to_string(),
        &[],
    );
    assert_eq!(bytes, vec![7]);
    assert!(!std::path::Path::new(&memory_path).exists());
}

#[test]
fn optimize_reduces_keyframes_and_commands_standalone() {
    let keys: Vec<Value> = (0..=10)
        .map(|i| serde_json::json!({ "time": i * 10, "value": [i, i * 2] }))
        .collect();
    let reduced: Value = serde_json::from_str(&exec(
        &serde_json::json!({ "op": "Optimize.reduceKeyframes", "keyframes": keys }).to_string(),
    ))
    .unwrap();
    assert_eq!(
        reduced["keyframes"].as_array().unwrap().len(),
        2,
        "{reduced}"
    );
    let smoothed: Value = serde_json::from_str(&exec(
        &serde_json::json!({ "op": "Optimize.smoothKeyframes", "keyframes": keys }).to_string(),
    ))
    .unwrap();
    assert_eq!(
        smoothed["keyframes"].as_array().unwrap().len(),
        11,
        "{smoothed}"
    );

    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", osb_runtime::storyboarding::OsbOrigin::Centre);
    for step in 0..10 {
        let t = step as f64 * 100.0;
        sprite.fade(
            t,
            t + 100.0,
            t / 1000.0,
            (t + 100.0) / 1000.0,
            osb_runtime::animations::OsbEasing::None,
        );
    }
    let model = osb_api::Storyboard::from(&storyboard);
    let result: Value = serde_json::from_str(&exec(
        &serde_json::json!({ "op": "Optimize.reduceCommands", "storyboard": model }).to_string(),
    ))
    .unwrap();
    assert_eq!(result["commandsBefore"], 10, "{result}");
    assert_eq!(result["commandsAfter"], 1, "{result}");
}

#[test]
fn sqlite_ops_round_trip_through_exec() {
    let call =
        |request: Value| -> Value { serde_json::from_str(&exec(&request.to_string())).unwrap() };
    assert!(call(serde_json::json!({ "op": "Sqlite.version" }))["value"]
        .as_str()
        .unwrap()
        .starts_with('3'));

    let handle =
        call(serde_json::json!({ "op": "Sqlite.open", "path": ":memory:" }))["handle"].clone();
    let batch = call(serde_json::json!({
        "op": "Sqlite.executeBatch",
        "handle": handle,
        "sql": "CREATE TABLE beatmaps (id INTEGER PRIMARY KEY, title TEXT, bpm REAL)"
    }));
    assert_eq!(batch["ok"], true);

    let inserted = call(serde_json::json!({
        "op": "Sqlite.execute",
        "handle": handle,
        "sql": "INSERT INTO beatmaps (title, bpm) VALUES (:title, :bpm)",
        "params": { "title": "Sincuvate", "bpm": 200.5 }
    }));
    assert_eq!(inserted["changes"], 1.0);
    assert_eq!(inserted["lastInsertRowid"], 1.0);

    let rows = call(serde_json::json!({
        "op": "Sqlite.query",
        "handle": handle,
        "sql": "SELECT title, bpm FROM beatmaps WHERE bpm > ?",
        "params": [100]
    }));
    assert_eq!(rows["columns"], serde_json::json!(["title", "bpm"]));
    assert_eq!(rows["rows"], serde_json::json!([["Sincuvate", 200.5]]));

    let exported = call(serde_json::json!({ "op": "Sqlite.serialize", "handle": handle }));
    assert_eq!(exported["content"].as_array().unwrap().len() % 512, 0);

    call(serde_json::json!({ "op": "Sqlite.setUserVersion", "handle": handle, "version": 7 }));
    assert_eq!(
        call(serde_json::json!({ "op": "Sqlite.userVersion", "handle": handle }))["value"],
        7.0
    );
    let defaults = call(serde_json::json!({ "op": "Sqlite.defaults" }));
    assert_eq!(defaults["path"], "osbtk.db");
    assert_eq!(defaults["table"], "osbtk_files");
    assert_eq!(defaults["columns"]["isDir"], "is_dir");
    let invalid = call(serde_json::json!({ "op": "Sqlite.setDefaults", "table": "bad name" }));
    assert!(invalid.get("error").is_some(), "{invalid}");

    let migrations = serde_json::json!([
        { "version": 9, "sql": "CREATE TABLE notes (body TEXT)" },
        { "version": 8, "sql": "CREATE TABLE tags (name TEXT)" },
    ]);
    let migrated = call(
        serde_json::json!({ "op": "Sqlite.migrate", "handle": handle, "migrations": migrations }),
    );
    assert_eq!(migrated["fromVersion"], 7, "{migrated}");
    assert_eq!(migrated["applied"], serde_json::json!([8, 9]));
    let again = call(
        serde_json::json!({ "op": "Sqlite.migrate", "handle": handle, "migrations": migrations }),
    );
    assert_eq!(again["applied"], serde_json::json!([]));

    // Mounting is process-wide and these tests run in parallel; osb-sqlite tests it.
    assert_eq!(
        call(serde_json::json!({ "op": "Sqlite.unmount" }))["ok"],
        true
    );

    let closed = call(serde_json::json!({ "op": "Sqlite.close", "handle": handle }));
    assert_eq!(closed["ok"], true);
    let gone =
        call(serde_json::json!({ "op": "Sqlite.query", "handle": handle, "sql": "SELECT 1" }));
    assert!(gone.get("error").is_some(), "{gone}");
}

#[test]
fn standalone_reduce_ops_bake_selected_easings() {
    let mut sb = osb_runtime::storyboarding::Storyboard::new();
    let sprite = sb
        .layer("Foreground")
        .create_sprite("sb/dot.png", osb_runtime::storyboarding::OsbOrigin::Centre);
    sprite.fade(
        0.0,
        1000.0,
        0.0,
        1.0,
        osb_runtime::animations::OsbEasing::OutQuad,
    );
    let wire = osb_api::Storyboard::from(&sb);
    let request = serde_json::json!({
        "op": "Optimize.reduceCommands",
        "storyboard": wire,
        "sampling": { "easingBake": { "mode": "named", "kinds": ["fade"], "timeStep": 100 } }
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    let layer = value["storyboard"]["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["identifier"] == "Foreground")
        .unwrap();
    let commands = layer["sprites"][0]["commands"].as_array().unwrap();
    assert!(commands.len() >= 4, "{commands:?}");
    assert!(
        commands.iter().all(|command| command["easing"] == "None"),
        "{commands:?}"
    );
    assert_eq!(commands.first().unwrap()["startTime"], 0.0);
    assert_eq!(commands.last().unwrap()["endTime"], 1000.0);

    // Cubic-bezier commands are converted when requested, and named easings
    // stay intact when the mode only selects cubic beziers.
    let mut sb = osb_runtime::storyboarding::Storyboard::new();
    let sprite = sb
        .layer("Foreground")
        .create_sprite("sb/dot.png", osb_runtime::storyboarding::OsbOrigin::Centre);
    sprite.fade(
        0.0,
        1000.0,
        0.0,
        1.0,
        osb_runtime::animations::OsbEasing::OutQuad,
    );
    sprite.set_last_cubic_bezier(
        osb_runtime::storyboarding::CommandType::Fade,
        Some(osb_runtime::animations::CubicBezierEasing::new(
            0.42, 0.0, 0.58, 1.0,
        )),
    );
    let wire = osb_api::Storyboard::from(&sb);
    let request = serde_json::json!({
        "op": "Optimize.reduceCommands",
        "storyboard": wire,
        "sampling": {
            "fade": { "algorithm": "Raw" },
            "easingBake": { "mode": "cubicBezier", "kinds": ["fade"], "timeStep": 100 }
        }
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    let layer = value["storyboard"]["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["identifier"] == "Foreground")
        .unwrap();
    let commands = layer["sprites"][0]["commands"].as_array().unwrap();
    assert!(commands.len() >= 4, "{commands:?}");
    assert!(
        commands.iter().all(|command| command["easing"] == "None"),
        "{commands:?}"
    );

    // Keyframe reduction: bake a named easing before reducing, preserving the
    // channel endpoints.
    let request = serde_json::json!({
        "op": "Optimize.reduceKeyframes",
        "keyframes": [
            { "time": 0.0, "value": [0.0], "easing": "OutQuad" },
            { "time": 1000.0, "value": [1.0] }
        ],
        "sampling": { "algorithm": "DouglasPeucker", "tolerance": 0.001 },
        "easingBake": { "mode": "named", "timeStep": 100 }
    })
    .to_string();
    let value: Value = serde_json::from_str(&exec(&request)).unwrap();
    let keys = value["keyframes"].as_array().unwrap();
    assert!(keys.len() >= 4, "{keys:?}");
    assert_eq!(keys.first().unwrap()["time"], 0.0);
    assert_eq!(keys.last().unwrap()["time"], 1000.0);
    assert!(
        keys.iter()
            .all(|key| key.get("easing").and_then(Value::as_str).is_none()),
        "{keys:?}"
    );
}

#[test]
fn queries_hit_object_positions() {
    let osu = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n[Difficulty]\nSliderMultiplier: 1\n[TimingPoints]\n0,500,4,2,1,100,1,0\n[HitObjects]\n100,100,1000,1,0\n";
    let mut beatmap: Value = serde_json::from_str(&exec(
        &serde_json::json!({ "op": "Parsing.parseOsu", "text": osu }).to_string(),
    ))
    .unwrap();
    beatmap["hitObjects"][0]["kind"] = serde_json::json!("Slider");
    beatmap["hitObjects"][0]["endTime"] = serde_json::json!(1500.0);
    beatmap["hitObjects"][0]["slider"] = serde_json::json!({
        "curveType": "linear",
        "controlPoints": [{ "x": 0.0, "y": 0.0 }, { "x": 100.0, "y": 0.0 }],
        "pixelLength": 100.0,
        "repeats": 1,
        "repeatCount": 0,
        "travelCount": 1,
        "travelDuration": 500.0,
        "tipPosition": { "x": 200.0, "y": 100.0 }
    });
    let position: Value = serde_json::from_str(&exec(
        &serde_json::json!({
            "op": "OsuPlayfield.hitObjectPositionAt",
            "hitObject": beatmap["hitObjects"][0],
            "time": 1250.0
        })
        .to_string(),
    ))
    .unwrap();
    assert!(
        (position["x"].as_f64().unwrap() - 150.0).abs() < 1e-6,
        "{position}"
    );
    assert!(
        (position["y"].as_f64().unwrap() - 100.0).abs() < 1e-6,
        "{position}"
    );
}

#[test]
fn picker_operations_parse_requests_and_report_unsupported_without_a_native_desktop() {
    let request = |op: &str, filesystem: &str| {
        serde_json::json!({
            "op": op,
            "filesystem": filesystem,
            "title": "Import",
            "initialDirectory": "/tmp",
            "suggestedName": "export.osb",
            "filters": [
                { "name": "Images", "extensions": ["png", ".jpg"] },
                { "name": "All files", "extensions": [] }
            ]
        })
        .to_string()
    };
    for op in [
        "IO.pickFile",
        "IO.pickFiles",
        "IO.pickFolder",
        "IO.pickFolders",
        "IO.pickFileSync",
        "IO.pickFilesSync",
        "IO.pickFolderSync",
        "IO.pickFoldersSync",
        "IO.saveFile",
        "IO.saveFileSync",
    ] {
        let value: Value = serde_json::from_str(&exec(&request(op, "memory"))).unwrap();
        let error = value["error"].as_str().unwrap_or_default();
        assert!(
            error.contains("native file picker is not available in this environment"),
            "{op}: {value}"
        );
    }
}

#[test]
fn lists_gpu_adapters_for_processing_options() {
    let value: Value = serde_json::from_str(&exec(r#"{"op":"Media.gpuAdapters"}"#)).unwrap();
    assert!(value["adapters"].is_array(), "{value}");
}

fn split_wire_frame(frame: &[u8]) -> (u8, &[u8]) {
    let len = u32::from_le_bytes(frame[1..5].try_into().unwrap()) as usize;
    (frame[0], &frame[5..5 + len])
}

#[test]
fn raw_sessions_stream_frames_and_release_slots() {
    let request = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Engine.version"),
        "filesystem": "memory",
    }))
    .unwrap();
    let opened = crate::call_open(&request);
    let (kind, payload) = split_wire_frame(&opened);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let decoded = crate::wire_de::from_wire_bytes::<serde_json::Value>(payload).unwrap();
    let session = decoded["session"].as_u64().unwrap() as u32;

    loop {
        let next = crate::call_next(session);
        let (kind, payload) = split_wire_frame(&next);
        if kind == crate::wire::FRAME_PROGRESS {
            continue;
        }
        assert_eq!(kind, crate::wire::FRAME_RESULT);
        let version = crate::wire_de::from_wire_bytes::<VersionResult>(payload).unwrap();
        assert_eq!(version.version, env!("CARGO_PKG_VERSION"));
        break;
    }

    let end = crate::call_next(session);
    let (kind, payload) = split_wire_frame(&end);
    assert_eq!(kind, crate::wire::FRAME_END);
    assert_eq!(payload, [crate::wire::TAG_NULL]);

    let closed = crate::call_close(session);
    let (kind, payload) = split_wire_frame(&closed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    assert_eq!(
        crate::wire_de::from_wire_bytes::<serde_json::Value>(payload).unwrap()["closed"],
        true
    );

    let missing = crate::call_next(session);
    let (kind, _) = split_wire_frame(&missing);
    assert_eq!(kind, crate::wire::FRAME_ERROR);
}

#[test]
fn call_open_next_close_ride_the_binary_request_surface() {
    let inner = serde_json::json!({ "opId": crate::op_ids::op_id("Engine.version") });
    let open_request = crate::wire::encode_value_bytes(&serde_json::json!({
        "op": "call.open",
        "request": inner,
    }))
    .unwrap();
    let opened = exec_binary(&open_request);
    let (kind, payload) = split_wire_frame(&opened);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let session = crate::wire_de::from_wire_bytes::<serde_json::Value>(payload).unwrap()["session"]
        .as_u64()
        .unwrap() as u32;

    let next_request = crate::wire::encode_value_bytes(&serde_json::json!({
        "op": "call.next",
        "session": session,
    }))
    .unwrap();
    loop {
        let next = exec_binary(&next_request);
        let (kind, payload) = split_wire_frame(&next);
        if kind == crate::wire::FRAME_PROGRESS {
            continue;
        }
        assert_eq!(kind, crate::wire::FRAME_RESULT);
        let version = crate::wire_de::from_wire_bytes::<VersionResult>(payload).unwrap();
        assert_eq!(version.version, env!("CARGO_PKG_VERSION"));
        break;
    }

    let end = exec_binary(&next_request);
    let (kind, _) = split_wire_frame(&end);
    assert_eq!(kind, crate::wire::FRAME_END);

    let close_request = crate::wire::encode_value_bytes(&serde_json::json!({
        "op": "call.close",
        "session": session,
    }))
    .unwrap();
    let closed = exec_binary(&close_request);
    let (kind, payload) = split_wire_frame(&closed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    assert_eq!(
        crate::wire_de::from_wire_bytes::<serde_json::Value>(payload).unwrap()["closed"],
        true
    );
}

#[test]
fn binary_dispatch_covers_easing_and_command_factories() {
    let apply = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Easing.applyEasing"),
        "easing": "InQuad",
        "t": 0.5,
    }))
    .unwrap();
    let framed = exec_binary(&apply);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let result = crate::wire_de::from_wire_bytes::<osb_api::EasingResult>(payload).unwrap();
    assert!((result.value - 0.25).abs() < 1e-6, "{result:?}");

    let stretch = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Easing.stretchEasing"),
        "easing": "InQuad",
        "t": 50.0,
        "from": 0.0,
        "to": 100.0,
    }))
    .unwrap();
    let framed = exec_binary(&stretch);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let stretched = crate::wire_de::from_wire_bytes::<osb_api::EasingResult>(payload).unwrap();
    assert!((stretched.value - 0.25).abs() < 1e-6, "{stretched:?}");

    let origin = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Origin.getOriginVector"),
        "origin": "Centre",
        "width": 100.0,
        "height": 100.0,
    }))
    .unwrap();
    let framed = exec_binary(&origin);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let resolved =
        crate::wire_de::from_wire_bytes::<osb_api::helper::Vector2Result>(payload).unwrap();
    assert!((resolved.value.x - 50.0).abs() < 1e-6, "{resolved:?}");

    let move_command = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Command.createMove"),
        "startTime": 100,
        "endTime": 200,
        "easing": "InQuad",
        "start": [0, 0],
        "end": [640, 480],
    }))
    .unwrap();
    let framed = exec_binary(&move_command);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let command = crate::wire_de::from_wire_bytes::<osb_api::StoryboardCommand>(payload).unwrap();
    assert_eq!(command.kind, osb_api::StoryboardCommandKind::Move);
    assert_eq!(command.start_time, 100.0);
    assert_eq!(command.end_time, 200.0);
}

#[test]
fn binary_dispatch_handles_layer_create_and_object_child_alias() {
    let create = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Layer2d.createSprite"),
        "layer": { "layer": 1, "name": "Foreground", "osbLayer": "Foreground" },
        "texturePath": "sb/dot.png",
        "origin": "Centre",
    }))
    .unwrap();
    let framed = exec_binary(&create);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let node = crate::wire_de::from_wire_bytes::<osb_api::Node2d>(payload).unwrap();
    assert_eq!(node.layer, Some(osb_api::OsbLayer::Foreground));
    assert_eq!(
        node.sprite
            .as_ref()
            .map(|sprite| sprite.texture_path.as_str()),
        Some("sb/dot.png")
    );

    let add_children = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Object2d.addChildren"),
        "object": {},
        "children": [],
    }))
    .unwrap();
    let framed = exec_binary(&add_children);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let node = crate::wire_de::from_wire_bytes::<osb_api::Node2d>(payload).unwrap();
    assert!(node.children.is_empty());
}

#[test]
fn binary_dispatch_covers_timeline_helpers() {
    let request = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Timeline.shift"),
        "timeline": {
            "clips": [{
                "start": 100.0,
                "channel": { "keys": [{ "time": 0.0, "value": [1.0] }] }
            }]
        },
        "delta": 50.0,
    }))
    .unwrap();
    let framed = exec_binary(&request);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let shifted =
        crate::wire_de::from_wire_bytes::<osb_api::helper::TimelineResult>(payload).unwrap();
    assert_eq!(shifted.value.clips.len(), 1);
    assert_eq!(shifted.value.clips[0].start, 150.0);

    let duration = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Timeline.duration"),
        "timeline": shifted.value,
    }))
    .unwrap();
    let framed = exec_binary(&duration);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let duration = crate::wire_de::from_wire_bytes::<osb_api::ScalarResult>(payload).unwrap();
    assert_eq!(duration.value, 150.0);
}

#[test]
fn binary_dispatch_covers_color_helpers() {
    let lighten = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Color.lighten"),
        "color": { "r": 0.5, "g": 0.5, "b": 0.5, "a": 1.0 },
        "amount": 0.1,
    }))
    .unwrap();
    let framed = exec_binary(&lighten);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let lightened =
        crate::wire_de::from_wire_bytes::<osb_api::helper::ColorResult>(payload).unwrap();
    assert!(lightened.value.r > 0.5, "{lightened:?}");

    let gradient = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Color.gradientChannel"),
        "stops": [
            { "offset": 0.0, "color": { "r": 1.0, "g": 0.0, "b": 0.0, "a": 1.0 } },
            { "offset": 1.0, "color": { "r": 0.0, "g": 0.0, "b": 1.0, "a": 1.0 } }
        ],
        "count": 3,
        "start": 0.0,
        "end": 100.0,
    }))
    .unwrap();
    let framed = exec_binary(&gradient);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let channel =
        crate::wire_de::from_wire_bytes::<osb_api::helper::ChannelResult>(payload).unwrap();
    assert_eq!(channel.value.keys.len(), 3);
}

#[test]
fn binary_dispatch_covers_command_helpers() {
    let command = osb_api::StoryboardCommand {
        kind: osb_api::StoryboardCommandKind::MoveX,
        start_time: 0.0,
        end_time: 100.0,
        easing: osb_api::EasingValue::OsbEasing(osb_api::OsbEasing::None),
        start: osb_api::CommandValue::Scalar(0.0),
        end: osb_api::CommandValue::Scalar(1.0),
    };
    let request = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Command.shiftCommands"),
        "commands": [command],
        "delta": 50.0,
    }))
    .unwrap();
    let framed = exec_binary(&request);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let shifted =
        crate::wire_de::from_wire_bytes::<osb_api::helper::CommandListResult>(payload).unwrap();
    assert_eq!(shifted.value.len(), 1);
    assert_eq!(shifted.value[0].start_time, 50.0);
    assert_eq!(shifted.value[0].end_time, 150.0);
}

#[test]
fn binary_dispatch_covers_keyframe_helpers() {
    let request = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Keyframe.scaleKeyframes"),
        "channel": { "keys": [
            { "time": 0.0, "value": [1.0, 2.0] },
            { "time": 100.0, "value": [3.0, 4.0] }
        ] },
        "factor": 2.0,
    }))
    .unwrap();
    let framed = exec_binary(&request);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let transformed = crate::wire_de::from_wire_bytes::<serde_json::Value>(payload).unwrap();
    assert_eq!(transformed["value"]["keys"][1]["value"][0], 6.0);

    let stagger = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Keyframe.stagger"),
        "index": 3,
        "step": 25.0,
    }))
    .unwrap();
    let framed = exec_binary(&stagger);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let scaled = crate::wire_de::from_wire_bytes::<osb_api::ScalarResult>(payload).unwrap();
    assert_eq!(scaled.value, 75.0);
}

#[test]
fn binary_dispatch_covers_effect_factories() {
    let request = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("ThreeDChannelEffects.create3DChannelExtract"),
        "channel": 2,
        "clampOutput": true,
    }))
    .unwrap();
    let framed = exec_binary(&request);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let effect = crate::wire_de::from_wire_bytes::<osb_api::Effect>(payload).unwrap();
    assert_eq!(effect.id, "ec.3d.channelextract");
    assert_eq!(effect.name, "3D Channel Extract");
    assert_eq!(
        effect
            .params
            .as_ref()
            .and_then(|params| params.get("channel"))
            .and_then(|value| value.as_i64()),
        Some(2)
    );
}

#[test]
fn binary_dispatch_covers_math_ops() {
    let request = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Math.clamp"),
        "value": 10.0,
        "min": 0.0,
        "max": 5.0,
    }))
    .unwrap();
    let framed = exec_binary(&request);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let result = crate::wire_de::from_wire_bytes::<osb_api::ScalarResult>(payload).unwrap();
    assert_eq!(result.value, 5.0);

    let vector = crate::wire::encode_value_bytes(&serde_json::json!({
        "opId": crate::op_ids::op_id("Vector2.add"),
        "a": { "x": 1.0, "y": 2.0 },
        "b": { "x": 3.0, "y": 4.0 },
    }))
    .unwrap();
    let framed = exec_binary(&vector);
    let (kind, payload) = split_wire_frame(&framed);
    assert_eq!(kind, crate::wire::FRAME_RESULT);
    let result = crate::wire_de::from_wire_bytes::<serde_json::Value>(payload).unwrap();
    assert_eq!(result["value"]["x"], 4.0);
    assert_eq!(result["value"]["y"], 6.0);
}

#[test]
fn binary_responses_keep_byte_fields_as_wire_bytes() {
    let result = osb_api::after_effects::AeWriteResult {
        bytes: vec![0, 1, 2, 255],
        report: Default::default(),
    };
    let payload = crate::wire_serde::to_wire_bytes(&result).unwrap();
    assert!(payload
        .windows(9)
        .any(|window| window == [crate::wire::TAG_BYTES, 4, 0, 0, 0, 0, 1, 2, 255]));
    let decoded: osb_api::after_effects::AeWriteResult =
        crate::wire_de::from_wire_bytes(&payload).unwrap();
    assert_eq!(decoded.bytes, vec![0, 1, 2, 255]);
}

#[test]
fn beatmap_api_exposes_slider_samples_and_hitsound_timeline() {
    let osu = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[Difficulty]\nOverallDifficulty: 10\nSliderMultiplier: 1.4\nSliderTickRate: 1\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n200,200,500,2,0,L|400:200,2,280,0|8|0,0:0|2:0:2:50|0:0,0:0:0:0:\n";
    let beatmap: Value = serde_json::from_str(&exec(
        &serde_json::json!({ "op": "Parsing.parseOsu", "text": osu }).to_string(),
    ))
    .unwrap();
    let object = &beatmap["hitObjects"][0];
    assert_eq!(object["slider"]["controlPoints"][0]["x"], 0.0);
    assert_eq!(object["slider"]["controlPoints"][1]["x"], 200.0);
    assert!((object["slider"]["pixelLength"].as_f64().unwrap() - 280.0).abs() < 1e-9);
    assert_eq!(object["endPosition"]["x"], 480.0);
    let nodes = object["nodeSamples"].as_array().expect("node samples");
    assert_eq!(nodes.len(), 3);
    assert_eq!(nodes[1]["additions"], 8);
    assert_eq!(nodes[1]["customSampleSet"], 2);
    assert_eq!(nodes[1]["volume"], 50.0);
    let result: Value = serde_json::from_str(&exec(
        &serde_json::json!({
            "op": "Beatmap.hitsounds",
            "beatmap": beatmap,
            "skinHitsounds": true
        })
        .to_string(),
    ))
    .unwrap();
    let samples = result["samples"].as_array().expect("samples");
    assert!(!samples.is_empty());
    assert!(samples
        .iter()
        .any(|sample| sample["name"].as_str().unwrap().ends_with("slidertick.wav")));
    assert!(samples
        .iter()
        .any(|sample| sample["name"].as_str().unwrap().ends_with("hitclap.wav")));
    let events = result["events"].as_array().expect("events");
    assert!(events.iter().any(|event| event["time"] == 500.0));
    let error = exec(
        &serde_json::json!({
            "op": "Beatmap.hitsounds",
            "beatmap": beatmap,
            "skinPath": "Z:/definitely-not-a-skin"
        })
        .to_string(),
    );
    assert!(error.contains("skin"), "{error}");
}

#[test]
fn beatmap_hitsounds_request_round_trips_wire_types() {
    let osu = "osu file format v14\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n256,192,500,1,0,0:0:0:0:\n";
    let beatmap: Value = serde_json::from_str(&exec(
        &serde_json::json!({ "op": "Parsing.parseOsu", "text": osu }).to_string(),
    ))
    .unwrap();
    let request = osb_api::BeatmapHitsoundRequest {
        beatmap: serde_json::from_value(beatmap).unwrap(),
        skin_path: None,
        mapset_path: None,
        skin_hitsounds: Some(false),
        audio_offset: Some(25.0),
    };
    let result = serde_json::from_str::<osb_api::HitsoundsResult>(&exec(
        &serde_json::to_value(serde_json::json!({
            "op": "Beatmap.hitsounds",
            "beatmap": request.beatmap,
            "skinHitsounds": false,
            "audioOffset": 25.0
        }))
        .unwrap()
        .to_string(),
    ))
    .unwrap();
    // osu!'s audio offset: a positive value plays hitsounds earlier.
    assert!(result.events.iter().any(|event| event.time == 475.0));
    assert!(result.samples.iter().all(|sample| !sample.name.is_empty()));
    let encoded = serde_json::to_value(&result).unwrap();
    assert!(encoded["samples"].is_array());
    assert!(encoded["events"].is_array());
}

/// Runs a request over the binary transport and returns its result value.
fn exec_binary_value(request: Value) -> Value {
    let framed = exec_binary(&crate::wire::encode_value_bytes(&request).unwrap());
    assert_eq!(framed[0], crate::wire::FRAME_RESULT);
    crate::wire::decode_value(&framed[5..]).unwrap()
}

#[test]
fn binary_transport_matches_json_for_operations_that_compose_other_operations() {
    // These handlers parse the text result of an inner operation; under the
    // binary sink that text must still be JSON.
    let camera = serde_json::json!({
        "position": [{ "time": 0.0, "value": [0.0, 0.0, 5.0] }],
        "nearClip": [{ "time": 0.0, "value": 1.0 }],
        "farClip": [{ "time": 0.0, "value": 10.0 }]
    });
    let sprite: Value = serde_json::from_str(&exec(
        &serde_json::json!({
            "op": "Layer3d.createSprite",
            "layer": { "layer": 3, "name": "Foreground", "osbLayer": "Foreground" },
            "texturePath": "sb/a.png"
        })
        .to_string(),
    ))
    .unwrap();
    assert!(sprite.get("error").is_none(), "{sprite}");
    let mut moved = sprite.clone();
    moved["opacity"] = serde_json::json!([{ "time": 0.0, "value": 0.25 }]);
    for request in [
        serde_json::json!({ "op": "Camera3d.opacityAt", "camera": camera, "time": 5.0 }),
        serde_json::json!({ "op": "Camera3d.positionAt", "camera": camera, "time": 0.0 }),
        serde_json::json!({ "op": "Sprite3d.opacityAt", "object": moved, "time": 0.0 }),
        serde_json::json!({ "op": "Sprite3d.positionAt", "object": moved, "time": 0.0 }),
        serde_json::json!({
            "op": "Layer3d.createSprite",
            "layer": { "layer": 3, "name": "Foreground", "osbLayer": "Foreground" },
            "texturePath": "sb/a.png"
        }),
    ] {
        let expected: Value = serde_json::from_str(&exec(&request.to_string())).unwrap();
        assert!(expected.get("error").is_none(), "{request}: {expected}");
        assert_eq!(exec_binary_value(request.clone()), expected, "{request}");
    }
}

/// Every operation must be reachable by op id too: the WASM and JS SDKs send
/// binary requests, so an op only the text path knows fails there with
/// `unknown op`.
#[test]
fn every_operation_dispatches_by_op_id() {
    let mut missing = Vec::new();
    let mut runtime = crate::runtime::OsbTKRuntime::new(640.0, 480.0);
    for &(id, op) in crate::op_ids::OPERATIONS {
        // Same exclusions as the text-path sweep: shared-cache clears and
        // interactive native dialogs.
        if matches!(op, "Generator.clearCache" | "AfterEffects.clearCache")
            || op.starts_with("IO.pick")
            || op.starts_with("IO.save")
        {
            continue;
        }
        let request = crate::wire::encode_value_bytes(&serde_json::json!({
            "opId": id,
            "filesystem": "memory",
        }))
        .unwrap();
        let (response, _) = super::binary_dispatch_once(&request, Some(id));
        if !response.contains("unknown op") {
            continue;
        }
        // Runtime-object ops (`Generator.*`, `Sprite.*`…) go through the
        // runtime's own binary entry point.
        let frames = crate::runtime::runtime_exec_binary(&mut runtime, &request);
        let text = String::from_utf8_lossy(&frames);
        if text.contains("unknown op") || text.contains("unknown runtime op") {
            missing.push(op);
        }
    }
    assert!(missing.is_empty(), "not dispatched by op id: {missing:?}");
}
