#[allow(unused_imports)]
use super::*;

/// One node's keyed channels, in the kind-independent form.
pub(super) struct Channels(pub(super) Vec<(ChannelKind, Vec<Key>)>);

impl Channels {
    /// Runs the post-process on the node's channels; `range` is the node's
    /// effective in/out range. Returns the offset every channel moved by.
    pub(super) fn apply(
        &mut self,
        context: &ApplyContext,
        range: (Option<f64>, Option<f64>),
    ) -> f64 {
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
