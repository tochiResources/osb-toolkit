package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.NoiseGrainEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CreateAddGrainRequest;
import moe.tochi.osbtk.model.CreateCurlNoiseRequest;
import moe.tochi.osbtk.model.CreateDustScratchesRequest;
import moe.tochi.osbtk.model.CreateFractalNoiseRequest;
import moe.tochi.osbtk.model.CreateMatchGrainRequest;
import moe.tochi.osbtk.model.CreateMedianLegacyRequest;
import moe.tochi.osbtk.model.CreateMedianRequest;
import moe.tochi.osbtk.model.CreateNoiseAlphaRequest;
import moe.tochi.osbtk.model.CreateNoiseHLSAutoRequest;
import moe.tochi.osbtk.model.CreateNoiseHLSRequest;
import moe.tochi.osbtk.model.CreateNoiseRequest;
import moe.tochi.osbtk.model.CreateRemoveGrainRequest;
import moe.tochi.osbtk.model.CreateTurbulentNoiseRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateAddGrainOptions;
import moe.tochi.osbtk.client.CreateCurlNoiseOptions;
import moe.tochi.osbtk.client.CreateDustScratchesOptions;
import moe.tochi.osbtk.client.CreateFractalNoiseOptions;
import moe.tochi.osbtk.client.CreateMatchGrainOptions;
import moe.tochi.osbtk.client.CreateMedianLegacyOptions;
import moe.tochi.osbtk.client.CreateMedianOptions;
import moe.tochi.osbtk.client.CreateNoiseAlphaOptions;
import moe.tochi.osbtk.client.CreateNoiseHLSAutoOptions;
import moe.tochi.osbtk.client.CreateNoiseHLSOptions;
import moe.tochi.osbtk.client.CreateNoiseOptions;
import moe.tochi.osbtk.client.CreateRemoveGrainOptions;
import moe.tochi.osbtk.client.CreateTurbulentNoiseOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `NoiseGrainEffects` base client.
 */
