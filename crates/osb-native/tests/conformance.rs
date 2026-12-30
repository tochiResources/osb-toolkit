//! The exporter conformance corpus (`tests/fixtures/conformance`):
//! the golden `.osb` it wrote parses to the same objects, survives a round-trip
//! through the osb-toolkit writer, and its events inject into a `.osu`.

use serde_json::{json, Value};

fn fixture(name: &str) -> String {
    let path = format!(
        "{}/tests/fixtures/conformance/{name}",
        env!("CARGO_MANIFEST_DIR")
    );
    std::fs::read_to_string(path).unwrap().replace("\r\n", "\n")
}

fn call(request: Value) -> Value {
    serde_json::from_str(&osb_native::exec(&request.to_string())).unwrap()
}

fn parse(text: &str) -> Value {
    call(json!({ "op": "Parsing.parseStoryboard", "text": text }))
}

/// `(osb layer, texture path, command kinds)` per sprite, and samples, in order.
type Summary = (Vec<(String, String, Vec<String>)>, Vec<(String, String)>);

fn summary(storyboard: &Value) -> Summary {
    let mut sprites = Vec::new();
    let mut samples = Vec::new();
    for layer in storyboard["layers"].as_array().unwrap() {
        let osb_layer = layer["osbLayer"].as_str().unwrap().to_string();
        for sprite in layer["sprites"].as_array().unwrap() {
            let mut kinds: Vec<String> = sprite["commands"]
                .as_array()
                .unwrap()
                .iter()
                .map(|command| command["kind"].as_str().unwrap().to_string())
                .collect();
            kinds.sort();
            sprites.push((
                osb_layer.clone(),
                sprite["texturePath"].as_str().unwrap().to_string(),
                kinds,
            ));
        }
        for sample in layer["samples"].as_array().unwrap() {
            samples.push((
                osb_layer.clone(),
                sample["path"].as_str().unwrap().to_string(),
            ));
        }
    }
    (sprites, samples)
}

#[test]
fn parses_the_golden_osb_into_the_golden_objects() {
    let storyboard = parse(&fixture("golden.osb"));
    let (sprites, samples) = summary(&storyboard);
    let kinds = |list: &[&str]| list.iter().map(|kind| kind.to_string()).collect::<Vec<_>>();
    assert_eq!(
        sprites,
        vec![
            (
                "Background".to_string(),
                "sb/bg.png".to_string(),
                kinds(&["color", "fade", "move", "parameter"])
            ),
            (
                "Foreground".to_string(),
                "sb/seq/seq_.png".to_string(),
                kinds(&["scaleVec"])
            ),
        ]
    );
    assert_eq!(
        samples,
        vec![("Background".to_string(), "sb/hit.wav".to_string())]
    );
    let animation = storyboard["layers"]
        .as_array()
        .unwrap()
        .iter()
        .flat_map(|layer| layer["sprites"].as_array().unwrap())
        .find(|sprite| sprite["texturePath"] == "sb/seq/seq_.png")
        .unwrap();
    assert_eq!(animation["animation"]["frames"], 60);
    assert_eq!(animation["animation"]["frameDelay"], 1000.0 / 60.0);
}

#[test]
fn round_trips_the_golden_osb_through_the_writer() {
    let storyboard = parse(&fixture("golden.osb"));
    let exported = call(json!({ "op": "IO.exportStoryboard", "storyboard": storyboard }));
    let text = exported["value"].as_str().unwrap();
    assert_eq!(summary(&parse(text)), summary(&storyboard), "{text}");
}

#[test]
fn injects_difficulty_layers_into_the_osu_events() {
    let storyboard = parse(&fixture("golden.osb"));
    let osu = "osu file format v14\n\n[Events]\n//Background and Video events\n0,0,\"bg.jpg\",0,0\n\n[TimingPoints]\n0,500,4,2,0,100,1,0\n";
    let result = call(json!({
        "op": "IO.injectOsuEvents",
        "osu": osu,
        "storyboard": storyboard,
        "layers": ["Foreground"]
    }));
    let text = result["value"].as_str().unwrap();
    let events = text.split("[TimingPoints]").next().unwrap();
    assert!(events.contains("0,0,\"bg.jpg\",0,0"), "{text}");
    assert!(
        events.contains("Animation,Foreground,TopLeft,\"sb/seq/seq_.png\""),
        "{text}"
    );
    assert!(!events.contains("sb/bg.png"), "{text}");
    assert!(
        text.contains("[TimingPoints]\n0,500,4,2,0,100,1,0"),
        "{text}"
    );
}

fn golden_snapshot() -> Value {
    serde_json::from_str(&fixture("golden.snapshot.json")).unwrap()
}

#[test]
fn reads_the_golden_live_snapshot() {
    let project = golden_project();
    let main = &project["items"][0];
    assert_eq!(main["name"], "Main", "{project}");
    let layers = main["layers"].as_array().unwrap();
    let names: Vec<&str> = layers
        .iter()
        .map(|layer| layer["name"].as_str().unwrap())
        .collect();
    assert_eq!(names, ["bg", "seq", "hit"]);
    assert_eq!(layers[0]["osbLayer"], "Background");
    assert_eq!(layers[2]["layerType"], "Audio");
}

#[test]
fn parses_and_writes_after_effects_documents() {
    let xml = br#"<?xml version="1.0"?>
<AfterEffectsProject><head bdata="000000000f110e02"/><Fold><string>Root &amp; co</string></Fold><nhed bdata="00000000000000000000000000000002"/></AfterEffectsProject>"#;
    let document = call(json!({
        "op": "AfterEffects.parseDocument",
        "bytes": xml.to_vec(),
        "format": "aepx"
    }));
    assert!(document["error"].is_null(), "{document}");
    assert_eq!(document["chunks"].as_array().unwrap().len(), 3);
    let binary = call(json!({ "op": "AfterEffects.writeAep", "document": document }));
    assert!(binary["error"].is_null(), "{binary}");
    assert!(binary["report"]["lossless"].as_bool().unwrap());
    assert_eq!(binary["bytes"].as_array().unwrap()[0], 0x52);
    let reparsed = call(json!({
        "op": "AfterEffects.parseDocument",
        "bytes": binary["bytes"]
    }));
    assert_eq!(reparsed, document, "{reparsed}");
    let xml_again = call(json!({
        "op": "AfterEffects.writeAepx",
        "document": reparsed,
        "allowLosses": false
    }));
    assert!(xml_again["error"].is_null(), "{xml_again}");
    assert!(xml_again["report"]["lossless"].as_bool().unwrap());
    let reparsed_xml = call(json!({
        "op": "AfterEffects.parseDocument",
        "bytes": xml_again["bytes"],
        "format": "aepx"
    }));
    assert_eq!(reparsed_xml, document, "{reparsed_xml}");
}

