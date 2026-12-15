//! The bridge operations as OpenAPI paths. Each `operation_id` is exactly the
//! native `op` string, so the generated SDK clients and the custom bridge
//! transport agree on one name. The functions are documentation-only: they are
//! never called, they exist so `utoipa` can derive the `paths` object.
//!
//! Every operation is class-scoped: its `operation_id` prefix is its tag, so
//! `Core.version`, `Layer.createSprite` and `Helpers.call` map directly to the
//! generated classes. The stateless surface (version, parsing, easing, curves
//! and origin math) is the `Core` class.

use crate::curve::{
    ArcRequest, BooleanRequest, ContourListResult, EllipseRequest, FitRequest, FitResult,
    LineIntersectRequest, OptionalPointResult, StrokeRequest,
};
use crate::diagnostics::DiagnosticReport;
use crate::helper::{
    ColorRequest, CommandHelperRequest, EasingHelperRequest, HelperRequest, HelperResult,
    KeyframeRequest, OriginHelperRequest, TimelineRequest,
};
use crate::image::{ImageInfo, ImageProcessRequest, PathRequest};
use crate::image_gen::{AtlasRequest, AtlasResult, RenderShapesRequest};
use crate::mapset::{
    Beatmap, ControlPoint, ExportOsuRequest, ExportOsuResult, OszExportRequest, OszImportRequest,
};
use crate::math::{Box2, Vector2, Vector4};
use crate::math_ops::{MathRequest, MathResult};
use crate::media::{
    EncodeVideoRequest, ExtractAudioRequest, ExtractFramesRequest, FrameResult, MediaInfo,
    StoryboardVideoRequest,
};
use crate::model::{
    Handle, LayerHandle, SampleHandle, SampleInfo, SamplesResult, SpriteInfo, SpriteState,
    SpritesResult,
};
use crate::object3d::{
    Camera3dState, LoopDetectRequest, LoopDetectResult, OrientationResolveRequest,
    ParseBytesRequest, ParseObjRequest, ResolvedSpriteOutput, SpriteGenerateRequest,
    SpriteManifestResult, SubdivisionRequest, SubdivisionResult, TextLayoutRequest,
    TextLayoutResult,
};
use crate::optimize::{
    ExportOsbRequest, ExportStoryboardRequest, OptimizeOsuRequest, OptimizeOsuResult,
    OptimizeRequest, OptimizeResult, OptimizeStoryboardRequest,
};
use crate::request::{
    ApplyEasingRequest, CommandRequest, CreateAnimationRequest, CreateSampleRequest,
    CreateSpriteRequest, CurveDistanceRequest, CurveOffsetRequest, CurvePointRequest, CurveRequest,
    CurveSampleRequest, EasingValueRequest, FftFrequencyRequest, FftRequest,
    GeneratorContextRequest, GetFftRequest, GetOriginVectorRequest, HandleRequest,
    InScreenBoundsRequest, LayerHandleRequest, RandomIntRequest, RandomRequest, RandomSeedRequest,
    SampleExcludeRequest, SampleHandleRequest, SampleWriteOsbRequest, Scene3dGenerateRequest,
    SegmentAddIndexRequest, SegmentChangePositionRequest, SegmentRequest,
    SegmentReverseDepthRequest, SimplifyRequest, SpriteBoundsRequest, SpriteClearCommandsRequest,
    SpriteClearRequest, SpriteExcludeRequest, SpriteInitialStateRequest, SpriteNameRequest,
    SpriteTimeRequest, SpriteWriteOsbRequest, StartLoopGroupRequest, StartTriggerGroupRequest,
    TextRequest, TimeRequest,
};
use crate::response::{
    AudioDurationResult, BitmapInfo, BoolResult, EasingResult, FftResult, ImportOsbResult,
    IntResult, LoadBeatmapResult, OkResult, ParseOsbResult, PointListResult, RandomResult,
    ScalarResult, SeedResult, SegmentCleanResult, SegmentDiscardResult, SegmentIndexesResult,
    SpriteCountResult, StringResult, VersionResult,
};
use crate::runtime_classes::{
    BeatmapBpmResult, BeatmapCountResult, BeatmapNameRequest, BeatmapTimeRequest,
    BeatmapValueRequest, BeatmapsResult, ControlPointBpmResult, ControlPointInheritedResult,
    ControlPointValueRequest, ControlPointsResult, DiagnoseBeatmapRequest,
    DiagnoseStoryboardRequest, DifficultyRangeRequest, FrameIndexResult, GeneratorContextInfo,
    HitObjectsResult, OptionalControlPointResult, TimingPointsResult, TimingTickRequest,
    TimingTickSpanRequest, TimingTicksResult,
};
use crate::scene_ops::{
    Camera2dState, Camera2dStateRequest, Camera3dCreateRequest, Camera3dLinearizeZRequest,
    Camera3dOpacityAtRequest, Camera3dStateRequest, Camera3dToScreenSpaceRequest,
    GeneratorCameraCreateRequest, GeneratorNodeCreateRequest, GeneratorSegmentRequest,
    GeneratorSpriteCreateRequest, Line2dCreateRequest, Line3dCreateRequest, Line3dExCreateRequest,
    Mesh2dCreateRequest, Mesh3dCreateRequest, Node2dAddChildRequest, Node2dCreateRequest,
    Node2dTimeRangeRequest, Node3dAddChildRequest, Node3dCreateRequest, Node3dTimeRangeRequest,
    Object2dState, Object2dStateRequest, Object3dRotationFlipRequest, Object3dState,
    Object3dStateRequest, SceneCameraValue, SceneCreateRequest, SceneGenerateRequest, SceneInput,
    SceneNodeValue, Sprite3dCreateRequest, TimeRangeResult, Triangle2dCreateRequest,
    Triangle3dCreateRequest,
};
use crate::storyboard::{SpriteCommandStats, SpriteCommandsResult, Storyboard};
use crate::storyboarding2d::{
    Camera2dInput, Node2dInput, Scene2dAddChildRequest, Scene2dCreateNodeRequest,
    Scene2dCreateSpriteRequest, Scene2dGenerateRequest, Scene2dInput, Scene2dTimeRangeRequest,
    Scene2dTimeRangeResult,
};
use crate::storyboarding3d::{
    BakedStoryboard, Camera3dInput, Node3dInput, Scene3dAddChildRequest,
    Scene3dCreateSpriteRequest, Scene3dInput, Scene3dTimeRangeRequest, Scene3dTimeRangeResult,
};
use crate::OszManifest;

#[utoipa::path(
    post,
    path = "/bridge/Core.version",
    tag = "Core",
    operation_id = "Core.version",
    responses((status = 200, description = "The runtime version", body = VersionResult))
)]
#[allow(dead_code)]
pub(crate) fn version() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene2d.generate",
    tag = "Scene2d",
    operation_id = "Scene2d.generate",
    request_body = Scene2dGenerateRequest,
    responses((status = 200, description = "The baked 2D storyboard", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn generate_scene2d() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene2d.createNode",
    tag = "Scene2d",
    operation_id = "Scene2d.createNode",
    request_body = Scene2dCreateNodeRequest,
    responses((status = 200, description = "A new group node", body = Node2dInput))
)]
#[allow(dead_code)]
pub(crate) fn create_scene2d_node() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene2d.createSprite",
    tag = "Scene2d",
    operation_id = "Scene2d.createSprite",
    request_body = Scene2dCreateSpriteRequest,
    responses((status = 200, description = "A new sprite node", body = Node2dInput))
)]
#[allow(dead_code)]
pub(crate) fn create_scene2d_sprite() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene2d.addChild",
    tag = "Scene2d",
    operation_id = "Scene2d.addChild",
    request_body = Scene2dAddChildRequest,
    responses((status = 200, description = "The updated scene", body = Scene2dInput))
)]
#[allow(dead_code)]
pub(crate) fn add_scene2d_child() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene2d.timeRange",
    tag = "Scene2d",
    operation_id = "Scene2d.timeRange",
    request_body = Scene2dTimeRangeRequest,
    responses((status = 200, description = "The scene's keyframed span", body = Scene2dTimeRangeResult))
)]
#[allow(dead_code)]
pub(crate) fn scene2d_time_range() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene3d.generate",
    tag = "Scene3d",
    operation_id = "Scene3d.generate",
    request_body = Scene3dGenerateRequest,
    responses((status = 200, description = "Baked command spans", body = BakedStoryboard))
)]
#[allow(dead_code)]
pub(crate) fn generate_scene3d() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene3d.createNode",
    tag = "Scene3d",
    operation_id = "Scene3d.createNode",
    request_body = Node3dCreateRequest,
    responses((status = 200, description = "A new 3D node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn create_scene3d_node() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene3d.createSprite",
    tag = "Scene3d",
    operation_id = "Scene3d.createSprite",
    request_body = Scene3dCreateSpriteRequest,
    responses((status = 200, description = "A new 3D sprite node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn create_scene3d_sprite() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene3d.addChild",
    tag = "Scene3d",
    operation_id = "Scene3d.addChild",
    request_body = Scene3dAddChildRequest,
    responses((status = 200, description = "The updated scene", body = Scene3dInput))
)]
#[allow(dead_code)]
pub(crate) fn add_scene3d_child() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene3d.timeRange",
    tag = "Scene3d",
    operation_id = "Scene3d.timeRange",
    request_body = Scene3dTimeRangeRequest,
    responses((status = 200, description = "The scene's keyframed span", body = Scene3dTimeRangeResult))
)]
#[allow(dead_code)]
pub(crate) fn scene3d_time_range() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseOsu",
    tag = "Parsing",
    operation_id = "Parsing.parseOsu",
    request_body = TextRequest,
    responses((status = 200, description = "The parsed beatmap", body = Beatmap))
)]
#[allow(dead_code)]
pub(crate) fn parse_osu() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseOsuFile",
    tag = "Parsing",
    operation_id = "Parsing.parseOsuFile",
    request_body = PathRequest,
    responses((status = 200, description = "The parsed beatmap", body = Beatmap))
)]
#[allow(dead_code)]
pub(crate) fn parse_osu_file() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseOsb",
    tag = "Parsing",
    operation_id = "Parsing.parseOsb",
    request_body = TextRequest,
    responses((status = 200, description = "The storyboard summary", body = ParseOsbResult))
)]
#[allow(dead_code)]
pub(crate) fn parse_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.exportOsu",
    tag = "Parsing",
    operation_id = "Parsing.exportOsu",
    request_body = ExportOsuRequest,
    responses((status = 200, description = "The serialized .osu text", body = ExportOsuResult))
)]
#[allow(dead_code)]
pub(crate) fn export_osu() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.importOsz",
    tag = "Parsing",
    operation_id = "Parsing.importOsz",
    request_body = OszImportRequest,
    responses((status = 200, description = "The extracted archive manifest", body = OszManifest))
)]
#[allow(dead_code)]
pub(crate) fn import_osz() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.exportOsz",
    tag = "Parsing",
    operation_id = "Parsing.exportOsz",
    request_body = OszExportRequest,
    responses((status = 200, description = "The written archive manifest", body = OszManifest))
)]
#[allow(dead_code)]
pub(crate) fn export_osz() {}

