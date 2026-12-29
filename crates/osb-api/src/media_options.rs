//! Gameplay rendering options for storyboard video exports.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

fn default_true() -> bool {
    true
}

fn default_one() -> f64 {
    1.0
}

/// Visibility toggles for the individual osu! gameplay elements.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct GameplayElementToggles {
    /// Draw hit circles.
    #[serde(default = "default_true")]
    pub hitcircle: bool,
    /// Draw the hit-circle overlay.
    #[serde(default = "default_true")]
    pub hitcircle_overlay: bool,
    /// Draw combo numbers.
    #[serde(default = "default_true")]
    pub combo_numbers: bool,
    /// Draw approach circles.
    #[serde(default = "default_true")]
    pub approach_circle: bool,
    /// Draw slider bodies.
    #[serde(default = "default_true")]
    pub slider_body: bool,
    /// Draw slider balls.
    #[serde(default = "default_true")]
    pub slider_ball: bool,
    /// Draw slider ticks.
    #[serde(default = "default_true")]
    pub slider_ticks: bool,
    /// Draw slider reverse arrows.
    #[serde(default = "default_true")]
    pub slider_reverse_arrow: bool,
    /// Draw slider follow circles.
    #[serde(default = "default_true")]
    pub slider_follow_circle: bool,
    /// Draw the legacy spinner background.
    #[serde(default = "default_true")]
    pub spinner_background: bool,
    /// Draw spinner circles and discs.
    #[serde(default = "default_true")]
    pub spinner_circle: bool,
    /// Draw the spinner metre.
    #[serde(default = "default_true")]
    pub spinner_metre: bool,
    /// Draw the replay cursor.
    #[serde(default = "default_true")]
    pub cursor: bool,
    /// Draw the replay cursor trail.
    #[serde(default = "default_true")]
    pub cursor_trail: bool,
    /// Draw follow points between consecutive hit objects.
    #[serde(default = "default_true")]
    pub follow_points: bool,
}

impl Default for GameplayElementToggles {
    fn default() -> Self {
        GameplayElementToggles {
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

/// Options for rendering the beatmap's osu! hit objects and replay over a video.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct GameplayOptions {
    /// The storyboard layer the gameplay is drawn on (default `Foreground`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<crate::enums::OsbLayer>,
    /// Global hit-object scale multiplier (default `1`).
    #[serde(default = "default_one")]
    pub scale: f64,
    /// osu!'s audio offset in milliseconds: a positive value shows hit objects
    /// and plays hitsounds that much earlier relative to the music. Media
    /// exports move the music instead (later by this many real milliseconds,
    /// as osu! does for the whole gameplay clock); gameplay sprites built into
    /// a storyboard move their times earlier.
    pub audio_offset: f64,
    /// Darken the storyboard by this amount (`0` = none, `1` = fully black).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub storyboard_dim: Option<f64>,
    /// Per-element visibility toggles.
    pub elements: GameplayElementToggles,
    /// Whether to draw hit circles.
    #[serde(default = "default_true")]
    pub hitcircle: bool,
    /// Whether to draw the hit-circle overlay.
    #[serde(default = "default_true")]
    pub hitcircle_overlay: bool,
    /// Whether to draw combo numbers.
    #[serde(default = "default_true")]
    pub combo_numbers: bool,
    /// Whether to draw approach circles.
    #[serde(default = "default_true")]
    pub approach_circle: bool,
    /// Whether to draw slider bodies.
    #[serde(default = "default_true")]
    pub slider_body: bool,
    /// Whether to draw slider balls.
    #[serde(default = "default_true")]
    pub slider_ball: bool,
    /// Whether to draw slider ticks.
    #[serde(default = "default_true")]
    pub slider_ticks: bool,
    /// Whether to draw slider reverse arrows.
    #[serde(default = "default_true")]
    pub slider_reverse_arrow: bool,
    /// Whether to draw slider follow circles.
    #[serde(default = "default_true")]
    pub slider_follow_circle: bool,
    /// Whether to draw the spinner background.
    #[serde(default = "default_true")]
    pub spinner_background: bool,
    /// Whether to draw spinner circles and discs.
    #[serde(default = "default_true")]
    pub spinner_circle: bool,
    /// Whether to draw the spinner metre.
    #[serde(default = "default_true")]
    pub spinner_metre: bool,
    /// Whether to draw the replay cursor.
    #[serde(default = "default_true")]
    pub cursor: bool,
    /// Whether to draw the replay cursor trail.
    #[serde(default = "default_true")]
    pub cursor_trail: bool,
    /// Whether to draw follow points between hit objects.
    #[serde(default = "default_true")]
    pub follow_points: bool,
}

impl Default for GameplayOptions {
    fn default() -> Self {
        GameplayOptions {
            layer: None,
            scale: 1.0,
            audio_offset: 0.0,
            storyboard_dim: None,
            elements: GameplayElementToggles::default(),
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
