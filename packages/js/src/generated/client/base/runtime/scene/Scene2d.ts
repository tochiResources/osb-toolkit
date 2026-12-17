import type { Configuration } from '../../../../runtime';
import type { Layer } from '../../../runtime/storyboard/Layer';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Scene2dAPI } from '../../../../api/scene/Scene2dAPI';
import { Object2d as Object2dBase } from '../storyboard/Object2d';
import type { Camera3dKind } from '../../../../models/scene/Camera3dKind';
import type { Channel2d } from '../../../../models/keyframe/Channel2d';
import type { Color4 } from '../../../../models/color/Color4';
import type { MeshFace } from '../../../../models/storyboard/MeshFace';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OsbLoopType } from '../../../../models/core/OsbLoopType';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { Scene2d as Scene2dModel } from '../../../../models/scene/Scene2d';
import type { Scene2dInfo } from '../../../../models/scene/Scene2dInfo';
import type { Scene2dState } from '../../../../models/scene/Scene2dState';
import type { TimelineContext } from '../../../../models/timeline/TimelineContext';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Animation2d } from '../../../runtime/storyboard/Animation2d';
import type { Camera2d } from '../../../runtime/scene/Camera2d';
import type { Camera3d } from '../../../runtime/scene/Camera3d';
import type { Line2d } from '../../../runtime/storyboard/Line2d';
import type { Mesh2d } from '../../../runtime/storyboard/Mesh2d';
import type { Node2d } from '../../../runtime/storyboard/Node2d';
import type { Scene2d as Scene2dRuntime } from '../../../runtime/scene/Scene2d';
import type { Sprite2d } from '../../../runtime/storyboard/Sprite2d';
import type { Triangle2d } from '../../../runtime/storyboard/Triangle2d';
import type { Line2dCreateOptions, Mesh2dCreateOptions, Node2dCreateOptions, Object2dConfigureOptions, RuntimeObjectLookupOptions, Scene2dAddTimelineOptions, Scene2dStateOptions, SceneCamera3dCreateOptions, SceneCameraCreateOptions, SceneCameraLookupOptions, Sprite2dCreateOptions, Triangle2dCreateOptions } from '../../../options';
import { isLine2dCreateOptions, isMesh2dCreateOptions, isNode2dCreateOptions, isObject2dConfigureOptions, isRuntimeObjectLookupOptions, isScene2dAddTimelineOptions, isScene2dStateOptions, isSceneCamera3dCreateOptions, isSceneCameraCreateOptions, isSceneCameraLookupOptions, isSprite2dCreateOptions, isTriangle2dCreateOptions } from '../../../options';

/**
 * The abstract osbClient `Scene2d` base client.
 */
