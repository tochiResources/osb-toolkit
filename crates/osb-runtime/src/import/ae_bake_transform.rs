//! Parent flattening, legacy flat-2D camera/light projection and precomposition timing.

use image::RgbaImage;

use crate::after_effects::{AeChannel, AeItem, AeKeyframe, AeLayer};
use crate::math::Vec2;
use crate::storyboarding::OsbLayer;

use super::ae_bake::AeBakeReport;

#[derive(Clone, Copy, Debug)]
struct Affine {
    a: f64,
    b: f64,
    c: f64,
    d: f64,
    tx: f64,
    ty: f64,
}

impl Affine {
    fn identity() -> Self {
        Affine {
            a: 1.0,
            b: 0.0,
            c: 0.0,
            d: 1.0,
            tx: 0.0,
            ty: 0.0,
        }
    }

    fn local(position: Vec2, rotation: f64, scale: Vec2, anchor: Vec2) -> Self {
        let (sin, cos) = rotation.sin_cos();
        let a = cos * scale.x;
        let b = -sin * scale.y;
        let c = sin * scale.x;
        let d = cos * scale.y;
        Affine {
            a,
            b,
            c,
            d,
            tx: position.x - (a * anchor.x + b * anchor.y),
            ty: position.y - (c * anchor.x + d * anchor.y),
        }
    }

    /// Apply `child` first, then `self`.
    fn compose(&self, child: &Self) -> Self {
        Affine {
            a: self.a * child.a + self.b * child.c,
            b: self.a * child.b + self.b * child.d,
            c: self.c * child.a + self.d * child.c,
            d: self.c * child.b + self.d * child.d,
            tx: self.a * child.tx + self.b * child.ty + self.tx,
            ty: self.c * child.tx + self.d * child.ty + self.ty,
        }
    }
}

fn column_channel<'a>(layer: &'a AeLayer, property: &str, axis: &str) -> Option<&'a [AeKeyframe]> {
    layer
        .channels
        .iter()
        .find(|channel| {
            channel.property == property
                && (channel.axis == axis || (axis.is_empty() && channel.axis.is_empty()))
        })
        .map(|channel| channel.keyframes.as_slice())
}

fn channel_value(layer: &AeLayer, property: &str, axis: &str, time: f64, default: f64) -> f64 {
    let keys = column_channel(layer, property, axis);
    keys.and_then(|keys| crate::after_effects::sample_channel_keyframes(keys, time))
        .map_or(default, |(value, _)| value)
}

fn local_transform(layer: &AeLayer, time: f64) -> (Affine, f64) {
    let position = Vec2::new(
        channel_value(layer, "position", "x", time, 0.0),
        channel_value(layer, "position", "y", time, 0.0),
    );
    let anchor = Vec2::new(
        channel_value(layer, "anchorPoint", "x", time, 0.0),
        channel_value(layer, "anchorPoint", "y", time, 0.0),
    );
    let scale = Vec2::new(
        channel_value(layer, "scale", "x", time, 1.0),
        channel_value(layer, "scale", "y", time, 1.0),
    );
    let rotation = channel_value(layer, "rotation", "", time, 0.0);
    let opacity = channel_value(layer, "opacity", "", time, 1.0);
    (Affine::local(position, rotation, scale, anchor), opacity)
}

fn collect_key_times(layers: &[&AeLayer], child: &AeLayer) -> Vec<f64> {
    let mut times = Vec::new();
    for layer in layers.iter().copied().chain(std::iter::once(child)) {
        times.push(layer.start_time);
        times.push(layer.end_time);
        for channel in &layer.channels {
            if channel.keyframes.len() > 1
                && matches!(
                    channel.property.as_str(),
                    "position" | "anchorPoint" | "scale" | "rotation" | "opacity"
                )
            {
                times.extend(channel.keyframes.iter().map(|key| key.time));
            }
        }
    }
    times.retain(|time| time.is_finite());
    times.sort_by(f64::total_cmp);
    times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);
    if times.is_empty() {
        times.push(0.0);
    }
    times
}

fn is_static(layers: &[&AeLayer], child: &AeLayer) -> bool {
    layers
        .iter()
        .copied()
        .chain(std::iter::once(child))
        .all(|layer| {
            layer.channels.iter().all(|channel| {
                !matches!(
                    channel.property.as_str(),
                    "position" | "anchorPoint" | "scale" | "rotation" | "opacity"
                ) || channel.keyframes.len() <= 1
            })
        })
}

fn key(time: f64, value: f64) -> AeKeyframe {
    AeKeyframe {
        time,
        value,
        ..AeKeyframe::default()
    }
}

