// Runtime beatmap loading, mapset context queries and the Beatmap/ControlPoint
// model surface.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example beatmaps

#[path = "../helpers.rs"]
mod helpers;

use helpers::{attempt, create_temp_root, describe, OSU};
use osb_sdk::io;
use osb_sdk::models::{
    Beatmap, BeatmapsResult, BoolResult, ControlPoint, ControlPointsResult, HitObjectsResult,
    LoadBeatmapResult, ScalarResult, TimingPointsResult, TimingTicksResult,
};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let root = create_temp_root("runtime-beatmaps")?;
    let osu_path = root.join("map.osu");
    io::write_string(&osu_path, OSU)?;
    let osu_text_path = osu_path.to_string_lossy().to_string();
    let summary = osb_sdk::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            let loaded = sb.load_beatmap(OSU)?;
            let loaded_file = attempt("Generator.loadBeatmapFile", || {
                sb.exec::<LoadBeatmapResult>(json!({
                    "op": "Generator.loadBeatmapFile",
                    "path": osu_text_path,
                }))
                .map(|result| result.hit_objects)
                .map_err(|error| error.to_string())
            });
            let beatmap_count = sb
                .exec::<ScalarResult>(json!({ "op": "Generator.beatmapCount" }))?
                .value as i32;
            let beatmaps: BeatmapsResult = sb.exec(json!({ "op": "Generator.beatmaps" }))?;
            let selected = sb
                .exec::<BoolResult>(json!({ "op": "Generator.selectBeatmap", "name": "Normal" }))?
                .value;
            let beatmap: Beatmap =
                sb.exec(json!({ "op": "Generator.getBeatmap", "name": "Normal" }))?;
            let active: Beatmap = sb.beatmap()?.ok_or("no active beatmap after loading")?;
            let hit_objects: HitObjectsResult = sb.exec(json!({ "op": "Generator.hitObjects" }))?;
            let control_points: ControlPointsResult =
                sb.exec(json!({ "op": "Generator.controlPoints" }))?;
            let timing_points: TimingPointsResult =
                sb.exec(json!({ "op": "Generator.timingPoints" }))?;
            let timing_ticks: TimingTicksResult = sb.exec(json!({
                "op": "Generator.timingTicks",
                "startTime": 0.0,
                "endTime": 2000.0,
                "snapDivisor": 4,
            }))?;
            let timing_point_at = sb.timing_point_at(1000.0)?;
            let control_point_at: Option<ControlPoint> = sb.control_point_at(1000.0)?;

            let control_point = beatmap
                .timing_points
                .first()
                .ok_or("beatmap has no control points")?;
            let cp_bpm = control_point.bpm;
            let cp_inherited = !control_point.timing_change;

            let summary = json!({
                "loaded": loaded.hit_objects,
                "loadedFile": describe(&loaded_file),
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
