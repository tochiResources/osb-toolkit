//! The bridge operations as OpenAPI paths. Each `operation_id` is exactly the
//! native `op` string, so the generated SDK clients and the custom bridge
//! transport agree on one name. The functions are documentation-only: they are
//! never called, they exist so `utoipa` can derive the `paths` object.
//!
//! Every operation is class-scoped: its `operation_id` prefix is its tag, so
//! `Engine.version`, `Layer.createSprite` and `Helpers.call` map directly to the
//! generated classes. The stateless surface (version, parsing, easing, curves
//! and origin math) is the `Core` class.

use crate::command_factory::*;
use crate::curve::{
    ArcRequest, BooleanRequest, ContourListResult, EllipseRequest, FitRequest, FitResult,
    LineIntersectRequest, OptionalPointResult, StrokeRequest,
};
use crate::diagnostics::DiagnosticReport;
use crate::helper::{
    ChannelResult, ColorAdjustHueRequest, ColorApplyChannelRequest, ColorApplyRequest,
    ColorComplementRequest, ColorDarkenRequest, ColorDesaturateRequest, ColorFadeInRequest,
    ColorFadeOutRequest, ColorFadeRequest, ColorFromSpaceRequest, ColorGradientChannelRequest,
    ColorGradientRequest, ColorGrayscaleRequest, ColorInvertRequest, ColorLightenRequest,
    ColorMixRequest, ColorOffsetChannelRequest, ColorOffsetRequest, ColorOpacifyRequest,
    ColorRandomizeChannelRequest, ColorRandomizeRequest, ColorResult, ColorRotateHueRequest,
    ColorSaturateRequest, ColorScaleChannelRequest, ColorScaleRequest, ColorSetComponentRequest,
    ColorShadeRequest, ColorTintRequest, ColorToSpaceRequest, ColorTransparentizeRequest,
    ColorWithAlphaRequest, CommandAlignCommandsRequest, CommandApplyBezierRequest,
    CommandApplyEasingRequest, CommandDuplicateCommandsRequest, CommandFilterCommandsRequest,
    CommandFlattenCommandsRequest, CommandListResult, CommandMapCommandsRequest,
    CommandMergeCommandsRequest, CommandQuantizeCommandsRequest, CommandRandomizeCommandsRequest,
    CommandRemoveCommandsRequest, CommandReverseCommandsRequest, CommandScaleCommandsRequest,
    CommandSelectCommandsRequest, CommandSetEasingRequest, CommandShiftCommandsRequest,
    CommandSplitCommandsRequest, EasingAmplifyBezierRequest, EasingAmplifyEasingRequest,
    EasingBezierValueRequest, EasingBlendEasingRequest, EasingComposeEasingRequest,
    EasingMirrorEasingRequest, EasingPingPongEasingRequest, EasingRemapEasingRequest,
    EasingRepeatEasingRequest, EasingReverseEasingRequest, EasingSampleBezierRequest,
    EasingSampleEasingRequest, EasingStaggerEasingRequest, EasingStretchEasingRequest,
    HelperRequest, HelperResult, KeyframeAlignKeyframesRequest, KeyframeEaseKeyframesRequest,
    KeyframeFlattenRequest, KeyframeLoopKeyframesRequest, KeyframeMergeKeyframesRequest,
    KeyframeMirrorRequest, KeyframeOffsetKeyframesRequest, KeyframePulseRequest,
    KeyframeRandomizeRequest, KeyframeRepeatKeyframesRequest, KeyframeResampleKeyframesRequest,
    KeyframeReverseKeyframesRequest, KeyframeScaleKeyframesRequest, KeyframeScatterRequest,
    KeyframeSimplifyKeyframesRequest, KeyframeSmoothKeyframesRequest, KeyframeStaggerRequest,
    KeyframeTransformResult, NumberListResult, OptionalTimeRangeResult,
    OriginGetOriginVectorRequest, OriginInScreenBoundsRequest, OriginResolveAnchor3dRequest,
    OriginResolveAnchorRequest, TimelineAddRequest, TimelineAllClipsRequest,
    TimelineChildCountRequest, TimelineClipCountRequest, TimelineClipListResult,
    TimelineDurationRequest, TimelineFlushRequest, TimelineGroupRequest, TimelineMergeRequest,
    TimelineNewRequest, TimelineRepeatRequest, TimelineResult, TimelineReverseRequest,
    TimelineScaleRequest, TimelineShiftRequest, TimelineSliceRequest, TimelineStaggerRequest,
    TimelineTimeRangeRequest, Vector2Result, Vector3ListResult, Vector3Result,
};
use crate::image::*;
use crate::image_gen::{AtlasRequest, AtlasResult, RenderShapesRequest};
use crate::io::{
    IoListResult, IoReadResult, IoTransferRequest, IoWriteRequest, IoWriteResult,
    IoWriteTextRequest, IoWriteTextResult,
};
use crate::mapset::{
    Beatmap, ControlPoint, ExportOsuRequest, ExportOsuResult, OszExportRequest, OszImportRequest,
};
use crate::math::{Box2, Vector2, Vector4};
use crate::math_ops::{
    Box2CenterRequest, Box2ContainsRequest, Box2FromCenterSizeRequest, Box2Result, Box2SizeRequest,
    ColorFromHsbRequest, ColorFromHslRequest, ColorLerpRequest, ColorMultiplyRgbRequest,
    ColorNamedRequest, ColorToHslRequest, ColorToRgba8Request, MathAbsRequest, MathAcosRequest,
    MathAsinRequest, MathAtan2Request, MathAtanRequest, MathCeilRequest, MathClamp01Request,
    MathClampRequest, MathCosRequest, MathDegreesRequest, MathExpRequest, MathFloorRequest,
    MathHypotRequest, MathLerpRequest, MathLog10Request, MathLog2Request, MathLogRequest,
    MathMapRangeRequest, MathMaxRequest, MathMinRequest, MathPowRequest, MathRadiansRequest,
    MathRoundRequest, MathRoundToRequest, MathSignRequest, MathSinRequest, MathSmoothstepRequest,
    MathSqrtRequest, MathTanRequest, MathTruncRequest, Matrix4DeterminantRequest,
    Matrix4FromEulerRequest, Matrix4FromQuaternionRequest, Matrix4IdentityRequest,
    Matrix4LookAtRequest, Matrix4MultiplyRequest, Matrix4OrthographicRequest,
    Matrix4PerspectiveRequest, Matrix4Result, Matrix4RotationXRequest, Matrix4RotationYRequest,
    Matrix4RotationZRequest, Matrix4ScaleRequest, Matrix4TransformPointRequest,
    Matrix4TransformVectorRequest, Matrix4TranslationRequest, Matrix4TransposeRequest,
    QuaternionConjugateRequest, QuaternionDotRequest, QuaternionFromAxisAngleRequest,
    QuaternionFromEulerRequest, QuaternionIdentityRequest, QuaternionLengthRequest,
    QuaternionMultiplyRequest, QuaternionNormalizeRequest, QuaternionResult,
    QuaternionRotateVectorRequest, QuaternionSlerpRequest, QuaternionToMatrixRequest,
    RgbaColorResult, Vector2AddRequest, Vector2DistanceRequest, Vector2DotRequest,
    Vector2LengthRequest, Vector2LengthSquaredRequest, Vector2LerpRequest, Vector2MaxRequest,
    Vector2MinRequest, Vector2MultiplyRequest, Vector2NegateRequest, Vector2NormalizeRequest,
    Vector2PerpendicularRequest, Vector2ReflectRequest, Vector2ScaleRequest,
    Vector2SubtractRequest, Vector3AddRequest, Vector3CrossRequest, Vector3DotRequest,
    Vector3LengthRequest, Vector3LerpRequest, Vector3MultiplyRequest, Vector3NegateRequest,
    Vector3NormalizeRequest, Vector3ScaleRequest, Vector3SubtractRequest, Vector3XyRequest,
    Vector4AddRequest, Vector4DotRequest, Vector4LengthRequest, Vector4NormalizeRequest,
    Vector4Result, Vector4ScaleRequest, Vector4SubtractRequest,
};
use crate::media::{
    EncodeVideoRequest, ExtractAudioRequest, ExtractFramesRequest, FrameResult, MediaInfo,
    StoryboardVideoRequest,
};
use crate::model::{
    AnimationInfo, AnimationState, Handle, LayerHandle, SampleHandle, SampleInfo, SamplesResult,
    SpriteInfo, SpriteState, SpritesResult,
};
use crate::object3d::{
    Camera3dState, LoopDetectRequest, LoopDetectResult, OrientationResolveRequest,
    ParseBytesRequest, ParseObjRequest, ResolvedSpriteOutput, SpriteGenerateRequest,
    SpriteManifestResult, SubdivisionRequest, SubdivisionResult, TextLayoutRequest,
    TextLayoutResult,
};
use crate::optimize::{
    ExportOsbRequest, ExportStoryboardRequest, InjectOsuEventsRequest, OptimizeOsuRequest,
    OptimizeOsuResult, OptimizeRequest, OptimizeResult, OptimizeStoryboardRequest,
};
use crate::request::{
    ApplyEasingRequest, CommandRequest, CreateAnimationRequest, CreateSampleRequest,
    CreateSpriteRequest, CurveDistanceRequest, CurveOffsetRequest, CurvePointRequest, CurveRequest,
    CurveSampleRequest, EasingValueRequest, FftFrequencyRequest, FftRequest,
    GeneratorContextRequest, GeneratorObjectRequest, GetFftRequest, GroupAddIndexRequest,
    GroupBoundsRequest, GroupChangePositionRequest, GroupClearCommandsRequest, GroupClearRequest,
    GroupCommandRequest, GroupInitialStateRequest, GroupRequest, GroupReverseDepthRequest,
    GroupTimeRequest, HandleRequest, LayerConfigureRequest, LayerHandleRequest, LayerObjectRequest,
    RandomIntRequest, RandomRequest, RandomSeedRequest, SampleConfigureRequest,
    SampleExcludeRequest, SampleHandleRequest, SampleWriteOsbRequest, SimplifyRequest,
    SpriteBoundsRequest, SpriteClearCommandsRequest, SpriteClearRequest, SpriteConfigureRequest,
    SpriteExcludeRequest, SpriteInitialStateRequest, SpriteNameRequest, SpriteSwitchTextureRequest,
    SpriteTimeRequest, SpriteWriteOsbRequest, StartLoopGroupRequest, StartTriggerGroupRequest,
    TextRequest, TimeRequest,
};
use crate::response::{
    AudioDurationResult, BitmapInfo, BoolResult, EasingResult, FftResult, GroupDiscardResult,
    GroupFlushResult, GroupIndexesResult, ImportOsbResult, IntResult, LoadBeatmapResult, OkResult,
    ParseOsbResult, PointListResult, RandomResult, ScalarResult, SeedResult, SpriteCountResult,
    StringResult, VersionResult,
};
use crate::runtime_classes::{
    BeatmapBpmResult, BeatmapCountResult, BeatmapNameRequest, BeatmapTimeRequest,
    BeatmapValueRequest, BeatmapsResult, ControlPointBpmResult, ControlPointInheritedResult,
    ControlPointValueRequest, ControlPointsResult, DiagnoseBeatmapRequest,
    DiagnoseStoryboardRequest, DifficultyRangeRequest, FrameIndexResult, FrameStatsRequest,
    FrameStatsResult, GeneratorContextInfo, HitObjectsResult, OptionalControlPointResult,
    TimingPointsResult, TimingTickRequest, TimingTickSpanRequest, TimingTicksResult,
};
use crate::sampling::*;
use crate::scene_ops::{
    Camera2dState, Camera2dStateRequest, Camera3dLinearizeZRequest, Camera3dStateRequest,
    Camera3dToScreenSpaceRequest, GeneratorCamera2dCreateRequest, GeneratorCamera3dCreateRequest,
    Node2dCreateRequest, Node3dCreateRequest, Object2dState, Object2dStateRequest, Object3dState,
    Object3dStateRequest, Scene, SceneCameraValue, SceneCreateRequest, SceneGenerateRequest,
    TimeRangeResult,
};
use crate::storyboard::{SpriteCommandStats, SpriteCommandsResult, Storyboard, StoryboardCommand};
use crate::storyboarding2d::{Camera2d, Node2d, Scene2d};
use crate::storyboarding3d::{Camera3d, Node3d, Scene3d};
use crate::text::*;
use crate::world::{
    ActiveItemResult, GeneratorAssignDifficultyRequest, GeneratorAssignMapsetRequest,
    GeneratorSelectDifficultyRequest, GeneratorSelectMapsetRequest, GeneratorTimelineCreateRequest,
    GeneratorTimelineInfoRequest, GeneratorTimelineSelectRequest, LodSampleResult,
    OptionalBeatmapResult, OptionalWorldResult, Scene2dAddTimelineRequest,
    Scene3dAddTimelineRequest, SceneListResult, TimelineContext, TimelineContextAddSceneRequest,
    TimelineContextAssignDifficultyRequest, TimelineContextAssignMapsetRequest,
    TimelineContextCreateRequest, TimelineContextInfo, TimelineContextRequest,
    TimelineContextSelectDifficultyRequest, TimelineContextSelectMapsetRequest,
    TimelineContextTimeRequest, World, WorldAddCameraRequest, WorldAddSceneRequest,
    WorldAddTimelineRequest, WorldCreateRequest, WorldDistanceRequest, WorldDofResult,
    WorldGenerateRequest, WorldRequest, WorldSpaceResult, WorldTimeRequest,
};
use crate::OszManifest;

#[utoipa::path(
    post,
    path = "/bridge/Engine.version",
    tag = "Engine",
    operation_id = "Engine.version",
    description = "Return the native osbTK engine version string.",
    responses((status = 200, description = "The runtime version", body = VersionResult))
)]
#[allow(dead_code)]
pub(crate) fn version() {}

