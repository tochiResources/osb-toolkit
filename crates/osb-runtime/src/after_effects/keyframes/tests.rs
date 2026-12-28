use super::*;

fn key(time: f64, value: &[f64]) -> Keyframe {
    Keyframe {
        time_seconds: time,
        value: value.into(),
        in_interpolation: Interpolation::Linear,
        out_interpolation: Interpolation::Linear,
        ..Keyframe::default()
    }
}

fn bezier_key(mut key: Keyframe, interp: Interpolation, ease: Ease) -> Keyframe {
    key.in_interpolation = interp;
    key.out_interpolation = interp;
    key.in_speed = osb_ae::smallvec::smallvec![ease.speed];
    key.in_influence = osb_ae::smallvec::smallvec![ease.influence];
    key.out_speed = osb_ae::smallvec::smallvec![ease.speed];
    key.out_influence = osb_ae::smallvec::smallvec![ease.influence];
    key
}

fn close(actual: &[f64], expected: &[f64], tolerance: f64) {
    assert_eq!(actual.len(), expected.len());
    for (a, e) in actual.iter().zip(expected) {
        assert!((a - e).abs() < tolerance, "{actual:?} vs {expected:?}");
    }
}

#[test]
fn ease_progress_handles_linear_easy_and_full_influence() {
    assert!((ease_progress(0.0, 0.0, 0.0, 0.0, 0.25) - 0.25).abs() < 1e-12);
    assert!((ease_progress(1.0, 0.0, 1.0, 0.0, 0.25) - 0.25).abs() < 1e-9);
    let easy = ease_progress(0.0, 1.0 / 3.0, 0.0, 1.0 / 3.0, 0.5);
    assert!((easy - 0.5).abs() < 1e-9);
    assert_eq!(ease_progress(0.0, 0.5, 0.0, 0.5, 0.0), 0.0);
    assert_eq!(ease_progress(0.0, 0.5, 0.0, 0.5, 1.0), 1.0);
    // Full influence on both sides has an exact closed-form inverse.
    let full = ease_progress(0.0, 1.0, 0.0, 1.0, 0.5);
    assert!((full - 0.5).abs() < 1e-12);
    assert!(ease_progress(0.0, 1.0, 0.0, 1.0, 0.25) < 0.25);
}

#[test]
fn temporal_ease_matches_live_ae_with_overlapping_influences() {
    // Measured in After Effects 2026: overlapping handles are not rescaled.
    for (from, to, out_speed, out_inf, in_speed, in_inf, samples) in [
        (
            0.0,
            100.0,
            0.0,
            0.8,
            0.0,
            0.8,
            [
                (0.1, 0.59243939036327),
                (0.25, 4.76438030608764),
                (0.4, 18.4284394271562),
                (0.75, 95.2356196939123),
            ],
        ),
        (
            0.0,
            100.0,
            20.0,
            0.8,
            80.0,
            0.6,
            [
                (0.1, 2.25754942621577),
                (0.25, 6.99841889412931),
                (0.4, 14.9334636959052),
                (0.75, 73.8196785378389),
            ],
        ),
        (
            100.0,
            0.0,
            -20.0,
            0.6,
            -80.0,
            0.8,
            [
                (0.1, 97.6395466334594),
                (0.25, 91.597048571292),
                (0.4, 74.5367957474338),
                (0.75, 22.3789127753126),
            ],
        ),
    ] {
        let mut a = key(0.0, &[from]);
        a.out_interpolation = Interpolation::Bezier;
        a.out_speed = osb_ae::smallvec::smallvec![out_speed];
        a.out_influence = osb_ae::smallvec::smallvec![out_inf];
        let mut b = key(1.0, &[to]);
        b.in_interpolation = Interpolation::Bezier;
        b.in_speed = osb_ae::smallvec::smallvec![in_speed];
        b.in_influence = osb_ae::smallvec::smallvec![in_inf];
        let keys = [a, b];
        for (time, expected) in samples {
            let value = evaluate_keys(&keys, time, false).unwrap()[0];
            assert!(
                (value - expected).abs() < 1e-7,
                "{time}: {value} != {expected}"
            );
            let normalized = ease_progress(
                out_speed / (to - from),
                out_inf,
                in_speed / (to - from),
                in_inf,
                time,
            );
            assert!((from + normalized * (to - from) - expected).abs() < 1e-7);
        }
    }
}

