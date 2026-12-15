//! The stateful `Runtime` handle and its JSON operations (`osbtk_runtime_exec`):
//! layers/sprites, the command surface, beatmap loading/queries and sprite
//! sampling - the storyboard API from other languages. Responses are serialized
//! from the typed `osb-api` models; requests accept the string enums from the
//! OpenAPI contract and, for compatibility, their legacy numeric ids.

use osb_api::{
    AnimationMeta, AudioDurationResult, Beatmap, BeatmapsResult, BitmapInfo, BoolResult,
    CommandKindStats, ControlPoint, ControlPointsResult, FftResult, FrameIndexResult,
    GeneratorContextInfo, Handle, HitObject, HitObjectsResult, ImportOsbResult, IntResult,
    LayerHandle, LoadBeatmapResult, OkResult, RandomResult, SampleHandle, SampleInfo,
    SamplesResult, ScalarResult, SeedResult, SegmentCleanResult, SegmentDiscardResult,
    SegmentIndexesResult, SpriteCommandStats, SpriteCommandsResult, SpriteCountResult, SpriteInfo,
    SpriteState, SpritesResult, Storyboard as ApiStoryboard, StoryboardCommandKind, StoryboardLoop,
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
    CommandType, LayerHandle as RuntimeLayerHandle, OsbLayer, OsbLoopType, OsbOrigin,
    ParameterType, SpriteHandle, Storyboard,
};
use serde_json::Value;

use crate::json::{apply_easing, easing, enum_field};
use crate::{error_json, to_json};

/// An opaque handle to a live runtime: the effect context (beatmap, audio, RNG)
/// plus the storyboard being built.
pub struct OsbTKRuntime {
    context: Context,
    storyboard: Storyboard,
    transaction_stack: Vec<Storyboard>,
}

impl OsbTKRuntime {
    pub fn new(width: f32, height: f32) -> Self {
        OsbTKRuntime {
            context: Context::new(width, height),
            storyboard: Storyboard::new(),
            transaction_stack: Vec::new(),
        }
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
    match value.get("op").and_then(Value::as_str).unwrap_or("") {
        "Generator.importOsb" => import_osb(runtime, &value),
        "Generator.createLayer" | "Generator.getLayer" => layer_handle(runtime, &value),
        "Generator.createSegment" => generator_create_segment(runtime, &value),
        "Generator.generate" => to_json(&ApiStoryboard::from(&runtime.storyboard)),
        "Animation.info" => animation_info(runtime, &value),
        "Animation.frameAt" => animation_frame_at(runtime, &value),
        "Animation.loopDuration" => animation_loop_duration(runtime, &value),
        "Animation.endTime" => animation_end_time(runtime, &value),
        "Animation.texturePathAt" => animation_texture_path_at(runtime, &value),
        "Sample.create" => create_sample(runtime, &value),
        "Sample.info" => sample_info(runtime, &value),
        "Sample.setExclude" => sample_set_exclude(runtime, &value),
        "Sample.writeOsb" => sample_write_osb(runtime, &value),
        "Generator.beginTransaction" => {
            runtime.begin_transaction();
            to_json(&OkResult { ok: true })
        }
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
        "Generator.layerHandle" => layer_handle(runtime, &value),
        "Layer.createSprite" => create_sprite(runtime, &value),
        "Layer.sprites" => layer_sprites(runtime, &value),
        "Layer.samples" => layer_samples(runtime, &value),
        "Layer.createAnimation" => create_animation(runtime, &value),
        "Sprite.command" => command(runtime, &value),
        "Sprite.startLoopGroup" => start_loop_group(runtime, &value),
        "Sprite.endGroup" => end_group(runtime, &value),
        "Sprite.startTriggerGroup" => start_trigger_group(runtime, &value),
        "Layer.createSample" => create_sample(runtime, &value),
        "Layer.createSegment" => create_segment(runtime, &value),
        "Layer.reverseDepth" => segment_reverse_depth(runtime, &value),
        "Layer.addIndex" => segment_add_index(runtime, &value),
        "Layer.indexes" => segment_indexes(runtime, &value),
        "Layer.changePosition" => segment_change_position(runtime, &value),
        "Layer.moveToTop" => segment_move_to_top(runtime, &value),
        "Layer.moveToBottom" => segment_move_to_bottom(runtime, &value),
        "Layer.clean" => segment_clean(runtime, &value),
        "Layer.discard" => segment_discard(runtime, &value),
        "Layer.discardSprite" => segment_discard_sprite(runtime, &value),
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
        "Sprite.writeOsb" => sprite_write_osb(runtime, &value),
        "Generator.random" => random(runtime, &value),
        "Core.applyEasing" => apply_easing(&value),
        "Generator.spriteCount" => to_json(&SpriteCountResult {
            sprite_count: runtime.storyboard.sprite_count(),
        }),
        "Generator.storyboard" => to_json(&ApiStoryboard::from(&runtime.storyboard)),

        "Audio.audioDuration" => to_json(&AudioDurationResult {
            audio_duration: runtime.context.audio_duration(),
        }),
        other => error_json(&format!("unknown runtime op: {other}")),
    }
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

/// A sprite/sample creation target: a segment handle or a layer name.
enum LayerTarget {
    Handle(usize),
    Name(String),
}

fn layer_target(value: &Value) -> Option<LayerTarget> {
    if let Some(id) = value.get("layerHandle").and_then(Value::as_u64) {
        return Some(LayerTarget::Handle(id as usize));
    }
    value
        .get("layer")
        .and_then(Value::as_str)
        .map(|name| LayerTarget::Name(name.to_string()))
}

fn osb_layer(value: &Value) -> OsbLayer {
    if let Some(layer) = enum_field::<ApiLayer>(value, "osbLayer") {
        return layer;
    }
    match value.get("osbLayer").and_then(Value::as_u64).unwrap_or(0) {
        1 => OsbLayer::Fail,
        2 => OsbLayer::Pass,
        3 => OsbLayer::Foreground,
        4 => OsbLayer::Overlay,
        _ => OsbLayer::Background,
    }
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
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("Generator.importOsb requires `text`");
    };
    osb_runtime::storyboarding::import_osb(&mut runtime.storyboard, text);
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
            to_json(&summary)
        }
        Err(error) => error_json(&error.to_string()),
    }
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
            to_json(&summary)
        }
        Err(error) => error_json(&error.to_string()),
    }
}