#[utoipa::path(
    post,
    path = "/bridge/StoryboardField.getSizeCompact",
    tag = "StoryboardField",
    operation_id = "StoryboardField.getSizeCompact",
    description = "Return the compact 4:3 storyboard canvas size (640x480).",
    responses((status = 200, description = "The compact storyboard size (640x480)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn storyboard_field_get_size_compact() {}

#[utoipa::path(
    post,
    path = "/bridge/StoryboardField.getSizeWidescreen",
    tag = "StoryboardField",
    operation_id = "StoryboardField.getSizeWidescreen",
    description = "Return the widescreen 16:9 storyboard canvas size (854x480).",
    responses((status = 200, description = "The widescreen storyboard size (854x480)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn storyboard_field_get_size_widescreen() {}

#[utoipa::path(
    post,
    path = "/bridge/StoryboardField.getBoundsCompact",
    tag = "StoryboardField",
    operation_id = "StoryboardField.getBoundsCompact",
    description = "Return the compact storyboard bounds (0, 0) to (640, 480).",
    responses((status = 200, description = "The compact storyboard bounds", body = Box2))
)]
#[allow(dead_code)]
pub(crate) fn storyboard_field_get_bounds_compact() {}

#[utoipa::path(
    post,
    path = "/bridge/StoryboardField.getBoundsWidescreen",
    tag = "StoryboardField",
    operation_id = "StoryboardField.getBoundsWidescreen",
    description = "Return the widescreen storyboard bounds (-107, 0) to (747, 480).",
    responses((status = 200, description = "The widescreen storyboard bounds", body = Box2))
)]
#[allow(dead_code)]
pub(crate) fn storyboard_field_get_bounds_widescreen() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getSize",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getSize",
    description = "Return the osu! playfield (editor grid) size in osu! pixels (512x384).",
    responses((status = 200, description = "The osu! playfield size (512x384)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_size() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getCentre",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getCentre",
    description = "Return the storyboard centre (320, 240).",
    responses((status = 200, description = "The storyboard centre (320, 240)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_centre() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getPlayfieldCentre",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getPlayfieldCentre",
    description = "Return the osu! playfield (editor grid) centre in playfield coordinates (256, 192).",
    responses((status = 200, description = "The osu! playfield centre in playfield coordinates (256, 192)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_playfield_centre() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getObjectRadius",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getObjectRadius",
    description = "Return the base osu! hit-object radius before circle-size scaling (64).",
    responses((status = 200, description = "The base hit-object radius (64)", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_object_radius() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getStoryboardSize",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getStoryboardSize",
    description = "Return the compact storyboard canvas size used for playfield conversion (640x480).",
    responses((status = 200, description = "The compact storyboard size (640x480)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_storyboard_size() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getStoryboardWidescreenSize",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getStoryboardWidescreenSize",
    description = "Return the widescreen storyboard canvas size (854x480).",
    responses((status = 200, description = "The widescreen storyboard size (854x480)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_storyboard_widescreen_size() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getStoryboardOffset",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getStoryboardOffset",
    description = "Return the offset added to playfield coordinates to produce storyboard coordinates: (64, 56).",
    responses((status = 200, description = "The playfield-to-storyboard offset (64, 56)", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_storyboard_offset() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getStoryboardBounds",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getStoryboardBounds",
    description = "Return the compact storyboard bounds in storyboard coordinates: (0, 0) to (640, 480).",
    responses((status = 200, description = "The compact storyboard bounds", body = Box2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_storyboard_bounds() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getStoryboardWidescreenBounds",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getStoryboardWidescreenBounds",
    description = "Return the widescreen storyboard bounds in storyboard coordinates: (-107, 0) to (747, 480).",
    responses((status = 200, description = "The widescreen storyboard bounds", body = Box2))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_storyboard_widescreen_bounds() {}

#[utoipa::path(
    post,
    path = "/bridge/OsuPlayfield.getHitobjectStackingOffset",
    tag = "OsuPlayfield",
    operation_id = "OsuPlayfield.getHitobjectStackingOffset",
    description = "Return the stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).",
    responses((status = 200, description = "The base hit-object stacking offset (6.4)", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn osu_playfield_get_hitobject_stacking_offset() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseOsu",
    tag = "Parsing",
    operation_id = "Parsing.parseOsu",
    description = "Parse .osu beatmap text into the typed beatmap model.",
    request_body = TextRequest,
    responses((status = 200, description = "The parsed beatmap", body = Beatmap))
)]
#[allow(dead_code)]
pub(crate) fn parse_osu() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.importOsu",
    tag = "IO",
    operation_id = "IO.importOsu",
    description = "Read a .osu beatmap file and parse it into the typed beatmap model.",
    request_body = PathRequest,
    responses((status = 200, description = "The parsed beatmap", body = Beatmap))
)]
#[allow(dead_code)]
pub(crate) fn io_import_osu() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.importOsb",
    tag = "IO",
    operation_id = "IO.importOsb",
    description = "Read a .osb storyboard file and parse it into the typed storyboard model.",
    request_body = PathRequest,
    responses((status = 200, description = "The parsed storyboard", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn io_import_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseOsb",
    tag = "Parsing",
    operation_id = "Parsing.parseOsb",
    description = "Parse .osb storyboard text into a sprite-count summary.",
    request_body = TextRequest,
    responses((status = 200, description = "The storyboard summary", body = ParseOsbResult))
)]
#[allow(dead_code)]
pub(crate) fn parse_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseStoryboard",
    tag = "Parsing",
    operation_id = "Parsing.parseStoryboard",
    description = "Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.",
    request_body = TextRequest,
    responses((status = 200, description = "The parsed storyboard", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn parse_storyboard() {}

#[utoipa::path(
    post,
    path = "/bridge/AfterEffects.parseAep",
    tag = "AfterEffects",
    operation_id = "AfterEffects.parseAep",
    description = "Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.",
    request_body = crate::after_effects::AeParseAepRequest,
    responses((status = 200, description = "The project", body = crate::after_effects::AeProject))
)]
#[allow(dead_code)]
pub(crate) fn after_effects_parse_aep() {}

#[utoipa::path(
    post,
    path = "/bridge/AfterEffects.parseAepx",
    tag = "AfterEffects",
    operation_id = "AfterEffects.parseAepx",
    description = "Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.",
    request_body = crate::after_effects::AeParseAepxRequest,
    responses((status = 200, description = "The project", body = crate::after_effects::AeProject))
)]
#[allow(dead_code)]
pub(crate) fn after_effects_parse_aepx() {}

#[utoipa::path(
    post,
    path = "/bridge/AfterEffects.parseLive",
    tag = "AfterEffects",
    operation_id = "AfterEffects.parseLive",
    description = "Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).",
    request_body = crate::after_effects::AeParseLiveRequest,
    responses((status = 200, description = "The project", body = crate::after_effects::AeProject))
)]
#[allow(dead_code)]
pub(crate) fn after_effects_parse_live() {}

#[utoipa::path(
    post,
    path = "/bridge/ImportPlan.create",
    tag = "ImportPlan",
    operation_id = "ImportPlan.create",
    description = "Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.",
    request_body = crate::import_plan::ImportPlanCreateRequest,
    responses((status = 200, description = "The import plan", body = crate::import_plan::ImportPlan))
)]
#[allow(dead_code)]
pub(crate) fn import_plan_create() {}

#[utoipa::path(
    post,
    path = "/bridge/ImportPlan.estimate",
    tag = "ImportPlan",
    operation_id = "ImportPlan.estimate",
    description = "Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.",
    request_body = crate::import_plan::ImportPlanEstimateRequest,
    responses((status = 200, description = "The estimate", body = crate::import_plan::ImportEstimate))
)]
#[allow(dead_code)]
pub(crate) fn import_plan_estimate() {}

#[utoipa::path(
    post,
    path = "/bridge/ImportPlan.baseName",
    tag = "ImportPlan",
    operation_id = "ImportPlan.baseName",
    description = "The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.",
    request_body = crate::import_plan::ImportPlanBaseNameRequest,
    responses((status = 200, description = "The base name", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn import_plan_base_name() {}

#[utoipa::path(
    post,
    path = "/bridge/ImportPlan.fromAeProject",
    tag = "ImportPlan",
    operation_id = "ImportPlan.fromAeProject",
    description = "Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).",
    request_body = crate::import_plan::ImportPlanFromAeProjectRequest,
    responses((status = 200, description = "The storyboard", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn import_plan_from_ae_project() {}

#[utoipa::path(
    post,
    path = "/bridge/Assets.manifest",
    tag = "Assets",
    operation_id = "Assets.manifest",
    description = "Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.",
    request_body = crate::assets::AssetManifestRequest,
    responses((status = 200, description = "The manifest", body = crate::assets::AssetManifest))
)]
#[allow(dead_code)]
pub(crate) fn assets_manifest() {}

#[utoipa::path(
    post,
    path = "/bridge/Assets.copyPlan",
    tag = "Assets",
    operation_id = "Assets.copyPlan",
    description = "Resolve a manifest into absolute copies from the project root to the mapset root.",
    request_body = crate::assets::AssetCopyPlanRequest,
    responses((status = 200, description = "The copies", body = crate::assets::AssetCopyPlan))
)]
#[allow(dead_code)]
pub(crate) fn assets_copy_plan() {}

#[utoipa::path(
    post,
    path = "/bridge/Assets.copy",
    tag = "Assets",
    operation_id = "Assets.copy",
    description = "Run a copy plan, creating target folders. Returns the number of files copied.",
    request_body = crate::assets::AssetCopyRequest,
    responses((status = 200, description = "The number of files copied", body = IntResult))
)]
#[allow(dead_code)]
pub(crate) fn assets_copy() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.pack",
    tag = "Project",
    operation_id = "Project.pack",
    description = "Pack files into a gzipped project archive.",
    request_body = crate::project::ProjectPackRequest,
    responses((status = 200, description = "The archive", body = crate::project::ProjectArchive))
)]
#[allow(dead_code)]
pub(crate) fn project_pack() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.unpack",
    tag = "Project",
    operation_id = "Project.unpack",
    description = "Unpack a project archive's files (unsafe paths are rejected).",
    request_body = crate::project::ProjectBytesRequest,
    responses((status = 200, description = "The files", body = crate::project::ProjectArchiveEntries))
)]
#[allow(dead_code)]
pub(crate) fn project_unpack() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.list",
    tag = "Project",
    operation_id = "Project.list",
    description = "List a project archive's entries without extracting them.",
    request_body = crate::project::ProjectBytesRequest,
    responses((status = 200, description = "The entries", body = crate::project::ProjectArchiveListing))
)]
#[allow(dead_code)]
pub(crate) fn project_list() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.packFolder",
    tag = "Project",
    operation_id = "Project.packFolder",
    description = "Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.",
    request_body = crate::project::ProjectPackFolderRequest,
    responses((status = 200, description = "The archive", body = crate::project::ProjectArchive))
)]
#[allow(dead_code)]
pub(crate) fn project_pack_folder() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.unpackFolder",
    tag = "Project",
    operation_id = "Project.unpackFolder",
    description = "Extract a project archive (bytes or file) into a folder and return its manifest.",
    request_body = crate::project::ProjectUnpackFolderRequest,
    responses((status = 200, description = "The manifest", body = crate::project::ProjectManifest))
)]
#[allow(dead_code)]
pub(crate) fn project_unpack_folder() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.open",
    tag = "Project",
    operation_id = "Project.open",
    description = "Open a project folder: its manifest, asset files and whether its database exists.",
    request_body = crate::project::ProjectFolderRequest,
    responses((status = 200, description = "The project", body = crate::project::ProjectInfo))
)]
#[allow(dead_code)]
pub(crate) fn project_open() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.parseManifest",
    tag = "Project",
    operation_id = "Project.parseManifest",
    description = "Parse project manifest YAML; unknown fields are kept verbatim.",
    request_body = TextRequest,
    responses((status = 200, description = "The manifest", body = crate::project::ProjectManifest))
)]
#[allow(dead_code)]
pub(crate) fn project_parse_manifest() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.writeManifest",
    tag = "Project",
    operation_id = "Project.writeManifest",
    description = "Write a project manifest as YAML.",
    request_body = crate::project::ProjectManifestRequest,
    responses((status = 200, description = "The YAML", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn project_write_manifest() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.setExtension",
    tag = "Project",
    operation_id = "Project.setExtension",
    description = "Set (or with `null` remove) an adapter's data in a manifest's `extensions`.",
    request_body = crate::project::ProjectSetExtensionRequest,
    responses((status = 200, description = "The manifest", body = crate::project::ProjectManifest))
)]
#[allow(dead_code)]
pub(crate) fn project_set_extension() {}

#[utoipa::path(
    post,
    path = "/bridge/Project.snapshotAe",
    tag = "Project",
    operation_id = "Project.snapshotAe",
    description = "Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).",
    request_body = crate::project::ProjectFolderRequest,
    responses((status = 200, description = "The rows", body = crate::after_effects::AeLiveSnapshot))
)]
#[allow(dead_code)]
pub(crate) fn project_snapshot_ae() {}

#[utoipa::path(
    post,
    path = "/bridge/Scriptgen.storybrew",
    tag = "Scriptgen",
    operation_id = "Scriptgen.storybrew",
    description = "Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.",
    request_body = crate::scriptgen::ScriptgenStorybrewRequest,
    responses((status = 200, description = "The files", body = crate::scriptgen::GeneratedFiles))
)]
#[allow(dead_code)]
pub(crate) fn scriptgen_storybrew() {}

#[utoipa::path(
    post,
    path = "/bridge/Scriptgen.aebrew",
    tag = "Scriptgen",
    operation_id = "Scriptgen.aebrew",
    description = "Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.",
    request_body = crate::scriptgen::ScriptgenAeBrewRequest,
    responses((status = 200, description = "The files", body = crate::scriptgen::GeneratedFiles))
)]
#[allow(dead_code)]
pub(crate) fn scriptgen_aebrew() {}

#[utoipa::path(
    post,
    path = "/bridge/Scriptgen.sdk",
    tag = "Scriptgen",
    operation_id = "Scriptgen.sdk",
    description = "Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.",
    request_body = crate::scriptgen::ScriptgenSdkRequest,
    responses((status = 200, description = "The file", body = crate::scriptgen::GeneratedFile))
)]
#[allow(dead_code)]
pub(crate) fn scriptgen_sdk() {}

#[utoipa::path(
    post,
    path = "/bridge/Mask.sprite",
    tag = "Mask",
    operation_id = "Mask.sprite",
    description = "Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.",
    request_body = crate::mask::MaskSpriteRequest,
    responses((status = 200, description = "The masked sprite", body = crate::mask::MaskSpriteResult))
)]
#[allow(dead_code)]
pub(crate) fn mask_sprite() {}

#[utoipa::path(
    post,
    path = "/bridge/Mask.layer",
    tag = "Mask",
    operation_id = "Mask.layer",
    description = "Mask every sprite of a storyboard layer.",
    request_body = crate::mask::MaskLayerRequest,
    responses((status = 200, description = "The masked storyboard", body = crate::mask::MaskLayerResult))
)]
#[allow(dead_code)]
pub(crate) fn mask_layer() {}

#[utoipa::path(
    post,
    path = "/bridge/Render.planBakes",
    tag = "Render",
    operation_id = "Render.planBakes",
    description = "Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.",
    request_body = crate::mask::RenderPlanBakesRequest,
    responses((status = 200, description = "The plan", body = crate::mask::BakePlan))
)]
#[allow(dead_code)]
pub(crate) fn render_plan_bakes() {}

#[utoipa::path(
    post,
    path = "/bridge/Adapter.list",
    tag = "Adapter",
    operation_id = "Adapter.list",
    description = "List the registered adapters: the official `osb`, `ae`, `storybrew` and `aebrew` adapters, then the host-registered ones.",
    responses((status = 200, description = "The adapters", body = crate::project::AdapterList))
)]
#[allow(dead_code)]
pub(crate) fn adapter_list() {}

#[utoipa::path(
    post,
    path = "/bridge/Adapter.get",
    tag = "Adapter",
    operation_id = "Adapter.get",
    description = "Get an adapter by id.",
    request_body = crate::project::AdapterIdRequest,
    responses((status = 200, description = "The adapter", body = crate::project::AdapterDescriptor))
)]
#[allow(dead_code)]
pub(crate) fn adapter_get() {}

#[utoipa::path(
    post,
    path = "/bridge/Adapter.register",
    tag = "Adapter",
    operation_id = "Adapter.register",
    description = "Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.",
    request_body = crate::project::AdapterRegisterRequest,
    responses((status = 200, description = "The registered adapter", body = crate::project::AdapterDescriptor))
)]
#[allow(dead_code)]
pub(crate) fn adapter_register() {}

