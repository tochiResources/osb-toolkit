#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ObsoleteEffects` base client.
/// </summary>
public abstract class ObsoleteEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ObsoleteEffects` API client bound to the stateless native bridge.</summary>
    protected static ObsoleteEffectsAPI Api =>
        new ObsoleteEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Basic 3D` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="swivel">Swivel.</param>
    /// <param name="tilt">Tilt.</param>
    /// <param name="distanceToImage">Distance to Image [range -1000..30000].</param>
    /// <param name="specularHighlight">Specular Highlight.</param>
    /// <param name="previewDrawPreviewWireframe">Draw Preview Wireframe.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBasic3D(double? swivel, double? tilt, double? distanceToImage, bool? specularHighlight, bool? previewDrawPreviewWireframe) =>
        CreateBasic3D(new CreateBasic3DOptions { Swivel = swivel, Tilt = tilt, DistanceToImage = distanceToImage, SpecularHighlight = specularHighlight, PreviewDrawPreviewWireframe = previewDrawPreviewWireframe });

    /// <summary>
    /// Create a configured `Basic 3D` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Basic 3D` Obsolete effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBasic3D(CreateBasic3DOptions options) => Api.CreateBasic3D(new Model.CreateBasic3DRequest(distanceToImage: options.DistanceToImage, previewDrawPreviewWireframe: options.PreviewDrawPreviewWireframe, specularHighlight: options.SpecularHighlight, swivel: options.Swivel, tilt: options.Tilt));

    /// <summary>
    /// Create a configured `Basic Text` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="text">Text.</param>
    /// <param name="alignment">Alignment (0: Left, 1: Center, 2: Right).</param>
    /// <param name="position">Position.</param>
    /// <param name="fillAndStrokeDisplayOptions">Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).</param>
    /// <param name="fillAndStrokeFillColor">Fill Color.</param>
    /// <param name="fillAndStrokeStrokeColor">Stroke Color.</param>
    /// <param name="fillAndStrokeStrokeWidth">Stroke Width [range 0..50].</param>
    /// <param name="size">Size [range 0..512].</param>
    /// <param name="tracking">Tracking [range -100..100].</param>
    /// <param name="lineSpacing">Line Spacing [range 0..1000].</param>
    /// <param name="compositeOnOriginal">Composite On Original.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBasicText(string text, int? alignment, Model.Vector2 position, int? fillAndStrokeDisplayOptions, Model.Color4 fillAndStrokeFillColor, Model.Color4 fillAndStrokeStrokeColor, double? fillAndStrokeStrokeWidth, double? size, double? tracking, double? lineSpacing, bool? compositeOnOriginal) =>
        CreateBasicText(new CreateBasicTextOptions { Text = text, Alignment = alignment, Position = position, FillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions, FillAndStrokeFillColor = fillAndStrokeFillColor, FillAndStrokeStrokeColor = fillAndStrokeStrokeColor, FillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth, Size = size, Tracking = tracking, LineSpacing = lineSpacing, CompositeOnOriginal = compositeOnOriginal });

    /// <summary>
    /// Create a configured `Basic Text` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Basic Text` Obsolete effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBasicText(CreateBasicTextOptions options) => Api.CreateBasicText(new Model.CreateBasicTextRequest(alignment: options.Alignment, compositeOnOriginal: options.CompositeOnOriginal, fillAndStrokeDisplayOptions: options.FillAndStrokeDisplayOptions, fillAndStrokeFillColor: options.FillAndStrokeFillColor, fillAndStrokeStrokeColor: options.FillAndStrokeStrokeColor, fillAndStrokeStrokeWidth: options.FillAndStrokeStrokeWidth, lineSpacing: options.LineSpacing, position: options.Position, size: options.Size, text: options.Text, tracking: options.Tracking));

    /// <summary>
    /// Create a configured `Color Key` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="keyColor">Key Color.</param>
    /// <param name="colorTolerance">Color Tolerance [range 0..255].</param>
    /// <param name="edgeThin">Edge Thin [range -5..5].</param>
    /// <param name="edgeFeather">Edge Feather [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorKey(Model.Color4 keyColor, double? colorTolerance, double? edgeThin, double? edgeFeather) =>
        CreateColorKey(new CreateColorKeyOptions { KeyColor = keyColor, ColorTolerance = colorTolerance, EdgeThin = edgeThin, EdgeFeather = edgeFeather });

    /// <summary>
    /// Create a configured `Color Key` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Color Key` Obsolete effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorKey(CreateColorKeyOptions options) => Api.CreateColorKey(new Model.CreateColorKeyRequest(colorTolerance: options.ColorTolerance, edgeFeather: options.EdgeFeather, edgeThin: options.EdgeThin, keyColor: options.KeyColor));

    /// <summary>
    /// Create a configured `Gaussian Blur (Legacy)` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="blurriness">Blurriness [range 0..1000].</param>
    /// <param name="blurDimensions">Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGaussianBlurLegacy(double? blurriness, int? blurDimensions) =>
        CreateGaussianBlurLegacy(new CreateGaussianBlurLegacyOptions { Blurriness = blurriness, BlurDimensions = blurDimensions });

    /// <summary>
    /// Create a configured `Gaussian Blur (Legacy)` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Gaussian Blur (Legacy)` Obsolete effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGaussianBlurLegacy(CreateGaussianBlurLegacyOptions options) => Api.CreateGaussianBlurLegacy(new Model.CreateGaussianBlurLegacyRequest(blurDimensions: options.BlurDimensions, blurriness: options.Blurriness));

    /// <summary>
    /// Create a configured `Lightning` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="startPoint">Start Point.</param>
    /// <param name="endPoint">End Point.</param>
    /// <param name="segments">Segments [range 1..64].</param>
    /// <param name="amplitude">Amplitude [range 0..1000].</param>
    /// <param name="detailLevel">Detail Level [range 0..6].</param>
    /// <param name="detailAmplitude">Detail Amplitude [range 0..1].</param>
    /// <param name="branching">Branching [range 0..1].</param>
    /// <param name="rebranching">Rebranching [range 0..1].</param>
    /// <param name="branchAngle">Branch Angle.</param>
    /// <param name="branchSegLength">Branch Seg. Length [range 0..2].</param>
    /// <param name="branchSegments">Branch Segments [range 1..32].</param>
    /// <param name="branchWidth">Branch Width [range 0..1].</param>
    /// <param name="speed">Speed [range -100..100].</param>
    /// <param name="stability">Stability [range 0..1].</param>
    /// <param name="fixedEndpoint">Fixed Endpoint.</param>
    /// <param name="width">Width [range 0..100].</param>
    /// <param name="widthVariation">Width Variation [range 0..1].</param>
    /// <param name="coreWidth">Core Width [range 0..1].</param>
    /// <param name="outsideColor">Outside Color.</param>
    /// <param name="insideColor">Inside Color.</param>
    /// <param name="pullForce">Pull Force [range -100..100].</param>
    /// <param name="pullDirection">Pull Direction.</param>
    /// <param name="randomSeed">Random Seed [range 0..10000].</param>
    /// <param name="blendingMode">Blending Mode (0: Normal, 1: Add, 2: Screen).</param>
    /// <param name="rerunAtEachFrame">Rerun At Each Frame.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLightning(Model.Vector2 startPoint, Model.Vector2 endPoint, double? segments, double? amplitude, double? detailLevel, double? detailAmplitude, double? branching, double? rebranching, double? branchAngle, double? branchSegLength, double? branchSegments, double? branchWidth, double? speed, double? stability, bool? fixedEndpoint, double? width, double? widthVariation, double? coreWidth, Model.Color4 outsideColor, Model.Color4 insideColor, double? pullForce, double? pullDirection, double? randomSeed, int? blendingMode, bool? rerunAtEachFrame) =>
        CreateLightning(new CreateLightningOptions { StartPoint = startPoint, EndPoint = endPoint, Segments = segments, Amplitude = amplitude, DetailLevel = detailLevel, DetailAmplitude = detailAmplitude, Branching = branching, Rebranching = rebranching, BranchAngle = branchAngle, BranchSegLength = branchSegLength, BranchSegments = branchSegments, BranchWidth = branchWidth, Speed = speed, Stability = stability, FixedEndpoint = fixedEndpoint, Width = width, WidthVariation = widthVariation, CoreWidth = coreWidth, OutsideColor = outsideColor, InsideColor = insideColor, PullForce = pullForce, PullDirection = pullDirection, RandomSeed = randomSeed, BlendingMode = blendingMode, RerunAtEachFrame = rerunAtEachFrame });

    /// <summary>
    /// Create a configured `Lightning` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Lightning` Obsolete effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLightning(CreateLightningOptions options) => Api.CreateLightning(new Model.CreateLightningRequest(amplitude: options.Amplitude, blendingMode: options.BlendingMode, branchAngle: options.BranchAngle, branchSegLength: options.BranchSegLength, branchSegments: options.BranchSegments, branchWidth: options.BranchWidth, branching: options.Branching, coreWidth: options.CoreWidth, detailAmplitude: options.DetailAmplitude, detailLevel: options.DetailLevel, endPoint: options.EndPoint, fixedEndpoint: options.FixedEndpoint, insideColor: options.InsideColor, outsideColor: options.OutsideColor, pullDirection: options.PullDirection, pullForce: options.PullForce, randomSeed: options.RandomSeed, rebranching: options.Rebranching, rerunAtEachFrame: options.RerunAtEachFrame, segments: options.Segments, speed: options.Speed, stability: options.Stability, startPoint: options.StartPoint, width: options.Width, widthVariation: options.WidthVariation));

    /// <summary>
    /// Create a configured `Luma Key` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="keyType">Key Type (0: Key Out Brighter, 1: Key Out Darker, 2: Key Out Similar, 3: Key Out Dissimilar).</param>
    /// <param name="threshold">Threshold [range 0..255].</param>
    /// <param name="tolerance">Tolerance [range 0..255].</param>
    /// <param name="edgeThin">Edge Thin [range -5..5].</param>
    /// <param name="edgeFeather">Edge Feather [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLumaKey(int? keyType, double? threshold, double? tolerance, double? edgeThin, double? edgeFeather) =>
        CreateLumaKey(new CreateLumaKeyOptions { KeyType = keyType, Threshold = threshold, Tolerance = tolerance, EdgeThin = edgeThin, EdgeFeather = edgeFeather });

    /// <summary>
    /// Create a configured `Luma Key` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Luma Key` Obsolete effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLumaKey(CreateLumaKeyOptions options) => Api.CreateLumaKey(new Model.CreateLumaKeyRequest(edgeFeather: options.EdgeFeather, edgeThin: options.EdgeThin, keyType: options.KeyType, threshold: options.Threshold, tolerance: options.Tolerance));

    /// <summary>
    /// Create a configured `Path Text` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="text">Text.</param>
    /// <param name="pathOptionsShapeType">Shape Type (0: Bezier, 1: Circle, 2: Loop, 3: Line).</param>
    /// <param name="pathOptionsControlPointsTangent1">Tangent 1/Circle Point.</param>
    /// <param name="pathOptionsControlPointsVertex1">Vertex 1/Circle Center.</param>
    /// <param name="pathOptionsControlPointsTangent2">Tangent 2.</param>
    /// <param name="pathOptionsControlPointsVertex2">Vertex 2/Line Right.</param>
    /// <param name="pathOptionsCustomPath">Custom Path [range 0..32].</param>
    /// <param name="pathOptionsReversePath">Reverse Path.</param>
    /// <param name="fillAndStrokeDisplayOptions">Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).</param>
    /// <param name="fillAndStrokeFillColor">Fill Color.</param>
    /// <param name="fillAndStrokeStrokeColor">Stroke Color.</param>
    /// <param name="fillAndStrokeStrokeWidth">Stroke Width [range 0..50].</param>
    /// <param name="characterSize">Size [range 0..512].</param>
    /// <param name="characterTracking">Tracking [range -100..100].</param>
    /// <param name="characterKerning">Kerning.</param>
    /// <param name="characterOrientationCharacterRotation">Character Rotation.</param>
    /// <param name="characterOrientationCharacterShear">Character Shear [range -70..70].</param>
    /// <param name="characterHorizontalShear">Horizontal Shear [range -70..70].</param>
    /// <param name="characterHorizontalScale">Horizontal Scale [range 1..1000].</param>
    /// <param name="characterVerticalScale">Vertical Scale [range 1..1000].</param>
    /// <param name="paragraphAlignment">Alignment (0: Left, 1: Right, 2: Center, 3: Force).</param>
    /// <param name="paragraphLeftMargin">Left Margin [range -10000..10000].</param>
    /// <param name="paragraphRightMargin">Right Margin [range -10000..10000].</param>
    /// <param name="paragraphLineSpacing">Line Spacing [range -1000..1000].</param>
    /// <param name="paragraphBaselineShift">Baseline Shift [range -1000..1000].</param>
    /// <param name="advancedVisibleCharacters">Visible Characters [range 0..1024].</param>
    /// <param name="advancedFadeTime">Fade Time [range 0..100].</param>
    /// <param name="advancedJitterSettingsBaselineJitterMax">Baseline Jitter Max [range 0..1000].</param>
    /// <param name="advancedJitterSettingsKerningJitterMax">Kerning Jitter Max [range 0..1000].</param>
    /// <param name="advancedJitterSettingsRotationJitterMax">Rotation Jitter Max [range 0..360].</param>
    /// <param name="advancedJitterSettingsScaleJitterMax">Scale Jitter Max [range 0..1000].</param>
    /// <param name="compositeOnOriginal">Composite On Original.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePathText(string text, int? pathOptionsShapeType, Model.Vector2 pathOptionsControlPointsTangent1, Model.Vector2 pathOptionsControlPointsVertex1, Model.Vector2 pathOptionsControlPointsTangent2, Model.Vector2 pathOptionsControlPointsVertex2, double? pathOptionsCustomPath, bool? pathOptionsReversePath, int? fillAndStrokeDisplayOptions, Model.Color4 fillAndStrokeFillColor, Model.Color4 fillAndStrokeStrokeColor, double? fillAndStrokeStrokeWidth, double? characterSize, double? characterTracking, string characterKerning, double? characterOrientationCharacterRotation, double? characterOrientationCharacterShear, double? characterHorizontalShear, double? characterHorizontalScale, double? characterVerticalScale, int? paragraphAlignment, double? paragraphLeftMargin, double? paragraphRightMargin, double? paragraphLineSpacing, double? paragraphBaselineShift, double? advancedVisibleCharacters, double? advancedFadeTime, double? advancedJitterSettingsBaselineJitterMax, double? advancedJitterSettingsKerningJitterMax, double? advancedJitterSettingsRotationJitterMax, double? advancedJitterSettingsScaleJitterMax, bool? compositeOnOriginal) =>
        CreatePathText(new CreatePathTextOptions { Text = text, PathOptionsShapeType = pathOptionsShapeType, PathOptionsControlPointsTangent1 = pathOptionsControlPointsTangent1, PathOptionsControlPointsVertex1 = pathOptionsControlPointsVertex1, PathOptionsControlPointsTangent2 = pathOptionsControlPointsTangent2, PathOptionsControlPointsVertex2 = pathOptionsControlPointsVertex2, PathOptionsCustomPath = pathOptionsCustomPath, PathOptionsReversePath = pathOptionsReversePath, FillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions, FillAndStrokeFillColor = fillAndStrokeFillColor, FillAndStrokeStrokeColor = fillAndStrokeStrokeColor, FillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth, CharacterSize = characterSize, CharacterTracking = characterTracking, CharacterKerning = characterKerning, CharacterOrientationCharacterRotation = characterOrientationCharacterRotation, CharacterOrientationCharacterShear = characterOrientationCharacterShear, CharacterHorizontalShear = characterHorizontalShear, CharacterHorizontalScale = characterHorizontalScale, CharacterVerticalScale = characterVerticalScale, ParagraphAlignment = paragraphAlignment, ParagraphLeftMargin = paragraphLeftMargin, ParagraphRightMargin = paragraphRightMargin, ParagraphLineSpacing = paragraphLineSpacing, ParagraphBaselineShift = paragraphBaselineShift, AdvancedVisibleCharacters = advancedVisibleCharacters, AdvancedFadeTime = advancedFadeTime, AdvancedJitterSettingsBaselineJitterMax = advancedJitterSettingsBaselineJitterMax, AdvancedJitterSettingsKerningJitterMax = advancedJitterSettingsKerningJitterMax, AdvancedJitterSettingsRotationJitterMax = advancedJitterSettingsRotationJitterMax, AdvancedJitterSettingsScaleJitterMax = advancedJitterSettingsScaleJitterMax, CompositeOnOriginal = compositeOnOriginal });

    /// <summary>
    /// Create a configured `Path Text` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Path Text` Obsolete effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePathText(CreatePathTextOptions options) => Api.CreatePathText(new Model.CreatePathTextRequest(advancedFadeTime: options.AdvancedFadeTime, advancedJitterSettingsBaselineJitterMax: options.AdvancedJitterSettingsBaselineJitterMax, advancedJitterSettingsKerningJitterMax: options.AdvancedJitterSettingsKerningJitterMax, advancedJitterSettingsRotationJitterMax: options.AdvancedJitterSettingsRotationJitterMax, advancedJitterSettingsScaleJitterMax: options.AdvancedJitterSettingsScaleJitterMax, advancedVisibleCharacters: options.AdvancedVisibleCharacters, characterHorizontalScale: options.CharacterHorizontalScale, characterHorizontalShear: options.CharacterHorizontalShear, characterKerning: options.CharacterKerning, characterOrientationCharacterRotation: options.CharacterOrientationCharacterRotation, characterOrientationCharacterShear: options.CharacterOrientationCharacterShear, characterSize: options.CharacterSize, characterTracking: options.CharacterTracking, characterVerticalScale: options.CharacterVerticalScale, compositeOnOriginal: options.CompositeOnOriginal, fillAndStrokeDisplayOptions: options.FillAndStrokeDisplayOptions, fillAndStrokeFillColor: options.FillAndStrokeFillColor, fillAndStrokeStrokeColor: options.FillAndStrokeStrokeColor, fillAndStrokeStrokeWidth: options.FillAndStrokeStrokeWidth, paragraphAlignment: options.ParagraphAlignment, paragraphBaselineShift: options.ParagraphBaselineShift, paragraphLeftMargin: options.ParagraphLeftMargin, paragraphLineSpacing: options.ParagraphLineSpacing, paragraphRightMargin: options.ParagraphRightMargin, pathOptionsControlPointsTangent1: options.PathOptionsControlPointsTangent1, pathOptionsControlPointsTangent2: options.PathOptionsControlPointsTangent2, pathOptionsControlPointsVertex1: options.PathOptionsControlPointsVertex1, pathOptionsControlPointsVertex2: options.PathOptionsControlPointsVertex2, pathOptionsCustomPath: options.PathOptionsCustomPath, pathOptionsReversePath: options.PathOptionsReversePath, pathOptionsShapeType: options.PathOptionsShapeType, text: options.Text));

    /// <summary>
    /// Create a configured `Reduce Interlace Flicker` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="softness">Softness [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateReduceInterlaceFlicker(double? softness) =>
        CreateReduceInterlaceFlicker(new CreateReduceInterlaceFlickerOptions { Softness = softness });

    /// <summary>
    /// Create a configured `Reduce Interlace Flicker` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Reduce Interlace Flicker` Obsolete effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateReduceInterlaceFlicker(CreateReduceInterlaceFlickerOptions options) => Api.CreateReduceInterlaceFlicker(new Model.CreateReduceInterlaceFlickerRequest(softness: options.Softness));

    /// <summary>
    /// Create a configured `Spill Suppressor` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="colorToSuppress">Color To Suppress.</param>
    /// <param name="colorAccuracy">Color Accuracy (0: Faster, 1: Better).</param>
    /// <param name="suppression">Suppression [range 0..200].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSpillSuppressor(Model.Color4 colorToSuppress, int? colorAccuracy, double? suppression) =>
        CreateSpillSuppressor(new CreateSpillSuppressorOptions { ColorToSuppress = colorToSuppress, ColorAccuracy = colorAccuracy, Suppression = suppression });

    /// <summary>
    /// Create a configured `Spill Suppressor` Obsolete effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Spill Suppressor` Obsolete effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSpillSuppressor(CreateSpillSuppressorOptions options) => Api.CreateSpillSuppressor(new Model.CreateSpillSuppressorRequest(colorAccuracy: options.ColorAccuracy, colorToSuppress: options.ColorToSuppress, suppression: options.Suppression));
}
