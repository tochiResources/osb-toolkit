// Beatmap-driven effects: hit-object follow spotlights and highlight sliders.

use osb_sdk::models::{
    HitObject, HitObjectKind, LayerHandle, OsbEasing, OsbLayer, OsbOrigin, Vector2,
};
use osb_sdk::Runtime;

use super::commands::{
    additive_range, color_at, create_sprite, fade_range, get_layer, move_range, rotate_at, scale_at,
};
use super::core::{clamp, deg, lerp, ri, rnd, seed_rng, v2, SdkResult, BEAT, COLOR};

fn slider_position_at(hit: &HitObject, time: f64) -> Vector2 {
    let duration = (hit.end_time - hit.start_time).max(1.0);
    let t = clamp((time - hit.start_time) / duration, 0.0, 1.0);
    v2(
        lerp(hit.x, hit.end_position.x, t),
        lerp(hit.y, hit.end_position.y, t),
    )
}

#[allow(clippy::too_many_arguments)]
fn follow(
    sb: &mut Runtime,
    layer: &LayerHandle,
    hit_objects: &[HitObject],
    start_time: f64,
    end_time: f64,
    fade_out_threshold: f64,
    opacity: f64,
    flicker: f64,
    use_color: bool,
    paths: Option<&[&str]>,
    fixed_scale: f64,
    fade_time: f64,
) -> SdkResult<()> {
    for (index, hit) in hit_objects.iter().enumerate() {
        if hit.start_time < start_time - 5.0 || end_time - 5.0 <= hit.start_time {
            continue;
        }
        let fade_out_disabled = hit.end_time < end_time - fade_out_threshold;
        let next = if !fade_out_disabled || index == hit_objects.len() - 1 {
            None
        } else {
            hit_objects.get(index + 1)
        };
        let real_end = if let Some(next) = next {
            next.start_time
        } else {
            hit.end_time + if fade_time > 0.0 { fade_time } else { 500.0 }
        };
        let path = if let Some(paths) = paths {
            let path_index = ri(0.0, paths.len() as f64) as usize;
            paths[path_index].to_string()
        } else {
            let spotlight_index = ri(0.0, 3.0) as i32;
            if spotlight_index == 0 {
                "sb/spotlight.png".to_string()
            } else {
                format!("sb/spotlight{spotlight_index}.png")
            }
        };
        let sprite = create_sprite(sb, layer, &path, OsbOrigin::Centre, hit.x, hit.y)?;
        let scale = if fixed_scale > 0.0 {
            fixed_scale
        } else if path.ends_with("spotlight.png") {
            4.0
        } else {
            2.0
        };
        scale_at(sb, &sprite, hit.start_time, scale)?;
        fade_range(
            sb,
            &sprite,
            OsbEasing::InSine,
            hit.start_time,
            real_end,
            opacity,
            if fade_out_disabled {
                opacity + flicker
            } else {
                0.0
            },
        )?;
        if use_color {
            additive_range(sb, &sprite, hit.start_time, real_end)?;
            color_at(sb, &sprite, hit.start_time, *hit.color)?;
        } else {
            color_at(sb, &sprite, hit.start_time, COLOR.black)?;
        }
        rotate_at(sb, &sprite, hit.start_time, deg(rnd(-70.0, 70.0)))?;
        if hit.kind == HitObjectKind::Slider {
            let timestep = BEAT / 8.0;
            let mut time = hit.start_time;
            loop {
                let mut segment_end = time + timestep;
                let complete = hit.end_time - segment_end < 5.0;
                if complete {
                    segment_end = hit.end_time;
                }
                let start_pos = slider_position_at(hit, time);
                let end_pos = slider_position_at(hit, segment_end);
                move_range(
                    sb,
                    &sprite,
                    OsbEasing::None,
                    time,
                    segment_end,
                    start_pos,
                    end_pos,
                )?;
                if complete {
                    break;
                }
                time += timestep;
            }
        }
    }
    Ok(())
}

fn set_position(positions: &mut Vec<(f64, Vector2)>, time: f64, value: Vector2) {
    if let Some(entry) = positions.iter_mut().find(|(key, _)| *key == time) {
        entry.1 = value;
    } else {
        positions.push((time, value));
    }
}

