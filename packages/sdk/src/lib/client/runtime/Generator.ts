import { GeneratorAPI } from '../../api/GeneratorAPI';
import type { Beatmap } from '../../models/Beatmap';
import type { BeatmapsResult } from '../../models/BeatmapsResult';
import type { Camera3dKind } from '../../models/Camera3dKind';
import type { ControlPoint } from '../../models/ControlPoint';
import type { ControlPointsResult } from '../../models/ControlPointsResult';
import type { HitObjectsResult } from '../../models/HitObjectsResult';
import type { LayerHandle } from '../../models/LayerHandle';
import type { LoadBeatmapResult } from '../../models/LoadBeatmapResult';
import type { Node3dInput } from '../../models/Node3dInput';
import type { OsbLayer } from '../../models/OsbLayer';
import type { OsbOrigin } from '../../models/OsbOrigin';
import type { SceneCameraValue } from '../../models/SceneCameraValue';
import type { SceneInput } from '../../models/SceneInput';
import type { SceneKind } from '../../models/SceneKind';
import type { SceneNodeValue } from '../../models/SceneNodeValue';
import type { Storyboard } from '../../models/Storyboard';
import type { TimingPointsResult } from '../../models/TimingPointsResult';
import type { TimingTicksResult } from '../../models/TimingTicksResult';
import type { BeatmapNameOptions, GeneratorCameraCreateOptions, GeneratorNodeCreateOptions, GeneratorSegmentOptions, GeneratorSpriteCreateOptions, LayerHandleOptions, Line3dCreateOptions, Mesh3dCreateOptions, PathOptions, RandomOptions, SceneCreateOptions, SceneGenerateOptions, TextOptions, TimeOptions, TimingTickSpanOptions, Triangle3dCreateOptions } from '../options';
import { isBeatmapNameOptions, isGeneratorCameraCreateOptions, isGeneratorNodeCreateOptions, isGeneratorSegmentOptions, isGeneratorSpriteCreateOptions, isLayerHandleOptions, isLine3dCreateOptions, isMesh3dCreateOptions, isPathOptions, isRandomOptions, isSceneCreateOptions, isSceneGenerateOptions, isTextOptions, isTimeOptions, isTimingTickSpanOptions, isTriangle3dCreateOptions } from '../options';

/**
 * The clean `Generator` client.
 */
export class Generator {
    constructor(private readonly api: GeneratorAPI) {}

    static instanceOf(value: unknown): value is Generator {
        return value instanceof Generator;
    }

    /**
     * Calls the Generator.beatmap bridge operation.
     *
     * @returns The loaded beatmap, or null
     */
    async beatmap(): Promise<Beatmap> {
        return this.api.beatmap();
    }

    /**
     * Calls the Generator.beatmapCount bridge operation.
     *
     * @returns The number of loaded beatmaps
     */
    async beatmapCount(): Promise<number> {
        return (await this.api.beatmapCount()).value;
    }

    /**
     * Calls the Generator.beatmaps bridge operation.
     *
     * @returns The loaded beatmaps
     */
    async beatmaps(): Promise<BeatmapsResult> {
        return this.api.beatmaps();
    }

    /**
     * Calls the Generator.beginTransaction bridge operation.
     *
     * @returns Acknowledged
     */
    async beginTransaction(): Promise<void> {
        await this.api.beginTransaction();
    }

    /**
     * Calls the Generator.commitTransaction bridge operation.
     *
     * @returns Whether a transaction was committed
     */
    async commitTransaction(): Promise<boolean> {
        return (await this.api.commitTransaction()).value;
    }

