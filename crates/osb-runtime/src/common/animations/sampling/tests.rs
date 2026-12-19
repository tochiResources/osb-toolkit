use super::*;

fn eased_samples(easing: OsbEasing) -> KeyframedValue<f64> {
    let mut value = KeyframedValue::new();
    for step in 0..=100 {
        let t = step as f64 / 100.0;
        value.add(step as f64 * 10.0, 100.0 * easing.apply(t as f32) as f64);
    }
    value
}

fn sampling(algorithm: SamplingAlgorithm) -> ChannelSampling {
    ChannelSampling {
        algorithm,
        tolerance: 0.01,
        time_step: None,
        decimals: 7,
        start_threshold: 0.0,
        end_threshold: 0.0,
        smoothing: None,
    }
}

#[test]
fn optimal_never_keeps_more_than_douglas_peucker() {
    let original = eased_samples(OsbEasing::OutElastic);
    let mut optimal = original.clone();
    optimal.reduce_1d(&sampling(SamplingAlgorithm::Optimal));
    let mut douglas = original.clone();
    douglas.reduce_1d(&sampling(SamplingAlgorithm::DouglasPeucker));
    assert!(
        optimal.len() <= douglas.len(),
        "{} > {}",
        optimal.len(),
        douglas.len()
    );
}

#[test]
fn smoothing_removes_jitter_before_reducing() {
    let mut jittery = KeyframedValue::new();
    for step in 0..=300 {
        let jitter = if step % 2 == 0 { 0.4 } else { -0.4 };
        jittery.add(step as f64 * 16.0, step as f64 * 0.5 + jitter);
    }
    let mut raw = jittery.clone();
    raw.reduce_1d(&ChannelSampling {
        tolerance: 0.1,
        ..sampling(SamplingAlgorithm::Optimal)
    });
    let mut smoothed = jittery.clone();
    smoothed.reduce_1d(&ChannelSampling {
        tolerance: 0.1,
        smoothing: Some(MotionSmoothing {
            min_cutoff: 0.5,
            ..MotionSmoothing::default()
        }),
        ..sampling(SamplingAlgorithm::Optimal)
    });
    assert!(
        smoothed.len() * 4 < raw.len(),
        "{} vs {}",
        smoothed.len(),
        raw.len()
    );
}

#[test]
fn easing_fit_recovers_one_eased_segment() {
    let mut value = eased_samples(OsbEasing::OutCubic);
    value.reduce_1d(&sampling(SamplingAlgorithm::EasingFit));
    assert_eq!(value.len(), 2);
    assert_eq!(value.keyframes()[0].easing, OsbEasing::OutCubic);
}

#[test]
fn every_algorithm_stays_within_tolerance() {
    let original = eased_samples(OsbEasing::InOutSine);
    for algorithm in [
        SamplingAlgorithm::Raw,
        SamplingAlgorithm::DouglasPeucker,
        SamplingAlgorithm::Visvalingam,
        SamplingAlgorithm::Optimal,
        SamplingAlgorithm::EasingFit,
    ] {
        let mut value = original.clone();
        value.reduce_1d(&sampling(algorithm));
        assert!(value.len() <= original.len());
        for key in original.keyframes() {
            let error = (value.value_at(key.time).unwrap() - key.value).abs();
            assert!(error <= 0.01 + 1e-6, "{algorithm:?} error {error}");
        }
    }
}

#[test]
fn thresholds_keep_their_ranges_sampled() {
    let mut value = eased_samples(OsbEasing::None);
    value.reduce_1d(&ChannelSampling {
        start_threshold: 50.0,
        end_threshold: 30.0,
        ..sampling(SamplingAlgorithm::DouglasPeucker)
    });
    // 0..40 (5 keys), the reduced middle 50..970 (2 keys), 980..1000 (3 keys).
    let times: Vec<f64> = value.keyframes().iter().map(|key| key.time).collect();
    assert_eq!(
        times,
        vec![0.0, 10.0, 20.0, 30.0, 40.0, 50.0, 970.0, 980.0, 990.0, 1000.0]
    );
}

#[test]
fn time_step_decimates_before_reducing() {
    let mut value = eased_samples(OsbEasing::None);
    value.reduce_1d(&ChannelSampling {
        time_step: Some(100.0),
        ..sampling(SamplingAlgorithm::Raw)
    });
    assert_eq!(value.len(), 11);
}
