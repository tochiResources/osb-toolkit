//! The stateful `Runtime` handle and its JSON operations (`osbtk_runtime_exec`):
//! layers/sprites, the command surface, beatmap loading/queries and sprite
//! sampling - the storyboard API from other languages. Responses are serialized
//! from the typed `osb-api` models; requests accept the string enums from the
//! OpenAPI contract and, for compatibility, their legacy numeric ids.

use osb_api::scene_ops::{Scene, SceneCameraValue};
use osb_api::world::{
    ActiveItemResult, GeneratorAssignDifficultyRequest, GeneratorAssignMapsetRequest,
    GeneratorSelectDifficultyRequest, GeneratorSelectMapsetRequest, GeneratorTimelineCreateRequest,
    GeneratorTimelineInfoRequest, GeneratorTimelineSelectRequest, Mapset, OptionalWorldResult,
    SceneListResult, TimelineContext, TimelineContextInfo, World, WorldCreateRequest,
};
use osb_api::{
    AnimationMeta, AudioDurationResult, Beatmap, BeatmapsResult, BitmapInfo, BoolResult,
    CommandKindStats, ControlPoint, ControlPointsResult, FftResult, FrameIndexResult,
    GeneratorContextInfo, GroupDiscardResult, GroupFlushResult, GroupIndexesResult, Handle,
    HitObject, HitObjectsResult, ImportOsbResult, IntResult, LayerHandle, LoadBeatmapResult,
    OkResult, RandomResult, SampleHandle, SampleInfo, SamplesResult, ScalarResult, SeedResult,
    SpriteCommandStats, SpriteCommandsResult, SpriteCountResult, SpriteInfo, SpriteState,
    SpritesResult, Storyboard as ApiStoryboard, StoryboardCommandKind, StoryboardLoop,
    StoryboardTrigger, StringResult, TimeRangeResult, TimingPointsResult, TimingTick,
    TimingTicksResult,
};
use osb_api::{
    OsbLayer as ApiLayer, OsbLoopType as ApiLoopType, OsbOrigin as ApiOrigin,
    ParameterType as ApiParameter,
};
use osb_runtime::context::Context;
use osb_runtime::mapset::{parse_osu, parse_osu_file};
use osb_runtime::math::{Color4, Vec2};
use osb_runtime::storyboarding::{
    CommandType, LayerHandle as RuntimeLayerHandle, OsbLayer, OsbLoopType, OsbOrigin, OsbSprite,
    ParameterType, SpriteHandle, Storyboard,
};
use serde_json::Value;

use crate::json::{apply_easing, easing, enum_field};
use crate::{error_json, to_json};

#[path = "layer_objects.rs"]
mod layer_objects;
use layer_objects::LayerObject;

/// An opaque handle to a live runtime: the effect context (beatmap, audio, RNG)
/// plus the storyboard being built.
pub struct OsbTKRuntime {
    context: Context,
    storyboard: Storyboard,
    transaction_stack: Vec<Storyboard>,
    /// The runtime has at most one world (scenes are plural).
    world: Option<World>,
    /// Scenes created before a world exists are attached when the world is created.
    pending_scenes: Vec<Scene>,
    /// The active timeline index used by generator context queries.
    active_timeline: Option<usize>,
    /// Values created through the generator's scene factories for lookup.
    generator_nodes2d: Vec<osb_api::Node2d>,
    generator_nodes3d: Vec<osb_api::Node3d>,
    /// The 2D objects created on storyboard layers (indexes into `generator_nodes2d`).
    layer_nodes2d: Vec<LayerObject>,
    /// The 3D objects created on storyboard layers (indexes into `generator_nodes3d`).
    layer_nodes3d: Vec<LayerObject>,
    /// The last id given to a stored object.
    next_object_id: u64,
    /// The command sampling baked layer objects use (`Generator.configureSampling*`).
    sampling: osb_api::CommandSampling,
    generator_cameras: Vec<SceneCameraValue>,
}

impl OsbTKRuntime {
    pub fn new(width: f32, height: f32) -> Self {
        OsbTKRuntime {
            context: Context::new(width, height),
            storyboard: Storyboard::new(),
            transaction_stack: Vec::new(),
            world: None,
            pending_scenes: Vec::new(),
            active_timeline: None,
            generator_nodes2d: Vec::new(),
            generator_nodes3d: Vec::new(),
            layer_nodes2d: Vec::new(),
            layer_nodes3d: Vec::new(),
            next_object_id: 0,
            sampling: osb_api::CommandSampling::default(),
            generator_cameras: Vec::new(),
        }
    }

    fn scenes(&self) -> &[Scene] {
        match &self.world {
            Some(world) => &world.scenes,
            None => &self.pending_scenes,
        }
    }

    fn resolve_timeline_index(&self, index: Option<usize>) -> Option<usize> {
        let world = self.world.as_ref()?;
        if let Some(index) = index {
            return (index < world.timelines.len()).then_some(index);
        }
        if let Some(active) = self.active_timeline {
            if active < world.timelines.len() {
                return Some(active);
            }
        }
        (!world.timelines.is_empty()).then_some(0)
    }

    fn sync_timeline_context(&mut self) {
        let timeline = self
            .world
            .as_ref()
            .and_then(|world| {
                let index = self.resolve_timeline_index(None)?;
                world.timelines.get(index)
            })
            .cloned();
        match timeline {
            Some(timeline) => {
                self.context
                    .set_timeline_context(crate::world_ops::runtime_timeline_context(&timeline));
            }
            None => self.context.clear_timeline_context(),
        }
    }

    fn sync_context_beatmaps_from_timeline(&mut self) {
        self.sync_timeline_context();
    }

    fn timeline_info(&self, index: usize, time: Option<f64>) -> TimelineContextInfo {
        self.world
            .as_ref()
            .and_then(|world| world.timelines.get(index))
            .map(|timeline| crate::world_ops::timeline_context_info_at(timeline, time))
            .unwrap_or_default()
    }

    /// Pushes a snapshot of the storyboard so it can be restored on rollback.
    pub fn begin_transaction(&mut self) {
        self.transaction_stack.push(self.storyboard.clone());
    }

    /// Accepts the changes since the matching begin and discards the snapshot.
    pub fn commit_transaction(&mut self) -> bool {
        self.transaction_stack.pop().is_some()
    }

    /// Restores the snapshot from the matching begin.
    pub fn rollback_transaction(&mut self) -> bool {
        match self.transaction_stack.pop() {
            Some(snapshot) => {
                self.storyboard = snapshot;
                true
            }
            None => false,
        }
    }
}

/// Runs a JSON request against a runtime handle.
pub fn runtime_exec(runtime: &mut OsbTKRuntime, request: &str) -> String {
    let value: Value = match serde_json::from_str(request) {
        Ok(value) => value,
        Err(error) => return error_json(&error.to_string()),
    };
    let _filesystem = match crate::exec::request_filesystem(&value) {
        Ok(context) => osb_core::io::with_filesystem(context),
        Err(error) => return error_json(&error),
    };
    let op = value
        .get("op")
        .and_then(Value::as_str)
        .unwrap_or("")
        .to_string();
    let value = match layer_objects::route(runtime, &op, value) {
        layer_objects::Routed::Done(response) => return response,
        layer_objects::Routed::Continue(value) => value,
    };
    match op.as_str() {
        "Generator.importOsb" => import_osb(runtime, &value),
        "Generator.createWorld" => generator_create_world(runtime, &value, None),
        "Generator.createWorld2d" => generator_create_world(
            runtime,
            &value,
            Some(osb_api::scene_ops::DimensionKind::TwoD),
        ),
        "Generator.createWorld3d" => generator_create_world(
            runtime,
            &value,
            Some(osb_api::scene_ops::DimensionKind::ThreeD),
        ),
        "Generator.getLayer2d"
        | "StoryboardObjectGenerator.getLayer2d"
        | "StoryboardObjectScene2d.getLayer2d"
        | "StoryboardObjectScene3d.getLayer2d" => get_axis_layer(runtime, &value, 2),
        "Generator.getLayer3d"
        | "StoryboardObjectGenerator.getLayer3d"
        | "StoryboardObjectScene2d.getLayer3d"
        | "StoryboardObjectScene3d.getLayer3d" => get_axis_layer(runtime, &value, 3),
        "Layer2d.createSprite"
        | "Layer2d.createAnimation"
        | "Layer2d.createLine"
        | "Layer2d.createTriangle"
        | "Layer2d.createMesh"
        | "Layer3d.createSprite"
        | "Layer3d.createAnimation"
        | "Layer3d.createLine"
        | "Layer3d.createLineEx"
        | "Layer3d.createTriangle"
        | "Layer3d.createMesh" => layer_create_object(runtime, &value),
        "Layer2d.createText" | "Layer3d.createText" => layer_create_text(runtime, &value),
        "Layer2d.getSprite"
        | "Layer2d.getAnimation"
        | "Layer2d.getLine"
        | "Layer2d.getTriangle"
        | "Layer2d.getMesh" => layer2d_get_object(runtime, &value),
        "Layer3d.getSprite"
        | "Layer3d.getAnimation"
        | "Layer3d.getLine"
        | "Layer3d.getTriangle"
        | "Layer3d.getMesh" => layer3d_get_object(runtime, &value),
        "Generator.world" => generator_world(runtime),
        "Generator.scenes" => generator_scenes(runtime),
        "Generator.createScene2d" => generator_create_scene2d(runtime, &value),
        "Generator.createScene3d" => generator_create_scene3d(runtime, &value),
        "Generator.createTimeline" => generator_create_timeline(runtime, &value),
        "Generator.selectTimeline" => generator_select_timeline(runtime, &value),
        "Generator.activeTimeline" => generator_active_timeline(runtime, &value),
        "Generator.assignMapset" => generator_assign_mapset(runtime, &value),
        "Generator.assignDifficulty" => generator_assign_difficulty(runtime, &value),
        "Generator.selectMapset" => generator_select_mapset(runtime, &value),
        "Generator.selectDifficulty" => generator_select_difficulty(runtime, &value),
        "Generator.activeContext" => generator_active_context(runtime, &value),
        "Generator.bpmAt" => generator_bpm_at(runtime, &value),
        "Generator.beatDurationAt" => generator_beat_duration_at(runtime, &value),
        "Generator.getLayer" => get_layer(runtime, &value),
        "Generator.getWorld" => generator_get_world(runtime, &value),
        "Generator.getGroup" => generator_get_group(runtime, &value),
        "Generator.getNode" => generator_get_node(runtime, &value),
        "Generator.getNode2d" => generator_get_node2d(runtime, &value),
        "Generator.getNode3d" => generator_get_node3d(runtime, &value),
        "Generator.getObject2d" => generator_get_leaf2d(runtime, &value, &other_op_name(&value)),
        "Generator.getObject3d" => generator_get_leaf3d(runtime, &value, &other_op_name(&value)),
        "Generator.getScene" => generator_get_scene(runtime, &value),
        "Generator.getCamera" => generator_get_camera(runtime, &value),
        "Generator.getCamera2d" => generator_get_camera2d(runtime, &value),
        "Generator.getCamera3d" => generator_get_camera3d(runtime, &value),
        "Generator.generateScene" => crate::scene_ops::generator_generate_scene(&value),
        "Generator.createNode2d" => generator_create_node2d(runtime, &value),
        "Generator.createNode3d" => generator_create_node3d(runtime, &value),
        "Generator.createObject2d" => {
            generator_create_value(runtime, &other_op_name(&value), &value)
        }
        "Generator.createObject3d" => {
            generator_create_value(runtime, &other_op_name(&value), &value)
        }
        "Generator.createBeatmap" | "Generator.createControlPoint" => {
            crate::runtime_object_ops::dispatch(&other_op_name(&value), &value)
                .unwrap_or_else(|| error_json("unsupported generator value factory"))
        }
        "Generator.createCamera2d" => generator_create_camera2d(runtime, &value),
        "Generator.createCamera3d" => generator_create_camera3d(runtime, &value),
        "Generator.createGroup" => generator_create_group(runtime, &value),
        "Generator.generate" => {
            let request: osb_api::GeneratorGenerateRequest =
                match serde_json::from_value(value.clone()) {
                    Ok(request) => request,
                    Err(error) => return error_json(&error.to_string()),
                };
            match layer_objects::output_storyboard(runtime, &request.resolve()) {
                Ok(storyboard) => to_json(&ApiStoryboard::from(storyboard.as_ref())),
                Err(error) => error_json(&error),
            }
        }
        "Generator.applyGenerate" => {
            let request: osb_api::GeneratorGenerateRequest =
                match serde_json::from_value(value.clone()) {
                    Ok(request) => request,
                    Err(error) => return error_json(&error.to_string()),
                };
            match layer_objects::apply_generate(runtime, &request.resolve()) {
                Ok(()) => to_json(&OkResult { ok: true }),
                Err(error) => error_json(&error),
            }
        }
        "Generator.storyboard" => {
            match layer_objects::output_storyboard(runtime, &Default::default()) {
                Ok(storyboard) => to_json(&ApiStoryboard::from(storyboard.as_ref())),
                Err(error) => error_json(&error),
            }
        }
        op if op.starts_with("Generator.configureSampling") || op == "Generator.sampling" => {
            crate::generate::configure(op, &value, &mut runtime.sampling)
                .unwrap_or_else(|| error_json("unknown sampling operation"))
        }
        op if crate::generate::FACTORIES.contains(&op) => crate::generate::create(op, &value)
            .unwrap_or_else(|| error_json("unknown generate factory")),
        "Animation.info" => animation_info(runtime, &value),
        "Animation.stateAt" => animation_state_at(runtime, &value),
        "Animation.frameAt" => animation_frame_at(runtime, &value),
        "Animation.loopDuration" => animation_loop_duration(runtime, &value),
        "Animation.endTime" => animation_end_time(runtime, &value),
        "Animation.texturePathAt" => animation_texture_path_at(runtime, &value),
        "Sample.create" => create_sample(runtime, &value),
        "Sample.info" => sample_info(runtime, &value),
        "Sample.setExclude" => sample_set_exclude(runtime, &value),
        "Sample.configure" => sample_configure(runtime, &value),
        "Sample.writeOsb" => sample_write_osb(runtime, &value),
        "Generator.beginTransaction" => {
            runtime.begin_transaction();
            to_json(&OkResult { ok: true })
        }
        "Generator.createAudio" => to_json(&OkResult { ok: true }),
        "Generator.commitTransaction" => to_json(&BoolResult {
            value: runtime.commit_transaction(),
        }),
        "Generator.rollbackTransaction" => to_json(&BoolResult {
            value: runtime.rollback_transaction(),
        }),
        "Generator.loadBeatmap" => load_beatmap(runtime, &value),
        "Generator.loadBeatmapFile" => load_beatmap_file(runtime, &value),
        "Generator.loadMapset" => load_mapset(runtime, &value),
        "Generator.beatmap" => beatmap(runtime),
        "Generator.beatmaps" => beatmaps(runtime),
        "Generator.beatmapCount" => to_json(&osb_api::ScalarResult {
            value: runtime.context.beatmaps().len() as f64,
        }),
        "Generator.getBeatmap" => get_beatmap(runtime, &value),
        "Generator.selectBeatmap" => select_beatmap(runtime, &value),
        "Generator.hitObjects" => generator_hit_objects(runtime),
        "Generator.controlPoints" => generator_control_points(runtime),
        "Generator.timingPoints" => generator_timing_points(runtime),
        "Generator.timingTicks" => generator_timing_ticks(runtime, &value),
        "Generator.timingPointAt" => timing_point_at(runtime, &value),
        "Generator.controlPointAt" => control_point_at(runtime, &value),
        "Layer.createSprite" => create_sprite(runtime, &value),
        "Layer.sprites" => layer_sprites(runtime, &value),
        "Layer.getSprite" | "Group.getSprite" => layer_get_sprite(runtime, &value, false),
        "Layer.getAnimation" | "Group.getAnimation" => layer_get_sprite(runtime, &value, true),
        "Layer.getSample" | "Group.getSample" => layer_get_sample(runtime, &value),
        "Layer.samples" => layer_samples(runtime, &value),
        "Layer.createAnimation" => create_animation(runtime, &value),
        "Sprite.command" => command(runtime, &value),
        "Sprite.startLoopGroup" => start_loop_group(runtime, &value),
        "Sprite.endGroup" => end_group(runtime, &value),
        "Sprite.startTriggerGroup" => start_trigger_group(runtime, &value),
        "Layer.createSample" => create_sample(runtime, &value),
        "Layer.createGroup" => create_group(runtime, &value),
        "Layer.createText" | "Group.createText" => create_text(runtime, &value),
        "Sprite.switchTexture" => switch_texture(runtime, &value),
        "Layer.reverseDepth" => group_reverse_depth(runtime, &value),
        "Layer.configure" => layer_configure(runtime, &value),
        "Layer.addIndex" => group_add_index(runtime, &value),
        "Layer.indexes" => group_indexes(runtime, &value),
        "Layer.changePosition" => group_change_position(runtime, &value),
        "Layer.moveToTop" => group_move_to_top(runtime, &value),
        "Layer.moveToBottom" => group_move_to_bottom(runtime, &value),
        "Layer.flush" => group_flush(runtime, &value),
        "Layer.discard" => group_discard(runtime, &value),
        "Layer.discardSprite" => group_discard_sprite(runtime, &value),
        "Group.createSprite" => create_sprite(runtime, &value),
        "Group.createAnimation" => create_animation(runtime, &value),
        "Group.createSample" => create_sample(runtime, &value),
        "Group.createGroup" => create_group(runtime, &value),
        "Group.sprites" => layer_sprites(runtime, &value),
        "Group.samples" => layer_samples(runtime, &value),
        "Group.flush" => group_flush(runtime, &value),
        "Group.discard" => group_discard(runtime, &value),
        "Group.discardSprite" => group_discard_sprite(runtime, &value),
        "Group.reverseDepth" => group_reverse_depth(runtime, &value),
        "Group.addIndex" => group_add_index(runtime, &value),
        "Group.indexes" => group_indexes(runtime, &value),
        "Group.changePosition" => group_change_position(runtime, &value),
        "Group.moveToTop" => group_move_to_top(runtime, &value),
        "Group.moveToBottom" => group_move_to_bottom(runtime, &value),
        "Group.command" => group_command(runtime, &value),
        "Group.stateAt" => group_state_at(runtime, &value),
        "Group.commands" => group_commands(runtime, &value),
        "Group.commandStats" => group_command_stats(runtime, &value),
        "Group.clearAllCommands" => group_clear_all_commands(runtime, &value),
        "Group.clearCommands" => group_clear_commands(runtime, &value),
        "Group.isActive" => group_is_active(runtime, &value),
        "Group.inScreenBounds" => group_in_screen_bounds(runtime, &value),
        "Group.timeRange" => group_time_range(runtime, &value),
        "Group.setInitialState" => group_set_initial_state(runtime, &value),
        "Audio.getFft" | "Generator.getFft" => get_fft(runtime, &value),
        "Audio.getFftFrequency" | "Generator.getFftFrequency" => get_fft_frequency(runtime, &value),
        "Generator.audioDuration" => to_json(&AudioDurationResult {
            audio_duration: runtime.context.audio_duration(),
        }),
        "Generator.loadAudio" => generator_load_audio(runtime, &value),
        "Generator.randomInt" => generator_random_int(runtime, &value),
        "Generator.seed" => generator_seed(runtime, &value),
        "Generator.randomSeed" => generator_random_seed(runtime),
        "Generator.contextInfo" => generator_context_info(runtime),
        "Generator.configureContext" => generator_configure_context(runtime, &value),
        "Generator.addDependency" => generator_add_dependency(runtime, &value),
        "Generator.isWatched" => generator_is_watched(runtime, &value),
        "Generator.log" => generator_log(runtime, &value),
        "Generator.setLog" => generator_set_log(runtime, &value),
        "Generator.logText" => generator_log_text(runtime),
        "Generator.getMapsetBitmap" => generator_bitmap(runtime, &value, "mapset"),
        "Generator.getProjectBitmap" => generator_bitmap(runtime, &value, "project"),
        "Generator.getBitmap" => generator_bitmap(runtime, &value, "any"),
        "Generator.readProjectFile" => generator_read_file(runtime, &value, "project"),
        "Generator.readMapsetFile" => generator_read_file(runtime, &value, "mapset"),
        "Sprite.stateAt" => sprite_state_at(runtime, &value),
        "Sprite.info" => sprite_info(runtime, &value),
        "Sprite.commands" => sprite_commands(runtime, &value),
        "Sprite.commandStats" => sprite_command_stats(runtime, &value),
        "Sprite.clearAllCommands" => sprite_clear_all_commands(runtime, &value),
        "Sprite.clearCommands" => sprite_clear_commands(runtime, &value),
        "Sprite.isActive" => sprite_is_active(runtime, &value),
        "Sprite.inScreenBounds" => sprite_in_screen_bounds(runtime, &value),
        "Sprite.timeRange" => sprite_time_range(runtime, &value),
        "Sprite.setInitialState" => sprite_set_initial_state(runtime, &value),
        "Sprite.setName" => sprite_set_name(runtime, &value),
        "Sprite.setExclude" => sprite_set_exclude(runtime, &value),
        "Sprite.configure" => sprite_configure(runtime, &value, false),
        "Animation.configure" => sprite_configure(runtime, &value, true),
        "Sprite.writeOsb" => sprite_write_osb(runtime, &value),
        "Generator.random" => random(runtime, &value),
        "Easing.applyEasing" => apply_easing(&value),
        "Generator.spriteCount" => to_json(&SpriteCountResult {
            sprite_count: layer_objects::output_storyboard(runtime, &Default::default())
                .map(|storyboard| storyboard.sprite_count())
                .unwrap_or_else(|_| runtime.storyboard.sprite_count()),
        }),

        "Audio.audioDuration" => to_json(&AudioDurationResult {
            audio_duration: runtime.context.audio_duration(),
        }),
        other => match crate::exec::exec(request) {
            response if !response.contains("unknown op") => response,
            _ => error_json(&format!("unknown runtime op: {other}")),
        },
    }
}

