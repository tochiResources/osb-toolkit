// Generator context, logging, dependencies, deterministic RNG and audio metadata.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example generator_context

#[path = "../helpers.rs"]
mod helpers;

use helpers::{attempt, create_temp_root, describe, write_wav};
use osb_sdk::io;

use osb_sdk::models::{
    AudioDurationResult, BoolResult, GeneratorContextInfo, IntResult, OkResult, ScalarResult,
    SeedResult, StringResult,
};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let root = create_temp_root("runtime-context")?;
    let wav_path = root.join("tone.wav");
    write_wav(&wav_path)?;
    let project_file = root.join("project.txt");
    io::write_string(&project_file, "project metadata")?;

    let root_text = root.to_string_lossy().to_string();
    let wav_text = wav_path.to_string_lossy().to_string();

    let summary = osb_sdk::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            // The context names the effect and sets its folders, threading and random seed.
            let context: GeneratorContextInfo = sb.exec(json!({
                "op": "Generator.configureContext",
                "name": "ExampleEffect",
                "baseName": "map",
                "storyboardFolder": "sb",
                "multithreaded": false,
                "randomSeed": 42,
                "projectPath": root_text,
                "mapsetPath": root_text,
            }))?;

            let info: GeneratorContextInfo = sb.exec(json!({ "op": "Generator.contextInfo" }))?;

            // Log lines are collected on the generator and can be read back or replaced.
            let _: OkResult =
                sb.exec(json!({ "op": "Generator.log", "text": "runtime example" }))?;

            let _: OkResult = sb.exec(json!({ "op": "Generator.log", "text": "second line" }))?;
            let log_text: StringResult = sb.exec(json!({ "op": "Generator.logText" }))?;
            let _: OkResult = sb.exec(json!({ "op": "Generator.setLog", "text": "reset" }))?;

            // Declare files the effect depends on, so a watcher can rebuild it when they change.
            let _: OkResult =
                sb.exec(json!({ "op": "Generator.addDependency", "path": "dep.txt" }))?;

            let watched: BoolResult =
                sb.exec(json!({ "op": "Generator.isWatched", "path": "dep.txt" }))?;

            // Seeded random numbers: the same seed always gives the same sequence.
            let seeded: SeedResult = sb.exec(json!({ "op": "Generator.seed", "seed": 123 }))?;
            let seed: SeedResult = sb.exec(json!({ "op": "Generator.randomSeed" }))?;
            let random = sb.random(0.0, 10.0)?;

            let random_int: IntResult =
                sb.exec(json!({ "op": "Generator.randomInt", "min": 0, "max": 10 }))?;

            // Load the audio track and sample its spectrum (FFT) at a time.
            let audio_duration = attempt("Generator.loadAudio", || {
                sb.exec::<AudioDurationResult>(json!({
                    "op": "Generator.loadAudio",
                    "path": wav_text,
                }))
                .map(|result| result.audio_duration)
                .map_err(|error| error.to_string())
            });

            let audio_duration_summary = if audio_duration.is_ok() {
                let result: AudioDurationResult =
                    sb.exec(json!({ "op": "Generator.audioDuration" }))?;

                json!(result.audio_duration)
            } else {
                json!(describe(&audio_duration))
            };

            let fft_bins = if audio_duration.is_ok() {
                Some(sb.get_fft(0.0, 4)?.magnitudes.len())
            } else {
                None
            };

            let fft_frequency: ScalarResult = sb.exec(json!({
                "op": "Audio.getFftFrequency",
                "customFrequency": 800.0,
            }))?;

            // Read a file relative to the project folder.
            let project_text = attempt("Generator.readProjectFile", || {
                sb.exec::<StringResult>(json!({
                    "op": "Generator.readProjectFile",
                    "path": "project.txt",
                }))
                .map(|result| result.value)
                .map_err(|error| error.to_string())
            });

            let summary = json!({
                "context": context.name,
                "info": info.name,
                "logText": log_text.value,
                "watched": watched.value,
                "seeded": seeded.seed,
                "seed": seed.seed,
                "random": random,
                "randomInt": random_int.value,
                "audioDuration": audio_duration_summary,
                "fftBins": fft_bins,
                "fftFrequency": fft_frequency.value,
                "projectText": describe(&project_text),
            });

            Ok(summary)
        },
    )?;

    println!("{}", serde_json::to_string_pretty(&summary)?);

    io::remove_dir_all(&root)?;
    Ok(())
}
