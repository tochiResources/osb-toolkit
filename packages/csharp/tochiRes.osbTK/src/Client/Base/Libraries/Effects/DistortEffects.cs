#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `DistortEffects` base client.
/// </summary>
public abstract class DistortEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `DistortEffects` API client bound to the stateless native bridge.</summary>
    protected static DistortEffectsAPI Api =>
        new DistortEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Bezier Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="topLeftVertex">Top Left Vertex.</param>
    /// <param name="topLeftTangent">Top Left Tangent.</param>
    /// <param name="topRightTangent">Top Right Tangent.</param>
    /// <param name="rightTopVertex">Right Top Vertex.</param>
    /// <param name="rightTopTangent">Right Top Tangent.</param>
    /// <param name="rightBottomTangent">Right Bottom Tangent.</param>
    /// <param name="bottomRightVertex">Bottom Right Vertex.</param>
    /// <param name="bottomRightTangent">Bottom Right Tangent.</param>
    /// <param name="bottomLeftTangent">Bottom Left Tangent.</param>
    /// <param name="leftBottomVertex">Left Bottom Vertex.</param>
    /// <param name="leftBottomTangent">Left Bottom Tangent.</param>
    /// <param name="leftTopTangent">Left Top Tangent.</param>
    /// <param name="quality">Quality [range 1..10].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBezierWarp(Model.Vector2 topLeftVertex, Model.Vector2 topLeftTangent, Model.Vector2 topRightTangent, Model.Vector2 rightTopVertex, Model.Vector2 rightTopTangent, Model.Vector2 rightBottomTangent, Model.Vector2 bottomRightVertex, Model.Vector2 bottomRightTangent, Model.Vector2 bottomLeftTangent, Model.Vector2 leftBottomVertex, Model.Vector2 leftBottomTangent, Model.Vector2 leftTopTangent, double? quality) =>
        CreateBezierWarp(new CreateBezierWarpOptions { TopLeftVertex = topLeftVertex, TopLeftTangent = topLeftTangent, TopRightTangent = topRightTangent, RightTopVertex = rightTopVertex, RightTopTangent = rightTopTangent, RightBottomTangent = rightBottomTangent, BottomRightVertex = bottomRightVertex, BottomRightTangent = bottomRightTangent, BottomLeftTangent = bottomLeftTangent, LeftBottomVertex = leftBottomVertex, LeftBottomTangent = leftBottomTangent, LeftTopTangent = leftTopTangent, Quality = quality });

    /// <summary>
    /// Create a configured `Bezier Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Bezier Warp` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBezierWarp(CreateBezierWarpOptions options) => Api.CreateBezierWarp(new Model.CreateBezierWarpRequest(bottomLeftTangent: options.BottomLeftTangent, bottomRightTangent: options.BottomRightTangent, bottomRightVertex: options.BottomRightVertex, leftBottomTangent: options.LeftBottomTangent, leftBottomVertex: options.LeftBottomVertex, leftTopTangent: options.LeftTopTangent, quality: options.Quality, rightBottomTangent: options.RightBottomTangent, rightTopTangent: options.RightTopTangent, rightTopVertex: options.RightTopVertex, topLeftTangent: options.TopLeftTangent, topLeftVertex: options.TopLeftVertex, topRightTangent: options.TopRightTangent));

    /// <summary>
    /// Create a configured `Bulge` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="hradius">Horizontal Radius [range 0..4000].</param>
    /// <param name="vradius">Vertical Radius [range 0..4000].</param>
    /// <param name="center">Bulge Center.</param>
    /// <param name="height">Bulge Height [range -4..4].</param>
    /// <param name="taperRadius">Taper Radius [range 0..100].</param>
    /// <param name="antialiasing">Antialiasing (Best Qual Only) (0: Low, 1: High).</param>
    /// <param name="pinAllEdges">Pin All Edges.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBulge(double? hradius, double? vradius, Model.Vector2 center, double? height, double? taperRadius, int? antialiasing, bool? pinAllEdges) =>
        CreateBulge(new CreateBulgeOptions { Hradius = hradius, Vradius = vradius, Center = center, Height = height, TaperRadius = taperRadius, Antialiasing = antialiasing, PinAllEdges = pinAllEdges });

    /// <summary>
    /// Create a configured `Bulge` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Bulge` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBulge(CreateBulgeOptions options) => Api.CreateBulge(new Model.CreateBulgeRequest(antialiasing: options.Antialiasing, center: options.Center, height: options.Height, hradius: options.Hradius, pinAllEdges: options.PinAllEdges, taperRadius: options.TaperRadius, vradius: options.Vradius));

    /// <summary>
    /// Create a configured `Corner Pin` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="ul">Upper Left.</param>
    /// <param name="ur">Upper Right.</param>
    /// <param name="ll">Lower Left.</param>
    /// <param name="lr">Lower Right.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCornerPin(Model.Vector2 ul, Model.Vector2 ur, Model.Vector2 ll, Model.Vector2 lr) =>
        CreateCornerPin(new CreateCornerPinOptions { Ul = ul, Ur = ur, Ll = ll, Lr = lr });

    /// <summary>
    /// Create a configured `Corner Pin` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Corner Pin` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCornerPin(CreateCornerPinOptions options) => Api.CreateCornerPin(new Model.CreateCornerPinRequest(ll: options.Ll, lr: options.Lr, ul: options.Ul, ur: options.Ur));

    /// <summary>
    /// Create a configured `Detail-preserving Upscale` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="scale">Scale [range 100..1000].</param>
    /// <param name="reduceNoise">Reduce Noise [range 0..100].</param>
    /// <param name="detail">Detail [range 0..100].</param>
    /// <param name="alpha">Alpha (0: Bilinear, 1: Bicubic).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDetailPreservingUpscale(double? scale, double? reduceNoise, double? detail, int? alpha) =>
        CreateDetailPreservingUpscale(new CreateDetailPreservingUpscaleOptions { Scale = scale, ReduceNoise = reduceNoise, Detail = detail, Alpha = alpha });

    /// <summary>
    /// Create a configured `Detail-preserving Upscale` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Detail-preserving Upscale` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDetailPreservingUpscale(CreateDetailPreservingUpscaleOptions options) => Api.CreateDetailPreservingUpscale(new Model.CreateDetailPreservingUpscaleRequest(alpha: options.Alpha, detail: options.Detail, reduceNoise: options.ReduceNoise, scale: options.Scale));

    /// <summary>
    /// Create a configured `Directional Smear` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="from">From.</param>
    /// <param name="to">To.</param>
    /// <param name="reach">Reach [range -100..100].</param>
    /// <param name="radius">Radius [range 0..4000].</param>
    /// <param name="tipType">Tip Type (0: Rounded, 1: Flat).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDirectionalSmear(Model.Vector2 from, Model.Vector2 to, double? reach, double? radius, int? tipType) =>
        CreateDirectionalSmear(new CreateDirectionalSmearOptions { From = from, To = to, Reach = reach, Radius = radius, TipType = tipType });

    /// <summary>
    /// Create a configured `Directional Smear` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Directional Smear` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDirectionalSmear(CreateDirectionalSmearOptions options) => Api.CreateDirectionalSmear(new Model.CreateDirectionalSmearRequest(from: options.From, radius: options.Radius, reach: options.Reach, tipType: options.TipType, to: options.To));

    /// <summary>
    /// Create a configured `Displacement Map` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="displacementMapLayer">Displacement Map Layer.</param>
    /// <param name="useForHorizontal">Use For Horizontal Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).</param>
    /// <param name="maxHorizontal">Max Horizontal Displacement [range -32000..32000].</param>
    /// <param name="useForVertical">Use For Vertical Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).</param>
    /// <param name="maxVertical">Max Vertical Displacement [range -32000..32000].</param>
    /// <param name="displacementMapBehavior">Displacement Map Behavior (0: Center Map, 1: Stretch Map to Fit, 2: Tile Map).</param>
    /// <param name="wrapPixelsAround">Wrap Pixels Around.</param>
    /// <param name="expandOutput">Expand Output.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDisplacementMap(int? displacementMapLayer, int? useForHorizontal, double? maxHorizontal, int? useForVertical, double? maxVertical, int? displacementMapBehavior, bool? wrapPixelsAround, bool? expandOutput) =>
        CreateDisplacementMap(new CreateDisplacementMapOptions { DisplacementMapLayer = displacementMapLayer, UseForHorizontal = useForHorizontal, MaxHorizontal = maxHorizontal, UseForVertical = useForVertical, MaxVertical = maxVertical, DisplacementMapBehavior = displacementMapBehavior, WrapPixelsAround = wrapPixelsAround, ExpandOutput = expandOutput });

    /// <summary>
    /// Create a configured `Displacement Map` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Displacement Map` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDisplacementMap(CreateDisplacementMapOptions options) => Api.CreateDisplacementMap(new Model.CreateDisplacementMapRequest(displacementMapBehavior: options.DisplacementMapBehavior, displacementMapLayer: options.DisplacementMapLayer, expandOutput: options.ExpandOutput, maxHorizontal: options.MaxHorizontal, maxVertical: options.MaxVertical, useForHorizontal: options.UseForHorizontal, useForVertical: options.UseForVertical, wrapPixelsAround: options.WrapPixelsAround));

    /// <summary>
    /// Create a configured `Dual Lens Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="finerControls">Finer Controls.</param>
    /// <param name="knot1">Knot 1.</param>
    /// <param name="amount1">Amount 1 [range -400..100].</param>
    /// <param name="knot2">Knot 2.</param>
    /// <param name="amount2">Amount 2 [range -400..100].</param>
    /// <param name="tileEdges">Tile Edges.</param>
    /// <param name="antialiasing">Antialiasing (0: Low, 1: Medium, 2: High).</param>
    /// <param name="falloff">Falloff [range 0.01..10].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDualLensWarp(bool? finerControls, Model.Vector2 knot1, double? amount1, Model.Vector2 knot2, double? amount2, bool? tileEdges, int? antialiasing, double? falloff) =>
        CreateDualLensWarp(new CreateDualLensWarpOptions { FinerControls = finerControls, Knot1 = knot1, Amount1 = amount1, Knot2 = knot2, Amount2 = amount2, TileEdges = tileEdges, Antialiasing = antialiasing, Falloff = falloff });

    /// <summary>
    /// Create a configured `Dual Lens Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Dual Lens Warp` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDualLensWarp(CreateDualLensWarpOptions options) => Api.CreateDualLensWarp(new Model.CreateDualLensWarpRequest(amount1: options.Amount1, amount2: options.Amount2, antialiasing: options.Antialiasing, falloff: options.Falloff, finerControls: options.FinerControls, knot1: options.Knot1, knot2: options.Knot2, tileEdges: options.TileEdges));

    /// <summary>
    /// Create a configured `Dual Split Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="pointA">Point A.</param>
    /// <param name="pointB">Point B.</param>
    /// <param name="split1">Split 1 [range 0..1000].</param>
    /// <param name="split2">Split 2 [range 0..1000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDualSplitWarp(Model.Vector2 pointA, Model.Vector2 pointB, double? split1, double? split2) =>
        CreateDualSplitWarp(new CreateDualSplitWarpOptions { PointA = pointA, PointB = pointB, Split1 = split1, Split2 = split2 });

    /// <summary>
    /// Create a configured `Dual Split Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Dual Split Warp` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDualSplitWarp(CreateDualSplitWarpOptions options) => Api.CreateDualSplitWarp(new Model.CreateDualSplitWarpRequest(pointA: options.PointA, pointB: options.PointB, split1: options.Split1, split2: options.Split2));

    /// <summary>
    /// Create a configured `Flexible Bend` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="amount">Amount [range -200..200].</param>
    /// <param name="style">Style (0: Bend, 1: Marilyn, 2: Sharp, 3: Boxer).</param>
    /// <param name="adjustToDistance">Adjust To Distance.</param>
    /// <param name="top">Top.</param>
    /// <param name="base">Base.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFlexibleBend(double? amount, int? style, bool? adjustToDistance, Model.Vector2 top, Model.Vector2 @base) =>
        CreateFlexibleBend(new CreateFlexibleBendOptions { Amount = amount, Style = style, AdjustToDistance = adjustToDistance, Top = top, Base = @base });

    /// <summary>
    /// Create a configured `Flexible Bend` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Flexible Bend` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFlexibleBend(CreateFlexibleBendOptions options) => Api.CreateFlexibleBend(new Model.CreateFlexibleBendRequest(adjustToDistance: options.AdjustToDistance, amount: options.Amount, varBase: options.Base, style: options.Style, top: options.Top));

    /// <summary>
    /// Create a configured `Lens Distortion` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="center">Center.</param>
    /// <param name="size">Size [range 0..400].</param>
    /// <param name="convergence">Convergence [range -100..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLensDistortion(Model.Vector2 center, double? size, double? convergence) =>
        CreateLensDistortion(new CreateLensDistortionOptions { Center = center, Size = size, Convergence = convergence });

    /// <summary>
    /// Create a configured `Lens Distortion` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Lens Distortion` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLensDistortion(CreateLensDistortionOptions options) => Api.CreateLensDistortion(new Model.CreateLensDistortionRequest(center: options.Center, convergence: options.Convergence, size: options.Size));

    /// <summary>
    /// Create a configured `Liquify` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="tool">Tool (0: Warp, 1: Turbulence, 2: Twirl Clockwise, 3: Twirl Counterclockwise, 4: Pucker, 5: Bloat, 6: Shift Pixels, 7: Reflection, 8: Clone, 9: Reconstruction, 10: Freeze, 11: Thaw).</param>
    /// <param name="brushSize">Brush Size [range 1..600].</param>
    /// <param name="brushPressure">Brush Pressure [range 1..100].</param>
    /// <param name="freezeAreaMask">Freeze Area Mask.</param>
    /// <param name="turbulentJitter">Turbulent Jitter [range 1..100].</param>
    /// <param name="reconstructionMode">Reconstruction Mode (0: Revert, 1: Displace, 2: Amplitwist, 3: Affine).</param>
    /// <param name="viewFreezeAreaMask">View Freeze Area Mask.</param>
    /// <param name="viewMesh">View Mesh.</param>
    /// <param name="meshSize">Mesh Size (0: Small, 1: Medium, 2: Large).</param>
    /// <param name="meshColor">Mesh Color.</param>
    /// <param name="distortionMeshOffset">Distortion Mesh Offset.</param>
    /// <param name="distortionPercentage">Distortion Percentage [range 0..200].</param>
    /// <param name="distortionDisplayQuality">Distortion Display Quality (0: Draft, 1: Smooth).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLiquify(int? tool, double? brushSize, double? brushPressure, double? freezeAreaMask, double? turbulentJitter, int? reconstructionMode, bool? viewFreezeAreaMask, bool? viewMesh, int? meshSize, Model.Color4 meshColor, Model.Vector2 distortionMeshOffset, double? distortionPercentage, int? distortionDisplayQuality) =>
        CreateLiquify(new CreateLiquifyOptions { Tool = tool, BrushSize = brushSize, BrushPressure = brushPressure, FreezeAreaMask = freezeAreaMask, TurbulentJitter = turbulentJitter, ReconstructionMode = reconstructionMode, ViewFreezeAreaMask = viewFreezeAreaMask, ViewMesh = viewMesh, MeshSize = meshSize, MeshColor = meshColor, DistortionMeshOffset = distortionMeshOffset, DistortionPercentage = distortionPercentage, DistortionDisplayQuality = distortionDisplayQuality });

    /// <summary>
    /// Create a configured `Liquify` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Liquify` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLiquify(CreateLiquifyOptions options) => Api.CreateLiquify(new Model.CreateLiquifyRequest(brushPressure: options.BrushPressure, brushSize: options.BrushSize, distortionDisplayQuality: options.DistortionDisplayQuality, distortionMeshOffset: options.DistortionMeshOffset, distortionPercentage: options.DistortionPercentage, freezeAreaMask: options.FreezeAreaMask, meshColor: options.MeshColor, meshSize: options.MeshSize, reconstructionMode: options.ReconstructionMode, tool: options.Tool, turbulentJitter: options.TurbulentJitter, viewFreezeAreaMask: options.ViewFreezeAreaMask, viewMesh: options.ViewMesh));

    /// <summary>
    /// Create a configured `Magnify` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="shape">Shape (0: Circle, 1: Square).</param>
    /// <param name="center">Center.</param>
    /// <param name="magnification">Magnification [range 1..10000].</param>
    /// <param name="link">Link (0: None, 1: Size To Magnification, 2: Size &amp; Feather To Magnification).</param>
    /// <param name="size">Size [range 0..4000].</param>
    /// <param name="feather">Feather [range 0..4000].</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="scaling">Scaling (0: Standard, 1: Soft, 2: Scatter).</param>
    /// <param name="blendingMode">Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).</param>
    /// <param name="resizeLayer">Resize Layer.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMagnify(int? shape, Model.Vector2 center, double? magnification, int? link, double? size, double? feather, double? opacity, int? scaling, int? blendingMode, bool? resizeLayer) =>
        CreateMagnify(new CreateMagnifyOptions { Shape = shape, Center = center, Magnification = magnification, Link = link, Size = size, Feather = feather, Opacity = opacity, Scaling = scaling, BlendingMode = blendingMode, ResizeLayer = resizeLayer });

    /// <summary>
    /// Create a configured `Magnify` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Magnify` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMagnify(CreateMagnifyOptions options) => Api.CreateMagnify(new Model.CreateMagnifyRequest(blendingMode: options.BlendingMode, center: options.Center, feather: options.Feather, link: options.Link, magnification: options.Magnification, opacity: options.Opacity, resizeLayer: options.ResizeLayer, scaling: options.Scaling, shape: options.Shape, size: options.Size));

    /// <summary>
    /// Create a configured `Mesh Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="rows">Rows [range 1..31].</param>
    /// <param name="columns">Columns [range 1..31].</param>
    /// <param name="quality">Quality [range 1..10].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMeshWarp(double? rows, double? columns, double? quality) =>
        CreateMeshWarp(new CreateMeshWarpOptions { Rows = rows, Columns = columns, Quality = quality });

    /// <summary>
    /// Create a configured `Mesh Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Mesh Warp` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMeshWarp(CreateMeshWarpOptions options) => Api.CreateMeshWarp(new Model.CreateMeshWarpRequest(columns: options.Columns, quality: options.Quality, rows: options.Rows));

    /// <summary>
    /// Create a configured `Mirror` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="center">Reflection Center.</param>
    /// <param name="angle">Reflection Angle.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMirror(Model.Vector2 center, double? angle) =>
        CreateMirror(new CreateMirrorOptions { Center = center, Angle = angle });

    /// <summary>
    /// Create a configured `Mirror` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Mirror` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMirror(CreateMirrorOptions options) => Api.CreateMirror(new Model.CreateMirrorRequest(angle: options.Angle, center: options.Center));

    /// <summary>
    /// Create a configured `Offset` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="shift">Shift Center To.</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOffset(Model.Vector2 shift, double? blend) =>
        CreateOffset(new CreateOffsetOptions { Shift = shift, Blend = blend });

    /// <summary>
    /// Create a configured `Offset` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Offset` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOffset(CreateOffsetOptions options) => Api.CreateOffset(new Model.CreateOffsetRequest(blend: options.Blend, shift: options.Shift));

    /// <summary>
    /// Create a configured `Optics Compensation` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="fieldOfView">Field Of View (FOV) [range 0..180].</param>
    /// <param name="reverseLensDistortion">Reverse Lens Distortion.</param>
    /// <param name="fovOrientation">FOV Orientation (0: Horizontal, 1: Vertical, 2: Diagonal).</param>
    /// <param name="viewCenter">View Center.</param>
    /// <param name="optimalPixels">Optimal Pixels (Invalidates Resize).</param>
    /// <param name="resize">Resize (0: Off, 1: Max 2X, 2: Max 4X, 3: Unlimited).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOpticsCompensation(double? fieldOfView, bool? reverseLensDistortion, int? fovOrientation, Model.Vector2 viewCenter, bool? optimalPixels, int? resize) =>
        CreateOpticsCompensation(new CreateOpticsCompensationOptions { FieldOfView = fieldOfView, ReverseLensDistortion = reverseLensDistortion, FovOrientation = fovOrientation, ViewCenter = viewCenter, OptimalPixels = optimalPixels, Resize = resize });

    /// <summary>
    /// Create a configured `Optics Compensation` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Optics Compensation` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOpticsCompensation(CreateOpticsCompensationOptions options) => Api.CreateOpticsCompensation(new Model.CreateOpticsCompensationRequest(fieldOfView: options.FieldOfView, fovOrientation: options.FovOrientation, optimalPixels: options.OptimalPixels, resize: options.Resize, reverseLensDistortion: options.ReverseLensDistortion, viewCenter: options.ViewCenter));

    /// <summary>
    /// Create a configured `Organic Displacement` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="blobLayer">Blob Layer.</param>
    /// <param name="property">Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).</param>
    /// <param name="softness">Softness [range 0..500].</param>
    /// <param name="cutAway">Cut Away [range 0..100].</param>
    /// <param name="using">Using (0: Effect Light, 1: AE Lights).</param>
    /// <param name="lightIntensity">Light Intensity [range 0..1000].</param>
    /// <param name="lightColor">Light Color.</param>
    /// <param name="lightType">Light Type (0: Distant Light, 1: Point Light).</param>
    /// <param name="lightHeight">Light Height [range 0..100].</param>
    /// <param name="lightPosition">Light Position.</param>
    /// <param name="lightDirection">Light Direction.</param>
    /// <param name="ambient">Ambient [range 0..200].</param>
    /// <param name="diffuse">Diffuse [range 0..200].</param>
    /// <param name="specular">Specular [range 0..200].</param>
    /// <param name="roughness">Roughness [range 0.001..1].</param>
    /// <param name="metal">Metal [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOrganicDisplacement(int? blobLayer, int? property, double? softness, double? cutAway, int? @using, double? lightIntensity, Model.Color4 lightColor, int? lightType, double? lightHeight, Model.Vector2 lightPosition, double? lightDirection, double? ambient, double? diffuse, double? specular, double? roughness, double? metal) =>
        CreateOrganicDisplacement(new CreateOrganicDisplacementOptions { BlobLayer = blobLayer, Property = property, Softness = softness, CutAway = cutAway, Using = @using, LightIntensity = lightIntensity, LightColor = lightColor, LightType = lightType, LightHeight = lightHeight, LightPosition = lightPosition, LightDirection = lightDirection, Ambient = ambient, Diffuse = diffuse, Specular = specular, Roughness = roughness, Metal = metal });

    /// <summary>
    /// Create a configured `Organic Displacement` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Organic Displacement` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOrganicDisplacement(CreateOrganicDisplacementOptions options) => Api.CreateOrganicDisplacement(new Model.CreateOrganicDisplacementRequest(ambient: options.Ambient, blobLayer: options.BlobLayer, cutAway: options.CutAway, diffuse: options.Diffuse, lightColor: options.LightColor, lightDirection: options.LightDirection, lightHeight: options.LightHeight, lightIntensity: options.LightIntensity, lightPosition: options.LightPosition, lightType: options.LightType, metal: options.Metal, property: options.Property, roughness: options.Roughness, softness: options.Softness, specular: options.Specular, varUsing: options.Using));

    /// <summary>
    /// Create a configured `Page Curl` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="controls">Controls (0: Classic UI, 1: Top Left Corner, 2: Top Right Corner, 3: Bottom Left Corner, 4: Bottom Right Corner).</param>
    /// <param name="foldPosition">Fold Position.</param>
    /// <param name="foldDirection">Fold Direction.</param>
    /// <param name="foldRadius">Fold Radius [range 0..1000].</param>
    /// <param name="lightDirection">Light Direction.</param>
    /// <param name="render">Render (0: Front &amp; Back Page, 1: Back Page, 2: Front Page).</param>
    /// <param name="backPage">Back Page.</param>
    /// <param name="backPageOpacity">Back Opacity [range 0..100].</param>
    /// <param name="paperColor">Paper Color.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePageCurl(int? controls, Model.Vector2 foldPosition, double? foldDirection, double? foldRadius, double? lightDirection, int? render, int? backPage, double? backPageOpacity, Model.Color4 paperColor) =>
        CreatePageCurl(new CreatePageCurlOptions { Controls = controls, FoldPosition = foldPosition, FoldDirection = foldDirection, FoldRadius = foldRadius, LightDirection = lightDirection, Render = render, BackPage = backPage, BackPageOpacity = backPageOpacity, PaperColor = paperColor });

    /// <summary>
    /// Create a configured `Page Curl` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Page Curl` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePageCurl(CreatePageCurlOptions options) => Api.CreatePageCurl(new Model.CreatePageCurlRequest(backPage: options.BackPage, backPageOpacity: options.BackPageOpacity, controls: options.Controls, foldDirection: options.FoldDirection, foldPosition: options.FoldPosition, foldRadius: options.FoldRadius, lightDirection: options.LightDirection, paperColor: options.PaperColor, render: options.Render));

    /// <summary>
    /// Create a configured `Perspective Pin` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="topLeft">Top Left.</param>
    /// <param name="topRight">Top Right.</param>
    /// <param name="bottomLeft">Bottom Left.</param>
    /// <param name="bottomRight">Bottom Right.</param>
    /// <param name="perspective">Perspective [range 0..100].</param>
    /// <param name="unstretch">Unstretch.</param>
    /// <param name="expandTop">Top [range -200..1000].</param>
    /// <param name="expandLeft">Left [range -200..1000].</param>
    /// <param name="expandRight">Right [range -200..1000].</param>
    /// <param name="expandBottom">Bottom [range -200..1000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePerspectivePin(Model.Vector2 topLeft, Model.Vector2 topRight, Model.Vector2 bottomLeft, Model.Vector2 bottomRight, double? perspective, bool? unstretch, double? expandTop, double? expandLeft, double? expandRight, double? expandBottom) =>
        CreatePerspectivePin(new CreatePerspectivePinOptions { TopLeft = topLeft, TopRight = topRight, BottomLeft = bottomLeft, BottomRight = bottomRight, Perspective = perspective, Unstretch = unstretch, ExpandTop = expandTop, ExpandLeft = expandLeft, ExpandRight = expandRight, ExpandBottom = expandBottom });

    /// <summary>
    /// Create a configured `Perspective Pin` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Perspective Pin` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePerspectivePin(CreatePerspectivePinOptions options) => Api.CreatePerspectivePin(new Model.CreatePerspectivePinRequest(bottomLeft: options.BottomLeft, bottomRight: options.BottomRight, expandBottom: options.ExpandBottom, expandLeft: options.ExpandLeft, expandRight: options.ExpandRight, expandTop: options.ExpandTop, perspective: options.Perspective, topLeft: options.TopLeft, topRight: options.TopRight, unstretch: options.Unstretch));

    /// <summary>
    /// Create a configured `Polar Coordinates` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="interpolation">Interpolation [range 0..100].</param>
    /// <param name="conversion">Type of Conversion (0: Rect to Polar, 1: Polar to Rect).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePolarCoordinates(double? interpolation, int? conversion) =>
        CreatePolarCoordinates(new CreatePolarCoordinatesOptions { Interpolation = interpolation, Conversion = conversion });

    /// <summary>
    /// Create a configured `Polar Coordinates` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Polar Coordinates` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePolarCoordinates(CreatePolarCoordinatesOptions options) => Api.CreatePolarCoordinates(new Model.CreatePolarCoordinatesRequest(conversion: options.Conversion, interpolation: options.Interpolation));

    /// <summary>
    /// Create a configured `Pulsed Ripple` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="center">Center.</param>
    /// <param name="pulseLevel">Pulse Level (animate) [range -1000..1000].</param>
    /// <param name="timeSpan">Time Span (sec) [range 0.01..100].</param>
    /// <param name="amplitude">Amplitude [range -1000..1000].</param>
    /// <param name="renderBump">Render Bump As Well.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePulsedRipple(Model.Vector2 center, double? pulseLevel, double? timeSpan, double? amplitude, bool? renderBump) =>
        CreatePulsedRipple(new CreatePulsedRippleOptions { Center = center, PulseLevel = pulseLevel, TimeSpan = timeSpan, Amplitude = amplitude, RenderBump = renderBump });

    /// <summary>
    /// Create a configured `Pulsed Ripple` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Pulsed Ripple` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePulsedRipple(CreatePulsedRippleOptions options) => Api.CreatePulsedRipple(new Model.CreatePulsedRippleRequest(amplitude: options.Amplitude, center: options.Center, pulseLevel: options.PulseLevel, renderBump: options.RenderBump, timeSpan: options.TimeSpan));

    /// <summary>
    /// Create a configured `Puppet` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="refinement">Mesh Rotation Refinement [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePuppet(double? refinement) =>
        CreatePuppet(new CreatePuppetOptions { Refinement = refinement });

    /// <summary>
    /// Create a configured `Puppet` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Puppet` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePuppet(CreatePuppetOptions options) => Api.CreatePuppet(new Model.CreatePuppetRequest(refinement: options.Refinement));

    /// <summary>
    /// Create a configured `Reshape` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="sourceMask">Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).</param>
    /// <param name="destinationMask">Destination Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).</param>
    /// <param name="boundaryMask">Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).</param>
    /// <param name="percent">Percent [range 0..100].</param>
    /// <param name="elasticity">Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).</param>
    /// <param name="interpolation">Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateReshape(int? sourceMask, int? destinationMask, int? boundaryMask, double? percent, int? elasticity, int? interpolation) =>
        CreateReshape(new CreateReshapeOptions { SourceMask = sourceMask, DestinationMask = destinationMask, BoundaryMask = boundaryMask, Percent = percent, Elasticity = elasticity, Interpolation = interpolation });

    /// <summary>
    /// Create a configured `Reshape` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Reshape` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateReshape(CreateReshapeOptions options) => Api.CreateReshape(new Model.CreateReshapeRequest(boundaryMask: options.BoundaryMask, destinationMask: options.DestinationMask, elasticity: options.Elasticity, interpolation: options.Interpolation, percent: options.Percent, sourceMask: options.SourceMask));

    /// <summary>
    /// Create a configured `Ripple` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="radius">Radius [range 0..100].</param>
    /// <param name="center">Center of Ripple.</param>
    /// <param name="conversion">Type of Conversion (0: Asymmetric, 1: Symmetric).</param>
    /// <param name="speed">Wave Speed [range -15..15].</param>
    /// <param name="waveWidth">Wave Width [range 1..1000].</param>
    /// <param name="waveHeight">Wave Height [range 0..400].</param>
    /// <param name="phase">Ripple Phase.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRipple(double? radius, Model.Vector2 center, int? conversion, double? speed, double? waveWidth, double? waveHeight, double? phase) =>
        CreateRipple(new CreateRippleOptions { Radius = radius, Center = center, Conversion = conversion, Speed = speed, WaveWidth = waveWidth, WaveHeight = waveHeight, Phase = phase });

    /// <summary>
    /// Create a configured `Ripple` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Ripple` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRipple(CreateRippleOptions options) => Api.CreateRipple(new Model.CreateRippleRequest(center: options.Center, conversion: options.Conversion, phase: options.Phase, radius: options.Radius, speed: options.Speed, waveHeight: options.WaveHeight, waveWidth: options.WaveWidth));

    /// <summary>
    /// Create a configured `Rolling Shutter Repair` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="rollingShutterRate">Rolling Shutter Rate [range 0..100].</param>
    /// <param name="scanDirection">Scan Direction (0: Top → Bottom, 1: Bottom → Top, 2: Left → Right, 3: Right → Left).</param>
    /// <param name="advancedMethod">Method (0: Warp, 1: Pixel Motion).</param>
    /// <param name="advancedDetailedAnalysis">Detailed Analysis.</param>
    /// <param name="advancedPixelMotionDetail">Pixel Motion Detail [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRollingShutterRepair(double? rollingShutterRate, int? scanDirection, int? advancedMethod, bool? advancedDetailedAnalysis, double? advancedPixelMotionDetail) =>
        CreateRollingShutterRepair(new CreateRollingShutterRepairOptions { RollingShutterRate = rollingShutterRate, ScanDirection = scanDirection, AdvancedMethod = advancedMethod, AdvancedDetailedAnalysis = advancedDetailedAnalysis, AdvancedPixelMotionDetail = advancedPixelMotionDetail });

    /// <summary>
    /// Create a configured `Rolling Shutter Repair` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Rolling Shutter Repair` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRollingShutterRepair(CreateRollingShutterRepairOptions options) => Api.CreateRollingShutterRepair(new Model.CreateRollingShutterRepairRequest(advancedDetailedAnalysis: options.AdvancedDetailedAnalysis, advancedMethod: options.AdvancedMethod, advancedPixelMotionDetail: options.AdvancedPixelMotionDetail, rollingShutterRate: options.RollingShutterRate, scanDirection: options.ScanDirection));

    /// <summary>
    /// Create a configured `Scaled Tiles` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="scale">Scale [range 1..10000].</param>
    /// <param name="center">Center.</param>
    /// <param name="blendWithOriginal">Blend w. Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateScaledTiles(double? scale, Model.Vector2 center, double? blendWithOriginal) =>
        CreateScaledTiles(new CreateScaledTilesOptions { Scale = scale, Center = center, BlendWithOriginal = blendWithOriginal });

    /// <summary>
    /// Create a configured `Scaled Tiles` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Scaled Tiles` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateScaledTiles(CreateScaledTilesOptions options) => Api.CreateScaledTiles(new Model.CreateScaledTilesRequest(blendWithOriginal: options.BlendWithOriginal, center: options.Center, scale: options.Scale));

    /// <summary>
    /// Create a configured `Slant` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="slant">Slant [range -1000..1000].</param>
    /// <param name="stretching">Stretching.</param>
    /// <param name="height">Height [range -1000..1000].</param>
    /// <param name="floor">Floor.</param>
    /// <param name="setColor">Set Color.</param>
    /// <param name="color">Color.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSlant(double? slant, bool? stretching, double? height, Model.Vector2 floor, bool? setColor, Model.Color4 color) =>
        CreateSlant(new CreateSlantOptions { Slant = slant, Stretching = stretching, Height = height, Floor = floor, SetColor = setColor, Color = color });

    /// <summary>
    /// Create a configured `Slant` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Slant` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSlant(CreateSlantOptions options) => Api.CreateSlant(new Model.CreateSlantRequest(color: options.Color, floor: options.Floor, height: options.Height, setColor: options.SetColor, slant: options.Slant, stretching: options.Stretching));

    /// <summary>
    /// Create a configured `Smear` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="sourceMask">Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).</param>
    /// <param name="boundaryMask">Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).</param>
    /// <param name="maskOffset">Mask Offset.</param>
    /// <param name="maskRotation">Mask Rotation.</param>
    /// <param name="maskScale">Mask Scale [range 1..1000].</param>
    /// <param name="percent">Percent [range 0..100].</param>
    /// <param name="elasticity">Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).</param>
    /// <param name="interpolation">Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSmear(int? sourceMask, int? boundaryMask, Model.Vector2 maskOffset, double? maskRotation, double? maskScale, double? percent, int? elasticity, int? interpolation) =>
        CreateSmear(new CreateSmearOptions { SourceMask = sourceMask, BoundaryMask = boundaryMask, MaskOffset = maskOffset, MaskRotation = maskRotation, MaskScale = maskScale, Percent = percent, Elasticity = elasticity, Interpolation = interpolation });

    /// <summary>
    /// Create a configured `Smear` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Smear` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSmear(CreateSmearOptions options) => Api.CreateSmear(new Model.CreateSmearRequest(boundaryMask: options.BoundaryMask, elasticity: options.Elasticity, interpolation: options.Interpolation, maskOffset: options.MaskOffset, maskRotation: options.MaskRotation, maskScale: options.MaskScale, percent: options.Percent, sourceMask: options.SourceMask));

    /// <summary>
    /// Create a configured `Spherize` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="radius">Radius [range 0..2500].</param>
    /// <param name="center">Center of Sphere.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSpherize(double? radius, Model.Vector2 center) =>
        CreateSpherize(new CreateSpherizeOptions { Radius = radius, Center = center });

    /// <summary>
    /// Create a configured `Spherize` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Spherize` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSpherize(CreateSpherizeOptions options) => Api.CreateSpherize(new Model.CreateSpherizeRequest(center: options.Center, radius: options.Radius));

    /// <summary>
    /// Create a configured `Split Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="pointA">Point A.</param>
    /// <param name="pointB">Point B.</param>
    /// <param name="split">Split [range 0..1000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSplitWarp(Model.Vector2 pointA, Model.Vector2 pointB, double? split) =>
        CreateSplitWarp(new CreateSplitWarpOptions { PointA = pointA, PointB = pointB, Split = split });

    /// <summary>
    /// Create a configured `Split Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Split Warp` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSplitWarp(CreateSplitWarpOptions options) => Api.CreateSplitWarp(new Model.CreateSplitWarpRequest(pointA: options.PointA, pointB: options.PointB, split: options.Split));

    /// <summary>
    /// Create a configured `Tile Grid` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="horizontalScale">Horizontal Scale [range 1..1000].</param>
    /// <param name="verticalScale">Vertical Scale [range 1..1000].</param>
    /// <param name="tileSize">Tile Size [range 0.5..100].</param>
    /// <param name="rotation">Rotation.</param>
    /// <param name="cutTiles">Cut Tiles.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTileGrid(double? horizontalScale, double? verticalScale, double? tileSize, double? rotation, bool? cutTiles) =>
        CreateTileGrid(new CreateTileGridOptions { HorizontalScale = horizontalScale, VerticalScale = verticalScale, TileSize = tileSize, Rotation = rotation, CutTiles = cutTiles });

    /// <summary>
    /// Create a configured `Tile Grid` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Tile Grid` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTileGrid(CreateTileGridOptions options) => Api.CreateTileGrid(new Model.CreateTileGridRequest(cutTiles: options.CutTiles, horizontalScale: options.HorizontalScale, rotation: options.Rotation, tileSize: options.TileSize, verticalScale: options.VerticalScale));

    /// <summary>
    /// Create a configured `Transform` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="anchor">Anchor Point.</param>
    /// <param name="position">Position.</param>
    /// <param name="uniform">Uniform Scale.</param>
    /// <param name="scaleHeight">Scale Height [range -30000..30000].</param>
    /// <param name="scaleWidth">Scale Width [range -30000..30000].</param>
    /// <param name="skew">Skew [range -70..70].</param>
    /// <param name="skewAxis">Skew Axis.</param>
    /// <param name="rotation">Rotation.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="useCompositionShutterAngle">Use Composition's Shutter Angle.</param>
    /// <param name="shutterAngle">Shutter Angle [range 0..720].</param>
    /// <param name="sampling">Sampling (0: Bilinear, 1: Bicubic).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTransform(Model.Vector2 anchor, Model.Vector2 position, bool? uniform, double? scaleHeight, double? scaleWidth, double? skew, double? skewAxis, double? rotation, double? opacity, bool? useCompositionShutterAngle, double? shutterAngle, int? sampling) =>
        CreateTransform(new CreateTransformOptions { Anchor = anchor, Position = position, Uniform = uniform, ScaleHeight = scaleHeight, ScaleWidth = scaleWidth, Skew = skew, SkewAxis = skewAxis, Rotation = rotation, Opacity = opacity, UseCompositionShutterAngle = useCompositionShutterAngle, ShutterAngle = shutterAngle, Sampling = sampling });

    /// <summary>
    /// Create a configured `Transform` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Transform` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTransform(CreateTransformOptions options) => Api.CreateTransform(new Model.CreateTransformRequest(anchor: options.Anchor, opacity: options.Opacity, position: options.Position, rotation: options.Rotation, sampling: options.Sampling, scaleHeight: options.ScaleHeight, scaleWidth: options.ScaleWidth, shutterAngle: options.ShutterAngle, skew: options.Skew, skewAxis: options.SkewAxis, uniform: options.Uniform, useCompositionShutterAngle: options.UseCompositionShutterAngle));

    /// <summary>
    /// Create a configured `Turbulent Displace` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="displacement">Displacement (0: Turbulent, 1: Bulge, 2: Twist, 3: Turbulent Smoother, 4: Bulge Smoother, 5: Twist Smoother, 6: Vertical Displacement, 7: Horizontal Displacement, 8: Cross Displacement).</param>
    /// <param name="amount">Amount [range -10000..10000].</param>
    /// <param name="size">Size [range 2..4000].</param>
    /// <param name="offset">Offset (Turbulence).</param>
    /// <param name="complexity">Complexity [range 1..10].</param>
    /// <param name="evolution">Evolution.</param>
    /// <param name="evolutionOptionsCycleEvolution">Cycle Evolution.</param>
    /// <param name="evolutionOptionsCycle">Cycle (in Revolutions) [range 1..1000].</param>
    /// <param name="evolutionOptionsRandomSeed">Random Seed [range 0..100000].</param>
    /// <param name="pinning">Pinning (0: None, 1: Pin All, 2: Pin Horizontal, 3: Pin Vertical, 4: Pin Left, 5: Pin Top, 6: Pin Right, 7: Pin Bottom, 8: Pin All Locked, 9: Pin Horizontal Locked, 10: Pin Vertical Locked, 11: Pin Left Locked, 12: Pin Top Locked, 13: Pin Right Locked, 14: Pin Bottom Locked).</param>
    /// <param name="resizeLayer">Resize Layer.</param>
    /// <param name="antialiasing">Antialiasing for Best Quality (0: Low, 1: High).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTurbulentDisplace(int? displacement, double? amount, double? size, Model.Vector2 offset, double? complexity, double? evolution, bool? evolutionOptionsCycleEvolution, double? evolutionOptionsCycle, double? evolutionOptionsRandomSeed, int? pinning, bool? resizeLayer, int? antialiasing) =>
        CreateTurbulentDisplace(new CreateTurbulentDisplaceOptions { Displacement = displacement, Amount = amount, Size = size, Offset = offset, Complexity = complexity, Evolution = evolution, EvolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution, EvolutionOptionsCycle = evolutionOptionsCycle, EvolutionOptionsRandomSeed = evolutionOptionsRandomSeed, Pinning = pinning, ResizeLayer = resizeLayer, Antialiasing = antialiasing });

    /// <summary>
    /// Create a configured `Turbulent Displace` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Turbulent Displace` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTurbulentDisplace(CreateTurbulentDisplaceOptions options) => Api.CreateTurbulentDisplace(new Model.CreateTurbulentDisplaceRequest(amount: options.Amount, antialiasing: options.Antialiasing, complexity: options.Complexity, displacement: options.Displacement, evolution: options.Evolution, evolutionOptionsCycle: options.EvolutionOptionsCycle, evolutionOptionsCycleEvolution: options.EvolutionOptionsCycleEvolution, evolutionOptionsRandomSeed: options.EvolutionOptionsRandomSeed, offset: options.Offset, pinning: options.Pinning, resizeLayer: options.ResizeLayer, size: options.Size));

    /// <summary>
    /// Create a configured `Twirl` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="angle">Angle.</param>
    /// <param name="radius">Twirl Radius [range 0..100].</param>
    /// <param name="center">Twirl Center.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTwirl(double? angle, double? radius, Model.Vector2 center) =>
        CreateTwirl(new CreateTwirlOptions { Angle = angle, Radius = radius, Center = center });

    /// <summary>
    /// Create a configured `Twirl` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Twirl` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTwirl(CreateTwirlOptions options) => Api.CreateTwirl(new Model.CreateTwirlRequest(angle: options.Angle, center: options.Center, radius: options.Radius));

    /// <summary>
    /// Create a configured `Twirl (Legacy)` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="angle">Angle.</param>
    /// <param name="radius">Twirl Radius [range 0..100].</param>
    /// <param name="center">Twirl Center.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTwirlLegacy(double? angle, double? radius, Model.Vector2 center) =>
        CreateTwirlLegacy(new CreateTwirlLegacyOptions { Angle = angle, Radius = radius, Center = center });

    /// <summary>
    /// Create a configured `Twirl (Legacy)` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Twirl (Legacy)` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTwirlLegacy(CreateTwirlLegacyOptions options) => Api.CreateTwirlLegacy(new Model.CreateTwirlLegacyRequest(angle: options.Angle, center: options.Center, radius: options.Radius));

    /// <summary>
    /// Create a configured `Two-Point Bend` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="bend">Bend.</param>
    /// <param name="start">Start.</param>
    /// <param name="end">End.</param>
    /// <param name="renderPrestart">Render Prestart (0: None, 1: Static).</param>
    /// <param name="distort">Distort (0: Normal, 1: Preserve Length).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTwoPointBend(double? bend, Model.Vector2 start, Model.Vector2 end, int? renderPrestart, int? distort) =>
        CreateTwoPointBend(new CreateTwoPointBendOptions { Bend = bend, Start = start, End = end, RenderPrestart = renderPrestart, Distort = distort });

    /// <summary>
    /// Create a configured `Two-Point Bend` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Two-Point Bend` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTwoPointBend(CreateTwoPointBendOptions options) => Api.CreateTwoPointBend(new Model.CreateTwoPointBendRequest(bend: options.Bend, distort: options.Distort, end: options.End, renderPrestart: options.RenderPrestart, start: options.Start));

    /// <summary>
    /// Create a configured `Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="warpStyle">Warp Style (0: Arc, 1: Arc Lower, 2: Arc Upper, 3: Arch, 4: Bulge, 5: Shell Lower, 6: Shell Upper, 7: Flag, 8: Wave, 9: Fish, 10: Rise, 11: Fisheye, 12: Inflate, 13: Squeeze, 14: Twist).</param>
    /// <param name="warpAxis">Warp Axis (0: Horizontal, 1: Vertical).</param>
    /// <param name="bend">Bend [range -100..100].</param>
    /// <param name="horizontalDistortion">Horizontal Distortion [range -100..100].</param>
    /// <param name="verticalDistortion">Vertical Distortion [range -100..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWarp(int? warpStyle, int? warpAxis, double? bend, double? horizontalDistortion, double? verticalDistortion) =>
        CreateWarp(new CreateWarpOptions { WarpStyle = warpStyle, WarpAxis = warpAxis, Bend = bend, HorizontalDistortion = horizontalDistortion, VerticalDistortion = verticalDistortion });

    /// <summary>
    /// Create a configured `Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Warp` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWarp(CreateWarpOptions options) => Api.CreateWarp(new Model.CreateWarpRequest(bend: options.Bend, horizontalDistortion: options.HorizontalDistortion, verticalDistortion: options.VerticalDistortion, warpAxis: options.WarpAxis, warpStyle: options.WarpStyle));

    /// <summary>
    /// Create a configured `Warp Stabilizer` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="stabilizationResult">Result (0: Smooth Motion, 1: No Motion).</param>
    /// <param name="stabilizationSmoothness">Smoothness [range 0..1000].</param>
    /// <param name="stabilizationMethod">Method (0: Position, 1: Position, Scale, Rotation, 2: Perspective, 3: Subspace Warp).</param>
    /// <param name="stabilizationPreserveScale">Preserve Scale.</param>
    /// <param name="bordersFraming">Framing (0: Stabilize Only, 1: Stabilize, Crop, 2: Stabilize, Crop, Auto-scale, 3: Stabilize, Synthesize Edges).</param>
    /// <param name="bordersAutoScaleMaximumScale">Maximum Scale [range 100..1000].</param>
    /// <param name="bordersAutoScaleActionSafeMargin">Action-safe Margin [range 0..45].</param>
    /// <param name="bordersAdditionalScale">Additional Scale [range 1..1000].</param>
    /// <param name="advancedDetailedAnalysis">Detailed Analysis.</param>
    /// <param name="advancedFastAnalysis">Fast Analysis.</param>
    /// <param name="advancedRollingShutterRipple">Rolling Shutter Ripple (0: Automatic Reduction, 1: Enhanced Reduction).</param>
    /// <param name="advancedCropLessSmoothMore">Crop Less &lt;-&gt; Smooth More [range 0..100].</param>
    /// <param name="advancedSynthesizeInputRange">Synthesis Input Range (seconds) [range 0..10].</param>
    /// <param name="advancedSynthesizeEdgeFeather">Synthesis Edge Feather [range 0..100].</param>
    /// <param name="advancedEdgeCroppingLeft">Left [range 0..1000].</param>
    /// <param name="advancedEdgeCroppingTop">Top [range 0..1000].</param>
    /// <param name="advancedEdgeCroppingRight">Right [range 0..1000].</param>
    /// <param name="advancedEdgeCroppingBottom">Bottom [range 0..1000].</param>
    /// <param name="advancedObjective">Objective (0: Stabilize This Layer, 1: Stabilize Target Layer).</param>
    /// <param name="advancedTargetLayer">Target Layer.</param>
    /// <param name="advancedHideWarningBanner">Hide Warning Banner.</param>
    /// <param name="advancedShowTrackPoints">Show Track Points.</param>
    /// <param name="advancedTrackPointSize">Track Point Size [range 0..1000].</param>
    /// <param name="advancedAutoDeletePoints">Auto-delete Points Across Time.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWarpStabilizer(int? stabilizationResult, double? stabilizationSmoothness, int? stabilizationMethod, bool? stabilizationPreserveScale, int? bordersFraming, double? bordersAutoScaleMaximumScale, double? bordersAutoScaleActionSafeMargin, double? bordersAdditionalScale, bool? advancedDetailedAnalysis, bool? advancedFastAnalysis, int? advancedRollingShutterRipple, double? advancedCropLessSmoothMore, double? advancedSynthesizeInputRange, double? advancedSynthesizeEdgeFeather, double? advancedEdgeCroppingLeft, double? advancedEdgeCroppingTop, double? advancedEdgeCroppingRight, double? advancedEdgeCroppingBottom, int? advancedObjective, int? advancedTargetLayer, bool? advancedHideWarningBanner, bool? advancedShowTrackPoints, double? advancedTrackPointSize, bool? advancedAutoDeletePoints) =>
        CreateWarpStabilizer(new CreateWarpStabilizerOptions { StabilizationResult = stabilizationResult, StabilizationSmoothness = stabilizationSmoothness, StabilizationMethod = stabilizationMethod, StabilizationPreserveScale = stabilizationPreserveScale, BordersFraming = bordersFraming, BordersAutoScaleMaximumScale = bordersAutoScaleMaximumScale, BordersAutoScaleActionSafeMargin = bordersAutoScaleActionSafeMargin, BordersAdditionalScale = bordersAdditionalScale, AdvancedDetailedAnalysis = advancedDetailedAnalysis, AdvancedFastAnalysis = advancedFastAnalysis, AdvancedRollingShutterRipple = advancedRollingShutterRipple, AdvancedCropLessSmoothMore = advancedCropLessSmoothMore, AdvancedSynthesizeInputRange = advancedSynthesizeInputRange, AdvancedSynthesizeEdgeFeather = advancedSynthesizeEdgeFeather, AdvancedEdgeCroppingLeft = advancedEdgeCroppingLeft, AdvancedEdgeCroppingTop = advancedEdgeCroppingTop, AdvancedEdgeCroppingRight = advancedEdgeCroppingRight, AdvancedEdgeCroppingBottom = advancedEdgeCroppingBottom, AdvancedObjective = advancedObjective, AdvancedTargetLayer = advancedTargetLayer, AdvancedHideWarningBanner = advancedHideWarningBanner, AdvancedShowTrackPoints = advancedShowTrackPoints, AdvancedTrackPointSize = advancedTrackPointSize, AdvancedAutoDeletePoints = advancedAutoDeletePoints });

    /// <summary>
    /// Create a configured `Warp Stabilizer` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Warp Stabilizer` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWarpStabilizer(CreateWarpStabilizerOptions options) => Api.CreateWarpStabilizer(new Model.CreateWarpStabilizerRequest(advancedAutoDeletePoints: options.AdvancedAutoDeletePoints, advancedCropLessSmoothMore: options.AdvancedCropLessSmoothMore, advancedDetailedAnalysis: options.AdvancedDetailedAnalysis, advancedEdgeCroppingBottom: options.AdvancedEdgeCroppingBottom, advancedEdgeCroppingLeft: options.AdvancedEdgeCroppingLeft, advancedEdgeCroppingRight: options.AdvancedEdgeCroppingRight, advancedEdgeCroppingTop: options.AdvancedEdgeCroppingTop, advancedFastAnalysis: options.AdvancedFastAnalysis, advancedHideWarningBanner: options.AdvancedHideWarningBanner, advancedObjective: options.AdvancedObjective, advancedRollingShutterRipple: options.AdvancedRollingShutterRipple, advancedShowTrackPoints: options.AdvancedShowTrackPoints, advancedSynthesizeEdgeFeather: options.AdvancedSynthesizeEdgeFeather, advancedSynthesizeInputRange: options.AdvancedSynthesizeInputRange, advancedTargetLayer: options.AdvancedTargetLayer, advancedTrackPointSize: options.AdvancedTrackPointSize, bordersAdditionalScale: options.BordersAdditionalScale, bordersAutoScaleActionSafeMargin: options.BordersAutoScaleActionSafeMargin, bordersAutoScaleMaximumScale: options.BordersAutoScaleMaximumScale, bordersFraming: options.BordersFraming, stabilizationMethod: options.StabilizationMethod, stabilizationPreserveScale: options.StabilizationPreserveScale, stabilizationResult: options.StabilizationResult, stabilizationSmoothness: options.StabilizationSmoothness));

    /// <summary>
    /// Create a configured `Wave Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="waveType">Wave Type (0: Sine, 1: Square, 2: Triangle, 3: Sawtooth, 4: Circle, 5: Semicircle, 6: Uncircle, 7: Noise, 8: Smooth Noise).</param>
    /// <param name="height">Wave Height [range -1000..1000].</param>
    /// <param name="width">Wave Width [range 1..10000].</param>
    /// <param name="direction">Direction.</param>
    /// <param name="speed">Wave Speed [range -100..100].</param>
    /// <param name="pinning">Pinning (0: None, 1: All Edges, 2: Center, 3: Left Edge, 4: Top Edge, 5: Right Edge, 6: Bottom Edge, 7: Horizontal Edges, 8: Vertical Edges).</param>
    /// <param name="phase">Phase.</param>
    /// <param name="antialiasing">Antialiasing (Best Quality) (0: Low, 1: High).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWaveWarp(int? waveType, double? height, double? width, double? direction, double? speed, int? pinning, double? phase, int? antialiasing) =>
        CreateWaveWarp(new CreateWaveWarpOptions { WaveType = waveType, Height = height, Width = width, Direction = direction, Speed = speed, Pinning = pinning, Phase = phase, Antialiasing = antialiasing });

    /// <summary>
    /// Create a configured `Wave Warp` Distort effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Wave Warp` Distort effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWaveWarp(CreateWaveWarpOptions options) => Api.CreateWaveWarp(new Model.CreateWaveWarpRequest(antialiasing: options.Antialiasing, direction: options.Direction, height: options.Height, phase: options.Phase, pinning: options.Pinning, speed: options.Speed, waveType: options.WaveType, width: options.Width));
}
