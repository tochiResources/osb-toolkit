//! The stateless JSON bridge (`osbtk_exec`). Every operation is dispatched here,
//! so the C surface stays small and new API is added in one place. Responses are
//! serialized from the typed `osb-api` models, so the wire shape and the OpenAPI
//! contract cannot drift.

use osb_api::response::OkResult;
use osb_api::{
    ArcRequest, Beatmap, BeatmapTimeRequest, BoolResult, BooleanRequest, ContourListResult,
    ControlPoint, ControlPointValueRequest, ControlPointsResult, CurveDistanceRequest, CurveKind,
    CurveOffsetRequest, CurvePointRequest, CurveRequest, CurveSampleRequest, CurveSpec,
    DifficultyRangeRequest, EasingResult, EllipseRequest, EncodeVideoRequest, ExportOsbRequest,
    ExportOsuRequest, ExportOsuResult, ExportStoryboardRequest, ExtractAudioRequest,
    ExtractFramesRequest, FftResult, FitRequest, FitResult, HitObjectsResult, ImageProcessRequest,
    IoBlob, IoBuffer, IoCreateTempDirRequest, IoEntry, IoListEntriesRequest, IoListEntriesResult,
    IoListResult, IoPickResult, IoPickerRequest, IoReadResult, IoReadStreamChunkRequest,
    IoSetModifiedRequest, IoStat, IoStreamChunk, IoStreamHandle, IoStreamIdRequest,
    IoTempPathRequest, IoTransferRequest, IoWriteBlobRequest, IoWriteBufferRequest, IoWriteRequest,
    IoWriteResult, IoWriteStreamChunkRequest, IoWriteTextRequest, IoWriteTextResult,
    LineIntersectRequest, MediaGpuAdapter, MediaGpuAdaptersResult, OptimizeOptions,
    OptimizeOsuRequest, OptimizeOsuResult, OptimizeOsuStats, OptimizeRequest, OptimizeResult,
    OptimizeStoryboardRequest, OptionalControlPointResult, OptionalPointResult, OszExportRequest,
    OszImportRequest, ParseOsbResult, PathRequest, PointListResult, RenderShapesRequest,
    ScalarResult, SimplifyRequest, StoryboardVideoRequest, StringResult, StrokeRequest,
    TimingPointsResult, TimingTick, TimingTickRequest, TimingTicksResult, VersionResult,
};
use osb_core::curve::{Curve, Vec2};
use osb_runtime::audio::AudioBuffer;
use osb_runtime::mapset::parse_osu;
use osb_runtime::storyboarding::Storyboard;
use serde_json::Value;

use crate::{error_json, to_json};

/// Runs a JSON request (`{"op": "...", ...}`) and returns a JSON response.
const MATH_OPERATION_PREFIX: &str = "Math.";

/// The core math classes whose typed operations share the `math_ops` dispatcher.
const MATH_CLASS_PREFIXES: [&str; 7] = [
    MATH_OPERATION_PREFIX,
    "Vector2.",
    "Vector3.",
    "Vector4.",
    "Matrix4.",
    "Quaternion.",
    "Box2.",
];

/// Whether an operation is one of the typed math operations (including the
/// `Color` conversions that moved out of the old `Math` class).
fn is_math_op(op: &str) -> bool {
    MATH_CLASS_PREFIXES
        .iter()
        .any(|prefix| op.starts_with(prefix))
        || matches!(
            op,
            "Color.fromHsb"
                | "Color.fromHsl"
                | "Color.lerp"
                | "Color.multiplyRgb"
                | "Color.named"
                | "Color.toHsl"
                | "Color.toRgba8"
        )
}

/// Runs a byte-carrying IO request with the blob kept out of JSON.
pub fn exec_blob(request: &str, input: &[u8]) -> (String, Vec<u8>) {
    let _op = crate::memory::OpGuard::begin();
    let value: Value = match serde_json::from_str(request) {
        Ok(value) => value,
        Err(error) => return (error_json(&error.to_string()), Vec::new()),
    };
    let _filesystem = match request_filesystem(&value) {
        Ok(context) => osb_core::io::with_filesystem(context),
        Err(error) => return (error_json(&error), Vec::new()),
    };
    let operation = value.get("op").and_then(Value::as_str).unwrap_or("");
    let operation = if operation.starts_with("IO.") && operation.ends_with("Sync") {
        &operation[..operation.len() - "Sync".len()]
    } else {
        operation
    };
    match io::binary_op(operation, &value, input) {
        Ok(result) => result,
        Err(error) => (error_json(&error), Vec::new()),
    }
}

#[derive(serde::Deserialize)]
struct OperationHead {
    #[serde(default)]
    op: String,
    #[serde(default)]
    filesystem: Option<String>,
}

/// Handles model-to-`.osb` export straight from the request string: a large
/// storyboard model should not be materialized as a generic `Value` tree first.
pub(crate) fn request_operation(request: &str) -> String {
    serde_json::from_str::<OperationHead>(request)
        .map(|head| head.op)
        .unwrap_or_default()
}

fn export_storyboard_direct(request: &str) -> Option<String> {
    if !request.contains("IO.exportStoryboard") {
        return None;
    }
    let head: OperationHead = serde_json::from_str(request).ok()?;
    if head.op != "IO.exportStoryboard" && head.op != "IO.exportStoryboardSync" {
        return None;
    }
    let context = match head.filesystem.as_deref() {
        Some(name) => match osb_core::io::FilesystemContext::from_name(name) {
            Some(context) => context,
            None => return Some(error_json(&format!("unknown filesystem context: {name}"))),
        },
        None => osb_core::io::FilesystemContext::Native,
    };
    let _filesystem = osb_core::io::with_filesystem(context);
    let typed: ExportStoryboardRequest = match serde_json::from_str(request) {
        Ok(request) => request,
        Err(error) => return Some(error_json(&error.to_string())),
    };
    Some(optimize::export_storyboard_model_request(typed))
}

