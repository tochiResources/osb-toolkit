#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `GenerateEffects` base client.
/// </summary>
public abstract class GenerateEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `GenerateEffects` API client bound to the stateless native bridge.</summary>
    protected static GenerateEffectsAPI Api =>
        new GenerateEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `4-Color Gradient` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="positionsColorsPoint1">Point 1.</param>
    /// <param name="positionsColorsColor1">Color 1.</param>
    /// <param name="positionsColorsPoint2">Point 2.</param>
    /// <param name="positionsColorsColor2">Color 2.</param>
    /// <param name="positionsColorsPoint3">Point 3.</param>
    /// <param name="positionsColorsColor3">Color 3.</param>
    /// <param name="positionsColorsPoint4">Point 4.</param>
    /// <param name="positionsColorsColor4">Color 4.</param>
    /// <param name="blend">Blend [range 1..10000].</param>
    /// <param name="jitter">Jitter [range 0..500].</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="blendingMode">Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect Create4ColorGradient(Model.Vector2 positionsColorsPoint1, Model.Color4 positionsColorsColor1, Model.Vector2 positionsColorsPoint2, Model.Color4 positionsColorsColor2, Model.Vector2 positionsColorsPoint3, Model.Color4 positionsColorsColor3, Model.Vector2 positionsColorsPoint4, Model.Color4 positionsColorsColor4, double? blend, double? jitter, double? opacity, int? blendingMode) =>
        Create4ColorGradient(new Create4ColorGradientOptions { PositionsColorsPoint1 = positionsColorsPoint1, PositionsColorsColor1 = positionsColorsColor1, PositionsColorsPoint2 = positionsColorsPoint2, PositionsColorsColor2 = positionsColorsColor2, PositionsColorsPoint3 = positionsColorsPoint3, PositionsColorsColor3 = positionsColorsColor3, PositionsColorsPoint4 = positionsColorsPoint4, PositionsColorsColor4 = positionsColorsColor4, Blend = blend, Jitter = jitter, Opacity = opacity, BlendingMode = blendingMode });

    /// <summary>
    /// Create a configured `4-Color Gradient` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `4-Color Gradient` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect Create4ColorGradient(Create4ColorGradientOptions options) => Api.Create4ColorGradient(new Model.Create4ColorGradientRequest(blend: options.Blend, blendingMode: options.BlendingMode, jitter: options.Jitter, opacity: options.Opacity, positionsColorsColor1: options.PositionsColorsColor1, positionsColorsColor2: options.PositionsColorsColor2, positionsColorsColor3: options.PositionsColorsColor3, positionsColorsColor4: options.PositionsColorsColor4, positionsColorsPoint1: options.PositionsColorsPoint1, positionsColorsPoint2: options.PositionsColorsPoint2, positionsColorsPoint3: options.PositionsColorsPoint3, positionsColorsPoint4: options.PositionsColorsPoint4));

    /// <summary>
    /// Create a configured `Advanced Lightning` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="lightningType">Lightning Type (0: Direction, 1: Strike, 2: Breaking, 3: Bouncy, 4: Omni, 5: Anywhere, 6: Vertical, 7: Two-Way Strike).</param>
    /// <param name="origin">Origin.</param>
    /// <param name="direction">Direction.</param>
    /// <param name="conductivityState">Conductivity State [range 0..100000].</param>
    /// <param name="coreSettingsCoreRadius">Core Radius [range 0..100].</param>
    /// <param name="coreSettingsCoreOpacity">Core Opacity [range 0..100].</param>
    /// <param name="coreSettingsCoreColor">Core Color.</param>
    /// <param name="glowSettingsGlowRadius">Glow Radius [range 0..1000].</param>
    /// <param name="glowSettingsGlowOpacity">Glow Opacity [range 0..100].</param>
    /// <param name="glowSettingsGlowColor">Glow Color.</param>
    /// <param name="turbulence">Turbulence [range 0..10].</param>
    /// <param name="forking">Forking [range 0..100].</param>
    /// <param name="decay">Decay [range 0..1].</param>
    /// <param name="decayMainCore">Decay Main Core.</param>
    /// <param name="alphaObstacle">Alpha Obstacle [range -10..10].</param>
    /// <param name="compositeOnOriginal">Composite On Original.</param>
    /// <param name="expertSettingsComplexity">Complexity [range 1..12].</param>
    /// <param name="expertSettingsMinForkDistance">Min Fork Distance [range 0..1000].</param>
    /// <param name="expertSettingsTerminationThreshold">Termination Threshold [range 0..100].</param>
    /// <param name="expertSettingsMainCoreCollisionOnly">Main Core Collision Only.</param>
    /// <param name="expertSettingsFractalType">Fractal Type (0: Linear, 1: Semi-Linear, 2: Spline).</param>
    /// <param name="expertSettingsCoreDrain">Core Drain [range 0..100].</param>
    /// <param name="expertSettingsForkStrength">Fork Strength [range 0..100].</param>
    /// <param name="expertSettingsForkVariation">Fork Variation [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAdvancedLightning(int? lightningType, Model.Vector2 origin, Model.Vector2 direction, double? conductivityState, double? coreSettingsCoreRadius, double? coreSettingsCoreOpacity, Model.Color4 coreSettingsCoreColor, double? glowSettingsGlowRadius, double? glowSettingsGlowOpacity, Model.Color4 glowSettingsGlowColor, double? turbulence, double? forking, double? decay, bool? decayMainCore, double? alphaObstacle, bool? compositeOnOriginal, double? expertSettingsComplexity, double? expertSettingsMinForkDistance, double? expertSettingsTerminationThreshold, bool? expertSettingsMainCoreCollisionOnly, int? expertSettingsFractalType, double? expertSettingsCoreDrain, double? expertSettingsForkStrength, double? expertSettingsForkVariation) =>
        CreateAdvancedLightning(new CreateAdvancedLightningOptions { LightningType = lightningType, Origin = origin, Direction = direction, ConductivityState = conductivityState, CoreSettingsCoreRadius = coreSettingsCoreRadius, CoreSettingsCoreOpacity = coreSettingsCoreOpacity, CoreSettingsCoreColor = coreSettingsCoreColor, GlowSettingsGlowRadius = glowSettingsGlowRadius, GlowSettingsGlowOpacity = glowSettingsGlowOpacity, GlowSettingsGlowColor = glowSettingsGlowColor, Turbulence = turbulence, Forking = forking, Decay = decay, DecayMainCore = decayMainCore, AlphaObstacle = alphaObstacle, CompositeOnOriginal = compositeOnOriginal, ExpertSettingsComplexity = expertSettingsComplexity, ExpertSettingsMinForkDistance = expertSettingsMinForkDistance, ExpertSettingsTerminationThreshold = expertSettingsTerminationThreshold, ExpertSettingsMainCoreCollisionOnly = expertSettingsMainCoreCollisionOnly, ExpertSettingsFractalType = expertSettingsFractalType, ExpertSettingsCoreDrain = expertSettingsCoreDrain, ExpertSettingsForkStrength = expertSettingsForkStrength, ExpertSettingsForkVariation = expertSettingsForkVariation });

    /// <summary>
    /// Create a configured `Advanced Lightning` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Advanced Lightning` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAdvancedLightning(CreateAdvancedLightningOptions options) => Api.CreateAdvancedLightning(new Model.CreateAdvancedLightningRequest(alphaObstacle: options.AlphaObstacle, compositeOnOriginal: options.CompositeOnOriginal, conductivityState: options.ConductivityState, coreSettingsCoreColor: options.CoreSettingsCoreColor, coreSettingsCoreOpacity: options.CoreSettingsCoreOpacity, coreSettingsCoreRadius: options.CoreSettingsCoreRadius, decay: options.Decay, decayMainCore: options.DecayMainCore, direction: options.Direction, expertSettingsComplexity: options.ExpertSettingsComplexity, expertSettingsCoreDrain: options.ExpertSettingsCoreDrain, expertSettingsForkStrength: options.ExpertSettingsForkStrength, expertSettingsForkVariation: options.ExpertSettingsForkVariation, expertSettingsFractalType: options.ExpertSettingsFractalType, expertSettingsMainCoreCollisionOnly: options.ExpertSettingsMainCoreCollisionOnly, expertSettingsMinForkDistance: options.ExpertSettingsMinForkDistance, expertSettingsTerminationThreshold: options.ExpertSettingsTerminationThreshold, forking: options.Forking, glowSettingsGlowColor: options.GlowSettingsGlowColor, glowSettingsGlowOpacity: options.GlowSettingsGlowOpacity, glowSettingsGlowRadius: options.GlowSettingsGlowRadius, lightningType: options.LightningType, origin: options.Origin, turbulence: options.Turbulence));

    /// <summary>
    /// Create a configured `Audio Spectrum` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="audioLayer">Audio Layer.</param>
    /// <param name="startPoint">Start Point.</param>
    /// <param name="endPoint">End Point.</param>
    /// <param name="path">Path.</param>
    /// <param name="usePolarPath">Use Polar Path.</param>
    /// <param name="startFrequency">Start Frequency [range 1..20000].</param>
    /// <param name="endFrequency">End Frequency [range 1..20000].</param>
    /// <param name="frequencyBands">Frequency bands [range 1..4096].</param>
    /// <param name="maximumHeight">Maximum Height [range 0..10000].</param>
    /// <param name="audioDuration">Audio Duration (milliseconds) [range 1..30000].</param>
    /// <param name="audioOffset">Audio Offset (milliseconds) [range -30000..30000].</param>
    /// <param name="thickness">Thickness [range 0..1000].</param>
    /// <param name="softness">Softness [range 0..100].</param>
    /// <param name="insideColor">Inside Color.</param>
    /// <param name="outsideColor">Outside Color.</param>
    /// <param name="blendOverlappingColors">Blend Overlapping Colors.</param>
    /// <param name="hueInterpolation">Hue Interpolation.</param>
    /// <param name="dynamicHuePhase">Dynamic Hue Phase.</param>
    /// <param name="colorSymmetry">Color Symmetry.</param>
    /// <param name="displayOptions">Display Options (0: Digital, 1: Analog lines, 2: Analog dots).</param>
    /// <param name="sideOptions">Side Options (0: Side A, 1: Side B, 2: Side A &amp; B).</param>
    /// <param name="durationAveraging">Duration Averaging.</param>
    /// <param name="compositeOnOriginal">Composite On Original.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAudioSpectrum(int? audioLayer, Model.Vector2 startPoint, Model.Vector2 endPoint, double? path, bool? usePolarPath, double? startFrequency, double? endFrequency, double? frequencyBands, double? maximumHeight, double? audioDuration, double? audioOffset, double? thickness, double? softness, Model.Color4 insideColor, Model.Color4 outsideColor, bool? blendOverlappingColors, double? hueInterpolation, bool? dynamicHuePhase, bool? colorSymmetry, int? displayOptions, int? sideOptions, bool? durationAveraging, bool? compositeOnOriginal) =>
        CreateAudioSpectrum(new CreateAudioSpectrumOptions { AudioLayer = audioLayer, StartPoint = startPoint, EndPoint = endPoint, Path = path, UsePolarPath = usePolarPath, StartFrequency = startFrequency, EndFrequency = endFrequency, FrequencyBands = frequencyBands, MaximumHeight = maximumHeight, AudioDuration = audioDuration, AudioOffset = audioOffset, Thickness = thickness, Softness = softness, InsideColor = insideColor, OutsideColor = outsideColor, BlendOverlappingColors = blendOverlappingColors, HueInterpolation = hueInterpolation, DynamicHuePhase = dynamicHuePhase, ColorSymmetry = colorSymmetry, DisplayOptions = displayOptions, SideOptions = sideOptions, DurationAveraging = durationAveraging, CompositeOnOriginal = compositeOnOriginal });

    /// <summary>
    /// Create a configured `Audio Spectrum` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Audio Spectrum` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAudioSpectrum(CreateAudioSpectrumOptions options) => Api.CreateAudioSpectrum(new Model.CreateAudioSpectrumRequest(audioDuration: options.AudioDuration, audioLayer: options.AudioLayer, audioOffset: options.AudioOffset, blendOverlappingColors: options.BlendOverlappingColors, colorSymmetry: options.ColorSymmetry, compositeOnOriginal: options.CompositeOnOriginal, displayOptions: options.DisplayOptions, durationAveraging: options.DurationAveraging, dynamicHuePhase: options.DynamicHuePhase, endFrequency: options.EndFrequency, endPoint: options.EndPoint, frequencyBands: options.FrequencyBands, hueInterpolation: options.HueInterpolation, insideColor: options.InsideColor, maximumHeight: options.MaximumHeight, outsideColor: options.OutsideColor, path: options.Path, sideOptions: options.SideOptions, softness: options.Softness, startFrequency: options.StartFrequency, startPoint: options.StartPoint, thickness: options.Thickness, usePolarPath: options.UsePolarPath));

    /// <summary>
    /// Create a configured `Audio Waveform` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="audioLayer">Audio Layer.</param>
    /// <param name="startPoint">Start Point.</param>
    /// <param name="endPoint">End Point.</param>
    /// <param name="path">Path.</param>
    /// <param name="usePolarPath">Use Polar Path.</param>
    /// <param name="displayedSamples">Displayed Samples [range 2..4096].</param>
    /// <param name="maximumHeight">Maximum Height [range 0..10000].</param>
    /// <param name="audioDuration">Audio Duration (milliseconds) [range 1..30000].</param>
    /// <param name="audioOffset">Audio Offset (milliseconds) [range -30000..30000].</param>
    /// <param name="thickness">Thickness [range 0..1000].</param>
    /// <param name="softness">Softness [range 0..100].</param>
    /// <param name="randomSeed">Random Seed (Analog) [range 1..10000].</param>
    /// <param name="insideColor">Inside Color.</param>
    /// <param name="outsideColor">Outside Color.</param>
    /// <param name="waveformOptions">Waveform Options (0: Mono, 1: Left, 2: Right).</param>
    /// <param name="displayOptions">Display Options (0: Digital, 1: Analog lines, 2: Analog dots).</param>
    /// <param name="compositeOnOriginal">Composite On Original.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAudioWaveform(int? audioLayer, Model.Vector2 startPoint, Model.Vector2 endPoint, double? path, bool? usePolarPath, double? displayedSamples, double? maximumHeight, double? audioDuration, double? audioOffset, double? thickness, double? softness, double? randomSeed, Model.Color4 insideColor, Model.Color4 outsideColor, int? waveformOptions, int? displayOptions, bool? compositeOnOriginal) =>
        CreateAudioWaveform(new CreateAudioWaveformOptions { AudioLayer = audioLayer, StartPoint = startPoint, EndPoint = endPoint, Path = path, UsePolarPath = usePolarPath, DisplayedSamples = displayedSamples, MaximumHeight = maximumHeight, AudioDuration = audioDuration, AudioOffset = audioOffset, Thickness = thickness, Softness = softness, RandomSeed = randomSeed, InsideColor = insideColor, OutsideColor = outsideColor, WaveformOptions = waveformOptions, DisplayOptions = displayOptions, CompositeOnOriginal = compositeOnOriginal });

    /// <summary>
    /// Create a configured `Audio Waveform` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Audio Waveform` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAudioWaveform(CreateAudioWaveformOptions options) => Api.CreateAudioWaveform(new Model.CreateAudioWaveformRequest(audioDuration: options.AudioDuration, audioLayer: options.AudioLayer, audioOffset: options.AudioOffset, compositeOnOriginal: options.CompositeOnOriginal, displayOptions: options.DisplayOptions, displayedSamples: options.DisplayedSamples, endPoint: options.EndPoint, insideColor: options.InsideColor, maximumHeight: options.MaximumHeight, outsideColor: options.OutsideColor, path: options.Path, randomSeed: options.RandomSeed, softness: options.Softness, startPoint: options.StartPoint, thickness: options.Thickness, usePolarPath: options.UsePolarPath, waveformOptions: options.WaveformOptions));

    /// <summary>
    /// Create a configured `Beam` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="startPoint">Starting Point.</param>
    /// <param name="endPoint">Ending Point.</param>
    /// <param name="length">Length [range 0..100].</param>
    /// <param name="time">Time [range 0..100].</param>
    /// <param name="startThickness">Starting Thickness [range 0..4000].</param>
    /// <param name="endThickness">Ending Thickness [range 0..4000].</param>
    /// <param name="softness">Softness [range 0..100].</param>
    /// <param name="insideColor">Inside Color.</param>
    /// <param name="outsideColor">Outside Color.</param>
    /// <param name="perspective3d">3D Perspective.</param>
    /// <param name="compositeOnOriginal">Composite On Original.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBeam(Model.Vector2 startPoint, Model.Vector2 endPoint, double? length, double? time, double? startThickness, double? endThickness, double? softness, Model.Color4 insideColor, Model.Color4 outsideColor, bool? perspective3d, bool? compositeOnOriginal) =>
        CreateBeam(new CreateBeamOptions { StartPoint = startPoint, EndPoint = endPoint, Length = length, Time = time, StartThickness = startThickness, EndThickness = endThickness, Softness = softness, InsideColor = insideColor, OutsideColor = outsideColor, Perspective3d = perspective3d, CompositeOnOriginal = compositeOnOriginal });

    /// <summary>
    /// Create a configured `Beam` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Beam` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBeam(CreateBeamOptions options) => Api.CreateBeam(new Model.CreateBeamRequest(compositeOnOriginal: options.CompositeOnOriginal, endPoint: options.EndPoint, endThickness: options.EndThickness, insideColor: options.InsideColor, length: options.Length, outsideColor: options.OutsideColor, perspective3d: options.Perspective3d, softness: options.Softness, startPoint: options.StartPoint, startThickness: options.StartThickness, time: options.Time));

    /// <summary>
    /// Create a configured `Cell Pattern` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="cellPattern">Cell Pattern (0: Bubbles, 1: Crystals, 2: Plates, 3: Static Plates, 4: Crystallize, 5: Pillow, 6: Crystals HQ, 7: Plates HQ, 8: Static Plates HQ, 9: Crystallize HQ, 10: Mixed Crystals HQ, 11: Tubular).</param>
    /// <param name="invert">Invert.</param>
    /// <param name="contrast">Contrast [range 0..10000].</param>
    /// <param name="overflow">Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back).</param>
    /// <param name="disperse">Disperse [range 0..1.5].</param>
    /// <param name="size">Size [range 2..4000].</param>
    /// <param name="offset">Offset.</param>
    /// <param name="tilingOptionsEnableTiling">Enable Tiling.</param>
    /// <param name="tilingOptionsCellsHorizontal">Cells Horizontal [range 1..1000].</param>
    /// <param name="tilingOptionsCellsVertical">Cells Vertical [range 1..1000].</param>
    /// <param name="evolution">Evolution.</param>
    /// <param name="evolutionOptionsCycleEvolution">Cycle Evolution.</param>
    /// <param name="evolutionOptionsCycle">Cycle (in Revolutions) [range 1..1000].</param>
    /// <param name="evolutionOptionsRandomSeed">Random Seed [range 0..100000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCellPattern(int? cellPattern, bool? invert, double? contrast, int? overflow, double? disperse, double? size, Model.Vector2 offset, bool? tilingOptionsEnableTiling, double? tilingOptionsCellsHorizontal, double? tilingOptionsCellsVertical, double? evolution, bool? evolutionOptionsCycleEvolution, double? evolutionOptionsCycle, double? evolutionOptionsRandomSeed) =>
        CreateCellPattern(new CreateCellPatternOptions { CellPattern = cellPattern, Invert = invert, Contrast = contrast, Overflow = overflow, Disperse = disperse, Size = size, Offset = offset, TilingOptionsEnableTiling = tilingOptionsEnableTiling, TilingOptionsCellsHorizontal = tilingOptionsCellsHorizontal, TilingOptionsCellsVertical = tilingOptionsCellsVertical, Evolution = evolution, EvolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution, EvolutionOptionsCycle = evolutionOptionsCycle, EvolutionOptionsRandomSeed = evolutionOptionsRandomSeed });

    /// <summary>
    /// Create a configured `Cell Pattern` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Cell Pattern` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCellPattern(CreateCellPatternOptions options) => Api.CreateCellPattern(new Model.CreateCellPatternRequest(cellPattern: options.CellPattern, contrast: options.Contrast, disperse: options.Disperse, evolution: options.Evolution, evolutionOptionsCycle: options.EvolutionOptionsCycle, evolutionOptionsCycleEvolution: options.EvolutionOptionsCycleEvolution, evolutionOptionsRandomSeed: options.EvolutionOptionsRandomSeed, invert: options.Invert, offset: options.Offset, overflow: options.Overflow, size: options.Size, tilingOptionsCellsHorizontal: options.TilingOptionsCellsHorizontal, tilingOptionsCellsVertical: options.TilingOptionsCellsVertical, tilingOptionsEnableTiling: options.TilingOptionsEnableTiling));

    /// <summary>
    /// Create a configured `Checkerboard` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="anchor">Anchor.</param>
    /// <param name="sizeFrom">Size From (0: Corner Point, 1: Width Slider, 2: Width &amp; Height Sliders).</param>
    /// <param name="corner">Corner.</param>
    /// <param name="width">Width [range 1..4000].</param>
    /// <param name="height">Height [range 1..4000].</param>
    /// <param name="featherFeatherWidth">Width [range 0..1000].</param>
    /// <param name="featherFeatherHeight">Height [range 0..1000].</param>
    /// <param name="color">Color.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="blendingMode">Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCheckerboard(Model.Vector2 anchor, int? sizeFrom, Model.Vector2 corner, double? width, double? height, double? featherFeatherWidth, double? featherFeatherHeight, Model.Color4 color, double? opacity, int? blendingMode) =>
        CreateCheckerboard(new CreateCheckerboardOptions { Anchor = anchor, SizeFrom = sizeFrom, Corner = corner, Width = width, Height = height, FeatherFeatherWidth = featherFeatherWidth, FeatherFeatherHeight = featherFeatherHeight, Color = color, Opacity = opacity, BlendingMode = blendingMode });

    /// <summary>
    /// Create a configured `Checkerboard` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Checkerboard` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCheckerboard(CreateCheckerboardOptions options) => Api.CreateCheckerboard(new Model.CreateCheckerboardRequest(anchor: options.Anchor, blendingMode: options.BlendingMode, color: options.Color, corner: options.Corner, featherFeatherHeight: options.FeatherFeatherHeight, featherFeatherWidth: options.FeatherFeatherWidth, height: options.Height, opacity: options.Opacity, sizeFrom: options.SizeFrom, width: options.Width));

    /// <summary>
    /// Create a configured `Circle` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="center">Center.</param>
    /// <param name="radius">Radius [range 0..4000].</param>
    /// <param name="edge">Edge (0: None, 1: Edge Radius, 2: Thickness, 3: Thickness * Radius, 4: Thickness &amp; Feather * Radius).</param>
    /// <param name="edgeRadius">Edge Radius [range 0..4000].</param>
    /// <param name="thickness">Thickness [range 0..4000].</param>
    /// <param name="featherFeather">Feather Outer Edge [range 0..1000].</param>
    /// <param name="featherFeatherInner">Feather Inner Edge [range 0..1000].</param>
    /// <param name="invert">Invert Circle.</param>
    /// <param name="color">Color.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="blendingMode">Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCircle(Model.Vector2 center, double? radius, int? edge, double? edgeRadius, double? thickness, double? featherFeather, double? featherFeatherInner, bool? invert, Model.Color4 color, double? opacity, int? blendingMode) =>
        CreateCircle(new CreateCircleOptions { Center = center, Radius = radius, Edge = edge, EdgeRadius = edgeRadius, Thickness = thickness, FeatherFeather = featherFeather, FeatherFeatherInner = featherFeatherInner, Invert = invert, Color = color, Opacity = opacity, BlendingMode = blendingMode });

    /// <summary>
    /// Create a configured `Circle` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Circle` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCircle(CreateCircleOptions options) => Api.CreateCircle(new Model.CreateCircleRequest(blendingMode: options.BlendingMode, center: options.Center, color: options.Color, edge: options.Edge, edgeRadius: options.EdgeRadius, featherFeather: options.FeatherFeather, featherFeatherInner: options.FeatherFeatherInner, invert: options.Invert, opacity: options.Opacity, radius: options.Radius, thickness: options.Thickness));

    /// <summary>
    /// Create a configured `Ellipse` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="center">Center.</param>
    /// <param name="width">Width [range 0..30000].</param>
    /// <param name="height">Height [range 0..30000].</param>
    /// <param name="thickness">Thickness [range 0..3000].</param>
    /// <param name="softness">Softness [range 0..100].</param>
    /// <param name="insideColor">Inside Color.</param>
    /// <param name="outsideColor">Outside Color.</param>
    /// <param name="compositeOnOriginal">Composite On Original.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEllipse(Model.Vector2 center, double? width, double? height, double? thickness, double? softness, Model.Color4 insideColor, Model.Color4 outsideColor, bool? compositeOnOriginal) =>
        CreateEllipse(new CreateEllipseOptions { Center = center, Width = width, Height = height, Thickness = thickness, Softness = softness, InsideColor = insideColor, OutsideColor = outsideColor, CompositeOnOriginal = compositeOnOriginal });

    /// <summary>
    /// Create a configured `Ellipse` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Ellipse` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEllipse(CreateEllipseOptions options) => Api.CreateEllipse(new Model.CreateEllipseRequest(center: options.Center, compositeOnOriginal: options.CompositeOnOriginal, height: options.Height, insideColor: options.InsideColor, outsideColor: options.OutsideColor, softness: options.Softness, thickness: options.Thickness, width: options.Width));

    /// <summary>
    /// Create a configured `Eyedropper Fill` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="samplePoint">Sample Point.</param>
    /// <param name="sampleRadius">Sample Radius [range 0..1000].</param>
    /// <param name="averagePixelColors">Average Pixel Colors (0: Skip Empty, 1: All, 2: All Premultiplied, 3: Including Alpha).</param>
    /// <param name="maintainOriginalAlpha">Maintain Original Alpha.</param>
    /// <param name="blendWithOriginal">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEyedropperFill(Model.Vector2 samplePoint, double? sampleRadius, int? averagePixelColors, bool? maintainOriginalAlpha, double? blendWithOriginal) =>
        CreateEyedropperFill(new CreateEyedropperFillOptions { SamplePoint = samplePoint, SampleRadius = sampleRadius, AveragePixelColors = averagePixelColors, MaintainOriginalAlpha = maintainOriginalAlpha, BlendWithOriginal = blendWithOriginal });

    /// <summary>
    /// Create a configured `Eyedropper Fill` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Eyedropper Fill` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEyedropperFill(CreateEyedropperFillOptions options) => Api.CreateEyedropperFill(new Model.CreateEyedropperFillRequest(averagePixelColors: options.AveragePixelColors, blendWithOriginal: options.BlendWithOriginal, maintainOriginalAlpha: options.MaintainOriginalAlpha, samplePoint: options.SamplePoint, sampleRadius: options.SampleRadius));

    /// <summary>
    /// Create a configured `Fill` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="fillMask">Fill Mask.</param>
    /// <param name="allMasks">All Masks.</param>
    /// <param name="color">Color.</param>
    /// <param name="invert">Invert.</param>
    /// <param name="horizontalFeather">Horizontal Feather [range 0..5000].</param>
    /// <param name="verticalFeather">Vertical Feather [range 0..5000].</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFill(double? fillMask, bool? allMasks, Model.Color4 color, bool? invert, double? horizontalFeather, double? verticalFeather, double? opacity) =>
        CreateFill(new CreateFillOptions { FillMask = fillMask, AllMasks = allMasks, Color = color, Invert = invert, HorizontalFeather = horizontalFeather, VerticalFeather = verticalFeather, Opacity = opacity });

    /// <summary>
    /// Create a configured `Fill` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Fill` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFill(CreateFillOptions options) => Api.CreateFill(new Model.CreateFillRequest(allMasks: options.AllMasks, color: options.Color, fillMask: options.FillMask, horizontalFeather: options.HorizontalFeather, invert: options.Invert, opacity: options.Opacity, verticalFeather: options.VerticalFeather));

    /// <summary>
    /// Create a configured `Fractal` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="setChoice">Set Choice (0: Mandelbrot, 1: Mandelbrot Inverse, 2: Mandelbrot Over Julia, 3: Mandelbrot Inverse Over Julia, 4: Julia, 5: Julia Inverse).</param>
    /// <param name="equation">Equation (0: z = z^2 + c, 1: z = z^3 + c, 2: z = z^4 + c).</param>
    /// <param name="mandelbrotMandelbrotX">X (Real) [range -2..2].</param>
    /// <param name="mandelbrotMandelbrotY">Y (Imaginary) [range -2..2].</param>
    /// <param name="mandelbrotMandelbrotMagnification">Magnification [range -5..30].</param>
    /// <param name="mandelbrotMandelbrotEscapeLimit">Escape Limit [range 1..1000].</param>
    /// <param name="juliaJuliaX">X (Real) [range -2..2].</param>
    /// <param name="juliaJuliaY">Y (Imaginary) [range -2..2].</param>
    /// <param name="juliaJuliaMagnification">Magnification [range -5..30].</param>
    /// <param name="juliaJuliaEscapeLimit">Escape Limit [range 1..1000].</param>
    /// <param name="postInversionOffsetPostInversionX">X Offset [range -2..2].</param>
    /// <param name="postInversionOffsetPostInversionY">Y Offset [range -2..2].</param>
    /// <param name="fractalColorOverlay">Overlay.</param>
    /// <param name="fractalColorTransparency">Transparency.</param>
    /// <param name="fractalColorPalette">Palette (0: Lightness Gradient, 1: Hue Wheel, 2: Black And White, 3: Solid Color).</param>
    /// <param name="fractalColorHue">Hue.</param>
    /// <param name="fractalColorCycleSteps">Cycle Steps [range 1..1000].</param>
    /// <param name="fractalColorCycleOffset">Cycle Offset.</param>
    /// <param name="fractalColorEdgeHighlight">Edge Highlight.</param>
    /// <param name="highQualitySettingsSamplingMethod">Oversample Method (0: Edge Detect-Fast-May Miss Pixels, 1: Brute Force-Slow-Every Pixel).</param>
    /// <param name="highQualitySettingsSamplingFactor">Oversample Factor [range 1..9].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFractal(int? setChoice, int? equation, double? mandelbrotMandelbrotX, double? mandelbrotMandelbrotY, double? mandelbrotMandelbrotMagnification, double? mandelbrotMandelbrotEscapeLimit, double? juliaJuliaX, double? juliaJuliaY, double? juliaJuliaMagnification, double? juliaJuliaEscapeLimit, double? postInversionOffsetPostInversionX, double? postInversionOffsetPostInversionY, bool? fractalColorOverlay, bool? fractalColorTransparency, int? fractalColorPalette, double? fractalColorHue, double? fractalColorCycleSteps, double? fractalColorCycleOffset, bool? fractalColorEdgeHighlight, int? highQualitySettingsSamplingMethod, double? highQualitySettingsSamplingFactor) =>
        CreateFractal(new CreateFractalOptions { SetChoice = setChoice, Equation = equation, MandelbrotMandelbrotX = mandelbrotMandelbrotX, MandelbrotMandelbrotY = mandelbrotMandelbrotY, MandelbrotMandelbrotMagnification = mandelbrotMandelbrotMagnification, MandelbrotMandelbrotEscapeLimit = mandelbrotMandelbrotEscapeLimit, JuliaJuliaX = juliaJuliaX, JuliaJuliaY = juliaJuliaY, JuliaJuliaMagnification = juliaJuliaMagnification, JuliaJuliaEscapeLimit = juliaJuliaEscapeLimit, PostInversionOffsetPostInversionX = postInversionOffsetPostInversionX, PostInversionOffsetPostInversionY = postInversionOffsetPostInversionY, FractalColorOverlay = fractalColorOverlay, FractalColorTransparency = fractalColorTransparency, FractalColorPalette = fractalColorPalette, FractalColorHue = fractalColorHue, FractalColorCycleSteps = fractalColorCycleSteps, FractalColorCycleOffset = fractalColorCycleOffset, FractalColorEdgeHighlight = fractalColorEdgeHighlight, HighQualitySettingsSamplingMethod = highQualitySettingsSamplingMethod, HighQualitySettingsSamplingFactor = highQualitySettingsSamplingFactor });

    /// <summary>
    /// Create a configured `Fractal` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Fractal` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFractal(CreateFractalOptions options) => Api.CreateFractal(new Model.CreateFractalRequest(equation: options.Equation, fractalColorCycleOffset: options.FractalColorCycleOffset, fractalColorCycleSteps: options.FractalColorCycleSteps, fractalColorEdgeHighlight: options.FractalColorEdgeHighlight, fractalColorHue: options.FractalColorHue, fractalColorOverlay: options.FractalColorOverlay, fractalColorPalette: options.FractalColorPalette, fractalColorTransparency: options.FractalColorTransparency, highQualitySettingsSamplingFactor: options.HighQualitySettingsSamplingFactor, highQualitySettingsSamplingMethod: options.HighQualitySettingsSamplingMethod, juliaJuliaEscapeLimit: options.JuliaJuliaEscapeLimit, juliaJuliaMagnification: options.JuliaJuliaMagnification, juliaJuliaX: options.JuliaJuliaX, juliaJuliaY: options.JuliaJuliaY, mandelbrotMandelbrotEscapeLimit: options.MandelbrotMandelbrotEscapeLimit, mandelbrotMandelbrotMagnification: options.MandelbrotMandelbrotMagnification, mandelbrotMandelbrotX: options.MandelbrotMandelbrotX, mandelbrotMandelbrotY: options.MandelbrotMandelbrotY, postInversionOffsetPostInversionX: options.PostInversionOffsetPostInversionX, postInversionOffsetPostInversionY: options.PostInversionOffsetPostInversionY, setChoice: options.SetChoice));

    /// <summary>
    /// Create a configured `Gradient Ramp` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="start">Start of Ramp.</param>
    /// <param name="startColor">Start Color.</param>
    /// <param name="end">End of Ramp.</param>
    /// <param name="endColor">End Color.</param>
    /// <param name="shape">Ramp Shape (0: Linear Ramp, 1: Radial Ramp).</param>
    /// <param name="scatter">Ramp Scatter [range 0..512].</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGradientRamp(Model.Vector2 start, Model.Color4 startColor, Model.Vector2 end, Model.Color4 endColor, int? shape, double? scatter, double? blend) =>
        CreateGradientRamp(new CreateGradientRampOptions { Start = start, StartColor = startColor, End = end, EndColor = endColor, Shape = shape, Scatter = scatter, Blend = blend });

    /// <summary>
    /// Create a configured `Gradient Ramp` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Gradient Ramp` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGradientRamp(CreateGradientRampOptions options) => Api.CreateGradientRamp(new Model.CreateGradientRampRequest(blend: options.Blend, end: options.End, endColor: options.EndColor, scatter: options.Scatter, shape: options.Shape, start: options.Start, startColor: options.StartColor));

    /// <summary>
    /// Create a configured `Grid` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="anchor">Anchor.</param>
    /// <param name="sizeFrom">Size From (0: Corner Point, 1: Width Slider, 2: Width &amp; Height Sliders).</param>
    /// <param name="corner">Corner.</param>
    /// <param name="width">Width [range 1..4000].</param>
    /// <param name="height">Height [range 1..4000].</param>
    /// <param name="border">Border [range 0..2000].</param>
    /// <param name="featherFeatherWidth">Width [range 0..1000].</param>
    /// <param name="featherFeatherHeight">Height [range 0..1000].</param>
    /// <param name="invertGrid">Invert Grid.</param>
    /// <param name="color">Color.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="blendingMode">Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGrid(Model.Vector2 anchor, int? sizeFrom, Model.Vector2 corner, double? width, double? height, double? border, double? featherFeatherWidth, double? featherFeatherHeight, bool? invertGrid, Model.Color4 color, double? opacity, int? blendingMode) =>
        CreateGrid(new CreateGridOptions { Anchor = anchor, SizeFrom = sizeFrom, Corner = corner, Width = width, Height = height, Border = border, FeatherFeatherWidth = featherFeatherWidth, FeatherFeatherHeight = featherFeatherHeight, InvertGrid = invertGrid, Color = color, Opacity = opacity, BlendingMode = blendingMode });

    /// <summary>
    /// Create a configured `Grid` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Grid` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGrid(CreateGridOptions options) => Api.CreateGrid(new Model.CreateGridRequest(anchor: options.Anchor, blendingMode: options.BlendingMode, border: options.Border, color: options.Color, corner: options.Corner, featherFeatherHeight: options.FeatherFeatherHeight, featherFeatherWidth: options.FeatherFeatherWidth, height: options.Height, invertGrid: options.InvertGrid, opacity: options.Opacity, sizeFrom: options.SizeFrom, width: options.Width));

    /// <summary>
    /// Create a configured `Lens Flare` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="flareCenter">Flare Center.</param>
    /// <param name="flareBrightness">Flare Brightness [range 0..300].</param>
    /// <param name="lensType">Lens Type (0: 50-300mm Zoom, 1: 35mm Prime, 2: 105mm Prime).</param>
    /// <param name="blendWithOriginal">Blend With Original [range 0..100].</param>
    /// <param name="spikeRotation">Spike Rotation.</param>
    /// <param name="spikeLength">Spike Length [range 0..400].</param>
    /// <param name="flareColor">Flare Color.</param>
    /// <param name="spikeColor">Spike Color.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLensFlare(Model.Vector2 flareCenter, double? flareBrightness, int? lensType, double? blendWithOriginal, double? spikeRotation, double? spikeLength, Model.Color4 flareColor, Model.Color4 spikeColor) =>
        CreateLensFlare(new CreateLensFlareOptions { FlareCenter = flareCenter, FlareBrightness = flareBrightness, LensType = lensType, BlendWithOriginal = blendWithOriginal, SpikeRotation = spikeRotation, SpikeLength = spikeLength, FlareColor = flareColor, SpikeColor = spikeColor });

    /// <summary>
    /// Create a configured `Lens Flare` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Lens Flare` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLensFlare(CreateLensFlareOptions options) => Api.CreateLensFlare(new Model.CreateLensFlareRequest(blendWithOriginal: options.BlendWithOriginal, flareBrightness: options.FlareBrightness, flareCenter: options.FlareCenter, flareColor: options.FlareColor, lensType: options.LensType, spikeColor: options.SpikeColor, spikeLength: options.SpikeLength, spikeRotation: options.SpikeRotation));

    /// <summary>
    /// Create a configured `Light Rays` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="intensity">Intensity [range 0..600].</param>
    /// <param name="center">Center.</param>
    /// <param name="radius">Radius [range 0..4000].</param>
    /// <param name="warpSoftness">Warp Softness [range 0..400].</param>
    /// <param name="shape">Shape (0: Round, 1: Square).</param>
    /// <param name="direction">Direction (0: Away From Center, 1: Toward Center).</param>
    /// <param name="colorFromSource">Color from Source.</param>
    /// <param name="allowBrightening">Allow Brightening.</param>
    /// <param name="color">Color.</param>
    /// <param name="transferMode">Transfer Mode (0: Add, 1: Lighten, 2: Screen, 3: None).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLightRays(double? intensity, Model.Vector2 center, double? radius, double? warpSoftness, int? shape, int? direction, bool? colorFromSource, bool? allowBrightening, Model.Color4 color, int? transferMode) =>
        CreateLightRays(new CreateLightRaysOptions { Intensity = intensity, Center = center, Radius = radius, WarpSoftness = warpSoftness, Shape = shape, Direction = direction, ColorFromSource = colorFromSource, AllowBrightening = allowBrightening, Color = color, TransferMode = transferMode });

    /// <summary>
    /// Create a configured `Light Rays` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Light Rays` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLightRays(CreateLightRaysOptions options) => Api.CreateLightRays(new Model.CreateLightRaysRequest(allowBrightening: options.AllowBrightening, center: options.Center, color: options.Color, colorFromSource: options.ColorFromSource, direction: options.Direction, intensity: options.Intensity, radius: options.Radius, shape: options.Shape, transferMode: options.TransferMode, warpSoftness: options.WarpSoftness));

    /// <summary>
    /// Create a configured `Light Sweep` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="center">Center.</param>
    /// <param name="direction">Direction.</param>
    /// <param name="shape">Shape (0: Linear, 1: Smooth, 2: Sharp).</param>
    /// <param name="width">Width [range 0..4000].</param>
    /// <param name="sweepIntensity">Sweep Intensity [range 0..500].</param>
    /// <param name="edgeIntensity">Edge Intensity [range 0..500].</param>
    /// <param name="edgeThickness">Edge Thickness [range 0..100].</param>
    /// <param name="lightColor">Light Color.</param>
    /// <param name="lightReceptionMode">Light Reception (0: Add, 1: Composite, 2: Cutout).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLightSweep(Model.Vector2 center, double? direction, int? shape, double? width, double? sweepIntensity, double? edgeIntensity, double? edgeThickness, Model.Color4 lightColor, int? lightReceptionMode) =>
        CreateLightSweep(new CreateLightSweepOptions { Center = center, Direction = direction, Shape = shape, Width = width, SweepIntensity = sweepIntensity, EdgeIntensity = edgeIntensity, EdgeThickness = edgeThickness, LightColor = lightColor, LightReceptionMode = lightReceptionMode });

    /// <summary>
    /// Create a configured `Light Sweep` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Light Sweep` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLightSweep(CreateLightSweepOptions options) => Api.CreateLightSweep(new Model.CreateLightSweepRequest(center: options.Center, direction: options.Direction, edgeIntensity: options.EdgeIntensity, edgeThickness: options.EdgeThickness, lightColor: options.LightColor, lightReceptionMode: options.LightReceptionMode, shape: options.Shape, sweepIntensity: options.SweepIntensity, width: options.Width));

    /// <summary>
    /// Create a configured `Paint Beads` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="brushPosition">Brush Position.</param>
    /// <param name="strokeWidth">Stroke Width [range 0..500].</param>
    /// <param name="density">Density [range 0..32].</param>
    /// <param name="timeSpan">Time Span (sec) [range 0..60].</param>
    /// <param name="reflection">Reflection.</param>
    /// <param name="strength">Strength [range 0..100].</param>
    /// <param name="style">Style (0: Over Layer, 1: Glue Only).</param>
    /// <param name="wobbleWidth">Wobble Width [range 0..1000].</param>
    /// <param name="wobbleHeight">Wobble Height [range 0..1000].</param>
    /// <param name="wobbleSpeed">Wobble Speed [range -100..100].</param>
    /// <param name="lightUsing">Using (0: Effect Light, 1: AE Lights).</param>
    /// <param name="lightLightIntensity">Light Intensity [range 0..1000].</param>
    /// <param name="lightLightColor">Light Color.</param>
    /// <param name="lightLightType">Light Type (0: Distant Light, 1: Point Light).</param>
    /// <param name="lightLightHeight">Light Height [range -100..100].</param>
    /// <param name="lightLightPosition">Light Position.</param>
    /// <param name="lightLightDirection">Light Direction.</param>
    /// <param name="shadingAmbient">Ambient [range 0..200].</param>
    /// <param name="shadingDiffuse">Diffuse [range 0..200].</param>
    /// <param name="shadingSpecular">Specular [range 0..200].</param>
    /// <param name="shadingRoughness">Roughness [range 0.001..1].</param>
    /// <param name="shadingMetal">Metal [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePaintBeads(Model.Vector2 brushPosition, double? strokeWidth, double? density, double? timeSpan, double? reflection, double? strength, int? style, double? wobbleWidth, double? wobbleHeight, double? wobbleSpeed, int? lightUsing, double? lightLightIntensity, Model.Color4 lightLightColor, int? lightLightType, double? lightLightHeight, Model.Vector2 lightLightPosition, double? lightLightDirection, double? shadingAmbient, double? shadingDiffuse, double? shadingSpecular, double? shadingRoughness, double? shadingMetal) =>
        CreatePaintBeads(new CreatePaintBeadsOptions { BrushPosition = brushPosition, StrokeWidth = strokeWidth, Density = density, TimeSpan = timeSpan, Reflection = reflection, Strength = strength, Style = style, WobbleWidth = wobbleWidth, WobbleHeight = wobbleHeight, WobbleSpeed = wobbleSpeed, LightUsing = lightUsing, LightLightIntensity = lightLightIntensity, LightLightColor = lightLightColor, LightLightType = lightLightType, LightLightHeight = lightLightHeight, LightLightPosition = lightLightPosition, LightLightDirection = lightLightDirection, ShadingAmbient = shadingAmbient, ShadingDiffuse = shadingDiffuse, ShadingSpecular = shadingSpecular, ShadingRoughness = shadingRoughness, ShadingMetal = shadingMetal });

    /// <summary>
    /// Create a configured `Paint Beads` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Paint Beads` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePaintBeads(CreatePaintBeadsOptions options) => Api.CreatePaintBeads(new Model.CreatePaintBeadsRequest(brushPosition: options.BrushPosition, density: options.Density, lightLightColor: options.LightLightColor, lightLightDirection: options.LightLightDirection, lightLightHeight: options.LightLightHeight, lightLightIntensity: options.LightLightIntensity, lightLightPosition: options.LightLightPosition, lightLightType: options.LightLightType, lightUsing: options.LightUsing, reflection: options.Reflection, shadingAmbient: options.ShadingAmbient, shadingDiffuse: options.ShadingDiffuse, shadingMetal: options.ShadingMetal, shadingRoughness: options.ShadingRoughness, shadingSpecular: options.ShadingSpecular, strength: options.Strength, strokeWidth: options.StrokeWidth, style: options.Style, timeSpan: options.TimeSpan, wobbleHeight: options.WobbleHeight, wobbleSpeed: options.WobbleSpeed, wobbleWidth: options.WobbleWidth));

    /// <summary>
    /// Create a configured `Paint Bucket` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="fillPoint">Fill Point.</param>
    /// <param name="fillSelector">Fill Selector (0: Color &amp; Alpha, 1: Straight Color, 2: Transparency, 3: Opacity, 4: Alpha Channel).</param>
    /// <param name="tolerance">Tolerance [range 0..255].</param>
    /// <param name="viewThreshold">View Threshold.</param>
    /// <param name="stroke">Stroke (0: Antialias, 1: Feather, 2: Spread, 3: Choke, 4: Stroke).</param>
    /// <param name="featherSoftness">Feather Softness [range 0..100].</param>
    /// <param name="spreadRadius">Spread Radius [range 0..100].</param>
    /// <param name="strokeWidth">Stroke Width [range 0..100].</param>
    /// <param name="invertFill">Invert Fill.</param>
    /// <param name="color">Color.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="blendingMode">Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Hue, 5: Saturation, 6: Color, 7: Luminosity, 8: Behind, 9: Fill Only).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePaintBucket(Model.Vector2 fillPoint, int? fillSelector, double? tolerance, bool? viewThreshold, int? stroke, double? featherSoftness, double? spreadRadius, double? strokeWidth, bool? invertFill, Model.Color4 color, double? opacity, int? blendingMode) =>
        CreatePaintBucket(new CreatePaintBucketOptions { FillPoint = fillPoint, FillSelector = fillSelector, Tolerance = tolerance, ViewThreshold = viewThreshold, Stroke = stroke, FeatherSoftness = featherSoftness, SpreadRadius = spreadRadius, StrokeWidth = strokeWidth, InvertFill = invertFill, Color = color, Opacity = opacity, BlendingMode = blendingMode });

    /// <summary>
    /// Create a configured `Paint Bucket` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Paint Bucket` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePaintBucket(CreatePaintBucketOptions options) => Api.CreatePaintBucket(new Model.CreatePaintBucketRequest(blendingMode: options.BlendingMode, color: options.Color, featherSoftness: options.FeatherSoftness, fillPoint: options.FillPoint, fillSelector: options.FillSelector, invertFill: options.InvertFill, opacity: options.Opacity, spreadRadius: options.SpreadRadius, stroke: options.Stroke, strokeWidth: options.StrokeWidth, tolerance: options.Tolerance, viewThreshold: options.ViewThreshold));

    /// <summary>
    /// Create a configured `Radial Light Burst` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="center">Center.</param>
    /// <param name="intensity">Intensity [range 0..600].</param>
    /// <param name="rayLength">Ray Length [range 0..100].</param>
    /// <param name="burst">Burst (0: Straight, 1: Fade, 2: Center).</param>
    /// <param name="haloAlpha">Halo Alpha.</param>
    /// <param name="setColor">Set Color.</param>
    /// <param name="color">Color.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRadialLightBurst(Model.Vector2 center, double? intensity, double? rayLength, int? burst, bool? haloAlpha, bool? setColor, Model.Color4 color) =>
        CreateRadialLightBurst(new CreateRadialLightBurstOptions { Center = center, Intensity = intensity, RayLength = rayLength, Burst = burst, HaloAlpha = haloAlpha, SetColor = setColor, Color = color });

    /// <summary>
    /// Create a configured `Radial Light Burst` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Radial Light Burst` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRadialLightBurst(CreateRadialLightBurstOptions options) => Api.CreateRadialLightBurst(new Model.CreateRadialLightBurstRequest(burst: options.Burst, center: options.Center, color: options.Color, haloAlpha: options.HaloAlpha, intensity: options.Intensity, rayLength: options.RayLength, setColor: options.SetColor));

    /// <summary>
    /// Create a configured `Radio Waves` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="producerPoint">Producer Point.</param>
    /// <param name="parametersAreSetAt">Parameters Are Set At (0: Birth, 1: Each Frame).</param>
    /// <param name="renderQuality">Render Quality [range 1..10].</param>
    /// <param name="waveType">Wave Type (0: Polygon, 1: Image Contours, 2: Mask).</param>
    /// <param name="polygonSides">Sides [range 3..64].</param>
    /// <param name="polygonCurveSize">Curve Size [range 0..100].</param>
    /// <param name="polygonCurvyness">Curvyness [range -100..100].</param>
    /// <param name="polygonStar">Star.</param>
    /// <param name="polygonStarDepth">Star Depth [range -1..1].</param>
    /// <param name="imageContourSourceLayer">Source Layer.</param>
    /// <param name="imageContourSourceCenter">Source Center.</param>
    /// <param name="imageContourValueChannel">Value Channel (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).</param>
    /// <param name="imageContourInvertInput">Invert Input.</param>
    /// <param name="imageContourValueThreshold">Value Threshold [range 0..255].</param>
    /// <param name="imageContourPreBlur">Pre-Blur [range 0..100].</param>
    /// <param name="imageContourTolerance">Tolerance [range 0..100].</param>
    /// <param name="imageContourContour">Contour [range 0..100].</param>
    /// <param name="waveMaskMask">Mask.</param>
    /// <param name="waveMotionFrequency">Frequency [range 0.01..100].</param>
    /// <param name="waveMotionExpansion">Expansion [range 0..10000].</param>
    /// <param name="waveMotionOrientation">Orientation.</param>
    /// <param name="waveMotionDirection">Direction.</param>
    /// <param name="waveMotionVelocity">Velocity [range 0..10000].</param>
    /// <param name="waveMotionSpin">Spin [range -3600..3600].</param>
    /// <param name="waveMotionLifespan">Lifespan (sec) [range 0.01..100].</param>
    /// <param name="waveMotionReflection">Reflection.</param>
    /// <param name="waveStrokeProfile">Profile (0: Square, 1: Taper Front, 2: Taper Back, 3: Taper Both, 4: Sine, 5: Sawtooth Out, 6: Sawtooth In).</param>
    /// <param name="waveStrokeColor">Color.</param>
    /// <param name="waveStrokeOpacity">Opacity [range 0..100].</param>
    /// <param name="waveStrokeFadeInTime">Fade-in Time [range 0..100].</param>
    /// <param name="waveStrokeFadeOutTime">Fade-out Time [range 0..100].</param>
    /// <param name="waveStrokeStartWidth">Start Width [range 0..1000].</param>
    /// <param name="waveStrokeEndWidth">End Width [range 0..1000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRadioWaves(Model.Vector2 producerPoint, int? parametersAreSetAt, double? renderQuality, int? waveType, double? polygonSides, double? polygonCurveSize, double? polygonCurvyness, bool? polygonStar, double? polygonStarDepth, int? imageContourSourceLayer, Model.Vector2 imageContourSourceCenter, int? imageContourValueChannel, bool? imageContourInvertInput, double? imageContourValueThreshold, double? imageContourPreBlur, double? imageContourTolerance, double? imageContourContour, double? waveMaskMask, double? waveMotionFrequency, double? waveMotionExpansion, double? waveMotionOrientation, double? waveMotionDirection, double? waveMotionVelocity, double? waveMotionSpin, double? waveMotionLifespan, bool? waveMotionReflection, int? waveStrokeProfile, Model.Color4 waveStrokeColor, double? waveStrokeOpacity, double? waveStrokeFadeInTime, double? waveStrokeFadeOutTime, double? waveStrokeStartWidth, double? waveStrokeEndWidth) =>
        CreateRadioWaves(new CreateRadioWavesOptions { ProducerPoint = producerPoint, ParametersAreSetAt = parametersAreSetAt, RenderQuality = renderQuality, WaveType = waveType, PolygonSides = polygonSides, PolygonCurveSize = polygonCurveSize, PolygonCurvyness = polygonCurvyness, PolygonStar = polygonStar, PolygonStarDepth = polygonStarDepth, ImageContourSourceLayer = imageContourSourceLayer, ImageContourSourceCenter = imageContourSourceCenter, ImageContourValueChannel = imageContourValueChannel, ImageContourInvertInput = imageContourInvertInput, ImageContourValueThreshold = imageContourValueThreshold, ImageContourPreBlur = imageContourPreBlur, ImageContourTolerance = imageContourTolerance, ImageContourContour = imageContourContour, WaveMaskMask = waveMaskMask, WaveMotionFrequency = waveMotionFrequency, WaveMotionExpansion = waveMotionExpansion, WaveMotionOrientation = waveMotionOrientation, WaveMotionDirection = waveMotionDirection, WaveMotionVelocity = waveMotionVelocity, WaveMotionSpin = waveMotionSpin, WaveMotionLifespan = waveMotionLifespan, WaveMotionReflection = waveMotionReflection, WaveStrokeProfile = waveStrokeProfile, WaveStrokeColor = waveStrokeColor, WaveStrokeOpacity = waveStrokeOpacity, WaveStrokeFadeInTime = waveStrokeFadeInTime, WaveStrokeFadeOutTime = waveStrokeFadeOutTime, WaveStrokeStartWidth = waveStrokeStartWidth, WaveStrokeEndWidth = waveStrokeEndWidth });

    /// <summary>
    /// Create a configured `Radio Waves` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Radio Waves` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRadioWaves(CreateRadioWavesOptions options) => Api.CreateRadioWaves(new Model.CreateRadioWavesRequest(imageContourContour: options.ImageContourContour, imageContourInvertInput: options.ImageContourInvertInput, imageContourPreBlur: options.ImageContourPreBlur, imageContourSourceCenter: options.ImageContourSourceCenter, imageContourSourceLayer: options.ImageContourSourceLayer, imageContourTolerance: options.ImageContourTolerance, imageContourValueChannel: options.ImageContourValueChannel, imageContourValueThreshold: options.ImageContourValueThreshold, parametersAreSetAt: options.ParametersAreSetAt, polygonCurveSize: options.PolygonCurveSize, polygonCurvyness: options.PolygonCurvyness, polygonSides: options.PolygonSides, polygonStar: options.PolygonStar, polygonStarDepth: options.PolygonStarDepth, producerPoint: options.ProducerPoint, renderQuality: options.RenderQuality, waveMaskMask: options.WaveMaskMask, waveMotionDirection: options.WaveMotionDirection, waveMotionExpansion: options.WaveMotionExpansion, waveMotionFrequency: options.WaveMotionFrequency, waveMotionLifespan: options.WaveMotionLifespan, waveMotionOrientation: options.WaveMotionOrientation, waveMotionReflection: options.WaveMotionReflection, waveMotionSpin: options.WaveMotionSpin, waveMotionVelocity: options.WaveMotionVelocity, waveStrokeColor: options.WaveStrokeColor, waveStrokeEndWidth: options.WaveStrokeEndWidth, waveStrokeFadeInTime: options.WaveStrokeFadeInTime, waveStrokeFadeOutTime: options.WaveStrokeFadeOutTime, waveStrokeOpacity: options.WaveStrokeOpacity, waveStrokeProfile: options.WaveStrokeProfile, waveStrokeStartWidth: options.WaveStrokeStartWidth, waveType: options.WaveType));

    /// <summary>
    /// Create a configured `Scribble` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="scribble">Scribble (0: Single Mask, 1: All Masks, 2: All Masks Using Modes).</param>
    /// <param name="mask">Mask.</param>
    /// <param name="fillType">Fill Type (0: Inside, 1: Centered Edge, 2: Inside Edge, 3: Outside Edge, 4: Left Edge, 5: Right Edge).</param>
    /// <param name="edgeOptionsEdgeWidth">Edge Width [range 0..1000].</param>
    /// <param name="edgeOptionsEndCap">End Cap (0: Round, 1: Butt, 2: Projecting).</param>
    /// <param name="edgeOptionsJoin">Join (0: Round, 1: Miter, 2: Bevel).</param>
    /// <param name="edgeOptionsMiterLimit">Miter Limit [range 1..100].</param>
    /// <param name="color">Color.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="angle">Angle.</param>
    /// <param name="strokeWidth">Stroke Width [range 0.1..50].</param>
    /// <param name="strokeOptionsCurviness">Curviness [range 0..100].</param>
    /// <param name="strokeOptionsCurvinessVariation">Curviness Variation [range 0..100].</param>
    /// <param name="strokeOptionsSpacing">Spacing [range 0.1..100].</param>
    /// <param name="strokeOptionsSpacingVariation">Spacing Variation [range 0..100].</param>
    /// <param name="strokeOptionsPathOverlap">Path Overlap [range -100..100].</param>
    /// <param name="strokeOptionsPathOverlapVariation">Path Overlap Variation [range 0..100].</param>
    /// <param name="start">Start [range 0..100].</param>
    /// <param name="end">End [range 0..100].</param>
    /// <param name="startEndApplyTo">Start/End Apply To (0: All Strokes, 1: Each Stroke).</param>
    /// <param name="fillPathsSequentially">Fill Paths Sequentially.</param>
    /// <param name="wiggleType">Wiggle Type (0: Static, 1: Jumpy, 2: Smooth).</param>
    /// <param name="wigglesPerSecond">Wiggles/Second [range 0..100].</param>
    /// <param name="randomSeed">Random Seed [range 0..10000].</param>
    /// <param name="composite">Composite (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateScribble(int? scribble, double? mask, int? fillType, double? edgeOptionsEdgeWidth, int? edgeOptionsEndCap, int? edgeOptionsJoin, double? edgeOptionsMiterLimit, Model.Color4 color, double? opacity, double? angle, double? strokeWidth, double? strokeOptionsCurviness, double? strokeOptionsCurvinessVariation, double? strokeOptionsSpacing, double? strokeOptionsSpacingVariation, double? strokeOptionsPathOverlap, double? strokeOptionsPathOverlapVariation, double? start, double? end, int? startEndApplyTo, bool? fillPathsSequentially, int? wiggleType, double? wigglesPerSecond, double? randomSeed, int? composite) =>
        CreateScribble(new CreateScribbleOptions { Scribble = scribble, Mask = mask, FillType = fillType, EdgeOptionsEdgeWidth = edgeOptionsEdgeWidth, EdgeOptionsEndCap = edgeOptionsEndCap, EdgeOptionsJoin = edgeOptionsJoin, EdgeOptionsMiterLimit = edgeOptionsMiterLimit, Color = color, Opacity = opacity, Angle = angle, StrokeWidth = strokeWidth, StrokeOptionsCurviness = strokeOptionsCurviness, StrokeOptionsCurvinessVariation = strokeOptionsCurvinessVariation, StrokeOptionsSpacing = strokeOptionsSpacing, StrokeOptionsSpacingVariation = strokeOptionsSpacingVariation, StrokeOptionsPathOverlap = strokeOptionsPathOverlap, StrokeOptionsPathOverlapVariation = strokeOptionsPathOverlapVariation, Start = start, End = end, StartEndApplyTo = startEndApplyTo, FillPathsSequentially = fillPathsSequentially, WiggleType = wiggleType, WigglesPerSecond = wigglesPerSecond, RandomSeed = randomSeed, Composite = composite });

    /// <summary>
    /// Create a configured `Scribble` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Scribble` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateScribble(CreateScribbleOptions options) => Api.CreateScribble(new Model.CreateScribbleRequest(angle: options.Angle, color: options.Color, composite: options.Composite, edgeOptionsEdgeWidth: options.EdgeOptionsEdgeWidth, edgeOptionsEndCap: options.EdgeOptionsEndCap, edgeOptionsJoin: options.EdgeOptionsJoin, edgeOptionsMiterLimit: options.EdgeOptionsMiterLimit, end: options.End, fillPathsSequentially: options.FillPathsSequentially, fillType: options.FillType, mask: options.Mask, opacity: options.Opacity, randomSeed: options.RandomSeed, scribble: options.Scribble, start: options.Start, startEndApplyTo: options.StartEndApplyTo, strokeOptionsCurviness: options.StrokeOptionsCurviness, strokeOptionsCurvinessVariation: options.StrokeOptionsCurvinessVariation, strokeOptionsPathOverlap: options.StrokeOptionsPathOverlap, strokeOptionsPathOverlapVariation: options.StrokeOptionsPathOverlapVariation, strokeOptionsSpacing: options.StrokeOptionsSpacing, strokeOptionsSpacingVariation: options.StrokeOptionsSpacingVariation, strokeWidth: options.StrokeWidth, wiggleType: options.WiggleType, wigglesPerSecond: options.WigglesPerSecond));

    /// <summary>
    /// Create a configured `Stroke` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="path">Path.</param>
    /// <param name="allMasks">All Masks.</param>
    /// <param name="strokeSequentially">Stroke Sequentially.</param>
    /// <param name="color">Color.</param>
    /// <param name="brushSize">Brush Size [range 0..200].</param>
    /// <param name="brushHardness">Brush Hardness [range 0..100].</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="start">Start [range 0..100].</param>
    /// <param name="end">End [range 0..100].</param>
    /// <param name="spacing">Spacing [range 0..100].</param>
    /// <param name="paintStyle">Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateStroke(double? path, bool? allMasks, bool? strokeSequentially, Model.Color4 color, double? brushSize, double? brushHardness, double? opacity, double? start, double? end, double? spacing, int? paintStyle) =>
        CreateStroke(new CreateStrokeOptions { Path = path, AllMasks = allMasks, StrokeSequentially = strokeSequentially, Color = color, BrushSize = brushSize, BrushHardness = brushHardness, Opacity = opacity, Start = start, End = end, Spacing = spacing, PaintStyle = paintStyle });

    /// <summary>
    /// Create a configured `Stroke` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Stroke` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateStroke(CreateStrokeOptions options) => Api.CreateStroke(new Model.CreateStrokeRequest(allMasks: options.AllMasks, brushHardness: options.BrushHardness, brushSize: options.BrushSize, color: options.Color, end: options.End, opacity: options.Opacity, paintStyle: options.PaintStyle, path: options.Path, spacing: options.Spacing, start: options.Start, strokeSequentially: options.StrokeSequentially));

    /// <summary>
    /// Create a configured `Vegas` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="stroke">Stroke (0: Image Contours, 1: Mask/Path).</param>
    /// <param name="inputLayer">Image Contours: Input Layer.</param>
    /// <param name="invertInput">Image Contours: Invert Input.</param>
    /// <param name="ifLayerSizesDiffer">Image Contours: If Layer Sizes Differ (0: Center, 1: Stretch to Fit).</param>
    /// <param name="channel">Image Contours: Channel (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Alpha).</param>
    /// <param name="threshold">Image Contours: Threshold [range 0..100].</param>
    /// <param name="preBlur">Image Contours: Pre-Blur [range 0..100].</param>
    /// <param name="tolerance">Image Contours: Tolerance [range 0..1].</param>
    /// <param name="renderMode">Image Contours: Render (0: All Contours, 1: Selected Contour).</param>
    /// <param name="selectedContour">Image Contours: Selected Contour [range 1..1000].</param>
    /// <param name="shorterContoursHave">Image Contours: Shorter Contours Have (0: Same Number of Segments, 1: Fewer Segments).</param>
    /// <param name="path">Mask/Path: Path.</param>
    /// <param name="segments">Segments: Segments [range 1..1000].</param>
    /// <param name="length">Segments: Length [range 0..1].</param>
    /// <param name="segmentDistribution">Segments: Segment Distribution (0: Bunched, 1: Even).</param>
    /// <param name="rotation">Segments: Rotation.</param>
    /// <param name="randomPhase">Segments: Random Phase.</param>
    /// <param name="randomSeed">Segments: Random Seed [range 1..10000].</param>
    /// <param name="blendMode">Rendering: Blend Mode (0: Transparent, 1: Over, 2: Under, 3: Stencil).</param>
    /// <param name="color">Rendering: Color.</param>
    /// <param name="width">Rendering: Width [range 0..100].</param>
    /// <param name="hardness">Rendering: Hardness [range 0..1].</param>
    /// <param name="startOpacity">Rendering: Start Opacity [range 0..1].</param>
    /// <param name="midpointOpacity">Rendering: Mid-point Opacity [range 0..1].</param>
    /// <param name="midpointPosition">Rendering: Mid-point Position [range 0..1].</param>
    /// <param name="endOpacity">Rendering: End Opacity [range 0..1].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVegas(int? stroke, int? inputLayer, bool? invertInput, int? ifLayerSizesDiffer, int? channel, double? threshold, double? preBlur, double? tolerance, int? renderMode, double? selectedContour, int? shorterContoursHave, double? path, double? segments, double? length, int? segmentDistribution, double? rotation, bool? randomPhase, double? randomSeed, int? blendMode, Model.Color4 color, double? width, double? hardness, double? startOpacity, double? midpointOpacity, double? midpointPosition, double? endOpacity) =>
        CreateVegas(new CreateVegasOptions { Stroke = stroke, InputLayer = inputLayer, InvertInput = invertInput, IfLayerSizesDiffer = ifLayerSizesDiffer, Channel = channel, Threshold = threshold, PreBlur = preBlur, Tolerance = tolerance, RenderMode = renderMode, SelectedContour = selectedContour, ShorterContoursHave = shorterContoursHave, Path = path, Segments = segments, Length = length, SegmentDistribution = segmentDistribution, Rotation = rotation, RandomPhase = randomPhase, RandomSeed = randomSeed, BlendMode = blendMode, Color = color, Width = width, Hardness = hardness, StartOpacity = startOpacity, MidpointOpacity = midpointOpacity, MidpointPosition = midpointPosition, EndOpacity = endOpacity });

    /// <summary>
    /// Create a configured `Vegas` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Vegas` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVegas(CreateVegasOptions options) => Api.CreateVegas(new Model.CreateVegasRequest(blendMode: options.BlendMode, channel: options.Channel, color: options.Color, endOpacity: options.EndOpacity, hardness: options.Hardness, ifLayerSizesDiffer: options.IfLayerSizesDiffer, inputLayer: options.InputLayer, invertInput: options.InvertInput, length: options.Length, midpointOpacity: options.MidpointOpacity, midpointPosition: options.MidpointPosition, path: options.Path, preBlur: options.PreBlur, randomPhase: options.RandomPhase, randomSeed: options.RandomSeed, renderMode: options.RenderMode, rotation: options.Rotation, segmentDistribution: options.SegmentDistribution, segments: options.Segments, selectedContour: options.SelectedContour, shorterContoursHave: options.ShorterContoursHave, startOpacity: options.StartOpacity, stroke: options.Stroke, threshold: options.Threshold, tolerance: options.Tolerance, width: options.Width));

    /// <summary>
    /// Create a configured `Woven Threads` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="width">Width [range 1..1000].</param>
    /// <param name="height">Height [range 1..1000].</param>
    /// <param name="overlaps">Overlaps [range 1..20].</param>
    /// <param name="direction">Direction.</param>
    /// <param name="center">Center.</param>
    /// <param name="coverage">Coverage [range 0..100].</param>
    /// <param name="shadowing">Shadowing [range 0..100].</param>
    /// <param name="texture">Texture [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWovenThreads(double? width, double? height, double? overlaps, double? direction, Model.Vector2 center, double? coverage, double? shadowing, double? texture) =>
        CreateWovenThreads(new CreateWovenThreadsOptions { Width = width, Height = height, Overlaps = overlaps, Direction = direction, Center = center, Coverage = coverage, Shadowing = shadowing, Texture = texture });

    /// <summary>
    /// Create a configured `Woven Threads` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Woven Threads` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWovenThreads(CreateWovenThreadsOptions options) => Api.CreateWovenThreads(new Model.CreateWovenThreadsRequest(center: options.Center, coverage: options.Coverage, direction: options.Direction, height: options.Height, overlaps: options.Overlaps, shadowing: options.Shadowing, texture: options.Texture, width: options.Width));

    /// <summary>
    /// Create a configured `Write-on` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="brushPosition">Brush Position.</param>
    /// <param name="color">Color.</param>
    /// <param name="brushSize">Brush Size [range 0..200].</param>
    /// <param name="brushHardness">Brush Hardness [range 0..100].</param>
    /// <param name="brushOpacity">Brush Opacity [range 0..100].</param>
    /// <param name="strokeLength">Stroke Length (secs) [range 0..30].</param>
    /// <param name="brushSpacing">Brush Spacing (secs) [range 0.001..5].</param>
    /// <param name="paintTimeProperties">Paint Time Properties (0: None, 1: Opacity, 2: Color).</param>
    /// <param name="brushTimeProperties">Brush Time Properties (0: None, 1: Size, 2: Hardness, 3: Size &amp; Hardness).</param>
    /// <param name="paintStyle">Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWriteOn(Model.Vector2 brushPosition, Model.Color4 color, double? brushSize, double? brushHardness, double? brushOpacity, double? strokeLength, double? brushSpacing, int? paintTimeProperties, int? brushTimeProperties, int? paintStyle) =>
        CreateWriteOn(new CreateWriteOnOptions { BrushPosition = brushPosition, Color = color, BrushSize = brushSize, BrushHardness = brushHardness, BrushOpacity = brushOpacity, StrokeLength = strokeLength, BrushSpacing = brushSpacing, PaintTimeProperties = paintTimeProperties, BrushTimeProperties = brushTimeProperties, PaintStyle = paintStyle });

    /// <summary>
    /// Create a configured `Write-on` Generate effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Write-on` Generate effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWriteOn(CreateWriteOnOptions options) => Api.CreateWriteOn(new Model.CreateWriteOnRequest(brushHardness: options.BrushHardness, brushOpacity: options.BrushOpacity, brushPosition: options.BrushPosition, brushSize: options.BrushSize, brushSpacing: options.BrushSpacing, brushTimeProperties: options.BrushTimeProperties, color: options.Color, paintStyle: options.PaintStyle, paintTimeProperties: options.PaintTimeProperties, strokeLength: options.StrokeLength));
}
