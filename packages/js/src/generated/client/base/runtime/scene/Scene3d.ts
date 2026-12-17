import type { Configuration } from '../../../../runtime';
import type { Layer } from '../../../runtime/storyboard/Layer';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Scene3dAPI } from '../../../../api/scene/Scene3dAPI';
import { Object3d as Object3dBase } from '../storyboard/Object3d';
import type { Camera3dKind } from '../../../../models/scene/Camera3dKind';
import type { Color4 } from '../../../../models/color/Color4';
import type { Keyframe1 } from '../../../../models/keyframe/Keyframe1';
import type { Keyframe3 } from '../../../../models/keyframe/Keyframe3';
import type { MeshFace } from '../../../../models/storyboard/MeshFace';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OsbLoopType } from '../../../../models/core/OsbLoopType';
import type { Scene3d as Scene3dModel } from '../../../../models/scene/Scene3d';
import type { Scene3dInfo } from '../../../../models/scene/Scene3dInfo';
import type { Scene3dState } from '../../../../models/scene/Scene3dState';
import type { TimelineContext } from '../../../../models/timeline/TimelineContext';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { Animation3d } from '../../../runtime/storyboard/Animation3d';
import type { Camera2d } from '../../../runtime/scene/Camera2d';
import type { Camera3d } from '../../../runtime/scene/Camera3d';
import type { Line3d } from '../../../runtime/storyboard/Line3d';
import type { Mesh3d } from '../../../runtime/storyboard/Mesh3d';
import type { Node3d } from '../../../runtime/storyboard/Node3d';
import type { Scene3d as Scene3dRuntime } from '../../../runtime/scene/Scene3d';
import type { Sprite3d } from '../../../runtime/storyboard/Sprite3d';
import type { Triangle3d } from '../../../runtime/storyboard/Triangle3d';
import type { Line3dCreateOptions, Mesh3dCreateOptions, Node3dCreateOptions, Object3dConfigureOptions, RuntimeObjectLookupOptions, Scene3dAddTimelineOptions, Scene3dStateOptions, SceneCamera3dCreateOptions, SceneCameraCreateOptions, SceneCameraLookupOptions, Sprite3dCreateOptions, Triangle3dCreateOptions } from '../../../options';
import { isLine3dCreateOptions, isMesh3dCreateOptions, isNode3dCreateOptions, isObject3dConfigureOptions, isRuntimeObjectLookupOptions, isScene3dAddTimelineOptions, isScene3dStateOptions, isSceneCamera3dCreateOptions, isSceneCameraCreateOptions, isSceneCameraLookupOptions, isSprite3dCreateOptions, isTriangle3dCreateOptions } from '../../../options';

/**
 * The abstract osbClient `Scene3d` base client.
 */
export abstract class Scene3d extends Object3dBase implements Disposable {
    /** Creates a new `Scene3d` base client. */
    constructor(
        configuration: Configuration,
        value: Scene3dModel
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Scene3dModel & Object3d;

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates a public runtime value client from an operation result. */
    protected createValueClient(tag: string, value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param timeline The timeline to add.
     *
     * @returns The scene with the timeline added
     */
    async addTimeline(timeline: TimelineContext): Promise<Scene3dRuntime>;
    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param options Wire request for `Scene3d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    async addTimeline(options: Scene3dAddTimelineOptions): Promise<Scene3dRuntime>;
    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param options Wire request for `Scene3d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    async addTimeline(optionsOrTimeline?: Scene3dAddTimelineOptions | TimelineContext): Promise<Scene3dRuntime> {
        const options: Scene3dAddTimelineOptions = isScene3dAddTimelineOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline } as Scene3dAddTimelineOptions);
        const value = await new Scene3dAPI(this.configuration).addTimeline({ ...options, scene: this.value } as Parameters<Scene3dAPI['addTimeline']>[0]);
        return this.createValueClient('Scene3d', value) as Scene3dRuntime;
    }

