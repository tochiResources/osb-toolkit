//! `Generator.applyGenerate`: the generate post-process (per-kind sampling,
//! in/out points, kind filters, easing intensities, offsets and loops) applied
//! to the keyframes of stored layer objects instead of to a baked storyboard.

use osb_api::storyboarding2d::{Channel2d, ChannelKeyframe, Node2d, Transform2d};
use osb_api::storyboarding3d::{Keyframe1, Keyframe2, Keyframe3, Keyframe4, Node3d};
use osb_api::{CommandSampling, GenerateOptions, OsbEasing, StoryboardCommandKind};
use osb_runtime::animations::{intensity_time, Keyframe, KeyframedValue};
use osb_runtime::storyboarding::{ActiveSpan, Activity};

use StoryboardCommandKind as Kind;

/// A keyframe in a kind-independent form.
#[derive(Debug, Clone, PartialEq)]
struct Key {
    time: f64,
    value: Vec<f64>,
    easing: OsbEasing,
}

/// What a keyframed channel animates, for the kind filters and the sampling.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
enum ChannelKind {
    Position,
    Scale,
    Rotation,
    Opacity,
    Color,
    /// Anchors, pivots and depth: shifted by every-kind offsets only.
    Other,
}

impl ChannelKind {
    fn kinds(self) -> &'static [Kind] {
        match self {
            ChannelKind::Position => &[Kind::Move, Kind::MoveX, Kind::MoveY],
            ChannelKind::Scale => &[Kind::Scale, Kind::ScaleVec],
            ChannelKind::Rotation => &[Kind::Rotate],
            ChannelKind::Opacity => &[Kind::Fade],
            ChannelKind::Color => &[Kind::Color],
            ChannelKind::Other => &[],
        }
    }

    /// Whether `kinds` selects the channel; an empty list selects every channel.
    fn selected_by(self, kinds: &[Kind]) -> bool {
        kinds.is_empty() || self.listed_in(kinds)
    }

    fn listed_in(self, kinds: &[Kind]) -> bool {
        self.kinds().iter().any(|kind| kinds.contains(kind))
    }
}

/// The resolved inputs of the post-process.
pub(crate) struct ApplyContext<'a> {
    pub options: &'a GenerateOptions,
    pub sampling: CommandSampling,
    pub time_step: f64,
}

impl<'a> ApplyContext<'a> {
    pub(crate) fn new(configured: &CommandSampling, options: &'a GenerateOptions) -> Self {
        let sampling = match &options.sampling {
            Some(over) => configured.merged(over),
            None => *configured,
        };
        let time_step = sampling.finest_time_step(options.time_step);
        ApplyContext {
            options,
            sampling,
            time_step,
        }
    }

    /// The sampling kind of a channel: position constant on one axis uses
    /// `moveX`/`moveY` when configured, uniform scale uses `scale`.
    fn sampling_kind(&self, channel: ChannelKind, keys: &[Key]) -> Option<Kind> {
        let constant = |axis: usize| {
            keys.windows(2).all(|pair| {
                (pair[0].value.get(axis).copied().unwrap_or(0.0)
                    - pair[1].value.get(axis).copied().unwrap_or(0.0))
                .abs()
                    < 1e-9
            })
        };
        Some(match channel {
            ChannelKind::Position if constant(1) && self.sampling.move_x.is_some() => Kind::MoveX,
            ChannelKind::Position if constant(0) && self.sampling.move_y.is_some() => Kind::MoveY,
            ChannelKind::Position => Kind::Move,
            ChannelKind::Scale => {
                let uniform = keys
                    .iter()
                    .all(|key| key.value.len() < 2 || (key.value[0] - key.value[1]).abs() < 1e-9);
                if uniform && self.sampling.scale.is_some() {
                    Kind::Scale
                } else {
                    Kind::ScaleVec
                }
            }
            ChannelKind::Rotation => Kind::Rotate,
            ChannelKind::Opacity => Kind::Fade,
            ChannelKind::Color => Kind::Color,
            ChannelKind::Other => return None,
        })
    }
}

