//! The typed `Scene2d.generate` operation: parse a plain 2D scene and bake it
//! into the wire `Storyboard` model. Reuses the existing `scene2d` parser that
//! powers the legacy helper namespace.

use serde_json::Value;

use crate::helpers::{parse_scene2d, scene2d_options_from};
use crate::{error_json, to_json};

/// Bakes a `Scene2dInput` JSON value into a `Storyboard` JSON response.
pub fn generate_scene2d(value: &Value) -> String {
    let Some(input) = value.get("input") else {
        return error_json("Scene2d.generate requires `input`");
    };
    let scene = match parse_scene2d(input) {
        Ok(scene) => scene,
        Err(error) => return error_json(&error),
    };
    let options = scene2d_options_from(input);
    let storyboard = scene.bake(&options);
    to_json(&osb_api::storyboard::Storyboard::from(&storyboard))
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn generates_a_2d_sprite() {
        let value = serde_json::json!({
            "input": {
                "root": {
                    "children": [
                        { "sprite": { "texturePath": "sb/dot.png", "origin": "Centre" } }
                    ]
                },
                "startTime": 0,
                "endTime": 0
            }
        });
        let output = generate_scene2d(&value);
        assert!(output.contains("sb/dot.png"), "output: {output}");
        assert!(!output.contains("\"error\""), "output: {output}");
    }
}
