// Media benchmark/retention helper: exports a 15-second clip starting at the
// beatmap's preview time to video, GIF and PNG frames, retaining all outputs.
//
// Usage: media_benchmark <osb> <mapsetDir> <osu> <outputBase> [seconds] [runs]

use std::fmt::Write as _;
use std::path::Path;
use std::time::Instant;

use osb_sdk::models::{ReplayMode, VideoPreset};
use osb_sdk::osb_client::{Media, Parsing, StoryboardVideoOptions, TextRequestOptions};

fn positive_arg(args: &[String], index: usize, fallback: f64) -> f64 {
    args.get(index)
        .and_then(|value| value.parse::<f64>().ok())
        .filter(|value| *value > 0.0)
        .unwrap_or(fallback)
}

fn median(action: &mut dyn FnMut() -> Result<(), String>, runs: usize) -> Result<f64, String> {
    let mut times = Vec::with_capacity(runs.max(1));

    for _ in 0..runs.max(1) {
        let started = Instant::now();
        action()?;
        times.push(started.elapsed().as_secs_f64() * 1000.0);
    }

    times.sort_by(f64::total_cmp);
    Ok(times[times.len() / 2])
}

fn main() {
    let args: Vec<String> = std::env::args().collect();

    if args.len() < 5 {
        eprintln!("usage: media_benchmark <osb> <mapsetDir> <osu> <outputBase> [seconds] [runs]");
        std::process::exit(2);
    }

    let osb_path = &args[1];
    let mapset_dir = &args[2];
    let osu_path = &args[3];
    let output_base = &args[4];
    let seconds = positive_arg(&args, 5, 15.0);

    let runs = args
        .get(6)
        .and_then(|value| value.parse::<usize>().ok())
        .unwrap_or(1)
        .max(1);

    if let Err(error) = run(osb_path, mapset_dir, osu_path, output_base, seconds, runs) {
        eprintln!("{error}");
        std::process::exit(1);
    }
}

fn run(
    osb_path: &str,
    mapset_dir: &str,
    osu_path: &str,
    output_base: &str,
    seconds: f64,
    runs: usize,
) -> Result<(), String> {
    let osb = std::fs::read_to_string(osb_path).map_err(|error| error.to_string())?;
    let osu = std::fs::read_to_string(osu_path).map_err(|error| error.to_string())?;

    let beatmap = Parsing::parse_osu(TextRequestOptions {
        text: osu,
        ..Default::default()
    })
    .map_err(|error| format!("parse beatmap: {error}"))?;

    let preview_ms = beatmap
        .preview_time
        .filter(|value| value.is_finite() && *value >= 0.0)
        .unwrap_or(0.0);

    let preview_seconds = preview_ms / 1000.0;
    let end = preview_seconds + seconds;

    if let Some(parent) = Path::new(output_base).parent() {
        std::fs::create_dir_all(parent).map_err(|error| error.to_string())?;
    }

    let video_path = format!("{output_base}.mp4");
    let gif_path = format!("{output_base}.gif");
    let frames_dir = format!("{output_base}-frames");
    let _ = std::fs::remove_file(&video_path);
    let _ = std::fs::remove_file(&gif_path);
    let _ = std::fs::remove_dir_all(&frames_dir);

    let video_width = 640;
    let video_height = 360;
    let video_fps = 24.0;
    let gif_width = 480;
    let gif_height = 270;
    let gif_fps = 12.0;
    let frames_width = 640;
    let frames_height = 360;
    let frames_fps = 2.0;

    let video_options = StoryboardVideoOptions {
        text: osb.clone(),
        resource_dir: mapset_dir.to_string(),
        output: video_path.clone(),
        width: video_width,
        height: video_height,
        beatmap: Some(beatmap.clone()),
        mapset_path: Some(mapset_dir.to_string()),
        hitobjects: Some(true),
        replay_mode: Some(ReplayMode::Autopilot),
        end: Some(end),
        fps: Some(video_fps),
        crf: Some(40),
        preset: Some(VideoPreset::Ultrafast),
        hitsounds: Some(false),
        embed_metadata: Some(false),
        embed_thumbnail: Some(false),
        ..Default::default()
    };

    let mut video_duration = 0.0;

    let video_ms = median(
        &mut || {
            let info = Media::export_storyboard_video(video_options.clone())
                .map_err(|error| format!("video: {error}"))?;

            video_duration = info.duration;
            Ok(())
        },
        runs,
    )?;

    let gif_options = StoryboardVideoOptions {
        output: gif_path.clone(),
        width: gif_width,
        height: gif_height,
        fps: Some(gif_fps),
        end: Some(end),
        ..video_options.clone()
    };

    let mut gif_duration = 0.0;

    let gif_ms = median(
        &mut || {
            let info = Media::export_storyboard_gif(gif_options.clone())
                .map_err(|error| format!("gif: {error}"))?;

            gif_duration = info.duration;
            Ok(())
        },
        runs,
    )?;

    let frames_options = StoryboardVideoOptions {
        output: frames_dir.clone(),
        width: frames_width,
        height: frames_height,
        fps: Some(frames_fps),
        end: Some(end),
        ..video_options.clone()
    };

    let mut frame_count = 0i32;

    let frames_ms = median(
        &mut || {
            let result = Media::export_storyboard_frames(frames_options.clone())
                .map_err(|error| format!("frames: {error}"))?;

            frame_count = result.count;
            Ok(())
        },
        runs,
    )?;

    let mut json = String::from("{");

    write!(
        json,
        "\"previewTimeMs\":{preview_ms},\"startSeconds\":{preview_seconds},\"clipSeconds\":{seconds}"
    )
    .unwrap();

    write!(
        json,
        ",\"video\":{{\"ms\":{video_ms:.1},\"duration\":{video_duration:.3},\"frames\":{},\"width\":{video_width},\"height\":{video_height},\"fps\":{video_fps},\"path\":{}}}",
        ((video_duration * video_fps).round() as u64).max(1),
        serde_json::to_string(&video_path).unwrap()
    )
    .unwrap();

    write!(
        json,
        ",\"gif\":{{\"ms\":{gif_ms:.1},\"duration\":{gif_duration:.3},\"width\":{gif_width},\"height\":{gif_height},\"fps\":{gif_fps},\"path\":{}}}",
        serde_json::to_string(&gif_path).unwrap()
    )
    .unwrap();

    write!(
        json,
        ",\"framesExport\":{{\"ms\":{frames_ms:.1},\"count\":{frame_count},\"width\":{frames_width},\"height\":{frames_height},\"fps\":{frames_fps},\"path\":{}}}",
        serde_json::to_string(&frames_dir).unwrap()
    )
    .unwrap();
    json.push('}');
    println!("MEDIA {json}");
    Ok(())
}
