#[allow(unused_imports)]
use super::*;

pub(super) fn handle(value: &Value) -> Option<SpriteHandle> {
    Some(SpriteHandle {
        layer: value.get("layer")?.as_u64()? as usize,
        sprite: value.get("sprite")?.as_u64()? as usize,
    })
}

pub(super) fn layer_of(value: &Value) -> Option<RuntimeLayerHandle> {
    Some(RuntimeLayerHandle(value.get("layer")?.as_u64()? as usize))
}

/// A sprite/sample creation target: a group handle or a layer name.
pub(super) enum LayerTarget {
    Handle(usize),
    Name(String),
}

pub(super) fn layer_target(value: &Value) -> Option<LayerTarget> {
    if let Some(name) = value
        .get("layer")
        .and_then(Value::as_str)
        .filter(|name| !name.is_empty())
    {
        return Some(LayerTarget::Name(name.to_string()));
    }
    if let Some(id) = value.get("layerHandle").and_then(Value::as_u64) {
        return Some(LayerTarget::Handle(id as usize));
    }
    None
}

pub(super) fn osb_layer_opt(value: &Value) -> Option<OsbLayer> {
    let field = value.get("osbLayer")?;
    if field.is_null() {
        return None;
    }
    if let Some(layer) = enum_field::<ApiLayer>(value, "osbLayer") {
        return Some(layer);
    }
    Some(match field.as_u64().unwrap_or(0) {
        1 => OsbLayer::Fail,
        2 => OsbLayer::Pass,
        3 => OsbLayer::Foreground,
        4 => OsbLayer::Overlay,
        _ => OsbLayer::Background,
    })
}

pub(super) fn osb_layer(value: &Value) -> OsbLayer {
    osb_layer_opt(value).unwrap_or(OsbLayer::Background)
}

pub(super) fn scalar(value: &Value, key: &str) -> f64 {
    value.get(key).and_then(Value::as_f64).unwrap_or(0.0)
}

pub(super) fn vec2(value: &Value, key: &str) -> Vec2 {
    let point = value.get(key);
    Vec2::new(
        point
            .and_then(|p| p.get("x"))
            .and_then(Value::as_f64)
            .unwrap_or(0.0),
        point
            .and_then(|p| p.get("y"))
            .and_then(Value::as_f64)
            .unwrap_or(0.0),
    )
}

pub(super) fn color4(value: &Value, key: &str) -> Color4 {
    let color = value.get(key);
    Color4::new(
        color
            .and_then(|c| c.get("r"))
            .and_then(Value::as_f64)
            .unwrap_or(1.0),
        color
            .and_then(|c| c.get("g"))
            .and_then(Value::as_f64)
            .unwrap_or(1.0),
        color
            .and_then(|c| c.get("b"))
            .and_then(Value::as_f64)
            .unwrap_or(1.0),
        color
            .and_then(|c| c.get("a"))
            .and_then(Value::as_f64)
            .unwrap_or(1.0),
    )
}

pub(super) fn origin(value: &Value) -> OsbOrigin {
    if let Some(origin) = enum_field::<ApiOrigin>(value, "origin") {
        return origin;
    }
    value
        .get("origin")
        .and_then(Value::as_u64)
        .map(|id| id as u8)
        .and_then(OsbOrigin::from_osb_id)
        .unwrap_or(OsbOrigin::Centre)
}

pub(super) fn loop_type(value: &Value) -> OsbLoopType {
    if let Some(loop_type) = enum_field::<ApiLoopType>(value, "loopType") {
        return loop_type;
    }
    match value.get("loopType").and_then(Value::as_u64).unwrap_or(0) {
        1 => OsbLoopType::LoopForever,
        _ => OsbLoopType::LoopOnce,
    }
}

pub(super) fn parameter_type(value: &Value) -> ParameterType {
    if let Some(parameter) = enum_field::<ApiParameter>(value, "parameter") {
        return parameter;
    }
    match value.get("parameter").and_then(Value::as_u64).unwrap_or(0) {
        1 => ParameterType::FlipVertical,
        2 => ParameterType::Additive,
        _ => ParameterType::FlipHorizontal,
    }
}