#[utoipa::path(
    post,
    path = "/bridge/Adapter.unregister",
    tag = "Adapter",
    operation_id = "Adapter.unregister",
    description = "Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.",
    request_body = crate::project::AdapterIdRequest,
    responses((status = 200, description = "Whether an adapter was removed", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn adapter_unregister() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.exportOsu",
    tag = "IO",
    operation_id = "IO.exportOsu",
    description = "Serialize a beatmap model back to .osu text.",
    request_body = ExportOsuRequest,
    responses((status = 200, description = "The serialized .osu text", body = ExportOsuResult))
)]
#[allow(dead_code)]
pub(crate) fn export_osu() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.importOsz",
    tag = "IO",
    operation_id = "IO.importOsz",
    description = "Extract an .osz archive into a directory and return its manifest.",
    request_body = OszImportRequest,
    responses((status = 200, description = "The extracted archive manifest", body = OszManifest))
)]
#[allow(dead_code)]
pub(crate) fn import_osz() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.exportOsz",
    tag = "IO",
    operation_id = "IO.exportOsz",
    description = "Pack the listed files into an .osz archive and return its manifest.",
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
    description = "Sample FFT magnitudes from a WAV file at a time with the requested bin count.",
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
    description = "Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.",
    request_body = PathRequest,
    responses((status = 200, description = "The sprite count after import", body = ImportOsbResult))
)]
#[allow(dead_code)]
pub(crate) fn import_osb() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.loadBeatmap",
    tag = "Generator",
    operation_id = "Generator.loadBeatmap",
    description = "Parse .osu text and make it the active beatmap.",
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
    description = "Return the currently selected beatmap, or null when none is loaded.",
    responses((status = 200, description = "The loaded beatmap, or null", body = Beatmap))
)]
#[allow(dead_code)]
pub(crate) fn beatmap() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.timingPointAt",
    tag = "Generator",
    operation_id = "Generator.timingPointAt",
    description = "Return the red timing point active in the loaded beatmap at a time.",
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
    description = "Return the control point active in the loaded beatmap at a time.",
    request_body = TimeRequest,
    responses((status = 200, description = "The active control point, or null", body = ControlPoint))
)]
#[allow(dead_code)]
pub(crate) fn control_point_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createSprite",
    tag = "Layer",
    operation_id = "Layer.createSprite",
    description = "Create a sprite on a layer or group and return its layer/sprite handle.",
    request_body = CreateSpriteRequest,
    responses((status = 200, description = "The new sprite handle on the layer or group", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn create_sprite() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createAnimation",
    tag = "Layer",
    operation_id = "Layer.createAnimation",
    description = "Create an animation sprite on a layer or group and return its layer/sprite handle.",
    request_body = CreateAnimationRequest,
    responses((status = 200, description = "The new animation handle on the layer or group", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn create_animation() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.command",
    tag = "Sprite",
    operation_id = "Sprite.command",
    description = "Append a typed sprite command such as move, scale, fade or parameter.",
    request_body = CommandRequest,
    responses((status = 200, description = "The command was appended to the sprite", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn command() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.startLoopGroup",
    tag = "Sprite",
    operation_id = "Sprite.startLoopGroup",
    description = "Start a loop command group on the sprite with a count and start time.",
    request_body = StartLoopGroupRequest,
    responses((status = 200, description = "The loop group was started on the sprite", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn start_loop_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.endGroup",
    tag = "Sprite",
    operation_id = "Sprite.endGroup",
    description = "Close the most recent loop or trigger command group on the sprite.",
    request_body = HandleRequest,
    responses((status = 200, description = "The active loop or trigger group was closed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn end_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.startTriggerGroup",
    tag = "Sprite",
    operation_id = "Sprite.startTriggerGroup",
    description = "Start a trigger command group on the sprite with a name, time span and group id.",
    request_body = StartTriggerGroupRequest,
    responses((status = 200, description = "The trigger group was started on the sprite", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn start_trigger_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.stateAt",
    tag = "Sprite",
    operation_id = "Sprite.stateAt",
    description = "Sample the sprite's position, scale, rotation, opacity, color and flags at a time.",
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
    description = "Return the sprite's identifier, texture, origin and initial state.",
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
    description = "Return the sprite's top-level commands, loop groups and trigger groups.",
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
    description = "Return command counts, costs, bounds and diagnostics for the sprite.",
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
    description = "Remove all commands from the sprite and report whether any were cleared.",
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
    description = "Clear sprite commands matching a kind, time range or selector.",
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
    description = "Return whether any sprite command is active at the requested time.",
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
    description = "Check whether the sprite's sampled bounds intersect the screen at a time.",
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
    description = "Return the sprite's effective command time span.",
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
    description = "Update the sprite's initial texture, origin, position, transform or flags.",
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
    description = "Write the sprite as .osb text using optional writer settings.",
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
    description = "Set the sprite's display name.",
    request_body = SpriteNameRequest,
    responses((status = 200, description = "The sprite display name was updated", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_set_name() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.setExclude",
    tag = "Sprite",
    operation_id = "Sprite.setExclude",
    description = "Set whether the sprite is excluded from storyboard output.",
    request_body = SpriteExcludeRequest,
    responses((status = 200, description = "The sprite excluded flag was updated", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_set_exclude() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createSample",
    tag = "Layer",
    operation_id = "Layer.createSample",
    description = "Create a sound sample on a layer or group and return its layer/sample handle.",
    request_body = CreateSampleRequest,
    responses((status = 200, description = "The new sample handle on the layer or group", body = SampleHandle))
)]
#[allow(dead_code)]
pub(crate) fn create_sample() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.getSprite",
    tag = "Layer",
    operation_id = "Layer.getSprite",
    description = "Look up a sprite (animations excluded) on the layer by index.",
    request_body = LayerObjectRequest,
    responses((status = 200, description = "The sprite handle", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn layer_get_sprite() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.getAnimation",
    tag = "Layer",
    operation_id = "Layer.getAnimation",
    description = "Look up a animation on the layer by index.",
    request_body = LayerObjectRequest,
    responses((status = 200, description = "The animation handle", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn layer_get_animation() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.getSample",
    tag = "Layer",
    operation_id = "Layer.getSample",
    description = "Look up a sample on the layer by index.",
    request_body = LayerObjectRequest,
    responses((status = 200, description = "The sample handle", body = SampleHandle))
)]
#[allow(dead_code)]
pub(crate) fn layer_get_sample() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.getSprite",
    tag = "Group",
    operation_id = "Group.getSprite",
    description = "Look up a sprite (animations excluded) on the group by index.",
    request_body = LayerObjectRequest,
    responses((status = 200, description = "The sprite handle", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn group_get_sprite() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.getAnimation",
    tag = "Group",
    operation_id = "Group.getAnimation",
    description = "Look up a animation on the group by index.",
    request_body = LayerObjectRequest,
    responses((status = 200, description = "The animation handle", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn group_get_animation() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.getSample",
    tag = "Group",
    operation_id = "Group.getSample",
    description = "Look up a sample on the group by index.",
    request_body = LayerObjectRequest,
    responses((status = 200, description = "The sample handle", body = SampleHandle))
)]
#[allow(dead_code)]
pub(crate) fn group_get_sample() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.sprites",
    tag = "Layer",
    operation_id = "Layer.sprites",
    description = "Return the sprites attached to the layer or group.",
    request_body = GroupRequest,
    responses((status = 200, description = "The layer or group's sprites", body = SpritesResult))
)]
#[allow(dead_code)]
pub(crate) fn layer_sprites() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.samples",
    tag = "Layer",
    operation_id = "Layer.samples",
    description = "Return the sound samples attached to the layer or group.",
    request_body = GroupRequest,
    responses((status = 200, description = "The layer or group's sound samples", body = SamplesResult))
)]
#[allow(dead_code)]
pub(crate) fn layer_samples() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createGroup",
    tag = "Layer",
    operation_id = "Layer.createGroup",
    description = "Create a nested child group under this layer or group and return its handle.",
    request_body = GroupRequest,
    responses((status = 200, description = "The created group handle inside the parent group", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn create_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.reverseDepth",
    tag = "Layer",
    operation_id = "Layer.reverseDepth",
    description = "Set whether the layer or group emits its children in reverse depth order.",
    request_body = GroupReverseDepthRequest,
    responses((status = 200, description = "The layer or group reverse-depth flag was updated", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_reverse_depth() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.addIndex",
    tag = "Layer",
    operation_id = "Layer.addIndex",
    description = "Record a depth index on the layer or group for ordering diagnostics and exports.",
    request_body = GroupAddIndexRequest,
    responses((status = 200, description = "The depth index was recorded on the layer or group", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_add_index() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.indexes",
    tag = "Layer",
    operation_id = "Layer.indexes",
    description = "Return the layer or group's recorded depth indexes with their lowest and highest bounds.",
    request_body = GroupRequest,
    responses((status = 200, description = "The layer or group's indexes and bounds", body = GroupIndexesResult))
)]
#[allow(dead_code)]
pub(crate) fn group_indexes() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.changePosition",
    tag = "Layer",
    operation_id = "Layer.changePosition",
    description = "Move the layer or group to a different standard osu! layer.",
    request_body = GroupChangePositionRequest,
    responses((status = 200, description = "The layer or group was moved to the requested osu! layer", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_change_position() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.moveToTop",
    tag = "Layer",
    operation_id = "Layer.moveToTop",
    description = "Move the layer or group last among its siblings so it draws above them.",
    request_body = GroupRequest,
    responses((status = 200, description = "The layer or group was moved to draw above its siblings", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_move_to_top() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.moveToBottom",
    tag = "Layer",
    operation_id = "Layer.moveToBottom",
    description = "Move the layer or group first among its siblings so it draws below them.",
    request_body = GroupRequest,
    responses((status = 200, description = "The layer or group was moved to draw below its siblings", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_move_to_bottom() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.flush",
    tag = "Layer",
    operation_id = "Layer.flush",
    description = "Flush zero-duration sprites from the layer or group and return the removed count.",
    request_body = GroupRequest,
    responses((status = 200, description = "The number of sprites removed", body = GroupFlushResult))
)]
#[allow(dead_code)]
pub(crate) fn group_flush() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.discard",
    tag = "Layer",
    operation_id = "Layer.discard",
    description = "Discard the layer or group and its contents from the storyboard, returning the top-level layer count.",
    request_body = GroupRequest,
    responses((status = 200, description = "The remaining top-level layer count", body = GroupDiscardResult))
)]
#[allow(dead_code)]
pub(crate) fn group_discard() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.discardSprite",
    tag = "Layer",
    operation_id = "Layer.discardSprite",
    description = "Exclude a sprite from storyboard output and report whether it existed.",
    request_body = HandleRequest,
    responses((status = 200, description = "Whether the sprite was discarded", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn group_discard_sprite() {}

// -- group class surface ----------------------------------------------------

#[utoipa::path(
    post,
    path = "/runtime/Group.createSprite",
    tag = "Group",
    operation_id = "Group.createSprite",
    description = "Create a sprite inside this group and return its layer/sprite handle.",
    request_body = CreateSpriteRequest,
    responses((status = 200, description = "The new sprite handle inside the group", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn group_create_sprite() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.createAnimation",
    tag = "Group",
    operation_id = "Group.createAnimation",
    description = "Create an animation sprite inside this group and return its layer/sprite handle.",
    request_body = CreateAnimationRequest,
    responses((status = 200, description = "The new animation handle inside the group", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn group_create_animation() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.createSample",
    tag = "Group",
    operation_id = "Group.createSample",
    description = "Create a sound sample inside this group and return its layer/sample handle.",
    request_body = CreateSampleRequest,
    responses((status = 200, description = "The new sample handle inside the group", body = SampleHandle))
)]
#[allow(dead_code)]
pub(crate) fn group_create_sample() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.createGroup",
    tag = "Group",
    operation_id = "Group.createGroup",
    description = "Create a nested child group inside this group and return its handle.",
    request_body = GroupRequest,
    responses((status = 200, description = "The created nested group handle under the layer or group", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn group_create_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.sprites",
    tag = "Group",
    operation_id = "Group.sprites",
    description = "Return the sprites directly attached to this group.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group's sprites", body = SpritesResult))
)]
#[allow(dead_code)]
pub(crate) fn group_sprites() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.samples",
    tag = "Group",
    operation_id = "Group.samples",
    description = "Return the sound samples directly attached to this group.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group's sound samples", body = SamplesResult))
)]
#[allow(dead_code)]
pub(crate) fn group_samples() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.flush",
    tag = "Group",
    operation_id = "Group.flush",
    description = "Flush zero-duration sprites from the group and return the removed count.",
    request_body = GroupRequest,
    responses((status = 200, description = "The number of sprites removed", body = GroupFlushResult))
)]
#[allow(dead_code)]
pub(crate) fn group_flush_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.discard",
    tag = "Group",
    operation_id = "Group.discard",
    description = "Discard the group and its contents from the storyboard, returning the top-level layer count.",
    request_body = GroupRequest,
    responses((status = 200, description = "The remaining top-level layer count", body = GroupDiscardResult))
)]
#[allow(dead_code)]
pub(crate) fn group_discard_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.discardSprite",
    tag = "Group",
    operation_id = "Group.discardSprite",
    description = "Exclude a direct child sprite of the group from output and report whether it existed.",
    request_body = HandleRequest,
    responses((status = 200, description = "Whether the sprite was discarded", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn group_discard_sprite_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.reverseDepth",
    tag = "Group",
    operation_id = "Group.reverseDepth",
    description = "Set whether the group's children are emitted in reverse depth order.",
    request_body = GroupReverseDepthRequest,
    responses((status = 200, description = "The group reverse-depth flag was updated", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_reverse_depth_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.addIndex",
    tag = "Group",
    operation_id = "Group.addIndex",
    description = "Record a depth index on the group for ordering diagnostics and exports.",
    request_body = GroupAddIndexRequest,
    responses((status = 200, description = "The depth index was recorded on the group", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_add_index_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.indexes",
    tag = "Group",
    operation_id = "Group.indexes",
    description = "Return the group's recorded depth indexes with their lowest and highest bounds.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group's indexes and bounds", body = GroupIndexesResult))
)]
#[allow(dead_code)]
pub(crate) fn group_indexes_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.changePosition",
    tag = "Group",
    operation_id = "Group.changePosition",
    description = "Move the group to a different standard osu! layer.",
    request_body = GroupChangePositionRequest,
    responses((status = 200, description = "The group was moved to the requested osu! layer", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_change_position_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.moveToTop",
    tag = "Group",
    operation_id = "Group.moveToTop",
    description = "Move the group last among its siblings so it draws above them.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group was moved to draw above its siblings", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_move_to_top_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.moveToBottom",
    tag = "Group",
    operation_id = "Group.moveToBottom",
    description = "Move the group first among its siblings so it draws below them.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group was moved to draw below its siblings", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_move_to_bottom_op() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.command",
    tag = "Group",
    operation_id = "Group.command",
    description = "Append a transform command to the group that applies vector math to all descendant sprites.",
    request_body = GroupCommandRequest,
    responses((status = 200, description = "The transform command was appended to the group", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn group_command() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.stateAt",
    tag = "Group",
    operation_id = "Group.stateAt",
    description = "Sample the group's transform state at a time.",
    request_body = GroupTimeRequest,
    responses((status = 200, description = "The sampled group state", body = SpriteState))
)]
#[allow(dead_code)]
pub(crate) fn group_state_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.commands",
    tag = "Group",
    operation_id = "Group.commands",
    description = "Return the group's transform commands, loops and triggers.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group's commands, loops and triggers", body = SpriteCommandsResult))
)]
#[allow(dead_code)]
pub(crate) fn group_commands() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.commandStats",
    tag = "Group",
    operation_id = "Group.commandStats",
    description = "Return command counts, costs, bounds and diagnostics for the group transform.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group's command statistics", body = SpriteCommandStats))
)]
#[allow(dead_code)]
pub(crate) fn group_command_stats() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.clearAllCommands",
    tag = "Group",
    operation_id = "Group.clearAllCommands",
    description = "Remove all transform commands from the group and report whether any were cleared.",
    request_body = GroupClearRequest,
    responses((status = 200, description = "Whether any commands were cleared", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn group_clear_all_commands() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.clearCommands",
    tag = "Group",
    operation_id = "Group.clearCommands",
    description = "Clear group transform commands matching a kind or time range.",
    request_body = GroupClearCommandsRequest,
    responses((status = 200, description = "Whether any commands were cleared", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn group_clear_commands() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.isActive",
    tag = "Group",
    operation_id = "Group.isActive",
    description = "Return whether any group transform command is active at the requested time.",
    request_body = GroupTimeRequest,
    responses((status = 200, description = "Whether a group command is active", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn group_is_active() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.inScreenBounds",
    tag = "Group",
    operation_id = "Group.inScreenBounds",
    description = "Check whether the group's sampled bounds intersect the screen at a time.",
    request_body = GroupBoundsRequest,
    responses((status = 200, description = "Whether the group's bounds intersect the screen", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn group_in_screen_bounds() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.timeRange",
    tag = "Group",
    operation_id = "Group.timeRange",
    description = "Return the group's transform command time span.",
    request_body = GroupRequest,
    responses((status = 200, description = "The group's transform time span", body = TimeRangeResult))
)]
#[allow(dead_code)]
pub(crate) fn group_time_range() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.setInitialState",
    tag = "Group",
    operation_id = "Group.setInitialState",
    description = "Update the group's initial position, scale, rotation, opacity, color, anchor or flags.",
    request_body = GroupInitialStateRequest,
    responses((status = 200, description = "The updated group state", body = SpriteState))
)]
#[allow(dead_code)]
pub(crate) fn group_set_initial_state() {}

#[utoipa::path(
    post,
    path = "/bridge/Audio.getFft",
    tag = "Audio",
    operation_id = "Audio.getFft",
    description = "Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.",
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
    description = "Return the dominant or custom FFT frequency in hertz.",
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
    description = "Return a deterministic random number in the requested range.",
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
    description = "Return a deterministic random 64-bit integer in the requested range.",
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
    description = "Set the generator's deterministic RNG seed and return it.",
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
    description = "Return the current deterministic RNG seed.",
    responses((status = 200, description = "The current RNG seed", body = SeedResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_random_seed() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getFftFrequency",
    tag = "Generator",
    operation_id = "Generator.getFftFrequency",
    description = "Return the dominant or custom FFT frequency for the loaded audio.",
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
    description = "Sample FFT magnitudes from the loaded audio with cutoff and advanced options.",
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
    description = "Return the duration of the runtime's loaded audio in milliseconds.",
    responses((status = 200, description = "The loaded audio duration in milliseconds", body = AudioDurationResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_audio_duration() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.loadAudio",
    tag = "Generator",
    operation_id = "Generator.loadAudio",
    description = "Load a WAV audio file into the generator context and return its duration.",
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
    description = "Return the generator context metadata, log and tracked dependencies.",
    responses((status = 200, description = "The generator context metadata", body = GeneratorContextInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_context_info() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureContext",
    tag = "Generator",
    operation_id = "Generator.configureContext",
    description = "Update the generator context paths, name, storyboard folder and RNG seed.",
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
    description = "Register a project-relative path as a generator dependency for host watching.",
    request_body = PathRequest,
    responses((status = 200, description = "The dependency was registered for host watching", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_add_dependency() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.isWatched",
    tag = "Generator",
    operation_id = "Generator.isWatched",
    description = "Return whether a path is registered as a generator dependency.",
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
    description = "Append a line to the generator log.",
    request_body = TextRequest,
    responses((status = 200, description = "The line was appended to the generator log", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_log() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.setLog",
    tag = "Generator",
    operation_id = "Generator.setLog",
    description = "Replace the generator log text.",
    request_body = TextRequest,
    responses((status = 200, description = "The generator log text was replaced", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_set_log() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.logText",
    tag = "Generator",
    operation_id = "Generator.logText",
    description = "Return the accumulated generator log text.",
    responses((status = 200, description = "The generator log text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_log_text() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getMapsetBitmap",
    tag = "Generator",
    operation_id = "Generator.getMapsetBitmap",
    description = "Read image dimensions from a path relative to the mapset root.",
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
    description = "Read image dimensions from a path relative to the project root.",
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
    description = "Read image dimensions and metadata from an arbitrary file path.",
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
    description = "Read a text file relative to the project root.",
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
    description = "Read a text file relative to the mapset root.",
    request_body = PathRequest,
    responses((status = 200, description = "The mapset file's text contents", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_read_mapset_file() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.applyEasing",
    tag = "Easing",
    operation_id = "Easing.applyEasing",
    description = "Evaluate a named easing function at a normalized time in 0..1.",
    request_body = ApplyEasingRequest,
    responses((status = 200, description = "The eased value at `t`", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn apply_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.easingValue",
    tag = "Easing",
    operation_id = "Easing.easingValue",
    description = "Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.",
    request_body = EasingValueRequest,
    responses((status = 200, description = "The eased value at `t` for the named or cubic-bezier easing", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_value() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.storyboard",
    tag = "Generator",
    operation_id = "Generator.storyboard",
    description = "Return the current storyboard model built by the generator.",
    responses((status = 200, description = "The built storyboard model", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn storyboard() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.spriteCount",
    tag = "Generator",
    operation_id = "Generator.spriteCount",
    description = "Return the number of sprites in the generated storyboard.",
    responses((status = 200, description = "The storyboard sprite count", body = SpriteCountResult))
)]
#[allow(dead_code)]
pub(crate) fn sprite_count() {}
#[utoipa::path(
    post,
    path = "/bridge/Audio.audioDuration",
    tag = "Audio",
    operation_id = "Audio.audioDuration",
    description = "Return the duration of the runtime's loaded audio in milliseconds.",
    responses((status = 200, description = "The loaded audio duration", body = AudioDurationResult))
)]
#[allow(dead_code)]
pub(crate) fn audio_duration() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.length",
    tag = "Curve",
    operation_id = "Curve.length",
    description = "Return the arc length of the curve.",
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
    description = "Return the axis-aligned bounding box of a curve or polyline.",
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
    description = "Evaluate the curve at t parametrically or by arc length.",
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
    description = "Return the unit tangent vector at parameter t.",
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
    description = "Sample evenly spaced points along the curve.",
    request_body = CurveSampleRequest,
    responses((status = 200, description = "`count` points along the curve", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_sample() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.simplify",
    tag = "Curve",
    operation_id = "Curve.simplify",
    description = "Simplify a polyline with Douglas-Peucker tolerance.",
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
    description = "Return the unit normal vector at parameter t.",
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
    description = "Return the signed curvature of the curve at parameter t.",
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
    description = "Return the shortest distance from a point to the curve.",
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
    description = "Offset a curve along its normal by a distance.",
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
    description = "Sample points along a circular arc defined by center, radius and sweep angle.",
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
    description = "Sample points around an ellipse defined by center and radii.",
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
    description = "Fit cubic Bezier segments to a polyline within a tolerance.",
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
    description = "Build the closed outline of a stroked polyline with the given width.",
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
    description = "Combine two closed contours with a boolean polygon operation.",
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
    description = "Return the intersection of two line segments, or null when they do not cross.",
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
    description = "Diagnose .osb storyboard text for parse and authoring issues.",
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
    description = "Diagnose .osu beatmap text for timing and structure issues.",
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
    description = "Optimize .osb storyboard text and return the rewritten text with statistics.",
    request_body = OptimizeRequest,
    responses((status = 200, description = "The optimized `.osb` text and stats", body = OptimizeResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.reduceKeyframes",
    tag = "Optimize",
    operation_id = "Optimize.reduceKeyframes",
    description = "Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.",
    request_body = crate::optimize::OptimizeReduceKeyframesRequest,
    responses((status = 200, description = "The reduced keyframes", body = crate::optimize::KeyframesResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_reduce_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.smoothKeyframes",
    tag = "Optimize",
    operation_id = "Optimize.smoothKeyframes",
    description = "Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.",
    request_body = crate::optimize::OptimizeSmoothKeyframesRequest,
    responses((status = 200, description = "The smoothed keyframes", body = crate::optimize::KeyframesResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_smooth_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.reduceCommands",
    tag = "Optimize",
    operation_id = "Optimize.reduceCommands",
    description = "Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.",
    request_body = crate::optimize::OptimizeReduceCommandsRequest,
    responses((status = 200, description = "The reduced storyboard and counts", body = crate::optimize::OptimizeReduceCommandsResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_reduce_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.optimizeStoryboard",
    tag = "Optimize",
    operation_id = "Optimize.optimizeStoryboard",
    description = "Optimize a storyboard model and return the rewritten .osb text with statistics.",
    request_body = OptimizeStoryboardRequest,
    responses((status = 200, description = "The optimized `.osb` text and stats", body = OptimizeResult))
)]
#[allow(dead_code)]
pub(crate) fn optimize_storyboard() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.exportOsb",
    tag = "IO",
    operation_id = "IO.exportOsb",
    description = "Re-export .osb storyboard text using the requested writer settings.",
    request_body = ExportOsbRequest,
    responses((status = 200, description = "The exported `.osb` text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn export_osb() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.exportStoryboard",
    tag = "IO",
    operation_id = "IO.exportStoryboard",
    description = "Export a storyboard model to .osb text using the requested writer settings.",
    request_body = ExportStoryboardRequest,
    responses((status = 200, description = "The exported `.osb` text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn export_storyboard_model() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.injectOsuEvents",
    tag = "IO",
    operation_id = "IO.injectOsuEvents",
    description = "Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.",
    request_body = InjectOsuEventsRequest,
    responses((status = 200, description = "The `.osu` text with the storyboard events", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn inject_osu_events() {}

#[utoipa::path(
    post,
    path = "/bridge/Optimize.optimizeOsu",
    tag = "Optimize",
    operation_id = "Optimize.optimizeOsu",
    description = "Remove duplicate or unnecessary timing points from .osu text and return statistics.",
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
    description = "Read an image's dimensions and format metadata from a file path.",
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
    description = "Apply image filters, transforms and effects and write the result to an output path.",
    request_body = ImageProcessRequest,
    responses((status = 200, description = "The processed image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_process() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.glow",
    tag = "Image",
    operation_id = "Image.glow",
    description = "Draw a glow behind an image and write the result.",
    request_body = ImageGlowRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_glow() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.dropShadow",
    tag = "Image",
    operation_id = "Image.dropShadow",
    description = "Draw a drop shadow behind an image and write the result.",
    request_body = ImageDropShadowRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_drop_shadow() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.outline",
    tag = "Image",
    operation_id = "Image.outline",
    description = "Draw an outline behind an image and write the result.",
    request_body = ImageOutlineRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_outline() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.bevel",
    tag = "Image",
    operation_id = "Image.bevel",
    description = "Bevel an image's alpha edges and write the result.",
    request_body = ImageBevelRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_bevel() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.gradientMap",
    tag = "Image",
    operation_id = "Image.gradientMap",
    description = "Remap an image's luminance between two colors and write the result.",
    request_body = ImageGradientMapRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_gradient_map() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.pattern",
    tag = "Image",
    operation_id = "Image.pattern",
    description = "Overlay a repeating pattern on an image and write the result.",
    request_body = ImagePatternRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_pattern() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.blur",
    tag = "Image",
    operation_id = "Image.blur",
    description = "Gaussian-blur an image by a sigma and write the result.",
    request_body = ImageAdjustRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_blur() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.sharpen",
    tag = "Image",
    operation_id = "Image.sharpen",
    description = "Unsharp-mask an image by a sigma and write the result.",
    request_body = ImageAdjustRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_sharpen() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.brightness",
    tag = "Image",
    operation_id = "Image.brightness",
    description = "Change an image's brightness (`-1..=1`) and write the result.",
    request_body = ImageAdjustRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_brightness() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.contrast",
    tag = "Image",
    operation_id = "Image.contrast",
    description = "Change an image's contrast (`-1..=1`) and write the result.",
    request_body = ImageAdjustRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_contrast() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.pixelate",
    tag = "Image",
    operation_id = "Image.pixelate",
    description = "Pixelate an image with a block size and write the result.",
    request_body = ImageAdjustRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_pixelate() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.grayscale",
    tag = "Image",
    operation_id = "Image.grayscale",
    description = "Convert an image to grayscale and write the result.",
    request_body = ImageFilterRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_grayscale() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.invert",
    tag = "Image",
    operation_id = "Image.invert",
    description = "Invert an image's colors and write the result.",
    request_body = ImageFilterRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_invert() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.resize",
    tag = "Image",
    operation_id = "Image.resize",
    description = "Resize an image and write the result.",
    request_body = ImageResizeRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_resize() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createGlow",
    tag = "Image",
    operation_id = "Image.createGlow",
    description = "Create a reusable glow effect.",
    request_body = ImageGlowCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImageGlow))
)]
#[allow(dead_code)]
pub(crate) fn image_create_glow() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createDropShadow",
    tag = "Image",
    operation_id = "Image.createDropShadow",
    description = "Create a reusable drop-shadow effect.",
    request_body = ImageDropShadowCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImageDropShadow))
)]
#[allow(dead_code)]
pub(crate) fn image_create_drop_shadow() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createOutline",
    tag = "Image",
    operation_id = "Image.createOutline",
    description = "Create a reusable outline effect.",
    request_body = ImageOutlineCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImageOutline))
)]
#[allow(dead_code)]
pub(crate) fn image_create_outline() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createBevel",
    tag = "Image",
    operation_id = "Image.createBevel",
    description = "Create a reusable bevel effect.",
    request_body = ImageBevelCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImageBevel))
)]
#[allow(dead_code)]
pub(crate) fn image_create_bevel() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createGradientMap",
    tag = "Image",
    operation_id = "Image.createGradientMap",
    description = "Create a reusable gradient-map effect.",
    request_body = ImageGradientMapCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImageGradientMap))
)]
#[allow(dead_code)]
pub(crate) fn image_create_gradient_map() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createPattern",
    tag = "Image",
    operation_id = "Image.createPattern",
    description = "Create a reusable pattern effect.",
    request_body = ImagePatternCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImagePattern))
)]
#[allow(dead_code)]
pub(crate) fn image_create_pattern() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createColor",
    tag = "Image",
    operation_id = "Image.createColor",
    description = "Create an 8-bit RGBA image color.",
    request_body = ImageColorCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImageColor))
)]
#[allow(dead_code)]
pub(crate) fn image_create_color() {}

#[utoipa::path(
    post,
    path = "/bridge/Text.measure",
    tag = "Text",
    operation_id = "Text.measure",
    description = "Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.",
    request_body = TextMeasureRequest,
    responses((status = 200, description = "The measured layout", body = TextMetrics))
)]
#[allow(dead_code)]
pub(crate) fn text_measure() {}

#[utoipa::path(
    post,
    path = "/bridge/Text.createStyle",
    tag = "Text",
    operation_id = "Text.createStyle",
    description = "Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.",
    request_body = TextStyleCreateRequest,
    responses((status = 200, description = "The text style", body = TextStyle))
)]
#[allow(dead_code)]
pub(crate) fn text_create_style() {}

#[utoipa::path(
    post,
    path = "/bridge/Text.render",
    tag = "Text",
    operation_id = "Text.render",
    description = "Render a whole text into one image with a font, style and image effects.",
    request_body = TextRenderRequest,
    responses((status = 200, description = "The rendered image and its layout", body = TextImage))
)]
#[allow(dead_code)]
pub(crate) fn text_render() {}

#[utoipa::path(
    post,
    path = "/bridge/Text.renderUnits",
    tag = "Text",
    operation_id = "Text.renderUnits",
    description = "Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.",
    request_body = TextUnitsRequest,
    responses((status = 200, description = "The rendered units and the layout", body = TextUnitsResult))
)]
#[allow(dead_code)]
pub(crate) fn text_render_units() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.createText",
    tag = "Layer",
    operation_id = "Layer.createText",
    description = "Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.",
    request_body = LayerTextCreateRequest,
    responses((status = 200, description = "The group holding the text's unit sprites, in reading order", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn layer_create_text() {}

#[utoipa::path(
    post,
    path = "/runtime/Group.createText",
    tag = "Group",
    operation_id = "Group.createText",
    description = "Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.",
    request_body = LayerTextCreateRequest,
    responses((status = 200, description = "The group holding the text's unit sprites, in reading order", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn group_create_text() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.switchTexture",
    tag = "Sprite",
    operation_id = "Sprite.switchTexture",
    description = "Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).",
    request_body = SpriteSwitchTextureRequest,
    responses((status = 200, description = "The handle of the sprite showing the new texture", body = Handle))
)]
#[allow(dead_code)]
pub(crate) fn sprite_switch_texture() {}

#[utoipa::path(
    post,
    path = "/bridge/ImageGen.renderShapes",
    tag = "ImageGen",
    operation_id = "ImageGen.renderShapes",
    description = "Render vector shapes into an image and return its dimensions and metadata.",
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
    description = "Pack frame images into a sprite atlas and return its frames and output metadata.",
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
    description = "Read a media file's container, stream and duration metadata.",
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
    description = "Extract image frames from a video file and return the frame count.",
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
    description = "Encode an image sequence into a video file and return its media metadata.",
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
    description = "Extract the audio track from a media file to the requested output path.",
    request_body = ExtractAudioRequest,
    responses((status = 200, description = "The audio track was extracted to the requested output path", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn extract_audio() {}

#[utoipa::path(
    post,
    path = "/bridge/Media.exportStoryboardVideo",
    tag = "Media",
    operation_id = "Media.exportStoryboardVideo",
    description = "Render storyboard text or a model into a video file and return its media metadata.",
    request_body = StoryboardVideoRequest,
    responses((status = 200, description = "The exported video's metadata", body = MediaInfo))
)]
#[allow(dead_code)]
pub(crate) fn export_storyboard() {}

#[utoipa::path(
    post,
    path = "/bridge/Helpers.keyframes",
    tag = "Helpers",
    operation_id = "Helpers.keyframes",
    description = "Dispatch a keyframe channel helper such as flatten, scale or align by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn storyboarding3d_helper() {}

#[utoipa::path(
    post,
    path = "/bridge/Helpers.call",
    tag = "Helpers",
    operation_id = "Helpers.call",
    description = "Dispatch a shared motion-graphics helper by name with a raw input object.",
    request_body = HelperRequest,
    responses((status = 200, description = "The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn helper() {}

#[utoipa::path(
    post,
    path = "/bridge/Helpers.commands",
    tag = "Helpers",
    operation_id = "Helpers.commands",
    description = "Dispatch a storyboard command helper such as select, shift or merge by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The transformed command list", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn storyboard_helper() {}

// -- scene/object value classes --------------------------------------------

#[utoipa::path(
    post,
    path = "/runtime/Generator.getLayer",
    tag = "Generator",
    operation_id = "Generator.getLayer",
    description = "Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.",
    request_body = LayerHandleRequest,
    responses((status = 200, description = "The resolved layer handle", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_layer() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getWorld",
    tag = "Generator",
    operation_id = "Generator.getWorld",
    description = "Find the generator runtime's world by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching world value", body = World))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_world() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getGroup",
    tag = "Generator",
    operation_id = "Generator.getGroup",
    description = "Find a storyboard group by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching group handle", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getNode",
    tag = "Generator",
    operation_id = "Generator.getNode",
    description = "Find a generator or scene node by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching node value", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_node() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getNode2d",
    tag = "Generator",
    operation_id = "Generator.getNode2d",
    description = "Find a generator or 2D scene node by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching 2D node value", body = Node2d))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_node2d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getNode3d",
    tag = "Generator",
    operation_id = "Generator.getNode3d",
    description = "Find a generator or 3D scene node by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching 3D node value", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_node3d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getScene",
    tag = "Generator",
    operation_id = "Generator.getScene",
    description = "Find a generator scene by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching scene value", body = Scene))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_scene() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getCamera",
    tag = "Generator",
    operation_id = "Generator.getCamera",
    description = "Find a generator or world camera by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching camera value", body = SceneCameraValue))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_camera() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getCamera2d",
    tag = "Generator",
    operation_id = "Generator.getCamera2d",
    description = "Find a 2D generator or world camera by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching 2D camera value", body = Camera2d))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_camera2d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getCamera3d",
    tag = "Generator",
    operation_id = "Generator.getCamera3d",
    description = "Find a 3D generator or world camera by index or name.",
    request_body = GeneratorObjectRequest,
    responses((status = 200, description = "The matching 3D camera value", body = Camera3d))
)]
#[allow(dead_code)]
pub(crate) fn generator_get_camera3d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createGroup",
    tag = "Generator",
    operation_id = "Generator.createGroup",
    description = "Create an anonymous nested child group beneath a layer selected like getLayer.",
    request_body = LayerHandleRequest,
    responses((status = 200, description = "The created group handle", body = LayerHandle))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_group() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createScene2d",
    tag = "Generator",
    operation_id = "Generator.createScene2d",
    description = "Create an empty 2D scene value for building a baked storyboard.",
    request_body = SceneCreateRequest,
    responses((status = 200, description = "A new empty 2D scene value", body = Scene2d))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_scene2d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createScene3d",
    tag = "Generator",
    operation_id = "Generator.createScene3d",
    description = "Create an empty 3D scene value for building a baked storyboard.",
    request_body = SceneCreateRequest,
    responses((status = 200, description = "A new empty 3D scene value", body = Scene3d))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_scene3d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createWorld",
    tag = "Generator",
    operation_id = "Generator.createWorld",
    description = "Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.",
    request_body = WorldCreateRequest,
    responses((status = 200, description = "The created world value", body = World))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_world() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.generateScene",
    tag = "Generator",
    operation_id = "Generator.generateScene",
    description = "Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.",
    request_body = SceneGenerateRequest,
    responses((status = 200, description = "The baked storyboard model", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn generator_generate_scene() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createNode2d",
    tag = "Generator",
    operation_id = "Generator.createNode2d",
    description = "Create an empty 2D group node with an optional layer and name.",
    request_body = Node2dCreateRequest,
    responses((status = 200, description = "A new 2D group node value", body = Node2d))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_node2d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createNode3d",
    tag = "Generator",
    operation_id = "Generator.createNode3d",
    description = "Create an empty 3D group node with an optional layer and name.",
    request_body = Node3dCreateRequest,
    responses((status = 200, description = "A new 3D group node value", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_node3d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createCamera2d",
    tag = "Generator",
    operation_id = "Generator.createCamera2d",
    description = "Create an empty 2D camera value for use in a world.",
    request_body = GeneratorCamera2dCreateRequest,
    responses((status = 200, description = "A new 2D camera value", body = Camera2d))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_camera2d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createCamera3d",
    tag = "Generator",
    operation_id = "Generator.createCamera3d",
    description = "Create an empty 3D camera value for use in a world.",
    request_body = GeneratorCamera3dCreateRequest,
    responses((status = 200, description = "A new 3D camera value", body = Camera3d))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_camera3d() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.generate",
    tag = "Generator",
    operation_id = "Generator.generate",
    description = "Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.",
    request_body = GeneratorGenerateRequest,
    responses((status = 200, description = "The built storyboard model", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn generator_generate() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.beginTransaction",
    tag = "Generator",
    operation_id = "Generator.beginTransaction",
    description = "Snapshot the current storyboard so later changes can be rolled back.",
    responses((status = 200, description = "The storyboard snapshot was recorded for rollback", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_begin_transaction() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.commitTransaction",
    tag = "Generator",
    operation_id = "Generator.commitTransaction",
    description = "Accept the most recent transaction snapshot and keep its changes.",
    responses((status = 200, description = "Whether a transaction was committed", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_commit_transaction() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.rollbackTransaction",
    tag = "Generator",
    operation_id = "Generator.rollbackTransaction",
    description = "Restore the storyboard to the most recent transaction snapshot.",
    responses((status = 200, description = "Whether a transaction was rolled back", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_rollback_transaction() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.loadBeatmapFile",
    tag = "Generator",
    operation_id = "Generator.loadBeatmapFile",
    description = "Parse a .osu file and make it the active beatmap.",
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
    description = "Load every .osu file from a mapset directory into the context.",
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
    description = "Return every beatmap loaded into the generator context.",
    responses((status = 200, description = "The loaded beatmaps", body = BeatmapsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_beatmaps() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.beatmapCount",
    tag = "Generator",
    operation_id = "Generator.beatmapCount",
    description = "Return the number of beatmaps loaded into the generator context.",
    responses((status = 200, description = "The number of loaded beatmaps", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_beatmap_count() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.getBeatmap",
    tag = "Generator",
    operation_id = "Generator.getBeatmap",
    description = "Return a loaded beatmap by difficulty name, or null when it is missing.",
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
    description = "Select a loaded beatmap by difficulty name and report whether it exists.",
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
    description = "Return the hit objects from the loaded beatmap.",
    responses((status = 200, description = "The active beatmap's hit objects", body = HitObjectsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_hit_objects() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.controlPoints",
    tag = "Generator",
    operation_id = "Generator.controlPoints",
    description = "Return all control points from the loaded beatmap.",
    responses((status = 200, description = "The active beatmap's control points", body = ControlPointsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_control_points() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.timingPoints",
    tag = "Generator",
    operation_id = "Generator.timingPoints",
    description = "Return the red timing points from the loaded beatmap.",
    responses((status = 200, description = "The active beatmap's red timing points", body = TimingPointsResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_timing_points() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.timingTicks",
    tag = "Generator",
    operation_id = "Generator.timingTicks",
    description = "Generate timing ticks over a span using the loaded beatmap.",
    request_body = TimingTickSpanRequest,
    responses((status = 200, description = "The timing ticks in the requested range", body = TimingTicksResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_timing_ticks() {}

#[utoipa::path(
    post,
    path = "/bridge/Object3d.stateAt",
    tag = "Object3d",
    operation_id = "Object3d.stateAt",
    description = "Sample a 3D object node's world transform, opacity and depth state at a time.",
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
    description = "Sample a 3D camera's projection and view state at a time.",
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
    description = "Sample a 2D object node's transform, opacity and color state at a time.",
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
    description = "Sample a 2D camera's position, zoom and rotation at a time.",
    request_body = Camera2dStateRequest,
    responses((status = 200, description = "The sampled 2D camera", body = Camera2dState))
)]
#[allow(dead_code)]
pub(crate) fn camera2d_state_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.clamp",
    tag = "Math",
    operation_id = "Math.clamp",
    description = "Clamp a value to the inclusive range `min..=max`.",
    request_body = MathClampRequest,
    responses((status = 200, description = "Clamp a value to the inclusive range `min..=max`.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_clamp() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.clamp01",
    tag = "Math",
    operation_id = "Math.clamp01",
    description = "Clamp a value to the interval `0.0..=1.0`.",
    request_body = MathClamp01Request,
    responses((status = 200, description = "Clamp a value to the interval `0.0..=1.0`.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_clamp01() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.lerp",
    tag = "Math",
    operation_id = "Math.lerp",
    description = "Linearly interpolate between two scalars by `t`.",
    request_body = MathLerpRequest,
    responses((status = 200, description = "Linearly interpolate between two scalars by `t`.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_lerp() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.mapRange",
    tag = "Math",
    operation_id = "Math.mapRange",
    description = "Remap a value from one range to another.",
    request_body = MathMapRangeRequest,
    responses((status = 200, description = "Remap a value from one range to another.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_map_range() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.smoothstep",
    tag = "Math",
    operation_id = "Math.smoothstep",
    description = "Evaluate a smooth Hermite interpolation between two edges.",
    request_body = MathSmoothstepRequest,
    responses((status = 200, description = "Evaluate a smooth Hermite interpolation between two edges.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_smoothstep() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.degrees",
    tag = "Math",
    operation_id = "Math.degrees",
    description = "Convert radians to degrees.",
    request_body = MathDegreesRequest,
    responses((status = 200, description = "Convert radians to degrees.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_degrees() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.radians",
    tag = "Math",
    operation_id = "Math.radians",
    description = "Convert degrees to radians.",
    request_body = MathRadiansRequest,
    responses((status = 200, description = "Convert degrees to radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_radians() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.roundTo",
    tag = "Math",
    operation_id = "Math.roundTo",
    description = "Round a value to the requested number of decimal digits.",
    request_body = MathRoundToRequest,
    responses((status = 200, description = "Round a value to the requested number of decimal digits.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_round_to() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.sign",
    tag = "Math",
    operation_id = "Math.sign",
    description = "Return the sign of a value (`-1`, `0` or `1`).",
    request_body = MathSignRequest,
    responses((status = 200, description = "Return the sign of a value (`-1`, `0` or `1`).", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_sign() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.hypot",
    tag = "Math",
    operation_id = "Math.hypot",
    description = "Return the Euclidean distance from the origin to the point `(a, b)`.",
    request_body = MathHypotRequest,
    responses((status = 200, description = "Return the Euclidean distance from the origin to the point `(a, b)`.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_hypot() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.min",
    tag = "Math",
    operation_id = "Math.min",
    description = "Return the smaller of two scalars.",
    request_body = MathMinRequest,
    responses((status = 200, description = "Return the smaller of two scalars.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_min() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.max",
    tag = "Math",
    operation_id = "Math.max",
    description = "Return the larger of two scalars.",
    request_body = MathMaxRequest,
    responses((status = 200, description = "Return the larger of two scalars.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_max() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.pow",
    tag = "Math",
    operation_id = "Math.pow",
    description = "Raise `a` to the power `b`.",
    request_body = MathPowRequest,
    responses((status = 200, description = "Raise `a` to the power `b`.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_pow() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.abs",
    tag = "Math",
    operation_id = "Math.abs",
    description = "Return the absolute value.",
    request_body = MathAbsRequest,
    responses((status = 200, description = "Return the absolute value.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_abs() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.floor",
    tag = "Math",
    operation_id = "Math.floor",
    description = "Round down to the nearest integer.",
    request_body = MathFloorRequest,
    responses((status = 200, description = "Round down to the nearest integer.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_floor() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.ceil",
    tag = "Math",
    operation_id = "Math.ceil",
    description = "Round up to the nearest integer.",
    request_body = MathCeilRequest,
    responses((status = 200, description = "Round up to the nearest integer.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_ceil() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.round",
    tag = "Math",
    operation_id = "Math.round",
    description = "Round to the nearest integer.",
    request_body = MathRoundRequest,
    responses((status = 200, description = "Round to the nearest integer.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_round() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.sqrt",
    tag = "Math",
    operation_id = "Math.sqrt",
    description = "Return the square root.",
    request_body = MathSqrtRequest,
    responses((status = 200, description = "Return the square root.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_sqrt() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.trunc",
    tag = "Math",
    operation_id = "Math.trunc",
    description = "Truncate toward zero.",
    request_body = MathTruncRequest,
    responses((status = 200, description = "Truncate toward zero.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_trunc() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.sin",
    tag = "Math",
    operation_id = "Math.sin",
    description = "Return the sine of an angle in radians.",
    request_body = MathSinRequest,
    responses((status = 200, description = "Return the sine of an angle in radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_sin() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.cos",
    tag = "Math",
    operation_id = "Math.cos",
    description = "Return the cosine of an angle in radians.",
    request_body = MathCosRequest,
    responses((status = 200, description = "Return the cosine of an angle in radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_cos() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.tan",
    tag = "Math",
    operation_id = "Math.tan",
    description = "Return the tangent of an angle in radians.",
    request_body = MathTanRequest,
    responses((status = 200, description = "Return the tangent of an angle in radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_tan() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.asin",
    tag = "Math",
    operation_id = "Math.asin",
    description = "Return the arcsine in radians.",
    request_body = MathAsinRequest,
    responses((status = 200, description = "Return the arcsine in radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_asin() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.acos",
    tag = "Math",
    operation_id = "Math.acos",
    description = "Return the arccosine in radians.",
    request_body = MathAcosRequest,
    responses((status = 200, description = "Return the arccosine in radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_acos() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.atan",
    tag = "Math",
    operation_id = "Math.atan",
    description = "Return the arctangent in radians.",
    request_body = MathAtanRequest,
    responses((status = 200, description = "Return the arctangent in radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_atan() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.exp",
    tag = "Math",
    operation_id = "Math.exp",
    description = "Return `e` raised to the value.",
    request_body = MathExpRequest,
    responses((status = 200, description = "Return `e` raised to the value.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_exp() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.log",
    tag = "Math",
    operation_id = "Math.log",
    description = "Return the natural logarithm.",
    request_body = MathLogRequest,
    responses((status = 200, description = "Return the natural logarithm.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_log() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.log10",
    tag = "Math",
    operation_id = "Math.log10",
    description = "Return the base-10 logarithm.",
    request_body = MathLog10Request,
    responses((status = 200, description = "Return the base-10 logarithm.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_log10() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.log2",
    tag = "Math",
    operation_id = "Math.log2",
    description = "Return the base-2 logarithm.",
    request_body = MathLog2Request,
    responses((status = 200, description = "Return the base-2 logarithm.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_log2() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.atan2",
    tag = "Math",
    operation_id = "Math.atan2",
    description = "Return the four-quadrant arctangent of `y / x`.",
    request_body = MathAtan2Request,
    responses((status = 200, description = "Return the four-quadrant arctangent of `y / x`.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_atan2() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.add",
    tag = "Vector2",
    operation_id = "Vector2.add",
    description = "Add two 2D vectors.",
    request_body = Vector2AddRequest,
    responses((status = 200, description = "Add two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_add() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.subtract",
    tag = "Vector2",
    operation_id = "Vector2.subtract",
    description = "Subtract two 2D vectors.",
    request_body = Vector2SubtractRequest,
    responses((status = 200, description = "Subtract two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_subtract() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.multiply",
    tag = "Vector2",
    operation_id = "Vector2.multiply",
    description = "Multiply two 2D vectors component-wise.",
    request_body = Vector2MultiplyRequest,
    responses((status = 200, description = "Multiply two 2D vectors component-wise.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_multiply() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.scale",
    tag = "Vector2",
    operation_id = "Vector2.scale",
    description = "Scale a 2D vector by a scalar.",
    request_body = Vector2ScaleRequest,
    responses((status = 200, description = "Scale a 2D vector by a scalar.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.dot",
    tag = "Vector2",
    operation_id = "Vector2.dot",
    description = "Compute the dot product of two 2D vectors.",
    request_body = Vector2DotRequest,
    responses((status = 200, description = "Compute the dot product of two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_dot() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.length",
    tag = "Vector2",
    operation_id = "Vector2.length",
    description = "Return the length of a 2D vector.",
    request_body = Vector2LengthRequest,
    responses((status = 200, description = "Return the length of a 2D vector.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_length() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.lengthSquared",
    tag = "Vector2",
    operation_id = "Vector2.lengthSquared",
    description = "Return the squared length of a 2D vector.",
    request_body = Vector2LengthSquaredRequest,
    responses((status = 200, description = "Return the squared length of a 2D vector.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_length_squared() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.normalize",
    tag = "Vector2",
    operation_id = "Vector2.normalize",
    description = "Normalize a 2D vector to unit length.",
    request_body = Vector2NormalizeRequest,
    responses((status = 200, description = "Normalize a 2D vector to unit length.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_normalize() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.distance",
    tag = "Vector2",
    operation_id = "Vector2.distance",
    description = "Return the distance between two 2D vectors.",
    request_body = Vector2DistanceRequest,
    responses((status = 200, description = "Return the distance between two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_distance() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.lerp",
    tag = "Vector2",
    operation_id = "Vector2.lerp",
    description = "Linearly interpolate between two 2D vectors.",
    request_body = Vector2LerpRequest,
    responses((status = 200, description = "Linearly interpolate between two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_lerp() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.perpendicular",
    tag = "Vector2",
    operation_id = "Vector2.perpendicular",
    description = "Return a 2D vector rotated 90 degrees counter-clockwise.",
    request_body = Vector2PerpendicularRequest,
    responses((status = 200, description = "Return a 2D vector rotated 90 degrees counter-clockwise.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_perpendicular() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.negate",
    tag = "Vector2",
    operation_id = "Vector2.negate",
    description = "Negate a 2D vector.",
    request_body = Vector2NegateRequest,
    responses((status = 200, description = "Negate a 2D vector.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_negate() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.min",
    tag = "Vector2",
    operation_id = "Vector2.min",
    description = "Return the component-wise minimum of two 2D vectors.",
    request_body = Vector2MinRequest,
    responses((status = 200, description = "Return the component-wise minimum of two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_min() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.max",
    tag = "Vector2",
    operation_id = "Vector2.max",
    description = "Return the component-wise maximum of two 2D vectors.",
    request_body = Vector2MaxRequest,
    responses((status = 200, description = "Return the component-wise maximum of two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_max() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.reflect",
    tag = "Vector2",
    operation_id = "Vector2.reflect",
    description = "Reflect a 2D vector about a normal.",
    request_body = Vector2ReflectRequest,
    responses((status = 200, description = "Reflect a 2D vector about a normal.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_reflect() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.add",
    tag = "Vector3",
    operation_id = "Vector3.add",
    description = "Add two 3D vectors.",
    request_body = Vector3AddRequest,
    responses((status = 200, description = "Add two 3D vectors.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_add() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.subtract",
    tag = "Vector3",
    operation_id = "Vector3.subtract",
    description = "Subtract two 3D vectors.",
    request_body = Vector3SubtractRequest,
    responses((status = 200, description = "Subtract two 3D vectors.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_subtract() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.multiply",
    tag = "Vector3",
    operation_id = "Vector3.multiply",
    description = "Multiply two 3D vectors component-wise.",
    request_body = Vector3MultiplyRequest,
    responses((status = 200, description = "Multiply two 3D vectors component-wise.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_multiply() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.scale",
    tag = "Vector3",
    operation_id = "Vector3.scale",
    description = "Scale a 3D vector by a scalar.",
    request_body = Vector3ScaleRequest,
    responses((status = 200, description = "Scale a 3D vector by a scalar.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.dot",
    tag = "Vector3",
    operation_id = "Vector3.dot",
    description = "Compute the dot product of two 3D vectors.",
    request_body = Vector3DotRequest,
    responses((status = 200, description = "Compute the dot product of two 3D vectors.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_dot() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.cross",
    tag = "Vector3",
    operation_id = "Vector3.cross",
    description = "Compute the cross product of two 3D vectors.",
    request_body = Vector3CrossRequest,
    responses((status = 200, description = "Compute the cross product of two 3D vectors.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_cross() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.length",
    tag = "Vector3",
    operation_id = "Vector3.length",
    description = "Return the length of a 3D vector.",
    request_body = Vector3LengthRequest,
    responses((status = 200, description = "Return the length of a 3D vector.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_length() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.normalize",
    tag = "Vector3",
    operation_id = "Vector3.normalize",
    description = "Normalize a 3D vector to unit length.",
    request_body = Vector3NormalizeRequest,
    responses((status = 200, description = "Normalize a 3D vector to unit length.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_normalize() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.lerp",
    tag = "Vector3",
    operation_id = "Vector3.lerp",
    description = "Linearly interpolate between two 3D vectors.",
    request_body = Vector3LerpRequest,
    responses((status = 200, description = "Linearly interpolate between two 3D vectors.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_lerp() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.negate",
    tag = "Vector3",
    operation_id = "Vector3.negate",
    description = "Negate a 3D vector.",
    request_body = Vector3NegateRequest,
    responses((status = 200, description = "Negate a 3D vector.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_negate() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.xy",
    tag = "Vector3",
    operation_id = "Vector3.xy",
    description = "Return the XY components of a 3D vector.",
    request_body = Vector3XyRequest,
    responses((status = 200, description = "Return the XY components of a 3D vector.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_xy() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector4.add",
    tag = "Vector4",
    operation_id = "Vector4.add",
    description = "Add two 4D vectors.",
    request_body = Vector4AddRequest,
    responses((status = 200, description = "Add two 4D vectors.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn vector4_add() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector4.subtract",
    tag = "Vector4",
    operation_id = "Vector4.subtract",
    description = "Subtract two 4D vectors.",
    request_body = Vector4SubtractRequest,
    responses((status = 200, description = "Subtract two 4D vectors.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn vector4_subtract() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector4.scale",
    tag = "Vector4",
    operation_id = "Vector4.scale",
    description = "Scale a 4D vector by a scalar.",
    request_body = Vector4ScaleRequest,
    responses((status = 200, description = "Scale a 4D vector by a scalar.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn vector4_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector4.dot",
    tag = "Vector4",
    operation_id = "Vector4.dot",
    description = "Compute the dot product of two 4D vectors.",
    request_body = Vector4DotRequest,
    responses((status = 200, description = "Compute the dot product of two 4D vectors.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn vector4_dot() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector4.length",
    tag = "Vector4",
    operation_id = "Vector4.length",
    description = "Return the length of a 4D vector.",
    request_body = Vector4LengthRequest,
    responses((status = 200, description = "Return the length of a 4D vector.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn vector4_length() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector4.normalize",
    tag = "Vector4",
    operation_id = "Vector4.normalize",
    description = "Normalize a 4D vector to unit length.",
    request_body = Vector4NormalizeRequest,
    responses((status = 200, description = "Normalize a 4D vector to unit length.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn vector4_normalize() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.identity",
    tag = "Matrix4",
    operation_id = "Matrix4.identity",
    description = "Return the 4x4 identity matrix.",
    request_body = Matrix4IdentityRequest,
    responses((status = 200, description = "Return the 4x4 identity matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_identity() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.multiply",
    tag = "Matrix4",
    operation_id = "Matrix4.multiply",
    description = "Multiply two 4x4 matrices.",
    request_body = Matrix4MultiplyRequest,
    responses((status = 200, description = "Multiply two 4x4 matrices.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_multiply() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.transpose",
    tag = "Matrix4",
    operation_id = "Matrix4.transpose",
    description = "Transpose a 4x4 matrix.",
    request_body = Matrix4TransposeRequest,
    responses((status = 200, description = "Transpose a 4x4 matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_transpose() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.determinant",
    tag = "Matrix4",
    operation_id = "Matrix4.determinant",
    description = "Compute the determinant of a 4x4 matrix.",
    request_body = Matrix4DeterminantRequest,
    responses((status = 200, description = "Compute the determinant of a 4x4 matrix.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_determinant() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.translation",
    tag = "Matrix4",
    operation_id = "Matrix4.translation",
    description = "Build a translation matrix.",
    request_body = Matrix4TranslationRequest,
    responses((status = 200, description = "Build a translation matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_translation() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.scale",
    tag = "Matrix4",
    operation_id = "Matrix4.scale",
    description = "Build a scale matrix.",
    request_body = Matrix4ScaleRequest,
    responses((status = 200, description = "Build a scale matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.rotationX",
    tag = "Matrix4",
    operation_id = "Matrix4.rotationX",
    description = "Build a rotation matrix around the X axis (radians).",
    request_body = Matrix4RotationXRequest,
    responses((status = 200, description = "Build a rotation matrix around the X axis (radians).", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_rotation_x() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.rotationY",
    tag = "Matrix4",
    operation_id = "Matrix4.rotationY",
    description = "Build a rotation matrix around the Y axis (radians).",
    request_body = Matrix4RotationYRequest,
    responses((status = 200, description = "Build a rotation matrix around the Y axis (radians).", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_rotation_y() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.rotationZ",
    tag = "Matrix4",
    operation_id = "Matrix4.rotationZ",
    description = "Build a rotation matrix around the Z axis (radians).",
    request_body = Matrix4RotationZRequest,
    responses((status = 200, description = "Build a rotation matrix around the Z axis (radians).", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_rotation_z() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.fromEuler",
    tag = "Matrix4",
    operation_id = "Matrix4.fromEuler",
    description = "Build a rotation matrix from intrinsic XYZ Euler angles (radians).",
    request_body = Matrix4FromEulerRequest,
    responses((status = 200, description = "Build a rotation matrix from intrinsic XYZ Euler angles (radians).", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_from_euler() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.fromQuaternion",
    tag = "Matrix4",
    operation_id = "Matrix4.fromQuaternion",
    description = "Convert a quaternion to a rotation matrix.",
    request_body = Matrix4FromQuaternionRequest,
    responses((status = 200, description = "Convert a quaternion to a rotation matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_from_quaternion() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.transformPoint",
    tag = "Matrix4",
    operation_id = "Matrix4.transformPoint",
    description = "Project a 3D point through a 4x4 matrix.",
    request_body = Matrix4TransformPointRequest,
    responses((status = 200, description = "Project a 3D point through a 4x4 matrix.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_transform_point() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.transformVector",
    tag = "Matrix4",
    operation_id = "Matrix4.transformVector",
    description = "Transform a 4D vector by a 4x4 matrix.",
    request_body = Matrix4TransformVectorRequest,
    responses((status = 200, description = "Transform a 4D vector by a 4x4 matrix.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_transform_vector() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.lookAt",
    tag = "Matrix4",
    operation_id = "Matrix4.lookAt",
    description = "Build a right-handed look-at view matrix.",
    request_body = Matrix4LookAtRequest,
    responses((status = 200, description = "Build a right-handed look-at view matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_look_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.perspective",
    tag = "Matrix4",
    operation_id = "Matrix4.perspective",
    description = "Build a right-handed perspective projection matrix.",
    request_body = Matrix4PerspectiveRequest,
    responses((status = 200, description = "Build a right-handed perspective projection matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_perspective() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.orthographic",
    tag = "Matrix4",
    operation_id = "Matrix4.orthographic",
    description = "Build a right-handed orthographic projection matrix.",
    request_body = Matrix4OrthographicRequest,
    responses((status = 200, description = "Build a right-handed orthographic projection matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_orthographic() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.identity",
    tag = "Quaternion",
    operation_id = "Quaternion.identity",
    description = "Return the identity quaternion.",
    request_body = QuaternionIdentityRequest,
    responses((status = 200, description = "Return the identity quaternion.", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_identity() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.fromAxisAngle",
    tag = "Quaternion",
    operation_id = "Quaternion.fromAxisAngle",
    description = "Build a quaternion from an axis and an angle (radians).",
    request_body = QuaternionFromAxisAngleRequest,
    responses((status = 200, description = "Build a quaternion from an axis and an angle (radians).", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_from_axis_angle() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.fromEuler",
    tag = "Quaternion",
    operation_id = "Quaternion.fromEuler",
    description = "Build a quaternion from intrinsic XYZ Euler angles (radians).",
    request_body = QuaternionFromEulerRequest,
    responses((status = 200, description = "Build a quaternion from intrinsic XYZ Euler angles (radians).", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_from_euler() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.length",
    tag = "Quaternion",
    operation_id = "Quaternion.length",
    description = "Return the length of a quaternion.",
    request_body = QuaternionLengthRequest,
    responses((status = 200, description = "Return the length of a quaternion.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_length() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.normalize",
    tag = "Quaternion",
    operation_id = "Quaternion.normalize",
    description = "Normalize a quaternion to unit length.",
    request_body = QuaternionNormalizeRequest,
    responses((status = 200, description = "Normalize a quaternion to unit length.", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_normalize() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.toMatrix",
    tag = "Quaternion",
    operation_id = "Quaternion.toMatrix",
    description = "Convert a quaternion to a rotation matrix.",
    request_body = QuaternionToMatrixRequest,
    responses((status = 200, description = "Convert a quaternion to a rotation matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_to_matrix() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.conjugate",
    tag = "Quaternion",
    operation_id = "Quaternion.conjugate",
    description = "Return the conjugate of a quaternion.",
    request_body = QuaternionConjugateRequest,
    responses((status = 200, description = "Return the conjugate of a quaternion.", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_conjugate() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.dot",
    tag = "Quaternion",
    operation_id = "Quaternion.dot",
    description = "Compute the dot product of two quaternions.",
    request_body = QuaternionDotRequest,
    responses((status = 200, description = "Compute the dot product of two quaternions.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_dot() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.multiply",
    tag = "Quaternion",
    operation_id = "Quaternion.multiply",
    description = "Multiply two quaternions.",
    request_body = QuaternionMultiplyRequest,
    responses((status = 200, description = "Multiply two quaternions.", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_multiply() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.rotateVector",
    tag = "Quaternion",
    operation_id = "Quaternion.rotateVector",
    description = "Rotate a 3D vector by a quaternion.",
    request_body = QuaternionRotateVectorRequest,
    responses((status = 200, description = "Rotate a 3D vector by a quaternion.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_rotate_vector() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.slerp",
    tag = "Quaternion",
    operation_id = "Quaternion.slerp",
    description = "Spherically interpolate between two quaternions.",
    request_body = QuaternionSlerpRequest,
    responses((status = 200, description = "Spherically interpolate between two quaternions.", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_slerp() {}

#[utoipa::path(
    post,
    path = "/bridge/Box2.center",
    tag = "Box2",
    operation_id = "Box2.center",
    description = "Return the center point of a 2D bounding box.",
    request_body = Box2CenterRequest,
    responses((status = 200, description = "Return the center point of a 2D bounding box.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn box2_center() {}

#[utoipa::path(
    post,
    path = "/bridge/Box2.size",
    tag = "Box2",
    operation_id = "Box2.size",
    description = "Return the width and height of a 2D bounding box as a vector.",
    request_body = Box2SizeRequest,
    responses((status = 200, description = "Return the width and height of a 2D bounding box as a vector.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn box2_size() {}

#[utoipa::path(
    post,
    path = "/bridge/Box2.contains",
    tag = "Box2",
    operation_id = "Box2.contains",
    description = "Return whether a point lies inside or on a 2D bounding box.",
    request_body = Box2ContainsRequest,
    responses((status = 200, description = "Return whether a point lies inside or on a 2D bounding box.", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn box2_contains() {}

#[utoipa::path(
    post,
    path = "/bridge/Box2.fromCenterSize",
    tag = "Box2",
    operation_id = "Box2.fromCenterSize",
    description = "Build a 2D bounding box from its center and size.",
    request_body = Box2FromCenterSizeRequest,
    responses((status = 200, description = "Build a 2D bounding box from its center and size.", body = Box2Result))
)]
#[allow(dead_code)]
pub(crate) fn box2_from_center_size() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fromHsl",
    tag = "Color",
    operation_id = "Color.fromHsl",
    description = "Build a color from an HSL vector `[h, s, l, a]`.",
    request_body = ColorFromHslRequest,
    responses((status = 200, description = "Build a color from an HSL vector `[h, s, l, a]`.", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_from_hsl() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fromHsb",
    tag = "Color",
    operation_id = "Color.fromHsb",
    description = "Build a color from hue/saturation/brightness/alpha components.",
    request_body = ColorFromHsbRequest,
    responses((status = 200, description = "Build a color from hue/saturation/brightness/alpha components.", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_from_hsb() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.toHsl",
    tag = "Color",
    operation_id = "Color.toHsl",
    description = "Convert a color to its HSL vector `[h, s, l, a]`.",
    request_body = ColorToHslRequest,
    responses((status = 200, description = "Convert a color to its HSL vector `[h, s, l, a]`.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn color_to_hsl() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.lerp",
    tag = "Color",
    operation_id = "Color.lerp",
    description = "Linearly interpolate between two colors.",
    request_body = ColorLerpRequest,
    responses((status = 200, description = "Linearly interpolate between two colors.", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_lerp() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.multiplyRgb",
    tag = "Color",
    operation_id = "Color.multiplyRgb",
    description = "Multiply a color RGB channels by a factor, preserving alpha.",
    request_body = ColorMultiplyRgbRequest,
    responses((status = 200, description = "Multiply a color RGB channels by a factor, preserving alpha.", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_multiply_rgb() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.toRgba8",
    tag = "Color",
    operation_id = "Color.toRgba8",
    description = "Convert a color to 8-bit RGBA channels.",
    request_body = ColorToRgba8Request,
    responses((status = 200, description = "Convert a color to 8-bit RGBA channels.", body = RgbaColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_to_rgba8() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.named",
    tag = "Color",
    operation_id = "Color.named",
    description = "Return a named color from the OpenTK palette.",
    request_body = ColorNamedRequest,
    responses((status = 200, description = "Return a named color from the OpenTK palette.", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_named() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.flatten",
    tag = "Curve",
    operation_id = "Curve.flatten",
    description = "Flatten a curve into a polyline of points.",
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
    description = "Diagnose a storyboard model for command, timing and overlap issues.",
    request_body = DiagnoseStoryboardRequest,
    responses((status = 200, description = "Diagnostics for the storyboard model", body = DiagnosticReport))
)]
#[allow(dead_code)]
pub(crate) fn diagnose_storyboard_model() {}

#[utoipa::path(
    post,
    path = "/bridge/Diagnostics.frameStats",
    tag = "Diagnostics",
    operation_id = "Diagnostics.frameStats",
    description = "Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.",
    request_body = FrameStatsRequest,
    responses((status = 200, description = "The worst frames and the frame-load findings", body = FrameStatsResult))
)]
#[allow(dead_code)]
pub(crate) fn diagnostics_frame_stats() {}

#[utoipa::path(
    post,
    path = "/bridge/Diagnostics.diagnoseBeatmap",
    tag = "Diagnostics",
    operation_id = "Diagnostics.diagnoseBeatmap",
    description = "Diagnose a beatmap model for timing, structure and metadata issues.",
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
    description = "Dispatch a raw keyframe helper by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.call",
    tag = "Timeline",
    operation_id = "Timeline.call",
    description = "Dispatch a raw timeline helper by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The timeline tree, duration, time range, or clip list returned by the invoked timeline helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.call",
    tag = "Color",
    operation_id = "Color.call",
    description = "Dispatch a raw color helper by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The color, color channel, or component tuple returned by the invoked color helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.call",
    tag = "Command",
    operation_id = "Command.call",
    description = "Dispatch a raw storyboard command helper by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The transformed command list", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.call",
    tag = "Origin",
    operation_id = "Origin.call",
    description = "Dispatch a raw origin helper by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The vector or boolean returned by the invoked origin helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn origin_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.call",
    tag = "Easing",
    operation_id = "Easing.call",
    description = "Dispatch a raw easing helper by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The scalar easing value or sample list returned by the invoked easing helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseObj",
    tag = "Parsing",
    operation_id = "Parsing.parseObj",
    description = "Parse Wavefront OBJ text into a 3D mesh node.",
    request_body = ParseObjRequest,
    responses((status = 200, description = "The parsed mesh node", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn object3d_parse_obj() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseStl",
    tag = "Parsing",
    operation_id = "Parsing.parseStl",
    description = "Parse binary or text STL mesh data into a 3D mesh node.",
    request_body = ParseBytesRequest,
    responses((status = 200, description = "The parsed mesh node", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn object3d_parse_stl() {}

#[utoipa::path(
    post,
    path = "/bridge/Parsing.parseGltf",
    tag = "Parsing",
    operation_id = "Parsing.parseGltf",
    description = "Parse a glTF binary or text mesh into a 3D mesh node.",
    request_body = ParseBytesRequest,
    responses((status = 200, description = "The parsed mesh node", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn object3d_parse_gltf() {}

#[utoipa::path(
    post,
    path = "/bridge/Subdivision.sprite",
    tag = "Subdivision",
    operation_id = "Subdivision.sprite",
    description = "Subdivide a sprite into cells across a grid for rendering or spatial indexing.",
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
    description = "Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.",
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
    description = "Detect a repeating loop period in a channel or sample sequence.",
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
    description = "Generate procedural sprite resources and return the manifest of written files.",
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
    description = "Lay out text against a bitmap glyph atlas and return positioned glyphs.",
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
    description = "Create a 3D text node ready to add to a scene from laid-out glyphs.",
    request_body = TextLayoutRequest,
    responses((status = 200, description = "A text node ready for a scene", body = Node3d))
)]
#[allow(dead_code)]
pub(crate) fn text_plane() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.info",
    tag = "Animation",
    operation_id = "Animation.info",
    description = "Return the animation sprite's initial state and frame metadata.",
    request_body = HandleRequest,
    responses((status = 200, description = "The animation sprite's initial state and animation metadata", body = AnimationInfo))
)]
#[allow(dead_code)]
pub(crate) fn animation_info() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.stateAt",
    tag = "Animation",
    operation_id = "Animation.stateAt",
    description = "Sample the animation sprite's state at a time.",
    request_body = SpriteTimeRequest,
    responses((status = 200, description = "The sampled animation sprite state", body = AnimationState))
)]
#[allow(dead_code)]
pub(crate) fn animation_state_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.frameAt",
    tag = "Animation",
    operation_id = "Animation.frameAt",
    description = "Return the frame index active at the requested time.",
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
    description = "Return the duration of one complete animation loop in milliseconds.",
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
    description = "Return the effective end time of the animation sprite in milliseconds.",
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
    description = "Return the frame-numbered texture path active at the requested time.",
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
    description = "Create a sound sample on a target layer and return its handle.",
    request_body = CreateSampleRequest,
    responses((status = 200, description = "The created sample handle", body = SampleHandle))
)]
#[allow(dead_code)]
pub(crate) fn sample_create() {}

#[utoipa::path(
    post,
    path = "/runtime/Sample.info",
    tag = "Sample",
    operation_id = "Sample.info",
    description = "Return a sample's path, time, volume and exclusion state.",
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
    description = "Set whether a sample is excluded from storyboard output.",
    request_body = SampleExcludeRequest,
    responses((status = 200, description = "The sample excluded flag was updated", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn sample_set_exclude() {}

#[utoipa::path(
    post,
    path = "/runtime/Sample.writeOsb",
    tag = "Sample",
    operation_id = "Sample.writeOsb",
    description = "Write a sample as its .osb line with optional export settings.",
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
    description = "Return the red (uninherited) timing point active at a time.",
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
    description = "Return the control point active at a time, or no result when none applies.",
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
    description = "Return the beats per minute from the timing point active at a time.",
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
    description = "Return the beat duration in milliseconds from the timing point active at a time.",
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
    description = "Return the number of hit objects in the beatmap.",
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
    description = "Return the beatmap's metadata, timing points and hit objects.",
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
    description = "Scale a difficulty setting between min, mid and max across difficulty 0..10.",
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
    description = "Return the beatmap's hit objects with their geometry, timing and sample data.",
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
    description = "Return every timing and inherited control point in playback order.",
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
    description = "Return all red timing points in the beatmap.",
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
    description = "Generate snap ticks across a time range using the beatmap's timing points.",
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
    description = "Return the control point's effective beats per minute.",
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
    description = "Return whether the control point is inherited rather than a red timing point.",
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
    description = "Return the stagger offset for an element index and step.",
    request_body = KeyframeStaggerRequest,
    responses((status = 200, description = "The stagger offset in milliseconds", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_stagger() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.pulse",
    tag = "Keyframe",
    operation_id = "Keyframe.pulse",
    description = "Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.",
    request_body = KeyframePulseRequest,
    responses((status = 200, description = "The generated pulse channel", body = ChannelResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_pulse() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.scatter",
    tag = "Keyframe",
    operation_id = "Keyframe.scatter",
    description = "Generate seeded scattered 3D points around a center with a spread.",
    request_body = KeyframeScatterRequest,
    responses((status = 200, description = "The seeded scattered 3D points", body = Vector3ListResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_scatter() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.flatten",
    tag = "Keyframe",
    operation_id = "Keyframe.flatten",
    description = "Collapse a keyframe channel to a constant value using the chosen mode.",
    request_body = KeyframeFlattenRequest,
    responses((status = 200, description = "The flattened keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_flatten() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.scaleKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.scaleKeyframes",
    description = "Multiply keyframe values by a scaling factor.",
    request_body = KeyframeScaleKeyframesRequest,
    responses((status = 200, description = "The scaled keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_scale_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.offsetKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.offsetKeyframes",
    description = "Offset keyframe values by a scalar delta or a delta channel.",
    request_body = KeyframeOffsetKeyframesRequest,
    responses((status = 200, description = "The offset keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_offset_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.mirror",
    tag = "Keyframe",
    operation_id = "Keyframe.mirror",
    description = "Reflect keyframe values about a pivot value.",
    request_body = KeyframeMirrorRequest,
    responses((status = 200, description = "The mirrored keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_mirror() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.randomize",
    tag = "Keyframe",
    operation_id = "Keyframe.randomize",
    description = "Add seeded jitter to keyframe values within the requested range and step.",
    request_body = KeyframeRandomizeRequest,
    responses((status = 200, description = "The randomized keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_randomize() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.reverseKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.reverseKeyframes",
    description = "Reverse keyframe timing within a time range while preserving values.",
    request_body = KeyframeReverseKeyframesRequest,
    responses((status = 200, description = "The reversed keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_reverse_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.repeatKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.repeatKeyframes",
    description = "Repeat a keyframe channel several times across a time span.",
    request_body = KeyframeRepeatKeyframesRequest,
    responses((status = 200, description = "The repeated keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_repeat_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.loopKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.loopKeyframes",
    description = "Repeat a keyframe channel several times, optionally ping-ponging copies.",
    request_body = KeyframeLoopKeyframesRequest,
    responses((status = 200, description = "The looped keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_loop_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.resampleKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.resampleKeyframes",
    description = "Resample a keyframe channel to a fixed time step or sample count.",
    request_body = KeyframeResampleKeyframesRequest,
    responses((status = 200, description = "The resampled keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_resample_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.smoothKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.smoothKeyframes",
    description = "Smooth keyframe values with a moving-average window.",
    request_body = KeyframeSmoothKeyframesRequest,
    responses((status = 200, description = "The smoothed keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_smooth_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.simplifyKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.simplifyKeyframes",
    description = "Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.",
    request_body = KeyframeSimplifyKeyframesRequest,
    responses((status = 200, description = "The simplified keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_simplify_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.alignKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.alignKeyframes",
    description = "Snap keyframe times to a beat grid with optional offset and subdivision.",
    request_body = KeyframeAlignKeyframesRequest,
    responses((status = 200, description = "The aligned keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_align_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.easeKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.easeKeyframes",
    description = "Re-ease keyframe spans by inserting intermediate samples for the requested easing.",
    request_body = KeyframeEaseKeyframesRequest,
    responses((status = 200, description = "The re-eased keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_ease_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Keyframe.mergeKeyframes",
    tag = "Keyframe",
    operation_id = "Keyframe.mergeKeyframes",
    description = "Blend a second keyframe channel into the first by the requested amount.",
    request_body = KeyframeMergeKeyframesRequest,
    responses((status = 200, description = "The merged keyframe channel or command list", body = KeyframeTransformResult))
)]
#[allow(dead_code)]
pub(crate) fn keyframe_merge_keyframes() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.new",
    tag = "Timeline",
    operation_id = "Timeline.new",
    description = "Create an empty timeline model.",
    request_body = TimelineNewRequest,
    responses((status = 200, description = "An empty timeline tree", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_new() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.duration",
    tag = "Timeline",
    operation_id = "Timeline.duration",
    description = "Return a timeline tree's latest clip end time.",
    request_body = TimelineDurationRequest,
    responses((status = 200, description = "The latest clip end time in milliseconds", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_duration() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.timeRange",
    tag = "Timeline",
    operation_id = "Timeline.timeRange",
    description = "Return a timeline's occupied start and end time, or null when empty.",
    request_body = TimelineTimeRangeRequest,
    responses((status = 200, description = "The occupied start and end time, or `null` when empty", body = OptionalTimeRangeResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_time_range() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.shift",
    tag = "Timeline",
    operation_id = "Timeline.shift",
    description = "Shift a timeline and its children by a delta in milliseconds.",
    request_body = TimelineShiftRequest,
    responses((status = 200, description = "The shifted timeline tree", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_shift() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.scale",
    tag = "Timeline",
    operation_id = "Timeline.scale",
    description = "Scale a timeline in time about an anchor by a factor.",
    request_body = TimelineScaleRequest,
    responses((status = 200, description = "The time-scaled timeline tree", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.reverse",
    tag = "Timeline",
    operation_id = "Timeline.reverse",
    description = "Reverse a timeline in time about a start and end time.",
    request_body = TimelineReverseRequest,
    responses((status = 200, description = "The time-reversed timeline tree", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_reverse() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.repeat",
    tag = "Timeline",
    operation_id = "Timeline.repeat",
    description = "Tile a timeline several times, optionally ping-ponging alternate copies.",
    request_body = TimelineRepeatRequest,
    responses((status = 200, description = "The repeated timeline tree", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_repeat() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.stagger",
    tag = "Timeline",
    operation_id = "Timeline.stagger",
    description = "Offset each clip in a timeline by an index times a step.",
    request_body = TimelineStaggerRequest,
    responses((status = 200, description = "The staggered timeline tree", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_stagger() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.slice",
    tag = "Timeline",
    operation_id = "Timeline.slice",
    description = "Extract a sub-timeline over a time range and rebase it to zero.",
    request_body = TimelineSliceRequest,
    responses((status = 200, description = "The sliced sub-timeline rebased to zero", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_slice() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.flush",
    tag = "Timeline",
    operation_id = "Timeline.flush",
    description = "Flatten a timeline tree and resolve every clip to absolute time.",
    request_body = TimelineFlushRequest,
    responses((status = 200, description = "The flattened timeline tree with absolute clip times", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_flush() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.merge",
    tag = "Timeline",
    operation_id = "Timeline.merge",
    description = "Overlay another timeline's clips and children onto a timeline.",
    request_body = TimelineMergeRequest,
    responses((status = 200, description = "The timeline with the other tree overlaid", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_merge() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.add",
    tag = "Timeline",
    operation_id = "Timeline.add",
    description = "Add a keyframe channel clip to a timeline at a start time.",
    request_body = TimelineAddRequest,
    responses((status = 200, description = "The timeline with the clip added", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_add() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.group",
    tag = "Timeline",
    operation_id = "Timeline.group",
    description = "Add a child timeline group and return the updated timeline.",
    request_body = TimelineGroupRequest,
    responses((status = 200, description = "The timeline with the child group added", body = TimelineResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_group() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.allClips",
    tag = "Timeline",
    operation_id = "Timeline.allClips",
    description = "Return every clip in a timeline tree in shared time coordinates.",
    request_body = TimelineAllClipsRequest,
    responses((status = 200, description = "Every timeline clip in shared time coordinates", body = TimelineClipListResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_all_clips() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.childCount",
    tag = "Timeline",
    operation_id = "Timeline.childCount",
    description = "Return the number of direct child timelines.",
    request_body = TimelineChildCountRequest,
    responses((status = 200, description = "The number of direct child timelines", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_child_count() {}

#[utoipa::path(
    post,
    path = "/bridge/Timeline.clipCount",
    tag = "Timeline",
    operation_id = "Timeline.clipCount",
    description = "Return the total number of clips across a timeline tree.",
    request_body = TimelineClipCountRequest,
    responses((status = 200, description = "The total number of clips in the timeline tree", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_clip_count() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.lighten",
    tag = "Color",
    operation_id = "Color.lighten",
    description = "Raise a color's HSL lightness by the given amount.",
    request_body = ColorLightenRequest,
    responses((status = 200, description = "The color with its HSL lightness raised", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_lighten() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.darken",
    tag = "Color",
    operation_id = "Color.darken",
    description = "Reduce a color's HSL lightness by the given amount.",
    request_body = ColorDarkenRequest,
    responses((status = 200, description = "The color with its HSL lightness reduced", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_darken() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.saturate",
    tag = "Color",
    operation_id = "Color.saturate",
    description = "Raise a color's HSL saturation by the given amount.",
    request_body = ColorSaturateRequest,
    responses((status = 200, description = "The color with its HSL saturation raised", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_saturate() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.desaturate",
    tag = "Color",
    operation_id = "Color.desaturate",
    description = "Reduce a color's HSL saturation by the given amount.",
    request_body = ColorDesaturateRequest,
    responses((status = 200, description = "The color with its HSL saturation reduced", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_desaturate() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.adjustHue",
    tag = "Color",
    operation_id = "Color.adjustHue",
    description = "Rotate a color's HSL hue by the given angle in degrees.",
    request_body = ColorAdjustHueRequest,
    responses((status = 200, description = "The color with its HSL hue rotated", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_adjust_hue() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.rotateHue",
    tag = "Color",
    operation_id = "Color.rotateHue",
    description = "Rotate a color's HSL hue by the given angle in degrees.",
    request_body = ColorRotateHueRequest,
    responses((status = 200, description = "The color with its HSL hue rotated", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_rotate_hue() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.complement",
    tag = "Color",
    operation_id = "Color.complement",
    description = "Return the color with its HSL hue rotated by 180 degrees.",
    request_body = ColorComplementRequest,
    responses((status = 200, description = "The complementary color, 180 degrees around the hue wheel", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_complement() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.grayscale",
    tag = "Color",
    operation_id = "Color.grayscale",
    description = "Drop HSL saturation to zero while preserving lightness and alpha.",
    request_body = ColorGrayscaleRequest,
    responses((status = 200, description = "The color with HSL saturation removed", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_grayscale() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.invert",
    tag = "Color",
    operation_id = "Color.invert",
    description = "Invert RGB channels while keeping alpha unchanged.",
    request_body = ColorInvertRequest,
    responses((status = 200, description = "The color with RGB channels inverted", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_invert() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.mix",
    tag = "Color",
    operation_id = "Color.mix",
    description = "Blend two colors using a weighted mix that accounts for alpha.",
    request_body = ColorMixRequest,
    responses((status = 200, description = "The blended color", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_mix() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.tint",
    tag = "Color",
    operation_id = "Color.tint",
    description = "Mix a color toward white by the given weight.",
    request_body = ColorTintRequest,
    responses((status = 200, description = "The color mixed toward white", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_tint() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.shade",
    tag = "Color",
    operation_id = "Color.shade",
    description = "Mix a color toward black by the given weight.",
    request_body = ColorShadeRequest,
    responses((status = 200, description = "The color mixed toward black", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_shade() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.opacify",
    tag = "Color",
    operation_id = "Color.opacify",
    description = "Increase a color's alpha channel by the given amount.",
    request_body = ColorOpacifyRequest,
    responses((status = 200, description = "The color with increased alpha", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_opacify() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fadeIn",
    tag = "Color",
    operation_id = "Color.fadeIn",
    description = "Raise a color's alpha channel by the given amount.",
    request_body = ColorFadeInRequest,
    responses((status = 200, description = "The color with raised alpha", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_fade_in() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.transparentize",
    tag = "Color",
    operation_id = "Color.transparentize",
    description = "Decrease a color's alpha channel by the given amount.",
    request_body = ColorTransparentizeRequest,
    responses((status = 200, description = "The color with decreased alpha", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_transparentize() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fadeOut",
    tag = "Color",
    operation_id = "Color.fadeOut",
    description = "Lower a color's alpha channel by the given amount.",
    request_body = ColorFadeOutRequest,
    responses((status = 200, description = "The color with lowered alpha", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_fade_out() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.withAlpha",
    tag = "Color",
    operation_id = "Color.withAlpha",
    description = "Return a color with its alpha channel set to the given value.",
    request_body = ColorWithAlphaRequest,
    responses((status = 200, description = "The color with alpha set to the requested value", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_with_alpha() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fade",
    tag = "Color",
    operation_id = "Color.fade",
    description = "Set a color's alpha channel to the given alpha value.",
    request_body = ColorFadeRequest,
    responses((status = 200, description = "The color with alpha set to the requested value", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_fade() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.setComponent",
    tag = "Color",
    operation_id = "Color.setComponent",
    description = "Replace one component of a color in the chosen color space.",
    request_body = ColorSetComponentRequest,
    responses((status = 200, description = "The color with the selected component replaced", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_set_component() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.toSpace",
    tag = "Color",
    operation_id = "Color.toSpace",
    description = "Convert a color to an (x, y, z, w) tuple in the chosen color space.",
    request_body = ColorToSpaceRequest,
    responses((status = 200, description = "The color components in the requested color space", body = NumberListResult))
)]
#[allow(dead_code)]
pub(crate) fn color_to_space() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fromSpace",
    tag = "Color",
    operation_id = "Color.fromSpace",
    description = "Convert an (x, y, z, w) tuple from the chosen color space back to a color.",
    request_body = ColorFromSpaceRequest,
    responses((status = 200, description = "The color converted from the requested color space", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_from_space() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.offset",
    tag = "Color",
    operation_id = "Color.offset",
    description = "Add a per-component (x, y, z, w) delta to a color in the chosen color space.",
    request_body = ColorOffsetRequest,
    responses((status = 200, description = "The color with the component delta applied", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_offset() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.scale",
    tag = "Color",
    operation_id = "Color.scale",
    description = "Multiply a color's components by a per-component factor in the chosen color space.",
    request_body = ColorScaleRequest,
    responses((status = 200, description = "The color with the component factors applied", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.randomize",
    tag = "Color",
    operation_id = "Color.randomize",
    description = "Jitter a color's components within seeded per-component ranges in the chosen space.",
    request_body = ColorRandomizeRequest,
    responses((status = 200, description = "The color with seeded jitter applied", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_randomize() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.apply",
    tag = "Color",
    operation_id = "Color.apply",
    description = "Apply a named color operation to a single color.",
    request_body = ColorApplyRequest,
    responses((status = 200, description = "The color after applying the named operation", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_apply() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.gradient",
    tag = "Color",
    operation_id = "Color.gradient",
    description = "Sample a multi-stop gradient at a normalized time in the chosen color space.",
    request_body = ColorGradientRequest,
    responses((status = 200, description = "The color sampled from the gradient at the requested time", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_gradient() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.gradientChannel",
    tag = "Color",
    operation_id = "Color.gradientChannel",
    description = "Build a color keyframe channel by sampling a gradient across a time range.",
    request_body = ColorGradientChannelRequest,
    responses((status = 200, description = "The color channel sampled from the gradient over the requested range", body = ChannelResult))
)]
#[allow(dead_code)]
pub(crate) fn color_gradient_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.offsetChannel",
    tag = "Color",
    operation_id = "Color.offsetChannel",
    description = "Offset every keyframe in a color channel by a per-component delta.",
    request_body = ColorOffsetChannelRequest,
    responses((status = 200, description = "The color channel with the delta applied to every keyframe", body = ChannelResult))
)]
#[allow(dead_code)]
pub(crate) fn color_offset_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.scaleChannel",
    tag = "Color",
    operation_id = "Color.scaleChannel",
    description = "Multiply every keyframe of a color channel by a per-component factor.",
    request_body = ColorScaleChannelRequest,
    responses((status = 200, description = "The color channel with the factors applied to every keyframe", body = ChannelResult))
)]
#[allow(dead_code)]
pub(crate) fn color_scale_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.randomizeChannel",
    tag = "Color",
    operation_id = "Color.randomizeChannel",
    description = "Jitter every keyframe of a color channel within seeded per-component ranges.",
    request_body = ColorRandomizeChannelRequest,
    responses((status = 200, description = "The color channel with seeded jitter applied to every keyframe", body = ChannelResult))
)]
#[allow(dead_code)]
pub(crate) fn color_randomize_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.applyChannel",
    tag = "Color",
    operation_id = "Color.applyChannel",
    description = "Apply a named color operation to every keyframe in a color channel.",
    request_body = ColorApplyChannelRequest,
    responses((status = 200, description = "The color channel after applying the named operation to every keyframe", body = ChannelResult))
)]
#[allow(dead_code)]
pub(crate) fn color_apply_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.selectCommands",
    tag = "Command",
    operation_id = "Command.selectCommands",
    description = "Select commands matching a kind and/or time range without mutating the input.",
    request_body = CommandSelectCommandsRequest,
    responses((status = 200, description = "The commands matching the kind and time filter", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_select_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.shiftCommands",
    tag = "Command",
    operation_id = "Command.shiftCommands",
    description = "Shift every command's start and end time by a delta in milliseconds.",
    request_body = CommandShiftCommandsRequest,
    responses((status = 200, description = "The commands with start and end times shifted", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_shift_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createCommand",
    tag = "Command",
    operation_id = "Command.createCommand",
    description = "Build a storyboard command of any kind from typed start and end values.",
    request_body = CommandCreateRequest,
    responses((status = 200, description = "The new command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_command() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createMove",
    tag = "Command",
    operation_id = "Command.createMove",
    description = "Build a `move` command from start and end positions.",
    request_body = CommandVectorCreateRequest,
    responses((status = 200, description = "The new `move` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_move() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createMoveX",
    tag = "Command",
    operation_id = "Command.createMoveX",
    description = "Build a `moveX` command from start and end X positions.",
    request_body = CommandScalarCreateRequest,
    responses((status = 200, description = "The new `moveX` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_move_x() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createMoveY",
    tag = "Command",
    operation_id = "Command.createMoveY",
    description = "Build a `moveY` command from start and end Y positions.",
    request_body = CommandScalarCreateRequest,
    responses((status = 200, description = "The new `moveY` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_move_y() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createScale",
    tag = "Command",
    operation_id = "Command.createScale",
    description = "Build a uniform `scale` command from start and end scales.",
    request_body = CommandScalarCreateRequest,
    responses((status = 200, description = "The new `scale` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createScaleVec",
    tag = "Command",
    operation_id = "Command.createScaleVec",
    description = "Build a `scaleVec` command from start and end per-axis scales.",
    request_body = CommandVectorCreateRequest,
    responses((status = 200, description = "The new `scaleVec` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_scale_vec() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createRotate",
    tag = "Command",
    operation_id = "Command.createRotate",
    description = "Build a `rotate` command from start and end rotations in radians.",
    request_body = CommandScalarCreateRequest,
    responses((status = 200, description = "The new `rotate` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_rotate() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createFade",
    tag = "Command",
    operation_id = "Command.createFade",
    description = "Build a `fade` command from start and end opacities.",
    request_body = CommandScalarCreateRequest,
    responses((status = 200, description = "The new `fade` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_fade() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createColor",
    tag = "Command",
    operation_id = "Command.createColor",
    description = "Build a `color` command from start and end RGB colors.",
    request_body = CommandColorCreateRequest,
    responses((status = 200, description = "The new `color` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_color() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createColorHsb",
    tag = "Command",
    operation_id = "Command.createColorHsb",
    description = "Build a `colorHsb` command from start and end HSB colors.",
    request_body = CommandColorCreateRequest,
    responses((status = 200, description = "The new `colorHsb` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_color_hsb() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createAnchor",
    tag = "Command",
    operation_id = "Command.createAnchor",
    description = "Build an `anchor` command from start and end anchor offsets.",
    request_body = CommandVectorCreateRequest,
    responses((status = 200, description = "The new `anchor` command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_anchor() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.createParameter",
    tag = "Command",
    operation_id = "Command.createParameter",
    description = "Build a `parameter` command (additive, flipH or flipV) over a time range.",
    request_body = CommandParameterCreateRequest,
    responses((status = 200, description = "The new parameter command", body = StoryboardCommand))
)]
#[allow(dead_code)]
pub(crate) fn command_create_parameter() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.scaleCommands",
    tag = "Command",
    operation_id = "Command.scaleCommands",
    description = "Scale command times about an anchor by a factor.",
    request_body = CommandScaleCommandsRequest,
    responses((status = 200, description = "The commands with times scaled around the anchor", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_scale_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.reverseCommands",
    tag = "Command",
    operation_id = "Command.reverseCommands",
    description = "Reverse command order and values in time about a span.",
    request_body = CommandReverseCommandsRequest,
    responses((status = 200, description = "The reversed command list", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_reverse_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.mergeCommands",
    tag = "Command",
    operation_id = "Command.mergeCommands",
    description = "Merge adjacent continuous commands of the same kind within a tolerance.",
    request_body = CommandMergeCommandsRequest,
    responses((status = 200, description = "The command list with adjacent compatible commands merged", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_merge_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.splitCommands",
    tag = "Command",
    operation_id = "Command.splitCommands",
    description = "Split commands spanning a time into two linear pieces.",
    request_body = CommandSplitCommandsRequest,
    responses((status = 200, description = "The command list split at the requested time", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_split_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.flattenCommands",
    tag = "Command",
    operation_id = "Command.flattenCommands",
    description = "Collapse commands to a single constant span using the chosen flatten mode.",
    request_body = CommandFlattenCommandsRequest,
    responses((status = 200, description = "The commands flattened to a constant value or mode", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_flatten_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.randomizeCommands",
    tag = "Command",
    operation_id = "Command.randomizeCommands",
    description = "Add seeded jitter to command endpoint values within a range.",
    request_body = CommandRandomizeCommandsRequest,
    responses((status = 200, description = "The command list with seeded value jitter applied", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_randomize_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.filterCommands",
    tag = "Command",
    operation_id = "Command.filterCommands",
    description = "Keep only commands matching the kind or time range.",
    request_body = CommandFilterCommandsRequest,
    responses((status = 200, description = "The command list after filtering matches", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_filter_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.removeCommands",
    tag = "Command",
    operation_id = "Command.removeCommands",
    description = "Remove commands matching the kind or time range.",
    request_body = CommandRemoveCommandsRequest,
    responses((status = 200, description = "The command list with matching commands removed", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_remove_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.mapCommands",
    tag = "Command",
    operation_id = "Command.mapCommands",
    description = "Map scalar command values through a scale and offset transform.",
    request_body = CommandMapCommandsRequest,
    responses((status = 200, description = "The command list with scalar values mapped", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_map_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.duplicateCommands",
    tag = "Command",
    operation_id = "Command.duplicateCommands",
    description = "Clone a command set several times, shifting each copy by an offset in milliseconds.",
    request_body = CommandDuplicateCommandsRequest,
    responses((status = 200, description = "The command list with duplicated copies appended", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_duplicate_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.alignCommands",
    tag = "Command",
    operation_id = "Command.alignCommands",
    description = "Snap command times to a beat grid and quantize scalar values to a step.",
    request_body = CommandAlignCommandsRequest,
    responses((status = 200, description = "The command list aligned to the beat grid and value step", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_align_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.quantizeCommands",
    tag = "Command",
    operation_id = "Command.quantizeCommands",
    description = "Round command times and scalar values to the requested steps.",
    request_body = CommandQuantizeCommandsRequest,
    responses((status = 200, description = "The command list quantized in time and value", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_quantize_commands() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.setEasing",
    tag = "Command",
    operation_id = "Command.setEasing",
    description = "Set the easing function on every command in the set.",
    request_body = CommandSetEasingRequest,
    responses((status = 200, description = "The command list with the easing updated", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_set_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.applyEasing",
    tag = "Command",
    operation_id = "Command.applyEasing",
    description = "Re-ease command spans using the requested easing function.",
    request_body = CommandApplyEasingRequest,
    responses((status = 200, description = "The command list re-eased across the requested spans", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_apply_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Command.applyBezier",
    tag = "Command",
    operation_id = "Command.applyBezier",
    description = "Re-ease command spans using a cubic-bezier control curve.",
    request_body = CommandApplyBezierRequest,
    responses((status = 200, description = "The command list re-eased with the cubic-bezier curve", body = CommandListResult))
)]
#[allow(dead_code)]
pub(crate) fn command_apply_bezier() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.getOriginVector",
    tag = "Origin",
    operation_id = "Origin.getOriginVector",
    description = "Return an anchor origin's offset vector for an image size.",
    request_body = OriginGetOriginVectorRequest,
    responses((status = 200, description = "The anchor offset vector for the origin", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn origin_get_origin_vector() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.resolveAnchor",
    tag = "Origin",
    operation_id = "Origin.resolveAnchor",
    description = "Resolve a 2D anchor point relative to an image size and origin.",
    request_body = OriginResolveAnchorRequest,
    responses((status = 200, description = "The resolved 2D anchor point", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn origin_resolve_anchor() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.resolveAnchor3d",
    tag = "Origin",
    operation_id = "Origin.resolveAnchor3d",
    description = "Resolve a 3D anchor point relative to an image size and origin.",
    request_body = OriginResolveAnchor3dRequest,
    responses((status = 200, description = "The resolved 3D anchor point", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn origin_resolve_anchor3d() {}

#[utoipa::path(
    post,
    path = "/bridge/Origin.inScreenBounds",
    tag = "Origin",
    operation_id = "Origin.inScreenBounds",
    description = "Check whether a rotated sprite's bounds intersect the screen.",
    request_body = OriginInScreenBoundsRequest,
    responses((status = 200, description = "Whether the sampled sprite bounds intersect the screen", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn origin_in_screen_bounds() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.stretchEasing",
    tag = "Easing",
    operation_id = "Easing.stretchEasing",
    description = "Evaluate an easing over a subrange by remapping normalized time before applying it.",
    request_body = EasingStretchEasingRequest,
    responses((status = 200, description = "The eased value over the remapped subrange", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_stretch_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.amplifyEasing",
    tag = "Easing",
    operation_id = "Easing.amplifyEasing",
    description = "Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.",
    request_body = EasingAmplifyEasingRequest,
    responses((status = 200, description = "The amplified easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_amplify_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.reverseEasing",
    tag = "Easing",
    operation_id = "Easing.reverseEasing",
    description = "Time-reverse an easing function while keeping the endpoints fixed.",
    request_body = EasingReverseEasingRequest,
    responses((status = 200, description = "The time-reversed easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_reverse_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.mirrorEasing",
    tag = "Easing",
    operation_id = "Easing.mirrorEasing",
    description = "Mirror an easing about t = 0.5 while keeping the endpoints fixed.",
    request_body = EasingMirrorEasingRequest,
    responses((status = 200, description = "The mirrored easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_mirror_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.pingPongEasing",
    tag = "Easing",
    operation_id = "Easing.pingPongEasing",
    description = "Run an easing forward over the first half and backward over the second.",
    request_body = EasingPingPongEasingRequest,
    responses((status = 200, description = "The ping-ponged easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_ping_pong_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.repeatEasing",
    tag = "Easing",
    operation_id = "Easing.repeatEasing",
    description = "Tile an easing function a number of times across normalized time.",
    request_body = EasingRepeatEasingRequest,
    responses((status = 200, description = "The repeated easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_repeat_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.composeEasing",
    tag = "Easing",
    operation_id = "Easing.composeEasing",
    description = "Compose two easing functions as outer(inner(t)).",
    request_body = EasingComposeEasingRequest,
    responses((status = 200, description = "The composed easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_compose_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.blendEasing",
    tag = "Easing",
    operation_id = "Easing.blendEasing",
    description = "Blend the outputs of two easing functions by an amount in 0..1.",
    request_body = EasingBlendEasingRequest,
    responses((status = 200, description = "The blended easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_blend_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.bezierValue",
    tag = "Easing",
    operation_id = "Easing.bezierValue",
    description = "Evaluate a cubic-bezier easing curve at normalized time t.",
    request_body = EasingBezierValueRequest,
    responses((status = 200, description = "The cubic-bezier easing value at `t`", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_bezier_value() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.amplifyBezier",
    tag = "Easing",
    operation_id = "Easing.amplifyBezier",
    description = "Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.",
    request_body = EasingAmplifyBezierRequest,
    responses((status = 200, description = "The amplified cubic-bezier easing value at `t`", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_amplify_bezier() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.sampleEasing",
    tag = "Easing",
    operation_id = "Easing.sampleEasing",
    description = "Sample a named easing function into a list of evenly spaced values.",
    request_body = EasingSampleEasingRequest,
    responses((status = 200, description = "The evenly spaced easing samples", body = NumberListResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_sample_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.sampleBezier",
    tag = "Easing",
    operation_id = "Easing.sampleBezier",
    description = "Sample a cubic-bezier easing curve into a list of values.",
    request_body = EasingSampleBezierRequest,
    responses((status = 200, description = "The evenly spaced cubic-bezier samples", body = NumberListResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_sample_bezier() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.staggerEasing",
    tag = "Easing",
    operation_id = "Easing.staggerEasing",
    description = "Return the stagger offset for an element index and step.",
    request_body = EasingStaggerEasingRequest,
    responses((status = 200, description = "The stagger offset in milliseconds", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_stagger_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.remapEasing",
    tag = "Easing",
    operation_id = "Easing.remapEasing",
    description = "Evaluate a piecewise easing remap defined by segments.",
    request_body = EasingRemapEasingRequest,
    responses((status = 200, description = "The remapped easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_remap_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Camera3d.toScreenSpace",
    tag = "Camera3d",
    operation_id = "Camera3d.toScreenSpace",
    description = "Project a 3D point through the camera into screen-space x, y, depth and w.",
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
    description = "Linearize a normalized device depth value through the camera's clip planes.",
    request_body = Camera3dLinearizeZRequest,
    responses((status = 200, description = "The linearized depth", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn camera3d_linearize_z() {}

// -- world / scene ownership / camera selection / timeline context ----------

#[utoipa::path(
    post,
    path = "/bridge/World.addScene",
    tag = "World",
    operation_id = "World.addScene",
    description = "Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.",
    request_body = WorldAddSceneRequest,
    responses((status = 200, description = "The world with the scene added", body = World))
)]
#[allow(dead_code)]
pub(crate) fn world_add_scene() {}

#[utoipa::path(
    post,
    path = "/bridge/World.addCamera",
    tag = "World",
    operation_id = "World.addCamera",
    description = "Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.",
    request_body = WorldAddCameraRequest,
    responses((status = 200, description = "The world with the camera added", body = World))
)]
#[allow(dead_code)]
pub(crate) fn world_add_camera() {}

#[utoipa::path(
    post,
    path = "/bridge/World.addTimeline",
    tag = "World",
    operation_id = "World.addTimeline",
    description = "Add a timeline context to a world; timelines may only belong to worlds and scenes.",
    request_body = WorldAddTimelineRequest,
    responses((status = 200, description = "The world with the timeline added", body = World))
)]
#[allow(dead_code)]
pub(crate) fn world_add_timeline() {}

#[utoipa::path(
    post,
    path = "/bridge/World.activeCamera",
    tag = "World",
    operation_id = "World.activeCamera",
    description = "Select the active world camera: the active-command camera with the largest index.",
    request_body = WorldTimeRequest,
    responses((status = 200, description = "The active world camera selection", body = ActiveItemResult))
)]
#[allow(dead_code)]
pub(crate) fn world_active_camera() {}

#[utoipa::path(
    post,
    path = "/bridge/World.activeScene",
    tag = "World",
    operation_id = "World.activeScene",
    description = "Select the active world scene: the active-command scene with the largest index.",
    request_body = WorldTimeRequest,
    responses((status = 200, description = "The active world scene selection", body = ActiveItemResult))
)]
#[allow(dead_code)]
pub(crate) fn world_active_scene() {}

#[utoipa::path(
    post,
    path = "/bridge/World.activeTimeline",
    tag = "World",
    operation_id = "World.activeTimeline",
    description = "Select the active world timeline: the active-command timeline with the largest index.",
    request_body = WorldTimeRequest,
    responses((status = 200, description = "The active world timeline selection", body = ActiveItemResult))
)]
#[allow(dead_code)]
pub(crate) fn world_active_timeline() {}

#[utoipa::path(
    post,
    path = "/bridge/World.space",
    tag = "World",
    operation_id = "World.space",
    description = "Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.",
    request_body = WorldRequest,
    responses((status = 200, description = "The resolved world space", body = WorldSpaceResult))
)]
#[allow(dead_code)]
pub(crate) fn world_space() {}

#[utoipa::path(
    post,
    path = "/bridge/World.lodAt",
    tag = "World",
    operation_id = "World.lodAt",
    description = "Select the world-space LOD level for a distance in world units.",
    request_body = WorldDistanceRequest,
    responses((status = 200, description = "The selected LOD level and detail scale", body = LodSampleResult))
)]
#[allow(dead_code)]
pub(crate) fn world_lod_at() {}

#[utoipa::path(
    post,
    path = "/bridge/World.dofAt",
    tag = "World",
    operation_id = "World.dofAt",
    description = "Sample world-space depth-of-field opacity and blur for a camera distance.",
    request_body = WorldDistanceRequest,
    responses((status = 200, description = "The world-space DOF sample", body = WorldDofResult))
)]
#[allow(dead_code)]
pub(crate) fn world_dof_at() {}

#[utoipa::path(
    post,
    path = "/bridge/World.timeRange",
    tag = "World",
    operation_id = "World.timeRange",
    description = "Return the keyframed time span across a world's scenes, cameras, timelines and world elements.",
    request_body = WorldRequest,
    responses((status = 200, description = "The world's keyframed span", body = TimeRangeResult))
)]
#[allow(dead_code)]
pub(crate) fn world_time_range() {}

#[utoipa::path(
    post,
    path = "/bridge/World.generate",
    tag = "World",
    operation_id = "World.generate",
    description = "Bake a world's active scene or world elements through its active camera and world space into a storyboard model.",
    request_body = WorldGenerateRequest,
    responses((status = 200, description = "The baked storyboard model", body = Storyboard))
)]
#[allow(dead_code)]
pub(crate) fn world_generate() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene2d.addTimeline",
    tag = "Scene2d",
    operation_id = "Scene2d.addTimeline",
    description = "Add a timeline context to a 2D scene and return the updated scene.",
    request_body = Scene2dAddTimelineRequest,
    responses((status = 200, description = "The scene with the timeline added", body = Scene2d))
)]
#[allow(dead_code)]
pub(crate) fn scene2d_add_timeline() {}

#[utoipa::path(
    post,
    path = "/bridge/Scene3d.addTimeline",
    tag = "Scene3d",
    operation_id = "Scene3d.addTimeline",
    description = "Add a timeline context to a 3D scene and return the updated scene.",
    request_body = Scene3dAddTimelineRequest,
    responses((status = 200, description = "The scene with the timeline added", body = Scene3d))
)]
#[allow(dead_code)]
pub(crate) fn scene3d_add_timeline() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.create",
    tag = "TimelineContext",
    operation_id = "TimelineContext.create",
    description = "Create an empty timeline context that can host scenes, mapsets and difficulties.",
    request_body = TimelineContextCreateRequest,
    responses((status = 200, description = "The new timeline context", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_create() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.addScene",
    tag = "TimelineContext",
    operation_id = "TimelineContext.addScene",
    description = "Add a scene to a timeline context; scenes may belong to worlds and timelines.",
    request_body = TimelineContextAddSceneRequest,
    responses((status = 200, description = "The timeline with the scene added", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_add_scene() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.assignMapset",
    tag = "TimelineContext",
    operation_id = "TimelineContext.assignMapset",
    description = "Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.",
    request_body = TimelineContextAssignMapsetRequest,
    responses((status = 200, description = "The timeline with the mapset assigned", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_assign_mapset() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.assignDifficulty",
    tag = "TimelineContext",
    operation_id = "TimelineContext.assignDifficulty",
    description = "Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.",
    request_body = TimelineContextAssignDifficultyRequest,
    responses((status = 200, description = "The timeline with the difficulty assigned", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_assign_difficulty() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.selectMapset",
    tag = "TimelineContext",
    operation_id = "TimelineContext.selectMapset",
    description = "Switch a timeline's active mapset by name.",
    request_body = TimelineContextSelectMapsetRequest,
    responses((status = 200, description = "The timeline with the mapset selected", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_select_mapset() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.selectDifficulty",
    tag = "TimelineContext",
    operation_id = "TimelineContext.selectDifficulty",
    description = "Switch a timeline's active .osu difficulty by name.",
    request_body = TimelineContextSelectDifficultyRequest,
    responses((status = 200, description = "The timeline with the difficulty selected", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_select_difficulty() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.activeBeatmap",
    tag = "TimelineContext",
    operation_id = "TimelineContext.activeBeatmap",
    description = "Return the active .osu beatmap selected by a timeline's mapset and difficulty context.",
    request_body = TimelineContextRequest,
    responses((status = 200, description = "The active beatmap selected by the timeline context", body = OptionalBeatmapResult))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_active_beatmap() {}

#[utoipa::path(
    post,
    path = "/bridge/TimelineContext.contextInfo",
    tag = "TimelineContext",
    operation_id = "TimelineContext.contextInfo",
    description = "Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.",
    request_body = TimelineContextTimeRequest,
    responses((status = 200, description = "The timeline context information", body = TimelineContextInfo))
)]
#[allow(dead_code)]
pub(crate) fn timeline_context_context_info() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.world",
    tag = "Generator",
    operation_id = "Generator.world",
    description = "Return the runtime's single world, or null when no world has been created yet.",
    responses((status = 200, description = "The runtime's world, or null", body = OptionalWorldResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_world() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.scenes",
    tag = "Generator",
    operation_id = "Generator.scenes",
    description = "Return the scenes created in the runtime and their count.",
    responses((status = 200, description = "The runtime's scenes and count", body = SceneListResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_scenes() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createTimeline",
    tag = "Generator",
    operation_id = "Generator.createTimeline",
    description = "Create a timeline context and append it to the runtime's world when one exists.",
    request_body = GeneratorTimelineCreateRequest,
    responses((status = 200, description = "The new timeline context", body = TimelineContext))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_timeline() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.selectTimeline",
    tag = "Generator",
    operation_id = "Generator.selectTimeline",
    description = "Select the active timeline context by index or name for generator context queries.",
    request_body = GeneratorTimelineSelectRequest,
    responses((status = 200, description = "Whether a matching timeline was selected", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_select_timeline() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.activeTimeline",
    tag = "Generator",
    operation_id = "Generator.activeTimeline",
    description = "Select the active timeline at a time: the active-command timeline with the largest index.",
    request_body = GeneratorTimelineInfoRequest,
    responses((status = 200, description = "The active timeline selection", body = ActiveItemResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_active_timeline() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.assignMapset",
    tag = "Generator",
    operation_id = "Generator.assignMapset",
    description = "Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.",
    request_body = GeneratorAssignMapsetRequest,
    responses((status = 200, description = "The updated timeline context information", body = TimelineContextInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_assign_mapset() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.assignDifficulty",
    tag = "Generator",
    operation_id = "Generator.assignDifficulty",
    description = "Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.",
    request_body = GeneratorAssignDifficultyRequest,
    responses((status = 200, description = "The updated timeline context information", body = TimelineContextInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_assign_difficulty() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.selectMapset",
    tag = "Generator",
    operation_id = "Generator.selectMapset",
    description = "Switch the active mapset of a runtime timeline context by name.",
    request_body = GeneratorSelectMapsetRequest,
    responses((status = 200, description = "Whether the mapset was selected", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_select_mapset() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.selectDifficulty",
    tag = "Generator",
    operation_id = "Generator.selectDifficulty",
    description = "Switch the active .osu difficulty of a runtime timeline context by name.",
    request_body = GeneratorSelectDifficultyRequest,
    responses((status = 200, description = "Whether the difficulty was selected", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_select_difficulty() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.activeContext",
    tag = "Generator",
    operation_id = "Generator.activeContext",
    description = "Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.",
    request_body = GeneratorTimelineInfoRequest,
    responses((status = 200, description = "The active timeline context information", body = TimelineContextInfo))
)]
#[allow(dead_code)]
pub(crate) fn generator_active_context() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.bpmAt",
    tag = "Generator",
    operation_id = "Generator.bpmAt",
    description = "Return the active beatmap's BPM at a time, preferring the active timeline difficulty.",
    request_body = TimeRequest,
    responses((status = 200, description = "The active beatmap BPM at the queried time", body = BeatmapBpmResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_bpm_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.beatDurationAt",
    tag = "Generator",
    operation_id = "Generator.beatDurationAt",
    description = "Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.",
    request_body = TimeRequest,
    responses((status = 200, description = "The active beatmap beat duration at the queried time", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_beat_duration_at() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createAudio",
    tag = "Generator",
    operation_id = "Generator.createAudio",
    description = "Create an audio client bound to this generator's runtime.",
    responses((status = 200, description = "The audio client is ready", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_audio() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.environment",
    tag = "IO",
    operation_id = "IO.environment",
    description = "Detect the host environment the filesystem bridge is running in.",
    responses((status = 200, description = "The detected host environment name", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_environment() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.installGlobalHost",
    tag = "IO",
    operation_id = "IO.installGlobalHost",
    description = "Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.",
    responses((status = 200, description = "The detected host environment name", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_install_global_host() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.read",
    tag = "IO",
    operation_id = "IO.read",
    description = "Read a file into a byte array.",
    request_body = PathRequest,
    responses((status = 200, description = "The file's bytes", body = IoReadResult))
)]
#[allow(dead_code)]
pub(crate) fn io_read() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.readString",
    tag = "IO",
    operation_id = "IO.readString",
    description = "Read a file into a UTF-8 string.",
    request_body = PathRequest,
    responses((status = 200, description = "The file's UTF-8 text", body = StringResult))
)]
#[allow(dead_code)]
pub(crate) fn io_read_string() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.write",
    tag = "IO",
    operation_id = "IO.write",
    description = "Write bytes to a file and return whether the content was written, the written content and resolved path.",
    request_body = IoWriteRequest,
    responses((status = 200, description = "The written bytes, resolved file path and persisted flag", body = IoWriteResult))
)]
#[allow(dead_code)]
pub(crate) fn io_write() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.writeString",
    tag = "IO",
    operation_id = "IO.writeString",
    description = "Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.",
    request_body = IoWriteTextRequest,
    responses((status = 200, description = "The written text, resolved file path and persisted flag", body = IoWriteTextResult))
)]
#[allow(dead_code)]
pub(crate) fn io_write_string() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.exists",
    tag = "IO",
    operation_id = "IO.exists",
    description = "Whether a path exists.",
    request_body = PathRequest,
    responses((status = 200, description = "Whether the path exists", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn io_exists() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.isFile",
    tag = "IO",
    operation_id = "IO.isFile",
    description = "Whether a path is a regular file.",
    request_body = PathRequest,
    responses((status = 200, description = "Whether the path is a file", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn io_is_file() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.isDir",
    tag = "IO",
    operation_id = "IO.isDir",
    description = "Whether a path is a directory.",
    request_body = PathRequest,
    responses((status = 200, description = "Whether the path is a directory", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn io_is_dir() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.fileSize",
    tag = "IO",
    operation_id = "IO.fileSize",
    description = "Return the size of a file in bytes.",
    request_body = PathRequest,
    responses((status = 200, description = "The file size in bytes", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn io_file_size() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.list",
    tag = "IO",
    operation_id = "IO.list",
    description = "List a directory's entry names, sorted.",
    request_body = PathRequest,
    responses((status = 200, description = "The sorted directory entry names", body = IoListResult))
)]
#[allow(dead_code)]
pub(crate) fn io_list() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.createDirAll",
    tag = "IO",
    operation_id = "IO.createDirAll",
    description = "Create a directory and any missing parents.",
    request_body = PathRequest,
    responses((status = 200, description = "The directory was created", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_create_dir_all() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.copy",
    tag = "IO",
    operation_id = "IO.copy",
    description = "Copy a file from one path to another.",
    request_body = IoTransferRequest,
    responses((status = 200, description = "The file was copied", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_copy() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.rename",
    tag = "IO",
    operation_id = "IO.rename",
    description = "Rename or move a file from one path to another.",
    request_body = IoTransferRequest,
    responses((status = 200, description = "The file was renamed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_rename() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.removeFile",
    tag = "IO",
    operation_id = "IO.removeFile",
    description = "Remove a file.",
    request_body = PathRequest,
    responses((status = 200, description = "The file was removed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_remove_file() {}

#[utoipa::path(
    post,
    path = "/bridge/IO.removeDirAll",
    tag = "IO",
    operation_id = "IO.removeDirAll",
    description = "Remove a directory and everything inside it.",
    request_body = PathRequest,
    responses((status = 200, description = "The directory was removed", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn io_remove_dir_all() {}

#[utoipa::path(
    post,
    path = "/runtime/Sprite.configure",
    tag = "Sprite",
    operation_id = "Sprite.configure",
    description = "Set the sprite's static configuration (name, export flags and After Effects-style in/out points) and return its information. Output clips the commands to the in/out points like a texture switch: commands crossing a point are split there and the state at the in point is held.",
    request_body = SpriteConfigureRequest,
    responses((status = 200, description = "The configured sprite information", body = SpriteInfo))
)]
#[allow(dead_code)]
pub(crate) fn sprite_configure() {}

#[utoipa::path(
    post,
    path = "/runtime/Animation.configure",
    tag = "Animation",
    operation_id = "Animation.configure",
    description = "Set the animation's static configuration (name, export flags and After Effects-style in/out points) and return its information.",
    request_body = SpriteConfigureRequest,
    responses((status = 200, description = "The configured animation information", body = AnimationInfo))
)]
#[allow(dead_code)]
pub(crate) fn animation_configure() {}

#[utoipa::path(
    post,
    path = "/runtime/Sample.configure",
    tag = "Sample",
    operation_id = "Sample.configure",
    description = "Set the sample's static configuration (export flag and in/out points; a sample playing outside them is dropped from output) and return its information.",
    request_body = SampleConfigureRequest,
    responses((status = 200, description = "The configured sample information", body = SampleInfo))
)]
#[allow(dead_code)]
pub(crate) fn sample_configure() {}

#[utoipa::path(
    post,
    path = "/runtime/Layer.configure",
    tag = "Layer",
    operation_id = "Layer.configure",
    description = "Set the layer's or group's static configuration: reverse depth and in/out points applied to every sprite and sample in it (intersected with their own).",
    request_body = LayerConfigureRequest,
    responses((status = 200, description = "The layer configuration was updated", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn layer_configure() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSampling",
    tag = "Generator",
    operation_id = "Generator.createSampling",
    description = "Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.",
    request_body = SamplingRequest,
    responses((status = 200, description = "The command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.applyGenerate",
    tag = "Generator",
    operation_id = "Generator.applyGenerate",
    description = "Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.",
    request_body = GeneratorGenerateRequest,
    responses((status = 200, description = "The post-process was applied", body = OkResult))
)]
#[allow(dead_code)]
pub(crate) fn generator_apply_generate() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSampling",
    tag = "Generator",
    operation_id = "Generator.configureSampling",
    description = "Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.",
    request_body = SamplingRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.sampling",
    tag = "Generator",
    operation_id = "Generator.sampling",
    description = "Return the generator's configured command sampling.",
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_sampling() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingMove",
    tag = "Generator",
    operation_id = "Generator.createSamplingMove",
    description = "Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingMoveRequest,
    responses((status = 200, description = "The `move` sampling", body = MoveSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_move() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingMove",
    tag = "Generator",
    operation_id = "Generator.configureSamplingMove",
    description = "Set the generator's sampling of generated `move` commands. Returns the configured command sampling.",
    request_body = SamplingMoveRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_move() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingMoveX",
    tag = "Generator",
    operation_id = "Generator.createSamplingMoveX",
    description = "Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingMoveXRequest,
    responses((status = 200, description = "The `moveX` sampling", body = MoveXSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_move_x() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingMoveX",
    tag = "Generator",
    operation_id = "Generator.configureSamplingMoveX",
    description = "Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.",
    request_body = SamplingMoveXRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_move_x() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingMoveY",
    tag = "Generator",
    operation_id = "Generator.createSamplingMoveY",
    description = "Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingMoveYRequest,
    responses((status = 200, description = "The `moveY` sampling", body = MoveYSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_move_y() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingMoveY",
    tag = "Generator",
    operation_id = "Generator.configureSamplingMoveY",
    description = "Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.",
    request_body = SamplingMoveYRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_move_y() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingScale",
    tag = "Generator",
    operation_id = "Generator.createSamplingScale",
    description = "Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingScaleRequest,
    responses((status = 200, description = "The `scale` sampling", body = ScaleSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_scale() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingScale",
    tag = "Generator",
    operation_id = "Generator.configureSamplingScale",
    description = "Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.",
    request_body = SamplingScaleRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_scale() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingScaleVec",
    tag = "Generator",
    operation_id = "Generator.createSamplingScaleVec",
    description = "Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingScaleVecRequest,
    responses((status = 200, description = "The `scaleVec` sampling", body = ScaleVecSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_scale_vec() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingScaleVec",
    tag = "Generator",
    operation_id = "Generator.configureSamplingScaleVec",
    description = "Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.",
    request_body = SamplingScaleVecRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_scale_vec() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingRotate",
    tag = "Generator",
    operation_id = "Generator.createSamplingRotate",
    description = "Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingRotateRequest,
    responses((status = 200, description = "The `rotate` sampling", body = RotateSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_rotate() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingRotate",
    tag = "Generator",
    operation_id = "Generator.configureSamplingRotate",
    description = "Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.",
    request_body = SamplingRotateRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_rotate() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingFade",
    tag = "Generator",
    operation_id = "Generator.createSamplingFade",
    description = "Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingFadeRequest,
    responses((status = 200, description = "The `fade` sampling", body = FadeSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_fade() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingFade",
    tag = "Generator",
    operation_id = "Generator.configureSamplingFade",
    description = "Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.",
    request_body = SamplingFadeRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_fade() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createSamplingColor",
    tag = "Generator",
    operation_id = "Generator.createSamplingColor",
    description = "Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.",
    request_body = SamplingColorRequest,
    responses((status = 200, description = "The `color` sampling", body = ColorSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_sampling_color() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.configureSamplingColor",
    tag = "Generator",
    operation_id = "Generator.configureSamplingColor",
    description = "Set the generator's sampling of generated `color` commands. Returns the configured command sampling.",
    request_body = SamplingColorRequest,
    responses((status = 200, description = "The configured command sampling", body = CommandSampling))
)]
#[allow(dead_code)]
pub(crate) fn generator_configure_sampling_color() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createGenerateOptions",
    tag = "Generator",
    operation_id = "Generator.createGenerateOptions",
    description = "Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.",
    request_body = GenerateOptionsCreateRequest,
    responses((status = 200, description = "The generate options", body = GenerateOptions))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_generate_options() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createCommandOffset",
    tag = "Generator",
    operation_id = "Generator.createCommandOffset",
    description = "Create a time offset for generated commands (every command, or the listed kinds).",
    request_body = CommandOffsetCreateRequest,
    responses((status = 200, description = "The command offset", body = CommandOffset))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_command_offset() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createCommandLoop",
    tag = "Generator",
    operation_id = "Generator.createCommandLoop",
    description = "Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.",
    request_body = CommandLoopCreateRequest,
    responses((status = 200, description = "The command loop", body = CommandLoop))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_command_loop() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createGenerateFilter",
    tag = "Generator",
    operation_id = "Generator.createGenerateFilter",
    description = "Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.",
    request_body = GenerateFilterCreateRequest,
    responses((status = 200, description = "The generate filter", body = GenerateFilter))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_generate_filter() {}

#[utoipa::path(
    post,
    path = "/runtime/Generator.createEasingIntensity",
    tag = "Generator",
    operation_id = "Generator.createEasingIntensity",
    description = "Create an easing intensity for generated commands (every command, or the listed kinds).",
    request_body = EasingIntensityCreateRequest,
    responses((status = 200, description = "The easing intensity", body = EasingIntensity))
)]
#[allow(dead_code)]
pub(crate) fn generator_create_easing_intensity() {}
