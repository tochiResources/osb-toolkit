// Beatmap-driven section highlight sliders.
//
// Mirrors the Storybrew HitObjectHighlight effect: one spotlight sprite per
// section is animated through the positions of the hit objects inside that
// section, with stack offsets and slider segments sampled at beat divisor 16.

use osb_sdk::models::{
    Color4, CommandRequestKind, CommandValue, HitObject, HitObjectKind, OsbEasing, OsbLayer,
    OsbOrigin, Vector2,
};
use osb_sdk::osb_client::{
    BeatmapNameOptions, CommandOptions, CreateSpriteOptions, Generator, LayerHandleOptions,
};

fn set_position(positions: &mut Vec<(f64, Vector2)>, time: f64, value: Vector2) {
    if let Some(entry) = positions.iter_mut().find(|(key, _)| *key == time) {
        entry.1 = value;
    } else {
        positions.push((time, value));
    }
}

/// Authors the eight highlight sprites across the kiai section of the showcase
/// map.
pub fn add_hitobject_highlight(
    generator: &mut Generator,
    hit_objects: &[HitObject],
) -> Result<(), osb_sdk::Error> {
    generator.seed(0)?;
    let beatmap = generator.get_beatmap(BeatmapNameOptions::new("Astral Voyager".to_string()))?;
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
        let mut positions: Vec<(f64, Vector2)> = Vec::new();
        for (hit_index, hit) in hit_objects.iter().enumerate() {
            if start_time != 0.0 || end_time != 0.0 {
                if hit.start_time < start_time - 5.0 || end_time - 5.0 <= hit.start_time {
                    continue;
                }
            }
            let offset = *hit.stack_offset;
            if hit.kind == HitObjectKind::Slider {
                let timestep = generator.beat_duration_at(hit.start_time)? / 16.0;
                let mut time = hit.start_time;
                loop {
                    let complete = hit.end_time - (time + timestep) < 5.0;
                    let sampled_time = if complete {
                        hit.end_time
                    } else {
                        time + timestep
                    };
                    let position =
                        beatmap.hit_object_position_at((hit_index as i32, sampled_time))?;
                    set_position(
                        &mut positions,
                        time,
                        Vector2::new(position.x + offset.x, position.y + offset.y),
                    );
                    if complete {
                        break;
                    }
                    time += timestep;
                }
            } else {
                let position =
                    beatmap.hit_object_position_at((hit_index as i32, hit.start_time))?;
                set_position(
                    &mut positions,
                    hit.start_time,
                    Vector2::new(position.x + offset.x, position.y + offset.y),
                );
            }
        }
        positions.sort_by(|a, b| a.0.partial_cmp(&b.0).unwrap());

        let mut layer = generator.get_layer(LayerHandleOptions {
            name: Some("spotlights highlight".to_string()),
            osb_layer: Some(OsbLayer::Foreground),
            index: None,
        })?;
        let mut sprite = layer.create_sprite(CreateSpriteOptions {
            path: "sb/spotlight.png".to_string(),
            origin: OsbOrigin::Centre,
            position: None,
            layer: None,
        })?;
        sprite.command(CommandOptions {
            kind: CommandRequestKind::Scale,
            start_time,
            end_time: start_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(3.0)),
            end: Some(CommandValue::scalar(3.0)),
            parameter: None,
        })?;
        sprite.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time,
            end_time: start_time + 200.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.0)),
            end: Some(CommandValue::scalar(0.9)),
            parameter: None,
        })?;
        sprite.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: end_time,
            end_time: end_time + 200.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.9)),
            end: Some(CommandValue::scalar(0.0)),
            parameter: None,
        })?;
        sprite.command(CommandOptions {
            kind: CommandRequestKind::Color,
            start_time,
            end_time: start_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::color(Color4::BLACK)),
            end: Some(CommandValue::color(Color4::BLACK)),
            parameter: None,
        })?;
        for index in 0..positions.len().saturating_sub(1) {
            let (ta, pa) = positions[index];
            let (tb, pb) = positions[index + 1];
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Move,
                start_time: ta,
                end_time: tb,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::vector2(pa)),
                end: Some(CommandValue::vector2(pb)),
                parameter: None,
            })?;
        }
    }
    Ok(())
}
