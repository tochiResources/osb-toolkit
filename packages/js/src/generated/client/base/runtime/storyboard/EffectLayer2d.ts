import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { EffectLayer2dAPI } from '../../../../api/storyboard/EffectLayer2dAPI';
import { Layer2d as Layer2dBase } from './Layer2d';
import type { Effect } from '../../../../models/effects/Effect';
import type { EffectsResult } from '../../../../models/api/effects/EffectsResult';
import type { Layer2d } from '../../../../models/storyboard/Layer2d';
import type { EffectLayer2dAddEffectsOptions, EffectLayer2dAddOptions, EffectLayer2dGetOptions, EffectLayer2dRemoveEffectsOptions, EffectLayer2dRemoveOptions } from '../../../options';
import { isEffectLayer2dAddEffectsOptions, isEffectLayer2dAddOptions, isEffectLayer2dGetOptions, isEffectLayer2dRemoveEffectsOptions, isEffectLayer2dRemoveOptions } from '../../../options';

/**
 * The abstract osbClient `EffectLayer2d` base client.
 */
export abstract class EffectLayer2d extends Layer2dBase implements Disposable {
    /** Creates a new `EffectLayer2d` base client. */
    constructor(
        configuration: Configuration,
        value: Layer2d
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Layer2d;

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
     * Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     *
     * @param effect The effect to add.
     *
     * @returns Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     */
    addEffect(effect: Effect): Effect;
    /**
     * Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     *
     * @param effect The effect to add.
     * @param options The remaining options (`index`).
     *
     * @returns Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     */
    addEffect(effect: Effect, options?: Omit<EffectLayer2dAddOptions, 'effect'>): Effect;
    /**
     * Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     *
     * @param options Add one effect to a 2D layer (`EffectLayer2d.addEffect`).
     *
     * @returns Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     */
    addEffect(options: EffectLayer2dAddOptions): Effect;
    /**
     * Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     *
     * @param options Add one effect to a 2D layer (`EffectLayer2d.addEffect`).
     *
     * @returns Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
     */
    addEffect(...args: unknown[]): Effect {
        const options: EffectLayer2dAddOptions =
            args.length === 1 && isEffectLayer2dAddOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ effect: args[0] } as EffectLayer2dAddOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), effect: args[0] } as EffectLayer2dAddOptions)
            : (() => {
                  throw new TypeError(`addEffect: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayer2dAPI(this.configuration).addEffect({ ...options, layer: this.value } as Parameters<EffectLayer2dAPI['addEffect']>[0]));
    }

    /**
     * Add several effects to a 2D effect layer and return its effects.
     *
     * @param effects The effects to add.
     *
     * @returns Add several effects to a 2D effect layer and return its effects.
     */
    addEffects(effects: Effect[]): EffectsResult;
    /**
     * Add several effects to a 2D effect layer and return its effects.
     *
     * @param options Add several effects to a 2D layer (`EffectLayer2d.addEffects`).
     *
     * @returns Add several effects to a 2D effect layer and return its effects.
     */
    addEffects(options: EffectLayer2dAddEffectsOptions): EffectsResult;
    /**
     * Add several effects to a 2D effect layer and return its effects.
     *
     * @param options Add several effects to a 2D layer (`EffectLayer2d.addEffects`).
     *
     * @returns Add several effects to a 2D effect layer and return its effects.
     */
    addEffects(...args: unknown[]): EffectsResult {
        const options: EffectLayer2dAddEffectsOptions =
            args.length === 1 && isEffectLayer2dAddEffectsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ effects: args[0] } as EffectLayer2dAddEffectsOptions)
            : (() => {
                  throw new TypeError(`addEffects: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayer2dAPI(this.configuration).addEffects({ ...options, layer: this.value } as Parameters<EffectLayer2dAPI['addEffects']>[0]));
    }

    /**
     * Look up one effect on a 2D effect layer by index.
     *
     * @param index The effect index to look up.
     *
     * @returns Look up one effect on a 2D effect layer by index.
     */
    getEffect(index: number): Effect;
    /**
     * Look up one effect on a 2D effect layer by index.
     *
     * @param options Look up one effect on a 2D layer (`EffectLayer2d.getEffect`).
     *
     * @returns Look up one effect on a 2D effect layer by index.
     */
    getEffect(options: EffectLayer2dGetOptions): Effect;
    /**
     * Look up one effect on a 2D effect layer by index.
     *
     * @param options Look up one effect on a 2D layer (`EffectLayer2d.getEffect`).
     *
     * @returns Look up one effect on a 2D effect layer by index.
     */
    getEffect(...args: unknown[]): Effect {
        const options: EffectLayer2dGetOptions =
            args.length === 1 && isEffectLayer2dGetOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as EffectLayer2dGetOptions)
            : (() => {
                  throw new TypeError(`getEffect: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayer2dAPI(this.configuration).getEffect({ ...options, layer: this.value } as Parameters<EffectLayer2dAPI['getEffect']>[0]));
    }

    /**
     * Read the effects attached to a 2D effect layer.
     *
     * @returns Read the effects attached to a 2D effect layer.
     */
    getEffects(): EffectsResult {
        return new EffectLayer2dAPI(this.configuration).getEffects({ layer: this.value } as Parameters<EffectLayer2dAPI['getEffects']>[0]);
    }

    /**
     * Remove one effect from a 2D effect layer by index and return the removed effect.
     *
     * @param index The effect index to remove.
     *
     * @returns Remove one effect from a 2D effect layer by index and return the removed effect.
     */
    removeEffect(index: number): Effect;
    /**
     * Remove one effect from a 2D effect layer by index and return the removed effect.
     *
     * @param options Remove one effect from a 2D layer (`EffectLayer2d.removeEffect`).
     *
     * @returns Remove one effect from a 2D effect layer by index and return the removed effect.
     */
    removeEffect(options: EffectLayer2dRemoveOptions): Effect;
    /**
     * Remove one effect from a 2D effect layer by index and return the removed effect.
     *
     * @param options Remove one effect from a 2D layer (`EffectLayer2d.removeEffect`).
     *
     * @returns Remove one effect from a 2D effect layer by index and return the removed effect.
     */
    removeEffect(...args: unknown[]): Effect {
        const options: EffectLayer2dRemoveOptions =
            args.length === 1 && isEffectLayer2dRemoveOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as EffectLayer2dRemoveOptions)
            : (() => {
                  throw new TypeError(`removeEffect: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayer2dAPI(this.configuration).removeEffect({ ...options, layer: this.value } as Parameters<EffectLayer2dAPI['removeEffect']>[0]));
    }

    /**
     * Remove several effects from a 2D effect layer by index and return the removed effects.
     *
     * @param indexes The effect indexes to remove.
     *
     * @returns Remove several effects from a 2D effect layer by index and return the removed effects.
     */
    removeEffects(indexes: number[]): EffectsResult;
    /**
     * Remove several effects from a 2D effect layer by index and return the removed effects.
     *
     * @param options Remove several effects from a 2D layer (`EffectLayer2d.removeEffects`).
     *
     * @returns Remove several effects from a 2D effect layer by index and return the removed effects.
     */
    removeEffects(options: EffectLayer2dRemoveEffectsOptions): EffectsResult;
    /**
     * Remove several effects from a 2D effect layer by index and return the removed effects.
     *
     * @param options Remove several effects from a 2D layer (`EffectLayer2d.removeEffects`).
     *
     * @returns Remove several effects from a 2D effect layer by index and return the removed effects.
     */
    removeEffects(...args: unknown[]): EffectsResult {
        const options: EffectLayer2dRemoveEffectsOptions =
            args.length === 1 && isEffectLayer2dRemoveEffectsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ indexes: args[0] } as EffectLayer2dRemoveEffectsOptions)
            : (() => {
                  throw new TypeError(`removeEffects: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EffectLayer2dAPI(this.configuration).removeEffects({ ...options, layer: this.value } as Parameters<EffectLayer2dAPI['removeEffects']>[0]));
    }
}
