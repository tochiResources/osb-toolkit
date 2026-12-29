// Sprite commands, loop/trigger groups, state queries and command editing.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example sprites

#[path = "../helpers.rs"]
mod helpers;

use helpers::RGB;
use osb_sdk::models::{Color4, OsbEasing, OsbOrigin, ParameterType, Vector2};
use osb_sdk::osb_client::{CreateSpriteOptions, StartTriggerGroupOptions};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let summary = osb_sdk::osb_client::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            let mut foreground = sb.get_layer("Foreground")?;

            let mut sprite = foreground.create_sprite(CreateSpriteOptions {
                position: Some(Vector2::new(320.0, 240.0)),
                ..CreateSpriteOptions::new("sb/dot.png".into(), OsbOrigin::Centre)
            })?;

            // Each command takes an easing, a start and end time, and a start and end value.
            sprite.move_(
                OsbEasing::OutQuad,
                0.0,
                1000.0,
                Vector2::new(0.0, 0.0),
                Vector2::new(100.0, 0.0),
            )?;

            sprite.move_(
                OsbEasing::OutQuad,
                0.0,
                1000.0,
                Vector2::new(0.0, 0.0),
                Vector2::new(200.0, 0.0),
            )?;

            sprite.move_x(OsbEasing::None, 0.0, 1000.0, 0.0, 10.0)?;
            sprite.move_y(OsbEasing::None, 0.0, 1000.0, 0.0, 20.0)?;
            sprite.scale(OsbEasing::None, 0.0, 1000.0, 1.0, 1.2)?;

            sprite.scale_vec(
                OsbEasing::None,
                0.0,
                1000.0,
                Vector2::new(1.0, 1.0),
                Vector2::new(2.0, 2.0),
            )?;

            sprite.rotate(OsbEasing::None, 0.0, 1000.0, 0.0, 0.5)?;
            sprite.fade(OsbEasing::None, 0.0, 1000.0, 0.0, 1.0)?;

            let white = Color4 {
                r: 1.0,
                g: 1.0,
                b: 1.0,
                a: 1.0,
            };

            let red = Color4 {
                r: 1.0,
                g: 0.0,
                b: 0.0,
                a: 1.0,
            };

            sprite.color(OsbEasing::None, 0.0, 1000.0, white, RGB)?;
            sprite.color_hsb(OsbEasing::None, 0.0, 1000.0, RGB, red)?;

            sprite.anchor(
                OsbEasing::None,
                0.0,
                1000.0,
                Vector2::new(0.0, 0.0),
                Vector2::new(10.0, 10.0),
            )?;

            // Parameter commands: additive blending and horizontal/vertical flips.
            sprite.additive(0.0, 500.0)?;
            sprite.flip_h(0.0, 500.0)?;
            sprite.flip_v(0.0, 500.0)?;
            sprite.parameter(OsbEasing::None, 0.0, 500.0, ParameterType::Additive)?;

            // Loop and trigger groups: the commands added until `end_group` belong to the group,
            // timed relative to its start.
            sprite.start_loop_group((1000.0, 2.0))?;
            sprite.fade(OsbEasing::None, 0.0, 500.0, 0.0, 1.0)?;
            sprite.end_group()?;

            sprite.start_trigger_group(StartTriggerGroupOptions::new(
                "Passing".into(),
                1000.0,
                2000.0,
                0,
            ))?;

            sprite.fade(OsbEasing::None, 0.0, 500.0, 0.0, 1.0)?;
            sprite.end_group()?;

            // Read the sprite back: its state at a time and its metadata.
            let state = sprite.state_at(500.0)?;
            let info = sprite.info()?;

            // The state at a time also carries single channels such as the anchor.
            let anchor_at = sprite.state_at(0.0)?.anchor;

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
        },
    )?;

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
