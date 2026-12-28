//! The typed wire contract for the osbTK native bridge, and the OpenAPI schema
//! generated from it ().
//!
//! Rust is the source of truth: these types mirror the `osb-runtime` public API
//! and carry the doc comments that become OpenAPI `description`s, which the
//! per-language SDK models (C#, C++, Python, TypeScript) are generated from.

pub mod after_effects;
pub mod assets;
pub mod binary;
pub mod command_factory;
pub mod conventions;
pub mod curve;
pub mod diagnostics;
pub mod effect;
pub mod effect_factories;
pub mod enums;
pub mod gameplay;
pub mod helper;
pub mod image;
pub mod image_gen;
pub mod import_plan;
pub mod io;
pub mod layers;
pub mod mapset;
pub mod mask;
pub mod math;
pub mod math_ops;
pub mod media;
pub mod media_options;
pub mod model;
pub mod object3d;
pub mod optimize;
pub mod project;
pub mod request;
pub mod response;
pub mod runtime_classes;
pub mod runtime_objects;
pub mod runtime_paths;
pub mod sampling;
pub mod scene_convert;
pub mod scene_ops;
pub mod scriptgen;
pub mod sqlite;
pub mod storyboard;
pub mod storyboarding2d;
pub mod storyboarding3d;
pub mod text;
pub mod world;

mod doc;
mod paths;

