// Runtime mapset loading, mapset context queries and the Beatmap/ControlPoint
// model surface. Load a mapset folder with `Generator.loadMapset` and pick a
// difficulty by name with `Generator.getBeatmap`; load a single `.osu` file
// only when that one file is wanted.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example beatmaps

#[path = "../helpers.rs"]
mod helpers;

use helpers::{create_temp_root, OSU};
use osb_sdk::io;

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let root = create_temp_root("runtime-beatmaps")?;
    io::write_string(&root.join("map.osu"), OSU)?;
    let mapset_path = root.to_string_lossy().to_string();

    let summary = osb_sdk::osb_client::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            // Load the whole mapset folder, then pick a difficulty by name.
            let mapset = sb.load_mapset(mapset_path)?;
            let beatmap_count = sb.beatmap_count()? as i32;
            let beatmaps = sb.beatmaps()?;
            let selected = sb.select_beatmap("Normal".to_string())?;
            let beatmap = sb.get_beatmap("Normal".to_string())?.into_value();
            let active = sb.beatmap()?.ok_or("no active beatmap after loading")?;

            // Read the beatmap: hit objects, control points, timing points and ticks.
            let hit_objects = sb.hit_objects()?;
            let control_points = sb.control_points()?;
            let timing_points = sb.timing_points()?;
            let timing_ticks = sb.timing_ticks((0.0, 2000.0, 4))?;

            // Timing queries at a time: the active timing point, control point, BPM and beat
            // length.
            let timing_point_at = sb.timing_point_at(1000.0)?;
            let control_point_at = sb.control_point_at(1000.0)?;

            let control_point = beatmap
                .timing_points
                .first()
                .ok_or("beatmap has no control points")?;

            let cp_bpm = control_point.bpm;
            let cp_inherited = !control_point.timing_change;

            let summary = json!({
                "mapset": mapset.beatmaps.iter().map(|beatmap| beatmap.version.clone()).collect::<Vec<_>>(),
                "beatmapCount": beatmap_count,
                "beatmaps": beatmaps.count,
                "selected": selected,
                "title": beatmap.title,
                "active": active.version,
                "hitObjects": hit_objects.hit_objects.len(),
                "controlPoints": control_points.control_points.len(),
                "timingPoints": timing_points.timing_points.len(),
                "timingTicks": timing_ticks.ticks.len(),
                "timingPointAt": timing_point_at.time,
                "controlPointAt": control_point_at.map(|point| point.time),
                "difficulty": {
                    "circleSize": beatmap.circle_size,
                    "overallDifficulty": beatmap.overall_difficulty,
                    "approachRate": beatmap.approach_rate,
                    "hpDrainRate": beatmap.hp_drain_rate,
                },

                "bpmAt": timing_point_at.bpm,
                "beatDurationAt": timing_point_at.beat_duration,
                "cp": control_point.time,
                "cpBpm": cp_bpm,
                "cpInherited": cp_inherited,
                "cpCount": beatmap.timing_points.len(),
            });

            Ok(summary)
        },
    )?;

    println!("{}", serde_json::to_string_pretty(&summary)?);

    io::remove_dir_all(&root)?;
    Ok(())
}
