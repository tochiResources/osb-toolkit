#[allow(unused_imports)]
use super::*;

// -- scene3d dispatch -------------------------------------------------------

/// Parses an `{ scene, ... }` (or bare scene) input into a [`Bake3dInput`].
pub(super) fn bake3d_from_input(
    input: &Value,
) -> Result<osb_runtime::storyboarding3d::input::Bake3dInput, String> {
    let value = input.get("scene").unwrap_or(input);
    serde_json::from_value(canonical_numbers(value.clone())).map_err(|error| error.to_string())
}

pub(super) fn dispatch_scene3d(name: &str, input: &Value) -> Result<Value, String> {
    Ok(match name {
        "orbit" => channel_json(&h3::orbit(
            vec3_field(input, "center", Vec3::ZERO),
            number(input, "radiusX", number(input, "radius", 100.0)),
            number(input, "radiusY", number(input, "radius", 100.0)),
            number(input, "startAngle", 0.0),
            number(input, "sweep", std::f64::consts::TAU),
            usize_field(input, "count", 32),
        )),
        "spin" => channel_json(&h3::spin(
            axis_field(input).unwrap_or(Axis::Z),
            number(input, "turns", 1.0),
            number(input, "duration", 1000.0),
            usize_field(input, "count", 16),
        )),
        "tumble" => channel_json(&h3::tumble(
            vec3_field(input, "turns", Vec3::ONE),
            number(input, "duration", 1000.0),
            usize_field(input, "count", 16),
        )),
        "pathFollow" => {
            let points: Vec<Vec3> = input
                .get("points")
                .and_then(Value::as_array)
                .map(|list| {
                    list.iter()
                        .map(|p| {
                            let values = p.as_array().cloned().unwrap_or_default();
                            let at =
                                |i: usize| values.get(i).and_then(Value::as_f64).unwrap_or(0.0);
                            Vec3::new(at(0), at(1), at(2))
                        })
                        .collect()
                })
                .unwrap_or_default();
            channel_json(&h3::path_follow(
                &points,
                usize_field(input, "count", 16),
                bool_field(input, "byArcLength", false),
            ))
        }
        "lookAt" => vec3_json(h3::look_at(
            vec3_field(input, "eye", Vec3::ZERO),
            vec3_field(input, "target", Vec3::ZERO),
            vec3_field(input, "up", Vec3::new(0.0, 1.0, 0.0)),
        )),
        "lookAtChannel" => {
            let positions = input
                .get("positions")
                .ok_or_else(|| "scene3d.lookAtChannel requires `positions`".to_string())?;
            channel_json(&h3::look_at_channel(
                &parse_channel(positions)?,
                vec3_field(input, "target", Vec3::ZERO),
                vec3_field(input, "up", Vec3::new(0.0, 1.0, 0.0)),
            ))
        }
        "billboard" => vec3_json(h3::billboard(
            vec3_field(input, "position", Vec3::ZERO),
            vec3_field(input, "camera", Vec3::ZERO),
            vec3_field(input, "up", Vec3::new(0.0, 1.0, 0.0)),
        )),
        "billboardChannel" => {
            let positions = input
                .get("positions")
                .ok_or_else(|| "scene3d.billboardChannel requires `positions`".to_string())?;
            let camera = input
                .get("camera")
                .ok_or_else(|| "scene3d.billboardChannel requires `camera`".to_string())?;
            channel_json(&h3::billboard_channel(
                &parse_channel(positions)?,
                &parse_channel(camera)?,
                vec3_field(input, "up", Vec3::new(0.0, 1.0, 0.0)),
            ))
        }
        "trail" => {
            let channel = input
                .get("channel")
                .ok_or_else(|| "scene3d.trail requires `channel`".to_string())?;
            let trails = h3::trail(
                &parse_channel(channel)?,
                usize_field(input, "count", 3),
                number(input, "spacing", 50.0),
            );
            json!(trails.iter().map(channel_json).collect::<Vec<Value>>())
        }
        "text" => {
            let text = input
                .get("text")
                .and_then(Value::as_str)
                .ok_or_else(|| "scene3d.text requires `text`".to_string())?;
            let atlas: GlyphAtlas =
                serde_json::from_value(input.get("atlas").cloned().unwrap_or_else(|| json!({})))
                    .map_err(|error| error.to_string())?;
            let options: TextOptions =
                serde_json::from_value(input.get("options").cloned().unwrap_or_else(|| json!({})))
                    .map_err(|error| error.to_string())?;
            let glyphs = layout_text(text, &atlas, &options);
            json!({ "glyphs": glyphs })
        }
        "applyEasing" | "applyEasingToScene" => {
            let mut scene = bake3d_from_input(input)?;
            scene.apply_easing(
                easing_field(input, "easing"),
                usize_field(input, "samples", 8),
            );
            serde_json::to_value(&scene).map_err(|error| error.to_string())?
        }
        "applyBezier" => {
            let mut scene = bake3d_from_input(input)?;
            scene.apply_bezier(
                [
                    number(input, "x1", 0.42),
                    number(input, "y1", 0.0),
                    number(input, "x2", 0.58),
                    number(input, "y2", 1.0),
                ],
                usize_field(input, "samples", 8),
            );
            serde_json::to_value(&scene).map_err(|error| error.to_string())?
        }
        "retime" | "retimeEasing" => {
            let mut scene = bake3d_from_input(input)?;
            scene.retime(number(input, "factor", 1.0), number(input, "anchor", 0.0));
            serde_json::to_value(&scene).map_err(|error| error.to_string())?
        }
        "bakeWorld" => {
            let world_value = input.get("world").unwrap_or(input);
            let bake_input: osb_runtime::storyboarding3d::input::Bake3dInput =
                serde_json::from_value(canonical_numbers(world_value.clone()))
                    .map_err(|error| error.to_string())?;
            let (mut root, camera, options) =
                osb_runtime::storyboarding3d::input::build_scene_with_camera(&bake_input);
            crate::scene3d::attach_scene2d(&mut root, &bake_input.nodes)?;
            let world = osb_runtime::storyboarding3d::World3d {
                root,
                camera,
                ..Default::default()
            };
            let options2d = scene2d_options_from(input.get("options2d").unwrap_or(&Value::Null));
            storyboard_json(&world.bake(&options, &options2d))
        }
        "bakeScene" => {
            let (scene, options2d, options3d) = build_storyboard_scene(input)?;
            storyboard_json(&scene.bake(&options2d, &options3d))
        }
        other => return Err(format!("unknown scene3d helper: {other}")),
    })
}

