//! Compares the keyframe reduction algorithms on typical storyboard motion.
//!
//! ```text
//! cargo run -p osb-runtime --release --example sampling_benchmark
//! ```
//!
//! Every signal is sampled at 60 fps, as a bake samples a channel. For each
//! algorithm and tolerance the table lists the keys kept (fewer keys = fewer
//! commands), the largest error against the samples, and the time per
//! reduction.

use std::time::Instant;

use osb_runtime::animations::{ChannelSampling, KeyframedValue, OsbEasing, SamplingAlgorithm};
use osb_runtime::math::Vec2;

const STEP: f64 = 1000.0 / 60.0;

/// A small deterministic generator (xorshift), so runs are comparable.
struct Random(u64);

impl Random {
    fn next(&mut self) -> f64 {
        self.0 ^= self.0 << 13;
        self.0 ^= self.0 >> 7;
        self.0 ^= self.0 << 17;
        (self.0 >> 11) as f64 / (1u64 << 53) as f64
    }

    fn signed(&mut self) -> f64 {
        self.next() * 2.0 - 1.0
    }
}

fn eased(a: f64, b: f64, t: f64, easing: OsbEasing) -> f64 {
    a + (b - a) * easing.apply(t as f32) as f64
}

/// Keyframed tweens like an animation program exports: eased moves with holds.
fn tweens(seconds: f64, random: &mut Random) -> Vec<(f64, Vec2)> {
    let easings = [
        OsbEasing::None,
        OsbEasing::OutCubic,
        OsbEasing::InOutSine,
        OsbEasing::OutBack,
        OsbEasing::InQuad,
        OsbEasing::OutElastic,
    ];
    let mut keys = vec![(0.0, Vec2::new(320.0, 240.0))];
    while keys.last().unwrap().0 < seconds * 1000.0 {
        let (time, at) = *keys.last().unwrap();
        let length = 200.0 + random.next() * 1200.0;
        let target = Vec2::new(random.next() * 640.0, random.next() * 480.0);
        keys.push((time + length, target));
        if random.next() < 0.3 {
            keys.push((time + length + 300.0, target));
        }
        let _ = at;
    }
    let mut samples = Vec::new();
    let mut time = 0.0;
    let mut segment = 0;
    let mut pick = 0usize;
    while time <= keys.last().unwrap().0 {
        while keys[segment + 1].0 < time {
            segment += 1;
            pick += 1;
        }
        let (ta, a) = keys[segment];
        let (tb, b) = keys[segment + 1];
        let t = ((time - ta) / (tb - ta)).clamp(0.0, 1.0);
        let easing = easings[pick % easings.len()];
        samples.push((
            time,
            Vec2::new(eased(a.x, b.x, t, easing), eased(a.y, b.y, t, easing)),
        ));
        time += STEP;
    }
    samples
}

/// An orbit with a slowly changing radius (a 3D bake's projected position).
fn orbit(seconds: f64) -> Vec<(f64, Vec2)> {
    (0..(seconds * 60.0) as usize)
        .map(|index| {
            let time = index as f64 * STEP;
            let angle = time / 1000.0 * std::f64::consts::TAU * 0.4;
            let radius = 120.0 + 40.0 * (time / 2300.0).sin();
            (
                time,
                Vec2::new(
                    320.0 + radius * angle.cos(),
                    240.0 + radius * angle.sin() * 0.6,
                ),
            )
        })
        .collect()
}

/// Motion-tracking data: a smooth path with sub-pixel jitter.
fn tracked(seconds: f64, random: &mut Random) -> Vec<(f64, Vec2)> {
    let (mut velocity, mut at) = (Vec2::new(0.0, 0.0), Vec2::new(320.0, 240.0));
    (0..(seconds * 60.0) as usize)
        .map(|index| {
            velocity = velocity * 0.98 + Vec2::new(random.signed(), random.signed()) * 0.3;
            at += velocity;
            let jitter = Vec2::new(random.signed(), random.signed()) * 0.4;
            (index as f64 * STEP, at + jitter)
        })
        .collect()
}

/// A rotation wobble (radians).
fn wobble(seconds: f64) -> Vec<(f64, f64)> {
    (0..(seconds * 60.0) as usize)
        .map(|index| {
            let time = index as f64 * STEP / 1000.0;
            (
                index as f64 * STEP,
                0.3 * (time * 3.1).sin() * (time * 0.7).cos(),
            )
        })
        .collect()
}

