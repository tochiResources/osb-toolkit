// Sprite commands, loop/trigger groups, state queries and command editing.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example sprites

#[path = "../helpers.rs"]
mod helpers;

use helpers::RGB;
use osb_sdk::models::{Color4, OsbEasing, OsbOrigin, ParameterType, Vector2};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let summary = osb_sdk::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            let foreground_handle = sb.get_layer("Foreground")?;
            let mut foreground = sb.group(foreground_handle);

            let sprite = foreground.create_sprite_at(
                "sb/dot.png",
                OsbOrigin::Centre,
                Vector2::new(320.0, 240.0),
            )?;

            let sb = foreground.sb();

            sb.move_(
                &sprite,
                OsbEasing::OutQuad,
                0.0,
                1000.0,
                Vector2::new(0.0, 0.0),
                Vector2::new(100.0, 0.0),
            )?;

            sb.move_(
                &sprite,
                OsbEasing::OutQuad,
                0.0,
                1000.0,
                Vector2::new(0.0, 0.0),
                Vector2::new(200.0, 0.0),
            )?;

            sb.move_x(&sprite, OsbEasing::None, 0.0, 1000.0, 0.0, 10.0)?;
            sb.move_y(&sprite, OsbEasing::None, 0.0, 1000.0, 0.0, 20.0)?;
            sb.scale(&sprite, OsbEasing::None, 0.0, 1000.0, 1.0, 1.2)?;

            sb.scale_vec(
                &sprite,
                OsbEasing::None,
                0.0,
                1000.0,
                Vector2::new(1.0, 1.0),
                Vector2::new(2.0, 2.0),
            )?;

            sb.rotate(&sprite, OsbEasing::None, 0.0, 1000.0, 0.0, 0.5)?;
            sb.fade(&sprite, OsbEasing::None, 0.0, 1000.0, 0.0, 1.0)?;

            sb.color(
                &sprite,
                OsbEasing::None,
                0.0,
                1000.0,
                Color4 {
                    r: 1.0,
                    g: 1.0,
                    b: 1.0,
                    a: 1.0,
                },
                RGB,
            )?;

            sb.color_hsb(
                &sprite,
                OsbEasing::None,
                0.0,
                1000.0,
                RGB,
                Color4 {
                    r: 1.0,
                    g: 0.0,
                    b: 0.0,
                    a: 1.0,
                },
            )?;

            sb.anchor(
                &sprite,
                OsbEasing::None,
                0.0,
                1000.0,
                Vector2::new(0.0, 0.0),
                Vector2::new(10.0, 10.0),
            )?;

            sb.additive(&sprite, OsbEasing::None, 0.0, 500.0, 0.0, 1.0)?;
            sb.flip_h(&sprite, 0.0, 500.0)?;
            sb.flip_v(&sprite, 0.0, 500.0)?;

            sb.parameter(
                &sprite,
                0.0,
                500.0,
                ParameterType::Additive,
                0.0,
                1.0,
                OsbEasing::None,
            )?;

            // Loop and trigger groups: the commands added until `endGroup` belong to the group,
            // timed relative to its start.
            sb.start_loop_group(&sprite, 1000.0, 2.0)?;
            sb.fade(&sprite, OsbEasing::None, 0.0, 500.0, 0.0, 1.0)?;
            sb.end_group(&sprite)?;

            sb.start_trigger_group(&sprite, "Passing", 1000.0, 2000.0)?;
            sb.fade(&sprite, OsbEasing::None, 0.0, 500.0, 0.0, 1.0)?;
            sb.end_group(&sprite)?;

            // Read the sprite back: its state at a time, metadata, commands, command statistics and
            // the time range they cover.
            let state = sb.sprite_state_at(&sprite, 500.0)?;
            let info = sb.sprite_info(&sprite)?;

            // Sample single channels at a time: anchor, position, scale, rotation, opacity, colour
            // and the parameter flags.
            let anchor_at = sb.anchor_at(&sprite, 0.0)?;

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
