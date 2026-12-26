use std::f64::consts::TAU;

use osb_runtime::animations::OsbEasing;
use osb_runtime::assets::TextureStore;
use osb_runtime::common::OsuPlayfield;
use osb_runtime::math::{Color4, Vec2};
use osb_runtime::storyboarding::{OsbOrigin, Storyboard};

use crate::skin::Skin;
use crate::types::options::GameplayOptions;
use crate::types::replay::Replay;

const TRAIL_FADE: f64 = 180.0;

pub fn add_replay(
    storyboard: &mut Storyboard,
    textures: &mut TextureStore,
    skin: &mut Skin,
    options: &GameplayOptions,
    replay: &Replay,
) -> usize {
    if replay.frames.is_empty() {
        return 0;
    }
    let mut frames = replay.frames.clone();
    // Frames are in beatmap time, like the hit objects, so osu!'s audio offset
    // moves them earlier by the same amount.
    for frame in &mut frames {
        frame.time -= options.audio_offset;
    }
    frames.sort_by(|a, b| a.time.total_cmp(&b.time));
    let first = frames[0];
    let last = *frames.last().unwrap();
    let no_scope_hide = if options.mods.no_scope() {
        no_scope_hide_time(&frames)
    } else {
        None
    };
    let layer = options.layer;
    let centre = skin.config().cursor_centre();
    let origin = if centre {
        OsbOrigin::Centre
    } else {
        OsbOrigin::TopLeft
    };
    let mut created = 0usize;

    if options.elements.cursor {
        if let Some(source) = skin.texture("cursor", textures) {
            let scale = source.scale_adjust;
            let start = first.time;
            let end = last.time.max(start + 1.0);
            let position = OsuPlayfield::playfield_to_storyboard(frames[0].position);
            let layer_ref = storyboard.layer(layer);
            let sprite = layer_ref.create_sprite_at(source.path.clone(), origin, position);
            sprite.initial_scale = Vec2::new(scale, scale);
            sprite.initial_opacity = 0.0;
            sprite.fade(start - 0.01, start, 0.0, 1.0, OsbEasing::None);
            if let Some(hide) = no_scope_hide {
                let hide = hide.clamp(start, end);
                sprite.fade(hide, hide + 240.0, 1.0, 0.0, OsbEasing::None);
            } else {
                sprite.fade(end, end + 240.0, 1.0, 0.0, OsbEasing::None);
            }
            if skin.config().cursor_rotate() && end > start {
                let turns = TAU * (end - start) / 10_000.0;
                sprite.rotate(start, end, 0.0, turns, OsbEasing::None);
            }
            for pair in frames.windows(2) {
                let from = OsuPlayfield::playfield_to_storyboard(pair[0].position);
                let to = OsuPlayfield::playfield_to_storyboard(pair[1].position);
                if pair[1].time <= pair[0].time {
                    continue;
                }
                sprite.move_(pair[0].time, pair[1].time, from, to, OsbEasing::None);
            }
            let _ = layer;
            created += 1;
        }
    }

    if options.elements.cursor_trail && !options.mods.no_scope() {
        if let Some(source) = skin.texture("cursortrail", textures) {
            let step = (frames.len() / 400).max(1);
            let scale = source.scale_adjust * 0.85;
            let mut index = 0usize;
            while index < frames.len() {
                let frame = frames[index];
                let position = OsuPlayfield::playfield_to_storyboard(frame.position);
                let layer_ref = storyboard.layer(layer);
                let sprite = layer_ref.create_sprite_at(source.path.clone(), origin, position);
                sprite.initial_scale = Vec2::new(scale, scale);
                sprite.initial_opacity = 0.0;
                sprite.initial_color = Color4 {
                    a: 0.55,
                    ..Color4::WHITE
                };
                let time = frame.time;
                sprite.fade(time - 0.01, time, 0.0, 1.0, OsbEasing::None);
                sprite.fade(time, time + TRAIL_FADE, 1.0, 0.0, OsbEasing::None);
                created += 1;
                index += step;
            }
        }
    }
    created
}

/// osu!'s No Scope hides the cursor after a default 10-combo lead-in.
fn no_scope_hide_time(frames: &[crate::types::replay::ReplayFrame]) -> Option<f64> {
    let mut combo = 0usize;
    let mut previous = false;
    for frame in frames {
        let pressed = frame.buttons.any_click();
        if pressed && !previous {
            combo += 1;
            if combo >= 10 {
                return Some(frame.time);
            }
        }
        previous = pressed;
    }
    None
}
