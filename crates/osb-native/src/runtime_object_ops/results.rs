#[allow(unused_imports)]
use super::*;

pub(super) fn string_result(value: impl Into<String>) -> String {
    to_json(&osb_api::StringResult {
        value: value.into(),
    })
}

pub(super) fn optional_string_result(value: Option<String>) -> String {
    to_json(&OptionalStringResult { value })
}

pub(super) fn vector2_result(value: [f64; 2]) -> String {
    to_json(&osb_api::Vector2Result {
        value: osb_api::Vector2 {
            x: value[0],
            y: value[1],
        },
    })
}

pub(super) fn vector3_result(value: [f64; 3]) -> String {
    to_json(&osb_api::Vector3Result {
        value: osb_api::Vector3 {
            x: value[0],
            y: value[1],
            z: value[2],
        },
    })
}

pub(super) fn vector4_result(value: [f64; 4]) -> String {
    to_json(&osb_api::Vector4Result {
        value: osb_api::Vector4 {
            x: value[0],
            y: value[1],
            z: value[2],
            w: value[3],
        },
    })
}

pub(super) fn scalar_result(value: f64) -> String {
    to_json(&osb_api::ScalarResult { value })
}

pub(super) fn bool_result(value: bool) -> String {
    to_json(&osb_api::BoolResult { value })
}

pub(super) fn color_result(color: [f64; 4]) -> String {
    to_json(&osb_api::ColorResult {
        value: osb_api::Color4 {
            r: color[0],
            g: color[1],
            b: color[2],
            a: color[3],
        },
    })
}
