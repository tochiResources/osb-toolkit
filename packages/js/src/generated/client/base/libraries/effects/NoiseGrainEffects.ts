import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { NoiseGrainEffectsAPI } from '../../../../api/effects/NoiseGrainEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CreateAddGrainOptions, CreateCurlNoiseOptions, CreateDustScratchesOptions, CreateFractalNoiseOptions, CreateMatchGrainOptions, CreateMedianLegacyOptions, CreateMedianOptions, CreateNoiseAlphaOptions, CreateNoiseHLSAutoOptions, CreateNoiseHLSOptions, CreateNoiseOptions, CreateRemoveGrainOptions, CreateTurbulentNoiseOptions } from '../../../options';
import { isCreateAddGrainOptions, isCreateCurlNoiseOptions, isCreateDustScratchesOptions, isCreateFractalNoiseOptions, isCreateMatchGrainOptions, isCreateMedianLegacyOptions, isCreateMedianOptions, isCreateNoiseAlphaOptions, isCreateNoiseHLSAutoOptions, isCreateNoiseHLSOptions, isCreateNoiseOptions, isCreateRemoveGrainOptions, isCreateTurbulentNoiseOptions } from '../../../options';

/**
 * The stateless osbClient `NoiseGrainEffects` base client.
 */
export abstract class NoiseGrainEffects {
    /** The stateless native bridge configuration resolved by the `NoiseGrainEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `NoiseGrainEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `NoiseGrainEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `NoiseGrainEffects` must be bound to a stateless native bridge.');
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
     * @returns The configured effect model
     */
    static createAddGrain(viewingMode: number | null, preset: number | null, previewRegionCenter: Vector2 | null, previewRegionWidth: number | null, previewRegionHeight: number | null, previewRegionShowBox: boolean | null, previewRegionBoxColor: Color4 | null, tweakingIntensity: number | null, tweakingSize: number | null, tweakingSoftness: number | null, tweakingAspectRatio: number | null, tweakingChannelIntensitiesRedIntensity: number | null, tweakingChannelIntensitiesGreenIntensity: number | null, tweakingChannelIntensitiesBlueIntensity: number | null, tweakingChannelSizeRedSize: number | null, tweakingChannelSizeGreenSize: number | null, tweakingChannelSizeBlueSize: number | null, colorMonochromatic: boolean | null, colorSaturation: number | null, colorTintAmount: number | null, colorTintColor: Color4 | null, colorRedBalance: number | null, colorGreenBalance: number | null, colorBlueBalance: number | null, applicationBlendingMode: number | null, applicationShadows: number | null, applicationMidtones: number | null, applicationHighlights: number | null, applicationMidpoint: number | null, applicationChannelBalanceRedShadows: number | null, applicationChannelBalanceRedMidtones: number | null, applicationChannelBalanceRedHighlights: number | null, applicationChannelBalanceGreenShadows: number | null, applicationChannelBalanceGreenMidtones: number | null, applicationChannelBalanceGreenHighlights: number | null, applicationChannelBalanceBlueShadows: number | null, applicationChannelBalanceBlueMidtones: number | null, applicationChannelBalanceBlueHighlights: number | null, animationAnimationSpeed: number | null, animationAnimateSmoothly: boolean | null, animationRandomSeed: number | null, blendWithOriginalAmount: number | null, blendWithOriginalCombineMatchAndMaskUsing: number | null, blendWithOriginalBlurMatte: number | null, blendWithOriginalColorMatchingMatchColorUsing: number | null, blendWithOriginalColorMatchingMatchingColor: Color4 | null, blendWithOriginalColorMatchingMatchingTolerance: number | null, blendWithOriginalColorMatchingMatchingSoftness: number | null, blendWithOriginalColorMatchingInvertMatch: boolean | null, blendWithOriginalMaskingLayerMaskLayer: number | null, blendWithOriginalMaskingLayerMaskingMode: number | null, blendWithOriginalMaskingLayerIfMaskSizeDiffers: number | null): Effect;
    /**
     * Create a configured `Add Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Add Grain` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createAddGrain(options: CreateAddGrainOptions): Effect;
    /**
     * Create a configured `Add Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Add Grain` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createAddGrain(...args: unknown[]): Effect {
        const options: CreateAddGrainOptions =
            args.length === 1 && isCreateAddGrainOptions(args[0])
            ? args[0]
            : args.length === 52
            ? ({ viewingMode: args[0], preset: args[1], previewRegionCenter: args[2], previewRegionWidth: args[3], previewRegionHeight: args[4], previewRegionShowBox: args[5], previewRegionBoxColor: args[6], tweakingIntensity: args[7], tweakingSize: args[8], tweakingSoftness: args[9], tweakingAspectRatio: args[10], tweakingChannelIntensitiesRedIntensity: args[11], tweakingChannelIntensitiesGreenIntensity: args[12], tweakingChannelIntensitiesBlueIntensity: args[13], tweakingChannelSizeRedSize: args[14], tweakingChannelSizeGreenSize: args[15], tweakingChannelSizeBlueSize: args[16], colorMonochromatic: args[17], colorSaturation: args[18], colorTintAmount: args[19], colorTintColor: args[20], colorRedBalance: args[21], colorGreenBalance: args[22], colorBlueBalance: args[23], applicationBlendingMode: args[24], applicationShadows: args[25], applicationMidtones: args[26], applicationHighlights: args[27], applicationMidpoint: args[28], applicationChannelBalanceRedShadows: args[29], applicationChannelBalanceRedMidtones: args[30], applicationChannelBalanceRedHighlights: args[31], applicationChannelBalanceGreenShadows: args[32], applicationChannelBalanceGreenMidtones: args[33], applicationChannelBalanceGreenHighlights: args[34], applicationChannelBalanceBlueShadows: args[35], applicationChannelBalanceBlueMidtones: args[36], applicationChannelBalanceBlueHighlights: args[37], animationAnimationSpeed: args[38], animationAnimateSmoothly: args[39], animationRandomSeed: args[40], blendWithOriginalAmount: args[41], blendWithOriginalCombineMatchAndMaskUsing: args[42], blendWithOriginalBlurMatte: args[43], blendWithOriginalColorMatchingMatchColorUsing: args[44], blendWithOriginalColorMatchingMatchingColor: args[45], blendWithOriginalColorMatchingMatchingTolerance: args[46], blendWithOriginalColorMatchingMatchingSoftness: args[47], blendWithOriginalColorMatchingInvertMatch: args[48], blendWithOriginalMaskingLayerMaskLayer: args[49], blendWithOriginalMaskingLayerMaskingMode: args[50], blendWithOriginalMaskingLayerIfMaskSizeDiffers: args[51] } as CreateAddGrainOptions)
            : (() => {
                  throw new TypeError(`createAddGrain: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new NoiseGrainEffectsAPI(this.configuration).createAddGrain(options));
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
     * @returns The configured effect model
     */
    static createCurlNoise(view: number | null, displacementAmount: number | null, scale: number | null, rotation: number | null, offset: Vector2 | null, complexity: number | null, evolution: number | null, steps: number | null, edgeBehavior: number | null, randomSeed: number | null): Effect;
    /**
     * Create a configured `Curl Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Curl Noise` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createCurlNoise(options: CreateCurlNoiseOptions): Effect;
    /**
     * Create a configured `Curl Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Curl Noise` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createCurlNoise(...args: unknown[]): Effect {
        const options: CreateCurlNoiseOptions =
            args.length === 1 && isCreateCurlNoiseOptions(args[0])
            ? args[0]
            : args.length === 10
            ? ({ view: args[0], displacementAmount: args[1], scale: args[2], rotation: args[3], offset: args[4], complexity: args[5], evolution: args[6], steps: args[7], edgeBehavior: args[8], randomSeed: args[9] } as CreateCurlNoiseOptions)
            : (() => {
                  throw new TypeError(`createCurlNoise: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new NoiseGrainEffectsAPI(this.configuration).createCurlNoise(options));
    }

    /**
     * Create a configured `Dust & Scratches` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..255].
     * @param threshold Threshold [range 0..255].
     * @param operateOnAlpha Operate On Alpha Channel.
     *
     * @returns The configured effect model
     */
    static createDustScratches(radius: number | null, threshold: number | null, operateOnAlpha: boolean | null): Effect;
    /**
     * Create a configured `Dust & Scratches` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Dust & Scratches` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createDustScratches(options: CreateDustScratchesOptions): Effect;
    /**
     * Create a configured `Dust & Scratches` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Dust & Scratches` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createDustScratches(...args: unknown[]): Effect {
        const options: CreateDustScratchesOptions =
            args.length === 1 && isCreateDustScratchesOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ radius: args[0], threshold: args[1], operateOnAlpha: args[2] } as CreateDustScratchesOptions)
            : (() => {
                  throw new TypeError(`createDustScratches: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new NoiseGrainEffectsAPI(this.configuration).createDustScratches(options));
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
     * @returns The configured effect model
     */
    static createFractalNoise(fractalType: number | null, noiseType: number | null, invert: boolean | null, contrast: number | null, brightness: number | null, overflow: number | null, transformRotation: number | null, transformUniformScaling: boolean | null, transformScale: number | null, transformScaleWidth: number | null, transformScaleHeight: number | null, transformOffset: Vector2 | null, transformPerspectiveOffset: boolean | null, complexity: number | null, subSettingsSubInfluence: number | null, subSettingsSubScaling: number | null, subSettingsSubRotation: number | null, subSettingsSubOffset: Vector2 | null, subSettingsCenterSubscale: boolean | null, evolution: number | null, evolutionOptionsCycleEvolution: boolean | null, evolutionOptionsCycle: number | null, evolutionOptionsSeed: number | null, opacity: number | null, blendingMode: number | null, blend: number | null): Effect;
    /**
     * Create a configured `Fractal Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fractal Noise` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createFractalNoise(options: CreateFractalNoiseOptions): Effect;
    /**
     * Create a configured `Fractal Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fractal Noise` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createFractalNoise(...args: unknown[]): Effect {
        const options: CreateFractalNoiseOptions =
            args.length === 1 && isCreateFractalNoiseOptions(args[0])
            ? args[0]
            : args.length === 26
            ? ({ fractalType: args[0], noiseType: args[1], invert: args[2], contrast: args[3], brightness: args[4], overflow: args[5], transformRotation: args[6], transformUniformScaling: args[7], transformScale: args[8], transformScaleWidth: args[9], transformScaleHeight: args[10], transformOffset: args[11], transformPerspectiveOffset: args[12], complexity: args[13], subSettingsSubInfluence: args[14], subSettingsSubScaling: args[15], subSettingsSubRotation: args[16], subSettingsSubOffset: args[17], subSettingsCenterSubscale: args[18], evolution: args[19], evolutionOptionsCycleEvolution: args[20], evolutionOptionsCycle: args[21], evolutionOptionsSeed: args[22], opacity: args[23], blendingMode: args[24], blend: args[25] } as CreateFractalNoiseOptions)
            : (() => {
                  throw new TypeError(`createFractalNoise: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new NoiseGrainEffectsAPI(this.configuration).createFractalNoise(options));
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
     * @returns The configured effect model
     */
    static createMatchGrain(viewingMode: number | null, noiseSourceLayer: number | null, previewRegionCenter: Vector2 | null, previewRegionWidth: number | null, previewRegionHeight: number | null, previewRegionShowBox: boolean | null, previewRegionBoxColor: Color4 | null, compensateForExistingNoise: number | null, tweakingIntensity: number | null, tweakingSize: number | null, tweakingSoftness: number | null, tweakingAspectRatio: number | null, tweakingChannelIntensitiesRedIntensity: number | null, tweakingChannelIntensitiesGreenIntensity: number | null, tweakingChannelIntensitiesBlueIntensity: number | null, tweakingChannelSizeRedSize: number | null, tweakingChannelSizeGreenSize: number | null, tweakingChannelSizeBlueSize: number | null, colorMonochromatic: boolean | null, colorSaturation: number | null, colorTintAmount: number | null, colorTintColor: Color4 | null, colorRedBalance: number | null, colorGreenBalance: number | null, colorBlueBalance: number | null, applicationBlendingMode: number | null, applicationShadows: number | null, applicationMidtones: number | null, applicationHighlights: number | null, applicationMidpoint: number | null, applicationChannelBalanceRedShadows: number | null, applicationChannelBalanceRedMidtones: number | null, applicationChannelBalanceRedHighlights: number | null, applicationChannelBalanceGreenShadows: number | null, applicationChannelBalanceGreenMidtones: number | null, applicationChannelBalanceGreenHighlights: number | null, applicationChannelBalanceBlueShadows: number | null, applicationChannelBalanceBlueMidtones: number | null, applicationChannelBalanceBlueHighlights: number | null, samplingSourceFrame: number | null, samplingNumberOfSamples: number | null, samplingSampleSize: number | null, samplingSampleBoxColor: Color4 | null, samplingSamplingProcess: number | null, samplingNoiseSamplePointsPoint1: Vector2 | null, samplingNoiseSamplePointsPoint2: Vector2 | null, samplingNoiseSamplePointsPoint3: Vector2 | null, samplingNoiseSamplePointsPoint4: Vector2 | null, samplingNoiseSamplePointsPoint5: Vector2 | null, samplingNoiseSamplePointsPoint6: Vector2 | null, samplingNoiseSamplePointsPoint7: Vector2 | null, samplingNoiseSamplePointsPoint8: Vector2 | null, samplingNoiseSamplePointsPoint9: Vector2 | null, samplingNoiseSamplePointsPoint10: Vector2 | null, samplingIntensityIntensity1: number | null, samplingIntensityIntensity2: number | null, samplingIntensityIntensity3: number | null, samplingIntensityIntensity4: number | null, samplingIntensityIntensity5: number | null, samplingIntensityIntensity6: number | null, samplingIntensityIntensity7: number | null, samplingIntensityIntensity8: number | null, samplingIntensityIntensity9: number | null, samplingIntensityIntensity10: number | null, animationAnimationSpeed: number | null, animationAnimateSmoothly: boolean | null, animationRandomSeed: number | null, blendWithOriginalAmount: number | null, blendWithOriginalCombineMatchAndMaskUsing: number | null, blendWithOriginalBlurMatte: number | null, blendWithOriginalColorMatchingMatchColorUsing: number | null, blendWithOriginalColorMatchingMatchingColor: Color4 | null, blendWithOriginalColorMatchingMatchingTolerance: number | null, blendWithOriginalColorMatchingMatchingSoftness: number | null, blendWithOriginalColorMatchingInvertMatch: boolean | null, blendWithOriginalMaskingLayerMaskLayer: number | null, blendWithOriginalMaskingLayerMaskingMode: number | null, blendWithOriginalMaskingLayerIfMaskSizeDiffers: number | null): Effect;
    /**
     * Create a configured `Match Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Match Grain` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createMatchGrain(options: CreateMatchGrainOptions): Effect;
    /**
     * Create a configured `Match Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Match Grain` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createMatchGrain(...args: unknown[]): Effect {
        const options: CreateMatchGrainOptions =
            args.length === 1 && isCreateMatchGrainOptions(args[0])
            ? args[0]
            : args.length === 78
            ? ({ viewingMode: args[0], noiseSourceLayer: args[1], previewRegionCenter: args[2], previewRegionWidth: args[3], previewRegionHeight: args[4], previewRegionShowBox: args[5], previewRegionBoxColor: args[6], compensateForExistingNoise: args[7], tweakingIntensity: args[8], tweakingSize: args[9], tweakingSoftness: args[10], tweakingAspectRatio: args[11], tweakingChannelIntensitiesRedIntensity: args[12], tweakingChannelIntensitiesGreenIntensity: args[13], tweakingChannelIntensitiesBlueIntensity: args[14], tweakingChannelSizeRedSize: args[15], tweakingChannelSizeGreenSize: args[16], tweakingChannelSizeBlueSize: args[17], colorMonochromatic: args[18], colorSaturation: args[19], colorTintAmount: args[20], colorTintColor: args[21], colorRedBalance: args[22], colorGreenBalance: args[23], colorBlueBalance: args[24], applicationBlendingMode: args[25], applicationShadows: args[26], applicationMidtones: args[27], applicationHighlights: args[28], applicationMidpoint: args[29], applicationChannelBalanceRedShadows: args[30], applicationChannelBalanceRedMidtones: args[31], applicationChannelBalanceRedHighlights: args[32], applicationChannelBalanceGreenShadows: args[33], applicationChannelBalanceGreenMidtones: args[34], applicationChannelBalanceGreenHighlights: args[35], applicationChannelBalanceBlueShadows: args[36], applicationChannelBalanceBlueMidtones: args[37], applicationChannelBalanceBlueHighlights: args[38], samplingSourceFrame: args[39], samplingNumberOfSamples: args[40], samplingSampleSize: args[41], samplingSampleBoxColor: args[42], samplingSamplingProcess: args[43], samplingNoiseSamplePointsPoint1: args[44], samplingNoiseSamplePointsPoint2: args[45], samplingNoiseSamplePointsPoint3: args[46], samplingNoiseSamplePointsPoint4: args[47], samplingNoiseSamplePointsPoint5: args[48], samplingNoiseSamplePointsPoint6: args[49], samplingNoiseSamplePointsPoint7: args[50], samplingNoiseSamplePointsPoint8: args[51], samplingNoiseSamplePointsPoint9: args[52], samplingNoiseSamplePointsPoint10: args[53], samplingIntensityIntensity1: args[54], samplingIntensityIntensity2: args[55], samplingIntensityIntensity3: args[56], samplingIntensityIntensity4: args[57], samplingIntensityIntensity5: args[58], samplingIntensityIntensity6: args[59], samplingIntensityIntensity7: args[60], samplingIntensityIntensity8: args[61], samplingIntensityIntensity9: args[62], samplingIntensityIntensity10: args[63], animationAnimationSpeed: args[64], animationAnimateSmoothly: args[65], animationRandomSeed: args[66], blendWithOriginalAmount: args[67], blendWithOriginalCombineMatchAndMaskUsing: args[68], blendWithOriginalBlurMatte: args[69], blendWithOriginalColorMatchingMatchColorUsing: args[70], blendWithOriginalColorMatchingMatchingColor: args[71], blendWithOriginalColorMatchingMatchingTolerance: args[72], blendWithOriginalColorMatchingMatchingSoftness: args[73], blendWithOriginalColorMatchingInvertMatch: args[74], blendWithOriginalMaskingLayerMaskLayer: args[75], blendWithOriginalMaskingLayerMaskingMode: args[76], blendWithOriginalMaskingLayerIfMaskSizeDiffers: args[77] } as CreateMatchGrainOptions)
            : (() => {
                  throw new TypeError(`createMatchGrain: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new NoiseGrainEffectsAPI(this.configuration).createMatchGrain(options));
    }

    /**
     * Create a configured `Median` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..255].
     * @param operateOnAlpha Operate On Alpha Channel.
     *
     * @returns The configured effect model
     */
    static createMedian(radius: number | null, operateOnAlpha: boolean | null): Effect;
    /**
     * Create a configured `Median` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Median` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createMedian(options: CreateMedianOptions): Effect;
    /**
     * Create a configured `Median` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Median` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createMedian(...args: unknown[]): Effect {
        const options: CreateMedianOptions =
            args.length === 1 && isCreateMedianOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ radius: args[0], operateOnAlpha: args[1] } as CreateMedianOptions)
            : (() => {
                  throw new TypeError(`createMedian: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new NoiseGrainEffectsAPI(this.configuration).createMedian(options));
    }

    /**
     * Create a configured `Median (Legacy)` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..255].
     * @param operateOnAlphaChannel Operate On Alpha Channel.
     *
     * @returns The configured effect model
     */
    static createMedianLegacy(radius: number | null, operateOnAlphaChannel: boolean | null): Effect;
    /**
     * Create a configured `Median (Legacy)` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Median (Legacy)` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createMedianLegacy(options: CreateMedianLegacyOptions): Effect;
    /**
     * Create a configured `Median (Legacy)` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Median (Legacy)` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createMedianLegacy(...args: unknown[]): Effect {
        const options: CreateMedianLegacyOptions =
            args.length === 1 && isCreateMedianLegacyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ radius: args[0], operateOnAlphaChannel: args[1] } as CreateMedianLegacyOptions)
            : (() => {
                  throw new TypeError(`createMedianLegacy: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new NoiseGrainEffectsAPI(this.configuration).createMedianLegacy(options));
    }

    /**
     * Create a configured `Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Amount of Noise [range 0..100].
     * @param color Use Color Noise.
     * @param clip Clip Result Values.
     *
     * @returns The configured effect model
     */
    static createNoise(amount: number | null, color: boolean | null, clip: boolean | null): Effect;
    /**
     * Create a configured `Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Noise` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createNoise(options: CreateNoiseOptions): Effect;
    /**
     * Create a configured `Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Noise` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createNoise(...args: unknown[]): Effect {
        const options: CreateNoiseOptions =
            args.length === 1 && isCreateNoiseOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ amount: args[0], color: args[1], clip: args[2] } as CreateNoiseOptions)
            : (() => {
                  throw new TypeError(`createNoise: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new NoiseGrainEffectsAPI(this.configuration).createNoise(options));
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
     * @returns The configured effect model
     */
    static createNoiseAlpha(noise: number | null, amount: number | null, originalAlpha: number | null, overflow: number | null, randomSeed: number | null, noisePhase: number | null, noiseOptionsCycleNoise: boolean | null, noiseOptionsCycle: number | null): Effect;
    /**
     * Create a configured `Noise Alpha` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Noise Alpha` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createNoiseAlpha(options: CreateNoiseAlphaOptions): Effect;
    /**
     * Create a configured `Noise Alpha` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Noise Alpha` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createNoiseAlpha(...args: unknown[]): Effect {
        const options: CreateNoiseAlphaOptions =
            args.length === 1 && isCreateNoiseAlphaOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ noise: args[0], amount: args[1], originalAlpha: args[2], overflow: args[3], randomSeed: args[4], noisePhase: args[5], noiseOptionsCycleNoise: args[6], noiseOptionsCycle: args[7] } as CreateNoiseAlphaOptions)
            : (() => {
                  throw new TypeError(`createNoiseAlpha: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new NoiseGrainEffectsAPI(this.configuration).createNoiseAlpha(options));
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
     * @returns The configured effect model
     */
    static createNoiseHLS(noise: number | null, hue: number | null, lightness: number | null, saturation: number | null, grainSize: number | null, noisePhase: number | null): Effect;
    /**
     * Create a configured `Noise HLS` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Noise HLS` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createNoiseHLS(options: CreateNoiseHLSOptions): Effect;
    /**
     * Create a configured `Noise HLS` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Noise HLS` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createNoiseHLS(...args: unknown[]): Effect {
        const options: CreateNoiseHLSOptions =
            args.length === 1 && isCreateNoiseHLSOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ noise: args[0], hue: args[1], lightness: args[2], saturation: args[3], grainSize: args[4], noisePhase: args[5] } as CreateNoiseHLSOptions)
            : (() => {
                  throw new TypeError(`createNoiseHLS: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new NoiseGrainEffectsAPI(this.configuration).createNoiseHLS(options));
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
     * @returns The configured effect model
     */
    static createNoiseHLSAuto(noise: number | null, hue: number | null, lightness: number | null, saturation: number | null, grainSize: number | null, noiseAnimationSpeed: number | null): Effect;
    /**
     * Create a configured `Noise HLS Auto` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Noise HLS Auto` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createNoiseHLSAuto(options: CreateNoiseHLSAutoOptions): Effect;
    /**
     * Create a configured `Noise HLS Auto` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Noise HLS Auto` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createNoiseHLSAuto(...args: unknown[]): Effect {
        const options: CreateNoiseHLSAutoOptions =
            args.length === 1 && isCreateNoiseHLSAutoOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ noise: args[0], hue: args[1], lightness: args[2], saturation: args[3], grainSize: args[4], noiseAnimationSpeed: args[5] } as CreateNoiseHLSAutoOptions)
            : (() => {
                  throw new TypeError(`createNoiseHLSAuto: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new NoiseGrainEffectsAPI(this.configuration).createNoiseHLSAuto(options));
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
     * @returns The configured effect model
     */
    static createRemoveGrain(viewingMode: number | null, previewRegionCenter: Vector2 | null, previewRegionWidth: number | null, previewRegionHeight: number | null, previewRegionShowBox: boolean | null, previewRegionBoxColor: Color4 | null, noiseReductionSettingsNoiseReduction: number | null, noiseReductionSettingsPasses: number | null, noiseReductionSettingsMode: number | null, noiseReductionSettingsChannelNoiseReductionRedNoiseReduction: number | null, noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction: number | null, noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction: number | null, fineTuningChromaSuppression: number | null, fineTuningTexture: number | null, fineTuningNoiseSizeBias: number | null, fineTuningCleanSolidAreas: number | null, temporalFilteringEnabled: boolean | null, temporalFilteringAmount: number | null, temporalFilteringMotionSensitivity: number | null, unsharpMaskAmount: number | null, unsharpMaskRadius: number | null, unsharpMaskThreshold: number | null, samplingSourceFrame: number | null, samplingNumberOfSamples: number | null, samplingSampleSize: number | null, samplingSampleBoxColor: Color4 | null, samplingSamplingProcess: number | null, samplingNoiseSamplePointsPoint1: Vector2 | null, samplingNoiseSamplePointsPoint2: Vector2 | null, samplingNoiseSamplePointsPoint3: Vector2 | null, samplingNoiseSamplePointsPoint4: Vector2 | null, samplingNoiseSamplePointsPoint5: Vector2 | null, samplingNoiseSamplePointsPoint6: Vector2 | null, samplingNoiseSamplePointsPoint7: Vector2 | null, samplingNoiseSamplePointsPoint8: Vector2 | null, samplingNoiseSamplePointsPoint9: Vector2 | null, samplingNoiseSamplePointsPoint10: Vector2 | null, blendWithOriginalAmount: number | null, blendWithOriginalCombineMatchAndMaskUsing: number | null, blendWithOriginalBlurMatte: number | null, blendWithOriginalColorMatchingMatchColorUsing: number | null, blendWithOriginalColorMatchingMatchingColor: Color4 | null, blendWithOriginalColorMatchingMatchingTolerance: number | null, blendWithOriginalColorMatchingMatchingSoftness: number | null, blendWithOriginalColorMatchingInvertMatch: boolean | null, blendWithOriginalMaskingLayerMaskLayer: number | null, blendWithOriginalMaskingLayerMaskingMode: number | null, blendWithOriginalMaskingLayerIfMaskSizeDiffers: number | null): Effect;
    /**
     * Create a configured `Remove Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Remove Grain` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createRemoveGrain(options: CreateRemoveGrainOptions): Effect;
    /**
     * Create a configured `Remove Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Remove Grain` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createRemoveGrain(...args: unknown[]): Effect {
        const options: CreateRemoveGrainOptions =
            args.length === 1 && isCreateRemoveGrainOptions(args[0])
            ? args[0]
            : args.length === 48
            ? ({ viewingMode: args[0], previewRegionCenter: args[1], previewRegionWidth: args[2], previewRegionHeight: args[3], previewRegionShowBox: args[4], previewRegionBoxColor: args[5], noiseReductionSettingsNoiseReduction: args[6], noiseReductionSettingsPasses: args[7], noiseReductionSettingsMode: args[8], noiseReductionSettingsChannelNoiseReductionRedNoiseReduction: args[9], noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction: args[10], noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction: args[11], fineTuningChromaSuppression: args[12], fineTuningTexture: args[13], fineTuningNoiseSizeBias: args[14], fineTuningCleanSolidAreas: args[15], temporalFilteringEnabled: args[16], temporalFilteringAmount: args[17], temporalFilteringMotionSensitivity: args[18], unsharpMaskAmount: args[19], unsharpMaskRadius: args[20], unsharpMaskThreshold: args[21], samplingSourceFrame: args[22], samplingNumberOfSamples: args[23], samplingSampleSize: args[24], samplingSampleBoxColor: args[25], samplingSamplingProcess: args[26], samplingNoiseSamplePointsPoint1: args[27], samplingNoiseSamplePointsPoint2: args[28], samplingNoiseSamplePointsPoint3: args[29], samplingNoiseSamplePointsPoint4: args[30], samplingNoiseSamplePointsPoint5: args[31], samplingNoiseSamplePointsPoint6: args[32], samplingNoiseSamplePointsPoint7: args[33], samplingNoiseSamplePointsPoint8: args[34], samplingNoiseSamplePointsPoint9: args[35], samplingNoiseSamplePointsPoint10: args[36], blendWithOriginalAmount: args[37], blendWithOriginalCombineMatchAndMaskUsing: args[38], blendWithOriginalBlurMatte: args[39], blendWithOriginalColorMatchingMatchColorUsing: args[40], blendWithOriginalColorMatchingMatchingColor: args[41], blendWithOriginalColorMatchingMatchingTolerance: args[42], blendWithOriginalColorMatchingMatchingSoftness: args[43], blendWithOriginalColorMatchingInvertMatch: args[44], blendWithOriginalMaskingLayerMaskLayer: args[45], blendWithOriginalMaskingLayerMaskingMode: args[46], blendWithOriginalMaskingLayerIfMaskSizeDiffers: args[47] } as CreateRemoveGrainOptions)
            : (() => {
                  throw new TypeError(`createRemoveGrain: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new NoiseGrainEffectsAPI(this.configuration).createRemoveGrain(options));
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
     * @returns The configured effect model
     */
    static createTurbulentNoise(fractalType: number | null, noiseType: number | null, invert: boolean | null, contrast: number | null, brightness: number | null, overflow: number | null, transformRotation: number | null, transformUniformScaling: boolean | null, transformScale: number | null, transformScaleWidth: number | null, transformScaleHeight: number | null, transformOffset: Vector2 | null, transformPerspectiveOffset: boolean | null, complexity: number | null, subSettingsSubInfluence: number | null, subSettingsSubScaling: number | null, evolution: number | null, evolutionOptionsTurbulenceFactor: number | null, evolutionOptionsRandomSeed: number | null, opacity: number | null, blendingMode: number | null, blend: number | null): Effect;
    /**
     * Create a configured `Turbulent Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Turbulent Noise` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createTurbulentNoise(options: CreateTurbulentNoiseOptions): Effect;
    /**
     * Create a configured `Turbulent Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Turbulent Noise` Noise & Grain effect.
     *
     * @returns The configured effect model
     */
    static createTurbulentNoise(...args: unknown[]): Effect {
        const options: CreateTurbulentNoiseOptions =
            args.length === 1 && isCreateTurbulentNoiseOptions(args[0])
            ? args[0]
            : args.length === 22
            ? ({ fractalType: args[0], noiseType: args[1], invert: args[2], contrast: args[3], brightness: args[4], overflow: args[5], transformRotation: args[6], transformUniformScaling: args[7], transformScale: args[8], transformScaleWidth: args[9], transformScaleHeight: args[10], transformOffset: args[11], transformPerspectiveOffset: args[12], complexity: args[13], subSettingsSubInfluence: args[14], subSettingsSubScaling: args[15], evolution: args[16], evolutionOptionsTurbulenceFactor: args[17], evolutionOptionsRandomSeed: args[18], opacity: args[19], blendingMode: args[20], blend: args[21] } as CreateTurbulentNoiseOptions)
            : (() => {
                  throw new TypeError(`createTurbulentNoise: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new NoiseGrainEffectsAPI(this.configuration).createTurbulentNoise(options));
    }
}
