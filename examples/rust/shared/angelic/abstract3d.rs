// 3D abstract feather tunnel authored as an osbTK world input and baked
// through the SDK scene3d helper.

use osb_sdk::models::{OsbLayer, OsbOrigin, Storyboard};
use osb_sdk::Runtime;
use serde_json::json;

use super::commands::{color_at, create_sprite, fade_range, get_layer, scale_at, scale_vec_at};
use super::core::{
    channel3, deg, lerp, position_keys, rgba, ri, rndf, seed_rng, set_helper, v2, vector2_keys,
    Channel, SdkResult, BEAT, COLOR, HEIGHT, INT_BEAT, WIDTH,
};
use super::scene3d::{
    bake_world, camera_world, make_sprite_node, scene_options, set_rotation, SpriteNodeOptions,
};

/// Authors the 3D abstract feather tunnel.
pub fn author_abstract_3d(sb: &mut Runtime) -> SdkResult<Storyboard> {
    seed_rng(1);
    let background_layer = get_layer(sb, "abstract feathers", OsbLayer::Background)?;
    let bg = create_sprite(
        sb,
        &background_layer,
        "sb/pixel.png",
        OsbOrigin::Centre,
        320.0,
        240.0,
    )?;
    scale_vec_at(sb, &bg, 59067.0, v2(WIDTH, HEIGHT))?;
    color_at(sb, &bg, 59067.0, COLOR.beige)?;
    fade_range(
        sb,
        &bg,
        osb_sdk::models::OsbEasing::None,
        117249.0,
        117249.0 + 1500.0,
        1.0,
        0.0,
    )?;
    let depth_overlay = create_sprite(
        sb,
        &background_layer,
        "sb/highlight.png",
        OsbOrigin::Centre,
        320.0,
        240.0,
    )?;
    scale_at(sb, &depth_overlay, 59067.0, 0.6)?;
    color_at(sb, &depth_overlay, 59067.0, COLOR.white)?;
    fade_range(
        sb,
        &depth_overlay,
        osb_sdk::models::OsbEasing::None,
        59067.0,
        59067.0 + 1500.0,
        0.0,
        1.0,
    )?;
    fade_range(
        sb,
        &depth_overlay,
        osb_sdk::models::OsbEasing::None,
        117249.0,
        117249.0 + 50.0,
        1.0,
        0.0,
    )?;

    let start_time = 59067.0;
    let end_time = 117249.0;
    let fade_time = 100.0;
    let base_length = 50.0;
    let depth = 5000.0;
    let feathers_count = 30i32;
    let duration = end_time - start_time;
    let mut parent_position = channel3();
    let mut parent_rotation = Channel::new(vec![0.0, 0.0, 0.0]);
    parent_position.z.add(start_time, -depth);
    parent_position.z.add(end_time, depth);
    set_rotation(
        &mut parent_rotation,
        start_time,
        0.0,
        0.0,
        deg(-5.0),
        deg(-5.0),
    );
    set_rotation(&mut parent_rotation, end_time, 0.0, 0.0, deg(5.0), deg(5.0));
    set_rotation(
        &mut parent_rotation,
        73613.0,
        150.0,
        0.0,
        deg(5.0),
        deg(10.0),
    );
    set_rotation(
        &mut parent_rotation,
        88158.0,
        (BEAT * 16.0).trunc(),
        0.0,
        0.0,
        deg(10.0),
    );
    set_rotation(&mut parent_rotation, 103158.0, 150.0, 0.0, deg(5.0), 0.0);
    set_helper(&mut parent_position.z, 103158.0, 150.0, -1000.0, 0.0, false);
    set_rotation(&mut parent_rotation, 117022.0, 0.0, 0.0, 0.0, 0.0);
    parent_position.z.add(117022.0, -1000.0);

    let mut children = Vec::new();
    for _object in 0..30 {
        let delay = ri(0.0, (duration / 2.0).floor());
        let rand1_x = ri(-100.0, 0.0);
        let rand1_y = ri(-200.0, 200.0);
        let rand2_x = ri(0.0, 200.0);
        let rand2_y = ri(-200.0, 200.0);
        let rand3_x = ri(-200.0, -100.0);
        let rand3_y = ri(-200.0, 200.0);
        let _ = ri(1.0, 3.0);
        let length = ri(base_length - 200.0, base_length + 200.0);
        let start_position_x = ri(-300.0, 300.0);
        let start_position_y = ri(-300.0, 300.0);
        let start_position_z = ri(-depth, depth);
        let final_feather_count =
            feathers_count + ri(-(feathers_count as f64 / 2.0), feathers_count as f64 / 2.0) as i32;
        for index in 0..final_feather_count {
            let path = format!("sb/feather/feather{}.png", ri(2.0, 4.0) as i32);
            let s_time = delay + start_time + fade_time * index as f64;
            let color_num = ri(0.0, 2.0) as i32;
            let mut position = channel3();
            let mut scale = Channel::new(vec![0.6, 0.6]);
            let mut color = Channel::new(vec![1.0, 1.0, 1.0, 1.0]);
            let mut opacity = Channel::new(0.0);
            let mut rotation = Channel::new(0.0);
            color.add(
                0.0,
                rgba(if color_num > 0 {
                    COLOR.feather1
                } else {
                    COLOR.black
                }),
            );
            opacity.add(s_time, 0.0);
            opacity.add(s_time + fade_time, 1.0);
            position
                .z
                .add(s_time, start_position_z + index as f64 * length);
            let delta = index as f64 / (feathers_count - 1) as f64;
            let x_offset = if delta < 0.5 {
                lerp(rand1_x, rand2_x, delta * 2.0)
            } else {
                lerp(rand2_x, rand3_x, delta * 2.0 - 1.0)
            };
            position.x.add(s_time, start_position_x + x_offset);
            let y_offset = if delta < 0.5 {
                lerp(rand1_y, rand2_y, delta * 2.0)
            } else {
                lerp(rand2_y, rand3_y, delta * 2.0 - 1.0)
            };
            position.y.add(s_time, start_position_y + y_offset);
            rotation.add(start_time, ri(-1.0, 1.0));
            rotation.add(end_time, ri(-1.0, 1.0));
            let start_scale = if index % 2 == 0 {
                -rndf(0.05, 0.5)
            } else {
                rndf(0.05, 0.5)
            };
            scale.add(start_time, vec![start_scale, start_scale]);
            let end_scale = if index % 2 == 0 {
                -rndf(0.05, 0.5)
            } else {
                rndf(0.05, 0.5)
            };
            scale.add(end_time, vec![end_scale, end_scale]);
            let reset_duration = 50.0 + 20.0 * index as f64;
            let helper_scale_x = rndf(0.5, 2.0);
            let helper_scale_y = rndf(0.5, 2.0);
            set_helper(
                &mut scale,
                73158.0,
                0.0,
                vec![helper_scale_x, helper_scale_y],
                reset_duration,
                false,
            );
            set_helper(
                &mut color,
                73158.0,
                0.0,
                vec![
                    COLOR.royal_blue.r,
                    COLOR.royal_blue.g,
                    COLOR.royal_blue.b,
                    1.0,
                ],
                reset_duration,
                false,
            );
            let threshold = ri(0.0, final_feather_count as f64);
            if index as f64 >= threshold {
                let mut time = start_time;
                while time < end_time {
                    let skip = time >= 88158.0 || (time >= 73045.0 && time < 73499.0);
                    if !skip {
                        let last = scale.value_at(time - 10.0);
                        let pulse_reset = (BEAT / 8.0).trunc();
                        set_helper(
                            &mut scale,
                            time,
                            0.0,
                            vec![last[0] + 0.03, last[1] + 0.03],
                            pulse_reset,
                            false,
                        );
                    }
                    time += INT_BEAT;
                }
            }
            children.push(make_sprite_node(
                &path,
                "Background",
                SpriteNodeOptions {
                    position: Some(position),
                    sprite_scale: Some(scale),
                    sprite_rotation: Some(rotation),
                    color: Some(color),
                    opacity: Some(opacity),
                    ..Default::default()
                },
            ));
        }
    }
    let group = json!({
        "kind": "group",
        "layer": "Background",
        "childrenInheritLayer": true,
        "position": position_keys(&parent_position),
        "rotation": vector2_keys(&parent_rotation),
        "children": children,
    });
    let camera = json!({
        "position": [
            { "time": start_time, "value": [0, 0, 4000] },
            { "time": end_time, "value": [0, 0, 4000] },
        ],
        "nearClip": [{ "time": start_time, "value": 1000 }],
        "nearFade": [{ "time": start_time, "value": 3000 }],
        "farFade": [{ "time": start_time, "value": 700000 }],
        "farClip": [{ "time": start_time, "value": 800000 }],
        "resolution": [1366, 768],
    });
    bake_world(camera_world(
        vec![group],
        scene_options(start_time, end_time, 500.0, 5.0, 0.001),
        camera,
    ))
}