fn parse_runtime<T: serde::de::DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

fn error_response(message: impl Into<String>) -> String {
    error_json(&message.into())
}

fn generator_create_world(
    runtime: &mut OsbTKRuntime,
    value: &Value,
    kind: Option<osb_api::scene_ops::DimensionKind>,
) -> String {
    if runtime.world.is_some() {
        return error_response("only one world may be created per generator runtime");
    }
    let request: WorldCreateRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let mut world = crate::world_ops::runtime_world_create(request, kind);
    world.scenes.splice(0..0, runtime.pending_scenes.drain(..));
    runtime.world = Some(world.clone());
    runtime.active_timeline = None;
    runtime.sync_timeline_context();
    to_json(&world)
}

fn generator_world(runtime: &OsbTKRuntime) -> String {
    let mut world = runtime.world.clone();
    if let Some(world) = world.as_mut() {
        world.reindex_nodes();
    }
    to_json(&OptionalWorldResult { world })
}

fn generator_scenes(runtime: &OsbTKRuntime) -> String {
    let mut scenes = runtime.scenes().to_vec();
    for scene in &mut scenes {
        scene.reindex_nodes();
    }
    to_json(&SceneListResult {
        count: scenes.len(),
        scenes,
    })
}

fn generator_create_scene2d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SceneCreateRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let mut scene = osb_api::Scene2d {
        name: request.name,
        index: request.index,
        ..Default::default()
    };
    scene.reindex_nodes();
    let wrapped = Scene {
        scene2d: Some(scene.clone()),
        scene3d: None,
    };
    if let Some(world) = &mut runtime.world {
        world.scenes.push(wrapped);
    } else {
        runtime.pending_scenes.push(wrapped);
    }
    to_json(&scene)
}

fn generator_create_scene3d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SceneCreateRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let mut scene = osb_api::Scene3d {
        name: request.name,
        index: request.index,
        ..Default::default()
    };
    scene.reindex_nodes();
    let wrapped = Scene {
        scene2d: None,
        scene3d: Some(scene.clone()),
    };
    if let Some(world) = &mut runtime.world {
        world.scenes.push(wrapped);
    } else {
        runtime.pending_scenes.push(wrapped);
    }
    to_json(&scene)
}

fn resolved_node_layer(runtime: &mut OsbTKRuntime, value: &Value) -> Option<OsbLayer> {
    if let Some(handle) = value
        .get("layerHandle")
        .or_else(|| value.get("layer_handle"))
        .and_then(Value::as_u64)
    {
        if let Some(layer) = runtime
            .storyboard
            .layer_handles()
            .into_iter()
            .find(|(candidate, _)| candidate.0 == handle as usize)
            .map(|(_, layer)| layer.osb_layer())
        {
            return Some(layer);
        }
    }
    if let Some(layer) = enum_field::<ApiLayer>(value, "layer") {
        return Some(layer);
    }
    let name = value.get("layer").and_then(Value::as_str)?;
    let handle = runtime.storyboard.layer_handle_with(name, None);
    runtime
        .storyboard
        .layer_handles()
        .into_iter()
        .find(|(candidate, _)| candidate.0 == handle.0)
        .map(|(_, layer)| layer.osb_layer())
}

fn with_resolved_node_layer(runtime: &mut OsbTKRuntime, value: &Value) -> Value {
    let mut normalized = value.clone();
    if let Some(object) = normalized.as_object_mut() {
        if let Some(layer) = resolved_node_layer(runtime, value) {
            object.insert(
                "layer".to_string(),
                serde_json::to_value(layer).unwrap_or(Value::Null),
            );
        } else if let Some(layer_value) = object.get("layer").cloned() {
            if !layer_value.is_null() && enum_field::<ApiLayer>(value, "layer").is_none() {
                object.remove("layer");
            }
        }
    }
    normalized
}

fn generator_create_node2d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let normalized = with_resolved_node_layer(runtime, value);
    match crate::scene_ops::generator_node2d_value(&normalized) {
        Ok(node) => to_json(&layer_objects::store_value2d(runtime, node)),
        Err(error) => error_response(error),
    }
}

fn generator_create_node3d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let normalized = with_resolved_node_layer(runtime, value);
    match crate::scene_ops::generator_node3d_value(&normalized) {
        Ok(node) => to_json(&layer_objects::store_value3d(runtime, node)),
        Err(error) => error_response(error),
    }
}

fn generator_create_camera2d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    match crate::scene_ops::generator_camera2d_value(value) {
        Ok(camera) => {
            runtime.generator_cameras.push(SceneCameraValue {
                camera2d: Some(camera.clone()),
                camera3d: None,
            });
            to_json(&camera)
        }
        Err(error) => error_response(error),
    }
}

fn generator_create_camera3d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    match crate::scene_ops::generator_camera3d_value(value) {
        Ok(camera) => {
            runtime.generator_cameras.push(SceneCameraValue {
                camera2d: None,
                camera3d: Some(camera.clone()),
            });
            to_json(&camera)
        }
        Err(error) => error_response(error),
    }
}

fn generator_create_timeline(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorTimelineCreateRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let timeline = TimelineContext {
        name: request.name,
        index: request.index,
        ..TimelineContext::default()
    };
    let Some(world) = &mut runtime.world else {
        return error_response("create a world before creating timelines");
    };
    world.timelines.push(timeline.clone());
    let index = world.timelines.len() - 1;
    runtime.active_timeline = Some(index);
    runtime.sync_timeline_context();
    to_json(&timeline)
}

fn generator_select_timeline(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorTimelineSelectRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(world) = &runtime.world else {
        return to_json(&BoolResult { value: false });
    };
    let index = if let Some(name) = request.name.as_deref() {
        world
            .timelines
            .iter()
            .position(|timeline| timeline.name.as_deref() == Some(name))
    } else if let Some(index) = request.index {
        (index < world.timelines.len()).then_some(index)
    } else {
        None
    };
    let Some(index) = index else {
        return to_json(&BoolResult { value: false });
    };
    runtime.active_timeline = Some(index);
    runtime.sync_timeline_context();
    to_json(&BoolResult { value: true })
}

fn generator_active_timeline(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorTimelineInfoRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(world) = &runtime.world else {
        return to_json(&ActiveItemResult {
            kind: "timeline".to_string(),
            ..ActiveItemResult::default()
        });
    };
    // Selection may be limited to a specific timeline index when supplied.
    if let Some(target) = request.timeline {
        let Some(timeline) = world.timelines.get(target) else {
            return to_json(&ActiveItemResult {
                kind: "timeline".to_string(),
                time: request.time,
                ..ActiveItemResult::default()
            });
        };
        let active = crate::world_ops::timeline_commands_active_at(timeline, request.time);
        return to_json(&ActiveItemResult {
            found: active,
            kind: "timeline".to_string(),
            index: timeline.index.or(Some(target as i64)),
            position: Some(target),
            name: timeline.name.clone(),
            dimension: None,
            active_commands: active,
            time: request.time,
        });
    }
    to_json(&crate::world_ops::active_timeline_result(
        world,
        request.time,
    ))
}

fn generator_assign_mapset(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorAssignMapsetRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(index) = runtime.resolve_timeline_index(request.timeline) else {
        return error_response("create a timeline before assigning a mapset");
    };
    let world = runtime.world.as_mut().expect("resolved timeline");
    crate::world_ops::assign_mapset_value(
        &mut world.timelines[index],
        request.mapset,
        request.select.unwrap_or(true),
    );
    if request.select.unwrap_or(true) {
        runtime.active_timeline = Some(index);
    }
    runtime.sync_context_beatmaps_from_timeline();
    to_json(&runtime.timeline_info(index, None))
}

fn generator_assign_difficulty(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorAssignDifficultyRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(index) = runtime.resolve_timeline_index(request.timeline) else {
        return error_response("create a timeline before assigning a difficulty");
    };
    let world = runtime.world.as_mut().expect("resolved timeline");
    crate::world_ops::assign_difficulty_value(
        &mut world.timelines[index],
        request.mapset,
        request.beatmap,
        request.select.unwrap_or(true),
    );
    if request.select.unwrap_or(true) {
        runtime.active_timeline = Some(index);
    }
    runtime.sync_context_beatmaps_from_timeline();
    to_json(&runtime.timeline_info(index, None))
}

fn generator_select_mapset(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorSelectMapsetRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(index) = runtime.resolve_timeline_index(request.timeline) else {
        return to_json(&BoolResult { value: false });
    };
    let world = runtime.world.as_mut().expect("resolved timeline");
    let selected =
        crate::world_ops::select_mapset_value(&mut world.timelines[index], &request.name);
    if selected {
        runtime.active_timeline = Some(index);
        runtime.sync_context_beatmaps_from_timeline();
    }
    to_json(&BoolResult { value: selected })
}

fn generator_select_difficulty(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorSelectDifficultyRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(index) = runtime.resolve_timeline_index(request.timeline) else {
        return to_json(&BoolResult { value: false });
    };
    let world = runtime.world.as_mut().expect("resolved timeline");
    let selected = crate::world_ops::select_difficulty_value(
        &mut world.timelines[index],
        request.mapset.as_deref(),
        &request.difficulty,
    );
    if selected {
        runtime.active_timeline = Some(index);
        runtime.sync_context_beatmaps_from_timeline();
    }
    to_json(&BoolResult { value: selected })
}

fn generator_active_context(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorTimelineInfoRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    match runtime.resolve_timeline_index(request.timeline) {
        Some(index) => to_json(&runtime.timeline_info(index, request.time)),
        None => to_json(&TimelineContextInfo::default()),
    }
}

fn generator_bpm_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::TimeRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    to_json(&ScalarResult {
        value: runtime
            .context
            .beatmap()
            .map(|beatmap| beatmap.bpm_at(request.time))
            .unwrap_or(0.0),
    })
}

fn generator_beat_duration_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::TimeRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    to_json(&ScalarResult {
        value: runtime
            .context
            .beatmap()
            .map(|beatmap| beatmap.beat_duration_at(request.time))
            .unwrap_or(0.0),
    })
}

fn handle(value: &Value) -> Option<SpriteHandle> {
    Some(SpriteHandle {
        layer: value.get("layer")?.as_u64()? as usize,
        sprite: value.get("sprite")?.as_u64()? as usize,
    })
}

fn layer_of(value: &Value) -> Option<RuntimeLayerHandle> {
    Some(RuntimeLayerHandle(value.get("layer")?.as_u64()? as usize))
}

/// A sprite/sample creation target: a group handle or a layer name.
enum LayerTarget {
    Handle(usize),
    Name(String),
}

fn layer_target(value: &Value) -> Option<LayerTarget> {
    if let Some(name) = value
        .get("layer")
        .and_then(Value::as_str)
        .filter(|name| !name.is_empty())
    {
        return Some(LayerTarget::Name(name.to_string()));
    }
    if let Some(id) = value.get("layerHandle").and_then(Value::as_u64) {
        return Some(LayerTarget::Handle(id as usize));
    }
    None
}

fn osb_layer_opt(value: &Value) -> Option<OsbLayer> {
    let field = value.get("osbLayer")?;
    if field.is_null() {
        return None;
    }
    if let Some(layer) = enum_field::<ApiLayer>(value, "osbLayer") {
        return Some(layer);
    }
    Some(match field.as_u64().unwrap_or(0) {
        1 => OsbLayer::Fail,
        2 => OsbLayer::Pass,
        3 => OsbLayer::Foreground,
        4 => OsbLayer::Overlay,
        _ => OsbLayer::Background,
    })
}

fn osb_layer(value: &Value) -> OsbLayer {
    osb_layer_opt(value).unwrap_or(OsbLayer::Background)
}

fn scalar(value: &Value, key: &str) -> f64 {
    value.get(key).and_then(Value::as_f64).unwrap_or(0.0)
}

fn vec2(value: &Value, key: &str) -> Vec2 {
    let point = value.get(key);
    Vec2::new(
        point
            .and_then(|p| p.get("x"))
            .and_then(Value::as_f64)
            .unwrap_or(0.0),
        point
            .and_then(|p| p.get("y"))
            .and_then(Value::as_f64)
            .unwrap_or(0.0),
    )
}

fn color4(value: &Value, key: &str) -> Color4 {
    let color = value.get(key);
    Color4::new(
        color
            .and_then(|c| c.get("r"))
            .and_then(Value::as_f64)
            .unwrap_or(1.0),
        color
            .and_then(|c| c.get("g"))
            .and_then(Value::as_f64)
            .unwrap_or(1.0),
        color
            .and_then(|c| c.get("b"))
            .and_then(Value::as_f64)
            .unwrap_or(1.0),
        color
            .and_then(|c| c.get("a"))
            .and_then(Value::as_f64)
            .unwrap_or(1.0),
    )
}

fn origin(value: &Value) -> OsbOrigin {
    if let Some(origin) = enum_field::<ApiOrigin>(value, "origin") {
        return origin;
    }
    value
        .get("origin")
        .and_then(Value::as_u64)
        .map(|id| id as u8)
        .and_then(OsbOrigin::from_osb_id)
        .unwrap_or(OsbOrigin::Centre)
}

fn loop_type(value: &Value) -> OsbLoopType {
    if let Some(loop_type) = enum_field::<ApiLoopType>(value, "loopType") {
        return loop_type;
    }
    match value.get("loopType").and_then(Value::as_u64).unwrap_or(0) {
        1 => OsbLoopType::LoopForever,
        _ => OsbLoopType::LoopOnce,
    }
}

fn parameter_type(value: &Value) -> ParameterType {
    if let Some(parameter) = enum_field::<ApiParameter>(value, "parameter") {
        return parameter;
    }
    match value.get("parameter").and_then(Value::as_u64).unwrap_or(0) {
        1 => ParameterType::FlipVertical,
        2 => ParameterType::Additive,
        _ => ParameterType::FlipHorizontal,
    }
}

fn import_osb(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator.importOsb requires `path`");
    };
    // Shares the `IO.importOsb` file importer, then replays the parsed layers
    // into the live storyboard.
    let imported = match osb_runtime::storyboarding::import_osb_file(path) {
        Ok(storyboard) => storyboard,
        Err(error) => return error_json(&error.to_string()),
    };
    runtime.storyboard.merge_from(imported);
    to_json(&ImportOsbResult {
        sprite_count: runtime.storyboard.sprite_count(),
    })
}

fn load_beatmap(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("Generator.loadBeatmap requires `text`");
    };
    match parse_osu(text) {
        Ok(beatmap) => {
            let summary = LoadBeatmapResult {
                hit_objects: beatmap.hit_objects.len(),
                timing_points: beatmap.timing_points.len(),
            };
            runtime.context.set_beatmap(beatmap);
            sync_loaded_beatmaps_to_timeline(runtime, "mapset");
            to_json(&summary)
        }
        Err(error) => error_json(&error.to_string()),
    }
}

fn sync_loaded_beatmaps_to_timeline(runtime: &mut OsbTKRuntime, mapset_name: &str) {
    let Some(index) = runtime.resolve_timeline_index(None) else {
        return;
    };
    let beatmaps: Vec<Beatmap> = runtime
        .context
        .loaded_beatmaps()
        .iter()
        .map(Beatmap::from)
        .collect();
    if beatmaps.is_empty() {
        return;
    }
    let Some(world) = &mut runtime.world else {
        return;
    };
    crate::world_ops::assign_mapset_value(
        &mut world.timelines[index],
        Mapset {
            name: mapset_name.to_string(),
            beatmaps,
        },
        true,
    );
    if runtime.active_timeline.is_none() {
        runtime.active_timeline = Some(index);
    }
    runtime.sync_timeline_context();
}

fn beatmap(runtime: &OsbTKRuntime) -> String {
    match runtime.context.beatmap() {
        Some(beatmap) => to_json(&Beatmap::from(beatmap)),
        None => "null".to_string(),
    }
}

fn load_beatmap_file(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator.loadBeatmapFile requires `path`");
    };
    match parse_osu_file(path) {
        Ok(beatmap) => {
            let summary = LoadBeatmapResult {
                hit_objects: beatmap.hit_objects.len(),
                timing_points: beatmap.timing_points.len(),
            };
            runtime.context.set_beatmap(beatmap);
            sync_loaded_beatmaps_to_timeline(runtime, "mapset");
            to_json(&summary)
        }
        Err(error) => error_json(&error.to_string()),
    }
}

fn load_mapset(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator.loadMapset requires `path`");
    };
    let entries = match osb_core::io::read_dir(path) {
        Ok(entries) => entries,
        Err(error) => return error_json(&format!("cannot read mapset directory: {error}")),
    };
    let mut files = Vec::new();
    for entry in entries {
        let is_osu = entry
            .path
            .extension()
            .and_then(|extension| extension.to_str())
            .is_some_and(|extension| extension.eq_ignore_ascii_case("osu"));
        if is_osu && entry.is_file {
            files.push(entry.path);
        }
    }
    files.sort();
    let mut loaded = Vec::new();
    for file in files {
        match parse_osu_file(&file) {
            Ok(beatmap) => loaded.push(beatmap),
            Err(error) => return error_json(&format!("cannot parse {}: {error}", file.display())),
        }
    }
    if loaded.is_empty() {
        return error_json("no .osu files found in the mapset directory");
    }
    runtime.context.set_beatmaps(loaded);
    let mapset_name = std::path::Path::new(path)
        .file_name()
        .and_then(|name| name.to_str())
        .unwrap_or("mapset")
        .to_string();
    sync_loaded_beatmaps_to_timeline(runtime, &mapset_name);
    beatmaps(runtime)
}

fn beatmaps(runtime: &OsbTKRuntime) -> String {
    let beatmaps: Vec<Beatmap> = runtime
        .context
        .beatmaps()
        .iter()
        .map(Beatmap::from)
        .collect();
    to_json(&BeatmapsResult {
        count: beatmaps.len(),
        beatmaps,
    })
}

fn get_beatmap(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(name) = value.get("name").and_then(Value::as_str) else {
        return error_json("Generator.getBeatmap requires `name`");
    };
    match runtime.context.beatmap_named(name) {
        Some(beatmap) => to_json(&Beatmap::from(beatmap)),
        None => "null".to_string(),
    }
}

fn select_beatmap(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(name) = value.get("name").and_then(Value::as_str) else {
        return error_json("Generator.selectBeatmap requires `name`");
    };
    to_json(&BoolResult {
        value: runtime.context.select_beatmap(name),
    })
}

