#[allow(unused_imports)]
use super::*;

pub(super) fn value_at(keys: &[Key], time: f64) -> Vec<f64> {
    match keys.iter().position(|key| key.time > time) {
        None => keys.last().map(|key| key.value.clone()).unwrap_or_default(),
        Some(0) => keys[0].value.clone(),
        Some(next) => segment_value(&keys[next - 1], &keys[next], time, 1.0),
    }
}

pub(super) fn segment_value(a: &Key, b: &Key, time: f64, intensity: f64) -> Vec<f64> {
    let span = b.time - a.time;
    let t = if span <= 0.0 {
        1.0
    } else {
        ((time - a.time) / span).clamp(0.0, 1.0)
    };
    let t = match a.bezier {
        Some(curve) => curve.apply(t),
        None => f64::from(a.easing.apply(intensity_time(t, intensity) as f32)),
    };
    <Vec<f64> as osb_runtime::animations::Interpolate>::lerp(&a.value, &b.value, t)
}

/// Linear samples of the segment `a -> b` between `from` and `to` (inclusive),
/// every `step` milliseconds.
pub(super) fn sample_segment(
    a: &Key,
    b: &Key,
    from: f64,
    to: f64,
    step: f64,
    intensity: f64,
) -> Vec<Key> {
    let mut keys = Vec::new();
    let mut time = from;
    loop {
        let at = time.min(to);
        keys.push(Key {
            time: at,
            value: segment_value(a, b, at, intensity),
            easing: OsbEasing::None,
            bezier: None,
        });
        if at >= to {
            break;
        }
        time += step.max(1.0);
    }
    keys
}

/// Keeps the keys inside `[start, end]`; a segment the range cuts is sampled
/// from the cut point, so the motion inside the range is unchanged.
pub(super) fn clip(keys: &mut Vec<Key>, start: Option<f64>, end: Option<f64>, step: f64) {
    if keys.is_empty() || (start.is_none() && end.is_none()) {
        return;
    }
    let start = start.unwrap_or(f64::NEG_INFINITY);
    let end = end.unwrap_or(f64::INFINITY);
    if start > end {
        keys.clear();
        return;
    }
    let first = keys[0].time;
    let last = keys[keys.len() - 1].time;
    if keys.len() == 1 {
        let mut key = keys[0].clone();
        let time = if key.time < start {
            start
        } else if key.time > end {
            end
        } else {
            key.time
        };
        if time.is_finite() {
            key.time = time;
        }
        *keys = vec![key];
        return;
    }
    if end < first || start > last {
        // The range only sees a held value: keep one key at the range start.
        let time = start.max(first.min(end)).min(end);
        let value = value_at(keys, time.clamp(first, last));
        *keys = vec![Key {
            time: if time.is_finite() { time } else { first },
            value,
            easing: OsbEasing::None,
            bezier: None,
        }];
        return;
    }
    let mut out: Vec<Key> = Vec::new();
    for pair in keys.windows(2) {
        let (a, b) = (&pair[0], &pair[1]);
        if b.time < start || a.time > end {
            continue;
        }
        let from = a.time.max(start);
        let to = b.time.min(end);
        if from == a.time && to == b.time {
            if out.last().is_none_or(|key| key.time < a.time) {
                out.push(a.clone());
            }
            out.push(b.clone());
            continue;
        }
        // A cut segment: sample its kept part so in/out points never mangle
        // eased or cubic-bezier motion.
        if out.last().is_some_and(|key| key.time >= from) {
            out.pop();
        }
        if a.easing == OsbEasing::None && a.bezier.is_none() {
            out.push(Key {
                time: from,
                value: segment_value(a, b, from, 1.0),
                easing: OsbEasing::None,
                bezier: None,
            });
            out.push(Key {
                time: to,
                value: segment_value(a, b, to, 1.0),
                easing: b.easing,
                bezier: b.bezier,
            });
        } else {
            out.extend(sample_segment(a, b, from, to, step, 1.0));
            if let Some(key) = out.last_mut() {
                if to == b.time {
                    key.easing = b.easing;
                    key.bezier = b.bezier;
                }
            }
        }
    }
    if out.is_empty() {
        // The range was inside the span but produced no overlapping segments
        // (degenerate ranges): hold the value at the range start.
        let time = start.max(first).min(end).min(last);
        let value = value_at(keys, time.clamp(first, last));
        out.push(Key {
            time: if time.is_finite() { time } else { first },
            value,
            easing: OsbEasing::None,
            bezier: None,
        });
    }
    *keys = out;
}

