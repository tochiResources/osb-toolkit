// Shared folder/category layout for generated SDKs.
//
// The OpenAPI contract is the source of truth for which tags are runtime-bound
// and which are stateless. This module maps those tags and the raw wire models
// onto the semantic categories used by the generated folder trees. It is
// deliberately language-neutral: each SDK emitter decides how a category maps
// onto its module/namespace system. Languages whose namespaces are coupled to
// physical directories (Java packages, Go packages, single-header C++) keep
// their flat namespace layout.

export type ClientSection = 'core' | 'runtime' | 'libraries';

/** Semantic categories used to organize generated models and API files. */
export const categories = [
    'audio',
    'beatmap',
    'color',
    'command',
    'core',
    'curve',
    'diagnostics',
    'easing',
    'effects',
    'image',
    'interop',
    'io',
    'keyframe',
    'loops',
    'media',
    'optimize',
    'orientation',
    'parsing',
    'procedural',
    'project',
    'scene',
    'storyboard',
    'storyboarding',
    'subdivision',
    'text',
    'timeline',
] as const;

export type Category = (typeof categories)[number];

/** Tags whose clean clients belong to the core surface. */
export const coreTags = new Set([
    'Engine',
    'Curve',
    'Parsing',
    'Keyframe',
    'Timeline',
    'Color',
    'Math',
    'Vector2',
    'Vector3',
    'Vector4',
    'Matrix4',
    'Quaternion',
    'Box2',
    'Command',
    'Origin',
    'Easing',
    'StoryboardField',
    'OsuPlayfield',
]);

const tagCategories: Record<string, Category> = {
    Adapter: 'interop',
    AfterEffects: 'interop',
    Assets: 'project',
    ImportPlan: 'interop',
    Mask: 'storyboard',
    Project: 'project',
    Render: 'interop',
    Scriptgen: 'interop',
    Animation: 'storyboard',
    Animation2d: 'storyboard',
    Animation3d: 'storyboard',
    Audio: 'audio',
    Beatmap: 'beatmap',
    Camera2d: 'scene',
    Camera3d: 'scene',
    Color: 'color',
    Command: 'storyboarding',
    ControlPoint: 'beatmap',
    Engine: 'core',
    Curve: 'curve',
    Diagnostics: 'diagnostics',
    Easing: 'easing',
    Generator: 'storyboard',
    Group: 'storyboard',
    Helpers: 'core',
    IO: 'io',
    Sqlite: 'io',
    Image: 'image',
    ImageGen: 'image',
    Keyframe: 'keyframe',
    Layer: 'storyboard',
    Layer2d: 'storyboard',
    Layer3d: 'storyboard',
    Line2d: 'storyboard',
    Line3d: 'storyboard',
    Loop: 'loops',
    Math: 'core',
    Vector2: 'core',
    Vector3: 'core',
    Vector4: 'core',
    Matrix4: 'core',
    Quaternion: 'core',
    Box2: 'core',
    Media: 'media',
    Mesh2d: 'storyboard',
    Mesh3d: 'storyboard',
    Node2d: 'storyboard',
    Node3d: 'storyboard',
    Object2d: 'storyboard',
    Object3d: 'storyboard',
    Optimize: 'optimize',
    Orientation: 'orientation',
    Origin: 'storyboarding',
    OsuPlayfield: 'storyboarding',
    Parsing: 'storyboarding',
    Procedural: 'procedural',
    Sample: 'storyboard',
    Scene2d: 'scene',
    Scene3d: 'scene',
    Sprite: 'storyboard',
    Sprite2d: 'storyboard',
    Sprite3d: 'storyboard',
    StoryboardField: 'storyboarding',
    Subdivision: 'subdivision',
    Text: 'text',
    Timeline: 'timeline',
    TimelineContext: 'timeline',
    Triangle2d: 'storyboard',
    Triangle3d: 'storyboard',
    World: 'scene',
    World2d: 'scene',
    World3d: 'scene',
    StoryboardObjectGenerator: 'storyboard',
    StoryboardObjectScene2d: 'scene',
    StoryboardObjectScene3d: 'scene',
    EffectLayer: 'storyboard',
    EffectLayer2d: 'storyboard',
    EffectLayer3d: 'storyboard',
    ThreeDChannelEffects: 'effects',
    AudioEffects: 'effects',
    BlurSharpenEffects: 'effects',
    ChannelEffects: 'effects',
    ColorCorrectionEffects: 'effects',
    DistortEffects: 'effects',
    ExpressionControlsEffects: 'effects',
    GenerateEffects: 'effects',
    ImmersiveVideoEffects: 'effects',
    KeyingEffects: 'effects',
    MatteEffects: 'effects',
    NoiseGrainEffects: 'effects',
    ObsoleteEffects: 'effects',
    PaintEffects: 'effects',
    PerspectiveEffects: 'effects',
    SimulationEffects: 'effects',
    StylizeEffects: 'effects',
    TextEffects: 'effects',
    TimeEffects: 'effects',
    TransitionEffects: 'effects',
    UtilityEffects: 'effects',
};