/// Runs a JSON request while forwarding progress events to `callback` as JSON strings.
pub fn exec_with_progress(request: &str, mut callback: impl FnMut(&str) + 'static) -> String {
    let operation = request_operation(request);
    osb_core::progress::with_progress(
        &operation,
        move |event| {
            if let Ok(json) = serde_json::to_string(event) {
                callback(&json);
            }
        },
        || {
            osb_core::progress::report("start", 0.0, Some(1.0));
            let result = exec(request);
            osb_core::progress::report("complete", 1.0, Some(1.0));
            result
        },
    )
}

fn direct_interop_request(request: &str) -> Option<String> {
    if ![
        "ImportPlan.create",
        "AfterEffects.buildAep",
        "AfterEffects.writeAep",
        "AfterEffects.writeAepx",
        "AfterEffects.parseDocument",
    ]
    .iter()
    .any(|operation| request.contains(operation))
    {
        return None;
    }
    let head: OperationHead = serde_json::from_str(request).ok()?;
    let context = match head.filesystem.as_deref() {
        Some(name) => match osb_core::io::FilesystemContext::from_name(name) {
            Some(context) => context,
            None => return Some(error_json(&format!("unknown filesystem context: {name}"))),
        },
        None => osb_core::io::FilesystemContext::Native,
    };
    let _filesystem = osb_core::io::with_filesystem(context);
    crate::interop_ops::dispatch_direct(&head.op, request)
}

pub fn exec(request: &str) -> String {
    let _op = crate::memory::OpGuard::begin();
    if let Some(result) = export_storyboard_direct(request) {
        return result;
    }
    if let Some(result) = direct_interop_request(request) {
        return result;
    }
    let value: Value = match serde_json::from_str(request) {
        Ok(value) => value,
        Err(error) => return error_json(&error.to_string()),
    };
    exec_value(value)
}

fn resolve_operation(value: &Value) -> String {
    if let Some(name) = value
        .get("op")
        .and_then(Value::as_str)
        .filter(|name| !name.is_empty())
    {
        return name.to_string();
    }
    value
        .get("opId")
        .and_then(Value::as_u64)
        .and_then(|id| u32::try_from(id).ok())
        .and_then(crate::op_ids::op_name)
        .unwrap_or("")
        .to_string()
}

/// Frames a JSON response as a binary result frame.
pub(crate) fn json_result_frame(result_json: &str) -> Vec<u8> {
    binary_result_frame(result_json, None)
}

/// Runs a binary request through the typed dispatcher only, returning `None`
/// (with nothing executed) when no typed handler exists for its operation.
pub(crate) fn try_exec_binary_typed(
    request: &[u8],
    head: &crate::wire_de::RequestHead,
) -> Option<Vec<u8>> {
    let op_id = operation_id(head)?;
    let context = binary_filesystem_context(head).ok()?;
    let _filesystem = osb_core::io::with_filesystem(context);
    let (result, captured) = crate::with_wire_sink(|| typed::dispatch(op_id, request));
    result.map(|result| binary_result_frame(&result, captured))
}

/// Operations whose JSON text `exec` handles before building a value tree.
pub(crate) fn has_direct_text_path(operation: &str) -> bool {
    const DIRECT_TEXT_OPS: [&str; 8] = [
        "AfterEffects.buildAepFile",
        "IO.exportStoryboard",
        "IO.exportStoryboardSync",
        "ImportPlan.create",
        "AfterEffects.buildAep",
        "AfterEffects.writeAep",
        "AfterEffects.writeAepx",
        "AfterEffects.parseDocument",
    ];
    DIRECT_TEXT_OPS.contains(&operation)
}

fn binary_result_frame(result_json: &str, captured: Option<Vec<u8>>) -> Vec<u8> {
    if let Some(payload) = captured.filter(|bytes| !bytes.is_empty()) {
        return crate::wire::encode_frame_payload(crate::wire::FRAME_RESULT, &payload)
            .unwrap_or_else(|error| binary_error_frame(&error));
    }
    let value = serde_json::from_str::<Value>(result_json).unwrap_or_else(
        |error| serde_json::json!({ "error": format!("invalid bridge response: {error}") }),
    );
    let mut out = Vec::new();
    let _ = crate::wire::push_frame(&mut out, crate::wire::FRAME_RESULT, &value);
    out
}

fn binary_error_frame(message: &str) -> Vec<u8> {
    let value = serde_json::json!({ "error": message });
    let mut out = Vec::new();
    let _ = crate::wire::push_frame(&mut out, crate::wire::FRAME_RESULT, &value);
    out
}

fn normalized_operation(operation: String) -> String {
    if operation.starts_with("IO.") && operation.ends_with("Sync") {
        operation[..operation.len() - "Sync".len()].to_string()
    } else {
        operation
    }
}

fn binary_filesystem_context(
    head: &crate::wire_de::RequestHead,
) -> Result<osb_core::io::FilesystemContext, String> {
    match head.filesystem.as_deref() {
        Some(name) => osb_core::io::FilesystemContext::from_name(name)
            .ok_or_else(|| format!("unknown filesystem context: {name}")),
        None => Ok(osb_core::io::FilesystemContext::Native),
    }
}

