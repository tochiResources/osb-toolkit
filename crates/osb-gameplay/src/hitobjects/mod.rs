//! Builds osu! hit objects (circles, sliders, spinners) and replay cursors as
//! storyboard sprites, reusing the runtime compositor and command model.

mod circle;
mod cursor;
mod overlays;
mod slider;
mod spinner;

use osb_runtime::animations::OsbEasing;
use osb_runtime::assets::{Texture, TextureStore};
use osb_runtime::common::OsuPlayfield;
use osb_runtime::mapset::{Beatmap, HitObject, HitObjectKind};
use osb_runtime::math::{Color4, Vec2};
use osb_runtime::storyboarding::{OsbLayer, OsbOrigin, OsbSprite, Storyboard};

use crate::skin::{Skin, SkinSprite};
use crate::types::options::{ElementToggles, GameplayOptions, GameplayStats};
use crate::types::replay::Replay;

pub use cursor::add_replay as append_replay;
pub use overlays::{append_blinds_overlay, append_flashlight_overlay, append_mod_overlays};

/// The osu! approach (preempt) time in milliseconds.
pub fn approach_time(approach_rate: f64) -> f64 {
    if approach_rate < 5.0 {
        1800.0 - 120.0 * approach_rate
    } else {
        1200.0 - 150.0 * (approach_rate - 5.0)
    }
}

/// The osu! hit-circle radius in osu! pixels.
pub fn circle_radius(circle_size: f64) -> f64 {
    54.4 - 4.48 * circle_size
}

/// The time fade-in for a preempt value.
pub fn fade_in_time(preempt: f64) -> f64 {
    400.0 * (preempt / 450.0).min(1.0)
}

/// A gameplay presentation ready to render or merge.
pub struct GameplayScene {
    pub storyboard: Storyboard,
    pub textures: TextureStore,
    pub stats: GameplayStats,
}

/// Builds a standalone storyboard scene of the beatmap's hit objects using a
/// skin folder (or the default skin when omitted).
pub fn build_hitobject_storyboard(
    beatmap: &Beatmap,
    skin_path: Option<&str>,
    options: &GameplayOptions,
) -> Result<GameplayScene, String> {
    let mut skin = Skin::load_or_default(skin_path)?;
    let mut storyboard = Storyboard::new();
    let mut textures = TextureStore::new();
    let stats = append_gameplay(&mut storyboard, &mut textures, beatmap, &mut skin, options);
    Ok(GameplayScene {
        storyboard,
        textures,
        stats,
    })
}

/// Appends the beatmap's hit objects (and the storyboard dim overlay) to an
/// existing storyboard and its texture store.
pub fn append_gameplay(
    storyboard: &mut Storyboard,
    textures: &mut TextureStore,
    beatmap: &Beatmap,
    skin: &mut Skin,
    options: &GameplayOptions,
) -> GameplayStats {
    let before = storyboard.sprite_count();
    let approach = approach_time(beatmap.approach_rate);
    let fade_in = fade_in_time(approach);
    let radius = circle_radius(beatmap.circle_size) * options.scale;
    let mut ctx = Build {
        storyboard,
        textures,
        skin,
        options,
        beatmap,
        approach,
        fade_in,
        radius,
    };
    ctx.add_dim_overlay();
    let objects: Vec<HitObject> = beatmap.hit_objects.clone();
    for object in &objects {
        match &object.kind {
            HitObjectKind::Spinner => spinner::add_spinner(&mut ctx, object),
            HitObjectKind::Slider(_) => slider::add_slider(&mut ctx, object),
            _ => circle::add_circle(&mut ctx, object),
        }
    }
    GameplayStats {
        hit_objects: objects.len(),
        sprites_created: storyboard.sprite_count().saturating_sub(before),
    }
}