/// Authors the hit-object follow spotlights and section highlight sliders.
pub fn author_beatmap_effects(sb: &mut Runtime, hit_objects: &[HitObject]) -> SdkResult<()> {
    // HitobjectFollow
    seed_rng(0);
    let follow_layer = get_layer(sb, "spotlights follow", OsbLayer::Background)?;
    let default_opacity = 0.8;
    let default_flicker = 0.1;
    let spotlight = ["sb/spotlight.png"];
    follow(
        sb,
        &follow_layer,
        hit_objects,
        75431.0,
        77022.0,
        250.0,
        default_opacity,
        default_flicker,
        false,
        None,
        0.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        79976.0,
        80772.0,
        150.0,
        default_opacity,
        default_flicker,
        false,
        None,
        0.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        82704.0,
        84181.0,
        250.0,
        default_opacity,
        default_flicker,
        false,
        None,
        0.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        86795.0,
        88045.0,
        250.0,
        default_opacity,
        default_flicker,
        false,
        None,
        0.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        91795.0,
        92590.0,
        200.0,
        0.8,
        0.02,
        false,
        Some(&spotlight),
        2.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        92704.0,
        93499.0,
        200.0,
        0.8,
        0.02,
        false,
        Some(&spotlight),
        2.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        93613.0,
        94408.0,
        200.0,
        0.8,
        0.02,
        false,
        Some(&spotlight),
        2.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        94522.0,
        95317.0,
        200.0,
        0.8,
        0.02,
        false,
        None,
        0.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        95431.0,
        96795.0,
        200.0,
        0.8,
        0.02,
        false,
        Some(&spotlight),
        2.0,
        0.0,
    )?;
    let offset = 14545.0;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        91795.0 + offset,
        92590.0 + offset,
        200.0,
        0.8,
        0.02,
        false,
        Some(&spotlight),
        2.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        92704.0 + offset,
        93499.0 + offset,
        200.0,
        0.8,
        0.02,
        false,
        Some(&spotlight),
        2.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        93613.0 + offset,
        94408.0 + offset,
        200.0,
        0.8,
        0.02,
        false,
        Some(&spotlight),
        2.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        94522.0 + offset,
        95317.0 + offset,
        200.0,
        0.8,
        0.02,
        false,
        None,
        0.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        95431.0 + offset,
        96795.0 + offset,
        200.0,
        0.8,
        0.02,
        false,
        Some(&spotlight),
        2.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        262704.0,
        284522.0,
        50.0,
        0.8,
        0.04,
        false,
        Some(&spotlight),
        3.0,
        150.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        284522.0,
        285885.0,
        200.0,
        0.8,
        0.02,
        false,
        Some(&["sb/spotlight1.png", "sb/spotlight2.png"]),
        0.0,
        0.0,
    )?;
    follow(
        sb,
        &follow_layer,
        hit_objects,
        285885.0,
        291795.0,
        50.0,
        0.8,
        0.04,
        false,
        Some(&spotlight),
        3.0,
        150.0,
    )?;

    // HitObjectHighlight
    seed_rng(0);
    let highlight_layer = get_layer(sb, "spotlights highlight", OsbLayer::Foreground)?;
    let sections: [(f64, f64); 8] = [
        (233613.0, 236795.0),
        (237249.0, 240431.0),
        (240886.0, 244067.0),
        (244522.0, 247931.0),
        (248158.0, 251340.0),
        (251795.0, 254976.0),
        (255431.0, 258613.0),
        (259067.0, 262476.0),
    ];
    for (start_time, end_time) in sections {
        let sprite = create_sprite(
            sb,
            &highlight_layer,
            "sb/spotlight.png",
            OsbOrigin::Centre,
            0.0,
            0.0,
        )?;
        scale_at(sb, &sprite, start_time, 3.0)?;
        fade_range(
            sb,
            &sprite,
            OsbEasing::None,
            start_time,
            start_time + 200.0,
            0.0,
            0.9,
        )?;
        fade_range(
            sb,
            &sprite,
            OsbEasing::None,
            end_time,
            end_time + 200.0,
            0.9,
            0.0,
        )?;
        color_at(sb, &sprite, start_time, COLOR.black)?;
        let mut positions: Vec<(f64, Vector2)> = Vec::new();
        for hit in hit_objects {
            if start_time != 0.0 || end_time != 0.0 {
                if hit.start_time < start_time - 5.0 || end_time - 5.0 <= hit.start_time {
                    continue;
                }
            }
            let offset = *hit.stack_offset;
            if hit.kind == HitObjectKind::Slider {
                let timestep = BEAT / 16.0;
                let mut time = hit.start_time;
                loop {
                    let mut segment_end = time + timestep;
                    let complete = hit.end_time - segment_end < 5.0;
                    if complete {
                        segment_end = hit.end_time;
                    }
                    let end = slider_position_at(hit, segment_end);
                    set_position(&mut positions, time, v2(end.x + offset.x, end.y + offset.y));
                    if complete {
                        break;
                    }
                    time += timestep;
                }
            } else {
                let pos = slider_position_at(hit, hit.start_time);
                set_position(
                    &mut positions,
                    hit.start_time,
                    v2(pos.x + offset.x, pos.y + offset.y),
                );
            }
        }
        positions.sort_by(|a, b| a.0.partial_cmp(&b.0).unwrap());
        for index in 0..positions.len().saturating_sub(1) {
            let (ta, pa) = positions[index];
            let (tb, pb) = positions[index + 1];
            move_range(sb, &sprite, OsbEasing::None, ta, tb, pa, pb)?;
        }
    }
    Ok(())
}
