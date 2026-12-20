import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { StoryboardObjectScene3dAPI } from '../../../../api/scene/StoryboardObjectScene3dAPI';
import { Object3d as Object3dBase } from '../storyboard/Object3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { Scene3d } from '../../../../models/scene/Scene3d';
import { Layer2dFromJSON } from '../../../../models/storyboard/Layer2d';
import { Layer3dFromJSON } from '../../../../models/storyboard/Layer3d';
import { LayerHandleRequestToJSON } from '../../../../models/api/storyboard/LayerHandleRequest';
import type { Layer2d } from '../../../runtime/storyboard/Layer2d';
import type { Layer3d } from '../../../runtime/storyboard/Layer3d';
import type { LayerHandleOptions } from '../../../options';
import { isLayerHandleOptions } from '../../../options';

/**
 * The abstract osbClient `StoryboardObjectScene3d` base client.
 */
export abstract class StoryboardObjectScene3d extends Object3dBase implements Disposable {
    /** Creates a new `StoryboardObjectScene3d` base client. */
    constructor(
        configuration: Configuration,
        value: Scene3d
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Scene3d & Object3d;

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates a public runtime value client from an operation result. */
    protected createValueClient(tag: string, _value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    async getLayer2d(): Promise<Layer2d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    async getLayer2d(name: string | null): Promise<Layer2d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    async getLayer2d(name: string | null, osbLayer: OsbLayer | null): Promise<Layer2d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options The remaining options (`index`).
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    async getLayer2d(name: string | null, osbLayer: OsbLayer | null, options?: Omit<LayerHandleOptions, 'name' | 'osbLayer'>): Promise<Layer2d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    async getLayer2d(options: LayerHandleOptions): Promise<Layer2d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    async getLayer2d(...args: unknown[]): Promise<Layer2d> {
        const options: LayerHandleOptions =
            args.length === 1 && isLayerHandleOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as LayerHandleOptions)
            : args.length === 1
            ? ({ name: args[0] } as LayerHandleOptions)
            : args.length === 2
            ? ({ name: args[0], osbLayer: args[1] } as LayerHandleOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), name: args[0], osbLayer: args[1] } as LayerHandleOptions)
            : (() => {
                  throw new TypeError(`getLayer2d: unsupported arguments`);
              })();
        const value = await new StoryboardObjectScene3dAPI(this.configuration).getLayer2d(options);
        return this.createValueClient('Layer2d', value) as Layer2d;
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * Synchronous variant of `getLayer2d`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2dSync(): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * Synchronous variant of `getLayer2d`.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2dSync(name: string | null): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * Synchronous variant of `getLayer2d`.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2dSync(name: string | null, osbLayer: OsbLayer | null): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * Synchronous variant of `getLayer2d`.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options The remaining options (`index`).
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2dSync(name: string | null, osbLayer: OsbLayer | null, options?: Omit<LayerHandleOptions, 'name' | 'osbLayer'>): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * Synchronous variant of `getLayer2d`.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2dSync(options: LayerHandleOptions): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * Synchronous variant of `getLayer2d`.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2dSync(...args: unknown[]): Layer2d {
        const options: LayerHandleOptions =
            args.length === 1 && isLayerHandleOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as LayerHandleOptions)
            : args.length === 1
            ? ({ name: args[0] } as LayerHandleOptions)
            : args.length === 2
            ? ({ name: args[0], osbLayer: args[1] } as LayerHandleOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), name: args[0], osbLayer: args[1] } as LayerHandleOptions)
            : (() => {
                  throw new TypeError(`getLayer2d: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'StoryboardObjectScene3d.getLayer2d', LayerHandleRequestToJSON(options), Layer2dFromJSON);
        return this.createValueClient('Layer2d', value) as Layer2d;
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    async getLayer3d(): Promise<Layer3d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    async getLayer3d(name: string | null): Promise<Layer3d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    async getLayer3d(name: string | null, osbLayer: OsbLayer | null): Promise<Layer3d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options The remaining options (`index`).
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    async getLayer3d(name: string | null, osbLayer: OsbLayer | null, options?: Omit<LayerHandleOptions, 'name' | 'osbLayer'>): Promise<Layer3d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    async getLayer3d(options: LayerHandleOptions): Promise<Layer3d>;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    async getLayer3d(...args: unknown[]): Promise<Layer3d> {
        const options: LayerHandleOptions =
            args.length === 1 && isLayerHandleOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as LayerHandleOptions)
            : args.length === 1
            ? ({ name: args[0] } as LayerHandleOptions)
            : args.length === 2
            ? ({ name: args[0], osbLayer: args[1] } as LayerHandleOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), name: args[0], osbLayer: args[1] } as LayerHandleOptions)
            : (() => {
                  throw new TypeError(`getLayer3d: unsupported arguments`);
              })();
        const value = await new StoryboardObjectScene3dAPI(this.configuration).getLayer3d(options);
        return this.createValueClient('Layer3d', value) as Layer3d;
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * Synchronous variant of `getLayer3d`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3dSync(): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * Synchronous variant of `getLayer3d`.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3dSync(name: string | null): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * Synchronous variant of `getLayer3d`.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3dSync(name: string | null, osbLayer: OsbLayer | null): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * Synchronous variant of `getLayer3d`.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options The remaining options (`index`).
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3dSync(name: string | null, osbLayer: OsbLayer | null, options?: Omit<LayerHandleOptions, 'name' | 'osbLayer'>): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * Synchronous variant of `getLayer3d`.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3dSync(options: LayerHandleOptions): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * Synchronous variant of `getLayer3d`.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3dSync(...args: unknown[]): Layer3d {
        const options: LayerHandleOptions =
            args.length === 1 && isLayerHandleOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as LayerHandleOptions)
            : args.length === 1
            ? ({ name: args[0] } as LayerHandleOptions)
            : args.length === 2
            ? ({ name: args[0], osbLayer: args[1] } as LayerHandleOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), name: args[0], osbLayer: args[1] } as LayerHandleOptions)
            : (() => {
                  throw new TypeError(`getLayer3d: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'StoryboardObjectScene3d.getLayer3d', LayerHandleRequestToJSON(options), Layer3dFromJSON);
        return this.createValueClient('Layer3d', value) as Layer3d;
    }
}
