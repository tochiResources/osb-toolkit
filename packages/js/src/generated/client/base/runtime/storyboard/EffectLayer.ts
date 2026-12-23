import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { EffectLayerAPI } from '../../../../api/storyboard/EffectLayerAPI';
import { LayerAPI } from '../../../../api/storyboard/LayerAPI';
import { Layer as LayerBase } from './Layer';
import type { Effect } from '../../../../models/effects/Effect';
import type { EffectsResult } from '../../../../models/api/effects/EffectsResult';
import type { EffectLayerAddEffectsOptions, EffectLayerAddOptions, EffectLayerGetOptions, EffectLayerRemoveEffectsOptions, EffectLayerRemoveOptions } from '../../../options';
import { isEffectLayerAddEffectsOptions, isEffectLayerAddOptions, isEffectLayerGetOptions, isEffectLayerRemoveEffectsOptions, isEffectLayerRemoveOptions } from '../../../options';

/**
 * The abstract osbClient `EffectLayer` base client.
 */
export abstract class EffectLayer extends LayerBase implements Disposable {
    /** Creates a new `EffectLayer` base client. */
    constructor(
        configuration: Configuration,
        _api: EffectLayerAPI,
        handle: number
    ) {
        super(configuration, new LayerAPI(configuration), handle);
    }

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /**
     * Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     *
     * @param effect The effect to add.
     *
     * @returns Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     */
    addEffect(effect: Effect): Effect;
    /**
     * Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     *
     * @param effect The effect to add.
     * @param options The remaining options (`index`).
     *
     * @returns Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     */
    addEffect(effect: Effect, options?: Omit<EffectLayerAddOptions, 'effect'>): Effect;
    /**
     * Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     *
     * @param options Add one effect to a layer handle (`EffectLayer.addEffect`).
     *
     * @returns Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     */
    addEffect(options: EffectLayerAddOptions): Effect;
    /**
     * Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     *
     * @param options Add one effect to a layer handle (`EffectLayer.addEffect`).
     *
     * @returns Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
     */
    addEffect(...args: unknown[]): Effect {
        const options: EffectLayerAddOptions =
            args.length === 1 && isEffectLayerAddOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ effect: args[0] } as EffectLayerAddOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), effect: args[0] } as EffectLayerAddOptions)
            : (() => {
                  throw new TypeError(`addEffect: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayerAPI(this.configuration).addEffect({ layer: this.handle, ...options }));
    }

    /**
     * Add several effects to an effect layer and return its effects.
     *
     * @param effects The effects to add.
     *
     * @returns Add several effects to an effect layer and return its effects.
     */
    addEffects(effects: Effect[]): EffectsResult;
    /**
     * Add several effects to an effect layer and return its effects.
     *
     * @param options Add several effects to a layer handle (`EffectLayer.addEffects`).
     *
     * @returns Add several effects to an effect layer and return its effects.
     */
    addEffects(options: EffectLayerAddEffectsOptions): EffectsResult;
    /**
     * Add several effects to an effect layer and return its effects.
     *
     * @param options Add several effects to a layer handle (`EffectLayer.addEffects`).
     *
     * @returns Add several effects to an effect layer and return its effects.
     */
    addEffects(...args: unknown[]): EffectsResult {
        const options: EffectLayerAddEffectsOptions =
            args.length === 1 && isEffectLayerAddEffectsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ effects: args[0] } as EffectLayerAddEffectsOptions)
            : (() => {
                  throw new TypeError(`addEffects: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayerAPI(this.configuration).addEffects({ layer: this.handle, ...options }));
    }

    /**
     * Look up one effect on an effect layer by index.
     *
     * @param index The effect index to look up.
     *
     * @returns Look up one effect on an effect layer by index.
     */
    getEffect(index: number): Effect;
    /**
     * Look up one effect on an effect layer by index.
     *
     * @param options Look up one effect on a layer handle (`EffectLayer.getEffect`).
     *
     * @returns Look up one effect on an effect layer by index.
     */
    getEffect(options: EffectLayerGetOptions): Effect;
    /**
     * Look up one effect on an effect layer by index.
     *
     * @param options Look up one effect on a layer handle (`EffectLayer.getEffect`).
     *
     * @returns Look up one effect on an effect layer by index.
     */
    getEffect(...args: unknown[]): Effect {
        const options: EffectLayerGetOptions =
            args.length === 1 && isEffectLayerGetOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as EffectLayerGetOptions)
            : (() => {
                  throw new TypeError(`getEffect: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayerAPI(this.configuration).getEffect({ layer: this.handle, ...options }));
    }

    /**
     * Read the effects attached to an effect layer.
     *
     * @returns Read the effects attached to an effect layer.
     */
    getEffects(): EffectsResult {
        return new EffectLayerAPI(this.configuration).getEffects({ layer: this.handle });
    }

    /**
     * Remove one effect from an effect layer by index and return the removed effect.
     *
     * @param index The effect index to remove.
     *
     * @returns Remove one effect from an effect layer by index and return the removed effect.
     */
    removeEffect(index: number): Effect;
    /**
     * Remove one effect from an effect layer by index and return the removed effect.
     *
     * @param options Remove one effect from a layer handle (`EffectLayer.removeEffect`).
     *
     * @returns Remove one effect from an effect layer by index and return the removed effect.
     */
    removeEffect(options: EffectLayerRemoveOptions): Effect;
    /**
     * Remove one effect from an effect layer by index and return the removed effect.
     *
     * @param options Remove one effect from a layer handle (`EffectLayer.removeEffect`).
     *
     * @returns Remove one effect from an effect layer by index and return the removed effect.
     */
    removeEffect(...args: unknown[]): Effect {
        const options: EffectLayerRemoveOptions =
            args.length === 1 && isEffectLayerRemoveOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as EffectLayerRemoveOptions)
            : (() => {
                  throw new TypeError(`removeEffect: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayerAPI(this.configuration).removeEffect({ layer: this.handle, ...options }));
    }

    /**
     * Remove several effects from an effect layer by index and return the removed effects.
     *
     * @param indexes The effect indexes to remove.
     *
     * @returns Remove several effects from an effect layer by index and return the removed effects.
     */
    removeEffects(indexes: number[]): EffectsResult;
    /**
     * Remove several effects from an effect layer by index and return the removed effects.
     *
     * @param options Remove several effects from a layer handle (`EffectLayer.removeEffects`).
     *
     * @returns Remove several effects from an effect layer by index and return the removed effects.
     */
    removeEffects(options: EffectLayerRemoveEffectsOptions): EffectsResult;
    /**
     * Remove several effects from an effect layer by index and return the removed effects.
     *
     * @param options Remove several effects from a layer handle (`EffectLayer.removeEffects`).
     *
     * @returns Remove several effects from an effect layer by index and return the removed effects.
     */
    removeEffects(...args: unknown[]): EffectsResult {
        const options: EffectLayerRemoveEffectsOptions =
            args.length === 1 && isEffectLayerRemoveEffectsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ indexes: args[0] } as EffectLayerRemoveEffectsOptions)
            : (() => {
                  throw new TypeError(`removeEffects: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayerAPI(this.configuration).removeEffects({ layer: this.handle, ...options }));
    }
}
