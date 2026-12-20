// Synthetic beatmap, lyric glyph metrics and particle presets for the pipeline.
// The beatmap supplies the timing point and the hit objects that the follow and
// highlight effects react to; the bitmap sizes match the mapset assets.

use std::collections::HashMap;

use osb_sdk::models::{Color4, OsbEasing, OsbLayer, OsbOrigin, Vector2};

use super::core::{v2, COLOR};

const FOLLOW_WINDOWS: [(f64, f64); 17] = [
    (75431.0, 77022.0),
    (79976.0, 80772.0),
    (82704.0, 84181.0),
    (86795.0, 88045.0),
    (91795.0, 92590.0),
    (92704.0, 93499.0),
    (93613.0, 94408.0),
    (94522.0, 95317.0),
    (95431.0, 96795.0),
    (106340.0, 107135.0),
    (107249.0, 108044.0),
    (108158.0, 108953.0),
    (109067.0, 109862.0),
    (109976.0, 111340.0),
    (262704.0, 284522.0),
    (284522.0, 285885.0),
    (285885.0, 291795.0),
];

const FOLLOW_COUNTS: [i32; 17] = [8, 4, 8, 6, 6, 5, 6, 4, 8, 10, 5, 6, 5, 4, 138, 3, 18];

const HIGHLIGHT_WINDOWS: [(f64, f64); 8] = [
    (233613.0, 236795.0),
    (237249.0, 240431.0),
    (240886.0, 244067.0),
    (244522.0, 247931.0),
    (248158.0, 251340.0),
    (251795.0, 254976.0),
    (255431.0, 258613.0),
    (259067.0, 262476.0),
];

const HIGHLIGHT_ITERATIONS: [i32; 8] = [67, 67, 67, 67, 67, 67, 67, 65];

struct HitLine {
    time: f64,
    line: String,
}

/// Builds the synthetic beatmap: one timing point plus the follow/highlight objects.
pub fn synthetic_beatmap() -> String {
    const BEAT: f64 = 454.545454545455;
    let mut lines: Vec<String> = vec![
        "osu file format v14".to_string(),
        String::new(),
        "[General]".to_string(),
        "AudioFilename: audio.ogg".to_string(),
        "Mode: 0".to_string(),
        "StackLeniency: 0.1".to_string(),
        String::new(),
        "[Metadata]".to_string(),
        "Title:Angelic layer (Kurubukko Remix)".to_string(),
        "Artist:SHIKI".to_string(),
        "Creator:Lince Cosmico".to_string(),
        "Version:Astral Voyager".to_string(),
        "BeatmapSetID:2301567".to_string(),
        String::new(),
        "[Difficulty]".to_string(),
        "CircleSize:4".to_string(),
        "OverallDifficulty:8.4".to_string(),
        "ApproachRate:9".to_string(),
        "SliderMultiplier:1.6".to_string(),
        "SliderTickRate:1".to_string(),
        String::new(),
        "[TimingPoints]".to_string(),
        "482,454.545454545455,4,2,1,30,1,0".to_string(),
        String::new(),
        "[HitObjects]".to_string(),
    ];
    let mut first = true;
    let mut hits: Vec<HitLine> = Vec::new();
    let mut add_hit = |x: f64, y: f64, time: f64, circle: bool, length: f64| {
        let cx = x.round() as i64;
        let cy = y.round() as i64;
        if circle {
            hits.push(HitLine {
                time,
                line: format!("{},{},{},1,0,0:0:0:0:", cx, cy, time.round() as i64),
            });
            return;
        }
        let ex = (x + length).round() as i64;
        hits.push(HitLine {
            time,
            line: format!(
                "{},{},{},2,0,L|{}:{},1,{:.6},0|0,2:0|0,0:0:0:",
                cx,
                cy,
                time.round() as i64,
                ex,
                cy,
                length
            ),
        });
    };
    for (window_index, (start, end)) in FOLLOW_WINDOWS.iter().copied().enumerate() {
        let count = FOLLOW_COUNTS[window_index];
        let span = end - start - 12.0;
        for index in 0..count {
            let time = start + 6.0 + (span * index as f64) / 1.0f64.max(count as f64);
            let x = 80.0 + (((index * 37 + window_index as i32 * 23) % 440) as f64);
            let y = 80.0 + (((index * 29 + window_index as i32 * 17) % 300) as f64);
            add_hit(x, y, time, first, 8.0);
            first = false;
        }
    }
    for (window_index, (start, _end)) in HIGHLIGHT_WINDOWS.iter().copied().enumerate() {
        let iterations = HIGHLIGHT_ITERATIONS[window_index];
        let timestep = BEAT / 16.0;
        let duration = 5.0 + (iterations - 1) as f64 * timestep + timestep / 2.0;
        let pixel_length = (duration * 1.6 * 100.0) / BEAT;
        add_hit(
            120.0 + window_index as f64 * 20.0,
            140.0 + window_index as f64 * 24.0,
            start + 100.0,
            false,
            pixel_length,
        );
    }
    hits.sort_by(|a, b| a.time.partial_cmp(&b.time).unwrap());
    for hit in hits {
        lines.push(hit.line);
    }
    format!("{}\n", lines.join("\n"))
}

