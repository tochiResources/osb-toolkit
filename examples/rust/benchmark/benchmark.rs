// Benchmark: per-call cost and four storyboard-sized native operations.
//
// Times `Engine::version` (the smallest call) and `Parsing::parse_osb`,
// `Diagnostics::diagnose_osb`, `Optimize::optimize_osb` and the export (the
// parsed `Storyboard` model back to `.osb` text with `IO::export_storyboard`,
// then written to a file) on one storyboard:
// the `.osb` file at OSBTK_BENCH_OSB, or a generated one of OSBTK_BENCH_SPRITES
// sprites (default 4,000) with OSBTK_BENCH_COMMANDS commands each (default 24).
// OSBTK_BENCH_RUNS (default 7), OSBTK_BENCH_WARMUPS (default 1) and
// OSBTK_BENCH_VERSION_CALLS (default 10,000) set the timing.
// OSBTK_BENCH_PIPELINE=1 builds the export model with the Angelic Layer pipeline
// instead of parsing the fixture, and OSBTK_BENCH_OPTIMIZE=1 also times the
// optimization passes. The Rust SDK links the engine in-process, so this is the
// baseline the other SDKs' transport adds to. Prints one `BENCH {json}` line;
// `yarn bench` runs every SDK's benchmark over several scenarios and tabulates
// them.
//
// Run from the repository root:
//   cargo run --release --manifest-path examples/rust/Cargo.toml --example benchmark

#[path = "../storyboard/angelic/mod.rs"]
mod angelic;

use std::fmt::Write as _;
use std::time::Instant;

use angelic::build_angelic_layer;
use osb_sdk::io::{set_filesystem, FilesystemContext};
use osb_sdk::models::{OptimizeOptions, VideoPreset};

use osb_sdk::osb_client::{
    Client, Diagnostics, Engine, ExportStoryboardOptions, IoWriteTextOptions, Media, Optimize,
    OptimizeRequestOptions, Parsing, PathOptions, StoryboardVideoOptions, TextRequestOptions, IO,
};

fn setting(name: &str, fallback: usize) -> usize {
    std::env::var(name)
        .ok()
        .and_then(|value| value.parse().ok())
        .unwrap_or(fallback)
}