#[test]
fn maximum_influence_resolves_flat_midpoint_time_curve() {
    for time in [0.5 - 1e-9, 0.5 - 1e-12, 0.5, 0.5 + 1e-12, 0.5 + 1e-9] {
        let u = 0.5 + ((time - 0.5) / 4.0_f64).cbrt();
        let expected = bez(0.0, 0.0, 1.0, 1.0, u);
        let actual = ease_progress(0.0, 1.0, 0.0, 1.0, time);
        assert!(
            (actual - expected).abs() < 1e-10,
            "{time}: {actual} != {expected}"
        );
    }
}

#[test]
fn per_dimension_speed_and_influence_are_independent() {
    let mut a = key(0.0, &[0.0, 0.0]);
    a.out_interpolation = Interpolation::Bezier;
    a.out_speed = osb_ae::smallvec::smallvec![0.0, 2.0];
    a.out_influence = osb_ae::smallvec::smallvec![0.4, 0.2];
    let mut b = key(2.0, &[10.0, 4.0]);
    b.in_interpolation = Interpolation::Bezier;
    b.in_speed = osb_ae::smallvec::smallvec![0.0, 2.0];
    b.in_influence = osb_ae::smallvec::smallvec![0.4, 0.2];
    let value = segment_value(&[a, b], 0, 0.5, false);
    // Dimension 0 eases from rest; dimension 1 moves at constant speed.
    assert!(value[0] > 0.0 && value[0] < 2.5, "{value:?}");
    assert!((value[1] - 1.0).abs() < 1e-9, "{value:?}");
}

#[test]
fn overlapping_influences_and_linear_side_use_ae_handles() {
    let mut a = key(0.0, &[0.0]);
    a.out_interpolation = Interpolation::Bezier;
    a.out_speed = osb_ae::smallvec::smallvec![0.0];
    a.out_influence = osb_ae::smallvec::smallvec![0.8];
    let mut b = key(2.0, &[1.0]);
    b.in_interpolation = Interpolation::Bezier;
    b.in_speed = osb_ae::smallvec::smallvec![0.0];
    b.in_influence = osb_ae::smallvec::smallvec![0.8];
    let mid = segment_value(&[a, b], 0, 1.0, false)[0];
    assert!((mid - 0.5).abs() < 1e-9, "{mid}");

    let mut a = key(0.0, &[0.0]);
    a.out_interpolation = Interpolation::Bezier;
    a.out_speed = osb_ae::smallvec::smallvec![0.0];
    a.out_influence = osb_ae::smallvec::smallvec![0.5];
    let b = key(2.0, &[1.0]);
    let curve = segment_bezier(&[a.clone(), b.clone()], 0, 0, false).unwrap();
    assert!((curve.x1 - 0.5).abs() < 1e-9);
    assert!((curve.x2 - (1.0 - LINEAR_SIDE_INFLUENCE)).abs() < 1e-9);
    let quarter = segment_value(&[a, b], 0, 0.5, false)[0];
    assert!(quarter < 0.25, "{quarter}");

    // A Bezier key built with the helper keeps one ease per side.
    let a = bezier_key(key(0.0, &[0.0]), Interpolation::Bezier, Ease::EASY);
    let b = bezier_key(key(1.0, &[10.0]), Interpolation::Bezier, Ease::EASY);
    let eased = segment_value(&[a, b], 0, 0.5, false)[0];
    assert!((eased - 5.0).abs() < 1e-9, "{eased}");
}

