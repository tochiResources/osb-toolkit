// Media library: probing, frame extraction, encoding, audio extraction and video
// export.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example media

#[path = "../shared/helpers.rs"]
mod helpers;

use helpers::{attempt, create_temp_root, v2, write_wav, OSB};
use osb_sdk::io;
use osb_sdk::models::{RgbaColor, Shape, ShapeKind};
use osb_sdk::osb_client::{
    Client, EncodeVideoOptions, ExtractAudioOptions, ExtractFramesOptions, PathOptions,
    RenderShapesOptions, StoryboardVideoOptions,
};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let root = create_temp_root("libraries-media")?;
    let shape_output = root.join("shape.png");
    let frames_dir = root.join("frames");
    let resources = root.join("sb");
    io::create_dir_all(&frames_dir)?;
    io::create_dir_all(&resources)?;
    let clip_path = root.join("clip.mp4");
    let audio_path = root.join("extracted.wav");
    let tone_path = root.join("tone.wav");
    write_wav(&tone_path)?;
    let storyboard_path = root.join("storyboard.mp4");
    let dot_text = resources.join("dot.png").to_string_lossy().to_string();
    let shape_text = shape_output.to_string_lossy().to_string();
    let frames_text = frames_dir.to_string_lossy().to_string();
    let clip_text = clip_path.to_string_lossy().to_string();
    let audio_text = audio_path.to_string_lossy().to_string();
    let tone_text = tone_path.to_string_lossy().to_string();
    let storyboard_text = storyboard_path.to_string_lossy().to_string();
    let root_text = root.to_string_lossy().to_string();
    let client = Client::new();

    let results = attempt("Media", || -> Result<serde_json::Value, String> {
        let mut shape = Shape::new(v2(16.0, 16.0), ShapeKind::Rect, v2(16.0, 16.0));
        shape.fill = Some(Some(Box::new(RgbaColor {
            r: 255,
            g: 80,
            b: 40,
            a: 255,
        })));
        client
            .image_gen
            .render_shapes(RenderShapesOptions {
                width: 32,
                height: 32,
                output: shape_text.clone(),
                shapes: vec![shape.clone()],
                background: None,
                supersample: None,
            })
            .map_err(|error| error.to_string())?;
        client
            .image_gen
            .render_shapes(RenderShapesOptions {
                width: 32,
                height: 32,
                output: dot_text.clone(),
                shapes: vec![shape],
                background: None,
                supersample: None,
            })
            .map_err(|error| error.to_string())?;

        let info = client
            .media
            .info(PathOptions {
                path: shape_text.clone(),
            })
            .map_err(|error| error.to_string())?;
        let frames = client
            .media
            .extract_frames(ExtractFramesOptions {
                input: shape_text.clone(),
                output_dir: frames_text.clone(),
                count: None,
                end: None,
                fps: None,
                height: None,
                pixel_format: None,
                start: None,
                width: None,
            })
            .map_err(|error| error.to_string())?;
        let input_pattern = frames_dir
            .join("frame_%04d.png")
            .to_string_lossy()
            .to_string();
        let clip = client
            .media
            .encode_video(EncodeVideoOptions {
                input_pattern,
                output: clip_text.clone(),
                fps: 2.0,
                codec: None,
                crf: None,
                pixel_format: None,
            })
            .map_err(|error| error.to_string())?;
        client
            .media
            .extract_audio(ExtractAudioOptions {
                input: tone_text.clone(),
                output: audio_text.clone(),
            })
            .map_err(|error| error.to_string())?;
        let storyboard = client
            .media
            .export_storyboard(StoryboardVideoOptions {
                text: OSB.to_string(),
                resource_dir: root_text.clone(),
                output: storyboard_text.clone(),
                width: 320,
                height: 180,
                audio_path: None,
                crf: None,
                end: Some(0.1),
                fps: Some(2.0),
                pixel_format: None,
                resolution_x: None,
                resolution_y: None,
                start: None,
            })
            .map_err(|error| error.to_string())?;
        Ok(json!({
            "info": info.format,
            "frames": frames.count,
            "clip": clip.duration,
            "audio": "ok",
            "storyboard": storyboard.duration,
        }))
    });

    let summary = match &results {
        Ok(value) => value.clone(),
        Err(error) => json!({ "unavailable": error }),
    };
    println!("{}", serde_json::to_string_pretty(&summary)?);

    io::remove_dir_all(&root)?;
    Ok(())
}
