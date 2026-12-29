#[allow(unused_imports)]
use super::*;

/// One node's keyed channels, in the kind-independent form.
pub(super) struct Channels(pub(super) Vec<(ChannelKind, Vec<Key>)>);

impl Channels {
    /// Runs the post-process on the node's channels; `ranges` are the node's
    /// effective active ranges (its in/out spans, or a single open range when
    /// always active). Returns the offset every channel moved by.
    pub(super) fn apply(
        &mut self,
        context: &ApplyContext,
        ranges: &[(Option<f64>, Option<f64>)],
    ) -> f64 {
        let options = context.options;
        let step = context.time_step;
        let include = options
            .include
            .as_ref()
            .map(|filter| filter.kinds.as_slice());
        let exclude = options
            .exclude
            .as_ref()
            .map(|filter| filter.kinds.as_slice());
        let ranges = if ranges.is_empty() {
            &[(Some(0.0), Some(-1.0))][..]
        } else {
            ranges
        };
        for (channel, keys) in self.0.iter_mut() {
            let dropped = *channel != ChannelKind::Other
                && (include.is_some_and(|kinds| !kinds.is_empty() && !channel.listed_in(kinds))
                    || exclude.is_some_and(|kinds| channel.listed_in(kinds)));
            if dropped {
                keys.clear();
                continue;
            }
            if keys.is_empty() {
                continue;
            }
            let easing_bake = context.easing_bake(*channel);
            let mut processed: Vec<Key> = Vec::new();
            for &(start, end) in ranges.iter() {
                let mut part = keys.clone();
                clip(&mut part, start, end, step);
                if part.is_empty() {
                    continue;
                }
                if let Some(bake) = &easing_bake {
                    part = bake_keys(part, bake, step, *channel);
                }
                if *channel != ChannelKind::Other {
                    for intensity in &options.easing_intensities {
                        if channel.selected_by(&intensity.kinds) {
                            bake_intensity(&mut part, intensity.intensity, step);
                        }
                    }
                    reduce(&mut part, context, *channel);
                    // A reduction algorithm such as EasingFit can introduce a
                    // fresh easing; bake it when conversion was requested.
                    if let Some(bake) = &easing_bake {
                        part = bake_keys(part, bake, step, *channel);
                    }
                }
                processed.extend(part);
            }
            processed.sort_by(|a, b| a.time.total_cmp(&b.time));
            processed.dedup_by(|a, b| (a.time - b.time).abs() < 1e-9);
            *keys = processed;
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

/// Bakes the easings selected by `options` in a keyframe channel into linear
/// sampled keys while keeping every segment's endpoints exact.
pub(super) fn bake_keys(
    keys: Vec<Key>,
    options: &osb_runtime::storyboarding::EasingBakeOptions,
    default_step: f64,
    channel: ChannelKind,
) -> Vec<Key> {
    if keys.len() < 2 || !options.any() {
        return keys;
    }
    let command_kind = match channel {
        ChannelKind::Position => osb_runtime::storyboarding::CommandType::Move,
        ChannelKind::Scale => osb_runtime::storyboarding::CommandType::Scale,
        ChannelKind::Rotation => osb_runtime::storyboarding::CommandType::Rotate,
        ChannelKind::Opacity => osb_runtime::storyboarding::CommandType::Fade,
        ChannelKind::Color => osb_runtime::storyboarding::CommandType::Color,
        ChannelKind::Other => return keys,
    };
    if !options.includes_kind(command_kind) {
        return keys;
    }
    let step = options.time_step.unwrap_or(default_step).max(1e-6);
    let selected = |key: &Key| {
        if key.bezier.is_some() {
            return options.cubic_bezier;
        }
        let named = key.easing != OsbEasing::None;
        named
            && options.named
            && (options.named_easings.is_empty() || options.named_easings.contains(&key.easing))
    };
    let mut out: Vec<Key> = Vec::new();
    for pair in keys.windows(2) {
        let (a, b) = (&pair[0], &pair[1]);
        let span = b.time - a.time;
        if span <= 0.0 || !selected(a) {
            if out.last().is_none_or(|key| key.time < a.time) {
                out.push(a.clone());
            } else if let Some(last) = out.last_mut() {
                *last = a.clone();
            }
            continue;
        }
        let segments = (span / step).ceil().max(2.0) as usize;
        for index in 0..=segments {
            let t = index as f64 / segments as f64;
            let time = a.time + span * t;
            let value = segment_value(a, b, time, 1.0);
            let (easing, bezier) = if index == segments {
                (b.easing, b.bezier)
            } else {
                (OsbEasing::None, None)
            };
            let key = Key {
                time,
                value,
                easing,
                bezier,
            };
            if let Some(last) = out
                .last_mut()
                .filter(|last| (last.time - key.time).abs() < 1e-9)
            {
                *last = key;
            } else {
                out.push(key);
            }
        }
    }
    if let Some(last) = keys.last() {
        if out.last().is_none_or(|key| key.time < last.time) {
            out.push(last.clone());
        }
    }
    out
}

/// Shifts every point of `spans` by `delta`.
pub(super) fn shift_spans(spans: &mut [ActiveSpan], delta: f64) {
    if delta != 0.0 {
        for span in spans {
            span.in_point = span.in_point.map(|time| time + delta);
            span.out_point = span.out_point.map(|time| time + delta);
        }
    }
}

/// Shifts every span of an activity by `delta`.
pub(super) fn shift_activity(activity: Activity, delta: f64) -> Activity {
    match activity {
        Activity::Spans(mut spans) => {
            shift_spans(&mut spans, delta);
            Activity::Spans(spans)
        }
        always => always,
    }
}

/// The concrete clip ranges of an activity.
pub(super) fn activity_ranges(activity: &Activity) -> Vec<(Option<f64>, Option<f64>)> {
    match activity.spans() {
        None => vec![(None, None)],
        Some(spans) => spans
            .iter()
            .map(|span| (span.in_point, span.out_point))
            .collect(),
    }
}

// -- 2D ----------------------------------------------------------------------

pub(super) fn from_channel(channel: &Option<Channel2d>) -> Vec<Key> {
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
                    bezier: None,
                })
                .collect()
        })
        .unwrap_or_default()
}

pub(super) fn into_channel(channel: &mut Option<Channel2d>, keys: Vec<Key>) {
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