/** The semantic category folder for a contract tag. */
export function tagCategory(tag: string): Category {
    const category = tagCategories[tag];
    if (!category) {
        throw new Error(`openapi: no category registered for tag \`${tag}\``);
    }
    return category;
}

const modelRules: [RegExp, Category][] = [
    // After Effects projects, import plans, render bakes, script generation and adapters.
    [
        /^(?:Ae[A-Z]|Import(?:Plan|Layer|Audio|Structure|Estimate|Visibility)|VisibilityWindow|Bake(?:Plan|Format|Output)|LayerTreatment|RenderPlanBakes|Scriptgen|GeneratedFiles?$|StorybrewScriptOptions|SdkLanguage|Adapter|Processing(?:Backend|Settings))/,
        'interop',
    ],
    // Project packages, archives and asset manifests.
    [/^(?:Project(?!ion)|Archive|Asset)/, 'project'],
    [/^Mask/, 'storyboard'],
    [/^InjectOsuEvents/, 'io'],
    // The stateless core storyboarding helpers (origins and playfield geometry).
    [/^(?:Origin|OsuPlayfield|StoryboardField)/, 'storyboarding'],
    // Shared contract primitives/enums and generic wrappers.
    [
        /^(?:Core|Engine|Helpers|VersionResult|MemoryLimits|MemoryUsage|MemoryRelease|OkResult|BoolResult|IntResult|StringResult|ScalarResult|ErrorResult|NumberListResult|SeedResult|RandomResult|RandomRequest|RandomIntRequest|RandomSeedRequest|Math|HelperRequest|HelperResult|OsbLayer|OsbLoopType|OsbOrigin|Vector2|Vector2Result|Vector3|Vector3Result|Vector3ListResult|Vector4|Vector4Result|Matrix4|Matrix4Result|Quaternion|QuaternionResult|QuaternionState|Box2|Box2Result|FilesystemContext|GetOriginVectorRequest|InScreenBoundsRequest|OriginGetOriginVectorRequest|OriginInScreenBoundsRequest|OriginResolveAnchorRequest|OriginResolveAnchor3dRequest|OriginInScreenBoundsRequest|OptionalStringResult)/,
        'core',
    ],
    [
        /^(?:(?:Move|MoveX|MoveY|Scale|ScaleVec|Rotate|Fade|Color|Command)Sampling$|Sampling|ResolvedSampling|MotionSmoothing$|ActiveSpan$|CommandOffset|CommandLoop|GenerateFilter|GenerateOptions|EasingIntensity|GeneratorGenerateRequest|(?:Sprite|Sample|Layer)ConfigureRequest)/,
        'storyboard',
    ],
    [/^(?:Color|RgbaColor|LinearGradient|ColorStop)/, 'color'],
    [/^(?:KeyframeSampling|KeyframesResult)$/, 'optimize'],
    [/^(?:Channel|FlattenMode)/, 'keyframe'],
    [/^(?:Keyframe)/, 'keyframe'],
    [
        /^(?:Command|ParameterValue|ParameterType|StoryboardCommand|CommandKindStats|CommandValue)/,
        'command',
    ],
    [
        /^(?:Curve|Arc|Ellipse|Boolean|Contour|Fit|LineIntersect|PathRequest|Simplify|Stroke|OptionalPoint|PointList)/,
        'curve',
    ],
    [/^(?:Easing|OsbEasing|ApplyEasing|CubicBezier|EasingResult)/, 'easing'],
    [
        /^(?:Orientation|SpriteOrientation|ProjectionContext|SpriteProjection|AxisAnchor|LegacyAxis|UpAxis|BillboardKind)/,
        'orientation',
    ],
    [
        /^(?:Procedural|ResolvedSpriteOutput|GeneratedSpriteOutput|SubSpriteOutput|SpriteGenerateRequest|SpriteManifestResult|AutoFlipSettings)/,
        'procedural',
    ],
    [/^Subdivision/, 'subdivision'],
    [/^Loop/, 'loops'],
    [
        /^(?:Text|Glyph|PlacedGlyph)|^Layer(?:[23]d)?(?:TextCreateRequest|HitobjectsCreateRequest|AutopilotCursorCreateRequest|SpinnerCreateRequest)/,
        'text',
    ],
    [/^(?:Diagnostic|Diagnose|FrameStats)/, 'diagnostics'],
    [/^(?:Parse|ObjParse|ImportOsb)/, 'parsing'],
    [/^(?:ExportOsu|OszImport|OszExport|ExportOsb|ExportSettings|ExportStoryboard)/, 'io'],
    [/^OszManifest$/, 'beatmap'],
    [/^Optimize/, 'optimize'],
    [/^Io|^IO/, 'io'],
    [/^Sqlite/, 'io'],
    [
        /^(?:Media|Gameplay)|^(?:ResolvedMediaTools|EncodeVideo|ExtractAudio|ExtractFrames|FrameImageFormat|FrameResult|ExportSegment|ExportedSegment|FrameIndexResult|StoryboardVideoRequest|LodSampleResult|VideoCodec|VideoPreset|AudioCodec|PixelFormat|ReplayMode)/,
        'media',
    ],
    [/^(?:Fft|GetFft|Audio)/, 'audio'],
    [
        /^(?:Image|Atlas|PatternFill|GradientFill|GradientKind|GradientStop|FillRule|StrokeTaper|Shape|RenderShapes|LineCap|LineJoin|BitmapInfo)/,
        'image',
    ],
    [
        /^(?:Beatmap|ControlPoint|HitObject|HitSample|Hitsound|Osz|SliderData|SliderSegment|SliderCurveType|SampleSet|DifficultyRange|LoadBeatmap|OptionalBeatmap|OptionalControlPoint|Timing)/,
        'beatmap',
    ],
    [/^Timeline|^(?:TimeRange|OptionalTimeRange|TimeRequest|ActiveItemResult|Mapset)/, 'timeline'],
    [
        /^(?:Object[23]d|Node[23]d|Sprite[23]d|Line[23]d|Triangle[23]d|Mesh[23]d|Animation[23]d|DOFSpriteInfo|DofSpriteInfo|LODSpriteInfo|LodSpriteInfo|ParentRequest|RuntimeObjectLookupRequest|OptionalObject[23]dResult|MeshFacesResult|MeshMaterialsResult|Node3dKind|SorterType|MeshFace|TransformTimeline[23]d|Transform2d|Transform3d)/,
        'storyboard',
    ],
    [
        /^(?:Scene|Camera[23]d|World|Bake|Baked|DimensionKind|Camera3dKind|SceneCameraValue|SceneCamera|SceneTarget|Scene2d|Scene3d|OptionalWorldResult|SceneCreateRequest|SceneGenerateRequest|SceneListResult)/,
        'scene',
    ],
    [/^Generator/, 'storyboard'],
    [/^Storyboard/, 'storyboard'],
    [
        /^(?:Group|Layer[23]d|LayerObjectRequest|LayerHandle|Handle|SampleHandle|SampleInfo|SampleExcludeRequest|SampleWriteOsbRequest|SampleHandleRequest|SamplesResult|CreateSprite|CreateAnimation|CreateSample|StartLoopGroup|StartTriggerGroup|AnimationMeta|SpriteInfo|SpriteState|SpriteSwitchTexture|SpriteBoundsRequest|SpriteClear|SpriteCommandsResult|SpriteCommandStats|SpriteCountResult|SpriteExcludeRequest|SpriteInitialState|SpriteNameRequest|SpriteTimeRequest|SpriteWriteOsb|SpritesResult)/,
        'storyboard',
    ],
    [/^Sprite/, 'storyboard'],
    [/^Animation(?:2d|3d)?/, 'storyboard'],
    [/^Sample/, 'storyboard'],
    [
        /^(?:Effect|EffectsResult|EffectLayer(?:2d|3d)?|EffectLayer[A-Za-z0-9]*Request|Create[A-Za-z0-9]*Request)$/,
        'effects',
    ],
    [/^(?:Occlusion(?:Method|Options)|ResolvedOcclusion)/, 'scene'],
];

