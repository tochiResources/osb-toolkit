use crate::animator::*;
use crate::selector::{RangeSelector, SelectorBasedOn, SelectorTargets};
use osb_api::{RgbaColor, Vector2};

#[test]
fn based_on_targets_and_animator_weights_cover_units_and_modes() {
    let targets = SelectorTargets {
        whitespace: vec![false, true, false, false, true, false],
        word: vec![Some(0), None, Some(1), Some(2), None, Some(3)],
        line: vec![0, 0, 0, 1, 1, 1],
    };
    let chars = RangeSelector {
        based_on: SelectorBasedOn::Characters,
        start: 50.0,
        ..RangeSelector::default()
    };
    let weights = crate::selector::selector_weights_for_units(&targets, &chars);
    assert_eq!(weights[0], 0.0);
    assert_eq!(weights[3], 1.0);
    let words = RangeSelector {
        based_on: SelectorBasedOn::Words,
        shape: crate::selector::SelectorShape::RampUp,
        ..RangeSelector::default()
    };
    let weights = crate::selector::selector_weights_for_units(&targets, &words);
    assert!(weights[0] < weights[2]);
    assert!(weights[2] < weights[3]);
    assert_eq!(weights[1], 0.0);
    let lines = RangeSelector {
        based_on: SelectorBasedOn::Lines,
        shape: crate::selector::SelectorShape::RampDown,
        ..RangeSelector::default()
    };
    let weights = crate::selector::selector_weights_for_units(&targets, &lines);
    assert!(weights[0] > weights[3]);
    let visible = RangeSelector {
        based_on: SelectorBasedOn::CharactersExcludingSpaces,
        start: 50.0,
        ..RangeSelector::default()
    };
    let weights = crate::selector::selector_weights_for_units(&targets, &visible);
    assert_eq!(weights[1], 0.0);
    assert_eq!(weights[2], 0.0);
    assert_eq!(weights[3], 1.0);

    let selector = RangeSelector {
        based_on: SelectorBasedOn::Words,
        shape: crate::selector::SelectorShape::RampUp,
        mode: crate::selector::SelectorMode::Add,
        ..RangeSelector::default()
    };
    let animator = TextAnimatorSpec {
        properties: AnimatorProperties {
            position: Vector2 { x: 10.0, y: 20.0 },
            scale: Vector2 { x: 200.0, y: 150.0 },
            rotation: 90.0,
            opacity: 50.0,
            fill_color: Some(RgbaColor {
                r: 255,
                g: 0,
                b: 0,
                a: 255,
            }),
            tracking: 2.0,
            baseline_shift: 4.0,
            ..AnimatorProperties::default()
        },
        selectors: vec![selector],
        expression_weights: None,
    };
    let states = glyph_animator_states(&targets, &[animator]);
    assert!(states[0].position.x > 0.0);
    assert!(states[3].position.x > states[2].position.x);
    assert!(states[2].position.x > states[0].position.x);
    assert!(states[3].scale.x > 1.0);
    assert!(states[3].rotation > states[2].rotation);
    assert!(states[2].rotation > states[0].rotation);
    assert!(states[3].opacity < states[0].opacity && states[3].opacity >= 0.5);
    assert_eq!(states[3].fill_color.unwrap().r, 255);
    // Expression selector weights pass through directly.
    let expression = TextAnimatorSpec {
        properties: AnimatorProperties {
            position: Vector2 { x: 100.0, y: 0.0 },
            ..AnimatorProperties::default()
        },
        selectors: vec![],
        expression_weights: Some(vec![0.0, 0.5, 1.0, 0.0, 0.0, 0.25]),
    };
    let states = glyph_animator_states(&targets, &[expression]);
    assert_eq!(states[0].position.x, 0.0);
    assert_eq!(states[1].position.x, 50.0);
    assert_eq!(states[2].position.x, 100.0);
    assert_eq!(states[5].position.x, 25.0);

    // AE property map parsing handles positions, colors and opacities.
    let map = serde_json::json!({
        "ADBE Text Position 3D": [12.0, -4.0, 0.0],
        "ADBE Text Scale 3D": [150.0, 50.0],
        "ADBE Text Fill Color": [1.0, 0.5, 0.0],
        "ADBE Text Opacity": 50.0,
        "ADBE Text Tracking Amount": 3.0,
        "ADBE Text Blur": 2.0
    });
    let parsed = AnimatorProperties::from_ae_map(Some(&map));
    assert_eq!(parsed.position, Vector2 { x: 12.0, y: -4.0 });
    assert_eq!(parsed.scale, Vector2 { x: 150.0, y: 50.0 });
    assert_eq!(parsed.fill_color.unwrap().g, 128);
    assert_eq!(parsed.opacity, 50.0);
    assert_eq!(parsed.tracking, 3.0);
    assert_eq!(parsed.blur, 2.0);
}

#[test]
fn merge_paths_combines_contours() {
    use crate::vector::{merge_paths, BezierPath};
    let a = BezierPath::polygon(
        vec![
            osb_api::Vector2 { x: 0.0, y: 0.0 },
            osb_api::Vector2 { x: 10.0, y: 0.0 },
            osb_api::Vector2 { x: 10.0, y: 10.0 },
            osb_api::Vector2 { x: 0.0, y: 10.0 },
        ],
        true,
    );
    let b = BezierPath::polygon(
        vec![
            osb_api::Vector2 { x: 5.0, y: 0.0 },
            osb_api::Vector2 { x: 15.0, y: 0.0 },
            osb_api::Vector2 { x: 15.0, y: 10.0 },
            osb_api::Vector2 { x: 5.0, y: 10.0 },
        ],
        true,
    );
    assert!(!merge_paths(&[a.clone(), b.clone()], 4).is_empty());
    assert!(!merge_paths(&[a.clone(), b.clone()], 3).is_empty());
    assert!(!merge_paths(&[a, b], 1).is_empty());
}
