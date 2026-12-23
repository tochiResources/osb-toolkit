// Beatmap-driven spotlight sprites that follow hit objects and sliders.
//
// Mirrors the Storybrew HitobjectFollow effect: each time window turns the
// active hit objects into spotlight sprites that fade in/out, optionally
// rotate, and slide along slider paths sampled by the runtime generator.

use osb_sdk::models::{
    Color4, CommandRequestKind, CommandValue, HitObject, HitObjectKind, OsbEasing, OsbLayer,
    OsbOrigin, Vector2,
};
use osb_sdk::osb_client::{
    Beatmap, BeatmapNameOptions, CommandOptions, CreateSpriteOptions, Generator,
    LayerHandleOptions, Math, RandomIntOptions,
};

#[allow(clippy::too_many_arguments)]
fn follow(
    generator: &mut Generator,
    beatmap: &Beatmap,
    layer_name: &str,
    osb_layer: OsbLayer,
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
) -> Result<(), osb_sdk::Error> {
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
            let path_index = generator
                .random_int(RandomIntOptions::new(0, paths.len() as i32))?
                .value as usize;
            paths[path_index].to_string()
        } else {
            let spotlight_index = generator.random_int(RandomIntOptions::new(0, 3))?.value;
            if spotlight_index == 0 {
                "sb/spotlight.png".to_string()
            } else {
                format!("sb/spotlight{spotlight_index}.png")
            }
        };
        let rotation = Math::radians((generator.random((-70.0, 70.0))?,))?;
        let scale = if fixed_scale > 0.0 {
            fixed_scale
        } else if path.ends_with("spotlight.png") {
            4.0
        } else {
            2.0
        };
        let mut slider_segments: Vec<(f64, f64, Vector2, Vector2)> = Vec::new();
        if hit.kind == HitObjectKind::Slider {
            let timestep = generator.beat_duration_at(hit.start_time)? / 8.0;
            let mut time = hit.start_time;
            loop {
                let mut segment_end = time + timestep;
                let complete = hit.end_time - segment_end < 5.0;
                if complete {
                    segment_end = hit.end_time;
                }
                let start_pos = beatmap.hit_object_position_at((index as i32, time))?;
                let end_pos = beatmap.hit_object_position_at((index as i32, segment_end))?;
                slider_segments.push((time, segment_end, start_pos, end_pos));
                if complete {
                    break;
                }
                time += timestep;
            }
        }
        let mut layer = generator.get_layer(LayerHandleOptions {
            name: Some(layer_name.to_string()),
            osb_layer: Some(osb_layer),
            index: None,
        })?;
        let mut sprite = layer.create_sprite(CreateSpriteOptions {
            path,
            origin: OsbOrigin::Centre,
            position: None,
            layer: None,
        })?;
        if hit.kind != HitObjectKind::Slider {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Move,
                start_time: hit.start_time,
                end_time: hit.start_time,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::vector2(Vector2::new(hit.x, hit.y))),
                end: Some(CommandValue::vector2(Vector2::new(hit.x, hit.y))),
                parameter: None,
            })?;
        }
        sprite.command(CommandOptions {
            kind: CommandRequestKind::Scale,
            start_time: hit.start_time,
            end_time: hit.start_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(scale)),
            end: Some(CommandValue::scalar(scale)),
            parameter: None,
        })?;
        sprite.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: hit.start_time,
            end_time: real_end,
            easing: Some(OsbEasing::InSine.into()),
            start: Some(CommandValue::scalar(opacity)),
            end: Some(CommandValue::scalar(if fade_out_disabled {
                opacity + flicker
            } else {
                0.0
            })),
            parameter: None,
        })?;
        if use_color {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Additive,
                start_time: hit.start_time,
                end_time: real_end,
                easing: Some(OsbEasing::None.into()),
                start: None,
                end: None,
                parameter: None,
            })?;
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Color,
                start_time: hit.start_time,
                end_time: hit.start_time,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::color(*hit.color)),
                end: Some(CommandValue::color(*hit.color)),
                parameter: None,
            })?;
        } else {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Color,
                start_time: hit.start_time,
                end_time: hit.start_time,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::color(Color4::BLACK)),
                end: Some(CommandValue::color(Color4::BLACK)),
                parameter: None,
            })?;
        }
        sprite.command(CommandOptions {
            kind: CommandRequestKind::Rotate,
            start_time: hit.start_time,
            end_time: hit.start_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(rotation)),
            end: Some(CommandValue::scalar(rotation)),
            parameter: None,
        })?;
        for (start_time, end_time, start_pos, end_pos) in slider_segments {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Move,
                start_time,
                end_time,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::vector2(start_pos)),
                end: Some(CommandValue::vector2(end_pos)),
                parameter: None,
            })?;
        }
    }
    Ok(())
}

