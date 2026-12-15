import { GeneratorAPI } from '../../api/GeneratorAPI';
import type { Beatmap } from '../../models/Beatmap';
import type { BeatmapsResult } from '../../models/BeatmapsResult';
import type { BitmapInfo } from '../../models/BitmapInfo';
import type { Camera3dKind } from '../../models/Camera3dKind';
import type { ControlPoint } from '../../models/ControlPoint';
import type { ControlPointsResult } from '../../models/ControlPointsResult';
import type { Easing } from '../../models/Easing';
import type { FftResult } from '../../models/FftResult';
import type { GeneratorContextInfo } from '../../models/GeneratorContextInfo';
import type { HitObjectsResult } from '../../models/HitObjectsResult';
import type { IntResult } from '../../models/IntResult';
import type { LayerHandle } from '../../models/LayerHandle';
import type { LoadBeatmapResult } from '../../models/LoadBeatmapResult';
import type { Node3dInput } from '../../models/Node3dInput';
import type { OsbLayer } from '../../models/OsbLayer';
import type { OsbOrigin } from '../../models/OsbOrigin';
import type { SceneCameraValue } from '../../models/SceneCameraValue';
import type { SceneInput } from '../../models/SceneInput';
import type { SceneKind } from '../../models/SceneKind';
import type { SceneNodeValue } from '../../models/SceneNodeValue';
import type { SeedResult } from '../../models/SeedResult';
import type { Storyboard } from '../../models/Storyboard';
import type { TimingPointsResult } from '../../models/TimingPointsResult';
import type { TimingTicksResult } from '../../models/TimingTicksResult';
import type { BeatmapNameOptions, FftFrequencyOptions, GeneratorCameraCreateOptions, GeneratorContextOptions, GeneratorNodeCreateOptions, GeneratorSegmentOptions, GeneratorSpriteCreateOptions, GetFftOptions, LayerHandleOptions, Line3dCreateOptions, Mesh3dCreateOptions, PathOptions, RandomIntOptions, RandomOptions, RandomSeedOptions, SceneCreateOptions, SceneGenerateOptions, TextOptions, TimeOptions, TimingTickSpanOptions, Triangle3dCreateOptions } from '../options';
import { isBeatmapNameOptions, isFftFrequencyOptions, isGeneratorCameraCreateOptions, isGeneratorContextOptions, isGeneratorNodeCreateOptions, isGeneratorSegmentOptions, isGeneratorSpriteCreateOptions, isGetFftOptions, isLayerHandleOptions, isLine3dCreateOptions, isMesh3dCreateOptions, isPathOptions, isRandomIntOptions, isRandomOptions, isRandomSeedOptions, isSceneCreateOptions, isSceneGenerateOptions, isTextOptions, isTimeOptions, isTimingTickSpanOptions, isTriangle3dCreateOptions } from '../options';

/**
 * The osbClient `Generator` client.
 */
export class Generator {
    /**
     * Creates a new `Generator` client.
     */
    constructor(private readonly api: GeneratorAPI) {}

    /**
     * Returns whether `value` is a `Generator` instance.
     */
    static instanceOf(value: unknown): value is Generator {
        return value instanceof Generator;
    }