/// Appends only the beatmap's spinner hit objects to an existing storyboard.
pub fn append_spinners(
    storyboard: &mut Storyboard,
    textures: &mut TextureStore,
    beatmap: &Beatmap,
    skin: &mut Skin,
    options: &GameplayOptions,
) -> GameplayStats {
    let before = storyboard.sprite_count();
    let approach = approach_time(beatmap.approach_rate);
    let fade_in = fade_in_time(approach);
    let radius = circle_radius(beatmap.circle_size) * options.scale;
    let mut ctx = Build {
        storyboard,
        textures,
        skin,
        options,
        beatmap,
        approach,
        fade_in,
        radius,
    };
    let objects: Vec<HitObject> = beatmap
        .hit_objects
        .iter()
        .filter(|object| matches!(object.kind, HitObjectKind::Spinner))
        .cloned()
        .collect();
    for object in &objects {
        spinner::add_spinner(&mut ctx, object);
    }
    GameplayStats {
        hit_objects: objects.len(),
        sprites_created: storyboard.sprite_count().saturating_sub(before),
    }
}

/// Appends replay cursor (and trail) sprites over the gameplay.
pub fn append_replay_sprites(
    storyboard: &mut Storyboard,
    textures: &mut TextureStore,
    skin: &mut Skin,
    options: &GameplayOptions,
    replay: &Replay,
) -> usize {
    cursor::add_replay(storyboard, textures, skin, options, replay)
}

pub(super) struct Build<'a> {
    pub storyboard: &'a mut Storyboard,
    pub textures: &'a mut TextureStore,
    pub skin: &'a mut Skin,
    pub options: &'a GameplayOptions,
    pub beatmap: &'a Beatmap,
    pub approach: f64,
    pub fade_in: f64,
    pub radius: f64,
}

impl Build<'_> {
    pub fn layer(&self) -> OsbLayer {
        self.options.layer
    }

    pub fn approach_visible(&self) -> bool {
        let mods = &self.options.mods;
        !(mods.hidden() || mods.grow() || mods.deflate() || mods.spin_in())
    }

    pub fn object_start_scale(&self) -> Option<f64> {
        if self.options.mods.grow() {
            Some(0.5)
        } else if self.options.mods.deflate() {
            Some(2.0)
        } else {
            None
        }
    }

    pub fn start(&self, object: &HitObject) -> f64 {
        object.start_time + self.options.audio_offset
    }

    pub fn end(&self, object: &HitObject) -> f64 {
        object.end_time + self.options.audio_offset
    }

    pub fn position(&self, object: &HitObject) -> Vec2 {
        OsuPlayfield::playfield_to_storyboard(object.position + object.stack_offset)
    }

    pub fn source(&mut self, component: &str) -> Option<SkinSprite> {
        self.skin.texture(component, self.textures)
    }

    pub fn animation(
        &mut self,
        component: &str,
        separator: &str,
        looping: bool,
        apply_config_framerate: bool,
        frame_length: Option<f64>,
    ) -> Option<SkinSprite> {
        self.skin.animation(
            component,
            separator,
            looping,
            apply_config_framerate,
            frame_length,
            self.textures,
        )
    }

    pub fn spawn<'b>(
        &'b mut self,
        source: &SkinSprite,
        position: Vec2,
        origin: OsbOrigin,
    ) -> &'b mut OsbSprite {
        let layer = self.storyboard.layer(self.layer());
        if source.is_animation() {
            layer.create_animation(
                source.path.clone(),
                source.frame_count as i32,
                source.frame_delay,
                if source.looping {
                    osb_runtime::storyboarding::OsbLoopType::LoopForever
                } else {
                    osb_runtime::storyboarding::OsbLoopType::LoopOnce
                },
                origin,
                position,
            )
        } else {
            layer.create_sprite_at(source.path.clone(), origin, position)
        }
    }

    pub fn add_dim_overlay(&mut self) -> bool {
        let dim = self.options.storyboard_dim.clamp(0.0, 1.0);
        if dim <= 0.0 {
            return false;
        }
        if self.textures.get("@osb/white.png").is_none() {
            self.textures.insert(
                "@osb/white.png",
                Texture::new(1, 1, vec![255, 255, 255, 255]),
            );
        }
        let resolution = self.options.resolution;
        let layer = self.storyboard.layer(self.layer());
        let sprite = layer.create_sprite_at("@osb/white.png", OsbOrigin::TopLeft, Vec2::ZERO);
        sprite.initial_scale = Vec2::new(resolution.x.max(1.0), resolution.y.max(1.0));
        sprite.initial_color = Color4 {
            r: 0.0,
            g: 0.0,
            b: 0.0,
            a: dim,
        };
        true
    }

    pub fn white_pixel(&mut self) -> &'static str {
        if self.textures.get("@osb/white.png").is_none() {
            self.textures.insert(
                "@osb/white.png",
                Texture::new(1, 1, vec![255, 255, 255, 255]),
            );
        }
        "@osb/white.png"
    }
}