/** The semantic category folder for a raw OpenAPI model schema. */
export function modelCategory(name: string): Category {
    for (const [pattern, category] of modelRules) {
        if (pattern.test(name)) return category;
    }
    throw new Error(`openapi: no category registered for model \`${name}\``);
}

/** Whether a raw model is an API request/result model (suffix `Request`/`Result`). */
export function isApiModel(name: string): boolean {
    return name.endsWith('Request') || name.endsWith('Result');
}

/**
 * The folder segments for a generated model under the SDK's generated root.
 * API request/result models live under `models/api/<category>`, while other
 * models live directly under `models/<category>`.
 */
export function modelSegments(name: string): string[] {
    return ['models', ...(isApiModel(name) ? ['api'] : []), modelCategory(name)];
}

/** The clean-client section for a tag. */
export function tagSection(tag: string, runtime: boolean): ClientSection {
    if (coreTags.has(tag)) return 'core';
    return runtime ? 'runtime' : 'libraries';
}

/**
 * Whether a clean-client section contains both runtime and stateless tags.
 * When it does, class files are split into `<section>/stateless` and
 * `<section>/runtime` subfolders.
 */
export function sectionIsMixed(
    contract: { operations: Map<string, { runtime: boolean }[]> },
    section: ClientSection
): boolean {
    let runtime = false;
    let stateless = false;
    for (const [tag, operations] of contract.operations) {
        if (operations.length === 0) continue;
        if (
            tagSection(
                tag,
                operations.some(operation => operation.runtime)
            ) !== section
        )
            continue;
        if (operations.some(operation => operation.runtime)) runtime = true;
        else stateless = true;
    }
    return runtime && stateless;
}

