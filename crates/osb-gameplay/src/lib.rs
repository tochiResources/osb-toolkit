//! osu! gameplay rendering: skins, hit objects, spinners, sliders and replay
//! cursors, provided both as storyboard sprites (reusable by effects and video
//! export) and as rendered frames.
//!
//! Types live under [`types`]; each module is imported directly by consumers.

pub mod hitobjects;
pub mod hitsounds;
pub mod mods;
pub mod render;
pub mod replay;
pub mod skin;
pub mod types;

#[cfg(test)]
mod tests;