fn operation_id(head: &crate::wire_de::RequestHead) -> Option<u32> {
    if let Some(id) = head.op_id {
        if let Some(name) = crate::op_ids::op_name(id) {
            if name.starts_with("IO.") && name.ends_with("Sync") {
                let normalized = normalized_operation(name.to_string());
                return Some(crate::op_ids::op_id(&normalized));
            }
            return Some(id);
        }
    }
    let op = head
        .op
        .as_deref()
        .filter(|op| !op.is_empty())
        .map(str::to_string)?;
    let normalized = normalized_operation(op);
    Some(crate::op_ids::op_id(&normalized))
}

fn binary_dispatch_once(request: &[u8], op_id: Option<u32>) -> (String, Option<Vec<u8>>) {
    if let Some(op_id) = op_id {
        let (result, captured) = crate::with_wire_sink(|| typed::dispatch(op_id, request));
        if let Some(result) = result {
            return (result, captured);
        }
        let name = crate::op_ids::op_name(op_id).unwrap_or("unknown");
        return (error_json(&format!("unknown op: {name}")), None);
    }
    (error_json("binary request has no operation id"), None)
}

/// Receives each streamed frame of an operation.
type FrameSink = Option<Box<dyn FnMut(&[u8]) + 'static>>;

fn run_binary_collect(
    request: &[u8],
    operation: &str,
    op_id: Option<u32>,
    mut on_frame: FrameSink,
) -> Vec<Vec<u8>> {
    let collected = std::rc::Rc::new(std::cell::RefCell::new(Vec::<Vec<u8>>::new()));
    let sink_collected = collected.clone();
    let progress_operation = operation.to_string();
    let (result, captured) = osb_core::progress::with_progress(
        &progress_operation,
        move |event| {
            let Ok(payload) = crate::wire_serde::to_wire_bytes(event) else {
                return;
            };
            let Ok(frame) =
                crate::wire::encode_frame_payload(crate::wire::FRAME_PROGRESS, &payload)
            else {
                return;
            };
            if let Some(callback) = on_frame.as_mut() {
                callback(&frame);
            }
            sink_collected.borrow_mut().push(frame);
        },
        move || {
            osb_core::progress::report("start", 0.0, Some(1.0));
            let (result, captured) = binary_dispatch_once(request, op_id);
            osb_core::progress::report("complete", 1.0, Some(1.0));
            (result, captured)
        },
    );
    let mut frames = std::rc::Rc::try_unwrap(collected)
        .ok()
        .map(|cell| cell.into_inner())
        .unwrap_or_default();
    frames.push(binary_result_frame(&result, captured));
    frames
}

fn join_frames(frames: Vec<Vec<u8>>) -> Vec<u8> {
    let total: usize = frames.iter().map(Vec::len).sum();
    let mut out = Vec::with_capacity(total);
    for frame in frames {
        out.extend_from_slice(&frame);
    }
    out
}

fn binary_error_kind_frame(message: &str) -> Vec<u8> {
    let payload = crate::wire_serde::to_wire_bytes(&serde_json::json!({ "error": message }))
        .unwrap_or_else(|_| vec![crate::wire::TAG_NULL]);
    crate::wire::encode_frame_payload(crate::wire::FRAME_ERROR, &payload).unwrap_or_default()
}

fn binary_payload_frame<T: serde::Serialize>(kind: u8, value: &T) -> Vec<u8> {
    match crate::wire_serde::to_wire_bytes(value) {
        Ok(payload) => crate::wire::encode_frame_payload(kind, &payload)
            .unwrap_or_else(|error| binary_error_frame(&error)),
        Err(error) => binary_error_frame(&error),
    }
}

/// Opens a raw pull session for a binary wire request: the operation runs once
/// and its progress/result frames are buffered for `call_next` to pull.
pub fn call_open(request: &[u8]) -> Vec<u8> {
    let _op = crate::memory::OpGuard::begin();
    let head = match crate::wire_de::request_head(request) {
        Ok(head) => head,
        Err(error) => return binary_error_kind_frame(&error),
    };
    let operation = normalized_operation(head.operation().unwrap_or_default());
    let context = match binary_filesystem_context(&head) {
        Ok(context) => context,
        Err(error) => return binary_error_kind_frame(&error),
    };
    let _filesystem = osb_core::io::with_filesystem(context);
    let op_id = operation_id(&head);
    let frames = run_binary_collect(request, &operation, op_id, None);
    let session = crate::session::open(frames);
    binary_payload_frame(
        crate::wire::FRAME_RESULT,
        &crate::session::SessionOpened { session },
    )
}

/// Pulls the next buffered frame from a raw session, or an end frame.
pub fn call_next(session: u32) -> Vec<u8> {
    match crate::session::next(session) {
        Ok(Some(frame)) => frame,
        Ok(None) => {
            crate::wire::encode_frame_payload(crate::wire::FRAME_END, &[crate::wire::TAG_NULL])
                .unwrap_or_default()
        }
        Err(error) => binary_error_kind_frame(&error),
    }
}

/// Releases a raw session slot.
pub fn call_close(session: u32) -> Vec<u8> {
    let closed = crate::session::close(session);
    binary_payload_frame(
        crate::wire::FRAME_RESULT,
        &crate::session::SessionClosed { closed },
    )
}