fn generator_hit_objects(runtime: &OsbTKRuntime) -> String {
    let hit_objects: Vec<HitObject> = runtime
        .context
        .beatmap()
        .map(|beatmap| beatmap.hit_objects.iter().map(HitObject::from).collect())
        .unwrap_or_default();
    to_json(&HitObjectsResult { hit_objects })
}

fn generator_control_points(runtime: &OsbTKRuntime) -> String {
    let control_points: Vec<ControlPoint> = runtime
        .context
        .beatmap()
        .map(|beatmap| {
            beatmap
                .control_points()
                .iter()
                .map(ControlPoint::from)
                .collect()
        })
        .unwrap_or_default();
    to_json(&ControlPointsResult { control_points })
}

fn generator_timing_points(runtime: &OsbTKRuntime) -> String {
    let timing_points: Vec<ControlPoint> = runtime
        .context
        .beatmap()
        .map(|beatmap| {
            beatmap
                .red_timing_points()
                .map(ControlPoint::from)
                .collect()
        })
        .unwrap_or_default();
    to_json(&TimingPointsResult { timing_points })
}

fn generator_timing_ticks(runtime: &OsbTKRuntime, value: &Value) -> String {
    let ticks: Vec<TimingTick> = runtime
        .context
        .beatmap()
        .map(|beatmap| {
            beatmap
                .timing_ticks(
                    scalar(value, "startTime"),
                    scalar(value, "endTime"),
                    value
                        .get("snapDivisor")
                        .and_then(Value::as_i64)
                        .unwrap_or(4) as i32,
                )
                .iter()
                .map(TimingTick::from)
                .collect()
        })
        .unwrap_or_default();
    to_json(&TimingTicksResult { ticks })
}

fn timing_point_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(beatmap) = runtime.context.beatmap() else {
        return "null".to_string();
    };
    to_json(&ControlPoint::from(
        &beatmap.timing_point_at_value(scalar(value, "time")),
    ))
}

fn control_point_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(beatmap) = runtime.context.beatmap() else {
        return "null".to_string();
    };
    match beatmap.control_point_at(scalar(value, "time")) {
        Some(point) => to_json(&ControlPoint::from(point)),
        None => "null".to_string(),
    }
}

fn lookup_layer(
    runtime: &mut OsbTKRuntime,
    request: &osb_api::LayerHandleRequest,
) -> Result<usize, String> {
    if let Some(handle) = request.layer_handle {
        return Ok(handle);
    }
    if let Some(index) = request.index {
        let filter = request.osb_layer;
        let matches: Vec<_> = runtime
            .storyboard
            .layer_handles()
            .into_iter()
            .filter(|(_, layer)| filter.is_none_or(|wanted| layer.osb_layer() == wanted))
            .collect();
        if let Some((handle, _)) = matches.get(index) {
            return Ok(handle.0);
        }
        if let Some((handle, _)) = matches.iter().find(|(handle, _)| handle.0 == index) {
            return Ok(handle.0);
        }
        if let Some((handle, _)) = matches.iter().find(|(_, layer)| {
            layer
                .indexes()
                .iter()
                .any(|value| (*value - index as f64).abs() < f64::EPSILON)
        }) {
            return Ok(handle.0);
        }
        return Err("Generator lookup: no layer matches the requested index".to_string());
    }
    let Some(name) = request.name.as_deref() else {
        return Err("Generator lookup requires `name` or `index`".to_string());
    };
    let handle = runtime
        .storyboard
        .layer_handle_with(name, request.osb_layer);
    Ok(handle.0)
}

fn get_layer(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::LayerHandleRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    match lookup_layer(runtime, &request) {
        Ok(handle) => to_json(&LayerHandle { layer: handle }),
        Err(error) => error_response(format!("Generator.getLayer: {error}")),
    }
}

fn generator_get_world(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(world) = &runtime.world else {
        return error_response("Generator.getWorld: no world has been created");
    };
    if let Some(name) = request.name.as_deref() {
        if world.name.as_deref() != Some(name) {
            return error_response("Generator.getWorld: no world matches the requested name");
        }
    }
    if let Some(index) = request.index {
        if index != 0 {
            return error_response("Generator.getWorld: no world matches the requested index");
        }
    }
    to_json(world)
}

fn generator_get_group(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let layers = runtime.storyboard.layer_handles();
    let groups: Vec<_> = layers
        .iter()
        .filter(|(_, layer)| layer.is_group())
        .collect();
    let found = if let Some(index) = request.index {
        groups.get(index).map(|(handle, _)| *handle).or_else(|| {
            layers
                .iter()
                .find(|(handle, layer)| layer.is_group() && handle.0 == index)
                .map(|(handle, _)| *handle)
        })
    } else if let Some(name) = request.name.as_deref() {
        groups
            .iter()
            .find(|(_, layer)| !layer.identifier().is_empty() && layer.identifier() == name)
            .map(|(handle, _)| *handle)
    } else {
        None
    };
    match found {
        Some(handle) => to_json(&LayerHandle { layer: handle.0 }),
        None => error_response("Generator.getGroup: no group matches the requested index or name"),
    }
}

fn object_request(value: &Value) -> Result<osb_api::GeneratorObjectRequest, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

fn collect_node2d<'a>(node: &'a osb_api::Node2d, out: &mut Vec<&'a osb_api::Node2d>) {
    out.push(node);
    for child in &node.children {
        collect_node2d(child, out);
    }
}

fn generator_get_node2d(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let mut nodes: Vec<&osb_api::Node2d> = runtime.generator_nodes2d.iter().collect();
    let mut scene_nodes = Vec::new();
    for scene in runtime.scenes() {
        if let Some(scene2d) = &scene.scene2d {
            collect_node2d(&scene2d.root, &mut scene_nodes);
        }
    }
    nodes.extend(scene_nodes);
    let found = if let Some(index) = request.index {
        nodes.get(index).copied()
    } else if let Some(name) = request.name.as_deref() {
        nodes
            .iter()
            .copied()
            .find(|node| node.name.as_deref() == Some(name))
    } else {
        None
    };
    match found {
        Some(node) => {
            let mut node = node.clone();
            node.reindex_children();
            to_json(&node)
        }
        None => error_response("Generator.getNode2d: no node matches the requested index or name"),
    }
}

fn collect_node3d_all<'a>(node: &'a osb_api::Node3d, out: &mut Vec<&'a osb_api::Node3d>) {
    out.push(node);
    for child in &node.children {
        collect_node3d_all(child, out);
    }
}

fn generator_get_node3d(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let mut nodes: Vec<&osb_api::Node3d> = runtime.generator_nodes3d.iter().collect();
    let mut scene_nodes = Vec::new();
    for scene in runtime.scenes() {
        if let Some(scene3d) = &scene.scene3d {
            for node in &scene3d.nodes {
                collect_node3d_all(node, &mut scene_nodes);
            }
        }
    }
    nodes.extend(scene_nodes);
    let found = if let Some(index) = request.index {
        nodes.get(index).copied()
    } else if let Some(name) = request.name.as_deref() {
        nodes
            .iter()
            .copied()
            .find(|node| node.name.as_deref() == Some(name))
    } else {
        None
    };
    match found {
        Some(node) => {
            let mut node = node.clone();
            node.reindex_children();
            to_json(&node)
        }
        None => error_response("Generator.getNode3d: no node matches the requested index or name"),
    }
}

fn generator_get_node(runtime: &OsbTKRuntime, value: &Value) -> String {
    generator_get_node3d(runtime, value).replacen("getNode3d", "getNode", 1)
}

fn other_op_name(value: &Value) -> String {
    value
        .get("op")
        .and_then(Value::as_str)
        .unwrap_or("")
        .to_string()
}

fn generator_create_value(runtime: &mut OsbTKRuntime, op: &str, value: &Value) -> String {
    let response = match crate::runtime_object_ops::dispatch(op, value) {
        Some(response) => response,
        None => return error_response(format!("unsupported generator value factory: {op}")),
    };
    if response.contains("\"error\"") {
        return response;
    }
    if op.contains("2d") {
        if let Ok(node) = serde_json::from_str::<osb_api::Node2d>(&response) {
            return to_json(&layer_objects::store_value2d(runtime, node));
        }
    } else if let Ok(node) = serde_json::from_str::<osb_api::Node3d>(&response) {
        return to_json(&layer_objects::store_value3d(runtime, node));
    }
    response
}

/// Resolve the storyboard layer a `Layer2d`/`Layer3d` value is bound to.
fn bound_layer(runtime: &OsbTKRuntime, value: &Value) -> Result<(usize, OsbLayer), String> {
    let handle = value
        .get("layer")
        .and_then(|layer| layer.get("layer"))
        .and_then(Value::as_u64)
        .ok_or_else(|| "layer object operations require a bound `layer` value".to_string())?
        as usize;
    runtime
        .storyboard
        .layer_handles()
        .into_iter()
        .find(|(candidate, _)| candidate.0 == handle)
        .map(|(_, layer)| (handle, layer.osb_layer()))
        .ok_or_else(|| format!("unknown storyboard layer handle {handle}"))
}

/// `getLayer2d` / `getLayer3d`: resolve or create a layer and bind it to an axis model.
fn get_axis_layer(runtime: &mut OsbTKRuntime, value: &Value, dimension: u8) -> String {
    let request: osb_api::LayerHandleRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let handle = match lookup_layer(runtime, &request) {
        Ok(handle) => handle,
        Err(error) => return error_response(format!("getLayer{dimension}d: {error}")),
    };
    let Some((name, osb_layer)) = runtime
        .storyboard
        .layer_handles()
        .into_iter()
        .find(|(candidate, _)| candidate.0 == handle)
        .map(|(_, layer)| (layer.identifier().to_string(), layer.osb_layer()))
    else {
        return error_response(format!(
            "getLayer{dimension}d: unknown layer handle {handle}"
        ));
    };
    if dimension == 2 {
        to_json(&osb_api::Layer2d {
            layer: handle,
            name,
            osb_layer,
        })
    } else {
        to_json(&osb_api::Layer3d {
            layer: handle,
            name,
            osb_layer,
        })
    }
}

/// `Layer2d.create*` / `Layer3d.create*`: create an object value whose osu!
/// layer is assigned from the bound layer, and register it on that layer.
fn layer_create_object(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let op = other_op_name(value);
    let (handle, osb_layer) = match bound_layer(runtime, value) {
        Ok(bound) => bound,
        Err(error) => return error_response(format!("{op}: {error}")),
    };
    let response = crate::scene_ops::layer_object_value(&op, value, osb_layer);
    if response.contains("\"error\"") {
        return response;
    }
    if op.starts_with("Layer2d.") {
        match serde_json::from_str::<osb_api::Node2d>(&response) {
            Ok(node) => to_json(&layer_objects::store_layer_object2d(runtime, handle, node)),
            Err(error) => error_response(format!("{op}: {error}")),
        }
    } else {
        match serde_json::from_str::<osb_api::Node3d>(&response) {
            Ok(node) => to_json(&layer_objects::store_layer_object3d(runtime, handle, node)),
            Err(error) => error_response(format!("{op}: {error}")),
        }
    }
}

fn layer_lookup<'a, T>(
    nodes: impl Iterator<Item = &'a T>,
    value: &Value,
    name_of: impl Fn(&T) -> Option<&str>,
) -> Option<&'a T> {
    let index = value.get("index").and_then(Value::as_u64);
    let name = value.get("name").and_then(Value::as_str);
    let mut nodes = nodes;
    if let Some(index) = index {
        nodes.nth(index as usize)
    } else if let Some(name) = name {
        nodes.find(|node| name_of(node) == Some(name))
    } else {
        None
    }
}

/// `Layer2d.get*`: look up a 2D object created on the bound layer.
fn layer2d_get_object(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let op = other_op_name(value);
    let (handle, _) = match bound_layer(runtime, value) {
        Ok(bound) => bound,
        Err(error) => return error_response(format!("{op}: {error}")),
    };
    let wanted = op.rsplit('.').next().unwrap_or("");
    let nodes = runtime
        .layer_nodes2d
        .iter()
        .filter(|object| object.layer == handle)
        .filter_map(|object| runtime.generator_nodes2d.get(object.index))
        .filter(|node| match wanted {
            "getAnimation" => node
                .sprite
                .as_ref()
                .and_then(|sprite| sprite.frames)
                .is_some(),
            "getSprite" => node.sprite.is_some(),
            "getLine" => node.line.is_some(),
            "getTriangle" => node.triangle.is_some(),
            "getMesh" => node.mesh.is_some(),
            _ => true,
        });
    match layer_lookup(nodes, value, |node| node.name.as_deref()) {
        Some(node) => to_json(node),
        None => error_response(format!("{op}: no matching 2D object on this layer")),
    }
}

/// `Layer3d.get*`: look up a 3D object created on the bound layer.
fn layer3d_get_object(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let op = other_op_name(value);
    let (handle, _) = match bound_layer(runtime, value) {
        Ok(bound) => bound,
        Err(error) => return error_response(format!("{op}: {error}")),
    };
    let wanted = op.rsplit('.').next().unwrap_or("");
    let kind = |node: &osb_api::Node3d| {
        node.kind
            .as_ref()
            .map(|kind| format!("{kind:?}").to_lowercase())
            .unwrap_or_default()
    };
    let nodes = runtime
        .layer_nodes3d
        .iter()
        .filter(|object| object.layer == handle)
        .filter_map(|object| runtime.generator_nodes3d.get(object.index))
        .filter(|node| match wanted {
            "getAnimation" => !node.frames.is_empty(),
            "getSprite" => kind(node).contains("sprite"),
            "getLine" => kind(node).contains("line"),
            "getTriangle" => kind(node).contains("triangle"),
            "getMesh" => kind(node).contains("mesh"),
            _ => true,
        });
    match layer_lookup(nodes, value, |node| node.name.as_deref()) {
        Some(node) => to_json(node),
        None => error_response(format!("{op}: no matching 3D object on this layer")),
    }
}

fn generator_get_leaf2d(runtime: &OsbTKRuntime, value: &Value, op: &str) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let wanted = op.rsplit('.').next().unwrap_or("");
    let mut nodes: Vec<&osb_api::Node2d> = runtime.generator_nodes2d.iter().collect();
    let mut scene_nodes = Vec::new();
    for scene in runtime.scenes() {
        if let Some(scene2d) = &scene.scene2d {
            collect_node2d(&scene2d.root, &mut scene_nodes);
        }
    }
    nodes.extend(scene_nodes);
    let matches = |node: &osb_api::Node2d| match wanted {
        "getAnimation2d" => node
            .sprite
            .as_ref()
            .and_then(|sprite| sprite.frames)
            .is_some(),
        "getSprite2d" => node.sprite.is_some(),
        "getLine2d" => node.line.is_some(),
        "getTriangle2d" => node.triangle.is_some(),
        "getMesh2d" => node.mesh.is_some(),
        _ => true,
    };
    let nodes: Vec<_> = nodes.into_iter().filter(|node| matches(node)).collect();
    let found = if let Some(index) = request.index {
        nodes.get(index).copied()
    } else if let Some(name) = request.name.as_deref() {
        nodes
            .iter()
            .copied()
            .find(|node| node.name.as_deref() == Some(name))
    } else {
        None
    };
    match found {
        Some(node) => to_json(node),
        None => error_response(format!("{op}: no matching 2D object")),
    }
}

fn generator_get_leaf3d(runtime: &OsbTKRuntime, value: &Value, op: &str) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let wanted = op.rsplit('.').next().unwrap_or("");
    let mut nodes: Vec<&osb_api::Node3d> = runtime.generator_nodes3d.iter().collect();
    let mut scene_nodes = Vec::new();
    for scene in runtime.scenes() {
        if let Some(scene3d) = &scene.scene3d {
            for node in &scene3d.nodes {
                collect_node3d_all(node, &mut scene_nodes);
            }
        }
    }
    nodes.extend(scene_nodes);
    let kind = |node: &osb_api::Node3d| {
        node.kind
            .as_ref()
            .map(|kind| format!("{kind:?}").to_lowercase())
            .unwrap_or_default()
    };
    let matches = |node: &osb_api::Node3d| match wanted {
        "getAnimation3d" => !node.frames.is_empty(),
        "getSprite3d" => kind(node).contains("sprite"),
        "getLine3d" => kind(node).contains("line"),
        "getTriangle3d" => kind(node).contains("triangle"),
        "getMesh3d" => kind(node).contains("mesh"),
        _ => true,
    };
    let nodes: Vec<_> = nodes.into_iter().filter(|node| matches(node)).collect();
    let found = if let Some(index) = request.index {
        nodes.get(index).copied()
    } else if let Some(name) = request.name.as_deref() {
        nodes
            .iter()
            .copied()
            .find(|node| node.name.as_deref() == Some(name))
    } else {
        None
    };
    match found {
        Some(node) => to_json(node),
        None => error_response(format!("{op}: no matching 3D object")),
    }
}

fn scene_meta(scene: &Scene) -> (Option<i64>, Option<&str>) {
    if let Some(scene2d) = &scene.scene2d {
        (scene2d.index, scene2d.name.as_deref())
    } else if let Some(scene3d) = &scene.scene3d {
        (scene3d.index, scene3d.name.as_deref())
    } else {
        (None, None)
    }
}

fn generator_get_scene(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let scenes = runtime.scenes();
    let found = if let Some(index) = request.index {
        scenes.get(index).or_else(|| {
            scenes
                .iter()
                .find(|scene| scene_meta(scene).0 == Some(index as i64))
        })
    } else if let Some(name) = request.name.as_deref() {
        scenes
            .iter()
            .find(|scene| scene_meta(scene).1 == Some(name))
    } else {
        None
    };
    match found {
        Some(scene) => {
            let mut scene = scene.clone();
            scene.reindex_nodes();
            to_json(&scene)
        }
        None => error_response("Generator.getScene: no scene matches the requested index or name"),
    }
}

fn camera_meta(camera: &SceneCameraValue) -> (Option<i64>, Option<&str>) {
    if let Some(camera2d) = &camera.camera2d {
        (camera2d.index, camera2d.name.as_deref())
    } else if let Some(camera3d) = &camera.camera3d {
        (camera3d.index, camera3d.name.as_deref())
    } else {
        (None, None)
    }
}

fn all_cameras(runtime: &OsbTKRuntime) -> Vec<SceneCameraValue> {
    let mut cameras = runtime.generator_cameras.clone();
    if let Some(world) = &runtime.world {
        cameras.extend(world.cameras.iter().cloned());
    }
    cameras
}

fn match_camera<'a>(
    cameras: &'a [SceneCameraValue],
    request: &osb_api::GeneratorObjectRequest,
) -> Option<&'a SceneCameraValue> {
    if let Some(index) = request.index {
        cameras.get(index).or_else(|| {
            cameras
                .iter()
                .find(|camera| camera_meta(camera).0 == Some(index as i64))
        })
    } else if let Some(name) = request.name.as_deref() {
        cameras
            .iter()
            .find(|camera| camera_meta(camera).1 == Some(name))
    } else {
        None
    }
}

fn generator_get_camera(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let cameras = all_cameras(runtime);
    match match_camera(&cameras, &request) {
        Some(camera) => {
            let mut camera = camera.clone();
            camera.reindex_nodes();
            to_json(&camera)
        }
        None => {
            error_response("Generator.getCamera: no camera matches the requested index or name")
        }
    }
}

fn generator_get_camera2d(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let cameras: Vec<_> = all_cameras(runtime)
        .into_iter()
        .filter(|camera| camera.camera2d.is_some())
        .collect();
    match match_camera(&cameras, &request).and_then(|camera| camera.camera2d.clone()) {
        Some(mut camera) => {
            camera.reindex_nodes();
            to_json(&camera)
        }
        None => error_response(
            "Generator.getCamera2d: no 2D camera matches the requested index or name",
        ),
    }
}

fn generator_get_camera3d(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let cameras: Vec<_> = all_cameras(runtime)
        .into_iter()
        .filter(|camera| camera.camera3d.is_some())
        .collect();
    match match_camera(&cameras, &request).and_then(|camera| camera.camera3d.clone()) {
        Some(mut camera) => {
            camera.reindex_nodes();
            to_json(&camera)
        }
        None => error_response(
            "Generator.getCamera3d: no 3D camera matches the requested index or name",
        ),
    }
}