export abstract class Scene2d extends Object2dBase implements Disposable {
    /** Creates a new `Scene2d` base client. */
    constructor(
        configuration: Configuration,
        value: Scene2dModel
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Scene2dModel & Object2d;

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
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param timeline The timeline to add.
     *
     * @returns The scene with the timeline added
     */
    async addTimeline(timeline: TimelineContext): Promise<Scene2dRuntime>;
    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    async addTimeline(options: Scene2dAddTimelineOptions): Promise<Scene2dRuntime>;
    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    async addTimeline(optionsOrTimeline?: Scene2dAddTimelineOptions | TimelineContext): Promise<Scene2dRuntime> {
        const options: Scene2dAddTimelineOptions = isScene2dAddTimelineOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline } as Scene2dAddTimelineOptions);
        const value = await new Scene2dAPI(this.configuration).addTimeline({ ...options, scene: this.value } as Parameters<Scene2dAPI['addTimeline']>[0]);
        return this.createValueClient('Scene2d', value) as Scene2dRuntime;
    }

    /**
     * Sample the 2d scene's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's color at a time.
     */
    async colorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2d scene's color at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's color at a time.
     */
    async colorAt(options: Scene2dStateOptions): Promise<Color4>;
    /**
     * Sample the 2d scene's color at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's color at a time.
     */
    async colorAt(optionsOrTime?: Scene2dStateOptions | number): Promise<Color4> {
        const options: Scene2dStateOptions = isScene2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene2dStateOptions);
        return (await new Scene2dAPI(this.configuration).colorAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['colorAt']>[0])).value;
    }

    /**
     * Configure the 2d scene's state and return its information.
     *
     * @returns Configure the 2d scene's state and return its information.
     */
    async configure(options: Object2dConfigureOptions): Promise<Scene2dInfo> {
        return new Scene2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Scene2dAPI['configure']>[0]);
    }

    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns Create an animation object in the 2d scene.
     */
    async createAnimation(texturePath: string): Promise<Animation2d>;
    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns Create an animation object in the 2d scene.
     */
    async createAnimation(texturePath: string, additive: boolean | null): Promise<Animation2d>;
    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @returns Create an animation object in the 2d scene.
     */
    async createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null): Promise<Animation2d>;
    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @returns Create an animation object in the 2d scene.
     */
    async createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Promise<Animation2d>;
    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @returns Create an animation object in the 2d scene.
     */
    async createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Promise<Animation2d>;
    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns Create an animation object in the 2d scene.
     */
    async createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Promise<Animation2d>;
    /**
     * Create an animation object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 2D anchor origin.
     *
     * @returns Create an animation object in the 2d scene.
     */
    async createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: OsbOrigin | null): Promise<Animation2d>;
    /**
     * Create an animation object in the 2d scene.
     *
     * @param options Create a 2D sprite node value.
     *
     * @returns Create an animation object in the 2d scene.
     */
    async createAnimation(options: Sprite2dCreateOptions): Promise<Animation2d>;
    /**
     * Create an animation object in the 2d scene.
     *
     * @param options Create a 2D sprite node value.
     *
     * @returns Create an animation object in the 2d scene.
     */
    async createAnimation(optionsOrTexturePath?: Sprite2dCreateOptions | string, additive?: boolean | null, frameDelay?: number | null, frames?: number | null, loopType?: OsbLoopType | null, name?: string | null, origin?: OsbOrigin | null): Promise<Animation2d> {
        const options: Sprite2dCreateOptions = isSprite2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, additive: additive, frameDelay: frameDelay, frames: frames, loopType: loopType, name: name, origin: origin } as Sprite2dCreateOptions);
        const value = await new Scene2dAPI(this.configuration).createAnimation(options);
        return this.createValueClient('Animation2d', value) as Animation2d;
    }

    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @returns Create a 2D camera value for the 2d scene.
     */
    async createCamera2d(): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     *
     * @returns Create a 2D camera value for the 2d scene.
     */
    async createCamera2d(index: number | null): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     * @param name An optional camera name.
     *
     * @returns Create a 2D camera value for the 2d scene.
     */
    async createCamera2d(index: number | null, name: string | null): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @param options A 2D scene camera factory request.
     *
     * @returns Create a 2D camera value for the 2d scene.
     */
    async createCamera2d(options: SceneCameraCreateOptions): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @param options A 2D scene camera factory request.
     *
     * @returns Create a 2D camera value for the 2d scene.
     */
    async createCamera2d(optionsOrIndex?: SceneCameraCreateOptions | number | null, name?: string | null): Promise<Camera2d> {
        const options: SceneCameraCreateOptions = isSceneCameraCreateOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as SceneCameraCreateOptions);
        const value = await new Scene2dAPI(this.configuration).createCamera2d(options);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @returns Create a 3D camera value for the 2d scene.
     */
    async createCamera3d(): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     *
     * @returns Create a 3D camera value for the 2d scene.
     */
    async createCamera3d(index: number | null): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     * @param kind The 3D projection kind.
     *
     * @returns Create a 3D camera value for the 2d scene.
     */
    async createCamera3d(index: number | null, kind: Camera3dKind | null): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     * @param kind The 3D projection kind.
     * @param name An optional camera name.
     *
     * @returns Create a 3D camera value for the 2d scene.
     */
    async createCamera3d(index: number | null, kind: Camera3dKind | null, name: string | null): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @param options A 3D scene camera factory request.
     *
     * @returns Create a 3D camera value for the 2d scene.
     */
    async createCamera3d(options: SceneCamera3dCreateOptions): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @param options A 3D scene camera factory request.
     *
     * @returns Create a 3D camera value for the 2d scene.
     */
    async createCamera3d(optionsOrIndex?: SceneCamera3dCreateOptions | number | null, kind?: Camera3dKind | null, name?: string | null): Promise<Camera3d> {
        const options: SceneCamera3dCreateOptions = isSceneCamera3dCreateOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, kind: kind, name: name } as SceneCamera3dCreateOptions);
        const value = await new Scene2dAPI(this.configuration).createCamera3d(options);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Create a line object in the 2d scene.
     *
     * @param texturePath The line texture path.
     *
     * @returns Create a line object in the 2d scene.
     */
    async createLine(texturePath: string): Promise<Line2d>;
    /**
     * Create a line object in the 2d scene.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a line object in the 2d scene.
     */
    async createLine(texturePath: string, bitmapSize: number[] | null): Promise<Line2d>;
    /**
     * Create a line object in the 2d scene.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     *
     * @returns Create a line object in the 2d scene.
     */
    async createLine(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Promise<Line2d>;
    /**
     * Create a line object in the 2d scene.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     * @param name An optional line node name for generator lookups.
     *
     * @returns Create a line object in the 2d scene.
     */
    async createLine(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Promise<Line2d>;
    /**
     * Create a line object in the 2d scene.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns Create a line object in the 2d scene.
     */
    async createLine(options: Line2dCreateOptions): Promise<Line2d>;
    /**
     * Create a line object in the 2d scene.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns Create a line object in the 2d scene.
     */
    async createLine(optionsOrTexturePath?: Line2dCreateOptions | string, bitmapSize?: number[] | null, origin?: OsbOrigin | null, name?: string | null): Promise<Line2d> {
        const options: Line2dCreateOptions = isLine2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin, name: name } as Line2dCreateOptions);
        const value = await new Scene2dAPI(this.configuration).createLine(options);
        return this.createValueClient('Line2d', value) as Line2d;
    }

    /**
     * Create a mesh object in the 2d scene.
     *
     * @returns Create a mesh object in the 2d scene.
     */
    async createMesh(): Promise<Mesh2d>;
    /**
     * Create a mesh object in the 2d scene.
     *
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a mesh object in the 2d scene.
     */
    async createMesh(bitmapSize: number[] | null): Promise<Mesh2d>;
    /**
     * Create a mesh object in the 2d scene.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     *
     * @returns Create a mesh object in the 2d scene.
     */
    async createMesh(bitmapSize: number[] | null, name: string | null): Promise<Mesh2d>;
    /**
     * Create a mesh object in the 2d scene.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     *
     * @returns Create a mesh object in the 2d scene.
     */
    async createMesh(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null): Promise<Mesh2d>;
    /**
     * Create a mesh object in the 2d scene.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     * @param texturePath The default texture path.
     *
     * @returns Create a mesh object in the 2d scene.
     */
    async createMesh(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null, texturePath: string | null): Promise<Mesh2d>;
    /**
     * Create a mesh object in the 2d scene.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @returns Create a mesh object in the 2d scene.
     */
    async createMesh(options: Mesh2dCreateOptions): Promise<Mesh2d>;
    /**
     * Create a mesh object in the 2d scene.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @returns Create a mesh object in the 2d scene.
     */
    async createMesh(optionsOrBitmapSize?: Mesh2dCreateOptions | number[] | null, name?: string | null, origin?: OsbOrigin | null, texturePath?: string | null): Promise<Mesh2d> {
        const options: Mesh2dCreateOptions = isMesh2dCreateOptions(optionsOrBitmapSize)
            ? optionsOrBitmapSize
            : ({ bitmapSize: optionsOrBitmapSize, name: name, origin: origin, texturePath: texturePath } as Mesh2dCreateOptions);
        const value = await new Scene2dAPI(this.configuration).createMesh(options);
        return this.createValueClient('Mesh2d', value) as Mesh2d;
    }

    /**
     * Create a group node in the 2d scene.
     *
     * @returns Create a group node in the 2d scene.
     */
    async createNode(): Promise<Node2d>;
    /**
     * Create a group node in the 2d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns Create a group node in the 2d scene.
     */
    async createNode(layer: Layer | OsbLayer | string | null): Promise<Node2d>;
    /**
     * Create a group node in the 2d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns Create a group node in the 2d scene.
     */
    async createNode(layer: Layer | OsbLayer | string | null, name: string | null): Promise<Node2d>;
    /**
     * Create a group node in the 2d scene.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns Create a group node in the 2d scene.
     */
    async createNode(options: Node2dCreateOptions): Promise<Node2d>;
    /**
     * Create a group node in the 2d scene.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns Create a group node in the 2d scene.
     */
    async createNode(optionsOrLayer?: Node2dCreateOptions | Layer | OsbLayer | string | null, name?: string | null): Promise<Node2d> {
        const options: Node2dCreateOptions = isNode2dCreateOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Node2dCreateOptions);
        const value = await new Scene2dAPI(this.configuration).createNode((() => {
            const layerValue = (options as Node2dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node2dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<Scene2dAPI['createNode']>[0];
            }
            return options as unknown as Parameters<Scene2dAPI['createNode']>[0];
        })());
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns Create a sprite object in the 2d scene.
     */
    async createSprite(texturePath: string): Promise<Sprite2d>;
    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns Create a sprite object in the 2d scene.
     */
    async createSprite(texturePath: string, additive: boolean | null): Promise<Sprite2d>;
    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @returns Create a sprite object in the 2d scene.
     */
    async createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null): Promise<Sprite2d>;
    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @returns Create a sprite object in the 2d scene.
     */
    async createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Promise<Sprite2d>;
    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @returns Create a sprite object in the 2d scene.
     */
    async createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Promise<Sprite2d>;
    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns Create a sprite object in the 2d scene.
     */
    async createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Promise<Sprite2d>;
    /**
     * Create a sprite object in the 2d scene.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 2D anchor origin.
     *
     * @returns Create a sprite object in the 2d scene.
     */
    async createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: OsbOrigin | null): Promise<Sprite2d>;
    /**
     * Create a sprite object in the 2d scene.
     *
     * @param options Create a 2D sprite node value.
     *
     * @returns Create a sprite object in the 2d scene.
     */
    async createSprite(options: Sprite2dCreateOptions): Promise<Sprite2d>;
    /**
     * Create a sprite object in the 2d scene.
     *
     * @param options Create a 2D sprite node value.
     *
     * @returns Create a sprite object in the 2d scene.
     */
    async createSprite(optionsOrTexturePath?: Sprite2dCreateOptions | string, additive?: boolean | null, frameDelay?: number | null, frames?: number | null, loopType?: OsbLoopType | null, name?: string | null, origin?: OsbOrigin | null): Promise<Sprite2d> {
        const options: Sprite2dCreateOptions = isSprite2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, additive: additive, frameDelay: frameDelay, frames: frames, loopType: loopType, name: name, origin: origin } as Sprite2dCreateOptions);
        const value = await new Scene2dAPI(this.configuration).createSprite(options);
        return this.createValueClient('Sprite2d', value) as Sprite2d;
    }

    /**
     * Create a triangle object in the 2d scene.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns Create a triangle object in the 2d scene.
     */
    async createTriangle(texturePath: string): Promise<Triangle2d>;
    /**
     * Create a triangle object in the 2d scene.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a triangle object in the 2d scene.
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null): Promise<Triangle2d>;
    /**
     * Create a triangle object in the 2d scene.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     *
     * @returns Create a triangle object in the 2d scene.
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Promise<Triangle2d>;
    /**
     * Create a triangle object in the 2d scene.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     * @param name An optional triangle node name for generator lookups.
     *
     * @returns Create a triangle object in the 2d scene.
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Promise<Triangle2d>;
    /**
     * Create a triangle object in the 2d scene.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @returns Create a triangle object in the 2d scene.
     */
    async createTriangle(options: Triangle2dCreateOptions): Promise<Triangle2d>;
    /**
     * Create a triangle object in the 2d scene.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @returns Create a triangle object in the 2d scene.
     */
    async createTriangle(optionsOrTexturePath?: Triangle2dCreateOptions | string, bitmapSize?: number[] | null, origin?: OsbOrigin | null, name?: string | null): Promise<Triangle2d> {
        const options: Triangle2dCreateOptions = isTriangle2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin, name: name } as Triangle2dCreateOptions);
        const value = await new Scene2dAPI(this.configuration).createTriangle(options);
        return this.createValueClient('Triangle2d', value) as Triangle2d;
    }

    /**
     * Find an animation node in the 2d scene by index or name.
     *
     * @returns Find an animation node in the 2d scene by index or name.
     */
    async getAnimation(): Promise<Animation2d>;
    /**
     * Find an animation node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find an animation node in the 2d scene by index or name.
     */
    async getAnimation(index: number | null): Promise<Animation2d>;
    /**
     * Find an animation node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @returns Find an animation node in the 2d scene by index or name.
     */
    async getAnimation(index: number | null, name: string | null): Promise<Animation2d>;
    /**
     * Find an animation node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find an animation node in the 2d scene by index or name.
     */
    async getAnimation(options: RuntimeObjectLookupOptions): Promise<Animation2d>;
    /**
     * Find an animation node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find an animation node in the 2d scene by index or name.
     */
    async getAnimation(optionsOrIndex?: RuntimeObjectLookupOptions | number | null, name?: string | null): Promise<Animation2d> {
        const options: RuntimeObjectLookupOptions = isRuntimeObjectLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as RuntimeObjectLookupOptions);
        const value = await new Scene2dAPI(this.configuration).getAnimation({ ...options, scene: this.value } as Parameters<Scene2dAPI['getAnimation']>[0]);
        return this.createValueClient('Animation2d', value) as Animation2d;
    }

    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @returns Find a camera attached to the 2d scene by index or name.
     */
    async getCamera(): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a camera attached to the 2d scene by index or name.
     */
    async getCamera(index: number | null): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param name The camera name to look up.
     *
     * @returns Find a camera attached to the 2d scene by index or name.
     */
    async getCamera(index: number | null, name: string | null): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a camera attached to the 2d scene by index or name.
     */
    async getCamera(options: SceneCameraLookupOptions): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a camera attached to the 2d scene by index or name.
     */
    async getCamera(optionsOrIndex?: SceneCameraLookupOptions | number | null, name?: string | null): Promise<Camera2d | Camera3d> {
        const options: SceneCameraLookupOptions = isSceneCameraLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as SceneCameraLookupOptions);
        const value = await new Scene2dAPI(this.configuration).getCamera({ ...options, scene: this.value } as Parameters<Scene2dAPI['getCamera']>[0]) as { camera2d?: unknown; camera3d?: unknown };
        return value.camera2d != null
            ? (this.createValueClient('Camera2d', value.camera2d) as Camera2d)
            : (this.createValueClient('Camera3d', value.camera3d ?? {}) as Camera3d);
    }

    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @returns Find a 2D camera attached to the 2d scene by index or name.
     */
    async getCamera2d(): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a 2D camera attached to the 2d scene by index or name.
     */
    async getCamera2d(index: number | null): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param name The camera name to look up.
     *
     * @returns Find a 2D camera attached to the 2d scene by index or name.
     */
    async getCamera2d(index: number | null, name: string | null): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 2D camera attached to the 2d scene by index or name.
     */
    async getCamera2d(options: SceneCameraLookupOptions): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 2D camera attached to the 2d scene by index or name.
     */
    async getCamera2d(optionsOrIndex?: SceneCameraLookupOptions | number | null, name?: string | null): Promise<Camera2d> {
        const options: SceneCameraLookupOptions = isSceneCameraLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as SceneCameraLookupOptions);
        const value = await new Scene2dAPI(this.configuration).getCamera2d({ ...options, scene: this.value } as Parameters<Scene2dAPI['getCamera2d']>[0]);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @returns Find a 3D camera attached to the 2d scene by index or name.
     */
    async getCamera3d(): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a 3D camera attached to the 2d scene by index or name.
     */
    async getCamera3d(index: number | null): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param name The camera name to look up.
     *
     * @returns Find a 3D camera attached to the 2d scene by index or name.
     */
    async getCamera3d(index: number | null, name: string | null): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 3D camera attached to the 2d scene by index or name.
     */
    async getCamera3d(options: SceneCameraLookupOptions): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 3D camera attached to the 2d scene by index or name.
     */
    async getCamera3d(optionsOrIndex?: SceneCameraLookupOptions | number | null, name?: string | null): Promise<Camera3d> {
        const options: SceneCameraLookupOptions = isSceneCameraLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as SceneCameraLookupOptions);
        const value = await new Scene2dAPI(this.configuration).getCamera3d({ ...options, scene: this.value } as Parameters<Scene2dAPI['getCamera3d']>[0]);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Find a line node in the 2d scene by index or name.
     *
     * @returns Find a line node in the 2d scene by index or name.
     */
    async getLine(): Promise<Line2d>;
    /**
     * Find a line node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find a line node in the 2d scene by index or name.
     */
    async getLine(index: number | null): Promise<Line2d>;
    /**
     * Find a line node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @returns Find a line node in the 2d scene by index or name.
     */
    async getLine(index: number | null, name: string | null): Promise<Line2d>;
    /**
     * Find a line node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a line node in the 2d scene by index or name.
     */
    async getLine(options: RuntimeObjectLookupOptions): Promise<Line2d>;
    /**
     * Find a line node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a line node in the 2d scene by index or name.
     */
    async getLine(optionsOrIndex?: RuntimeObjectLookupOptions | number | null, name?: string | null): Promise<Line2d> {
        const options: RuntimeObjectLookupOptions = isRuntimeObjectLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as RuntimeObjectLookupOptions);
        const value = await new Scene2dAPI(this.configuration).getLine({ ...options, scene: this.value } as Parameters<Scene2dAPI['getLine']>[0]);
        return this.createValueClient('Line2d', value) as Line2d;
    }

    /**
     * Find a mesh node in the 2d scene by index or name.
     *
     * @returns Find a mesh node in the 2d scene by index or name.
     */
    async getMesh(): Promise<Mesh2d>;
    /**
     * Find a mesh node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find a mesh node in the 2d scene by index or name.
     */
    async getMesh(index: number | null): Promise<Mesh2d>;
    /**
     * Find a mesh node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @returns Find a mesh node in the 2d scene by index or name.
     */
    async getMesh(index: number | null, name: string | null): Promise<Mesh2d>;
    /**
     * Find a mesh node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a mesh node in the 2d scene by index or name.
     */
    async getMesh(options: RuntimeObjectLookupOptions): Promise<Mesh2d>;
    /**
     * Find a mesh node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a mesh node in the 2d scene by index or name.
     */
    async getMesh(optionsOrIndex?: RuntimeObjectLookupOptions | number | null, name?: string | null): Promise<Mesh2d> {
        const options: RuntimeObjectLookupOptions = isRuntimeObjectLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as RuntimeObjectLookupOptions);
        const value = await new Scene2dAPI(this.configuration).getMesh({ ...options, scene: this.value } as Parameters<Scene2dAPI['getMesh']>[0]);
        return this.createValueClient('Mesh2d', value) as Mesh2d;
    }

    /**
     * Find a node in the 2d scene by index or name.
     *
     * @returns Find a node in the 2d scene by index or name.
     */
    async getNode(): Promise<Node2d>;
    /**
     * Find a node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find a node in the 2d scene by index or name.
     */
    async getNode(index: number | null): Promise<Node2d>;
    /**
     * Find a node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @returns Find a node in the 2d scene by index or name.
     */
    async getNode(index: number | null, name: string | null): Promise<Node2d>;
    /**
     * Find a node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a node in the 2d scene by index or name.
     */
    async getNode(options: RuntimeObjectLookupOptions): Promise<Node2d>;
    /**
     * Find a node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a node in the 2d scene by index or name.
     */
    async getNode(optionsOrIndex?: RuntimeObjectLookupOptions | number | null, name?: string | null): Promise<Node2d> {
        const options: RuntimeObjectLookupOptions = isRuntimeObjectLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as RuntimeObjectLookupOptions);
        const value = await new Scene2dAPI(this.configuration).getNode({ ...options, scene: this.value } as Parameters<Scene2dAPI['getNode']>[0]);
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Find a sprite node in the 2d scene by index or name.
     *
     * @returns Find a sprite node in the 2d scene by index or name.
     */
    async getSprite(): Promise<Sprite2d>;
    /**
     * Find a sprite node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find a sprite node in the 2d scene by index or name.
     */
    async getSprite(index: number | null): Promise<Sprite2d>;
    /**
     * Find a sprite node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @returns Find a sprite node in the 2d scene by index or name.
     */
    async getSprite(index: number | null, name: string | null): Promise<Sprite2d>;
    /**
     * Find a sprite node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a sprite node in the 2d scene by index or name.
     */
    async getSprite(options: RuntimeObjectLookupOptions): Promise<Sprite2d>;
    /**
     * Find a sprite node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a sprite node in the 2d scene by index or name.
     */
    async getSprite(optionsOrIndex?: RuntimeObjectLookupOptions | number | null, name?: string | null): Promise<Sprite2d> {
        const options: RuntimeObjectLookupOptions = isRuntimeObjectLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as RuntimeObjectLookupOptions);
        const value = await new Scene2dAPI(this.configuration).getSprite({ ...options, scene: this.value } as Parameters<Scene2dAPI['getSprite']>[0]);
        return this.createValueClient('Sprite2d', value) as Sprite2d;
    }

    /**
     * Find a triangle node in the 2d scene by index or name.
     *
     * @returns Find a triangle node in the 2d scene by index or name.
     */
    async getTriangle(): Promise<Triangle2d>;
    /**
     * Find a triangle node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find a triangle node in the 2d scene by index or name.
     */
    async getTriangle(index: number | null): Promise<Triangle2d>;
    /**
     * Find a triangle node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     * @param name The object name to look up.
     *
     * @returns Find a triangle node in the 2d scene by index or name.
     */
    async getTriangle(index: number | null, name: string | null): Promise<Triangle2d>;
    /**
     * Find a triangle node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a triangle node in the 2d scene by index or name.
     */
    async getTriangle(options: RuntimeObjectLookupOptions): Promise<Triangle2d>;
    /**
     * Find a triangle node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a triangle node in the 2d scene by index or name.
     */
    async getTriangle(optionsOrIndex?: RuntimeObjectLookupOptions | number | null, name?: string | null): Promise<Triangle2d> {
        const options: RuntimeObjectLookupOptions = isRuntimeObjectLookupOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as RuntimeObjectLookupOptions);
        const value = await new Scene2dAPI(this.configuration).getTriangle({ ...options, scene: this.value } as Parameters<Scene2dAPI['getTriangle']>[0]);
        return this.createValueClient('Triangle2d', value) as Triangle2d;
    }

    /**
     * Return the 2d scene's identity, root, timeline and bake information.
     *
     * @returns Return the 2d scene's identity, root, timeline and bake information.
     */
    async info(): Promise<Scene2dInfo> {
        return new Scene2dAPI(this.configuration).info({ scene: this.value } as Parameters<Scene2dAPI['info']>[0]);
    }

    /**
     * Sample the 2d scene's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's opacity at a time.
     */
    async opacityAt(time: number): Promise<number>;
    /**
     * Sample the 2d scene's opacity at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's opacity at a time.
     */
    async opacityAt(options: Scene2dStateOptions): Promise<number>;
    /**
     * Sample the 2d scene's opacity at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's opacity at a time.
     */
    async opacityAt(optionsOrTime?: Scene2dStateOptions | number): Promise<number> {
        const options: Scene2dStateOptions = isScene2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene2dStateOptions);
        return (await new Scene2dAPI(this.configuration).opacityAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['opacityAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's position at a time.
     */
    async positionAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d scene's position at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's position at a time.
     */
    async positionAt(options: Scene2dStateOptions): Promise<Vector2>;
    /**
     * Sample the 2d scene's position at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's position at a time.
     */
    async positionAt(optionsOrTime?: Scene2dStateOptions | number): Promise<Vector2> {
        const options: Scene2dStateOptions = isScene2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene2dStateOptions);
        return (await new Scene2dAPI(this.configuration).positionAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's rotation at a time.
     */
    async rotationAt(time: number): Promise<number>;
    /**
     * Sample the 2d scene's rotation at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's rotation at a time.
     */
    async rotationAt(options: Scene2dStateOptions): Promise<number>;
    /**
     * Sample the 2d scene's rotation at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's rotation at a time.
     */
    async rotationAt(optionsOrTime?: Scene2dStateOptions | number): Promise<number> {
        const options: Scene2dStateOptions = isScene2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene2dStateOptions);
        return (await new Scene2dAPI(this.configuration).rotationAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's scale at a time.
     */
    async scaleAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d scene's scale at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's scale at a time.
     */
    async scaleAt(options: Scene2dStateOptions): Promise<Vector2>;
    /**
     * Sample the 2d scene's scale at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's scale at a time.
     */
    async scaleAt(optionsOrTime?: Scene2dStateOptions | number): Promise<Vector2> {
        const options: Scene2dStateOptions = isScene2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene2dStateOptions);
        return (await new Scene2dAPI(this.configuration).scaleAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['scaleAt']>[0])).value;
    }

    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[]): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[]): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     * @param vertices The mesh vertices.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null, vertices: Vector2[]): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(options: Object2dConfigureOptions): Promise<Scene2dInfo>;
    /**
     * Update the 2d scene's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2d scene's initial state and return its information.
     */
    async setInitialState(optionsOrAdditive?: Object2dConfigureOptions | boolean | null, anchor?: Vector2 | null, bitmapSize?: number[] | null, color?: Color4 | null, commandSplitThreshold?: number | null, dofDisabled?: boolean | null, dofLevel?: number | null, end?: Channel2d | null, exclude?: boolean | null, faces?: MeshFace[], flipH?: boolean | null, flipV?: boolean | null, layer?: OsbLayer | null, lodDisabled?: boolean | null, lodLevel?: number | null, materials?: unknown, name?: string | null, opacity?: number | null, origin?: OsbOrigin | null, points?: Channel2d[], position?: Vector2 | null, rotation?: number | null, scale?: Vector2 | null, start?: Channel2d | null, texturePath?: string | null, thickness?: Channel2d | null, vertices?: Vector2[]): Promise<Scene2dInfo> {
        const options: Object2dConfigureOptions = isObject2dConfigureOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, anchor: anchor, bitmapSize: bitmapSize, color: color, commandSplitThreshold: commandSplitThreshold, dofDisabled: dofDisabled, dofLevel: dofLevel, end: end, exclude: exclude, faces: faces, flipH: flipH, flipV: flipV, layer: layer, lodDisabled: lodDisabled, lodLevel: lodLevel, materials: materials, name: name, opacity: opacity, origin: origin, points: points, position: position, rotation: rotation, scale: scale, start: start, texturePath: texturePath, thickness: thickness, vertices: vertices } as Object2dConfigureOptions);
        return new Scene2dAPI(this.configuration).setInitialState({ ...options, object: this.value } as Parameters<Scene2dAPI['setInitialState']>[0]);
    }

    /**
     * Sample the 2d scene's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's state at a time.
     */
    async stateAt(time: number): Promise<Scene2dState>;
    /**
     * Sample the 2d scene's state at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's state at a time.
     */
    async stateAt(options: Scene2dStateOptions): Promise<Scene2dState>;
    /**
     * Sample the 2d scene's state at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's state at a time.
     */
    async stateAt(optionsOrTime?: Scene2dStateOptions | number): Promise<Scene2dState> {
        const options: Scene2dStateOptions = isScene2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene2dStateOptions);
        return new Scene2dAPI(this.configuration).stateAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 2d scene's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's world color at a time.
     */
    async worldColorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2d scene's world color at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world color at a time.
     */
    async worldColorAt(options: Scene2dStateOptions): Promise<Color4>;
    /**
     * Sample the 2d scene's world color at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world color at a time.
     */
    async worldColorAt(optionsOrTime?: Scene2dStateOptions | number): Promise<Color4> {
        const options: Scene2dStateOptions = isScene2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene2dStateOptions);
        return (await new Scene2dAPI(this.configuration).worldColorAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['worldColorAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's world opacity at a time.
     */
    async worldOpacityAt(time: number): Promise<number>;
    /**
     * Sample the 2d scene's world opacity at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world opacity at a time.
     */
    async worldOpacityAt(options: Scene2dStateOptions): Promise<number>;
    /**
     * Sample the 2d scene's world opacity at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world opacity at a time.
     */
    async worldOpacityAt(optionsOrTime?: Scene2dStateOptions | number): Promise<number> {
        const options: Scene2dStateOptions = isScene2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene2dStateOptions);
        return (await new Scene2dAPI(this.configuration).worldOpacityAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['worldOpacityAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's world position at a time.
     */
    async worldPositionAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d scene's world position at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world position at a time.
     */
    async worldPositionAt(options: Scene2dStateOptions): Promise<Vector2>;
    /**
     * Sample the 2d scene's world position at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world position at a time.
     */
    async worldPositionAt(optionsOrTime?: Scene2dStateOptions | number): Promise<Vector2> {
        const options: Scene2dStateOptions = isScene2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene2dStateOptions);
        return (await new Scene2dAPI(this.configuration).worldPositionAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's world rotation at a time.
     */
    async worldRotationAt(time: number): Promise<number>;
    /**
     * Sample the 2d scene's world rotation at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world rotation at a time.
     */
    async worldRotationAt(options: Scene2dStateOptions): Promise<number>;
    /**
     * Sample the 2d scene's world rotation at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world rotation at a time.
     */
    async worldRotationAt(optionsOrTime?: Scene2dStateOptions | number): Promise<number> {
        const options: Scene2dStateOptions = isScene2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene2dStateOptions);
        return (await new Scene2dAPI(this.configuration).worldRotationAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's world scale at a time.
     */
    async worldScaleAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d scene's world scale at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world scale at a time.
     */
    async worldScaleAt(options: Scene2dStateOptions): Promise<Vector2>;
    /**
     * Sample the 2d scene's world scale at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world scale at a time.
     */
    async worldScaleAt(optionsOrTime?: Scene2dStateOptions | number): Promise<Vector2> {
        const options: Scene2dStateOptions = isScene2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Scene2dStateOptions);
        return (await new Scene2dAPI(this.configuration).worldScaleAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['worldScaleAt']>[0])).value;
    }
}
