import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { KeyingEffectsAPI } from '../../../../api/effects/KeyingEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CreateAdvancedSpillSuppressorOptions, CreateColorDifferenceKeyOptions, CreateColorRangeOptions, CreateDifferenceMatteOptions, CreateExtractOptions, CreateInnerOuterKeyOptions, CreateKeyCleanerOptions, CreateLineRemovalOptions, CreateLinearColorKeyOptions, CreateScreenColorKeyOptions, CreateScreenKeyOptions, CreateUnmultOptions } from '../../../options';
import { isCreateAdvancedSpillSuppressorOptions, isCreateColorDifferenceKeyOptions, isCreateColorRangeOptions, isCreateDifferenceMatteOptions, isCreateExtractOptions, isCreateInnerOuterKeyOptions, isCreateKeyCleanerOptions, isCreateLineRemovalOptions, isCreateLinearColorKeyOptions, isCreateScreenColorKeyOptions, isCreateScreenKeyOptions, isCreateUnmultOptions } from '../../../options';

/**
 * The stateless osbClient `KeyingEffects` base client.
 */
export abstract class KeyingEffects {
    /** The stateless native bridge configuration resolved by the `KeyingEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `KeyingEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `KeyingEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `KeyingEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `Advanced Spill Suppressor` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param method Method (0: Standard, 1: Ultra).
     * @param suppression Suppression [range 0..200].
     * @param ultraSettingsKeyColor Key Color.
     * @param ultraSettingsTolerance Tolerance [range 0..100].
     * @param ultraSettingsDesaturate Desaturate [range 0..100].
     * @param ultraSettingsSpillRange Spill Range [range 0..100].
     * @param ultraSettingsSpillColorCorrection Spill Color Correction [range 0..100].
     * @param ultraSettingsLumaCorrection Luma Correction [range 0..100].
     *
     * @returns The configured effect model
     */
    static createAdvancedSpillSuppressor(method: number | null, suppression: number | null, ultraSettingsKeyColor: Color4 | null, ultraSettingsTolerance: number | null, ultraSettingsDesaturate: number | null, ultraSettingsSpillRange: number | null, ultraSettingsSpillColorCorrection: number | null, ultraSettingsLumaCorrection: number | null): Effect;
    /**
     * Create a configured `Advanced Spill Suppressor` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Advanced Spill Suppressor` Keying effect.
     *
     * @returns The configured effect model
     */
    static createAdvancedSpillSuppressor(options: CreateAdvancedSpillSuppressorOptions): Effect;
    /**
     * Create a configured `Advanced Spill Suppressor` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Advanced Spill Suppressor` Keying effect.
     *
     * @returns The configured effect model
     */
    static createAdvancedSpillSuppressor(...args: unknown[]): Effect {
        const options: CreateAdvancedSpillSuppressorOptions =
            args.length === 1 && isCreateAdvancedSpillSuppressorOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ method: args[0], suppression: args[1], ultraSettingsKeyColor: args[2], ultraSettingsTolerance: args[3], ultraSettingsDesaturate: args[4], ultraSettingsSpillRange: args[5], ultraSettingsSpillColorCorrection: args[6], ultraSettingsLumaCorrection: args[7] } as CreateAdvancedSpillSuppressorOptions)
            : (() => {
                  throw new TypeError(`createAdvancedSpillSuppressor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new KeyingEffectsAPI(this.configuration).createAdvancedSpillSuppressor(options));
    }

    /**
     * Create a configured `Color Difference Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param view View (0: Source, 1: Uncorrected Matte Partial A, 2: Corrected Matte Partial A, 3: Uncorrected Matte Partial B, 4: Corrected Matte Partial B, 5: Uncorrected Matte, 6: Corrected Matte, 7: Final Output, 8: [A, B, Matte] Corrected, Final).
     * @param keyColor Key Color.
     * @param colorMatchingAccuracy Color Matching Accuracy (0: Faster, 1: More Accurate).
     * @param partialAInBlack Partial A In Black [range 0..255].
     * @param partialAInWhite Partial A In White [range 0..255].
     * @param partialAGamma Partial A Gamma [range 0.01..10].
     * @param partialAOutBlack Partial A Out Black [range 0..255].
     * @param partialAOutWhite Partial A Out White [range 0..255].
     * @param partialBInBlack Partial B In Black [range 0..255].
     * @param partialBInWhite Partial B In White [range 0..255].
     * @param partialBGamma Partial B Gamma [range 0.01..10].
     * @param partialBOutBlack Partial B Out Black [range 0..255].
     * @param partialBOutWhite Partial B Out White [range 0..255].
     * @param blackLevel Matte In Black [range 0..255].
     * @param whiteLevel Matte In White [range 0..255].
     * @param gamma Matte Gamma [range 0.01..10].
     *
     * @returns The configured effect model
     */
    static createColorDifferenceKey(view: number | null, keyColor: Color4 | null, colorMatchingAccuracy: number | null, partialAInBlack: number | null, partialAInWhite: number | null, partialAGamma: number | null, partialAOutBlack: number | null, partialAOutWhite: number | null, partialBInBlack: number | null, partialBInWhite: number | null, partialBGamma: number | null, partialBOutBlack: number | null, partialBOutWhite: number | null, blackLevel: number | null, whiteLevel: number | null, gamma: number | null): Effect;
    /**
     * Create a configured `Color Difference Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Difference Key` Keying effect.
     *
     * @returns The configured effect model
     */
    static createColorDifferenceKey(options: CreateColorDifferenceKeyOptions): Effect;
    /**
     * Create a configured `Color Difference Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Difference Key` Keying effect.
     *
     * @returns The configured effect model
     */
    static createColorDifferenceKey(...args: unknown[]): Effect {
        const options: CreateColorDifferenceKeyOptions =
            args.length === 1 && isCreateColorDifferenceKeyOptions(args[0])
            ? args[0]
            : args.length === 16
            ? ({ view: args[0], keyColor: args[1], colorMatchingAccuracy: args[2], partialAInBlack: args[3], partialAInWhite: args[4], partialAGamma: args[5], partialAOutBlack: args[6], partialAOutWhite: args[7], partialBInBlack: args[8], partialBInWhite: args[9], partialBGamma: args[10], partialBOutBlack: args[11], partialBOutWhite: args[12], blackLevel: args[13], whiteLevel: args[14], gamma: args[15] } as CreateColorDifferenceKeyOptions)
            : (() => {
                  throw new TypeError(`createColorDifferenceKey: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new KeyingEffectsAPI(this.configuration).createColorDifferenceKey(options));
    }

    /**
     * Create a configured `Color Range` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param fuzziness Fuzziness [range 0..255].
     * @param colorSpace Color Space (0: Lab, 1: YUV, 2: RGB).
     * @param minL Min (L, Y, R) [range 0..255].
     * @param maxL Max (L, Y, R) [range 0..255].
     * @param minA Min (a, U, G) [range 0..255].
     * @param maxA Max (a, U, G) [range 0..255].
     * @param minB Min (b, V, B) [range 0..255].
     * @param maxB Max (b, V, B) [range 0..255].
     *
     * @returns The configured effect model
     */
    static createColorRange(fuzziness: number | null, colorSpace: number | null, minL: number | null, maxL: number | null, minA: number | null, maxA: number | null, minB: number | null, maxB: number | null): Effect;
    /**
     * Create a configured `Color Range` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Range` Keying effect.
     *
     * @returns The configured effect model
     */
    static createColorRange(options: CreateColorRangeOptions): Effect;
    /**
     * Create a configured `Color Range` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Range` Keying effect.
     *
     * @returns The configured effect model
     */
    static createColorRange(...args: unknown[]): Effect {
        const options: CreateColorRangeOptions =
            args.length === 1 && isCreateColorRangeOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ fuzziness: args[0], colorSpace: args[1], minL: args[2], maxL: args[3], minA: args[4], maxA: args[5], minB: args[6], maxB: args[7] } as CreateColorRangeOptions)
            : (() => {
                  throw new TypeError(`createColorRange: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new KeyingEffectsAPI(this.configuration).createColorRange(options));
    }

    /**
     * Create a configured `Difference Matte` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param view View (0: Final Output, 1: Source Only, 2: Matte Only).
     * @param differenceLayer Difference Layer.
     * @param ifLayerSizesDiffer If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
     * @param matchingTolerance Matching Tolerance [range 0..100].
     * @param matchingSoftness Matching Softness [range 0..100].
     * @param blurBeforeDifference Blur Before Difference [range 0..1000].
     *
     * @returns The configured effect model
     */
    static createDifferenceMatte(view: number | null, differenceLayer: number | null, ifLayerSizesDiffer: number | null, matchingTolerance: number | null, matchingSoftness: number | null, blurBeforeDifference: number | null): Effect;
    /**
     * Create a configured `Difference Matte` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Difference Matte` Keying effect.
     *
     * @returns The configured effect model
     */
    static createDifferenceMatte(options: CreateDifferenceMatteOptions): Effect;
    /**
     * Create a configured `Difference Matte` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Difference Matte` Keying effect.
     *
     * @returns The configured effect model
     */
    static createDifferenceMatte(...args: unknown[]): Effect {
        const options: CreateDifferenceMatteOptions =
            args.length === 1 && isCreateDifferenceMatteOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ view: args[0], differenceLayer: args[1], ifLayerSizesDiffer: args[2], matchingTolerance: args[3], matchingSoftness: args[4], blurBeforeDifference: args[5] } as CreateDifferenceMatteOptions)
            : (() => {
                  throw new TypeError(`createDifferenceMatte: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new KeyingEffectsAPI(this.configuration).createDifferenceMatte(options));
    }

    /**
     * Create a configured `Extract` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param channel Channel (0: Luminance, 1: Red, 2: Green, 3: Blue, 4: Alpha).
     * @param blackPoint Black Point [range 0..255].
     * @param whitePoint White Point [range 0..255].
     * @param blackSoftness Black Softness [range 0..255].
     * @param whiteSoftness White Softness [range 0..255].
     * @param invert Invert.
     *
     * @returns The configured effect model
     */
    static createExtract(channel: number | null, blackPoint: number | null, whitePoint: number | null, blackSoftness: number | null, whiteSoftness: number | null, invert: boolean | null): Effect;
    /**
     * Create a configured `Extract` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Extract` Keying effect.
     *
     * @returns The configured effect model
     */
    static createExtract(options: CreateExtractOptions): Effect;
    /**
     * Create a configured `Extract` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Extract` Keying effect.
     *
     * @returns The configured effect model
     */
    static createExtract(...args: unknown[]): Effect {
        const options: CreateExtractOptions =
            args.length === 1 && isCreateExtractOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ channel: args[0], blackPoint: args[1], whitePoint: args[2], blackSoftness: args[3], whiteSoftness: args[4], invert: args[5] } as CreateExtractOptions)
            : (() => {
                  throw new TypeError(`createExtract: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new KeyingEffectsAPI(this.configuration).createExtract(options));
    }

    /**
     * Create a configured `Inner/Outer Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param foreground Foreground (Inside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalForegroundForeground1 Foreground 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalForegroundForeground2 Foreground 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalForegroundForeground3 Foreground 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalForegroundForeground4 Foreground 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalForegroundForeground5 Foreground 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalForegroundForeground6 Foreground 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalForegroundForeground7 Foreground 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalForegroundForeground8 Foreground 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalForegroundForeground9 Foreground 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalForegroundForeground10 Foreground 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param background Background (Outside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalBackgroundBackground1 Background 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalBackgroundBackground2 Background 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalBackgroundBackground3 Background 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalBackgroundBackground4 Background 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalBackgroundBackground5 Background 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalBackgroundBackground6 Background 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalBackgroundBackground7 Background 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalBackgroundBackground8 Background 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalBackgroundBackground9 Background 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param additionalBackgroundBackground10 Background 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupForegroundCleanupForeground1Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupForegroundCleanupForeground1BrushRadius Brush Radius [range 0..1000].
     * @param cleanupForegroundCleanupForeground1BrushPressure Brush Pressure [range 0..100].
     * @param cleanupForegroundCleanupForeground2Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupForegroundCleanupForeground2BrushRadius Brush Radius [range 0..1000].
     * @param cleanupForegroundCleanupForeground2BrushPressure Brush Pressure [range 0..100].
     * @param cleanupForegroundCleanupForeground3Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupForegroundCleanupForeground3BrushRadius Brush Radius [range 0..1000].
     * @param cleanupForegroundCleanupForeground3BrushPressure Brush Pressure [range 0..100].
     * @param cleanupForegroundCleanupForeground4Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupForegroundCleanupForeground4BrushRadius Brush Radius [range 0..1000].
     * @param cleanupForegroundCleanupForeground4BrushPressure Brush Pressure [range 0..100].
     * @param cleanupForegroundCleanupForeground5Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupForegroundCleanupForeground5BrushRadius Brush Radius [range 0..1000].
     * @param cleanupForegroundCleanupForeground5BrushPressure Brush Pressure [range 0..100].
     * @param cleanupForegroundCleanupForeground6Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupForegroundCleanupForeground6BrushRadius Brush Radius [range 0..1000].
     * @param cleanupForegroundCleanupForeground6BrushPressure Brush Pressure [range 0..100].
     * @param cleanupForegroundCleanupForeground7Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupForegroundCleanupForeground7BrushRadius Brush Radius [range 0..1000].
     * @param cleanupForegroundCleanupForeground7BrushPressure Brush Pressure [range 0..100].
     * @param cleanupForegroundCleanupForeground8Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupForegroundCleanupForeground8BrushRadius Brush Radius [range 0..1000].
     * @param cleanupForegroundCleanupForeground8BrushPressure Brush Pressure [range 0..100].
     * @param cleanupForegroundCleanupForeground9Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupForegroundCleanupForeground9BrushRadius Brush Radius [range 0..1000].
     * @param cleanupForegroundCleanupForeground9BrushPressure Brush Pressure [range 0..100].
     * @param cleanupForegroundCleanupForeground10Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupForegroundCleanupForeground10BrushRadius Brush Radius [range 0..1000].
     * @param cleanupForegroundCleanupForeground10BrushPressure Brush Pressure [range 0..100].
     * @param cleanupBackgroundCleanupBackground1Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupBackgroundCleanupBackground1BrushRadius Brush Radius [range 0..1000].
     * @param cleanupBackgroundCleanupBackground1BrushPressure Brush Pressure [range 0..100].
     * @param cleanupBackgroundCleanupBackground2Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupBackgroundCleanupBackground2BrushRadius Brush Radius [range 0..1000].
     * @param cleanupBackgroundCleanupBackground2BrushPressure Brush Pressure [range 0..100].
     * @param cleanupBackgroundCleanupBackground3Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupBackgroundCleanupBackground3BrushRadius Brush Radius [range 0..1000].
     * @param cleanupBackgroundCleanupBackground3BrushPressure Brush Pressure [range 0..100].
     * @param cleanupBackgroundCleanupBackground4Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupBackgroundCleanupBackground4BrushRadius Brush Radius [range 0..1000].
     * @param cleanupBackgroundCleanupBackground4BrushPressure Brush Pressure [range 0..100].
     * @param cleanupBackgroundCleanupBackground5Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupBackgroundCleanupBackground5BrushRadius Brush Radius [range 0..1000].
     * @param cleanupBackgroundCleanupBackground5BrushPressure Brush Pressure [range 0..100].
     * @param cleanupBackgroundCleanupBackground6Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupBackgroundCleanupBackground6BrushRadius Brush Radius [range 0..1000].
     * @param cleanupBackgroundCleanupBackground6BrushPressure Brush Pressure [range 0..100].
     * @param cleanupBackgroundCleanupBackground7Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupBackgroundCleanupBackground7BrushRadius Brush Radius [range 0..1000].
     * @param cleanupBackgroundCleanupBackground7BrushPressure Brush Pressure [range 0..100].
     * @param cleanupBackgroundCleanupBackground8Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupBackgroundCleanupBackground8BrushRadius Brush Radius [range 0..1000].
     * @param cleanupBackgroundCleanupBackground8BrushPressure Brush Pressure [range 0..100].
     * @param cleanupBackgroundCleanupBackground9Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupBackgroundCleanupBackground9BrushRadius Brush Radius [range 0..1000].
     * @param cleanupBackgroundCleanupBackground9BrushPressure Brush Pressure [range 0..100].
     * @param cleanupBackgroundCleanupBackground10Path Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param cleanupBackgroundCleanupBackground10BrushRadius Brush Radius [range 0..1000].
     * @param cleanupBackgroundCleanupBackground10BrushPressure Brush Pressure [range 0..100].
     * @param singleMaskHighlightRadius Single Mask Highlight Radius [range 0..100].
     * @param edgeThin Edge Thin [range -10..10].
     * @param edgeFeather Edge Feather [range 0..100].
     * @param edgeThreshold Edge Threshold [range 0..100].
     * @param invertExtraction Invert Extraction.
     * @param blendWithOriginal Blend with Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createInnerOuterKey(foreground: number | null, additionalForegroundForeground1: number | null, additionalForegroundForeground2: number | null, additionalForegroundForeground3: number | null, additionalForegroundForeground4: number | null, additionalForegroundForeground5: number | null, additionalForegroundForeground6: number | null, additionalForegroundForeground7: number | null, additionalForegroundForeground8: number | null, additionalForegroundForeground9: number | null, additionalForegroundForeground10: number | null, background: number | null, additionalBackgroundBackground1: number | null, additionalBackgroundBackground2: number | null, additionalBackgroundBackground3: number | null, additionalBackgroundBackground4: number | null, additionalBackgroundBackground5: number | null, additionalBackgroundBackground6: number | null, additionalBackgroundBackground7: number | null, additionalBackgroundBackground8: number | null, additionalBackgroundBackground9: number | null, additionalBackgroundBackground10: number | null, cleanupForegroundCleanupForeground1Path: number | null, cleanupForegroundCleanupForeground1BrushRadius: number | null, cleanupForegroundCleanupForeground1BrushPressure: number | null, cleanupForegroundCleanupForeground2Path: number | null, cleanupForegroundCleanupForeground2BrushRadius: number | null, cleanupForegroundCleanupForeground2BrushPressure: number | null, cleanupForegroundCleanupForeground3Path: number | null, cleanupForegroundCleanupForeground3BrushRadius: number | null, cleanupForegroundCleanupForeground3BrushPressure: number | null, cleanupForegroundCleanupForeground4Path: number | null, cleanupForegroundCleanupForeground4BrushRadius: number | null, cleanupForegroundCleanupForeground4BrushPressure: number | null, cleanupForegroundCleanupForeground5Path: number | null, cleanupForegroundCleanupForeground5BrushRadius: number | null, cleanupForegroundCleanupForeground5BrushPressure: number | null, cleanupForegroundCleanupForeground6Path: number | null, cleanupForegroundCleanupForeground6BrushRadius: number | null, cleanupForegroundCleanupForeground6BrushPressure: number | null, cleanupForegroundCleanupForeground7Path: number | null, cleanupForegroundCleanupForeground7BrushRadius: number | null, cleanupForegroundCleanupForeground7BrushPressure: number | null, cleanupForegroundCleanupForeground8Path: number | null, cleanupForegroundCleanupForeground8BrushRadius: number | null, cleanupForegroundCleanupForeground8BrushPressure: number | null, cleanupForegroundCleanupForeground9Path: number | null, cleanupForegroundCleanupForeground9BrushRadius: number | null, cleanupForegroundCleanupForeground9BrushPressure: number | null, cleanupForegroundCleanupForeground10Path: number | null, cleanupForegroundCleanupForeground10BrushRadius: number | null, cleanupForegroundCleanupForeground10BrushPressure: number | null, cleanupBackgroundCleanupBackground1Path: number | null, cleanupBackgroundCleanupBackground1BrushRadius: number | null, cleanupBackgroundCleanupBackground1BrushPressure: number | null, cleanupBackgroundCleanupBackground2Path: number | null, cleanupBackgroundCleanupBackground2BrushRadius: number | null, cleanupBackgroundCleanupBackground2BrushPressure: number | null, cleanupBackgroundCleanupBackground3Path: number | null, cleanupBackgroundCleanupBackground3BrushRadius: number | null, cleanupBackgroundCleanupBackground3BrushPressure: number | null, cleanupBackgroundCleanupBackground4Path: number | null, cleanupBackgroundCleanupBackground4BrushRadius: number | null, cleanupBackgroundCleanupBackground4BrushPressure: number | null, cleanupBackgroundCleanupBackground5Path: number | null, cleanupBackgroundCleanupBackground5BrushRadius: number | null, cleanupBackgroundCleanupBackground5BrushPressure: number | null, cleanupBackgroundCleanupBackground6Path: number | null, cleanupBackgroundCleanupBackground6BrushRadius: number | null, cleanupBackgroundCleanupBackground6BrushPressure: number | null, cleanupBackgroundCleanupBackground7Path: number | null, cleanupBackgroundCleanupBackground7BrushRadius: number | null, cleanupBackgroundCleanupBackground7BrushPressure: number | null, cleanupBackgroundCleanupBackground8Path: number | null, cleanupBackgroundCleanupBackground8BrushRadius: number | null, cleanupBackgroundCleanupBackground8BrushPressure: number | null, cleanupBackgroundCleanupBackground9Path: number | null, cleanupBackgroundCleanupBackground9BrushRadius: number | null, cleanupBackgroundCleanupBackground9BrushPressure: number | null, cleanupBackgroundCleanupBackground10Path: number | null, cleanupBackgroundCleanupBackground10BrushRadius: number | null, cleanupBackgroundCleanupBackground10BrushPressure: number | null, singleMaskHighlightRadius: number | null, edgeThin: number | null, edgeFeather: number | null, edgeThreshold: number | null, invertExtraction: boolean | null, blendWithOriginal: number | null): Effect;
    /**
     * Create a configured `Inner/Outer Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Inner/Outer Key` Keying effect.
     *
     * @returns The configured effect model
     */
    static createInnerOuterKey(options: CreateInnerOuterKeyOptions): Effect;
    /**
     * Create a configured `Inner/Outer Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Inner/Outer Key` Keying effect.
     *
     * @returns The configured effect model
     */
    static createInnerOuterKey(...args: unknown[]): Effect {
        const options: CreateInnerOuterKeyOptions =
            args.length === 1 && isCreateInnerOuterKeyOptions(args[0])
            ? args[0]
            : args.length === 88
            ? ({ foreground: args[0], additionalForegroundForeground1: args[1], additionalForegroundForeground2: args[2], additionalForegroundForeground3: args[3], additionalForegroundForeground4: args[4], additionalForegroundForeground5: args[5], additionalForegroundForeground6: args[6], additionalForegroundForeground7: args[7], additionalForegroundForeground8: args[8], additionalForegroundForeground9: args[9], additionalForegroundForeground10: args[10], background: args[11], additionalBackgroundBackground1: args[12], additionalBackgroundBackground2: args[13], additionalBackgroundBackground3: args[14], additionalBackgroundBackground4: args[15], additionalBackgroundBackground5: args[16], additionalBackgroundBackground6: args[17], additionalBackgroundBackground7: args[18], additionalBackgroundBackground8: args[19], additionalBackgroundBackground9: args[20], additionalBackgroundBackground10: args[21], cleanupForegroundCleanupForeground1Path: args[22], cleanupForegroundCleanupForeground1BrushRadius: args[23], cleanupForegroundCleanupForeground1BrushPressure: args[24], cleanupForegroundCleanupForeground2Path: args[25], cleanupForegroundCleanupForeground2BrushRadius: args[26], cleanupForegroundCleanupForeground2BrushPressure: args[27], cleanupForegroundCleanupForeground3Path: args[28], cleanupForegroundCleanupForeground3BrushRadius: args[29], cleanupForegroundCleanupForeground3BrushPressure: args[30], cleanupForegroundCleanupForeground4Path: args[31], cleanupForegroundCleanupForeground4BrushRadius: args[32], cleanupForegroundCleanupForeground4BrushPressure: args[33], cleanupForegroundCleanupForeground5Path: args[34], cleanupForegroundCleanupForeground5BrushRadius: args[35], cleanupForegroundCleanupForeground5BrushPressure: args[36], cleanupForegroundCleanupForeground6Path: args[37], cleanupForegroundCleanupForeground6BrushRadius: args[38], cleanupForegroundCleanupForeground6BrushPressure: args[39], cleanupForegroundCleanupForeground7Path: args[40], cleanupForegroundCleanupForeground7BrushRadius: args[41], cleanupForegroundCleanupForeground7BrushPressure: args[42], cleanupForegroundCleanupForeground8Path: args[43], cleanupForegroundCleanupForeground8BrushRadius: args[44], cleanupForegroundCleanupForeground8BrushPressure: args[45], cleanupForegroundCleanupForeground9Path: args[46], cleanupForegroundCleanupForeground9BrushRadius: args[47], cleanupForegroundCleanupForeground9BrushPressure: args[48], cleanupForegroundCleanupForeground10Path: args[49], cleanupForegroundCleanupForeground10BrushRadius: args[50], cleanupForegroundCleanupForeground10BrushPressure: args[51], cleanupBackgroundCleanupBackground1Path: args[52], cleanupBackgroundCleanupBackground1BrushRadius: args[53], cleanupBackgroundCleanupBackground1BrushPressure: args[54], cleanupBackgroundCleanupBackground2Path: args[55], cleanupBackgroundCleanupBackground2BrushRadius: args[56], cleanupBackgroundCleanupBackground2BrushPressure: args[57], cleanupBackgroundCleanupBackground3Path: args[58], cleanupBackgroundCleanupBackground3BrushRadius: args[59], cleanupBackgroundCleanupBackground3BrushPressure: args[60], cleanupBackgroundCleanupBackground4Path: args[61], cleanupBackgroundCleanupBackground4BrushRadius: args[62], cleanupBackgroundCleanupBackground4BrushPressure: args[63], cleanupBackgroundCleanupBackground5Path: args[64], cleanupBackgroundCleanupBackground5BrushRadius: args[65], cleanupBackgroundCleanupBackground5BrushPressure: args[66], cleanupBackgroundCleanupBackground6Path: args[67], cleanupBackgroundCleanupBackground6BrushRadius: args[68], cleanupBackgroundCleanupBackground6BrushPressure: args[69], cleanupBackgroundCleanupBackground7Path: args[70], cleanupBackgroundCleanupBackground7BrushRadius: args[71], cleanupBackgroundCleanupBackground7BrushPressure: args[72], cleanupBackgroundCleanupBackground8Path: args[73], cleanupBackgroundCleanupBackground8BrushRadius: args[74], cleanupBackgroundCleanupBackground8BrushPressure: args[75], cleanupBackgroundCleanupBackground9Path: args[76], cleanupBackgroundCleanupBackground9BrushRadius: args[77], cleanupBackgroundCleanupBackground9BrushPressure: args[78], cleanupBackgroundCleanupBackground10Path: args[79], cleanupBackgroundCleanupBackground10BrushRadius: args[80], cleanupBackgroundCleanupBackground10BrushPressure: args[81], singleMaskHighlightRadius: args[82], edgeThin: args[83], edgeFeather: args[84], edgeThreshold: args[85], invertExtraction: args[86], blendWithOriginal: args[87] } as CreateInnerOuterKeyOptions)
            : (() => {
                  throw new TypeError(`createInnerOuterKey: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new KeyingEffectsAPI(this.configuration).createInnerOuterKey(options));
    }

    /**
     * Create a configured `Key Cleaner` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param additionalEdgeRadius Additional Edge Radius [range 0..100].
     * @param reduceChatter Reduce Chatter.
     * @param alphaContrast Alpha Contrast [range 100..500].
     * @param strength Strength [range 0..100].
     *
     * @returns The configured effect model
     */
    static createKeyCleaner(additionalEdgeRadius: number | null, reduceChatter: boolean | null, alphaContrast: number | null, strength: number | null): Effect;
    /**
     * Create a configured `Key Cleaner` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Key Cleaner` Keying effect.
     *
     * @returns The configured effect model
     */
    static createKeyCleaner(options: CreateKeyCleanerOptions): Effect;
    /**
     * Create a configured `Key Cleaner` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Key Cleaner` Keying effect.
     *
     * @returns The configured effect model
     */
    static createKeyCleaner(...args: unknown[]): Effect {
        const options: CreateKeyCleanerOptions =
            args.length === 1 && isCreateKeyCleanerOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ additionalEdgeRadius: args[0], reduceChatter: args[1], alphaContrast: args[2], strength: args[3] } as CreateKeyCleanerOptions)
            : (() => {
                  throw new TypeError(`createKeyCleaner: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new KeyingEffectsAPI(this.configuration).createKeyCleaner(options));
    }

    /**
     * Create a configured `Line Removal` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param pointA Point A.
     * @param pointB Point B.
     * @param removalStyle Removal Style (0: Fade, 1: Frame Offset, 2: Displace, 3: Displace Horizontal).
     * @param thickness Thickness [range 0..100].
     * @param slope Slope [range 0..100].
     * @param mirrorBlend Mirror Blend [range 0..100].
     * @param frameOffset Frame Offset [range -100..100].
     *
     * @returns The configured effect model
     */
    static createLineRemoval(pointA: Vector2 | null, pointB: Vector2 | null, removalStyle: number | null, thickness: number | null, slope: number | null, mirrorBlend: number | null, frameOffset: number | null): Effect;
    /**
     * Create a configured `Line Removal` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Line Removal` Keying effect.
     *
     * @returns The configured effect model
     */
    static createLineRemoval(options: CreateLineRemovalOptions): Effect;
    /**
     * Create a configured `Line Removal` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Line Removal` Keying effect.
     *
     * @returns The configured effect model
     */
    static createLineRemoval(...args: unknown[]): Effect {
        const options: CreateLineRemovalOptions =
            args.length === 1 && isCreateLineRemovalOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ pointA: args[0], pointB: args[1], removalStyle: args[2], thickness: args[3], slope: args[4], mirrorBlend: args[5], frameOffset: args[6] } as CreateLineRemovalOptions)
            : (() => {
                  throw new TypeError(`createLineRemoval: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new KeyingEffectsAPI(this.configuration).createLineRemoval(options));
    }

    /**
     * Create a configured `Linear Color Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param view View (0: Final Output, 1: Source Only, 2: Matte Only).
     * @param keyColor Key Color.
     * @param matchColors Match colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).
     * @param tolerance Matching Tolerance [range 0..100].
     * @param softness Matching Softness [range 0..100].
     * @param keyOperation Key Operation (0: Key Colors, 1: Keep Colors).
     *
     * @returns The configured effect model
     */
    static createLinearColorKey(view: number | null, keyColor: Color4 | null, matchColors: number | null, tolerance: number | null, softness: number | null, keyOperation: number | null): Effect;
    /**
     * Create a configured `Linear Color Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Linear Color Key` Keying effect.
     *
     * @returns The configured effect model
     */
    static createLinearColorKey(options: CreateLinearColorKeyOptions): Effect;
    /**
     * Create a configured `Linear Color Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Linear Color Key` Keying effect.
     *
     * @returns The configured effect model
     */
    static createLinearColorKey(...args: unknown[]): Effect {
        const options: CreateLinearColorKeyOptions =
            args.length === 1 && isCreateLinearColorKeyOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ view: args[0], keyColor: args[1], matchColors: args[2], tolerance: args[3], softness: args[4], keyOperation: args[5] } as CreateLinearColorKeyOptions)
            : (() => {
                  throw new TypeError(`createLinearColorKey: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new KeyingEffectsAPI(this.configuration).createLinearColorKey(options));
    }

    /**
     * Create a configured `Screen Color Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param view View (0: Source, 1: Source Alpha, 2: Corrected Source, 3: Colour Correction Edges, 4: Screen Matte, 5: Inside Mask, 6: Outside Mask, 7: Combined Matte, 8: Status, 9: Intermediate Result, 10: Final Result).
     * @param unpremultiplyResult Unpremultiply Result.
     * @param screenColour Screen Colour.
     * @param screenGain Screen Gain [range 0..200].
     * @param screenBalance Screen Balance [range 0..100].
     * @param despillBias Despill Bias.
     * @param alphaBias Alpha Bias.
     * @param lockBiasesTogether Lock Biases Together.
     * @param screenPreblur Screen Pre-blur [range 0..100].
     * @param screenMatteClipBlack Clip Black [range 0..100].
     * @param screenMatteClipWhite Clip White [range 0..100].
     * @param screenMatteClipRollback Clip Rollback [range 0..100].
     * @param screenMatteScreenShrinkGrow Screen Shrink/Grow [range -100..100].
     * @param screenMatteScreenSoftness Screen Softness [range 0..100].
     * @param screenMatteScreenDespotBlack Screen Despot Black [range 0..100].
     * @param screenMatteScreenDespotWhite Screen Despot White [range 0..100].
     * @param screenMatteReplaceMethod Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).
     * @param screenMatteReplaceColour Replace Colour.
     * @param insideMaskInsideMask Inside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param insideMaskInsideMaskSoftness Inside Mask Softness [range 0..100].
     * @param insideMaskInvertInsideMask Invert.
     * @param insideMaskInsideReplaceMethod Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).
     * @param insideMaskInsideReplaceColour Replace Colour.
     * @param insideMaskSourceAlpha Source Alpha (0: Ignore, 1: Add to Inside Mask, 2: Normal).
     * @param outsideMaskOutsideMask Outside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     * @param outsideMaskOutsideMaskSoftness Outside Mask Softness [range 0..100].
     * @param outsideMaskInvertOutsideMask Invert.
     * @param foregroundColourCorrectionEnableColourCorrection Enable Colour Correction.
     * @param foregroundColourCorrectionSaturation Saturation [range 0..400].
     * @param foregroundColourCorrectionContrast Contrast [range -100..100].
     * @param foregroundColourCorrectionBrightness Brightness [range -100..100].
     * @param foregroundColourCorrectionColourSuppression Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).
     * @param foregroundColourCorrectionSuppressionBalance Suppression Balance [range 0..100].
     * @param foregroundColourCorrectionSuppressionAmount Suppression Amount [range 0..100].
     * @param foregroundColourCorrectionColourBalanceHue Colour Balance Hue.
     * @param foregroundColourCorrectionColourBalanceSaturation Colour Balance Saturation [range 0..100].
     * @param edgeColourCorrectionEnableEdgeColourCorrection Enable Edge Colour Correction.
     * @param edgeColourCorrectionEdgeHardness Edge Hardness [range 0..100].
     * @param edgeColourCorrectionEdgeSoftness Edge Softness [range 0..100].
     * @param edgeColourCorrectionEdgeGrow Edge Grow [range 0..100].
     * @param edgeColourCorrectionEdgeSaturation Saturation [range 0..400].
     * @param edgeColourCorrectionEdgeContrast Contrast [range -100..100].
     * @param edgeColourCorrectionEdgeBrightness Brightness [range -100..100].
     * @param edgeColourCorrectionEdgeColourSuppression Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).
     * @param edgeColourCorrectionEdgeSuppressionBalance Suppression Balance [range 0..100].
     * @param edgeColourCorrectionEdgeSuppressionAmount Suppression Amount [range 0..100].
     * @param edgeColourCorrectionEdgeColourBalanceHue Colour Balance Hue.
     * @param edgeColourCorrectionEdgeColourBalanceSaturation Colour Balance Saturation [range 0..100].
     * @param sourceCropsXMethod X Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).
     * @param sourceCropsYMethod Y Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).
     * @param sourceCropsEdgeColour Edge Colour.
     * @param sourceCropsEdgeColourAlpha Edge Colour Alpha [range 0..100].
     * @param sourceCropsCropLeft Left [range 0..100].
     * @param sourceCropsCropRight Right [range 0..100].
     * @param sourceCropsCropTop Top [range 0..100].
     * @param sourceCropsCropBottom Bottom [range 0..100].
     *
     * @returns The configured effect model
     */
    static createScreenColorKey(view: number | null, unpremultiplyResult: boolean | null, screenColour: Color4 | null, screenGain: number | null, screenBalance: number | null, despillBias: Color4 | null, alphaBias: Color4 | null, lockBiasesTogether: boolean | null, screenPreblur: number | null, screenMatteClipBlack: number | null, screenMatteClipWhite: number | null, screenMatteClipRollback: number | null, screenMatteScreenShrinkGrow: number | null, screenMatteScreenSoftness: number | null, screenMatteScreenDespotBlack: number | null, screenMatteScreenDespotWhite: number | null, screenMatteReplaceMethod: number | null, screenMatteReplaceColour: Color4 | null, insideMaskInsideMask: number | null, insideMaskInsideMaskSoftness: number | null, insideMaskInvertInsideMask: boolean | null, insideMaskInsideReplaceMethod: number | null, insideMaskInsideReplaceColour: Color4 | null, insideMaskSourceAlpha: number | null, outsideMaskOutsideMask: number | null, outsideMaskOutsideMaskSoftness: number | null, outsideMaskInvertOutsideMask: boolean | null, foregroundColourCorrectionEnableColourCorrection: boolean | null, foregroundColourCorrectionSaturation: number | null, foregroundColourCorrectionContrast: number | null, foregroundColourCorrectionBrightness: number | null, foregroundColourCorrectionColourSuppression: number | null, foregroundColourCorrectionSuppressionBalance: number | null, foregroundColourCorrectionSuppressionAmount: number | null, foregroundColourCorrectionColourBalanceHue: number | null, foregroundColourCorrectionColourBalanceSaturation: number | null, edgeColourCorrectionEnableEdgeColourCorrection: boolean | null, edgeColourCorrectionEdgeHardness: number | null, edgeColourCorrectionEdgeSoftness: number | null, edgeColourCorrectionEdgeGrow: number | null, edgeColourCorrectionEdgeSaturation: number | null, edgeColourCorrectionEdgeContrast: number | null, edgeColourCorrectionEdgeBrightness: number | null, edgeColourCorrectionEdgeColourSuppression: number | null, edgeColourCorrectionEdgeSuppressionBalance: number | null, edgeColourCorrectionEdgeSuppressionAmount: number | null, edgeColourCorrectionEdgeColourBalanceHue: number | null, edgeColourCorrectionEdgeColourBalanceSaturation: number | null, sourceCropsXMethod: number | null, sourceCropsYMethod: number | null, sourceCropsEdgeColour: Color4 | null, sourceCropsEdgeColourAlpha: number | null, sourceCropsCropLeft: number | null, sourceCropsCropRight: number | null, sourceCropsCropTop: number | null, sourceCropsCropBottom: number | null): Effect;
    /**
     * Create a configured `Screen Color Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Screen Color Key` Keying effect.
     *
     * @returns The configured effect model
     */
    static createScreenColorKey(options: CreateScreenColorKeyOptions): Effect;
    /**
     * Create a configured `Screen Color Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Screen Color Key` Keying effect.
     *
     * @returns The configured effect model
     */
    static createScreenColorKey(...args: unknown[]): Effect {
        const options: CreateScreenColorKeyOptions =
            args.length === 1 && isCreateScreenColorKeyOptions(args[0])
            ? args[0]
            : args.length === 56
            ? ({ view: args[0], unpremultiplyResult: args[1], screenColour: args[2], screenGain: args[3], screenBalance: args[4], despillBias: args[5], alphaBias: args[6], lockBiasesTogether: args[7], screenPreblur: args[8], screenMatteClipBlack: args[9], screenMatteClipWhite: args[10], screenMatteClipRollback: args[11], screenMatteScreenShrinkGrow: args[12], screenMatteScreenSoftness: args[13], screenMatteScreenDespotBlack: args[14], screenMatteScreenDespotWhite: args[15], screenMatteReplaceMethod: args[16], screenMatteReplaceColour: args[17], insideMaskInsideMask: args[18], insideMaskInsideMaskSoftness: args[19], insideMaskInvertInsideMask: args[20], insideMaskInsideReplaceMethod: args[21], insideMaskInsideReplaceColour: args[22], insideMaskSourceAlpha: args[23], outsideMaskOutsideMask: args[24], outsideMaskOutsideMaskSoftness: args[25], outsideMaskInvertOutsideMask: args[26], foregroundColourCorrectionEnableColourCorrection: args[27], foregroundColourCorrectionSaturation: args[28], foregroundColourCorrectionContrast: args[29], foregroundColourCorrectionBrightness: args[30], foregroundColourCorrectionColourSuppression: args[31], foregroundColourCorrectionSuppressionBalance: args[32], foregroundColourCorrectionSuppressionAmount: args[33], foregroundColourCorrectionColourBalanceHue: args[34], foregroundColourCorrectionColourBalanceSaturation: args[35], edgeColourCorrectionEnableEdgeColourCorrection: args[36], edgeColourCorrectionEdgeHardness: args[37], edgeColourCorrectionEdgeSoftness: args[38], edgeColourCorrectionEdgeGrow: args[39], edgeColourCorrectionEdgeSaturation: args[40], edgeColourCorrectionEdgeContrast: args[41], edgeColourCorrectionEdgeBrightness: args[42], edgeColourCorrectionEdgeColourSuppression: args[43], edgeColourCorrectionEdgeSuppressionBalance: args[44], edgeColourCorrectionEdgeSuppressionAmount: args[45], edgeColourCorrectionEdgeColourBalanceHue: args[46], edgeColourCorrectionEdgeColourBalanceSaturation: args[47], sourceCropsXMethod: args[48], sourceCropsYMethod: args[49], sourceCropsEdgeColour: args[50], sourceCropsEdgeColourAlpha: args[51], sourceCropsCropLeft: args[52], sourceCropsCropRight: args[53], sourceCropsCropTop: args[54], sourceCropsCropBottom: args[55] } as CreateScreenColorKeyOptions)
            : (() => {
                  throw new TypeError(`createScreenColorKey: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new KeyingEffectsAPI(this.configuration).createScreenColorKey(options));
    }

    /**
     * Create a configured `Screen Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param view View (0: Final Result, 1: Screen Matte, 2: Status, 3: Source).
     * @param screenColor Screen Colour.
     * @param screenGain Screen Gain [range 0..200].
     * @param screenBalance Screen Balance [range 0..100].
     * @param despill Despill [range 0..100].
     * @param clipBlack Clip Black [range 0..100].
     * @param clipWhite Clip White [range 0..100].
     * @param screenPreblur Screen Pre-blur [range 0..100].
     * @param screenShrinkGrow Screen Shrink/Grow [range -50..50].
     * @param screenSoftness Screen Softness [range 0..100].
     * @param edgeColor Edge Colour (0: Screen Subtract, 1: Source).
     *
     * @returns The configured effect model
     */
    static createScreenKey(view: number | null, screenColor: Color4 | null, screenGain: number | null, screenBalance: number | null, despill: number | null, clipBlack: number | null, clipWhite: number | null, screenPreblur: number | null, screenShrinkGrow: number | null, screenSoftness: number | null, edgeColor: number | null): Effect;
    /**
     * Create a configured `Screen Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Screen Key` Keying effect.
     *
     * @returns The configured effect model
     */
    static createScreenKey(options: CreateScreenKeyOptions): Effect;
    /**
     * Create a configured `Screen Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Screen Key` Keying effect.
     *
     * @returns The configured effect model
     */
    static createScreenKey(...args: unknown[]): Effect {
        const options: CreateScreenKeyOptions =
            args.length === 1 && isCreateScreenKeyOptions(args[0])
            ? args[0]
            : args.length === 11
            ? ({ view: args[0], screenColor: args[1], screenGain: args[2], screenBalance: args[3], despill: args[4], clipBlack: args[5], clipWhite: args[6], screenPreblur: args[7], screenShrinkGrow: args[8], screenSoftness: args[9], edgeColor: args[10] } as CreateScreenKeyOptions)
            : (() => {
                  throw new TypeError(`createScreenKey: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new KeyingEffectsAPI(this.configuration).createScreenKey(options));
    }

    /**
     * Create a configured `Unmult` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param backgroundColor Background Color (0: Black, 1: White).
     * @param blackLevel Black Level [range 0..100].
     * @param whiteLevel White Level [range 0..100].
     * @param softness Softness [range 0..100].
     * @param removeColorMatting Remove Color Matting.
     * @param clipHdrResults Clip HDR Results.
     *
     * @returns The configured effect model
     */
    static createUnmult(backgroundColor: number | null, blackLevel: number | null, whiteLevel: number | null, softness: number | null, removeColorMatting: boolean | null, clipHdrResults: boolean | null): Effect;
    /**
     * Create a configured `Unmult` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Unmult` Keying effect.
     *
     * @returns The configured effect model
     */
    static createUnmult(options: CreateUnmultOptions): Effect;
    /**
     * Create a configured `Unmult` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Unmult` Keying effect.
     *
     * @returns The configured effect model
     */
    static createUnmult(...args: unknown[]): Effect {
        const options: CreateUnmultOptions =
            args.length === 1 && isCreateUnmultOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ backgroundColor: args[0], blackLevel: args[1], whiteLevel: args[2], softness: args[3], removeColorMatting: args[4], clipHdrResults: args[5] } as CreateUnmultOptions)
            : (() => {
                  throw new TypeError(`createUnmult: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new KeyingEffectsAPI(this.configuration).createUnmult(options));
    }
}