pub struct GlyphMetric {
    pub path: String,
    pub advance: f64,
    pub offset_y: f64,
}

pub fn glyph_metrics() -> HashMap<char, GlyphMetric> {
    let entries: [(char, f64, f64); 20] = [
        ('b', 45.0, 16.0),
        ('e', 42.0, 33.0),
        ('a', 39.0, 33.0),
        ('t', 31.0, 20.0),
        ('m', 55.0, 33.0),
        ('p', 45.0, 33.0),
        (':', 15.0, 35.0),
        ('l', 17.0, 16.0),
        ('i', 13.0, 16.0),
        ('n', 44.0, 33.0),
        ('c', 41.0, 33.0),
        ('o', 44.0, 33.0),
        ('s', 37.0, 33.0),
        ('r', 29.0, 33.0),
        ('y', 39.0, 20.0),
        ('d', 45.0, 16.0),
        ('h', 44.0, 16.0),
        ('u', 44.0, 33.0),
        ('z', 37.0, 33.0),
        ('k', 39.0, 16.0),
    ];
    let mut metrics = HashMap::new();
    for (character, advance, offset_y) in entries {
        let hex = format!("{:04x}", character as u32);
        metrics.insert(
            character,
            GlyphMetric {
                path: format!("sb/lyrics/{hex}.png"),
                advance,
                offset_y,
            },
        );
    }
    metrics
}

#[derive(Clone)]
pub struct ParticleOptions {
    pub path: &'static str,
    pub origin: OsbOrigin,
    pub scale: Vector2,
    pub rotation: f64,
    pub color: Color4,
    pub color_variance: f64,
    pub additive: bool,
    pub particle_count: i32,
    pub lifetime: f64,
    pub spawn_origin: Vector2,
    pub spawn_spread: f64,
    pub angle: f64,
    pub cutoff_at_y: f64,
    pub angle_spread: f64,
    pub speed: f64,
    pub easing: OsbEasing,
    pub layer_name: &'static str,
    pub osb_layer: OsbLayer,
    pub varying_speed: bool,
    pub feather: bool,
}

pub fn feather_a() -> ParticleOptions {
    ParticleOptions {
        path: "sb/feather/feather1.png",
        origin: OsbOrigin::Centre,
        scale: v2(0.05, 0.05),
        rotation: 360.0,
        color: COLOR.feather_a,
        color_variance: 0.2,
        additive: true,
        particle_count: 200,
        lifetime: 5000.0,
        spawn_origin: v2(320.0, 200.0),
        spawn_spread: 100.0,
        angle: -20.0,
        cutoff_at_y: 0.0,
        angle_spread: 20.0,
        speed: 50.0,
        easing: OsbEasing::None,
        layer_name: "feathers",
        osb_layer: OsbLayer::Foreground,
        varying_speed: true,
        feather: true,
    }
}

pub fn feather_b() -> ParticleOptions {
    let mut options = feather_a();
    options.color = COLOR.feather_b;
    options.color_variance = 0.6;
    options.angle = -160.0;
    options
}

pub fn slow_options() -> ParticleOptions {
    ParticleOptions {
        path: "sb/p.png",
        origin: OsbOrigin::Centre,
        scale: v2(0.01, 0.01),
        rotation: 0.0,
        color: COLOR.white,
        color_variance: 0.0,
        additive: true,
        particle_count: 150,
        lifetime: 10000.0,
        spawn_origin: v2(320.0, 480.0),
        spawn_spread: 360.0,
        angle: -90.0,
        cutoff_at_y: 300.0,
        angle_spread: 60.0,
        speed: 10.0,
        easing: OsbEasing::None,
        layer_name: "",
        osb_layer: OsbLayer::Background,
        varying_speed: false,
        feather: false,
    }
}

pub fn particle_bottom() -> ParticleOptions {
    let mut options = slow_options();
    options.path = "sb/p.png";
    options.scale = v2(0.005, 0.005);
    options.particle_count = 200;
    options.speed = 50.0;
    options.layer_name = "particles bottom";
    options.osb_layer = OsbLayer::Background;
    options
}

pub fn particle_top() -> ParticleOptions {
    let mut options = particle_bottom();
    options.scale = v2(0.01, 0.01);
    options.particle_count = 100;
    options.layer_name = "particles top";
    options.osb_layer = OsbLayer::Overlay;
    options
}

/// Bitmap dimensions keyed by texture path, as used by particle culling.
pub fn bitmap_size(path: &str) -> (f64, f64) {
    match path {
        "sb/p.png" => (530.0, 534.0),
        "sb/feather/feather1.png" => (365.0, 1021.0),
        "sb/feather/feather2.png" => (137.0, 397.0),
        "sb/feather/feather3.png" => (105.0, 329.0),
        other => panic!("unknown bitmap size for {other}"),
    }
}