fn create_sprite(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(target) = layer_target(value) else {
        return error_json("Layer.createSprite requires `layer` or `layerHandle`");
    };
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Layer.createSprite requires `path`");
    };
    let origin = origin(value);
    let with_position = value.get("position").is_some();
    let storyboard = &mut runtime.storyboard;
    let handle = match target {
        LayerTarget::Handle(id) => {
            let group = RuntimeLayerHandle(id);
            if with_position {
                storyboard.create_sprite_at(
                    group,
                    path.to_string(),
                    origin,
                    vec2(value, "position"),
                )
            } else {
                storyboard.create_sprite(group, path.to_string(), origin)
            }
        }
        LayerTarget::Name(name) => {
            if with_position {
                storyboard.create_sprite_at(name, path.to_string(), origin, vec2(value, "position"))
            } else {
                storyboard.create_sprite(name, path.to_string(), origin)
            }
        }
    };
    to_json(&Handle {
        layer: handle.layer,
        sprite: handle.sprite,
    })
}

fn create_animation(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(target) = layer_target(value) else {
        return error_json("Layer.createAnimation requires `layer` or `layerHandle`");
    };
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Layer.createAnimation requires `path`");
    };
    let frames = value.get("frames").and_then(Value::as_i64).unwrap_or(1) as i32;
    let storyboard = &mut runtime.storyboard;
    let handle = match target {
        LayerTarget::Handle(id) => storyboard.create_animation(
            RuntimeLayerHandle(id),
            path.to_string(),
            frames,
            scalar(value, "frameDelay"),
            loop_type(value),
            origin(value),
            vec2(value, "position"),
        ),
        LayerTarget::Name(name) => storyboard.create_animation(
            name,
            path.to_string(),
            frames,
            scalar(value, "frameDelay"),
            loop_type(value),
            origin(value),
            vec2(value, "position"),
        ),
    };
    to_json(&Handle {
        layer: handle.layer,
        sprite: handle.sprite,
    })
}

fn command_value_to_raw(value: &osb_api::CommandValue) -> Value {
    match value {
        osb_api::CommandValue::Scalar(number) => serde_json::json!(number),
        osb_api::CommandValue::Vector2(point) => {
            serde_json::json!({ "x": point.x, "y": point.y })
        }
        osb_api::CommandValue::Color(color) => serde_json::json!({
            "r": color.r,
            "g": color.g,
            "b": color.b,
            "a": color.a
        }),
        osb_api::CommandValue::Parameter(parameter) => match parameter {
            osb_api::ParameterValue::FlipHorizontal(amount)
            | osb_api::ParameterValue::FlipVertical(amount)
            | osb_api::ParameterValue::Additive(amount) => serde_json::json!(amount),
        },
        osb_api::CommandValue::None => Value::Null,
    }
}

fn runtime_command_kind(kind: &str) -> Option<CommandType> {
    match kind {
        "move" => Some(CommandType::Move),
        "moveX" => Some(CommandType::MoveX),
        "moveY" => Some(CommandType::MoveY),
        "scale" => Some(CommandType::Scale),
        "scaleVec" => Some(CommandType::ScaleVec),
        "rotate" => Some(CommandType::Rotate),
        "fade" => Some(CommandType::Fade),
        "color" => Some(CommandType::Color),
        "colorHsb" => Some(CommandType::ColorHsb),
        "anchor" => Some(CommandType::Anchor),
        "flipH" | "flipV" | "additive" | "parameter" => Some(CommandType::Parameter),
        _ => None,
    }
}

fn apply_sprite_command(sprite: &mut OsbSprite, value: &Value) -> Result<(), String> {
    let mut owned = value.clone();
    // Accept typed `CommandValue` payloads in either the current `start`/`end`
    // fields or the legacy `startValue`/`endValue` aliases. Raw scalar/vector/
    // color values from older clients keep working unchanged.
    for raw in ["start", "end"] {
        if let Some(raw_value) = value.get(raw) {
            if let Ok(parsed) = serde_json::from_value::<osb_api::CommandValue>(raw_value.clone()) {
                owned[raw] = command_value_to_raw(&parsed);
            }
        }
    }
    for (typed, raw) in [("startValue", "start"), ("endValue", "end")] {
        if let Some(typed_value) = value.get(typed) {
            if let Ok(parsed) = serde_json::from_value::<osb_api::CommandValue>(typed_value.clone())
            {
                owned[raw] = command_value_to_raw(&parsed);
            }
        }
    }
    // An instant command (`startTime` + start value only) ends where it starts.
    if owned.get("end").is_none_or(Value::is_null) {
        if let Some(start_value) = owned.get("start").cloned() {
            owned["end"] = start_value;
        }
    }
    let value = &owned;
    let start = scalar(value, "startTime");
    let end = value
        .get("endTime")
        .and_then(Value::as_f64)
        .unwrap_or(start);
    let (easing, easing_intensity, cubic_bezier) = crate::json::easing_value(value).to_runtime();
    let kind_name = value.get("kind").and_then(Value::as_str).unwrap_or("");
    match kind_name {
        "move" => {
            sprite.move_(start, end, vec2(value, "start"), vec2(value, "end"), easing);
        }
        "moveX" => {
            sprite.move_x(
                start,
                end,
                scalar(value, "start"),
                scalar(value, "end"),
                easing,
            );
        }
        "moveY" => {
            sprite.move_y(
                start,
                end,
                scalar(value, "start"),
                scalar(value, "end"),
                easing,
            );
        }
        "scale" => {
            sprite.scale(
                start,
                end,
                scalar(value, "start"),
                scalar(value, "end"),
                easing,
            );
        }
        "scaleVec" => {
            sprite.scale_vec(start, end, vec2(value, "start"), vec2(value, "end"), easing);
        }
        "rotate" => {
            sprite.rotate(
                start,
                end,
                scalar(value, "start"),
                scalar(value, "end"),
                easing,
            );
        }
        "fade" => {
            sprite.fade(
                start,
                end,
                scalar(value, "start"),
                scalar(value, "end"),
                easing,
            );
        }
        "color" => {
            sprite.color(
                start,
                end,
                color4(value, "start"),
                color4(value, "end"),
                easing,
            );
        }
        "colorHsb" => {
            sprite.color_hsb(
                start,
                end,
                color4(value, "start"),
                color4(value, "end"),
                easing,
            );
        }
        "anchor" => {
            sprite.anchor(start, end, vec2(value, "start"), vec2(value, "end"), easing);
        }
        "flipH" | "flipV" | "additive" | "parameter" => {
            let parameter = match kind_name {
                "flipH" => ParameterType::FlipHorizontal,
                "flipV" => ParameterType::FlipVertical,
                "additive" => ParameterType::Additive,
                _ => parameter_type(value),
            };
            sprite.parameter(
                start,
                end,
                parameter,
                scalar(value, "start"),
                scalar(value, "end"),
                easing,
            );
        }
        other => return Err(format!("unknown command: {other}")),
    }
    if let Some(kind) = runtime_command_kind(kind_name) {
        if let Some(cubic) = cubic_bezier {
            sprite.set_last_cubic_bezier(kind, Some(cubic));
        } else if (easing_intensity - 1.0).abs() > f64::EPSILON {
            sprite.set_last_easing_intensity(kind, easing_intensity);
        }
    }
    Ok(())
}

fn command(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.command requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.sprite_mut(handle);
    match apply_sprite_command(sprite, value) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error),
    }
}

fn group_command(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Group.command requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group_mut(handle).transform_mut() else {
        return error_json("Group.command: handle is not a group");
    };
    match apply_sprite_command(transform, value) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error),
    }
}

fn start_loop_group(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.startLoopGroup requires `layer`/`sprite`");
    };
    runtime
        .storyboard
        .start_loop_group(handle, scalar(value, "startTime"), scalar(value, "count"));
    to_json(&OkResult { ok: true })
}

fn end_group(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.endGroup requires `layer`/`sprite`");
    };
    runtime.storyboard.end_group(handle);
    to_json(&OkResult { ok: true })
}

fn start_trigger_group(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.startTriggerGroup requires `layer`/`sprite`");
    };
    let name = value.get("name").and_then(Value::as_str).unwrap_or("");
    runtime.storyboard.start_trigger_group(
        handle,
        name.to_string(),
        scalar(value, "startTime"),
        scalar(value, "endTime"),
        value.get("group").and_then(Value::as_i64).unwrap_or(0) as i32,
    );
    to_json(&OkResult { ok: true })
}

fn create_sample(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(target) = layer_target(value) else {
        return error_json("Layer.createSample requires `layer` or `layerHandle`");
    };
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Layer.createSample requires `path`");
    };
    let volume = value.get("volume").and_then(Value::as_f64).unwrap_or(100.0);
    let time = scalar(value, "time");
    let handle = match target {
        LayerTarget::Handle(id) => {
            runtime
                .storyboard
                .create_sample(RuntimeLayerHandle(id), path.to_string(), time, volume)
        }
        LayerTarget::Name(name) => {
            runtime
                .storyboard
                .create_sample(name, path.to_string(), time, volume)
        }
    };
    to_json(&SampleHandle {
        layer: handle.layer,
        sample: handle.sample,
    })
}

fn layer_sprites(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.sprites requires `layer`");
    };
    let sprites: Vec<SpriteInfo> = runtime
        .storyboard
        .group(handle)
        .sprites()
        .iter()
        .enumerate()
        .map(|(index, sprite)| sprite_info_value(handle.0, index, sprite))
        .collect();
    to_json(&SpritesResult { sprites })
}

/// `Layer.getSprite` / `Layer.getAnimation`: the `index`-th sprite (or
/// animation) on a layer or group.
fn layer_get_sprite(runtime: &OsbTKRuntime, value: &Value, animation: bool) -> String {
    let op = other_op_name(value);
    let Some(handle) = layer_of(value) else {
        return error_json(&format!("{op} requires `layer`"));
    };
    let index = value.get("index").and_then(Value::as_u64).unwrap_or(0) as usize;
    let found = runtime
        .storyboard
        .group(handle)
        .sprites()
        .iter()
        .enumerate()
        .filter(|(_, sprite)| sprite.animation.is_some() == animation)
        .nth(index)
        .map(|(sprite, _)| sprite);
    match found {
        Some(sprite) => to_json(&Handle {
            layer: handle.0,
            sprite,
        }),
        None => error_json(&format!(
            "{op}: no {} at index {index}",
            if animation { "animation" } else { "sprite" }
        )),
    }
}

/// `Layer.getSample`: the `index`-th sample on a layer or group.
fn layer_get_sample(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("getSample requires `layer`");
    };
    let index = value.get("index").and_then(Value::as_u64).unwrap_or(0) as usize;
    if index >= runtime.storyboard.group(handle).samples().len() {
        return error_json(&format!("getSample: no sample at index {index}"));
    }
    to_json(&SampleHandle {
        layer: handle.0,
        sample: index,
    })
}

fn layer_samples(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.samples requires `layer`");
    };
    let samples: Vec<SampleInfo> = runtime
        .storyboard
        .group(handle)
        .samples()
        .iter()
        .enumerate()
        .map(|(index, sample)| SampleInfo {
            layer: handle.0,
            sample: index,
            in_point: sample.in_point.unwrap_or(sample.time),
            out_point: sample.out_point.unwrap_or(sample.time),
            base: osb_api::StoryboardSample {
                path: sample.path.clone(),
                time: sample.time,
                volume: sample.volume,
                exclude: sample.exclude,
            },
        })
        .collect();
    to_json(&SamplesResult { samples })
}

fn sample_handle(value: &Value) -> Option<osb_runtime::storyboarding::SampleHandle> {
    Some(osb_runtime::storyboarding::SampleHandle {
        layer: value.get("layer")?.as_u64()? as usize,
        sample: value.get("sample")?.as_u64()? as usize,
    })
}

fn sample_info(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = sample_handle(value) else {
        return error_json("Sample.info requires `layer`/`sample`");
    };
    let Some(sample) = runtime.storyboard.sample(handle) else {
        return error_json("Sample.info: unknown sample handle");
    };
    to_json(&SampleInfo {
        layer: handle.layer,
        sample: handle.sample,
        in_point: sample.in_point.unwrap_or(sample.time),
        out_point: sample.out_point.unwrap_or(sample.time),
        base: osb_api::StoryboardSample {
            path: sample.path.clone(),
            time: sample.time,
            volume: sample.volume,
            exclude: sample.exclude,
        },
    })
}

fn sample_set_exclude(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = sample_handle(value) else {
        return error_json("Sample.setExclude requires `layer`/`sample`");
    };
    let Some(exclude) = value.get("exclude").and_then(Value::as_bool) else {
        return error_json("Sample.setExclude requires `exclude`");
    };
    let Some(sample) = runtime.storyboard.sample_mut(handle) else {
        return error_json("Sample.setExclude: unknown sample handle");
    };
    sample.exclude = exclude;
    to_json(&OkResult { ok: true })
}

fn sprite_write_osb(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteWriteOsbRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.writeOsb requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.resolve_sprite(handle);
    let layer = runtime
        .storyboard
        .group(RuntimeLayerHandle(handle.layer))
        .osb_layer()
        .name();
    let settings = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    to_json(&StringResult {
        value: osb_runtime::optimize::export_sprite_osb(layer, &sprite, &settings),
    })
}

fn sample_write_osb(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SampleWriteOsbRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = sample_handle(value) else {
        return error_json("Sample.writeOsb requires `layer`/`sample`");
    };
    let Some(sample) = runtime.storyboard.sample(handle) else {
        return error_json("Sample.writeOsb: unknown sample handle");
    };
    let layer = runtime
        .storyboard
        .group(RuntimeLayerHandle(handle.layer))
        .osb_layer()
        .name();
    let settings = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    to_json(&StringResult {
        value: osb_runtime::optimize::export_sample_osb(layer, sample, &settings),
    })
}

fn generator_create_group(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    if let Some(parent) = value
        .get("parent")
        .and_then(|parent| parent.get("layer"))
        .and_then(Value::as_u64)
    {
        let handle = runtime
            .storyboard
            .create_group(RuntimeLayerHandle(parent as usize));
        return to_json(&LayerHandle { layer: handle.0 });
    }
    let request: osb_api::LayerHandleRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let parent = match lookup_layer(runtime, &request) {
        Ok(handle) => handle,
        Err(error) => return error_response(error),
    };
    let handle = runtime.storyboard.create_group(RuntimeLayerHandle(parent));
    to_json(&LayerHandle { layer: handle.0 })
}

fn create_group(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(parent) = layer_of(value) else {
        return error_json("Layer.createGroup requires `layer`");
    };
    let handle = runtime.storyboard.create_group(parent);
    to_json(&LayerHandle { layer: handle.0 })
}

/// Render a text's units into `<mapset>/<directory>` and place them relative to
/// `anchor`: each unit's mapset-relative texture and its offset in pixels.
fn place_text_units(
    runtime: &OsbTKRuntime,
    text: &str,
    unit: osb_api::TextUnit,
    style: &osb_api::TextStyle,
    directory: &str,
    anchor: OsbOrigin,
) -> Result<Vec<crate::scene_ops::TextUnitPlacement>, String> {
    let directory = directory.trim_matches(['/', '\\']).replace('\\', "/");
    let mapset = runtime.context.mapset_path();
    let absolute = if mapset.is_empty() {
        std::path::PathBuf::from(&directory)
    } else {
        std::path::Path::new(&mapset).join(&directory)
    };
    let units = osb_api::TextUnitsRequest {
        text: text.to_string(),
        directory: absolute.to_string_lossy().to_string(),
        unit,
        style: style.clone(),
        prefix: "text-".to_string(),
        cache: true,
        cleanup: false,
    };
    let rendered = osb_image_gen::text::render_units(&units).map_err(|error| error.to_string())?;
    let (width, height) = (rendered.metrics.width, rendered.metrics.height);
    let (ax, ay) = match anchor {
        OsbOrigin::TopLeft => (0.0, 0.0),
        OsbOrigin::TopCentre => (width / 2.0, 0.0),
        OsbOrigin::TopRight => (width, 0.0),
        OsbOrigin::CentreLeft => (0.0, height / 2.0),
        OsbOrigin::Centre => (width / 2.0, height / 2.0),
        OsbOrigin::CentreRight => (width, height / 2.0),
        OsbOrigin::BottomLeft => (0.0, height),
        OsbOrigin::BottomCentre => (width / 2.0, height),
        OsbOrigin::BottomRight => (width, height),
    };
    Ok(rendered
        .units
        .into_iter()
        .map(|unit| {
            let file = std::path::Path::new(&unit.path)
                .file_name()
                .map(|name| name.to_string_lossy().to_string())
                .unwrap_or_default();
            crate::scene_ops::TextUnitPlacement {
                path: if directory.is_empty() {
                    file
                } else {
                    format!("{directory}/{file}")
                },
                offset: (unit.center.x - ax, unit.center.y - ay),
            }
        })
        .collect())
}

/// `Layer.createText` / `Group.createText`: render the text's units into the
/// mapset and place one centred sprite per unit inside a new group.
fn create_text(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::LayerTextCreateRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let units = match place_text_units(
        runtime,
        &request.text,
        request.unit,
        &request.style,
        &request.directory,
        request.anchor,
    ) {
        Ok(units) => units,
        Err(error) => return error_response(format!("createText: {error}")),
    };
    let group = runtime
        .storyboard
        .create_group(RuntimeLayerHandle(request.layer));
    if let Some(transform) = runtime.storyboard.group_mut(group).transform_mut() {
        transform.initial_position = Vec2::new(request.position.x, request.position.y);
    }
    for unit in units {
        let offset = Vec2::new(unit.offset.0, unit.offset.1);
        runtime
            .storyboard
            .create_sprite_at(group, unit.path, OsbOrigin::Centre, offset);
    }
    // The units are the group's sprites, in reading order (`Group.getSprite(index)`).
    to_json(&LayerHandle { layer: group.0 })
}

/// `Layer2d.createText` / `Layer3d.createText`: render the text's units and create a
/// node on the layer holding one sprite child per unit (`getChild(index)`).
fn layer_create_text(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let op = other_op_name(value);
    let (handle, osb_layer) = match bound_layer(runtime, value) {
        Ok(bound) => bound,
        Err(error) => return error_response(format!("{op}: {error}")),
    };
    if op == "Layer2d.createText" {
        let request: osb_api::Layer2dTextCreateRequest = match parse_runtime(value) {
            Ok(request) => request,
            Err(error) => return error_response(error),
        };
        let units = match place_text_units(
            runtime,
            &request.text,
            request.unit,
            &request.style,
            &request.directory,
            request.anchor,
        ) {
            Ok(units) => units,
            Err(error) => return error_response(format!("{op}: {error}")),
        };
        let mut node = crate::scene_ops::text_node2d(
            request.name,
            (request.position.x, request.position.y),
            &units,
        );
        node.layer = Some(osb_layer);
        to_json(&layer_objects::store_layer_object2d(runtime, handle, node))
    } else {
        let request: osb_api::Layer3dTextCreateRequest = match parse_runtime(value) {
            Ok(request) => request,
            Err(error) => return error_response(error),
        };
        let units = match place_text_units(
            runtime,
            &request.text,
            request.unit,
            &request.style,
            &request.directory,
            request.anchor,
        ) {
            Ok(units) => units,
            Err(error) => return error_response(format!("{op}: {error}")),
        };
        let mut node = crate::scene_ops::text_node3d(
            request.name,
            [request.position.x, request.position.y, request.position.z],
            &units,
        );
        node.layer = Some(osb_layer);
        to_json(&layer_objects::store_layer_object3d(runtime, handle, node))
    }
}

/// `Sprite.switchTexture`: hard-cut the sprite over to a new sprite with another texture.
fn switch_texture(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::request::SpriteSwitchTextureRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let handle = SpriteHandle {
        layer: request.layer,
        sprite: request.sprite,
    };
    let next = runtime.storyboard.sprite_mut(handle).switch_texture(
        request.time,
        request.overlap,
        request.texture_path,
    );
    let layer = runtime
        .storyboard
        .group_mut(RuntimeLayerHandle(request.layer));
    let sprite = layer.sprites().len();
    layer.add_sprite(next);
    to_json(&osb_api::Handle {
        layer: request.layer,
        sprite,
    })
}