fn load_mapset(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator.loadMapset requires `path`");
    };
    let entries = match std::fs::read_dir(path) {
        Ok(entries) => entries,
        Err(error) => return error_json(&format!("cannot read mapset directory: {error}")),
    };
    let mut files = Vec::new();
    for entry in entries.flatten() {
        let file_path = entry.path();
        let is_osu = file_path
            .extension()
            .and_then(|extension| extension.to_str())
            .is_some_and(|extension| extension.eq_ignore_ascii_case("osu"));
        if is_osu && file_path.is_file() {
            files.push(file_path);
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

fn layer_handle(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(name) = value.get("name").and_then(Value::as_str) else {
        return error_json("Generator.layerHandle requires `name`");
    };
    let handle = runtime.storyboard.layer_handle(name);
    to_json(&LayerHandle { layer: handle.0 })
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
            let segment = RuntimeLayerHandle(id);
            if with_position {
                storyboard.create_sprite_at(
                    segment,
                    path.to_string(),
                    origin,
                    vec2(value, "position"),
                )
            } else {
                storyboard.create_sprite(segment, path.to_string(), origin)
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

fn command(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.command requires `layer`/`sprite`");
    };
    let mut owned = value.clone();
    for (typed, raw) in [("startValue", "start"), ("endValue", "end")] {
        if let Some(typed_value) = value.get(typed) {
            if let Ok(parsed) = serde_json::from_value::<osb_api::CommandValue>(typed_value.clone())
            {
                owned[raw] = command_value_to_raw(&parsed);
            }
        }
    }
    let value = &owned;
    let start = scalar(value, "startTime");
    let end = value
        .get("endTime")
        .and_then(Value::as_f64)
        .unwrap_or(start);
    let easing = easing(value);
    let commands = &mut runtime.storyboard;
    let kind_name = value.get("kind").and_then(Value::as_str).unwrap_or("");
    match kind_name {
        "move" => commands.move_(
            handle,
            start,
            end,
            vec2(value, "start"),
            vec2(value, "end"),
            easing,
        ),
        "moveX" => commands.move_x(
            handle,
            start,
            end,
            scalar(value, "start"),
            scalar(value, "end"),
            easing,
        ),
        "moveY" => commands.move_y(
            handle,
            start,
            end,
            scalar(value, "start"),
            scalar(value, "end"),
            easing,
        ),
        "scale" => commands.scale(
            handle,
            start,
            end,
            scalar(value, "start"),
            scalar(value, "end"),
            easing,
        ),
        "scaleVec" => commands.scale_vec(
            handle,
            start,
            end,
            vec2(value, "start"),
            vec2(value, "end"),
            easing,
        ),
        "rotate" => commands.rotate(
            handle,
            start,
            end,
            scalar(value, "start"),
            scalar(value, "end"),
            easing,
        ),
        "fade" => commands.fade(
            handle,
            start,
            end,
            scalar(value, "start"),
            scalar(value, "end"),
            easing,
        ),
        "color" => commands.color(
            handle,
            start,
            end,
            color4(value, "start"),
            color4(value, "end"),
            easing,
        ),
        "colorHsb" => commands.color_hsb(
            handle,
            start,
            end,
            color4(value, "start"),
            color4(value, "end"),
            easing,
        ),
        "anchor" => commands.anchor(
            handle,
            start,
            end,
            vec2(value, "start"),
            vec2(value, "end"),
            easing,
        ),
        "flipH" | "flipV" | "additive" | "parameter" => {
            let kind = value.get("kind").and_then(Value::as_str).unwrap_or("");
            let parameter = match kind {
                "flipH" => ParameterType::FlipHorizontal,
                "flipV" => ParameterType::FlipVertical,
                "additive" => ParameterType::Additive,
                _ => parameter_type(value),
            };
            commands.parameter(
                handle,
                start,
                end,
                parameter,
                scalar(value, "start"),
                scalar(value, "end"),
                easing,
            )
        }
        other => return error_json(&format!("unknown command: {other}")),
    }
    if let Some(cubic) = value
        .get("cubicBezier")
        .and_then(|value| serde_json::from_value::<[f64; 4]>(value.clone()).ok())
    {
        if let Some(kind) = runtime_command_kind(kind_name) {
            runtime
                .storyboard
                .sprite_mut(handle)
                .set_last_cubic_bezier(kind, Some(cubic));
        }
    }
    to_json(&OkResult { ok: true })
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
        .segment(handle)
        .sprites()
        .iter()
        .enumerate()
        .map(|(index, sprite)| sprite_info_value(handle.0, index, sprite))
        .collect();
    to_json(&SpritesResult { sprites })
}

fn layer_samples(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.samples requires `layer`");
    };
    let samples: Vec<SampleInfo> = runtime
        .storyboard
        .segment(handle)
        .samples()
        .iter()
        .enumerate()
        .map(|(index, sample)| SampleInfo {
            layer: handle.0,
            sample: index,
            path: sample.path.clone(),
            time: sample.time,
            volume: sample.volume,
            exclude: sample.exclude,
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
        path: sample.path.clone(),
        time: sample.time,
        volume: sample.volume,
        exclude: sample.exclude,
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
    let sprite = runtime.storyboard.sprite(handle);
    let layer = runtime
        .storyboard
        .segment(RuntimeLayerHandle(handle.layer))
        .osb_layer()
        .name();
    let settings = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    to_json(&StringResult {
        value: osb_runtime::optimize::export_sprite_osb(layer, sprite, &settings),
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
        .segment(RuntimeLayerHandle(handle.layer))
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

fn generator_create_segment(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(parent) = value
        .get("parent")
        .and_then(|parent| parent.get("layer"))
        .and_then(Value::as_u64)
    else {
        return error_json("Generator.createSegment requires `parent`");
    };
    let handle = runtime
        .storyboard
        .create_segment(RuntimeLayerHandle(parent as usize));
    to_json(&LayerHandle { layer: handle.0 })
}

fn create_segment(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(parent) = layer_of(value) else {
        return error_json("Layer.createSegment requires `layer`");
    };
    let handle = runtime.storyboard.create_segment(parent);
    to_json(&LayerHandle { layer: handle.0 })
}

fn segment_reverse_depth(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.reverseDepth requires `layer`");
    };
    let flag = value.get("value").and_then(Value::as_bool).unwrap_or(false);
    runtime
        .storyboard
        .segment_mut(handle)
        .set_reverse_depth(flag);
    to_json(&OkResult { ok: true })
}

fn segment_add_index(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.addIndex requires `layer`");
    };
    runtime
        .storyboard
        .segment_mut(handle)
        .add_index(scalar(value, "index"));
    to_json(&OkResult { ok: true })
}

fn segment_indexes(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.indexes requires `layer`");
    };
    let segment = runtime.storyboard.segment(handle);
    to_json(&SegmentIndexesResult {
        indexes: segment.indexes().to_vec(),
        lowest: segment.lowest_index(),
        highest: segment.highest_index(),
    })
}

fn segment_change_position(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.changePosition requires `layer`");
    };
    runtime.storyboard.change_position(handle, osb_layer(value));
    to_json(&OkResult { ok: true })
}

fn segment_move_to_top(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.moveToTop requires `layer`");
    };
    runtime.storyboard.move_to_top(handle);
    to_json(&OkResult { ok: true })
}

fn segment_move_to_bottom(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.moveToBottom requires `layer`");
    };
    runtime.storyboard.move_to_bottom(handle);
    to_json(&OkResult { ok: true })
}

fn segment_clean(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.clean requires `layer`");
    };
    let removed = runtime.storyboard.clean(handle);
    to_json(&SegmentCleanResult { removed })
}

