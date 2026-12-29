import type { IOContext } from '@tochii/osb-sdk-wasm/types';

import { type Configuration } from '../generated';
import { engineVersion, resolveIO } from '../generated/bridge';
import {
    Adapter,
    AfterEffects,
    Assets,
    AudioEffects,
    BlurSharpenEffects,
    ChannelEffects,
    ColorCorrectionEffects,
    DistortEffects,
    ExpressionControlsEffects,
    GenerateEffects,
    ImmersiveVideoEffects,
    KeyingEffects,
    MatteEffects,
    NoiseGrainEffects,
    ObsoleteEffects,
    PaintEffects,
    PerspectiveEffects,
    SimulationEffects,
    StylizeEffects,
    TextEffects,
    ThreeDChannelEffects,
    TimeEffects,
    TransitionEffects,
    UtilityEffects,
    Color,
    Command,
    Engine,
    Curve,
    Diagnostics,
    Easing,
    IO,
    Image,
    ImageGen,
    ImportPlan,
    Keyframe,
    Mask,
    Math,
    Vector2 as Vector2Client,
    Vector3 as Vector3Client,
    Vector4 as Vector4Client,
    Matrix4 as Matrix4Client,
    Quaternion as QuaternionClient,
    Box2 as Box2Client,
    Media,
    Optimize,
    Orientation,
    Origin,
    OsuPlayfield,
    Loop,
    Parsing,
    StoryboardField,
    Procedural,
    Project,
    Render,
    Scriptgen,
    Sqlite,
    Subdivision,
    Text,
    Timeline,
    TimelineContext,
} from '../generated/client';
import type { StoryboardOptions } from '../generated/client/options';
import { createStoryboardWithConfiguration, type StoryboardCallback } from './generator';
import { Helpers } from './helpers';

// The runtime SDK: the osbClient generated superset clients plus the
// conveniences OpenAPI cannot express (the effect `EffectGenerator`, the typed
// helper classes and the file-operations facade). The osbClient clients are
// configurable and disposable; the `interceptor` remains the only transport
// seam.
export {
    Sqlite,
    Beatmap,
    Camera2d,
    Camera3d,
    Diagnostics,
    Generator,
    IO,
    Image,
    ImageGen,
    Line2d,
    Line3d,
    Media,
    Mesh2d,
    Mesh3d,
    Node2d,
    Node3d,
    Object2d,
    Object3d,
    Optimize,
    Orientation,
    Origin,
    OsuPlayfield,
    Loop,
    Procedural,
    Scene2d,
    StoryboardField,
    Scene3d,
    Sprite2d,
    Sprite3d,
    Subdivision,
    Text,
    TimelineContext,
    Triangle2d,
    Triangle3d,
    World,
    World2d,
    World3d,
    EffectLayer,
    EffectLayer2d,
    EffectLayer3d,
    StoryboardObjectGenerator,
    StoryboardObjectScene2d,
    StoryboardObjectScene3d,
    Layer,
    Layer2d,
    Layer3d,
    Group,
    Sprite,
    Animation,
    Sample,
    ControlPoint,
} from '../generated/client';
export {
    AudioEffects,
    BlurSharpenEffects,
    ChannelEffects,
    ColorCorrectionEffects,
    DistortEffects,
    ExpressionControlsEffects,
    GenerateEffects,
    ImmersiveVideoEffects,
    KeyingEffects,
    MatteEffects,
    NoiseGrainEffects,
    ObsoleteEffects,
    PaintEffects,
    PerspectiveEffects,
    SimulationEffects,
    StylizeEffects,
    TextEffects,
    ThreeDChannelEffects,
    TimeEffects,
    TransitionEffects,
    UtilityEffects,
} from '../generated/client';
export * from '../generated/client/options';
export * from '../generated/models';
export type { FetchAPI } from '../generated/runtime';
export type { Disposable } from '../generated/bridge';

export { createStoryboard, EffectGenerator, run, type StoryboardCallback } from './generator';
export * from './helpers';

/**
 * The runtime SDK: the storyboarding runtime factory, the stateless generated
 * clients and the typed helper/IO classes.
 */
