// Benchmark: per-call cost and four storyboard-sized native operations.
//
// Times `Engine::version` (the smallest call) and `Parsing::parse_osb`,
// `Diagnostics::diagnose_osb`, `Optimize::optimize_osb` and the export (the
// parsed `Storyboard` model back to `.osb` text with `IO::export_storyboard`,
// then written to a file) on one storyboard:
// the `.osb` file at OSBTK_BENCH_OSB, or a generated one of OSBTK_BENCH_SPRITES
// sprites (default 4,000) with OSBTK_BENCH_COMMANDS commands each (default 24).
// OSBTK_BENCH_RUNS (default 7), OSBTK_BENCH_WARMUPS (default 1) and
// OSBTK_BENCH_VERSION_CALLS (default 10,000) set the timing. The Rust SDK links
// the engine in-process, so this is the baseline the other SDKs' transport adds
// to. Prints one `BENCH {json}` line; `yarn bench` runs every SDK's benchmark
// over several scenarios and tabulates them.
//
// Run from the repository root:
//   cargo run --release --manifest-path examples/rust/Cargo.toml --example benchmark

use std::fmt::Write as _;
use std::time::Instant;

use osb_sdk::models::{OptimizeOptions, VideoPreset};
use osb_sdk::osb_client::{
    Client, Diagnostics, Engine, ExportStoryboardOptions, IoWriteTextOptions, Media, Optimize,
    OptimizeRequestOptions, Parsing, StoryboardVideoOptions, TextRequestOptions, IO,
};

fn setting(name: &str, fallback: usize) -> usize {
    std::env::var(name)
        .ok()
        .and_then(|value| value.parse().ok())
        .unwrap_or(fallback)
}

fn positive_setting(name: &str, fallback: f64) -> f64 {
    std::env::var(name)
        .ok()
        .and_then(|value| value.parse::<f64>().ok())
        .filter(|value| *value > 0.0)
        .unwrap_or(fallback)
}

/// The benchmark storyboard: the OSBTK_BENCH_OSB file, or the generated one
/// every SDK's benchmark builds the same way.
fn storyboard() -> String {
    if let Ok(path) = std::env::var("OSBTK_BENCH_OSB") {
        if !path.is_empty() {
            return std::fs::read_to_string(path).expect("OSBTK_BENCH_OSB is readable");
        }
    }
    let commands = setting("OSBTK_BENCH_COMMANDS", 24);
    let mut osb = String::from("[Events]\n");
    for i in 0..setting("OSBTK_BENCH_SPRITES", 4000) {
        writeln!(
            osb,
            "Sprite,Foreground,Centre,\"sb/p{}.png\",320,240",
            i % 50
        )
        .unwrap();
        for k in 0..commands {
            let c = k / 2;
            let s = i * 10 + c * 500;
            if k % 2 == 0 {
                writeln!(osb, " F,0,{s},{},0,1", s + 500).unwrap();
            } else {
                writeln!(
                    osb,
                    " M,1,{s},{},{c},{},{},{}",
                    s + 500,
                    c * 2,
                    c + 10,
                    c * 3
                )
                .unwrap();
            }
        }
    }
    osb
}

/// The median of the timed runs after the warm-ups, in milliseconds.
fn median(mut action: impl FnMut() -> Result<(), Box<dyn std::error::Error>>) -> f64 {
    let runs = setting("OSBTK_BENCH_RUNS", 7).max(1);
    for _ in 0..setting("OSBTK_BENCH_WARMUPS", 1) {
        action().expect("warm-up run");
    }
    let mut times: Vec<f64> = (0..runs)
        .map(|_| {
            let start = Instant::now();
            action().expect("timed run");
            start.elapsed().as_secs_f64() * 1000.0
        })
        .collect();
    times.sort_by(f64::total_cmp);
    times[runs / 2]
}

fn main() {
    let _client = Client::new();
    let osb = storyboard();
    let optimize_options = OptimizeOptions {
        deduplicate: Some(Some(true)),
        ..Default::default()
    };

    let version_calls = setting("OSBTK_BENCH_VERSION_CALLS", 10000);
    let version_ms = median(|| {
        for _ in 0..version_calls {
            Engine::version()?;
        }
        Ok(())
    });
    let parse_ms = median(|| {
        Parsing::parse_osb(TextRequestOptions { text: osb.clone() })?;
        Ok(())
    });
    let diagnose_ms = median(|| {
        Diagnostics::diagnose_osb(TextRequestOptions { text: osb.clone() })?;
        Ok(())
    });
    let optimize_ms = median(|| {
        Optimize::optimize_osb(OptimizeRequestOptions {
            text: osb.clone(),
            options: optimize_options.clone(),
            export_settings: None,
        })?;
        Ok(())
    });

    // The export starts from the parsed model, the way a script that builds or
    // edits a storyboard ends: model -> .osb text -> file.
    let model = Parsing::parse_storyboard(TextRequestOptions { text: osb.clone() }).expect("parse");
    let export_path = std::env::temp_dir().join(format!("osbtk-bench-{}.osb", std::process::id()));
    let export_ms = median(|| {
        let text = IO::export_storyboard(ExportStoryboardOptions::new(model.clone()))?;
        IO::write_string(IoWriteTextOptions {
            path: export_path.to_string_lossy().into_owned(),
            content: text,
        })?;
        Ok(())
    });
    let _ = std::fs::remove_file(&export_path);

    let source = std::env::var("OSBTK_BENCH_OSB").ok();
    let resource_dir = source
        .as_deref()
        .filter(|path| !path.is_empty())
        .and_then(|path| std::path::Path::new(path).parent())
        .map(|dir| dir.to_string_lossy().into_owned())
        .unwrap_or_else(|| ".".to_string());
    let video_width = positive_setting("OSBTK_BENCH_VIDEO_WIDTH", 320.0).round().max(1.0) as i32;
    let video_height = positive_setting("OSBTK_BENCH_VIDEO_HEIGHT", 180.0).round().max(1.0) as i32;
    let video_fps = positive_setting("OSBTK_BENCH_VIDEO_FPS", 24.0);
    let video_seconds = positive_setting("OSBTK_BENCH_VIDEO_SECONDS", 0.0);
    let video_output =
        std::env::temp_dir().join(format!("osbtk-bench-video-{}.mp4", std::process::id()));
    let options = StoryboardVideoOptions {
        text: osb.clone(),
        resource_dir,
        output: video_output.to_string_lossy().into(),
        width: video_width,
        height: video_height,
        fps: Some(video_fps),
        end: if video_seconds > 0.0 {
            Some(video_seconds)
        } else {
            None
        },
        crf: Some(40),
        preset: Some(VideoPreset::Ultrafast),
        ..Default::default()
    };
    let mut duration = 0.0;
    let video_ms = median(|| {
        let info = Media::export_storyboard_video(options.clone())?;
        duration = info.duration;
        Ok(())
    });
    let _ = std::fs::remove_file(&video_output);
    let video_frames = ((duration * video_fps).round() as u64).max(1);
    let video = format!(
        ",\"videoExportMs\":{video_ms:.1},\"videoFrames\":{video_frames},\"videoSeconds\":{duration:.3}"
    );

    println!(
        "BENCH {{\"sdk\":\"rust\",\"versionUs\":{:.2},\"parseOsbMs\":{parse_ms:.1},\"diagnoseOsbMs\":{diagnose_ms:.1},\"optimizeOsbMs\":{optimize_ms:.1},\"exportOsbMs\":{export_ms:.1}{video}}}",
        version_ms * 1000.0 / version_calls as f64
    );
}