/**
 * The folder segments for a generated clean client class (under `client/`).
 * Stateless classes live under `libraries/`, runtime classes under `runtime/`
 * (with the core section preserved and dynamically split when it mixes both),
 * and each class is further organized by its semantic category.
 */
export function clientSegments(
    tag: string,
    contract: { operations: Map<string, { runtime: boolean }[]> }
): string[] {
    const operations = contract.operations.get(tag) ?? [];
    const runtime = operations.some(operation => operation.runtime);
    const section = tagSection(tag, runtime);
    const segments: string[] = [section];
    const mixed = sectionIsMixed(contract, section);
    if (mixed) {
        segments.push(runtime ? 'runtime' : 'stateless');
    }
    // Only categories with several classes get their own folder; a lone class
    // (or a category named like its section, e.g. `core/core`) sits one level up.
    const category = tagCategory(tag);
    if (category !== section && categorySize(contract, section, mixed, runtime, category) > 1) {
        segments.push(category);
    }
    return segments;
}

/** The number of classes sharing a category inside one client section folder. */
function categorySize(
    contract: { operations: Map<string, { runtime: boolean }[]> },
    section: ClientSection,
    mixed: boolean,
    runtime: boolean,
    category: Category
): number {
    let count = 0;
    for (const [tag, operations] of contract.operations) {
        if (operations.length === 0) continue;
        const tagRuntime = operations.some(operation => operation.runtime);
        if (tagSection(tag, tagRuntime) !== section) continue;
        if (mixed && tagRuntime !== runtime) continue;
        if (tagCategory(tag) === category) count++;
    }
    return count;
}

/** The folder segments for a generated clean base client class (under `client/`). */
export function clientBaseSegments(
    tag: string,
    contract: { operations: Map<string, { runtime: boolean }[]> }
): string[] {
    return ['base', ...clientSegments(tag, contract)];
}

export function pascalName(name: string): string {
    return name.charAt(0).toUpperCase() + name.slice(1);
}

export function snakeName(name: string): string {
    return name
        .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
        .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
        .toLowerCase();
}

/**
 * A relative module specifier from a directory to a target path, both expressed
 * as segments relative to the same generated root. `includeExtension` keeps the
 * extension of the final segment (e.g. `.js` for NodeNext-style imports).
 */
export function relativeSpecifier(fromDir: string[], target: string[], extension = ''): string {
    let common = 0;
    while (
        common < fromDir.length &&
        common < target.length &&
        fromDir[common] === target[common]
    ) {
        common++;
    }
    const up = fromDir.length - common;
    const down = target.slice(common);
    if (down.length === 0) return up === 0 ? '.' : '../'.repeat(up).replace(/\/$/, '');
    const prefix = up === 0 ? './' : '../'.repeat(up);
    return `${prefix}${down.join('/')}${extension}`;
}

/** The module specifier for a model class imported from `fromDir` (root-relative). */
export function modelSpecifier(fromDir: string[], modelName: string, extension = ''): string {
    return relativeSpecifier(fromDir, [...modelSegments(modelName), modelName], extension);
}

/** The module specifier for an API class imported from `fromDir` (root-relative). */
export function apiSpecifier(fromDir: string[], apiName: string, extension = ''): string {
    const tag = apiName.endsWith('API') ? apiName.slice(0, -'API'.length) : apiName;
    return relativeSpecifier(fromDir, ['api', tagCategory(tag), apiName], extension);
}
