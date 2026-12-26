//! The stateful `Runtime` handle and its JSON operations (`osbtk_runtime_exec`):
//! layers/sprites, the command surface, beatmap loading/queries and sprite
//! sampling - the storyboard API from other languages. Responses are serialized
//! from the typed `osb-api` models; requests accept the string enums from the
//! OpenAPI contract and, for compatibility, their legacy numeric ids.

use std::collections::HashMap;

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
use osb_runtime::storyboarding::spans;
use osb_runtime::storyboarding::{
    ActiveSpan, CommandType, LayerHandle as RuntimeLayerHandle, OsbLayer, OsbLoopType, OsbOrigin,
    OsbSprite, ParameterType, SpriteHandle, Storyboard,
};
use serde_json::Value;

use crate::json::{apply_easing, easing, enum_field};
use crate::{error_json, to_json};

mod gameplay;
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
    /// Top-level stored value index by object id.
    node_index2d: HashMap<u64, usize>,
    node_index3d: HashMap<u64, usize>,
    /// Backing storyboard sprite by plain layer-object id.
    backing_sprites: HashMap<u64, SpriteHandle>,
    /// The command sampling baked layer objects use (`Generator.configureSampling*`).
    sampling: osb_api::CommandSampling,
    generator_cameras: Vec<SceneCameraValue>,
    /// Shared memory/disk cache session owned by this runtime.
    cache: osb_runtime::cache::CacheSession,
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
            node_index2d: HashMap::new(),
            node_index3d: HashMap::new(),
            backing_sprites: HashMap::new(),
            sampling: osb_api::CommandSampling::default(),
            generator_cameras: Vec::new(),
            cache: osb_runtime::cache::CacheSession::new(),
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

impl Drop for OsbTKRuntime {
    fn drop(&mut self) {
        let _ = self.cache.release();
    }
}

/// Runs a JSON request against a runtime handle while forwarding progress events.
pub fn runtime_exec_with_progress(
    runtime: &mut OsbTKRuntime,
    request: &str,
    mut callback: impl FnMut(&str) + 'static,
) -> String {
    let operation = crate::exec::request_operation(request);
    osb_core::progress::with_progress(
        &operation,
        move |event| {
            if let Ok(json) = serde_json::to_string(event) {
                callback(&json);
            }
        },
        || {
            osb_core::progress::report("start", 0.0, Some(1.0));
            let result = runtime_exec(runtime, request);
            osb_core::progress::report("complete", 1.0, Some(1.0));
            result
        },
    )
}

include!(concat!(env!("OUT_DIR"), "/runtime_op_names.rs"));

/// Whether the runtime handles `op` itself; every other operation is a pure
/// function of its request and runs through the stateless dispatcher.
pub(crate) fn needs_runtime(op: &str) -> bool {
    let tag = op.split_once('.').map_or(op, |(tag, _)| tag);
    layer_objects::object_dimension(tag).is_some()
        || RUNTIME_OP_NAMES.binary_search(&op).is_ok()
        || op.starts_with("Generator.configureSampling")
        || crate::generate::FACTORIES.contains(&op)
        || is_sprite_easing_at(op)
}

/// Runs a binary wire request against a runtime handle and returns framed
/// binary response bytes.
///
/// Operations the runtime does not handle itself (pure functions such as the
/// `Beatmap.*` queries) skip the JSON value tree and decode straight into
/// their typed request; runtime operations decode into a value tree once.
pub fn runtime_exec_binary(runtime: &mut OsbTKRuntime, request: &[u8]) -> Vec<u8> {
    let head = match crate::wire_de::request_head(request) {
        Ok(head) => head,
        Err(error) => return crate::exec::json_result_frame(&error_json(&error)),
    };
    let operation = head.operation().unwrap_or_default();
    if !needs_runtime(&operation) {
        if let Some(response) = crate::exec::try_exec_binary_typed(request, &head) {
            return response;
        }
    }
    let mut value: Value = match crate::wire_de::decode_value_bytes(request) {
        Ok(value) => value,
        Err(error) => return crate::exec::json_result_frame(&error_json(&error)),
    };
    if let Some(object) = value.as_object_mut() {
        object
            .entry("op")
            .or_insert_with(|| Value::String(operation.clone()));
    }
    crate::exec::json_result_frame(&runtime_exec_value(runtime, value))
}

