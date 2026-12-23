import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { PaintEffectsAPI } from '../../../../api/effects/PaintEffectsAPI';
import type { Effect } from '../../../../models/effects/Effect';
import type { CreatePaintOptions } from '../../../options';
import { isCreatePaintOptions } from '../../../options';

/**
 * The stateless osbClient `PaintEffects` base client.
 */
export abstract class PaintEffects {
    /** The stateless native bridge configuration resolved by the `PaintEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `PaintEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `PaintEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `PaintEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `Paint` Paint effect model with EffectCraft's parameters and defaults.
     *
     * @param onTransparent Paint on Transparent.
     *
     * @returns The configured effect model
     */
    static createPaint(onTransparent: boolean | null): Effect;
    /**
     * Create a configured `Paint` Paint effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Paint` Paint effect.
     *
     * @returns The configured effect model
     */
    static createPaint(options: CreatePaintOptions): Effect;
    /**
     * Create a configured `Paint` Paint effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Paint` Paint effect.
     *
     * @returns The configured effect model
     */
    static createPaint(...args: unknown[]): Effect {
        const options: CreatePaintOptions =
            args.length === 1 && isCreatePaintOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ onTransparent: args[0] } as CreatePaintOptions)
            : (() => {
                  throw new TypeError(`createPaint: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new PaintEffectsAPI(this.configuration).createPaint(options));
    }
}