fn group_reverse_depth(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.reverseDepth requires `layer`");
    };
    let flag = value.get("value").and_then(Value::as_bool).unwrap_or(false);
    runtime.storyboard.group_mut(handle).set_reverse_depth(flag);
    to_json(&OkResult { ok: true })
}

fn group_add_index(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.addIndex requires `layer`");
    };
    runtime
        .storyboard
        .group_mut(handle)
        .add_index(scalar(value, "index"));
    to_json(&OkResult { ok: true })
}

fn group_indexes(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.indexes requires `layer`");
    };
    let group = runtime.storyboard.group(handle);
    to_json(&GroupIndexesResult {
        indexes: group.indexes().to_vec(),
        lowest: group.lowest_index(),
        highest: group.highest_index(),
    })
}

fn group_change_position(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.changePosition requires `layer`");
    };
    runtime.storyboard.change_position(handle, osb_layer(value));
    to_json(&OkResult { ok: true })
}

fn group_move_to_top(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.moveToTop requires `layer`");
    };
    runtime.storyboard.move_to_top(handle);
    to_json(&OkResult { ok: true })
}

fn group_move_to_bottom(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.moveToBottom requires `layer`");
    };
    runtime.storyboard.move_to_bottom(handle);
    to_json(&OkResult { ok: true })
}

fn group_flush(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.flush requires `layer`");
    };
    let removed = runtime.storyboard.flush(handle);
    to_json(&GroupFlushResult { removed })
}

fn group_discard(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.discard requires `layer`");
    };
    let layer_count = runtime.storyboard.discard(handle);
    to_json(&GroupDiscardResult { layer_count })
}

fn group_discard_sprite(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Layer.discardSprite requires `layer`/`sprite`");
    };
    let value = runtime.storyboard.discard_sprite(handle);
    to_json(&BoolResult { value })
}

fn get_fft(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let magnitudes = value
        .get("magnitudes")
        .and_then(Value::as_u64)
        .unwrap_or(64) as usize;
    let timing = scalar(value, "time");
    let easing = easing(value);
    let cutoff = value.get("cutoff").and_then(Value::as_f64).unwrap_or(0.0);
    let path = value.get("path").and_then(Value::as_str);
    let frequency_cutoff = value.get("frequencyCutoff").and_then(Value::as_f64);
    let split_channels = value.get("splitChannels").and_then(Value::as_bool);
    let stretch = value.get("stretch").and_then(Value::as_f64);
    let floating_point_values = value
        .get("floatingPointValues")
        .and_then(Value::as_u64)
        .map(|count| count as usize);
    let length_multiplier = value
        .get("lengthMultiplier")
        .and_then(Value::as_u64)
        .map(|count| count as usize);
    let advanced = path.is_some()
        || frequency_cutoff.is_some()
        || split_channels.is_some()
        || stretch.is_some()
        || floating_point_values.is_some()
        || length_multiplier.is_some();
    let magnitudes = if advanced {
        runtime.context.get_fft_advanced(
            timing,
            magnitudes as f64,
            path,
            easing,
            frequency_cutoff.unwrap_or(0.0),
            split_channels.unwrap_or(false),
            stretch.unwrap_or(1.0),
            floating_point_values.unwrap_or(1024),
            length_multiplier.unwrap_or(10),
        )
    } else {
        runtime
            .context
            .get_fft(timing, magnitudes as f64, path, easing, cutoff)
    };
    to_json(&FftResult { magnitudes })
}

fn get_fft_frequency(runtime: &OsbTKRuntime, value: &Value) -> String {
    let path = value.get("path").and_then(Value::as_str);
    let custom = value
        .get("customFrequency")
        .and_then(Value::as_f64)
        .unwrap_or(0.0);
    to_json(&ScalarResult {
        value: runtime.context.fft_frequency(path, custom),
    })
}

fn generator_load_audio(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator.loadAudio requires `path`");
    };
    match osb_runtime::audio::AudioBuffer::from_wav_file(path) {
        Ok(audio) => {
            let duration = audio.duration() * 1000.0;
            runtime.context.set_audio(audio);
            to_json(&AudioDurationResult {
                audio_duration: duration,
            })
        }
        Err(error) => error_json(&error.to_string()),
    }
}

fn generator_random_int(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let min = value.get("min").and_then(Value::as_i64).unwrap_or(0);
    let max = value.get("max").and_then(Value::as_i64).unwrap_or(0);
    to_json(&IntResult {
        value: runtime.context.random_int(min, max),
    })
}

fn generator_seed(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(seed) = value.get("seed").and_then(Value::as_i64) else {
        return error_json("Generator.seed requires `seed`");
    };
    runtime.context.seed(seed as u64);
    to_json(&SeedResult { seed })
}

fn generator_random_seed(runtime: &OsbTKRuntime) -> String {
    to_json(&SeedResult {
        seed: runtime.context.current_seed() as i64,
    })
}

fn context_info(runtime: &OsbTKRuntime) -> GeneratorContextInfo {
    let mapset_path = runtime.context.mapset_path();
    GeneratorContextInfo {
        name: runtime.context.script_name().to_string(),
        base_name: runtime.context.base_name().to_string(),
        project_path: runtime.context.project_path(),
        asset_path: mapset_path.clone(),
        mapset_path,
        storyboard_folder: runtime.context.storyboard_folder().to_string(),
        multithreaded: runtime.context.is_multithreaded(),
        random_seed: runtime.context.current_seed() as i64,
        audio_duration: runtime.context.audio_duration(),
        audio_sample_rate: runtime.context.audio_sample_rate(),
        dependencies: runtime.context.dependencies().to_vec(),
        log: runtime.context.log().to_string(),
    }
}

fn generator_context_info(runtime: &OsbTKRuntime) -> String {
    to_json(&context_info(runtime))
}

fn generator_configure_context(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::GeneratorContextRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    if let Some(project_path) = request.project_path {
        runtime.context.set_project_root(project_path);
    }
    if let Some(mapset_path) = request.mapset_path {
        runtime.context.set_asset_root(mapset_path);
    }
    if let Some(folder) = request.storyboard_folder {
        runtime.context.set_storyboard_folder(folder);
    }
    if let Some(name) = request.name {
        runtime
            .context
            .set_script_info(name, request.base_name.clone().unwrap_or_default());
    } else if let Some(base_name) = request.base_name {
        let name = runtime.context.script_name().to_string();
        runtime.context.set_script_info(name, base_name);
    }
    if let Some(multithreaded) = request.multithreaded {
        runtime.context.set_multithreaded(multithreaded);
    }
    if let Some(seed) = request.random_seed {
        runtime.context.seed(seed as u64);
    }
    if request.width.is_some() || request.height.is_some() {
        let width = request.width.unwrap_or(runtime.context.resolution.x) as f32;
        let height = request.height.unwrap_or(runtime.context.resolution.y) as f32;
        runtime.context.set_resolution(width, height);
    }
    to_json(&context_info(runtime))
}

fn generator_add_dependency(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator.addDependency requires `path`");
    };
    runtime.context.add_dependency(path);
    to_json(&OkResult { ok: true })
}

fn generator_is_watched(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator.isWatched requires `path`");
    };
    to_json(&BoolResult {
        value: runtime.context.is_watched(path),
    })
}

fn generator_log(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(message) = value.get("text").and_then(Value::as_str) else {
        return error_json("Generator.log requires `text`");
    };
    runtime.context.append_log(message);
    to_json(&OkResult { ok: true })
}

fn generator_set_log(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(message) = value.get("text").and_then(Value::as_str) else {
        return error_json("Generator.setLog requires `text`");
    };
    runtime.context.set_log(message);
    to_json(&OkResult { ok: true })
}

fn generator_log_text(runtime: &OsbTKRuntime) -> String {
    to_json(&StringResult {
        value: runtime.context.log().to_string(),
    })
}

fn generator_bitmap(runtime: &OsbTKRuntime, value: &Value, source: &str) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator bitmap lookup requires `path`");
    };
    let bitmap = match source {
        "mapset" => runtime.context.get_mapset_bitmap(path),
        "project" => runtime.context.get_project_bitmap(path),
        _ => runtime.context.get_bitmap(path),
    };
    to_json(&BitmapInfo {
        width: bitmap.width,
        height: bitmap.height,
        found: bitmap.width > 0.0 && bitmap.height > 0.0,
    })
}

fn generator_read_file(runtime: &OsbTKRuntime, value: &Value, source: &str) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator file read requires `path`");
    };
    let text = if source == "project" {
        runtime.context.read_project_file(path)
    } else {
        runtime.context.read_mapset_file(path)
    };
    match text {
        Some(value) => to_json(&StringResult { value }),
        None => error_json(&format!("cannot read file `{path}`")),
    }
}

fn state_to_api(state: osb_runtime::storyboarding::ResolvedSpriteState) -> SpriteState {
    SpriteState {
        position: state.position,
        scale: state.scale,
        rotation: state.rotation,
        opacity: state.opacity,
        additive: state.additive,
        color: state.color,
        anchor: state.anchor,
        flip_h: state.flip_h,
        flip_v: state.flip_v,
    }
}

fn sprite_state_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.stateAt requires `layer`/`sprite`");
    };
    let time = scalar(value, "time");
    to_json(&state_to_api(runtime.storyboard.sprite_state(handle, time)))
}

fn group_state_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Group.stateAt requires `layer`");
    };
    match runtime
        .storyboard
        .group_state(handle, scalar(value, "time"))
    {
        Some(state) => to_json(&state_to_api(state)),
        None => error_json("Group.stateAt: handle is not a group"),
    }
}

fn sprite_info_value(
    layer: usize,
    sprite_index: usize,
    sprite: &osb_runtime::storyboarding::OsbSprite,
) -> SpriteInfo {
    let (start_time, end_time) = sprite.command_time_span().unwrap_or((0.0, 0.0));
    SpriteInfo {
        layer,
        index: sprite_index,
        sprite: sprite_index,
        name: sprite.name.clone(),
        texture_path: sprite.texture_path.clone(),
        origin: sprite.origin,
        position: sprite.initial_position,
        scale: sprite.initial_scale,
        rotation: sprite.initial_rotation,
        opacity: sprite.initial_opacity,
        color: sprite.initial_color,
        additive: sprite.additive,
        flip_h: sprite.flip_h,
        flip_v: sprite.flip_v,
        exclude: sprite.exclude,
        command_split_threshold: sprite.command_split_threshold,
        in_point: sprite.in_point.unwrap_or(start_time),
        out_point: sprite.out_point.unwrap_or(end_time),
        start_time,
        end_time,
        animation: sprite.animation.map(AnimationMeta::from),
        loop_count: sprite.loops().len(),
        trigger_count: sprite.triggers().len(),
    }
}

fn sprite_info(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.info requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.sprite(handle);
    to_json(&sprite_info_value(handle.layer, handle.sprite, sprite))
}

fn api_command_kind_to_runtime(kind: StoryboardCommandKind) -> CommandType {
    match kind {
        StoryboardCommandKind::Move => CommandType::Move,
        StoryboardCommandKind::MoveX => CommandType::MoveX,
        StoryboardCommandKind::MoveY => CommandType::MoveY,
        StoryboardCommandKind::Scale => CommandType::Scale,
        StoryboardCommandKind::ScaleVec => CommandType::ScaleVec,
        StoryboardCommandKind::Rotate => CommandType::Rotate,
        StoryboardCommandKind::Fade => CommandType::Fade,
        StoryboardCommandKind::Color => CommandType::Color,
        StoryboardCommandKind::ColorHsb => CommandType::ColorHsb,
        StoryboardCommandKind::Parameter => CommandType::Parameter,
        StoryboardCommandKind::Anchor => CommandType::Anchor,
    }
}

fn sprite_commands(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.commands requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.sprite(handle);
    let commands = osb_api::storyboard::commands_to_wire(sprite.commands());
    let loops: Vec<StoryboardLoop> = sprite.loops().iter().map(StoryboardLoop::from).collect();
    let triggers: Vec<StoryboardTrigger> = sprite
        .triggers()
        .iter()
        .map(StoryboardTrigger::from)
        .collect();
    to_json(&SpriteCommandsResult {
        commands,
        loops,
        triggers,
    })
}

fn group_commands(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Group.commands requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group(handle).transform() else {
        return error_json("Group.commands: handle is not a group");
    };
    let commands = osb_api::storyboard::commands_to_wire(transform.commands());
    let loops: Vec<StoryboardLoop> = transform.loops().iter().map(StoryboardLoop::from).collect();
    let triggers: Vec<StoryboardTrigger> = transform
        .triggers()
        .iter()
        .map(StoryboardTrigger::from)
        .collect();
    to_json(&SpriteCommandsResult {
        commands,
        loops,
        triggers,
    })
}

fn sprite_command_stats(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.commandStats requires `layer`/`sprite`");
    };
    command_stats_json(runtime.storyboard.sprite(handle))
}

fn group_command_stats(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Group.commandStats requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group(handle).transform() else {
        return error_json("Group.commandStats: handle is not a group");
    };
    command_stats_json(transform)
}

fn command_stats_json(sprite: &OsbSprite) -> String {
    let (start_time, end_time) = sprite.command_time_span().unwrap_or((0.0, 0.0));
    let kinds: [(StoryboardCommandKind, CommandType); 11] = [
        (StoryboardCommandKind::Move, CommandType::Move),
        (StoryboardCommandKind::MoveX, CommandType::MoveX),
        (StoryboardCommandKind::MoveY, CommandType::MoveY),
        (StoryboardCommandKind::Scale, CommandType::Scale),
        (StoryboardCommandKind::ScaleVec, CommandType::ScaleVec),
        (StoryboardCommandKind::Rotate, CommandType::Rotate),
        (StoryboardCommandKind::Fade, CommandType::Fade),
        (StoryboardCommandKind::Color, CommandType::Color),
        (StoryboardCommandKind::ColorHsb, CommandType::ColorHsb),
        (StoryboardCommandKind::Parameter, CommandType::Parameter),
        (StoryboardCommandKind::Anchor, CommandType::Anchor),
    ];
    let by_kind: Vec<CommandKindStats> = kinds
        .iter()
        .map(|(api_kind, runtime_kind)| {
            let count = sprite
                .commands()
                .get(runtime_kind)
                .map(Vec::len)
                .unwrap_or(0);
            CommandKindStats {
                kind: *api_kind,
                count,
                cost: count as f64,
            }
        })
        .collect();
    let has = |kind| sprite.has_command_kind(kind);
    to_json(&SpriteCommandStats {
        command_count: sprite.command_count(),
        command_cost: sprite.command_cost() as f64,
        start_time,
        end_time,
        loop_count: sprite.loops().len(),
        trigger_count: sprite.triggers().len(),
        has_incompatible_commands: sprite.has_incompatible_commands(),
        has_overlapped_commands: sprite.has_overlapped_commands(),
        has_color_command: has(CommandType::Color) || has(CommandType::ColorHsb),
        has_fade_command: has(CommandType::Fade),
        has_scale_command: has(CommandType::Scale),
        has_scale_vec_command: has(CommandType::ScaleVec),
        has_parameter_command: has(CommandType::Parameter),
        has_move_command: has(CommandType::Move),
        has_move_x_command: has(CommandType::MoveX),
        has_move_y_command: has(CommandType::MoveY),
        has_rotate_command: has(CommandType::Rotate),
        has_anchor_command: has(CommandType::Anchor),
        by_kind,
    })
}

fn sprite_clear_all_commands(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteClearRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.clearAllCommands requires `layer`/`sprite`");
    };
    let Some(sprite) = runtime.storyboard.sprite_mut_opt(handle) else {
        return error_json("Sprite.clearAllCommands: unknown sprite handle");
    };
    let cleared = sprite.clear_commands(
        None,
        request.from_time,
        request.to_time,
        request.clean_cut.unwrap_or(true),
    );
    to_json(&BoolResult { value: cleared })
}

fn sprite_clear_commands(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteClearCommandsRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.clearCommands requires `layer`/`sprite`");
    };
    let kind = api_command_kind_to_runtime(request.kind);
    let Some(sprite) = runtime.storyboard.sprite_mut_opt(handle) else {
        return error_json("Sprite.clearCommands: unknown sprite handle");
    };
    let cleared = sprite.clear_commands(
        Some(&[kind]),
        request.from_time,
        request.to_time,
        request.clean_cut.unwrap_or(true),
    );
    to_json(&BoolResult { value: cleared })
}

fn group_clear_all_commands(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::GroupClearRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = layer_of(value) else {
        return error_json("Group.clearAllCommands requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group_mut(handle).transform_mut() else {
        return error_json("Group.clearAllCommands: handle is not a group");
    };
    let cleared = transform.clear_commands(
        None,
        request.from_time,
        request.to_time,
        request.clean_cut.unwrap_or(true),
    );
    to_json(&BoolResult { value: cleared })
}

fn group_clear_commands(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::GroupClearCommandsRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = layer_of(value) else {
        return error_json("Group.clearCommands requires `layer`");
    };
    let kind = api_command_kind_to_runtime(request.kind);
    let Some(transform) = runtime.storyboard.group_mut(handle).transform_mut() else {
        return error_json("Group.clearCommands: handle is not a group");
    };
    let cleared = transform.clear_commands(
        Some(&[kind]),
        request.from_time,
        request.to_time,
        request.clean_cut.unwrap_or(true),
    );
    to_json(&BoolResult { value: cleared })
}

fn group_is_active(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Group.isActive requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group(handle).transform() else {
        return error_json("Group.isActive: handle is not a group");
    };
    to_json(&BoolResult {
        value: transform.is_active_at(scalar(value, "time")),
    })
}

fn group_time_range(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Group.timeRange requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group(handle).transform() else {
        return error_json("Group.timeRange: handle is not a group");
    };
    let span = transform.command_time_span();
    to_json(&TimeRangeResult {
        start: span.map(|(start, _)| start),
        end: span.map(|(_, end)| end),
    })
}

fn group_set_initial_state(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::GroupInitialStateRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = layer_of(value) else {
        return error_json("Group.setInitialState requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group_mut(handle).transform_mut() else {
        return error_json("Group.setInitialState: handle is not a group");
    };
    if let Some(position) = request.position {
        transform.initial_position = Vec2::new(position.x, position.y);
    }
    if let Some(scale) = request.scale {
        transform.initial_scale = Vec2::new(scale.x, scale.y);
    }
    if let Some(rotation) = request.rotation {
        transform.initial_rotation = rotation;
    }
    if let Some(opacity) = request.opacity {
        transform.initial_opacity = opacity;
    }
    if let Some(color) = request.color {
        transform.initial_color = color;
    }
    if let Some(anchor) = request.anchor {
        transform.anchor_point = Vec2::new(anchor.x, anchor.y);
    }
    if let Some(additive) = request.additive {
        transform.additive = additive;
    }
    if let Some(flip_h) = request.flip_h {
        transform.flip_h = flip_h;
    }
    if let Some(flip_v) = request.flip_v {
        transform.flip_v = flip_v;
    }
    let state = osb_runtime::storyboarding::ResolvedSpriteState::from_sprite(transform, 0.0);
    to_json(&state_to_api(state))
}

fn sprite_is_active(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.isActive requires `layer`/`sprite`");
    };
    to_json(&BoolResult {
        value: runtime
            .storyboard
            .sprite(handle)
            .is_active_at(scalar(value, "time")),
    })
}

fn sprite_in_screen_bounds(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteBoundsRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.inScreenBounds requires `layer`/`sprite`");
    };
    let size = Vec2::new(request.size.x, request.size.y);
    let origin_offset = request
        .origin_offset
        .map(|point| Vec2::new(point.x, point.y))
        .unwrap_or(Vec2::ZERO);
    let resolved = runtime.storyboard.resolve_sprite(handle);
    let in_bounds = resolved.in_bounds_at(request.time, size, origin_offset, request.bounds);
    to_json(&BoolResult { value: in_bounds })
}

fn group_in_screen_bounds(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::GroupBoundsRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = layer_of(value) else {
        return error_json("Group.inScreenBounds requires `layer`");
    };
    let Some(transform) = runtime.storyboard.group(handle).transform() else {
        return error_json("Group.inScreenBounds: handle is not a group");
    };
    let size = Vec2::new(request.size.x, request.size.y);
    let origin_offset = request
        .origin_offset
        .map(|point| Vec2::new(point.x, point.y))
        .unwrap_or(Vec2::ZERO);
    let in_bounds = transform.in_bounds_at(request.time, size, origin_offset, request.bounds);
    to_json(&BoolResult { value: in_bounds })
}