fn replace_transform_channels(child: &mut AeLayer, ancestors: &[&AeLayer], times: &[f64]) {
    let mut position_x = Vec::new();
    let mut position_y = Vec::new();
    let mut scale_x = Vec::new();
    let mut scale_y = Vec::new();
    let mut rotation = Vec::new();
    let mut opacity = Vec::new();
    for &time in times {
        let mut world = Affine::identity();
        let mut alpha = 1.0;
        for ancestor in ancestors.iter().rev() {
            let (transform, ancestor_opacity) = local_transform(ancestor, time);
            world = world.compose(&transform);
            alpha *= ancestor_opacity;
        }
        let (local, child_opacity) = local_transform(child, time);
        world = world.compose(&local);
        alpha *= child_opacity;
        let rotation_value = world.c.atan2(world.a);
        let sx = (world.a * world.a + world.c * world.c).sqrt();
        let sy = (world.b * world.b + world.d * world.d).sqrt();
        let det = world.a * world.d - world.b * world.c;
        position_x.push(key(time, world.tx));
        position_y.push(key(time, world.ty));
        scale_x.push(key(time, sx));
        scale_y.push(key(time, if det < 0.0 { -sy } else { sy }));
        rotation.push(key(time, rotation_value));
        opacity.push(key(time, alpha));
    }
    child.channels.retain(|channel| {
        !matches!(
            channel.property.as_str(),
            "position" | "anchorPoint" | "scale" | "rotation" | "opacity"
        )
    });
    for (property, axis, keys) in [
        ("position", "x", position_x),
        ("position", "y", position_y),
        ("scale", "x", scale_x),
        ("scale", "y", scale_y),
        ("rotation", "", rotation),
        ("opacity", "", opacity),
    ] {
        child.channels.push(AeChannel {
            property: property.to_string(),
            axis: axis.to_string(),
            keyframes: keys,
        });
    }
    child.parent_id = None;
}

fn find_parent(comp: &AeItem, parent_id: u32) -> Option<&AeLayer> {
    comp.layers.iter().find(|candidate| {
        candidate.id == parent_id || candidate.ae_layer_id == Some(i64::from(parent_id))
    })
}

/// Flatten a layer's parent chain into world-space transform channels and
/// report parenting loops.
pub(super) fn flatten_parent_layer(
    comp: &AeItem,
    layer: &AeLayer,
    report: &mut AeBakeReport,
) -> AeLayer {
    let Some(parent_id) = layer.parent_id else {
        return layer.clone();
    };
    let mut ancestors: Vec<&AeLayer> = Vec::new();
    let mut seen: Vec<u32> = vec![layer.id];
    let mut current = parent_id;
    while let Some(parent) = find_parent(comp, current) {
        if seen.contains(&parent.id) {
            report.parent_loops.push(format!(
                "{}: parenting loop at `{}`",
                layer.name, parent.name
            ));
            break;
        }
        seen.push(parent.id);
        ancestors.push(parent);
        match parent.parent_id {
            Some(next) if next != 0 => current = next,
            _ => break,
        }
    }
    if ancestors.is_empty() {
        return layer.clone();
    }
    let mut flattened = layer.clone();
    let times = if is_static(&ancestors, layer) {
        vec![layer.start_time]
    } else {
        collect_key_times(&ancestors, layer)
    };
    replace_transform_channels(&mut flattened, &ancestors, &times);
    flattened
}

fn map_component(properties: Option<&serde_json::Value>, index: usize) -> Option<f64> {
    let items = properties?.as_array()?;
    items
        .get(index)
        .and_then(serde_json::Value::as_f64)
        .or_else(|| {
            items
                .first()
                .and_then(|value| value.as_array())
                .and_then(|inner| inner.get(index))
                .and_then(serde_json::Value::as_f64)
        })
}

fn parse_hex_color(text: &str) -> [f64; 3] {
    let hex = text.trim().trim_start_matches('#');
    let byte = |index: usize| {
        hex.get(index..index + 2)
            .and_then(|digits| u8::from_str_radix(digits, 16).ok())
            .map_or(1.0, |value| f64::from(value) / 255.0)
    };
    [byte(0), byte(2), byte(4)]
}

