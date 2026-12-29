package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.KeyingEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CreateAdvancedSpillSuppressorRequest;
import moe.tochi.osbtk.model.CreateColorDifferenceKeyRequest;
import moe.tochi.osbtk.model.CreateColorRangeRequest;
import moe.tochi.osbtk.model.CreateDifferenceMatteRequest;
import moe.tochi.osbtk.model.CreateExtractRequest;
import moe.tochi.osbtk.model.CreateInnerOuterKeyRequest;
import moe.tochi.osbtk.model.CreateKeyCleanerRequest;
import moe.tochi.osbtk.model.CreateLineRemovalRequest;
import moe.tochi.osbtk.model.CreateLinearColorKeyRequest;
import moe.tochi.osbtk.model.CreateScreenColorKeyRequest;
import moe.tochi.osbtk.model.CreateScreenKeyRequest;
import moe.tochi.osbtk.model.CreateUnmultRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateAdvancedSpillSuppressorOptions;
import moe.tochi.osbtk.client.CreateColorDifferenceKeyOptions;
import moe.tochi.osbtk.client.CreateColorRangeOptions;
import moe.tochi.osbtk.client.CreateDifferenceMatteOptions;
import moe.tochi.osbtk.client.CreateExtractOptions;
import moe.tochi.osbtk.client.CreateInnerOuterKeyOptions;
import moe.tochi.osbtk.client.CreateKeyCleanerOptions;
import moe.tochi.osbtk.client.CreateLineRemovalOptions;
import moe.tochi.osbtk.client.CreateLinearColorKeyOptions;
import moe.tochi.osbtk.client.CreateScreenColorKeyOptions;
import moe.tochi.osbtk.client.CreateScreenKeyOptions;
import moe.tochi.osbtk.client.CreateUnmultOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `KeyingEffects` base client.
 */
