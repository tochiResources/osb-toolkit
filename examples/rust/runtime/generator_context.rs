// Generator context, logging, dependencies, deterministic RNG and audio metadata.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example generator_context

#[path = "../helpers.rs"]
mod helpers;

use helpers::{attempt, create_temp_root, describe, write_wav};
use osb_sdk::io;
use osb_sdk::osb_client::{FftFrequencyOptions, GeneratorContextOptions};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let root = create_temp_root("runtime-context")?;
    let wav_path = root.join("tone.wav");
    write_wav(&wav_path)?;
    let project_file = root.join("project.txt");
    io::write_string(&project_file, "project metadata")?;

    let root_text = root.to_string_lossy().to_string();
    let wav_text = wav_path.to_string_lossy().to_string();

    let summary = osb_sdk::osb_client::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            // The context names the effect and sets its folders, threading and random seed.
            let context = sb.configure_context(GeneratorContextOptions {
                name: Some("ExampleEffect".into()),
                base_name: Some("map".into()),
                storyboard_folder: Some("sb".into()),
                multithreaded: Some(false),
                random_seed: Some(42),
                project_path: Some(root_text.clone()),
                mapset_path: Some(root_text.clone()),
                ..GeneratorContextOptions::default()
            })?;

            let info = sb.context_info()?;

            // Log lines are collected on the generator and can be read back or replaced.
            sb.log("runtime example".to_string())?;
            sb.log("second line".to_string())?;
            let log_text = sb.log_text()?;
            sb.set_log("reset".to_string())?;

            // Declare files the effect depends on, so a watcher can rebuild it when they change.
            sb.add_dependency("dep.txt".to_string())?;
            let watched = sb.is_watched("dep.txt".to_string())?;

            // Seeded random numbers: the same seed always gives the same sequence.
            let seeded = sb.seed(123)?;
            let seed = sb.random_seed()?;
            let random = sb.random((0.0, 10.0))?;
            let random_int = sb.random_int((0, 10))?;

            // Load the audio track and sample its spectrum (FFT) at a time.
            let audio_duration = attempt("Generator.loadAudio", || {
                sb.load_audio(wav_text.clone())
                    .map_err(|error| error.to_string())
            });

            let audio_duration_summary = if audio_duration.is_ok() {
                json!(sb.audio_duration()?)
            } else {
                json!(describe(&audio_duration))
            };

            let fft_bins = if audio_duration.is_ok() {
                Some(sb.get_fft((0.0, 4))?.magnitudes.len())
            } else {
                None
            };

            let fft_frequency = sb.create_audio()?.get_fft_frequency(FftFrequencyOptions {
                custom_frequency: Some(800.0),
                ..FftFrequencyOptions::default()
            })?;

            // Read a file relative to the project folder.
            let project_text = attempt("Generator.readProjectFile", || {
                sb.read_project_file("project.txt".to_string())
                    .map_err(|error| error.to_string())
            });

            let summary = json!({
                "context": context.name,
                "info": info.name,
                "logText": log_text,
                "watched": watched,
                "seeded": seeded.seed,
                "seed": seed.seed,
                "random": random,
                "randomInt": random_int.value,
                "audioDuration": audio_duration_summary,
                "fftBins": fft_bins,
                "fftFrequency": fft_frequency,
                "projectText": describe(&project_text),
            });

            Ok(summary)
        },
    )?;

    println!("{}", serde_json::to_string_pretty(&summary)?);

    io::remove_dir_all(&root)?;
    Ok(())
}
