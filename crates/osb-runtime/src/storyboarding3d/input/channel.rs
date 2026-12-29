#[allow(unused_imports)]
use super::*;

// -- scene-level easing / retiming (M39) ------------------------------------

pub(super) fn channel_from_4(keys: &[Keyframe4]) -> Channel {
    let mut kv = KeyframedValue::new();
    for key in keys {
        kv.add(
            key.time,
            Color4::new(key.value[0], key.value[1], key.value[2], key.value[3]),
        );
    }
    Channel::Color(kv)
}

pub(super) fn write_4(channel: Channel, keys: &mut Vec<Keyframe4>) {
    if let Channel::Color(kv) = channel {
        *keys = kv
            .keyframes()
            .iter()
            .map(|key| Keyframe4 {
                time: key.time,
                value: [key.value.r, key.value.g, key.value.b, key.value.a],
            })
            .collect();
    }
}

pub(super) fn ease_4(keys: &mut Vec<Keyframe4>, easing: OsbEasing, samples: usize) {
    if keys.len() >= 2 {
        write_4(channel_from_4(keys).ease(easing, samples), keys);
    }
}

pub(super) fn bezier_4(keys: &mut Vec<Keyframe4>, bezier: [f64; 4], samples: usize) {
    if keys.len() >= 2 {
        write_4(
            channel_from_4(keys).ease_bezier(bezier[0], bezier[1], bezier[2], bezier[3], samples),
            keys,
        );
    }
}

pub(super) fn retime_4(keys: &mut [Keyframe4], factor: f64, anchor: f64) {
    for key in keys {
        key.time = anchor + (key.time - anchor) * factor;
    }
}

pub(super) fn channel_from_3(keys: &[Keyframe3]) -> Channel {
    let mut kv = KeyframedValue::new();
    for key in keys {
        kv.add(
            key.time,
            Vec3::new(key.value[0], key.value[1], key.value[2]),
        );
    }
    Channel::Vector3(kv)
}

pub(super) fn channel_from_2(keys: &[Keyframe2]) -> Channel {
    let mut kv = KeyframedValue::new();
    for key in keys {
        kv.add(key.time, Vec2::new(key.value[0], key.value[1]));
    }
    Channel::Vector2(kv)
}

pub(super) fn channel_from_1(keys: &[Keyframe1]) -> Channel {
    let mut kv = KeyframedValue::new();
    for key in keys {
        kv.add(key.time, key.value);
    }
    Channel::Scalar(kv)
}

pub(super) fn write_3(channel: Channel, keys: &mut Vec<Keyframe3>) {
    if let Channel::Vector3(kv) = channel {
        *keys = kv
            .keyframes()
            .iter()
            .map(|key| Keyframe3 {
                time: key.time,
                value: [key.value.x, key.value.y, key.value.z],
            })
            .collect();
    }
}

pub(super) fn write_2(channel: Channel, keys: &mut Vec<Keyframe2>) {
    if let Channel::Vector2(kv) = channel {
        *keys = kv
            .keyframes()
            .iter()
            .map(|key| Keyframe2 {
                time: key.time,
                value: [key.value.x, key.value.y],
            })
            .collect();
    }
}

pub(super) fn write_1(channel: Channel, keys: &mut Vec<Keyframe1>) {
    if let Channel::Scalar(kv) = channel {
        *keys = kv
            .keyframes()
            .iter()
            .map(|key| Keyframe1 {
                time: key.time,
                value: key.value,
            })
            .collect();
    }
}

pub(super) fn ease_3(keys: &mut Vec<Keyframe3>, easing: OsbEasing, samples: usize) {
    if keys.len() >= 2 {
        write_3(channel_from_3(keys).ease(easing, samples), keys);
    }
}

pub(super) fn ease_2(keys: &mut Vec<Keyframe2>, easing: OsbEasing, samples: usize) {
    if keys.len() >= 2 {
        write_2(channel_from_2(keys).ease(easing, samples), keys);
    }
}

pub(super) fn ease_1(keys: &mut Vec<Keyframe1>, easing: OsbEasing, samples: usize) {
    if keys.len() >= 2 {
        write_1(channel_from_1(keys).ease(easing, samples), keys);
    }
}

pub(super) fn bezier_3(keys: &mut Vec<Keyframe3>, bezier: [f64; 4], samples: usize) {
    if keys.len() >= 2 {
        write_3(
            channel_from_3(keys).ease_bezier(bezier[0], bezier[1], bezier[2], bezier[3], samples),
            keys,
        );
    }
}

