//! Storyboard overlays added by gameplay mods (Flashlight, Blinds).

use osb_runtime::assets::{Texture, TextureStore};
use osb_runtime::common::{OsuPlayfield, StoryboardField};
use osb_runtime::math::{Color4, Vec2};
use osb_runtime::storyboarding::{OsbOrigin, Storyboard};

use crate::types::options::GameplayOptions;
use crate::types::replay::Replay;

/// Appends the active mods' full-playfield overlays. Must run after gameplay
/// and replay sprites so they draw above them.
pub fn append_mod_overlays(
    storyboard: &mut Storyboard,
    textures: &mut TextureStore,
    options: &GameplayOptions,
    replay: Option<&Replay>,
) -> usize {
    let mut created = 0usize;
    if options.mods.flashlight() {
        if let Some(replay) = replay {
            created += add_flashlight(storyboard, textures, options, replay);
        }
    }
    if options.mods.blinds() {
        created += add_blinds(storyboard, textures, options);
    }
    created
}

/// Appends the Flashlight spotlight overlay when the mod is active and a replay exists.
pub fn append_flashlight_overlay(
    storyboard: &mut Storyboard,
    textures: &mut TextureStore,
    options: &GameplayOptions,
    replay: &Replay,
) -> usize {
    if options.mods.flashlight() {
        add_flashlight(storyboard, textures, options, replay)
    } else {
        0
    }
}

/// Appends the Blinds side-bar overlay when the mod is active.
pub fn append_blinds_overlay(
    storyboard: &mut Storyboard,
    textures: &mut TextureStore,
    options: &GameplayOptions,
) -> usize {
    if options.mods.blinds() {
        add_blinds(storyboard, textures, options)
    } else {
        0
    }
}

fn add_flashlight(
    storyboard: &mut Storyboard,
    textures: &mut TextureStore,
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
    let key = "@osb/flashlight.png";
    if textures.get(key).is_none() {
        textures.insert_smooth(key, spotlight_texture(1280, 960, 420.0));
    }
    let first = frames[0];
    let start = first.time;
    let position = OsuPlayfield::playfield_to_storyboard(first.position);
    let layer = storyboard.layer(options.layer);
    let sprite = layer.create_sprite_at(key, OsbOrigin::Centre, position);
    sprite.initial_opacity = 0.0;
    sprite.fade(
        start - 0.01,
        start,
        0.0,
        1.0,
        osb_runtime::animations::OsbEasing::None,
    );
    let last = *frames.last().unwrap();
    let end = last.time.max(start + 1.0);
    sprite.fade(
        end,
        end + 240.0,
        1.0,
        0.0,
        osb_runtime::animations::OsbEasing::None,
    );
    for pair in frames.windows(2) {
        if pair[1].time <= pair[0].time {
            continue;
        }
        let from = OsuPlayfield::playfield_to_storyboard(pair[0].position);
        let to = OsuPlayfield::playfield_to_storyboard(pair[1].position);
        sprite.move_(
            pair[0].time,
            pair[1].time,
            from,
            to,
            osb_runtime::animations::OsbEasing::None,
        );
    }
    1
}

fn spotlight_texture(width: u32, height: u32, radius: f64) -> Texture {
    let center_x = width as f64 / 2.0;
    let center_y = height as f64 / 2.0;
    let feather = 60.0;
    let mut pixels = vec![0u8; (width * height * 4) as usize];
    for y in 0..height {
        for x in 0..width {
            let dx = x as f64 - center_x;
            let dy = y as f64 - center_y;
            let distance = (dx * dx + dy * dy).sqrt();
            let alpha = if distance <= radius - feather {
                0.0
            } else if distance >= radius {
                1.0
            } else {
                let t = (distance - (radius - feather)) / feather;
                t * t * (3.0 - 2.0 * t)
            };
            let index = ((y * width + x) * 4) as usize;
            pixels[index + 3] = (alpha.clamp(0.0, 1.0) * 255.0).round() as u8;
        }
    }
    Texture::new(width, height, pixels)
}

/// The full visible screen rectangle in storyboard coordinates: at least the
/// playfield itself, widened symmetrically around the storyboard centre to the
/// widescreen field so overlays cover 16:9 output instead of only the centered
/// compact area.
pub(super) fn fullscreen_bounds(resolution: Vec2) -> (Vec2, Vec2) {
    let width = resolution.x.max(1.0);
    let height = resolution.y.max(1.0);
    let widescreen_width = height * StoryboardField::SIZE_WIDESCREEN.x / StoryboardField::HEIGHT;
    let screen_width = width.max(widescreen_width);
    let screen_height =
        height.max(screen_width * StoryboardField::HEIGHT / StoryboardField::SIZE_WIDESCREEN.x);
    let center = StoryboardField::CENTRE;
    let position = Vec2::new(
        center.x - screen_width * 0.5,
        center.y - screen_height * 0.5,
    );
    (position, Vec2::new(screen_width, screen_height))
}

fn add_blinds(
    storyboard: &mut Storyboard,
    textures: &mut TextureStore,
    options: &GameplayOptions,
) -> usize {
    let key = "@osb/white.png";
    if textures.get(key).is_none() {
        textures.insert_smooth(key, Texture::new(1, 1, vec![255, 255, 255, 255]));
    }
    let (origin, screen) = fullscreen_bounds(options.resolution);
    let width = screen.x;
    let height = screen.y;
    let side = width * 0.14;
    let color = Color4 {
        r: 0.0,
        g: 0.0,
        b: 0.0,
        a: 1.0,
    };
    let layer = storyboard.layer(options.layer);
    let left = layer.create_sprite_at(key, OsbOrigin::TopLeft, origin);
    left.initial_scale = Vec2::new(side, height);
    left.initial_color = color;
    let right = layer.create_sprite_at(
        key,
        OsbOrigin::TopLeft,
        Vec2::new(origin.x + width - side, origin.y),
    );
    right.initial_scale = Vec2::new(side, height);
    right.initial_color = color;
    2
}
