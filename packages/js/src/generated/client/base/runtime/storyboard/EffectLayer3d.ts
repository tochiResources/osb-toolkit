import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { EffectLayer3dAPI } from '../../../../api/storyboard/EffectLayer3dAPI';
import { Layer3d as Layer3dBase } from './Layer3d';
import type { Effect } from '../../../../models/effects/Effect';
import type { EffectsResult } from '../../../../models/api/effects/EffectsResult';
import type { Layer3d } from '../../../../models/storyboard/Layer3d';
import type { EffectLayer3dAddEffectsOptions, EffectLayer3dAddOptions, EffectLayer3dGetOptions, EffectLayer3dRemoveEffectsOptions, EffectLayer3dRemoveOptions } from '../../../options';
import { isEffectLayer3dAddEffectsOptions, isEffectLayer3dAddOptions, isEffectLayer3dGetOptions, isEffectLayer3dRemoveEffectsOptions, isEffectLayer3dRemoveOptions } from '../../../options';

/**
 * The abstract osbClient `EffectLayer3d` base client.
 */
export abstract class EffectLayer3d extends Layer3dBase implements Disposable {
    /** Creates a new `EffectLayer3d` base client. */
    constructor(
        configuration: Configuration,
        value: Layer3d
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Layer3d;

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
     * Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     *
     * @param effect The effect to add.
     *
     * @returns Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     */
    addEffect(effect: Effect): Effect;
    /**
     * Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     *
     * @param effect The effect to add.
     * @param options The remaining options (`index`).
     *
     * @returns Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     */
    addEffect(effect: Effect, options?: Omit<EffectLayer3dAddOptions, 'effect'>): Effect;
    /**
     * Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     *
     * @param options Add one effect to a 3D layer (`EffectLayer3d.addEffect`).
     *
     * @returns Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     */
    addEffect(options: EffectLayer3dAddOptions): Effect;
    /**
     * Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     *
     * @param options Add one effect to a 3D layer (`EffectLayer3d.addEffect`).
     *
     * @returns Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
     */
    addEffect(...args: unknown[]): Effect {
        const options: EffectLayer3dAddOptions =
            args.length === 1 && isEffectLayer3dAddOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ effect: args[0] } as EffectLayer3dAddOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), effect: args[0] } as EffectLayer3dAddOptions)
            : (() => {
                  throw new TypeError(`addEffect: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayer3dAPI(this.configuration).addEffect({ ...options, layer: this.value } as Parameters<EffectLayer3dAPI['addEffect']>[0]));
    }

    /**
     * Add several effects to a 3D effect layer and return its effects.
     *
     * @param effects The effects to add.
     *
     * @returns Add several effects to a 3D effect layer and return its effects.
     */
    addEffects(effects: Effect[]): EffectsResult;
    /**
     * Add several effects to a 3D effect layer and return its effects.
     *
     * @param options Add several effects to a 3D layer (`EffectLayer3d.addEffects`).
     *
     * @returns Add several effects to a 3D effect layer and return its effects.
     */
    addEffects(options: EffectLayer3dAddEffectsOptions): EffectsResult;
    /**
     * Add several effects to a 3D effect layer and return its effects.
     *
     * @param options Add several effects to a 3D layer (`EffectLayer3d.addEffects`).
     *
     * @returns Add several effects to a 3D effect layer and return its effects.
     */
    addEffects(...args: unknown[]): EffectsResult {
        const options: EffectLayer3dAddEffectsOptions =
            args.length === 1 && isEffectLayer3dAddEffectsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ effects: args[0] } as EffectLayer3dAddEffectsOptions)
            : (() => {
                  throw new TypeError(`addEffects: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayer3dAPI(this.configuration).addEffects({ ...options, layer: this.value } as Parameters<EffectLayer3dAPI['addEffects']>[0]));
    }

    /**
     * Look up one effect on a 3D effect layer by index.
     *
     * @param index The effect index to look up.
     *
     * @returns Look up one effect on a 3D effect layer by index.
     */
    getEffect(index: number): Effect;
    /**
     * Look up one effect on a 3D effect layer by index.
     *
     * @param options Look up one effect on a 3D layer (`EffectLayer3d.getEffect`).
     *
     * @returns Look up one effect on a 3D effect layer by index.
     */
    getEffect(options: EffectLayer3dGetOptions): Effect;
    /**
     * Look up one effect on a 3D effect layer by index.
     *
     * @param options Look up one effect on a 3D layer (`EffectLayer3d.getEffect`).
     *
     * @returns Look up one effect on a 3D effect layer by index.
     */
    getEffect(...args: unknown[]): Effect {
        const options: EffectLayer3dGetOptions =
            args.length === 1 && isEffectLayer3dGetOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as EffectLayer3dGetOptions)
            : (() => {
                  throw new TypeError(`getEffect: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayer3dAPI(this.configuration).getEffect({ ...options, layer: this.value } as Parameters<EffectLayer3dAPI['getEffect']>[0]));
    }

    /**
     * Read the effects attached to a 3D effect layer.
     *
     * @returns Read the effects attached to a 3D effect layer.
     */
    getEffects(): EffectsResult {
        return new EffectLayer3dAPI(this.configuration).getEffects({ layer: this.value } as Parameters<EffectLayer3dAPI['getEffects']>[0]);
    }

    /**
     * Remove one effect from a 3D effect layer by index and return the removed effect.
     *
     * @param index The effect index to remove.
     *
     * @returns Remove one effect from a 3D effect layer by index and return the removed effect.
     */
    removeEffect(index: number): Effect;
    /**
     * Remove one effect from a 3D effect layer by index and return the removed effect.
     *
     * @param options Remove one effect from a 3D layer (`EffectLayer3d.removeEffect`).
     *
     * @returns Remove one effect from a 3D effect layer by index and return the removed effect.
     */
    removeEffect(options: EffectLayer3dRemoveOptions): Effect;
    /**
     * Remove one effect from a 3D effect layer by index and return the removed effect.
     *
     * @param options Remove one effect from a 3D layer (`EffectLayer3d.removeEffect`).
     *
     * @returns Remove one effect from a 3D effect layer by index and return the removed effect.
     */
    removeEffect(...args: unknown[]): Effect {
        const options: EffectLayer3dRemoveOptions =
            args.length === 1 && isEffectLayer3dRemoveOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as EffectLayer3dRemoveOptions)
            : (() => {
                  throw new TypeError(`removeEffect: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayer3dAPI(this.configuration).removeEffect({ ...options, layer: this.value } as Parameters<EffectLayer3dAPI['removeEffect']>[0]));
    }

    /**
     * Remove several effects from a 3D effect layer by index and return the removed effects.
     *
     * @param indexes The effect indexes to remove.
     *
     * @returns Remove several effects from a 3D effect layer by index and return the removed effects.
     */
    removeEffects(indexes: number[]): EffectsResult;
    /**
     * Remove several effects from a 3D effect layer by index and return the removed effects.
     *
     * @param options Remove several effects from a 3D layer (`EffectLayer3d.removeEffects`).
     *
     * @returns Remove several effects from a 3D effect layer by index and return the removed effects.
     */
    removeEffects(options: EffectLayer3dRemoveEffectsOptions): EffectsResult;
    /**
     * Remove several effects from a 3D effect layer by index and return the removed effects.
     *
     * @param options Remove several effects from a 3D layer (`EffectLayer3d.removeEffects`).
     *
     * @returns Remove several effects from a 3D effect layer by index and return the removed effects.
     */
    removeEffects(...args: unknown[]): EffectsResult {
        const options: EffectLayer3dRemoveEffectsOptions =
            args.length === 1 && isEffectLayer3dRemoveEffectsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ indexes: args[0] } as EffectLayer3dRemoveEffectsOptions)
            : (() => {
                  throw new TypeError(`removeEffects: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayer3dAPI(this.configuration).removeEffects({ ...options, layer: this.value } as Parameters<EffectLayer3dAPI['removeEffects']>[0]));
    }
}
