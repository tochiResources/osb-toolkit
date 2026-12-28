// Audio library: FFT magnitudes and frequency queries.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example audio

#[path = "../helpers.rs"]
mod helpers;

use helpers::{attempt, create_temp_root, describe, write_wav};
use osb_sdk::io;
use osb_sdk::osb_client::{FftFrequencyOptions, FftOptions};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let root = create_temp_root("libraries-audio")?;
    let wav_path = root.join("tone.wav");
    write_wav(&wav_path)?;
    let wav_text = wav_path.to_string_lossy().to_string();

    let summary = osb_sdk::osb_client::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            // The audio spectrum (FFT) of a file, reduced to a few magnitudes.
            let audio_fft = attempt("Audio.fft", || {
                sb.create_audio()
                    .map_err(|error| error.to_string())?
                    .fft(FftOptions {
                        path: wav_text.clone(),
                        cutoff: None,
                        easing: None,
                        floating_point_values: None,
                        frequency_cutoff: None,
                        length_multiplier: None,
                        magnitudes: Some(4),
                        split_channels: None,
                        stretch: None,
                        time: Some(0.0),
                    })
                    .map(|result| result.magnitudes.len())
                    .map_err(|error| error.to_string())
            });

            // The frequency, in Hz, that the FFT bins are measured against.
            let audio_frequency = attempt("Audio.getFftFrequency", || {
                sb.create_audio()
                    .map_err(|error| error.to_string())?
                    .get_fft_frequency(FftFrequencyOptions {
                        custom_frequency: Some(800.0),
                        path: None,
                    })
                    .map_err(|error| error.to_string())
            });

            let summary = json!({
                "audioFft": describe(&audio_fft),
                "audioFrequency": describe(&audio_frequency),
            });

            Ok(summary)
        },
    )?;

    println!("{}", serde_json::to_string_pretty(&summary)?);

    io::remove_dir_all(&root)?;
    Ok(())
}
