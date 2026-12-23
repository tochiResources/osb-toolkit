package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Color Grading` Color Correction effect.
 */
public final class CreateColorGradingOptions {
    /**
     * Input LUT (0: None, 1: Custom).
     */
    public final Long basicCorrectionInputLut;
    /**
     * Input LUT File.
     */
    public final String basicCorrectionInputLutFile;
    /**
     * Saturation [range 0..300].
     */
    public final Double basicCorrectionSaturation;
    /**
     * Blacks [range -150..150].
     */
    public final Double basicCorrectionToneBlacks;
    /**
     * Contrast [range -150..150].
     */
    public final Double basicCorrectionToneContrast;
    /**
     * Exposure [range -7..7].
     */
    public final Double basicCorrectionToneExposure;
    /**
     * HDR Specular [range -150..150].
     */
    public final Double basicCorrectionToneHdrSpecular;
    /**
     * HDR White [range 100..10000].
     */
    public final Double basicCorrectionToneHdrWhite;
    /**
     * Highlights [range -150..150].
     */
    public final Double basicCorrectionToneHighlights;
    /**
     * Shadows [range -150..150].
     */
    public final Double basicCorrectionToneShadows;
    /**
     * Whites [range -150..150].
     */
    public final Double basicCorrectionToneWhites;
    /**
     * Temperature [range -300..300].
     */
    public final Double basicCorrectionWhiteBalanceTemperature;
    /**
     * Tint [range -300..300].
     */
    public final Double basicCorrectionWhiteBalanceTint;
    /**
     * Highlights.
     */
    public final Color4 colorWheelsHighlightsWheel;
    /**
     * Midtones.
     */
    public final Color4 colorWheelsMidtonesWheel;
    /**
     * Shadows.
     */
    public final Color4 colorWheelsShadowsWheel;
    /**
     * Saturation [range 0..300].
     */
    public final Double creativeAdjustmentsCreativeSaturation;
    /**
     * Faded Film [range 0..150].
     */
    public final Double creativeAdjustmentsFadedFilm;
    /**
     * Highlight Tint.
     */
    public final Color4 creativeAdjustmentsHighlightTint;
    /**
     * Shadow Tint.
     */
    public final Color4 creativeAdjustmentsShadowTint;
    /**
     * Sharpen [range -100..100].
     */
    public final Double creativeAdjustmentsSharpen;
    /**
     * Tint Balance [range -150..150].
     */
    public final Double creativeAdjustmentsTintBalance;
    /**
     * Vibrance [range -100..100].
     */
    public final Double creativeAdjustmentsVibrance;
    /**
     * Look (0: None, 1: Custom, 2: EC Warm Film, 3: EC Cool Night, 4: EC Bleach Bypass, 5: EC Teal & Orange, 6: EC Faded Matte, 7: EC Monochrome).
     */
    public final Long creativeLook;
    /**
     * Look File.
     */
    public final String creativeLookFile;
    /**
     * Intensity [range 0..200].
     */
    public final Double creativeLookIntensity;
    /**
     * Blue Curve Highlights [range -100..100].
     */
    public final Double curvesCurveBlueHighlights;
    /**
     * Blue Curve Midtones [range -100..100].
     */
    public final Double curvesCurveBlueMidtones;
    /**
     * Blue Curve Shadows [range -100..100].
     */
    public final Double curvesCurveBlueShadows;
    /**
     * Green Curve Highlights [range -100..100].
     */
    public final Double curvesCurveGreenHighlights;
    /**
     * Green Curve Midtones [range -100..100].
     */
    public final Double curvesCurveGreenMidtones;
    /**
     * Green Curve Shadows [range -100..100].
     */
    public final Double curvesCurveGreenShadows;
    /**
     * RGB Curve Highlights [range -100..100].
     */
    public final Double curvesCurveMasterHighlights;
    /**
     * RGB Curve Midtones [range -100..100].
     */
    public final Double curvesCurveMasterMidtones;
    /**
     * RGB Curve Shadows [range -100..100].
     */
    public final Double curvesCurveMasterShadows;
    /**
     * Red Curve Highlights [range -100..100].
     */
    public final Double curvesCurveRedHighlights;
    /**
     * Red Curve Midtones [range -100..100].
     */
    public final Double curvesCurveRedMidtones;
    /**
     * Red Curve Shadows [range -100..100].
     */
    public final Double curvesCurveRedShadows;
    /**
     * High Dynamic Range.
     */
    public final Boolean highDynamicRange;
    /**
     * Contrast [range -150..150].
     */
    public final Double hslSecondaryCorrectionContrast;
    /**
     * Correction.
     */
    public final Color4 hslSecondaryCorrectionCorrectionWheel;
    /**
     * Saturation [range 0..300].
     */
    public final Double hslSecondaryCorrectionSaturation;
    /**
     * Sharpen [range -100..100].
     */
    public final Double hslSecondaryCorrectionSharpen;
    /**
     * Temperature [range -300..300].
     */
    public final Double hslSecondaryCorrectionTemperature;
    /**
     * Tint [range -300..300].
     */
    public final Double hslSecondaryCorrectionTint;
    /**
     * Hue Center.
     */
    public final Double hslSecondaryKeyHueCenter;
    /**
     * H.
     */
    public final Boolean hslSecondaryKeyHueEnabled;
    /**
     * Hue Range [range 0..180].
     */
    public final Double hslSecondaryKeyHueRange;
    /**
     * Hue Softness [range 0..180].
     */
    public final Double hslSecondaryKeyHueSoftness;
    /**
     * Invert Mask.
     */
    public final Boolean hslSecondaryKeyInvertMask;
    /**
     * L.
     */
    public final Boolean hslSecondaryKeyLightnessEnabled;
    /**
     * Lightness High [range 0..100].
     */
    public final Double hslSecondaryKeyLightnessHigh;
    /**
     * Lightness Low [range 0..100].
     */
    public final Double hslSecondaryKeyLightnessLow;
    /**
     * Lightness Softness [range 0..100].
     */
    public final Double hslSecondaryKeyLightnessSoftness;
    /**
     * Mask Style (0: Color/Gray, 1: Color/Black, 2: White/Black).
     */
    public final Long hslSecondaryKeyMaskStyle;
    /**
     * S.
     */
    public final Boolean hslSecondaryKeySaturationEnabled;
    /**
     * Saturation High [range 0..100].
     */
    public final Double hslSecondaryKeySaturationHigh;
    /**
     * Saturation Low [range 0..100].
     */
    public final Double hslSecondaryKeySaturationLow;
    /**
     * Saturation Softness [range 0..100].
     */
    public final Double hslSecondaryKeySaturationSoftness;
    /**
     * Show Mask.
     */
    public final Boolean hslSecondaryKeyShowMask;
    /**
     * Blur [range 0..1000].
     */
    public final Double hslSecondaryRefineBlur;
    /**
     * Denoise [range 0..100].
     */
    public final Double hslSecondaryRefineDenoise;
    /**
     * Amount [range -5..5].
     */
    public final Double vignetteVignetteAmount;
    /**
     * Feather [range 0..100].
     */
    public final Double vignetteVignetteFeather;
    /**
     * Midpoint [range 0..100].
     */
    public final Double vignetteVignetteMidpoint;
    /**
     * Roundness [range -100..100].
     */
    public final Double vignetteVignetteRoundness;

    private CreateColorGradingOptions(Builder builder) {
        this.basicCorrectionInputLut = builder.basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = builder.basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = builder.basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = builder.basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = builder.basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = builder.basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = builder.basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = builder.basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = builder.basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = builder.basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = builder.basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = builder.basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = builder.basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = builder.colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = builder.colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = builder.colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = builder.creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = builder.creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = builder.creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = builder.creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = builder.creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = builder.creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = builder.creativeAdjustmentsVibrance;
        this.creativeLook = builder.creativeLook;
        this.creativeLookFile = builder.creativeLookFile;
        this.creativeLookIntensity = builder.creativeLookIntensity;
        this.curvesCurveBlueHighlights = builder.curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = builder.curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = builder.curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = builder.curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = builder.curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = builder.curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = builder.curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = builder.curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = builder.curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = builder.curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = builder.curvesCurveRedMidtones;
        this.curvesCurveRedShadows = builder.curvesCurveRedShadows;
        this.highDynamicRange = builder.highDynamicRange;
        this.hslSecondaryCorrectionContrast = builder.hslSecondaryCorrectionContrast;
        this.hslSecondaryCorrectionCorrectionWheel = builder.hslSecondaryCorrectionCorrectionWheel;
        this.hslSecondaryCorrectionSaturation = builder.hslSecondaryCorrectionSaturation;
        this.hslSecondaryCorrectionSharpen = builder.hslSecondaryCorrectionSharpen;
        this.hslSecondaryCorrectionTemperature = builder.hslSecondaryCorrectionTemperature;
        this.hslSecondaryCorrectionTint = builder.hslSecondaryCorrectionTint;
        this.hslSecondaryKeyHueCenter = builder.hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = builder.hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = builder.hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = builder.hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = builder.hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = builder.hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = builder.hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = builder.hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = builder.hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = builder.hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = builder.hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = builder.hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = builder.hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = builder.hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = builder.hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = builder.hslSecondaryRefineBlur;
        this.hslSecondaryRefineDenoise = builder.hslSecondaryRefineDenoise;
        this.vignetteVignetteAmount = builder.vignetteVignetteAmount;
        this.vignetteVignetteFeather = builder.vignetteVignetteFeather;
        this.vignetteVignetteMidpoint = builder.vignetteVignetteMidpoint;
        this.vignetteVignetteRoundness = builder.vignetteVignetteRoundness;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions() {
        this.basicCorrectionInputLut = null;
        this.basicCorrectionInputLutFile = null;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = null;
        this.basicCorrectionToneContrast = null;
        this.basicCorrectionToneExposure = null;
        this.basicCorrectionToneHdrSpecular = null;
        this.basicCorrectionToneHdrWhite = null;
        this.basicCorrectionToneHighlights = null;
        this.basicCorrectionToneShadows = null;
        this.basicCorrectionToneWhites = null;
        this.basicCorrectionWhiteBalanceTemperature = null;
        this.basicCorrectionWhiteBalanceTint = null;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = null;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange) {
        this.basicCorrectionInputLut = null;
        this.basicCorrectionInputLutFile = null;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = null;
        this.basicCorrectionToneContrast = null;
        this.basicCorrectionToneExposure = null;
        this.basicCorrectionToneHdrSpecular = null;
        this.basicCorrectionToneHdrWhite = null;
        this.basicCorrectionToneHighlights = null;
        this.basicCorrectionToneShadows = null;
        this.basicCorrectionToneWhites = null;
        this.basicCorrectionWhiteBalanceTemperature = null;
        this.basicCorrectionWhiteBalanceTint = null;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = null;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = null;
        this.basicCorrectionToneContrast = null;
        this.basicCorrectionToneExposure = null;
        this.basicCorrectionToneHdrSpecular = null;
        this.basicCorrectionToneHdrWhite = null;
        this.basicCorrectionToneHighlights = null;
        this.basicCorrectionToneShadows = null;
        this.basicCorrectionToneWhites = null;
        this.basicCorrectionWhiteBalanceTemperature = null;
        this.basicCorrectionWhiteBalanceTint = null;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = null;
        this.basicCorrectionToneContrast = null;
        this.basicCorrectionToneExposure = null;
        this.basicCorrectionToneHdrSpecular = null;
        this.basicCorrectionToneHdrWhite = null;
        this.basicCorrectionToneHighlights = null;
        this.basicCorrectionToneShadows = null;
        this.basicCorrectionToneWhites = null;
        this.basicCorrectionWhiteBalanceTemperature = null;
        this.basicCorrectionWhiteBalanceTint = null;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = null;
        this.basicCorrectionToneContrast = null;
        this.basicCorrectionToneExposure = null;
        this.basicCorrectionToneHdrSpecular = null;
        this.basicCorrectionToneHdrWhite = null;
        this.basicCorrectionToneHighlights = null;
        this.basicCorrectionToneShadows = null;
        this.basicCorrectionToneWhites = null;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = null;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = null;
        this.basicCorrectionToneContrast = null;
        this.basicCorrectionToneExposure = null;
        this.basicCorrectionToneHdrSpecular = null;
        this.basicCorrectionToneHdrWhite = null;
        this.basicCorrectionToneHighlights = null;
        this.basicCorrectionToneShadows = null;
        this.basicCorrectionToneWhites = null;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = null;
        this.basicCorrectionToneContrast = null;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = null;
        this.basicCorrectionToneHdrWhite = null;
        this.basicCorrectionToneHighlights = null;
        this.basicCorrectionToneShadows = null;
        this.basicCorrectionToneWhites = null;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = null;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = null;
        this.basicCorrectionToneHdrWhite = null;
        this.basicCorrectionToneHighlights = null;
        this.basicCorrectionToneShadows = null;
        this.basicCorrectionToneWhites = null;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = null;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = null;
        this.basicCorrectionToneHdrWhite = null;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = null;
        this.basicCorrectionToneWhites = null;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = null;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = null;
        this.basicCorrectionToneHdrWhite = null;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = null;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = null;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = null;
        this.basicCorrectionToneHdrWhite = null;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = null;
        this.basicCorrectionToneHdrWhite = null;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = null;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = null;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = null;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = creativeLook;
        this.creativeLookFile = null;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = null;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = null;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = null;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = null;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = null;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = null;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = null;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = null;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = null;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = null;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = null;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = null;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = null;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = null;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = null;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = null;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = null;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = null;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = null;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = null;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = null;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = null;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = null;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = null;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = null;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = null;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = null;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = null;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = null;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = null;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = null;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = null;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = null;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = null;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = null;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = null;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = null;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = null;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = null;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask, Double hslSecondaryRefineDenoise) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = null;
        this.hslSecondaryRefineDenoise = hslSecondaryRefineDenoise;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask, Double hslSecondaryRefineDenoise, Double hslSecondaryRefineBlur) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = null;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = hslSecondaryRefineBlur;
        this.hslSecondaryRefineDenoise = hslSecondaryRefineDenoise;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask, Double hslSecondaryRefineDenoise, Double hslSecondaryRefineBlur, Color4 hslSecondaryCorrectionCorrectionWheel) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = hslSecondaryCorrectionCorrectionWheel;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = null;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = hslSecondaryRefineBlur;
        this.hslSecondaryRefineDenoise = hslSecondaryRefineDenoise;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask, Double hslSecondaryRefineDenoise, Double hslSecondaryRefineBlur, Color4 hslSecondaryCorrectionCorrectionWheel, Double hslSecondaryCorrectionTemperature) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = hslSecondaryCorrectionCorrectionWheel;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = hslSecondaryCorrectionTemperature;
        this.hslSecondaryCorrectionTint = null;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = hslSecondaryRefineBlur;
        this.hslSecondaryRefineDenoise = hslSecondaryRefineDenoise;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask, Double hslSecondaryRefineDenoise, Double hslSecondaryRefineBlur, Color4 hslSecondaryCorrectionCorrectionWheel, Double hslSecondaryCorrectionTemperature, Double hslSecondaryCorrectionTint) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = null;
        this.hslSecondaryCorrectionCorrectionWheel = hslSecondaryCorrectionCorrectionWheel;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = hslSecondaryCorrectionTemperature;
        this.hslSecondaryCorrectionTint = hslSecondaryCorrectionTint;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = hslSecondaryRefineBlur;
        this.hslSecondaryRefineDenoise = hslSecondaryRefineDenoise;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask, Double hslSecondaryRefineDenoise, Double hslSecondaryRefineBlur, Color4 hslSecondaryCorrectionCorrectionWheel, Double hslSecondaryCorrectionTemperature, Double hslSecondaryCorrectionTint, Double hslSecondaryCorrectionContrast) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = hslSecondaryCorrectionContrast;
        this.hslSecondaryCorrectionCorrectionWheel = hslSecondaryCorrectionCorrectionWheel;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = null;
        this.hslSecondaryCorrectionTemperature = hslSecondaryCorrectionTemperature;
        this.hslSecondaryCorrectionTint = hslSecondaryCorrectionTint;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = hslSecondaryRefineBlur;
        this.hslSecondaryRefineDenoise = hslSecondaryRefineDenoise;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask, Double hslSecondaryRefineDenoise, Double hslSecondaryRefineBlur, Color4 hslSecondaryCorrectionCorrectionWheel, Double hslSecondaryCorrectionTemperature, Double hslSecondaryCorrectionTint, Double hslSecondaryCorrectionContrast, Double hslSecondaryCorrectionSharpen) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = hslSecondaryCorrectionContrast;
        this.hslSecondaryCorrectionCorrectionWheel = hslSecondaryCorrectionCorrectionWheel;
        this.hslSecondaryCorrectionSaturation = null;
        this.hslSecondaryCorrectionSharpen = hslSecondaryCorrectionSharpen;
        this.hslSecondaryCorrectionTemperature = hslSecondaryCorrectionTemperature;
        this.hslSecondaryCorrectionTint = hslSecondaryCorrectionTint;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = hslSecondaryRefineBlur;
        this.hslSecondaryRefineDenoise = hslSecondaryRefineDenoise;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask, Double hslSecondaryRefineDenoise, Double hslSecondaryRefineBlur, Color4 hslSecondaryCorrectionCorrectionWheel, Double hslSecondaryCorrectionTemperature, Double hslSecondaryCorrectionTint, Double hslSecondaryCorrectionContrast, Double hslSecondaryCorrectionSharpen, Double hslSecondaryCorrectionSaturation) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = hslSecondaryCorrectionContrast;
        this.hslSecondaryCorrectionCorrectionWheel = hslSecondaryCorrectionCorrectionWheel;
        this.hslSecondaryCorrectionSaturation = hslSecondaryCorrectionSaturation;
        this.hslSecondaryCorrectionSharpen = hslSecondaryCorrectionSharpen;
        this.hslSecondaryCorrectionTemperature = hslSecondaryCorrectionTemperature;
        this.hslSecondaryCorrectionTint = hslSecondaryCorrectionTint;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = hslSecondaryRefineBlur;
        this.hslSecondaryRefineDenoise = hslSecondaryRefineDenoise;
        this.vignetteVignetteAmount = null;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask, Double hslSecondaryRefineDenoise, Double hslSecondaryRefineBlur, Color4 hslSecondaryCorrectionCorrectionWheel, Double hslSecondaryCorrectionTemperature, Double hslSecondaryCorrectionTint, Double hslSecondaryCorrectionContrast, Double hslSecondaryCorrectionSharpen, Double hslSecondaryCorrectionSaturation, Double vignetteVignetteAmount) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = hslSecondaryCorrectionContrast;
        this.hslSecondaryCorrectionCorrectionWheel = hslSecondaryCorrectionCorrectionWheel;
        this.hslSecondaryCorrectionSaturation = hslSecondaryCorrectionSaturation;
        this.hslSecondaryCorrectionSharpen = hslSecondaryCorrectionSharpen;
        this.hslSecondaryCorrectionTemperature = hslSecondaryCorrectionTemperature;
        this.hslSecondaryCorrectionTint = hslSecondaryCorrectionTint;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = hslSecondaryRefineBlur;
        this.hslSecondaryRefineDenoise = hslSecondaryRefineDenoise;
        this.vignetteVignetteAmount = vignetteVignetteAmount;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = null;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask, Double hslSecondaryRefineDenoise, Double hslSecondaryRefineBlur, Color4 hslSecondaryCorrectionCorrectionWheel, Double hslSecondaryCorrectionTemperature, Double hslSecondaryCorrectionTint, Double hslSecondaryCorrectionContrast, Double hslSecondaryCorrectionSharpen, Double hslSecondaryCorrectionSaturation, Double vignetteVignetteAmount, Double vignetteVignetteMidpoint) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = hslSecondaryCorrectionContrast;
        this.hslSecondaryCorrectionCorrectionWheel = hslSecondaryCorrectionCorrectionWheel;
        this.hslSecondaryCorrectionSaturation = hslSecondaryCorrectionSaturation;
        this.hslSecondaryCorrectionSharpen = hslSecondaryCorrectionSharpen;
        this.hslSecondaryCorrectionTemperature = hslSecondaryCorrectionTemperature;
        this.hslSecondaryCorrectionTint = hslSecondaryCorrectionTint;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = hslSecondaryRefineBlur;
        this.hslSecondaryRefineDenoise = hslSecondaryRefineDenoise;
        this.vignetteVignetteAmount = vignetteVignetteAmount;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = vignetteVignetteMidpoint;
        this.vignetteVignetteRoundness = null;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask, Double hslSecondaryRefineDenoise, Double hslSecondaryRefineBlur, Color4 hslSecondaryCorrectionCorrectionWheel, Double hslSecondaryCorrectionTemperature, Double hslSecondaryCorrectionTint, Double hslSecondaryCorrectionContrast, Double hslSecondaryCorrectionSharpen, Double hslSecondaryCorrectionSaturation, Double vignetteVignetteAmount, Double vignetteVignetteMidpoint, Double vignetteVignetteRoundness) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = hslSecondaryCorrectionContrast;
        this.hslSecondaryCorrectionCorrectionWheel = hslSecondaryCorrectionCorrectionWheel;
        this.hslSecondaryCorrectionSaturation = hslSecondaryCorrectionSaturation;
        this.hslSecondaryCorrectionSharpen = hslSecondaryCorrectionSharpen;
        this.hslSecondaryCorrectionTemperature = hslSecondaryCorrectionTemperature;
        this.hslSecondaryCorrectionTint = hslSecondaryCorrectionTint;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = hslSecondaryRefineBlur;
        this.hslSecondaryRefineDenoise = hslSecondaryRefineDenoise;
        this.vignetteVignetteAmount = vignetteVignetteAmount;
        this.vignetteVignetteFeather = null;
        this.vignetteVignetteMidpoint = vignetteVignetteMidpoint;
        this.vignetteVignetteRoundness = vignetteVignetteRoundness;
    }

    /**
     * Creates options for `CreateColorGradingOptions` with positional values.
     */
    public CreateColorGradingOptions(Boolean highDynamicRange, Long basicCorrectionInputLut, String basicCorrectionInputLutFile, Double basicCorrectionWhiteBalanceTemperature, Double basicCorrectionWhiteBalanceTint, Double basicCorrectionToneExposure, Double basicCorrectionToneContrast, Double basicCorrectionToneHighlights, Double basicCorrectionToneShadows, Double basicCorrectionToneWhites, Double basicCorrectionToneBlacks, Double basicCorrectionToneHdrWhite, Double basicCorrectionToneHdrSpecular, Double basicCorrectionSaturation, Long creativeLook, String creativeLookFile, Double creativeLookIntensity, Double creativeAdjustmentsFadedFilm, Double creativeAdjustmentsSharpen, Double creativeAdjustmentsVibrance, Double creativeAdjustmentsCreativeSaturation, Color4 creativeAdjustmentsShadowTint, Color4 creativeAdjustmentsHighlightTint, Double creativeAdjustmentsTintBalance, Double curvesCurveMasterShadows, Double curvesCurveMasterMidtones, Double curvesCurveMasterHighlights, Double curvesCurveRedShadows, Double curvesCurveRedMidtones, Double curvesCurveRedHighlights, Double curvesCurveGreenShadows, Double curvesCurveGreenMidtones, Double curvesCurveGreenHighlights, Double curvesCurveBlueShadows, Double curvesCurveBlueMidtones, Double curvesCurveBlueHighlights, Color4 colorWheelsShadowsWheel, Color4 colorWheelsMidtonesWheel, Color4 colorWheelsHighlightsWheel, Boolean hslSecondaryKeyHueEnabled, Double hslSecondaryKeyHueCenter, Double hslSecondaryKeyHueRange, Double hslSecondaryKeyHueSoftness, Boolean hslSecondaryKeySaturationEnabled, Double hslSecondaryKeySaturationLow, Double hslSecondaryKeySaturationHigh, Double hslSecondaryKeySaturationSoftness, Boolean hslSecondaryKeyLightnessEnabled, Double hslSecondaryKeyLightnessLow, Double hslSecondaryKeyLightnessHigh, Double hslSecondaryKeyLightnessSoftness, Boolean hslSecondaryKeyShowMask, Long hslSecondaryKeyMaskStyle, Boolean hslSecondaryKeyInvertMask, Double hslSecondaryRefineDenoise, Double hslSecondaryRefineBlur, Color4 hslSecondaryCorrectionCorrectionWheel, Double hslSecondaryCorrectionTemperature, Double hslSecondaryCorrectionTint, Double hslSecondaryCorrectionContrast, Double hslSecondaryCorrectionSharpen, Double hslSecondaryCorrectionSaturation, Double vignetteVignetteAmount, Double vignetteVignetteMidpoint, Double vignetteVignetteRoundness, Double vignetteVignetteFeather) {
        this.basicCorrectionInputLut = basicCorrectionInputLut;
        this.basicCorrectionInputLutFile = basicCorrectionInputLutFile;
        this.basicCorrectionSaturation = basicCorrectionSaturation;
        this.basicCorrectionToneBlacks = basicCorrectionToneBlacks;
        this.basicCorrectionToneContrast = basicCorrectionToneContrast;
        this.basicCorrectionToneExposure = basicCorrectionToneExposure;
        this.basicCorrectionToneHdrSpecular = basicCorrectionToneHdrSpecular;
        this.basicCorrectionToneHdrWhite = basicCorrectionToneHdrWhite;
        this.basicCorrectionToneHighlights = basicCorrectionToneHighlights;
        this.basicCorrectionToneShadows = basicCorrectionToneShadows;
        this.basicCorrectionToneWhites = basicCorrectionToneWhites;
        this.basicCorrectionWhiteBalanceTemperature = basicCorrectionWhiteBalanceTemperature;
        this.basicCorrectionWhiteBalanceTint = basicCorrectionWhiteBalanceTint;
        this.colorWheelsHighlightsWheel = colorWheelsHighlightsWheel;
        this.colorWheelsMidtonesWheel = colorWheelsMidtonesWheel;
        this.colorWheelsShadowsWheel = colorWheelsShadowsWheel;
        this.creativeAdjustmentsCreativeSaturation = creativeAdjustmentsCreativeSaturation;
        this.creativeAdjustmentsFadedFilm = creativeAdjustmentsFadedFilm;
        this.creativeAdjustmentsHighlightTint = creativeAdjustmentsHighlightTint;
        this.creativeAdjustmentsShadowTint = creativeAdjustmentsShadowTint;
        this.creativeAdjustmentsSharpen = creativeAdjustmentsSharpen;
        this.creativeAdjustmentsTintBalance = creativeAdjustmentsTintBalance;
        this.creativeAdjustmentsVibrance = creativeAdjustmentsVibrance;
        this.creativeLook = creativeLook;
        this.creativeLookFile = creativeLookFile;
        this.creativeLookIntensity = creativeLookIntensity;
        this.curvesCurveBlueHighlights = curvesCurveBlueHighlights;
        this.curvesCurveBlueMidtones = curvesCurveBlueMidtones;
        this.curvesCurveBlueShadows = curvesCurveBlueShadows;
        this.curvesCurveGreenHighlights = curvesCurveGreenHighlights;
        this.curvesCurveGreenMidtones = curvesCurveGreenMidtones;
        this.curvesCurveGreenShadows = curvesCurveGreenShadows;
        this.curvesCurveMasterHighlights = curvesCurveMasterHighlights;
        this.curvesCurveMasterMidtones = curvesCurveMasterMidtones;
        this.curvesCurveMasterShadows = curvesCurveMasterShadows;
        this.curvesCurveRedHighlights = curvesCurveRedHighlights;
        this.curvesCurveRedMidtones = curvesCurveRedMidtones;
        this.curvesCurveRedShadows = curvesCurveRedShadows;
        this.highDynamicRange = highDynamicRange;
        this.hslSecondaryCorrectionContrast = hslSecondaryCorrectionContrast;
        this.hslSecondaryCorrectionCorrectionWheel = hslSecondaryCorrectionCorrectionWheel;
        this.hslSecondaryCorrectionSaturation = hslSecondaryCorrectionSaturation;
        this.hslSecondaryCorrectionSharpen = hslSecondaryCorrectionSharpen;
        this.hslSecondaryCorrectionTemperature = hslSecondaryCorrectionTemperature;
        this.hslSecondaryCorrectionTint = hslSecondaryCorrectionTint;
        this.hslSecondaryKeyHueCenter = hslSecondaryKeyHueCenter;
        this.hslSecondaryKeyHueEnabled = hslSecondaryKeyHueEnabled;
        this.hslSecondaryKeyHueRange = hslSecondaryKeyHueRange;
        this.hslSecondaryKeyHueSoftness = hslSecondaryKeyHueSoftness;
        this.hslSecondaryKeyInvertMask = hslSecondaryKeyInvertMask;
        this.hslSecondaryKeyLightnessEnabled = hslSecondaryKeyLightnessEnabled;
        this.hslSecondaryKeyLightnessHigh = hslSecondaryKeyLightnessHigh;
        this.hslSecondaryKeyLightnessLow = hslSecondaryKeyLightnessLow;
        this.hslSecondaryKeyLightnessSoftness = hslSecondaryKeyLightnessSoftness;
        this.hslSecondaryKeyMaskStyle = hslSecondaryKeyMaskStyle;
        this.hslSecondaryKeySaturationEnabled = hslSecondaryKeySaturationEnabled;
        this.hslSecondaryKeySaturationHigh = hslSecondaryKeySaturationHigh;
        this.hslSecondaryKeySaturationLow = hslSecondaryKeySaturationLow;
        this.hslSecondaryKeySaturationSoftness = hslSecondaryKeySaturationSoftness;
        this.hslSecondaryKeyShowMask = hslSecondaryKeyShowMask;
        this.hslSecondaryRefineBlur = hslSecondaryRefineBlur;
        this.hslSecondaryRefineDenoise = hslSecondaryRefineDenoise;
        this.vignetteVignetteAmount = vignetteVignetteAmount;
        this.vignetteVignetteFeather = vignetteVignetteFeather;
        this.vignetteVignetteMidpoint = vignetteVignetteMidpoint;
        this.vignetteVignetteRoundness = vignetteVignetteRoundness;
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link CreateColorGradingOptions}.
     */
    public static final class Builder {
        private Long basicCorrectionInputLut;
        private String basicCorrectionInputLutFile;
        private Double basicCorrectionSaturation;
        private Double basicCorrectionToneBlacks;
        private Double basicCorrectionToneContrast;
        private Double basicCorrectionToneExposure;
        private Double basicCorrectionToneHdrSpecular;
        private Double basicCorrectionToneHdrWhite;
        private Double basicCorrectionToneHighlights;
        private Double basicCorrectionToneShadows;
        private Double basicCorrectionToneWhites;
        private Double basicCorrectionWhiteBalanceTemperature;
        private Double basicCorrectionWhiteBalanceTint;
        private Color4 colorWheelsHighlightsWheel;
        private Color4 colorWheelsMidtonesWheel;
        private Color4 colorWheelsShadowsWheel;
        private Double creativeAdjustmentsCreativeSaturation;
        private Double creativeAdjustmentsFadedFilm;
        private Color4 creativeAdjustmentsHighlightTint;
        private Color4 creativeAdjustmentsShadowTint;
        private Double creativeAdjustmentsSharpen;
        private Double creativeAdjustmentsTintBalance;
        private Double creativeAdjustmentsVibrance;
        private Long creativeLook;
        private String creativeLookFile;
        private Double creativeLookIntensity;
        private Double curvesCurveBlueHighlights;
        private Double curvesCurveBlueMidtones;
        private Double curvesCurveBlueShadows;
        private Double curvesCurveGreenHighlights;
        private Double curvesCurveGreenMidtones;
        private Double curvesCurveGreenShadows;
        private Double curvesCurveMasterHighlights;
        private Double curvesCurveMasterMidtones;
        private Double curvesCurveMasterShadows;
        private Double curvesCurveRedHighlights;
        private Double curvesCurveRedMidtones;
        private Double curvesCurveRedShadows;
        private Boolean highDynamicRange;
        private Double hslSecondaryCorrectionContrast;
        private Color4 hslSecondaryCorrectionCorrectionWheel;
        private Double hslSecondaryCorrectionSaturation;
        private Double hslSecondaryCorrectionSharpen;
        private Double hslSecondaryCorrectionTemperature;
        private Double hslSecondaryCorrectionTint;
        private Double hslSecondaryKeyHueCenter;
        private Boolean hslSecondaryKeyHueEnabled;
        private Double hslSecondaryKeyHueRange;
        private Double hslSecondaryKeyHueSoftness;
        private Boolean hslSecondaryKeyInvertMask;
        private Boolean hslSecondaryKeyLightnessEnabled;
        private Double hslSecondaryKeyLightnessHigh;
        private Double hslSecondaryKeyLightnessLow;
        private Double hslSecondaryKeyLightnessSoftness;
        private Long hslSecondaryKeyMaskStyle;
        private Boolean hslSecondaryKeySaturationEnabled;
        private Double hslSecondaryKeySaturationHigh;
        private Double hslSecondaryKeySaturationLow;
        private Double hslSecondaryKeySaturationSoftness;
        private Boolean hslSecondaryKeyShowMask;
        private Double hslSecondaryRefineBlur;
        private Double hslSecondaryRefineDenoise;
        private Double vignetteVignetteAmount;
        private Double vignetteVignetteFeather;
        private Double vignetteVignetteMidpoint;
        private Double vignetteVignetteRoundness;

        /**
         * Input LUT (0: None, 1: Custom).
         */
        public Builder basicCorrectionInputLut(Long value) {
            this.basicCorrectionInputLut = value;
            return this;
        }

        /**
         * Input LUT File.
         */
        public Builder basicCorrectionInputLutFile(String value) {
            this.basicCorrectionInputLutFile = value;
            return this;
        }

        /**
         * Saturation [range 0..300].
         */
        public Builder basicCorrectionSaturation(Double value) {
            this.basicCorrectionSaturation = value;
            return this;
        }

        /**
         * Blacks [range -150..150].
         */
        public Builder basicCorrectionToneBlacks(Double value) {
            this.basicCorrectionToneBlacks = value;
            return this;
        }

        /**
         * Contrast [range -150..150].
         */
        public Builder basicCorrectionToneContrast(Double value) {
            this.basicCorrectionToneContrast = value;
            return this;
        }

        /**
         * Exposure [range -7..7].
         */
        public Builder basicCorrectionToneExposure(Double value) {
            this.basicCorrectionToneExposure = value;
            return this;
        }

        /**
         * HDR Specular [range -150..150].
         */
        public Builder basicCorrectionToneHdrSpecular(Double value) {
            this.basicCorrectionToneHdrSpecular = value;
            return this;
        }

        /**
         * HDR White [range 100..10000].
         */
        public Builder basicCorrectionToneHdrWhite(Double value) {
            this.basicCorrectionToneHdrWhite = value;
            return this;
        }

        /**
         * Highlights [range -150..150].
         */
        public Builder basicCorrectionToneHighlights(Double value) {
            this.basicCorrectionToneHighlights = value;
            return this;
        }

        /**
         * Shadows [range -150..150].
         */
        public Builder basicCorrectionToneShadows(Double value) {
            this.basicCorrectionToneShadows = value;
            return this;
        }

        /**
         * Whites [range -150..150].
         */
        public Builder basicCorrectionToneWhites(Double value) {
            this.basicCorrectionToneWhites = value;
            return this;
        }

        /**
         * Temperature [range -300..300].
         */
        public Builder basicCorrectionWhiteBalanceTemperature(Double value) {
            this.basicCorrectionWhiteBalanceTemperature = value;
            return this;
        }

        /**
         * Tint [range -300..300].
         */
        public Builder basicCorrectionWhiteBalanceTint(Double value) {
            this.basicCorrectionWhiteBalanceTint = value;
            return this;
        }

        /**
         * Highlights.
         */
        public Builder colorWheelsHighlightsWheel(Color4 value) {
            this.colorWheelsHighlightsWheel = value;
            return this;
        }

        /**
         * Midtones.
         */
        public Builder colorWheelsMidtonesWheel(Color4 value) {
            this.colorWheelsMidtonesWheel = value;
            return this;
        }

        /**
         * Shadows.
         */
        public Builder colorWheelsShadowsWheel(Color4 value) {
            this.colorWheelsShadowsWheel = value;
            return this;
        }

        /**
         * Saturation [range 0..300].
         */
        public Builder creativeAdjustmentsCreativeSaturation(Double value) {
            this.creativeAdjustmentsCreativeSaturation = value;
            return this;
        }

        /**
         * Faded Film [range 0..150].
         */
        public Builder creativeAdjustmentsFadedFilm(Double value) {
            this.creativeAdjustmentsFadedFilm = value;
            return this;
        }

        /**
         * Highlight Tint.
         */
        public Builder creativeAdjustmentsHighlightTint(Color4 value) {
            this.creativeAdjustmentsHighlightTint = value;
            return this;
        }

        /**
         * Shadow Tint.
         */
        public Builder creativeAdjustmentsShadowTint(Color4 value) {
            this.creativeAdjustmentsShadowTint = value;
            return this;
        }

        /**
         * Sharpen [range -100..100].
         */
        public Builder creativeAdjustmentsSharpen(Double value) {
            this.creativeAdjustmentsSharpen = value;
            return this;
        }

        /**
         * Tint Balance [range -150..150].
         */
        public Builder creativeAdjustmentsTintBalance(Double value) {
            this.creativeAdjustmentsTintBalance = value;
            return this;
        }

        /**
         * Vibrance [range -100..100].
         */
        public Builder creativeAdjustmentsVibrance(Double value) {
            this.creativeAdjustmentsVibrance = value;
            return this;
        }

        /**
         * Look (0: None, 1: Custom, 2: EC Warm Film, 3: EC Cool Night, 4: EC Bleach Bypass, 5: EC Teal & Orange, 6: EC Faded Matte, 7: EC Monochrome).
         */
        public Builder creativeLook(Long value) {
            this.creativeLook = value;
            return this;
        }

        /**
         * Look File.
         */
        public Builder creativeLookFile(String value) {
            this.creativeLookFile = value;
            return this;
        }

        /**
         * Intensity [range 0..200].
         */
        public Builder creativeLookIntensity(Double value) {
            this.creativeLookIntensity = value;
            return this;
        }

        /**
         * Blue Curve Highlights [range -100..100].
         */
        public Builder curvesCurveBlueHighlights(Double value) {
            this.curvesCurveBlueHighlights = value;
            return this;
        }

        /**
         * Blue Curve Midtones [range -100..100].
         */
        public Builder curvesCurveBlueMidtones(Double value) {
            this.curvesCurveBlueMidtones = value;
            return this;
        }

        /**
         * Blue Curve Shadows [range -100..100].
         */
        public Builder curvesCurveBlueShadows(Double value) {
            this.curvesCurveBlueShadows = value;
            return this;
        }

        /**
         * Green Curve Highlights [range -100..100].
         */
        public Builder curvesCurveGreenHighlights(Double value) {
            this.curvesCurveGreenHighlights = value;
            return this;
        }

        /**
         * Green Curve Midtones [range -100..100].
         */
        public Builder curvesCurveGreenMidtones(Double value) {
            this.curvesCurveGreenMidtones = value;
            return this;
        }

        /**
         * Green Curve Shadows [range -100..100].
         */
        public Builder curvesCurveGreenShadows(Double value) {
            this.curvesCurveGreenShadows = value;
            return this;
        }

        /**
         * RGB Curve Highlights [range -100..100].
         */
        public Builder curvesCurveMasterHighlights(Double value) {
            this.curvesCurveMasterHighlights = value;
            return this;
        }

        /**
         * RGB Curve Midtones [range -100..100].
         */
        public Builder curvesCurveMasterMidtones(Double value) {
            this.curvesCurveMasterMidtones = value;
            return this;
        }

        /**
         * RGB Curve Shadows [range -100..100].
         */
        public Builder curvesCurveMasterShadows(Double value) {
            this.curvesCurveMasterShadows = value;
            return this;
        }

        /**
         * Red Curve Highlights [range -100..100].
         */
        public Builder curvesCurveRedHighlights(Double value) {
            this.curvesCurveRedHighlights = value;
            return this;
        }

        /**
         * Red Curve Midtones [range -100..100].
         */
        public Builder curvesCurveRedMidtones(Double value) {
            this.curvesCurveRedMidtones = value;
            return this;
        }

        /**
         * Red Curve Shadows [range -100..100].
         */
        public Builder curvesCurveRedShadows(Double value) {
            this.curvesCurveRedShadows = value;
            return this;
        }

        /**
         * High Dynamic Range.
         */
        public Builder highDynamicRange(Boolean value) {
            this.highDynamicRange = value;
            return this;
        }

        /**
         * Contrast [range -150..150].
         */
        public Builder hslSecondaryCorrectionContrast(Double value) {
            this.hslSecondaryCorrectionContrast = value;
            return this;
        }

        /**
         * Correction.
         */
        public Builder hslSecondaryCorrectionCorrectionWheel(Color4 value) {
            this.hslSecondaryCorrectionCorrectionWheel = value;
            return this;
        }

        /**
         * Saturation [range 0..300].
         */
        public Builder hslSecondaryCorrectionSaturation(Double value) {
            this.hslSecondaryCorrectionSaturation = value;
            return this;
        }

        /**
         * Sharpen [range -100..100].
         */
        public Builder hslSecondaryCorrectionSharpen(Double value) {
            this.hslSecondaryCorrectionSharpen = value;
            return this;
        }

        /**
         * Temperature [range -300..300].
         */
        public Builder hslSecondaryCorrectionTemperature(Double value) {
            this.hslSecondaryCorrectionTemperature = value;
            return this;
        }

        /**
         * Tint [range -300..300].
         */
        public Builder hslSecondaryCorrectionTint(Double value) {
            this.hslSecondaryCorrectionTint = value;
            return this;
        }

        /**
         * Hue Center.
         */
        public Builder hslSecondaryKeyHueCenter(Double value) {
            this.hslSecondaryKeyHueCenter = value;
            return this;
        }

        /**
         * H.
         */
        public Builder hslSecondaryKeyHueEnabled(Boolean value) {
            this.hslSecondaryKeyHueEnabled = value;
            return this;
        }

        /**
         * Hue Range [range 0..180].
         */
        public Builder hslSecondaryKeyHueRange(Double value) {
            this.hslSecondaryKeyHueRange = value;
            return this;
        }

        /**
         * Hue Softness [range 0..180].
         */
        public Builder hslSecondaryKeyHueSoftness(Double value) {
            this.hslSecondaryKeyHueSoftness = value;
            return this;
        }

        /**
         * Invert Mask.
         */
        public Builder hslSecondaryKeyInvertMask(Boolean value) {
            this.hslSecondaryKeyInvertMask = value;
            return this;
        }

        /**
         * L.
         */
        public Builder hslSecondaryKeyLightnessEnabled(Boolean value) {
            this.hslSecondaryKeyLightnessEnabled = value;
            return this;
        }

        /**
         * Lightness High [range 0..100].
         */
        public Builder hslSecondaryKeyLightnessHigh(Double value) {
            this.hslSecondaryKeyLightnessHigh = value;
            return this;
        }

        /**
         * Lightness Low [range 0..100].
         */
        public Builder hslSecondaryKeyLightnessLow(Double value) {
            this.hslSecondaryKeyLightnessLow = value;
            return this;
        }

        /**
         * Lightness Softness [range 0..100].
         */
        public Builder hslSecondaryKeyLightnessSoftness(Double value) {
            this.hslSecondaryKeyLightnessSoftness = value;
            return this;
        }

        /**
         * Mask Style (0: Color/Gray, 1: Color/Black, 2: White/Black).
         */
        public Builder hslSecondaryKeyMaskStyle(Long value) {
            this.hslSecondaryKeyMaskStyle = value;
            return this;
        }

        /**
         * S.
         */
        public Builder hslSecondaryKeySaturationEnabled(Boolean value) {
            this.hslSecondaryKeySaturationEnabled = value;
            return this;
        }

        /**
         * Saturation High [range 0..100].
         */
        public Builder hslSecondaryKeySaturationHigh(Double value) {
            this.hslSecondaryKeySaturationHigh = value;
            return this;
        }

        /**
         * Saturation Low [range 0..100].
         */
        public Builder hslSecondaryKeySaturationLow(Double value) {
            this.hslSecondaryKeySaturationLow = value;
            return this;
        }

        /**
         * Saturation Softness [range 0..100].
         */
        public Builder hslSecondaryKeySaturationSoftness(Double value) {
            this.hslSecondaryKeySaturationSoftness = value;
            return this;
        }

        /**
         * Show Mask.
         */
        public Builder hslSecondaryKeyShowMask(Boolean value) {
            this.hslSecondaryKeyShowMask = value;
            return this;
        }

        /**
         * Blur [range 0..1000].
         */
        public Builder hslSecondaryRefineBlur(Double value) {
            this.hslSecondaryRefineBlur = value;
            return this;
        }

        /**
         * Denoise [range 0..100].
         */
        public Builder hslSecondaryRefineDenoise(Double value) {
            this.hslSecondaryRefineDenoise = value;
            return this;
        }

        /**
         * Amount [range -5..5].
         */
        public Builder vignetteVignetteAmount(Double value) {
            this.vignetteVignetteAmount = value;
            return this;
        }

        /**
         * Feather [range 0..100].
         */
        public Builder vignetteVignetteFeather(Double value) {
            this.vignetteVignetteFeather = value;
            return this;
        }

        /**
         * Midpoint [range 0..100].
         */
        public Builder vignetteVignetteMidpoint(Double value) {
            this.vignetteVignetteMidpoint = value;
            return this;
        }

        /**
         * Roundness [range -100..100].
         */
        public Builder vignetteVignetteRoundness(Double value) {
            this.vignetteVignetteRoundness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateColorGradingOptions build() {
            return new CreateColorGradingOptions(this);
        }
    }
}
