// Runtime timeline context: mapset assignment, difficulty selection,
// timeline-hosted scenes and world baking.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example timeline_context

#[path = "../helpers.rs"]
mod helpers;

use helpers::OSU;
use osb_sdk::models::{BakeOptions, Mapset, Node2d, OsbOrigin, Scene, Scene2d as Scene2dModel};

use osb_sdk::osb_client::{
    Layer2dSpriteCreateOptions, Parsing, Scene2d, TextRequestOptions, TimelineContext,
    TimelineContextAddSceneOptions, TimelineContextAssignMapsetOptions,
    TimelineContextCreateOptions, TimelineContextOptions, TimelineContextSelectDifficultyOptions,
    TimelineContextTimeOptions, World2d, WorldAddTimelineOptions, WorldCreateOptions,
    WorldGenerateOptions, WorldTimeOptions,
};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let easy = Parsing::parse_osu(TextRequestOptions {
        text: OSU.replace("Version:Normal", "Version:Easy"),
    })?;

    let hard = Parsing::parse_osu(TextRequestOptions {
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

    // Assign a mapset to the timeline and select the difficulty its queries read.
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

    let scene_client = Scene2d::default();

    let sprite = scene_client
        .get_layer2d("main")?
        .create_sprite(Layer2dSpriteCreateOptions {
            origin: Some(OsbOrigin::Centre),
            name: Some("dot".to_string()),
            ..Layer2dSpriteCreateOptions::new("sb/dot.png".to_string())
        })?;

    let sprite_node = Node2d {
        sprite: sprite.value().sprite.clone(),
        ..Default::default()
    };

    let scene_model = Scene2dModel {
        root: Some(Box::new(Node2d {
            children: Some(vec![sprite_node]),
            ..Default::default()
        })),
        ..Default::default()
    };

    // Timelines host scenes, and worlds host timelines.
    let timeline = TimelineContext::add_scene(TimelineContextAddSceneOptions {
        timeline,
        scene: Scene {
            scene2d: Some(Some(Box::new(scene_model))),
            scene3d: None,
        },
    })?;

    let world = World2d::default().create(WorldCreateOptions {
        name: Some("timeline-world".to_string()),
        ..Default::default()
    })?;

    let world = world.add_timeline(WorldAddTimelineOptions::new(timeline))?;
    let active_timeline = world.active_timeline(WorldTimeOptions { time: Some(1000.0) })?;

    // Generate the world, then reduce the generated commands.
    let baked = world.generate(WorldGenerateOptions {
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
