//! Gameplay layer-object creation (`Layer.createHitobjects`,
//! `Layer.createAutopilotCursor`, `Layer.createSpinner` and their `Layer2d`/
//! `Layer3d` forms).
//!
//! The options mirror `Media.exportStoryboardVideo`: the same beatmap, skin,
//! mods and [`GameplayOptions`] produce the same hit objects, spinners and
//! replay cursor as layer objects with commands. The used skin textures and
//! generated overlays are materialized under `directory` (relative to the
//! mapset) so the authored storyboard is self-contained.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::layers::{Layer2d, Layer3d};
use crate::mapset::Beatmap;
use crate::media::ReplayMode;
use crate::media_options::GameplayOptions;

fn default_gameplay_directory() -> String {
    "sb/gameplay".to_string()
}

/// Shared gameplay creation options for a layer operation.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GameplayCreateOptions {
    /// The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub beatmap: Option<Beatmap>,
    /// A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub skin_path: Option<String>,
    /// Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
    /// Omitting them uses NoMod for layer operations.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub mods: Option<Vec<String>>,
    /// Gameplay appearance options shared with `Media.exportStoryboardVideo`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub gameplay: Option<GameplayOptions>,
    /// The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
    #[serde(default = "default_gameplay_directory")]
    pub directory: String,
    /// An optional group/node label for `Layer2d`/`Layer3d` operations.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

impl Default for GameplayCreateOptions {
    fn default() -> Self {
        GameplayCreateOptions {
            beatmap: None,
            skin_path: None,
            mods: None,
            gameplay: None,
            directory: default_gameplay_directory(),
            name: None,
        }
    }
}

/// Shared gameplay creation options for an autopilot/replay cursor operation.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GameplayCursorCreateOptions {
    /// The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub beatmap: Option<Beatmap>,
    /// A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub skin_path: Option<String>,
    /// Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`).
    /// Omitting them uses NoMod for layer operations.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub mods: Option<Vec<String>>,
    /// Gameplay appearance options shared with `Media.exportStoryboardVideo`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub gameplay: Option<GameplayOptions>,
    /// The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
    #[serde(default = "default_gameplay_directory")]
    pub directory: String,
    /// An optional group/node label for `Layer2d`/`Layer3d` operations.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub replay_path: Option<String>,
    /// How the cursor replay is produced when no `replayPath` is given
    /// (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub replay_mode: Option<ReplayMode>,
}

impl Default for GameplayCursorCreateOptions {
    fn default() -> Self {
        GameplayCursorCreateOptions {
            beatmap: None,
            skin_path: None,
            mods: None,
            gameplay: None,
            directory: default_gameplay_directory(),
            name: None,
            replay_path: None,
            replay_mode: None,
        }
    }
}

/// Create the beatmap's hit objects (circles, sliders and spinners) on a layer.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LayerHitobjectsCreateRequest {
    /// The layer (or group) handle to create the sprites in.
    pub layer: usize,
    /// The shared gameplay creation options.
    #[serde(flatten)]
    pub options: GameplayCreateOptions,
}

/// Create an autopilot/replay cursor on a layer.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LayerAutopilotCursorCreateRequest {
    /// The layer (or group) handle to create the sprites in.
    pub layer: usize,
    /// The shared cursor creation options.
    #[serde(flatten)]
    pub options: GameplayCursorCreateOptions,
}

/// Create the beatmap's spinners on a layer.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LayerSpinnerCreateRequest {
    /// The layer (or group) handle to create the sprites in.
    pub layer: usize,
    /// The shared gameplay creation options.
    #[serde(flatten)]
    pub options: GameplayCreateOptions,
}

/// Create the beatmap's hit objects on a 2D layer as one node of sprite children.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Layer2dHitobjectsCreateRequest {
    /// The layer to create the objects on.
    pub layer: Layer2d,
    /// The shared gameplay creation options.
    #[serde(flatten)]
    pub options: GameplayCreateOptions,
}

/// Create an autopilot/replay cursor on a 2D layer as one node of sprite children.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Layer2dAutopilotCursorCreateRequest {
    /// The layer to create the cursor on.
    pub layer: Layer2d,
    /// The shared cursor creation options.
    #[serde(flatten)]
    pub options: GameplayCursorCreateOptions,
}

/// Create the beatmap's spinners on a 2D layer as one node of sprite children.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Layer2dSpinnerCreateRequest {
    /// The layer to create the spinners on.
    pub layer: Layer2d,
    /// The shared gameplay creation options.
    #[serde(flatten)]
    pub options: GameplayCreateOptions,
}

/// Create the beatmap's hit objects on a 3D layer as one node of sprite children.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Layer3dHitobjectsCreateRequest {
    /// The layer to create the objects on.
    pub layer: Layer3d,
    /// The shared gameplay creation options.
    #[serde(flatten)]
    pub options: GameplayCreateOptions,
}

/// Create an autopilot/replay cursor on a 3D layer as one node of sprite children.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Layer3dAutopilotCursorCreateRequest {
    /// The layer to create the cursor on.
    pub layer: Layer3d,
    /// The shared cursor creation options.
    #[serde(flatten)]
    pub options: GameplayCursorCreateOptions,
}

/// Create the beatmap's spinners on a 3D layer as one node of sprite children.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Layer3dSpinnerCreateRequest {
    /// The layer to create the spinners on.
    pub layer: Layer3d,
    /// The shared gameplay creation options.
    #[serde(flatten)]
    pub options: GameplayCreateOptions,
}
