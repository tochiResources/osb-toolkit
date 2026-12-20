//! Cross-language golden vectors for the easing/timeline helpers.
//!
//! The corpus is shared with the TypeScript and C# SDK tests (and the other
//! bindings via the same helper ops), so the runtime and every osbClient
//! agree on the easing transforms and timeline resolution.

use osb_runtime::animations::keyframes::Channel;
use osb_runtime::animations::timeline::{Timeline, TimelineClip};
use osb_runtime::animations::{easing_ops, KeyframedValue, OsbEasing};
use serde_json::Value;

fn corpus() -> Value {
    serde_json::from_str(include_str!("golden/helpers/easing_timeline.json")).unwrap()
}

fn parse_timeline(value: &Value) -> Timeline {
    let clips = value["clips"]
        .as_array()
        .into_iter()
        .flatten()
        .map(|clip| {
            let start = clip["start"].as_f64().unwrap_or(0.0);
            let mut keys = KeyframedValue::new();
            for key in clip["channel"]["keys"].as_array().into_iter().flatten() {
                let time = key["time"].as_f64().unwrap_or(0.0);
                let value = key["value"][0].as_f64().unwrap_or(0.0);
                keys.add(time, value);
            }
            TimelineClip::new(Channel::Scalar(keys), start)
        })
        .collect();
    Timeline {
        clips,
        children: Vec::new(),
    }
}

#[test]
fn easing_helpers_match_the_golden_corpus() {
    let corpus = corpus();
    for case in corpus["easing"].as_array().unwrap() {
        let name = case["name"].as_str().unwrap();
        let input = &case["input"];
        let easing: OsbEasing =
            serde_json::from_value(input["easing"].clone()).unwrap_or(OsbEasing::None);
        let number = |key: &str, default: f64| input[key].as_f64().unwrap_or(default);
        match name {
            "amplifyEasing" => {
                let actual =
                    easing_ops::amplify_easing(easing, number("t", 0.0), number("amount", 2.0));
                let expected = case["expected"].as_f64().unwrap();
                assert!(
                    (actual - expected).abs() < 1e-6,
                    "amplify: {actual} vs {expected}"
                );
            }
            "stretchEasing" => {
                let actual = easing_ops::stretch_easing(
                    easing,
                    number("t", 0.0),
                    number("from", 0.0),
                    number("to", 1.0),
                );
                let expected = case["expected"].as_f64().unwrap();
                assert!(
                    (actual - expected).abs() < 1e-6,
                    "stretch: {actual} vs {expected}"
                );
            }
            "reverseEasing" => {
                let actual = easing_ops::reverse_easing(easing, number("t", 0.0));
                let expected = case["expected"].as_f64().unwrap();
                assert!(
                    (actual - expected).abs() < 1e-6,
                    "reverse: {actual} vs {expected}"
                );
            }
            "mirrorEasing" => {
                let actual = easing_ops::mirror_easing(easing, number("t", 0.0));
                let expected = case["expected"].as_f64().unwrap();
                assert!(
                    (actual - expected).abs() < 1e-6,
                    "mirror: {actual} vs {expected}"
                );
            }
            "pingPongEasing" => {
                let actual = easing_ops::ping_pong_easing(easing, number("t", 0.0));
                let expected = case["expected"].as_f64().unwrap();
                assert!(
                    (actual - expected).abs() < 1e-6,
                    "ping-pong: {actual} vs {expected}"
                );
            }
            "sampleEasing" => {
                let actual = easing_ops::sample_easing(easing, number("count", 8.0) as usize);
                let expected: Vec<f64> = case["expected"]
                    .as_array()
                    .unwrap()
                    .iter()
                    .map(|value| value.as_f64().unwrap())
                    .collect();
                assert_eq!(actual.len(), expected.len(), "sample length");
                for (actual, expected) in actual.iter().zip(expected) {
                    assert!(
                        (actual - expected).abs() < 1e-6,
                        "sample: {actual} vs {expected}"
                    );
                }
            }
            "sampleBezier" => {
                let actual = easing_ops::sample_bezier(
                    number("x1", 0.0),
                    number("y1", 0.0),
                    number("x2", 1.0),
                    number("y2", 1.0),
                    number("count", 8.0) as usize,
                );
                let expected: Vec<f64> = case["expected"]
                    .as_array()
                    .unwrap()
                    .iter()
                    .map(|value| value.as_f64().unwrap())
                    .collect();
                assert_eq!(actual.len(), expected.len(), "bezier sample length");
                for (actual, expected) in actual.iter().zip(expected) {
                    assert!(
                        (actual - expected).abs() < 1e-6,
                        "bezier: {actual} vs {expected}"
                    );
                }
            }
            other => panic!("unknown easing case: {other}"),
        }
    }
}

#[test]
fn timeline_helpers_match_the_golden_corpus() {
    let corpus = corpus();
    let timeline = parse_timeline(&corpus["timeline"]["input"]);
    let expected_duration = corpus["timeline"]["duration"].as_f64().unwrap();
    assert!((timeline.duration() - expected_duration).abs() < 1e-6);

    let flushed = timeline.flush();
    let expected_clips = corpus["timeline"]["flush"]["clips"].as_array().unwrap();
    assert_eq!(flushed.clips.len(), expected_clips.len());
    for (clip, expected) in flushed.clips.iter().zip(expected_clips) {
        let expected_start = expected["start"].as_f64().unwrap();
        assert!((clip.start - expected_start).abs() < 1e-6);
        let channel = match &clip.channel {
            Channel::Scalar(keys) => keys,
            other => panic!("unexpected channel: {other:?}"),
        };
        let expected_keys = expected["channel"]["keys"].as_array().unwrap();
        assert_eq!(channel.keyframes().len(), expected_keys.len());
        for (key, expected) in channel.keyframes().iter().zip(expected_keys) {
            assert!((key.time - expected["time"].as_f64().unwrap()).abs() < 1e-6);
            assert!((key.value - expected["value"][0].as_f64().unwrap()).abs() < 1e-6);
        }
    }
}