    /**
     * Acknowledged
     *
     * @param path The input file path.
     *
     * @returns Acknowledged
     */
    async addDependency(path: string): Promise<void>;
    /**
     * Acknowledged
     *
     * @param options A request carrying a single file path.
     *
     * @returns Acknowledged
     */
    async addDependency(options: PathOptions): Promise<void>;
    /**
     * Acknowledged
     *
     * @param options A request carrying a single file path.
     *
     * @returns Acknowledged
     */
    async addDependency(optionsOrPath?: PathOptions | string): Promise<void> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        await this.api.addDependency(options);
    }

    /**
     * The loaded audio duration in milliseconds
     *
     * @returns The loaded audio duration in milliseconds
     */
    async audioDuration(): Promise<number> {
        return (await this.api.audioDuration()).audioDuration;
    }

    /**
     * The loaded beatmap, or null
     *
     * @returns The loaded beatmap, or null
     */
    async beatmap(): Promise<Beatmap> {
        return this.api.beatmap();
    }

    /**
     * The number of loaded beatmaps
     *
     * @returns The number of loaded beatmaps
     */
    async beatmapCount(): Promise<number> {
        return (await this.api.beatmapCount()).value;
    }

    /**
     * The loaded beatmaps
     *
     * @returns The loaded beatmaps
     */
    async beatmaps(): Promise<BeatmapsResult> {
        return this.api.beatmaps();
    }

    /**
     * Acknowledged
     *
     * @returns Acknowledged
     */
    async beginTransaction(): Promise<void> {
        await this.api.beginTransaction();
    }

    /**
     * Whether a transaction was committed
     *
     * @returns Whether a transaction was committed
     */
    async commitTransaction(): Promise<boolean> {
        return (await this.api.commitTransaction()).value;
    }

    /**
     * The updated generator context metadata
     *
     * @returns The updated generator context metadata
     */
    async configureContext(): Promise<GeneratorContextInfo>;
    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null): Promise<GeneratorContextInfo>;
    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     * @param mapsetPath The mapset root directory.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, mapsetPath: string | null): Promise<GeneratorContextInfo>;
    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, mapsetPath: string | null, multithreaded: boolean | null): Promise<GeneratorContextInfo>;
    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null): Promise<GeneratorContextInfo>;
    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null): Promise<GeneratorContextInfo>;
    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     * @param randomSeed Optionally reseed the deterministic RNG.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null): Promise<GeneratorContextInfo>;
    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     * @param randomSeed Optionally reseed the deterministic RNG.
     * @param storyboardFolder The storyboard folder name.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null, storyboardFolder: string | null): Promise<GeneratorContextInfo>;
    /**
     * The updated generator context metadata
     *
     * @param options Configure generator context paths and metadata.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(options: GeneratorContextOptions): Promise<GeneratorContextInfo>;
    /**
     * The updated generator context metadata
     *
     * @param options Configure generator context paths and metadata.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(optionsOrBaseName?: GeneratorContextOptions | string | null, mapsetPath?: string | null, multithreaded?: boolean | null, name?: string | null, projectPath?: string | null, randomSeed?: number | null, storyboardFolder?: string | null): Promise<GeneratorContextInfo> {
        const options: GeneratorContextOptions = isGeneratorContextOptions(optionsOrBaseName)
            ? optionsOrBaseName
            : ({ baseName: optionsOrBaseName, mapsetPath: mapsetPath, multithreaded: multithreaded, name: name, projectPath: projectPath, randomSeed: randomSeed, storyboardFolder: storyboardFolder } as GeneratorContextOptions);
        return this.api.configureContext(options);
    }

    /**
     * The generator context metadata
     *
     * @returns The generator context metadata
     */
    async contextInfo(): Promise<GeneratorContextInfo> {
        return this.api.contextInfo();
    }

    /**
     * The active control point, or null
     *
     * @param time The time in milliseconds.
     *
     * @returns The active control point, or null
     */
    async controlPointAt(time: number): Promise<ControlPoint>;
    /**
     * The active control point, or null
     *
     * @param options A time query.
     *
     * @returns The active control point, or null
     */
    async controlPointAt(options: TimeOptions): Promise<ControlPoint>;
    /**
     * The active control point, or null
     *
     * @param options A time query.
     *
     * @returns The active control point, or null
     */
    async controlPointAt(optionsOrTime?: TimeOptions | number): Promise<ControlPoint> {
        const options: TimeOptions = isTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as TimeOptions);
        return this.api.controlPointAt(options);
    }

    /**
     * The active beatmap's control points
     *
     * @returns The active beatmap's control points
     */
    async controlPoints(): Promise<ControlPointsResult> {
        return this.api.controlPoints();
    }

    /**
     * A new 2D or 3D camera value
     *
     * @param dimension The scene dimension.
     *
     * @returns A new 2D or 3D camera value
     */
    async createCamera(dimension: SceneKind): Promise<SceneCameraValue>;
    /**
     * A new 2D or 3D camera value
     *
     * @param dimension The scene dimension.
     * @param kind The `kind` value.
     *
     * @returns A new 2D or 3D camera value
     */
    async createCamera(dimension: SceneKind, kind: Camera3dKind | null): Promise<SceneCameraValue>;
    /**
     * A new 2D or 3D camera value
     *
     * @param options A `Generator.createCamera` request.
     *
     * @returns A new 2D or 3D camera value
     */
    async createCamera(options: GeneratorCameraCreateOptions): Promise<SceneCameraValue>;
    /**
     * A new 2D or 3D camera value
     *
     * @param options A `Generator.createCamera` request.
     *
     * @returns A new 2D or 3D camera value
     */
    async createCamera(optionsOrDimension?: GeneratorCameraCreateOptions | SceneKind, kind?: Camera3dKind | null): Promise<SceneCameraValue> {
        const options: GeneratorCameraCreateOptions = isGeneratorCameraCreateOptions(optionsOrDimension)
            ? optionsOrDimension
            : ({ dimension: optionsOrDimension, kind: kind } as GeneratorCameraCreateOptions);
        return this.api.createCamera(options);
    }

    /**
     * The layer handle
     *
     * @param name The layer name.
     *
     * @returns The layer handle
     */
    async createLayer(name: string): Promise<number>;
    /**
     * The layer handle
     *
     * @param options Resolve (or create) a layer by name.
     *
     * @returns The layer handle
     */
    async createLayer(options: LayerHandleOptions): Promise<number>;
    /**
     * The layer handle
     *
     * @param options Resolve (or create) a layer by name.
     *
     * @returns The layer handle
     */
    async createLayer(optionsOrName?: LayerHandleOptions | string): Promise<number> {
        const options: LayerHandleOptions = isLayerHandleOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as LayerHandleOptions);
        return (await this.api.createLayer(options)).layer;
    }

    /**
     * A new 3D line node
     *
     * @param texturePath The line texture path.
     *
     * @returns A new 3D line node
     */
    async createLine(texturePath: string): Promise<Node3dInput>;
    /**
     * A new 3D line node
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D line node
     */
    async createLine(texturePath: string, bitmapSize: number[] | null): Promise<Node3dInput>;
    /**
     * A new 3D line node
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @returns A new 3D line node
     */
    async createLine(texturePath: string, bitmapSize: number[] | null, origin: number | null): Promise<Node3dInput>;
    /**
     * A new 3D line node
     *
     * @param options A `Line3d.create` request.
     *
     * @returns A new 3D line node
     */
    async createLine(options: Line3dCreateOptions): Promise<Node3dInput>;
    /**
     * A new 3D line node
     *
     * @param options A `Line3d.create` request.
     *
     * @returns A new 3D line node
     */
    async createLine(optionsOrTexturePath?: Line3dCreateOptions | string, bitmapSize?: number[] | null, origin?: number | null): Promise<Node3dInput> {
        const options: Line3dCreateOptions = isLine3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin } as Line3dCreateOptions);
        return this.api.createLine(options);
    }

    /**
     * A new 3D mesh node
     *
     * @returns A new 3D mesh node
     */
    async createMesh(): Promise<Node3dInput>;
    /**
     * A new 3D mesh node
     *
     * @param name A label for debugging.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(name: string | null): Promise<Node3dInput>;
    /**
     * A new 3D mesh node
     *
     * @param options A `Mesh3d.create` request.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(options: Mesh3dCreateOptions): Promise<Node3dInput>;
    /**
     * A new 3D mesh node
     *
     * @param options A `Mesh3d.create` request.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(optionsOrName?: Mesh3dCreateOptions | string | null): Promise<Node3dInput> {
        const options: Mesh3dCreateOptions = isMesh3dCreateOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as Mesh3dCreateOptions);
        return this.api.createMesh(options);
    }

    /**
     * A new 2D or 3D node value
     *
     * @param dimension The scene dimension.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(dimension: SceneKind): Promise<SceneNodeValue>;
    /**
     * A new 2D or 3D node value
     *
     * @param dimension The scene dimension.
     * @param layer The `layer` value.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(dimension: SceneKind, layer: OsbLayer | null): Promise<SceneNodeValue>;
    /**
     * A new 2D or 3D node value
     *
     * @param dimension The scene dimension.
     * @param layer The `layer` value.
     * @param name A label for debugging.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(dimension: SceneKind, layer: OsbLayer | null, name: string | null): Promise<SceneNodeValue>;
    /**
     * A new 2D or 3D node value
     *
     * @param options A `Generator.createNode` request.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(options: GeneratorNodeCreateOptions): Promise<SceneNodeValue>;
    /**
     * A new 2D or 3D node value
     *
     * @param options A `Generator.createNode` request.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(optionsOrDimension?: GeneratorNodeCreateOptions | SceneKind, layer?: OsbLayer | null, name?: string | null): Promise<SceneNodeValue> {
        const options: GeneratorNodeCreateOptions = isGeneratorNodeCreateOptions(optionsOrDimension)
            ? optionsOrDimension
            : ({ dimension: optionsOrDimension, layer: layer, name: name } as GeneratorNodeCreateOptions);
        return this.api.createNode(options);
    }

    /**
     * An empty scene value
     *
     * @param kind The dimension of the empty scene.
     *
     * @returns An empty scene value
     */
    async createScene(kind: SceneKind): Promise<SceneInput>;
    /**
     * An empty scene value
     *
     * @param options A `Generator.createScene` request: the scene dimension.
     *
     * @returns An empty scene value
     */
    async createScene(options: SceneCreateOptions): Promise<SceneInput>;
    /**
     * An empty scene value
     *
     * @param options A `Generator.createScene` request: the scene dimension.
     *
     * @returns An empty scene value
     */
    async createScene(optionsOrKind?: SceneCreateOptions | SceneKind): Promise<SceneInput> {
        const options: SceneCreateOptions = isSceneCreateOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind } as SceneCreateOptions);
        return this.api.createScene(options);
    }

    /**
     * The new segment handle
     *
     * @param parent The parent layer handle.
     *
     * @returns The new segment handle
     */
    async createSegment(parent: LayerHandle): Promise<number>;
    /**
     * The new segment handle
     *
     * @param options A `Generator.createSegment` request.
     *
     * @returns The new segment handle
     */
    async createSegment(options: GeneratorSegmentOptions): Promise<number>;
    /**
     * The new segment handle
     *
     * @param options A `Generator.createSegment` request.
     *
     * @returns The new segment handle
     */
    async createSegment(optionsOrParent?: GeneratorSegmentOptions | LayerHandle): Promise<number> {
        const options: GeneratorSegmentOptions = isGeneratorSegmentOptions(optionsOrParent)
            ? optionsOrParent
            : ({ parent: optionsOrParent } as GeneratorSegmentOptions);
        return (await this.api.createSegment(options)).layer;
    }

    /**
     * A new 2D or 3D sprite node value
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(dimension: SceneKind, texturePath: string): Promise<SceneNodeValue>;
    /**
     * A new 2D or 3D sprite node value
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null): Promise<SceneNodeValue>;
    /**
     * A new 2D or 3D sprite node value
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The `origin` value.
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, origin: OsbOrigin | null): Promise<SceneNodeValue>;
    /**
     * A new 2D or 3D sprite node value
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The `origin` value.
     * @param origin3d The 3D anchor origin id (used for `scene3d`).
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, origin: OsbOrigin | null, origin3d: number | null): Promise<SceneNodeValue>;
    /**
     * A new 2D or 3D sprite node value
     *
     * @param options A `Generator.createSprite` request.
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(options: GeneratorSpriteCreateOptions): Promise<SceneNodeValue>;
    /**
     * A new 2D or 3D sprite node value
     *
     * @param options A `Generator.createSprite` request.
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(optionsOrDimension?: GeneratorSpriteCreateOptions | SceneKind, texturePath?: string, additive?: boolean | null, origin?: OsbOrigin | null, origin3d?: number | null): Promise<SceneNodeValue> {
        const options: GeneratorSpriteCreateOptions = isGeneratorSpriteCreateOptions(optionsOrDimension)
            ? optionsOrDimension
            : ({ dimension: optionsOrDimension, texturePath: texturePath, additive: additive, origin: origin, origin3d: origin3d } as GeneratorSpriteCreateOptions);
        return this.api.createSprite(options);
    }

    /**
     * A new 3D triangle node
     *
     * @param texturePath The triangle texture path.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(texturePath: string): Promise<Node3dInput>;
    /**
     * A new 3D triangle node
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null): Promise<Node3dInput>;
    /**
     * A new 3D triangle node
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null, origin: number | null): Promise<Node3dInput>;
    /**
     * A new 3D triangle node
     *
     * @param options A `Triangle3d.create` request.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(options: Triangle3dCreateOptions): Promise<Node3dInput>;
    /**
     * A new 3D triangle node
     *
     * @param options A `Triangle3d.create` request.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(optionsOrTexturePath?: Triangle3dCreateOptions | string, bitmapSize?: number[] | null, origin?: number | null): Promise<Node3dInput> {
        const options: Triangle3dCreateOptions = isTriangle3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin } as Triangle3dCreateOptions);
        return this.api.createTriangle(options);
    }

    /**
     * An empty world value
     *
     * @param kind The dimension of the empty scene.
     *
     * @returns An empty world value
     */
    async createWorld(kind: SceneKind): Promise<SceneInput>;
    /**
     * An empty world value
     *
     * @param options A `Generator.createScene` request: the scene dimension.
     *
     * @returns An empty world value
     */
    async createWorld(options: SceneCreateOptions): Promise<SceneInput>;
    /**
     * An empty world value
     *
     * @param options A `Generator.createScene` request: the scene dimension.
     *
     * @returns An empty world value
     */
    async createWorld(optionsOrKind?: SceneCreateOptions | SceneKind): Promise<SceneInput> {
        const options: SceneCreateOptions = isSceneCreateOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind } as SceneCreateOptions);
        return this.api.createWorld(options);
    }

    /**
     * The built storyboard model
     *
     * @returns The built storyboard model
     */
    async generate(): Promise<Storyboard> {
        return this.api.generate();
    }

    /**
     * The baked storyboard model
     *
     * @param scene The 2D or 3D scene.
     *
     * @returns The baked storyboard model
     */
    async generateScene(scene: SceneInput): Promise<Storyboard>;
    /**
     * The baked storyboard model
     *
     * @param options A `Generator.generateScene` request: the scene to bake.
     *
     * @returns The baked storyboard model
     */
    async generateScene(options: SceneGenerateOptions): Promise<Storyboard>;
    /**
     * The baked storyboard model
     *
     * @param options A `Generator.generateScene` request: the scene to bake.
     *
     * @returns The baked storyboard model
     */
    async generateScene(optionsOrScene?: SceneGenerateOptions | SceneInput): Promise<Storyboard> {
        const options: SceneGenerateOptions = isSceneGenerateOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene } as SceneGenerateOptions);
        return this.api.generateScene(options);
    }

    /**
     * The named beatmap, or null
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @returns The named beatmap, or null
     */
    async getBeatmap(name: string): Promise<Beatmap>;
    /**
     * The named beatmap, or null
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns The named beatmap, or null
     */
    async getBeatmap(options: BeatmapNameOptions): Promise<Beatmap>;
    /**
     * The named beatmap, or null
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns The named beatmap, or null
     */
    async getBeatmap(optionsOrName?: BeatmapNameOptions | string): Promise<Beatmap> {
        const options: BeatmapNameOptions = isBeatmapNameOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as BeatmapNameOptions);
        return this.api.getBeatmap(options);
    }

    /**
     * The image dimensions at an arbitrary path
     *
     * @param path The input file path.
     *
     * @returns The image dimensions at an arbitrary path
     */
    async getBitmap(path: string): Promise<BitmapInfo>;
    /**
     * The image dimensions at an arbitrary path
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image dimensions at an arbitrary path
     */
    async getBitmap(options: PathOptions): Promise<BitmapInfo>;
    /**
     * The image dimensions at an arbitrary path
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image dimensions at an arbitrary path
     */
    async getBitmap(optionsOrPath?: PathOptions | string): Promise<BitmapInfo> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return this.api.getBitmap(options);
    }

    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number): Promise<FftResult>;
    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null): Promise<FftResult>;
    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null): Promise<FftResult>;
    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null): Promise<FftResult>;
    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null): Promise<FftResult>;
    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null): Promise<FftResult>;
    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null): Promise<FftResult>;
    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     * @param splitChannels Whether to duplicate each bin into separate channel values.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null): Promise<FftResult>;
    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     * @param splitChannels Whether to duplicate each bin into separate channel values.
     * @param stretch Spectrum stretch factor (1.0 by default).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null, stretch: number | null): Promise<FftResult>;
    /**
     * The FFT magnitudes
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @returns The FFT magnitudes
     */
    async getFft(options: GetFftOptions): Promise<FftResult>;
    /**
     * The FFT magnitudes
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @returns The FFT magnitudes
     */
    async getFft(optionsOrTime?: GetFftOptions | number, magnitudes?: number, cutoff?: number | null, easing?: Easing | null, floatingPointValues?: number | null, frequencyCutoff?: number | null, lengthMultiplier?: number | null, path?: string | null, splitChannels?: boolean | null, stretch?: number | null): Promise<FftResult> {
        const options: GetFftOptions = isGetFftOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime, magnitudes: magnitudes, cutoff: cutoff, easing: easing, floatingPointValues: floatingPointValues, frequencyCutoff: frequencyCutoff, lengthMultiplier: lengthMultiplier, path: path, splitChannels: splitChannels, stretch: stretch } as GetFftOptions);
        return this.api.getFft(options);
    }

    /**
     * The FFT frequency in hertz
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(): Promise<number>;
    /**
     * The FFT frequency in hertz
     *
     * @param customFrequency A positive custom frequency override in hertz.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(customFrequency: number | null): Promise<number>;
    /**
     * The FFT frequency in hertz
     *
     * @param customFrequency A positive custom frequency override in hertz.
     * @param path Optional audio path (relative to the mapset root) to inspect.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(customFrequency: number | null, path: string | null): Promise<number>;
    /**
     * The FFT frequency in hertz
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(options: FftFrequencyOptions): Promise<number>;
    /**
     * The FFT frequency in hertz
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(optionsOrCustomFrequency?: FftFrequencyOptions | number | null, path?: string | null): Promise<number> {
        const options: FftFrequencyOptions = isFftFrequencyOptions(optionsOrCustomFrequency)
            ? optionsOrCustomFrequency
            : ({ customFrequency: optionsOrCustomFrequency, path: path } as FftFrequencyOptions);
        return (await this.api.getFftFrequency(options)).value;
    }

    /**
     * The layer handle
     *
     * @param name The layer name.
     *
     * @returns The layer handle
     */
    async getLayer(name: string): Promise<number>;
    /**
     * The layer handle
     *
     * @param options Resolve (or create) a layer by name.
     *
     * @returns The layer handle
     */
    async getLayer(options: LayerHandleOptions): Promise<number>;
    /**
     * The layer handle
     *
     * @param options Resolve (or create) a layer by name.
     *
     * @returns The layer handle
     */
    async getLayer(optionsOrName?: LayerHandleOptions | string): Promise<number> {
        const options: LayerHandleOptions = isLayerHandleOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as LayerHandleOptions);
        return (await this.api.getLayer(options)).layer;
    }

    /**
     * The mapset image dimensions
     *
     * @param path The input file path.
     *
     * @returns The mapset image dimensions
     */
    async getMapsetBitmap(path: string): Promise<BitmapInfo>;
    /**
     * The mapset image dimensions
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset image dimensions
     */
    async getMapsetBitmap(options: PathOptions): Promise<BitmapInfo>;
    /**
     * The mapset image dimensions
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset image dimensions
     */
    async getMapsetBitmap(optionsOrPath?: PathOptions | string): Promise<BitmapInfo> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return this.api.getMapsetBitmap(options);
    }

    /**
     * The project image dimensions
     *
     * @param path The input file path.
     *
     * @returns The project image dimensions
     */
    async getProjectBitmap(path: string): Promise<BitmapInfo>;
    /**
     * The project image dimensions
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project image dimensions
     */
    async getProjectBitmap(options: PathOptions): Promise<BitmapInfo>;
    /**
     * The project image dimensions
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project image dimensions
     */
    async getProjectBitmap(optionsOrPath?: PathOptions | string): Promise<BitmapInfo> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return this.api.getProjectBitmap(options);
    }

    /**
     * The active beatmap's hit objects
     *
     * @returns The active beatmap's hit objects
     */
    async hitObjects(): Promise<HitObjectsResult> {
        return this.api.hitObjects();
    }

    /**
     * The sprite count after import
     *
     * @param text The text payload.
     *
     * @returns The sprite count after import
     */
    async importOsb(text: string): Promise<number>;
    /**
     * The sprite count after import
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The sprite count after import
     */
    async importOsb(options: TextOptions): Promise<number>;
    /**
     * The sprite count after import
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The sprite count after import
     */
    async importOsb(optionsOrText?: TextOptions | string): Promise<number> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        return (await this.api.importOsb(options)).spriteCount;
    }

    /**
     * Whether the path is a registered dependency
     *
     * @param path The input file path.
     *
     * @returns Whether the path is a registered dependency
     */
    async isWatched(path: string): Promise<boolean>;
    /**
     * Whether the path is a registered dependency
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a registered dependency
     */
    async isWatched(options: PathOptions): Promise<boolean>;
    /**
     * Whether the path is a registered dependency
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a registered dependency
     */
    async isWatched(optionsOrPath?: PathOptions | string): Promise<boolean> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return (await this.api.isWatched(options)).value;
    }

    /**
     * The layer handle
     *
     * @param name The layer name.
     *
     * @returns The layer handle
     */
    async layerHandle(name: string): Promise<number>;
    /**
     * The layer handle
     *
     * @param options Resolve (or create) a layer by name.
     *
     * @returns The layer handle
     */
    async layerHandle(options: LayerHandleOptions): Promise<number>;
    /**
     * The layer handle
     *
     * @param options Resolve (or create) a layer by name.
     *
     * @returns The layer handle
     */
    async layerHandle(optionsOrName?: LayerHandleOptions | string): Promise<number> {
        const options: LayerHandleOptions = isLayerHandleOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as LayerHandleOptions);
        return (await this.api.layerHandle(options)).layer;
    }

    /**
     * The loaded audio duration in milliseconds
     *
     * @param path The input file path.
     *
     * @returns The loaded audio duration in milliseconds
     */
    async loadAudio(path: string): Promise<number>;
    /**
     * The loaded audio duration in milliseconds
     *
     * @param options A request carrying a single file path.
     *
     * @returns The loaded audio duration in milliseconds
     */
    async loadAudio(options: PathOptions): Promise<number>;
    /**
     * The loaded audio duration in milliseconds
     *
     * @param options A request carrying a single file path.
     *
     * @returns The loaded audio duration in milliseconds
     */
    async loadAudio(optionsOrPath?: PathOptions | string): Promise<number> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return (await this.api.loadAudio(options)).audioDuration;
    }

    /**
     * A summary of the loaded beatmap
     *
     * @param text The text payload.
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmap(text: string): Promise<LoadBeatmapResult>;
    /**
     * A summary of the loaded beatmap
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmap(options: TextOptions): Promise<LoadBeatmapResult>;
    /**
     * A summary of the loaded beatmap
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmap(optionsOrText?: TextOptions | string): Promise<LoadBeatmapResult> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        return this.api.loadBeatmap(options);
    }

    /**
     * A summary of the loaded beatmap
     *
     * @param path The input file path.
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmapFile(path: string): Promise<LoadBeatmapResult>;
    /**
     * A summary of the loaded beatmap
     *
     * @param options A request carrying a single file path.
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmapFile(options: PathOptions): Promise<LoadBeatmapResult>;
    /**
     * A summary of the loaded beatmap
     *
     * @param options A request carrying a single file path.
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmapFile(optionsOrPath?: PathOptions | string): Promise<LoadBeatmapResult> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return this.api.loadBeatmapFile(options);
    }

    /**
     * The beatmaps loaded from the mapset directory
     *
     * @param path The input file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    async loadMapset(path: string): Promise<BeatmapsResult>;
    /**
     * The beatmaps loaded from the mapset directory
     *
     * @param options A request carrying a single file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    async loadMapset(options: PathOptions): Promise<BeatmapsResult>;
    /**
     * The beatmaps loaded from the mapset directory
     *
     * @param options A request carrying a single file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    async loadMapset(optionsOrPath?: PathOptions | string): Promise<BeatmapsResult> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return this.api.loadMapset(options);
    }

    /**
     * Acknowledged
     *
     * @param text The text payload.
     *
     * @returns Acknowledged
     */
    async log(text: string): Promise<void>;
    /**
     * Acknowledged
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Acknowledged
     */
    async log(options: TextOptions): Promise<void>;
    /**
     * Acknowledged
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Acknowledged
     */
    async log(optionsOrText?: TextOptions | string): Promise<void> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        await this.api.log(options);
    }

    /**
     * The generator log text
     *
     * @returns The generator log text
     */
    async logText(): Promise<string> {
        return (await this.api.logText()).value;
    }

    /**
     * A deterministic random value
     *
     * @param max The exclusive upper bound.
     * @param min The inclusive lower bound.
     *
     * @returns A deterministic random value
     */
    async random(max: number, min: number): Promise<number>;
    /**
     * A deterministic random value
     *
     * @param options A deterministic random request.
     *
     * @returns A deterministic random value
     */
    async random(options: RandomOptions): Promise<number>;
    /**
     * A deterministic random value
     *
     * @param options A deterministic random request.
     *
     * @returns A deterministic random value
     */
    async random(optionsOrMax?: RandomOptions | number, min?: number): Promise<number> {
        const options: RandomOptions = isRandomOptions(optionsOrMax)
            ? optionsOrMax
            : ({ max: optionsOrMax, min: min } as RandomOptions);
        return (await this.api.random(options)).value;
    }

    /**
     * A deterministic random integer in min..max
     *
     * @param max The exclusive upper bound.
     * @param min The inclusive lower bound.
     *
     * @returns A deterministic random integer in min..max
     */
    async randomInt(max: number, min: number): Promise<IntResult>;
    /**
     * A deterministic random integer in min..max
     *
     * @param options An integer random request (`min..max` with an exclusive upper bound).
     *
     * @returns A deterministic random integer in min..max
     */
    async randomInt(options: RandomIntOptions): Promise<IntResult>;
    /**
     * A deterministic random integer in min..max
     *
     * @param options An integer random request (`min..max` with an exclusive upper bound).
     *
     * @returns A deterministic random integer in min..max
     */
    async randomInt(optionsOrMax?: RandomIntOptions | number, min?: number): Promise<IntResult> {
        const options: RandomIntOptions = isRandomIntOptions(optionsOrMax)
            ? optionsOrMax
            : ({ max: optionsOrMax, min: min } as RandomIntOptions);
        return this.api.randomInt(options);
    }

    /**
     * The current RNG seed
     *
     * @returns The current RNG seed
     */
    async randomSeed(): Promise<SeedResult> {
        return this.api.randomSeed();
    }

    /**
     * The mapset file's text contents
     *
     * @param path The input file path.
     *
     * @returns The mapset file's text contents
     */
    async readMapsetFile(path: string): Promise<string>;
    /**
     * The mapset file's text contents
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset file's text contents
     */
    async readMapsetFile(options: PathOptions): Promise<string>;
    /**
     * The mapset file's text contents
     *
     * @param options A request carrying a single file path.
     *
     * @returns The mapset file's text contents
     */
    async readMapsetFile(optionsOrPath?: PathOptions | string): Promise<string> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return (await this.api.readMapsetFile(options)).value;
    }

    /**
     * The project file's text contents
     *
     * @param path The input file path.
     *
     * @returns The project file's text contents
     */
    async readProjectFile(path: string): Promise<string>;
    /**
     * The project file's text contents
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project file's text contents
     */
    async readProjectFile(options: PathOptions): Promise<string>;
    /**
     * The project file's text contents
     *
     * @param options A request carrying a single file path.
     *
     * @returns The project file's text contents
     */
    async readProjectFile(optionsOrPath?: PathOptions | string): Promise<string> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return (await this.api.readProjectFile(options)).value;
    }

    /**
     * Whether a transaction was rolled back
     *
     * @returns Whether a transaction was rolled back
     */
    async rollbackTransaction(): Promise<boolean> {
        return (await this.api.rollbackTransaction()).value;
    }

    /**
     * The applied RNG seed
     *
     * @param seed The new RNG seed.
     *
     * @returns The applied RNG seed
     */
    async seed(seed: number): Promise<SeedResult>;
    /**
     * The applied RNG seed
     *
     * @param options Set the deterministic RNG seed.
     *
     * @returns The applied RNG seed
     */
    async seed(options: RandomSeedOptions): Promise<SeedResult>;
    /**
     * The applied RNG seed
     *
     * @param options Set the deterministic RNG seed.
     *
     * @returns The applied RNG seed
     */
    async seed(optionsOrSeed?: RandomSeedOptions | number): Promise<SeedResult> {
        const options: RandomSeedOptions = isRandomSeedOptions(optionsOrSeed)
            ? optionsOrSeed
            : ({ seed: optionsOrSeed } as RandomSeedOptions);
        return this.api.seed(options);
    }

    /**
     * Whether a beatmap with the name exists and is now active
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    async selectBeatmap(name: string): Promise<boolean>;
    /**
     * Whether a beatmap with the name exists and is now active
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    async selectBeatmap(options: BeatmapNameOptions): Promise<boolean>;
    /**
     * Whether a beatmap with the name exists and is now active
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    async selectBeatmap(optionsOrName?: BeatmapNameOptions | string): Promise<boolean> {
        const options: BeatmapNameOptions = isBeatmapNameOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as BeatmapNameOptions);
        return (await this.api.selectBeatmap(options)).value;
    }

    /**
     * Acknowledged
     *
     * @param text The text payload.
     *
     * @returns Acknowledged
     */
    async setLog(text: string): Promise<void>;
    /**
     * Acknowledged
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Acknowledged
     */
    async setLog(options: TextOptions): Promise<void>;
    /**
     * Acknowledged
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Acknowledged
     */
    async setLog(optionsOrText?: TextOptions | string): Promise<void> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        await this.api.setLog(options);
    }

    /**
     * The storyboard sprite count
     *
     * @returns The storyboard sprite count
     */
    async spriteCount(): Promise<number> {
        return (await this.api.spriteCount()).spriteCount;
    }

    /**
     * The built storyboard model
     *
     * @returns The built storyboard model
     */
    async storyboard(): Promise<Storyboard> {
        return this.api.storyboard();
    }

    /**
     * The active red timing point
     *
     * @param time The time in milliseconds.
     *
     * @returns The active red timing point
     */
    async timingPointAt(time: number): Promise<ControlPoint>;
    /**
     * The active red timing point
     *
     * @param options A time query.
     *
     * @returns The active red timing point
     */
    async timingPointAt(options: TimeOptions): Promise<ControlPoint>;
    /**
     * The active red timing point
     *
     * @param options A time query.
     *
     * @returns The active red timing point
     */
    async timingPointAt(optionsOrTime?: TimeOptions | number): Promise<ControlPoint> {
        const options: TimeOptions = isTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as TimeOptions);
        return this.api.timingPointAt(options);
    }

    /**
     * The active beatmap's red timing points
     *
     * @returns The active beatmap's red timing points
     */
    async timingPoints(): Promise<TimingPointsResult> {
        return this.api.timingPoints();
    }

    /**
     * The timing ticks in the requested range
     *
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     * @param startTime The range start time in milliseconds.
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(endTime: number, snapDivisor: number, startTime: number): Promise<TimingTicksResult>;
    /**
     * The timing ticks in the requested range
     *
     * @param options A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(options: TimingTickSpanOptions): Promise<TimingTicksResult>;
    /**
     * The timing ticks in the requested range
     *
     * @param options A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(optionsOrEndTime?: TimingTickSpanOptions | number, snapDivisor?: number, startTime?: number): Promise<TimingTicksResult> {
        const options: TimingTickSpanOptions = isTimingTickSpanOptions(optionsOrEndTime)
            ? optionsOrEndTime
            : ({ endTime: optionsOrEndTime, snapDivisor: snapDivisor, startTime: startTime } as TimingTickSpanOptions);
        return this.api.timingTicks(options);
    }
}