fn segment_discard(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.discard requires `layer`");
    };
    let layer_count = runtime.storyboard.discard(handle);
    to_json(&SegmentDiscardResult { layer_count })
}

fn segment_discard_sprite(runtime: &mut OsbTKRuntime, value: &Value) -> String {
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

fn sprite_state_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.stateAt requires `layer`/`sprite`");
    };
    let time = scalar(value, "time");
    let sprite = runtime.storyboard.sprite(handle);
    to_json(&SpriteState {
        position: sprite.position_at(time),
        scale: sprite.scale_at(time),
        rotation: sprite.rotation_at(time),
        opacity: sprite.opacity_at(time),
        additive: sprite.additive_at(time),
        color: sprite.color_at(time),
        anchor: sprite.anchor_at(time),
        flip_h: sprite.flip_h_at(time),
        flip_v: sprite.flip_v_at(time),
    })
}

fn sprite_info_value(
    layer: usize,
    sprite_index: usize,
    sprite: &osb_runtime::storyboarding::OsbSprite,
) -> SpriteInfo {
    let (start_time, end_time) = sprite.command_time_span().unwrap_or((0.0, 0.0));
    SpriteInfo {
        layer,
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

fn sprite_command_stats(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Sprite.commandStats requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.sprite(handle);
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
    let in_bounds = runtime.storyboard.sprite(handle).in_bounds_at(
        request.time,
        size,
        origin_offset,
        request.bounds,
    );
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

fn animation_info(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Animation.info requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.sprite(handle);
    if sprite.animation.is_none() {
        return error_json("the sprite is not an animation");
    }
    to_json(&sprite_info_value(handle.layer, handle.sprite, sprite))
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
        let value = run(
            &mut runtime,
            serde_json::json!({
                "op": "Generator.importOsb",
                "text": "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n"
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
    fn creates_segments_and_discards_sprites() {
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        let group = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.layerHandle", "name": "Group" }),
        );
        let group_id = group["layer"].as_u64().unwrap();
        let segment = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.createSegment", "layer": group_id }),
        );
        let segment_id = segment["layer"].as_u64().unwrap();

        let handle = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.createSprite", "layerHandle": segment_id, "path": "sb/dot.png" }),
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
            serde_json::json!({ "op": "Layer.reverseDepth", "layer": segment_id, "value": true }),
        );
        run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.addIndex", "layer": segment_id, "index": 3 }),
        );
        let indexes = run(
            &mut runtime,
            serde_json::json!({ "op": "Layer.indexes", "layer": segment_id }),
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
            serde_json::json!({ "op": "Core.applyEasing", "easing": "InQuad", "t": 0.5 }),
        );
        assert!((named["value"].as_f64().unwrap() - 0.25).abs() < 1e-6);

        let numeric = run(
            &mut runtime,
            serde_json::json!({ "op": "Core.applyEasing", "id": 3, "t": 0.5 }),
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
                "startTime": 0, "endTime": 1000, "easing": "OutQuad",
                "start": 0, "end": 1,
                "cubicBezier": [0.42, 0.0, 0.58, 1.0]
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
            fade["cubicBezier"],
            serde_json::json!([0.42, 0.0, 0.58, 1.0])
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
                osb_runtime::animations::Easing::None,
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
