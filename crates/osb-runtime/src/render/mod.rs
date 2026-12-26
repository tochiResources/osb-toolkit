//! Sprite rasterization and compositing into a frame buffer.

pub mod bakes;
mod compositor;

pub use compositor::{
    origin_anchor, render, render_passes, Concurrency, RenderOptions, RenderPass,
};
