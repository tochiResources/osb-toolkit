use super::*;

fn key(time: f64, value: f64, easing: OsbEasing) -> Key {
    Key {
        time,
        value: vec![value],
        easing,
        bezier: None,
    }
}

#[test]
fn clipping_keeps_the_motion_inside_the_range() {
    let mut keys = vec![
        key(0.0, 0.0, OsbEasing::None),
        key(1000.0, 100.0, OsbEasing::None),
    ];
    clip(&mut keys, Some(250.0), Some(500.0), 16.0);
    assert_eq!(keys.len(), 2);
    assert_eq!(keys[0].time, 250.0);
    assert!((keys[0].value[0] - 25.0).abs() < 1e-9);
    assert_eq!(keys[1].time, 500.0);
    assert!((keys[1].value[0] - 50.0).abs() < 1e-9);
}

#[test]
fn unrolling_repeats_the_body_per_period() {
    let mut keys = vec![
        key(0.0, 0.0, OsbEasing::None),
        key(100.0, 1.0, OsbEasing::None),
    ];
    unroll(&mut keys, 0.0, 100.0, 3);
    let times: Vec<f64> = keys.iter().map(|key| key.time).collect();
    assert_eq!(times, vec![0.0, 100.0, 200.0, 300.0]);
    assert_eq!(keys[1].value, vec![0.0]);
}

#[test]
fn intensity_is_baked_into_linear_samples() {
    let mut keys = vec![
        key(0.0, 0.0, OsbEasing::None),
        key(100.0, 1.0, OsbEasing::None),
    ];
    bake_intensity(&mut keys, 2.0, 25.0);
    assert_eq!(keys.len(), 5);
    assert!(keys.iter().all(|key| key.easing == OsbEasing::None));
    assert_eq!(keys.last().map(|key| key.value[0]), Some(1.0));
}
