import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { StoryboardObjectGeneratorAPI } from '../../../../api/storyboard/StoryboardObjectGeneratorAPI';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { World } from '../../../../models/scene/World';
import type { EffectLayer } from '../../../runtime/storyboard/EffectLayer';
import type { EffectLayer2d } from '../../../runtime/storyboard/EffectLayer2d';
import type { EffectLayer3d } from '../../../runtime/storyboard/EffectLayer3d';
import type { Layer2d } from '../../../runtime/storyboard/Layer2d';
import type { Layer3d } from '../../../runtime/storyboard/Layer3d';
import type { EffectLayerCreateOptions, LayerHandleOptions } from '../../../options';
import { isEffectLayerCreateOptions, isLayerHandleOptions } from '../../../options';

/**
 * The abstract osbClient `StoryboardObjectGenerator` base client.
 */
export abstract class StoryboardObjectGenerator implements Disposable {
    /** Creates a new `StoryboardObjectGenerator` base client. */
    constructor(
        protected readonly configuration: Configuration,
        readonly value: World
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates the public effect-layer client for a layer handle. */
    protected createEffectLayerClient(_handle: number): EffectLayer {
        throw new Error('Unsupported effect-layer client');
    }

    /** Creates a public runtime value client from an operation result. */
    protected createValueClient(tag: string, _value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     *
     * @returns Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     */
    createEffectLayer(): EffectLayer;
    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     *
     * @param index The layer index to look up.
     *
     * @returns Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     */
    createEffectLayer(index: number | null): EffectLayer;
    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     *
     * @param index The layer index to look up.
     * @param options The remaining options (`name`, `osbLayer`).
     *
     * @returns Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     */
    createEffectLayer(index: number | null, options?: Omit<EffectLayerCreateOptions, 'index'>): EffectLayer;
    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @returns Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     */
    createEffectLayer(options: EffectLayerCreateOptions): EffectLayer;
    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @returns Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).
     */
    createEffectLayer(...args: unknown[]): EffectLayer {
        const options: EffectLayerCreateOptions =
            args.length === 1 && isEffectLayerCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as EffectLayerCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as EffectLayerCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as EffectLayerCreateOptions)
            : (() => {
                  throw new TypeError(`createEffectLayer: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StoryboardObjectGeneratorAPI(this.configuration).createEffectLayer(options)) as { layer?: number };
        return this.createEffectLayerClient(value.layer ?? 0);
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @returns Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    createEffectLayer2d(): EffectLayer2d;
    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param index The layer index to look up.
     *
     * @returns Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    createEffectLayer2d(index: number | null): EffectLayer2d;
    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param index The layer index to look up.
     * @param options The remaining options (`name`, `osbLayer`).
     *
     * @returns Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    createEffectLayer2d(index: number | null, options?: Omit<EffectLayerCreateOptions, 'index'>): EffectLayer2d;
    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @returns Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    createEffectLayer2d(options: EffectLayerCreateOptions): EffectLayer2d;
    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @returns Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    createEffectLayer2d(...args: unknown[]): EffectLayer2d {
        const options: EffectLayerCreateOptions =
            args.length === 1 && isEffectLayerCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as EffectLayerCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as EffectLayerCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as EffectLayerCreateOptions)
            : (() => {
                  throw new TypeError(`createEffectLayer2d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StoryboardObjectGeneratorAPI(this.configuration).createEffectLayer2d(options));
        return this.createValueClient('EffectLayer2d', value) as EffectLayer2d;
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @returns Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    createEffectLayer3d(): EffectLayer3d;
    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param index The layer index to look up.
     *
     * @returns Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    createEffectLayer3d(index: number | null): EffectLayer3d;
    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param index The layer index to look up.
     * @param options The remaining options (`name`, `osbLayer`).
     *
     * @returns Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    createEffectLayer3d(index: number | null, options?: Omit<EffectLayerCreateOptions, 'index'>): EffectLayer3d;
    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @returns Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    createEffectLayer3d(options: EffectLayerCreateOptions): EffectLayer3d;
    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @returns Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    createEffectLayer3d(...args: unknown[]): EffectLayer3d {
        const options: EffectLayerCreateOptions =
            args.length === 1 && isEffectLayerCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as EffectLayerCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as EffectLayerCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as EffectLayerCreateOptions)
            : (() => {
                  throw new TypeError(`createEffectLayer3d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StoryboardObjectGeneratorAPI(this.configuration).createEffectLayer3d(options));
        return this.createValueClient('EffectLayer3d', value) as EffectLayer3d;
    }

    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model.
     *
     * @returns Resolve or create a storyboard layer and bind it to the effect-layer model.
     */
    getEffectLayer(): EffectLayer;
    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model.
     *
     * @param index The layer index to look up.
     *
     * @returns Resolve or create a storyboard layer and bind it to the effect-layer model.
     */
    getEffectLayer(index: number | null): EffectLayer;
    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model.
     *
     * @param index The layer index to look up.
     * @param options The remaining options (`name`, `osbLayer`).
     *
     * @returns Resolve or create a storyboard layer and bind it to the effect-layer model.
     */
    getEffectLayer(index: number | null, options?: Omit<EffectLayerCreateOptions, 'index'>): EffectLayer;
    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @returns Resolve or create a storyboard layer and bind it to the effect-layer model.
     */
    getEffectLayer(options: EffectLayerCreateOptions): EffectLayer;
    /**
     * Resolve or create a storyboard layer and bind it to the effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @returns Resolve or create a storyboard layer and bind it to the effect-layer model.
     */
    getEffectLayer(...args: unknown[]): EffectLayer {
        const options: EffectLayerCreateOptions =
            args.length === 1 && isEffectLayerCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as EffectLayerCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as EffectLayerCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as EffectLayerCreateOptions)
            : (() => {
                  throw new TypeError(`getEffectLayer: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StoryboardObjectGeneratorAPI(this.configuration).getEffectLayer(options)) as { layer?: number };
        return this.createEffectLayerClient(value.layer ?? 0);
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @returns Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    getEffectLayer2d(): EffectLayer2d;
    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param index The layer index to look up.
     *
     * @returns Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    getEffectLayer2d(index: number | null): EffectLayer2d;
    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param index The layer index to look up.
     * @param options The remaining options (`name`, `osbLayer`).
     *
     * @returns Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    getEffectLayer2d(index: number | null, options?: Omit<EffectLayerCreateOptions, 'index'>): EffectLayer2d;
    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @returns Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    getEffectLayer2d(options: EffectLayerCreateOptions): EffectLayer2d;
    /**
     * Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @returns Resolve or create a storyboard layer and bind it to the 2D effect-layer model.
     */
    getEffectLayer2d(...args: unknown[]): EffectLayer2d {
        const options: EffectLayerCreateOptions =
            args.length === 1 && isEffectLayerCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as EffectLayerCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as EffectLayerCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as EffectLayerCreateOptions)
            : (() => {
                  throw new TypeError(`getEffectLayer2d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StoryboardObjectGeneratorAPI(this.configuration).getEffectLayer2d(options));
        return this.createValueClient('EffectLayer2d', value) as EffectLayer2d;
    }

    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @returns Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    getEffectLayer3d(): EffectLayer3d;
    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param index The layer index to look up.
     *
     * @returns Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    getEffectLayer3d(index: number | null): EffectLayer3d;
    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param index The layer index to look up.
     * @param options The remaining options (`name`, `osbLayer`).
     *
     * @returns Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    getEffectLayer3d(index: number | null, options?: Omit<EffectLayerCreateOptions, 'index'>): EffectLayer3d;
    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @returns Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    getEffectLayer3d(options: EffectLayerCreateOptions): EffectLayer3d;
    /**
     * Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     *
     * @param options Create an effect layer (or resolve an existing layer bound to the effect-layer model).
     *
     * @returns Resolve or create a storyboard layer and bind it to the 3D effect-layer model.
     */
    getEffectLayer3d(...args: unknown[]): EffectLayer3d {
        const options: EffectLayerCreateOptions =
            args.length === 1 && isEffectLayerCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as EffectLayerCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as EffectLayerCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as EffectLayerCreateOptions)
            : (() => {
                  throw new TypeError(`getEffectLayer3d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StoryboardObjectGeneratorAPI(this.configuration).getEffectLayer3d(options));
        return this.createValueClient('EffectLayer3d', value) as EffectLayer3d;
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2d(): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2d(name: string | null): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2d(name: string | null, osbLayer: OsbLayer | null): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options The remaining options (`index`).
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2d(name: string | null, osbLayer: OsbLayer | null, options?: Omit<LayerHandleOptions, 'name' | 'osbLayer'>): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2d(options: LayerHandleOptions): Layer2d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    getLayer2d(...args: unknown[]): Layer2d {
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
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StoryboardObjectGeneratorAPI(this.configuration).getLayer2d(options));
        return this.createValueClient('Layer2d', value) as Layer2d;
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3d(): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3d(name: string | null): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3d(name: string | null, osbLayer: OsbLayer | null): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options The remaining options (`index`).
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3d(name: string | null, osbLayer: OsbLayer | null, options?: Omit<LayerHandleOptions, 'name' | 'osbLayer'>): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3d(options: LayerHandleOptions): Layer3d;
    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @returns Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    getLayer3d(...args: unknown[]): Layer3d {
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
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StoryboardObjectGeneratorAPI(this.configuration).getLayer3d(options));
        return this.createValueClient('Layer3d', value) as Layer3d;
    }
}
