#[allow(unused_imports)]
use super::*;

// -- origin dispatch --------------------------------------------------------

pub(super) fn dispatch_origin(name: &str, input: &Value) -> Result<Value, String> {
    let point = |key: &str| {
        let value = input.get(key);
        Vec2::new(
            value
                .and_then(|v| v.get("x"))
                .and_then(Value::as_f64)
                .unwrap_or(0.0),
            value
                .and_then(|v| v.get("y"))
                .and_then(Value::as_f64)
                .unwrap_or(0.0),
        )
    };
    if name == "inScreenBounds" {
        // `origin` here is the resolved anchor vector, not the enum.
        return Ok(json!(osb_runtime::storyboarding::in_screen_bounds(
            point("position"),
            point("size"),
            number(input, "rotation", 0.0),
            point("origin"),
        )));
    }
    let api_origin: osb_api::OsbOrigin = input
        .get("origin")
        .cloned()
        .map(serde_json::from_value)
        .transpose()
        .map_err(|error| error.to_string())?
        .ok_or_else(|| "an origin id/name is required".to_string())?;
    let origin: osb_runtime::storyboarding::OsbOrigin = api_origin;
    let width = number(input, "width", 0.0);
    let height = number(input, "height", 0.0);
    if name == "resolveAnchor3d" {
        // A `Vec3` anchor (`{x, y, z}`) whose `z` anchors the node's depth (z-index).
        let anchor_value = input.get("anchor");
        let component = |key: &str| {
            anchor_value
                .and_then(|value| value.get(key))
                .and_then(Value::as_f64)
                .unwrap_or(0.0)
        };
        let anchor = Vec3::new(component("x"), component("y"), component("z"));
        let vector = osb_runtime::storyboarding::resolve_anchor_3d(origin, anchor, width, height);
        return Ok(serde_json::to_value(vector).unwrap_or(Value::Null));
    }
    let vector = match name {
        "getOriginVector" => osb_runtime::storyboarding::origin_vector(origin, width, height),
        "resolveAnchor" => {
            osb_runtime::storyboarding::resolve_anchor(origin, point("anchor"), width, height)
        }
        other => return Err(format!("unknown origin helper: {other}")),
    };
    Ok(serde_json::to_value(vector).unwrap_or(Value::Null))
}

// -- scene2d dispatch -------------------------------------------------------

pub(super) fn parse_vec2_field(input: &Value, key: &str) -> Vec2 {
    if let Some(values) = input.get(key).and_then(Value::as_array) {
        return Vec2::new(
            values.first().and_then(Value::as_f64).unwrap_or(0.0),
            values.get(1).and_then(Value::as_f64).unwrap_or(0.0),
        );
    }
    if let Some(object) = input.get(key) {
        return Vec2::new(
            object.get("x").and_then(Value::as_f64).unwrap_or(0.0),
            object.get("y").and_then(Value::as_f64).unwrap_or(0.0),
        );
    }
    Vec2::ZERO
}

pub(super) fn parse_origin(
    value: Option<&Value>,
) -> Result<osb_runtime::storyboarding::OsbOrigin, String> {
    let api_origin: osb_api::OsbOrigin = value
        .cloned()
        .map(serde_json::from_value)
        .transpose()
        .map_err(|error| error.to_string())?
        .ok_or_else(|| "an origin id/name is required".to_string())?;
    Ok(api_origin)
}

/// Applies a `transform` object's channels onto a 2D node.
pub(super) fn apply_transform(node: &mut Node2d, value: Option<&Value>) -> Result<(), String> {
    let Some(value) = value else {
        return Ok(());
    };
    if let Some(channel) = value.get("position").filter(|value| !value.is_null()) {
        node.position = parse_channel(channel)?;
    }
    if let Some(channel) = value.get("scale").filter(|value| !value.is_null()) {
        node.scale = parse_channel(channel)?;
    }
    if let Some(channel) = value.get("rotation").filter(|value| !value.is_null()) {
        node.rotation = parse_channel(channel)?;
    }
    if let Some(channel) = value.get("opacity").filter(|value| !value.is_null()) {
        node.opacity = parse_channel(channel)?;
    }
    if let Some(channel) = value.get("color").filter(|value| !value.is_null()) {
        node.color = parse_channel(channel)?;
    }
    if let Some(channel) = value.get("anchor").filter(|value| !value.is_null()) {
        node.anchor = parse_channel(channel)?;
    }
    Ok(())
}

pub(super) fn transform_json(node: &Node2d) -> Value {
    json!({
        "position": channel_json(&node.position),
        "scale": channel_json(&node.scale),
        "rotation": channel_json(&node.rotation),
        "opacity": channel_json(&node.opacity),
        "color": channel_json(&node.color),
        "anchor": channel_json(&node.anchor),
    })
}

/// Parses a node's per-field transform timeline: an object whose `position`/
/// `scale`/`rotation`/`opacity`/`color`/`anchor` fields are each a `Timeline`
/// (`{ clips: [{ start, channel }], children: [...] }`).
pub(super) fn parse_transform_timeline2d(value: &Value) -> Result<TransformTimeline2d, String> {
    let mut timeline = TransformTimeline2d::new();
    if let Some(field) = value.get("position") {
        timeline.position = parse_timeline(field)?;
    }
    if let Some(field) = value.get("scale") {
        timeline.scale = parse_timeline(field)?;
    }
    if let Some(field) = value.get("rotation") {
        timeline.rotation = parse_timeline(field)?;
    }
    if let Some(field) = value.get("opacity") {
        timeline.opacity = parse_timeline(field)?;
    }
    if let Some(field) = value.get("color") {
        timeline.color = parse_timeline(field)?;
    }
    if let Some(field) = value.get("anchor") {
        timeline.anchor = parse_timeline(field)?;
    }
    Ok(timeline)
}

pub(super) fn transform_timeline2d_json(timeline: &TransformTimeline2d) -> Value {
    json!({
        "position": timeline_json(&timeline.position),
        "scale": timeline_json(&timeline.scale),
        "rotation": timeline_json(&timeline.rotation),
        "opacity": timeline_json(&timeline.opacity),
        "color": timeline_json(&timeline.color),
        "anchor": timeline_json(&timeline.anchor),
    })
}