/// Runs a JSON request against a runtime handle.
pub fn runtime_exec(runtime: &mut OsbTKRuntime, request: &str) -> String {
    let value: Value = match serde_json::from_str(request) {
        Ok(value) => value,
        Err(error) => return error_json(&error.to_string()),
    };
    runtime_exec_value(runtime, value)
}

/// Runs a request value against a runtime handle.
fn runtime_exec_value(runtime: &mut OsbTKRuntime, value: Value) -> String {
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
        "Layer2d.createGameplayHitobjects2d" | "Layer3d.createGameplayHitobjects3d" => {
            gameplay::create_hitobjects(runtime, &value)
        }
        "Layer2d.createGameplayCursor2d" | "Layer3d.createGameplayCursor3d" => {
            gameplay::create_autopilot_cursor(runtime, &value)
        }
        "Layer2d.createGameplaySpinners2d" | "Layer3d.createGameplaySpinners3d" => {
            gameplay::create_spinner(runtime, &value)
        }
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
        "Generator.clearCache" => {
            match osb_runtime::cache::clear_shared().and_then(|_| runtime.cache.clear()) {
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
        "Layer.createGameplayHitobjects" => gameplay::create_hitobjects(runtime, &value),
        "Layer.createGameplayCursor" => gameplay::create_autopilot_cursor(runtime, &value),
        "Layer.createGameplaySpinners" => gameplay::create_spinner(runtime, &value),
        "Sprite.switchTexture" => switch_texture(runtime, &value),
        "Layer.reverseDepth" => group_reverse_depth(runtime, &value),
        "Layer.configure" => layer_configure(runtime, &value),
        "EffectLayer.addEffect" | "EffectLayer2d.addEffect" | "EffectLayer3d.addEffect" => {
            add_effect(runtime, &value)
        }
        "EffectLayer.addEffects" | "EffectLayer2d.addEffects" | "EffectLayer3d.addEffects" => {
            add_effects(runtime, &value)
        }
        "EffectLayer.removeEffect"
        | "EffectLayer2d.removeEffect"
        | "EffectLayer3d.removeEffect" => remove_effect(runtime, &value),
        "EffectLayer.removeEffects"
        | "EffectLayer2d.removeEffects"
        | "EffectLayer3d.removeEffects" => remove_effects(runtime, &value),
        "EffectLayer.getEffect" | "EffectLayer2d.getEffect" | "EffectLayer3d.getEffect" => {
            get_effect(runtime, &value)
        }
        "EffectLayer.getEffects" | "EffectLayer2d.getEffects" | "EffectLayer3d.getEffects" => {
            get_effects(runtime, &value)
        }
        "StoryboardObjectGenerator.createEffectLayer"
        | "StoryboardObjectGenerator.getEffectLayer" => create_effect_layer(runtime, &value),
        "StoryboardObjectGenerator.createEffectLayer2d"
        | "StoryboardObjectGenerator.getEffectLayer2d" => create_effect_layer2d(runtime, &value),
        "StoryboardObjectGenerator.createEffectLayer3d"
        | "StoryboardObjectGenerator.getEffectLayer3d" => create_effect_layer3d(runtime, &value),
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
        op if is_sprite_easing_at(op) => sprite_easing_at(runtime, &value, op),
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
        other => {
            let response = if crate::exec::has_direct_text_path(other) {
                crate::exec::exec(&value.to_string())
            } else {
                crate::exec::exec_value(value)
            };
            if response.contains("unknown op") {
                error_json(&format!("unknown runtime op: {other}"))
            } else {
                response
            }
        }
    }
}

fn parse_runtime<T: serde::de::DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

fn error_response(message: impl Into<String>) -> String {
    error_json(&message.into())
}

mod scene;
use scene::*;
mod context;
use context::*;
mod mapset;
use mapset::*;
mod lookup;
mod scenes;
use lookup::*;
use scenes::*;
mod commands;
use commands::*;
mod samples;
use samples::*;
mod groups;
use groups::*;
mod generator;
use generator::*;
mod info;
use info::*;
mod state;
use state::*;
mod configure;
use configure::*;
mod effects;
use effects::*;

#[cfg(test)]
mod tests;

#[cfg(test)]
mod transaction_tests;

#[cfg(test)]
mod world_timeline_tests;

mod args;
use args::*;