#[test]
fn hold_out_and_hold_in_sides_use_documented_semantics() {
    let mut a = key(0.0, &[0.0]);
    a.out_interpolation = Interpolation::Hold;
    let b = key(1.0, &[10.0]);
    assert_eq!(segment_value(&[a, b], 0, 0.5, false), vec![0.0]);
    assert!(segment_bezier(&[key(0.0, &[0.0]), key(1.0, &[10.0])], 0, 0, false).is_none());

    // A hold on the incoming side of the next key behaves like linear.
    let mut a = key(0.0, &[0.0]);
    a.out_interpolation = Interpolation::Bezier;
    a.out_influence = osb_ae::smallvec::smallvec![0.5];
    a.out_speed = osb_ae::smallvec::smallvec![0.0];
    let mut b = key(1.0, &[10.0]);
    b.in_interpolation = Interpolation::Hold;
    let keys = [a, b];
    let curve = segment_bezier(&keys, 0, 0, false).unwrap();
    assert!((curve.x2 - (1.0 - LINEAR_SIDE_INFLUENCE)).abs() < 1e-9);
    let half = segment_value(&keys, 0, 0.5, false)[0];
    assert!(half < 5.0 && half > 0.0, "{half}");
}

#[test]
fn spatial_path_constant_speed_and_auto_tangents() {
    let mut keys = vec![
        key(0.0, &[0.0, 0.0]),
        key(1.0, &[10.0, 10.0]),
        key(2.0, &[20.0, 0.0]),
    ];
    for k in &mut keys {
        k.spatial_auto_bezier = true;
    }
    assert!((0..keys.len() - 1).any(|i| segment_is_curved(&keys, i)));
    let (tin, tout) = spatial_tangents(&keys, 1);
    assert!((tout[0] - 20.0 / 6.0).abs() < 1e-9);
    assert!((tin[0] + 20.0 / 6.0).abs() < 1e-9);
    assert!(segment_bezier(&keys, 0, 0, true).is_none());

    let quarter = segment_value(&keys, 0, 0.25, true);
    let middle = segment_value(&keys, 0, 0.5, true);
    assert!(
        quarter[0] > 0.0 && quarter[0] < middle[0],
        "{quarter:?} {middle:?}"
    );
    let distance = |p: &[f64], q: &[f64]| ((p[0] - q[0]).powi(2) + (p[1] - q[1]).powi(2)).sqrt();
    let start = [0.0, 0.0];
    let d1 = distance(&start, &quarter);
    let d2 = distance(&quarter, &middle);
    assert!((d1 - d2).abs() < 0.08, "{d1} vs {d2}");
    let end = segment_value(&keys, 0, 1.0, true);
    close(&end, &[10.0, 10.0], 1e-9);
    close(&segment_value(&keys, 1, 2.0, true), &[20.0, 0.0], 1e-9);
}

#[test]
fn straight_spatial_path_interpolates_the_chord_exactly() {
    let mut keys = vec![
        key(0.0, &[0.0, 0.0]),
        key(1.0, &[10.0, 20.0]),
        key(2.0, &[20.0, 40.0]),
    ];
    for k in &mut keys {
        k.spatial_auto_bezier = true;
    }
    assert!(!(0..keys.len() - 1).any(|i| segment_is_curved(&keys, i)));
    let value = segment_value(&keys, 0, 0.25, true);
    assert!((value[0] - 2.5).abs() < 1e-12 && (value[1] - 5.0).abs() < 1e-12);
    assert!(segment_bezier(&keys, 0, 0, true).is_none());
}

#[test]
fn auto_spatial_identical_keys_hold_still() {
    let mut keys = vec![
        key(0.0, &[5.0, 5.0]),
        key(1.0, &[5.0, 5.0]),
        key(2.0, &[9.0, 9.0]),
    ];
    for k in &mut keys {
        k.spatial_auto_bezier = true;
    }
    let (tin, tout) = spatial_tangents(&keys, 1);
    assert_eq!(tin, [0.0; 3]);
    assert!(tout[0] > 0.0 && tout[1] > 0.0);
    let mid = segment_value(&keys, 0, 0.5, true);
    assert!((mid[0] - 5.0).abs() < 1e-9 && (mid[1] - 5.0).abs() < 1e-9);
}

