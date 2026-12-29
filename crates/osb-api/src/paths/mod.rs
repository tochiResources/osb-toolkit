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
use crate::gameplay::*;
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
    IoBlob, IoBuffer, IoCreateTempDirRequest, IoListEntriesRequest, IoListEntriesResult,
    IoListResult, IoPickResult, IoPickerRequest, IoReadResult, IoReadStreamChunkRequest,
    IoSetModifiedRequest, IoStat, IoStreamChunk, IoStreamHandle, IoStreamIdRequest,
    IoTempPathRequest, IoTransferRequest, IoWriteBlobRequest, IoWriteBufferRequest, IoWriteRequest,
    IoWriteResult, IoWriteStreamChunkRequest, IoWriteTextRequest, IoWriteTextResult,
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
    EncodeVideoRequest, ExtractAudioRequest, ExtractFramesRequest, FrameResult,
    MediaGpuAdaptersResult, MediaInfo, MediaInfoRequest, MediaSetToolsRequest, MediaTools,
    ResolvedMediaTools, StoryboardVideoRequest,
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
    GroupTimeRequest, HandleRequest, ImportOsbRequest, LayerConfigureRequest, LayerHandleRequest,
    LayerObjectRequest, ParseStoryboardRequest, RandomIntRequest, RandomRequest, RandomSeedRequest,
    SampleConfigureRequest, SampleExcludeRequest, SampleHandleRequest, SampleWriteOsbRequest,
    SimplifyRequest, SpriteBoundsRequest, SpriteClearCommandsRequest, SpriteClearRequest,
    SpriteConfigureRequest, SpriteExcludeRequest, SpriteInitialStateRequest, SpriteNameRequest,
    SpriteSwitchTextureRequest, SpriteTimeRequest, SpriteWriteOsbRequest, StartLoopGroupRequest,
    StartTriggerGroupRequest, TextRequest, TimeRequest,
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
use crate::sqlite::{
    SqliteBatchRequest, SqliteDefaults, SqliteExecuteResult, SqliteHandleRequest,
    SqliteHandleResult, SqliteMigrateRequest, SqliteMigrateResult, SqliteMountRequest,
    SqliteOpenRequest, SqliteQueryResult, SqliteSetDefaultsRequest, SqliteStatementRequest,
    SqliteUserVersionRequest,
};
use crate::storyboard::{SpriteCommandStats, SpriteCommandsResult, Storyboard, StoryboardCommand};
use crate::storyboarding2d::{Camera2d, Node2d, Scene2d};
use crate::storyboarding3d::{Camera3d, Node3d, Scene3d};
use crate::text::*;
use crate::world::{
    ActiveItemResult, GeneratorAssignDifficultyRequest, GeneratorAssignMapsetRequest,
    GeneratorSelectDifficultyRequest, GeneratorSelectMapsetRequest, GeneratorTimelineCreateRequest,
    GeneratorTimelineInfoRequest, GeneratorTimelineSelectRequest, OptionalBeatmapResult,
    OptionalWorldResult, Scene2dAddTimelineRequest, Scene3dAddTimelineRequest, SceneListResult,
    TimelineContext, TimelineContextAddSceneRequest, TimelineContextAssignDifficultyRequest,
    TimelineContextAssignMapsetRequest, TimelineContextCreateRequest, TimelineContextInfo,
    TimelineContextRequest, TimelineContextSelectDifficultyRequest,
    TimelineContextSelectMapsetRequest, TimelineContextTimeRequest, World, WorldAddCameraRequest,
    WorldAddSceneRequest, WorldAddTimelineRequest, WorldCreateRequest, WorldGenerateRequest,
    WorldRequest, WorldSpaceResult, WorldTimeRequest,
};
use crate::OszManifest;

mod scene;
pub(crate) use scene::*;
mod command;
pub(crate) use command::*;
mod mapset;
pub(crate) use mapset::*;
mod project;
pub(crate) use project::*;
mod io;
pub(crate) use io::*;
mod sqlite;
pub(crate) use sqlite::*;
mod interop;
pub(crate) use interop::*;
mod image;
pub(crate) use image::*;
mod generator;
pub(crate) use generator::*;
mod generator_context;
pub(crate) use generator_context::*;
mod group;
pub(crate) use group::*;
mod sprite;
pub(crate) use sprite::*;
mod easing;
pub(crate) use easing::*;
mod generate_options;
pub(crate) use generate_options::*;
mod math;
pub(crate) use math::*;
mod vector;
pub(crate) use vector::*;
mod matrix;
pub(crate) use matrix::*;
mod color;
pub(crate) use color::*;
mod keyframe;
pub(crate) use keyframe::*;
mod timeline;
pub(crate) use timeline::*;
