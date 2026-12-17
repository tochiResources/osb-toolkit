// Shared fixtures and host helpers for the Rust SDK examples.
#![allow(dead_code)]

use std::fmt::Display;
use std::path::{Path, PathBuf};

use osb_sdk::io;
use osb_sdk::models::{Color4, Vector2};

pub const OSU: &str = r#"osu file format v14

[General]
AudioFilename: audio/song.mp3
Mode: 0

[Metadata]
Title:Rust Examples
Artist:osbTK
Creator:T0chi
Version:Normal

[TimingPoints]
0,500,4,2,1,100,1,0
2000,-50,4,2,1,100,0,0

[HitObjects]
256,192,1000,1,0
"#;

pub const OSB: &str = r#"[Events]
Sprite,Foreground,Centre,"sb/dot.png",320,240
 F,0,0,1000,0,1
 M,0,0,1000,320,240,420,240
"#;

pub const RGB: Color4 = Color4 {
    r: 1.0,
    g: 0.5,
    b: 0.25,
    a: 1.0,
};

pub fn v2(x: f64, y: f64) -> Vector2 {
    Vector2::new(x, y)
}

/// Runs a filesystem-backed operation, capturing host limitations as a string.
pub fn attempt<T, E: Display>(
    label: &str,
    run: impl FnOnce() -> Result<T, E>,
) -> Result<T, String> {
    run().map_err(|error| format!("{label}: {error}"))
}

/// Description of an `attempt` result for summary output.
pub fn describe<T: Display>(result: &Result<T, String>) -> String {
    match result {
        Ok(value) => value.to_string(),
        Err(error) => error.clone(),
    }
}

/// Creates a temporary directory for an example and returns its path.
pub fn create_temp_root(name: &str) -> Result<PathBuf, io::Error> {
    io::temp_dir_create(&format!("osbtk-rs-{name}"))
}

/// Writes a short mono 440 Hz WAV file for audio examples.
pub fn write_wav(path: &Path) -> Result<(), io::Error> {
    let sample_rate: u32 = 8000;
    let samples: u32 = 800;
    let data_len = samples * 2;
    let mut bytes = Vec::with_capacity((44 + data_len) as usize);
    bytes.extend_from_slice(b"RIFF");
    bytes.extend_from_slice(&(36 + data_len).to_le_bytes());
    bytes.extend_from_slice(b"WAVEfmt ");
    bytes.extend_from_slice(&16u32.to_le_bytes());
    bytes.extend_from_slice(&1u16.to_le_bytes());
    bytes.extend_from_slice(&1u16.to_le_bytes());
    bytes.extend_from_slice(&sample_rate.to_le_bytes());
    bytes.extend_from_slice(&(sample_rate * 2).to_le_bytes());
    bytes.extend_from_slice(&2u16.to_le_bytes());
    bytes.extend_from_slice(&16u16.to_le_bytes());
    bytes.extend_from_slice(b"data");
    bytes.extend_from_slice(&data_len.to_le_bytes());
    for index in 0..samples {
        let phase = 2.0 * std::f64::consts::PI * 440.0 * index as f64 / sample_rate as f64;
        let sample = (phase.sin() * 12000.0).round() as i16;
        bytes.extend_from_slice(&sample.to_le_bytes());
    }
    io::write(path, bytes).map(|_| ())
}