    /**
     * A time query.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active control point, or null
     */
    async controlPointAt(time: number): Promise<ControlPoint>;
    /**
     * A time query.
     *
     * @param options A time query.
     *
     * @returns The active control point, or null
     */
    async controlPointAt(options: TimeOptions): Promise<ControlPoint>;
    async controlPointAt(optionsOrTime?: TimeOptions | number): Promise<ControlPoint> {
        const options: TimeOptions = isTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as TimeOptions);
        return this.api.controlPointAt(options);
    }

    /**
     * Calls the Generator.controlPoints bridge operation.
     *
     * @returns The active beatmap's control points
     */
    async controlPoints(): Promise<ControlPointsResult> {
        return this.api.controlPoints();
    }

    /**
     * A `Generator.createCamera` request.
     *
     * @param dimension The scene dimension.
     *
     * @returns A new 2D or 3D camera value
     */
    async createCamera(dimension: SceneKind): Promise<SceneCameraValue>;
    /**
     * A `Generator.createCamera` request.
     *
     * @param dimension The scene dimension.
     * @param kind The 3D projection kind (ignored for 2D cameras).
     *
     * @returns A new 2D or 3D camera value
     */
    async createCamera(dimension: SceneKind, kind: Camera3dKind | null): Promise<SceneCameraValue>;
    /**
     * A `Generator.createCamera` request.
     *
     * @param options A `Generator.createCamera` request.
     *
     * @returns A new 2D or 3D camera value
     */
    async createCamera(options: GeneratorCameraCreateOptions): Promise<SceneCameraValue>;
    async createCamera(optionsOrDimension?: GeneratorCameraCreateOptions | SceneKind, kind?: Camera3dKind | null): Promise<SceneCameraValue> {
        const options: GeneratorCameraCreateOptions = isGeneratorCameraCreateOptions(optionsOrDimension)
            ? optionsOrDimension
            : ({ dimension: optionsOrDimension, kind: kind } as GeneratorCameraCreateOptions);
        return this.api.createCamera(options);
    }

    /**
     * Resolve (or create) a layer by name.
     *
     * @param name The layer name.
     *
     * @returns The layer handle
     */
    async createLayer(name: string): Promise<number>;
    /**
     * Resolve (or create) a layer by name.
     *
     * @param options Resolve (or create) a layer by name.
     *
     * @returns The layer handle
     */
    async createLayer(options: LayerHandleOptions): Promise<number>;
    async createLayer(optionsOrName?: LayerHandleOptions | string): Promise<number> {
        const options: LayerHandleOptions = isLayerHandleOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as LayerHandleOptions);
        return (await this.api.createLayer(options)).layer;
    }

    /**
     * A `Line3d.create` request.
     *
     * @param texturePath The line texture path.
     *
     * @returns A new 3D line node
     */
    async createLine(texturePath: string): Promise<Node3dInput>;
    /**
     * A `Line3d.create` request.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D line node
     */
    async createLine(texturePath: string, bitmapSize: number[] | null): Promise<Node3dInput>;
    /**
     * A `Line3d.create` request.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @returns A new 3D line node
     */
    async createLine(texturePath: string, bitmapSize: number[] | null, origin: number | null): Promise<Node3dInput>;
    /**
     * A `Line3d.create` request.
     *
     * @param options A `Line3d.create` request.
     *
     * @returns A new 3D line node
     */
    async createLine(options: Line3dCreateOptions): Promise<Node3dInput>;
    async createLine(optionsOrTexturePath?: Line3dCreateOptions | string, bitmapSize?: number[] | null, origin?: number | null): Promise<Node3dInput> {
        const options: Line3dCreateOptions = isLine3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin } as Line3dCreateOptions);
        return this.api.createLine(options);
    }

    /**
     * A `Mesh3d.create` request.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(): Promise<Node3dInput>;
    /**
     * A `Mesh3d.create` request.
     *
     * @param name A label for debugging.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(name: string | null): Promise<Node3dInput>;
    /**
     * A `Mesh3d.create` request.
     *
     * @param options A `Mesh3d.create` request.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(options: Mesh3dCreateOptions): Promise<Node3dInput>;
    async createMesh(optionsOrName?: Mesh3dCreateOptions | string | null): Promise<Node3dInput> {
        const options: Mesh3dCreateOptions = isMesh3dCreateOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as Mesh3dCreateOptions);
        return this.api.createMesh(options);
    }

    /**
     * A `Generator.createNode` request.
     *
     * @param dimension The scene dimension.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(dimension: SceneKind): Promise<SceneNodeValue>;
    /**
     * A `Generator.createNode` request.
     *
     * @param dimension The scene dimension.
     * @param layer The osu! layer.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(dimension: SceneKind, layer: OsbLayer | null): Promise<SceneNodeValue>;
    /**
     * A `Generator.createNode` request.
     *
     * @param dimension The scene dimension.
     * @param layer The osu! layer.
     * @param name A label for debugging.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(dimension: SceneKind, layer: OsbLayer | null, name: string | null): Promise<SceneNodeValue>;
    /**
     * A `Generator.createNode` request.
     *
     * @param options A `Generator.createNode` request.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(options: GeneratorNodeCreateOptions): Promise<SceneNodeValue>;
    async createNode(optionsOrDimension?: GeneratorNodeCreateOptions | SceneKind, layer?: OsbLayer | null, name?: string | null): Promise<SceneNodeValue> {
        const options: GeneratorNodeCreateOptions = isGeneratorNodeCreateOptions(optionsOrDimension)
            ? optionsOrDimension
            : ({ dimension: optionsOrDimension, layer: layer, name: name } as GeneratorNodeCreateOptions);
        return this.api.createNode(options);
    }

    /**
     * A `Generator.createScene` request: the scene dimension.
     *
     * @param kind The dimension of the empty scene.
     *
     * @returns An empty scene value
     */
    async createScene(kind: SceneKind): Promise<SceneInput>;
    /**
     * A `Generator.createScene` request: the scene dimension.
     *
     * @param options A `Generator.createScene` request: the scene dimension.
     *
     * @returns An empty scene value
     */
    async createScene(options: SceneCreateOptions): Promise<SceneInput>;
    async createScene(optionsOrKind?: SceneCreateOptions | SceneKind): Promise<SceneInput> {
        const options: SceneCreateOptions = isSceneCreateOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind } as SceneCreateOptions);
        return this.api.createScene(options);
    }

    /**
     * A `Generator.createSegment` request.
     *
     * @param parent The parent layer handle.
     *
     * @returns The new segment handle
     */
    async createSegment(parent: LayerHandle): Promise<number>;
    /**
     * A `Generator.createSegment` request.
     *
     * @param options A `Generator.createSegment` request.
     *
     * @returns The new segment handle
     */
    async createSegment(options: GeneratorSegmentOptions): Promise<number>;
    async createSegment(optionsOrParent?: GeneratorSegmentOptions | LayerHandle): Promise<number> {
        const options: GeneratorSegmentOptions = isGeneratorSegmentOptions(optionsOrParent)
            ? optionsOrParent
            : ({ parent: optionsOrParent } as GeneratorSegmentOptions);
        return (await this.api.createSegment(options)).layer;
    }

    /**
     * A `Generator.createSprite` request.
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(dimension: SceneKind, texturePath: string): Promise<SceneNodeValue>;
    /**
     * A `Generator.createSprite` request.
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null): Promise<SceneNodeValue>;
    /**
     * A `Generator.createSprite` request.
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The 2D anchor origin (used for `scene2d`).
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, origin: OsbOrigin | null): Promise<SceneNodeValue>;
    /**
     * A `Generator.createSprite` request.
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The 2D anchor origin (used for `scene2d`).
     * @param origin3d The 3D anchor origin id (used for `scene3d`).
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, origin: OsbOrigin | null, origin3d: number | null): Promise<SceneNodeValue>;
    /**
     * A `Generator.createSprite` request.
     *
     * @param options A `Generator.createSprite` request.
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(options: GeneratorSpriteCreateOptions): Promise<SceneNodeValue>;
    async createSprite(optionsOrDimension?: GeneratorSpriteCreateOptions | SceneKind, texturePath?: string, additive?: boolean | null, origin?: OsbOrigin | null, origin3d?: number | null): Promise<SceneNodeValue> {
        const options: GeneratorSpriteCreateOptions = isGeneratorSpriteCreateOptions(optionsOrDimension)
            ? optionsOrDimension
            : ({ dimension: optionsOrDimension, texturePath: texturePath, additive: additive, origin: origin, origin3d: origin3d } as GeneratorSpriteCreateOptions);
        return this.api.createSprite(options);
    }

    /**
     * A `Triangle3d.create` request.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(texturePath: string): Promise<Node3dInput>;
    /**
     * A `Triangle3d.create` request.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null): Promise<Node3dInput>;
    /**
     * A `Triangle3d.create` request.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null, origin: number | null): Promise<Node3dInput>;
    /**
     * A `Triangle3d.create` request.
     *
     * @param options A `Triangle3d.create` request.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(options: Triangle3dCreateOptions): Promise<Node3dInput>;
    async createTriangle(optionsOrTexturePath?: Triangle3dCreateOptions | string, bitmapSize?: number[] | null, origin?: number | null): Promise<Node3dInput> {
        const options: Triangle3dCreateOptions = isTriangle3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin } as Triangle3dCreateOptions);
        return this.api.createTriangle(options);
    }

    /**
     * A `Generator.createScene` request: the scene dimension.
     *
     * @param kind The dimension of the empty scene.
     *
     * @returns An empty world value
     */
    async createWorld(kind: SceneKind): Promise<SceneInput>;
    /**
     * A `Generator.createScene` request: the scene dimension.
     *
     * @param options A `Generator.createScene` request: the scene dimension.
     *
     * @returns An empty world value
     */
    async createWorld(options: SceneCreateOptions): Promise<SceneInput>;
    async createWorld(optionsOrKind?: SceneCreateOptions | SceneKind): Promise<SceneInput> {
        const options: SceneCreateOptions = isSceneCreateOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind } as SceneCreateOptions);
        return this.api.createWorld(options);
    }

    /**
     * Calls the Generator.generate bridge operation.
     *
     * @returns The built storyboard model
     */
    async generate(): Promise<Storyboard> {
        return this.api.generate();
    }

    /**
     * A `Generator.generateScene` request: the scene to bake.
     *
     * @param scene The 2D or 3D scene.
     *
     * @returns The baked storyboard model
     */
    async generateScene(scene: SceneInput): Promise<Storyboard>;
    /**
     * A `Generator.generateScene` request: the scene to bake.
     *
     * @param options A `Generator.generateScene` request: the scene to bake.
     *
     * @returns The baked storyboard model
     */
    async generateScene(options: SceneGenerateOptions): Promise<Storyboard>;
    async generateScene(optionsOrScene?: SceneGenerateOptions | SceneInput): Promise<Storyboard> {
        const options: SceneGenerateOptions = isSceneGenerateOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene } as SceneGenerateOptions);
        return this.api.generateScene(options);
    }

    /**
     * A request naming a beatmap difficulty.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @returns The named beatmap, or null
     */
    async getBeatmap(name: string): Promise<Beatmap>;
    /**
     * A request naming a beatmap difficulty.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns The named beatmap, or null
     */
    async getBeatmap(options: BeatmapNameOptions): Promise<Beatmap>;
    async getBeatmap(optionsOrName?: BeatmapNameOptions | string): Promise<Beatmap> {
        const options: BeatmapNameOptions = isBeatmapNameOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as BeatmapNameOptions);
        return this.api.getBeatmap(options);
    }

    /**
     * Resolve (or create) a layer by name.
     *
     * @param name The layer name.
     *
     * @returns The layer handle
     */
    async getLayer(name: string): Promise<number>;
    /**
     * Resolve (or create) a layer by name.
     *
     * @param options Resolve (or create) a layer by name.
     *
     * @returns The layer handle
     */
    async getLayer(options: LayerHandleOptions): Promise<number>;
    async getLayer(optionsOrName?: LayerHandleOptions | string): Promise<number> {
        const options: LayerHandleOptions = isLayerHandleOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as LayerHandleOptions);
        return (await this.api.getLayer(options)).layer;
    }

    /**
     * Calls the Generator.hitObjects bridge operation.
     *
     * @returns The active beatmap's hit objects
     */
    async hitObjects(): Promise<HitObjectsResult> {
        return this.api.hitObjects();
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param text The text payload.
     *
     * @returns The sprite count after import
     */
    async importOsb(text: string): Promise<number>;
    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The sprite count after import
     */
    async importOsb(options: TextOptions): Promise<number>;
    async importOsb(optionsOrText?: TextOptions | string): Promise<number> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        return (await this.api.importOsb(options)).spriteCount;
    }

    /**
     * Resolve (or create) a layer by name.
     *
     * @param name The layer name.
     *
     * @returns The layer handle
     */
    async layerHandle(name: string): Promise<number>;
    /**
     * Resolve (or create) a layer by name.
     *
     * @param options Resolve (or create) a layer by name.
     *
     * @returns The layer handle
     */
    async layerHandle(options: LayerHandleOptions): Promise<number>;
    async layerHandle(optionsOrName?: LayerHandleOptions | string): Promise<number> {
        const options: LayerHandleOptions = isLayerHandleOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as LayerHandleOptions);
        return (await this.api.layerHandle(options)).layer;
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param text The text payload.
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmap(text: string): Promise<LoadBeatmapResult>;
    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmap(options: TextOptions): Promise<LoadBeatmapResult>;
    async loadBeatmap(optionsOrText?: TextOptions | string): Promise<LoadBeatmapResult> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        return this.api.loadBeatmap(options);
    }

    /**
     * A request carrying a single file path.
     *
     * @param path The input file path.
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmapFile(path: string): Promise<LoadBeatmapResult>;
    /**
     * A request carrying a single file path.
     *
     * @param options A request carrying a single file path.
     *
     * @returns A summary of the loaded beatmap
     */
    async loadBeatmapFile(options: PathOptions): Promise<LoadBeatmapResult>;
    async loadBeatmapFile(optionsOrPath?: PathOptions | string): Promise<LoadBeatmapResult> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return this.api.loadBeatmapFile(options);
    }

    /**
     * A request carrying a single file path.
     *
     * @param path The input file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    async loadMapset(path: string): Promise<BeatmapsResult>;
    /**
     * A request carrying a single file path.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The beatmaps loaded from the mapset directory
     */
    async loadMapset(options: PathOptions): Promise<BeatmapsResult>;
    async loadMapset(optionsOrPath?: PathOptions | string): Promise<BeatmapsResult> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return this.api.loadMapset(options);
    }

    /**
     * A deterministic random request.
     *
     * @param max The exclusive upper bound.
     * @param min The inclusive lower bound.
     *
     * @returns A deterministic random value
     */
    async random(max: number, min: number): Promise<number>;
    /**
     * A deterministic random request.
     *
     * @param options A deterministic random request.
     *
     * @returns A deterministic random value
     */
    async random(options: RandomOptions): Promise<number>;
    async random(optionsOrMax?: RandomOptions | number, min?: number): Promise<number> {
        const options: RandomOptions = isRandomOptions(optionsOrMax)
            ? optionsOrMax
            : ({ max: optionsOrMax, min: min } as RandomOptions);
        return (await this.api.random(options)).value;
    }

    /**
     * Calls the Generator.rollbackTransaction bridge operation.
     *
     * @returns Whether a transaction was rolled back
     */
    async rollbackTransaction(): Promise<boolean> {
        return (await this.api.rollbackTransaction()).value;
    }

    /**
     * A request naming a beatmap difficulty.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    async selectBeatmap(name: string): Promise<boolean>;
    /**
     * A request naming a beatmap difficulty.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @returns Whether a beatmap with the name exists and is now active
     */
    async selectBeatmap(options: BeatmapNameOptions): Promise<boolean>;
    async selectBeatmap(optionsOrName?: BeatmapNameOptions | string): Promise<boolean> {
        const options: BeatmapNameOptions = isBeatmapNameOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as BeatmapNameOptions);
        return (await this.api.selectBeatmap(options)).value;
    }

    /**
     * Calls the Generator.spriteCount bridge operation.
     *
     * @returns The storyboard sprite count
     */
    async spriteCount(): Promise<number> {
        return (await this.api.spriteCount()).spriteCount;
    }

    /**
     * Calls the Generator.storyboard bridge operation.
     *
     * @returns The built storyboard model
     */
    async storyboard(): Promise<Storyboard> {
        return this.api.storyboard();
    }

    /**
     * A time query.
     *
     * @param time The time in milliseconds.
     *
     * @returns The active red timing point
     */
    async timingPointAt(time: number): Promise<ControlPoint>;
    /**
     * A time query.
     *
     * @param options A time query.
     *
     * @returns The active red timing point
     */
    async timingPointAt(options: TimeOptions): Promise<ControlPoint>;
    async timingPointAt(optionsOrTime?: TimeOptions | number): Promise<ControlPoint> {
        const options: TimeOptions = isTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as TimeOptions);
        return this.api.timingPointAt(options);
    }

    /**
     * Calls the Generator.timingPoints bridge operation.
     *
     * @returns The active beatmap's red timing points
     */
    async timingPoints(): Promise<TimingPointsResult> {
        return this.api.timingPoints();
    }

    /**
     * A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     * @param startTime The range start time in milliseconds.
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(endTime: number, snapDivisor: number, startTime: number): Promise<TimingTicksResult>;
    /**
     * A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @param options A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(options: TimingTickSpanOptions): Promise<TimingTicksResult>;
    async timingTicks(optionsOrEndTime?: TimingTickSpanOptions | number, snapDivisor?: number, startTime?: number): Promise<TimingTicksResult> {
        const options: TimingTickSpanOptions = isTimingTickSpanOptions(optionsOrEndTime)
            ? optionsOrEndTime
            : ({ endTime: optionsOrEndTime, snapDivisor: snapDivisor, startTime: startTime } as TimingTickSpanOptions);
        return this.api.timingTicks(options);
    }
}