fn run_binary(request: &[u8], on_frame: FrameSink) -> Vec<u8> {
    let _op = crate::memory::OpGuard::begin();
    let head = match crate::wire_de::request_head(request) {
        Ok(head) => head,
        Err(error) => return binary_error_frame(&error),
    };
    // Raw session protocol operations ride the same binary request map.
    match head.op.as_deref() {
        Some("call.open") => {
            let inner = match crate::wire_de::raw_field(request, "request") {
                Ok(Some(inner)) => inner,
                Ok(None) => return binary_error_kind_frame("call.open requires `request`"),
                Err(error) => return binary_error_kind_frame(&error),
            };
            return call_open(inner);
        }
        Some("call.next") => {
            let session = match crate::wire_de::field_u32(request, "session") {
                Ok(Some(session)) => session,
                Ok(None) => return binary_error_kind_frame("call.next requires `session`"),
                Err(error) => return binary_error_kind_frame(&error),
            };
            return call_next(session);
        }
        Some("call.close") => {
            let session = match crate::wire_de::field_u32(request, "session") {
                Ok(Some(session)) => session,
                Ok(None) => return binary_error_kind_frame("call.close requires `session`"),
                Err(error) => return binary_error_kind_frame(&error),
            };
            return call_close(session);
        }
        _ => {}
    }
    let operation = normalized_operation(head.operation().unwrap_or_default());
    let op_id = operation_id(&head);
    let context = match binary_filesystem_context(&head) {
        Ok(context) => context,
        Err(error) => return binary_error_frame(&error),
    };
    let _filesystem = osb_core::io::with_filesystem(context);
    if on_frame.is_some() {
        return join_frames(run_binary_collect(request, &operation, op_id, on_frame));
    }
    let (result, captured) = binary_dispatch_once(request, op_id);
    binary_result_frame(&result, captured)
}

/// Runs a binary wire request and returns framed binary response bytes.
pub fn exec_binary(request: &[u8]) -> Vec<u8> {
    run_binary(request, None)
}

/// Runs a binary wire request while forwarding binary progress frames.
pub fn exec_binary_with_progress(request: &[u8], on_frame: impl FnMut(&[u8]) + 'static) -> Vec<u8> {
    run_binary(request, Some(Box::new(on_frame)))
}

