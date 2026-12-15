// Sprite commands, loop/trigger groups, state queries and command editing.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example sprites

#[path = "../shared/helpers.rs"]
mod helpers;

use helpers::{v2, RGB};
use osb_sdk::models::{Color4, Easing, OsbOrigin, ParameterType};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let summary = osb_sdk::create_storyboard(|runtime| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
        let mut foreground = runtime.layer("Foreground")?;
        let sprite = foreground.create_sprite_at("sb/dot.png", OsbOrigin::Centre, v2(320.0, 240.0))?;
        let runtime = foreground.runtime();

        runtime.move_(
            &sprite,
            0.0,
            1000.0,
            v2(0.0, 0.0),
            v2(100.0, 0.0),
            Easing::OutQuad,
        )?;
        runtime.move_(
            &sprite,
            0.0,
            1000.0,
            v2(0.0, 0.0),
            v2(200.0, 0.0),
            Easing::OutQuad,
        )?;
        runtime.move_x(&sprite, 0.0, 1000.0, 0.0, 10.0, Easing::None)?;
        runtime.move_y(&sprite, 0.0, 1000.0, 0.0, 20.0, Easing::None)?;
        runtime.scale(&sprite, 0.0, 1000.0, 1.0, 1.2, Easing::None)?;
        runtime.scale_vec(
            &sprite,
            0.0,
            1000.0,
            v2(1.0, 1.0),
            v2(2.0, 2.0),
            Easing::None,
        )?;
        runtime.rotate(&sprite, 0.0, 1000.0, 0.0, 0.5, Easing::None)?;
        runtime.fade(&sprite, 0.0, 1000.0, 0.0, 1.0, Easing::None)?;
        runtime.color(
            &sprite,
            0.0,
            1000.0,
            Color4 {
                r: 1.0,
                g: 1.0,
                b: 1.0,
                a: 1.0,
            },
            RGB,
            Easing::None,
        )?;
        runtime.color_hsb(
            &sprite,
            0.0,
            1000.0,
            RGB,
            Color4 {
                r: 1.0,
                g: 0.0,
                b: 0.0,
                a: 1.0,
            },
            Easing::None,
        )?;
        runtime.anchor(
            &sprite,
            0.0,
            1000.0,
            v2(0.0, 0.0),
            v2(10.0, 10.0),
            Easing::None,
        )?;
        runtime.additive(&sprite, 0.0, 500.0, 0.0, 1.0, Easing::None)?;
        runtime.flip_h(&sprite, 0.0, 500.0)?;
        runtime.flip_v(&sprite, 0.0, 500.0)?;
        runtime.parameter(
            &sprite,
            0.0,
            500.0,
            ParameterType::Additive,
            0.0,
            1.0,
            Easing::None,
        )?;

        runtime.start_loop_group(&sprite, 1000.0, 2.0)?;
        runtime.fade(&sprite, 0.0, 500.0, 0.0, 1.0, Easing::None)?;
        runtime.end_group(&sprite)?;

        runtime.start_trigger_group(&sprite, "Passing", 1000.0, 2000.0)?;
        runtime.fade(&sprite, 0.0, 500.0, 0.0, 1.0, Easing::None)?;
        runtime.end_group(&sprite)?;

        let state = runtime.sprite_state_at(&sprite, 500.0)?;
        let info = runtime.sprite_info(&sprite)?;
        let anchor_at = runtime.anchor_at(&sprite, 0.0)?;

        let summary = json!({
            "state": {
                "position": state.position,
                "scale": state.scale,
                "rotation": state.rotation,
                "opacity": state.opacity,
                "additive": state.additive,
                "flipH": state.flip_h,
                "flipV": state.flip_v,
            },
            "info": {
                "name": info.name,
                "texturePath": info.texture_path,
                "loops": info.loop_count,
                "triggers": info.trigger_count,
                "startTime": info.start_time,
                "endTime": info.end_time,
            },
            "anchorAt": anchor_at,
        });
        Ok(summary)
    })?;
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
