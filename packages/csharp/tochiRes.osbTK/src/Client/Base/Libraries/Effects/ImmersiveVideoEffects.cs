#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ImmersiveVideoEffects` base client.
/// </summary>
public abstract class ImmersiveVideoEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ImmersiveVideoEffects` API client bound to the stateless native bridge.</summary>
    protected static ImmersiveVideoEffectsAPI Api =>
        new ImmersiveVideoEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `VR Blur` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="frameLayout">Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).</param>
    /// <param name="horizontalFieldOfView">Horizontal Field of View [range 1..360].</param>
    /// <param name="verticalFieldOfView">Vertical Field of View [range 1..180].</param>
    /// <param name="blurriness">Blurriness [range 0..1000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRBlur(int? frameLayout, double? horizontalFieldOfView, double? verticalFieldOfView, double? blurriness) =>
        CreateVRBlur(new CreateVRBlurOptions { FrameLayout = frameLayout, HorizontalFieldOfView = horizontalFieldOfView, VerticalFieldOfView = verticalFieldOfView, Blurriness = blurriness });

    /// <summary>
    /// Create a configured `VR Blur` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `VR Blur` Immersive Video effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRBlur(CreateVRBlurOptions options) => Api.CreateVRBlur(new Model.CreateVRBlurRequest(blurriness: options.Blurriness, frameLayout: options.FrameLayout, horizontalFieldOfView: options.HorizontalFieldOfView, verticalFieldOfView: options.VerticalFieldOfView));

    /// <summary>
    /// Create a configured `VR Chromatic Aberrations` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="frameLayout">Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).</param>
    /// <param name="horizontalFieldOfView">Horizontal Field of View [range 1..360].</param>
    /// <param name="verticalFieldOfView">Vertical Field of View [range 1..180].</param>
    /// <param name="centerTilt">Center Tilt.</param>
    /// <param name="centerPan">Center Pan.</param>
    /// <param name="aberrationRed">Aberration (Red) [range -100..100].</param>
    /// <param name="aberrationGreen">Aberration (Green) [range -100..100].</param>
    /// <param name="aberrationBlue">Aberration (Blue) [range -100..100].</param>
    /// <param name="falloff">Falloff Distance [range 0..100].</param>
    /// <param name="falloffInvert">Falloff Invert.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRChromaticAberrations(int? frameLayout, double? horizontalFieldOfView, double? verticalFieldOfView, double? centerTilt, double? centerPan, double? aberrationRed, double? aberrationGreen, double? aberrationBlue, double? falloff, bool? falloffInvert) =>
        CreateVRChromaticAberrations(new CreateVRChromaticAberrationsOptions { FrameLayout = frameLayout, HorizontalFieldOfView = horizontalFieldOfView, VerticalFieldOfView = verticalFieldOfView, CenterTilt = centerTilt, CenterPan = centerPan, AberrationRed = aberrationRed, AberrationGreen = aberrationGreen, AberrationBlue = aberrationBlue, Falloff = falloff, FalloffInvert = falloffInvert });

    /// <summary>
    /// Create a configured `VR Chromatic Aberrations` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `VR Chromatic Aberrations` Immersive Video effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRChromaticAberrations(CreateVRChromaticAberrationsOptions options) => Api.CreateVRChromaticAberrations(new Model.CreateVRChromaticAberrationsRequest(aberrationBlue: options.AberrationBlue, aberrationGreen: options.AberrationGreen, aberrationRed: options.AberrationRed, centerPan: options.CenterPan, centerTilt: options.CenterTilt, falloff: options.Falloff, falloffInvert: options.FalloffInvert, frameLayout: options.FrameLayout, horizontalFieldOfView: options.HorizontalFieldOfView, verticalFieldOfView: options.VerticalFieldOfView));

    /// <summary>
    /// Create a configured `VR Color Gradients` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="frameLayout">Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).</param>
    /// <param name="horizontalFieldOfView">Horizontal Field of View [range 1..360].</param>
    /// <param name="verticalFieldOfView">Vertical Field of View [range 1..180].</param>
    /// <param name="enablePoint1">Enable Point 1.</param>
    /// <param name="point1">Point 1.</param>
    /// <param name="color1">Color 1.</param>
    /// <param name="enablePoint2">Enable Point 2.</param>
    /// <param name="point2">Point 2.</param>
    /// <param name="color2">Color 2.</param>
    /// <param name="enablePoint3">Enable Point 3.</param>
    /// <param name="point3">Point 3.</param>
    /// <param name="color3">Color 3.</param>
    /// <param name="enablePoint4">Enable Point 4.</param>
    /// <param name="point4">Point 4.</param>
    /// <param name="color4">Color 4.</param>
    /// <param name="enablePoint5">Enable Point 5.</param>
    /// <param name="point5">Point 5.</param>
    /// <param name="color5">Color 5.</param>
    /// <param name="blend">Gradient Power [range 0.1..10].</param>
    /// <param name="gradientBlend">Gradient Blend [range 0..100].</param>
    /// <param name="enablePoint6">Enable Point 6.</param>
    /// <param name="point6">Point 6.</param>
    /// <param name="color6">Color 6.</param>
    /// <param name="enablePoint7">Enable Point 7.</param>
    /// <param name="point7">Point 7.</param>
    /// <param name="color7">Color 7.</param>
    /// <param name="enablePoint8">Enable Point 8.</param>
    /// <param name="point8">Point 8.</param>
    /// <param name="color8">Color 8.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="blendingMode">Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRColorGradients(int? frameLayout, double? horizontalFieldOfView, double? verticalFieldOfView, bool? enablePoint1, Model.Vector2 point1, Model.Color4 color1, bool? enablePoint2, Model.Vector2 point2, Model.Color4 color2, bool? enablePoint3, Model.Vector2 point3, Model.Color4 color3, bool? enablePoint4, Model.Vector2 point4, Model.Color4 color4, bool? enablePoint5, Model.Vector2 point5, Model.Color4 color5, double? blend, double? gradientBlend, bool? enablePoint6, Model.Vector2 point6, Model.Color4 color6, bool? enablePoint7, Model.Vector2 point7, Model.Color4 color7, bool? enablePoint8, Model.Vector2 point8, Model.Color4 color8, double? opacity, int? blendingMode) =>
        CreateVRColorGradients(new CreateVRColorGradientsOptions { FrameLayout = frameLayout, HorizontalFieldOfView = horizontalFieldOfView, VerticalFieldOfView = verticalFieldOfView, EnablePoint1 = enablePoint1, Point1 = point1, Color1 = color1, EnablePoint2 = enablePoint2, Point2 = point2, Color2 = color2, EnablePoint3 = enablePoint3, Point3 = point3, Color3 = color3, EnablePoint4 = enablePoint4, Point4 = point4, Color4 = color4, EnablePoint5 = enablePoint5, Point5 = point5, Color5 = color5, Blend = blend, GradientBlend = gradientBlend, EnablePoint6 = enablePoint6, Point6 = point6, Color6 = color6, EnablePoint7 = enablePoint7, Point7 = point7, Color7 = color7, EnablePoint8 = enablePoint8, Point8 = point8, Color8 = color8, Opacity = opacity, BlendingMode = blendingMode });

    /// <summary>
    /// Create a configured `VR Color Gradients` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `VR Color Gradients` Immersive Video effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRColorGradients(CreateVRColorGradientsOptions options) => Api.CreateVRColorGradients(new Model.CreateVRColorGradientsRequest(blend: options.Blend, blendingMode: options.BlendingMode, color1: options.Color1, color2: options.Color2, color3: options.Color3, color4: options.Color4, color5: options.Color5, color6: options.Color6, color7: options.Color7, color8: options.Color8, enablePoint1: options.EnablePoint1, enablePoint2: options.EnablePoint2, enablePoint3: options.EnablePoint3, enablePoint4: options.EnablePoint4, enablePoint5: options.EnablePoint5, enablePoint6: options.EnablePoint6, enablePoint7: options.EnablePoint7, enablePoint8: options.EnablePoint8, frameLayout: options.FrameLayout, gradientBlend: options.GradientBlend, horizontalFieldOfView: options.HorizontalFieldOfView, opacity: options.Opacity, point1: options.Point1, point2: options.Point2, point3: options.Point3, point4: options.Point4, point5: options.Point5, point6: options.Point6, point7: options.Point7, point8: options.Point8, verticalFieldOfView: options.VerticalFieldOfView));

    /// <summary>
    /// Create a configured `VR Converter` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="frameLayout">Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).</param>
    /// <param name="sourceProjection">Source Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).</param>
    /// <param name="sourceHorizontalFov">Source Horizontal FOV [range 1..360].</param>
    /// <param name="targetProjection">Target Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).</param>
    /// <param name="targetHorizontalFov">Target Horizontal FOV [range 1..360].</param>
    /// <param name="outputFrameWidth">Output Frame Width [range 0..16384].</param>
    /// <param name="tilt">Tilt (X Axis).</param>
    /// <param name="pan">Pan (Y Axis).</param>
    /// <param name="roll">Roll (Z Axis).</param>
    /// <param name="invertRotation">Invert Rotation.</param>
    /// <param name="sourceFullDomeFov">Source FullDome FOV [range 1..360].</param>
    /// <param name="targetFullDomeFov">Target FullDome FOV [range 1..360].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRConverter(int? frameLayout, int? sourceProjection, double? sourceHorizontalFov, int? targetProjection, double? targetHorizontalFov, double? outputFrameWidth, double? tilt, double? pan, double? roll, bool? invertRotation, double? sourceFullDomeFov, double? targetFullDomeFov) =>
        CreateVRConverter(new CreateVRConverterOptions { FrameLayout = frameLayout, SourceProjection = sourceProjection, SourceHorizontalFov = sourceHorizontalFov, TargetProjection = targetProjection, TargetHorizontalFov = targetHorizontalFov, OutputFrameWidth = outputFrameWidth, Tilt = tilt, Pan = pan, Roll = roll, InvertRotation = invertRotation, SourceFullDomeFov = sourceFullDomeFov, TargetFullDomeFov = targetFullDomeFov });

    /// <summary>
    /// Create a configured `VR Converter` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `VR Converter` Immersive Video effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRConverter(CreateVRConverterOptions options) => Api.CreateVRConverter(new Model.CreateVRConverterRequest(frameLayout: options.FrameLayout, invertRotation: options.InvertRotation, outputFrameWidth: options.OutputFrameWidth, pan: options.Pan, roll: options.Roll, sourceFullDomeFov: options.SourceFullDomeFov, sourceHorizontalFov: options.SourceHorizontalFov, sourceProjection: options.SourceProjection, targetFullDomeFov: options.TargetFullDomeFov, targetHorizontalFov: options.TargetHorizontalFov, targetProjection: options.TargetProjection, tilt: options.Tilt));

    /// <summary>
    /// Create a configured `VR De-Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="frameLayout">Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).</param>
    /// <param name="horizontalFieldOfView">Horizontal Field of View [range 1..360].</param>
    /// <param name="verticalFieldOfView">Vertical Field of View [range 1..180].</param>
    /// <param name="noiseType">Noise Type (0: Random Valued, 1: Salt-and-Pepper).</param>
    /// <param name="noiseLevel">Noise Level [range 0..100].</param>
    /// <param name="detail">Detail [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRDeNoise(int? frameLayout, double? horizontalFieldOfView, double? verticalFieldOfView, int? noiseType, double? noiseLevel, double? detail) =>
        CreateVRDeNoise(new CreateVRDeNoiseOptions { FrameLayout = frameLayout, HorizontalFieldOfView = horizontalFieldOfView, VerticalFieldOfView = verticalFieldOfView, NoiseType = noiseType, NoiseLevel = noiseLevel, Detail = detail });

    /// <summary>
    /// Create a configured `VR De-Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `VR De-Noise` Immersive Video effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRDeNoise(CreateVRDeNoiseOptions options) => Api.CreateVRDeNoise(new Model.CreateVRDeNoiseRequest(detail: options.Detail, frameLayout: options.FrameLayout, horizontalFieldOfView: options.HorizontalFieldOfView, noiseLevel: options.NoiseLevel, noiseType: options.NoiseType, verticalFieldOfView: options.VerticalFieldOfView));

    /// <summary>
    /// Create a configured `VR Digital Glitch` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="frameLayout">Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).</param>
    /// <param name="horizontalFieldOfView">Horizontal Field of View [range 1..360].</param>
    /// <param name="verticalFieldOfView">Vertical Field of View [range 1..180].</param>
    /// <param name="poiScale">POI Scale [range 0..1000].</param>
    /// <param name="poiAspect">POI Aspect [range 0.01..100].</param>
    /// <param name="masterAmplitude">Master Amplitude [range 0..500].</param>
    /// <param name="distortionRate">Distortion Rate [range 0..60].</param>
    /// <param name="distortionComplexity">Distortion Complexity [range 1..100].</param>
    /// <param name="distortionEvolution">Distortion Evolution.</param>
    /// <param name="evolutionOptionsCycleEvolution">Cycle Evolution.</param>
    /// <param name="evolutionOptionsCycle">Cycle (in Revolutions) [range 1..1000].</param>
    /// <param name="geometricDistortion">Geometric Distortion [range 0..100].</param>
    /// <param name="geometryDistortionX">Geometry Distortion X [range 0..400].</param>
    /// <param name="geometryDistortionY">Geometry Distortion Y [range 0..400].</param>
    /// <param name="geometryDistortionZ">Geometry Distortion Z [range 0..400].</param>
    /// <param name="geometricHorizontalDisplacement">Horizontal Displacement [range 0..400].</param>
    /// <param name="geometricVerticalDisplacement">Vertical Displacement [range 0..400].</param>
    /// <param name="colorDistortion">Color Distortion [range 0..100].</param>
    /// <param name="colorEvolution">Color Evolution.</param>
    /// <param name="colorRedOffset">Red Offset [range -10..10].</param>
    /// <param name="colorGreenOffset">Green Offset [range -10..10].</param>
    /// <param name="colorBlueOffset">Blue Offset [range -10..10].</param>
    /// <param name="scanlines">Scanlines [range 0..100].</param>
    /// <param name="scanlineSpacing">Scanline Spacing [range 2..100].</param>
    /// <param name="targetTilt">Target Tilt.</param>
    /// <param name="targetPan">Target Pan.</param>
    /// <param name="targetRadius">Target Radius [range 0..180].</param>
    /// <param name="targetFeather">Target Feather [range 0..180].</param>
    /// <param name="transformScaleX">Scale X [range 1..10000].</param>
    /// <param name="transformScaleY">Scale Y [range 1..10000].</param>
    /// <param name="transformScaleZ">Scale Z [range 1..10000].</param>
    /// <param name="transformTranslateX">Translate X [range -10000..10000].</param>
    /// <param name="transformTranslateY">Translate Y [range -10000..10000].</param>
    /// <param name="transformTranslateZ">Translate Z [range -10000..10000].</param>
    /// <param name="subSettingsSubInfluence">Sub Influence [range 0..100].</param>
    /// <param name="subSettingsSubScaling">Sub Scaling [range 10..100].</param>
    /// <param name="noiseStrength">Noise Strength [range 0..100].</param>
    /// <param name="noiseQuantity">Noise Quantity [range 0..100].</param>
    /// <param name="noiseScale">Noise Scale [range 1..100].</param>
    /// <param name="noiseEvolution">Noise Evolution.</param>
    /// <param name="noiseColorNoise">Color Noise [range 0..100].</param>
    /// <param name="randomSeed">Random Seed [range 0..10000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRDigitalGlitch(int? frameLayout, double? horizontalFieldOfView, double? verticalFieldOfView, double? poiScale, double? poiAspect, double? masterAmplitude, double? distortionRate, double? distortionComplexity, double? distortionEvolution, bool? evolutionOptionsCycleEvolution, double? evolutionOptionsCycle, double? geometricDistortion, double? geometryDistortionX, double? geometryDistortionY, double? geometryDistortionZ, double? geometricHorizontalDisplacement, double? geometricVerticalDisplacement, double? colorDistortion, double? colorEvolution, double? colorRedOffset, double? colorGreenOffset, double? colorBlueOffset, double? scanlines, double? scanlineSpacing, double? targetTilt, double? targetPan, double? targetRadius, double? targetFeather, double? transformScaleX, double? transformScaleY, double? transformScaleZ, double? transformTranslateX, double? transformTranslateY, double? transformTranslateZ, double? subSettingsSubInfluence, double? subSettingsSubScaling, double? noiseStrength, double? noiseQuantity, double? noiseScale, double? noiseEvolution, double? noiseColorNoise, double? randomSeed) =>
        CreateVRDigitalGlitch(new CreateVRDigitalGlitchOptions { FrameLayout = frameLayout, HorizontalFieldOfView = horizontalFieldOfView, VerticalFieldOfView = verticalFieldOfView, PoiScale = poiScale, PoiAspect = poiAspect, MasterAmplitude = masterAmplitude, DistortionRate = distortionRate, DistortionComplexity = distortionComplexity, DistortionEvolution = distortionEvolution, EvolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution, EvolutionOptionsCycle = evolutionOptionsCycle, GeometricDistortion = geometricDistortion, GeometryDistortionX = geometryDistortionX, GeometryDistortionY = geometryDistortionY, GeometryDistortionZ = geometryDistortionZ, GeometricHorizontalDisplacement = geometricHorizontalDisplacement, GeometricVerticalDisplacement = geometricVerticalDisplacement, ColorDistortion = colorDistortion, ColorEvolution = colorEvolution, ColorRedOffset = colorRedOffset, ColorGreenOffset = colorGreenOffset, ColorBlueOffset = colorBlueOffset, Scanlines = scanlines, ScanlineSpacing = scanlineSpacing, TargetTilt = targetTilt, TargetPan = targetPan, TargetRadius = targetRadius, TargetFeather = targetFeather, TransformScaleX = transformScaleX, TransformScaleY = transformScaleY, TransformScaleZ = transformScaleZ, TransformTranslateX = transformTranslateX, TransformTranslateY = transformTranslateY, TransformTranslateZ = transformTranslateZ, SubSettingsSubInfluence = subSettingsSubInfluence, SubSettingsSubScaling = subSettingsSubScaling, NoiseStrength = noiseStrength, NoiseQuantity = noiseQuantity, NoiseScale = noiseScale, NoiseEvolution = noiseEvolution, NoiseColorNoise = noiseColorNoise, RandomSeed = randomSeed });

    /// <summary>
    /// Create a configured `VR Digital Glitch` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `VR Digital Glitch` Immersive Video effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRDigitalGlitch(CreateVRDigitalGlitchOptions options) => Api.CreateVRDigitalGlitch(new Model.CreateVRDigitalGlitchRequest(colorBlueOffset: options.ColorBlueOffset, colorDistortion: options.ColorDistortion, colorEvolution: options.ColorEvolution, colorGreenOffset: options.ColorGreenOffset, colorRedOffset: options.ColorRedOffset, distortionComplexity: options.DistortionComplexity, distortionEvolution: options.DistortionEvolution, distortionRate: options.DistortionRate, evolutionOptionsCycle: options.EvolutionOptionsCycle, evolutionOptionsCycleEvolution: options.EvolutionOptionsCycleEvolution, frameLayout: options.FrameLayout, geometricDistortion: options.GeometricDistortion, geometricHorizontalDisplacement: options.GeometricHorizontalDisplacement, geometricVerticalDisplacement: options.GeometricVerticalDisplacement, geometryDistortionX: options.GeometryDistortionX, geometryDistortionY: options.GeometryDistortionY, geometryDistortionZ: options.GeometryDistortionZ, horizontalFieldOfView: options.HorizontalFieldOfView, masterAmplitude: options.MasterAmplitude, noiseColorNoise: options.NoiseColorNoise, noiseEvolution: options.NoiseEvolution, noiseQuantity: options.NoiseQuantity, noiseScale: options.NoiseScale, noiseStrength: options.NoiseStrength, poiAspect: options.PoiAspect, poiScale: options.PoiScale, randomSeed: options.RandomSeed, scanlineSpacing: options.ScanlineSpacing, scanlines: options.Scanlines, subSettingsSubInfluence: options.SubSettingsSubInfluence, subSettingsSubScaling: options.SubSettingsSubScaling, targetFeather: options.TargetFeather, targetPan: options.TargetPan, targetRadius: options.TargetRadius, targetTilt: options.TargetTilt, transformScaleX: options.TransformScaleX, transformScaleY: options.TransformScaleY, transformScaleZ: options.TransformScaleZ, transformTranslateX: options.TransformTranslateX, transformTranslateY: options.TransformTranslateY, transformTranslateZ: options.TransformTranslateZ, verticalFieldOfView: options.VerticalFieldOfView));

    /// <summary>
    /// Create a configured `VR Fractal Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="frameLayout">Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).</param>
    /// <param name="horizontalFieldOfView">Horizontal Field of View [range 1..360].</param>
    /// <param name="verticalFieldOfView">Vertical Field of View [range 1..180].</param>
    /// <param name="fractalType">Fractal Type (0: Basic, 1: Turbulent Sharp, 2: Max, 3: Strings).</param>
    /// <param name="contrast">Contrast [range 0..10000].</param>
    /// <param name="brightness">Brightness [range -10000..10000].</param>
    /// <param name="invert">Invert.</param>
    /// <param name="complexity">Complexity [range 1..20].</param>
    /// <param name="evolution">Evolution.</param>
    /// <param name="transformScale">Scale [range 1..10000].</param>
    /// <param name="transformTilt">Tilt (X Axis).</param>
    /// <param name="transformPan">Pan (Y Axis).</param>
    /// <param name="transformRoll">Roll (Z Axis).</param>
    /// <param name="subSettingsSubInfluence">Sub Influence [range 0..100].</param>
    /// <param name="subSettingsSubScaling">Sub Scaling [range 10..100].</param>
    /// <param name="subSettingsSubTilt">Sub Tilt (X Axis).</param>
    /// <param name="subSettingsSubPan">Sub Pan (Y Axis).</param>
    /// <param name="subSettingsSubRoll">Sub Roll (Z Axis).</param>
    /// <param name="randomSeed">Random Seed [range 0..10000].</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="blendingMode">Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRFractalNoise(int? frameLayout, double? horizontalFieldOfView, double? verticalFieldOfView, int? fractalType, double? contrast, double? brightness, bool? invert, double? complexity, double? evolution, double? transformScale, double? transformTilt, double? transformPan, double? transformRoll, double? subSettingsSubInfluence, double? subSettingsSubScaling, double? subSettingsSubTilt, double? subSettingsSubPan, double? subSettingsSubRoll, double? randomSeed, double? opacity, int? blendingMode) =>
        CreateVRFractalNoise(new CreateVRFractalNoiseOptions { FrameLayout = frameLayout, HorizontalFieldOfView = horizontalFieldOfView, VerticalFieldOfView = verticalFieldOfView, FractalType = fractalType, Contrast = contrast, Brightness = brightness, Invert = invert, Complexity = complexity, Evolution = evolution, TransformScale = transformScale, TransformTilt = transformTilt, TransformPan = transformPan, TransformRoll = transformRoll, SubSettingsSubInfluence = subSettingsSubInfluence, SubSettingsSubScaling = subSettingsSubScaling, SubSettingsSubTilt = subSettingsSubTilt, SubSettingsSubPan = subSettingsSubPan, SubSettingsSubRoll = subSettingsSubRoll, RandomSeed = randomSeed, Opacity = opacity, BlendingMode = blendingMode });

    /// <summary>
    /// Create a configured `VR Fractal Noise` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `VR Fractal Noise` Immersive Video effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRFractalNoise(CreateVRFractalNoiseOptions options) => Api.CreateVRFractalNoise(new Model.CreateVRFractalNoiseRequest(blendingMode: options.BlendingMode, brightness: options.Brightness, complexity: options.Complexity, contrast: options.Contrast, evolution: options.Evolution, fractalType: options.FractalType, frameLayout: options.FrameLayout, horizontalFieldOfView: options.HorizontalFieldOfView, invert: options.Invert, opacity: options.Opacity, randomSeed: options.RandomSeed, subSettingsSubInfluence: options.SubSettingsSubInfluence, subSettingsSubPan: options.SubSettingsSubPan, subSettingsSubRoll: options.SubSettingsSubRoll, subSettingsSubScaling: options.SubSettingsSubScaling, subSettingsSubTilt: options.SubSettingsSubTilt, transformPan: options.TransformPan, transformRoll: options.TransformRoll, transformScale: options.TransformScale, transformTilt: options.TransformTilt, verticalFieldOfView: options.VerticalFieldOfView));

    /// <summary>
    /// Create a configured `VR Glow` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="frameLayout">Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).</param>
    /// <param name="horizontalFieldOfView">Horizontal Field of View [range 1..360].</param>
    /// <param name="verticalFieldOfView">Vertical Field of View [range 1..180].</param>
    /// <param name="luminanceThreshold">Luma Threshold [range 0..100].</param>
    /// <param name="glowRadius">Glow Radius [range 0..1000].</param>
    /// <param name="glowBrightness">Glow Brightness [range 0..1000].</param>
    /// <param name="glowSaturation">Glow Saturation [range 0..400].</param>
    /// <param name="useTintColor">Use Tint Color.</param>
    /// <param name="tintColor">Tint Color.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRGlow(int? frameLayout, double? horizontalFieldOfView, double? verticalFieldOfView, double? luminanceThreshold, double? glowRadius, double? glowBrightness, double? glowSaturation, bool? useTintColor, Model.Color4 tintColor) =>
        CreateVRGlow(new CreateVRGlowOptions { FrameLayout = frameLayout, HorizontalFieldOfView = horizontalFieldOfView, VerticalFieldOfView = verticalFieldOfView, LuminanceThreshold = luminanceThreshold, GlowRadius = glowRadius, GlowBrightness = glowBrightness, GlowSaturation = glowSaturation, UseTintColor = useTintColor, TintColor = tintColor });

    /// <summary>
    /// Create a configured `VR Glow` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `VR Glow` Immersive Video effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRGlow(CreateVRGlowOptions options) => Api.CreateVRGlow(new Model.CreateVRGlowRequest(frameLayout: options.FrameLayout, glowBrightness: options.GlowBrightness, glowRadius: options.GlowRadius, glowSaturation: options.GlowSaturation, horizontalFieldOfView: options.HorizontalFieldOfView, luminanceThreshold: options.LuminanceThreshold, tintColor: options.TintColor, useTintColor: options.UseTintColor, verticalFieldOfView: options.VerticalFieldOfView));

    /// <summary>
    /// Create a configured `VR Plane to Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="frameLayout">Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).</param>
    /// <param name="horizontalFieldOfView">Horizontal Field of View [range 1..360].</param>
    /// <param name="verticalFieldOfView">Vertical Field of View [range 1..180].</param>
    /// <param name="scale">Scale (Degrees) [range 1..179].</param>
    /// <param name="stereoDisparity">Stereo Disparity (Degrees) [range -90..90].</param>
    /// <param name="feather">Feather [range 0..100].</param>
    /// <param name="tilt">Tilt (X Axis).</param>
    /// <param name="pan">Pan (Y Axis).</param>
    /// <param name="roll">Roll (Z Axis).</param>
    /// <param name="rotateProjectionTilt">Projection Tilt (X Axis).</param>
    /// <param name="rotateProjectionPan">Projection Pan (Y Axis).</param>
    /// <param name="rotateProjectionRoll">Projection Roll (Z Axis).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRPlaneToSphere(int? frameLayout, double? horizontalFieldOfView, double? verticalFieldOfView, double? scale, double? stereoDisparity, double? feather, double? tilt, double? pan, double? roll, double? rotateProjectionTilt, double? rotateProjectionPan, double? rotateProjectionRoll) =>
        CreateVRPlaneToSphere(new CreateVRPlaneToSphereOptions { FrameLayout = frameLayout, HorizontalFieldOfView = horizontalFieldOfView, VerticalFieldOfView = verticalFieldOfView, Scale = scale, StereoDisparity = stereoDisparity, Feather = feather, Tilt = tilt, Pan = pan, Roll = roll, RotateProjectionTilt = rotateProjectionTilt, RotateProjectionPan = rotateProjectionPan, RotateProjectionRoll = rotateProjectionRoll });

    /// <summary>
    /// Create a configured `VR Plane to Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `VR Plane to Sphere` Immersive Video effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRPlaneToSphere(CreateVRPlaneToSphereOptions options) => Api.CreateVRPlaneToSphere(new Model.CreateVRPlaneToSphereRequest(feather: options.Feather, frameLayout: options.FrameLayout, horizontalFieldOfView: options.HorizontalFieldOfView, pan: options.Pan, roll: options.Roll, rotateProjectionPan: options.RotateProjectionPan, rotateProjectionRoll: options.RotateProjectionRoll, rotateProjectionTilt: options.RotateProjectionTilt, scale: options.Scale, stereoDisparity: options.StereoDisparity, tilt: options.Tilt, verticalFieldOfView: options.VerticalFieldOfView));

    /// <summary>
    /// Create a configured `VR Rotate Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="frameLayout">Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).</param>
    /// <param name="horizontalFieldOfView">Horizontal Field of View [range 1..360].</param>
    /// <param name="verticalFieldOfView">Vertical Field of View [range 1..180].</param>
    /// <param name="invertRotation">Invert Rotation.</param>
    /// <param name="tilt">Tilt (X Axis).</param>
    /// <param name="pan">Pan (Y Axis).</param>
    /// <param name="roll">Roll (Z Axis).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRRotateSphere(int? frameLayout, double? horizontalFieldOfView, double? verticalFieldOfView, bool? invertRotation, double? tilt, double? pan, double? roll) =>
        CreateVRRotateSphere(new CreateVRRotateSphereOptions { FrameLayout = frameLayout, HorizontalFieldOfView = horizontalFieldOfView, VerticalFieldOfView = verticalFieldOfView, InvertRotation = invertRotation, Tilt = tilt, Pan = pan, Roll = roll });

    /// <summary>
    /// Create a configured `VR Rotate Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `VR Rotate Sphere` Immersive Video effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRRotateSphere(CreateVRRotateSphereOptions options) => Api.CreateVRRotateSphere(new Model.CreateVRRotateSphereRequest(frameLayout: options.FrameLayout, horizontalFieldOfView: options.HorizontalFieldOfView, invertRotation: options.InvertRotation, pan: options.Pan, roll: options.Roll, tilt: options.Tilt, verticalFieldOfView: options.VerticalFieldOfView));

    /// <summary>
    /// Create a configured `VR Sharpen` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="frameLayout">Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).</param>
    /// <param name="horizontalFieldOfView">Horizontal Field of View [range 1..360].</param>
    /// <param name="verticalFieldOfView">Vertical Field of View [range 1..180].</param>
    /// <param name="sharpenAmount">Sharpen Amount [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRSharpen(int? frameLayout, double? horizontalFieldOfView, double? verticalFieldOfView, double? sharpenAmount) =>
        CreateVRSharpen(new CreateVRSharpenOptions { FrameLayout = frameLayout, HorizontalFieldOfView = horizontalFieldOfView, VerticalFieldOfView = verticalFieldOfView, SharpenAmount = sharpenAmount });

    /// <summary>
    /// Create a configured `VR Sharpen` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `VR Sharpen` Immersive Video effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRSharpen(CreateVRSharpenOptions options) => Api.CreateVRSharpen(new Model.CreateVRSharpenRequest(frameLayout: options.FrameLayout, horizontalFieldOfView: options.HorizontalFieldOfView, sharpenAmount: options.SharpenAmount, verticalFieldOfView: options.VerticalFieldOfView));

    /// <summary>
    /// Create a configured `VR Sphere to Plane` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="frameLayout">Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).</param>
    /// <param name="inputFormat">Input Format (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).</param>
    /// <param name="outputFrameWidth">Output Frame Width [range 0..16384].</param>
    /// <param name="outputFrameRatio">Output Frame Ratio [range 0..20].</param>
    /// <param name="horizontalFov">Horizontal FOV [range 1..179].</param>
    /// <param name="tilt">Tilt (X Axis).</param>
    /// <param name="pan">Pan (Y Axis).</param>
    /// <param name="roll">Roll (Z Axis).</param>
    /// <param name="invertRotation">Invert Rotation.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRSphereToPlane(int? frameLayout, int? inputFormat, double? outputFrameWidth, double? outputFrameRatio, double? horizontalFov, double? tilt, double? pan, double? roll, bool? invertRotation) =>
        CreateVRSphereToPlane(new CreateVRSphereToPlaneOptions { FrameLayout = frameLayout, InputFormat = inputFormat, OutputFrameWidth = outputFrameWidth, OutputFrameRatio = outputFrameRatio, HorizontalFov = horizontalFov, Tilt = tilt, Pan = pan, Roll = roll, InvertRotation = invertRotation });

    /// <summary>
    /// Create a configured `VR Sphere to Plane` Immersive Video effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `VR Sphere to Plane` Immersive Video effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVRSphereToPlane(CreateVRSphereToPlaneOptions options) => Api.CreateVRSphereToPlane(new Model.CreateVRSphereToPlaneRequest(frameLayout: options.FrameLayout, horizontalFov: options.HorizontalFov, inputFormat: options.InputFormat, invertRotation: options.InvertRotation, outputFrameRatio: options.OutputFrameRatio, outputFrameWidth: options.OutputFrameWidth, pan: options.Pan, roll: options.Roll, tilt: options.Tilt));
}
