//! The typed wire contract for the osbTK native bridge, and the OpenAPI schema
//! generated from it ().
//!
//! Rust is the source of truth: these types mirror the `osb-runtime` public API
//! and carry the doc comments that become OpenAPI `description`s, which the
//! per-language SDK models (C#, C++, Python, TypeScript) are generated from.

pub mod curve;
pub mod diagnostics;
pub mod enums;
pub mod helper;
pub mod image;
pub mod image_gen;
pub mod mapset;
pub mod math;
pub mod math_ops;
pub mod media;
pub mod model;
pub mod object3d;
pub mod optimize;
pub mod request;
pub mod response;
pub mod runtime_classes;
pub mod scene_ops;
pub mod storyboard;
pub mod storyboarding2d;
pub mod storyboarding3d;
pub mod world;

mod doc;
mod paths;

pub use curve::{
    ArcRequest, BooleanOperation, BooleanRequest, ContourListResult, CurveKind, CurveSpec,
    EllipseRequest, FitRequest, FitResult, LineIntersectRequest, OptionalPointResult,
    StrokeRequest,
};
pub use diagnostics::{Diagnostic, DiagnosticCode, DiagnosticReport, DiagnosticSeverity};
pub use doc::{openapi, openapi_json, OsbTKApi};
pub use enums::{
    CubicBezierEasing, Easing, HitObjectKind, OsbLayer, OsbLoopType, OsbOrigin, ParameterType,
};
pub use helper::*;
pub use image::{
    ImageBevel, ImageColor, ImageCrop, ImageDropShadow, ImageGlow, ImageGradientMap, ImageInfo,
    ImageOptions, ImageOutline, ImagePattern, ImagePatternKind, ImageProcessRequest, PathRequest,
};
pub use image_gen::{
    AtlasFrame, AtlasRequest, AtlasResult, LineCap, LineJoin, LinearGradient, PatternFill,
    RenderShapesRequest, RgbaColor, Shape, ShapeKind, ShapePatternKind,
};
pub use mapset::{
    Beatmap, BeatmapBreak, ControlPoint, ExportOsuRequest, ExportOsuResult, HitObject,
    OszExportRequest, OszImportRequest, SampleSet, SliderData,
};
pub use math::{Box2, Color4, Matrix4, Quaternion, Vector2, Vector3, Vector4};
pub use math_ops::{MathRequest, MathResult};
pub use media::{
    EncodeVideoRequest, ExtractAudioRequest, ExtractFramesRequest, FrameResult, MediaInfo,
    StoryboardVideoRequest,
};
pub use model::{
    AnimationMeta, Handle, LayerHandle, SampleHandle, SampleInfo, SamplesResult, SpriteInfo,
    SpriteState, SpritesResult,
};
pub use object3d::{
    AutoFlipSettingsInput, AxisAnchorInput, BillboardKindInput, Camera3dState,
    GeneratedSpriteOutput, GlyphAtlasInput, GlyphInput, LegacyAxisInput, LoopDetectRequest,
    LoopDetectResult, LoopDetectionOutput, LoopSampleInput, ObjParseOptionsInput,
    OrientationResolveRequest, ParseBytesRequest, ParseObjRequest, ParsedMeshResult,
    PlacedGlyphOutput, ProjectionContextInput, ResolvedSpriteOutput, SpriteGenerateRequest,
    SpriteManifestResult, SpriteOrientationInput, SpriteProjectionInput, SubSpriteOutput,
    SubdivisionRequest, SubdivisionResult, TextLayoutRequest, TextLayoutResult, TextOptionsInput,
    UpAxis,
};
pub use optimize::{
    ExportOsbRequest, ExportSettingsInput, ExportStoryboardRequest, OptimizeOptionsInput,
    OptimizeOsuRequest, OptimizeOsuResult, OptimizeOsuStats, OptimizeRequest, OptimizeResult,
    OptimizeStats, OptimizeStoryboardRequest,
};
pub use osb_runtime::mapset::OszManifest;
pub use request::{
    ApplyEasingRequest, CommandRequest, CreateAnimationRequest, CreateSampleRequest,
    CreateSpriteRequest, CurveDistanceRequest, CurveOffsetRequest, CurvePointRequest, CurveRequest,
    CurveSampleRequest, EasingValueRequest, FftFrequencyRequest, FftRequest,
    GeneratorContextRequest, GeneratorObjectRequest, GetFftRequest, GetOriginVectorRequest,
    GroupAddIndexRequest, GroupBoundsRequest, GroupChangePositionRequest,
    GroupClearCommandsRequest, GroupClearRequest, GroupCommandRequest, GroupInitialStateRequest,
    GroupRequest, GroupReverseDepthRequest, GroupTimeRequest, HandleRequest, InScreenBoundsRequest,
    LayerHandleRequest, RandomIntRequest, RandomRequest, RandomSeedRequest, SampleExcludeRequest,
    SampleHandleRequest, SampleWriteOsbRequest, Scene3dGenerateRequest, SimplifyRequest,
    SpriteBoundsRequest, SpriteClearCommandsRequest, SpriteClearRequest, SpriteExcludeRequest,
    SpriteInitialStateRequest, SpriteNameRequest, SpriteTimeRequest, SpriteWriteOsbRequest,
    StartLoopGroupRequest, StartTriggerGroupRequest, TextRequest, TimeRequest,
};
pub use response::{
    AudioDurationResult, BitmapInfo, BoolResult, EasingResult, ErrorResult, FftResult,
    GroupDiscardResult, GroupFlushResult, GroupIndexesResult, ImportOsbResult, IntResult,
    LoadBeatmapResult, OkResult, ParseOsbResult, PointListResult, RandomResult, ScalarResult,
    SeedResult, SpriteCountResult, StringResult, VersionResult,
};
pub use runtime_classes::{
    BeatmapBpmResult, BeatmapCountResult, BeatmapHitObjectCountResult, BeatmapNameRequest,
    BeatmapTimeRequest, BeatmapValueRequest, BeatmapsResult, ControlPointBpmResult,
    ControlPointInheritedResult, ControlPointValueRequest, ControlPointsResult,
    DiagnoseBeatmapRequest, DiagnoseStoryboardRequest, DiagnosticsReportResult,
    DifficultyRangeRequest, FrameIndexResult, GeneratorContextInfo, HitObjectsResult,
    OptionalControlPointResult, TimingPointsResult, TimingTick, TimingTickRequest,
    TimingTickSpanRequest, TimingTicksResult,
};
pub use scene_ops::{
    Camera3dCreateRequest, Camera3dLinearizeZRequest, Camera3dOpacityAtRequest,
    Camera3dToScreenSpaceRequest, GeneratorGroupRequest, Line2dCreateRequest, Line3dCreateRequest,
    Line3dExCreateRequest, Mesh2dCreateRequest, Mesh3dCreateRequest, Node2dAddChildRequest,
    Node2dCreateRequest, Node2dTimeRangeRequest, Node3dAddChildRequest, Node3dCreateRequest,
    Node3dTimeRangeRequest, Object3dRotationFlipRequest, SceneCreateRequest, SceneGenerateRequest,
    SceneInput, SceneKind, TimeRangeResult, Triangle2dCreateRequest, Triangle3dCreateRequest,
};
pub use storyboard::{
    CommandKindStats, CommandValue, ParameterValue, SpriteCommandStats, SpriteCommandsResult,
    Storyboard, StoryboardCommand, StoryboardCommandKind, StoryboardLayer, StoryboardLoop,
    StoryboardSample, StoryboardSprite, StoryboardTrigger,
};
pub use storyboarding2d::{
    Camera2dInput, Channel2d, Keyframe2d, Line2dInput, Mesh2dInput, Node2dInput,
    Scene2dAddChildRequest, Scene2dCreateNodeRequest, Scene2dGenerateRequest, Scene2dInput,
    Scene2dTimeRangeRequest, Scene2dTimeRangeResult, Sprite2dInput, TimelineClipInput,
    TimelineInput, TimelineKeyInput, Transform2dInput, TransformTimeline2dInput, Triangle2dInput,
};
pub use storyboarding3d::{
    BakeOptionsInput, BakedCommand, BakedSprite, BakedStoryboard, BakedValue, Camera3dInput,
    Camera3dKind, CommandKind, Keyframe1, Keyframe2, Keyframe3, Keyframe4, MeshFaceInput,
    Node3dInput, Node3dKind, Scene3dAddChildRequest, Scene3dInput, Scene3dTimeRangeRequest,
    Scene3dTimeRangeResult, SorterType, TransformTimeline3dInput,
};
pub use world::{
    ActiveItemResult, GeneratorAssignDifficultyRequest, GeneratorAssignMapsetRequest,
    GeneratorSelectDifficultyRequest, GeneratorSelectMapsetRequest, GeneratorTimelineCreateRequest,
    GeneratorTimelineInfoRequest, GeneratorTimelineSelectRequest, LodSampleResult, MapsetInput,
    OptionalBeatmapResult, OptionalWorldResult, Scene2dActiveCameraRequest,
    Scene2dAddCameraRequest, Scene2dAddTimelineRequest, Scene3dActiveCameraRequest,
    Scene3dAddCameraRequest, Scene3dAddTimelineRequest, SceneListResult,
    TimelineContextAddCameraRequest, TimelineContextAddSceneRequest,
    TimelineContextAssignDifficultyRequest, TimelineContextAssignMapsetRequest,
    TimelineContextCreateRequest, TimelineContextInfo, TimelineContextInput,
    TimelineContextRequest, TimelineContextSelectDifficultyRequest,
    TimelineContextSelectMapsetRequest, TimelineContextTimeRequest, WorldAddCameraRequest,
    WorldAddSceneRequest, WorldAddTimelineRequest, WorldCreateRequest, WorldDistanceRequest,
    WorldDofResult, WorldGenerateRequest, WorldInput, WorldRequest, WorldSpaceInput,
    WorldSpaceResult, WorldTimeRequest,
};