fn value_at(keys: &[Key], time: f64) -> Vec<f64> {
    match keys.iter().position(|key| key.time > time) {
        None => keys.last().map(|key| key.value.clone()).unwrap_or_default(),
        Some(0) => keys[0].value.clone(),
        Some(next) => segment_value(&keys[next - 1], &keys[next], time, 1.0),
    }
}

fn segment_value(a: &Key, b: &Key, time: f64, intensity: f64) -> Vec<f64> {
    let span = b.time - a.time;
    let t = if span <= 0.0 {
        1.0
    } else {
        ((time - a.time) / span).clamp(0.0, 1.0)
    };
    let t = f64::from(a.easing.apply(intensity_time(t, intensity) as f32));
    <Vec<f64> as osb_runtime::animations::Interpolate>::lerp(&a.value, &b.value, t)
}

/// Linear samples of the segment `a -> b` between `from` and `to` (inclusive),
/// every `step` milliseconds.
fn sample_segment(a: &Key, b: &Key, from: f64, to: f64, step: f64, intensity: f64) -> Vec<Key> {
    let mut keys = Vec::new();
    let mut time = from;
    loop {
        let at = time.min(to);
        keys.push(Key {
            time: at,
            value: segment_value(a, b, at, intensity),
            easing: OsbEasing::None,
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
fn clip(keys: &mut Vec<Key>, start: Option<f64>, end: Option<f64>, step: f64) {
    if keys.is_empty() || (start.is_none() && end.is_none()) {
        return;
    }
    let start = start.unwrap_or(f64::NEG_INFINITY);
    let end = end.unwrap_or(f64::INFINITY);
    let first = keys[0].time;
    let last = keys[keys.len() - 1].time;
    if end < first || start > last {
        // The range only sees a held value: keep one key at the range start.
        let time = start.max(first.min(end)).min(end);
        let value = value_at(keys, time.clamp(first, last));
        *keys = vec![Key {
            time: if time.is_finite() { time } else { first },
            value,
            easing: OsbEasing::None,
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
        // A cut segment: sample its kept part.
        if out.last().is_some_and(|key| key.time >= from) {
            out.pop();
        }
        if a.easing == OsbEasing::None {
            out.push(Key {
                time: from,
                value: segment_value(a, b, from, 1.0),
                easing: OsbEasing::None,
            });
            out.push(Key {
                time: to,
                value: segment_value(a, b, to, 1.0),
                easing: b.easing,
            });
        } else {
            out.extend(sample_segment(a, b, from, to, step, 1.0));
            if let Some(key) = out.last_mut() {
                if to == b.time {
                    key.easing = b.easing;
                }
            }
        }
    }
    if keys.len() == 1 {
        out = keys.clone();
    }
    *keys = out;
}

/// Bakes an easing intensity into the keys: every segment is sampled with the
/// intensity applied, since keyframes carry no intensity.
fn bake_intensity(keys: &mut Vec<Key>, intensity: f64, step: f64) {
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

fn reduce(keys: &mut Vec<Key>, context: &ApplyContext, channel: ChannelKind) {
    if keys.len() < 3 {
        return;
    }
    let Some(kind) = context.sampling_kind(channel, keys) else {
        return;
    };
    let Some(resolved) = context.sampling.resolve(kind, context.options.time_step) else {
        return;
    };
    let mut value = KeyframedValue::from_keyframes(
        keys.iter()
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
        })
        .collect();
}

/// Repeats the keys from `start` `count` times, one period after another, like
/// a loop group would.
fn unroll(keys: &mut Vec<Key>, start: f64, period: f64, count: u32) {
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

/// One node's keyed channels, in the kind-independent form.
struct Channels(Vec<(ChannelKind, Vec<Key>)>);

impl Channels {
    /// Runs the post-process on the node's channels; `range` is the node's
    /// effective in/out range. Returns the offset every channel moved by.
    fn apply(&mut self, context: &ApplyContext, range: (Option<f64>, Option<f64>)) -> f64 {
        let options = context.options;
        let step = context.time_step;
        for (_, keys) in self.0.iter_mut() {
            clip(keys, range.0, range.1, step);
        }
        let include = options
            .include
            .as_ref()
            .map(|filter| filter.kinds.as_slice());
        let exclude = options
            .exclude
            .as_ref()
            .map(|filter| filter.kinds.as_slice());
        for (channel, keys) in self.0.iter_mut() {
            if *channel == ChannelKind::Other {
                continue;
            }
            let dropped = include
                .is_some_and(|kinds| !kinds.is_empty() && !channel.listed_in(kinds))
                || exclude.is_some_and(|kinds| channel.listed_in(kinds));
            if dropped {
                keys.clear();
            }
        }
        for intensity in &options.easing_intensities {
            for (channel, keys) in self.0.iter_mut() {
                if *channel != ChannelKind::Other && channel.selected_by(&intensity.kinds) {
                    bake_intensity(keys, intensity.intensity, step);
                }
            }
        }
        for (channel, keys) in self.0.iter_mut() {
            reduce(keys, context, *channel);
        }
        let mut shifted = 0.0;
        for offset in &options.offsets {
            if offset.kinds.is_empty() {
                shifted += offset.offset;
            }
            for (channel, keys) in self.0.iter_mut() {
                if offset.kinds.is_empty() || channel.listed_in(&offset.kinds) {
                    for key in keys.iter_mut() {
                        key.time += offset.offset;
                    }
                }
            }
        }
        for wrap in &options.loops {
            let selected = |channel: &ChannelKind| {
                if wrap.kinds.is_empty() {
                    true
                } else {
                    channel.listed_in(&wrap.kinds)
                }
            };
            let times = self
                .0
                .iter()
                .filter(|(channel, _)| selected(channel))
                .flat_map(|(_, keys)| keys.iter().map(|key| key.time));
            let (first, last) = times.fold((f64::INFINITY, f64::NEG_INFINITY), |(lo, hi), time| {
                (lo.min(time), hi.max(time))
            });
            if !first.is_finite() {
                continue;
            }
            let start = wrap.start_time.unwrap_or(first);
            for (channel, keys) in self.0.iter_mut() {
                if selected(channel) {
                    unroll(keys, start, last - start, wrap.count.max(1) as u32);
                }
            }
        }
        shifted
    }
}

/// Shifts every point of `spans` by `delta`.
fn shift_spans(spans: &mut [ActiveSpan], delta: f64) {
    if delta != 0.0 {
        for span in spans {
            span.in_point = span.in_point.map(|time| time + delta);
            span.out_point = span.out_point.map(|time| time + delta);
        }
    }
}

/// Shifts every span of an activity by `delta`.
fn shift_activity(activity: Activity, delta: f64) -> Activity {
    match activity {
        Activity::Spans(mut spans) => {
            shift_spans(&mut spans, delta);
            Activity::Spans(spans)
        }
        always => always,
    }
}

// -- 2D ----------------------------------------------------------------------

fn from_channel(channel: &Option<Channel2d>) -> Vec<Key> {
    channel
        .as_ref()
        .map(|channel| {
            channel
                .keys
                .iter()
                .map(|key| Key {
                    time: key.time,
                    value: key.value.clone(),
                    easing: key.easing.unwrap_or(OsbEasing::None),
                })
                .collect()
        })
        .unwrap_or_default()
}

fn into_channel(channel: &mut Option<Channel2d>, keys: Vec<Key>) {
    if channel.is_none() && keys.is_empty() {
        return;
    }
    *channel = Some(Channel2d {
        keys: keys
            .into_iter()
            .map(|key| ChannelKeyframe {
                time: key.time,
                value: key.value,
                easing: (key.easing != OsbEasing::None).then_some(key.easing),
            })
            .collect(),
    });
}

/// Applies the post-process to a stored 2D object and its children.
pub(crate) fn apply_node2d(node: &mut Node2d, context: &ApplyContext, activity: &Activity) {
    // Keyframes are clipped to the hull of the active spans; the spans stay on
    // the node (shifted with it), so the gaps between them are cut at output.
    let activity = activity.within(&node.active_spans);
    let range = activity.hull();
    let transform = node.transform.get_or_insert_with(Transform2d::default);
    let mut channels = Channels(vec![
        (ChannelKind::Position, from_channel(&transform.position)),
        (ChannelKind::Scale, from_channel(&transform.scale)),
        (ChannelKind::Rotation, from_channel(&transform.rotation)),
        (ChannelKind::Opacity, from_channel(&transform.opacity)),
        (ChannelKind::Color, from_channel(&transform.color)),
        (ChannelKind::Other, from_channel(&transform.anchor)),
    ]);
    let shifted = channels.apply(context, range);
    let mut keys = channels.0.into_iter().map(|(_, keys)| keys);
    for channel in [
        &mut transform.position,
        &mut transform.scale,
        &mut transform.rotation,
        &mut transform.opacity,
        &mut transform.color,
        &mut transform.anchor,
    ] {
        into_channel(channel, keys.next().unwrap_or_default());
    }
    if node.transform.as_ref() == Some(&Transform2d::default()) {
        node.transform = None;
    }
    shift_spans(&mut node.active_spans, shifted);
    let activity = shift_activity(activity, shifted);
    for child in node.children.iter_mut() {
        apply_node2d(child, context, &activity);
    }
}

// -- 3D ----------------------------------------------------------------------

fn keys1(keys: &[Keyframe1]) -> Vec<Key> {
    keys.iter()
        .map(|key| Key {
            time: key.time,
            value: vec![key.value],
            easing: OsbEasing::None,
        })
        .collect()
}

fn keys2(keys: &[Keyframe2]) -> Vec<Key> {
    keys.iter()
        .map(|key| Key {
            time: key.time,
            value: key.value.to_vec(),
            easing: OsbEasing::None,
        })
        .collect()
}

fn keys3(keys: &[Keyframe3]) -> Vec<Key> {
    keys.iter()
        .map(|key| Key {
            time: key.time,
            value: key.value.to_vec(),
            easing: OsbEasing::None,
        })
        .collect()
}

fn keys4(keys: &[Keyframe4]) -> Vec<Key> {
    keys.iter()
        .map(|key| Key {
            time: key.time,
            value: key.value.to_vec(),
            easing: OsbEasing::None,
        })
        .collect()
}

fn component(value: &[f64], index: usize) -> f64 {
    value.get(index).copied().unwrap_or(0.0)
}

/// 3D keyframes are linear: eased keys (from a reduction) are sampled back to
/// linear keys.
fn linearized(keys: Vec<Key>, step: f64) -> Vec<Key> {
    if keys.iter().all(|key| key.easing == OsbEasing::None) {
        return keys;
    }
    let mut out: Vec<Key> = Vec::new();
    for pair in keys.windows(2) {
        let (a, b) = (&pair[0], &pair[1]);
        let mut samples = if a.easing == OsbEasing::None {
            vec![a.clone(), b.clone()]
        } else {
            sample_segment(a, b, a.time, b.time, step, 1.0)
        };
        if !out.is_empty() {
            samples.remove(0);
        }
        out.extend(samples);
    }
    if keys.len() == 1 {
        out = keys;
    }
    out
}

/// Applies the post-process to a stored 3D object and its children.
/// Applies the post-process to every numeric channel of an After Effects
/// project's layers, before they are baked (`ImportPlan.fromAeProject`). With
/// `clip`, each layer's in/out points bound its keys.
pub(crate) fn apply_ae_project(
    project: &mut osb_runtime::after_effects::AeProject,
    context: &ApplyContext,
    clip: bool,
) {
    for layer in project
        .items
        .iter_mut()
        .flat_map(|item| item.layers.iter_mut())
    {
        let range = if clip {
            (Some(layer.start_time), Some(layer.end_time))
        } else {
            (None, None)
        };
        let numeric: Vec<usize> = layer
            .channels
            .iter()
            .enumerate()
            .filter(|(_, channel)| channel.keyframes.iter().all(|key| key.text.is_none()))
            .map(|(index, _)| index)
            .collect();
        let mut channels = Channels(
            numeric
                .iter()
                .map(|&index| {
                    let channel = &layer.channels[index];
                    let kind = match channel.property.as_str() {
                        "position" => ChannelKind::Position,
                        "scale" => ChannelKind::Scale,
                        "rotation" => ChannelKind::Rotation,
                        "opacity" => ChannelKind::Opacity,
                        _ => ChannelKind::Other,
                    };
                    let keys = channel
                        .keyframes
                        .iter()
                        .map(|key| Key {
                            time: key.time,
                            value: vec![key.value],
                            easing: key.easing,
                        })
                        .collect();
                    (kind, keys)
                })
                .collect(),
        );
        channels.apply(context, range);
        for (&index, (_, keys)) in numeric.iter().zip(channels.0) {
            let channel = &mut layer.channels[index];
            channel.keyframes = keys
                .into_iter()
                .map(|key| osb_runtime::after_effects::AeKeyframe {
                    time: key.time,
                    value: key.value.first().copied().unwrap_or(0.0),
                    easing: key.easing,
                    ..Default::default()
                })
                .collect();
        }
    }
}

pub(crate) fn apply_node3d(node: &mut Node3d, context: &ApplyContext, activity: &Activity) {
    // Keyframes are clipped to the hull of the active spans; the spans stay on
    // the node (shifted with it), so the gaps between them are cut at output.
    let activity = activity.within(&node.active_spans);
    let range = activity.hull();
    let mut channels = Channels(vec![
        (ChannelKind::Position, keys3(&node.position)),
        (ChannelKind::Scale, keys3(&node.scale)),
        (ChannelKind::Rotation, keys3(&node.rotation)),
        (ChannelKind::Rotation, keys1(&node.rotation_x)),
        (ChannelKind::Rotation, keys1(&node.rotation_y)),
        (ChannelKind::Rotation, keys1(&node.rotation_z)),
        (ChannelKind::Rotation, keys4(&node.orientation)),
        (ChannelKind::Scale, keys2(&node.sprite_scale)),
        (ChannelKind::Rotation, keys1(&node.sprite_rotation)),
        (ChannelKind::Color, keys4(&node.color)),
        (ChannelKind::Opacity, keys1(&node.opacity)),
        (ChannelKind::Other, keys3(&node.pivot)),
        (ChannelKind::Other, keys1(&node.z_depth)),
    ]);
    let shifted = channels.apply(context, range);
    let step = context.time_step;
    let mut keys = channels
        .0
        .into_iter()
        .map(|(_, keys)| linearized(keys, step));
    let mut next = || keys.next().unwrap_or_default();
    let to1 = |keys: Vec<Key>| -> Vec<Keyframe1> {
        keys.into_iter()
            .map(|key| Keyframe1 {
                time: key.time,
                value: component(&key.value, 0),
            })
            .collect()
    };
    let to2 = |keys: Vec<Key>| -> Vec<Keyframe2> {
        keys.into_iter()
            .map(|key| Keyframe2 {
                time: key.time,
                value: [component(&key.value, 0), component(&key.value, 1)],
            })
            .collect()
    };
    let to3 = |keys: Vec<Key>| -> Vec<Keyframe3> {
        keys.into_iter()
            .map(|key| Keyframe3 {
                time: key.time,
                value: [
                    component(&key.value, 0),
                    component(&key.value, 1),
                    component(&key.value, 2),
                ],
            })
            .collect()
    };
    let to4 = |keys: Vec<Key>| -> Vec<Keyframe4> {
        keys.into_iter()
            .map(|key| Keyframe4 {
                time: key.time,
                value: [
                    component(&key.value, 0),
                    component(&key.value, 1),
                    component(&key.value, 2),
                    component(&key.value, 3),
                ],
            })
            .collect()
    };
    node.position = to3(next());
    node.scale = to3(next());
    node.rotation = to3(next());
    node.rotation_x = to1(next());
    node.rotation_y = to1(next());
    node.rotation_z = to1(next());
    node.orientation = to4(next());
    node.sprite_scale = to2(next());
    node.sprite_rotation = to1(next());
    node.color = to4(next());
    node.opacity = to1(next());
    node.pivot = to3(next());
    node.z_depth = to1(next());
    shift_spans(&mut node.active_spans, shifted);
    let activity = shift_activity(activity, shifted);
    for child in node.children.iter_mut() {
        apply_node3d(child, context, &activity);
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    fn key(time: f64, value: f64, easing: OsbEasing) -> Key {
        Key {
            time,
            value: vec![value],
            easing,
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
}