/// Opacity pulses: eased fades with holds, as beat-synced flashes are.
fn pulses(seconds: f64) -> Vec<(f64, f64)> {
    (0..(seconds * 60.0) as usize)
        .map(|index| {
            let time = index as f64 * STEP;
            let beat = (time % 500.0) / 500.0;
            let value = if beat < 0.1 {
                beat / 0.1
            } else {
                1.0 - OsbEasing::OutQuad.apply(((beat - 0.1) / 0.9) as f32) as f64
            };
            (time, value)
        })
        .collect()
}

trait Channel: Clone {
    fn reduce(&mut self, sampling: &ChannelSampling);
    fn len(&self) -> usize;
    fn error(&self, original: &Self) -> f64;
}

impl Channel for KeyframedValue<Vec2> {
    fn reduce(&mut self, sampling: &ChannelSampling) {
        self.reduce_2d(sampling);
    }
    fn len(&self) -> usize {
        KeyframedValue::len(self)
    }
    fn error(&self, original: &Self) -> f64 {
        original
            .keyframes()
            .iter()
            .map(|key| (self.value_at(key.time).unwrap() - key.value).length())
            .fold(0.0, f64::max)
    }
}

impl Channel for KeyframedValue<f64> {
    fn reduce(&mut self, sampling: &ChannelSampling) {
        self.reduce_1d(sampling);
    }
    fn len(&self) -> usize {
        KeyframedValue::len(self)
    }
    fn error(&self, original: &Self) -> f64 {
        original
            .keyframes()
            .iter()
            .map(|key| (self.value_at(key.time).unwrap() - key.value).abs())
            .fold(0.0, f64::max)
    }
}

const ALGORITHMS: [SamplingAlgorithm; 4] = [
    SamplingAlgorithm::DouglasPeucker,
    SamplingAlgorithm::Visvalingam,
    SamplingAlgorithm::Optimal,
    SamplingAlgorithm::EasingFit,
];

fn run<C: Channel>(name: &str, original: &C, tolerances: &[f64]) {
    println!("\n{name} ({} samples)", original.len());
    println!(
        "  {:<9} {:<15} {:>6} {:>10} {:>11}",
        "tolerance", "algorithm", "keys", "max error", "time (us)"
    );
    for &tolerance in tolerances {
        for algorithm in ALGORITHMS {
            let sampling = ChannelSampling {
                algorithm,
                tolerance,
                time_step: None,
                decimals: 7,
                start_threshold: 0.0,
                end_threshold: 0.0,
                smoothing: None,
            };
            let runs = 5;
            let mut reduced = original.clone();
            let started = Instant::now();
            for _ in 0..runs {
                reduced = original.clone();
                reduced.reduce(&sampling);
            }
            let micros = started.elapsed().as_secs_f64() * 1e6 / runs as f64;
            println!(
                "  {:<9} {:<15} {:>6} {:>10.4} {:>11.0}",
                tolerance,
                format!("{algorithm:?}"),
                reduced.len(),
                reduced.error(original),
                micros
            );
        }
    }
}

fn vector(samples: Vec<(f64, Vec2)>) -> KeyframedValue<Vec2> {
    let mut value = KeyframedValue::new();
    for (time, at) in samples {
        value.add(time, at);
    }
    value
}

fn scalar(samples: Vec<(f64, f64)>) -> KeyframedValue<f64> {
    let mut value = KeyframedValue::new();
    for (time, at) in samples {
        value.add(time, at);
    }
    value
}

fn main() {
    let mut random = Random(0x9e37_79b9_7f4a_7c15);
    let seconds = 60.0;
    run(
        "eased tweens (move, px)",
        &vector(tweens(seconds, &mut random)),
        &[0.25, 1.0, 2.0],
    );
    run(
        "orbit (move, px)",
        &vector(orbit(seconds)),
        &[0.25, 1.0, 2.0],
    );
    run(
        "tracked with jitter (move, px)",
        &vector(tracked(seconds, &mut random)),
        &[0.25, 1.0, 2.0],
    );
    run(
        "wobble (rotate, rad)",
        &scalar(wobble(seconds)),
        &[0.001, 0.005, 0.02],
    );
    run(
        "pulses (fade)",
        &scalar(pulses(seconds)),
        &[0.005, 0.02, 0.05],
    );
    // Worst case for `Optimal`: every segment is feasible.
    run(
        "linear drift (move, px)",
        &vector(
            (0..(seconds * 60.0) as usize)
                .map(|index| (index as f64 * STEP, Vec2::new(index as f64 * 0.1, 240.0)))
                .collect(),
        ),
        &[1.0],
    );
}