/// Sets a sprite's initial scale and fades it in before `start`, then out after
/// `end` (or at `start` for instant hit objects).
pub(super) fn configure_visible(
    sprite: &mut OsbSprite,
    scale: f64,
    visible_start: f64,
    fade_in: f64,
    fade_out_start: f64,
    fade_out_duration: f64,
) {
    sprite.initial_scale = Vec2::new(scale, scale);
    if fade_in > 0.0 {
        sprite.fade(
            visible_start,
            visible_start + fade_in,
            0.0,
            1.0,
            OsbEasing::None,
        );
    } else {
        sprite.fade(visible_start, visible_start, 1.0, 1.0, OsbEasing::None);
    }
    if fade_out_duration > 0.0 {
        sprite.fade(
            fade_out_start,
            fade_out_start + fade_out_duration,
            1.0,
            0.0,
            OsbEasing::None,
        );
    }
}

/// Configures a hit-circle sprite with the active visibility/scale/rotation
/// mods (Hidden, Grow/Deflate, Spin In).
#[allow(clippy::too_many_arguments)]
pub(super) fn configure_circle_sprite(
    sprite: &mut OsbSprite,
    scale: f64,
    start: f64,
    visible_start: f64,
    fade_in: f64,
    approach: f64,
    hidden: bool,
    spin_in: bool,
    start_scale: Option<f64>,
) {
    if spin_in {
        sprite.initial_opacity = 1.0;
        sprite.initial_scale = Vec2::new(scale * 2.0, 0.0);
        sprite.scale(
            visible_start,
            start,
            scale * 2.0,
            scale,
            OsbEasing::InOutSine,
        );
        sprite.initial_rotation = 360.0;
        sprite.rotate(visible_start, start, 360.0, 0.0, OsbEasing::InOutSine);
        sprite.fade(start, start + 240.0, 1.0, 0.0, OsbEasing::None);
    } else if hidden {
        sprite.initial_scale = Vec2::new(scale, scale);
        sprite.fade(
            visible_start,
            visible_start + fade_in.max(1.0),
            0.0,
            1.0,
            OsbEasing::None,
        );
        let fade_start = visible_start + fade_in;
        let duration = (approach * 0.3).max(1.0);
        sprite.fade(fade_start, fade_start + duration, 1.0, 0.0, OsbEasing::None);
    } else if let Some(start_scale) = start_scale {
        let from = scale * start_scale;
        sprite.initial_scale = Vec2::new(from, from);
        sprite.fade(
            visible_start,
            visible_start + fade_in.max(1.0),
            0.0,
            1.0,
            OsbEasing::None,
        );
        sprite.scale(visible_start, start, from, scale, OsbEasing::OutSine);
        sprite.fade(start, start + 240.0, 1.0, 0.0, OsbEasing::None);
    } else {
        configure_visible(sprite, scale, visible_start, fade_in, start, 240.0);
        sprite.scale(start, start + 240.0, scale, scale * 1.4, OsbEasing::Out);
    }
}

pub(super) fn enabled(toggles: &ElementToggles, component: &str) -> bool {
    match component {
        "hitcircle" => toggles.hitcircle,
        "hitcircle_overlay" => toggles.hitcircle_overlay,
        "combo_numbers" => toggles.combo_numbers,
        "approach_circle" => toggles.approach_circle,
        "slider_body" => toggles.slider_body,
        "slider_ball" => toggles.slider_ball,
        "slider_ticks" => toggles.slider_ticks,
        "slider_reverse_arrow" => toggles.slider_reverse_arrow,
        "slider_follow_circle" => toggles.slider_follow_circle,
        "spinner_background" => toggles.spinner_background,
        "spinner_circle" => toggles.spinner_circle,
        "spinner_metre" => toggles.spinner_metre,
        "cursor" => toggles.cursor,
        "cursor_trail" => toggles.cursor_trail,
        _ => true,
    }
}
