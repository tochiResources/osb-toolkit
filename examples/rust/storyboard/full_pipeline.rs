// End-to-end storyboard pipeline: beatmap parsing -> timeline context ->
// scene graph -> world bake -> diagnostics -> optimized `.osb` export ->
// parser round-trip -> host file output.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example full_pipeline

#[path = "../shared/helpers.rs"]
mod helpers;

use helpers::{create_temp_root, OSU};
use osb_sdk::io;
use osb_sdk::models::{
    BakeOptions, ExportSettings, Mapset, Node2d, OptimizeOptions, Scene, Scene2d as Scene2dModel,
};
use osb_sdk::osb_client::{
    Diagnostics, Optimize, OptimizeStoryboardOptions, Parsing, Scene2d,
    Scene2dAddChildrenOptions, Scene2dCreateNodeOptions,
    TimelineContext, TimelineContextAddSceneOptions, TimelineContextAssignMapsetOptions,
    TimelineContextCreateOptions, TimelineContextSelectDifficultyOptions,
    TimelineContextTimeOptions, TimelineContextOptions, World, WorldAddTimelineOptions,
    WorldCreateOptions, WorldGenerateOptions,
};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let easy = Parsing::parse_osu(osb_sdk::osb_client::TextRequestOptions {
        text: OSU.replace("Version:Normal", "Version:Easy"),
    })?;
    let hard = Parsing::parse_osu(osb_sdk::osb_client::TextRequestOptions {
        text: OSU
            .replace("Version:Normal", "Version:Hard")
            .replace("0,500,4", "0,400,4"),
    })?;

    let timeline = TimelineContext::create(TimelineContextCreateOptions {
        name: Some("full-pipeline".to_string()),
        start_time: Some(0.0),
        end_time: Some(1000.0),
        ..Default::default()
    })?;
    let timeline = TimelineContext::assign_mapset(TimelineContextAssignMapsetOptions {
        timeline,
        mapset: Mapset {
            name: "pipeline-mapset".to_string(),
            beatmaps: Some(vec![easy, hard]),
        },
        select: Some(true),
    })?;
    let timeline = TimelineContext::select_difficulty(TimelineContextSelectDifficultyOptions {
        difficulty: "Hard".to_string(),
        timeline,
        ..Default::default()
    })?;
    let active_beatmap = TimelineContext::active_beatmap(TimelineContextOptions {
        timeline: timeline.clone(),
    })?;
    let info = TimelineContext::context_info(TimelineContextTimeOptions {
        timeline: timeline.clone(),
        time: Some(500.0),
    })?;

    let root = Scene2d::create_node(Scene2dCreateNodeOptions {
        layer: Some(osb_sdk::models::OsbLayer::Foreground),
        name: Some("root".to_string()),
    })?;
    let backdrop: Node2d = serde_json::from_value(json!({
        "name": "backdrop",
        "sprite": { "texturePath": "sb/bg.png", "origin": "Centre" },
        "transform": {
            "position": { "keys": [
                { "time": 0, "value": [427, 240] },
                { "time": 1000, "value": [427, 230] }
            ] },
            "scale": { "keys": [
                { "time": 0, "value": [1.05, 1.05] },
                { "time": 1000, "value": [1, 1] }
            ] },
            "opacity": { "keys": [{ "time": 0, "value": [1] }] }
        }
    }))?;
    let title: Node2d = serde_json::from_value(json!({
        "name": "title",
        "sprite": { "texturePath": "sb/title.png", "origin": "Centre" },
        "transform": {
            "position": { "keys": [{ "time": 0, "value": [427, 220] }] },
            "opacity": { "keys": [
                { "time": 0, "value": [0] },
                { "time": 500, "value": [1] }
            ] }
        }
    }))?;
    let scene = Scene2d::add_children(Scene2dAddChildrenOptions {
        children: vec![backdrop.into(), title.into()],
        scene: Scene2dModel {
            root: Some(Box::new(root)),
            ..Default::default()
        },
    })?;
    let timeline = TimelineContext::add_scene(TimelineContextAddSceneOptions {
        timeline,
        scene: Scene {
            scene2d: Some(Some(Box::new(scene))),
            scene3d: None,
        },
    })?;

    let world = World::create(WorldCreateOptions {
        name: Some("pipeline-world".to_string()),
        ..Default::default()
    })?;
    let world = World::add_timeline(WorldAddTimelineOptions { timeline, world })?;
    let storyboard = World::generate(WorldGenerateOptions {
        world,
        options: Some(BakeOptions {
            start_time: Some(Some(0.0)),
            end_time: Some(Some(1000.0)),
            ..Default::default()
        }),
    })?;
    let layers = storyboard.layers.len();
    let sprites = storyboard.layers.iter().map(|layer| layer.sprites.len()).sum::<usize>();
    let report = Diagnostics::diagnose_storyboard(osb_sdk::osb_client::DiagnoseStoryboardOptions {
        storyboard: storyboard.clone(),
    })?;
    let exported = Optimize::optimize_storyboard(OptimizeStoryboardOptions {
        storyboard,
        options: OptimizeOptions::default(),
        export_settings: Some(ExportSettings {
            use_float_for_time: Some(Some(false)),
            number_precision: Some(Some(3)),
            ..Default::default()
        }),
    })?;
    let parsed = Parsing::parse_osb(osb_sdk::osb_client::TextRequestOptions {
        text: exported.osb.clone(),
    })?;

    let root_dir = create_temp_root("full-pipeline")?;
    let output_path = root_dir.join("full-pipeline.osb");
    io::write_string(&output_path, &exported.osb)?;
    let bytes = io::file_size(&output_path)?;
    io::remove_dir_all(&root_dir)?;

    let summary = json!({
        "difficulty": info.active_difficulty.and_then(|difficulty| difficulty),
        "activeBeatmap": active_beatmap.beatmap.and_then(|beatmap| beatmap.map(|beatmap| beatmap.version)),
        "bpm": info.bpm.and_then(|bpm| bpm),
        "layers": layers,
        "sprites": sprites,
        "parsedSprites": parsed.sprite_count,
        "diagnostics": {
            "errors": report.error_count,
            "warnings": report.warning_count,
        },
        "commandsBefore": exported.stats.commands_before,
        "commandsAfter": exported.stats.commands_after,
        "bytes": bytes,
    });
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