fn sprite_time_range(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.timeRange requires `layer`/`sprite`");
    };
    let span = runtime.storyboard.sprite(handle).command_time_span();
    to_json(&TimeRangeResult {
        start: span.map(|(start, _)| start),
        end: span.map(|(_, end)| end),
    })
}

fn sprite_set_initial_state(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteInitialStateRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.setInitialState requires `layer`/`sprite`");
    };
    let Some(sprite) = runtime.storyboard.sprite_mut_opt(handle) else {
        return error_json("Sprite.setInitialState: unknown sprite handle");
    };
    if let Some(name) = request.name {
        sprite.name = name;
    }
    if let Some(texture_path) = request.texture_path {
        sprite.texture_path = texture_path;
    }
    if let Some(origin) = request.origin {
        sprite.origin = origin;
    }
    if let Some(position) = request.position {
        sprite.initial_position = Vec2::new(position.x, position.y);
    }
    if let Some(scale) = request.scale {
        sprite.initial_scale = Vec2::new(scale.x, scale.y);
    }
    if let Some(rotation) = request.rotation {
        sprite.initial_rotation = rotation;
    }
    if let Some(opacity) = request.opacity {
        sprite.initial_opacity = opacity;
    }
    if let Some(color) = request.color {
        sprite.initial_color = color;
    }
    if let Some(additive) = request.additive {
        sprite.additive = additive;
    }
    if let Some(flip_h) = request.flip_h {
        sprite.flip_h = flip_h;
    }
    if let Some(flip_v) = request.flip_v {
        sprite.flip_v = flip_v;
    }
    if let Some(exclude) = request.exclude {
        sprite.exclude = exclude;
    }
    if let Some(threshold) = request.command_split_threshold {
        sprite.command_split_threshold = threshold;
    }
    to_json(&sprite_info_value(
        handle.layer,
        handle.sprite,
        runtime.storyboard.sprite(handle),
    ))
}

fn sprite_set_name(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteNameRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.setName requires `layer`/`sprite`");
    };
    let Some(sprite) = runtime.storyboard.sprite_mut_opt(handle) else {
        return error_json("Sprite.setName: unknown sprite handle");
    };
    sprite.name = request.name;
    to_json(&OkResult { ok: true })
}

fn sprite_set_exclude(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteExcludeRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.setExclude requires `layer`/`sprite`");
    };
    let Some(sprite) = runtime.storyboard.sprite_mut_opt(handle) else {
        return error_json("Sprite.setExclude: unknown sprite handle");
    };
    sprite.exclude = request.exclude;
    to_json(&OkResult { ok: true })
}

/// An in/out point update: a negative value clears the point.
fn point_update(current: &mut Option<f64>, update: Option<f64>) {
    if let Some(value) = update {
        *current = (value >= 0.0).then_some(value);
    }
}

fn sprite_configure(runtime: &mut OsbTKRuntime, value: &Value, animation: bool) -> String {
    let request: osb_api::SpriteConfigureRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let op = if animation { "Animation" } else { "Sprite" };
    let Some(handle) = handle(value) else {
        return error_json(&format!("{op}.configure requires `layer`/`sprite`"));
    };
    let Some(sprite) = runtime.storyboard.sprite_mut_opt(handle) else {
        return error_json(&format!("{op}.configure: unknown sprite handle"));
    };
    if animation && sprite.animation.is_none() {
        return error_json("the sprite is not an animation");
    }
    if let Some(name) = request.name {
        sprite.name = name;
    }
    if let Some(exclude) = request.exclude {
        sprite.exclude = exclude;
    }
    if let Some(threshold) = request.command_split_threshold {
        sprite.command_split_threshold = threshold;
    }
    point_update(&mut sprite.in_point, request.in_point);
    point_update(&mut sprite.out_point, request.out_point);
    let info = sprite_info_value(handle.layer, handle.sprite, sprite);
    if animation {
        to_json(&osb_api::AnimationInfo { sprite: info })
    } else {
        to_json(&info)
    }
}

fn sample_configure(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SampleConfigureRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = sample_handle(value) else {
        return error_json("Sample.configure requires `layer`/`sample`");
    };
    let Some(sample) = runtime.storyboard.sample_mut(handle) else {
        return error_json("Sample.configure: unknown sample handle");
    };
    if let Some(exclude) = request.exclude {
        sample.exclude = exclude;
    }
    point_update(&mut sample.in_point, request.in_point);
    point_update(&mut sample.out_point, request.out_point);
    sample_info(runtime, value)
}

fn layer_configure(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::LayerConfigureRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.configure requires `layer`");
    };
    let layer = runtime.storyboard.group_mut(handle);
    if let Some(reverse) = request.reverse_depth {
        layer.set_reverse_depth(reverse);
    }
    point_update(&mut layer.in_point, request.in_point);
    point_update(&mut layer.out_point, request.out_point);
    to_json(&OkResult { ok: true })
}

fn animation_info(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Animation.info requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.sprite(handle);
    if sprite.animation.is_none() {
        return error_json("the sprite is not an animation");
    }
    to_json(&osb_api::AnimationInfo {
        sprite: sprite_info_value(handle.layer, handle.sprite, sprite),
    })
}

fn animation_state_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Animation.stateAt requires `layer`/`sprite`");
    };
    let time = scalar(value, "time");
    let sprite = runtime.storyboard.sprite(handle);
    to_json(&osb_api::AnimationState {
        sprite: state_to_api(runtime.storyboard.sprite_state(handle, time)),
        animation_frame: sprite.animation_frame_at(time),
        animation_frame_texture_path: sprite.animation_texture_path_at(time),
    })
}

fn animation_frame_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Animation.frameAt requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.sprite(handle);
    if sprite.animation.is_none() {
        return error_json("the sprite is not an animation");
    }
    match sprite.animation_frame_at(scalar(value, "time")) {
        Some(frame) => to_json(&FrameIndexResult { frame }),
        None => error_json("the animation has no frames"),
    }
}

fn animation_loop_duration(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Animation.loopDuration requires `layer`/`sprite`");
    };
    match runtime.storyboard.sprite(handle).animation_loop_duration() {
        Some(value) => to_json(&ScalarResult { value }),
        None => error_json("the sprite is not an animation"),
    }
}

fn animation_end_time(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Animation.endTime requires `layer`/`sprite`");
    };
    match runtime.storyboard.sprite(handle).animation_end_time() {
        Some(value) => to_json(&ScalarResult { value }),
        None => error_json("the sprite is not an animation"),
    }
}

fn animation_texture_path_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Animation.texturePathAt requires `layer`/`sprite`");
    };
    match runtime
        .storyboard
        .sprite(handle)
        .animation_texture_path_at(scalar(value, "time"))
    {
        Some(value) => to_json(&StringResult { value }),
        None => error_json("the sprite is not an animation"),
    }
}

fn random(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let min = scalar(value, "min");
    let max = value.get("max").and_then(Value::as_f64).unwrap_or(1.0);
    to_json(&RandomResult {
        value: runtime.context.random(min, max),
    })
}

#[cfg(test)]
mod tests {
    use super::*;

    fn run(runtime: &mut OsbTKRuntime, request: Value) -> Value {
        serde_json::from_str(&runtime_exec(runtime, &request.to_string())).unwrap()
    }

