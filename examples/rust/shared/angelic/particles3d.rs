// 3D particle field and floating credits lyrics authored as osbTK world
// inputs and baked through the SDK scene3d helper.

use osb_sdk::models::{Color4, OsbEasing, OsbLayer, OsbOrigin, Storyboard};
use osb_sdk::Runtime;
use serde_json::json;

use super::beatmap::glyph_metrics;
use super::commands::{color_at, create_sprite, fade_range, get_layer, scale_at, scale_vec_at};
use super::core::{
    channel3, deg, position_keys, rgba, ri, rnd, scalar_keys, seed_rng, set_helper, v2,
    vector2_keys, Channel, Channel3, SdkResult, COLOR, HEIGHT, INT_BEAT, WIDTH,
};
use super::scene3d::{
    bake_world, camera_world, make_sprite_node, scene_options, SpriteNodeOptions,
};

#[allow(clippy::too_many_arguments)]
fn add_particles(
    particle_children: &mut Vec<serde_json::Value>,
    start: f64,
    initial_depth_min: f64,
    initial_depth_max: f64,
    particles_fade_in: f64,
    particle_count: i32,
    end_time: f64,
) {
    for _index in 0..particle_count {
        let scale_value = rnd(0.1, 0.6);
        let mut scale = Channel::new(vec![scale_value, scale_value]);
        scale.add(189976.0, vec![scale_value, scale_value]);
        let end_factor = ri(2.0, 5.0);
        scale.add(
            end_time,
            vec![scale_value * end_factor, scale_value * end_factor],
        );
        let mut opacity = Channel::new(0.0);
        opacity.add(start, 0.0);
        let fade_time = start
            + particles_fade_in
            + ri((particles_fade_in / 2.0).floor(), particles_fade_in * 4.0);
        let fade_value = rnd(0.7, 1.0);
        opacity.add(fade_time, fade_value);
        let mut position = channel3();
        position.x.add(start, ri(-3000.0, 3000.0));
        position.y.add(start, ri(-3000.0, 3000.0));
        position
            .z
            .add(start, ri(initial_depth_min, initial_depth_max));
        particle_children.push(make_sprite_node(
            "sb/p2.png",
            "Background",
            SpriteNodeOptions {
                additive: true,
                rotation_mode: "fixed",
                position: Some(position),
                sprite_scale: Some(scale),
                opacity: Some(opacity),
                ..Default::default()
            },
        ));
    }
}

fn pulse(
    scale: &mut Channel<Vec<f64>>,
    color: &mut Channel<Vec<f64>>,
    time: f64,
    pulse_scale: &[f64],
) {
    set_helper(scale, time, 0.0, pulse_scale.to_vec(), 130.0, false);
    set_helper(color, time, 0.0, vec![1.0, 1.0, 1.0, 1.0], 130.0, false);
}