fn flag_enabled(name: &str) -> bool {
    std::env::var(name).is_ok_and(|value| value == "1")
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

struct OptimizeProfile {
    id: &'static str,
    options: OptimizeOptions,
}

fn optimize_profiles() -> Vec<OptimizeProfile> {
    vec![
        OptimizeProfile {
            id: "removeRedundant",
            options: OptimizeOptions {
                remove_redundant: Some(Some(true)),
                ..Default::default()
            },
        },
        OptimizeProfile {
            id: "deduplicate",
            options: OptimizeOptions {
                deduplicate: Some(Some(true)),
                ..Default::default()
            },
        },
        OptimizeProfile {
            id: "mergeAdjacent",
            options: OptimizeOptions {
                merge_adjacent: Some(Some(true)),
                ..Default::default()
            },
        },
        OptimizeProfile {
            id: "deduplicateSprites",
            options: OptimizeOptions {
                deduplicate_sprites: Some(Some(true)),
                ..Default::default()
            },
        },
        OptimizeProfile {
            id: "removeInvisibleSprites",
            options: OptimizeOptions {
                remove_invisible_sprites: Some(Some(true)),
                ..Default::default()
            },
        },
        OptimizeProfile {
            id: "flattenLoops",
            options: OptimizeOptions {
                flatten_loops: Some(Some(true)),
                ..Default::default()
            },
        },
        OptimizeProfile {
            id: "flattenTriggers",
            options: OptimizeOptions {
                flatten_triggers: Some(Some(true)),
                ..Default::default()
            },
        },
        OptimizeProfile {
            id: "splitThreshold",
            options: OptimizeOptions {
                split_threshold: Some(Some(1000.0)),
                ..Default::default()
            },
        },
        OptimizeProfile {
            id: "sortSprites",
            options: OptimizeOptions {
                sort_sprites: Some(Some(true)),
                ..Default::default()
            },
        },
        OptimizeProfile {
            id: "all",
            options: OptimizeOptions {
                remove_redundant: Some(Some(true)),
                deduplicate: Some(Some(true)),
                merge_adjacent: Some(Some(true)),
                deduplicate_sprites: Some(Some(true)),
                remove_invisible_sprites: Some(Some(true)),
                sort_sprites: Some(Some(true)),
                ..Default::default()
            },
        },
    ]
}

fn optimization_profiles(osb: &str) -> String {
    let bytes_before = osb.len();
    let mut json = String::from("[");

    for (index, profile) in optimize_profiles().iter().enumerate() {
        if index > 0 {
            json.push(',');
        }

        let mut result = None;

        let ms = median(|| {
            result = Some(
                Optimize::optimize_osb(OptimizeRequestOptions {
                    text: osb.to_string(),
                    options: profile.options.clone(),
                    export_settings: None,
                })
                .expect("optimize storyboard"),
            );

            Ok(())
        });

        let result = result.expect("optimize result");
        let stats = &result.stats;

        write!(
            json,
            "{{\"id\":\"{}\",\"ms\":{:.1},\"commandsBefore\":{},\"commandsAfter\":{},\"bytesBefore\":{},\"bytesAfter\":{}}}",
            profile.id,
            ms,
            stats.commands_before,
            stats.commands_after,
            bytes_before,
            result.osb.len()
        )
        .unwrap();
    }

    json.push(']');
    json
}

struct IoContextBench {
    write_ms: f64,
    read_ms: f64,
}

fn measure_io_context(
    context: FilesystemContext,
    path: &str,
    osb: &str,
) -> Result<IoContextBench, Box<dyn std::error::Error>> {
    set_filesystem(context);

    let write_ms = median(|| {
        IO::write_string(IoWriteTextOptions::new(path.to_string(), osb.to_string()))?;
        Ok(())
    });

    let read_ms = median(|| {
        let text = IO::read_string(PathOptions::new(path.to_string()))?;

        if text.len() != osb.len() {
            return Err("IO read returned a different length".into());
        }

        Ok(())
    });

    let _ = IO::remove_file(PathOptions::new(path.to_string()));
    Ok(IoContextBench { write_ms, read_ms })
}

fn io_benchmarks(
    osb: &str,
) -> Result<(IoContextBench, IoContextBench), Box<dyn std::error::Error>> {
    let native_path = std::env::temp_dir()
        .join(format!("osbtk-bench-io-{}.osb", std::process::id()))
        .to_string_lossy()
        .into_owned();

    let native = measure_io_context(FilesystemContext::Native, &native_path, osb)?;
    let memory = measure_io_context(FilesystemContext::Memory, "/osbtk-bench-io.osb", osb)?;
    set_filesystem(FilesystemContext::Native);
    Ok((native, memory))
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
        Parsing::parse_osb(TextRequestOptions {
            text: osb.clone(),
            ..Default::default()
        })?;

        Ok(())
    });

    let diagnose_ms = median(|| {
        Diagnostics::diagnose_osb(TextRequestOptions {
            text: osb.clone(),
            ..Default::default()
        })?;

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

    // The export starts from the storyboard model, the way a script that builds
    // or edits a storyboard ends: model -> .osb text -> file. The Angelic Layer
    // scenario can build that model through the pipeline instead of parsing the
    // fixture text.
    let model = if flag_enabled("OSBTK_BENCH_PIPELINE") {
        build_angelic_layer().expect("build the Angelic Layer storyboard")
    } else {
        Parsing::parse_storyboard(osb.clone()).expect("parse")
    };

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

    let video_width = positive_setting("OSBTK_BENCH_VIDEO_WIDTH", 320.0)
        .round()
        .max(1.0) as i32;

    let video_height = positive_setting("OSBTK_BENCH_VIDEO_HEIGHT", 180.0)
        .round()
        .max(1.0) as i32;

    let video_fps = positive_setting("OSBTK_BENCH_VIDEO_FPS", 24.0);
    let video_seconds = positive_setting("OSBTK_BENCH_VIDEO_SECONDS", 0.0);
    let mut preview_ms = 0.0;
    let mut beatmap = None;

    if let Ok(path) = std::env::var("OSBTK_BENCH_BEATMAP") {
        if !path.is_empty() {
            let text = std::fs::read_to_string(&path).expect("OSBTK_BENCH_BEATMAP is readable");

            let parsed = Parsing::parse_osu(TextRequestOptions {
                text,
                ..Default::default()
            })
            .expect("parse beatmap");
            preview_ms = parsed.preview_time.unwrap_or(-1.0).max(0.0);
            beatmap = Some(parsed);
        }
    }

    let video_output =
        std::env::temp_dir().join(format!("osbtk-bench-video-{}.mp4", std::process::id()));

    let options = StoryboardVideoOptions {
        text: osb.clone(),
        resource_dir,
        output: video_output.to_string_lossy().into(),
        width: video_width,
        height: video_height,
        fps: Some(video_fps),
        beatmap,
        end: if video_seconds > 0.0 {
            Some(preview_ms / 1000.0 + video_seconds)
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

    let optimization = if flag_enabled("OSBTK_BENCH_OPTIMIZE") {
        format!(",\"optimization\":{}", optimization_profiles(&osb))
    } else {
        String::new()
    };

    let (io_native, io_memory) = io_benchmarks(&osb).expect("IO context benchmark");

    let io = format!(
        ",\"io\":{{\"native\":{{\"writeMs\":{:.1},\"readMs\":{:.1}}},\"memory\":{{\"writeMs\":{:.1},\"readMs\":{:.1}}}}}",
        io_native.write_ms, io_native.read_ms, io_memory.write_ms, io_memory.read_ms
    );

    println!(
        "BENCH {{\"sdk\":\"rust\",\"versionUs\":{:.2},\"parseOsbMs\":{parse_ms:.1},\"diagnoseOsbMs\":{diagnose_ms:.1},\"optimizeOsbMs\":{optimize_ms:.1},\"exportOsbMs\":{export_ms:.1}{video}{optimization}{io}}}",
        version_ms * 1000.0 / version_calls as f64
    );
}