    #[test]
    fn exposes_storyboard_layer_sprite_and_info_indexes() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let mut foreground = 0;
        for (path_index, path) in ["sb/a.png", "sb/b.png"].into_iter().enumerate() {
            let handle = run(
                &mut runtime,
                serde_json::json!({
                    "op": "Layer.createSprite",
                    "layer": "Foreground",
                    "path": path
                }),
            );
            assert_eq!(handle["sprite"], path_index as u64);
            foreground = handle["layer"].as_u64().unwrap();
        }
        run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer.createSprite",
                "layer": "Background",
                "path": "sb/bg.png"
            }),
        );
        let storyboard = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.storyboard" }),
        );
        let layers = storyboard["layers"].as_array().unwrap();
        for (layer_index, layer) in layers.iter().enumerate() {
            assert_eq!(layer["index"], layer_index as u64);
            for (sprite_index, sprite) in layer["sprites"].as_array().unwrap().iter().enumerate() {
                assert_eq!(sprite["index"], sprite_index as u64);
            }
        }
        let listed = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.sprites", "layer": foreground }),
        );
        assert_eq!(listed["sprites"][0]["index"], 0);
        assert_eq!(listed["sprites"][1]["index"], 1);
        assert_eq!(listed["sprites"][1]["sprite"], 1);
        let info = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.info", "layer": foreground, "sprite": 1 }),
        );
        assert_eq!(info["index"], 1);
        assert_eq!(info["sprite"], 1);
    }

    #[test]
    fn builds_and_samples_a_sprite() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let handle = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/dot.png" }),
        );
        let (layer, sprite) = (
            handle["layer"].as_u64().unwrap(),
            handle["sprite"].as_u64().unwrap(),
        );

        run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.command", "kind": "move", "layer": layer, "sprite": sprite,
                "startTime": 0, "endTime": 1000,
                "start": { "x": 0, "y": 0 }, "end": { "x": 100, "y": 0 }
            }),
        );
        let state = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.stateAt", "layer": layer, "sprite": sprite, "time": 500 }),
        );
        assert_eq!(state["position"]["x"], 50.0);
    }

    #[test]
    fn creates_text_groups_and_switches_textures() {
        let mapset =
            std::env::temp_dir().join(format!("osbtk-text-runtime-{}", std::process::id()));
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        runtime
            .context
            .set_asset_root(mapset.to_string_lossy().to_string());
        let layer = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer", "name": "Foreground" }),
        );
        let text = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer.createText",
                "layer": layer["layer"],
                "text": "hi hi",
                "position": { "x": 320, "y": 240 },
                "style": { "size": 16 }
            }),
        );
        let listed = run(
            &mut runtime,
            serde_json::json!({ "op": "Group.sprites", "layer": text["layer"] }),
        );
        let sprites = listed["sprites"].as_array().expect("sprites");
        assert_eq!(sprites.len(), 4, "{listed}");
        assert_eq!(sprites[0]["texturePath"], sprites[2]["texturePath"]);
        let path = sprites[0]["texturePath"].as_str().unwrap();
        assert!(path.starts_with("sb/text/text-"), "{path}");
        assert!(mapset.join(path).exists());
        let sprite = run(
            &mut runtime,
            serde_json::json!({ "op": "Group.getSprite", "layer": text["layer"], "index": 0 }),
        );
        let sprite = &sprite;
        run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.command", "layer": sprite["layer"], "sprite": sprite["sprite"],
                "kind": "fade", "startTime": 0, "endTime": 1000,
                "start": { "kind": "scalar", "value": 0 }, "end": { "kind": "scalar", "value": 1 }
            }),
        );
        let switched = run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.switchTexture", "layer": sprite["layer"], "sprite": sprite["sprite"],
                "time": 500, "texturePath": "sb/other.png"
            }),
        );
        assert_eq!(switched["layer"], sprite["layer"]);
        let _ = std::fs::remove_dir_all(mapset);
    }

    #[test]
    fn generates_objects_in_layer_sprite_start_time_order_with_options() {
        let mapset = std::env::temp_dir().join(format!("osbtk-generate-{}", std::process::id()));
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        runtime
            .context
            .set_asset_root(mapset.to_string_lossy().to_string());
        let layer = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
        );
        let first = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer2d.createSprite", "layer": layer, "texturePath": "sb/a.png" }),
        );
        let text = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer2d.createText", "layer": layer, "text": "ab", "unit": "Letter",
                "position": { "x": 100, "y": 100 }, "style": { "size": 16 }
            }),
        );
        let last = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer2d.createSprite", "layer": layer, "texturePath": "sb/b.png" }),
        );
        for (object, start) in [(&first, 0), (&last, 0)] {
            let moved = run(
                &mut runtime,
                serde_json::json!({ "op": "Node2d.move", "object": object, "startTime": start,
                    "endTime": 1000, "start": { "x": 0, "y": 0 }, "end": { "x": 100, "y": 0 } }),
            );
            assert_eq!(moved["ok"], true, "{moved}");
        }
        let moved = run(
            &mut runtime,
            serde_json::json!({ "op": "Node2d.move", "object": text, "easing": "OutCubic",
                "startTime": 0, "endTime": 1000,
                "start": { "x": 100, "y": 100 }, "end": { "x": 300, "y": 200 } }),
        );
        assert_eq!(moved["ok"], true, "{moved}");
        // The text starts at its in point (an After Effects-style layer cut).
        let configured = run(
            &mut runtime,
            serde_json::json!({ "op": "Object2d.configure", "object": text, "inPoint": 250 }),
        );
        assert!(configured.get("error").is_none(), "{configured}");

        let textures = |storyboard: &Value| -> Vec<String> {
            storyboard["layers"]
                .as_array()
                .unwrap()
                .iter()
                .find(|layer| layer["identifier"] == "Foreground")
                .unwrap()["sprites"]
                .as_array()
                .unwrap()
                .iter()
                .filter(|sprite| sprite["exclude"] != true)
                .map(|sprite| sprite["texturePath"].as_str().unwrap_or("").to_string())
                .collect()
        };
        let storyboard = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.generate" }),
        );
        let order = textures(&storyboard);
        assert_eq!(order.len(), 4, "{order:?}");
        assert_eq!(order.first().map(String::as_str), Some("sb/a.png"));
        assert_eq!(order.last().map(String::as_str), Some("sb/b.png"));
        let letter = &storyboard["layers"]
            .as_array()
            .unwrap()
            .iter()
            .find(|layer| layer["identifier"] == "Foreground")
            .unwrap()["sprites"][1];
        let start = letter["commands"]
            .as_array()
            .unwrap()
            .iter()
            .map(|command| command["startTime"].as_f64().unwrap())
            .fold(f64::INFINITY, f64::min);
        assert_eq!(start, 250.0, "{letter}");

        // Easing-fit sampling turns the eased move into one eased command.
        let sampling = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.createSamplingMove", "algorithm": "EasingFit",
                "tolerance": 0.5 }),
        );
        let exclude = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.createGenerateFilter", "texturePaths": ["sb/b.png"] }),
        );
        let offset = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.createCommandOffset", "offset": 1000 }),
        );
        let wrap = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.createCommandLoop", "count": 2, "kinds": ["fade"] }),
        );
        let options = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.createGenerateOptions",
                "sampling": { "move": sampling }, "exclude": exclude,
                "offsets": [offset], "loops": [wrap] }),
        );
        let storyboard = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.generate", "options": options }),
        );
        let order = textures(&storyboard);
        assert_eq!(order.len(), 3, "{order:?}");
        let letter = &storyboard["layers"]
            .as_array()
            .unwrap()
            .iter()
            .find(|layer| layer["identifier"] == "Foreground")
            .unwrap()["sprites"][1];
        let moves: Vec<&Value> = letter["commands"]
            .as_array()
            .unwrap()
            .iter()
            .filter(|command| command["kind"] == "move")
            .collect();
        assert!(moves.len() <= 2, "{moves:?}");
        assert_eq!(moves[0]["startTime"], 1250.0, "{moves:?}");
        assert_ne!(moves[0]["easing"], "None", "{moves:?}");
    }

    #[test]
    fn apply_generate_processes_the_stored_layer_objects() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let layer = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
        );
        let text = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer2d.createText", "layer": layer, "text": "ab", "unit": "Letter",
                "position": { "x": 100, "y": 100 }, "style": { "size": 16 }
            }),
        );
        let moved = run(
            &mut runtime,
            serde_json::json!({ "op": "Node2d.move", "object": text, "startTime": 0, "endTime": 1000,
                "start": { "x": 100, "y": 100 }, "end": { "x": 300, "y": 100 } }),
        );
        assert_eq!(moved["ok"], true, "{moved}");
        let configured = run(
            &mut runtime,
            serde_json::json!({ "op": "Object2d.configure", "object": text,
                "inPoint": 250, "outPoint": 750 }),
        );
        assert!(configured.get("error").is_none(), "{configured}");
        let applied = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.applyGenerate", "options": {
                "offsets": [{ "offset": 1000 }],
                "loops": [{ "count": 2 }]
            } }),
        );
        assert_eq!(applied["ok"], true, "{applied}");
        // The stored keyframes are clipped to 250..750, shifted by 1000 and
        // repeated once more; the points moved with them.
        let id = text["id"].as_u64().unwrap();
        let node = runtime
            .generator_nodes2d
            .iter()
            .find(|node| node.id == Some(id))
            .unwrap();
        let keys = &node
            .transform
            .as_ref()
            .unwrap()
            .position
            .as_ref()
            .unwrap()
            .keys;
        let times: Vec<f64> = keys.iter().map(|key| key.time).collect();
        assert_eq!(times, vec![1250.0, 1750.0, 2250.0], "{keys:?}");
        assert_eq!(node.in_point, Some(1250.0));
        assert!((keys[0].value[0] - 150.0).abs() < 1e-6, "{keys:?}");
    }

    #[test]
    fn writes_layer_objects_and_applies_their_commands() {
        let mapset =
            std::env::temp_dir().join(format!("osbtk-layer-objects-{}", std::process::id()));
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        runtime
            .context
            .set_asset_root(mapset.to_string_lossy().to_string());
        let layer = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
        );
        // A plain sprite is backed by a storyboard sprite: its commands are exact.
        let sprite = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer2d.createSprite", "layer": layer, "texturePath": "sb/dot.png" }),
        );
        assert!(sprite["id"].is_u64(), "{sprite}");
        for request in [
            serde_json::json!({ "op": "Node2d.move", "object": sprite, "easing": "OutQuad",
                "startTime": 0, "endTime": 1000, "start": { "x": 0, "y": 0 }, "end": { "x": 100, "y": 50 } }),
            serde_json::json!({ "op": "Object2d.fade", "object": sprite,
                "startTime": 0, "endTime": 500, "start": 0, "end": 1 }),
            serde_json::json!({ "op": "Node2d.scaleX", "object": sprite,
                "startTime": 0, "endTime": 500, "start": 1, "end": 2 }),
            serde_json::json!({ "op": "Node2d.additive", "object": sprite,
                "startTime": 0, "endTime": 1000 }),
        ] {
            let result = run(&mut runtime, request);
            assert_eq!(result["ok"], true, "{result}");
        }
        let unsupported = run(
            &mut runtime,
            serde_json::json!({ "op": "Node2d.rotateX", "object": sprite,
                "startTime": 0, "endTime": 1, "start": 0, "end": 1 }),
        );
        assert!(unsupported["error"].is_string(), "{unsupported}");
        // The client's stale value reads the stored object's commands.
        let commands = run(
            &mut runtime,
            serde_json::json!({ "op": "Node2d.commands", "object": sprite }),
        );
        assert_eq!(
            commands["commands"].as_array().map(Vec::len),
            Some(4),
            "{commands}"
        );

        // A text is a group: its commands become keyframes, baked when read.
        let text = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer2d.createText", "layer": layer, "text": "ab", "unit": "Letter",
                "position": { "x": 100, "y": 100 }, "style": { "size": 16 }
            }),
        );
        let moved = run(
            &mut runtime,
            serde_json::json!({ "op": "Node2d.move", "object": text, "startTime": 1000, "endTime": 2000,
                "start": { "x": 100, "y": 100 }, "end": { "x": 300, "y": 100 } }),
        );
        assert_eq!(moved["ok"], true, "{moved}");
        let letter = run(
            &mut runtime,
            serde_json::json!({ "op": "Object2d.getChild", "object": text, "index": 0 }),
        );
        let faded = run(
            &mut runtime,
            serde_json::json!({ "op": "Object2d.fade", "object": letter, "startTime": 1000, "endTime": 1500,
                "start": 0, "end": 1 }),
        );
        assert_eq!(faded["ok"], true, "{faded}");
        let stored = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer2d.getSprite", "layer": layer, "index": 0 }),
        );
        assert_eq!(stored["id"], sprite["id"]);

        // A 3D object records keyframes too.
        let layer3d = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer3d", "name": "Overlay" }),
        );
        let sprite3d = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer3d.createSprite", "layer": layer3d, "texturePath": "sb/dot.png" }),
        );
        for request in [
            serde_json::json!({ "op": "Node3d.move", "object": sprite3d, "easing": "InSine",
                "startTime": 0, "endTime": 1000, "start": { "x": 0, "y": 0, "z": 0 }, "end": { "x": 50, "y": 0, "z": 0 } }),
            serde_json::json!({ "op": "Object3d.fade", "object": sprite3d,
                "startTime": 0, "endTime": 1000, "start": 1, "end": 1 }),
        ] {
            let result = run(&mut runtime, request);
            assert_eq!(result["ok"], true, "{result}");
        }
        let stored3d = &runtime.generator_nodes3d[runtime.layer_nodes3d[0].index];
        assert!(stored3d.position.len() > 2, "eased keys are sampled");

        let storyboard = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.storyboard" }),
        );
        let layers = storyboard["layers"].as_array().expect("layers");
        let sprites = |osb_layer: &str| -> Vec<serde_json::Value> {
            layers
                .iter()
                .filter(|layer| layer["osbLayer"] == osb_layer)
                .flat_map(|layer| layer["sprites"].as_array().cloned().unwrap_or_default())
                .collect()
        };
        let foreground = sprites("Foreground");
        assert_eq!(foreground.len(), 3, "{storyboard}");
        let plain = &foreground[0];
        assert_eq!(plain["texturePath"], "sb/dot.png");
        let kinds: Vec<_> = plain["commands"]
            .as_array()
            .unwrap()
            .iter()
            .map(|command| command["kind"].as_str().unwrap_or("").to_string())
            .collect();
        assert!(kinds.contains(&"move".to_string()), "{plain}");
        assert!(kinds.contains(&"scaleVec".to_string()), "{plain}");
        let letters = &foreground[1..];
        assert!(letters.iter().all(|letter| letter["texturePath"]
            .as_str()
            .unwrap()
            .starts_with("sb/text/")));
        assert_eq!(sprites("Overlay").len(), 1, "{storyboard}");
        // Reading the storyboard does not change it.
        let count = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.spriteCount" }),
        );
        assert_eq!(count["spriteCount"], 4, "{count}");
        assert_eq!(runtime.storyboard.sprite_count(), 1);
        let _ = std::fs::remove_dir_all(mapset);
    }

    #[test]
    fn creates_axis_texts_with_unit_children() {
        let mapset = std::env::temp_dir().join(format!("osbtk-text-axis-{}", std::process::id()));
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        runtime
            .context
            .set_asset_root(mapset.to_string_lossy().to_string());
        let layer = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
        );
        let text = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer2d.createText", "layer": layer, "text": "hi hi", "name": "title",
                "position": { "x": 320, "y": 240 }, "anchor": "Centre", "style": { "size": 16 }
            }),
        );
        let children = text["children"].as_array().expect("children");
        assert_eq!(children.len(), 4, "{text}");
        assert_eq!(text["name"], "title");
        assert_eq!(
            text["transform"]["position"]["keys"][0]["value"],
            serde_json::json!([320.0, 240.0])
        );
        let first = run(
            &mut runtime,
            serde_json::json!({ "op": "Object2d.getChild", "object": text, "index": 0 }),
        );
        let path = first["sprite"]["texturePath"]
            .as_str()
            .expect("texture")
            .to_string();
        assert!(path.starts_with("sb/text/text-"), "{first}");
        assert!(mapset.join(&path).exists());
        assert_eq!(children[2]["sprite"]["texturePath"], path.as_str());
        let missing = run(
            &mut runtime,
            serde_json::json!({ "op": "Object2d.getChild", "object": text, "index": 9 }),
        );
        assert!(missing["error"].is_string());

        let layer3d = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer3d", "name": "Foreground" }),
        );
        let text3d = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer3d.createText", "layer": layer3d, "text": "ab", "unit": "Letter",
                "position": { "x": 0, "y": 0, "z": 10 }, "style": { "size": 16 }
            }),
        );
        assert_eq!(
            text3d["children"].as_array().map(Vec::len),
            Some(2),
            "{text3d}"
        );
        let unit = run(
            &mut runtime,
            serde_json::json!({ "op": "Object3d.getChild", "object": text3d, "index": 1 }),
        );
        assert_eq!(unit["kind"], "sprite", "{unit}");
        // Y-up: a unit left of centre on one line sits at y = 0, the second to the right.
        assert!(
            unit["position"][0]["value"][0].as_f64().unwrap() > 0.0,
            "{unit}"
        );
        let _ = std::fs::remove_dir_all(mapset);
    }

    #[test]
    fn creates_axis_objects_on_layers() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let layer = run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.getLayer2d",
                "name": "Lyrics",
                "osbLayer": "Overlay"
            }),
        );
        assert_eq!(layer["name"], "Lyrics");
        assert_eq!(layer["osbLayer"], "Overlay");
        let sprite = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer2d.createSprite",
                "layer": layer,
                "name": "dot",
                "texturePath": "sb/dot.png"
            }),
        );
        assert_eq!(sprite["layer"], "Overlay", "{sprite}");
        let found = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer2d.getSprite", "layer": layer, "name": "dot" }),
        );
        assert_eq!(found["name"], "dot");
        let other = run(
            &mut runtime,
            serde_json::json!({ "op": "StoryboardObjectGenerator.getLayer3d", "name": "Other" }),
        );
        let missing = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer3d.getSprite", "layer": other, "index": 0 }),
        );
        assert!(missing["error"].is_string());
        let line = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer3d.createLineEx",
                "layer": other,
                "texturePath": "sb/body.png",
                "edgeSprite": "sb/edge.png"
            }),
        );
        assert_eq!(line["kind"], "lineEx", "{line}");
        let world = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.createWorld3d" }),
        );
        assert!(world["scenes"][0]["scene3d"].is_object(), "{world}");
    }

    #[test]
    fn resolves_layers_through_get_layer() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let created = run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.getLayer",
                "name": "Lyrics",
                "osbLayer": "Overlay"
            }),
        );
        let handle = created["layer"].as_u64().unwrap();
        let storyboard = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.storyboard" }),
        );
        let lyrics = storyboard["layers"]
            .as_array()
            .unwrap()
            .iter()
            .find(|layer| layer["identifier"] == "Lyrics")
            .expect("created layer in storyboard");
        assert_eq!(lyrics["osbLayer"], "Overlay");

        let again = run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.getLayer",
                "name": "Lyrics",
                "osbLayer": "Background"
            }),
        );
        assert_eq!(again["layer"], handle);
        let storyboard = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.storyboard" }),
        );
        let lyrics = storyboard["layers"]
            .as_array()
            .unwrap()
            .iter()
            .find(|layer| layer["identifier"] == "Lyrics")
            .expect("resolved layer in storyboard");
        assert_eq!(lyrics["osbLayer"], "Overlay");

        let ensured = run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.getLayer",
                "name": "Hud",
                "osbLayer": "Pass"
            }),
        );
        let ensured_again = run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.getLayer",
                "name": "Hud",
                "osbLayer": "Fail"
            }),
        );
        assert_eq!(ensured["layer"], ensured_again["layer"]);
        let storyboard = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.storyboard" }),
        );
        let hud = storyboard["layers"]
            .as_array()
            .unwrap()
            .iter()
            .find(|layer| layer["identifier"] == "Hud")
            .expect("resolved layer in storyboard");
        assert_eq!(hud["osbLayer"], "Pass");

        let background = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer", "index": 0 }),
        );
        let background_by_name = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer", "name": "Background" }),
        );
        assert_eq!(background["layer"], background_by_name["layer"]);
        let foreground = run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.getLayer",
                "index": 0,
                "osbLayer": "Foreground"
            }),
        );
        let foreground_by_name = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer", "name": "Foreground" }),
        );
        assert_eq!(foreground["layer"], foreground_by_name["layer"]);
        assert_eq!(created["layer"], handle);
    }

    #[test]
    fn finds_storyboard_and_scene_objects_with_generator_getters() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.createScene2d",
                "name": "main",
                "index": 7
            }),
        );
        let scene_by_name = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getScene", "name": "main" }),
        );
        assert_eq!(scene_by_name["scene2d"]["name"], "main");
        let scene_by_index = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getScene", "index": 0 }),
        );
        assert_eq!(scene_by_index, scene_by_name);
        let scene_by_meta = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getScene", "index": 7 }),
        );
        assert_eq!(scene_by_meta, scene_by_name);

        let camera = run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.createCamera2d",
                "name": "cam"
            }),
        );
        let got_camera = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getCamera", "name": "cam" }),
        );
        assert_eq!(got_camera["camera2d"], camera);
        assert_eq!(
            run(
                &mut runtime,
                serde_json::json!({ "op": "Generator.getCamera", "index": 0 })
            ),
            got_camera
        );
    }

    #[test]
    fn animates_and_samples_a_sprite_anchor() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let handle = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/dot.png" }),
        );
        let (layer, sprite) = (
            handle["layer"].as_u64().unwrap(),
            handle["sprite"].as_u64().unwrap(),
        );
        run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.command", "kind": "anchor", "layer": layer, "sprite": sprite,
                "startTime": 0, "endTime": 1000,
                "start": { "x": 0, "y": 0 }, "end": { "x": 100, "y": 50 }
            }),
        );
        let state = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.stateAt", "layer": layer, "sprite": sprite, "time": 500 }),
        );
        assert_eq!(state["anchor"]["x"], 50.0);
        assert_eq!(state["anchor"]["y"], 25.0);
    }

    #[test]
    fn reads_back_the_built_storyboard() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let handle = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/dot.png", "origin": "Centre" }),
        );
        let (layer, sprite) = (
            handle["layer"].as_u64().unwrap(),
            handle["sprite"].as_u64().unwrap(),
        );
        run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.command", "kind": "move", "layer": layer, "sprite": sprite,
                "startTime": 0, "endTime": 1000,
                "start": { "x": 0, "y": 0 }, "end": { "x": 100, "y": 0 }
            }),
        );
        run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.command", "kind": "fade", "layer": layer, "sprite": sprite,
                "startTime": 0, "endTime": 500, "start": 0, "end": 1
            }),
        );
        let storyboard = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.storyboard" }),
        );
        let foreground = storyboard["layers"]
            .as_array()
            .unwrap()
            .iter()
            .find(|entry| entry["identifier"] == "Foreground")
            .expect("foreground layer");
        assert_eq!(foreground["sprites"][0]["texturePath"], "sb/dot.png");
        let commands = foreground["sprites"][0]["commands"].as_array().unwrap();
        assert_eq!(commands.len(), 2);
        let move_command = commands
            .iter()
            .find(|command| command["kind"] == "move")
            .expect("move command");
        assert_eq!(move_command["start"]["kind"], "vector2");
        assert!(commands.iter().any(|command| command["kind"] == "fade"));
    }

    #[test]
    fn parameter_command_kinds_default_to_matching_parameters() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let handle = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/dot.png" }),
        );
        let (layer, sprite) = (
            handle["layer"].as_u64().unwrap(),
            handle["sprite"].as_u64().unwrap(),
        );
        run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.command", "kind": "additive", "layer": layer, "sprite": sprite,
                "startTime": 0, "endTime": 100, "easing": "None", "start": 1, "end": 1
            }),
        );
        run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.command", "kind": "flipV", "layer": layer, "sprite": sprite,
                "startTime": 0, "endTime": 100, "easing": "None", "start": 1, "end": 1
            }),
        );
        let state = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.stateAt", "layer": layer, "sprite": sprite, "time": 50 }),
        );
        assert_eq!(state["additive"], true);
        assert_eq!(state["flipH"], false);
        assert_eq!(state["flipV"], true);
        let storyboard = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.storyboard" }),
        );
        let commands = storyboard["layers"]
            .as_array()
            .unwrap()
            .iter()
            .find(|entry| entry["identifier"] == "Foreground")
            .unwrap()["sprites"][0]["commands"]
            .as_array()
            .unwrap();
        assert!(commands
            .iter()
            .any(|command| { command["start"]["value"]["additive"].is_number() }));
        assert!(commands
            .iter()
            .any(|command| { command["start"]["value"]["flipVertical"].is_number() }));
    }

    #[test]
    fn accepts_string_and_legacy_numeric_origins() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let named = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "a.png", "origin": "BottomLeft" }),
        );
        let info = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.info", "layer": named["layer"], "sprite": named["sprite"] }),
        );
        assert_eq!(info["origin"], "BottomLeft");

        let numeric = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "b.png", "origin": 6 }),
        );
        let info = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.info", "layer": numeric["layer"], "sprite": numeric["sprite"] }),
        );
        assert_eq!(info["origin"], "BottomLeft");
    }

    #[test]
    fn imports_an_osb() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let osb_path = std::env::temp_dir().join("osbtk_import_osb_test.osb");
        std::fs::write(
            &osb_path,
            "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n",
        )
        .unwrap();
        let value = run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.importOsb",
                "path": osb_path.to_string_lossy()
            }),
        );
        assert_eq!(value["spriteCount"], 1);
    }

    #[test]
    fn creates_an_animation_and_loops() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let handle = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer.createAnimation", "layer": "Foreground", "path": "sb/frame.png",
                "frames": 4, "frameDelay": 50.0, "loopType": "LoopForever", "origin": "Centre"
            }),
        );
        let (layer, sprite) = (
            handle["layer"].as_u64().unwrap(),
            handle["sprite"].as_u64().unwrap(),
        );
        run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.startLoopGroup", "layer": layer, "sprite": sprite, "startTime": 0, "count": 3 }),
        );
        run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.command", "kind": "fade", "layer": layer, "sprite": sprite,
                "startTime": 0, "endTime": 100, "start": 0, "end": 1
            }),
        );
        run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.endGroup", "layer": layer, "sprite": sprite }),
        );
        let info = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.info", "layer": layer, "sprite": sprite }),
        );
        assert_eq!(info["animation"]["frames"], 4);
        assert_eq!(info["animation"]["loopType"], "LoopForever");
        assert_eq!(info["loopCount"], 1);
    }

    #[test]
    fn exposes_animation_metadata_and_frames() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let handle = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer.createAnimation", "layer": "Foreground", "path": "sb/frame.png",
                "frames": 4, "frameDelay": 50.0, "loopType": "LoopForever", "origin": "Centre",
                "position": { "x": 0, "y": 0 }
            }),
        );
        let layer = handle["layer"].as_u64().unwrap();
        let sprite = handle["sprite"].as_u64().unwrap();
        let info = run(
            &mut runtime,
            serde_json::json!({ "op": "Animation.info", "layer": layer, "sprite": sprite }),
        );
        assert_eq!(info["animation"]["frames"], 4);
        let frame = run(
            &mut runtime,
            serde_json::json!({ "op": "Animation.frameAt", "layer": layer, "sprite": sprite, "time": 75 }),
        );
        assert_eq!(frame["frame"], 1);

        let loop_duration = run(
            &mut runtime,
            serde_json::json!({ "op": "Animation.loopDuration", "layer": layer, "sprite": sprite }),
        );
        assert_eq!(loop_duration["value"], 200.0);
        let end_time = run(
            &mut runtime,
            serde_json::json!({ "op": "Animation.endTime", "layer": layer, "sprite": sprite }),
        );
        assert_eq!(end_time["value"], 0.0);
        let texture = run(
            &mut runtime,
            serde_json::json!({ "op": "Animation.texturePathAt", "layer": layer, "sprite": sprite, "time": 100 }),
        );
        assert_eq!(texture["value"], "sb/frame2.png");
        let sprites = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.sprites", "layer": layer }),
        );
        assert_eq!(sprites["sprites"][0]["layer"], layer);
        assert_eq!(sprites["sprites"][0]["sprite"], sprite);
        assert_eq!(sprites["sprites"][0]["texturePath"], "sb/frame.png");

        let sample = run(
            &mut runtime,
            serde_json::json!({ "op": "Sample.create", "layer": "Pass", "path": "audio/hit.wav", "time": 100, "volume": 80 }),
        );
        assert_eq!(sample["sample"], 0);
        assert_eq!(runtime.storyboard.layer("Pass").samples().len(), 1);
        let sample_info = run(
            &mut runtime,
            serde_json::json!({ "op": "Sample.info", "layer": sample["layer"], "sample": sample["sample"] }),
        );
        assert_eq!(sample_info["path"], "audio/hit.wav");
        assert_eq!(sample_info["volume"], 80.0);
        assert_eq!(sample_info["exclude"], false);
        run(
            &mut runtime,
            serde_json::json!({ "op": "Sample.setExclude", "layer": sample["layer"], "sample": sample["sample"], "exclude": true }),
        );
        let samples = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.samples", "layer": sample["layer"] }),
        );
        assert_eq!(samples["samples"][0]["exclude"], true);
    }

    #[test]
    fn creates_groups_and_discards_sprites() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let group = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer", "name": "Group" }),
        );
        let group_id = group["layer"].as_u64().unwrap();
        let group = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.createGroup", "layer": group_id }),
        );
        let group_id = group["layer"].as_u64().unwrap();

        let handle = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.createSprite", "layerHandle": group_id, "path": "sb/dot.png" }),
        );
        run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.command", "kind": "fade", "layer": handle["layer"], "sprite": handle["sprite"],
                "startTime": 0, "endTime": 100, "start": 0, "end": 1
            }),
        );
        let count = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.spriteCount" }),
        );
        assert_eq!(count["spriteCount"], 1);

        run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.reverseDepth", "layer": group_id, "value": true }),
        );
        run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.addIndex", "layer": group_id, "index": 3 }),
        );
        let indexes = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.indexes", "layer": group_id }),
        );
        assert_eq!(indexes["indexes"][0], 3.0);
        assert_eq!(indexes["highest"], 3.0);

        let discarded = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer.discardSprite", "layer": handle["layer"], "sprite": handle["sprite"]
            }),
        );
        assert_eq!(discarded["value"], true);
        let count = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.spriteCount" }),
        );
        assert_eq!(count["spriteCount"], 0);
    }

    #[test]
    fn loads_and_queries_a_beatmap() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.loadBeatmap",
                "text": "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n\
                         [TimingPoints]\n0,500,4,2,1,100,1,0\n\
                         [HitObjects]\n256,192,1000,1,0\n"
            }),
        );
        let point = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.timingPointAt", "time": 1500 }),
        );
        assert_eq!(point["bpm"], 120.0);
        let beatmap = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.beatmap" }),
        );
        assert_eq!(beatmap["audioFilename"], "song.mp3");
        assert_eq!(beatmap["hitObjects"][0]["kind"], "Circle");
    }

    #[test]
    fn applies_easing_by_name_and_id() {
        let mut runtime = OsbTKRuntime::new(1.0, 1.0);
        let named = run(
            &mut runtime,
            serde_json::json!({ "op": "Easing.applyEasing", "easing": "InQuad", "t": 0.5 }),
        );
        assert!((named["value"].as_f64().unwrap() - 0.25).abs() < 1e-6);

        let numeric = run(
            &mut runtime,
            serde_json::json!({ "op": "Easing.applyEasing", "id": 3, "t": 0.5 }),
        );
        assert!((numeric["value"].as_f64().unwrap() - 0.25).abs() < 1e-6);
    }
}

#[cfg(test)]
mod transaction_tests {
    use super::*;

    fn run(runtime: &mut OsbTKRuntime, request: Value) -> Value {
        serde_json::from_str(&runtime_exec(runtime, &request.to_string())).unwrap()
    }

    fn sprite_count(runtime: &mut OsbTKRuntime) -> u64 {
        run(
            runtime,
            serde_json::json!({ "op": "Generator.spriteCount" }),
        )["spriteCount"]
            .as_u64()
            .unwrap()
    }