/// Authors the 3D particle field and the floating credits lyrics.
pub fn author_particles_3d(sb: &mut Runtime) -> SdkResult<Vec<Storyboard>> {
    seed_rng(5);
    let start_time = 117249.0;
    let end_time = 204522.0;
    let depth = 50000.0;
    let count = 700i32;
    let layer = get_layer(sb, "particles 3d", OsbLayer::Background)?;
    let bg = create_sprite(sb, &layer, "sb/pixel.png", OsbOrigin::Centre, 320.0, 240.0)?;
    scale_vec_at(sb, &bg, start_time, v2(WIDTH, HEIGHT))?;
    color_at(sb, &bg, start_time, COLOR.black)?;
    fade_range(
        sb,
        &bg,
        OsbEasing::None,
        start_time,
        start_time + 150.0,
        0.0,
        1.0,
    )?;
    fade_range(
        sb,
        &bg,
        OsbEasing::None,
        start_time + 150.0,
        end_time,
        1.0,
        1.0,
    )?;
    let overlay = create_sprite(
        sb,
        &layer,
        "sb/highlight.png",
        OsbOrigin::Centre,
        320.0,
        240.0,
    )?;
    scale_at(sb, &overlay, start_time, 1.2)?;
    let overlay_color = Color4 {
        r: 0.06653965,
        g: 0.07356328,
        b: 0.07689026,
        a: 1.0,
    };
    color_at(sb, &overlay, start_time, overlay_color)?;
    fade_range(
        sb,
        &overlay,
        OsbEasing::None,
        start_time,
        start_time + 1500.0,
        0.0,
        0.6,
    )?;
    fade_range(
        sb,
        &overlay,
        OsbEasing::None,
        end_time,
        end_time + 500.0,
        0.6,
        0.0,
    )?;

    let mut parent_z = Channel::new(0.0);
    let mut parent_y = Channel::new(0.0);
    let mut parent_rotation = Channel::new(vec![0.0, 0.0, 0.0]);
    parent_z.add(start_time, -depth);
    parent_z.add(start_time + 10000.0, -depth + 50000.0);
    parent_z.add(146340.0 - 500.0, -depth + 50000.0);
    parent_z.add(146340.0, -depth + 10000.0);
    parent_z.add(175431.0, -depth + 20000.0);
    parent_z.add(175431.0 + (179067.0 - 175431.0), -(depth * 2.0));
    parent_z.add(end_time, depth * 10.0);
    parent_y.add(start_time, 500.0);
    parent_y.add(end_time, -500.0);
    parent_rotation.add(start_time, vec![0.0, 0.0, deg(70.0)]);
    parent_rotation.add(202704.0, vec![0.0, 0.0, 0.0]);
    parent_rotation.add(end_time, vec![0.0, 0.0, deg(-170.0)]);
    let mut particle_children = Vec::new();
    let mut lyric_children = Vec::new();

    add_particles(
        &mut particle_children,
        start_time,
        -depth,
        depth,
        1000.0,
        count,
        end_time,
    );
    add_particles(
        &mut particle_children,
        174976.0,
        depth,
        depth * 2.0,
        200.0,
        count,
        end_time,
    );
    add_particles(
        &mut particle_children,
        175431.0,
        -(depth * 2.0),
        depth,
        2000.0,
        (count as f64 / 2.0).trunc() as i32,
        end_time,
    );
    add_particles(
        &mut particle_children,
        184522.0,
        -(depth * 3.0),
        -(depth * 2.0),
        2000.0,
        (count as f64 / 2.0).trunc() as i32,
        end_time,
    );
    add_particles(
        &mut particle_children,
        189976.0,
        -(depth * 4.0),
        -(depth * 3.0),
        2000.0,
        (count as f64 / 2.0).trunc() as i32,
        end_time,
    );
    add_particles(
        &mut particle_children,
        186340.0,
        -(depth * 5.0),
        -(depth * 4.0),
        2000.0,
        (count as f64 / 2.0).trunc() as i32,
        end_time,
    );
    add_particles(
        &mut particle_children,
        188158.0,
        -(depth * 6.0),
        -(depth * 5.0),
        1000.0,
        (count as f64 / 3.0).trunc() as i32,
        end_time,
    );
    add_particles(
        &mut particle_children,
        189976.0,
        -(depth * 7.0),
        -(depth * 6.0),
        500.0,
        (count as f64 / 3.0).trunc() as i32,
        end_time,
    );
    add_particles(
        &mut particle_children,
        191795.0,
        -(depth * 8.0),
        -(depth * 7.0),
        200.0,
        (count as f64 / 4.0).trunc() as i32,
        end_time,
    );
    add_particles(
        &mut particle_children,
        193613.0,
        -(depth * 9.0),
        -(depth * 8.0),
        100.0,
        (count as f64 / 4.0).trunc() as i32,
        end_time,
    );
    add_particles(
        &mut particle_children,
        195431.0,
        -(depth * 10.0),
        -(depth * 9.0),
        50.0,
        (count as f64 / 4.0).trunc() as i32,
        end_time,
    );

    // Lyrics
    let section_start = 117249.0;
    let section_end = 204522.0;
    let lyrics_beat = INT_BEAT;
    let metrics = glyph_metrics();
    let sentences = [
        ("beatmap : lince cosmico", 0.0, 0.0),
        ("storyboard : tochiii", 0.0, 100.0),
        ("hitsounds : ttmnzk", 0.0, 200.0),
    ];
    for (text, position_x, position_y) in sentences {
        let mut controller_opacity = Channel::new(0.0);
        controller_opacity.add(section_start, 0.0);
        controller_opacity.add(section_start + 100.0, 1.0);
        controller_opacity.add(section_end - 100.0, 1.0);
        controller_opacity.add(section_end, 0.0);
        let mut controller_position = channel3();
        controller_position.x.add(section_start, -550.0);
        controller_position.y.add(section_start, -250.0);
        controller_position.z.add(section_start, -1000.0);
        let font_scale = 0.5;
        let letter_spacing = 4.0 * font_scale;
        let mut line_width = 0.0;
        for letter in text.chars() {
            if let Some(metric) = metrics.get(&letter) {
                line_width += metric.advance * font_scale + letter_spacing;
            }
        }
        let mut letter_x = position_x - line_width * 0.5;
        let mut glyphs = Vec::new();
        let mut letter_index = 0i32;
        let colon_index = text.find(':').map(|index| index as i32 - 1).unwrap_or(-2);
        for letter in text.chars() {
            let Some(metric) = metrics.get(&letter) else {
                letter_x += 20.0 * font_scale + letter_spacing;
                continue;
            };
            let initial_x = letter_x - (metric.advance * font_scale) / 2.0;
            let initial_y = position_y + metric.offset_y * font_scale - 87.0 * font_scale * 0.5;
            let mut position = channel3();
            let mut scale = Channel::new(vec![0.5, 0.5]);
            let mut rotation = Channel::new(0.0);
            let mut opacity = Channel::new(0.0);
            let mut color = Channel::new(vec![1.0, 1.0, 1.0, 1.0]);
            position.x.add(section_start + 60.0, initial_x);
            position.y.add(section_start + 60.0, initial_y);
            scale.add(section_start + 60.0, vec![font_scale, font_scale]);
            opacity.add(section_start + 60.0 - 100.0, 0.0);
            opacity.add(section_start + 100.0 + 200.0 + 60.0, 1.0);
            color.add(
                section_start,
                rgba(if letter_index > colon_index {
                    COLOR.lyrics_min
                } else {
                    COLOR.lyrics_max
                }),
            );
            position.x.add(131795.0, initial_x);
            let x_jitter = ri(-500.0, 500.0);
            position.x.add(160886.0, initial_x + x_jitter);
            position.y.add(131795.0, initial_y);
            let y_jitter = ri(-500.0, 1000.0);
            position.y.add(160886.0, initial_y + y_jitter);
            position.z.add(section_start, -1000.0);
            position.z.add(131795.0, 0.0);
            let z_target = ri(30000.0, 45000.0);
            position.z.add(160886.0, z_target);
            let held_z = position.z.value_at(160886.0);
            position.z.add(160886.0 + 1000.0, held_z);
            rotation.add(131795.0, 0.0);
            let rotation_target = ri(-720.0, 720.0);
            rotation.add(160886.0, rotation_target);
            let pulse_delay = 13.0;
            let pulse_scale = [font_scale * 10.0, font_scale * 10.0];
            for base in [
                160886.0, 162022.0, 162476.0, 162704.0, 164522.0, 166340.0, 167476.0,
            ] {
                pulse(&mut scale, &mut color, base + pulse_delay, &pulse_scale);
            }
            let mut time = 168158.0;
            while time < 174295.0 {
                pulse(&mut scale, &mut color, time + pulse_delay, &pulse_scale);
                time += lyrics_beat;
            }
            glyphs.push(make_sprite_node(
                &metric.path,
                "Background",
                SpriteNodeOptions {
                    additive: true,
                    origin: 4,
                    position: Some(position),
                    sprite_scale: Some(scale),
                    sprite_rotation: Some(rotation),
                    color: Some(color),
                    opacity: Some(opacity),
                    ..Default::default()
                },
            ));
            letter_index += 1;
            letter_x += metric.advance * font_scale + letter_spacing;
        }
        lyric_children.push(json!({
            "kind": "group",
            "layer": "Background",
            "childrenInheritLayer": true,
            "opacity": scalar_keys(&controller_opacity),
            "position": position_keys(&controller_position),
            "rotation": [{ "time": section_start, "value": [0, 0, deg(-65.0)] }],
            "children": glyphs,
        }));
    }

    let parent_x = Channel::new(0.0);
    let parent_position = Channel3 {
        x: parent_x,
        y: parent_y,
        z: parent_z,
    };
    let parent_position_keys = position_keys(&parent_position);
    let parent_rotation_keys = vector2_keys(&parent_rotation);
    let camera = json!({
        "position": [
            { "time": start_time, "value": [0, 0, 4000] },
            { "time": end_time, "value": [0, 0, 4000] },
        ],
        "nearClip": [{ "time": start_time, "value": 500 }],
        "nearFade": [{ "time": start_time, "value": 1000 }],
        "farFade": [{ "time": start_time, "value": 249500 }],
        "farClip": [{ "time": start_time, "value": 250000 }],
        "resolution": [1366, 768],
    });
    let particle_group = json!({
        "kind": "group",
        "layer": "Background",
        "childrenInheritLayer": true,
        "position": parent_position_keys.clone(),
        "rotation": parent_rotation_keys.clone(),
        "children": particle_children,
    });
    let particle_storyboard = bake_world(camera_world(
        vec![particle_group],
        scene_options(start_time, end_time, 2000.0, 5.0, 0.001),
        camera.clone(),
    ))?;
    let lyric_group = json!({
        "kind": "group",
        "layer": "Background",
        "childrenInheritLayer": true,
        "position": parent_position_keys,
        "rotation": parent_rotation_keys,
        "children": lyric_children,
    });
    let lyric_storyboard = bake_world(camera_world(
        vec![lyric_group],
        scene_options(start_time, end_time, 500.0, 0.5, 0.001),
        camera,
    ))?;
    Ok(vec![particle_storyboard, lyric_storyboard])
}