/// Apply the legacy flat-2D camera projection to a flattened layer.
pub(super) fn project_camera_layer(comp: &AeItem, layer: &mut AeLayer) {
    if matches!(
        layer.layer_type,
        crate::after_effects::AeLayerType::Camera
            | crate::after_effects::AeLayerType::Light
            | crate::after_effects::AeLayerType::Audio
            | crate::after_effects::AeLayerType::NullLayer
            | crate::after_effects::AeLayerType::Adjustment
    ) {
        return;
    }
    let Some(camera) = comp
        .layers
        .iter()
        .find(|candidate| {
            candidate.layer_type == crate::after_effects::AeLayerType::Camera
                && candidate.camera.is_some()
        })
        .and_then(|candidate| candidate.camera.as_ref())
    else {
        return;
    };
    let zoom = camera.zoom.unwrap_or(2_666.666_666_666_666_5);
    if !zoom.is_finite() || zoom <= 0.0 {
        return;
    }
    let ratio = zoom / 2_666.666_666_666_666_5;
    let scale = if comp.width == 0 || comp.height == 0 {
        1.0
    } else {
        480.0 / f64::from(comp.height)
    };
    let offset_x = (f64::from(comp.width) * scale - 640.0) / 2.0;
    let center = Vec2::new(320.0, 240.0);
    let mut camera_center = center;
    let source = camera
        .point_of_interest
        .as_ref()
        .or(camera.position.as_ref());
    if let Some(values) = source {
        if let (Some(x), Some(y)) = (
            map_component(Some(values), 0),
            map_component(Some(values), 1),
        ) {
            if x != 0.0 || y != 0.0 {
                camera_center = Vec2::new(x * scale - offset_x, y * scale);
            }
        }
    }
    let delta = Vec2::new(center.x - camera_center.x, center.y - camera_center.y);
    let transform = |value: f64, center_value: f64, delta_value: f64| {
        center_value + (value - center_value) * ratio + delta_value
    };
    for channel in &mut layer.channels {
        match (channel.property.as_str(), channel.axis.as_str()) {
            ("position", "x") => {
                for key in &mut channel.keyframes {
                    key.value = transform(key.value, center.x, delta.x);
                }
            }
            ("position", "y") => {
                for key in &mut channel.keyframes {
                    key.value = transform(key.value, center.y, delta.y);
                }
            }
            ("scale", "x") | ("scale", "y") => {
                for key in &mut channel.keyframes {
                    key.value *= ratio;
                }
            }
            _ => {}
        }
    }
}

/// Multiply a baked texture by the composition's 2D light colors/intensities.
pub(super) fn apply_lights(image: &mut RgbaImage, comp: &AeItem) {
    let mut factor = [1.0_f64; 3];
    let mut count = 0usize;
    for layer in &comp.layers {
        if layer.layer_type != crate::after_effects::AeLayerType::Light || !layer.visible {
            continue;
        }
        let Some(light) = &layer.light else {
            continue;
        };
        let intensity = (light.intensity.unwrap_or(100.0) / 100.0).clamp(0.0, 2.0);
        let color = light
            .color
            .as_deref()
            .map(parse_hex_color)
            .unwrap_or([1.0, 1.0, 1.0]);
        for channel in 0..3 {
            // 50% ambient plus the light's intensity/color contribution.
            factor[channel] *= 0.5 + 0.5 * intensity * color[channel];
        }
        count += 1;
    }
    if count == 0 {
        return;
    }
    for pixel in image.pixels_mut() {
        for channel in 0..3 {
            pixel[channel] = (f64::from(pixel[channel]) * factor[channel])
                .round()
                .clamp(0.0, 255.0) as u8;
        }
    }
}

fn map_time(remap: &serde_json::Value, time: f64) -> Option<f64> {
    if !remap
        .get("enabled")
        .and_then(serde_json::Value::as_bool)
        .unwrap_or(true)
    {
        return None;
    }
    let keys = remap.get("keys")?.as_array()?;
    let points: Vec<(f64, f64)> = keys
        .iter()
        .filter_map(|key| Some((key.get("time")?.as_f64()?, key.get("value")?.as_f64()?)))
        .collect();
    let first = points.first()?;
    if time <= first.0 {
        return Some(first.1);
    }
    for pair in points.windows(2) {
        if time <= pair[1].0 {
            let span = (pair[1].0 - pair[0].0).max(1e-9);
            let t = ((time - pair[0].0) / span).clamp(0.0, 1.0);
            return Some(pair[0].1 + (pair[1].1 - pair[0].1) * t);
        }
    }
    points.last().map(|point| point.1)
}

fn retime_channel(
    channel: &AeChannel,
    remap: &serde_json::Value,
    start: f64,
    end: f64,
) -> Vec<AeKeyframe> {
    let step = 1000.0 / 60.0;
    let count = (((end - start) / step).ceil() as usize).clamp(2, 20_000);
    let mut out = Vec::new();
    for index in 0..=count {
        let time = start + (end - start) * index as f64 / count as f64;
        let source_time = map_time(remap, time).unwrap_or(time);
        if let Some((value, text)) =
            crate::after_effects::sample_channel_keyframes(&channel.keyframes, source_time)
        {
            out.push(AeKeyframe {
                time,
                value,
                text,
                easing: crate::animations::OsbEasing::None,
                bezier: None,
                hold: false,
            });
        }
    }
    out
}