/// Bakes an easing intensity into the keys: every segment is sampled with the
/// intensity applied, since keyframes carry no intensity.
pub(super) fn bake_intensity(keys: &mut Vec<Key>, intensity: f64, step: f64) {
    if (intensity - 1.0).abs() < 1e-12 || keys.len() < 2 {
        return;
    }
    let mut out: Vec<Key> = Vec::new();
    for pair in keys.windows(2) {
        let (a, b) = (&pair[0], &pair[1]);
        let mut samples = sample_segment(a, b, a.time, b.time, step, intensity);
        if !out.is_empty() {
            samples.remove(0);
        }
        out.extend(samples);
    }
    *keys = out;
}

pub(super) fn reduce(keys: &mut Vec<Key>, context: &ApplyContext, channel: ChannelKind) {
    if keys.len() < 3 {
        return;
    }
    let Some(kind) = context.sampling_kind(channel, keys) else {
        return;
    };
    let Some(resolved) = context.sampling.resolve(kind, context.options.time_step) else {
        return;
    };
    // Cubic-bezier curves cannot live on `Keyframe` channels; sample them
    // into linear keys before reduction so the curve is not silently lost.
    let source_keys = if keys.iter().any(|key| key.bezier.is_some()) {
        super::channels::bake_keys(
            keys.clone(),
            &osb_runtime::storyboarding::EasingBakeOptions {
                named: false,
                cubic_bezier: true,
                named_easings: Vec::new(),
                kinds: None,
                time_step: Some(context.time_step),
                decimals: None,
            },
            context.time_step,
            channel,
        )
    } else {
        keys.clone()
    };
    let mut value = KeyframedValue::from_keyframes(
        source_keys
            .iter()
            .map(|key| Keyframe {
                time: key.time,
                value: key.value.clone(),
                easing: key.easing,
            })
            .collect(),
    );
    value.reduce_with(&resolved.to_runtime(), |a: &Vec<f64>, b: &Vec<f64>| {
        a.iter()
            .zip(b)
            .map(|(x, y)| (x - y) * (x - y))
            .sum::<f64>()
            .sqrt()
    });
    *keys = value
        .keyframes()
        .iter()
        .map(|key| Key {
            time: key.time,
            value: key.value.clone(),
            easing: key.easing,
            bezier: None,
        })
        .collect::<Vec<Key>>();
}

/// Repeats the keys from `start` `count` times, one period after another, like
/// a loop group would.
pub(super) fn unroll(keys: &mut Vec<Key>, start: f64, period: f64, count: u32) {
    if period <= 0.0 || count <= 1 {
        return;
    }
    let body: Vec<Key> = keys
        .iter()
        .filter(|key| key.time >= start)
        .cloned()
        .collect();
    if body.is_empty() {
        return;
    }
    for iteration in 1..count {
        let shift = period * iteration as f64;
        for key in &body {
            let time = key.time + shift;
            if keys.last().is_some_and(|last| last.time >= time) {
                // The previous iteration's end key coincides with this start.
                let last = keys.len() - 1;
                keys[last] = Key {
                    time,
                    ..key.clone()
                };
            } else {
                keys.push(Key {
                    time,
                    ..key.clone()
                });
            }
        }
    }
}