#[utoipa::path(
    post,
    path = "/bridge/Audio.fft",
    tag = "Audio",
    operation_id = "Audio.fft",
    request_body = FftRequest,
    responses((status = 200, description = "The FFT magnitudes", body = FftResult))
)]
#[allow(dead_code)]
pub(crate) fn fft() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.importOsb",
    tag = "Generator",
    operation_id = "Generator.importOsb",
    request_body = TextRequest,
    responses((status = 200, description = "The sprite count after import", body = ImportOsbResult))
)]
#[allow(dead_code)]
pub(crate) fn import_osb() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.loadBeatmap",
    tag = "Generator",
    operation_id = "Generator.loadBeatmap",
    request_body = TextRequest,
    responses((status = 200, description = "A summary of the loaded beatmap", body = LoadBeatmapResult))
)]
#[allow(dead_code)]
pub(crate) fn load_beatmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.beatmap",
    tag = "Generator",
    operation_id = "Generator.beatmap",
    responses((status = 200, description = "The loaded beatmap, or null", body = Beatmap))
)]
#[allow(dead_code)]
pub(crate) fn beatmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.timingPointAt",
    tag = "Generator",
    operation_id = "Generator.timingPointAt",
    request_body = TimeRequest,
    responses((status = 200, description = "The active red timing point", body = ControlPoint))
)]
#[allow(dead_code)]
pub(crate) fn timing_point_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.controlPointAt",
    tag = "Generator",
    operation_id = "Generator.controlPointAt",
    request_body = TimeRequest,
    responses((status = 200, description = "The active control point, or null", body = ControlPoint))
)]
#[allow(dead_code)]
pub(crate) fn control_point_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.layerHandle",
    tag = "Generator",
    operation_id = "Generator.layerHandle",
    request_body = LayerHandleRequest,
    responses((status = 200, description = "The layer handle", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn layer_handle() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createSprite",
    tag = "Layer",
    operation_id = "Layer.createSprite",
    request_body = CreateSpriteRequest,
    responses((status = 200, description = "The new sprite handle", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn create_sprite() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createAnimation",
    tag = "Layer",
    operation_id = "Layer.createAnimation",
    request_body = CreateAnimationRequest,
    responses((status = 200, description = "The new animation handle", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn create_animation() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.command",
    tag = "Sprite",
    operation_id = "Sprite.command",
    request_body = CommandRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn command() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.startLoopGroup",
    tag = "Sprite",
    operation_id = "Sprite.startLoopGroup",
    request_body = StartLoopGroupRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn start_loop_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.endGroup",
    tag = "Sprite",
    operation_id = "Sprite.endGroup",
    request_body = HandleRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn end_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.startTriggerGroup",
    tag = "Sprite",
    operation_id = "Sprite.startTriggerGroup",
    request_body = StartTriggerGroupRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn start_trigger_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.stateAt",
    tag = "Sprite",
    operation_id = "Sprite.stateAt",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The sampled sprite state", body = SpriteState))
)]
#[allow(dead_code)]
pub(crate) fn sprite_state_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.info",
    tag = "Sprite",
    operation_id = "Sprite.info",
    request_body = HandleRequest,
    responses((status = 200, description = "The sprite's initial state", body = SpriteInfo))
)]
#[allow(dead_code)]
pub(crate) fn sprite_info() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.commands",
    tag = "Sprite",
    operation_id = "Sprite.commands",
    request_body = HandleRequest,
    responses((status = 200, description = "The sprite's commands, loops and triggers", body = SpriteCommandsResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_commands() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.commandStats",
    tag = "Sprite",
    operation_id = "Sprite.commandStats",
    request_body = HandleRequest,
    responses((status = 200, description = "The sprite's command counts, costs, bounds and diagnostics", body = SpriteCommandStats))
)]
#[allow(dead_code)]
pub(crate) fn sprite_command_stats() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.clearAllCommands",
    tag = "Sprite",
    operation_id = "Sprite.clearAllCommands",
    request_body = SpriteClearRequest,
    responses((status = 200, description = "Whether any commands were cleared", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_clear_all_commands() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.clearCommands",
    tag = "Sprite",
    operation_id = "Sprite.clearCommands",
    request_body = SpriteClearCommandsRequest,
    responses((status = 200, description = "Whether any commands were cleared", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_clear_commands() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.isActive",
    tag = "Sprite",
    operation_id = "Sprite.isActive",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "Whether any command is active at the time", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_is_active() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.inScreenBounds",
    tag = "Sprite",
    operation_id = "Sprite.inScreenBounds",
    request_body = SpriteBoundsRequest,
    responses((status = 200, description = "Whether the sprite's sampled bounds intersect the screen", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_in_screen_bounds() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.timeRange",
    tag = "Sprite",
    operation_id = "Sprite.timeRange",
    request_body = HandleRequest,
    responses((status = 200, description = "The sprite's command time span", body = TimeRangeResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_time_range() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.setInitialState",
    tag = "Sprite",
    operation_id = "Sprite.setInitialState",
    request_body = SpriteInitialStateRequest,
    responses((status = 200, description = "The updated sprite state", body = SpriteInfo))
)]
#[allow(dead_code)]
pub(crate) fn sprite_set_initial_state() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.writeOsb",
    tag = "Sprite",
    operation_id = "Sprite.writeOsb",
    request_body = SpriteWriteOsbRequest,
    responses((status = 200, description = "The sprite's `.osb` text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_write_osb() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.setName",
    tag = "Sprite",
    operation_id = "Sprite.setName",
    request_body = SpriteNameRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_set_name() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.setExclude",
    tag = "Sprite",
    operation_id = "Sprite.setExclude",
    request_body = SpriteExcludeRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_set_exclude() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createSample",
    tag = "Layer",
    operation_id = "Layer.createSample",
    request_body = CreateSampleRequest,
    responses((status = 200, description = "The new sample handle", body = SampleHandle))
)]
#[allow(dead_code)]
pub(crate) fn create_sample() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.sprites",
    tag = "Layer",
    operation_id = "Layer.sprites",
    request_body = SegmentRequest,
    responses((status = 200, description = "The layer's sprites", body = SpritesResult))
)]
#[allow(dead_code)]
pub(crate) fn layer_sprites() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.samples",
    tag = "Layer",
    operation_id = "Layer.samples",
    request_body = SegmentRequest,
    responses((status = 200, description = "The layer's sound samples", body = SamplesResult))
)]
#[allow(dead_code)]
pub(crate) fn layer_samples() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createSegment",
    tag = "Layer",
    operation_id = "Layer.createSegment",
    request_body = SegmentRequest,
    responses((status = 200, description = "The new segment handle", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn create_segment() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.reverseDepth",
    tag = "Layer",
    operation_id = "Layer.reverseDepth",
    request_body = SegmentReverseDepthRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn segment_reverse_depth() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.addIndex",
    tag = "Layer",
    operation_id = "Layer.addIndex",
    request_body = SegmentAddIndexRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn segment_add_index() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.indexes",
    tag = "Layer",
    operation_id = "Layer.indexes",
    request_body = SegmentRequest,
    responses((status = 200, description = "The segment's indexes and bounds", body = SegmentIndexesResult))
)]
#[allow(dead_code)]
pub(crate) fn segment_indexes() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.changePosition",
    tag = "Layer",
    operation_id = "Layer.changePosition",
    request_body = SegmentChangePositionRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn segment_change_position() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.moveToTop",
    tag = "Layer",
    operation_id = "Layer.moveToTop",
    request_body = SegmentRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn segment_move_to_top() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.moveToBottom",
    tag = "Layer",
    operation_id = "Layer.moveToBottom",
    request_body = SegmentRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn segment_move_to_bottom() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.clean",
    tag = "Layer",
    operation_id = "Layer.clean",
    request_body = SegmentRequest,
    responses((status = 200, description = "The number of sprites removed", body = SegmentCleanResult))
)]
#[allow(dead_code)]
pub(crate) fn segment_clean() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.discard",
    tag = "Layer",
    operation_id = "Layer.discard",
    request_body = SegmentRequest,
    responses((status = 200, description = "The remaining top-level layer count", body = SegmentDiscardResult))
)]
#[allow(dead_code)]
pub(crate) fn segment_discard() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.discardSprite",
    tag = "Layer",
    operation_id = "Layer.discardSprite",
    request_body = HandleRequest,
    responses((status = 200, description = "Whether the sprite was discarded", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn segment_discard_sprite() {}

#[utoipa::path(
    post,
    path = "/bridge/Audio.getFft",
    tag = "Audio",
    operation_id = "Audio.getFft",
    request_body = GetFftRequest,
    responses((status = 200, description = "The FFT magnitudes", body = FftResult))
)]
#[allow(dead_code)]
pub(crate) fn get_fft() {}