pub use command_factory::*;
pub use curve::{
    ArcRequest, BooleanOperation, BooleanRequest, ContourListResult, CurveKind, CurveSpec,
    EllipseRequest, FitRequest, FitResult, LineIntersectRequest, OptionalPointResult,
    StrokeRequest,
};
pub use diagnostics::{Diagnostic, DiagnosticCode, DiagnosticReport, DiagnosticSeverity};
pub use doc::{openapi, openapi_json, OsbTKApi};
pub use effect::*;
pub use effect_factories::*;
pub use enums::{
    AudioCodec, ChannelAxis, ColorApplyOp, ColorName, ColorSpace, CommandRequestKind,
    CubicBezierEasing, Easing, EasingValue, FilesystemContext, FlattenMode, HitObjectKind,
    OsbEasing, OsbLayer, OsbLoopType, OsbOrigin, ParameterType, PixelFormat, SliderCurveType,
    VideoCodec, VideoPreset,
};
pub use gameplay::*;
pub use helper::*;
pub use image::{
    ImageBevel, ImageColor, ImageCrop, ImageDropShadow, ImageGlow, ImageGradientMap, ImageInfo,
    ImageOptions, ImageOutline, ImagePattern, ImagePatternKind, ImageProcessRequest, PathRequest,
};
pub use image_gen::{
    AtlasFrame, AtlasRequest, AtlasResult, FillRule, GradientFill, GradientKind, GradientStop,
    LineCap, LineJoin, LinearGradient, PatternFill, RenderShapesRequest, RgbaColor, Shape,
    ShapeKind, ShapePatternKind, StrokeTaper,
};
pub use import_plan::{AeProjectionMode, ProcessingBackend};
pub use io::{
    IoBlob, IoBuffer, IoCreateTempDirRequest, IoEntry, IoListEntriesRequest, IoListEntriesResult,
    IoListResult, IoPickResult, IoPickerFilter, IoPickerRequest, IoReadResult,
    IoReadStreamChunkRequest, IoSetModifiedRequest, IoStat, IoStreamChunk, IoStreamHandle,
    IoStreamIdRequest, IoTempPathRequest, IoTransferRequest, IoWriteBlobRequest,
    IoWriteBufferRequest, IoWriteRequest, IoWriteResult, IoWriteStreamChunkRequest,
    IoWriteTextRequest, IoWriteTextResult,
};
pub use layers::*;
pub use mapset::{
    Beatmap, BeatmapBreak, BeatmapHitsoundRequest, ControlPoint, ExportOsuRequest, ExportOsuResult,
    HitObject, HitSample, HitsoundEvent, HitsoundSample, HitsoundsResult, OszExportRequest,
    OszImportRequest, SampleSet, SliderData, SliderSegment,
};
pub use math::{Box2, Color4, Matrix4, Quaternion, Vector2, Vector3, Vector4};
pub use math_ops::*;
pub use media::{
    EncodeVideoRequest, ExportSegment, ExportedSegment, ExtractAudioRequest, ExtractFramesRequest,
    FrameImageFormat, FrameResult, MediaGpuAdapter, MediaGpuAdaptersResult, MediaInfo,
    MediaInfoRequest, MediaSetToolsRequest, MediaTools, ReplayMode, ResolvedMediaTools,
    StoryboardVideoRequest,
};
pub use media_options::{GameplayElementToggles, GameplayOptions};
pub use model::{
    AnimationInfo, AnimationMeta, AnimationState, Handle, LayerHandle, SampleHandle, SampleInfo,
    SamplesResult, SpriteInfo, SpriteState, SpritesResult,
};
pub use object3d::{
    AutoFlipSettings, AxisAnchor, BillboardKind, Camera3dState, GeneratedSpriteOutput, Glyph,
    GlyphAtlas, LegacyAxis, LoopDetectRequest, LoopDetectResult, LoopDetectionOutput, LoopSample,
    ObjParseOptions, OrientationResolveRequest, ParseBytesRequest, ParseObjRequest,
    ParsedMeshResult, PlacedGlyphOutput, ProjectionContext, ResolvedSpriteOutput,
    SpriteGenerateRequest, SpriteManifestResult, SpriteOrientation, SpriteProjection,
    SubSpriteOutput, SubdivisionRequest, SubdivisionResult, TextLayoutRequest, TextLayoutResult,
    TextOptions, UpAxis,
};
pub use optimize::{
    ExportOsbRequest, ExportSettings, ExportStoryboardRequest, InjectOsuEventsRequest,
    KeyframeSampling, KeyframesResult, OptimizeOptions, OptimizeOsuRequest, OptimizeOsuResult,
    OptimizeOsuStats, OptimizeReduceCommandsRequest, OptimizeReduceCommandsResult,
    OptimizeReduceKeyframesRequest, OptimizeRequest, OptimizeResult,
    OptimizeSmoothKeyframesRequest, OptimizeStats, OptimizeStoryboardRequest,
};
pub use osb_runtime::mapset::OszManifest;
pub use request::{
    ApplyEasingRequest, CommandRequest, CreateAnimationRequest, CreateSampleRequest,
    CreateSpriteRequest, CurveDistanceRequest, CurveOffsetRequest, CurvePointRequest, CurveRequest,
    CurveSampleRequest, EasingValueRequest, FftFrequencyRequest, FftRequest,
    GeneratorContextRequest, GeneratorObjectRequest, GetFftRequest, GetOriginVectorRequest,
    GroupAddIndexRequest, GroupBoundsRequest, GroupChangePositionRequest,
    GroupClearCommandsRequest, GroupClearRequest, GroupCommandRequest, GroupInitialStateRequest,
    GroupRequest, GroupReverseDepthRequest, GroupTimeRequest, HandleRequest, ImportOsbRequest,
    InScreenBoundsRequest, LayerConfigureRequest, LayerHandleRequest, LayerObjectRequest,
    ParseStoryboardRequest, RandomIntRequest, RandomRequest, RandomSeedRequest,
    SampleConfigureRequest, SampleExcludeRequest, SampleHandleRequest, SampleWriteOsbRequest,
    Scene3dGenerateRequest, SimplifyRequest, SpriteBoundsRequest, SpriteClearCommandsRequest,
    SpriteClearRequest, SpriteConfigureRequest, SpriteExcludeRequest, SpriteInitialStateRequest,
    SpriteNameRequest, SpriteTimeRequest, SpriteWriteOsbRequest, StartLoopGroupRequest,
    StartTriggerGroupRequest, TextRequest, TimeRequest,
};
pub use response::{
    AudioDurationResult, BitmapInfo, BoolResult, EasingResult, EngineConfigureMemoryRequest,
    ErrorResult, FftResult, GroupDiscardResult, GroupFlushResult, GroupIndexesResult,
    ImportOsbResult, IntResult, LoadBeatmapResult, MemoryLimits, MemoryRelease, MemoryUsage,
    OkResult, ParseOsbResult, PointListResult, RandomResult, ScalarResult, SeedResult,
    SpriteCountResult, StringResult, VersionResult,
};
pub use runtime_classes::{
    BeatmapBpmResult, BeatmapCountResult, BeatmapHitObjectCountResult, BeatmapNameRequest,
    BeatmapTimeRequest, BeatmapValueRequest, BeatmapsResult, ControlPointBpmResult,
    ControlPointInheritedResult, ControlPointValueRequest, ControlPointsResult,
    DiagnoseBeatmapRequest, DiagnoseStoryboardRequest, DiagnosticsReportResult,
    DifficultyRangeRequest, FrameIndexResult, GeneratorContextInfo, HitObjectPositionRequest,
    HitObjectsResult, OptionalControlPointResult, TimingPointsResult, TimingTick,
    TimingTickRequest, TimingTickSpanRequest, TimingTicksResult,
};
pub use sampling::*;
pub use scene_convert::{
    convert_node2d_child, convert_node3d_child, layer_to_node2d, layer_to_node3d, sprite_to_node2d,
    sprite_to_node3d,
};
pub use scene_ops::{
    Camera3dCreateRequest, Camera3dLinearizeZRequest, Camera3dOpacityAtRequest,
    Camera3dToScreenSpaceRequest, DimensionKind, GeneratorCamera2dCreateRequest,
    GeneratorCamera3dCreateRequest, Line2dCreateRequest, Line3dCreateRequest,
    Line3dExCreateRequest, Mesh2dCreateRequest, Mesh3dCreateRequest, Node2dAddChildRequest,
    Node2dAddChildrenRequest, Node2dCreateRequest, Node2dTimeRangeRequest, Node3dAddChildRequest,
    Node3dAddChildrenRequest, Node3dCreateRequest, Node3dTimeRangeRequest,
    Object3dRotationFlipRequest, Scene, SceneCameraValue, SceneCreateRequest, SceneGenerateRequest,
    Sprite2dCreateRequest, Sprite3dCreateRequest, TimeRangeResult, Triangle2dCreateRequest,
    Triangle3dCreateRequest,
};
pub use sqlite::{
    SqliteBatchRequest, SqliteDefaults, SqliteExecuteResult, SqliteFileColumns,
    SqliteHandleRequest, SqliteHandleResult, SqliteMigrateRequest, SqliteMigrateResult,
    SqliteMigration, SqliteMountRequest, SqliteOpenRequest, SqliteQueryResult,
    SqliteSetDefaultsRequest, SqliteStatementRequest, SqliteUserVersionRequest,
};
pub use storyboard::{
    CommandKindStats, CommandValue, ParameterValue, SpriteCommandStats, SpriteCommandsResult,
    Storyboard, StoryboardCommand, StoryboardCommandKind, StoryboardLayer, StoryboardLoop,
    StoryboardSample, StoryboardSprite, StoryboardTrigger,
};
pub use storyboarding2d::{
    Camera2d, Channel2d, ChannelKeyframe, Line2d, Mesh2d, Node2d, Node2dChild, Scene2d,
    Scene2dAddChildRequest, Scene2dAddChildrenRequest, Scene2dCreateNodeRequest,
    Scene2dGenerateRequest, Scene2dTimeRangeRequest, Scene2dTimeRangeResult, Sprite2d, Timeline,
    TimelineClip, TimelineKey, Transform2d, TransformTimeline2d, Triangle2d,
};
pub use storyboarding3d::{
    BakeOptions, BakedCommand, BakedSprite, BakedStoryboard, BakedValue, Camera3d, Camera3dKind,
    CommandKind, Keyframe1, Keyframe2, Keyframe3, Keyframe4, MeshFace, Node3d, Node3dChild,
    Node3dKind, Scene3d, Scene3dAddChildRequest, Scene3dAddChildrenRequest,
    Scene3dTimeRangeRequest, Scene3dTimeRangeResult, SorterType, TransformTimeline3d,
};
pub use text::*;
pub use world::{
    ActiveItemResult, GeneratorAssignDifficultyRequest, GeneratorAssignMapsetRequest,
    GeneratorSelectDifficultyRequest, GeneratorSelectMapsetRequest, GeneratorTimelineCreateRequest,
    GeneratorTimelineInfoRequest, GeneratorTimelineSelectRequest, LodSampleResult, Mapset,
    OptionalBeatmapResult, OptionalWorldResult, Scene2dAddTimelineRequest,
    Scene3dAddTimelineRequest, SceneListResult, TimelineContext, TimelineContextAddSceneRequest,
    TimelineContextAssignDifficultyRequest, TimelineContextAssignMapsetRequest,
    TimelineContextCreateRequest, TimelineContextInfo, TimelineContextRequest,
    TimelineContextSelectDifficultyRequest, TimelineContextSelectMapsetRequest,
    TimelineContextTimeRequest, World, WorldAddCameraRequest, WorldAddSceneRequest,
    WorldAddTimelineRequest, WorldCreateRequest, WorldDofResult, WorldGenerateRequest,
    WorldRequest, WorldSpace, WorldSpaceResult, WorldTimeRequest,
};