pub fn exec_value(value: Value) -> String {
    let _op = crate::memory::OpGuard::begin();
    let _filesystem = match request_filesystem(&value) {
        Ok(context) => osb_core::io::with_filesystem(context),
        Err(error) => return error_json(&error),
    };
    let operation_name = resolve_operation(&value);
    // `IO.*Sync` operations are the synchronous variants of the async-default
    // IO surface. They run the same native implementation; the suffix exists so
    // every SDK exposes the Node-style async/sync split.
    let operation = if operation_name.starts_with("IO.") && operation_name.ends_with("Sync") {
        &operation_name[..operation_name.len() - "Sync".len()]
    } else {
        operation_name.as_str()
    };
    if let Some(result) = crate::runtime_object_ops::dispatch(operation, &value) {
        return result;
    }
    if osb_api::effect_factories::is_effect_factory_op(operation) {
        return match osb_api::effect_factories::build_effect(operation, &value) {
            Some(Ok(effect)) => to_json(&effect),
            Some(Err(error)) => error_json(&error),
            None => error_json(&format!("unknown op: {operation}")),
        };
    }
    match operation {
        "Engine.version" => to_json(&VersionResult {
            version: env!("CARGO_PKG_VERSION").to_string(),
        }),
        "Engine.wireProtocol" => to_json(&crate::wire::WireProtocolInfo::current()),
        "Engine.memoryUsage" => to_json(&crate::memory::usage()),
        "Engine.configureMemory" => {
            match parse_request::<osb_api::EngineConfigureMemoryRequest>(&value) {
                Ok(update) => to_json(&crate::memory::configure(update)),
                Err(error) => error_json(&error),
            }
        }
        "Engine.releaseMemory" => to_json(&crate::memory::release()),
        "StoryboardField.getSizeCompact" => {
            to_json(&osb_runtime::common::StoryboardField::SIZE_COMPACT)
        }
        "StoryboardField.getSizeWidescreen" => {
            to_json(&osb_runtime::common::StoryboardField::SIZE_WIDESCREEN)
        }
        "StoryboardField.getBoundsCompact" => {
            to_json(&osb_runtime::common::StoryboardField::BOUNDS_COMPACT)
        }
        "StoryboardField.getBoundsWidescreen" => {
            to_json(&osb_runtime::common::StoryboardField::BOUNDS_WIDESCREEN)
        }
        "OsuPlayfield.hitObjectPositionAt" => osu_playfield_hit_object_position_at(&value),
        "OsuPlayfield.getSize" => to_json(&osb_runtime::common::OsuPlayfield::SIZE),
        "OsuPlayfield.getCentre" => to_json(&osb_runtime::common::OsuPlayfield::CENTRE),
        "OsuPlayfield.getPlayfieldCentre" => {
            to_json(&osb_runtime::common::OsuPlayfield::PLAYFIELD_CENTRE)
        }
        "OsuPlayfield.getObjectRadius" => to_json(&ScalarResult {
            value: osb_runtime::common::OsuPlayfield::OBJECT_RADIUS,
        }),
        "OsuPlayfield.getStoryboardSize" => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_SIZE)
        }
        "OsuPlayfield.getStoryboardWidescreenSize" => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_WIDESCREEN_SIZE)
        }
        "OsuPlayfield.getStoryboardOffset" => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_OFFSET)
        }
        "OsuPlayfield.getStoryboardBounds" => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_BOUNDS)
        }
        "OsuPlayfield.getStoryboardWidescreenBounds" => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_WIDESCREEN_BOUNDS)
        }
        "OsuPlayfield.getHitobjectStackingOffset" => to_json(&ScalarResult {
            value: osb_runtime::common::OsuPlayfield::HITOBJECT_STACKING_OFFSET,
        }),
        "Scene2d.createNode" => crate::scene2d::create_node(&value),
        "Scene2d.addTimeline" => crate::world_ops::scene2d_add_timeline(&value),
        "Scene3d.createNode" => crate::scene_ops::node3d_create(&value),
        "Scene3d.addTimeline" => crate::world_ops::scene3d_add_timeline(&value),
        "StoryboardObjectGenerator.createEffectLayer"
        | "StoryboardObjectGenerator.getEffectLayer" => {
            crate::scene_ops::stateless_effect_layer(&value, None)
        }
        "StoryboardObjectGenerator.createEffectLayer2d"
        | "StoryboardObjectGenerator.getEffectLayer2d" => {
            crate::scene_ops::stateless_effect_layer(&value, Some(2))
        }
        "StoryboardObjectGenerator.createEffectLayer3d"
        | "StoryboardObjectGenerator.getEffectLayer3d" => {
            crate::scene_ops::stateless_effect_layer(&value, Some(3))
        }
        "StoryboardObjectGenerator.getLayer2d"
        | "StoryboardObjectGenerator.getLayer3d"
        | "StoryboardObjectScene2d.getLayer2d"
        | "StoryboardObjectScene2d.getLayer3d"
        | "StoryboardObjectScene3d.getLayer2d"
        | "StoryboardObjectScene3d.getLayer3d" => crate::scene_ops::stateless_axis_layer(&value),
        op @ ("Layer2d.createSprite"
        | "Layer2d.createAnimation"
        | "Layer2d.createLine"
        | "Layer2d.createTriangle"
        | "Layer2d.createMesh"
        | "Layer3d.createSprite"
        | "Layer3d.createAnimation"
        | "Layer3d.createLine"
        | "Layer3d.createLineEx"
        | "Layer3d.createTriangle"
        | "Layer3d.createMesh") => crate::scene_ops::layer_object_value(
            op,
            &value,
            crate::scene_ops::bound_osb_layer(&value),
        ),
        "World2d.create" => crate::world_ops::world_create_with(
            &value,
            Some(osb_api::scene_ops::DimensionKind::TwoD),
        ),
        "World3d.create" => crate::world_ops::world_create_with(
            &value,
            Some(osb_api::scene_ops::DimensionKind::ThreeD),
        ),
        "World.addScene" => crate::world_ops::world_add_scene(&value),
        "World.addCamera" => crate::world_ops::world_add_camera(&value),
        "World.addTimeline" => crate::world_ops::world_add_timeline(&value),
        "World.activeCamera" => crate::world_ops::world_active_camera(&value),
        "World.activeScene" => crate::world_ops::world_active_scene(&value),
        "World.activeTimeline" => crate::world_ops::world_active_timeline(&value),
        "World.space" => crate::world_ops::world_space(&value),
        "World.timeRange" => crate::world_ops::world_time_range_op(&value),
        "World.generate" => crate::world_ops::world_generate(&value),
        "TimelineContext.create" => crate::world_ops::timeline_create(&value),
        "TimelineContext.addScene" => crate::world_ops::timeline_add_scene(&value),
        "TimelineContext.assignMapset" => crate::world_ops::timeline_assign_mapset(&value),
        "TimelineContext.assignDifficulty" => crate::world_ops::timeline_assign_difficulty(&value),
        "TimelineContext.selectMapset" => crate::world_ops::timeline_select_mapset(&value),
        "TimelineContext.selectDifficulty" => crate::world_ops::timeline_select_difficulty(&value),
        "TimelineContext.activeBeatmap" => crate::world_ops::timeline_active_beatmap_op(&value),
        "TimelineContext.contextInfo" => crate::world_ops::timeline_context_info_op(&value),
        "Object3d.addChild" => crate::scene_ops::object3d_add_child(&value),
        "Object3d.addChildren" => crate::scene_ops::object3d_add_children(&value),
        "Object3d.stateAt" => crate::scene_ops::object3d_state_at(&value),
        "Parsing.parseObj" => crate::object3d_ops::parse_obj_op(&value),
        "Parsing.parseStl" => crate::object3d_ops::parse_stl_op(&value),
        "Parsing.parseGltf" => crate::object3d_ops::parse_gltf_op(&value),
        "Object2d.addChild" => crate::scene_ops::object2d_add_child(&value),
        "Object2d.addChildren" => crate::scene_ops::object2d_add_children(&value),
        "Object2d.stateAt" => crate::scene_ops::object2d_state_at(&value),
        "Camera3d.stateAt" => crate::scene_ops::camera3d_state_at(&value),
        "Camera3d.toScreenSpace" => crate::scene_ops::camera3d_to_screen_space(&value),
        "Camera3d.linearizeZ" => crate::scene_ops::camera3d_linearize_z(&value),
        "Camera2d.stateAt" => crate::scene_ops::camera2d_state_at(&value),
        "Subdivision.sprite" => crate::object3d_ops::subdivision_sprite(&value),
        "Orientation.resolve" => crate::object3d_ops::orientation_resolve(&value),
        "Loop.detect" => crate::object3d_ops::loop_detect(&value),
        "Procedural.generate" => crate::object3d_ops::procedural_generate(&value),
        "Text.layout" => crate::object3d_ops::text_layout(&value),
        "Text.plane" => crate::object3d_ops::text_plane(&value),
        "Generator.createScene2d" => crate::scene_ops::generator_create_scene2d(&value),
        "Generator.createScene3d" => crate::scene_ops::generator_create_scene3d(&value),
        "Generator.createAudio" => to_json(&OkResult { ok: true }),
        "Generator.createWorld" => crate::world_ops::world_create(&value),
        "Generator.world" => crate::world_ops::generator_world_stateless(&value),
        "Generator.scenes" => crate::world_ops::generator_scenes_stateless(&value),
        "Generator.createTimeline" => crate::world_ops::generator_create_timeline(&value),
        "Generator.selectTimeline" => crate::world_ops::generator_select_timeline(&value),
        "Generator.activeTimeline" => crate::world_ops::generator_active_timeline(&value),
        "Generator.assignMapset" => crate::world_ops::generator_assign_mapset(&value),
        "Generator.assignDifficulty" => crate::world_ops::generator_assign_difficulty(&value),
        "Generator.selectMapset" => crate::world_ops::generator_select_mapset(&value),
        "Generator.selectDifficulty" => crate::world_ops::generator_select_difficulty(&value),
        "Generator.activeContext" => crate::world_ops::generator_active_context(&value),
        "Generator.bpmAt" => to_json(&osb_api::ScalarResult { value: 0.0 }),
        "Generator.beatDurationAt" => to_json(&osb_api::ScalarResult { value: 0.0 }),
        "Generator.generateScene" => crate::scene_ops::generator_generate_scene(&value),
        "Generator.createNode2d" => crate::scene_ops::generator_create_node2d(&value),
        "Generator.createNode3d" => crate::scene_ops::generator_create_node3d(&value),
        "Generator.createCamera2d" => crate::scene_ops::generator_create_camera2d(&value),
        "Generator.createCamera3d" => crate::scene_ops::generator_create_camera3d(&value),
        "Parsing.parseOsu" => parse_osu_op(&value),
        "IO.importOsu" => io_import_osu_op(&value),
        "IO.importOsb" => io_import_osb_op(&value),
        "Parsing.parseOsb" => parse_osb_op(&value),
        "Parsing.parseStoryboard" => parse_storyboard_op(&value),
        "IO.exportOsu" => export_osu_op(&value),
        "IO.importOsz" => import_osz_op(&value),
        "IO.exportOsz" => export_osz_op(&value),
        "Audio.fft" => fft_op(&value),
        "IO.environment" => io_environment_op(),
        "IO.installGlobalHost" => io_install_global_host_op(),
        "IO.read" => io_read_op(&value),
        "IO.readString" => io_read_string_op(&value),
        "IO.write" => io_write_op(&value),
        "IO.writeString" => io_write_string_op(&value),
        "IO.exists" => io_exists_op(&value),
        "IO.isFile" => io_is_file_op(&value),
        "IO.isDir" => io_is_dir_op(&value),
        "IO.fileSize" => io_file_size_op(&value),
        "IO.list" => io_list_op(&value),
        "IO.createDirAll" => io_create_dir_all_op(&value),
        "IO.copy" => io_copy_op(&value),
        "IO.rename" => io_rename_op(&value),
        "IO.removeFile" => io_remove_file_op(&value),
        "IO.removeDirAll" => io_remove_dir_all_op(&value),
        "IO.stat" => io_stat_op(&value),
        "IO.modifiedTime" => io_modified_time_op(&value),
        "IO.setModifiedTime" => io_set_modified_time_op(&value),
        "IO.touch" => io_touch_op(&value),
        "IO.listEntries" => io_list_entries_op(&value),
        "IO.append" => io_append_op(&value),
        "IO.appendString" => io_append_string_op(&value),
        "IO.removeDir" => io_remove_dir_op(&value),
        "IO.absolute" => io_absolute_op(&value),
        "IO.readBuffer" => io_read_buffer_op(&value),
        "IO.writeBuffer" => io_write_buffer_op(&value),
        "IO.appendBuffer" => io_append_buffer_op(&value),
        "IO.readBlob" => io_read_blob_op(&value),
        "IO.writeBlob" => io_write_blob_op(&value),
        "IO.appendBlob" => io_append_blob_op(&value),
        "IO.openReadStream" => io_open_read_stream_op(&value),
        "IO.readStreamChunk" => io_read_stream_chunk_op(&value),
        "IO.closeReadStream" => io_close_read_stream_op(&value),
        "IO.openWriteStream" => io_open_write_stream_op(&value),
        "IO.writeStreamChunk" => io_write_stream_chunk_op(&value),
        "IO.closeWriteStream" => io_close_write_stream_op(&value),
        "IO.cancelStream" => io_cancel_stream_op(&value),
        "IO.tempDir" => io_temp_dir_op(),
        "IO.tempPath" => io_temp_path_op(&value),
        "IO.createTempDir" => io_create_temp_dir_op(&value),
        "IO.pickFile" => io_pick_file_op(&value),
        "IO.pickFiles" => io_pick_files_op(&value),
        "IO.pickFolder" => io_pick_folder_op(&value),
        "IO.pickFolders" => io_pick_folders_op(&value),
        "IO.saveFile" => io_save_file_op(&value),
        "Sqlite.version" => sqlite_version_op(),
        "Sqlite.open" => sqlite_open_op(&value),
        "Sqlite.execute" => sqlite_execute_op(&value),
        "Sqlite.executeBatch" => sqlite_execute_batch_op(&value),
        "Sqlite.query" => sqlite_query_op(&value),
        "Sqlite.save" => sqlite_save_op(&value),
        "Sqlite.close" => sqlite_close_op(&value),
        "Sqlite.serialize" => sqlite_serialize_op(&value),
        "Sqlite.migrate" => sqlite_migrate_op(&value),
        "Sqlite.mount" => sqlite_mount_op(&value),
        "Sqlite.unmount" => sqlite_unmount_op(),
        "Sqlite.defaults" => sqlite_defaults_op(),
        "Sqlite.setDefaults" => sqlite_set_defaults_op(&value),
        "Sqlite.resetDefaults" => sqlite_reset_defaults_op(),
        "Sqlite.userVersion" => sqlite_user_version_op(&value),
        "Sqlite.setUserVersion" => sqlite_set_user_version_op(&value),
        "Easing.applyEasing" => crate::json::apply_easing(&value),
        "Easing.easingValue" => easing_value(&value),
        op if is_math_op(op) => crate::math_ops::math_op(op, &value),
        "Curve.length" => curve_length_op(&value),
        "Curve.flatten" => curve_flatten_op(&value),
        "Curve.boundingBox" => curve_bounding_box_op(&value),
        "Curve.point" => curve_point_op(&value),
        "Curve.tangent" => curve_tangent_op(&value),
        "Curve.sample" => curve_sample_op(&value),
        "Curve.simplify" => simplify_op(&value),
        "Curve.normal" => curve_normal_op(&value),
        "Curve.curvature" => curve_curvature_op(&value),
        "Curve.distanceTo" => curve_distance_to_op(&value),
        "Curve.offset" => curve_offset_op(&value),
        "Curve.arc" => curve_arc_op(&value),
        "Curve.ellipse" => curve_ellipse_op(&value),
        "Curve.fit" => curve_fit_op(&value),
        "Curve.stroke" => curve_stroke_op(&value),
        "Curve.boolean" => curve_boolean_op(&value),
        "Curve.lineIntersect" => line_intersect_op(&value),
        "Diagnostics.diagnoseOsb" => diagnose_osb_op(&value),
        "Diagnostics.diagnoseOsu" => diagnose_osu_op(&value),
        "Diagnostics.diagnoseStoryboard" => diagnose_storyboard_model_op(&value),
        "Diagnostics.frameStats" => frame_stats_op(&value),
        "Diagnostics.diagnoseBeatmap" => diagnose_beatmap_model_op(&value),
        "Beatmap.timingPointAt" => beatmap_timing_point_at(&value),
        "Beatmap.controlPointAt" => beatmap_control_point_at(&value),
        "Beatmap.bpmAt" => beatmap_bpm_at(&value),
        "Beatmap.beatDurationAt" => beatmap_beat_duration_at(&value),
        "Beatmap.hitObjectCount" => beatmap_hit_object_count(&value),
        "Beatmap.info" => beatmap_info(&value),
        "Beatmap.difficultyRange" => beatmap_difficulty_range(&value),
        "Beatmap.hitObjects" => beatmap_hit_objects(&value),
        "Beatmap.controlPoints" => beatmap_control_points(&value),
        "Beatmap.timingPoints" => beatmap_timing_points(&value),
        "Beatmap.timingTicks" => beatmap_timing_ticks(&value),
        "Beatmap.hitsounds" => beatmap_hitsounds(&value),
        "ControlPoint.bpm" => control_point_bpm(&value),
        "ControlPoint.isInherited" => control_point_is_inherited(&value),
        "Optimize.optimizeOsb" => optimize_osb_op(&value),
        "Optimize.optimizeStoryboard" => optimize_storyboard_op(&value),
        "Optimize.reduceKeyframes" => reduce_keyframes_op(&value),
        "Optimize.smoothKeyframes" => smooth_keyframes_op(&value),
        "Optimize.reduceCommands" => reduce_commands_op(&value),
        "IO.exportOsb" => export_osb_op(&value),
        "IO.exportStoryboard" => export_storyboard_model_op(&value),
        "IO.injectOsuEvents" => inject_osu_events_op(&value),
        "Optimize.optimizeOsu" => optimize_osu_op(&value),
        "Image.info" => image_info_op(&value),
        "Image.process" => image_process_op(&value),
        "Image.glow" => image_effect_op::<osb_api::image::ImageGlowRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    glow: Some(r.glow),
                    ..Default::default()
                },
            )
        }),
        "Image.dropShadow" => {
            image_effect_op::<osb_api::image::ImageDropShadowRequest>(&value, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        drop_shadow: Some(r.drop_shadow),
                        ..Default::default()
                    },
                )
            })
        }
        "Image.outline" => image_effect_op::<osb_api::image::ImageOutlineRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    outline: Some(r.outline),
                    ..Default::default()
                },
            )
        }),
        "Image.bevel" => image_effect_op::<osb_api::image::ImageBevelRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    bevel: Some(r.bevel),
                    ..Default::default()
                },
            )
        }),
        "Image.gradientMap" => {
            image_effect_op::<osb_api::image::ImageGradientMapRequest>(&value, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        gradient_map: Some(r.gradient_map),
                        ..Default::default()
                    },
                )
            })
        }
        "Image.pattern" => image_effect_op::<osb_api::image::ImagePatternRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    pattern: Some(r.pattern),
                    ..Default::default()
                },
            )
        }),
        "Image.blur" => image_effect_op::<osb_api::image::ImageAdjustRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    blur: Some(r.amount),
                    ..Default::default()
                },
            )
        }),
        "Image.sharpen" => image_effect_op::<osb_api::image::ImageAdjustRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    sharpen: Some(r.amount),
                    ..Default::default()
                },
            )
        }),
        "Image.brightness" => image_effect_op::<osb_api::image::ImageAdjustRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    brightness: Some(r.amount),
                    ..Default::default()
                },
            )
        }),
        "Image.contrast" => image_effect_op::<osb_api::image::ImageAdjustRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    contrast: Some(r.amount),
                    ..Default::default()
                },
            )
        }),
        "Image.pixelate" => image_effect_op::<osb_api::image::ImageAdjustRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    pixelate: Some(r.amount.max(1.0).round() as u32),
                    ..Default::default()
                },
            )
        }),
        "Image.grayscale" => image_effect_op::<osb_api::image::ImageFilterRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    grayscale: Some(true),
                    ..Default::default()
                },
            )
        }),
        "Image.invert" => image_effect_op::<osb_api::image::ImageFilterRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    invert: Some(true),
                    ..Default::default()
                },
            )
        }),
        "Image.resize" => image_effect_op::<osb_api::image::ImageResizeRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    resize_width: r.width,
                    resize_height: r.height,
                    ..Default::default()
                },
            )
        }),
        "Image.createGlow" => echo_value::<osb_api::image::ImageGlow>(&value),
        "Image.createDropShadow" => echo_value::<osb_api::image::ImageDropShadow>(&value),
        "Image.createOutline" => echo_value::<osb_api::image::ImageOutline>(&value),
        "Image.createBevel" => echo_value::<osb_api::image::ImageBevel>(&value),
        "Image.createGradientMap" => echo_value::<osb_api::image::ImageGradientMap>(&value),
        "Image.createPattern" => echo_value::<osb_api::image::ImagePattern>(&value),
        "Image.createColor" => echo_value::<osb_api::image::ImageColor>(&value),
        "Text.measure" => text_measure_op(&value),
        "Text.createStyle" => echo_value::<osb_api::TextStyle>(&value),
        "Text.render" => text_render_op(&value),
        "Text.renderUnits" => text_render_units_op(&value),
        "ImageGen.renderShapes" => render_shapes_op(&value),
        "ImageGen.packAtlas" => pack_atlas_op(&value),
        "Media.info" => media_info_op(&value),
        "Media.extractFrames" => extract_frames_op(&value),
        "Media.encodeVideo" => encode_video_op(&value),
        "Media.extractAudio" => extract_audio_op(&value),
        "Media.exportStoryboardVideo" => export_storyboard_op(&value),
        "Media.exportStoryboardGIF" => export_storyboard_gif_op(&value),
        "Media.exportStoryboardFrames" => export_storyboard_frames_op(&value),
        "Media.tools" => media_tools_op(),
        "Media.findTools" => media_find_tools_op(),
        "Media.setTools" => media_set_tools_op(&value),
        "Media.resetTools" => media_reset_tools_op(),
        "Media.gpuAdapters" => media_gpu_adapters_op(),
        "Helpers.keyframes" => crate::helpers::storyboarding3d_helper(&value),
        "Helpers.commands" => crate::helpers::storyboard_helper(&value),
        "Helpers.call" => crate::helpers::helper(&value),
        "Keyframe.call" => crate::helpers::namespace_helper(&value, "keyframe"),
        "Timeline.call" => crate::helpers::namespace_helper(&value, "timeline"),
        "Color.call" => crate::helpers::namespace_helper(&value, "color"),
        "Command.call" => crate::helpers::namespace_helper(&value, "command"),
        "Command.createCommand" => {
            command_factory::<osb_api::CommandCreateRequest>(&value, |request| request.build())
        }
        "Command.createParameter" => {
            command_factory::<osb_api::CommandParameterCreateRequest>(&value, |request| {
                request.build()
            })
        }
        "Command.createMove" => {
            command_factory::<osb_api::CommandVectorCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::Move)
            })
        }
        "Command.createMoveX" => {
            command_factory::<osb_api::CommandScalarCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::MoveX)
            })
        }
        "Command.createMoveY" => {
            command_factory::<osb_api::CommandScalarCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::MoveY)
            })
        }
        "Command.createScale" => {
            command_factory::<osb_api::CommandScalarCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::Scale)
            })
        }
        "Command.createScaleVec" => {
            command_factory::<osb_api::CommandVectorCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::ScaleVec)
            })
        }
        "Command.createRotate" => {
            command_factory::<osb_api::CommandScalarCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::Rotate)
            })
        }
        "Command.createFade" => {
            command_factory::<osb_api::CommandScalarCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::Fade)
            })
        }
        "Command.createColor" => {
            command_factory::<osb_api::CommandColorCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::Color)
            })
        }
        "Command.createColorHsb" => {
            command_factory::<osb_api::CommandColorCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::ColorHsb)
            })
        }
        "Command.createAnchor" => {
            command_factory::<osb_api::CommandVectorCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::Anchor)
            })
        }
        "Origin.call" => crate::helpers::namespace_helper(&value, "origin"),
        "Easing.call" => crate::helpers::namespace_helper(&value, "easing"),
        op if crate::helpers::is_typed_helper_op(op) => crate::helpers::typed_helper_op(op, &value),
        other => match crate::runtime_object_ops::dispatch(other, &value)
            .or_else(|| crate::interop_ops::dispatch(other, &value))
        {
            Some(result) => result,
            None => error_json(&format!("unknown op: {other}")),
        },
    }
}

#[cfg(test)]
mod tests;

mod parsing;
use parsing::*;
mod io;
use io::*;
mod sqlite;
use sqlite::*;
mod curve;
pub(crate) use curve::*;
mod diagnostics;
use diagnostics::*;
mod beatmap;
use beatmap::*;
mod optimize;
use optimize::*;
mod media;
use media::*;
mod effect_typed;
mod runtime_typed;
mod typed;
