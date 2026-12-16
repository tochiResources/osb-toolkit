// Runtime timeline context: mapset assignment, difficulty selection,
// timeline-hosted scenes and world baking.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example timeline_context

#[path = "../shared/helpers.rs"]
mod helpers;

use helpers::OSU;
use osb_sdk::models::{BakeOptions, Mapset, OsbOrigin, Scene, Scene2d as Scene2dModel};
use osb_sdk::osb_client::{
    Scene2d, Sprite2dCreateOptions, TextRequestOptions, TimelineContext,
    TimelineContextAddSceneOptions, TimelineContextAssignMapsetOptions,
    TimelineContextCreateOptions, TimelineContextSelectDifficultyOptions,
    TimelineContextTimeOptions, TimelineContextOptions, World, WorldAddTimelineOptions,
    WorldCreateOptions, WorldGenerateOptions, WorldTimeOptions,
};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let easy = osb_sdk::osb_client::Parsing::parse_osu(TextRequestOptions {
        text: OSU.replace("Version:Normal", "Version:Easy"),
    })?;
    let hard = osb_sdk::osb_client::Parsing::parse_osu(TextRequestOptions {
        text: OSU
            .replace("Version:Normal", "Version:Hard")
            .replace("0,500,4", "0,400,4"),
    })?;

    let timeline = TimelineContext::create(TimelineContextCreateOptions {
        name: Some("runtime-timeline".to_string()),
        start_time: Some(0.0),
        end_time: Some(4000.0),
        ..Default::default()
    })?;
    let timeline = TimelineContext::assign_mapset(TimelineContextAssignMapsetOptions {
        timeline,
        mapset: Mapset {
            name: "demo-mapset".to_string(),
            beatmaps: Some(vec![easy, hard]),
        },
        select: Some(true),
    })?;
    let timeline = TimelineContext::select_difficulty(TimelineContextSelectDifficultyOptions {
        difficulty: "Hard".to_string(),
        timeline,
        ..Default::default()
    })?;
    let active = TimelineContext::active_beatmap(TimelineContextOptions {
        timeline: timeline.clone(),
    })?;
    let info = TimelineContext::context_info(TimelineContextTimeOptions {
        timeline: timeline.clone(),
        time: Some(1000.0),
    })?;

    let sprite = Scene2d::create_sprite(Sprite2dCreateOptions {
        texture_path: "sb/dot.png".to_string(),
        origin: Some(OsbOrigin::Centre),
        name: Some("dot".to_string()),
        ..Default::default()
    })?;
    let scene = Scene2d::add_child(osb_sdk::osb_client::Scene2dAddChildOptions {
        child: sprite.into(),
        scene: Scene2dModel::default(),
    })?;
    let timeline = TimelineContext::add_scene(TimelineContextAddSceneOptions {
        timeline,
        scene: Scene {
            scene2d: Some(Some(Box::new(scene))),
            scene3d: None,
        },
    })?;

    let world = World::create(WorldCreateOptions {
        name: Some("timeline-world".to_string()),
        ..Default::default()
    })?;
    let world = World::add_timeline(WorldAddTimelineOptions { timeline, world })?;
    let active_timeline = World::active_timeline(WorldTimeOptions {
        world: world.clone(),
        time: Some(1000.0),
    })?;
    let baked = World::generate(WorldGenerateOptions {
        world,
        options: Some(BakeOptions {
            start_time: Some(Some(0.0)),
            end_time: Some(Some(0.0)),
            ..Default::default()
        }),
    })?;

    let summary = json!({
        "timeline": info.name.and_then(|name| name),
        "mapset": info.active_mapset.and_then(|mapset| mapset),
        "difficulty": info.active_difficulty.and_then(|difficulty| difficulty),
        "activeBeatmap": active.beatmap.and_then(|beatmap| beatmap.map(|beatmap| beatmap.version)),
        "bpm": info.bpm.and_then(|bpm| bpm),
        "activeTimeline": {
            "found": active_timeline.found,
            "name": active_timeline.name.and_then(|name| name),
        },
        "sprites": baked.layers.iter().map(|layer| layer.sprites.len()).sum::<usize>(),
    });
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