/// Builds a [`StoryboardScene`](osb_runtime::storyboarding3d::StoryboardScene) from
/// a `{ worlds2d, worlds3d, options, options2d }` request, with its 2D/3D bake
/// options. Used by the `scene3d.bakeScene` helper.
pub(crate) fn build_storyboard_scene(
    input: &Value,
) -> Result<
    (
        osb_runtime::storyboarding3d::StoryboardScene,
        Scene2dOptions,
        osb_runtime::storyboarding3d::BakeOptions,
    ),
    String,
> {
    let options2d = scene2d_options_from(input.get("options2d").unwrap_or(&Value::Null));
    let options3d = input
        .get("options")
        .map(|options| {
            let bake_input: osb_runtime::storyboarding3d::input::Bake3dInput =
                serde_json::from_value(canonical_numbers(json!({ "options": options })))
                    .unwrap_or_default();
            osb_runtime::storyboarding3d::input::build_scene(&bake_input).2
        })
        .unwrap_or_default();
    let mut scene = osb_runtime::storyboarding3d::StoryboardScene::new();
    if let Some(worlds) = input.get("worlds2d").and_then(Value::as_array) {
        for world in worlds {
            scene.worlds2d.push(parse_scene2d(world)?);
        }
    }
    if let Some(worlds) = input.get("worlds3d").and_then(Value::as_array) {
        for world in worlds {
            let bake_input: osb_runtime::storyboarding3d::input::Bake3dInput =
                serde_json::from_value(canonical_numbers(world.clone()))
                    .map_err(|error| error.to_string())?;
            let (mut root, camera, _) =
                osb_runtime::storyboarding3d::input::build_scene_with_camera(&bake_input);
            crate::scene3d::attach_scene2d(&mut root, &bake_input.nodes)?;
            scene.worlds3d.push(osb_runtime::storyboarding3d::World3d {
                root,
                camera,
                ..Default::default()
            });
        }
    }
    Ok((scene, options2d, options3d))
}