export interface Client {
    /** The native runtime version string. */
    version(): string;
    /** The shared motion-graphics helper classes. */
    helpers: typeof Helpers;
    /** Creates a scoped storyboard generator using this client's configuration as fallback. */
    create<T>(callback: StoryboardCallback<T>): T;
    /** Creates a scoped storyboard generator of the given width and default height. */
    create<T>(width: number, callback: StoryboardCallback<T>): T;
    /** Creates a scoped storyboard generator of the given resolution. */
    create<T>(width: number, height: number, callback: StoryboardCallback<T>): T;
    /** Creates a scoped storyboard generator with explicit options. */
    create<T>(options: StoryboardOptions, callback: StoryboardCallback<T>): T;
    /** The color library: conversions, transforms and gradients. */
    color: typeof Color;
    /** The command library: select, transform and quantize commands. */
    command: typeof Command;
    /** The engine version and core stateless helpers. */
    engine: typeof Engine;
    /** The typed math library: scalar, vector, matrix, quaternion, box and color helpers. */
    math: typeof Math;
    /** The `Vector2` math class. */
    vector2: typeof Vector2Client;
    /** The `Vector3` math class. */
    vector3: typeof Vector3Client;
    /** The `Vector4` math class. */
    vector4: typeof Vector4Client;
    /** The `Matrix4` math class. */
    matrix4: typeof Matrix4Client;
    /** The `Quaternion` math class. */
    quaternion: typeof QuaternionClient;
    /** The `Box2` math class. */
    box2: typeof Box2Client;
    /** The curve sampling and geometry library. */
    curve: typeof Curve;
    /** The diagnostics library: storyboard and mapset analysis. */
    diagnostics: typeof Diagnostics;
    /** The easing helper library. */
    easing: typeof Easing;
    /** The keyframe transform library. */
    keyframe: typeof Keyframe;
    /** The optimization library: storyboard optimization and `.osb` round-trip. */
    optimize: typeof Optimize;
    /** The 3D sprite orientation resolver. */
    orientation: typeof Orientation;
    /** The signal loop detector. */
    loop: typeof Loop;
    /** The image library: decode/encode and processing. */
    image: typeof Image;
    /** The image-generation library: draw primitive shapes. */
    imageGen: typeof ImageGen;
    /** The media library: probing, frame extraction/encoding and audio. */
    media: typeof Media;
    /** The timeline context library: switchable mapsets and difficulties. */
    timelineContext: typeof TimelineContext;
    /** The timeline helper library. */
    timeline: typeof Timeline;
    /** The parser and serializer library for `.osu`/`.osb` input and archives. */
    parsing: typeof Parsing;
    /** The origin resolution library. */
    origin: typeof Origin;
    /** The osu! storyboard field constants and stateless convention operations. */
    storyboardField: typeof StoryboardField;
    /** The osu! playfield constants and stateless convention operations. */
    osuPlayfield: typeof OsuPlayfield;
    /** The sprite subdivision service. */
    subdivision: typeof Subdivision;
    /** The procedural sprite service. */
    procedural: typeof Procedural;
    /** The glyph-atlas text layout service. */
    text: typeof Text;
    /** The file-operations library (`osb-core`): the toolkit's filesystem API. */
    io: typeof IO;
    /** SQLite databases: SQL statements, and mounting one as the `io` file system. */
    sqlite: typeof Sqlite;
    /** After Effects projects: `.aep`/`.aepx` files and live extraction rows. */
    afterEffects: typeof AfterEffects;
    /** Storyboard -> composition import plans and AE project baking. */
    importPlan: typeof ImportPlan;
    /** Asset manifests and copies. */
    assets: typeof Assets;
    /** Project archives, manifests, folders and database snapshots. */
    project: typeof Project;
    /** storybrew/AeBrew scripts and typed SDK accessors. */
    scriptgen: typeof Scriptgen;
    /** Sprite and layer masks. */
    mask: typeof Mask;
    /** Render-bake planning. */
    render: typeof Render;
    /** The adapter registry. */
    adapter: typeof Adapter;
    /** The `AudioEffects` effect factories. */
    audioEffects: typeof AudioEffects;
    /** The `BlurSharpenEffects` effect factories. */
    blurSharpenEffects: typeof BlurSharpenEffects;
    /** The `ChannelEffects` effect factories. */
    channelEffects: typeof ChannelEffects;
    /** The `ColorCorrectionEffects` effect factories. */
    colorCorrectionEffects: typeof ColorCorrectionEffects;
    /** The `DistortEffects` effect factories. */
    distortEffects: typeof DistortEffects;
    /** The `ExpressionControlsEffects` effect factories. */
    expressionControlsEffects: typeof ExpressionControlsEffects;
    /** The `GenerateEffects` effect factories. */
    generateEffects: typeof GenerateEffects;
    /** The `ImmersiveVideoEffects` effect factories. */
    immersiveVideoEffects: typeof ImmersiveVideoEffects;
    /** The `KeyingEffects` effect factories. */
    keyingEffects: typeof KeyingEffects;
    /** The `MatteEffects` effect factories. */
    matteEffects: typeof MatteEffects;
    /** The `NoiseGrainEffects` effect factories. */
    noiseGrainEffects: typeof NoiseGrainEffects;
    /** The `ObsoleteEffects` effect factories. */
    obsoleteEffects: typeof ObsoleteEffects;
    /** The `PaintEffects` effect factories. */
    paintEffects: typeof PaintEffects;
    /** The `PerspectiveEffects` effect factories. */
    perspectiveEffects: typeof PerspectiveEffects;
    /** The `SimulationEffects` effect factories. */
    simulationEffects: typeof SimulationEffects;
    /** The `StylizeEffects` effect factories. */
    stylizeEffects: typeof StylizeEffects;
    /** The `TextEffects` effect factories. */
    textEffects: typeof TextEffects;
    /** The `ThreeDChannelEffects` effect factories. */
    threeDChannelEffects: typeof ThreeDChannelEffects;
    /** The `TimeEffects` effect factories. */
    timeEffects: typeof TimeEffects;
    /** The `TransitionEffects` effect factories. */
    transitionEffects: typeof TransitionEffects;
    /** The `UtilityEffects` effect factories. */
    utilityEffects: typeof UtilityEffects;
}