#[test]
fn marks_the_built_storyboard_main_composition_as_imported() {
    let osb = "[Events]\nSprite,Foreground,Centre,\"dot.png\",100,100\n F,0,0,1000,1,0\n";
    let beatmap = std::env::temp_dir().join(format!("osb-marker-{}.osu", std::process::id()));
    std::fs::write(
        &beatmap,
        "osu file format v14\n\n[General]\nMode: 0\n\n[Difficulty]\nSliderMultiplier:1.4\n\n[Events]\n2,1500,4500\n\n[TimingPoints]\n0,500,4,2,0,100,1,0\n1000,-100,4,2,0,100,0,1\n2000,-100,4,2,0,100,0,0\n\n[HitObjects]\n256,192,1000,1,0,0:0:0:0:\n256,192,5000,1,0,0:0:0:0:\n",
    )
    .unwrap();
    let document = call(json!({
        "op": "AfterEffects.buildAep",
        "storyboard": parse(osb),
        "options": {
            "fps": 30,
            "beatmapPath": beatmap.to_string_lossy(),
            "mapsetPath": "C:\\Songs\\1 A - B",
            "markerParams": { "artist": "A", "title": "B" },
            "planOptions": { "composition": "Test", "width": 640, "height": 480 }
        }
    }));
    assert!(document.get("error").is_none(), "{document}");
    let binary = call(json!({ "op": "AfterEffects.writeAep", "document": document }));
    assert!(binary["report"]["lossless"].as_bool().unwrap(), "{binary}");
    let project = call(json!({ "op": "AfterEffects.parseAep", "bytes": binary["bytes"] }));
    let items = project["items"].as_array().unwrap();
    let marked: Vec<_> = items
        .iter()
        .filter(|item| {
            item["markers"]
                .as_array()
                .is_some_and(|markers| markers.iter().any(|m| m["comment"] == "AeToOsb.imported"))
        })
        .collect();
    assert_eq!(marked.len(), 1, "{items:?}");
    let _ = std::fs::remove_file(&beatmap);
    assert_eq!(marked[0]["name"], "(Main) Test");
    let markers: Vec<(String, f64)> = marked[0]["markers"]
        .as_array()
        .unwrap()
        .iter()
        .map(|m| {
            (
                m["comment"].as_str().unwrap().to_string(),
                m["time"].as_f64().unwrap(),
            )
        })
        .collect();
    assert_eq!(
        markers,
        vec![
            ("AeToOsb.imported".to_string(), 0.0),
            // The 1 s kiai shares its start with `AeToOsb.start` and has no text.
            ("AeToOsb.start".to_string(), 1000.0),
            ("break".to_string(), 1500.0),
            ("AeToOsb.end".to_string(), 5000.0),
        ]
    );
    let foreground = items
        .iter()
        .find(|item| item["name"] == "(Foreground) Test")
        .expect("foreground composition");
    let comments: Vec<&str> = foreground["markers"]
        .as_array()
        .unwrap()
        .iter()
        .map(|m| m["comment"].as_str().unwrap())
        .collect();
    assert_eq!(comments, ["AeToOsb.start", "break", "AeToOsb.end"]);
    // "Update Markers From Source": the main comp's layer referencing the
    // foreground comp carries the same markers, at the same times.
    let reference = marked[0]["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["name"] == "(Foreground) Test")
        .expect("foreground layer in the main composition");
    let layer_markers: Vec<(&str, f64)> = reference["markers"]
        .as_array()
        .unwrap()
        .iter()
        .map(|m| (m["comment"].as_str().unwrap(), m["time"].as_f64().unwrap()))
        .collect();
    let comp_markers: Vec<(&str, f64)> = foreground["markers"]
        .as_array()
        .unwrap()
        .iter()
        .map(|m| (m["comment"].as_str().unwrap(), m["time"].as_f64().unwrap()))
        .collect();
    assert_eq!(layer_markers, comp_markers);
}

#[test]
fn aep_plan_sampling_sets_layer_quality_and_sampling() {
    let osb = "[Events]\nSprite,Foreground,Centre,\"a.png\",0,0\n F,0,0,1000,1\nSprite,Foreground,Centre,\"b.png\",0,0\n F,0,0,1000,1\n";
    let mut plan = call(json!({
        "op": "ImportPlan.create",
        "text": osb,
        "options": { "sampling": "bicubic", "detectLoops": false }
    }));
    assert_eq!(plan["sampling"], "bicubic", "{plan}");
    assert!(plan["layers"][0].get("sampling").is_none(), "{plan}");
    plan["layers"][0]["sampling"] = json!("bilinear");
    let document = call(json!({
        "op": "AfterEffects.buildAep",
        "plan": plan,
        "options": { "fps": 30 }
    }));
    let binary = call(json!({ "op": "AfterEffects.writeAep", "document": document }));
    let project = call(json!({ "op": "AfterEffects.parseAep", "bytes": binary["bytes"] }));
    let layers: Vec<Value> = project["items"]
        .as_array()
        .unwrap()
        .iter()
        .filter_map(|item| item["layers"].as_array())
        .flatten()
        .cloned()
        .collect();
    let sampling = |name: &str| {
        let layer = layers
            .iter()
            .find(|layer| layer["name"] == name)
            .unwrap_or_else(|| panic!("layer {name} missing"));
        assert_eq!(layer["quality"], "best", "{layer}");
        layer["sampling"].as_str().unwrap().to_string()
    };
    assert_eq!(sampling("a"), "bilinear");
    assert_eq!(sampling("b"), "bicubic");
}

#[test]
fn import_plan_defaults_layer_sampling_without_explicit_mode() {
    let plan = call(json!({
        "op": "ImportPlan.create",
        "text": "[Events]\nSprite,Foreground,Centre,\"a.png\",0,0\n F,0,0,1000,1\n",
        "options": { "mapsetPath": "Z:/missing-mapset" }
    }));
    assert!(plan["sampling"].is_null(), "{plan}");
    assert_eq!(plan["layers"][0]["sampling"], "bilinear", "{plan}");
    // An explicit sampling mode stays at the composition level.
    let explicit = call(json!({
        "op": "ImportPlan.create",
        "text": "[Events]\nSprite,Foreground,Centre,\"a.png\",0,0\n F,0,0,1000,1\n",
        "options": { "mapsetPath": "Z:/missing-mapset", "sampling": "draft" }
    }));
    assert_eq!(explicit["sampling"], "draft", "{explicit}");
    assert!(
        explicit["layers"][0].get("sampling").is_none(),
        "{explicit}"
    );
}

#[test]
fn builds_an_executable_aep_from_storyboard_and_plan() {
    let osb = "[Events]\nSprite,Foreground,Centre,\"dot.png\",100,100\n M,0,0,1000,100,200,300,400\n V,0,0,1000,1,1,2,0.5\n R,0,0,1000,0,180\n F,0,0,1000,1,0\n";
    let storyboard = parse(osb);
    let document = call(json!({
        "op": "AfterEffects.buildAep",
        "storyboard": storyboard,
        "options": { "fps": 30, "planOptions": { "composition": "Test", "width": 640, "height": 480 } }
    }));
    assert!(document.get("error").is_none(), "{document}");
    assert!(document["chunks"]
        .as_array()
        .is_some_and(|chunks| !chunks.is_empty()));
    let binary = call(json!({ "op": "AfterEffects.writeAep", "document": document }));
    assert!(binary["report"]["lossless"].as_bool().unwrap(), "{binary}");
    assert_eq!(binary["bytes"][0], 0x52);
    let project = call(json!({ "op": "AfterEffects.parseAep", "bytes": binary["bytes"] }));
    assert!(project.get("error").is_none(), "{project}");
    let items = project["items"].as_array().unwrap();
    let foreground = items
        .iter()
        .find(|item| item["name"] == "(Foreground) Test")
        .expect("foreground composition");
    let layer = foreground["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["name"] == "dot")
        .expect("sprite layer");
    // Import plans default large or unmeasured sprites to Bilinear.
    assert_eq!(layer["quality"], "best", "{layer}");
    assert_eq!(layer["sampling"], "bilinear", "{layer}");
    let channels = layer["channels"].as_array().unwrap();
    let channel = |property: &str, axis: &str| {
        channels
            .iter()
            .find(|channel| channel["property"] == property && channel["axis"] == axis)
            .unwrap_or_else(|| panic!("missing channel {property}/{axis}: {channels:?}"))
    };
    let position_x = channel("position", "x");
    let keys = position_x["keyframes"].as_array().unwrap();
    assert!(keys.len() >= 2, "{position_x}");
    assert_eq!(keys[0]["value"], 100.0);
    assert_eq!(keys.last().unwrap()["value"], 300.0);
    let position_y = channel("position", "y");
    let y_keys = position_y["keyframes"].as_array().unwrap();
    assert_eq!(y_keys[0]["value"], 200.0);
    assert_eq!(y_keys.last().unwrap()["value"], 400.0);
    assert_eq!(
        channel("scale", "x")["keyframes"]
            .as_array()
            .unwrap()
            .last()
            .unwrap()["value"],
        2.0
    );
    assert_eq!(
        channel("scale", "y")["keyframes"]
            .as_array()
            .unwrap()
            .last()
            .unwrap()["value"],
        0.5
    );
    assert_eq!(
        channel("rotation", "")["keyframes"]
            .as_array()
            .unwrap()
            .last()
            .unwrap()["value"],
        180.0
    );
    assert_eq!(
        channel("opacity", "")["keyframes"]
            .as_array()
            .unwrap()
            .last()
            .unwrap()["value"],
        0.0
    );

    // The same builder accepts an already planned import.
    let golden = parse(&fixture("golden.osb"));
    let plan = call(json!({
        "op": "ImportPlan.create",
        "storyboard": golden,
        "options": { "composition": "Golden", "includeAudio": true, "audioPath": "assets/song.mp3" }
    }));
    let planned_document = call(json!({
        "op": "AfterEffects.buildAep",
        "plan": plan,
        "options": { "fps": 30 }
    }));
    assert!(
        planned_document.get("error").is_none(),
        "{planned_document}"
    );
    let planned_binary = call(json!({
        "op": "AfterEffects.writeAep",
        "document": planned_document
    }));
    let planned_project = call(json!({
        "op": "AfterEffects.parseAep",
        "bytes": planned_binary["bytes"]
    }));
    let planned_items = planned_project["items"].as_array().unwrap();
    assert!(planned_items
        .iter()
        .any(|item| item["name"] == "(Main) Golden"));
    assert!(planned_items
        .iter()
        .any(|item| item["name"] == "(Samples) Golden"));
    assert!(planned_items
        .iter()
        .any(|item| item["name"] == "(Background) Golden"));
    let main = planned_items
        .iter()
        .find(|item| item["name"] == "(Main) Golden")
        .unwrap();
    let main_layers = main["layers"].as_array().unwrap();
    assert!(main_layers
        .iter()
        .any(|layer| layer["name"] == "(Samples) Golden"));
    assert!(main_layers.iter().any(|layer| layer["name"] == "song.mp3"));
    let background = planned_items
        .iter()
        .find(|item| item["name"] == "(Background) Golden")
        .unwrap();
    assert!(background["layers"]
        .as_array()
        .unwrap()
        .iter()
        .any(|layer| layer["name"] == "bg"));
}

#[test]
fn builds_aep_with_top_to_bottom_layers_and_resolved_footage_paths() {
    let osb = r#"[Events]
Sprite,Background,Centre,"img\back.png",100,100
Sprite,Background,Centre,"img\front.png",100,100
Sprite,Fail,Centre,"fail.png",100,100
Sprite,Pass,Centre,"pass.png",100,100
Sprite,Foreground,Centre,"fg.png",100,100
Animation,Foreground,Centre,"seq\anim.png",100,100,2,100,LoopForever
 F,0,0,200,1,1
Sprite,Overlay,Centre,"ov.png",100,100
Sample,0,0,"hits\hit.wav",100
"#;
    let mapset = r"D:\osu!\Songs\2608562 Test";
    let document = call(json!({
        "op": "AfterEffects.buildAep",
        "storyboard": parse(osb),
        "options": {
            "fps": 30,
            "mapsetPath": mapset,
            "planOptions": {
                "composition": "Order",
                "includeAudio": true,
                "audioPath": "song.mp3",
                "width": 640,
                "height": 480
            }
        }
    }));
    assert!(document.get("error").is_none(), "{document}");
    let output =
        std::env::temp_dir().join(format!("osbtk-aep-build-order-{}.aep", std::process::id()));
    let output_text = output.to_string_lossy().into_owned();
    let written = call(json!({
        "op": "AfterEffects.writeAep",
        "document": document,
        "path": output_text
    }));
    assert!(written.get("error").is_none(), "{written}");
    let bytes = std::fs::read(&output).unwrap();
    let _ = std::fs::remove_file(&output);

    let parsed = osb_ae::AeDocument::parse_aep(&bytes).unwrap();
    let view = parsed.view().unwrap();
    let items = view.all_items();
    let layer_names = |name: &str| -> Vec<String> {
        items
            .iter()
            .copied()
            .find(|item| item.name().as_deref() == Some(name))
            .and_then(|item| item.comp())
            .map(|comp| comp.layers().filter_map(|layer| layer.name()).collect())
            .unwrap_or_default()
    };
    assert_eq!(
        layer_names("(Main) Order"),
        [
            "(Samples) Order",
            "(Overlay) Order",
            "(Foreground) Order",
            "(Pass) Order",
            "(Fail) Order",
            "(Background) Order",
            "song.mp3",
        ]
    );
    assert_eq!(
        layer_names("(Background) Order"),
        ["front", "back", "song.mp3"]
    );
    assert_eq!(
        layer_names("(Foreground) Order"),
        ["anim", "fg", "song.mp3"]
    );

    let footage = |name: &str| {
        items
            .iter()
            .copied()
            .find(|item| item.name().as_deref() == Some(name))
            .and_then(|item| item.footage())
            .unwrap_or_else(|| panic!("missing footage {name}"))
    };
    let expected = |relative: &str| format!("{mapset}\\{relative}");
    assert_eq!(
        footage("back.png").path.as_deref(),
        Some(expected(r"img\back.png").as_str())
    );
    assert_eq!(
        footage("front.png").path.as_deref(),
        Some(expected(r"img\front.png").as_str())
    );
    assert_eq!(
        footage("anim0.png").path.as_deref(),
        Some(expected(r"seq").as_str())
    );
    let sequence_footage = footage("anim0.png");
    let frame_rate = sequence_footage.frame_rate();
    assert!((frame_rate - 10.0).abs() < 1e-6);
    assert_eq!(
        sequence_footage.duration,
        Some(osb_ae::typed::Rational::new(1, 5).unwrap())
    );
    assert_eq!(
        footage("song.mp3").path.as_deref(),
        Some(expected("song.mp3").as_str())
    );
    assert_eq!(
        footage("hit.wav").path.as_deref(),
        Some(expected(r"hits\hit.wav").as_str())
    );
    let sequence = items
        .iter()
        .copied()
        .find(|item| item.name().as_deref() == Some("anim0.png"))
        .and_then(|item| item.sequence_info())
        .expect("sequence info");
    assert_eq!(sequence.prefix, "anim");
    assert_eq!(sequence.suffix, ".png");
    assert_eq!((sequence.start, sequence.end, sequence.digits), (0, 1, 1));
    assert_eq!(sequence.file_name(1), "anim1.png");
    assert!(sequence.files.is_empty());
}

#[test]
fn builds_audio_footage_with_decoder_metadata() {
    let dir = std::env::temp_dir().join(format!("osbtk-aep-audio-{}", std::process::id()));
    std::fs::create_dir_all(&dir).unwrap();
    let wav_path = dir.join("hit.wav");
    let frames = 80u32;
    let rate = 8_000u32;
    let data_len = frames * 2;
    let mut wav = Vec::new();
    wav.extend_from_slice(b"RIFF");
    wav.extend_from_slice(&(36 + data_len).to_le_bytes());
    wav.extend_from_slice(b"WAVEfmt ");
    wav.extend_from_slice(&16u32.to_le_bytes());
    wav.extend_from_slice(&1u16.to_le_bytes());
    wav.extend_from_slice(&1u16.to_le_bytes());
    wav.extend_from_slice(&rate.to_le_bytes());
    wav.extend_from_slice(&(rate * 2).to_le_bytes());
    wav.extend_from_slice(&2u16.to_le_bytes());
    wav.extend_from_slice(&16u16.to_le_bytes());
    wav.extend_from_slice(b"data");
    wav.extend_from_slice(&data_len.to_le_bytes());
    wav.extend(std::iter::repeat_n(0u8, data_len as usize));
    std::fs::write(&wav_path, &wav).unwrap();
    let mapset = dir.to_string_lossy().into_owned();
    let osb = "[Events]\nSample,0,0,\"hit.wav\",100\n";
    let document = call(json!({
        "op": "AfterEffects.buildAep",
        "storyboard": parse(osb),
        "options": {
            "fps": 30,
            "mapsetPath": mapset,
            "planOptions": {
                "composition": "Audio",
                "includeAudio": true,
                "audioPath": "hit.wav",
                "width": 640,
                "height": 480
            }
        }
    }));
    assert!(document.get("error").is_none(), "{document}");
    let output = dir.join("audio.aep");
    let written = call(json!({
        "op": "AfterEffects.writeAep",
        "document": document,
        "path": output.to_string_lossy()
    }));
    assert!(written.get("error").is_none(), "{written}");
    let bytes = std::fs::read(&output).unwrap();
    let parsed = osb_ae::AeDocument::parse_aep(&bytes).unwrap();
    let view = parsed.view().unwrap();
    let items = view.all_items();
    let footage = items
        .iter()
        .copied()
        .find(|item| item.name().as_deref() == Some("hit.wav"))
        .and_then(|item| item.footage())
        .expect("audio footage");
    assert_eq!(footage.file_type, "WAVE");
    assert_eq!(footage.width, 0);
    assert_eq!(footage.height, 0);
    assert_eq!(footage.audio_sample_rate, Some(f64::from(rate)));
    let duration = footage.duration.expect("audio duration");
    assert_eq!(duration.num, i64::from(frames));
    assert_eq!(duration.den, i64::from(rate));
    assert_eq!(footage.file_size, wav.len() as u32);
    let _ = std::fs::remove_dir_all(&dir);
}

#[test]
fn round_trips_animation_sequences_and_trigger_markers_through_aep() {
    let osb = "[Events]\nAnimation,Foreground,Centre,\"sb/anim.png\",100,100,4,100,LoopForever\n F,0,0,400,1,1\n T,hit,0,400\n  S,0,0,100,1,2\n";
    let storyboard = parse(osb);
    let document = call(json!({
        "op": "AfterEffects.buildAep",
        "storyboard": storyboard,
        "options": { "fps": 30, "planOptions": { "composition": "Seq", "width": 640, "height": 480 } }
    }));
    assert!(document.get("error").is_none(), "{document}");
    let binary = call(json!({ "op": "AfterEffects.writeAep", "document": document }));
    assert!(binary["error"].is_null(), "{binary}");
    let project = call(json!({ "op": "AfterEffects.parseAep", "bytes": binary["bytes"] }));
    assert!(project.get("error").is_none(), "{project}");
    let foreground = project["items"]
        .as_array()
        .unwrap()
        .iter()
        .find(|item| item["name"] == "(Foreground) Seq")
        .expect("foreground composition");
    let layer = foreground["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["name"] == "anim")
        .expect("animation layer");
    assert_eq!(layer["layerType"], "Sequence", "{layer}");
    assert_eq!(layer["autoGen"], true, "{layer}");
    assert_eq!(layer["path"], "sb/anim.png", "{layer}");
    assert_eq!(layer["frameRate"], 10.0, "{layer}");
    assert!(
        layer["markers"]
            .as_array()
            .unwrap()
            .iter()
            .any(|marker| marker["comment"] == "trigger;hit;0"),
        "{layer}"
    );

    let baked = call(json!({
        "op": "ImportPlan.bakeAeProject",
        "project": project,
        "options": { "composition": "(Foreground) Seq" }
    }));
    assert!(baked.get("error").is_none(), "{baked}");
    let sprite = baked["storyboard"]["layers"]
        .as_array()
        .unwrap()
        .iter()
        .flat_map(|layer| layer["sprites"].as_array().unwrap())
        .find(|sprite| sprite["texturePath"] == "sb/anim.png")
        .expect("baked animation sprite");
    assert_eq!(sprite["animation"]["frames"], 4, "{sprite}");
    assert_eq!(sprite["animation"]["frameDelay"], 100.0, "{sprite}");
    assert_eq!(sprite["origin"], "Centre", "{sprite}");
    assert!(
        sprite["triggers"]
            .as_array()
            .unwrap()
            .iter()
            .any(|trigger| trigger["name"] == "hit"),
        "{sprite}"
    );
}

#[test]
fn looping_animation_commands_use_time_remapping_expressions() {
    let osb = "[Events]\nAnimation,Foreground,Centre,\"sb/loop.png\",100,100,4,100,LoopForever\n F,0,0,400,1,1\nAnimation,Foreground,Centre,\"sb/once.png\",200,200,3,50,LoopOnce\n F,0,0,400,1,1\n";
    let storyboard = parse(osb);
    let document = call(json!({
        "op": "AfterEffects.buildAep",
        "storyboard": storyboard,
        "options": { "fps": 30, "planOptions": { "composition": "Loops", "width": 640, "height": 480 } }
    }));
    assert!(document.get("error").is_none(), "{document}");
    let binary = call(json!({ "op": "AfterEffects.writeAep", "document": document }));
    assert!(binary["error"].is_null(), "{binary}");
    let project = call(json!({ "op": "AfterEffects.parseAep", "bytes": binary["bytes"] }));
    assert!(project.get("error").is_none(), "{project}");
    let foreground = project["items"]
        .as_array()
        .unwrap()
        .iter()
        .find(|item| item["name"] == "(Foreground) Loops")
        .expect("foreground composition");
    let layers = foreground["layers"].as_array().unwrap();

    let check = |name: &str, expected_keys: usize, expected_cycle_ms: f64| {
        let layer = layers
            .iter()
            .find(|layer| layer["name"] == name)
            .unwrap_or_else(|| panic!("missing layer {name}: {foreground}"));
        assert_eq!(layer["layerType"], "Sequence", "{layer}");
        let remap = &layer["timeRemap"];
        assert_eq!(remap["enabled"], true, "{layer}");
        let keys = remap["keys"].as_array().unwrap();
        assert_eq!(keys.len(), expected_keys, "{layer}");
        assert_eq!(keys[0]["time"], 0.0, "{layer}");
        assert_eq!(keys[0]["value"], 0.0, "{layer}");
        let cycle = keys[1]["value"].as_f64().unwrap();
        assert!(
            (cycle - expected_cycle_ms).abs() < 1e-6,
            "{cycle} vs {expected_cycle_ms}: {layer}"
        );
        let expressions = layer["expressions"].as_array().unwrap();
        let expression = expressions
            .iter()
            .find(|expression| {
                expression["property"] == "timeremapping"
                    || expression["matchName"] == "ADBE Time Remapping"
            })
            .unwrap_or_else(|| panic!("no time remap expression: {layer}"));
        assert_eq!(expression["enabled"], true, "{layer}");
        let source = expression["source"].as_str().unwrap();
        assert!(source.contains("Math.floor"), "{source}");
        assert!(source.contains("inPoint"), "{source}");
        source
    };

    let forever = check("loop", 2, 400.0);
    assert!(forever.contains('%'), "{forever}");
    assert!(forever.contains("0.400000000"), "{forever}");
    let once = check("once", 2, 150.0);
    assert!(once.contains("Math.min"), "{once}");
    assert!(once.contains("0.050000000"), "{once}");
    assert!(once.contains(", 2)"), "{once}");

    let baked = call(json!({
        "op": "ImportPlan.bakeAeProject",
        "project": project,
        "options": { "composition": "(Foreground) Loops" }
    }));
    assert!(baked.get("error").is_none(), "{baked}");
    let bakes = baked["storyboard"]["layers"]
        .as_array()
        .unwrap()
        .iter()
        .flat_map(|layer| layer["sprites"].as_array().unwrap())
        .collect::<Vec<_>>();
    let baked_forever = bakes
        .iter()
        .find(|sprite| sprite["texturePath"] == "sb/loop.png")
        .unwrap();
    assert_eq!(baked_forever["animation"]["loopType"], "LoopForever");
    let baked_once = bakes
        .iter()
        .find(|sprite| sprite["texturePath"] == "sb/once.png")
        .unwrap();
    assert_eq!(baked_once["animation"]["loopType"], "LoopOnce");
}

/// Builds `osb` into an `.aep`, parses it back and bakes the composition.
fn aep_round_trip(
    osb: &str,
    options: serde_json::Value,
) -> (serde_json::Value, serde_json::Value, serde_json::Value) {
    let mut options = options;
    options["fps"] = json!(60);
    options["planOptions"] = json!({ "composition": "Loop", "width": 640, "height": 480 });
    let document = call(json!({
        "op": "AfterEffects.buildAep",
        "storyboard": parse(osb),
        "options": options
    }));
    assert!(document.get("error").is_none(), "{document}");
    let binary = call(json!({ "op": "AfterEffects.writeAep", "document": document }));
    assert!(binary["error"].is_null(), "{binary}");
    let project = call(json!({ "op": "AfterEffects.parseAep", "bytes": binary["bytes"] }));
    assert!(project.get("error").is_none(), "{project}");
    let baked = call(json!({
        "op": "ImportPlan.bakeAeProject",
        "project": project,
        "options": { "composition": "(Foreground) Loop" }
    }));
    assert!(baked.get("error").is_none(), "{baked}");
    let sprite = baked["storyboard"]["layers"]
        .as_array()
        .unwrap()
        .iter()
        .flat_map(|layer| layer["sprites"].as_array().unwrap())
        .find(|sprite| sprite["texturePath"] == "sb/l.png")
        .expect("baked loop sprite")
        .clone();
    (project, sprite, baked["storyboard"].clone())
}

const LOOPED_OSB: &str = "[Events]\nSprite,Foreground,Centre,\"sb/l.png\",320,240\n F,0,0,,1\n L,1000,4\n  M,0,0,500,100,100,200,100\n  M,0,500,1000,200,100,100,100\n  F,0,0,1000,1,0.5\n";

#[test]
fn round_trips_storyboard_loops_through_aep_loop_expressions() {
    let (project, sprite, storyboard) = aep_round_trip(LOOPED_OSB, json!({}));
    let expressions: Vec<String> = project["items"]
        .as_array()
        .unwrap()
        .iter()
        .flat_map(|item| item["layers"].as_array().cloned().unwrap_or_default())
        .flat_map(|layer| layer["expressions"].as_array().cloned().unwrap_or_default())
        .filter_map(|expression| expression["source"].as_str().map(str::to_owned))
        .filter(|source| source.starts_with("// AeToOsb.loop"))
        .collect();
    // Position and opacity each replay the one keyed iteration.
    assert_eq!(expressions.len(), 2, "{expressions:?}");
    assert!(
        expressions[0].contains("[[1000,1000,5000]]"),
        "{expressions:?}"
    );

    // The bake's own loop detection may add groups; the kept loop is the
    // one with the source's four iterations.
    let group = sprite["loops"]
        .as_array()
        .unwrap()
        .iter()
        .find(|group| group["count"] == 4)
        .unwrap_or_else(|| panic!("no 4-iteration loop: {sprite}"));
    assert!(
        (group["startTime"].as_f64().unwrap() - 1000.0).abs() < 1.0,
        "{sprite}"
    );
    let commands = group["commands"].as_array().unwrap();
    let count = |kind: &str| {
        commands
            .iter()
            .filter(|command| command["kind"] == kind)
            .count()
    };
    assert_eq!(count("move"), 2, "{sprite}");
    // AE keys the fade at the shared 500 ms key too: same values, two segments.
    assert!(count("fade") >= 1, "{sprite}");

    // The written storyboard keeps the `L` group and samples like the source.
    let exported = call(json!({ "op": "IO.exportStoryboard", "storyboard": storyboard }));
    let text = exported["value"].as_str().unwrap_or_default();
    assert!(text.contains(" L,1000,4"), "{exported}");
}

#[test]
fn loop_expressions_can_be_turned_off() {
    let (project, sprite, _) = aep_round_trip(LOOPED_OSB, json!({ "loopExpressions": false }));
    let text = project.to_string();
    assert!(!text.contains("AeToOsb.loop"), "loop expression written");
    // Expanded: the later iterations come back as top-level keyed moves.
    let expanded = sprite["commands"]
        .as_array()
        .unwrap()
        .iter()
        .any(|command| {
            command["kind"] == "move" && command["startTime"].as_f64().unwrap_or_default() >= 4000.0
        });
    let detected = sprite["loops"]
        .as_array()
        .is_some_and(|loops| !loops.is_empty());
    assert!(expanded || detected, "{sprite}");
}

#[test]
fn round_trips_color_commands_through_generated_gain_effect() {
    let osb = "[Events]\nSprite,Foreground,Centre,\"sb/a.png\",100,100\n C,0,0,500,255,0,0\n C,0,500,1000,0,255,0\n F,0,0,1000,1,1\n";
    let storyboard = parse(osb);
    let document = call(json!({
        "op": "AfterEffects.buildAep",
        "storyboard": storyboard,
        "options": { "fps": 30, "planOptions": { "composition": "Color", "width": 640, "height": 480 } }
    }));
    assert!(document.get("error").is_none(), "{document}");
    let binary = call(json!({ "op": "AfterEffects.writeAep", "document": document }));
    assert!(binary["error"].is_null(), "{binary}");
    let project = call(json!({ "op": "AfterEffects.parseAep", "bytes": binary["bytes"] }));
    assert!(project.get("error").is_none(), "{project}");
    let foreground = project["items"]
        .as_array()
        .unwrap()
        .iter()
        .find(|item| item["name"] == "(Foreground) Color")
        .expect("foreground composition");
    let layer = foreground["layers"]
        .as_array()
        .unwrap()
        .iter()
        .find(|layer| layer["name"] == "a")
        .expect("sprite layer");
    let effects = layer["effects"].as_array().unwrap();
    assert_eq!(
        effects[0]["matchName"], "ADBE Gamma/Pedestal/Gain2",
        "{layer}"
    );
    let fill = layer["channels"]
        .as_array()
        .unwrap()
        .iter()
        .find(|channel| channel["property"] == "fillColor")
        .unwrap_or_else(|| panic!("fillColor channel missing: {layer}"));
    let keys = fill["keyframes"].as_array().unwrap();
    assert_eq!(
        keys.first().unwrap()["text"],
        "#ff0000",
        "fill={fill} layer={layer}"
    );
    assert_eq!(keys.last().unwrap()["text"], "#00ff00", "{fill}");

    let baked = call(json!({
        "op": "ImportPlan.bakeAeProject",
        "project": project,
        "options": { "composition": "(Foreground) Color" }
    }));
    assert!(baked.get("error").is_none(), "{baked}");
    let exported = call(json!({
        "op": "IO.exportStoryboard",
        "storyboard": baked["storyboard"]
    }));
    let text = exported["value"].as_str().unwrap();
    assert!(text.contains(" C,"), "baked color commands missing: {text}");
    assert!(text.contains("255,0,0"), "baked red missing: {text}");
    assert!(text.contains("0,255,0"), "baked green missing: {text}");
}

#[test]
fn loop_detection_options_work_across_import_export_and_optimize() {
    let osb = "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",0,0\n F,0,0,100,0,1\n F,0,100,200,0,1\n F,0,200,300,0,1\n";
    let fade_lines = |text: &str| {
        text.lines()
            .filter(|line| line.trim_start().starts_with("F,"))
            .count()
    };

    let parsed = call(json!({ "op": "Parsing.parseStoryboard", "text": osb }));
    let exported = call(json!({ "op": "IO.exportStoryboard", "storyboard": parsed }));
    let text = exported["value"].as_str().unwrap();
    assert!(text.contains(" L,0,3"), "{text}");
    assert_eq!(fade_lines(text), 1, "{text}");

    let raw = call(json!({
        "op": "Parsing.parseStoryboard",
        "text": osb,
        "detectLoops": false
    }));
    let raw_export = call(json!({
        "op": "IO.exportStoryboard",
        "storyboard": raw,
        "exportSettings": { "detectLoops": false }
    }));
    let raw_text = raw_export["value"].as_str().unwrap();
    assert!(!raw_text.contains(" L,"), "{raw_text}");
    assert_eq!(fade_lines(raw_text), 3, "{raw_text}");

    let export_detected = call(json!({
        "op": "IO.exportStoryboard",
        "storyboard": raw,
        "exportSettings": { "detectLoops": true }
    }));
    assert!(export_detected["value"]
        .as_str()
        .unwrap()
        .contains(" L,0,3"));

    let optimized = call(json!({
        "op": "Optimize.optimizeOsb",
        "text": osb,
        "options": { "detectLoops": true }
    }));
    assert_eq!(optimized["stats"]["loopsDetected"], 1, "{optimized}");
    assert!(optimized["osb"].as_str().unwrap().contains(" L,0,3"));
    let optimized_off = call(json!({
        "op": "Optimize.optimizeOsb",
        "text": osb,
        "options": {}
    }));
    assert_eq!(
        optimized_off["stats"]["loopsDetected"], 0,
        "{optimized_off}"
    );
    assert!(!optimized_off["osb"].as_str().unwrap().contains(" L,"));

    let path = std::env::temp_dir().join(format!(
        "osbtk-conformance-import-loops-{}.osb",
        std::process::id()
    ));
    let path_text = path.to_string_lossy().into_owned();
    std::fs::write(&path, osb).unwrap();
    let imported = call(json!({ "op": "IO.importOsb", "path": path_text }));
    let imported_export = call(json!({ "op": "IO.exportStoryboard", "storyboard": imported }));
    assert!(imported_export["value"]
        .as_str()
        .unwrap()
        .contains(" L,0,3"));
    let imported_raw = call(json!({
        "op": "IO.importOsb",
        "path": path_text,
        "detectLoops": false
    }));
    let imported_raw_export = call(json!({
        "op": "IO.exportStoryboard",
        "storyboard": imported_raw,
        "exportSettings": { "detectLoops": false }
    }));
    let imported_raw_text = imported_raw_export["value"].as_str().unwrap();
    assert!(!imported_raw_text.contains(" L,"), "{imported_raw_text}");
    assert_eq!(fade_lines(imported_raw_text), 3, "{imported_raw_text}");
    let _ = std::fs::remove_file(path);
}

#[test]
fn reports_unparseable_after_effects_projects() {
    let result = call(json!({ "op": "AfterEffects.parseAep", "bytes": [1, 2, 3, 4] }));
    assert!(result["error"].is_string(), "{result}");
    let result = call(json!({ "op": "AfterEffects.parseAepx", "text": "<svg/>" }));
    assert!(result["error"].is_string(), "{result}");
}

fn golden_project() -> Value {
    call(json!({ "op": "AfterEffects.parseLive", "snapshot": golden_snapshot() }))
}

#[test]
fn bakes_the_golden_snapshot_into_the_golden_osb() {
    let storyboard = call(json!({
        "op": "ImportPlan.fromAeProject",
        "project": golden_project(),
        "options": { "assetStripPrefix": "assets/", "assetPrefix": "sb/" }
    }));
    assert_eq!(
        summary(&storyboard),
        summary(&parse(&fixture("golden.osb"))),
        "{storyboard}"
    );
    let exported = call(json!({ "op": "IO.exportStoryboard", "storyboard": storyboard }));
    let text = exported["value"].as_str().unwrap();
    for line in [
        "Sprite,Background,Centre,\"sb/bg.png\",0,0",
        " M,4,0,1000,0,0,100,50",
        " F,4,0,1000,0,1",
        " P,0,0,1000,A",
        "Animation,Foreground,TopLeft,\"sb/seq/seq_.png\",0,0,60,16.666666666666668,LoopForever",
        " V,0,0,500,1,1,2,0.5",
        "Sample,0,Background,\"sb/hit.wav\",100",
    ] {
        assert!(text.contains(line), "missing `{line}` in\n{text}");
    }
}

#[test]
fn bakes_with_report_and_keeps_golden_output() {
    let project = golden_project();
    let storyboard = call(json!({
        "op": "ImportPlan.fromAeProject",
        "project": project,
        "options": { "assetStripPrefix": "assets/", "assetPrefix": "sb/" }
    }));
    let result = call(json!({
        "op": "ImportPlan.bakeAeProject",
        "project": project,
        "options": { "assetStripPrefix": "assets/", "assetPrefix": "sb/" }
    }));
    assert!(result["error"].is_null(), "{result}");
    assert_eq!(summary(&result["storyboard"]), summary(&storyboard));
    assert!(result["report"]["textures"].is_array(), "{result}");
    assert!(result["report"]["unsupported"].is_array(), "{result}");
}

#[test]
fn plans_and_estimates_the_golden_import() {
    let storyboard = parse(&fixture("golden.osb"));
    let plan = call(json!({
        "op": "ImportPlan.create",
        "storyboard": storyboard,
        "options": { "composition": "Golden", "prefixLayer": true }
    }));
    let names: Vec<&str> = plan["layers"]
        .as_array()
        .unwrap()
        .iter()
        .map(|layer| layer["name"].as_str().unwrap())
        .collect();
    assert_eq!(
        names,
        ["[Background] bg", "[Background] hit", "[Foreground] seq_"],
        "{plan}"
    );
    assert_eq!(
        plan["structure"]["groups"][0]["name"],
        "(Background) Golden"
    );
    assert_eq!(plan["layers"][0]["visibility"]["visible"], true);
    let estimate = call(json!({ "op": "ImportPlan.estimate", "plan": plan }));
    assert_eq!(estimate["layers"], 2, "{estimate}");
    assert_eq!(estimate["samples"], 1);
    assert_eq!(estimate["commands"], 4);
    let base = call(json!({ "op": "ImportPlan.baseName", "mapset": "37292 Chata - Remind" }));
    assert_eq!(base["value"], "37292 Chata - Remind");
}

#[test]
fn applies_generate_options_to_after_effects_keyframes() {
    let storyboard = call(json!({
        "op": "ImportPlan.fromAeProject",
        "project": golden_project(),
        "generate": { "exclude": { "kinds": ["fade"] } }
    }));
    let (sprites, _) = summary(&storyboard);
    assert!(
        sprites
            .iter()
            .all(|(_, _, kinds)| !kinds.contains(&"fade".to_string())),
        "{storyboard}"
    );
    assert!(sprites[0].2.contains(&"move".to_string()), "{storyboard}");
}

#[test]
fn plans_the_golden_asset_copy() {
    let manifest = call(json!({
        "op": "Assets.manifest",
        "assets": [
            { "path": "assets/bg.png", "kind": "image" },
            { "path": "assets\\seq\\seq_.png", "kind": "sequence" },
            { "path": "assets/hit.wav", "kind": "audio" }
        ]
    }));
    let targets: Vec<&str> = manifest["entries"]
        .as_array()
        .unwrap()
        .iter()
        .map(|entry| entry["target"].as_str().unwrap())
        .collect();
    assert_eq!(targets, ["sb/bg.png", "sb/hit.wav", "sb/seq/seq_.png"]);
    let plan = call(json!({
        "op": "Assets.copyPlan",
        "entries": manifest["entries"],
        "projectRoot": "/p",
        "mapsetRoot": "/m/"
    }));
    assert_eq!(plan["entries"][0]["source"], "/p/assets/bg.png");
    assert_eq!(plan["entries"][0]["target"], "/m/sb/bg.png");
}

#[test]
fn packs_project_archives_and_manifests() {
    let manifest = call(json!({
        "op": "Project.parseManifest",
        "text": "project_name: Golden\nslug: golden\ncustom: kept\n"
    }));
    assert_eq!(manifest["db_file"], "osbp.db", "{manifest}");
    let manifest = call(json!({
        "op": "Project.setExtension",
        "manifest": manifest,
        "adapterId": "storybrew",
        "value": { "project": "golden" }
    }));
    let yaml = call(json!({ "op": "Project.writeManifest", "manifest": manifest }));
    let yaml = yaml["value"].as_str().unwrap();
    assert!(
        yaml.contains("custom: kept") && yaml.contains("storybrew:"),
        "{yaml}"
    );

    let archive = call(json!({
        "op": "Project.pack",
        "entries": [
            { "path": "osbp.yaml", "bytes": yaml.as_bytes() },
            { "path": "assets/bg.png", "bytes": [1, 2, 3] }
        ]
    }));
    let listing = call(json!({ "op": "Project.list", "bytes": archive["bytes"] }));
    assert_eq!(
        listing["entries"][1],
        json!({ "path": "assets/bg.png", "size": 3 })
    );
    let files = call(json!({ "op": "Project.unpack", "bytes": archive["bytes"] }));
    assert_eq!(files["entries"][1]["bytes"], json!([1, 2, 3]));
    let invalid = call(json!({ "op": "Project.unpack", "bytes": [1, 2, 3] }));
    assert!(invalid["error"].is_string());
}

/// Split a golden `===== path =====` bundle into `(path, contents)` pairs.
fn golden_files(name: &str) -> Vec<(String, String)> {
    fixture(name)
        .split("===== ")
        .filter(|part| !part.is_empty())
        .map(|part| {
            let (header, contents) = part.split_once('\n').unwrap();
            (
                header.trim_end_matches(" =====").to_string(),
                contents.trim_end().to_string(),
            )
        })
        .collect()
}

fn generated_files(response: &Value) -> Vec<(String, String)> {
    response["files"]
        .as_array()
        .unwrap_or_else(|| panic!("{response}"))
        .iter()
        .map(|file| {
            (
                file["path"].as_str().unwrap().to_string(),
                file["contents"].as_str().unwrap().trim_end().to_string(),
            )
        })
        .collect()
}

#[test]
fn emits_the_golden_storybrew_script() {
    let response = call(json!({
        "op": "Scriptgen.storybrew",
        "project": golden_project(),
        "bake": { "assetStripPrefix": "assets/", "assetPrefix": "sb/" }
    }));
    assert_eq!(
        generated_files(&response),
        golden_files("golden.storybrew.cs")
    );
}

#[test]
fn emits_the_golden_aebrew_script() {
    let response = call(json!({
        "op": "Scriptgen.aebrew",
        "project": golden_project(),
        "bake": { "assetStripPrefix": "assets/", "assetPrefix": "sb/" },
        "options": { "includeSelection": true, "compositions": [{ "name": "Main", "id": 1 }] }
    }));
    assert_eq!(generated_files(&response), golden_files("golden.aebrew.cs"));
}

#[test]
fn emits_scripts_from_a_storyboard_and_sdk_accessors() {
    let response = call(json!({
        "op": "Scriptgen.storybrew",
        "storyboard": parse(&fixture("golden.osb")),
        "options": { "includeSource": true }
    }));
    let files = generated_files(&response);
    assert_eq!(files[2].0, "scriptslibrary/compositions/Storyboard.cs");
    assert!(files[2]
        .1
        .contains("sprite.Move(OsbEasing.OutQuad, 0, 1000, 0, 0, 100, 50);"));
    assert!(files[2]
        .1
        .contains("layer.CreateSample(options.Path ?? \"sb/hit.wav\""));

    for (language, path, needle) in [
        ("typescript", "AeProject.ts", "Main: {"),
        ("csharp", "AeProject.cs", "public static class Main"),
        ("python", "aeproject.py", "\"Main\": {"),
    ] {
        let file = call(
            json!({ "op": "Scriptgen.sdk", "project": golden_project(), "language": language }),
        );
        assert_eq!(file["path"], path);
        assert!(
            file["contents"].as_str().unwrap().contains(needle),
            "{file}"
        );
    }
}

#[test]
fn masks_layers_and_plans_bakes() {
    let storyboard = parse(&fixture("golden.osb"));
    let masked = call(json!({
        "op": "Mask.layer",
        "storyboard": storyboard,
        "layer": "Background",
        "mask": { "kind": "rect", "x": 50, "y": -1000, "width": 1000, "height": 3000 }
    }));
    let reports = masked["reports"]
        .as_array()
        .unwrap_or_else(|| panic!("{masked}"));
    assert_eq!(reports.len(), 1);
    assert_eq!(reports[0]["changed"], true);
    let missing = call(json!({
        "op": "Mask.layer", "storyboard": storyboard, "layer": "Nope", "mask": {}
    }));
    assert!(missing["error"].is_string(), "{missing}");

    let plan = call(json!({ "op": "Render.planBakes", "project": golden_project() }));
    let treatments: Vec<&str> = plan["layers"]
        .as_array()
        .unwrap_or_else(|| panic!("{plan}"))
        .iter()
        .map(|layer| layer["treatment"].as_str().unwrap())
        .collect();
    assert_eq!(treatments, ["native", "native", "native"]);
    assert_eq!(plan["bakeCount"], 0);
}

#[test]
fn lists_and_registers_adapters() {
    let list = call(json!({ "op": "Adapter.list" }));
    let ids: Vec<&str> = list["adapters"]
        .as_array()
        .unwrap_or_else(|| panic!("{list}"))
        .iter()
        .map(|adapter| adapter["id"].as_str().unwrap())
        .collect();
    assert_eq!(&ids[..4], ["osb", "ae", "storybrew", "aebrew"]);
    // Every official capability names an operation the bridge dispatches.
    for adapter in list["adapters"].as_array().unwrap() {
        for capability in adapter["capabilities"].as_array().unwrap() {
            let op = capability["operation"].as_str().unwrap();
            let response = call(json!({ "op": op }));
            let error = response["error"].as_str().unwrap_or_default();
            assert!(!error.contains("unknown"), "{op}: {response}");
        }
    }
    let registered = call(
        json!({ "op": "Adapter.register", "adapter": { "id": "resolve-test", "name": "DaVinci Resolve", "version": "1.0.0" } }),
    );
    assert_eq!(registered["official"], false, "{registered}");
    assert_eq!(
        call(json!({ "op": "Adapter.get", "id": "resolve-test" }))["name"],
        "DaVinci Resolve"
    );
    assert!(call(
        json!({ "op": "Adapter.register", "adapter": { "id": "ae", "name": "x", "version": "1" } })
    )["error"]
        .is_string());
    assert_eq!(
        call(json!({ "op": "Adapter.unregister", "id": "resolve-test" }))["value"],
        true
    );
    assert!(call(json!({ "op": "Adapter.get", "id": "resolve-test" }))["error"].is_string());
}

#[test]
fn generate_filters_select_after_effects_layers_by_name_and_osb_layer() {
    let by_name = call(json!({
        "op": "ImportPlan.fromAeProject",
        "project": golden_project(),
        "generate": { "include": { "names": ["bg"] } }
    }));
    let (sprites, samples) = summary(&by_name);
    assert_eq!(sprites.len(), 1, "{by_name}");
    assert!(sprites[0].1.ends_with("bg.png"), "{by_name}");
    assert!(samples.is_empty(), "{by_name}");
    let by_layer = call(json!({
        "op": "ImportPlan.fromAeProject",
        "project": golden_project(),
        "generate": { "include": { "layers": ["Foreground"] } }
    }));
    let (sprites, samples) = summary(&by_layer);
    assert_eq!(sprites.len(), 1, "{by_layer}");
    assert!(sprites[0].1.ends_with("seq_.png"), "{by_layer}");
    assert!(samples.is_empty(), "{by_layer}");
}

#[test]
fn auto_bakes_animated_effects_to_numbered_cpu_frames() {
    let directory = osb_core::io::temp_dir_guard("osbtk-ae-native-frames").unwrap();
    let project = json!({
        "items": [{
            "id": 1,
            "name": "Main",
            "kind": "composition",
            "width": 640,
            "height": 480,
            "frameRate": 10,
            "duration": 400,
            "layers": [{
                "id": 10,
                "index": 1,
                "name": "blur",
                "layerType": "Shape",
                "visible": true,
                "osbLayer": "Foreground",
                "startTime": 0,
                "endTime": 400,
                "effectsEnabled": true,
                "shapes": [{
                    "shapeType": "rect",
                    "shapeSizeX": 40,
                    "shapeSizeY": 40,
                    "hasFill": true,
                    "fillColor": "#ff0000",
                    "fillOpacity": 100
                }],
                "effects": [{
                    "effectIndex": 1,
                    "matchName": "ADBE Invert",
                    "effectType": "invert",
                    "enabled": true,
                    "params": { "blend": [
                        { "time": 0, "value": 0 },
                        { "time": 400, "value": 100 }
                    ] }
                }]
            }]
        }]
    });
    let result = call(json!({
        "op": "ImportPlan.bakeAeProject",
        "project": project,
        "options": {
            "textureDirectory": directory.to_string_lossy(),
            "animationFrameRate": 10
        }
    }));
    assert!(result["error"].is_null(), "{result}");
    let report = &result["report"];
    assert_eq!(report["bakedFrames"], 4, "{report}");
    assert_eq!(
        report["animations"].as_array().unwrap().len(),
        1,
        "{report}"
    );
    let base = report["animations"][0].as_str().unwrap();
    let stem = base.trim_end_matches(".png").rsplit('/').next().unwrap();
    for frame in 0..4 {
        let frame_path = directory.join(format!("{stem}{frame}.png"));
        assert!(frame_path.exists(), "missing {}", frame_path.display());
    }
    let sprites = result["storyboard"]["layers"]
        .as_array()
        .unwrap()
        .iter()
        .flat_map(|layer| layer["sprites"].as_array().unwrap())
        .collect::<Vec<_>>();
    assert_eq!(sprites.len(), 1, "{result}");
    assert_eq!(sprites[0]["animation"]["frames"], 4, "{result}");
    assert_eq!(sprites[0]["animation"]["frameDelay"], 100.0, "{result}");
    assert!(
        !report["unsupported"]
            .as_array()
            .unwrap()
            .iter()
            .any(|entry| { entry.as_str().is_some_and(|text| text.contains("effect")) }),
        "{report}"
    );
}

#[test]
fn generate_options_propagate_cache_resources_scales_and_skip_reports() {
    let root = osb_core::io::temp_dir_guard("osbtk-ae-native-options").unwrap();
    let cache = root.join("nested/cache");
    let project = json!({
        "items": [{
            "id": 1,
            "name": "Main",
            "kind": "composition",
            "width": 640,
            "height": 480,
            "frameRate": 10,
            "duration": 400,
            "layers": [{
                "id": 10,
                "index": 1,
                "name": "animated",
                "layerType": "Shape",
                "visible": true,
                "osbLayer": "Foreground",
                "startTime": 0,
                "endTime": 400,
                "effectsEnabled": true,
                "shapes": [{
                    "shapeType": "rect",
                    "shapeSizeX": 40,
                    "shapeSizeY": 40,
                    "hasFill": true,
                    "fillColor": "#ff0000",
                    "fillOpacity": 100
                }],
                "effects": [
                    {
                        "effectIndex": 1,
                        "matchName": "ADBE Invert",
                        "effectType": "invert",
                        "enabled": true,
                        "params": { "blend": [
                            { "time": 0, "value": 0 },
                            { "time": 400, "value": 100 }
                        ] }
                    },
                    {
                        "effectIndex": 2,
                        "matchName": "ADBE Lens Flare",
                        "effectType": "lens flare",
                        "enabled": true
                    }
                ]
            }]
        }]
    });
    let result = call(json!({
        "op": "ImportPlan.bakeAeProject",
        "project": project,
        "options": { "animationFrameRate": 10 },
        "generate": {
            "backend": "auto",
            "hardwareAcceleration": false,
            "diskCache": true,
            "cacheDirectories": [cache.to_string_lossy()],
            "spriteScale": 2.0,
            "animationScale": 0.5,
            "maxCpuCores": 1,
            "maxMemoryMb": 512
        }
    }));
    assert!(result["error"].is_null(), "{result}");
    assert!(cache.exists(), "cache folder was not created");
    let report = &result["report"];
    assert!(
        report["notes"].as_array().unwrap().iter().any(|note| note
            .as_str()
            .is_some_and(|text| text.contains("cpu=true, gpu=false"))),
        "{report}"
    );
    assert!(
        report["notes"].as_array().unwrap().iter().any(|note| note
            .as_str()
            .is_some_and(|text| text.contains("hardware acceleration is disabled"))),
        "{report}"
    );
    assert!(
        report["skipped"]
            .as_array()
            .unwrap()
            .iter()
            .any(|entry| entry
                .as_str()
                .is_some_and(|text| text.contains("ADBE Lens Flare"))),
        "{report}"
    );
    assert!(report["cacheWrites"].as_u64().unwrap_or(0) >= 4, "{report}");
    let sprite = result["storyboard"]["layers"]
        .as_array()
        .unwrap()
        .iter()
        .flat_map(|layer| layer["sprites"].as_array().unwrap())
        .find(|sprite| !sprite["animation"].is_null())
        .expect("animated sprite");
    assert_eq!(sprite["animation"]["frames"], 4, "{sprite}");
    assert_eq!(sprite["scale"]["x"], 2.0, "{sprite}");
    assert_eq!(sprite["scale"]["y"], 2.0, "{sprite}");
}

#[test]
fn builds_and_writes_an_aep_in_one_call() {
    let osb = "[Events]\nSprite,Foreground,Centre,\"dot.png\",100,100\n F,0,0,1000,1,0\n";
    let options =
        json!({ "fps": 30, "planOptions": { "composition": "Test", "width": 640, "height": 480 } });
    let path = std::env::temp_dir()
        .join(format!("osb-build-file-{}", std::process::id()))
        .join("nested")
        .join("out.aep");
    let written = call(json!({
        "op": "AfterEffects.buildAepFile",
        "storyboard": parse(osb),
        "options": options,
        "path": path.to_string_lossy(),
    }));
    assert!(written.get("error").is_none(), "{written}");
    assert!(
        written["report"]["lossless"].as_bool().unwrap(),
        "{written}"
    );
    let bytes = std::fs::read(&path).unwrap();
    assert_eq!(written["byteLength"].as_u64().unwrap(), bytes.len() as u64);
    // Same bytes as building and writing in two calls.
    let document = call(
        json!({ "op": "AfterEffects.buildAep", "storyboard": parse(osb), "options": options }),
    );
    let two_step = call(json!({ "op": "AfterEffects.writeAep", "document": document }));
    let expected: Vec<u8> = serde_json::from_value(two_step["bytes"].clone()).unwrap();
    assert_eq!(bytes, expected);
    let _ = std::fs::remove_dir_all(path.parent().unwrap().parent().unwrap());

    let missing =
        call(json!({ "op": "AfterEffects.buildAepFile", "storyboard": parse(osb), "path": "" }));
    assert!(
        missing["error"].as_str().unwrap().contains("path"),
        "{missing}"
    );
}

#[test]
fn plans_estimates_and_reduces_straight_from_text() {
    let osb = "[Events]\nSprite,Background,Centre,\"bg.png\",320,240\n F,0,0,1000,1,0\nSprite,Foreground,Centre,\"a.png\",100,100\n F,0,0,1000,1,0\nSprite,Foreground,Centre,\"b.png\",100,100\n M,0,0,1000,0,0,10,10\nSample,500,0,\"hit.wav\",100\n";
    let options = json!({ "composition": "Test", "detectLoops": false });
    let from_text = call(json!({ "op": "ImportPlan.create", "text": osb, "options": options }));
    let from_model =
        call(json!({ "op": "ImportPlan.create", "storyboard": parse(osb), "options": options }));
    assert!(from_text.get("error").is_none(), "{from_text}");
    assert_eq!(from_text, from_model);
    let none = call(json!({ "op": "ImportPlan.create" }));
    assert!(none["error"].as_str().unwrap().contains("`text`"), "{none}");

    let estimate = call(json!({ "op": "ImportPlan.estimate", "plan": from_text }));
    let per: Vec<(String, u64)> = estimate["perOsbLayer"]
        .as_array()
        .unwrap()
        .iter()
        .map(|entry| {
            (
                entry["id"].as_str().unwrap().to_string(),
                entry["layers"].as_u64().unwrap(),
            )
        })
        .collect();
    assert_eq!(
        per,
        vec![
            ("Background".into(), 1),
            ("Foreground".into(), 2),
            ("Samples".into(), 1)
        ],
        "{estimate}"
    );

    let settings = json!({ "useFloatForMove": true, "useFloatForTime": true });
    let reduced = call(
        json!({ "op": "Optimize.reduceCommands", "text": osb, "detectLoops": false, "exportSettings": settings }),
    );
    assert!(reduced.get("storyboard").is_none(), "{reduced}");
    let model = call(json!({ "op": "Optimize.reduceCommands", "storyboard": parse(osb) }));
    let exported = call(
        json!({ "op": "IO.exportStoryboard", "storyboard": model["storyboard"], "exportSettings": settings }),
    );
    assert_eq!(reduced["osb"], exported["value"], "{reduced}");
}

#[test]
fn bakes_a_live_snapshot_into_osb_text_in_one_call() {
    let snapshot = golden_snapshot();
    let project = call(json!({ "op": "AfterEffects.parseLive", "snapshot": snapshot }));
    let two_step = call(json!({ "op": "ImportPlan.bakeAeProject", "project": project }));
    assert!(two_step.get("error").is_none(), "{two_step}");
    let settings = json!({ "useFloatForMove": true });
    let one_step = call(
        json!({ "op": "ImportPlan.bakeAeProject", "snapshot": snapshot, "exportSettings": settings }),
    );
    assert!(one_step.get("error").is_none(), "{one_step}");
    assert!(one_step.get("storyboard").is_none());
    let exported = call(
        json!({ "op": "IO.exportStoryboard", "storyboard": two_step["storyboard"], "exportSettings": settings }),
    );
    assert_eq!(one_step["osb"], exported["value"]);
    assert_eq!(one_step["report"], two_step["report"]);
}

#[test]
fn configures_reports_and_releases_toolkit_memory() {
    let usage = call(json!({ "op": "Engine.memoryUsage" }));
    assert!(usage["cacheBytes"].is_u64(), "{usage}");
    assert!(
        usage.get("reservedBytes").is_none(),
        "native targets report no reserved bytes"
    );
    let limits = call(json!({ "op": "Engine.configureMemory", "recycleIdleMs": 5000 }));
    assert_eq!(limits["recycleIdleMs"], 5000);
    assert_eq!(limits["cacheBytes"], 256u64 * 1024 * 1024);
    let usage = call(json!({ "op": "Engine.memoryUsage" }));
    assert_eq!(usage["limits"], limits);
    let released = call(json!({ "op": "Engine.releaseMemory" }));
    assert!(released["releasedBytes"].is_u64(), "{released}");
    call(json!({ "op": "Engine.configureMemory", "recycleIdleMs": 60000 }));
}
