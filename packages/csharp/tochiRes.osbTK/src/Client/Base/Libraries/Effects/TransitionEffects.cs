#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `TransitionEffects` base client.
/// </summary>
public abstract class TransitionEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `TransitionEffects` API client bound to the stateless native bridge.</summary>
    protected static TransitionEffectsAPI Api =>
        new TransitionEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Block Dissolve` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Transition Completion [range 0..100].</param>
    /// <param name="blockWidth">Block Width [range 1..4000].</param>
    /// <param name="blockHeight">Block Height [range 1..4000].</param>
    /// <param name="feather">Feather [range 0..400].</param>
    /// <param name="softEdges">Soft Edges (Best Quality).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBlockDissolve(double? completion, double? blockWidth, double? blockHeight, double? feather, bool? softEdges) =>
        CreateBlockDissolve(new CreateBlockDissolveOptions { Completion = completion, BlockWidth = blockWidth, BlockHeight = blockHeight, Feather = feather, SoftEdges = softEdges });

    /// <summary>
    /// Create a configured `Block Dissolve` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Block Dissolve` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBlockDissolve(CreateBlockDissolveOptions options) => Api.CreateBlockDissolve(new Model.CreateBlockDissolveRequest(blockHeight: options.BlockHeight, blockWidth: options.BlockWidth, completion: options.Completion, feather: options.Feather, softEdges: options.SoftEdges));

    /// <summary>
    /// Create a configured `Card Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Transition Completion [range 0..100].</param>
    /// <param name="transitionWidth">Transition Width [range 1..100].</param>
    /// <param name="backLayer">Back Layer.</param>
    /// <param name="rowsAndColumns">Rows &amp; Columns (0: Independent, 1: Columns Follows Rows).</param>
    /// <param name="rows">Rows [range 1..1000].</param>
    /// <param name="columns">Columns [range 1..1000].</param>
    /// <param name="cardScale">Card Scale [range 0.01..10].</param>
    /// <param name="flipAxis">Flip Axis (0: X, 1: Y, 2: Random).</param>
    /// <param name="flipDirection">Flip Direction (0: Positive, 1: Negative, 2: Random).</param>
    /// <param name="flipOrder">Flip Order (0: Left to Right, 1: Right to Left, 2: Top to Bottom, 3: Bottom to Top, 4: Top Left to Bottom Right, 5: Top Right to Bottom Left, 6: Bottom Left to Top Right, 7: Bottom Right to Top Left, 8: Gradient).</param>
    /// <param name="gradientLayer">Gradient Layer.</param>
    /// <param name="timingRandomness">Timing Randomness [range 0..1].</param>
    /// <param name="randomSeed">Random Seed [range 0..10000].</param>
    /// <param name="cameraSystem">Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).</param>
    /// <param name="cameraPositionXRotation">X Rotation.</param>
    /// <param name="cameraPositionYRotation">Y Rotation.</param>
    /// <param name="cameraPositionZRotation">Z Rotation.</param>
    /// <param name="cameraPositionXyPosition">X, Y Position.</param>
    /// <param name="cameraPositionCameraZ">Z Position [range 0.05..10].</param>
    /// <param name="cameraPositionFocalLength">Focal Length [range 1..500].</param>
    /// <param name="cameraPositionTransformOrder">Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX).</param>
    /// <param name="cornerPinsUpperLeftCorner">Upper Left Corner.</param>
    /// <param name="cornerPinsUpperRightCorner">Upper Right Corner.</param>
    /// <param name="cornerPinsLowerLeftCorner">Lower Left Corner.</param>
    /// <param name="cornerPinsLowerRightCorner">Lower Right Corner.</param>
    /// <param name="cornerPinsAutoFocalLength">Auto Focal Length.</param>
    /// <param name="cornerPinsFocalLength">Focal Length [range 1..500].</param>
    /// <param name="lightingLightType">Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).</param>
    /// <param name="lightingLightIntensity">Light Intensity [range 0..4].</param>
    /// <param name="lightingLightColor">Light Color.</param>
    /// <param name="lightingLightPosition">Light Position.</param>
    /// <param name="lightingLightDepth">Light Depth [range -10..10].</param>
    /// <param name="lightingAmbientLight">Ambient Light [range 0..2].</param>
    /// <param name="materialDiffuse">Diffuse Reflection [range 0..2].</param>
    /// <param name="materialSpecular">Specular Reflection [range 0..2].</param>
    /// <param name="materialHighlightSharpness">Highlight Sharpness [range 1..100].</param>
    /// <param name="positionJitterXJitterAmount">X Jitter Amount [range 0..100].</param>
    /// <param name="positionJitterJitterSpeed">Jitter Speed [range 0..100].</param>
    /// <param name="positionJitterYJitterAmount">Y Jitter Amount [range 0..100].</param>
    /// <param name="positionJitterYJitterSpeed">Y Jitter Speed [range 0..100].</param>
    /// <param name="positionJitterZJitterAmount">Z Jitter Amount [range 0..100].</param>
    /// <param name="positionJitterZJitterSpeed">Z Jitter Speed [range 0..100].</param>
    /// <param name="rotationJitterXRotJitterAmount">X Rot Jitter Amount [range 0..360].</param>
    /// <param name="rotationJitterRotJitterSpeed">Rot Jitter Speed [range 0..100].</param>
    /// <param name="rotationJitterYRotJitterAmount">Y Rot Jitter Amount [range 0..360].</param>
    /// <param name="rotationJitterYRotJitterSpeed">Y Rot Jitter Speed [range 0..100].</param>
    /// <param name="rotationJitterZRotJitterAmount">Z Rot Jitter Amount [range 0..360].</param>
    /// <param name="rotationJitterZRotJitterSpeed">Z Rot Jitter Speed [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCardWipe(double? completion, double? transitionWidth, int? backLayer, int? rowsAndColumns, double? rows, double? columns, double? cardScale, int? flipAxis, int? flipDirection, int? flipOrder, int? gradientLayer, double? timingRandomness, double? randomSeed, int? cameraSystem, double? cameraPositionXRotation, double? cameraPositionYRotation, double? cameraPositionZRotation, Model.Vector2 cameraPositionXyPosition, double? cameraPositionCameraZ, double? cameraPositionFocalLength, int? cameraPositionTransformOrder, Model.Vector2 cornerPinsUpperLeftCorner, Model.Vector2 cornerPinsUpperRightCorner, Model.Vector2 cornerPinsLowerLeftCorner, Model.Vector2 cornerPinsLowerRightCorner, bool? cornerPinsAutoFocalLength, double? cornerPinsFocalLength, int? lightingLightType, double? lightingLightIntensity, Model.Color4 lightingLightColor, Model.Vector2 lightingLightPosition, double? lightingLightDepth, double? lightingAmbientLight, double? materialDiffuse, double? materialSpecular, double? materialHighlightSharpness, double? positionJitterXJitterAmount, double? positionJitterJitterSpeed, double? positionJitterYJitterAmount, double? positionJitterYJitterSpeed, double? positionJitterZJitterAmount, double? positionJitterZJitterSpeed, double? rotationJitterXRotJitterAmount, double? rotationJitterRotJitterSpeed, double? rotationJitterYRotJitterAmount, double? rotationJitterYRotJitterSpeed, double? rotationJitterZRotJitterAmount, double? rotationJitterZRotJitterSpeed) =>
        CreateCardWipe(new CreateCardWipeOptions { Completion = completion, TransitionWidth = transitionWidth, BackLayer = backLayer, RowsAndColumns = rowsAndColumns, Rows = rows, Columns = columns, CardScale = cardScale, FlipAxis = flipAxis, FlipDirection = flipDirection, FlipOrder = flipOrder, GradientLayer = gradientLayer, TimingRandomness = timingRandomness, RandomSeed = randomSeed, CameraSystem = cameraSystem, CameraPositionXRotation = cameraPositionXRotation, CameraPositionYRotation = cameraPositionYRotation, CameraPositionZRotation = cameraPositionZRotation, CameraPositionXyPosition = cameraPositionXyPosition, CameraPositionCameraZ = cameraPositionCameraZ, CameraPositionFocalLength = cameraPositionFocalLength, CameraPositionTransformOrder = cameraPositionTransformOrder, CornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner, CornerPinsUpperRightCorner = cornerPinsUpperRightCorner, CornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner, CornerPinsLowerRightCorner = cornerPinsLowerRightCorner, CornerPinsAutoFocalLength = cornerPinsAutoFocalLength, CornerPinsFocalLength = cornerPinsFocalLength, LightingLightType = lightingLightType, LightingLightIntensity = lightingLightIntensity, LightingLightColor = lightingLightColor, LightingLightPosition = lightingLightPosition, LightingLightDepth = lightingLightDepth, LightingAmbientLight = lightingAmbientLight, MaterialDiffuse = materialDiffuse, MaterialSpecular = materialSpecular, MaterialHighlightSharpness = materialHighlightSharpness, PositionJitterXJitterAmount = positionJitterXJitterAmount, PositionJitterJitterSpeed = positionJitterJitterSpeed, PositionJitterYJitterAmount = positionJitterYJitterAmount, PositionJitterYJitterSpeed = positionJitterYJitterSpeed, PositionJitterZJitterAmount = positionJitterZJitterAmount, PositionJitterZJitterSpeed = positionJitterZJitterSpeed, RotationJitterXRotJitterAmount = rotationJitterXRotJitterAmount, RotationJitterRotJitterSpeed = rotationJitterRotJitterSpeed, RotationJitterYRotJitterAmount = rotationJitterYRotJitterAmount, RotationJitterYRotJitterSpeed = rotationJitterYRotJitterSpeed, RotationJitterZRotJitterAmount = rotationJitterZRotJitterAmount, RotationJitterZRotJitterSpeed = rotationJitterZRotJitterSpeed });

    /// <summary>
    /// Create a configured `Card Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Card Wipe` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCardWipe(CreateCardWipeOptions options) => Api.CreateCardWipe(new Model.CreateCardWipeRequest(backLayer: options.BackLayer, cameraPositionCameraZ: options.CameraPositionCameraZ, cameraPositionFocalLength: options.CameraPositionFocalLength, cameraPositionTransformOrder: options.CameraPositionTransformOrder, cameraPositionXRotation: options.CameraPositionXRotation, cameraPositionXyPosition: options.CameraPositionXyPosition, cameraPositionYRotation: options.CameraPositionYRotation, cameraPositionZRotation: options.CameraPositionZRotation, cameraSystem: options.CameraSystem, cardScale: options.CardScale, columns: options.Columns, completion: options.Completion, cornerPinsAutoFocalLength: options.CornerPinsAutoFocalLength, cornerPinsFocalLength: options.CornerPinsFocalLength, cornerPinsLowerLeftCorner: options.CornerPinsLowerLeftCorner, cornerPinsLowerRightCorner: options.CornerPinsLowerRightCorner, cornerPinsUpperLeftCorner: options.CornerPinsUpperLeftCorner, cornerPinsUpperRightCorner: options.CornerPinsUpperRightCorner, flipAxis: options.FlipAxis, flipDirection: options.FlipDirection, flipOrder: options.FlipOrder, gradientLayer: options.GradientLayer, lightingAmbientLight: options.LightingAmbientLight, lightingLightColor: options.LightingLightColor, lightingLightDepth: options.LightingLightDepth, lightingLightIntensity: options.LightingLightIntensity, lightingLightPosition: options.LightingLightPosition, lightingLightType: options.LightingLightType, materialDiffuse: options.MaterialDiffuse, materialHighlightSharpness: options.MaterialHighlightSharpness, materialSpecular: options.MaterialSpecular, positionJitterJitterSpeed: options.PositionJitterJitterSpeed, positionJitterXJitterAmount: options.PositionJitterXJitterAmount, positionJitterYJitterAmount: options.PositionJitterYJitterAmount, positionJitterYJitterSpeed: options.PositionJitterYJitterSpeed, positionJitterZJitterAmount: options.PositionJitterZJitterAmount, positionJitterZJitterSpeed: options.PositionJitterZJitterSpeed, randomSeed: options.RandomSeed, rotationJitterRotJitterSpeed: options.RotationJitterRotJitterSpeed, rotationJitterXRotJitterAmount: options.RotationJitterXRotJitterAmount, rotationJitterYRotJitterAmount: options.RotationJitterYRotJitterAmount, rotationJitterYRotJitterSpeed: options.RotationJitterYRotJitterSpeed, rotationJitterZRotJitterAmount: options.RotationJitterZRotJitterAmount, rotationJitterZRotJitterSpeed: options.RotationJitterZRotJitterSpeed, rows: options.Rows, rowsAndColumns: options.RowsAndColumns, timingRandomness: options.TimingRandomness, transitionWidth: options.TransitionWidth));

    /// <summary>
    /// Create a configured `Glass Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Completion [range 0..100].</param>
    /// <param name="layerToReveal">Layer to Reveal.</param>
    /// <param name="gradientLayer">Gradient Layer.</param>
    /// <param name="softness">Softness [range 0..100].</param>
    /// <param name="displacementAmount">Displacement Amount [range -100..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGlassWipe(double? completion, int? layerToReveal, int? gradientLayer, double? softness, double? displacementAmount) =>
        CreateGlassWipe(new CreateGlassWipeOptions { Completion = completion, LayerToReveal = layerToReveal, GradientLayer = gradientLayer, Softness = softness, DisplacementAmount = displacementAmount });

    /// <summary>
    /// Create a configured `Glass Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Glass Wipe` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGlassWipe(CreateGlassWipeOptions options) => Api.CreateGlassWipe(new Model.CreateGlassWipeRequest(completion: options.Completion, displacementAmount: options.DisplacementAmount, gradientLayer: options.GradientLayer, layerToReveal: options.LayerToReveal, softness: options.Softness));

    /// <summary>
    /// Create a configured `Gradient Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Transition Completion [range 0..100].</param>
    /// <param name="softness">Transition Softness [range 0..100].</param>
    /// <param name="gradientLayer">Gradient Layer.</param>
    /// <param name="gradientPlacement">Gradient Placement (0: Tile Gradient, 1: Center Gradient, 2: Stretch Gradient to Fit).</param>
    /// <param name="invert">Invert Gradient.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGradientWipe(double? completion, double? softness, int? gradientLayer, int? gradientPlacement, bool? invert) =>
        CreateGradientWipe(new CreateGradientWipeOptions { Completion = completion, Softness = softness, GradientLayer = gradientLayer, GradientPlacement = gradientPlacement, Invert = invert });

    /// <summary>
    /// Create a configured `Gradient Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Gradient Wipe` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGradientWipe(CreateGradientWipeOptions options) => Api.CreateGradientWipe(new Model.CreateGradientWipeRequest(completion: options.Completion, gradientLayer: options.GradientLayer, gradientPlacement: options.GradientPlacement, invert: options.Invert, softness: options.Softness));

    /// <summary>
    /// Create a configured `Grid Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Completion [range 0..100].</param>
    /// <param name="center">Center.</param>
    /// <param name="rotation">Rotation.</param>
    /// <param name="border">Border [range 0..100].</param>
    /// <param name="tiles">Tiles [range 1..500].</param>
    /// <param name="shape">Shape (0: Doors, 1: Radial, 2: Rectangular).</param>
    /// <param name="reverse">Reverse Transition.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGridWipe(double? completion, Model.Vector2 center, double? rotation, double? border, double? tiles, int? shape, bool? reverse) =>
        CreateGridWipe(new CreateGridWipeOptions { Completion = completion, Center = center, Rotation = rotation, Border = border, Tiles = tiles, Shape = shape, Reverse = reverse });

    /// <summary>
    /// Create a configured `Grid Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Grid Wipe` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGridWipe(CreateGridWipeOptions options) => Api.CreateGridWipe(new Model.CreateGridWipeRequest(border: options.Border, center: options.Center, completion: options.Completion, reverse: options.Reverse, rotation: options.Rotation, shape: options.Shape, tiles: options.Tiles));

    /// <summary>
    /// Create a configured `Iris Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="center">Iris Center.</param>
    /// <param name="points">Iris Points [range 6..32].</param>
    /// <param name="outerRadius">Outer Radius [range 0..32000].</param>
    /// <param name="useInnerRadius">Use Inner Radius.</param>
    /// <param name="innerRadius">Inner Radius [range 0..32000].</param>
    /// <param name="rotation">Rotation.</param>
    /// <param name="feather">Feather [range 0..1000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateIrisWipe(Model.Vector2 center, double? points, double? outerRadius, bool? useInnerRadius, double? innerRadius, double? rotation, double? feather) =>
        CreateIrisWipe(new CreateIrisWipeOptions { Center = center, Points = points, OuterRadius = outerRadius, UseInnerRadius = useInnerRadius, InnerRadius = innerRadius, Rotation = rotation, Feather = feather });

    /// <summary>
    /// Create a configured `Iris Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Iris Wipe` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateIrisWipe(CreateIrisWipeOptions options) => Api.CreateIrisWipe(new Model.CreateIrisWipeRequest(center: options.Center, feather: options.Feather, innerRadius: options.InnerRadius, outerRadius: options.OuterRadius, points: options.Points, rotation: options.Rotation, useInnerRadius: options.UseInnerRadius));

    /// <summary>
    /// Create a configured `Light Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Completion [range 0..100].</param>
    /// <param name="center">Center.</param>
    /// <param name="intensity">Intensity [range 0..1000].</param>
    /// <param name="shape">Shape (0: Doors, 1: Round, 2: Square).</param>
    /// <param name="direction">Direction.</param>
    /// <param name="colorFromSource">Color from Source.</param>
    /// <param name="color">Color.</param>
    /// <param name="reverse">Reverse Transition.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLightWipe(double? completion, Model.Vector2 center, double? intensity, int? shape, double? direction, bool? colorFromSource, Model.Color4 color, bool? reverse) =>
        CreateLightWipe(new CreateLightWipeOptions { Completion = completion, Center = center, Intensity = intensity, Shape = shape, Direction = direction, ColorFromSource = colorFromSource, Color = color, Reverse = reverse });

    /// <summary>
    /// Create a configured `Light Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Light Wipe` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLightWipe(CreateLightWipeOptions options) => Api.CreateLightWipe(new Model.CreateLightWipeRequest(center: options.Center, color: options.Color, colorFromSource: options.ColorFromSource, completion: options.Completion, direction: options.Direction, intensity: options.Intensity, reverse: options.Reverse, shape: options.Shape));

    /// <summary>
    /// Create a configured `Line Sweep` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Completion [range 0..100].</param>
    /// <param name="direction">Direction.</param>
    /// <param name="thickness">Thickness [range 1..500].</param>
    /// <param name="slant">Slant [range -500..500].</param>
    /// <param name="flipDirection">Flip Direction.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLineSweep(double? completion, double? direction, double? thickness, double? slant, bool? flipDirection) =>
        CreateLineSweep(new CreateLineSweepOptions { Completion = completion, Direction = direction, Thickness = thickness, Slant = slant, FlipDirection = flipDirection });

    /// <summary>
    /// Create a configured `Line Sweep` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Line Sweep` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLineSweep(CreateLineSweepOptions options) => Api.CreateLineSweep(new Model.CreateLineSweepRequest(completion: options.Completion, direction: options.Direction, flipDirection: options.FlipDirection, slant: options.Slant, thickness: options.Thickness));

    /// <summary>
    /// Create a configured `Linear Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Transition Completion [range 0..100].</param>
    /// <param name="angle">Wipe Angle.</param>
    /// <param name="feather">Feather [range 0..32000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLinearWipe(double? completion, double? angle, double? feather) =>
        CreateLinearWipe(new CreateLinearWipeOptions { Completion = completion, Angle = angle, Feather = feather });

    /// <summary>
    /// Create a configured `Linear Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Linear Wipe` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLinearWipe(CreateLinearWipeOptions options) => Api.CreateLinearWipe(new Model.CreateLinearWipeRequest(angle: options.Angle, completion: options.Completion, feather: options.Feather));

    /// <summary>
    /// Create a configured `Luminance Image Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Completion [range 0..100].</param>
    /// <param name="borderSoftness">Border Softness [range 0..100].</param>
    /// <param name="autoSoftness">Auto Softness.</param>
    /// <param name="layer">Layer.</param>
    /// <param name="property">Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Saturation).</param>
    /// <param name="blur">Blur [range 0..200].</param>
    /// <param name="inverseGradient">Inverse Gradient.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLuminanceImageWipe(double? completion, double? borderSoftness, bool? autoSoftness, int? layer, int? property, double? blur, bool? inverseGradient) =>
        CreateLuminanceImageWipe(new CreateLuminanceImageWipeOptions { Completion = completion, BorderSoftness = borderSoftness, AutoSoftness = autoSoftness, Layer = layer, Property = property, Blur = blur, InverseGradient = inverseGradient });

    /// <summary>
    /// Create a configured `Luminance Image Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Luminance Image Wipe` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLuminanceImageWipe(CreateLuminanceImageWipeOptions options) => Api.CreateLuminanceImageWipe(new Model.CreateLuminanceImageWipeRequest(autoSoftness: options.AutoSoftness, blur: options.Blur, borderSoftness: options.BorderSoftness, completion: options.Completion, inverseGradient: options.InverseGradient, layer: options.Layer, property: options.Property));

    /// <summary>
    /// Create a configured `Radial Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Completion [range 0..100].</param>
    /// <param name="center">Center.</param>
    /// <param name="reverse">Reverse Transition.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRadialScaleWipe(double? completion, Model.Vector2 center, bool? reverse) =>
        CreateRadialScaleWipe(new CreateRadialScaleWipeOptions { Completion = completion, Center = center, Reverse = reverse });

    /// <summary>
    /// Create a configured `Radial Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Radial Scale Wipe` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRadialScaleWipe(CreateRadialScaleWipeOptions options) => Api.CreateRadialScaleWipe(new Model.CreateRadialScaleWipeRequest(center: options.Center, completion: options.Completion, reverse: options.Reverse));

    /// <summary>
    /// Create a configured `Radial Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Transition Completion [range 0..100].</param>
    /// <param name="startAngle">Start Angle.</param>
    /// <param name="center">Wipe Center.</param>
    /// <param name="wipe">Wipe (0: Clockwise, 1: Counterclockwise, 2: Both).</param>
    /// <param name="feather">Feather [range 0..32000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRadialWipe(double? completion, double? startAngle, Model.Vector2 center, int? wipe, double? feather) =>
        CreateRadialWipe(new CreateRadialWipeOptions { Completion = completion, StartAngle = startAngle, Center = center, Wipe = wipe, Feather = feather });

    /// <summary>
    /// Create a configured `Radial Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Radial Wipe` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRadialWipe(CreateRadialWipeOptions options) => Api.CreateRadialWipe(new Model.CreateRadialWipeRequest(center: options.Center, completion: options.Completion, feather: options.Feather, startAngle: options.StartAngle, wipe: options.Wipe));

    /// <summary>
    /// Create a configured `Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="stretch">Stretch [range 0..1000].</param>
    /// <param name="center">Center.</param>
    /// <param name="direction">Direction.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateScaleWipe(double? stretch, Model.Vector2 center, double? direction) =>
        CreateScaleWipe(new CreateScaleWipeOptions { Stretch = stretch, Center = center, Direction = direction });

    /// <summary>
    /// Create a configured `Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Scale Wipe` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateScaleWipe(CreateScaleWipeOptions options) => Api.CreateScaleWipe(new Model.CreateScaleWipeRequest(center: options.Center, direction: options.Direction, stretch: options.Stretch));

    /// <summary>
    /// Create a configured `Serrated Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Completion [range 0..100].</param>
    /// <param name="center">Center.</param>
    /// <param name="direction">Direction.</param>
    /// <param name="height">Height [range 0..100].</param>
    /// <param name="width">Width [range 1..1000].</param>
    /// <param name="shape">Shape (0: Spikes, 1: RoboJaw, 2: Block, 3: Waves).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSerratedWipe(double? completion, Model.Vector2 center, double? direction, double? height, double? width, int? shape) =>
        CreateSerratedWipe(new CreateSerratedWipeOptions { Completion = completion, Center = center, Direction = direction, Height = height, Width = width, Shape = shape });

    /// <summary>
    /// Create a configured `Serrated Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Serrated Wipe` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSerratedWipe(CreateSerratedWipeOptions options) => Api.CreateSerratedWipe(new Model.CreateSerratedWipeRequest(center: options.Center, completion: options.Completion, direction: options.Direction, height: options.Height, shape: options.Shape, width: options.Width));

    /// <summary>
    /// Create a configured `Twist Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Completion [range 0..100].</param>
    /// <param name="backside">Backside.</param>
    /// <param name="shading">Shading.</param>
    /// <param name="center">Center.</param>
    /// <param name="axis">Axis.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTwistWipe(double? completion, int? backside, bool? shading, Model.Vector2 center, double? axis) =>
        CreateTwistWipe(new CreateTwistWipeOptions { Completion = completion, Backside = backside, Shading = shading, Center = center, Axis = axis });

    /// <summary>
    /// Create a configured `Twist Wipe` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Twist Wipe` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTwistWipe(CreateTwistWipeOptions options) => Api.CreateTwistWipe(new Model.CreateTwistWipeRequest(axis: options.Axis, backside: options.Backside, center: options.Center, completion: options.Completion, shading: options.Shading));

    /// <summary>
    /// Create a configured `Venetian Blinds` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Transition Completion [range 0..100].</param>
    /// <param name="direction">Direction.</param>
    /// <param name="width">Width [range 1..32000].</param>
    /// <param name="feather">Feather [range 0..32000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVenetianBlinds(double? completion, double? direction, double? width, double? feather) =>
        CreateVenetianBlinds(new CreateVenetianBlindsOptions { Completion = completion, Direction = direction, Width = width, Feather = feather });

    /// <summary>
    /// Create a configured `Venetian Blinds` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Venetian Blinds` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVenetianBlinds(CreateVenetianBlindsOptions options) => Api.CreateVenetianBlinds(new Model.CreateVenetianBlindsRequest(completion: options.Completion, direction: options.Direction, feather: options.Feather, width: options.Width));

    /// <summary>
    /// Create a configured `Warp Dissolve` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Completion [range 0..100].</param>
    /// <param name="layerToReveal">Layer to Reveal.</param>
    /// <param name="reactorLayer">Reactor Layer.</param>
    /// <param name="reactor">Reactor (0: Brightness, 1: Contrast Differences, 2: Local Differences).</param>
    /// <param name="smoothness">Smoothness [range 0..200].</param>
    /// <param name="warpAmount">Warp Amount [range -1000..1000].</param>
    /// <param name="warpDirection">Warp Direction (0: Joint, 1: Opposing, 2: Twisting).</param>
    /// <param name="blendSpan">Blend Span [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWarpDissolve(double? completion, int? layerToReveal, int? reactorLayer, int? reactor, double? smoothness, double? warpAmount, int? warpDirection, double? blendSpan) =>
        CreateWarpDissolve(new CreateWarpDissolveOptions { Completion = completion, LayerToReveal = layerToReveal, ReactorLayer = reactorLayer, Reactor = reactor, Smoothness = smoothness, WarpAmount = warpAmount, WarpDirection = warpDirection, BlendSpan = blendSpan });

    /// <summary>
    /// Create a configured `Warp Dissolve` Transition effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Warp Dissolve` Transition effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWarpDissolve(CreateWarpDissolveOptions options) => Api.CreateWarpDissolve(new Model.CreateWarpDissolveRequest(blendSpan: options.BlendSpan, completion: options.Completion, layerToReveal: options.LayerToReveal, reactor: options.Reactor, reactorLayer: options.ReactorLayer, smoothness: options.Smoothness, warpAmount: options.WarpAmount, warpDirection: options.WarpDirection));
}
