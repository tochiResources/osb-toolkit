//! Renders gameplay storyboard scenes to RGBA frames.

use osb_runtime::assets::TextureStore;
use osb_runtime::mapset::Beatmap;
use osb_runtime::math::Vec2;
use osb_runtime::render::{render, RenderOptions};
use osb_runtime::storyboarding::Storyboard;

use crate::hitobjects::{build_hitobject_storyboard, GameplayScene};
use crate::types::options::GameplayOptions;

/// Renders a gameplay scene frame at `time_ms` into RGBA bytes.
pub fn render_scene(
    scene: &GameplayScene,
    width: u32,
    height: u32,
    resolution: Vec2,
    time_ms: f64,
) -> Vec<u8> {
    render(
        &scene.storyboard,
        resolution,
        &scene.textures,
        RenderOptions::new(width, height, time_ms),
    )
}

/// Renders a storyboard + texture store frame at `time_ms`.
pub fn render_storyboard(
    storyboard: &Storyboard,
    textures: &TextureStore,
    width: u32,
    height: u32,
    resolution: Vec2,
    time_ms: f64,
) -> Vec<u8> {
    render(
        storyboard,
        resolution,
        textures,
        RenderOptions::new(width, height, time_ms),
    )
}

/// Convenience: builds and renders one gameplay frame.
pub fn render_gameplay_frame(
    beatmap: &Beatmap,
    skin_path: Option<&str>,
    options: &GameplayOptions,
    width: u32,
    height: u32,
    time_ms: f64,
) -> Result<Vec<u8>, String> {
    let scene = build_hitobject_storyboard(beatmap, skin_path, options)?;
    Ok(render_scene(
        &scene,
        width,
        height,
        options.resolution,
        time_ms,
    ))
}