#[test]
fn roving_keys_retime_by_path_length() {
    let mut keys = vec![
        key(0.0, &[0.0, 0.0]),
        key(0.5, &[1.0, 0.0]),
        key(2.0, &[5.0, 0.0]),
        key(3.0, &[9.0, 0.0]),
    ];
    keys[1].roving = true;
    keys[2].roving = true;
    assert!(retime_roving(&mut keys, true));
    assert!(!keys[0].roving && !keys[3].roving);
    // 0 -> 1 -> 5 -> 9: cumulative 1, 5, 9 over 3 seconds.
    assert!((keys[1].time_seconds - 1.0 / 3.0).abs() < 1e-9);
    assert!((keys[2].time_seconds - 5.0 / 3.0).abs() < 1e-9);
    assert_eq!(keys[1].out_interpolation, Interpolation::Linear);
}

#[test]
fn roving_with_curved_path_uses_arc_length() {
    let mut keys = vec![
        key(0.0, &[0.0, 0.0]),
        key(0.1, &[10.0, 0.0]),
        key(1.0, &[0.0, 10.0]),
    ];
    for k in &mut keys {
        k.spatial_auto_bezier = true;
    }
    keys[1].roving = true;
    assert!(retime_roving(&mut keys, true));
    let half = spatial_segment_length(&keys, 0);
    let whole = spatial_segment_length(&keys, 1);
    assert!(keys[1].time_seconds > 0.1);
    assert!((keys[1].time_seconds - half / (half + whole)).abs() < 1e-6);
}

#[test]
fn orientation_slerp_and_keyed_orientation_match_after_effects() {
    close(
        &orientation_slerp([0.0, 0.0, 0.0], [10.0, 20.0, 30.0], 0.25),
        &[3.4341, 4.4691, 7.7129],
        1e-3,
    );
    close(
        &orientation_slerp([0.0, 0.0, 0.0], [10.0, 20.0, 30.0], 0.5),
        &[6.2643, 9.3531, 15.2190],
        1e-3,
    );
    close(
        &orientation_slerp([0.0, 0.0, 0.0], [0.0, 0.0, 270.0], 0.5),
        &[0.0, 0.0, 315.0],
        1e-9,
    );
    close(
        &orientation_slerp([0.0, 0.0, 0.0], [0.0, 0.0, 720.0], 0.5),
        &[0.0, 0.0, 0.0],
        1e-9,
    );
    assert!(orientation_slerp([f64::NAN, 0.0, 0.0], [10.0, 0.0, 0.0], 0.5)[0].is_nan());
    assert!((orientation_arc_deg([0.0; 3], [0.0, 0.0, 270.0]) - 90.0).abs() < 1e-9);

    let keys = vec![key(0.0, &[0.0, 0.0, 0.0]), key(2.0, &[60.0, 80.0, 40.0])];
    close(
        &evaluate_orientation(&keys, 0.5).unwrap(),
        &[16.9201, 16.0688, 16.0629],
        2e-3,
    );
    close(
        &evaluate_orientation(&keys, 1.0).unwrap(),
        &[30.6186, 35.7617, 28.4317],
        2e-3,
    );
    close(
        &evaluate_orientation(&keys, 2.0).unwrap(),
        &[60.0, 80.0, 40.0],
        1e-9,
    );

    let eased: Vec<Keyframe> = keys
        .iter()
        .map(|k| {
            let mut eased = k.clone();
            eased.in_interpolation = Interpolation::Bezier;
            eased.out_interpolation = Interpolation::Bezier;
            eased.in_influence = osb_ae::smallvec::smallvec![0.33];
            eased.out_influence = osb_ae::smallvec::smallvec![0.33];
            eased
        })
        .collect();
    close(
        &evaluate_orientation(&eased, 0.5).unwrap(),
        &[11.0974, 9.5750, 10.5916],
        2e-3,
    );
    close(
        &evaluate_orientation(&eased, 1.5).unwrap(),
        &[47.6915, 65.7590, 40.3338],
        2e-3,
    );

    let mut held = key(0.0, &[1.0, 2.0, 3.0]);
    held.out_interpolation = Interpolation::Hold;
    close(
        &evaluate_orientation(&[held, key(1.0, &[0.0; 3])], 0.5).unwrap(),
        &[1.0, 2.0, 3.0],
        1e-9,
    );
}