public abstract class KeyingEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAdvancedSpillSuppressor(Long method, Double suppression, Color4 ultraSettingsKeyColor, Double ultraSettingsTolerance, Double ultraSettingsDesaturate, Double ultraSettingsSpillRange, Double ultraSettingsSpillColorCorrection, Double ultraSettingsLumaCorrection) throws ApiException {
        return createAdvancedSpillSuppressor(CreateAdvancedSpillSuppressorOptions.builder().method(method).suppression(suppression).ultraSettingsKeyColor(ultraSettingsKeyColor).ultraSettingsTolerance(ultraSettingsTolerance).ultraSettingsDesaturate(ultraSettingsDesaturate).ultraSettingsSpillRange(ultraSettingsSpillRange).ultraSettingsSpillColorCorrection(ultraSettingsSpillColorCorrection).ultraSettingsLumaCorrection(ultraSettingsLumaCorrection).build());
    }

    /**
     * Create a configured `Advanced Spill Suppressor` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Advanced Spill Suppressor` Keying effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAdvancedSpillSuppressor(CreateAdvancedSpillSuppressorOptions options) throws ApiException {
        return new KeyingEffectsAPI(configuration()).createAdvancedSpillSuppressor(new CreateAdvancedSpillSuppressorRequest()
            .method(options.method)
            .suppression(options.suppression)
            .ultraSettingsDesaturate(options.ultraSettingsDesaturate)
            .ultraSettingsKeyColor(options.ultraSettingsKeyColor)
            .ultraSettingsLumaCorrection(options.ultraSettingsLumaCorrection)
            .ultraSettingsSpillColorCorrection(options.ultraSettingsSpillColorCorrection)
            .ultraSettingsSpillRange(options.ultraSettingsSpillRange)
            .ultraSettingsTolerance(options.ultraSettingsTolerance));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorDifferenceKey(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack, Double partialAInWhite, Double partialAGamma, Double partialAOutBlack, Double partialAOutWhite, Double partialBInBlack, Double partialBInWhite, Double partialBGamma, Double partialBOutBlack, Double partialBOutWhite, Double blackLevel, Double whiteLevel, Double gamma) throws ApiException {
        return createColorDifferenceKey(CreateColorDifferenceKeyOptions.builder().view(view).keyColor(keyColor).colorMatchingAccuracy(colorMatchingAccuracy).partialAInBlack(partialAInBlack).partialAInWhite(partialAInWhite).partialAGamma(partialAGamma).partialAOutBlack(partialAOutBlack).partialAOutWhite(partialAOutWhite).partialBInBlack(partialBInBlack).partialBInWhite(partialBInWhite).partialBGamma(partialBGamma).partialBOutBlack(partialBOutBlack).partialBOutWhite(partialBOutWhite).blackLevel(blackLevel).whiteLevel(whiteLevel).gamma(gamma).build());
    }

    /**
     * Create a configured `Color Difference Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Difference Key` Keying effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorDifferenceKey(CreateColorDifferenceKeyOptions options) throws ApiException {
        return new KeyingEffectsAPI(configuration()).createColorDifferenceKey(new CreateColorDifferenceKeyRequest()
            .blackLevel(options.blackLevel)
            .colorMatchingAccuracy(options.colorMatchingAccuracy)
            .gamma(options.gamma)
            .keyColor(options.keyColor)
            .partialAGamma(options.partialAGamma)
            .partialAInBlack(options.partialAInBlack)
            .partialAInWhite(options.partialAInWhite)
            .partialAOutBlack(options.partialAOutBlack)
            .partialAOutWhite(options.partialAOutWhite)
            .partialBGamma(options.partialBGamma)
            .partialBInBlack(options.partialBInBlack)
            .partialBInWhite(options.partialBInWhite)
            .partialBOutBlack(options.partialBOutBlack)
            .partialBOutWhite(options.partialBOutWhite)
            .view(options.view)
            .whiteLevel(options.whiteLevel));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorRange(Double fuzziness, Long colorSpace, Double minL, Double maxL, Double minA, Double maxA, Double minB, Double maxB) throws ApiException {
        return createColorRange(CreateColorRangeOptions.builder().fuzziness(fuzziness).colorSpace(colorSpace).minL(minL).maxL(maxL).minA(minA).maxA(maxA).minB(minB).maxB(maxB).build());
    }

    /**
     * Create a configured `Color Range` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Range` Keying effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorRange(CreateColorRangeOptions options) throws ApiException {
        return new KeyingEffectsAPI(configuration()).createColorRange(new CreateColorRangeRequest()
            .colorSpace(options.colorSpace)
            .fuzziness(options.fuzziness)
            .maxA(options.maxA)
            .maxB(options.maxB)
            .maxL(options.maxL)
            .minA(options.minA)
            .minB(options.minB)
            .minL(options.minL));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDifferenceMatte(Long view, Integer differenceLayer, Long ifLayerSizesDiffer, Double matchingTolerance, Double matchingSoftness, Double blurBeforeDifference) throws ApiException {
        return createDifferenceMatte(CreateDifferenceMatteOptions.builder().view(view).differenceLayer(differenceLayer).ifLayerSizesDiffer(ifLayerSizesDiffer).matchingTolerance(matchingTolerance).matchingSoftness(matchingSoftness).blurBeforeDifference(blurBeforeDifference).build());
    }

    /**
     * Create a configured `Difference Matte` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Difference Matte` Keying effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDifferenceMatte(CreateDifferenceMatteOptions options) throws ApiException {
        return new KeyingEffectsAPI(configuration()).createDifferenceMatte(new CreateDifferenceMatteRequest()
            .blurBeforeDifference(options.blurBeforeDifference)
            .differenceLayer(options.differenceLayer)
            .ifLayerSizesDiffer(options.ifLayerSizesDiffer)
            .matchingSoftness(options.matchingSoftness)
            .matchingTolerance(options.matchingTolerance)
            .view(options.view));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createExtract(Long channel, Double blackPoint, Double whitePoint, Double blackSoftness, Double whiteSoftness, Boolean invert) throws ApiException {
        return createExtract(CreateExtractOptions.builder().channel(channel).blackPoint(blackPoint).whitePoint(whitePoint).blackSoftness(blackSoftness).whiteSoftness(whiteSoftness).invert(invert).build());
    }

    /**
     * Create a configured `Extract` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Extract` Keying effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createExtract(CreateExtractOptions options) throws ApiException {
        return new KeyingEffectsAPI(configuration()).createExtract(new CreateExtractRequest()
            .blackPoint(options.blackPoint)
            .blackSoftness(options.blackSoftness)
            .channel(options.channel)
            .invert(options.invert)
            .whitePoint(options.whitePoint)
            .whiteSoftness(options.whiteSoftness));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createInnerOuterKey(Long foreground, Long additionalForegroundForeground1, Long additionalForegroundForeground2, Long additionalForegroundForeground3, Long additionalForegroundForeground4, Long additionalForegroundForeground5, Long additionalForegroundForeground6, Long additionalForegroundForeground7, Long additionalForegroundForeground8, Long additionalForegroundForeground9, Long additionalForegroundForeground10, Long background, Long additionalBackgroundBackground1, Long additionalBackgroundBackground2, Long additionalBackgroundBackground3, Long additionalBackgroundBackground4, Long additionalBackgroundBackground5, Long additionalBackgroundBackground6, Long additionalBackgroundBackground7, Long additionalBackgroundBackground8, Long additionalBackgroundBackground9, Long additionalBackgroundBackground10, Long cleanupForegroundCleanupForeground1Path, Double cleanupForegroundCleanupForeground1BrushRadius, Double cleanupForegroundCleanupForeground1BrushPressure, Long cleanupForegroundCleanupForeground2Path, Double cleanupForegroundCleanupForeground2BrushRadius, Double cleanupForegroundCleanupForeground2BrushPressure, Long cleanupForegroundCleanupForeground3Path, Double cleanupForegroundCleanupForeground3BrushRadius, Double cleanupForegroundCleanupForeground3BrushPressure, Long cleanupForegroundCleanupForeground4Path, Double cleanupForegroundCleanupForeground4BrushRadius, Double cleanupForegroundCleanupForeground4BrushPressure, Long cleanupForegroundCleanupForeground5Path, Double cleanupForegroundCleanupForeground5BrushRadius, Double cleanupForegroundCleanupForeground5BrushPressure, Long cleanupForegroundCleanupForeground6Path, Double cleanupForegroundCleanupForeground6BrushRadius, Double cleanupForegroundCleanupForeground6BrushPressure, Long cleanupForegroundCleanupForeground7Path, Double cleanupForegroundCleanupForeground7BrushRadius, Double cleanupForegroundCleanupForeground7BrushPressure, Long cleanupForegroundCleanupForeground8Path, Double cleanupForegroundCleanupForeground8BrushRadius, Double cleanupForegroundCleanupForeground8BrushPressure, Long cleanupForegroundCleanupForeground9Path, Double cleanupForegroundCleanupForeground9BrushRadius, Double cleanupForegroundCleanupForeground9BrushPressure, Long cleanupForegroundCleanupForeground10Path, Double cleanupForegroundCleanupForeground10BrushRadius, Double cleanupForegroundCleanupForeground10BrushPressure, Long cleanupBackgroundCleanupBackground1Path, Double cleanupBackgroundCleanupBackground1BrushRadius, Double cleanupBackgroundCleanupBackground1BrushPressure, Long cleanupBackgroundCleanupBackground2Path, Double cleanupBackgroundCleanupBackground2BrushRadius, Double cleanupBackgroundCleanupBackground2BrushPressure, Long cleanupBackgroundCleanupBackground3Path, Double cleanupBackgroundCleanupBackground3BrushRadius, Double cleanupBackgroundCleanupBackground3BrushPressure, Long cleanupBackgroundCleanupBackground4Path, Double cleanupBackgroundCleanupBackground4BrushRadius, Double cleanupBackgroundCleanupBackground4BrushPressure, Long cleanupBackgroundCleanupBackground5Path, Double cleanupBackgroundCleanupBackground5BrushRadius, Double cleanupBackgroundCleanupBackground5BrushPressure, Long cleanupBackgroundCleanupBackground6Path, Double cleanupBackgroundCleanupBackground6BrushRadius, Double cleanupBackgroundCleanupBackground6BrushPressure, Long cleanupBackgroundCleanupBackground7Path, Double cleanupBackgroundCleanupBackground7BrushRadius, Double cleanupBackgroundCleanupBackground7BrushPressure, Long cleanupBackgroundCleanupBackground8Path, Double cleanupBackgroundCleanupBackground8BrushRadius, Double cleanupBackgroundCleanupBackground8BrushPressure, Long cleanupBackgroundCleanupBackground9Path, Double cleanupBackgroundCleanupBackground9BrushRadius, Double cleanupBackgroundCleanupBackground9BrushPressure, Long cleanupBackgroundCleanupBackground10Path, Double cleanupBackgroundCleanupBackground10BrushRadius, Double cleanupBackgroundCleanupBackground10BrushPressure, Double singleMaskHighlightRadius, Double edgeThin, Double edgeFeather, Double edgeThreshold, Boolean invertExtraction, Double blendWithOriginal) throws ApiException {
        return createInnerOuterKey(CreateInnerOuterKeyOptions.builder().foreground(foreground).additionalForegroundForeground1(additionalForegroundForeground1).additionalForegroundForeground2(additionalForegroundForeground2).additionalForegroundForeground3(additionalForegroundForeground3).additionalForegroundForeground4(additionalForegroundForeground4).additionalForegroundForeground5(additionalForegroundForeground5).additionalForegroundForeground6(additionalForegroundForeground6).additionalForegroundForeground7(additionalForegroundForeground7).additionalForegroundForeground8(additionalForegroundForeground8).additionalForegroundForeground9(additionalForegroundForeground9).additionalForegroundForeground10(additionalForegroundForeground10).background(background).additionalBackgroundBackground1(additionalBackgroundBackground1).additionalBackgroundBackground2(additionalBackgroundBackground2).additionalBackgroundBackground3(additionalBackgroundBackground3).additionalBackgroundBackground4(additionalBackgroundBackground4).additionalBackgroundBackground5(additionalBackgroundBackground5).additionalBackgroundBackground6(additionalBackgroundBackground6).additionalBackgroundBackground7(additionalBackgroundBackground7).additionalBackgroundBackground8(additionalBackgroundBackground8).additionalBackgroundBackground9(additionalBackgroundBackground9).additionalBackgroundBackground10(additionalBackgroundBackground10).cleanupForegroundCleanupForeground1Path(cleanupForegroundCleanupForeground1Path).cleanupForegroundCleanupForeground1BrushRadius(cleanupForegroundCleanupForeground1BrushRadius).cleanupForegroundCleanupForeground1BrushPressure(cleanupForegroundCleanupForeground1BrushPressure).cleanupForegroundCleanupForeground2Path(cleanupForegroundCleanupForeground2Path).cleanupForegroundCleanupForeground2BrushRadius(cleanupForegroundCleanupForeground2BrushRadius).cleanupForegroundCleanupForeground2BrushPressure(cleanupForegroundCleanupForeground2BrushPressure).cleanupForegroundCleanupForeground3Path(cleanupForegroundCleanupForeground3Path).cleanupForegroundCleanupForeground3BrushRadius(cleanupForegroundCleanupForeground3BrushRadius).cleanupForegroundCleanupForeground3BrushPressure(cleanupForegroundCleanupForeground3BrushPressure).cleanupForegroundCleanupForeground4Path(cleanupForegroundCleanupForeground4Path).cleanupForegroundCleanupForeground4BrushRadius(cleanupForegroundCleanupForeground4BrushRadius).cleanupForegroundCleanupForeground4BrushPressure(cleanupForegroundCleanupForeground4BrushPressure).cleanupForegroundCleanupForeground5Path(cleanupForegroundCleanupForeground5Path).cleanupForegroundCleanupForeground5BrushRadius(cleanupForegroundCleanupForeground5BrushRadius).cleanupForegroundCleanupForeground5BrushPressure(cleanupForegroundCleanupForeground5BrushPressure).cleanupForegroundCleanupForeground6Path(cleanupForegroundCleanupForeground6Path).cleanupForegroundCleanupForeground6BrushRadius(cleanupForegroundCleanupForeground6BrushRadius).cleanupForegroundCleanupForeground6BrushPressure(cleanupForegroundCleanupForeground6BrushPressure).cleanupForegroundCleanupForeground7Path(cleanupForegroundCleanupForeground7Path).cleanupForegroundCleanupForeground7BrushRadius(cleanupForegroundCleanupForeground7BrushRadius).cleanupForegroundCleanupForeground7BrushPressure(cleanupForegroundCleanupForeground7BrushPressure).cleanupForegroundCleanupForeground8Path(cleanupForegroundCleanupForeground8Path).cleanupForegroundCleanupForeground8BrushRadius(cleanupForegroundCleanupForeground8BrushRadius).cleanupForegroundCleanupForeground8BrushPressure(cleanupForegroundCleanupForeground8BrushPressure).cleanupForegroundCleanupForeground9Path(cleanupForegroundCleanupForeground9Path).cleanupForegroundCleanupForeground9BrushRadius(cleanupForegroundCleanupForeground9BrushRadius).cleanupForegroundCleanupForeground9BrushPressure(cleanupForegroundCleanupForeground9BrushPressure).cleanupForegroundCleanupForeground10Path(cleanupForegroundCleanupForeground10Path).cleanupForegroundCleanupForeground10BrushRadius(cleanupForegroundCleanupForeground10BrushRadius).cleanupForegroundCleanupForeground10BrushPressure(cleanupForegroundCleanupForeground10BrushPressure).cleanupBackgroundCleanupBackground1Path(cleanupBackgroundCleanupBackground1Path).cleanupBackgroundCleanupBackground1BrushRadius(cleanupBackgroundCleanupBackground1BrushRadius).cleanupBackgroundCleanupBackground1BrushPressure(cleanupBackgroundCleanupBackground1BrushPressure).cleanupBackgroundCleanupBackground2Path(cleanupBackgroundCleanupBackground2Path).cleanupBackgroundCleanupBackground2BrushRadius(cleanupBackgroundCleanupBackground2BrushRadius).cleanupBackgroundCleanupBackground2BrushPressure(cleanupBackgroundCleanupBackground2BrushPressure).cleanupBackgroundCleanupBackground3Path(cleanupBackgroundCleanupBackground3Path).cleanupBackgroundCleanupBackground3BrushRadius(cleanupBackgroundCleanupBackground3BrushRadius).cleanupBackgroundCleanupBackground3BrushPressure(cleanupBackgroundCleanupBackground3BrushPressure).cleanupBackgroundCleanupBackground4Path(cleanupBackgroundCleanupBackground4Path).cleanupBackgroundCleanupBackground4BrushRadius(cleanupBackgroundCleanupBackground4BrushRadius).cleanupBackgroundCleanupBackground4BrushPressure(cleanupBackgroundCleanupBackground4BrushPressure).cleanupBackgroundCleanupBackground5Path(cleanupBackgroundCleanupBackground5Path).cleanupBackgroundCleanupBackground5BrushRadius(cleanupBackgroundCleanupBackground5BrushRadius).cleanupBackgroundCleanupBackground5BrushPressure(cleanupBackgroundCleanupBackground5BrushPressure).cleanupBackgroundCleanupBackground6Path(cleanupBackgroundCleanupBackground6Path).cleanupBackgroundCleanupBackground6BrushRadius(cleanupBackgroundCleanupBackground6BrushRadius).cleanupBackgroundCleanupBackground6BrushPressure(cleanupBackgroundCleanupBackground6BrushPressure).cleanupBackgroundCleanupBackground7Path(cleanupBackgroundCleanupBackground7Path).cleanupBackgroundCleanupBackground7BrushRadius(cleanupBackgroundCleanupBackground7BrushRadius).cleanupBackgroundCleanupBackground7BrushPressure(cleanupBackgroundCleanupBackground7BrushPressure).cleanupBackgroundCleanupBackground8Path(cleanupBackgroundCleanupBackground8Path).cleanupBackgroundCleanupBackground8BrushRadius(cleanupBackgroundCleanupBackground8BrushRadius).cleanupBackgroundCleanupBackground8BrushPressure(cleanupBackgroundCleanupBackground8BrushPressure).cleanupBackgroundCleanupBackground9Path(cleanupBackgroundCleanupBackground9Path).cleanupBackgroundCleanupBackground9BrushRadius(cleanupBackgroundCleanupBackground9BrushRadius).cleanupBackgroundCleanupBackground9BrushPressure(cleanupBackgroundCleanupBackground9BrushPressure).cleanupBackgroundCleanupBackground10Path(cleanupBackgroundCleanupBackground10Path).cleanupBackgroundCleanupBackground10BrushRadius(cleanupBackgroundCleanupBackground10BrushRadius).cleanupBackgroundCleanupBackground10BrushPressure(cleanupBackgroundCleanupBackground10BrushPressure).singleMaskHighlightRadius(singleMaskHighlightRadius).edgeThin(edgeThin).edgeFeather(edgeFeather).edgeThreshold(edgeThreshold).invertExtraction(invertExtraction).blendWithOriginal(blendWithOriginal).build());
    }

    /**
     * Create a configured `Inner/Outer Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Inner/Outer Key` Keying effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createInnerOuterKey(CreateInnerOuterKeyOptions options) throws ApiException {
        return new KeyingEffectsAPI(configuration()).createInnerOuterKey(new CreateInnerOuterKeyRequest()
            .additionalBackgroundBackground1(options.additionalBackgroundBackground1)
            .additionalBackgroundBackground10(options.additionalBackgroundBackground10)
            .additionalBackgroundBackground2(options.additionalBackgroundBackground2)
            .additionalBackgroundBackground3(options.additionalBackgroundBackground3)
            .additionalBackgroundBackground4(options.additionalBackgroundBackground4)
            .additionalBackgroundBackground5(options.additionalBackgroundBackground5)
            .additionalBackgroundBackground6(options.additionalBackgroundBackground6)
            .additionalBackgroundBackground7(options.additionalBackgroundBackground7)
            .additionalBackgroundBackground8(options.additionalBackgroundBackground8)
            .additionalBackgroundBackground9(options.additionalBackgroundBackground9)
            .additionalForegroundForeground1(options.additionalForegroundForeground1)
            .additionalForegroundForeground10(options.additionalForegroundForeground10)
            .additionalForegroundForeground2(options.additionalForegroundForeground2)
            .additionalForegroundForeground3(options.additionalForegroundForeground3)
            .additionalForegroundForeground4(options.additionalForegroundForeground4)
            .additionalForegroundForeground5(options.additionalForegroundForeground5)
            .additionalForegroundForeground6(options.additionalForegroundForeground6)
            .additionalForegroundForeground7(options.additionalForegroundForeground7)
            .additionalForegroundForeground8(options.additionalForegroundForeground8)
            .additionalForegroundForeground9(options.additionalForegroundForeground9)
            .background(options.background)
            .blendWithOriginal(options.blendWithOriginal)
            .cleanupBackgroundCleanupBackground10BrushPressure(options.cleanupBackgroundCleanupBackground10BrushPressure)
            .cleanupBackgroundCleanupBackground10BrushRadius(options.cleanupBackgroundCleanupBackground10BrushRadius)
            .cleanupBackgroundCleanupBackground10Path(options.cleanupBackgroundCleanupBackground10Path)
            .cleanupBackgroundCleanupBackground1BrushPressure(options.cleanupBackgroundCleanupBackground1BrushPressure)
            .cleanupBackgroundCleanupBackground1BrushRadius(options.cleanupBackgroundCleanupBackground1BrushRadius)
            .cleanupBackgroundCleanupBackground1Path(options.cleanupBackgroundCleanupBackground1Path)
            .cleanupBackgroundCleanupBackground2BrushPressure(options.cleanupBackgroundCleanupBackground2BrushPressure)
            .cleanupBackgroundCleanupBackground2BrushRadius(options.cleanupBackgroundCleanupBackground2BrushRadius)
            .cleanupBackgroundCleanupBackground2Path(options.cleanupBackgroundCleanupBackground2Path)
            .cleanupBackgroundCleanupBackground3BrushPressure(options.cleanupBackgroundCleanupBackground3BrushPressure)
            .cleanupBackgroundCleanupBackground3BrushRadius(options.cleanupBackgroundCleanupBackground3BrushRadius)
            .cleanupBackgroundCleanupBackground3Path(options.cleanupBackgroundCleanupBackground3Path)
            .cleanupBackgroundCleanupBackground4BrushPressure(options.cleanupBackgroundCleanupBackground4BrushPressure)
            .cleanupBackgroundCleanupBackground4BrushRadius(options.cleanupBackgroundCleanupBackground4BrushRadius)
            .cleanupBackgroundCleanupBackground4Path(options.cleanupBackgroundCleanupBackground4Path)
            .cleanupBackgroundCleanupBackground5BrushPressure(options.cleanupBackgroundCleanupBackground5BrushPressure)
            .cleanupBackgroundCleanupBackground5BrushRadius(options.cleanupBackgroundCleanupBackground5BrushRadius)
            .cleanupBackgroundCleanupBackground5Path(options.cleanupBackgroundCleanupBackground5Path)
            .cleanupBackgroundCleanupBackground6BrushPressure(options.cleanupBackgroundCleanupBackground6BrushPressure)
            .cleanupBackgroundCleanupBackground6BrushRadius(options.cleanupBackgroundCleanupBackground6BrushRadius)
            .cleanupBackgroundCleanupBackground6Path(options.cleanupBackgroundCleanupBackground6Path)
            .cleanupBackgroundCleanupBackground7BrushPressure(options.cleanupBackgroundCleanupBackground7BrushPressure)
            .cleanupBackgroundCleanupBackground7BrushRadius(options.cleanupBackgroundCleanupBackground7BrushRadius)
            .cleanupBackgroundCleanupBackground7Path(options.cleanupBackgroundCleanupBackground7Path)
            .cleanupBackgroundCleanupBackground8BrushPressure(options.cleanupBackgroundCleanupBackground8BrushPressure)
            .cleanupBackgroundCleanupBackground8BrushRadius(options.cleanupBackgroundCleanupBackground8BrushRadius)
            .cleanupBackgroundCleanupBackground8Path(options.cleanupBackgroundCleanupBackground8Path)
            .cleanupBackgroundCleanupBackground9BrushPressure(options.cleanupBackgroundCleanupBackground9BrushPressure)
            .cleanupBackgroundCleanupBackground9BrushRadius(options.cleanupBackgroundCleanupBackground9BrushRadius)
            .cleanupBackgroundCleanupBackground9Path(options.cleanupBackgroundCleanupBackground9Path)
            .cleanupForegroundCleanupForeground10BrushPressure(options.cleanupForegroundCleanupForeground10BrushPressure)
            .cleanupForegroundCleanupForeground10BrushRadius(options.cleanupForegroundCleanupForeground10BrushRadius)
            .cleanupForegroundCleanupForeground10Path(options.cleanupForegroundCleanupForeground10Path)
            .cleanupForegroundCleanupForeground1BrushPressure(options.cleanupForegroundCleanupForeground1BrushPressure)
            .cleanupForegroundCleanupForeground1BrushRadius(options.cleanupForegroundCleanupForeground1BrushRadius)
            .cleanupForegroundCleanupForeground1Path(options.cleanupForegroundCleanupForeground1Path)
            .cleanupForegroundCleanupForeground2BrushPressure(options.cleanupForegroundCleanupForeground2BrushPressure)
            .cleanupForegroundCleanupForeground2BrushRadius(options.cleanupForegroundCleanupForeground2BrushRadius)
            .cleanupForegroundCleanupForeground2Path(options.cleanupForegroundCleanupForeground2Path)
            .cleanupForegroundCleanupForeground3BrushPressure(options.cleanupForegroundCleanupForeground3BrushPressure)
            .cleanupForegroundCleanupForeground3BrushRadius(options.cleanupForegroundCleanupForeground3BrushRadius)
            .cleanupForegroundCleanupForeground3Path(options.cleanupForegroundCleanupForeground3Path)
            .cleanupForegroundCleanupForeground4BrushPressure(options.cleanupForegroundCleanupForeground4BrushPressure)
            .cleanupForegroundCleanupForeground4BrushRadius(options.cleanupForegroundCleanupForeground4BrushRadius)
            .cleanupForegroundCleanupForeground4Path(options.cleanupForegroundCleanupForeground4Path)
            .cleanupForegroundCleanupForeground5BrushPressure(options.cleanupForegroundCleanupForeground5BrushPressure)
            .cleanupForegroundCleanupForeground5BrushRadius(options.cleanupForegroundCleanupForeground5BrushRadius)
            .cleanupForegroundCleanupForeground5Path(options.cleanupForegroundCleanupForeground5Path)
            .cleanupForegroundCleanupForeground6BrushPressure(options.cleanupForegroundCleanupForeground6BrushPressure)
            .cleanupForegroundCleanupForeground6BrushRadius(options.cleanupForegroundCleanupForeground6BrushRadius)
            .cleanupForegroundCleanupForeground6Path(options.cleanupForegroundCleanupForeground6Path)
            .cleanupForegroundCleanupForeground7BrushPressure(options.cleanupForegroundCleanupForeground7BrushPressure)
            .cleanupForegroundCleanupForeground7BrushRadius(options.cleanupForegroundCleanupForeground7BrushRadius)
            .cleanupForegroundCleanupForeground7Path(options.cleanupForegroundCleanupForeground7Path)
            .cleanupForegroundCleanupForeground8BrushPressure(options.cleanupForegroundCleanupForeground8BrushPressure)
            .cleanupForegroundCleanupForeground8BrushRadius(options.cleanupForegroundCleanupForeground8BrushRadius)
            .cleanupForegroundCleanupForeground8Path(options.cleanupForegroundCleanupForeground8Path)
            .cleanupForegroundCleanupForeground9BrushPressure(options.cleanupForegroundCleanupForeground9BrushPressure)
            .cleanupForegroundCleanupForeground9BrushRadius(options.cleanupForegroundCleanupForeground9BrushRadius)
            .cleanupForegroundCleanupForeground9Path(options.cleanupForegroundCleanupForeground9Path)
            .edgeFeather(options.edgeFeather)
            .edgeThin(options.edgeThin)
            .edgeThreshold(options.edgeThreshold)
            .foreground(options.foreground)
            .invertExtraction(options.invertExtraction)
            .singleMaskHighlightRadius(options.singleMaskHighlightRadius));
    }

    /**
     * Create a configured `Key Cleaner` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param additionalEdgeRadius Additional Edge Radius [range 0..100].
     * @param reduceChatter Reduce Chatter.
     * @param alphaContrast Alpha Contrast [range 100..500].
     * @param strength Strength [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createKeyCleaner(Double additionalEdgeRadius, Boolean reduceChatter, Double alphaContrast, Double strength) throws ApiException {
        return createKeyCleaner(CreateKeyCleanerOptions.builder().additionalEdgeRadius(additionalEdgeRadius).reduceChatter(reduceChatter).alphaContrast(alphaContrast).strength(strength).build());
    }

    /**
     * Create a configured `Key Cleaner` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Key Cleaner` Keying effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createKeyCleaner(CreateKeyCleanerOptions options) throws ApiException {
        return new KeyingEffectsAPI(configuration()).createKeyCleaner(new CreateKeyCleanerRequest()
            .additionalEdgeRadius(options.additionalEdgeRadius)
            .alphaContrast(options.alphaContrast)
            .reduceChatter(options.reduceChatter)
            .strength(options.strength));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLineRemoval(Vector2 pointA, Vector2 pointB, Long removalStyle, Double thickness, Double slope, Double mirrorBlend, Double frameOffset) throws ApiException {
        return createLineRemoval(CreateLineRemovalOptions.builder().pointA(pointA).pointB(pointB).removalStyle(removalStyle).thickness(thickness).slope(slope).mirrorBlend(mirrorBlend).frameOffset(frameOffset).build());
    }

    /**
     * Create a configured `Line Removal` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Line Removal` Keying effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLineRemoval(CreateLineRemovalOptions options) throws ApiException {
        return new KeyingEffectsAPI(configuration()).createLineRemoval(new CreateLineRemovalRequest()
            .frameOffset(options.frameOffset)
            .mirrorBlend(options.mirrorBlend)
            .pointA(options.pointA)
            .pointB(options.pointB)
            .removalStyle(options.removalStyle)
            .slope(options.slope)
            .thickness(options.thickness));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLinearColorKey(Long view, Color4 keyColor, Long matchColors, Double tolerance, Double softness, Long keyOperation) throws ApiException {
        return createLinearColorKey(CreateLinearColorKeyOptions.builder().view(view).keyColor(keyColor).matchColors(matchColors).tolerance(tolerance).softness(softness).keyOperation(keyOperation).build());
    }

    /**
     * Create a configured `Linear Color Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Linear Color Key` Keying effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLinearColorKey(CreateLinearColorKeyOptions options) throws ApiException {
        return new KeyingEffectsAPI(configuration()).createLinearColorKey(new CreateLinearColorKeyRequest()
            .keyColor(options.keyColor)
            .keyOperation(options.keyOperation)
            .matchColors(options.matchColors)
            .softness(options.softness)
            .tolerance(options.tolerance)
            .view(options.view));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createScreenColorKey(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression, Double edgeColourCorrectionEdgeSuppressionBalance, Double edgeColourCorrectionEdgeSuppressionAmount, Double edgeColourCorrectionEdgeColourBalanceHue, Double edgeColourCorrectionEdgeColourBalanceSaturation, Long sourceCropsXMethod, Long sourceCropsYMethod, Color4 sourceCropsEdgeColour, Double sourceCropsEdgeColourAlpha, Double sourceCropsCropLeft, Double sourceCropsCropRight, Double sourceCropsCropTop, Double sourceCropsCropBottom) throws ApiException {
        return createScreenColorKey(CreateScreenColorKeyOptions.builder().view(view).unpremultiplyResult(unpremultiplyResult).screenColour(screenColour).screenGain(screenGain).screenBalance(screenBalance).despillBias(despillBias).alphaBias(alphaBias).lockBiasesTogether(lockBiasesTogether).screenPreblur(screenPreblur).screenMatteClipBlack(screenMatteClipBlack).screenMatteClipWhite(screenMatteClipWhite).screenMatteClipRollback(screenMatteClipRollback).screenMatteScreenShrinkGrow(screenMatteScreenShrinkGrow).screenMatteScreenSoftness(screenMatteScreenSoftness).screenMatteScreenDespotBlack(screenMatteScreenDespotBlack).screenMatteScreenDespotWhite(screenMatteScreenDespotWhite).screenMatteReplaceMethod(screenMatteReplaceMethod).screenMatteReplaceColour(screenMatteReplaceColour).insideMaskInsideMask(insideMaskInsideMask).insideMaskInsideMaskSoftness(insideMaskInsideMaskSoftness).insideMaskInvertInsideMask(insideMaskInvertInsideMask).insideMaskInsideReplaceMethod(insideMaskInsideReplaceMethod).insideMaskInsideReplaceColour(insideMaskInsideReplaceColour).insideMaskSourceAlpha(insideMaskSourceAlpha).outsideMaskOutsideMask(outsideMaskOutsideMask).outsideMaskOutsideMaskSoftness(outsideMaskOutsideMaskSoftness).outsideMaskInvertOutsideMask(outsideMaskInvertOutsideMask).foregroundColourCorrectionEnableColourCorrection(foregroundColourCorrectionEnableColourCorrection).foregroundColourCorrectionSaturation(foregroundColourCorrectionSaturation).foregroundColourCorrectionContrast(foregroundColourCorrectionContrast).foregroundColourCorrectionBrightness(foregroundColourCorrectionBrightness).foregroundColourCorrectionColourSuppression(foregroundColourCorrectionColourSuppression).foregroundColourCorrectionSuppressionBalance(foregroundColourCorrectionSuppressionBalance).foregroundColourCorrectionSuppressionAmount(foregroundColourCorrectionSuppressionAmount).foregroundColourCorrectionColourBalanceHue(foregroundColourCorrectionColourBalanceHue).foregroundColourCorrectionColourBalanceSaturation(foregroundColourCorrectionColourBalanceSaturation).edgeColourCorrectionEnableEdgeColourCorrection(edgeColourCorrectionEnableEdgeColourCorrection).edgeColourCorrectionEdgeHardness(edgeColourCorrectionEdgeHardness).edgeColourCorrectionEdgeSoftness(edgeColourCorrectionEdgeSoftness).edgeColourCorrectionEdgeGrow(edgeColourCorrectionEdgeGrow).edgeColourCorrectionEdgeSaturation(edgeColourCorrectionEdgeSaturation).edgeColourCorrectionEdgeContrast(edgeColourCorrectionEdgeContrast).edgeColourCorrectionEdgeBrightness(edgeColourCorrectionEdgeBrightness).edgeColourCorrectionEdgeColourSuppression(edgeColourCorrectionEdgeColourSuppression).edgeColourCorrectionEdgeSuppressionBalance(edgeColourCorrectionEdgeSuppressionBalance).edgeColourCorrectionEdgeSuppressionAmount(edgeColourCorrectionEdgeSuppressionAmount).edgeColourCorrectionEdgeColourBalanceHue(edgeColourCorrectionEdgeColourBalanceHue).edgeColourCorrectionEdgeColourBalanceSaturation(edgeColourCorrectionEdgeColourBalanceSaturation).sourceCropsXMethod(sourceCropsXMethod).sourceCropsYMethod(sourceCropsYMethod).sourceCropsEdgeColour(sourceCropsEdgeColour).sourceCropsEdgeColourAlpha(sourceCropsEdgeColourAlpha).sourceCropsCropLeft(sourceCropsCropLeft).sourceCropsCropRight(sourceCropsCropRight).sourceCropsCropTop(sourceCropsCropTop).sourceCropsCropBottom(sourceCropsCropBottom).build());
    }

    /**
     * Create a configured `Screen Color Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Screen Color Key` Keying effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createScreenColorKey(CreateScreenColorKeyOptions options) throws ApiException {
        return new KeyingEffectsAPI(configuration()).createScreenColorKey(new CreateScreenColorKeyRequest()
            .alphaBias(options.alphaBias)
            .despillBias(options.despillBias)
            .edgeColourCorrectionEdgeBrightness(options.edgeColourCorrectionEdgeBrightness)
            .edgeColourCorrectionEdgeColourBalanceHue(options.edgeColourCorrectionEdgeColourBalanceHue)
            .edgeColourCorrectionEdgeColourBalanceSaturation(options.edgeColourCorrectionEdgeColourBalanceSaturation)
            .edgeColourCorrectionEdgeColourSuppression(options.edgeColourCorrectionEdgeColourSuppression)
            .edgeColourCorrectionEdgeContrast(options.edgeColourCorrectionEdgeContrast)
            .edgeColourCorrectionEdgeGrow(options.edgeColourCorrectionEdgeGrow)
            .edgeColourCorrectionEdgeHardness(options.edgeColourCorrectionEdgeHardness)
            .edgeColourCorrectionEdgeSaturation(options.edgeColourCorrectionEdgeSaturation)
            .edgeColourCorrectionEdgeSoftness(options.edgeColourCorrectionEdgeSoftness)
            .edgeColourCorrectionEdgeSuppressionAmount(options.edgeColourCorrectionEdgeSuppressionAmount)
            .edgeColourCorrectionEdgeSuppressionBalance(options.edgeColourCorrectionEdgeSuppressionBalance)
            .edgeColourCorrectionEnableEdgeColourCorrection(options.edgeColourCorrectionEnableEdgeColourCorrection)
            .foregroundColourCorrectionBrightness(options.foregroundColourCorrectionBrightness)
            .foregroundColourCorrectionColourBalanceHue(options.foregroundColourCorrectionColourBalanceHue)
            .foregroundColourCorrectionColourBalanceSaturation(options.foregroundColourCorrectionColourBalanceSaturation)
            .foregroundColourCorrectionColourSuppression(options.foregroundColourCorrectionColourSuppression)
            .foregroundColourCorrectionContrast(options.foregroundColourCorrectionContrast)
            .foregroundColourCorrectionEnableColourCorrection(options.foregroundColourCorrectionEnableColourCorrection)
            .foregroundColourCorrectionSaturation(options.foregroundColourCorrectionSaturation)
            .foregroundColourCorrectionSuppressionAmount(options.foregroundColourCorrectionSuppressionAmount)
            .foregroundColourCorrectionSuppressionBalance(options.foregroundColourCorrectionSuppressionBalance)
            .insideMaskInsideMask(options.insideMaskInsideMask)
            .insideMaskInsideMaskSoftness(options.insideMaskInsideMaskSoftness)
            .insideMaskInsideReplaceColour(options.insideMaskInsideReplaceColour)
            .insideMaskInsideReplaceMethod(options.insideMaskInsideReplaceMethod)
            .insideMaskInvertInsideMask(options.insideMaskInvertInsideMask)
            .insideMaskSourceAlpha(options.insideMaskSourceAlpha)
            .lockBiasesTogether(options.lockBiasesTogether)
            .outsideMaskInvertOutsideMask(options.outsideMaskInvertOutsideMask)
            .outsideMaskOutsideMask(options.outsideMaskOutsideMask)
            .outsideMaskOutsideMaskSoftness(options.outsideMaskOutsideMaskSoftness)
            .screenBalance(options.screenBalance)
            .screenColour(options.screenColour)
            .screenGain(options.screenGain)
            .screenMatteClipBlack(options.screenMatteClipBlack)
            .screenMatteClipRollback(options.screenMatteClipRollback)
            .screenMatteClipWhite(options.screenMatteClipWhite)
            .screenMatteReplaceColour(options.screenMatteReplaceColour)
            .screenMatteReplaceMethod(options.screenMatteReplaceMethod)
            .screenMatteScreenDespotBlack(options.screenMatteScreenDespotBlack)
            .screenMatteScreenDespotWhite(options.screenMatteScreenDespotWhite)
            .screenMatteScreenShrinkGrow(options.screenMatteScreenShrinkGrow)
            .screenMatteScreenSoftness(options.screenMatteScreenSoftness)
            .screenPreblur(options.screenPreblur)
            .sourceCropsCropBottom(options.sourceCropsCropBottom)
            .sourceCropsCropLeft(options.sourceCropsCropLeft)
            .sourceCropsCropRight(options.sourceCropsCropRight)
            .sourceCropsCropTop(options.sourceCropsCropTop)
            .sourceCropsEdgeColour(options.sourceCropsEdgeColour)
            .sourceCropsEdgeColourAlpha(options.sourceCropsEdgeColourAlpha)
            .sourceCropsXMethod(options.sourceCropsXMethod)
            .sourceCropsYMethod(options.sourceCropsYMethod)
            .unpremultiplyResult(options.unpremultiplyResult)
            .view(options.view));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createScreenKey(Long view, Color4 screenColor, Double screenGain, Double screenBalance, Double despill, Double clipBlack, Double clipWhite, Double screenPreblur, Double screenShrinkGrow, Double screenSoftness, Long edgeColor) throws ApiException {
        return createScreenKey(CreateScreenKeyOptions.builder().view(view).screenColor(screenColor).screenGain(screenGain).screenBalance(screenBalance).despill(despill).clipBlack(clipBlack).clipWhite(clipWhite).screenPreblur(screenPreblur).screenShrinkGrow(screenShrinkGrow).screenSoftness(screenSoftness).edgeColor(edgeColor).build());
    }

    /**
     * Create a configured `Screen Key` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Screen Key` Keying effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createScreenKey(CreateScreenKeyOptions options) throws ApiException {
        return new KeyingEffectsAPI(configuration()).createScreenKey(new CreateScreenKeyRequest()
            .clipBlack(options.clipBlack)
            .clipWhite(options.clipWhite)
            .despill(options.despill)
            .edgeColor(options.edgeColor)
            .screenBalance(options.screenBalance)
            .screenColor(options.screenColor)
            .screenGain(options.screenGain)
            .screenPreblur(options.screenPreblur)
            .screenShrinkGrow(options.screenShrinkGrow)
            .screenSoftness(options.screenSoftness)
            .view(options.view));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createUnmult(Long backgroundColor, Double blackLevel, Double whiteLevel, Double softness, Boolean removeColorMatting, Boolean clipHdrResults) throws ApiException {
        return createUnmult(CreateUnmultOptions.builder().backgroundColor(backgroundColor).blackLevel(blackLevel).whiteLevel(whiteLevel).softness(softness).removeColorMatting(removeColorMatting).clipHdrResults(clipHdrResults).build());
    }

    /**
     * Create a configured `Unmult` Keying effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Unmult` Keying effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createUnmult(CreateUnmultOptions options) throws ApiException {
        return new KeyingEffectsAPI(configuration()).createUnmult(new CreateUnmultRequest()
            .backgroundColor(options.backgroundColor)
            .blackLevel(options.blackLevel)
            .clipHdrResults(options.clipHdrResults)
            .removeColorMatting(options.removeColorMatting)
            .softness(options.softness)
            .whiteLevel(options.whiteLevel));
    }
}
