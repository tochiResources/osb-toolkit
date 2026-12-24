//! Generated Rust SDK over the osbTK native bridge ().
//!
//! The models in [`models`] are generated from the OpenAPI contract in
//! `crates/osb-api`; [`Client`] and [`Runtime`] drive them through the one
//! canonical engine (`crates/osb-native`), so a Rust consumer gets the same typed
//! surface as the C#, TypeScript, Python, C++, Go and Java SDKs. This crate is a
//! consumer of the runtime, distinct from the `osb-runtime`/`osb-native`
//! source-of-truth crates.

// The generated models carry their own (unused) imports and style; they are
// treated as generated code and not linted.
#[allow(warnings, clippy::all)]
pub mod models;

pub mod bridge;
mod client;
mod error;
mod generator;
pub mod helpers;
mod libraries;
mod runtime;

pub mod osb_client;

pub use bridge::{RawClient, RawFrame, RawGenerator};
pub use client::Client;
pub use error::Error;
pub use generator::{run, Generate, Generator, IntoObjectLookup, ObjectLookup};
pub use libraries::{
    animations, audio, curve, diagnostics, image, image_gen, media, optimize, storyboarding,
    storyboarding3d,
};
pub use osb_client::{OsuPlayfield, StoryboardField};
pub use runtime::{
    create_storyboard, create_storyboard_with, Disposable, Group, IntoLayerLookup, LayerLookup,
    Runtime, StoryboardOptions, Transaction,
};

/// The static After Effects project parser (`osb-ae`): `.aep`/`.aepx` files without After Effects.
pub use osb_ae as ae;
/// The shared file-operations API (`osb-io`): the single place the toolkit talks
/// to the filesystem. Re-exported so SDK consumers use the canonical paths,
/// reads, writes and temp-file helpers rather than `std::fs`.
pub use osb_core::io;