    /**
     * Sample the 3d scene's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's color at a time.
     */
    async colorAt(time: number): Promise<Color4>;
    /**
     * Sample the 3d scene's color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's color at a time.
     */
    async colorAt(options: Scene3dStateOptions): Promise<Color4>;
    /**
     * Sample the 3d scene's color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's color at a time.
     */
    async colorAt(optionsOrTime?: Scene3dStateOptions | number): Promise<Color4> {
        const options: Scene3dStateOptions = isScene3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene3dStateOptions);
        return (await new Scene3dAPI(this.configuration).colorAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['colorAt']>[0])).value;
    }

    /**
     * Configure the 3d scene's state and return its information.
     *
     * @returns Configure the 3d scene's state and return its information.
     */
    async configure(options: Object3dConfigureOptions): Promise<Scene3dInfo> {
        return new Scene3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Scene3dAPI['configure']>[0]);
    }

    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns Create an animation object in the 3d scene.
     */
    async createAnimation(texturePath: string): Promise<Animation3d>;
    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns Create an animation object in the 3d scene.
     */
    async createAnimation(texturePath: string, additive: boolean | null): Promise<Animation3d>;
    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @returns Create an animation object in the 3d scene.
     */
    async createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null): Promise<Animation3d>;
    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @returns Create an animation object in the 3d scene.
     */
    async createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Promise<Animation3d>;
    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @returns Create an animation object in the 3d scene.
     */
    async createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Promise<Animation3d>;
    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns Create an animation object in the 3d scene.
     */
    async createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Promise<Animation3d>;
    /**
     * Create an animation object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @returns Create an animation object in the 3d scene.
     */
    async createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: number | null): Promise<Animation3d>;
    /**
     * Create an animation object in the 3d scene.
     *
     * @param options Create a 3D sprite node value.
     *
     * @returns Create an animation object in the 3d scene.
     */
    async createAnimation(options: Sprite3dCreateOptions): Promise<Animation3d>;
    /**
     * Create an animation object in the 3d scene.
     *
     * @param options Create a 3D sprite node value.
     *
     * @returns Create an animation object in the 3d scene.
     */
    async createAnimation(optionsOrTexturePath?: Sprite3dCreateOptions | string, additive?: boolean | null, frameDelay?: number | null, frames?: number | null, loopType?: OsbLoopType | null, name?: string | null, origin?: number | null): Promise<Animation3d> {
        const options: Sprite3dCreateOptions = isSprite3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, additive: additive, frameDelay: frameDelay, frames: frames, loopType: loopType, name: name, origin: origin } as Sprite3dCreateOptions);
        const value = await new Scene3dAPI(this.configuration).createAnimation(options);
        return this.createValueClient('Animation3d', value) as Animation3d;
    }

    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    async createCamera2d(): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    async createCamera2d(index: number | null): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     * @param name An optional camera name.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    async createCamera2d(index: number | null, name: string | null): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param options A 2D scene camera factory request.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    async createCamera2d(options: SceneCameraCreateOptions): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param options A 2D scene camera factory request.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    async createCamera2d(optionsOrIndex?: SceneCameraCreateOptions | number | null, name?: string | null): Promise<Camera2d> {
        const options: SceneCameraCreateOptions = isSceneCameraCreateOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as SceneCameraCreateOptions);
        const value = await new Scene3dAPI(this.configuration).createCamera2d(options);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    async createCamera3d(): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    async createCamera3d(index: number | null): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     * @param kind The 3D projection kind.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    async createCamera3d(index: number | null, kind: Camera3dKind | null): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     * @param kind The 3D projection kind.
     * @param name An optional camera name.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    async createCamera3d(index: number | null, kind: Camera3dKind | null, name: string | null): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param options A 3D scene camera factory request.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    async createCamera3d(options: SceneCamera3dCreateOptions): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param options A 3D scene camera factory request.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    async createCamera3d(optionsOrIndex?: SceneCamera3dCreateOptions | number | null, kind?: Camera3dKind | null, name?: string | null): Promise<Camera3d> {
        const options: SceneCamera3dCreateOptions = isSceneCamera3dCreateOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, kind: kind, name: name } as SceneCamera3dCreateOptions);
        const value = await new Scene3dAPI(this.configuration).createCamera3d(options);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Create a line object in the 3d scene.
     *
     * @param texturePath The line texture path.
     *
     * @returns Create a line object in the 3d scene.
     */
    async createLine(texturePath: string): Promise<Line3d>;
    /**
     * Create a line object in the 3d scene.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a line object in the 3d scene.
     */
    async createLine(texturePath: string, bitmapSize: number[] | null): Promise<Line3d>;
    /**
     * Create a line object in the 3d scene.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     *
     * @returns Create a line object in the 3d scene.
     */
    async createLine(texturePath: string, bitmapSize: number[] | null, name: string | null): Promise<Line3d>;
    /**
     * Create a line object in the 3d scene.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @returns Create a line object in the 3d scene.
     */
    async createLine(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Promise<Line3d>;
    /**
     * Create a line object in the 3d scene.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns Create a line object in the 3d scene.
     */
    async createLine(options: Line3dCreateOptions): Promise<Line3d>;
    /**
     * Create a line object in the 3d scene.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns Create a line object in the 3d scene.
     */
    async createLine(optionsOrTexturePath?: Line3dCreateOptions | string, bitmapSize?: number[] | null, name?: string | null, origin?: number | null): Promise<Line3d> {
        const options: Line3dCreateOptions = isLine3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, name: name, origin: origin } as Line3dCreateOptions);
        const value = await new Scene3dAPI(this.configuration).createLine(options);
        return this.createValueClient('Line3d', value) as Line3d;
    }

    /**
     * Create a mesh object in the 3d scene.
     *
     * @returns Create a mesh object in the 3d scene.
     */
    async createMesh(): Promise<Mesh3d>;
    /**
     * Create a mesh object in the 3d scene.
     *
     * @param name A label for debugging.
     *
     * @returns Create a mesh object in the 3d scene.
     */
    async createMesh(name: string | null): Promise<Mesh3d>;
    /**
     * Create a mesh object in the 3d scene.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns Create a mesh object in the 3d scene.
     */
    async createMesh(options: Mesh3dCreateOptions): Promise<Mesh3d>;
    /**
     * Create a mesh object in the 3d scene.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns Create a mesh object in the 3d scene.
     */
    async createMesh(optionsOrName?: Mesh3dCreateOptions | string | null): Promise<Mesh3d> {
        const options: Mesh3dCreateOptions = isMesh3dCreateOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as Mesh3dCreateOptions);
        const value = await new Scene3dAPI(this.configuration).createMesh(options);
        return this.createValueClient('Mesh3d', value) as Mesh3d;
    }

    /**
     * Create a group node in the 3d scene.
     *
     * @returns Create a group node in the 3d scene.
     */
    async createNode(): Promise<Node3d>;
    /**
     * Create a group node in the 3d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns Create a group node in the 3d scene.
     */
    async createNode(layer: Layer | OsbLayer | string | null): Promise<Node3d>;
    /**
     * Create a group node in the 3d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns Create a group node in the 3d scene.
     */
    async createNode(layer: Layer | OsbLayer | string | null, name: string | null): Promise<Node3d>;
    /**
     * Create a group node in the 3d scene.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create a group node in the 3d scene.
     */
    async createNode(options: Node3dCreateOptions): Promise<Node3d>;
    /**
     * Create a group node in the 3d scene.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create a group node in the 3d scene.
     */
    async createNode(optionsOrLayer?: Node3dCreateOptions | Layer | OsbLayer | string | null, name?: string | null): Promise<Node3d> {
        const options: Node3dCreateOptions = isNode3dCreateOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Node3dCreateOptions);
        const value = await new Scene3dAPI(this.configuration).createNode((() => {
            const layerValue = (options as Node3dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node3dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<Scene3dAPI['createNode']>[0];
            }
            return options as unknown as Parameters<Scene3dAPI['createNode']>[0];
        })());
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns Create a sprite object in the 3d scene.
     */
    async createSprite(texturePath: string): Promise<Sprite3d>;
    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns Create a sprite object in the 3d scene.
     */
    async createSprite(texturePath: string, additive: boolean | null): Promise<Sprite3d>;
    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @returns Create a sprite object in the 3d scene.
     */
    async createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null): Promise<Sprite3d>;
    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @returns Create a sprite object in the 3d scene.
     */
    async createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Promise<Sprite3d>;
    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @returns Create a sprite object in the 3d scene.
     */
    async createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Promise<Sprite3d>;
    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns Create a sprite object in the 3d scene.
     */
    async createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Promise<Sprite3d>;
    /**
     * Create a sprite object in the 3d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @returns Create a sprite object in the 3d scene.
     */
    async createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: number | null): Promise<Sprite3d>;
    /**
     * Create a sprite object in the 3d scene.
     *
     * @param options Create a 3D sprite node value.
     *
     * @returns Create a sprite object in the 3d scene.
     */
    async createSprite(options: Sprite3dCreateOptions): Promise<Sprite3d>;
    /**
     * Create a sprite object in the 3d scene.
     *
     * @param options Create a 3D sprite node value.
     *
     * @returns Create a sprite object in the 3d scene.
     */
    async createSprite(optionsOrTexturePath?: Sprite3dCreateOptions | string, additive?: boolean | null, frameDelay?: number | null, frames?: number | null, loopType?: OsbLoopType | null, name?: string | null, origin?: number | null): Promise<Sprite3d> {
        const options: Sprite3dCreateOptions = isSprite3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, additive: additive, frameDelay: frameDelay, frames: frames, loopType: loopType, name: name, origin: origin } as Sprite3dCreateOptions);
        const value = await new Scene3dAPI(this.configuration).createSprite(options);
        return this.createValueClient('Sprite3d', value) as Sprite3d;
    }

    /**
     * Create a triangle object in the 3d scene.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns Create a triangle object in the 3d scene.
     */
    async createTriangle(texturePath: string): Promise<Triangle3d>;
    /**
     * Create a triangle object in the 3d scene.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a triangle object in the 3d scene.
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null): Promise<Triangle3d>;
    /**
     * Create a triangle object in the 3d scene.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     *
     * @returns Create a triangle object in the 3d scene.
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null, name: string | null): Promise<Triangle3d>;
    /**
     * Create a triangle object in the 3d scene.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @returns Create a triangle object in the 3d scene.
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Promise<Triangle3d>;
    /**
     * Create a triangle object in the 3d scene.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns Create a triangle object in the 3d scene.
     */
    async createTriangle(options: Triangle3dCreateOptions): Promise<Triangle3d>;
    /**
     * Create a triangle object in the 3d scene.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns Create a triangle object in the 3d scene.
     */
    async createTriangle(optionsOrTexturePath?: Triangle3dCreateOptions | string, bitmapSize?: number[] | null, name?: string | null, origin?: number | null): Promise<Triangle3d> {
        const options: Triangle3dCreateOptions = isTriangle3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, name: name, origin: origin } as Triangle3dCreateOptions);
        const value = await new Scene3dAPI(this.configuration).createTriangle(options);
        return this.createValueClient('Triangle3d', value) as Triangle3d;
    }

    /**
     * Find an animation node in the 3d scene by index or name.
     *
     * @returns Find an animation node in the 3d scene by index or name.
     */
    async getAnimation(): Promise<Animation3d>;
    /**
     * Find an animation node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find an animation node in the 3d scene by index or name.
     */
    async getAnimation(index: number | null): Promise<Animation3d>;
    /**
     * Find an animation node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @returns Find an animation node in the 3d scene by index or name.
     */
    async getAnimation(index: number | null, name: string | null): Promise<Animation3d>;
    /**
     * Find an animation node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find an animation node in the 3d scene by index or name.
     */
    async getAnimation(options: RuntimeObjectLookupOptions): Promise<Animation3d>;
    /**
     * Find an animation node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find an animation node in the 3d scene by index or name.
     */
    async getAnimation(optionsOrIndex?: RuntimeObjectLookupOptions | number | null, name?: string | null): Promise<Animation3d> {
        const options: RuntimeObjectLookupOptions = isRuntimeObjectLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as RuntimeObjectLookupOptions);
        const value = await new Scene3dAPI(this.configuration).getAnimation({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getAnimation']>[0]);
        return this.createValueClient('Animation3d', value) as Animation3d;
    }

    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    async getCamera(): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    async getCamera(index: number | null): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param name The camera name to look up.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    async getCamera(index: number | null, name: string | null): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    async getCamera(options: SceneCameraLookupOptions): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    async getCamera(optionsOrIndex?: SceneCameraLookupOptions | number | null, name?: string | null): Promise<Camera2d | Camera3d> {
        const options: SceneCameraLookupOptions = isSceneCameraLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as SceneCameraLookupOptions);
        const value = await new Scene3dAPI(this.configuration).getCamera({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getCamera']>[0]) as { camera2d?: unknown; camera3d?: unknown };
        return value.camera2d != null
            ? (this.createValueClient('Camera2d', value.camera2d) as Camera2d)
            : (this.createValueClient('Camera3d', value.camera3d ?? {}) as Camera3d);
    }

    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    async getCamera2d(): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    async getCamera2d(index: number | null): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param name The camera name to look up.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    async getCamera2d(index: number | null, name: string | null): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    async getCamera2d(options: SceneCameraLookupOptions): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    async getCamera2d(optionsOrIndex?: SceneCameraLookupOptions | number | null, name?: string | null): Promise<Camera2d> {
        const options: SceneCameraLookupOptions = isSceneCameraLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as SceneCameraLookupOptions);
        const value = await new Scene3dAPI(this.configuration).getCamera2d({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getCamera2d']>[0]);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    async getCamera3d(): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    async getCamera3d(index: number | null): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param name The camera name to look up.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    async getCamera3d(index: number | null, name: string | null): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    async getCamera3d(options: SceneCameraLookupOptions): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    async getCamera3d(optionsOrIndex?: SceneCameraLookupOptions | number | null, name?: string | null): Promise<Camera3d> {
        const options: SceneCameraLookupOptions = isSceneCameraLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as SceneCameraLookupOptions);
        const value = await new Scene3dAPI(this.configuration).getCamera3d({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getCamera3d']>[0]);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Find a line node in the 3d scene by index or name.
     *
     * @returns Find a line node in the 3d scene by index or name.
     */
    async getLine(): Promise<Line3d>;
    /**
     * Find a line node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find a line node in the 3d scene by index or name.
     */
    async getLine(index: number | null): Promise<Line3d>;
    /**
     * Find a line node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @returns Find a line node in the 3d scene by index or name.
     */
    async getLine(index: number | null, name: string | null): Promise<Line3d>;
    /**
     * Find a line node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a line node in the 3d scene by index or name.
     */
    async getLine(options: RuntimeObjectLookupOptions): Promise<Line3d>;
    /**
     * Find a line node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a line node in the 3d scene by index or name.
     */
    async getLine(optionsOrIndex?: RuntimeObjectLookupOptions | number | null, name?: string | null): Promise<Line3d> {
        const options: RuntimeObjectLookupOptions = isRuntimeObjectLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as RuntimeObjectLookupOptions);
        const value = await new Scene3dAPI(this.configuration).getLine({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getLine']>[0]);
        return this.createValueClient('Line3d', value) as Line3d;
    }

    /**
     * Find a mesh node in the 3d scene by index or name.
     *
     * @returns Find a mesh node in the 3d scene by index or name.
     */
    async getMesh(): Promise<Mesh3d>;
    /**
     * Find a mesh node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find a mesh node in the 3d scene by index or name.
     */
    async getMesh(index: number | null): Promise<Mesh3d>;
    /**
     * Find a mesh node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @returns Find a mesh node in the 3d scene by index or name.
     */
    async getMesh(index: number | null, name: string | null): Promise<Mesh3d>;
    /**
     * Find a mesh node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a mesh node in the 3d scene by index or name.
     */
    async getMesh(options: RuntimeObjectLookupOptions): Promise<Mesh3d>;
    /**
     * Find a mesh node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a mesh node in the 3d scene by index or name.
     */
    async getMesh(optionsOrIndex?: RuntimeObjectLookupOptions | number | null, name?: string | null): Promise<Mesh3d> {
        const options: RuntimeObjectLookupOptions = isRuntimeObjectLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as RuntimeObjectLookupOptions);
        const value = await new Scene3dAPI(this.configuration).getMesh({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getMesh']>[0]);
        return this.createValueClient('Mesh3d', value) as Mesh3d;
    }

    /**
     * Find a node in the 3d scene by index or name.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    async getNode(): Promise<Node3d>;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    async getNode(index: number | null): Promise<Node3d>;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    async getNode(index: number | null, name: string | null): Promise<Node3d>;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    async getNode(options: RuntimeObjectLookupOptions): Promise<Node3d>;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    async getNode(optionsOrIndex?: RuntimeObjectLookupOptions | number | null, name?: string | null): Promise<Node3d> {
        const options: RuntimeObjectLookupOptions = isRuntimeObjectLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as RuntimeObjectLookupOptions);
        const value = await new Scene3dAPI(this.configuration).getNode({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getNode']>[0]);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Find a sprite node in the 3d scene by index or name.
     *
     * @returns Find a sprite node in the 3d scene by index or name.
     */
    async getSprite(): Promise<Sprite3d>;
    /**
     * Find a sprite node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find a sprite node in the 3d scene by index or name.
     */
    async getSprite(index: number | null): Promise<Sprite3d>;
    /**
     * Find a sprite node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @returns Find a sprite node in the 3d scene by index or name.
     */
    async getSprite(index: number | null, name: string | null): Promise<Sprite3d>;
    /**
     * Find a sprite node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a sprite node in the 3d scene by index or name.
     */
    async getSprite(options: RuntimeObjectLookupOptions): Promise<Sprite3d>;
    /**
     * Find a sprite node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a sprite node in the 3d scene by index or name.
     */
    async getSprite(optionsOrIndex?: RuntimeObjectLookupOptions | number | null, name?: string | null): Promise<Sprite3d> {
        const options: RuntimeObjectLookupOptions = isRuntimeObjectLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as RuntimeObjectLookupOptions);
        const value = await new Scene3dAPI(this.configuration).getSprite({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getSprite']>[0]);
        return this.createValueClient('Sprite3d', value) as Sprite3d;
    }

    /**
     * Find a triangle node in the 3d scene by index or name.
     *
     * @returns Find a triangle node in the 3d scene by index or name.
     */
    async getTriangle(): Promise<Triangle3d>;
    /**
     * Find a triangle node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find a triangle node in the 3d scene by index or name.
     */
    async getTriangle(index: number | null): Promise<Triangle3d>;
    /**
     * Find a triangle node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @returns Find a triangle node in the 3d scene by index or name.
     */
    async getTriangle(index: number | null, name: string | null): Promise<Triangle3d>;
    /**
     * Find a triangle node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a triangle node in the 3d scene by index or name.
     */
    async getTriangle(options: RuntimeObjectLookupOptions): Promise<Triangle3d>;
    /**
     * Find a triangle node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a triangle node in the 3d scene by index or name.
     */
    async getTriangle(optionsOrIndex?: RuntimeObjectLookupOptions | number | null, name?: string | null): Promise<Triangle3d> {
        const options: RuntimeObjectLookupOptions = isRuntimeObjectLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as RuntimeObjectLookupOptions);
        const value = await new Scene3dAPI(this.configuration).getTriangle({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getTriangle']>[0]);
        return this.createValueClient('Triangle3d', value) as Triangle3d;
    }

    /**
     * Return the 3d scene's identity, root, timeline and bake information.
     *
     * @returns Return the 3d scene's identity, root, timeline and bake information.
     */
    async info(): Promise<Scene3dInfo> {
        return new Scene3dAPI(this.configuration).info({ scene: this.value } as Parameters<Scene3dAPI['info']>[0]);
    }

    /**
     * Sample the 3d scene's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's opacity at a time.
     */
    async opacityAt(time: number): Promise<number>;
    /**
     * Sample the 3d scene's opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's opacity at a time.
     */
    async opacityAt(options: Scene3dStateOptions): Promise<number>;
    /**
     * Sample the 3d scene's opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's opacity at a time.
     */
    async opacityAt(optionsOrTime?: Scene3dStateOptions | number): Promise<number> {
        const options: Scene3dStateOptions = isScene3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene3dStateOptions);
        return (await new Scene3dAPI(this.configuration).opacityAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['opacityAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's position at a time.
     */
    async positionAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d scene's position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's position at a time.
     */
    async positionAt(options: Scene3dStateOptions): Promise<Vector3>;
    /**
     * Sample the 3d scene's position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's position at a time.
     */
    async positionAt(optionsOrTime?: Scene3dStateOptions | number): Promise<Vector3> {
        const options: Scene3dStateOptions = isScene3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene3dStateOptions);
        return (await new Scene3dAPI(this.configuration).positionAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's rotation at a time.
     */
    async rotationAt(time: number): Promise<number>;
    /**
     * Sample the 3d scene's rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's rotation at a time.
     */
    async rotationAt(options: Scene3dStateOptions): Promise<number>;
    /**
     * Sample the 3d scene's rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's rotation at a time.
     */
    async rotationAt(optionsOrTime?: Scene3dStateOptions | number): Promise<number> {
        const options: Scene3dStateOptions = isScene3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene3dStateOptions);
        return (await new Scene3dAPI(this.configuration).rotationAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's scale at a time.
     */
    async scaleAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d scene's scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's scale at a time.
     */
    async scaleAt(options: Scene3dStateOptions): Promise<Vector3>;
    /**
     * Sample the 3d scene's scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's scale at a time.
     */
    async scaleAt(optionsOrTime?: Scene3dStateOptions | number): Promise<Vector3> {
        const options: Scene3dStateOptions = isScene3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene3dStateOptions);
        return (await new Scene3dAPI(this.configuration).scaleAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['scaleAt']>[0])).value;
    }

    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[]): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[]): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][]): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[]): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[]): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[]): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     * @param zDepth The painter's-algorithm depth.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[], zDepth: number | null): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(options: Object3dConfigureOptions): Promise<Scene3dInfo>;
    /**
     * Update the 3d scene's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @returns Update the 3d scene's initial state and return its information.
     */
    async setInitialState(optionsOrAdditive?: Object3dConfigureOptions | boolean | null, bitmapSize?: number[] | null, color?: Color4 | null, commandSplitThreshold?: number | null, dimensions?: Vector3 | null, dofDisabled?: boolean | null, dofLevel?: number | null, end?: Keyframe3[], exclude?: boolean | null, faces?: MeshFace[], layer?: OsbLayer | null, lodDisabled?: boolean | null, lodLevel?: number | null, materials?: unknown, name?: string | null, opacity?: number | null, orientation?: Vector4 | null, origin?: number | null, pivot?: Vector3 | null, points?: Keyframe3[][], position?: Vector3 | null, rotation?: Vector3 | null, rotationX?: number | null, rotationY?: number | null, rotationZ?: number | null, scale?: Vector3 | null, start?: Keyframe3[], texturePath?: string | null, thickness?: Keyframe1[], vertices?: Vector3[], zDepth?: number | null): Promise<Scene3dInfo> {
        const options: Object3dConfigureOptions = isObject3dConfigureOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, bitmapSize: bitmapSize, color: color, commandSplitThreshold: commandSplitThreshold, dimensions: dimensions, dofDisabled: dofDisabled, dofLevel: dofLevel, end: end, exclude: exclude, faces: faces, layer: layer, lodDisabled: lodDisabled, lodLevel: lodLevel, materials: materials, name: name, opacity: opacity, orientation: orientation, origin: origin, pivot: pivot, points: points, position: position, rotation: rotation, rotationX: rotationX, rotationY: rotationY, rotationZ: rotationZ, scale: scale, start: start, texturePath: texturePath, thickness: thickness, vertices: vertices, zDepth: zDepth } as Object3dConfigureOptions);
        return new Scene3dAPI(this.configuration).setInitialState({ ...options, object: this.value } as Parameters<Scene3dAPI['setInitialState']>[0]);
    }

    /**
     * Sample the 3d scene's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's state at a time.
     */
    async stateAt(time: number): Promise<Scene3dState>;
    /**
     * Sample the 3d scene's state at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's state at a time.
     */
    async stateAt(options: Scene3dStateOptions): Promise<Scene3dState>;
    /**
     * Sample the 3d scene's state at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's state at a time.
     */
    async stateAt(optionsOrTime?: Scene3dStateOptions | number): Promise<Scene3dState> {
        const options: Scene3dStateOptions = isScene3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene3dStateOptions);
        return new Scene3dAPI(this.configuration).stateAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 3d scene's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world color at a time.
     */
    async worldColorAt(time: number): Promise<Color4>;
    /**
     * Sample the 3d scene's world color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world color at a time.
     */
    async worldColorAt(options: Scene3dStateOptions): Promise<Color4>;
    /**
     * Sample the 3d scene's world color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world color at a time.
     */
    async worldColorAt(optionsOrTime?: Scene3dStateOptions | number): Promise<Color4> {
        const options: Scene3dStateOptions = isScene3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene3dStateOptions);
        return (await new Scene3dAPI(this.configuration).worldColorAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldColorAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world opacity at a time.
     */
    async worldOpacityAt(time: number): Promise<number>;
    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world opacity at a time.
     */
    async worldOpacityAt(options: Scene3dStateOptions): Promise<number>;
    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world opacity at a time.
     */
    async worldOpacityAt(optionsOrTime?: Scene3dStateOptions | number): Promise<number> {
        const options: Scene3dStateOptions = isScene3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene3dStateOptions);
        return (await new Scene3dAPI(this.configuration).worldOpacityAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldOpacityAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world position at a time.
     */
    async worldPositionAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d scene's world position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world position at a time.
     */
    async worldPositionAt(options: Scene3dStateOptions): Promise<Vector3>;
    /**
     * Sample the 3d scene's world position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world position at a time.
     */
    async worldPositionAt(optionsOrTime?: Scene3dStateOptions | number): Promise<Vector3> {
        const options: Scene3dStateOptions = isScene3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene3dStateOptions);
        return (await new Scene3dAPI(this.configuration).worldPositionAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world rotation at a time.
     */
    async worldRotationAt(time: number): Promise<number>;
    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world rotation at a time.
     */
    async worldRotationAt(options: Scene3dStateOptions): Promise<number>;
    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world rotation at a time.
     */
    async worldRotationAt(optionsOrTime?: Scene3dStateOptions | number): Promise<number> {
        const options: Scene3dStateOptions = isScene3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene3dStateOptions);
        return (await new Scene3dAPI(this.configuration).worldRotationAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world scale at a time.
     */
    async worldScaleAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d scene's world scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world scale at a time.
     */
    async worldScaleAt(options: Scene3dStateOptions): Promise<Vector3>;
    /**
     * Sample the 3d scene's world scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world scale at a time.
     */
    async worldScaleAt(optionsOrTime?: Scene3dStateOptions | number): Promise<Vector3> {
        const options: Scene3dStateOptions = isScene3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene3dStateOptions);
        return (await new Scene3dAPI(this.configuration).worldScaleAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldScaleAt']>[0])).value;
    }
}
