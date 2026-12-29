#[allow(unused_imports)]
use super::*;

/// Applies the post-process to a stored 2D object and its children.
pub(crate) fn apply_node2d(node: &mut Node2d, context: &ApplyContext, activity: &Activity) {
    // Keyframes are clipped to each active span; the spans stay on the node
    // (shifted with it), so the gaps between them are cut at output.
    let activity = activity.within(&node.active_spans);
    let ranges = activity_ranges(&activity);
    let transform = node.transform.get_or_insert_with(Transform2d::default);
    let mut channels = Channels(vec![
        (ChannelKind::Position, from_channel(&transform.position)),
        (ChannelKind::Scale, from_channel(&transform.scale)),
        (ChannelKind::Rotation, from_channel(&transform.rotation)),
        (ChannelKind::Opacity, from_channel(&transform.opacity)),
        (ChannelKind::Color, from_channel(&transform.color)),
        (ChannelKind::Other, from_channel(&transform.anchor)),
    ]);
    let shifted = channels.apply(context, &ranges);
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

pub(super) fn keys1(keys: &[Keyframe1]) -> Vec<Key> {
    keys.iter()
        .map(|key| Key {
            time: key.time,
            value: vec![key.value],
            easing: OsbEasing::None,
            bezier: None,
        })
        .collect()
}

pub(super) fn keys2(keys: &[Keyframe2]) -> Vec<Key> {
    keys.iter()
        .map(|key| Key {
            time: key.time,
            value: key.value.to_vec(),
            easing: OsbEasing::None,
            bezier: None,
        })
        .collect()
}

pub(super) fn keys3(keys: &[Keyframe3]) -> Vec<Key> {
    keys.iter()
        .map(|key| Key {
            time: key.time,
            value: key.value.to_vec(),
            easing: OsbEasing::None,
            bezier: None,
        })
        .collect()
}

pub(super) fn keys4(keys: &[Keyframe4]) -> Vec<Key> {
    keys.iter()
        .map(|key| Key {
            time: key.time,
            value: key.value.to_vec(),
            easing: OsbEasing::None,
            bezier: None,
        })
        .collect()
}

pub(super) fn component(value: &[f64], index: usize) -> f64 {
    value.get(index).copied().unwrap_or(0.0)
}

/// 3D keyframes are linear: eased keys (from a reduction) are sampled back to
/// linear keys.
pub(super) fn linearized(keys: Vec<Key>, step: f64) -> Vec<Key> {
    if keys
        .iter()
        .all(|key| key.easing == OsbEasing::None && key.bezier.is_none())
    {
        return keys;
    }
    let mut out: Vec<Key> = Vec::new();
    for pair in keys.windows(2) {
        let (a, b) = (&pair[0], &pair[1]);
        let mut samples = if a.easing == OsbEasing::None && a.bezier.is_none() {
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

fn apply_ae_layer(
    layer: &mut osb_runtime::after_effects::AeLayer,
    context: &ApplyContext,
    clip: bool,
) {
    let ranges = if clip {
        vec![(Some(layer.start_time), Some(layer.end_time))]
    } else {
        vec![(None, None)]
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
                        bezier: key.bezier,
                    })
                    .collect();
                (kind, keys)
            })
            .collect(),
    );
    channels.apply(context, &ranges);
    for (&index, (_, keys)) in numeric.iter().zip(channels.0) {
        let channel = &mut layer.channels[index];
        channel.keyframes = keys
            .into_iter()
            .map(|key| osb_runtime::after_effects::AeKeyframe {
                time: key.time,
                value: key.value.first().copied().unwrap_or(0.0),
                easing: key.easing,
                bezier: key.bezier,
                ..Default::default()
            })
            .collect();
    }
}

/// Applies expression sampling and the post-process to every numeric channel
/// of an After Effects project's layers, before they are baked
/// (`ImportPlan.fromAeProject`). With `clip`, each layer's in/out points bound
/// its keys.
pub(crate) fn apply_ae_project(
    project: &mut osb_runtime::after_effects::AeProject,
    context: &ApplyContext,
    clip: bool,
    expressions: Option<&osb_runtime::after_effects::ExpressionOptions>,
) {
    if let Some(options) = expressions {
        osb_runtime::after_effects::bake_ae_expressions(project, options);
    }
    if context.options.multithreaded {
        use rayon::prelude::*;
        project.items.par_iter_mut().for_each(|item| {
            item.layers
                .par_iter_mut()
                .for_each(|layer| apply_ae_layer(layer, context, clip));
        });
    } else {
        for item in &mut project.items {
            for layer in &mut item.layers {
                apply_ae_layer(layer, context, clip);
            }
        }
    }
}

pub(crate) fn apply_node3d(node: &mut Node3d, context: &ApplyContext, activity: &Activity) {
    // Keyframes are clipped to each active span; the spans stay on the node
    // (shifted with it), so the gaps between them are cut at output.
    let activity = activity.within(&node.active_spans);
    let ranges = activity_ranges(&activity);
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
    let shifted = channels.apply(context, &ranges);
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