pub(super) fn bezier_2(keys: &mut Vec<Keyframe2>, bezier: [f64; 4], samples: usize) {
    if keys.len() >= 2 {
        write_2(
            channel_from_2(keys).ease_bezier(bezier[0], bezier[1], bezier[2], bezier[3], samples),
            keys,
        );
    }
}

pub(super) fn bezier_1(keys: &mut Vec<Keyframe1>, bezier: [f64; 4], samples: usize) {
    if keys.len() >= 2 {
        write_1(
            channel_from_1(keys).ease_bezier(bezier[0], bezier[1], bezier[2], bezier[3], samples),
            keys,
        );
    }
}

pub(super) fn clip_channel(clip: &TimelineClipInput) -> Option<Channel> {
    let first = clip.keys.first()?;
    let components = first.value.len();
    let mut scalar = KeyframedValue::new();
    let mut vector2 = KeyframedValue::new();
    let mut vector3 = KeyframedValue::new();
    let mut color = KeyframedValue::new();
    for key in &clip.keys {
        let value = |index: usize| key.value.get(index).copied().unwrap_or(0.0);
        match components {
            1 => {
                scalar.add(key.time, value(0));
            }
            2 => {
                vector2.add(key.time, Vec2::new(value(0), value(1)));
            }
            3 => {
                vector3.add(key.time, Vec3::new(value(0), value(1), value(2)));
            }
            4 => {
                color.add(
                    key.time,
                    Color4::new(value(0), value(1), value(2), value(3)),
                );
            }
            _ => return None,
        }
    }
    Some(match components {
        1 => Channel::Scalar(scalar),
        2 => Channel::Vector2(vector2),
        3 => Channel::Vector3(vector3),
        4 => Channel::Color(color),
        _ => return None,
    })
}

pub(super) fn write_clip_channel(clip: &mut TimelineClipInput, channel: Channel) {
    match channel {
        Channel::Scalar(kv) => {
            clip.keys = kv
                .keyframes()
                .iter()
                .map(|key| TimelineKeyInput {
                    time: key.time,
                    value: vec![key.value],
                    easing: None,
                })
                .collect();
        }
        Channel::Vector2(kv) => {
            clip.keys = kv
                .keyframes()
                .iter()
                .map(|key| TimelineKeyInput {
                    time: key.time,
                    value: vec![key.value.x, key.value.y],
                    easing: None,
                })
                .collect();
        }
        Channel::Vector3(kv) => {
            clip.keys = kv
                .keyframes()
                .iter()
                .map(|key| TimelineKeyInput {
                    time: key.time,
                    value: vec![key.value.x, key.value.y, key.value.z],
                    easing: None,
                })
                .collect();
        }
        Channel::Color(kv) => {
            clip.keys = kv
                .keyframes()
                .iter()
                .map(|key| TimelineKeyInput {
                    time: key.time,
                    value: vec![key.value.r, key.value.g, key.value.b, key.value.a],
                    easing: None,
                })
                .collect();
        }
    }
}

pub(super) fn ease_timeline(timeline: &mut TimelineInput, easing: OsbEasing, samples: usize) {
    for clip in &mut timeline.clips {
        if let Some(channel) = clip_channel(clip) {
            write_clip_channel(clip, channel.ease(easing, samples));
        }
    }
    for child in &mut timeline.children {
        ease_timeline(child, easing, samples);
    }
}

pub(super) fn bezier_timeline(timeline: &mut TimelineInput, bezier: [f64; 4], samples: usize) {
    for clip in &mut timeline.clips {
        if let Some(channel) = clip_channel(clip) {
            write_clip_channel(
                clip,
                channel.ease_bezier(bezier[0], bezier[1], bezier[2], bezier[3], samples),
            );
        }
    }
    for child in &mut timeline.children {
        bezier_timeline(child, bezier, samples);
    }
}

pub(super) fn retime_timeline(timeline: &mut TimelineInput, factor: f64, anchor: f64) {
    for clip in &mut timeline.clips {
        clip.start = anchor + (clip.start - anchor) * factor;
        for key in &mut clip.keys {
            key.time *= factor;
        }
    }
    for child in &mut timeline.children {
        retime_timeline(child, factor, anchor);
    }
}

pub(super) fn retime_3(keys: &mut [Keyframe3], factor: f64, anchor: f64) {
    for key in keys {
        key.time = anchor + (key.time - anchor) * factor;
    }
}

pub(super) fn retime_2(keys: &mut [Keyframe2], factor: f64, anchor: f64) {
    for key in keys {
        key.time = anchor + (key.time - anchor) * factor;
    }
}

pub(super) fn retime_1(keys: &mut [Keyframe1], factor: f64, anchor: f64) {
    for key in keys {
        key.time = anchor + (key.time - anchor) * factor;
    }
}