/**
 * Builds the runtime client over a transport. Defaults to the shared stateless
 * native bridge; pass a `Configuration` (e.g. an HTTP one) to talk to
 * `osb-server` instead, and to use as the fallback configuration for `create`.
 */
export function createClient(
    configuration?: Configuration,
    context?: IOContext | 'native' | 'memory'
): Client {
    // Resolve and install the shared host-backed IO early for every library class.
    resolveIO(context);

    return {
        version: (): string => engineVersion(),
        helpers: Helpers,
        create<T>(
            first: StoryboardOptions | StoryboardCallback<T> | number,
            second?: StoryboardCallback<T> | number,
            third?: StoryboardCallback<T>
        ): T {
            return createStoryboardWithConfiguration(configuration, first, second, third);
        },
        color: Color,
        command: Command,
        engine: Engine,
        math: Math,
        vector2: Vector2Client,
        vector3: Vector3Client,
        vector4: Vector4Client,
        matrix4: Matrix4Client,
        quaternion: QuaternionClient,
        box2: Box2Client,
        curve: Curve,
        diagnostics: Diagnostics,
        easing: Easing,
        keyframe: Keyframe,
        optimize: Optimize,
        orientation: Orientation,
        loop: Loop,
        image: Image,
        imageGen: ImageGen,
        media: Media,
        timelineContext: TimelineContext,
        timeline: Timeline,
        parsing: Parsing,
        origin: Origin,
        storyboardField: StoryboardField,
        osuPlayfield: OsuPlayfield,
        subdivision: Subdivision,
        procedural: Procedural,
        text: Text,
        io: IO,
        sqlite: Sqlite,
        afterEffects: AfterEffects,
        importPlan: ImportPlan,
        assets: Assets,
        project: Project,
        scriptgen: Scriptgen,
        mask: Mask,
        render: Render,
        adapter: Adapter,
        audioEffects: AudioEffects,
        blurSharpenEffects: BlurSharpenEffects,
        channelEffects: ChannelEffects,
        colorCorrectionEffects: ColorCorrectionEffects,
        distortEffects: DistortEffects,
        expressionControlsEffects: ExpressionControlsEffects,
        generateEffects: GenerateEffects,
        immersiveVideoEffects: ImmersiveVideoEffects,
        keyingEffects: KeyingEffects,
        matteEffects: MatteEffects,
        noiseGrainEffects: NoiseGrainEffects,
        obsoleteEffects: ObsoleteEffects,
        paintEffects: PaintEffects,
        perspectiveEffects: PerspectiveEffects,
        simulationEffects: SimulationEffects,
        stylizeEffects: StylizeEffects,
        textEffects: TextEffects,
        threeDChannelEffects: ThreeDChannelEffects,
        timeEffects: TimeEffects,
        transitionEffects: TransitionEffects,
        utilityEffects: UtilityEffects,
    };
}

// Re-export the stateless surface explicitly: the runtime exports above already
// include the generated models/options, and star-exporting `core` as well would
// make shared names (such as `Beatmap` or `Scene2d`) ambiguous in both JS and
// `.d.ts` output.
export {
    Engine,
    EngineColor,
    EngineCommand,
    EngineEasing,
    EngineKeyframe,
    EngineMath,
    EngineOrigin,
    EngineOsuPlayfield,
    EngineStoryboardField,
    EngineTimeline,
    CoreColor,
    CoreCommand,
    CoreEasing,
    CoreKeyframe,
    CoreMath,
    CoreVector2,
    CoreVector3,
    CoreVector4,
    CoreMatrix4,
    CoreQuaternion,
    CoreBox2,
    CoreOrigin,
    CoreOsuPlayfield,
    CoreStoryboardField,
    CoreTimeline,
    Curve,
    Parsing,
} from '../core/api';
export { FetchError, RequiredError, ResponseError } from '../generated/runtime';
export type { BridgeExec } from '../interceptor';
export {
    bridgeFetch,
    nativeConfiguration,
    nativeFetch,
    runtimeConfiguration,
    runtimeFetch,
} from '../interceptor';

export type { ProgressCallback, ProgressEvent } from '../progress';
export { RawClient, RawGenerator, RawSession, TypedSession } from '@tochii/osb-sdk-wasm/runtime';
export { decodeWireFrames, encodeWireValue, type RawFrame } from '@tochii/osb-sdk-wasm/runtime';