public abstract class NoiseGrainEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `Add Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param viewingMode Viewing Mode (0: Preview, 1: Blending Matte, 2: Final Output).
     * @param preset Preset (0: None, 1: Fine 35mm, 2: Coarse 16mm, 3: Vintage 8mm, 4: Video Noise, 5: Monochrome High Speed).
     * @param previewRegionCenter Center.
     * @param previewRegionWidth Width [range 1..10000].
     * @param previewRegionHeight Height [range 1..10000].
     * @param previewRegionShowBox Show Box.
     * @param previewRegionBoxColor Box Color.
     * @param tweakingIntensity Intensity [range 0..100].
     * @param tweakingSize Size [range 0.05..100].
     * @param tweakingSoftness Softness [range 0..100].
     * @param tweakingAspectRatio Aspect Ratio [range 0.05..20].
     * @param tweakingChannelIntensitiesRedIntensity Red Intensity [range 0..10].
     * @param tweakingChannelIntensitiesGreenIntensity Green Intensity [range 0..10].
     * @param tweakingChannelIntensitiesBlueIntensity Blue Intensity [range 0..10].
     * @param tweakingChannelSizeRedSize Red Size [range 0..10].
     * @param tweakingChannelSizeGreenSize Green Size [range 0..10].
     * @param tweakingChannelSizeBlueSize Blue Size [range 0..10].
     * @param colorMonochromatic Monochromatic.
     * @param colorSaturation Saturation [range 0..10].
     * @param colorTintAmount Tint Amount [range 0..1].
     * @param colorTintColor Tint Color.
     * @param colorRedBalance Red Balance [range 0..10].
     * @param colorGreenBalance Green Balance [range 0..10].
     * @param colorBlueBalance Blue Balance [range 0..10].
     * @param applicationBlendingMode Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).
     * @param applicationShadows Shadows [range 0..10].
     * @param applicationMidtones Midtones [range 0..10].
     * @param applicationHighlights Highlights [range 0..10].
     * @param applicationMidpoint Midpoint [range 0..1].
     * @param applicationChannelBalanceRedShadows Red Shadows [range 0..10].
     * @param applicationChannelBalanceRedMidtones Red Midtones [range 0..10].
     * @param applicationChannelBalanceRedHighlights Red Highlights [range 0..10].
     * @param applicationChannelBalanceGreenShadows Green Shadows [range 0..10].
     * @param applicationChannelBalanceGreenMidtones Green Midtones [range 0..10].
     * @param applicationChannelBalanceGreenHighlights Green Highlights [range 0..10].
     * @param applicationChannelBalanceBlueShadows Blue Shadows [range 0..10].
     * @param applicationChannelBalanceBlueMidtones Blue Midtones [range 0..10].
     * @param applicationChannelBalanceBlueHighlights Blue Highlights [range 0..10].
     * @param animationAnimationSpeed Animation Speed [range 0..100].
     * @param animationAnimateSmoothly Animate Smoothly.
     * @param animationRandomSeed Random Seed [range 0..100000].
     * @param blendWithOriginalAmount Amount [range 0..100].
     * @param blendWithOriginalCombineMatchAndMaskUsing Combine Match and Mask Using (0: Add, 1: Multiply).
     * @param blendWithOriginalBlurMatte Blur Matte [range 0..1000].
     * @param blendWithOriginalColorMatchingMatchColorUsing Match Color Using (0: RGB, 1: Hue, 2: Chroma).
     * @param blendWithOriginalColorMatchingMatchingColor Matching Color.
     * @param blendWithOriginalColorMatchingMatchingTolerance Matching Tolerance [range 0..100].
     * @param blendWithOriginalColorMatchingMatchingSoftness Matching Softness [range 0..100].
     * @param blendWithOriginalColorMatchingInvertMatch Invert Match.
     * @param blendWithOriginalMaskingLayerMaskLayer Mask Layer.
     * @param blendWithOriginalMaskingLayerMaskingMode Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
     * @param blendWithOriginalMaskingLayerIfMaskSizeDiffers If Mask Size Differs (0: Center, 1: Stretch to Fit).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAddGrain(Long viewingMode, Long preset, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch, Integer blendWithOriginalMaskingLayerMaskLayer, Long blendWithOriginalMaskingLayerMaskingMode, Long blendWithOriginalMaskingLayerIfMaskSizeDiffers) throws ApiException {
        return createAddGrain(CreateAddGrainOptions.builder().viewingMode(viewingMode).preset(preset).previewRegionCenter(previewRegionCenter).previewRegionWidth(previewRegionWidth).previewRegionHeight(previewRegionHeight).previewRegionShowBox(previewRegionShowBox).previewRegionBoxColor(previewRegionBoxColor).tweakingIntensity(tweakingIntensity).tweakingSize(tweakingSize).tweakingSoftness(tweakingSoftness).tweakingAspectRatio(tweakingAspectRatio).tweakingChannelIntensitiesRedIntensity(tweakingChannelIntensitiesRedIntensity).tweakingChannelIntensitiesGreenIntensity(tweakingChannelIntensitiesGreenIntensity).tweakingChannelIntensitiesBlueIntensity(tweakingChannelIntensitiesBlueIntensity).tweakingChannelSizeRedSize(tweakingChannelSizeRedSize).tweakingChannelSizeGreenSize(tweakingChannelSizeGreenSize).tweakingChannelSizeBlueSize(tweakingChannelSizeBlueSize).colorMonochromatic(colorMonochromatic).colorSaturation(colorSaturation).colorTintAmount(colorTintAmount).colorTintColor(colorTintColor).colorRedBalance(colorRedBalance).colorGreenBalance(colorGreenBalance).colorBlueBalance(colorBlueBalance).applicationBlendingMode(applicationBlendingMode).applicationShadows(applicationShadows).applicationMidtones(applicationMidtones).applicationHighlights(applicationHighlights).applicationMidpoint(applicationMidpoint).applicationChannelBalanceRedShadows(applicationChannelBalanceRedShadows).applicationChannelBalanceRedMidtones(applicationChannelBalanceRedMidtones).applicationChannelBalanceRedHighlights(applicationChannelBalanceRedHighlights).applicationChannelBalanceGreenShadows(applicationChannelBalanceGreenShadows).applicationChannelBalanceGreenMidtones(applicationChannelBalanceGreenMidtones).applicationChannelBalanceGreenHighlights(applicationChannelBalanceGreenHighlights).applicationChannelBalanceBlueShadows(applicationChannelBalanceBlueShadows).applicationChannelBalanceBlueMidtones(applicationChannelBalanceBlueMidtones).applicationChannelBalanceBlueHighlights(applicationChannelBalanceBlueHighlights).animationAnimationSpeed(animationAnimationSpeed).animationAnimateSmoothly(animationAnimateSmoothly).animationRandomSeed(animationRandomSeed).blendWithOriginalAmount(blendWithOriginalAmount).blendWithOriginalCombineMatchAndMaskUsing(blendWithOriginalCombineMatchAndMaskUsing).blendWithOriginalBlurMatte(blendWithOriginalBlurMatte).blendWithOriginalColorMatchingMatchColorUsing(blendWithOriginalColorMatchingMatchColorUsing).blendWithOriginalColorMatchingMatchingColor(blendWithOriginalColorMatchingMatchingColor).blendWithOriginalColorMatchingMatchingTolerance(blendWithOriginalColorMatchingMatchingTolerance).blendWithOriginalColorMatchingMatchingSoftness(blendWithOriginalColorMatchingMatchingSoftness).blendWithOriginalColorMatchingInvertMatch(blendWithOriginalColorMatchingInvertMatch).blendWithOriginalMaskingLayerMaskLayer(blendWithOriginalMaskingLayerMaskLayer).blendWithOriginalMaskingLayerMaskingMode(blendWithOriginalMaskingLayerMaskingMode).blendWithOriginalMaskingLayerIfMaskSizeDiffers(blendWithOriginalMaskingLayerIfMaskSizeDiffers).build());
    }

    /**
     * Create a configured `Add Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Add Grain` Noise & Grain effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAddGrain(CreateAddGrainOptions options) throws ApiException {
        return new NoiseGrainEffectsAPI(configuration()).createAddGrain(new CreateAddGrainRequest()
            .animationAnimateSmoothly(options.animationAnimateSmoothly)
            .animationAnimationSpeed(options.animationAnimationSpeed)
            .animationRandomSeed(options.animationRandomSeed)
            .applicationBlendingMode(options.applicationBlendingMode)
            .applicationChannelBalanceBlueHighlights(options.applicationChannelBalanceBlueHighlights)
            .applicationChannelBalanceBlueMidtones(options.applicationChannelBalanceBlueMidtones)
            .applicationChannelBalanceBlueShadows(options.applicationChannelBalanceBlueShadows)
            .applicationChannelBalanceGreenHighlights(options.applicationChannelBalanceGreenHighlights)
            .applicationChannelBalanceGreenMidtones(options.applicationChannelBalanceGreenMidtones)
            .applicationChannelBalanceGreenShadows(options.applicationChannelBalanceGreenShadows)
            .applicationChannelBalanceRedHighlights(options.applicationChannelBalanceRedHighlights)
            .applicationChannelBalanceRedMidtones(options.applicationChannelBalanceRedMidtones)
            .applicationChannelBalanceRedShadows(options.applicationChannelBalanceRedShadows)
            .applicationHighlights(options.applicationHighlights)
            .applicationMidpoint(options.applicationMidpoint)
            .applicationMidtones(options.applicationMidtones)
            .applicationShadows(options.applicationShadows)
            .blendWithOriginalAmount(options.blendWithOriginalAmount)
            .blendWithOriginalBlurMatte(options.blendWithOriginalBlurMatte)
            .blendWithOriginalColorMatchingInvertMatch(options.blendWithOriginalColorMatchingInvertMatch)
            .blendWithOriginalColorMatchingMatchColorUsing(options.blendWithOriginalColorMatchingMatchColorUsing)
            .blendWithOriginalColorMatchingMatchingColor(options.blendWithOriginalColorMatchingMatchingColor)
            .blendWithOriginalColorMatchingMatchingSoftness(options.blendWithOriginalColorMatchingMatchingSoftness)
            .blendWithOriginalColorMatchingMatchingTolerance(options.blendWithOriginalColorMatchingMatchingTolerance)
            .blendWithOriginalCombineMatchAndMaskUsing(options.blendWithOriginalCombineMatchAndMaskUsing)
            .blendWithOriginalMaskingLayerIfMaskSizeDiffers(options.blendWithOriginalMaskingLayerIfMaskSizeDiffers)
            .blendWithOriginalMaskingLayerMaskLayer(options.blendWithOriginalMaskingLayerMaskLayer)
            .blendWithOriginalMaskingLayerMaskingMode(options.blendWithOriginalMaskingLayerMaskingMode)
            .colorBlueBalance(options.colorBlueBalance)
            .colorGreenBalance(options.colorGreenBalance)
            .colorMonochromatic(options.colorMonochromatic)
            .colorRedBalance(options.colorRedBalance)
            .colorSaturation(options.colorSaturation)
            .colorTintAmount(options.colorTintAmount)
            .colorTintColor(options.colorTintColor)
            .preset(options.preset)
            .previewRegionBoxColor(options.previewRegionBoxColor)
            .previewRegionCenter(options.previewRegionCenter)
            .previewRegionHeight(options.previewRegionHeight)
            .previewRegionShowBox(options.previewRegionShowBox)
            .previewRegionWidth(options.previewRegionWidth)
            .tweakingAspectRatio(options.tweakingAspectRatio)
            .tweakingChannelIntensitiesBlueIntensity(options.tweakingChannelIntensitiesBlueIntensity)
            .tweakingChannelIntensitiesGreenIntensity(options.tweakingChannelIntensitiesGreenIntensity)
            .tweakingChannelIntensitiesRedIntensity(options.tweakingChannelIntensitiesRedIntensity)
            .tweakingChannelSizeBlueSize(options.tweakingChannelSizeBlueSize)
            .tweakingChannelSizeGreenSize(options.tweakingChannelSizeGreenSize)
            .tweakingChannelSizeRedSize(options.tweakingChannelSizeRedSize)
            .tweakingIntensity(options.tweakingIntensity)
            .tweakingSize(options.tweakingSize)
            .tweakingSoftness(options.tweakingSoftness)
            .viewingMode(options.viewingMode));
    }

    /**
     * Create a configured `Curl Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param view View (0: Final Output, 1: Flow Field).
     * @param displacementAmount Displacement Amount [range -1000..1000].
     * @param scale Scale [range 1..10000].
     * @param rotation Rotation.
     * @param offset Offset Turbulence.
     * @param complexity Complexity [range 1..20].
     * @param evolution Evolution.
     * @param steps Flow Steps [range 1..16].
     * @param edgeBehavior Edge Behavior (0: Clamp, 1: Wrap).
     * @param randomSeed Random Seed [range 0..100000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCurlNoise(Long view, Double displacementAmount, Double scale, Double rotation, Vector2 offset, Double complexity, Double evolution, Double steps, Long edgeBehavior, Double randomSeed) throws ApiException {
        return createCurlNoise(CreateCurlNoiseOptions.builder().view(view).displacementAmount(displacementAmount).scale(scale).rotation(rotation).offset(offset).complexity(complexity).evolution(evolution).steps(steps).edgeBehavior(edgeBehavior).randomSeed(randomSeed).build());
    }

    /**
     * Create a configured `Curl Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Curl Noise` Noise & Grain effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCurlNoise(CreateCurlNoiseOptions options) throws ApiException {
        return new NoiseGrainEffectsAPI(configuration()).createCurlNoise(new CreateCurlNoiseRequest()
            .complexity(options.complexity)
            .displacementAmount(options.displacementAmount)
            .edgeBehavior(options.edgeBehavior)
            .evolution(options.evolution)
            .offset(options.offset)
            .randomSeed(options.randomSeed)
            .rotation(options.rotation)
            .scale(options.scale)
            .steps(options.steps)
            .view(options.view));
    }

    /**
     * Create a configured `Dust & Scratches` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..255].
     * @param threshold Threshold [range 0..255].
     * @param operateOnAlpha Operate On Alpha Channel.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDustScratches(Double radius, Double threshold, Boolean operateOnAlpha) throws ApiException {
        return createDustScratches(CreateDustScratchesOptions.builder().radius(radius).threshold(threshold).operateOnAlpha(operateOnAlpha).build());
    }

    /**
     * Create a configured `Dust & Scratches` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Dust & Scratches` Noise & Grain effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDustScratches(CreateDustScratchesOptions options) throws ApiException {
        return new NoiseGrainEffectsAPI(configuration()).createDustScratches(new CreateDustScratchesRequest()
            .operateOnAlpha(options.operateOnAlpha)
            .radius(options.radius)
            .threshold(options.threshold));
    }

    /**
     * Create a configured `Fractal Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param fractalType Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).
     * @param noiseType Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).
     * @param invert Invert.
     * @param contrast Contrast [range 0..10000].
     * @param brightness Brightness [range -10000..10000].
     * @param overflow Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).
     * @param transformRotation Rotation.
     * @param transformUniformScaling Uniform Scaling.
     * @param transformScale Scale [range 1..10000].
     * @param transformScaleWidth Scale Width [range 1..10000].
     * @param transformScaleHeight Scale Height [range 1..10000].
     * @param transformOffset Offset Turbulence.
     * @param transformPerspectiveOffset Perspective Offset.
     * @param complexity Complexity [range 1..20].
     * @param subSettingsSubInfluence Sub Influence (%) [range 0..100].
     * @param subSettingsSubScaling Sub Scaling [range 10..10000].
     * @param subSettingsSubRotation Sub Rotation.
     * @param subSettingsSubOffset Sub Offset.
     * @param subSettingsCenterSubscale Center Subscale.
     * @param evolution Evolution.
     * @param evolutionOptionsCycleEvolution Cycle Evolution.
     * @param evolutionOptionsCycle Cycle (in Revolutions) [range 1..1000].
     * @param evolutionOptionsSeed Random Seed [range 0..100000].
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul).
     * @param blend Blend With Original [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFractalNoise(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double subSettingsSubRotation, Vector2 subSettingsSubOffset, Boolean subSettingsCenterSubscale, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsSeed, Double opacity, Long blendingMode, Double blend) throws ApiException {
        return createFractalNoise(CreateFractalNoiseOptions.builder().fractalType(fractalType).noiseType(noiseType).invert(invert).contrast(contrast).brightness(brightness).overflow(overflow).transformRotation(transformRotation).transformUniformScaling(transformUniformScaling).transformScale(transformScale).transformScaleWidth(transformScaleWidth).transformScaleHeight(transformScaleHeight).transformOffset(transformOffset).transformPerspectiveOffset(transformPerspectiveOffset).complexity(complexity).subSettingsSubInfluence(subSettingsSubInfluence).subSettingsSubScaling(subSettingsSubScaling).subSettingsSubRotation(subSettingsSubRotation).subSettingsSubOffset(subSettingsSubOffset).subSettingsCenterSubscale(subSettingsCenterSubscale).evolution(evolution).evolutionOptionsCycleEvolution(evolutionOptionsCycleEvolution).evolutionOptionsCycle(evolutionOptionsCycle).evolutionOptionsSeed(evolutionOptionsSeed).opacity(opacity).blendingMode(blendingMode).blend(blend).build());
    }

    /**
     * Create a configured `Fractal Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fractal Noise` Noise & Grain effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFractalNoise(CreateFractalNoiseOptions options) throws ApiException {
        return new NoiseGrainEffectsAPI(configuration()).createFractalNoise(new CreateFractalNoiseRequest()
            .blend(options.blend)
            .blendingMode(options.blendingMode)
            .brightness(options.brightness)
            .complexity(options.complexity)
            .contrast(options.contrast)
            .evolution(options.evolution)
            .evolutionOptionsCycle(options.evolutionOptionsCycle)
            .evolutionOptionsCycleEvolution(options.evolutionOptionsCycleEvolution)
            .evolutionOptionsSeed(options.evolutionOptionsSeed)
            .fractalType(options.fractalType)
            .invert(options.invert)
            .noiseType(options.noiseType)
            .opacity(options.opacity)
            .overflow(options.overflow)
            .subSettingsCenterSubscale(options.subSettingsCenterSubscale)
            .subSettingsSubInfluence(options.subSettingsSubInfluence)
            .subSettingsSubOffset(options.subSettingsSubOffset)
            .subSettingsSubRotation(options.subSettingsSubRotation)
            .subSettingsSubScaling(options.subSettingsSubScaling)
            .transformOffset(options.transformOffset)
            .transformPerspectiveOffset(options.transformPerspectiveOffset)
            .transformRotation(options.transformRotation)
            .transformScale(options.transformScale)
            .transformScaleHeight(options.transformScaleHeight)
            .transformScaleWidth(options.transformScaleWidth)
            .transformUniformScaling(options.transformUniformScaling));
    }

    /**
     * Create a configured `Match Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param viewingMode Viewing Mode (0: Preview, 1: Noise Samples, 2: Compensation Samples, 3: Blending Matte, 4: Final Output).
     * @param noiseSourceLayer Noise Source Layer.
     * @param previewRegionCenter Center.
     * @param previewRegionWidth Width [range 1..10000].
     * @param previewRegionHeight Height [range 1..10000].
     * @param previewRegionShowBox Show Box.
     * @param previewRegionBoxColor Box Color.
     * @param compensateForExistingNoise Compensate for Existing Noise [range 0..100].
     * @param tweakingIntensity Intensity [range 0..100].
     * @param tweakingSize Size [range 0.05..100].
     * @param tweakingSoftness Softness [range 0..100].
     * @param tweakingAspectRatio Aspect Ratio [range 0.05..20].
     * @param tweakingChannelIntensitiesRedIntensity Red Intensity [range 0..10].
     * @param tweakingChannelIntensitiesGreenIntensity Green Intensity [range 0..10].
     * @param tweakingChannelIntensitiesBlueIntensity Blue Intensity [range 0..10].
     * @param tweakingChannelSizeRedSize Red Size [range 0..10].
     * @param tweakingChannelSizeGreenSize Green Size [range 0..10].
     * @param tweakingChannelSizeBlueSize Blue Size [range 0..10].
     * @param colorMonochromatic Monochromatic.
     * @param colorSaturation Saturation [range 0..10].
     * @param colorTintAmount Tint Amount [range 0..1].
     * @param colorTintColor Tint Color.
     * @param colorRedBalance Red Balance [range 0..10].
     * @param colorGreenBalance Green Balance [range 0..10].
     * @param colorBlueBalance Blue Balance [range 0..10].
     * @param applicationBlendingMode Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).
     * @param applicationShadows Shadows [range 0..10].
     * @param applicationMidtones Midtones [range 0..10].
     * @param applicationHighlights Highlights [range 0..10].
     * @param applicationMidpoint Midpoint [range 0..1].
     * @param applicationChannelBalanceRedShadows Red Shadows [range 0..10].
     * @param applicationChannelBalanceRedMidtones Red Midtones [range 0..10].
     * @param applicationChannelBalanceRedHighlights Red Highlights [range 0..10].
     * @param applicationChannelBalanceGreenShadows Green Shadows [range 0..10].
     * @param applicationChannelBalanceGreenMidtones Green Midtones [range 0..10].
     * @param applicationChannelBalanceGreenHighlights Green Highlights [range 0..10].
     * @param applicationChannelBalanceBlueShadows Blue Shadows [range 0..10].
     * @param applicationChannelBalanceBlueMidtones Blue Midtones [range 0..10].
     * @param applicationChannelBalanceBlueHighlights Blue Highlights [range 0..10].
     * @param samplingSourceFrame Source Frame [range -1..100000].
     * @param samplingNumberOfSamples Number of Samples [range 1..500].
     * @param samplingSampleSize Sample Size [range 3..64].
     * @param samplingSampleBoxColor Sample Box Color.
     * @param samplingSamplingProcess Sampling Process (0: Automatic, 1: Manual).
     * @param samplingNoiseSamplePointsPoint1 1.
     * @param samplingNoiseSamplePointsPoint2 2.
     * @param samplingNoiseSamplePointsPoint3 3.
     * @param samplingNoiseSamplePointsPoint4 4.
     * @param samplingNoiseSamplePointsPoint5 5.
     * @param samplingNoiseSamplePointsPoint6 6.
     * @param samplingNoiseSamplePointsPoint7 7.
     * @param samplingNoiseSamplePointsPoint8 8.
     * @param samplingNoiseSamplePointsPoint9 9.
     * @param samplingNoiseSamplePointsPoint10 10.
     * @param samplingIntensityIntensity1 1 [range 0..10].
     * @param samplingIntensityIntensity2 2 [range 0..10].
     * @param samplingIntensityIntensity3 3 [range 0..10].
     * @param samplingIntensityIntensity4 4 [range 0..10].
     * @param samplingIntensityIntensity5 5 [range 0..10].
     * @param samplingIntensityIntensity6 6 [range 0..10].
     * @param samplingIntensityIntensity7 7 [range 0..10].
     * @param samplingIntensityIntensity8 8 [range 0..10].
     * @param samplingIntensityIntensity9 9 [range 0..10].
     * @param samplingIntensityIntensity10 10 [range 0..10].
     * @param animationAnimationSpeed Animation Speed [range 0..100].
     * @param animationAnimateSmoothly Animate Smoothly.
     * @param animationRandomSeed Random Seed [range 0..100000].
     * @param blendWithOriginalAmount Amount [range 0..100].
     * @param blendWithOriginalCombineMatchAndMaskUsing Combine Match and Mask Using (0: Add, 1: Multiply).
     * @param blendWithOriginalBlurMatte Blur Matte [range 0..1000].
     * @param blendWithOriginalColorMatchingMatchColorUsing Match Color Using (0: RGB, 1: Hue, 2: Chroma).
     * @param blendWithOriginalColorMatchingMatchingColor Matching Color.
     * @param blendWithOriginalColorMatchingMatchingTolerance Matching Tolerance [range 0..100].
     * @param blendWithOriginalColorMatchingMatchingSoftness Matching Softness [range 0..100].
     * @param blendWithOriginalColorMatchingInvertMatch Invert Match.
     * @param blendWithOriginalMaskingLayerMaskLayer Mask Layer.
     * @param blendWithOriginalMaskingLayerMaskingMode Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
     * @param blendWithOriginalMaskingLayerIfMaskSizeDiffers If Mask Size Differs (0: Center, 1: Stretch to Fit).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMatchGrain(Long viewingMode, Integer noiseSourceLayer, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double compensateForExistingNoise, Double tweakingIntensity, Double tweakingSize, Double tweakingSoftness, Double tweakingAspectRatio, Double tweakingChannelIntensitiesRedIntensity, Double tweakingChannelIntensitiesGreenIntensity, Double tweakingChannelIntensitiesBlueIntensity, Double tweakingChannelSizeRedSize, Double tweakingChannelSizeGreenSize, Double tweakingChannelSizeBlueSize, Boolean colorMonochromatic, Double colorSaturation, Double colorTintAmount, Color4 colorTintColor, Double colorRedBalance, Double colorGreenBalance, Double colorBlueBalance, Long applicationBlendingMode, Double applicationShadows, Double applicationMidtones, Double applicationHighlights, Double applicationMidpoint, Double applicationChannelBalanceRedShadows, Double applicationChannelBalanceRedMidtones, Double applicationChannelBalanceRedHighlights, Double applicationChannelBalanceGreenShadows, Double applicationChannelBalanceGreenMidtones, Double applicationChannelBalanceGreenHighlights, Double applicationChannelBalanceBlueShadows, Double applicationChannelBalanceBlueMidtones, Double applicationChannelBalanceBlueHighlights, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double samplingIntensityIntensity1, Double samplingIntensityIntensity2, Double samplingIntensityIntensity3, Double samplingIntensityIntensity4, Double samplingIntensityIntensity5, Double samplingIntensityIntensity6, Double samplingIntensityIntensity7, Double samplingIntensityIntensity8, Double samplingIntensityIntensity9, Double samplingIntensityIntensity10, Double animationAnimationSpeed, Boolean animationAnimateSmoothly, Double animationRandomSeed, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch, Integer blendWithOriginalMaskingLayerMaskLayer, Long blendWithOriginalMaskingLayerMaskingMode, Long blendWithOriginalMaskingLayerIfMaskSizeDiffers) throws ApiException {
        return createMatchGrain(CreateMatchGrainOptions.builder().viewingMode(viewingMode).noiseSourceLayer(noiseSourceLayer).previewRegionCenter(previewRegionCenter).previewRegionWidth(previewRegionWidth).previewRegionHeight(previewRegionHeight).previewRegionShowBox(previewRegionShowBox).previewRegionBoxColor(previewRegionBoxColor).compensateForExistingNoise(compensateForExistingNoise).tweakingIntensity(tweakingIntensity).tweakingSize(tweakingSize).tweakingSoftness(tweakingSoftness).tweakingAspectRatio(tweakingAspectRatio).tweakingChannelIntensitiesRedIntensity(tweakingChannelIntensitiesRedIntensity).tweakingChannelIntensitiesGreenIntensity(tweakingChannelIntensitiesGreenIntensity).tweakingChannelIntensitiesBlueIntensity(tweakingChannelIntensitiesBlueIntensity).tweakingChannelSizeRedSize(tweakingChannelSizeRedSize).tweakingChannelSizeGreenSize(tweakingChannelSizeGreenSize).tweakingChannelSizeBlueSize(tweakingChannelSizeBlueSize).colorMonochromatic(colorMonochromatic).colorSaturation(colorSaturation).colorTintAmount(colorTintAmount).colorTintColor(colorTintColor).colorRedBalance(colorRedBalance).colorGreenBalance(colorGreenBalance).colorBlueBalance(colorBlueBalance).applicationBlendingMode(applicationBlendingMode).applicationShadows(applicationShadows).applicationMidtones(applicationMidtones).applicationHighlights(applicationHighlights).applicationMidpoint(applicationMidpoint).applicationChannelBalanceRedShadows(applicationChannelBalanceRedShadows).applicationChannelBalanceRedMidtones(applicationChannelBalanceRedMidtones).applicationChannelBalanceRedHighlights(applicationChannelBalanceRedHighlights).applicationChannelBalanceGreenShadows(applicationChannelBalanceGreenShadows).applicationChannelBalanceGreenMidtones(applicationChannelBalanceGreenMidtones).applicationChannelBalanceGreenHighlights(applicationChannelBalanceGreenHighlights).applicationChannelBalanceBlueShadows(applicationChannelBalanceBlueShadows).applicationChannelBalanceBlueMidtones(applicationChannelBalanceBlueMidtones).applicationChannelBalanceBlueHighlights(applicationChannelBalanceBlueHighlights).samplingSourceFrame(samplingSourceFrame).samplingNumberOfSamples(samplingNumberOfSamples).samplingSampleSize(samplingSampleSize).samplingSampleBoxColor(samplingSampleBoxColor).samplingSamplingProcess(samplingSamplingProcess).samplingNoiseSamplePointsPoint1(samplingNoiseSamplePointsPoint1).samplingNoiseSamplePointsPoint2(samplingNoiseSamplePointsPoint2).samplingNoiseSamplePointsPoint3(samplingNoiseSamplePointsPoint3).samplingNoiseSamplePointsPoint4(samplingNoiseSamplePointsPoint4).samplingNoiseSamplePointsPoint5(samplingNoiseSamplePointsPoint5).samplingNoiseSamplePointsPoint6(samplingNoiseSamplePointsPoint6).samplingNoiseSamplePointsPoint7(samplingNoiseSamplePointsPoint7).samplingNoiseSamplePointsPoint8(samplingNoiseSamplePointsPoint8).samplingNoiseSamplePointsPoint9(samplingNoiseSamplePointsPoint9).samplingNoiseSamplePointsPoint10(samplingNoiseSamplePointsPoint10).samplingIntensityIntensity1(samplingIntensityIntensity1).samplingIntensityIntensity2(samplingIntensityIntensity2).samplingIntensityIntensity3(samplingIntensityIntensity3).samplingIntensityIntensity4(samplingIntensityIntensity4).samplingIntensityIntensity5(samplingIntensityIntensity5).samplingIntensityIntensity6(samplingIntensityIntensity6).samplingIntensityIntensity7(samplingIntensityIntensity7).samplingIntensityIntensity8(samplingIntensityIntensity8).samplingIntensityIntensity9(samplingIntensityIntensity9).samplingIntensityIntensity10(samplingIntensityIntensity10).animationAnimationSpeed(animationAnimationSpeed).animationAnimateSmoothly(animationAnimateSmoothly).animationRandomSeed(animationRandomSeed).blendWithOriginalAmount(blendWithOriginalAmount).blendWithOriginalCombineMatchAndMaskUsing(blendWithOriginalCombineMatchAndMaskUsing).blendWithOriginalBlurMatte(blendWithOriginalBlurMatte).blendWithOriginalColorMatchingMatchColorUsing(blendWithOriginalColorMatchingMatchColorUsing).blendWithOriginalColorMatchingMatchingColor(blendWithOriginalColorMatchingMatchingColor).blendWithOriginalColorMatchingMatchingTolerance(blendWithOriginalColorMatchingMatchingTolerance).blendWithOriginalColorMatchingMatchingSoftness(blendWithOriginalColorMatchingMatchingSoftness).blendWithOriginalColorMatchingInvertMatch(blendWithOriginalColorMatchingInvertMatch).blendWithOriginalMaskingLayerMaskLayer(blendWithOriginalMaskingLayerMaskLayer).blendWithOriginalMaskingLayerMaskingMode(blendWithOriginalMaskingLayerMaskingMode).blendWithOriginalMaskingLayerIfMaskSizeDiffers(blendWithOriginalMaskingLayerIfMaskSizeDiffers).build());
    }

    /**
     * Create a configured `Match Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Match Grain` Noise & Grain effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMatchGrain(CreateMatchGrainOptions options) throws ApiException {
        return new NoiseGrainEffectsAPI(configuration()).createMatchGrain(new CreateMatchGrainRequest()
            .animationAnimateSmoothly(options.animationAnimateSmoothly)
            .animationAnimationSpeed(options.animationAnimationSpeed)
            .animationRandomSeed(options.animationRandomSeed)
            .applicationBlendingMode(options.applicationBlendingMode)
            .applicationChannelBalanceBlueHighlights(options.applicationChannelBalanceBlueHighlights)
            .applicationChannelBalanceBlueMidtones(options.applicationChannelBalanceBlueMidtones)
            .applicationChannelBalanceBlueShadows(options.applicationChannelBalanceBlueShadows)
            .applicationChannelBalanceGreenHighlights(options.applicationChannelBalanceGreenHighlights)
            .applicationChannelBalanceGreenMidtones(options.applicationChannelBalanceGreenMidtones)
            .applicationChannelBalanceGreenShadows(options.applicationChannelBalanceGreenShadows)
            .applicationChannelBalanceRedHighlights(options.applicationChannelBalanceRedHighlights)
            .applicationChannelBalanceRedMidtones(options.applicationChannelBalanceRedMidtones)
            .applicationChannelBalanceRedShadows(options.applicationChannelBalanceRedShadows)
            .applicationHighlights(options.applicationHighlights)
            .applicationMidpoint(options.applicationMidpoint)
            .applicationMidtones(options.applicationMidtones)
            .applicationShadows(options.applicationShadows)
            .blendWithOriginalAmount(options.blendWithOriginalAmount)
            .blendWithOriginalBlurMatte(options.blendWithOriginalBlurMatte)
            .blendWithOriginalColorMatchingInvertMatch(options.blendWithOriginalColorMatchingInvertMatch)
            .blendWithOriginalColorMatchingMatchColorUsing(options.blendWithOriginalColorMatchingMatchColorUsing)
            .blendWithOriginalColorMatchingMatchingColor(options.blendWithOriginalColorMatchingMatchingColor)
            .blendWithOriginalColorMatchingMatchingSoftness(options.blendWithOriginalColorMatchingMatchingSoftness)
            .blendWithOriginalColorMatchingMatchingTolerance(options.blendWithOriginalColorMatchingMatchingTolerance)
            .blendWithOriginalCombineMatchAndMaskUsing(options.blendWithOriginalCombineMatchAndMaskUsing)
            .blendWithOriginalMaskingLayerIfMaskSizeDiffers(options.blendWithOriginalMaskingLayerIfMaskSizeDiffers)
            .blendWithOriginalMaskingLayerMaskLayer(options.blendWithOriginalMaskingLayerMaskLayer)
            .blendWithOriginalMaskingLayerMaskingMode(options.blendWithOriginalMaskingLayerMaskingMode)
            .colorBlueBalance(options.colorBlueBalance)
            .colorGreenBalance(options.colorGreenBalance)
            .colorMonochromatic(options.colorMonochromatic)
            .colorRedBalance(options.colorRedBalance)
            .colorSaturation(options.colorSaturation)
            .colorTintAmount(options.colorTintAmount)
            .colorTintColor(options.colorTintColor)
            .compensateForExistingNoise(options.compensateForExistingNoise)
            .noiseSourceLayer(options.noiseSourceLayer)
            .previewRegionBoxColor(options.previewRegionBoxColor)
            .previewRegionCenter(options.previewRegionCenter)
            .previewRegionHeight(options.previewRegionHeight)
            .previewRegionShowBox(options.previewRegionShowBox)
            .previewRegionWidth(options.previewRegionWidth)
            .samplingIntensityIntensity1(options.samplingIntensityIntensity1)
            .samplingIntensityIntensity10(options.samplingIntensityIntensity10)
            .samplingIntensityIntensity2(options.samplingIntensityIntensity2)
            .samplingIntensityIntensity3(options.samplingIntensityIntensity3)
            .samplingIntensityIntensity4(options.samplingIntensityIntensity4)
            .samplingIntensityIntensity5(options.samplingIntensityIntensity5)
            .samplingIntensityIntensity6(options.samplingIntensityIntensity6)
            .samplingIntensityIntensity7(options.samplingIntensityIntensity7)
            .samplingIntensityIntensity8(options.samplingIntensityIntensity8)
            .samplingIntensityIntensity9(options.samplingIntensityIntensity9)
            .samplingNoiseSamplePointsPoint1(options.samplingNoiseSamplePointsPoint1)
            .samplingNoiseSamplePointsPoint10(options.samplingNoiseSamplePointsPoint10)
            .samplingNoiseSamplePointsPoint2(options.samplingNoiseSamplePointsPoint2)
            .samplingNoiseSamplePointsPoint3(options.samplingNoiseSamplePointsPoint3)
            .samplingNoiseSamplePointsPoint4(options.samplingNoiseSamplePointsPoint4)
            .samplingNoiseSamplePointsPoint5(options.samplingNoiseSamplePointsPoint5)
            .samplingNoiseSamplePointsPoint6(options.samplingNoiseSamplePointsPoint6)
            .samplingNoiseSamplePointsPoint7(options.samplingNoiseSamplePointsPoint7)
            .samplingNoiseSamplePointsPoint8(options.samplingNoiseSamplePointsPoint8)
            .samplingNoiseSamplePointsPoint9(options.samplingNoiseSamplePointsPoint9)
            .samplingNumberOfSamples(options.samplingNumberOfSamples)
            .samplingSampleBoxColor(options.samplingSampleBoxColor)
            .samplingSampleSize(options.samplingSampleSize)
            .samplingSamplingProcess(options.samplingSamplingProcess)
            .samplingSourceFrame(options.samplingSourceFrame)
            .tweakingAspectRatio(options.tweakingAspectRatio)
            .tweakingChannelIntensitiesBlueIntensity(options.tweakingChannelIntensitiesBlueIntensity)
            .tweakingChannelIntensitiesGreenIntensity(options.tweakingChannelIntensitiesGreenIntensity)
            .tweakingChannelIntensitiesRedIntensity(options.tweakingChannelIntensitiesRedIntensity)
            .tweakingChannelSizeBlueSize(options.tweakingChannelSizeBlueSize)
            .tweakingChannelSizeGreenSize(options.tweakingChannelSizeGreenSize)
            .tweakingChannelSizeRedSize(options.tweakingChannelSizeRedSize)
            .tweakingIntensity(options.tweakingIntensity)
            .tweakingSize(options.tweakingSize)
            .tweakingSoftness(options.tweakingSoftness)
            .viewingMode(options.viewingMode));
    }

    /**
     * Create a configured `Median` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..255].
     * @param operateOnAlpha Operate On Alpha Channel.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMedian(Double radius, Boolean operateOnAlpha) throws ApiException {
        return createMedian(CreateMedianOptions.builder().radius(radius).operateOnAlpha(operateOnAlpha).build());
    }

    /**
     * Create a configured `Median` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Median` Noise & Grain effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMedian(CreateMedianOptions options) throws ApiException {
        return new NoiseGrainEffectsAPI(configuration()).createMedian(new CreateMedianRequest()
            .operateOnAlpha(options.operateOnAlpha)
            .radius(options.radius));
    }

    /**
     * Create a configured `Median (Legacy)` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..255].
     * @param operateOnAlphaChannel Operate On Alpha Channel.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMedianLegacy(Double radius, Boolean operateOnAlphaChannel) throws ApiException {
        return createMedianLegacy(CreateMedianLegacyOptions.builder().radius(radius).operateOnAlphaChannel(operateOnAlphaChannel).build());
    }

    /**
     * Create a configured `Median (Legacy)` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Median (Legacy)` Noise & Grain effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMedianLegacy(CreateMedianLegacyOptions options) throws ApiException {
        return new NoiseGrainEffectsAPI(configuration()).createMedianLegacy(new CreateMedianLegacyRequest()
            .operateOnAlphaChannel(options.operateOnAlphaChannel)
            .radius(options.radius));
    }

    /**
     * Create a configured `Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Amount of Noise [range 0..100].
     * @param color Use Color Noise.
     * @param clip Clip Result Values.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createNoise(Double amount, Boolean color, Boolean clip) throws ApiException {
        return createNoise(CreateNoiseOptions.builder().amount(amount).color(color).clip(clip).build());
    }

    /**
     * Create a configured `Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Noise` Noise & Grain effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createNoise(CreateNoiseOptions options) throws ApiException {
        return new NoiseGrainEffectsAPI(configuration()).createNoise(new CreateNoiseRequest()
            .amount(options.amount)
            .clip(options.clip)
            .color(options.color));
    }

    /**
     * Create a configured `Noise Alpha` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param noise Noise (0: Uniform Random, 1: Squared Random, 2: Uniform Animation, 3: Squared Animation).
     * @param amount Amount [range 0..100].
     * @param originalAlpha Original Alpha (0: Add, 1: Clamp, 2: Scale, 3: Edges).
     * @param overflow Overflow (0: Clip, 1: Wrap Back, 2: Wrap).
     * @param randomSeed Random Seed [range 0..100000].
     * @param noisePhase Noise Phase.
     * @param noiseOptionsCycleNoise Cycle Noise.
     * @param noiseOptionsCycle Cycle [range 1..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createNoiseAlpha(Long noise, Double amount, Long originalAlpha, Long overflow, Double randomSeed, Double noisePhase, Boolean noiseOptionsCycleNoise, Double noiseOptionsCycle) throws ApiException {
        return createNoiseAlpha(CreateNoiseAlphaOptions.builder().noise(noise).amount(amount).originalAlpha(originalAlpha).overflow(overflow).randomSeed(randomSeed).noisePhase(noisePhase).noiseOptionsCycleNoise(noiseOptionsCycleNoise).noiseOptionsCycle(noiseOptionsCycle).build());
    }

    /**
     * Create a configured `Noise Alpha` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Noise Alpha` Noise & Grain effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createNoiseAlpha(CreateNoiseAlphaOptions options) throws ApiException {
        return new NoiseGrainEffectsAPI(configuration()).createNoiseAlpha(new CreateNoiseAlphaRequest()
            .amount(options.amount)
            .noise(options.noise)
            .noiseOptionsCycle(options.noiseOptionsCycle)
            .noiseOptionsCycleNoise(options.noiseOptionsCycleNoise)
            .noisePhase(options.noisePhase)
            .originalAlpha(options.originalAlpha)
            .overflow(options.overflow)
            .randomSeed(options.randomSeed));
    }

    /**
     * Create a configured `Noise HLS` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param noise Noise (0: Uniform, 1: Squared, 2: Grain).
     * @param hue Hue [range 0..1000].
     * @param lightness Lightness [range 0..1000].
     * @param saturation Saturation [range 0..1000].
     * @param grainSize Grain Size [range 0..100].
     * @param noisePhase Noise Phase.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createNoiseHLS(Long noise, Double hue, Double lightness, Double saturation, Double grainSize, Double noisePhase) throws ApiException {
        return createNoiseHLS(CreateNoiseHLSOptions.builder().noise(noise).hue(hue).lightness(lightness).saturation(saturation).grainSize(grainSize).noisePhase(noisePhase).build());
    }

    /**
     * Create a configured `Noise HLS` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Noise HLS` Noise & Grain effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createNoiseHLS(CreateNoiseHLSOptions options) throws ApiException {
        return new NoiseGrainEffectsAPI(configuration()).createNoiseHLS(new CreateNoiseHLSRequest()
            .grainSize(options.grainSize)
            .hue(options.hue)
            .lightness(options.lightness)
            .noise(options.noise)
            .noisePhase(options.noisePhase)
            .saturation(options.saturation));
    }

    /**
     * Create a configured `Noise HLS Auto` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param noise Noise (0: Uniform, 1: Squared, 2: Grain).
     * @param hue Hue [range 0..1000].
     * @param lightness Lightness [range 0..1000].
     * @param saturation Saturation [range 0..1000].
     * @param grainSize Grain Size [range 0..100].
     * @param noiseAnimationSpeed Noise Animation Speed [range 0..1000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createNoiseHLSAuto(Long noise, Double hue, Double lightness, Double saturation, Double grainSize, Double noiseAnimationSpeed) throws ApiException {
        return createNoiseHLSAuto(CreateNoiseHLSAutoOptions.builder().noise(noise).hue(hue).lightness(lightness).saturation(saturation).grainSize(grainSize).noiseAnimationSpeed(noiseAnimationSpeed).build());
    }

    /**
     * Create a configured `Noise HLS Auto` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Noise HLS Auto` Noise & Grain effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createNoiseHLSAuto(CreateNoiseHLSAutoOptions options) throws ApiException {
        return new NoiseGrainEffectsAPI(configuration()).createNoiseHLSAuto(new CreateNoiseHLSAutoRequest()
            .grainSize(options.grainSize)
            .hue(options.hue)
            .lightness(options.lightness)
            .noise(options.noise)
            .noiseAnimationSpeed(options.noiseAnimationSpeed)
            .saturation(options.saturation));
    }

    /**
     * Create a configured `Remove Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param viewingMode Viewing Mode (0: Preview, 1: Noise Samples, 2: Blending Matte, 3: Final Output).
     * @param previewRegionCenter Center.
     * @param previewRegionWidth Width [range 1..10000].
     * @param previewRegionHeight Height [range 1..10000].
     * @param previewRegionShowBox Show Box.
     * @param previewRegionBoxColor Box Color.
     * @param noiseReductionSettingsNoiseReduction Noise Reduction [range 0..100].
     * @param noiseReductionSettingsPasses Passes [range 1..8].
     * @param noiseReductionSettingsMode Mode (0: Multichannel, 1: Single Channel).
     * @param noiseReductionSettingsChannelNoiseReductionRedNoiseReduction Red Noise Reduction [range 0..100].
     * @param noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction Green Noise Reduction [range 0..100].
     * @param noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction Blue Noise Reduction [range 0..100].
     * @param fineTuningChromaSuppression Chroma Suppression [range 0..10].
     * @param fineTuningTexture Texture [range 0..1].
     * @param fineTuningNoiseSizeBias Noise Size Bias [range -1..1].
     * @param fineTuningCleanSolidAreas Clean Solid Areas [range 0..1].
     * @param temporalFilteringEnabled Enabled.
     * @param temporalFilteringAmount Amount [range 0..100].
     * @param temporalFilteringMotionSensitivity Motion Sensitivity [range 0..1].
     * @param unsharpMaskAmount Amount [range 0..500].
     * @param unsharpMaskRadius Radius [range 0.1..100].
     * @param unsharpMaskThreshold Threshold [range 0..255].
     * @param samplingSourceFrame Source Frame [range -1..100000].
     * @param samplingNumberOfSamples Number of Samples [range 1..500].
     * @param samplingSampleSize Sample Size [range 3..256].
     * @param samplingSampleBoxColor Sample Box Color.
     * @param samplingSamplingProcess Sampling Process (0: Automatic, 1: Manual).
     * @param samplingNoiseSamplePointsPoint1 1.
     * @param samplingNoiseSamplePointsPoint2 2.
     * @param samplingNoiseSamplePointsPoint3 3.
     * @param samplingNoiseSamplePointsPoint4 4.
     * @param samplingNoiseSamplePointsPoint5 5.
     * @param samplingNoiseSamplePointsPoint6 6.
     * @param samplingNoiseSamplePointsPoint7 7.
     * @param samplingNoiseSamplePointsPoint8 8.
     * @param samplingNoiseSamplePointsPoint9 9.
     * @param samplingNoiseSamplePointsPoint10 10.
     * @param blendWithOriginalAmount Amount [range 0..100].
     * @param blendWithOriginalCombineMatchAndMaskUsing Combine Match and Mask Using (0: Add, 1: Multiply).
     * @param blendWithOriginalBlurMatte Blur Matte [range 0..1000].
     * @param blendWithOriginalColorMatchingMatchColorUsing Match Color Using (0: RGB, 1: Hue, 2: Chroma).
     * @param blendWithOriginalColorMatchingMatchingColor Matching Color.
     * @param blendWithOriginalColorMatchingMatchingTolerance Matching Tolerance [range 0..100].
     * @param blendWithOriginalColorMatchingMatchingSoftness Matching Softness [range 0..100].
     * @param blendWithOriginalColorMatchingInvertMatch Invert Match.
     * @param blendWithOriginalMaskingLayerMaskLayer Mask Layer.
     * @param blendWithOriginalMaskingLayerMaskingMode Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
     * @param blendWithOriginalMaskingLayerIfMaskSizeDiffers If Mask Size Differs (0: Center, 1: Stretch to Fit).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRemoveGrain(Long viewingMode, Vector2 previewRegionCenter, Double previewRegionWidth, Double previewRegionHeight, Boolean previewRegionShowBox, Color4 previewRegionBoxColor, Double noiseReductionSettingsNoiseReduction, Double noiseReductionSettingsPasses, Long noiseReductionSettingsMode, Double noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, Double noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, Double fineTuningChromaSuppression, Double fineTuningTexture, Double fineTuningNoiseSizeBias, Double fineTuningCleanSolidAreas, Boolean temporalFilteringEnabled, Double temporalFilteringAmount, Double temporalFilteringMotionSensitivity, Double unsharpMaskAmount, Double unsharpMaskRadius, Double unsharpMaskThreshold, Double samplingSourceFrame, Double samplingNumberOfSamples, Double samplingSampleSize, Color4 samplingSampleBoxColor, Long samplingSamplingProcess, Vector2 samplingNoiseSamplePointsPoint1, Vector2 samplingNoiseSamplePointsPoint2, Vector2 samplingNoiseSamplePointsPoint3, Vector2 samplingNoiseSamplePointsPoint4, Vector2 samplingNoiseSamplePointsPoint5, Vector2 samplingNoiseSamplePointsPoint6, Vector2 samplingNoiseSamplePointsPoint7, Vector2 samplingNoiseSamplePointsPoint8, Vector2 samplingNoiseSamplePointsPoint9, Vector2 samplingNoiseSamplePointsPoint10, Double blendWithOriginalAmount, Long blendWithOriginalCombineMatchAndMaskUsing, Double blendWithOriginalBlurMatte, Long blendWithOriginalColorMatchingMatchColorUsing, Color4 blendWithOriginalColorMatchingMatchingColor, Double blendWithOriginalColorMatchingMatchingTolerance, Double blendWithOriginalColorMatchingMatchingSoftness, Boolean blendWithOriginalColorMatchingInvertMatch, Integer blendWithOriginalMaskingLayerMaskLayer, Long blendWithOriginalMaskingLayerMaskingMode, Long blendWithOriginalMaskingLayerIfMaskSizeDiffers) throws ApiException {
        return createRemoveGrain(CreateRemoveGrainOptions.builder().viewingMode(viewingMode).previewRegionCenter(previewRegionCenter).previewRegionWidth(previewRegionWidth).previewRegionHeight(previewRegionHeight).previewRegionShowBox(previewRegionShowBox).previewRegionBoxColor(previewRegionBoxColor).noiseReductionSettingsNoiseReduction(noiseReductionSettingsNoiseReduction).noiseReductionSettingsPasses(noiseReductionSettingsPasses).noiseReductionSettingsMode(noiseReductionSettingsMode).noiseReductionSettingsChannelNoiseReductionRedNoiseReduction(noiseReductionSettingsChannelNoiseReductionRedNoiseReduction).noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction(noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction).noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction(noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction).fineTuningChromaSuppression(fineTuningChromaSuppression).fineTuningTexture(fineTuningTexture).fineTuningNoiseSizeBias(fineTuningNoiseSizeBias).fineTuningCleanSolidAreas(fineTuningCleanSolidAreas).temporalFilteringEnabled(temporalFilteringEnabled).temporalFilteringAmount(temporalFilteringAmount).temporalFilteringMotionSensitivity(temporalFilteringMotionSensitivity).unsharpMaskAmount(unsharpMaskAmount).unsharpMaskRadius(unsharpMaskRadius).unsharpMaskThreshold(unsharpMaskThreshold).samplingSourceFrame(samplingSourceFrame).samplingNumberOfSamples(samplingNumberOfSamples).samplingSampleSize(samplingSampleSize).samplingSampleBoxColor(samplingSampleBoxColor).samplingSamplingProcess(samplingSamplingProcess).samplingNoiseSamplePointsPoint1(samplingNoiseSamplePointsPoint1).samplingNoiseSamplePointsPoint2(samplingNoiseSamplePointsPoint2).samplingNoiseSamplePointsPoint3(samplingNoiseSamplePointsPoint3).samplingNoiseSamplePointsPoint4(samplingNoiseSamplePointsPoint4).samplingNoiseSamplePointsPoint5(samplingNoiseSamplePointsPoint5).samplingNoiseSamplePointsPoint6(samplingNoiseSamplePointsPoint6).samplingNoiseSamplePointsPoint7(samplingNoiseSamplePointsPoint7).samplingNoiseSamplePointsPoint8(samplingNoiseSamplePointsPoint8).samplingNoiseSamplePointsPoint9(samplingNoiseSamplePointsPoint9).samplingNoiseSamplePointsPoint10(samplingNoiseSamplePointsPoint10).blendWithOriginalAmount(blendWithOriginalAmount).blendWithOriginalCombineMatchAndMaskUsing(blendWithOriginalCombineMatchAndMaskUsing).blendWithOriginalBlurMatte(blendWithOriginalBlurMatte).blendWithOriginalColorMatchingMatchColorUsing(blendWithOriginalColorMatchingMatchColorUsing).blendWithOriginalColorMatchingMatchingColor(blendWithOriginalColorMatchingMatchingColor).blendWithOriginalColorMatchingMatchingTolerance(blendWithOriginalColorMatchingMatchingTolerance).blendWithOriginalColorMatchingMatchingSoftness(blendWithOriginalColorMatchingMatchingSoftness).blendWithOriginalColorMatchingInvertMatch(blendWithOriginalColorMatchingInvertMatch).blendWithOriginalMaskingLayerMaskLayer(blendWithOriginalMaskingLayerMaskLayer).blendWithOriginalMaskingLayerMaskingMode(blendWithOriginalMaskingLayerMaskingMode).blendWithOriginalMaskingLayerIfMaskSizeDiffers(blendWithOriginalMaskingLayerIfMaskSizeDiffers).build());
    }

    /**
     * Create a configured `Remove Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Remove Grain` Noise & Grain effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRemoveGrain(CreateRemoveGrainOptions options) throws ApiException {
        return new NoiseGrainEffectsAPI(configuration()).createRemoveGrain(new CreateRemoveGrainRequest()
            .blendWithOriginalAmount(options.blendWithOriginalAmount)
            .blendWithOriginalBlurMatte(options.blendWithOriginalBlurMatte)
            .blendWithOriginalColorMatchingInvertMatch(options.blendWithOriginalColorMatchingInvertMatch)
            .blendWithOriginalColorMatchingMatchColorUsing(options.blendWithOriginalColorMatchingMatchColorUsing)
            .blendWithOriginalColorMatchingMatchingColor(options.blendWithOriginalColorMatchingMatchingColor)
            .blendWithOriginalColorMatchingMatchingSoftness(options.blendWithOriginalColorMatchingMatchingSoftness)
            .blendWithOriginalColorMatchingMatchingTolerance(options.blendWithOriginalColorMatchingMatchingTolerance)
            .blendWithOriginalCombineMatchAndMaskUsing(options.blendWithOriginalCombineMatchAndMaskUsing)
            .blendWithOriginalMaskingLayerIfMaskSizeDiffers(options.blendWithOriginalMaskingLayerIfMaskSizeDiffers)
            .blendWithOriginalMaskingLayerMaskLayer(options.blendWithOriginalMaskingLayerMaskLayer)
            .blendWithOriginalMaskingLayerMaskingMode(options.blendWithOriginalMaskingLayerMaskingMode)
            .fineTuningChromaSuppression(options.fineTuningChromaSuppression)
            .fineTuningCleanSolidAreas(options.fineTuningCleanSolidAreas)
            .fineTuningNoiseSizeBias(options.fineTuningNoiseSizeBias)
            .fineTuningTexture(options.fineTuningTexture)
            .noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction(options.noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction)
            .noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction(options.noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction)
            .noiseReductionSettingsChannelNoiseReductionRedNoiseReduction(options.noiseReductionSettingsChannelNoiseReductionRedNoiseReduction)
            .noiseReductionSettingsMode(options.noiseReductionSettingsMode)
            .noiseReductionSettingsNoiseReduction(options.noiseReductionSettingsNoiseReduction)
            .noiseReductionSettingsPasses(options.noiseReductionSettingsPasses)
            .previewRegionBoxColor(options.previewRegionBoxColor)
            .previewRegionCenter(options.previewRegionCenter)
            .previewRegionHeight(options.previewRegionHeight)
            .previewRegionShowBox(options.previewRegionShowBox)
            .previewRegionWidth(options.previewRegionWidth)
            .samplingNoiseSamplePointsPoint1(options.samplingNoiseSamplePointsPoint1)
            .samplingNoiseSamplePointsPoint10(options.samplingNoiseSamplePointsPoint10)
            .samplingNoiseSamplePointsPoint2(options.samplingNoiseSamplePointsPoint2)
            .samplingNoiseSamplePointsPoint3(options.samplingNoiseSamplePointsPoint3)
            .samplingNoiseSamplePointsPoint4(options.samplingNoiseSamplePointsPoint4)
            .samplingNoiseSamplePointsPoint5(options.samplingNoiseSamplePointsPoint5)
            .samplingNoiseSamplePointsPoint6(options.samplingNoiseSamplePointsPoint6)
            .samplingNoiseSamplePointsPoint7(options.samplingNoiseSamplePointsPoint7)
            .samplingNoiseSamplePointsPoint8(options.samplingNoiseSamplePointsPoint8)
            .samplingNoiseSamplePointsPoint9(options.samplingNoiseSamplePointsPoint9)
            .samplingNumberOfSamples(options.samplingNumberOfSamples)
            .samplingSampleBoxColor(options.samplingSampleBoxColor)
            .samplingSampleSize(options.samplingSampleSize)
            .samplingSamplingProcess(options.samplingSamplingProcess)
            .samplingSourceFrame(options.samplingSourceFrame)
            .temporalFilteringAmount(options.temporalFilteringAmount)
            .temporalFilteringEnabled(options.temporalFilteringEnabled)
            .temporalFilteringMotionSensitivity(options.temporalFilteringMotionSensitivity)
            .unsharpMaskAmount(options.unsharpMaskAmount)
            .unsharpMaskRadius(options.unsharpMaskRadius)
            .unsharpMaskThreshold(options.unsharpMaskThreshold)
            .viewingMode(options.viewingMode));
    }

    /**
     * Create a configured `Turbulent Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param fractalType Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).
     * @param noiseType Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).
     * @param invert Invert.
     * @param contrast Contrast [range 0..10000].
     * @param brightness Brightness [range -10000..10000].
     * @param overflow Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).
     * @param transformRotation Rotation.
     * @param transformUniformScaling Uniform Scaling.
     * @param transformScale Scale [range 1..10000].
     * @param transformScaleWidth Scale Width [range 1..10000].
     * @param transformScaleHeight Scale Height [range 1..10000].
     * @param transformOffset Offset Turbulence.
     * @param transformPerspectiveOffset Perspective Offset.
     * @param complexity Complexity [range 1..20].
     * @param subSettingsSubInfluence Sub Influence (%) [range 0..100].
     * @param subSettingsSubScaling Sub Scaling [range 10..10000].
     * @param evolution Evolution.
     * @param evolutionOptionsTurbulenceFactor Turbulence Factor [range 0..10].
     * @param evolutionOptionsRandomSeed Random Seed [range 0..100000].
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul).
     * @param blend Blend With Original [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTurbulentNoise(Long fractalType, Long noiseType, Boolean invert, Double contrast, Double brightness, Long overflow, Double transformRotation, Boolean transformUniformScaling, Double transformScale, Double transformScaleWidth, Double transformScaleHeight, Vector2 transformOffset, Boolean transformPerspectiveOffset, Double complexity, Double subSettingsSubInfluence, Double subSettingsSubScaling, Double evolution, Double evolutionOptionsTurbulenceFactor, Double evolutionOptionsRandomSeed, Double opacity, Long blendingMode, Double blend) throws ApiException {
        return createTurbulentNoise(CreateTurbulentNoiseOptions.builder().fractalType(fractalType).noiseType(noiseType).invert(invert).contrast(contrast).brightness(brightness).overflow(overflow).transformRotation(transformRotation).transformUniformScaling(transformUniformScaling).transformScale(transformScale).transformScaleWidth(transformScaleWidth).transformScaleHeight(transformScaleHeight).transformOffset(transformOffset).transformPerspectiveOffset(transformPerspectiveOffset).complexity(complexity).subSettingsSubInfluence(subSettingsSubInfluence).subSettingsSubScaling(subSettingsSubScaling).evolution(evolution).evolutionOptionsTurbulenceFactor(evolutionOptionsTurbulenceFactor).evolutionOptionsRandomSeed(evolutionOptionsRandomSeed).opacity(opacity).blendingMode(blendingMode).blend(blend).build());
    }

    /**
     * Create a configured `Turbulent Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Turbulent Noise` Noise & Grain effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTurbulentNoise(CreateTurbulentNoiseOptions options) throws ApiException {
        return new NoiseGrainEffectsAPI(configuration()).createTurbulentNoise(new CreateTurbulentNoiseRequest()
            .blend(options.blend)
            .blendingMode(options.blendingMode)
            .brightness(options.brightness)
            .complexity(options.complexity)
            .contrast(options.contrast)
            .evolution(options.evolution)
            .evolutionOptionsRandomSeed(options.evolutionOptionsRandomSeed)
            .evolutionOptionsTurbulenceFactor(options.evolutionOptionsTurbulenceFactor)
            .fractalType(options.fractalType)
            .invert(options.invert)
            .noiseType(options.noiseType)
            .opacity(options.opacity)
            .overflow(options.overflow)
            .subSettingsSubInfluence(options.subSettingsSubInfluence)
            .subSettingsSubScaling(options.subSettingsSubScaling)
            .transformOffset(options.transformOffset)
            .transformPerspectiveOffset(options.transformPerspectiveOffset)
            .transformRotation(options.transformRotation)
            .transformScale(options.transformScale)
            .transformScaleHeight(options.transformScaleHeight)
            .transformScaleWidth(options.transformScaleWidth)
            .transformUniformScaling(options.transformUniformScaling));
    }
}