    #[test]
    fn rollback_restores_the_storyboard_and_commit_keeps_it() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.beginTransaction" }),
        );
        run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/a.png" }),
        );
        assert_eq!(sprite_count(&mut runtime), 1);
        let rolled_back = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.rollbackTransaction" }),
        );
        assert_eq!(rolled_back["value"], true);
        assert_eq!(sprite_count(&mut runtime), 0);

        run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.beginTransaction" }),
        );
        run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/b.png" }),
        );
        run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.commitTransaction" }),
        );
        assert_eq!(sprite_count(&mut runtime), 1);
    }
    #[test]
    fn loads_mapsets_and_queries_beatmap_lists() {
        let dir = std::env::temp_dir().join("osbtk_g3_mapset_test");
        let _ = std::fs::remove_dir_all(&dir);
        std::fs::create_dir_all(&dir).unwrap();
        let template = |version: &str| {
            format!(
                "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n[Metadata]\nTitle:T\nArtist:A\nCreator:C\nVersion:{version}\n[TimingPoints]\n0,500,4,2,1,100,1,0\n2000,250,4,2,1,100,1,0\n2500,-50,4,2,1,100,0,0\n[HitObjects]\n100,100,1000,1,0\n200,200,1500,1,0\n"
            )
        };
        std::fs::write(dir.join("a.osu"), template("Easy")).unwrap();
        std::fs::write(dir.join("b.osu"), template("Hard")).unwrap();
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let loaded = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.loadMapset", "path": dir.to_string_lossy() }),
        );
        assert_eq!(loaded["count"], 2);
        let names: Vec<&str> = loaded["beatmaps"]
            .as_array()
            .unwrap()
            .iter()
            .map(|beatmap| beatmap["version"].as_str().unwrap())
            .collect();
        assert!(names.contains(&"Easy"));
        assert!(names.contains(&"Hard"));
        let count = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.beatmapCount" }),
        );
        assert_eq!(count["value"], 2.0);
        let hard = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getBeatmap", "name": "Hard" }),
        );
        assert_eq!(hard["version"], "Hard");
        let missing = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getBeatmap", "name": "Missing" }),
        );
        assert!(missing.is_null());
        let selected = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.selectBeatmap", "name": "Hard" }),
        );
        assert_eq!(selected["value"], true);
        let current = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.beatmap" }),
        );
        assert_eq!(current["version"], "Hard");
        let hit_objects = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.hitObjects" }),
        );
        assert_eq!(hit_objects["hitObjects"].as_array().unwrap().len(), 2);
        let control_points = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.controlPoints" }),
        );
        assert_eq!(control_points["controlPoints"].as_array().unwrap().len(), 3);
        let timing_points = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.timingPoints" }),
        );
        assert_eq!(timing_points["timingPoints"].as_array().unwrap().len(), 2);
        let ticks = run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.timingTicks",
                "startTime": 0,
                "endTime": 2200,
                "snapDivisor": 1
            }),
        );
        assert!(!ticks["ticks"].as_array().unwrap().is_empty());

        let single = dir.join("a.osu");
        let file_loaded = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.loadBeatmapFile", "path": single.to_string_lossy() }),
        );
        assert_eq!(file_loaded["hitObjects"], 2);
        let current = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.beatmap" }),
        );
        assert_eq!(current["version"], "Easy");
        let _ = std::fs::remove_dir_all(&dir);
    }
    #[test]
    fn edits_sprite_commands_state_and_bounds() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let handle = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer.createSprite", "layer": "Foreground", "path": "sb/dot.png",
                "origin": "Centre", "position": { "x": 320, "y": 240 }
            }),
        );
        let layer = handle["layer"].as_u64().unwrap();
        let sprite = handle["sprite"].as_u64().unwrap();
        run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.command", "kind": "move", "layer": layer, "sprite": sprite,
                "startTime": 0, "endTime": 1000, "easing": "None",
                "startValue": { "kind": "vector2", "value": { "x": 0, "y": 0 } },
                "endValue": { "kind": "vector2", "value": { "x": 100, "y": 0 } }
            }),
        );
        run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.command", "kind": "fade", "layer": layer, "sprite": sprite,
                "startTime": 0, "endTime": 1000,
                "start": 0, "end": 1,
                "easing": [0.42, 0.0, 0.58, 1.0]
            }),
        );
        let state = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.stateAt", "layer": layer, "sprite": sprite, "time": 500 }),
        );
        assert_eq!(state["position"]["x"], 50.0);
        assert!((state["opacity"].as_f64().unwrap() - 0.5).abs() < 0.15);

        let commands = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.commands", "layer": layer, "sprite": sprite }),
        );
        assert_eq!(commands["commands"].as_array().unwrap().len(), 2);
        let fade = commands["commands"]
            .as_array()
            .unwrap()
            .iter()
            .find(|command| command["kind"] == "fade")
            .unwrap();
        assert_eq!(
            fade["easing"],
            serde_json::json!({ "x1": 0.42, "y1": 0.0, "x2": 0.58, "y2": 1.0 })
        );
        assert_eq!(fade["start"]["kind"], "scalar");

        let stats = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.commandStats", "layer": layer, "sprite": sprite }),
        );
        assert_eq!(stats["commandCount"], 2);
        assert_eq!(stats["commandCost"], 2.0);
        assert_eq!(stats["startTime"], 0.0);
        assert_eq!(stats["endTime"], 1000.0);
        assert_eq!(stats["hasMoveCommand"], true);
        assert_eq!(stats["hasFadeCommand"], true);
        assert_eq!(stats["hasIncompatibleCommands"], false);
        assert_eq!(stats["hasOverlappedCommands"], false);
        let active = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.isActive", "layer": layer, "sprite": sprite, "time": 500 }),
        );
        assert_eq!(active["value"], true);
        let inactive = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.isActive", "layer": layer, "sprite": sprite, "time": 1500 }),
        );
        assert_eq!(inactive["value"], false);
        let range = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.timeRange", "layer": layer, "sprite": sprite }),
        );
        assert_eq!(range["start"], 0.0);
        assert_eq!(range["end"], 1000.0);
        let bounds = run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.inScreenBounds", "layer": layer, "sprite": sprite,
                "time": 500, "size": { "x": 100, "y": 100 }
            }),
        );
        assert_eq!(bounds["value"], true);

        let updated = run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.setInitialState", "layer": layer, "sprite": sprite,
                "name": "Dot", "texturePath": "sb/new.png", "position": { "x": 10, "y": 20 },
                "exclude": true, "commandSplitThreshold": 5, "opacity": 0.5
            }),
        );
        assert_eq!(updated["name"], "Dot");
        assert_eq!(updated["texturePath"], "sb/new.png");
        assert_eq!(updated["position"]["x"], 10.0);
        assert_eq!(updated["exclude"], true);
        assert_eq!(updated["commandSplitThreshold"], 5.0);
        assert_eq!(updated["opacity"], 0.5);
        run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.setName", "layer": layer, "sprite": sprite, "name": "Renamed" }),
        );
        run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.setExclude", "layer": layer, "sprite": sprite, "exclude": false }),
        );
        let info = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.info", "layer": layer, "sprite": sprite }),
        );
        assert_eq!(info["name"], "Renamed");
        assert_eq!(info["exclude"], false);

        let cleared = run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.clearCommands", "layer": layer, "sprite": sprite,
                "kind": "fade", "fromTime": 200, "toTime": 800, "cleanCut": true
            }),
        );
        assert_eq!(cleared["value"], true);
        let stats = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.commandStats", "layer": layer, "sprite": sprite }),
        );
        let fade_stats = stats["byKind"]
            .as_array()
            .unwrap()
            .iter()
            .find(|entry| entry["kind"] == "fade")
            .unwrap();
        assert_eq!(fade_stats["count"], 2);
        let cleared_all = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.clearAllCommands", "layer": layer, "sprite": sprite }),
        );
        assert_eq!(cleared_all["value"], true);
        let empty = run(
            &mut runtime,
            serde_json::json!({ "op": "Sprite.commands", "layer": layer, "sprite": sprite }),
        );
        assert!(empty["commands"].as_array().unwrap().is_empty());
    }
    fn write_test_wav(path: &std::path::Path, sample_rate: u32) {
        let samples = sample_rate;
        let data_len = samples * 2;
        let mut bytes = Vec::with_capacity(44 + data_len as usize);
        bytes.extend_from_slice(b"RIFF");
        bytes.extend_from_slice(&(36 + data_len).to_le_bytes());
        bytes.extend_from_slice(b"WAVEfmt ");
        bytes.extend_from_slice(&16u32.to_le_bytes());
        bytes.extend_from_slice(&1u16.to_le_bytes());
        bytes.extend_from_slice(&1u16.to_le_bytes());
        bytes.extend_from_slice(&sample_rate.to_le_bytes());
        bytes.extend_from_slice(&(sample_rate * 2).to_le_bytes());
        bytes.extend_from_slice(&2u16.to_le_bytes());
        bytes.extend_from_slice(&16u16.to_le_bytes());
        bytes.extend_from_slice(b"data");
        bytes.extend_from_slice(&data_len.to_le_bytes());
        for index in 0..samples {
            let phase = 2.0 * std::f32::consts::PI * 440.0 * index as f32 / sample_rate as f32;
            let sample = (phase.sin() * 16000.0) as i16;
            bytes.extend_from_slice(&sample.to_le_bytes());
        }
        std::fs::write(path, bytes).unwrap();
    }

    #[test]
    fn configures_generator_context_random_fft_and_paths() {
        let dir = std::env::temp_dir().join("osbtk_g6_context_test");
        let _ = std::fs::remove_dir_all(&dir);
        let project = dir.join("project");
        let mapset = dir.join("mapset");
        std::fs::create_dir_all(&project).unwrap();
        std::fs::create_dir_all(&mapset).unwrap();
        std::fs::write(project.join("notes.txt"), "project text").unwrap();
        std::fs::write(mapset.join("map.txt"), "mapset text").unwrap();
        write_test_wav(&mapset.join("song.wav"), 8000);
        let png: [u8; 69] = [
            137, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82, 0, 0, 0, 1, 0, 0, 0, 1,
            8, 6, 0, 0, 0, 31, 21, 196, 137, 0, 0, 0, 13, 73, 68, 65, 84, 120, 156, 99, 248, 255,
            255, 63, 0, 5, 254, 2, 254, 168, 103, 53, 223, 0, 0, 0, 0, 73, 69, 78, 68, 174, 66, 96,
            130,
        ];
        std::fs::write(mapset.join("dot.png"), png).unwrap();

        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let info = run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.configureContext",
                "name": "Effect",
                "baseName": "effect",
                "projectPath": project.to_string_lossy(),
                "mapsetPath": mapset.to_string_lossy(),
                "storyboardFolder": "sb",
                "multithreaded": true,
                "randomSeed": 42
            }),
        );
        assert_eq!(info["name"], "Effect");
        assert_eq!(info["baseName"], "effect");
        assert_eq!(info["storyboardFolder"], "sb");
        assert_eq!(info["multithreaded"], true);
        assert_eq!(info["randomSeed"], 42);
        assert_eq!(info["mapsetPath"], mapset.to_string_lossy().as_ref());
        assert_eq!(info["projectPath"], project.to_string_lossy().as_ref());

        let seeded = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.seed", "seed": 1234 }),
        );
        assert_eq!(seeded["seed"], 1234);
        let seed = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.randomSeed" }),
        );
        assert_eq!(seed["seed"], 1234);
        let first = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.random", "min": 0, "max": 1 }),
        )["value"]
            .as_f64()
            .unwrap();
        let first_int = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.randomInt", "min": 5, "max": 10 }),
        )["value"]
            .as_i64()
            .unwrap();
        assert!((5..10).contains(&first_int));
        run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.seed", "seed": 1234 }),
        );
        let repeated = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.random", "min": 0, "max": 1 }),
        )["value"]
            .as_f64()
            .unwrap();
        assert_eq!(first, repeated);
        let repeated_int = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.randomInt", "min": 5, "max": 10 }),
        )["value"]
            .as_i64()
            .unwrap();
        assert_eq!(first_int, repeated_int);

        let duration = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.loadAudio", "path": mapset.join("song.wav").to_string_lossy() }),
        );
        assert!((duration["audioDuration"].as_f64().unwrap() - 1000.0).abs() < 1.0);
        let frequency = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getFftFrequency" }),
        );
        assert_eq!(frequency["value"], 8000.0);
        let custom = run(
            &mut runtime,
            serde_json::json!({ "op": "Audio.getFftFrequency", "customFrequency": 1000 }),
        );
        assert_eq!(custom["value"], 1000.0);
        let legacy_fft = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getFft", "time": 0, "magnitudes": 8 }),
        );
        assert_eq!(legacy_fft["magnitudes"].as_array().unwrap().len(), 8);
        let advanced_fft = run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.getFft", "time": 0, "magnitudes": 8,
                "floatingPointValues": 64, "lengthMultiplier": 2,
                "frequencyCutoff": 2000, "easing": "None"
            }),
        );
        assert_eq!(advanced_fft["magnitudes"].as_array().unwrap().len(), 16);
        assert!(advanced_fft["magnitudes"]
            .as_array()
            .unwrap()
            .iter()
            .any(|value| value.as_f64().unwrap() > 0.0));

        run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.addDependency", "path": "notes.txt" }),
        );
        let watched = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.isWatched", "path": "notes.txt" }),
        );
        assert_eq!(watched["value"], true);
        let not_watched = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.isWatched", "path": "missing.txt" }),
        );
        assert_eq!(not_watched["value"], false);
        run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.log", "text": "one" }),
        );
        run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.log", "text": "two" }),
        );
        let log = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.logText" }),
        );
        assert_eq!(log["value"], "one\ntwo\n");
        run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.setLog", "text": "reset" }),
        );
        let log = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.logText" }),
        );
        assert_eq!(log["value"], "reset\n");

        let project_text = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.readProjectFile", "path": "notes.txt" }),
        );
        assert_eq!(project_text["value"], "project text");
        let mapset_text = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.readMapsetFile", "path": "map.txt" }),
        );
        assert_eq!(mapset_text["value"], "mapset text");
        let bitmap = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getMapsetBitmap", "path": "dot.png" }),
        );
        assert_eq!(bitmap["found"], true);
        assert_eq!(bitmap["width"], 1.0);
        assert_eq!(bitmap["height"], 1.0);
        let project_bitmap = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getProjectBitmap", "path": "notes.txt" }),
        );
        assert_eq!(project_bitmap["found"], false);
        let any_bitmap = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getBitmap", "path": mapset.join("dot.png").to_string_lossy() }),
        );
        assert_eq!(any_bitmap["found"], true);

        let context = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.contextInfo" }),
        );
        assert_eq!(context["log"], "reset\n");
        assert_eq!(context["dependencies"][0], "notes.txt");
        assert_eq!(context["audioSampleRate"], 8000.0);
        assert_eq!(context["randomSeed"], 1234);
        let _ = std::fs::remove_dir_all(&dir);
    }

    #[test]
    fn writes_sprites_and_samples_as_osb_with_settings() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let layer = runtime
            .storyboard
            .ensure_layer(osb_runtime::storyboarding::OsbLayer::Foreground);
        let sprite = runtime
            .storyboard
            .layer(osb_runtime::storyboarding::OsbLayer::Foreground)
            .create_sprite("sb/dot.png", OsbOrigin::Centre);
        sprite.initial_position = Vec2::new(10.26, 40.74);
        sprite.command_split_threshold = 2.0;
        for index in 0..3 {
            let start = index as f64 * 100.0;
            sprite.fade(
                start,
                start + 100.0,
                0.0,
                1.0,
                osb_runtime::animations::OsbEasing::None,
            );
        }
        let sample_layer = runtime
            .storyboard
            .layer(osb_runtime::storyboarding::OsbLayer::Foreground);
        sample_layer.create_sample("audio/hit.wav", 100.4, 80.0);

        let written = run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.writeOsb",
                "layer": layer,
                "sprite": 0,
                "exportSettings": {
                    "useFloatForTime": false,
                    "numberPrecision": 1
                }
            }),
        );
        let text = written["value"].as_str().unwrap();
        assert_eq!(text.matches("Sprite,Foreground").count(), 2, "{text}");
        assert!(
            text.contains("Sprite,Foreground,Centre,\"sb/dot.png\",10.3,40.7"),
            "{text}"
        );
        assert!(text.contains("F,0,0,100,0,1"), "{text}");

        let sample = run(
            &mut runtime,
            serde_json::json!({
                "op": "Sample.writeOsb",
                "layer": layer,
                "sample": 0,
                "exportSettings": { "useFloatForTime": false }
            }),
        );
        assert_eq!(
            sample["value"].as_str().unwrap(),
            "Sample,100,Foreground,\"audio/hit.wav\",80\n"
        );
    }
}

#[cfg(test)]
mod world_timeline_tests {
    use super::*;
    use serde_json::json;

    fn runtime_call(runtime: &mut OsbTKRuntime, value: Value) -> Value {
        serde_json::from_str(&runtime_exec(runtime, &value.to_string())).unwrap()
    }

    fn osu(version: &str, beat_ms: i32) -> Value {
        let text = format!(
            "osu file format v14\n\n[General]\nAudioFilename: audio.mp3\n[Metadata]\nTitle:Song\nArtist:Artist\nCreator:Mapper\nVersion:{version}\n[Difficulty]\nHPDrainRate:5\nCircleSize:4\nOverallDifficulty:6\nApproachRate:8\nSliderMultiplier:1.4\nSliderTickRate:1\n[TimingPoints]\n0,{beat_ms},4,1,1,100,1,0\n[HitObjects]\n256,192,1000,1,0,0:0:0:0:\n"
        );
        serde_json::to_value(Beatmap::from(&parse_osu(&text).unwrap())).unwrap()
    }

    #[test]
    fn runtime_allows_many_scenes_but_only_one_world() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let first = runtime_call(&mut runtime, json!({ "op": "Generator.createScene2d" }));
        assert!(first["isObject"] != true);
        assert!(first["root"].is_object());
        let world = runtime_call(
            &mut runtime,
            json!({ "op": "Generator.createWorld", "name": "main" }),
        );
        assert_eq!(world["name"], "main");
        let second = runtime_call(&mut runtime, json!({ "op": "Generator.createScene3d" }));
        assert!(second["nodes"].is_array());
        let scenes = runtime_call(&mut runtime, json!({ "op": "Generator.scenes" }));
        assert_eq!(scenes["count"], 2);
        let duplicate = runtime_call(&mut runtime, json!({ "op": "Generator.createWorld" }));
        assert!(duplicate["error"].is_string(), "duplicate = {duplicate}");
        let world_now = runtime_call(&mut runtime, json!({ "op": "Generator.world" }));
        assert_eq!(world_now["world"]["scenes"].as_array().unwrap().len(), 2);
    }

    #[test]
    fn generator_queries_follow_active_timeline_mapset_and_difficulty() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        runtime_call(&mut runtime, json!({ "op": "Generator.createWorld" }));
        let timeline = runtime_call(
            &mut runtime,
            json!({ "op": "Generator.createTimeline", "name": "context" }),
        );
        assert_eq!(timeline["name"], "context");
        let assigned = runtime_call(
            &mut runtime,
            json!({
                "op": "Generator.assignMapset",
                "mapset": { "name": "set", "beatmaps": [osu("Easy", 500), osu("Hard", 400)] }
            }),
        );
        assert_eq!(assigned["activeMapset"], "set");
        assert_eq!(assigned["activeDifficulty"], "Easy");
        assert_eq!(
            runtime_call(&mut runtime, json!({ "op": "Generator.bpmAt", "time": 0 }))["value"],
            120.0
        );
        let selected = runtime_call(
            &mut runtime,
            json!({ "op": "Generator.selectDifficulty", "difficulty": "Hard" }),
        );
        assert_eq!(selected["value"], true);
        assert_eq!(
            runtime_call(&mut runtime, json!({ "op": "Generator.bpmAt", "time": 0 }))["value"],
            150.0
        );
        let beatmap = runtime_call(&mut runtime, json!({ "op": "Generator.beatmap" }));
        assert_eq!(beatmap["version"], "Hard");
        assert_eq!(beatmap["title"], "Song");
        let info = runtime_call(
            &mut runtime,
            json!({ "op": "Generator.activeContext", "time": 0 }),
        );
        assert_eq!(info["activeDifficulty"], "Hard");
        assert!((info["bpm"].as_f64().unwrap() - 150.0).abs() < 1e-6);
        let existing = runtime_call(
            &mut runtime,
            json!({ "op": "Generator.selectBeatmap", "name": "Easy" }),
        );
        assert_eq!(existing["value"], true);
        assert_eq!(
            runtime_call(&mut runtime, json!({ "op": "Generator.bpmAt", "time": 0 }))["value"],
            120.0
        );
    }
}