#[utoipa::path(
    post,
    path = "/runtime/Audio.getFftFrequency",
    tag = "Audio",
    operation_id = "Audio.getFftFrequency",
    request_body = FftFrequencyRequest,
    responses((status = 200, description = "The FFT frequency in hertz", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn audio_get_fft_frequency() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.random",
    tag = "Generator",
    operation_id = "Generator.random",
    request_body = RandomRequest,
    responses((status = 200, description = "A deterministic random value", body = RandomResult))
)]
#[allow(dead_code)]
pub(crate) fn random() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.randomInt",
    tag = "Generator",
    operation_id = "Generator.randomInt",
    request_body = RandomIntRequest,
    responses((status = 200, description = "A deterministic random integer in min..max", body = IntResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_random_int() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.seed",
    tag = "Generator",
    operation_id = "Generator.seed",
    request_body = RandomSeedRequest,
    responses((status = 200, description = "The applied RNG seed", body = SeedResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_seed() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.randomSeed",
    tag = "Generator",
    operation_id = "Generator.randomSeed",
    responses((status = 200, description = "The current RNG seed", body = SeedResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_random_seed() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getFftFrequency",
    tag = "Generator",
    operation_id = "Generator.getFftFrequency",
    request_body = FftFrequencyRequest,
    responses((status = 200, description = "The FFT frequency in hertz", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_fft_frequency() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getFft",
    tag = "Generator",
    operation_id = "Generator.getFft",
    request_body = GetFftRequest,
    responses((status = 200, description = "The FFT magnitudes", body = FftResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_fft() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.audioDuration",
    tag = "Generator",
    operation_id = "Generator.audioDuration",
    responses((status = 200, description = "The loaded audio duration in milliseconds", body = AudioDurationResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_audio_duration() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.loadAudio",
    tag = "Generator",
    operation_id = "Generator.loadAudio",
    request_body = PathRequest,
    responses((status = 200, description = "The loaded audio duration in milliseconds", body = AudioDurationResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_load_audio() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.contextInfo",
    tag = "Generator",
    operation_id = "Generator.contextInfo",
    responses((status = 200, description = "The generator context metadata", body = GeneratorContextInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_context_info() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureContext",
    tag = "Generator",
    operation_id = "Generator.configureContext",
    request_body = GeneratorContextRequest,
    responses((status = 200, description = "The updated generator context metadata", body = GeneratorContextInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_context() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.addDependency",
    tag = "Generator",
    operation_id = "Generator.addDependency",
    request_body = PathRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_add_dependency() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.isWatched",
    tag = "Generator",
    operation_id = "Generator.isWatched",
    request_body = PathRequest,
    responses((status = 200, description = "Whether the path is a registered dependency", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_is_watched() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.log",
    tag = "Generator",
    operation_id = "Generator.log",
    request_body = TextRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_log() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.setLog",
    tag = "Generator",
    operation_id = "Generator.setLog",
    request_body = TextRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_set_log() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.logText",
    tag = "Generator",
    operation_id = "Generator.logText",
    responses((status = 200, description = "The generator log text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_log_text() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getMapsetBitmap",
    tag = "Generator",
    operation_id = "Generator.getMapsetBitmap",
    request_body = PathRequest,
    responses((status = 200, description = "The mapset image dimensions", body = BitmapInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_mapset_bitmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getProjectBitmap",
    tag = "Generator",
    operation_id = "Generator.getProjectBitmap",
    request_body = PathRequest,
    responses((status = 200, description = "The project image dimensions", body = BitmapInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_project_bitmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getBitmap",
    tag = "Generator",
    operation_id = "Generator.getBitmap",
    request_body = PathRequest,
    responses((status = 200, description = "The image dimensions at an arbitrary path", body = BitmapInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_bitmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.readProjectFile",
    tag = "Generator",
    operation_id = "Generator.readProjectFile",
    request_body = PathRequest,
    responses((status = 200, description = "The project file's text contents", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_read_project_file() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.readMapsetFile",
    tag = "Generator",
    operation_id = "Generator.readMapsetFile",
    request_body = PathRequest,
    responses((status = 200, description = "The mapset file's text contents", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_read_mapset_file() {}

#[utoipa::path(
    post,
    path = "/bridge/Core.applyEasing",
    tag = "Core",
    operation_id = "Core.applyEasing",
    request_body = ApplyEasingRequest,
    responses((status = 200, description = "The eased value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn apply_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Core.easingValue",
    tag = "Core",
    operation_id = "Core.easingValue",
    request_body = EasingValueRequest,
    responses((status = 200, description = "The eased value (named easing or cubic-bezier)", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_value() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.storyboard",
    tag = "Generator",
    operation_id = "Generator.storyboard",
    responses((status = 200, description = "The built storyboard model", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn storyboard() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.spriteCount",
    tag = "Generator",
    operation_id = "Generator.spriteCount",
    responses((status = 200, description = "The storyboard sprite count", body = SpriteCountResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_count() {}
#[utoipa::path(
    post,
    path = "/bridge/Audio.audioDuration",
    tag = "Audio",
    operation_id = "Audio.audioDuration",
    responses((status = 200, description = "The loaded audio duration", body = AudioDurationResult))
)]
#[allow(dead_code)]
pub(crate) fn audio_duration() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.length",
    tag = "Curve",
    operation_id = "Curve.length",
    request_body = CurveRequest,
    responses((status = 200, description = "The curve's arc length", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_length() {}
#[utoipa::path(
    post,
    path = "/bridge/Curve.boundingBox",
    tag = "Curve",
    operation_id = "Curve.boundingBox",
    request_body = CurveRequest,
    responses((status = 200, description = "The curve's axis-aligned bounding box", body = Box2))
)]
#[allow(dead_code)]
pub(crate) fn curve_bounding_box() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.point",
    tag = "Curve",
    operation_id = "Curve.point",
    request_body = CurvePointRequest,
    responses((status = 200, description = "The point at `t`, parametrically or by arc length", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn curve_point() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.tangent",
    tag = "Curve",
    operation_id = "Curve.tangent",
    request_body = CurvePointRequest,
    responses((status = 200, description = "The unit tangent at `t`", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn curve_tangent() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.sample",
    tag = "Curve",
    operation_id = "Curve.sample",
    request_body = CurveSampleRequest,
    responses((status = 200, description = "`count` points along the curve", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_sample() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.simplify",
    tag = "Parsing",
    operation_id = "Parsing.simplify",
    request_body = SimplifyRequest,
    responses((status = 200, description = "The simplified polyline", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn simplify() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.normal",
    tag = "Curve",
    operation_id = "Curve.normal",
    request_body = CurvePointRequest,
    responses((status = 200, description = "The unit normal at `t`", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn curve_normal() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.curvature",
    tag = "Curve",
    operation_id = "Curve.curvature",
    request_body = CurvePointRequest,
    responses((status = 200, description = "The curvature at `t`", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_curvature() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.distanceTo",
    tag = "Curve",
    operation_id = "Curve.distanceTo",
    request_body = CurveDistanceRequest,
    responses((status = 200, description = "The distance from a point to the curve", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_distance_to() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.offset",
    tag = "Curve",
    operation_id = "Curve.offset",
    request_body = CurveOffsetRequest,
    responses((status = 200, description = "The polyline offset along the curve's normal", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_offset() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.arc",
    tag = "Curve",
    operation_id = "Curve.arc",
    request_body = ArcRequest,
    responses((status = 200, description = "Points along a circular arc", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_arc() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.ellipse",
    tag = "Curve",
    operation_id = "Curve.ellipse",
    request_body = EllipseRequest,
    responses((status = 200, description = "Points around an ellipse", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_ellipse() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.fit",
    tag = "Curve",
    operation_id = "Curve.fit",
    request_body = FitRequest,
    responses((status = 200, description = "The fitted cubic Bézier segments", body = FitResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_fit() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.stroke",
    tag = "Curve",
    operation_id = "Curve.stroke",
    request_body = StrokeRequest,
    responses((status = 200, description = "The closed stroke outline", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_stroke() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.boolean",
    tag = "Curve",
    operation_id = "Curve.boolean",
    request_body = BooleanRequest,
    responses((status = 200, description = "The resulting contours", body = ContourListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_boolean() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.lineIntersect",
    tag = "Curve",
    operation_id = "Curve.lineIntersect",
    request_body = LineIntersectRequest,
    responses((status = 200, description = "The intersection point, or null", body = OptionalPointResult))
)]
#[allow(dead_code)]
pub(crate) fn line_intersect() {}

#[utoipa::path(
    post,
    path = "/bridge/Diagnostics.diagnoseOsb",
    tag = "Diagnostics",
    operation_id = "Diagnostics.diagnoseOsb",
    request_body = TextRequest,
    responses((status = 200, description = "Diagnostics for an `.osb` storyboard", body = DiagnosticReport))
)]
#[allow(dead_code)]
pub(crate) fn diagnose_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/Diagnostics.diagnoseOsu",
    tag = "Diagnostics",
    operation_id = "Diagnostics.diagnoseOsu",
    request_body = TextRequest,
    responses((status = 200, description = "Diagnostics for an `.osu` beatmap", body = DiagnosticReport))
)]
#[allow(dead_code)]
pub(crate) fn diagnose_osu() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.optimizeOsb",
    tag = "Optimize",
    operation_id = "Optimize.optimizeOsb",
    request_body = OptimizeRequest,
    responses((status = 200, description = "The optimized `.osb` text and stats", body = OptimizeResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.optimizeStoryboard",
    tag = "Optimize",
    operation_id = "Optimize.optimizeStoryboard",
    request_body = OptimizeStoryboardRequest,
    responses((status = 200, description = "The optimized `.osb` text and stats", body = OptimizeResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_storyboard() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.exportOsb",
    tag = "Optimize",
    operation_id = "Optimize.exportOsb",
    request_body = ExportOsbRequest,
    responses((status = 200, description = "The exported `.osb` text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn export_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.exportStoryboard",
    tag = "Optimize",
    operation_id = "Optimize.exportStoryboard",
    request_body = ExportStoryboardRequest,
    responses((status = 200, description = "The exported `.osb` text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn export_storyboard_model() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.optimizeOsu",
    tag = "Optimize",
    operation_id = "Optimize.optimizeOsu",
    request_body = OptimizeOsuRequest,
    responses((status = 200, description = "The optimized `.osu` text and stats", body = OptimizeOsuResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_osu() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.info",
    tag = "Image",
    operation_id = "Image.info",
    request_body = PathRequest,
    responses((status = 200, description = "The image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_info() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.process",
    tag = "Image",
    operation_id = "Image.process",
    request_body = ImageProcessRequest,
    responses((status = 200, description = "The processed image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_process() {}

#[utoipa::path(
    post,
    path = "/bridge/ImageGen.renderShapes",
    tag = "ImageGen",
    operation_id = "ImageGen.renderShapes",
    request_body = RenderShapesRequest,
    responses((status = 200, description = "The rendered image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn render_shapes() {}

#[utoipa::path(
    post,
    path = "/bridge/ImageGen.packAtlas",
    tag = "ImageGen",
    operation_id = "ImageGen.packAtlas",
    request_body = AtlasRequest,
    responses((status = 200, description = "The packed atlas", body = AtlasResult))
)]
#[allow(dead_code)]
pub(crate) fn pack_atlas() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.info",
    tag = "Media",
    operation_id = "Media.info",
    request_body = PathRequest,
    responses((status = 200, description = "The media metadata", body = MediaInfo))
)]
#[allow(dead_code)]
pub(crate) fn media_info() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.extractFrames",
    tag = "Media",
    operation_id = "Media.extractFrames",
    request_body = ExtractFramesRequest,
    responses((status = 200, description = "The extracted frame count", body = FrameResult))
)]
#[allow(dead_code)]
pub(crate) fn extract_frames() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.encodeVideo",
    tag = "Media",
    operation_id = "Media.encodeVideo",
    request_body = EncodeVideoRequest,
    responses((status = 200, description = "The encoded video's metadata", body = MediaInfo))
)]
#[allow(dead_code)]
pub(crate) fn encode_video() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.extractAudio",
    tag = "Media",
    operation_id = "Media.extractAudio",
    request_body = ExtractAudioRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn extract_audio() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.exportStoryboard",
    tag = "Media",
    operation_id = "Media.exportStoryboard",
    request_body = StoryboardVideoRequest,
    responses((status = 200, description = "The exported video's metadata", body = MediaInfo))
)]
#[allow(dead_code)]
pub(crate) fn export_storyboard() {}

#[utoipa::path(
    post,
    path = "/bridge/Core.getOriginVector",
    tag = "Core",
    operation_id = "Core.getOriginVector",
    request_body = GetOriginVectorRequest,
    responses((status = 200, description = "The anchor offset for the origin", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn get_origin_vector() {}

#[utoipa::path(
    post,
    path = "/bridge/Core.inScreenBounds",
    tag = "Core",
    operation_id = "Core.inScreenBounds",
    request_body = InScreenBoundsRequest,
    responses((status = 200, description = "Whether the sprite's bounds intersect the screen", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn in_screen_bounds() {}

#[utoipa::path(
    post,
    path = "/bridge/Helpers.keyframes",
    tag = "Helpers",
    operation_id = "Helpers.keyframes",
    request_body = HelperRequest,
    responses((status = 200, description = "The helper's result (a keyframe channel or vectors)", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn storyboarding3d_helper() {}

#[utoipa::path(
    post,
    path = "/bridge/Helpers.call",
    tag = "Helpers",
    operation_id = "Helpers.call",
    request_body = HelperRequest,
    responses((status = 200, description = "The shared motion-graphics helper's result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn helper() {}

#[utoipa::path(
    post,
    path = "/bridge/Helpers.commands",
    tag = "Helpers",
    operation_id = "Helpers.commands",
    request_body = HelperRequest,
    responses((status = 200, description = "The helper's result (a command list or scalar)", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn storyboard_helper() {}

// -- scene/object value classes --------------------------------------------

#[utoipa::path(
    post,
    path = "/runtime/Generator.createLayer",
    tag = "Generator",
    operation_id = "Generator.createLayer",
    request_body = LayerHandleRequest,
    responses((status = 200, description = "The layer handle", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_layer() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getLayer",
    tag = "Generator",
    operation_id = "Generator.getLayer",
    request_body = LayerHandleRequest,
    responses((status = 200, description = "The layer handle", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_layer() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSegment",
    tag = "Generator",
    operation_id = "Generator.createSegment",
    request_body = GeneratorSegmentRequest,
    responses((status = 200, description = "The new segment handle", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_segment() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createScene",
    tag = "Generator",
    operation_id = "Generator.createScene",
    request_body = SceneCreateRequest,
    responses((status = 200, description = "An empty scene value", body = SceneInput))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_scene() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createWorld",
    tag = "Generator",
    operation_id = "Generator.createWorld",
    request_body = SceneCreateRequest,
    responses((status = 200, description = "An empty world value", body = SceneInput))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_world() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.generateScene",
    tag = "Generator",
    operation_id = "Generator.generateScene",
    request_body = SceneGenerateRequest,
    responses((status = 200, description = "The baked storyboard model", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn generator_generate_scene() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createNode",
    tag = "Generator",
    operation_id = "Generator.createNode",
    request_body = GeneratorNodeCreateRequest,
    responses((status = 200, description = "A new 2D or 3D node value", body = SceneNodeValue))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_node() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSprite",
    tag = "Generator",
    operation_id = "Generator.createSprite",
    request_body = GeneratorSpriteCreateRequest,
    responses((status = 200, description = "A new 2D or 3D sprite node value", body = SceneNodeValue))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sprite() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createCamera",
    tag = "Generator",
    operation_id = "Generator.createCamera",
    request_body = GeneratorCameraCreateRequest,
    responses((status = 200, description = "A new 2D or 3D camera value", body = SceneCameraValue))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_camera() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createLine",
    tag = "Generator",
    operation_id = "Generator.createLine",
    request_body = Line3dCreateRequest,
    responses((status = 200, description = "A new 3D line node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_line() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createTriangle",
    tag = "Generator",
    operation_id = "Generator.createTriangle",
    request_body = Triangle3dCreateRequest,
    responses((status = 200, description = "A new 3D triangle node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_triangle() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createMesh",
    tag = "Generator",
    operation_id = "Generator.createMesh",
    request_body = Mesh3dCreateRequest,
    responses((status = 200, description = "A new 3D mesh node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_mesh() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.generate",
    tag = "Generator",
    operation_id = "Generator.generate",
    responses((status = 200, description = "The built storyboard model", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn generator_generate() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.beginTransaction",
    tag = "Generator",
    operation_id = "Generator.beginTransaction",
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_begin_transaction() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.commitTransaction",
    tag = "Generator",
    operation_id = "Generator.commitTransaction",
    responses((status = 200, description = "Whether a transaction was committed", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_commit_transaction() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.rollbackTransaction",
    tag = "Generator",
    operation_id = "Generator.rollbackTransaction",
    responses((status = 200, description = "Whether a transaction was rolled back", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_rollback_transaction() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.loadBeatmapFile",
    tag = "Generator",
    operation_id = "Generator.loadBeatmapFile",
    request_body = PathRequest,
    responses((status = 200, description = "A summary of the loaded beatmap", body = LoadBeatmapResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_load_beatmap_file() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.loadMapset",
    tag = "Generator",
    operation_id = "Generator.loadMapset",
    request_body = PathRequest,
    responses((status = 200, description = "The beatmaps loaded from the mapset directory", body = BeatmapsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_load_mapset() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.beatmaps",
    tag = "Generator",
    operation_id = "Generator.beatmaps",
    responses((status = 200, description = "The loaded beatmaps", body = BeatmapsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_beatmaps() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.beatmapCount",
    tag = "Generator",
    operation_id = "Generator.beatmapCount",
    responses((status = 200, description = "The number of loaded beatmaps", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_beatmap_count() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getBeatmap",
    tag = "Generator",
    operation_id = "Generator.getBeatmap",
    request_body = BeatmapNameRequest,
    responses((status = 200, description = "The named beatmap, or null", body = Beatmap))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_beatmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.selectBeatmap",
    tag = "Generator",
    operation_id = "Generator.selectBeatmap",
    request_body = BeatmapNameRequest,
    responses((status = 200, description = "Whether a beatmap with the name exists and is now active", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_select_beatmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.hitObjects",
    tag = "Generator",
    operation_id = "Generator.hitObjects",
    responses((status = 200, description = "The active beatmap's hit objects", body = HitObjectsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_hit_objects() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.controlPoints",
    tag = "Generator",
    operation_id = "Generator.controlPoints",
    responses((status = 200, description = "The active beatmap's control points", body = ControlPointsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_control_points() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.timingPoints",
    tag = "Generator",
    operation_id = "Generator.timingPoints",
    responses((status = 200, description = "The active beatmap's red timing points", body = TimingPointsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_timing_points() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.timingTicks",
    tag = "Generator",
    operation_id = "Generator.timingTicks",
    request_body = TimingTickSpanRequest,
    responses((status = 200, description = "The timing ticks in the requested range", body = TimingTicksResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_timing_ticks() {}

#[utoipa::path(
    post,
    path = "/bridge/Object3d.addChild",
    tag = "Object3d",
    operation_id = "Object3d.addChild",
    request_body = Node3dAddChildRequest,
    responses((status = 200, description = "The updated 3D node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn object3d_add_child() {}

#[utoipa::path(
    post,
    path = "/bridge/Node3d.create",
    tag = "Node3d",
    operation_id = "Node3d.create",
    request_body = Node3dCreateRequest,
    responses((status = 200, description = "An empty 3D group node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn node3d_create() {}

#[utoipa::path(
    post,
    path = "/bridge/Node3d.addChild",
    tag = "Node3d",
    operation_id = "Node3d.addChild",
    request_body = Node3dAddChildRequest,
    responses((status = 200, description = "The updated 3D node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn node3d_add_child() {}

#[utoipa::path(
    post,
    path = "/bridge/Node3d.timeRange",
    tag = "Node3d",
    operation_id = "Node3d.timeRange",
    request_body = Node3dTimeRangeRequest,
    responses((status = 200, description = "The node's keyframed span", body = TimeRangeResult))
)]
#[allow(dead_code)]
pub(crate) fn node3d_time_range() {}

#[utoipa::path(
    post,
    path = "/bridge/Object3d.stateAt",
    tag = "Object3d",
    operation_id = "Object3d.stateAt",
    request_body = Object3dStateRequest,
    responses((status = 200, description = "The sampled 3D object state", body = Object3dState))
)]
#[allow(dead_code)]
pub(crate) fn object3d_state_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Camera3d.stateAt",
    tag = "Camera3d",
    operation_id = "Camera3d.stateAt",
    request_body = Camera3dStateRequest,
    responses((status = 200, description = "The sampled 3D camera", body = Camera3dState))
)]
#[allow(dead_code)]
pub(crate) fn camera3d_state_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Object2d.stateAt",
    tag = "Object2d",
    operation_id = "Object2d.stateAt",
    request_body = Object2dStateRequest,
    responses((status = 200, description = "The sampled 2D object state", body = Object2dState))
)]
#[allow(dead_code)]
pub(crate) fn object2d_state_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Camera2d.stateAt",
    tag = "Camera2d",
    operation_id = "Camera2d.stateAt",
    request_body = Camera2dStateRequest,
    responses((status = 200, description = "The sampled 2D camera", body = Camera2dState))
)]
#[allow(dead_code)]
pub(crate) fn camera2d_state_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Sprite3d.create",
    tag = "Sprite3d",
    operation_id = "Sprite3d.create",
    request_body = Sprite3dCreateRequest,
    responses((status = 200, description = "A new 3D sprite node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn sprite3d_create() {}

#[utoipa::path(
    post,
    path = "/bridge/Line2d.create",
    tag = "Line2d",
    operation_id = "Line2d.create",
    request_body = Line2dCreateRequest,
    responses((status = 200, description = "A new 2D line node", body = Node2dInput))
)]
#[allow(dead_code)]
pub(crate) fn line2d_create() {}

#[utoipa::path(
    post,
    path = "/bridge/Triangle2d.create",
    tag = "Triangle2d",
    operation_id = "Triangle2d.create",
    request_body = Triangle2dCreateRequest,
    responses((status = 200, description = "A new 2D triangle node", body = Node2dInput))
)]
#[allow(dead_code)]
pub(crate) fn triangle2d_create() {}

#[utoipa::path(
    post,
    path = "/bridge/Mesh2d.create",
    tag = "Mesh2d",
    operation_id = "Mesh2d.create",
    request_body = Mesh2dCreateRequest,
    responses((status = 200, description = "A new 2D mesh node", body = Node2dInput))
)]
#[allow(dead_code)]
pub(crate) fn mesh2d_create() {}

#[utoipa::path(
    post,
    path = "/bridge/Line3d.create",
    tag = "Line3d",
    operation_id = "Line3d.create",
    request_body = Line3dCreateRequest,
    responses((status = 200, description = "A new 3D line node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn line3d_create() {}

#[utoipa::path(
    post,
    path = "/bridge/Triangle3d.create",
    tag = "Triangle3d",
    operation_id = "Triangle3d.create",
    request_body = Triangle3dCreateRequest,
    responses((status = 200, description = "A new 3D triangle node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn triangle3d_create() {}

#[utoipa::path(
    post,
    path = "/bridge/Mesh3d.create",
    tag = "Mesh3d",
    operation_id = "Mesh3d.create",
    request_body = Mesh3dCreateRequest,
    responses((status = 200, description = "A new 3D mesh node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn mesh3d_create() {}

#[utoipa::path(
    post,
    path = "/bridge/Camera3d.create",
    tag = "Camera3d",
    operation_id = "Camera3d.create",
    request_body = Camera3dCreateRequest,
    responses((status = 200, description = "A new 3D camera value", body = Camera3dInput))
)]
#[allow(dead_code)]
pub(crate) fn camera3d_create() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene3d.createLine",
    tag = "Scene3d",
    operation_id = "Scene3d.createLine",
    request_body = Line3dCreateRequest,
    responses((status = 200, description = "A new 3D line node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn scene3d_create_line() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene3d.createTriangle",
    tag = "Scene3d",
    operation_id = "Scene3d.createTriangle",
    request_body = Triangle3dCreateRequest,
    responses((status = 200, description = "A new 3D triangle node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn scene3d_create_triangle() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene3d.createMesh",
    tag = "Scene3d",
    operation_id = "Scene3d.createMesh",
    request_body = Mesh3dCreateRequest,
    responses((status = 200, description = "A new 3D mesh node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn scene3d_create_mesh() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene3d.createCamera",
    tag = "Scene3d",
    operation_id = "Scene3d.createCamera",
    request_body = Camera3dCreateRequest,
    responses((status = 200, description = "A new 3D camera value", body = Camera3dInput))
)]
#[allow(dead_code)]
pub(crate) fn scene3d_create_camera() {}

#[utoipa::path(
    post,
    path = "/bridge/Object2d.addChild",
    tag = "Object2d",
    operation_id = "Object2d.addChild",
    request_body = Node2dAddChildRequest,
    responses((status = 200, description = "The updated 2D node", body = Node2dInput))
)]
#[allow(dead_code)]
pub(crate) fn object2d_add_child() {}

#[utoipa::path(
    post,
    path = "/bridge/Node2d.create",
    tag = "Node2d",
    operation_id = "Node2d.create",
    request_body = Node2dCreateRequest,
    responses((status = 200, description = "An empty 2D group node", body = Node2dInput))
)]
#[allow(dead_code)]
pub(crate) fn node2d_create() {}

#[utoipa::path(
    post,
    path = "/bridge/Node2d.addChild",
    tag = "Node2d",
    operation_id = "Node2d.addChild",
    request_body = Node2dAddChildRequest,
    responses((status = 200, description = "The updated 2D node", body = Node2dInput))
)]
#[allow(dead_code)]
pub(crate) fn node2d_add_child() {}

#[utoipa::path(
    post,
    path = "/bridge/Node2d.timeRange",
    tag = "Node2d",
    operation_id = "Node2d.timeRange",
    request_body = Node2dTimeRangeRequest,
    responses((status = 200, description = "The node's keyframed span", body = TimeRangeResult))
)]
#[allow(dead_code)]
pub(crate) fn node2d_time_range() {}

#[utoipa::path(
    post,
    path = "/bridge/Sprite2d.create",
    tag = "Sprite2d",
    operation_id = "Sprite2d.create",
    request_body = Scene2dCreateSpriteRequest,
    responses((status = 200, description = "A new 2D sprite node", body = Node2dInput))
)]
#[allow(dead_code)]
pub(crate) fn sprite2d_create() {}

#[utoipa::path(
    post,
    path = "/bridge/Camera2d.create",
    tag = "Camera2d",
    operation_id = "Camera2d.create",
    responses((status = 200, description = "A new 2D camera value", body = Camera2dInput))
)]
#[allow(dead_code)]
pub(crate) fn camera2d_create() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene2d.createCamera",
    tag = "Scene2d",
    operation_id = "Scene2d.createCamera",
    responses((status = 200, description = "A new 2D camera value", body = Camera2dInput))
)]
#[allow(dead_code)]
pub(crate) fn scene2d_create_camera() {}

#[utoipa::path(
    post,
    path = "/bridge/Core.math",
    tag = "Core",
    operation_id = "Core.math",
    request_body = MathRequest,
    responses((status = 200, description = "The stateless math result", body = MathResult))
)]
#[allow(dead_code)]
pub(crate) fn core_math() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.flatten",
    tag = "Curve",
    operation_id = "Curve.flatten",
    request_body = CurveRequest,
    responses((status = 200, description = "The flattened polyline", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_flatten() {}

#[utoipa::path(
    post,
    path = "/bridge/Diagnostics.diagnoseStoryboard",
    tag = "Diagnostics",
    operation_id = "Diagnostics.diagnoseStoryboard",
    request_body = DiagnoseStoryboardRequest,
    responses((status = 200, description = "Diagnostics for the storyboard model", body = DiagnosticReport))
)]
#[allow(dead_code)]
pub(crate) fn diagnose_storyboard_model() {}

#[utoipa::path(
    post,
    path = "/bridge/Diagnostics.diagnoseBeatmap",
    tag = "Diagnostics",
    operation_id = "Diagnostics.diagnoseBeatmap",
    request_body = DiagnoseBeatmapRequest,
    responses((status = 200, description = "Diagnostics for the beatmap model", body = DiagnosticReport))
)]
#[allow(dead_code)]
pub(crate) fn diagnose_beatmap_model() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.call",
    tag = "Keyframe",
    operation_id = "Keyframe.call",
    request_body = HelperRequest,
    responses((status = 200, description = "The keyframe helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.call",
    tag = "Timeline",
    operation_id = "Timeline.call",
    request_body = HelperRequest,
    responses((status = 200, description = "The timeline helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.call",
    tag = "Color",
    operation_id = "Color.call",
    request_body = HelperRequest,
    responses((status = 200, description = "The color helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.call",
    tag = "Command",
    operation_id = "Command.call",
    request_body = HelperRequest,
    responses((status = 200, description = "The command helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.call",
    tag = "Origin",
    operation_id = "Origin.call",
    request_body = HelperRequest,
    responses((status = 200, description = "The origin helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn origin_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.call",
    tag = "Easing",
    operation_id = "Easing.call",
    request_body = HelperRequest,
    responses((status = 200, description = "The easing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Object3d.parseObj",
    tag = "Object3d",
    operation_id = "Object3d.parseObj",
    request_body = ParseObjRequest,
    responses((status = 200, description = "The parsed mesh node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn object3d_parse_obj() {}

#[utoipa::path(
    post,
    path = "/bridge/Object3d.parseStl",
    tag = "Object3d",
    operation_id = "Object3d.parseStl",
    request_body = ParseBytesRequest,
    responses((status = 200, description = "The parsed mesh node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn object3d_parse_stl() {}

#[utoipa::path(
    post,
    path = "/bridge/Object3d.parseGltf",
    tag = "Object3d",
    operation_id = "Object3d.parseGltf",
    request_body = ParseBytesRequest,
    responses((status = 200, description = "The parsed mesh node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn object3d_parse_gltf() {}

#[utoipa::path(
    post,
    path = "/bridge/Subdivision.sprite",
    tag = "Subdivision",
    operation_id = "Subdivision.sprite",
    request_body = SubdivisionRequest,
    responses((status = 200, description = "The subdivision cells", body = SubdivisionResult))
)]
#[allow(dead_code)]
pub(crate) fn subdivision_sprite() {}

#[utoipa::path(
    post,
    path = "/bridge/Orientation.resolve",
    tag = "Orientation",
    operation_id = "Orientation.resolve",
    request_body = OrientationResolveRequest,
    responses((status = 200, description = "The resolved screen rotation and scale", body = ResolvedSpriteOutput))
)]
#[allow(dead_code)]
pub(crate) fn orientation_resolve() {}

#[utoipa::path(
    post,
    path = "/bridge/Loop.detect",
    tag = "Loop",
    operation_id = "Loop.detect",
    request_body = LoopDetectRequest,
    responses((status = 200, description = "The detected loop period, if any", body = LoopDetectResult))
)]
#[allow(dead_code)]
pub(crate) fn loop_detect() {}

#[utoipa::path(
    post,
    path = "/bridge/Procedural.generate",
    tag = "Procedural",
    operation_id = "Procedural.generate",
    request_body = SpriteGenerateRequest,
    responses((status = 200, description = "The generated sprite manifest", body = SpriteManifestResult))
)]
#[allow(dead_code)]
pub(crate) fn procedural_generate() {}

#[utoipa::path(
    post,
    path = "/bridge/Text.layout",
    tag = "Text",
    operation_id = "Text.layout",
    request_body = TextLayoutRequest,
    responses((status = 200, description = "The laid-out glyphs", body = TextLayoutResult))
)]
#[allow(dead_code)]
pub(crate) fn text_layout() {}

#[utoipa::path(
    post,
    path = "/bridge/Text.plane",
    tag = "Text",
    operation_id = "Text.plane",
    request_body = TextLayoutRequest,
    responses((status = 200, description = "A text node ready for a scene", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn text_plane() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.info",
    tag = "Animation",
    operation_id = "Animation.info",
    request_body = HandleRequest,
    responses((status = 200, description = "The animation sprite's initial state and animation metadata", body = SpriteInfo))
)]
#[allow(dead_code)]
pub(crate) fn animation_info() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.frameAt",
    tag = "Animation",
    operation_id = "Animation.frameAt",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The active animation frame", body = FrameIndexResult))
)]
#[allow(dead_code)]
pub(crate) fn animation_frame_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.loopDuration",
    tag = "Animation",
    operation_id = "Animation.loopDuration",
    request_body = HandleRequest,
    responses((status = 200, description = "The duration of one animation loop in milliseconds", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn animation_loop_duration() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.endTime",
    tag = "Animation",
    operation_id = "Animation.endTime",
    request_body = HandleRequest,
    responses((status = 200, description = "The animation's effective end time in milliseconds", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn animation_end_time() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.texturePathAt",
    tag = "Animation",
    operation_id = "Animation.texturePathAt",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The frame-numbered texture path at the time", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn animation_texture_path_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Sample.create",
    tag = "Sample",
    operation_id = "Sample.create",
    request_body = CreateSampleRequest,
    responses((status = 200, description = "The new sample handle", body = SampleHandle))
)]
#[allow(dead_code)]
pub(crate) fn sample_create() {}

#[utoipa::path(
    post,
    path = "/runtime/Sample.info",
    tag = "Sample",
    operation_id = "Sample.info",
    request_body = SampleHandleRequest,
    responses((status = 200, description = "The sample's state and identity", body = SampleInfo))
)]
#[allow(dead_code)]
pub(crate) fn sample_info() {}

#[utoipa::path(
    post,
    path = "/runtime/Sample.setExclude",
    tag = "Sample",
    operation_id = "Sample.setExclude",
    request_body = SampleExcludeRequest,
    responses((status = 200, description = "Acknowledged", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sample_set_exclude() {}

#[utoipa::path(
    post,
    path = "/runtime/Sample.writeOsb",
    tag = "Sample",
    operation_id = "Sample.writeOsb",
    request_body = SampleWriteOsbRequest,
    responses((status = 200, description = "The sample's `.osb` line", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn sample_write_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.timingPointAt",
    tag = "Beatmap",
    operation_id = "Beatmap.timingPointAt",
    request_body = BeatmapTimeRequest,
    responses((status = 200, description = "The active red timing point", body = ControlPoint))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_timing_point_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.controlPointAt",
    tag = "Beatmap",
    operation_id = "Beatmap.controlPointAt",
    request_body = BeatmapTimeRequest,
    responses((status = 200, description = "The active control point, if any", body = OptionalControlPointResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_control_point_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.bpmAt",
    tag = "Beatmap",
    operation_id = "Beatmap.bpmAt",
    request_body = BeatmapTimeRequest,
    responses((status = 200, description = "The BPM at the time", body = BeatmapBpmResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_bpm_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.beatDurationAt",
    tag = "Beatmap",
    operation_id = "Beatmap.beatDurationAt",
    request_body = BeatmapTimeRequest,
    responses((status = 200, description = "The beat duration at the time", body = BeatmapBpmResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_beat_duration_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.hitObjectCount",
    tag = "Beatmap",
    operation_id = "Beatmap.hitObjectCount",
    request_body = BeatmapValueRequest,
    responses((status = 200, description = "The number of hit objects", body = BeatmapCountResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_hit_object_count() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.info",
    tag = "Beatmap",
    operation_id = "Beatmap.info",
    request_body = BeatmapValueRequest,
    responses((status = 200, description = "The beatmap model", body = Beatmap))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_info() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.difficultyRange",
    tag = "Beatmap",
    operation_id = "Beatmap.difficultyRange",
    request_body = DifficultyRangeRequest,
    responses((status = 200, description = "The scaled difficulty value", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_difficulty_range() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.hitObjects",
    tag = "Beatmap",
    operation_id = "Beatmap.hitObjects",
    request_body = BeatmapValueRequest,
    responses((status = 200, description = "The beatmap's hit objects", body = HitObjectsResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_hit_objects() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.controlPoints",
    tag = "Beatmap",
    operation_id = "Beatmap.controlPoints",
    request_body = BeatmapValueRequest,
    responses((status = 200, description = "The beatmap's control points", body = ControlPointsResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_control_points() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.timingPoints",
    tag = "Beatmap",
    operation_id = "Beatmap.timingPoints",
    request_body = BeatmapValueRequest,
    responses((status = 200, description = "The beatmap's red timing points", body = TimingPointsResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_timing_points() {}

#[utoipa::path(
    post,
    path = "/bridge/Beatmap.timingTicks",
    tag = "Beatmap",
    operation_id = "Beatmap.timingTicks",
    request_body = TimingTickRequest,
    responses((status = 200, description = "The timing ticks in the requested range", body = TimingTicksResult))
)]
#[allow(dead_code)]
pub(crate) fn beatmap_timing_ticks() {}

#[utoipa::path(
    post,
    path = "/bridge/ControlPoint.bpm",
    tag = "ControlPoint",
    operation_id = "ControlPoint.bpm",
    request_body = ControlPointValueRequest,
    responses((status = 200, description = "The BPM for the control point", body = ControlPointBpmResult))
)]
#[allow(dead_code)]
pub(crate) fn control_point_bpm() {}

#[utoipa::path(
    post,
    path = "/bridge/ControlPoint.isInherited",
    tag = "ControlPoint",
    operation_id = "ControlPoint.isInherited",
    request_body = ControlPointValueRequest,
    responses((status = 200, description = "Whether the control point is inherited", body = ControlPointInheritedResult))
)]
#[allow(dead_code)]
pub(crate) fn control_point_is_inherited() {}

// -- typed motion-graphics helpers --

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.stagger",
    tag = "Keyframe",
    operation_id = "Keyframe.stagger",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.stagger helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_stagger() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.pulse",
    tag = "Keyframe",
    operation_id = "Keyframe.pulse",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.pulse helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_pulse() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.scatter",
    tag = "Keyframe",
    operation_id = "Keyframe.scatter",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.scatter helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_scatter() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.flatten",
    tag = "Keyframe",
    operation_id = "Keyframe.flatten",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.flatten helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_flatten() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.scaleKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.scaleKeyframes",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.scaleKeyframes helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_scale_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.offsetKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.offsetKeyframes",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.offsetKeyframes helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_offset_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.mirror",
    tag = "Keyframe",
    operation_id = "Keyframe.mirror",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.mirror helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_mirror() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.randomize",
    tag = "Keyframe",
    operation_id = "Keyframe.randomize",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.randomize helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_randomize() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.reverseKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.reverseKeyframes",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.reverseKeyframes helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_reverse_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.repeatKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.repeatKeyframes",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.repeatKeyframes helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_repeat_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.loopKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.loopKeyframes",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.loopKeyframes helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_loop_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.resampleKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.resampleKeyframes",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.resampleKeyframes helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_resample_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.smoothKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.smoothKeyframes",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.smoothKeyframes helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_smooth_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.simplifyKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.simplifyKeyframes",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.simplifyKeyframes helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_simplify_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.alignKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.alignKeyframes",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.alignKeyframes helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_align_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.easeKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.easeKeyframes",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.easeKeyframes helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_ease_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.mergeKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.mergeKeyframes",
    request_body = KeyframeRequest,
    responses((status = 200, description = "The Keyframe.mergeKeyframes helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_merge_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.new",
    tag = "Timeline",
    operation_id = "Timeline.new",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.new helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_new() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.duration",
    tag = "Timeline",
    operation_id = "Timeline.duration",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.duration helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_duration() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.timeRange",
    tag = "Timeline",
    operation_id = "Timeline.timeRange",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.timeRange helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_time_range() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.shift",
    tag = "Timeline",
    operation_id = "Timeline.shift",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.shift helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_shift() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.scale",
    tag = "Timeline",
    operation_id = "Timeline.scale",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.scale helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.reverse",
    tag = "Timeline",
    operation_id = "Timeline.reverse",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.reverse helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_reverse() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.repeat",
    tag = "Timeline",
    operation_id = "Timeline.repeat",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.repeat helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_repeat() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.stagger",
    tag = "Timeline",
    operation_id = "Timeline.stagger",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.stagger helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_stagger() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.slice",
    tag = "Timeline",
    operation_id = "Timeline.slice",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.slice helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_slice() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.flush",
    tag = "Timeline",
    operation_id = "Timeline.flush",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.flush helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_flush() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.merge",
    tag = "Timeline",
    operation_id = "Timeline.merge",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.merge helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_merge() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.add",
    tag = "Timeline",
    operation_id = "Timeline.add",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.add helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_add() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.group",
    tag = "Timeline",
    operation_id = "Timeline.group",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.group helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_group() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.allClips",
    tag = "Timeline",
    operation_id = "Timeline.allClips",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.allClips helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_all_clips() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.childCount",
    tag = "Timeline",
    operation_id = "Timeline.childCount",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.childCount helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_child_count() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.clipCount",
    tag = "Timeline",
    operation_id = "Timeline.clipCount",
    request_body = TimelineRequest,
    responses((status = 200, description = "The Timeline.clipCount helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_clip_count() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.lighten",
    tag = "Color",
    operation_id = "Color.lighten",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.lighten helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_lighten() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.darken",
    tag = "Color",
    operation_id = "Color.darken",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.darken helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_darken() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.saturate",
    tag = "Color",
    operation_id = "Color.saturate",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.saturate helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_saturate() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.desaturate",
    tag = "Color",
    operation_id = "Color.desaturate",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.desaturate helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_desaturate() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.adjustHue",
    tag = "Color",
    operation_id = "Color.adjustHue",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.adjustHue helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_adjust_hue() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.rotateHue",
    tag = "Color",
    operation_id = "Color.rotateHue",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.rotateHue helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_rotate_hue() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.complement",
    tag = "Color",
    operation_id = "Color.complement",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.complement helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_complement() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.grayscale",
    tag = "Color",
    operation_id = "Color.grayscale",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.grayscale helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_grayscale() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.invert",
    tag = "Color",
    operation_id = "Color.invert",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.invert helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_invert() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.mix",
    tag = "Color",
    operation_id = "Color.mix",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.mix helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_mix() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.tint",
    tag = "Color",
    operation_id = "Color.tint",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.tint helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_tint() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.shade",
    tag = "Color",
    operation_id = "Color.shade",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.shade helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_shade() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.opacify",
    tag = "Color",
    operation_id = "Color.opacify",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.opacify helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_opacify() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fadeIn",
    tag = "Color",
    operation_id = "Color.fadeIn",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.fadeIn helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_fade_in() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.transparentize",
    tag = "Color",
    operation_id = "Color.transparentize",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.transparentize helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_transparentize() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fadeOut",
    tag = "Color",
    operation_id = "Color.fadeOut",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.fadeOut helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_fade_out() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.withAlpha",
    tag = "Color",
    operation_id = "Color.withAlpha",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.withAlpha helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_with_alpha() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fade",
    tag = "Color",
    operation_id = "Color.fade",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.fade helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_fade() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.setComponent",
    tag = "Color",
    operation_id = "Color.setComponent",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.setComponent helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_set_component() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.toSpace",
    tag = "Color",
    operation_id = "Color.toSpace",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.toSpace helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_to_space() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fromSpace",
    tag = "Color",
    operation_id = "Color.fromSpace",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.fromSpace helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_from_space() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.offset",
    tag = "Color",
    operation_id = "Color.offset",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.offset helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_offset() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.scale",
    tag = "Color",
    operation_id = "Color.scale",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.scale helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.randomize",
    tag = "Color",
    operation_id = "Color.randomize",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.randomize helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_randomize() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.apply",
    tag = "Color",
    operation_id = "Color.apply",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.apply helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_apply() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.gradient",
    tag = "Color",
    operation_id = "Color.gradient",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.gradient helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_gradient() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.gradientChannel",
    tag = "Color",
    operation_id = "Color.gradientChannel",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.gradientChannel helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_gradient_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.offsetChannel",
    tag = "Color",
    operation_id = "Color.offsetChannel",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.offsetChannel helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_offset_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.scaleChannel",
    tag = "Color",
    operation_id = "Color.scaleChannel",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.scaleChannel helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_scale_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.randomizeChannel",
    tag = "Color",
    operation_id = "Color.randomizeChannel",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.randomizeChannel helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_randomize_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.applyChannel",
    tag = "Color",
    operation_id = "Color.applyChannel",
    request_body = ColorRequest,
    responses((status = 200, description = "The Color.applyChannel helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_apply_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.selectCommands",
    tag = "Command",
    operation_id = "Command.selectCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.selectCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_select_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.shiftCommands",
    tag = "Command",
    operation_id = "Command.shiftCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.shiftCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_shift_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.scaleCommands",
    tag = "Command",
    operation_id = "Command.scaleCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.scaleCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_scale_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.reverseCommands",
    tag = "Command",
    operation_id = "Command.reverseCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.reverseCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_reverse_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.mergeCommands",
    tag = "Command",
    operation_id = "Command.mergeCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.mergeCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_merge_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.splitCommands",
    tag = "Command",
    operation_id = "Command.splitCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.splitCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_split_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.flattenCommands",
    tag = "Command",
    operation_id = "Command.flattenCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.flattenCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_flatten_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.randomizeCommands",
    tag = "Command",
    operation_id = "Command.randomizeCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.randomizeCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_randomize_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.filterCommands",
    tag = "Command",
    operation_id = "Command.filterCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.filterCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_filter_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.removeCommands",
    tag = "Command",
    operation_id = "Command.removeCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.removeCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_remove_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.mapCommands",
    tag = "Command",
    operation_id = "Command.mapCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.mapCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_map_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.duplicateCommands",
    tag = "Command",
    operation_id = "Command.duplicateCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.duplicateCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_duplicate_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.alignCommands",
    tag = "Command",
    operation_id = "Command.alignCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.alignCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_align_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.quantizeCommands",
    tag = "Command",
    operation_id = "Command.quantizeCommands",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.quantizeCommands helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_quantize_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.setEasing",
    tag = "Command",
    operation_id = "Command.setEasing",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.setEasing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_set_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.applyEasing",
    tag = "Command",
    operation_id = "Command.applyEasing",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.applyEasing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_apply_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.applyBezier",
    tag = "Command",
    operation_id = "Command.applyBezier",
    request_body = CommandHelperRequest,
    responses((status = 200, description = "The Command.applyBezier helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn command_apply_bezier() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.getOriginVector",
    tag = "Origin",
    operation_id = "Origin.getOriginVector",
    request_body = OriginHelperRequest,
    responses((status = 200, description = "The Origin.getOriginVector helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn origin_get_origin_vector() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.resolveAnchor",
    tag = "Origin",
    operation_id = "Origin.resolveAnchor",
    request_body = OriginHelperRequest,
    responses((status = 200, description = "The Origin.resolveAnchor helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn origin_resolve_anchor() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.resolveAnchor3d",
    tag = "Origin",
    operation_id = "Origin.resolveAnchor3d",
    request_body = OriginHelperRequest,
    responses((status = 200, description = "The Origin.resolveAnchor3d helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn origin_resolve_anchor3d() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.inScreenBounds",
    tag = "Origin",
    operation_id = "Origin.inScreenBounds",
    request_body = OriginHelperRequest,
    responses((status = 200, description = "The Origin.inScreenBounds helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn origin_in_screen_bounds() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.stretchEasing",
    tag = "Easing",
    operation_id = "Easing.stretchEasing",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.stretchEasing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_stretch_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.amplifyEasing",
    tag = "Easing",
    operation_id = "Easing.amplifyEasing",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.amplifyEasing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_amplify_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.reverseEasing",
    tag = "Easing",
    operation_id = "Easing.reverseEasing",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.reverseEasing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_reverse_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.mirrorEasing",
    tag = "Easing",
    operation_id = "Easing.mirrorEasing",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.mirrorEasing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_mirror_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.pingPongEasing",
    tag = "Easing",
    operation_id = "Easing.pingPongEasing",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.pingPongEasing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_ping_pong_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.repeatEasing",
    tag = "Easing",
    operation_id = "Easing.repeatEasing",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.repeatEasing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_repeat_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.composeEasing",
    tag = "Easing",
    operation_id = "Easing.composeEasing",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.composeEasing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_compose_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.blendEasing",
    tag = "Easing",
    operation_id = "Easing.blendEasing",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.blendEasing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_blend_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.bezierValue",
    tag = "Easing",
    operation_id = "Easing.bezierValue",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.bezierValue helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_bezier_value() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.amplifyBezier",
    tag = "Easing",
    operation_id = "Easing.amplifyBezier",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.amplifyBezier helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_amplify_bezier() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.sampleEasing",
    tag = "Easing",
    operation_id = "Easing.sampleEasing",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.sampleEasing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_sample_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.sampleBezier",
    tag = "Easing",
    operation_id = "Easing.sampleBezier",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.sampleBezier helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_sample_bezier() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.staggerEasing",
    tag = "Easing",
    operation_id = "Easing.staggerEasing",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.staggerEasing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_stagger_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.remapEasing",
    tag = "Easing",
    operation_id = "Easing.remapEasing",
    request_body = EasingHelperRequest,
    responses((status = 200, description = "The Easing.remapEasing helper result", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_remap_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Line3d.createEx",
    tag = "Line3d",
    operation_id = "Line3d.createEx",
    request_body = Line3dExCreateRequest,
    responses((status = 200, description = "A new extended 3D line node", body = Node3dInput))
)]
#[allow(dead_code)]
pub(crate) fn line3d_create_ex() {}

#[utoipa::path(
    post,
    path = "/bridge/Object3d.rotationFlip",
    tag = "Object3d",
    operation_id = "Object3d.rotationFlip",
    request_body = Object3dRotationFlipRequest,
    responses((status = 200, description = "The updated 3D object state", body = Object3dState))
)]
#[allow(dead_code)]
pub(crate) fn object3d_rotation_flip() {}

#[utoipa::path(
    post,
    path = "/bridge/Camera3d.toScreenSpace",
    tag = "Camera3d",
    operation_id = "Camera3d.toScreenSpace",
    request_body = Camera3dToScreenSpaceRequest,
    responses((status = 200, description = "The projected screen-space point `(x, y, depth, w)`", body = Vector4))
)]
#[allow(dead_code)]
pub(crate) fn camera3d_to_screen_space() {}

#[utoipa::path(
    post,
    path = "/bridge/Camera3d.linearizeZ",
    tag = "Camera3d",
    operation_id = "Camera3d.linearizeZ",
    request_body = Camera3dLinearizeZRequest,
    responses((status = 200, description = "The linearized depth", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn camera3d_linearize_z() {}

#[utoipa::path(
    post,
    path = "/bridge/Camera3d.opacityAt",
    tag = "Camera3d",
    operation_id = "Camera3d.opacityAt",
    request_body = Camera3dOpacityAtRequest,
    responses((status = 200, description = "The distance fade opacity", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn camera3d_opacity_at() {}
