#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `BlurSharpenEffects` base client.
/// </summary>
public abstract class BlurSharpenEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `BlurSharpenEffects` API client bound to the stateless native bridge.</summary>
    protected static BlurSharpenEffectsAPI Api =>
        new BlurSharpenEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Bilateral Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="radius">Radius [range 0..200].</param>
    /// <param name="threshold">Threshold [range 0..100].</param>
    /// <param name="colorize">Colorize.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBilateralBlur(double? radius, double? threshold, bool? colorize) =>
        CreateBilateralBlur(new CreateBilateralBlurOptions { Radius = radius, Threshold = threshold, Colorize = colorize });

    /// <summary>
    /// Create a configured `Bilateral Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Bilateral Blur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBilateralBlur(CreateBilateralBlurOptions options) => Api.CreateBilateralBlur(new Model.CreateBilateralBlurRequest(colorize: options.Colorize, radius: options.Radius, threshold: options.Threshold));

    /// <summary>
    /// Create a configured `Camera Lens Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="blurRadius">Blur Radius [range 0..500].</param>
    /// <param name="irisPropertiesIrisShape">Shape (0: Triangle, 1: Square, 2: Pentagon, 3: Hexagon, 4: Heptagon, 5: Octagon, 6: Nonagon, 7: Decagon, 8: Circle).</param>
    /// <param name="irisPropertiesIrisRoundness">Roundness [range 0..100].</param>
    /// <param name="irisPropertiesIrisAspectRatio">Aspect Ratio [range 0.01..100].</param>
    /// <param name="irisPropertiesIrisRotation">Rotation.</param>
    /// <param name="irisPropertiesDiffractionFringe">Diffraction Fringe [range 0..500].</param>
    /// <param name="blurMapBlurMapLayer">Layer.</param>
    /// <param name="blurMapChannel">Channel (0: Luminance, 1: Alpha, 2: Color).</param>
    /// <param name="blurMapPlacement">Placement (0: Center, 1: Stretch).</param>
    /// <param name="blurMapBlurFocalDistance">Blur Focal Distance [range 0..255].</param>
    /// <param name="blurMapInvertBlurMap">Invert Blur Map.</param>
    /// <param name="highlightSpecularBrightness">Gain [range 0..100].</param>
    /// <param name="highlightSpecularThreshold">Threshold [range 0..255].</param>
    /// <param name="highlightHighlightSaturation">Saturation [range 0..100].</param>
    /// <param name="repeatEdge">Repeat Edge Pixels.</param>
    /// <param name="useLinear">Use Linear Working Space.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCameraLensBlur(double? blurRadius, int? irisPropertiesIrisShape, double? irisPropertiesIrisRoundness, double? irisPropertiesIrisAspectRatio, double? irisPropertiesIrisRotation, double? irisPropertiesDiffractionFringe, int? blurMapBlurMapLayer, int? blurMapChannel, int? blurMapPlacement, double? blurMapBlurFocalDistance, bool? blurMapInvertBlurMap, double? highlightSpecularBrightness, double? highlightSpecularThreshold, double? highlightHighlightSaturation, bool? repeatEdge, bool? useLinear) =>
        CreateCameraLensBlur(new CreateCameraLensBlurOptions { BlurRadius = blurRadius, IrisPropertiesIrisShape = irisPropertiesIrisShape, IrisPropertiesIrisRoundness = irisPropertiesIrisRoundness, IrisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio, IrisPropertiesIrisRotation = irisPropertiesIrisRotation, IrisPropertiesDiffractionFringe = irisPropertiesDiffractionFringe, BlurMapBlurMapLayer = blurMapBlurMapLayer, BlurMapChannel = blurMapChannel, BlurMapPlacement = blurMapPlacement, BlurMapBlurFocalDistance = blurMapBlurFocalDistance, BlurMapInvertBlurMap = blurMapInvertBlurMap, HighlightSpecularBrightness = highlightSpecularBrightness, HighlightSpecularThreshold = highlightSpecularThreshold, HighlightHighlightSaturation = highlightHighlightSaturation, RepeatEdge = repeatEdge, UseLinear = useLinear });

    /// <summary>
    /// Create a configured `Camera Lens Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Camera Lens Blur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCameraLensBlur(CreateCameraLensBlurOptions options) => Api.CreateCameraLensBlur(new Model.CreateCameraLensBlurRequest(blurMapBlurFocalDistance: options.BlurMapBlurFocalDistance, blurMapBlurMapLayer: options.BlurMapBlurMapLayer, blurMapChannel: options.BlurMapChannel, blurMapInvertBlurMap: options.BlurMapInvertBlurMap, blurMapPlacement: options.BlurMapPlacement, blurRadius: options.BlurRadius, highlightHighlightSaturation: options.HighlightHighlightSaturation, highlightSpecularBrightness: options.HighlightSpecularBrightness, highlightSpecularThreshold: options.HighlightSpecularThreshold, irisPropertiesDiffractionFringe: options.IrisPropertiesDiffractionFringe, irisPropertiesIrisAspectRatio: options.IrisPropertiesIrisAspectRatio, irisPropertiesIrisRotation: options.IrisPropertiesIrisRotation, irisPropertiesIrisRoundness: options.IrisPropertiesIrisRoundness, irisPropertiesIrisShape: options.IrisPropertiesIrisShape, repeatEdge: options.RepeatEdge, useLinear: options.UseLinear));

    /// <summary>
    /// Create a configured `Camera-Shake Deblur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="blurDuration">Blur Duration [range 1..10].</param>
    /// <param name="deblurMethod">Deblur Method (0: High Quality (slower), 1: Standard).</param>
    /// <param name="strength">Strength [range 100..200].</param>
    /// <param name="shakeSensitivity">Shake Sensitivity [range 0..100].</param>
    /// <param name="searchRange">Search Range [range 0..64].</param>
    /// <param name="patchSize">Patch Size [range 8..256].</param>
    /// <param name="threshold">Threshold [range 0..500].</param>
    /// <param name="showBlurryFrames">Show Blurry Frames.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCameraShakeDeblur(double? blurDuration, int? deblurMethod, double? strength, double? shakeSensitivity, double? searchRange, double? patchSize, double? threshold, bool? showBlurryFrames) =>
        CreateCameraShakeDeblur(new CreateCameraShakeDeblurOptions { BlurDuration = blurDuration, DeblurMethod = deblurMethod, Strength = strength, ShakeSensitivity = shakeSensitivity, SearchRange = searchRange, PatchSize = patchSize, Threshold = threshold, ShowBlurryFrames = showBlurryFrames });

    /// <summary>
    /// Create a configured `Camera-Shake Deblur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Camera-Shake Deblur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCameraShakeDeblur(CreateCameraShakeDeblurOptions options) => Api.CreateCameraShakeDeblur(new Model.CreateCameraShakeDeblurRequest(blurDuration: options.BlurDuration, deblurMethod: options.DeblurMethod, patchSize: options.PatchSize, searchRange: options.SearchRange, shakeSensitivity: options.ShakeSensitivity, showBlurryFrames: options.ShowBlurryFrames, strength: options.Strength, threshold: options.Threshold));

    /// <summary>
    /// Create a configured `Channel Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="redBlurriness">Red Blurriness [range 0..3000].</param>
    /// <param name="greenBlurriness">Green Blurriness [range 0..3000].</param>
    /// <param name="blueBlurriness">Blue Blurriness [range 0..3000].</param>
    /// <param name="alphaBlurriness">Alpha Blurriness [range 0..3000].</param>
    /// <param name="repeatEdge">Repeat Edge Pixels.</param>
    /// <param name="dimensions">Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChannelBlur(double? redBlurriness, double? greenBlurriness, double? blueBlurriness, double? alphaBlurriness, bool? repeatEdge, int? dimensions) =>
        CreateChannelBlur(new CreateChannelBlurOptions { RedBlurriness = redBlurriness, GreenBlurriness = greenBlurriness, BlueBlurriness = blueBlurriness, AlphaBlurriness = alphaBlurriness, RepeatEdge = repeatEdge, Dimensions = dimensions });

    /// <summary>
    /// Create a configured `Channel Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Channel Blur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChannelBlur(CreateChannelBlurOptions options) => Api.CreateChannelBlur(new Model.CreateChannelBlurRequest(alphaBlurriness: options.AlphaBlurriness, blueBlurriness: options.BlueBlurriness, dimensions: options.Dimensions, greenBlurriness: options.GreenBlurriness, redBlurriness: options.RedBlurriness, repeatEdge: options.RepeatEdge));

    /// <summary>
    /// Create a configured `Compound Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="blurLayer">Blur Layer.</param>
    /// <param name="maximumBlur">Maximum Blur [range 0..1000].</param>
    /// <param name="stretchMapToFit">Stretch Map to Fit.</param>
    /// <param name="invertBlur">Invert Blur.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCompoundBlur(int? blurLayer, double? maximumBlur, bool? stretchMapToFit, bool? invertBlur) =>
        CreateCompoundBlur(new CreateCompoundBlurOptions { BlurLayer = blurLayer, MaximumBlur = maximumBlur, StretchMapToFit = stretchMapToFit, InvertBlur = invertBlur });

    /// <summary>
    /// Create a configured `Compound Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Compound Blur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCompoundBlur(CreateCompoundBlurOptions options) => Api.CreateCompoundBlur(new Model.CreateCompoundBlurRequest(blurLayer: options.BlurLayer, invertBlur: options.InvertBlur, maximumBlur: options.MaximumBlur, stretchMapToFit: options.StretchMapToFit));

    /// <summary>
    /// Create a configured `Cross Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="radiusX">Radius X [range 0..500].</param>
    /// <param name="radiusY">Radius Y [range 0..500].</param>
    /// <param name="transferMode">Transfer Mode (0: Blend, 1: Add, 2: Screen, 3: Lighten).</param>
    /// <param name="repeatEdge">Repeat Edge Pixels.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCrossBlur(double? radiusX, double? radiusY, int? transferMode, bool? repeatEdge) =>
        CreateCrossBlur(new CreateCrossBlurOptions { RadiusX = radiusX, RadiusY = radiusY, TransferMode = transferMode, RepeatEdge = repeatEdge });

    /// <summary>
    /// Create a configured `Cross Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Cross Blur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCrossBlur(CreateCrossBlurOptions options) => Api.CreateCrossBlur(new Model.CreateCrossBlurRequest(radiusX: options.RadiusX, radiusY: options.RadiusY, repeatEdge: options.RepeatEdge, transferMode: options.TransferMode));

    /// <summary>
    /// Create a configured `Directional Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="direction">Direction.</param>
    /// <param name="length">Blur Length [range 0..1000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDirectionalBlur(double? direction, double? length) =>
        CreateDirectionalBlur(new CreateDirectionalBlurOptions { Direction = direction, Length = length });

    /// <summary>
    /// Create a configured `Directional Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Directional Blur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDirectionalBlur(CreateDirectionalBlurOptions options) => Api.CreateDirectionalBlur(new Model.CreateDirectionalBlurRequest(direction: options.Direction, length: options.Length));

    /// <summary>
    /// Create a configured `Fast Box Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="radius">Blur Radius [range 0..3000].</param>
    /// <param name="iterations">Iterations [range 1..50].</param>
    /// <param name="dimensions">Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).</param>
    /// <param name="repeatEdge">Repeat Edge Pixels.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFastBoxBlur(double? radius, double? iterations, int? dimensions, bool? repeatEdge) =>
        CreateFastBoxBlur(new CreateFastBoxBlurOptions { Radius = radius, Iterations = iterations, Dimensions = dimensions, RepeatEdge = repeatEdge });

    /// <summary>
    /// Create a configured `Fast Box Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Fast Box Blur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFastBoxBlur(CreateFastBoxBlurOptions options) => Api.CreateFastBoxBlur(new Model.CreateFastBoxBlurRequest(dimensions: options.Dimensions, iterations: options.Iterations, radius: options.Radius, repeatEdge: options.RepeatEdge));

    /// <summary>
    /// Create a configured `Fast Radial Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="center">Center.</param>
    /// <param name="amount">Amount [range 0..100].</param>
    /// <param name="zoom">Zoom (0: Standard, 1: Brightest, 2: Darkest).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFastRadialBlur(Model.Vector2 center, double? amount, int? zoom) =>
        CreateFastRadialBlur(new CreateFastRadialBlurOptions { Center = center, Amount = amount, Zoom = zoom });

    /// <summary>
    /// Create a configured `Fast Radial Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Fast Radial Blur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFastRadialBlur(CreateFastRadialBlurOptions options) => Api.CreateFastRadialBlur(new Model.CreateFastRadialBlurRequest(amount: options.Amount, center: options.Center, zoom: options.Zoom));

    /// <summary>
    /// Create a configured `Gaussian Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="blurriness">Blurriness [range 0..30000].</param>
    /// <param name="dimensions">Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).</param>
    /// <param name="repeatEdge">Repeat Edge Pixels.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGaussianBlur(double? blurriness, int? dimensions, bool? repeatEdge) =>
        CreateGaussianBlur(new CreateGaussianBlurOptions { Blurriness = blurriness, Dimensions = dimensions, RepeatEdge = repeatEdge });

    /// <summary>
    /// Create a configured `Gaussian Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Gaussian Blur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGaussianBlur(CreateGaussianBlurOptions options) => Api.CreateGaussianBlur(new Model.CreateGaussianBlurRequest(blurriness: options.Blurriness, dimensions: options.Dimensions, repeatEdge: options.RepeatEdge));

    /// <summary>
    /// Create a configured `Radial Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="amount">Amount [range 0..1000].</param>
    /// <param name="center">Center.</param>
    /// <param name="type">Type (0: Spin, 1: Zoom).</param>
    /// <param name="antialiasing">Antialiasing (Best Quality) (0: Low, 1: High).</param>
    /// <param name="randomSeed">Random Seed [range 0..100000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRadialBlur(double? amount, Model.Vector2 center, int? type, int? antialiasing, double? randomSeed) =>
        CreateRadialBlur(new CreateRadialBlurOptions { Amount = amount, Center = center, Type = type, Antialiasing = antialiasing, RandomSeed = randomSeed });

    /// <summary>
    /// Create a configured `Radial Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Radial Blur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRadialBlur(CreateRadialBlurOptions options) => Api.CreateRadialBlur(new Model.CreateRadialBlurRequest(amount: options.Amount, antialiasing: options.Antialiasing, center: options.Center, randomSeed: options.RandomSeed, type: options.Type));

    /// <summary>
    /// Create a configured `Sharpen` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="amount">Sharpen Amount [range 0..4000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSharpen(double? amount) =>
        CreateSharpen(new CreateSharpenOptions { Amount = amount });

    /// <summary>
    /// Create a configured `Sharpen` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Sharpen` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSharpen(CreateSharpenOptions options) => Api.CreateSharpen(new Model.CreateSharpenRequest(amount: options.Amount));

    /// <summary>
    /// Create a configured `Smart Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="radius">Radius [range 0..100].</param>
    /// <param name="threshold">Threshold [range 0..100].</param>
    /// <param name="mode">Mode (0: Normal, 1: Edge Only, 2: Overlay Edge).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSmartBlur(double? radius, double? threshold, int? mode) =>
        CreateSmartBlur(new CreateSmartBlurOptions { Radius = radius, Threshold = threshold, Mode = mode });

    /// <summary>
    /// Create a configured `Smart Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Smart Blur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSmartBlur(CreateSmartBlurOptions options) => Api.CreateSmartBlur(new Model.CreateSmartBlurRequest(mode: options.Mode, radius: options.Radius, threshold: options.Threshold));

    /// <summary>
    /// Create a configured `Unsharp Mask` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="amount">Amount [range 0..500].</param>
    /// <param name="radius">Radius [range 0.1..500].</param>
    /// <param name="threshold">Threshold [range 0..255].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateUnsharpMask(double? amount, double? radius, double? threshold) =>
        CreateUnsharpMask(new CreateUnsharpMaskOptions { Amount = amount, Radius = radius, Threshold = threshold });

    /// <summary>
    /// Create a configured `Unsharp Mask` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Unsharp Mask` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateUnsharpMask(CreateUnsharpMaskOptions options) => Api.CreateUnsharpMask(new Model.CreateUnsharpMaskRequest(amount: options.Amount, radius: options.Radius, threshold: options.Threshold));

    /// <summary>
    /// Create a configured `Variable Radial Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="type">Type (0: Straight Zoom, 1: Fading Zoom, 2: Centered, 3: Rotate, 4: Rotate Fading).</param>
    /// <param name="amount">Amount [range -100..100].</param>
    /// <param name="quality">Quality [range 1..100].</param>
    /// <param name="center">Center.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVariableRadialBlur(int? type, double? amount, double? quality, Model.Vector2 center) =>
        CreateVariableRadialBlur(new CreateVariableRadialBlurOptions { Type = type, Amount = amount, Quality = quality, Center = center });

    /// <summary>
    /// Create a configured `Variable Radial Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Variable Radial Blur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVariableRadialBlur(CreateVariableRadialBlurOptions options) => Api.CreateVariableRadialBlur(new Model.CreateVariableRadialBlurRequest(amount: options.Amount, center: options.Center, quality: options.Quality, type: options.Type));

    /// <summary>
    /// Create a configured `Vector Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="type">Type (0: Natural, 1: Constant Length, 2: Perpendicular, 3: Direction Center, 4: Direction Fading).</param>
    /// <param name="amount">Amount [range 0..500].</param>
    /// <param name="angleOffset">Angle Offset.</param>
    /// <param name="ridgeSmoothness">Ridge Smoothness [range 0..100].</param>
    /// <param name="vectorMap">Vector Map.</param>
    /// <param name="property">Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).</param>
    /// <param name="mapSoftness">Map Softness [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVectorBlur(int? type, double? amount, double? angleOffset, double? ridgeSmoothness, int? vectorMap, int? property, double? mapSoftness) =>
        CreateVectorBlur(new CreateVectorBlurOptions { Type = type, Amount = amount, AngleOffset = angleOffset, RidgeSmoothness = ridgeSmoothness, VectorMap = vectorMap, Property = property, MapSoftness = mapSoftness });

    /// <summary>
    /// Create a configured `Vector Blur` Blur &amp; Sharpen effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Vector Blur` Blur &amp; Sharpen effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVectorBlur(CreateVectorBlurOptions options) => Api.CreateVectorBlur(new Model.CreateVectorBlurRequest(amount: options.Amount, angleOffset: options.AngleOffset, mapSoftness: options.MapSoftness, property: options.Property, ridgeSmoothness: options.RidgeSmoothness, type: options.Type, vectorMap: options.VectorMap));
}
