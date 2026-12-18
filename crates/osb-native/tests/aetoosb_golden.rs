//! Parity with AeToOsb's exporter conformance corpus (`tests/fixtures/aetoosb`):
//! the golden `.osb` it wrote parses to the same objects, survives a round-trip
//! through the osb-toolkit writer, and its events inject into a `.osu`.

use serde_json::{json, Value};

fn fixture(name: &str) -> String {
    let path = format!(
        "{}/tests/fixtures/aetoosb/{name}",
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
fn summary(storyboard: &Value) -> (Vec<(String, String, Vec<String>)>, Vec<(String, String)>) {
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
    assert_eq!(animation["animation"]["frames"], 59);
    assert_eq!(animation["animation"]["frameDelay"], 17.0);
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
    let mut request = golden_snapshot();
    request["op"] = json!("AfterEffects.parseLive");
    let project = call(request);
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
fn reports_unparseable_after_effects_projects() {
    let result = call(json!({ "op": "AfterEffects.parseAep", "bytes": [1, 2, 3, 4] }));
    assert!(result["error"].is_string(), "{result}");
    let result = call(json!({ "op": "AfterEffects.parseAepx", "text": "<svg/>" }));
    assert!(result["error"].is_string(), "{result}");
}
