import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { TextEffectsAPI } from '../../../../api/effects/TextEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CreateNumbersOptions, CreateTimecodeOptions } from '../../../options';
import { isCreateNumbersOptions, isCreateTimecodeOptions } from '../../../options';

/**
 * The stateless osbClient `TextEffects` base client.
 */
export abstract class TextEffects {
    /** The stateless native bridge configuration resolved by the `TextEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `TextEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `TextEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `TextEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `Numbers` Text effect model with EffectCraft's parameters and defaults.
     *
     * @param formatType Type (0: Number, 1: Number [Leading Zeros], 2: Timecode [30], 3: Timecode [25], 4: Timecode [24], 5: Time, 6: Numerical Date, 7: Short Date, 8: Long Date, 9: Hexadecimal).
     * @param formatRandomValues Random Values.
     * @param formatValue Value/Offset/Random Max [range -30000..30000].
     * @param formatDecimalPlaces Decimal Places [range 0..10].
     * @param formatCurrentTimeDate Current Time/Date.
     * @param fillAndStrokePosition Position.
     * @param fillAndStrokeDisplayOptions Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
     * @param fillAndStrokeFillColor Fill Color.
     * @param fillAndStrokeStrokeColor Stroke Color.
     * @param fillAndStrokeStrokeWidth Stroke Width [range 0..50].
     * @param size Size [range 0..512].
     * @param tracking Tracking [range -100..100].
     * @param proportionalSpacing Proportional Spacing.
     * @param compositeOnOriginal Composite On Original.
     *
     * @returns The configured effect model
     */
    static createNumbers(formatType: number | null, formatRandomValues: boolean | null, formatValue: number | null, formatDecimalPlaces: number | null, formatCurrentTimeDate: boolean | null, fillAndStrokePosition: Vector2 | null, fillAndStrokeDisplayOptions: number | null, fillAndStrokeFillColor: Color4 | null, fillAndStrokeStrokeColor: Color4 | null, fillAndStrokeStrokeWidth: number | null, size: number | null, tracking: number | null, proportionalSpacing: boolean | null, compositeOnOriginal: boolean | null): Effect;
    /**
     * Create a configured `Numbers` Text effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Numbers` Text effect.
     *
     * @returns The configured effect model
     */
    static createNumbers(options: CreateNumbersOptions): Effect;
    /**
     * Create a configured `Numbers` Text effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Numbers` Text effect.
     *
     * @returns The configured effect model
     */
    static createNumbers(...args: unknown[]): Effect {
        const options: CreateNumbersOptions =
            args.length === 1 && isCreateNumbersOptions(args[0])
            ? args[0]
            : args.length === 14
            ? ({ formatType: args[0], formatRandomValues: args[1], formatValue: args[2], formatDecimalPlaces: args[3], formatCurrentTimeDate: args[4], fillAndStrokePosition: args[5], fillAndStrokeDisplayOptions: args[6], fillAndStrokeFillColor: args[7], fillAndStrokeStrokeColor: args[8], fillAndStrokeStrokeWidth: args[9], size: args[10], tracking: args[11], proportionalSpacing: args[12], compositeOnOriginal: args[13] } as CreateNumbersOptions)
            : (() => {
                  throw new TypeError(`createNumbers: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TextEffectsAPI(this.configuration).createNumbers(options));
    }

    /**
     * Create a configured `Timecode` Text effect model with EffectCraft's parameters and defaults.
     *
     * @param displayFormat Display Format (0: SMPTE HH:MM:SS:FF, 1: Frames, 2: Feet + Frames (35mm), 3: Feet + Frames (16mm)).
     * @param timeSource Time Source (0: Layer Source, 1: Composition, 2: Custom).
     * @param timeUnits Time Units [range 1..120].
     * @param dropFrame Drop Frame.
     * @param startingFrame Starting Frame [range -1000000..1000000].
     * @param textPosition Text Position.
     * @param textSize Text Size [range 0..512].
     * @param textColor Text Color.
     * @param showBox Show Box.
     * @param boxColor Box Color.
     * @param opacity Opacity [range 0..100].
     * @param renderOnOriginal Composite on Original.
     *
     * @returns The configured effect model
     */
    static createTimecode(displayFormat: number | null, timeSource: number | null, timeUnits: number | null, dropFrame: boolean | null, startingFrame: number | null, textPosition: Vector2 | null, textSize: number | null, textColor: Color4 | null, showBox: boolean | null, boxColor: Color4 | null, opacity: number | null, renderOnOriginal: boolean | null): Effect;
    /**
     * Create a configured `Timecode` Text effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Timecode` Text effect.
     *
     * @returns The configured effect model
     */
    static createTimecode(options: CreateTimecodeOptions): Effect;
    /**
     * Create a configured `Timecode` Text effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Timecode` Text effect.
     *
     * @returns The configured effect model
     */
    static createTimecode(...args: unknown[]): Effect {
        const options: CreateTimecodeOptions =
            args.length === 1 && isCreateTimecodeOptions(args[0])
            ? args[0]
            : args.length === 12
            ? ({ displayFormat: args[0], timeSource: args[1], timeUnits: args[2], dropFrame: args[3], startingFrame: args[4], textPosition: args[5], textSize: args[6], textColor: args[7], showBox: args[8], boxColor: args[9], opacity: args[10], renderOnOriginal: args[11] } as CreateTimecodeOptions)
            : (() => {
                  throw new TypeError(`createTimecode: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TextEffectsAPI(this.configuration).createTimecode(options));
    }
}
