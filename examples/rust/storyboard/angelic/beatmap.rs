// Fixture paths, palette and particle presets for the Angelic Layer pipeline.
//
// All beatmap, hit-object, hitsound and texture data comes from the showcase
// mapset fixture instead of generated `.osu` or bitmap metadata tables.

use std::path::PathBuf;

use osb_sdk::models::Color4;

pub const WHITE: Color4 = Color4::WHITE;
pub const BLACK: Color4 = Color4::BLACK;

pub const ANTIQUE_WHITE: Color4 = Color4 {
    r: 250.0 / 255.0,
    g: 235.0 / 255.0,
    b: 215.0 / 255.0,
    a: 1.0,
};

pub const SMOKE: Color4 = Color4 {
    r: 0.5266665,
    g: 0.8390663,
    b: 1.0,
    a: 1.0,
};

pub const BEIGE: Color4 = Color4 {
    r: 0.9137547,
    g: 0.9137547,
    b: 0.9137547,
    a: 1.0,
};

pub const FEATHER1: Color4 = Color4 {
    r: 0.21321559,
    g: 0.2646741,
    b: 0.28693986,
    a: 1.0,
};

pub const ROYAL_BLUE: Color4 = Color4 {
    r: 0.2549,
    g: 0.4118,
    b: 0.8824,
    a: 1.0,
};

pub const FEATHER_A: Color4 = Color4 {
    r: 0.7372549,
    g: 0.9333334,
    b: 1.0,
    a: 0.1,
};

pub const FEATHER_B: Color4 = Color4 {
    r: 0.7399999,
    g: 0.93500006,
    b: 1.0,
    a: 0.10333328,
};

/// The showcase mapset fixture directory (`fixtures/storyboards/2301567`).
pub fn mapset_directory() -> String {
    PathBuf::from(env!("CARGO_MANIFEST_DIR"))
        .join("../../fixtures/storyboards/2301567")
        .to_string_lossy()
        .to_string()
}

/// A file path inside the showcase mapset fixture.
pub fn mapset_asset(path: &str) -> String {
    PathBuf::from(env!("CARGO_MANIFEST_DIR"))
        .join("../../fixtures/storyboards/2301567")
        .join(path)
        .to_string_lossy()
        .to_string()
}