/// Expand a precomposition layer into a child layer: apply time stretch/remap
/// and combine the precomp layer's transform with the child's transform.
pub(super) fn inflate_precomp_child(
    parent: &AeLayer,
    child: &AeLayer,
    forced_layer: Option<OsbLayer>,
    report: &mut AeBakeReport,
) -> AeLayer {
    let mut inflated = child.clone();
    if inflated.osb_layer.is_none() {
        inflated.osb_layer = forced_layer.or(parent.osb_layer);
    }
    let stretch = parent.stretch.unwrap_or(100.0) / 100.0;
    if stretch <= 0.0 && stretch.abs() > 1e-9 {
        report.unsupported.push(format!(
            "time-stretch: negative stretch on precomp layer `{}` approximated",
            parent.name
        ));
    }
    let factor = if stretch <= 1e-9 { 1.0 } else { stretch };
    let map_stretched = |time: f64| -> f64 {
        if stretch < 0.0 {
            parent.start_time + (parent.end_time - parent.start_time) + time * stretch
        } else {
            parent.start_time + time * factor
        }
    };
    let old_start = inflated.start_time;
    let old_end = inflated.end_time;
    inflated.start_time = map_stretched(old_start);
    inflated.end_time = map_stretched(old_end).max(inflated.start_time);
    for channel in &mut inflated.channels {
        for key in &mut channel.keyframes {
            key.time = map_stretched(key.time);
            if stretch < 0.0 {
                // Reversing time keeps values at the mapped keys.
                let _ = key.time;
            }
        }
        channel.keyframes.sort_by(|a, b| a.time.total_cmp(&b.time));
    }
    if let Some(remap) = &parent.time_remap {
        if remap
            .get("enabled")
            .and_then(serde_json::Value::as_bool)
            .unwrap_or(false)
            && remap
                .get("keys")
                .and_then(serde_json::Value::as_array)
                .is_some_and(|keys| !keys.is_empty())
        {
            let start = inflated.start_time;
            let end = inflated.end_time;
            for channel in &mut inflated.channels {
                if channel.keyframes.iter().all(|key| key.text.is_none()) {
                    channel.keyframes = retime_channel(channel, remap, start, end);
                }
            }
            report.time_remaps.push(format!(
                "{}: resampled time remap on `{}`",
                parent.name, child.name
            ));
        }
    }
    let parent_ref: &AeLayer = parent;
    let times = if is_static(&[parent_ref], &inflated) {
        vec![inflated.start_time]
    } else {
        collect_key_times(&[parent_ref], &inflated)
    };
    replace_transform_channels(&mut inflated, &[parent_ref], &times);
    if parent.masks.iter().any(|mask| mask.mode != "none") {
        report.unsupported.push(format!(
            "precomp-mask: masks on precomp layer `{}` are not baked",
            parent.name
        ));
    }
    if parent.effects_enabled && parent.effects.iter().any(|effect| effect.enabled) {
        report.unsupported.push(format!(
            "precomp-effect: effects on precomp layer `{}` are not baked",
            parent.name
        ));
    }
    if parent.matte.is_some() {
        report.unsupported.push(format!(
            "precomp-matte: track matte on precomp layer `{}` is not baked",
            parent.name
        ));
    }
    if !parent.blending_mode.is_empty()
        && !matches!(
            parent.blending_mode.as_str(),
            "Normal" | "Add" | "Screen" | "Dissolve"
        )
    {
        report.unsupported.push(format!(
            "precomp-blend-mode: `{}` on precomp layer `{}` is not baked",
            parent.blending_mode, parent.name
        ));
    }
    if parent.additive && !matches!(parent.blending_mode.as_str(), "Add" | "Screen") {
        report.unsupported.push(format!(
            "precomp-blend-mode: additive on precomp layer `{}` is not baked",
            parent.name
        ));
    }
    if !parent.layer_styles.is_empty() {
        report.unsupported.push(format!(
            "precomp-layer-style: layer styles on precomp layer `{}` are not baked",
            parent.name
        ));
    }
    if !parent.markers.is_empty() {
        report.unsupported.push(format!(
            "precomp-markers: markers on precomp layer `{}` are not baked",
            parent.name
        ));
    }
    inflated
}