#[test]
fn key_helpers_reverse_mirror_replace_and_measure_speed() {
    let mut keys = vec![key(0.0, &[0.0]), key(1.0, &[10.0]), key(2.0, &[30.0])];
    keys[1].in_speed = osb_ae::smallvec::smallvec![4.0];
    keys[1].out_speed = osb_ae::smallvec::smallvec![6.0];
    time_reverse(&mut keys, false);
    assert!((keys[0].time_seconds - 0.0).abs() < 1e-12);
    assert_eq!(keys[0].value.as_slice(), &[30.0]);
    assert!((keys[1].time_seconds - 1.0).abs() < 1e-12);
    assert_eq!(keys[2].value.as_slice(), &[0.0]);
    assert_eq!(keys[1].in_speed.as_slice(), &[-6.0]);
    assert_eq!(keys[1].out_speed.as_slice(), &[-4.0]);
    close(&evaluate_keys(&keys, 0.5, false).unwrap(), &[20.0], 1e-9);
    assert_eq!(key_at(&keys, 1.0), Some(1));

    let mut replacement = key(1.0, &[50.0]);
    replacement.label = 3;
    let index = set_key(&mut keys, replacement);
    assert_eq!(index, 1);
    assert_eq!(keys[1].value.as_slice(), &[50.0]);
    assert_eq!(keys[1].label, 0);
    assert_eq!(keys[1].in_speed.as_slice(), &[-6.0]);
    assert_eq!(keys.len(), 3);

    let linear = vec![key(0.0, &[0.0]), key(2.0, &[4.0])];
    close(&velocity(&linear, 1.0, false), &[2.0], 1e-9);
    assert!((speed(&linear, 1.0, false) - 2.0).abs() < 1e-9);
}

#[test]
fn still_segments_with_zero_tangents_are_straight_and_have_no_length() {
    // A layer holding still between two eased keys is not a curved path, so
    // normalization must not sample it frame by frame.
    let still = vec![key(0.0, &[320.0, 240.0]), key(60.0, &[320.0, 240.0])];
    assert!(!segment_is_curved(&still, 0));
    assert_eq!(spatial_segment_length(&still, 0), 0.0);

    // A tangent away from the key loops out and back: that is a curve.
    let mut looping = still.clone();
    looping[0].out_tangent = osb_ae::smallvec::smallvec![10.0, 0.0, 0.0];
    assert!(segment_is_curved(&looping, 0));
}

#[test]
fn straight_segment_length_is_the_chord_even_with_eased_handles() {
    let mut keys = vec![key(0.0, &[0.0, 0.0]), key(1.0, &[30.0, 40.0])];
    // Handles on the chord, between the keys: still a straight segment.
    keys[0].out_tangent = osb_ae::smallvec::smallvec![24.0, 32.0, 0.0];
    keys[1].in_tangent = osb_ae::smallvec::smallvec![-3.0, -4.0, 0.0];
    assert!(!segment_is_curved(&keys, 0));
    assert!((spatial_segment_length(&keys, 0) - 50.0).abs() < 1e-12);
    // The numeric table agrees with the closed form.
    let (_, _, ctrl) = spatial_seg_for(&keys, 0).unwrap();
    assert!((SpatialSeg::new(ctrl).length() - 50.0).abs() < 1e-6);
}
