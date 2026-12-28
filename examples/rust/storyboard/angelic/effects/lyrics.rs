// Floating credit lines rendered through the runtime generator layer text API.
//
// Each line is a text group whose letters are animated independently on the
// beat, replacing the source effect's manual glyph lookup and sprites.

use osb_sdk::models::{
    CommandRequestKind, CommandValue, OsbEasing, OsbOrigin, TextStyle, TextUnit, Vector2,
};

use osb_sdk::osb_client::{
    CommandOptions, Generator, GroupCommandOptions, LayerHandleOptions, LayerObjectOptions,
    LayerTextCreateOptions,
};

pub fn add_lyrics(generator: &mut Generator) -> Result<(), osb_sdk::Error> {
    let section_start = 117249.0;
    let section_end = 204522.0;
    let lyrics_beat = generator.beat_duration_at(168158.0)?.trunc();

    let lines = [
        ("beatmap : lince cosmico", 200.0),
        ("storyboard : tochiii", 260.0),
        ("hitsounds : ttmnzk", 320.0),
    ];

    let mut pulse_times = vec![
        160886.0, 162022.0, 162476.0, 162704.0, 164522.0, 166340.0, 167476.0,
    ];

    let mut time = 168158.0;

    while time < 174295.0 {
        pulse_times.push(time);
        time += lyrics_beat;
    }

    let mut layer = generator.get_layer(LayerHandleOptions {
        name: Some("lyrics".to_string()),
        osb_layer: Some(osb_sdk::models::OsbLayer::Background),
        index: None,
    })?;

    for (text, y) in lines {
        let mut group = layer.create_text(LayerTextCreateOptions {
            text: text.to_string(),
            position: Some(Vector2::new(320.0, y)),
            unit: Some(TextUnit::Letter),
            style: Some(TextStyle {
                size: Some(20.0),
                ..Default::default()
            }),

            anchor: Some(OsbOrigin::Centre),
            directory: Some("sb/lyrics".to_string()),
        })?;

        group.command(GroupCommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: section_start,
            end_time: section_start + 100.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.0)),
            end: Some(CommandValue::scalar(1.0)),
            parameter: None,
        })?;

        group.command(GroupCommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: section_end - 100.0,
            end_time: section_end,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(1.0)),
            end: Some(CommandValue::scalar(0.0)),
            parameter: None,
        })?;

        group.command(GroupCommandOptions {
            kind: CommandRequestKind::Move,
            start_time: section_start,
            end_time: section_start + 600.0,
            easing: Some(OsbEasing::OutSine.into()),
            start: Some(CommandValue::vector2(Vector2::new(340.0, y + 20.0))),
            end: Some(CommandValue::vector2(Vector2::new(320.0, y))),
            parameter: None,
        })?;

        let letter_count = group.sprites()?.sprites.len() as i32;

        for index in 0..letter_count {
            let mut letter = group.get_sprite(LayerObjectOptions::new(index))?;

            for &base in &pulse_times {
                letter.command(CommandOptions {
                    kind: CommandRequestKind::Scale,
                    start_time: base + 13.0,
                    end_time: base + 143.0,
                    easing: Some(OsbEasing::OutExpo.into()),
                    start: Some(CommandValue::scalar(2.5)),
                    end: Some(CommandValue::scalar(1.0)),
                    parameter: None,
                })?;
            }
        }
    }

    Ok(())
}