/// Authors the spotlight followers for every configured timing window in the
/// showcase map. Each window uses the same independent RNG seed as Storybrew's
/// HitobjectFollow generator.
pub fn add_hitobject_follow(
    generator: &mut Generator,
    hit_objects: &[HitObject],
) -> Result<(), osb_sdk::Error> {
    generator.seed(0)?;
    let beatmap = generator.get_beatmap(BeatmapNameOptions::new("Astral Voyager".to_string()))?;
    let layer_name = "spotlights follow";
    let osb_layer = OsbLayer::Background;

    // Short intro/break flashes.
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        75431.0,
        77022.0,
        250.0,
        0.8,
        0.1,
        false,
        None,
        0.0,
        0.0,
    )?;
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        79976.0,
        80772.0,
        150.0,
        0.8,
        0.1,
        false,
        None,
        0.0,
        0.0,
    )?;
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        82704.0,
        84181.0,
        250.0,
        0.8,
        0.1,
        false,
        None,
        0.0,
        0.0,
    )?;
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        86795.0,
        88045.0,
        250.0,
        0.8,
        0.1,
        false,
        None,
        0.0,
        0.0,
    )?;

    // First highlight phrase and its shifted repeat.
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        91795.0,
        92590.0,
        200.0,
        0.8,
        0.02,
        false,
        Some(&["sb/spotlight.png"]),
        2.0,
        0.0,
    )?;
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        92704.0,
        93499.0,
        200.0,
        0.8,
        0.02,
        false,
        Some(&["sb/spotlight.png"]),
        2.0,
        0.0,
    )?;
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        93613.0,
        94408.0,
        200.0,
        0.8,
        0.02,
        false,
        Some(&["sb/spotlight.png"]),
        2.0,
        0.0,
    )?;
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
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
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        95431.0,
        96795.0,
        200.0,
        0.8,
        0.02,
        false,
        Some(&["sb/spotlight.png"]),
        2.0,
        0.0,
    )?;

    let offset = 14545.0;
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        91795.0 + offset,
        92590.0 + offset,
        200.0,
        0.8,
        0.02,
        false,
        Some(&["sb/spotlight.png"]),
        2.0,
        0.0,
    )?;
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        92704.0 + offset,
        93499.0 + offset,
        200.0,
        0.8,
        0.02,
        false,
        Some(&["sb/spotlight.png"]),
        2.0,
        0.0,
    )?;
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        93613.0 + offset,
        94408.0 + offset,
        200.0,
        0.8,
        0.02,
        false,
        Some(&["sb/spotlight.png"]),
        2.0,
        0.0,
    )?;
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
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
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        95431.0 + offset,
        96795.0 + offset,
        200.0,
        0.8,
        0.02,
        false,
        Some(&["sb/spotlight.png"]),
        2.0,
        0.0,
    )?;

    // Post-kiai passage and outro.
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        262704.0,
        284522.0,
        50.0,
        0.8,
        0.04,
        false,
        Some(&["sb/spotlight.png"]),
        3.0,
        150.0,
    )?;
    follow(
        generator,
        &beatmap,
        layer_name,
        osb_layer,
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
        generator,
        &beatmap,
        layer_name,
        osb_layer,
        hit_objects,
        285885.0,
        291795.0,
        50.0,
        0.8,
        0.04,
        false,
        Some(&["sb/spotlight.png"]),
        3.0,
        150.0,
    )?;
    Ok(())
}
