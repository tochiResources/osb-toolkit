use osb_runtime::common::StoryboardField;
use osb_runtime::math::Vec2;
use osb_runtime::storyboarding::OsbLayer;

/// Per-element visibility toggles for the osu! gameplay presentation.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct ElementToggles {
    pub hitcircle: bool,
    pub hitcircle_overlay: bool,
    pub combo_numbers: bool,
    pub approach_circle: bool,
    pub slider_body: bool,
    pub slider_ball: bool,
    pub slider_ticks: bool,
    pub slider_reverse_arrow: bool,
    pub slider_follow_circle: bool,
    pub spinner_background: bool,
    pub spinner_circle: bool,
    pub spinner_metre: bool,
    pub cursor: bool,
    pub cursor_trail: bool,
    pub follow_points: bool,
}

impl Default for ElementToggles {
    fn default() -> Self {
        ElementToggles {
            hitcircle: true,
            hitcircle_overlay: true,
            combo_numbers: true,
            approach_circle: true,
            slider_body: true,
            slider_ball: true,
            slider_ticks: true,
            slider_reverse_arrow: true,
            slider_follow_circle: true,
            spinner_background: true,
            spinner_circle: true,
            spinner_metre: true,
            cursor: true,
            cursor_trail: true,
            follow_points: true,
        }
    }
}

/// Options for building the hit-object presentation as storyboard sprites.
#[derive(Debug, Clone)]
pub struct GameplayOptions {
    /// The storyboard layer the hit objects are placed on.
    pub layer: OsbLayer,
    /// Global hit-object scale multiplier.
    pub scale: f64,
    /// osu!'s audio offset in milliseconds: a positive value moves hit objects
    /// that much earlier.
    pub audio_offset: f64,
    /// Visibility toggles.
    pub elements: ElementToggles,
    /// Amount of black overlay drawn over the storyboard before the gameplay
    /// (`0..=1`).
    pub storyboard_dim: f64,
    /// The playfield canvas resolution used for the dim overlay.
    pub resolution: Vec2,
    /// The active gameplay mods.
    pub mods: crate::types::mods::ActiveMods,
    /// Optional `[start, end]` render window in beatmap milliseconds. Hit
    /// objects whose whole visible lifetime lies outside it are skipped, so
    /// clip exports do not build (or rasterize slider bodies for) the entire
    /// map. `None` builds every object.
    pub time_window: Option<(f64, f64)>,
}

impl Default for GameplayOptions {
    fn default() -> Self {
        GameplayOptions {
            layer: OsbLayer::Foreground,
            scale: 1.0,
            audio_offset: 0.0,
            elements: ElementToggles::default(),
            storyboard_dim: 0.0,
            resolution: StoryboardField::SIZE_WIDESCREEN,
            mods: crate::types::mods::ActiveMods::empty(),
            time_window: None,
        }
    }
}

/// What building the gameplay sprites produced.
#[derive(Debug, Clone, Copy, Default, PartialEq, Eq)]
pub struct GameplayStats {
    pub hit_objects: usize,
    pub sprites_created: usize,
}
