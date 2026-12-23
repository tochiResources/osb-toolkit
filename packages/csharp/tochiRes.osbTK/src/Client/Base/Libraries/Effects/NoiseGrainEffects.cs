#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `NoiseGrainEffects` base client.
/// </summary>
public abstract class NoiseGrainEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `NoiseGrainEffects` API client bound to the stateless native bridge.</summary>
    protected static NoiseGrainEffectsAPI Api =>
        new NoiseGrainEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Add Grain` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="viewingMode">Viewing Mode (0: Preview, 1: Blending Matte, 2: Final Output).</param>
    /// <param name="preset">Preset (0: None, 1: Fine 35mm, 2: Coarse 16mm, 3: Vintage 8mm, 4: Video Noise, 5: Monochrome High Speed).</param>
    /// <param name="previewRegionCenter">Center.</param>
    /// <param name="previewRegionWidth">Width [range 1..10000].</param>
    /// <param name="previewRegionHeight">Height [range 1..10000].</param>
    /// <param name="previewRegionShowBox">Show Box.</param>
    /// <param name="previewRegionBoxColor">Box Color.</param>
    /// <param name="tweakingIntensity">Intensity [range 0..100].</param>
    /// <param name="tweakingSize">Size [range 0.05..100].</param>
    /// <param name="tweakingSoftness">Softness [range 0..100].</param>
    /// <param name="tweakingAspectRatio">Aspect Ratio [range 0.05..20].</param>
    /// <param name="tweakingChannelIntensitiesRedIntensity">Red Intensity [range 0..10].</param>
    /// <param name="tweakingChannelIntensitiesGreenIntensity">Green Intensity [range 0..10].</param>
    /// <param name="tweakingChannelIntensitiesBlueIntensity">Blue Intensity [range 0..10].</param>
    /// <param name="tweakingChannelSizeRedSize">Red Size [range 0..10].</param>
    /// <param name="tweakingChannelSizeGreenSize">Green Size [range 0..10].</param>
    /// <param name="tweakingChannelSizeBlueSize">Blue Size [range 0..10].</param>
    /// <param name="colorMonochromatic">Monochromatic.</param>
    /// <param name="colorSaturation">Saturation [range 0..10].</param>
    /// <param name="colorTintAmount">Tint Amount [range 0..1].</param>
    /// <param name="colorTintColor">Tint Color.</param>
    /// <param name="colorRedBalance">Red Balance [range 0..10].</param>
    /// <param name="colorGreenBalance">Green Balance [range 0..10].</param>
    /// <param name="colorBlueBalance">Blue Balance [range 0..10].</param>
    /// <param name="applicationBlendingMode">Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).</param>
    /// <param name="applicationShadows">Shadows [range 0..10].</param>
    /// <param name="applicationMidtones">Midtones [range 0..10].</param>
    /// <param name="applicationHighlights">Highlights [range 0..10].</param>
    /// <param name="applicationMidpoint">Midpoint [range 0..1].</param>
    /// <param name="applicationChannelBalanceRedShadows">Red Shadows [range 0..10].</param>
    /// <param name="applicationChannelBalanceRedMidtones">Red Midtones [range 0..10].</param>
    /// <param name="applicationChannelBalanceRedHighlights">Red Highlights [range 0..10].</param>
    /// <param name="applicationChannelBalanceGreenShadows">Green Shadows [range 0..10].</param>
    /// <param name="applicationChannelBalanceGreenMidtones">Green Midtones [range 0..10].</param>
    /// <param name="applicationChannelBalanceGreenHighlights">Green Highlights [range 0..10].</param>
    /// <param name="applicationChannelBalanceBlueShadows">Blue Shadows [range 0..10].</param>
    /// <param name="applicationChannelBalanceBlueMidtones">Blue Midtones [range 0..10].</param>
    /// <param name="applicationChannelBalanceBlueHighlights">Blue Highlights [range 0..10].</param>
    /// <param name="animationAnimationSpeed">Animation Speed [range 0..100].</param>
    /// <param name="animationAnimateSmoothly">Animate Smoothly.</param>
    /// <param name="animationRandomSeed">Random Seed [range 0..100000].</param>
    /// <param name="blendWithOriginalAmount">Amount [range 0..100].</param>
    /// <param name="blendWithOriginalCombineMatchAndMaskUsing">Combine Match and Mask Using (0: Add, 1: Multiply).</param>
    /// <param name="blendWithOriginalBlurMatte">Blur Matte [range 0..1000].</param>
    /// <param name="blendWithOriginalColorMatchingMatchColorUsing">Match Color Using (0: RGB, 1: Hue, 2: Chroma).</param>
    /// <param name="blendWithOriginalColorMatchingMatchingColor">Matching Color.</param>
    /// <param name="blendWithOriginalColorMatchingMatchingTolerance">Matching Tolerance [range 0..100].</param>
    /// <param name="blendWithOriginalColorMatchingMatchingSoftness">Matching Softness [range 0..100].</param>
    /// <param name="blendWithOriginalColorMatchingInvertMatch">Invert Match.</param>
    /// <param name="blendWithOriginalMaskingLayerMaskLayer">Mask Layer.</param>
    /// <param name="blendWithOriginalMaskingLayerMaskingMode">Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).</param>
    /// <param name="blendWithOriginalMaskingLayerIfMaskSizeDiffers">If Mask Size Differs (0: Center, 1: Stretch to Fit).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAddGrain(int? viewingMode, int? preset, Model.Vector2 previewRegionCenter, double? previewRegionWidth, double? previewRegionHeight, bool? previewRegionShowBox, Model.Color4 previewRegionBoxColor, double? tweakingIntensity, double? tweakingSize, double? tweakingSoftness, double? tweakingAspectRatio, double? tweakingChannelIntensitiesRedIntensity, double? tweakingChannelIntensitiesGreenIntensity, double? tweakingChannelIntensitiesBlueIntensity, double? tweakingChannelSizeRedSize, double? tweakingChannelSizeGreenSize, double? tweakingChannelSizeBlueSize, bool? colorMonochromatic, double? colorSaturation, double? colorTintAmount, Model.Color4 colorTintColor, double? colorRedBalance, double? colorGreenBalance, double? colorBlueBalance, int? applicationBlendingMode, double? applicationShadows, double? applicationMidtones, double? applicationHighlights, double? applicationMidpoint, double? applicationChannelBalanceRedShadows, double? applicationChannelBalanceRedMidtones, double? applicationChannelBalanceRedHighlights, double? applicationChannelBalanceGreenShadows, double? applicationChannelBalanceGreenMidtones, double? applicationChannelBalanceGreenHighlights, double? applicationChannelBalanceBlueShadows, double? applicationChannelBalanceBlueMidtones, double? applicationChannelBalanceBlueHighlights, double? animationAnimationSpeed, bool? animationAnimateSmoothly, double? animationRandomSeed, double? blendWithOriginalAmount, int? blendWithOriginalCombineMatchAndMaskUsing, double? blendWithOriginalBlurMatte, int? blendWithOriginalColorMatchingMatchColorUsing, Model.Color4 blendWithOriginalColorMatchingMatchingColor, double? blendWithOriginalColorMatchingMatchingTolerance, double? blendWithOriginalColorMatchingMatchingSoftness, bool? blendWithOriginalColorMatchingInvertMatch, int? blendWithOriginalMaskingLayerMaskLayer, int? blendWithOriginalMaskingLayerMaskingMode, int? blendWithOriginalMaskingLayerIfMaskSizeDiffers) =>
        CreateAddGrain(new CreateAddGrainOptions { ViewingMode = viewingMode, Preset = preset, PreviewRegionCenter = previewRegionCenter, PreviewRegionWidth = previewRegionWidth, PreviewRegionHeight = previewRegionHeight, PreviewRegionShowBox = previewRegionShowBox, PreviewRegionBoxColor = previewRegionBoxColor, TweakingIntensity = tweakingIntensity, TweakingSize = tweakingSize, TweakingSoftness = tweakingSoftness, TweakingAspectRatio = tweakingAspectRatio, TweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity, TweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity, TweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity, TweakingChannelSizeRedSize = tweakingChannelSizeRedSize, TweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize, TweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize, ColorMonochromatic = colorMonochromatic, ColorSaturation = colorSaturation, ColorTintAmount = colorTintAmount, ColorTintColor = colorTintColor, ColorRedBalance = colorRedBalance, ColorGreenBalance = colorGreenBalance, ColorBlueBalance = colorBlueBalance, ApplicationBlendingMode = applicationBlendingMode, ApplicationShadows = applicationShadows, ApplicationMidtones = applicationMidtones, ApplicationHighlights = applicationHighlights, ApplicationMidpoint = applicationMidpoint, ApplicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows, ApplicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones, ApplicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights, ApplicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows, ApplicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones, ApplicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights, ApplicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows, ApplicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones, ApplicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights, AnimationAnimationSpeed = animationAnimationSpeed, AnimationAnimateSmoothly = animationAnimateSmoothly, AnimationRandomSeed = animationRandomSeed, BlendWithOriginalAmount = blendWithOriginalAmount, BlendWithOriginalCombineMatchAndMaskUsing = blendWithOriginalCombineMatchAndMaskUsing, BlendWithOriginalBlurMatte = blendWithOriginalBlurMatte, BlendWithOriginalColorMatchingMatchColorUsing = blendWithOriginalColorMatchingMatchColorUsing, BlendWithOriginalColorMatchingMatchingColor = blendWithOriginalColorMatchingMatchingColor, BlendWithOriginalColorMatchingMatchingTolerance = blendWithOriginalColorMatchingMatchingTolerance, BlendWithOriginalColorMatchingMatchingSoftness = blendWithOriginalColorMatchingMatchingSoftness, BlendWithOriginalColorMatchingInvertMatch = blendWithOriginalColorMatchingInvertMatch, BlendWithOriginalMaskingLayerMaskLayer = blendWithOriginalMaskingLayerMaskLayer, BlendWithOriginalMaskingLayerMaskingMode = blendWithOriginalMaskingLayerMaskingMode, BlendWithOriginalMaskingLayerIfMaskSizeDiffers = blendWithOriginalMaskingLayerIfMaskSizeDiffers });

    /// <summary>
    /// Create a configured `Add Grain` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Add Grain` Noise &amp; Grain effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAddGrain(CreateAddGrainOptions options) => Api.CreateAddGrain(new Model.CreateAddGrainRequest(animationAnimateSmoothly: options.AnimationAnimateSmoothly, animationAnimationSpeed: options.AnimationAnimationSpeed, animationRandomSeed: options.AnimationRandomSeed, applicationBlendingMode: options.ApplicationBlendingMode, applicationChannelBalanceBlueHighlights: options.ApplicationChannelBalanceBlueHighlights, applicationChannelBalanceBlueMidtones: options.ApplicationChannelBalanceBlueMidtones, applicationChannelBalanceBlueShadows: options.ApplicationChannelBalanceBlueShadows, applicationChannelBalanceGreenHighlights: options.ApplicationChannelBalanceGreenHighlights, applicationChannelBalanceGreenMidtones: options.ApplicationChannelBalanceGreenMidtones, applicationChannelBalanceGreenShadows: options.ApplicationChannelBalanceGreenShadows, applicationChannelBalanceRedHighlights: options.ApplicationChannelBalanceRedHighlights, applicationChannelBalanceRedMidtones: options.ApplicationChannelBalanceRedMidtones, applicationChannelBalanceRedShadows: options.ApplicationChannelBalanceRedShadows, applicationHighlights: options.ApplicationHighlights, applicationMidpoint: options.ApplicationMidpoint, applicationMidtones: options.ApplicationMidtones, applicationShadows: options.ApplicationShadows, blendWithOriginalAmount: options.BlendWithOriginalAmount, blendWithOriginalBlurMatte: options.BlendWithOriginalBlurMatte, blendWithOriginalColorMatchingInvertMatch: options.BlendWithOriginalColorMatchingInvertMatch, blendWithOriginalColorMatchingMatchColorUsing: options.BlendWithOriginalColorMatchingMatchColorUsing, blendWithOriginalColorMatchingMatchingColor: options.BlendWithOriginalColorMatchingMatchingColor, blendWithOriginalColorMatchingMatchingSoftness: options.BlendWithOriginalColorMatchingMatchingSoftness, blendWithOriginalColorMatchingMatchingTolerance: options.BlendWithOriginalColorMatchingMatchingTolerance, blendWithOriginalCombineMatchAndMaskUsing: options.BlendWithOriginalCombineMatchAndMaskUsing, blendWithOriginalMaskingLayerIfMaskSizeDiffers: options.BlendWithOriginalMaskingLayerIfMaskSizeDiffers, blendWithOriginalMaskingLayerMaskLayer: options.BlendWithOriginalMaskingLayerMaskLayer, blendWithOriginalMaskingLayerMaskingMode: options.BlendWithOriginalMaskingLayerMaskingMode, colorBlueBalance: options.ColorBlueBalance, colorGreenBalance: options.ColorGreenBalance, colorMonochromatic: options.ColorMonochromatic, colorRedBalance: options.ColorRedBalance, colorSaturation: options.ColorSaturation, colorTintAmount: options.ColorTintAmount, colorTintColor: options.ColorTintColor, preset: options.Preset, previewRegionBoxColor: options.PreviewRegionBoxColor, previewRegionCenter: options.PreviewRegionCenter, previewRegionHeight: options.PreviewRegionHeight, previewRegionShowBox: options.PreviewRegionShowBox, previewRegionWidth: options.PreviewRegionWidth, tweakingAspectRatio: options.TweakingAspectRatio, tweakingChannelIntensitiesBlueIntensity: options.TweakingChannelIntensitiesBlueIntensity, tweakingChannelIntensitiesGreenIntensity: options.TweakingChannelIntensitiesGreenIntensity, tweakingChannelIntensitiesRedIntensity: options.TweakingChannelIntensitiesRedIntensity, tweakingChannelSizeBlueSize: options.TweakingChannelSizeBlueSize, tweakingChannelSizeGreenSize: options.TweakingChannelSizeGreenSize, tweakingChannelSizeRedSize: options.TweakingChannelSizeRedSize, tweakingIntensity: options.TweakingIntensity, tweakingSize: options.TweakingSize, tweakingSoftness: options.TweakingSoftness, viewingMode: options.ViewingMode));

    /// <summary>
    /// Create a configured `Curl Noise` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="view">View (0: Final Output, 1: Flow Field).</param>
    /// <param name="displacementAmount">Displacement Amount [range -1000..1000].</param>
    /// <param name="scale">Scale [range 1..10000].</param>
    /// <param name="rotation">Rotation.</param>
    /// <param name="offset">Offset Turbulence.</param>
    /// <param name="complexity">Complexity [range 1..20].</param>
    /// <param name="evolution">Evolution.</param>
    /// <param name="steps">Flow Steps [range 1..16].</param>
    /// <param name="edgeBehavior">Edge Behavior (0: Clamp, 1: Wrap).</param>
    /// <param name="randomSeed">Random Seed [range 0..100000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCurlNoise(int? view, double? displacementAmount, double? scale, double? rotation, Model.Vector2 offset, double? complexity, double? evolution, double? steps, int? edgeBehavior, double? randomSeed) =>
        CreateCurlNoise(new CreateCurlNoiseOptions { View = view, DisplacementAmount = displacementAmount, Scale = scale, Rotation = rotation, Offset = offset, Complexity = complexity, Evolution = evolution, Steps = steps, EdgeBehavior = edgeBehavior, RandomSeed = randomSeed });

    /// <summary>
    /// Create a configured `Curl Noise` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Curl Noise` Noise &amp; Grain effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCurlNoise(CreateCurlNoiseOptions options) => Api.CreateCurlNoise(new Model.CreateCurlNoiseRequest(complexity: options.Complexity, displacementAmount: options.DisplacementAmount, edgeBehavior: options.EdgeBehavior, evolution: options.Evolution, offset: options.Offset, randomSeed: options.RandomSeed, rotation: options.Rotation, scale: options.Scale, steps: options.Steps, view: options.View));

    /// <summary>
    /// Create a configured `Dust &amp; Scratches` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="radius">Radius [range 0..255].</param>
    /// <param name="threshold">Threshold [range 0..255].</param>
    /// <param name="operateOnAlpha">Operate On Alpha Channel.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDustScratches(double? radius, double? threshold, bool? operateOnAlpha) =>
        CreateDustScratches(new CreateDustScratchesOptions { Radius = radius, Threshold = threshold, OperateOnAlpha = operateOnAlpha });

    /// <summary>
    /// Create a configured `Dust &amp; Scratches` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Dust &amp; Scratches` Noise &amp; Grain effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDustScratches(CreateDustScratchesOptions options) => Api.CreateDustScratches(new Model.CreateDustScratchesRequest(operateOnAlpha: options.OperateOnAlpha, radius: options.Radius, threshold: options.Threshold));

    /// <summary>
    /// Create a configured `Fractal Noise` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="fractalType">Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).</param>
    /// <param name="noiseType">Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).</param>
    /// <param name="invert">Invert.</param>
    /// <param name="contrast">Contrast [range 0..10000].</param>
    /// <param name="brightness">Brightness [range -10000..10000].</param>
    /// <param name="overflow">Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).</param>
    /// <param name="transformRotation">Rotation.</param>
    /// <param name="transformUniformScaling">Uniform Scaling.</param>
    /// <param name="transformScale">Scale [range 1..10000].</param>
    /// <param name="transformScaleWidth">Scale Width [range 1..10000].</param>
    /// <param name="transformScaleHeight">Scale Height [range 1..10000].</param>
    /// <param name="transformOffset">Offset Turbulence.</param>
    /// <param name="transformPerspectiveOffset">Perspective Offset.</param>
    /// <param name="complexity">Complexity [range 1..20].</param>
    /// <param name="subSettingsSubInfluence">Sub Influence (%) [range 0..100].</param>
    /// <param name="subSettingsSubScaling">Sub Scaling [range 10..10000].</param>
    /// <param name="subSettingsSubRotation">Sub Rotation.</param>
    /// <param name="subSettingsSubOffset">Sub Offset.</param>
    /// <param name="subSettingsCenterSubscale">Center Subscale.</param>
    /// <param name="evolution">Evolution.</param>
    /// <param name="evolutionOptionsCycleEvolution">Cycle Evolution.</param>
    /// <param name="evolutionOptionsCycle">Cycle (in Revolutions) [range 1..1000].</param>
    /// <param name="evolutionOptionsSeed">Random Seed [range 0..100000].</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="blendingMode">Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul).</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFractalNoise(int? fractalType, int? noiseType, bool? invert, double? contrast, double? brightness, int? overflow, double? transformRotation, bool? transformUniformScaling, double? transformScale, double? transformScaleWidth, double? transformScaleHeight, Model.Vector2 transformOffset, bool? transformPerspectiveOffset, double? complexity, double? subSettingsSubInfluence, double? subSettingsSubScaling, double? subSettingsSubRotation, Model.Vector2 subSettingsSubOffset, bool? subSettingsCenterSubscale, double? evolution, bool? evolutionOptionsCycleEvolution, double? evolutionOptionsCycle, double? evolutionOptionsSeed, double? opacity, int? blendingMode, double? blend) =>
        CreateFractalNoise(new CreateFractalNoiseOptions { FractalType = fractalType, NoiseType = noiseType, Invert = invert, Contrast = contrast, Brightness = brightness, Overflow = overflow, TransformRotation = transformRotation, TransformUniformScaling = transformUniformScaling, TransformScale = transformScale, TransformScaleWidth = transformScaleWidth, TransformScaleHeight = transformScaleHeight, TransformOffset = transformOffset, TransformPerspectiveOffset = transformPerspectiveOffset, Complexity = complexity, SubSettingsSubInfluence = subSettingsSubInfluence, SubSettingsSubScaling = subSettingsSubScaling, SubSettingsSubRotation = subSettingsSubRotation, SubSettingsSubOffset = subSettingsSubOffset, SubSettingsCenterSubscale = subSettingsCenterSubscale, Evolution = evolution, EvolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution, EvolutionOptionsCycle = evolutionOptionsCycle, EvolutionOptionsSeed = evolutionOptionsSeed, Opacity = opacity, BlendingMode = blendingMode, Blend = blend });

    /// <summary>
    /// Create a configured `Fractal Noise` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Fractal Noise` Noise &amp; Grain effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFractalNoise(CreateFractalNoiseOptions options) => Api.CreateFractalNoise(new Model.CreateFractalNoiseRequest(blend: options.Blend, blendingMode: options.BlendingMode, brightness: options.Brightness, complexity: options.Complexity, contrast: options.Contrast, evolution: options.Evolution, evolutionOptionsCycle: options.EvolutionOptionsCycle, evolutionOptionsCycleEvolution: options.EvolutionOptionsCycleEvolution, evolutionOptionsSeed: options.EvolutionOptionsSeed, fractalType: options.FractalType, invert: options.Invert, noiseType: options.NoiseType, opacity: options.Opacity, overflow: options.Overflow, subSettingsCenterSubscale: options.SubSettingsCenterSubscale, subSettingsSubInfluence: options.SubSettingsSubInfluence, subSettingsSubOffset: options.SubSettingsSubOffset, subSettingsSubRotation: options.SubSettingsSubRotation, subSettingsSubScaling: options.SubSettingsSubScaling, transformOffset: options.TransformOffset, transformPerspectiveOffset: options.TransformPerspectiveOffset, transformRotation: options.TransformRotation, transformScale: options.TransformScale, transformScaleHeight: options.TransformScaleHeight, transformScaleWidth: options.TransformScaleWidth, transformUniformScaling: options.TransformUniformScaling));

    /// <summary>
    /// Create a configured `Match Grain` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="viewingMode">Viewing Mode (0: Preview, 1: Noise Samples, 2: Compensation Samples, 3: Blending Matte, 4: Final Output).</param>
    /// <param name="noiseSourceLayer">Noise Source Layer.</param>
    /// <param name="previewRegionCenter">Center.</param>
    /// <param name="previewRegionWidth">Width [range 1..10000].</param>
    /// <param name="previewRegionHeight">Height [range 1..10000].</param>
    /// <param name="previewRegionShowBox">Show Box.</param>
    /// <param name="previewRegionBoxColor">Box Color.</param>
    /// <param name="compensateForExistingNoise">Compensate for Existing Noise [range 0..100].</param>
    /// <param name="tweakingIntensity">Intensity [range 0..100].</param>
    /// <param name="tweakingSize">Size [range 0.05..100].</param>
    /// <param name="tweakingSoftness">Softness [range 0..100].</param>
    /// <param name="tweakingAspectRatio">Aspect Ratio [range 0.05..20].</param>
    /// <param name="tweakingChannelIntensitiesRedIntensity">Red Intensity [range 0..10].</param>
    /// <param name="tweakingChannelIntensitiesGreenIntensity">Green Intensity [range 0..10].</param>
    /// <param name="tweakingChannelIntensitiesBlueIntensity">Blue Intensity [range 0..10].</param>
    /// <param name="tweakingChannelSizeRedSize">Red Size [range 0..10].</param>
    /// <param name="tweakingChannelSizeGreenSize">Green Size [range 0..10].</param>
    /// <param name="tweakingChannelSizeBlueSize">Blue Size [range 0..10].</param>
    /// <param name="colorMonochromatic">Monochromatic.</param>
    /// <param name="colorSaturation">Saturation [range 0..10].</param>
    /// <param name="colorTintAmount">Tint Amount [range 0..1].</param>
    /// <param name="colorTintColor">Tint Color.</param>
    /// <param name="colorRedBalance">Red Balance [range 0..10].</param>
    /// <param name="colorGreenBalance">Green Balance [range 0..10].</param>
    /// <param name="colorBlueBalance">Blue Balance [range 0..10].</param>
    /// <param name="applicationBlendingMode">Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).</param>
    /// <param name="applicationShadows">Shadows [range 0..10].</param>
    /// <param name="applicationMidtones">Midtones [range 0..10].</param>
    /// <param name="applicationHighlights">Highlights [range 0..10].</param>
    /// <param name="applicationMidpoint">Midpoint [range 0..1].</param>
    /// <param name="applicationChannelBalanceRedShadows">Red Shadows [range 0..10].</param>
    /// <param name="applicationChannelBalanceRedMidtones">Red Midtones [range 0..10].</param>
    /// <param name="applicationChannelBalanceRedHighlights">Red Highlights [range 0..10].</param>
    /// <param name="applicationChannelBalanceGreenShadows">Green Shadows [range 0..10].</param>
    /// <param name="applicationChannelBalanceGreenMidtones">Green Midtones [range 0..10].</param>
    /// <param name="applicationChannelBalanceGreenHighlights">Green Highlights [range 0..10].</param>
    /// <param name="applicationChannelBalanceBlueShadows">Blue Shadows [range 0..10].</param>
    /// <param name="applicationChannelBalanceBlueMidtones">Blue Midtones [range 0..10].</param>
    /// <param name="applicationChannelBalanceBlueHighlights">Blue Highlights [range 0..10].</param>
    /// <param name="samplingSourceFrame">Source Frame [range -1..100000].</param>
    /// <param name="samplingNumberOfSamples">Number of Samples [range 1..500].</param>
    /// <param name="samplingSampleSize">Sample Size [range 3..64].</param>
    /// <param name="samplingSampleBoxColor">Sample Box Color.</param>
    /// <param name="samplingSamplingProcess">Sampling Process (0: Automatic, 1: Manual).</param>
    /// <param name="samplingNoiseSamplePointsPoint1">1.</param>
    /// <param name="samplingNoiseSamplePointsPoint2">2.</param>
    /// <param name="samplingNoiseSamplePointsPoint3">3.</param>
    /// <param name="samplingNoiseSamplePointsPoint4">4.</param>
    /// <param name="samplingNoiseSamplePointsPoint5">5.</param>
    /// <param name="samplingNoiseSamplePointsPoint6">6.</param>
    /// <param name="samplingNoiseSamplePointsPoint7">7.</param>
    /// <param name="samplingNoiseSamplePointsPoint8">8.</param>
    /// <param name="samplingNoiseSamplePointsPoint9">9.</param>
    /// <param name="samplingNoiseSamplePointsPoint10">10.</param>
    /// <param name="samplingIntensityIntensity1">1 [range 0..10].</param>
    /// <param name="samplingIntensityIntensity2">2 [range 0..10].</param>
    /// <param name="samplingIntensityIntensity3">3 [range 0..10].</param>
    /// <param name="samplingIntensityIntensity4">4 [range 0..10].</param>
    /// <param name="samplingIntensityIntensity5">5 [range 0..10].</param>
    /// <param name="samplingIntensityIntensity6">6 [range 0..10].</param>
    /// <param name="samplingIntensityIntensity7">7 [range 0..10].</param>
    /// <param name="samplingIntensityIntensity8">8 [range 0..10].</param>
    /// <param name="samplingIntensityIntensity9">9 [range 0..10].</param>
    /// <param name="samplingIntensityIntensity10">10 [range 0..10].</param>
    /// <param name="animationAnimationSpeed">Animation Speed [range 0..100].</param>
    /// <param name="animationAnimateSmoothly">Animate Smoothly.</param>
    /// <param name="animationRandomSeed">Random Seed [range 0..100000].</param>
    /// <param name="blendWithOriginalAmount">Amount [range 0..100].</param>
    /// <param name="blendWithOriginalCombineMatchAndMaskUsing">Combine Match and Mask Using (0: Add, 1: Multiply).</param>
    /// <param name="blendWithOriginalBlurMatte">Blur Matte [range 0..1000].</param>
    /// <param name="blendWithOriginalColorMatchingMatchColorUsing">Match Color Using (0: RGB, 1: Hue, 2: Chroma).</param>
    /// <param name="blendWithOriginalColorMatchingMatchingColor">Matching Color.</param>
    /// <param name="blendWithOriginalColorMatchingMatchingTolerance">Matching Tolerance [range 0..100].</param>
    /// <param name="blendWithOriginalColorMatchingMatchingSoftness">Matching Softness [range 0..100].</param>
    /// <param name="blendWithOriginalColorMatchingInvertMatch">Invert Match.</param>
    /// <param name="blendWithOriginalMaskingLayerMaskLayer">Mask Layer.</param>
    /// <param name="blendWithOriginalMaskingLayerMaskingMode">Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).</param>
    /// <param name="blendWithOriginalMaskingLayerIfMaskSizeDiffers">If Mask Size Differs (0: Center, 1: Stretch to Fit).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMatchGrain(int? viewingMode, int? noiseSourceLayer, Model.Vector2 previewRegionCenter, double? previewRegionWidth, double? previewRegionHeight, bool? previewRegionShowBox, Model.Color4 previewRegionBoxColor, double? compensateForExistingNoise, double? tweakingIntensity, double? tweakingSize, double? tweakingSoftness, double? tweakingAspectRatio, double? tweakingChannelIntensitiesRedIntensity, double? tweakingChannelIntensitiesGreenIntensity, double? tweakingChannelIntensitiesBlueIntensity, double? tweakingChannelSizeRedSize, double? tweakingChannelSizeGreenSize, double? tweakingChannelSizeBlueSize, bool? colorMonochromatic, double? colorSaturation, double? colorTintAmount, Model.Color4 colorTintColor, double? colorRedBalance, double? colorGreenBalance, double? colorBlueBalance, int? applicationBlendingMode, double? applicationShadows, double? applicationMidtones, double? applicationHighlights, double? applicationMidpoint, double? applicationChannelBalanceRedShadows, double? applicationChannelBalanceRedMidtones, double? applicationChannelBalanceRedHighlights, double? applicationChannelBalanceGreenShadows, double? applicationChannelBalanceGreenMidtones, double? applicationChannelBalanceGreenHighlights, double? applicationChannelBalanceBlueShadows, double? applicationChannelBalanceBlueMidtones, double? applicationChannelBalanceBlueHighlights, double? samplingSourceFrame, double? samplingNumberOfSamples, double? samplingSampleSize, Model.Color4 samplingSampleBoxColor, int? samplingSamplingProcess, Model.Vector2 samplingNoiseSamplePointsPoint1, Model.Vector2 samplingNoiseSamplePointsPoint2, Model.Vector2 samplingNoiseSamplePointsPoint3, Model.Vector2 samplingNoiseSamplePointsPoint4, Model.Vector2 samplingNoiseSamplePointsPoint5, Model.Vector2 samplingNoiseSamplePointsPoint6, Model.Vector2 samplingNoiseSamplePointsPoint7, Model.Vector2 samplingNoiseSamplePointsPoint8, Model.Vector2 samplingNoiseSamplePointsPoint9, Model.Vector2 samplingNoiseSamplePointsPoint10, double? samplingIntensityIntensity1, double? samplingIntensityIntensity2, double? samplingIntensityIntensity3, double? samplingIntensityIntensity4, double? samplingIntensityIntensity5, double? samplingIntensityIntensity6, double? samplingIntensityIntensity7, double? samplingIntensityIntensity8, double? samplingIntensityIntensity9, double? samplingIntensityIntensity10, double? animationAnimationSpeed, bool? animationAnimateSmoothly, double? animationRandomSeed, double? blendWithOriginalAmount, int? blendWithOriginalCombineMatchAndMaskUsing, double? blendWithOriginalBlurMatte, int? blendWithOriginalColorMatchingMatchColorUsing, Model.Color4 blendWithOriginalColorMatchingMatchingColor, double? blendWithOriginalColorMatchingMatchingTolerance, double? blendWithOriginalColorMatchingMatchingSoftness, bool? blendWithOriginalColorMatchingInvertMatch, int? blendWithOriginalMaskingLayerMaskLayer, int? blendWithOriginalMaskingLayerMaskingMode, int? blendWithOriginalMaskingLayerIfMaskSizeDiffers) =>
        CreateMatchGrain(new CreateMatchGrainOptions { ViewingMode = viewingMode, NoiseSourceLayer = noiseSourceLayer, PreviewRegionCenter = previewRegionCenter, PreviewRegionWidth = previewRegionWidth, PreviewRegionHeight = previewRegionHeight, PreviewRegionShowBox = previewRegionShowBox, PreviewRegionBoxColor = previewRegionBoxColor, CompensateForExistingNoise = compensateForExistingNoise, TweakingIntensity = tweakingIntensity, TweakingSize = tweakingSize, TweakingSoftness = tweakingSoftness, TweakingAspectRatio = tweakingAspectRatio, TweakingChannelIntensitiesRedIntensity = tweakingChannelIntensitiesRedIntensity, TweakingChannelIntensitiesGreenIntensity = tweakingChannelIntensitiesGreenIntensity, TweakingChannelIntensitiesBlueIntensity = tweakingChannelIntensitiesBlueIntensity, TweakingChannelSizeRedSize = tweakingChannelSizeRedSize, TweakingChannelSizeGreenSize = tweakingChannelSizeGreenSize, TweakingChannelSizeBlueSize = tweakingChannelSizeBlueSize, ColorMonochromatic = colorMonochromatic, ColorSaturation = colorSaturation, ColorTintAmount = colorTintAmount, ColorTintColor = colorTintColor, ColorRedBalance = colorRedBalance, ColorGreenBalance = colorGreenBalance, ColorBlueBalance = colorBlueBalance, ApplicationBlendingMode = applicationBlendingMode, ApplicationShadows = applicationShadows, ApplicationMidtones = applicationMidtones, ApplicationHighlights = applicationHighlights, ApplicationMidpoint = applicationMidpoint, ApplicationChannelBalanceRedShadows = applicationChannelBalanceRedShadows, ApplicationChannelBalanceRedMidtones = applicationChannelBalanceRedMidtones, ApplicationChannelBalanceRedHighlights = applicationChannelBalanceRedHighlights, ApplicationChannelBalanceGreenShadows = applicationChannelBalanceGreenShadows, ApplicationChannelBalanceGreenMidtones = applicationChannelBalanceGreenMidtones, ApplicationChannelBalanceGreenHighlights = applicationChannelBalanceGreenHighlights, ApplicationChannelBalanceBlueShadows = applicationChannelBalanceBlueShadows, ApplicationChannelBalanceBlueMidtones = applicationChannelBalanceBlueMidtones, ApplicationChannelBalanceBlueHighlights = applicationChannelBalanceBlueHighlights, SamplingSourceFrame = samplingSourceFrame, SamplingNumberOfSamples = samplingNumberOfSamples, SamplingSampleSize = samplingSampleSize, SamplingSampleBoxColor = samplingSampleBoxColor, SamplingSamplingProcess = samplingSamplingProcess, SamplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1, SamplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2, SamplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3, SamplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4, SamplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5, SamplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6, SamplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7, SamplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8, SamplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9, SamplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10, SamplingIntensityIntensity1 = samplingIntensityIntensity1, SamplingIntensityIntensity2 = samplingIntensityIntensity2, SamplingIntensityIntensity3 = samplingIntensityIntensity3, SamplingIntensityIntensity4 = samplingIntensityIntensity4, SamplingIntensityIntensity5 = samplingIntensityIntensity5, SamplingIntensityIntensity6 = samplingIntensityIntensity6, SamplingIntensityIntensity7 = samplingIntensityIntensity7, SamplingIntensityIntensity8 = samplingIntensityIntensity8, SamplingIntensityIntensity9 = samplingIntensityIntensity9, SamplingIntensityIntensity10 = samplingIntensityIntensity10, AnimationAnimationSpeed = animationAnimationSpeed, AnimationAnimateSmoothly = animationAnimateSmoothly, AnimationRandomSeed = animationRandomSeed, BlendWithOriginalAmount = blendWithOriginalAmount, BlendWithOriginalCombineMatchAndMaskUsing = blendWithOriginalCombineMatchAndMaskUsing, BlendWithOriginalBlurMatte = blendWithOriginalBlurMatte, BlendWithOriginalColorMatchingMatchColorUsing = blendWithOriginalColorMatchingMatchColorUsing, BlendWithOriginalColorMatchingMatchingColor = blendWithOriginalColorMatchingMatchingColor, BlendWithOriginalColorMatchingMatchingTolerance = blendWithOriginalColorMatchingMatchingTolerance, BlendWithOriginalColorMatchingMatchingSoftness = blendWithOriginalColorMatchingMatchingSoftness, BlendWithOriginalColorMatchingInvertMatch = blendWithOriginalColorMatchingInvertMatch, BlendWithOriginalMaskingLayerMaskLayer = blendWithOriginalMaskingLayerMaskLayer, BlendWithOriginalMaskingLayerMaskingMode = blendWithOriginalMaskingLayerMaskingMode, BlendWithOriginalMaskingLayerIfMaskSizeDiffers = blendWithOriginalMaskingLayerIfMaskSizeDiffers });

    /// <summary>
    /// Create a configured `Match Grain` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Match Grain` Noise &amp; Grain effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMatchGrain(CreateMatchGrainOptions options) => Api.CreateMatchGrain(new Model.CreateMatchGrainRequest(animationAnimateSmoothly: options.AnimationAnimateSmoothly, animationAnimationSpeed: options.AnimationAnimationSpeed, animationRandomSeed: options.AnimationRandomSeed, applicationBlendingMode: options.ApplicationBlendingMode, applicationChannelBalanceBlueHighlights: options.ApplicationChannelBalanceBlueHighlights, applicationChannelBalanceBlueMidtones: options.ApplicationChannelBalanceBlueMidtones, applicationChannelBalanceBlueShadows: options.ApplicationChannelBalanceBlueShadows, applicationChannelBalanceGreenHighlights: options.ApplicationChannelBalanceGreenHighlights, applicationChannelBalanceGreenMidtones: options.ApplicationChannelBalanceGreenMidtones, applicationChannelBalanceGreenShadows: options.ApplicationChannelBalanceGreenShadows, applicationChannelBalanceRedHighlights: options.ApplicationChannelBalanceRedHighlights, applicationChannelBalanceRedMidtones: options.ApplicationChannelBalanceRedMidtones, applicationChannelBalanceRedShadows: options.ApplicationChannelBalanceRedShadows, applicationHighlights: options.ApplicationHighlights, applicationMidpoint: options.ApplicationMidpoint, applicationMidtones: options.ApplicationMidtones, applicationShadows: options.ApplicationShadows, blendWithOriginalAmount: options.BlendWithOriginalAmount, blendWithOriginalBlurMatte: options.BlendWithOriginalBlurMatte, blendWithOriginalColorMatchingInvertMatch: options.BlendWithOriginalColorMatchingInvertMatch, blendWithOriginalColorMatchingMatchColorUsing: options.BlendWithOriginalColorMatchingMatchColorUsing, blendWithOriginalColorMatchingMatchingColor: options.BlendWithOriginalColorMatchingMatchingColor, blendWithOriginalColorMatchingMatchingSoftness: options.BlendWithOriginalColorMatchingMatchingSoftness, blendWithOriginalColorMatchingMatchingTolerance: options.BlendWithOriginalColorMatchingMatchingTolerance, blendWithOriginalCombineMatchAndMaskUsing: options.BlendWithOriginalCombineMatchAndMaskUsing, blendWithOriginalMaskingLayerIfMaskSizeDiffers: options.BlendWithOriginalMaskingLayerIfMaskSizeDiffers, blendWithOriginalMaskingLayerMaskLayer: options.BlendWithOriginalMaskingLayerMaskLayer, blendWithOriginalMaskingLayerMaskingMode: options.BlendWithOriginalMaskingLayerMaskingMode, colorBlueBalance: options.ColorBlueBalance, colorGreenBalance: options.ColorGreenBalance, colorMonochromatic: options.ColorMonochromatic, colorRedBalance: options.ColorRedBalance, colorSaturation: options.ColorSaturation, colorTintAmount: options.ColorTintAmount, colorTintColor: options.ColorTintColor, compensateForExistingNoise: options.CompensateForExistingNoise, noiseSourceLayer: options.NoiseSourceLayer, previewRegionBoxColor: options.PreviewRegionBoxColor, previewRegionCenter: options.PreviewRegionCenter, previewRegionHeight: options.PreviewRegionHeight, previewRegionShowBox: options.PreviewRegionShowBox, previewRegionWidth: options.PreviewRegionWidth, samplingIntensityIntensity1: options.SamplingIntensityIntensity1, samplingIntensityIntensity10: options.SamplingIntensityIntensity10, samplingIntensityIntensity2: options.SamplingIntensityIntensity2, samplingIntensityIntensity3: options.SamplingIntensityIntensity3, samplingIntensityIntensity4: options.SamplingIntensityIntensity4, samplingIntensityIntensity5: options.SamplingIntensityIntensity5, samplingIntensityIntensity6: options.SamplingIntensityIntensity6, samplingIntensityIntensity7: options.SamplingIntensityIntensity7, samplingIntensityIntensity8: options.SamplingIntensityIntensity8, samplingIntensityIntensity9: options.SamplingIntensityIntensity9, samplingNoiseSamplePointsPoint1: options.SamplingNoiseSamplePointsPoint1, samplingNoiseSamplePointsPoint10: options.SamplingNoiseSamplePointsPoint10, samplingNoiseSamplePointsPoint2: options.SamplingNoiseSamplePointsPoint2, samplingNoiseSamplePointsPoint3: options.SamplingNoiseSamplePointsPoint3, samplingNoiseSamplePointsPoint4: options.SamplingNoiseSamplePointsPoint4, samplingNoiseSamplePointsPoint5: options.SamplingNoiseSamplePointsPoint5, samplingNoiseSamplePointsPoint6: options.SamplingNoiseSamplePointsPoint6, samplingNoiseSamplePointsPoint7: options.SamplingNoiseSamplePointsPoint7, samplingNoiseSamplePointsPoint8: options.SamplingNoiseSamplePointsPoint8, samplingNoiseSamplePointsPoint9: options.SamplingNoiseSamplePointsPoint9, samplingNumberOfSamples: options.SamplingNumberOfSamples, samplingSampleBoxColor: options.SamplingSampleBoxColor, samplingSampleSize: options.SamplingSampleSize, samplingSamplingProcess: options.SamplingSamplingProcess, samplingSourceFrame: options.SamplingSourceFrame, tweakingAspectRatio: options.TweakingAspectRatio, tweakingChannelIntensitiesBlueIntensity: options.TweakingChannelIntensitiesBlueIntensity, tweakingChannelIntensitiesGreenIntensity: options.TweakingChannelIntensitiesGreenIntensity, tweakingChannelIntensitiesRedIntensity: options.TweakingChannelIntensitiesRedIntensity, tweakingChannelSizeBlueSize: options.TweakingChannelSizeBlueSize, tweakingChannelSizeGreenSize: options.TweakingChannelSizeGreenSize, tweakingChannelSizeRedSize: options.TweakingChannelSizeRedSize, tweakingIntensity: options.TweakingIntensity, tweakingSize: options.TweakingSize, tweakingSoftness: options.TweakingSoftness, viewingMode: options.ViewingMode));

    /// <summary>
    /// Create a configured `Median` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="radius">Radius [range 0..255].</param>
    /// <param name="operateOnAlpha">Operate On Alpha Channel.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMedian(double? radius, bool? operateOnAlpha) =>
        CreateMedian(new CreateMedianOptions { Radius = radius, OperateOnAlpha = operateOnAlpha });

    /// <summary>
    /// Create a configured `Median` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Median` Noise &amp; Grain effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMedian(CreateMedianOptions options) => Api.CreateMedian(new Model.CreateMedianRequest(operateOnAlpha: options.OperateOnAlpha, radius: options.Radius));

    /// <summary>
    /// Create a configured `Median (Legacy)` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="radius">Radius [range 0..255].</param>
    /// <param name="operateOnAlphaChannel">Operate On Alpha Channel.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMedianLegacy(double? radius, bool? operateOnAlphaChannel) =>
        CreateMedianLegacy(new CreateMedianLegacyOptions { Radius = radius, OperateOnAlphaChannel = operateOnAlphaChannel });

    /// <summary>
    /// Create a configured `Median (Legacy)` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Median (Legacy)` Noise &amp; Grain effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMedianLegacy(CreateMedianLegacyOptions options) => Api.CreateMedianLegacy(new Model.CreateMedianLegacyRequest(operateOnAlphaChannel: options.OperateOnAlphaChannel, radius: options.Radius));

    /// <summary>
    /// Create a configured `Noise` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="amount">Amount of Noise [range 0..100].</param>
    /// <param name="color">Use Color Noise.</param>
    /// <param name="clip">Clip Result Values.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateNoise(double? amount, bool? color, bool? clip) =>
        CreateNoise(new CreateNoiseOptions { Amount = amount, Color = color, Clip = clip });

    /// <summary>
    /// Create a configured `Noise` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Noise` Noise &amp; Grain effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateNoise(CreateNoiseOptions options) => Api.CreateNoise(new Model.CreateNoiseRequest(amount: options.Amount, clip: options.Clip, color: options.Color));

    /// <summary>
    /// Create a configured `Noise Alpha` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="noise">Noise (0: Uniform Random, 1: Squared Random, 2: Uniform Animation, 3: Squared Animation).</param>
    /// <param name="amount">Amount [range 0..100].</param>
    /// <param name="originalAlpha">Original Alpha (0: Add, 1: Clamp, 2: Scale, 3: Edges).</param>
    /// <param name="overflow">Overflow (0: Clip, 1: Wrap Back, 2: Wrap).</param>
    /// <param name="randomSeed">Random Seed [range 0..100000].</param>
    /// <param name="noisePhase">Noise Phase.</param>
    /// <param name="noiseOptionsCycleNoise">Cycle Noise.</param>
    /// <param name="noiseOptionsCycle">Cycle [range 1..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateNoiseAlpha(int? noise, double? amount, int? originalAlpha, int? overflow, double? randomSeed, double? noisePhase, bool? noiseOptionsCycleNoise, double? noiseOptionsCycle) =>
        CreateNoiseAlpha(new CreateNoiseAlphaOptions { Noise = noise, Amount = amount, OriginalAlpha = originalAlpha, Overflow = overflow, RandomSeed = randomSeed, NoisePhase = noisePhase, NoiseOptionsCycleNoise = noiseOptionsCycleNoise, NoiseOptionsCycle = noiseOptionsCycle });

    /// <summary>
    /// Create a configured `Noise Alpha` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Noise Alpha` Noise &amp; Grain effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateNoiseAlpha(CreateNoiseAlphaOptions options) => Api.CreateNoiseAlpha(new Model.CreateNoiseAlphaRequest(amount: options.Amount, noise: options.Noise, noiseOptionsCycle: options.NoiseOptionsCycle, noiseOptionsCycleNoise: options.NoiseOptionsCycleNoise, noisePhase: options.NoisePhase, originalAlpha: options.OriginalAlpha, overflow: options.Overflow, randomSeed: options.RandomSeed));

    /// <summary>
    /// Create a configured `Noise HLS` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="noise">Noise (0: Uniform, 1: Squared, 2: Grain).</param>
    /// <param name="hue">Hue [range 0..1000].</param>
    /// <param name="lightness">Lightness [range 0..1000].</param>
    /// <param name="saturation">Saturation [range 0..1000].</param>
    /// <param name="grainSize">Grain Size [range 0..100].</param>
    /// <param name="noisePhase">Noise Phase.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateNoiseHLS(int? noise, double? hue, double? lightness, double? saturation, double? grainSize, double? noisePhase) =>
        CreateNoiseHLS(new CreateNoiseHLSOptions { Noise = noise, Hue = hue, Lightness = lightness, Saturation = saturation, GrainSize = grainSize, NoisePhase = noisePhase });

    /// <summary>
    /// Create a configured `Noise HLS` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Noise HLS` Noise &amp; Grain effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateNoiseHLS(CreateNoiseHLSOptions options) => Api.CreateNoiseHLS(new Model.CreateNoiseHLSRequest(grainSize: options.GrainSize, hue: options.Hue, lightness: options.Lightness, noise: options.Noise, noisePhase: options.NoisePhase, saturation: options.Saturation));

    /// <summary>
    /// Create a configured `Noise HLS Auto` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="noise">Noise (0: Uniform, 1: Squared, 2: Grain).</param>
    /// <param name="hue">Hue [range 0..1000].</param>
    /// <param name="lightness">Lightness [range 0..1000].</param>
    /// <param name="saturation">Saturation [range 0..1000].</param>
    /// <param name="grainSize">Grain Size [range 0..100].</param>
    /// <param name="noiseAnimationSpeed">Noise Animation Speed [range 0..1000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateNoiseHLSAuto(int? noise, double? hue, double? lightness, double? saturation, double? grainSize, double? noiseAnimationSpeed) =>
        CreateNoiseHLSAuto(new CreateNoiseHLSAutoOptions { Noise = noise, Hue = hue, Lightness = lightness, Saturation = saturation, GrainSize = grainSize, NoiseAnimationSpeed = noiseAnimationSpeed });

    /// <summary>
    /// Create a configured `Noise HLS Auto` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Noise HLS Auto` Noise &amp; Grain effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateNoiseHLSAuto(CreateNoiseHLSAutoOptions options) => Api.CreateNoiseHLSAuto(new Model.CreateNoiseHLSAutoRequest(grainSize: options.GrainSize, hue: options.Hue, lightness: options.Lightness, noise: options.Noise, noiseAnimationSpeed: options.NoiseAnimationSpeed, saturation: options.Saturation));

    /// <summary>
    /// Create a configured `Remove Grain` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="viewingMode">Viewing Mode (0: Preview, 1: Noise Samples, 2: Blending Matte, 3: Final Output).</param>
    /// <param name="previewRegionCenter">Center.</param>
    /// <param name="previewRegionWidth">Width [range 1..10000].</param>
    /// <param name="previewRegionHeight">Height [range 1..10000].</param>
    /// <param name="previewRegionShowBox">Show Box.</param>
    /// <param name="previewRegionBoxColor">Box Color.</param>
    /// <param name="noiseReductionSettingsNoiseReduction">Noise Reduction [range 0..100].</param>
    /// <param name="noiseReductionSettingsPasses">Passes [range 1..8].</param>
    /// <param name="noiseReductionSettingsMode">Mode (0: Multichannel, 1: Single Channel).</param>
    /// <param name="noiseReductionSettingsChannelNoiseReductionRedNoiseReduction">Red Noise Reduction [range 0..100].</param>
    /// <param name="noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction">Green Noise Reduction [range 0..100].</param>
    /// <param name="noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction">Blue Noise Reduction [range 0..100].</param>
    /// <param name="fineTuningChromaSuppression">Chroma Suppression [range 0..10].</param>
    /// <param name="fineTuningTexture">Texture [range 0..1].</param>
    /// <param name="fineTuningNoiseSizeBias">Noise Size Bias [range -1..1].</param>
    /// <param name="fineTuningCleanSolidAreas">Clean Solid Areas [range 0..1].</param>
    /// <param name="temporalFilteringEnabled">Enabled.</param>
    /// <param name="temporalFilteringAmount">Amount [range 0..100].</param>
    /// <param name="temporalFilteringMotionSensitivity">Motion Sensitivity [range 0..1].</param>
    /// <param name="unsharpMaskAmount">Amount [range 0..500].</param>
    /// <param name="unsharpMaskRadius">Radius [range 0.1..100].</param>
    /// <param name="unsharpMaskThreshold">Threshold [range 0..255].</param>
    /// <param name="samplingSourceFrame">Source Frame [range -1..100000].</param>
    /// <param name="samplingNumberOfSamples">Number of Samples [range 1..500].</param>
    /// <param name="samplingSampleSize">Sample Size [range 3..256].</param>
    /// <param name="samplingSampleBoxColor">Sample Box Color.</param>
    /// <param name="samplingSamplingProcess">Sampling Process (0: Automatic, 1: Manual).</param>
    /// <param name="samplingNoiseSamplePointsPoint1">1.</param>
    /// <param name="samplingNoiseSamplePointsPoint2">2.</param>
    /// <param name="samplingNoiseSamplePointsPoint3">3.</param>
    /// <param name="samplingNoiseSamplePointsPoint4">4.</param>
    /// <param name="samplingNoiseSamplePointsPoint5">5.</param>
    /// <param name="samplingNoiseSamplePointsPoint6">6.</param>
    /// <param name="samplingNoiseSamplePointsPoint7">7.</param>
    /// <param name="samplingNoiseSamplePointsPoint8">8.</param>
    /// <param name="samplingNoiseSamplePointsPoint9">9.</param>
    /// <param name="samplingNoiseSamplePointsPoint10">10.</param>
    /// <param name="blendWithOriginalAmount">Amount [range 0..100].</param>
    /// <param name="blendWithOriginalCombineMatchAndMaskUsing">Combine Match and Mask Using (0: Add, 1: Multiply).</param>
    /// <param name="blendWithOriginalBlurMatte">Blur Matte [range 0..1000].</param>
    /// <param name="blendWithOriginalColorMatchingMatchColorUsing">Match Color Using (0: RGB, 1: Hue, 2: Chroma).</param>
    /// <param name="blendWithOriginalColorMatchingMatchingColor">Matching Color.</param>
    /// <param name="blendWithOriginalColorMatchingMatchingTolerance">Matching Tolerance [range 0..100].</param>
    /// <param name="blendWithOriginalColorMatchingMatchingSoftness">Matching Softness [range 0..100].</param>
    /// <param name="blendWithOriginalColorMatchingInvertMatch">Invert Match.</param>
    /// <param name="blendWithOriginalMaskingLayerMaskLayer">Mask Layer.</param>
    /// <param name="blendWithOriginalMaskingLayerMaskingMode">Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).</param>
    /// <param name="blendWithOriginalMaskingLayerIfMaskSizeDiffers">If Mask Size Differs (0: Center, 1: Stretch to Fit).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRemoveGrain(int? viewingMode, Model.Vector2 previewRegionCenter, double? previewRegionWidth, double? previewRegionHeight, bool? previewRegionShowBox, Model.Color4 previewRegionBoxColor, double? noiseReductionSettingsNoiseReduction, double? noiseReductionSettingsPasses, int? noiseReductionSettingsMode, double? noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, double? noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, double? noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, double? fineTuningChromaSuppression, double? fineTuningTexture, double? fineTuningNoiseSizeBias, double? fineTuningCleanSolidAreas, bool? temporalFilteringEnabled, double? temporalFilteringAmount, double? temporalFilteringMotionSensitivity, double? unsharpMaskAmount, double? unsharpMaskRadius, double? unsharpMaskThreshold, double? samplingSourceFrame, double? samplingNumberOfSamples, double? samplingSampleSize, Model.Color4 samplingSampleBoxColor, int? samplingSamplingProcess, Model.Vector2 samplingNoiseSamplePointsPoint1, Model.Vector2 samplingNoiseSamplePointsPoint2, Model.Vector2 samplingNoiseSamplePointsPoint3, Model.Vector2 samplingNoiseSamplePointsPoint4, Model.Vector2 samplingNoiseSamplePointsPoint5, Model.Vector2 samplingNoiseSamplePointsPoint6, Model.Vector2 samplingNoiseSamplePointsPoint7, Model.Vector2 samplingNoiseSamplePointsPoint8, Model.Vector2 samplingNoiseSamplePointsPoint9, Model.Vector2 samplingNoiseSamplePointsPoint10, double? blendWithOriginalAmount, int? blendWithOriginalCombineMatchAndMaskUsing, double? blendWithOriginalBlurMatte, int? blendWithOriginalColorMatchingMatchColorUsing, Model.Color4 blendWithOriginalColorMatchingMatchingColor, double? blendWithOriginalColorMatchingMatchingTolerance, double? blendWithOriginalColorMatchingMatchingSoftness, bool? blendWithOriginalColorMatchingInvertMatch, int? blendWithOriginalMaskingLayerMaskLayer, int? blendWithOriginalMaskingLayerMaskingMode, int? blendWithOriginalMaskingLayerIfMaskSizeDiffers) =>
        CreateRemoveGrain(new CreateRemoveGrainOptions { ViewingMode = viewingMode, PreviewRegionCenter = previewRegionCenter, PreviewRegionWidth = previewRegionWidth, PreviewRegionHeight = previewRegionHeight, PreviewRegionShowBox = previewRegionShowBox, PreviewRegionBoxColor = previewRegionBoxColor, NoiseReductionSettingsNoiseReduction = noiseReductionSettingsNoiseReduction, NoiseReductionSettingsPasses = noiseReductionSettingsPasses, NoiseReductionSettingsMode = noiseReductionSettingsMode, NoiseReductionSettingsChannelNoiseReductionRedNoiseReduction = noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, NoiseReductionSettingsChannelNoiseReductionGreenNoiseReduction = noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, NoiseReductionSettingsChannelNoiseReductionBlueNoiseReduction = noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, FineTuningChromaSuppression = fineTuningChromaSuppression, FineTuningTexture = fineTuningTexture, FineTuningNoiseSizeBias = fineTuningNoiseSizeBias, FineTuningCleanSolidAreas = fineTuningCleanSolidAreas, TemporalFilteringEnabled = temporalFilteringEnabled, TemporalFilteringAmount = temporalFilteringAmount, TemporalFilteringMotionSensitivity = temporalFilteringMotionSensitivity, UnsharpMaskAmount = unsharpMaskAmount, UnsharpMaskRadius = unsharpMaskRadius, UnsharpMaskThreshold = unsharpMaskThreshold, SamplingSourceFrame = samplingSourceFrame, SamplingNumberOfSamples = samplingNumberOfSamples, SamplingSampleSize = samplingSampleSize, SamplingSampleBoxColor = samplingSampleBoxColor, SamplingSamplingProcess = samplingSamplingProcess, SamplingNoiseSamplePointsPoint1 = samplingNoiseSamplePointsPoint1, SamplingNoiseSamplePointsPoint2 = samplingNoiseSamplePointsPoint2, SamplingNoiseSamplePointsPoint3 = samplingNoiseSamplePointsPoint3, SamplingNoiseSamplePointsPoint4 = samplingNoiseSamplePointsPoint4, SamplingNoiseSamplePointsPoint5 = samplingNoiseSamplePointsPoint5, SamplingNoiseSamplePointsPoint6 = samplingNoiseSamplePointsPoint6, SamplingNoiseSamplePointsPoint7 = samplingNoiseSamplePointsPoint7, SamplingNoiseSamplePointsPoint8 = samplingNoiseSamplePointsPoint8, SamplingNoiseSamplePointsPoint9 = samplingNoiseSamplePointsPoint9, SamplingNoiseSamplePointsPoint10 = samplingNoiseSamplePointsPoint10, BlendWithOriginalAmount = blendWithOriginalAmount, BlendWithOriginalCombineMatchAndMaskUsing = blendWithOriginalCombineMatchAndMaskUsing, BlendWithOriginalBlurMatte = blendWithOriginalBlurMatte, BlendWithOriginalColorMatchingMatchColorUsing = blendWithOriginalColorMatchingMatchColorUsing, BlendWithOriginalColorMatchingMatchingColor = blendWithOriginalColorMatchingMatchingColor, BlendWithOriginalColorMatchingMatchingTolerance = blendWithOriginalColorMatchingMatchingTolerance, BlendWithOriginalColorMatchingMatchingSoftness = blendWithOriginalColorMatchingMatchingSoftness, BlendWithOriginalColorMatchingInvertMatch = blendWithOriginalColorMatchingInvertMatch, BlendWithOriginalMaskingLayerMaskLayer = blendWithOriginalMaskingLayerMaskLayer, BlendWithOriginalMaskingLayerMaskingMode = blendWithOriginalMaskingLayerMaskingMode, BlendWithOriginalMaskingLayerIfMaskSizeDiffers = blendWithOriginalMaskingLayerIfMaskSizeDiffers });

    /// <summary>
    /// Create a configured `Remove Grain` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Remove Grain` Noise &amp; Grain effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRemoveGrain(CreateRemoveGrainOptions options) => Api.CreateRemoveGrain(new Model.CreateRemoveGrainRequest(blendWithOriginalAmount: options.BlendWithOriginalAmount, blendWithOriginalBlurMatte: options.BlendWithOriginalBlurMatte, blendWithOriginalColorMatchingInvertMatch: options.BlendWithOriginalColorMatchingInvertMatch, blendWithOriginalColorMatchingMatchColorUsing: options.BlendWithOriginalColorMatchingMatchColorUsing, blendWithOriginalColorMatchingMatchingColor: options.BlendWithOriginalColorMatchingMatchingColor, blendWithOriginalColorMatchingMatchingSoftness: options.BlendWithOriginalColorMatchingMatchingSoftness, blendWithOriginalColorMatchingMatchingTolerance: options.BlendWithOriginalColorMatchingMatchingTolerance, blendWithOriginalCombineMatchAndMaskUsing: options.BlendWithOriginalCombineMatchAndMaskUsing, blendWithOriginalMaskingLayerIfMaskSizeDiffers: options.BlendWithOriginalMaskingLayerIfMaskSizeDiffers, blendWithOriginalMaskingLayerMaskLayer: options.BlendWithOriginalMaskingLayerMaskLayer, blendWithOriginalMaskingLayerMaskingMode: options.BlendWithOriginalMaskingLayerMaskingMode, fineTuningChromaSuppression: options.FineTuningChromaSuppression, fineTuningCleanSolidAreas: options.FineTuningCleanSolidAreas, fineTuningNoiseSizeBias: options.FineTuningNoiseSizeBias, fineTuningTexture: options.FineTuningTexture, noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction: options.NoiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction: options.NoiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, noiseReductionSettingsChannelNoiseReductionRedNoiseReduction: options.NoiseReductionSettingsChannelNoiseReductionRedNoiseReduction, noiseReductionSettingsMode: options.NoiseReductionSettingsMode, noiseReductionSettingsNoiseReduction: options.NoiseReductionSettingsNoiseReduction, noiseReductionSettingsPasses: options.NoiseReductionSettingsPasses, previewRegionBoxColor: options.PreviewRegionBoxColor, previewRegionCenter: options.PreviewRegionCenter, previewRegionHeight: options.PreviewRegionHeight, previewRegionShowBox: options.PreviewRegionShowBox, previewRegionWidth: options.PreviewRegionWidth, samplingNoiseSamplePointsPoint1: options.SamplingNoiseSamplePointsPoint1, samplingNoiseSamplePointsPoint10: options.SamplingNoiseSamplePointsPoint10, samplingNoiseSamplePointsPoint2: options.SamplingNoiseSamplePointsPoint2, samplingNoiseSamplePointsPoint3: options.SamplingNoiseSamplePointsPoint3, samplingNoiseSamplePointsPoint4: options.SamplingNoiseSamplePointsPoint4, samplingNoiseSamplePointsPoint5: options.SamplingNoiseSamplePointsPoint5, samplingNoiseSamplePointsPoint6: options.SamplingNoiseSamplePointsPoint6, samplingNoiseSamplePointsPoint7: options.SamplingNoiseSamplePointsPoint7, samplingNoiseSamplePointsPoint8: options.SamplingNoiseSamplePointsPoint8, samplingNoiseSamplePointsPoint9: options.SamplingNoiseSamplePointsPoint9, samplingNumberOfSamples: options.SamplingNumberOfSamples, samplingSampleBoxColor: options.SamplingSampleBoxColor, samplingSampleSize: options.SamplingSampleSize, samplingSamplingProcess: options.SamplingSamplingProcess, samplingSourceFrame: options.SamplingSourceFrame, temporalFilteringAmount: options.TemporalFilteringAmount, temporalFilteringEnabled: options.TemporalFilteringEnabled, temporalFilteringMotionSensitivity: options.TemporalFilteringMotionSensitivity, unsharpMaskAmount: options.UnsharpMaskAmount, unsharpMaskRadius: options.UnsharpMaskRadius, unsharpMaskThreshold: options.UnsharpMaskThreshold, viewingMode: options.ViewingMode));

    /// <summary>
    /// Create a configured `Turbulent Noise` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="fractalType">Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).</param>
    /// <param name="noiseType">Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).</param>
    /// <param name="invert">Invert.</param>
    /// <param name="contrast">Contrast [range 0..10000].</param>
    /// <param name="brightness">Brightness [range -10000..10000].</param>
    /// <param name="overflow">Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).</param>
    /// <param name="transformRotation">Rotation.</param>
    /// <param name="transformUniformScaling">Uniform Scaling.</param>
    /// <param name="transformScale">Scale [range 1..10000].</param>
    /// <param name="transformScaleWidth">Scale Width [range 1..10000].</param>
    /// <param name="transformScaleHeight">Scale Height [range 1..10000].</param>
    /// <param name="transformOffset">Offset Turbulence.</param>
    /// <param name="transformPerspectiveOffset">Perspective Offset.</param>
    /// <param name="complexity">Complexity [range 1..20].</param>
    /// <param name="subSettingsSubInfluence">Sub Influence (%) [range 0..100].</param>
    /// <param name="subSettingsSubScaling">Sub Scaling [range 10..10000].</param>
    /// <param name="evolution">Evolution.</param>
    /// <param name="evolutionOptionsTurbulenceFactor">Turbulence Factor [range 0..10].</param>
    /// <param name="evolutionOptionsRandomSeed">Random Seed [range 0..100000].</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="blendingMode">Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul).</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTurbulentNoise(int? fractalType, int? noiseType, bool? invert, double? contrast, double? brightness, int? overflow, double? transformRotation, bool? transformUniformScaling, double? transformScale, double? transformScaleWidth, double? transformScaleHeight, Model.Vector2 transformOffset, bool? transformPerspectiveOffset, double? complexity, double? subSettingsSubInfluence, double? subSettingsSubScaling, double? evolution, double? evolutionOptionsTurbulenceFactor, double? evolutionOptionsRandomSeed, double? opacity, int? blendingMode, double? blend) =>
        CreateTurbulentNoise(new CreateTurbulentNoiseOptions { FractalType = fractalType, NoiseType = noiseType, Invert = invert, Contrast = contrast, Brightness = brightness, Overflow = overflow, TransformRotation = transformRotation, TransformUniformScaling = transformUniformScaling, TransformScale = transformScale, TransformScaleWidth = transformScaleWidth, TransformScaleHeight = transformScaleHeight, TransformOffset = transformOffset, TransformPerspectiveOffset = transformPerspectiveOffset, Complexity = complexity, SubSettingsSubInfluence = subSettingsSubInfluence, SubSettingsSubScaling = subSettingsSubScaling, Evolution = evolution, EvolutionOptionsTurbulenceFactor = evolutionOptionsTurbulenceFactor, EvolutionOptionsRandomSeed = evolutionOptionsRandomSeed, Opacity = opacity, BlendingMode = blendingMode, Blend = blend });

    /// <summary>
    /// Create a configured `Turbulent Noise` Noise &amp; Grain effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Turbulent Noise` Noise &amp; Grain effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTurbulentNoise(CreateTurbulentNoiseOptions options) => Api.CreateTurbulentNoise(new Model.CreateTurbulentNoiseRequest(blend: options.Blend, blendingMode: options.BlendingMode, brightness: options.Brightness, complexity: options.Complexity, contrast: options.Contrast, evolution: options.Evolution, evolutionOptionsRandomSeed: options.EvolutionOptionsRandomSeed, evolutionOptionsTurbulenceFactor: options.EvolutionOptionsTurbulenceFactor, fractalType: options.FractalType, invert: options.Invert, noiseType: options.NoiseType, opacity: options.Opacity, overflow: options.Overflow, subSettingsSubInfluence: options.SubSettingsSubInfluence, subSettingsSubScaling: options.SubSettingsSubScaling, transformOffset: options.TransformOffset, transformPerspectiveOffset: options.TransformPerspectiveOffset, transformRotation: options.TransformRotation, transformScale: options.TransformScale, transformScaleHeight: options.TransformScaleHeight, transformScaleWidth: options.TransformScaleWidth, transformUniformScaling: options.TransformUniformScaling));
}
