#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `SimulationEffects` base client.
/// </summary>
public abstract class SimulationEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `SimulationEffects` API client bound to the stateless native bridge.</summary>
    protected static SimulationEffectsAPI Api =>
        new SimulationEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Ball Grid` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="gridSpacing">Grid Spacing [range 1..200].</param>
    /// <param name="ballSize">Ball Size [range 0..400].</param>
    /// <param name="coloring">Coloring (0: Crisp, 1: Medium, 2: Smooth).</param>
    /// <param name="shading">Shading [range -100..100].</param>
    /// <param name="scatter">Scatter [range 0..2000].</param>
    /// <param name="scatterMotion">Scatter Motion.</param>
    /// <param name="displace">Displace [range -1000..1000].</param>
    /// <param name="displaceProperty">Displace Property (0: Red, 1: Green, 2: Blue, 3: Brightness, 4: Saturation, 5: RGB, 6: Radius, 7: Diamond, 8: Spherize).</param>
    /// <param name="twistAngle">Twist Angle.</param>
    /// <param name="twistProperty">Twist Property (0: X Axis, 1: Y Axis, 2: Radius, 3: Brightness).</param>
    /// <param name="rotationAxis">Rotation Axis (0: X Axis, 1: Y Axis, 2: Z Axis, 3: XY Axis, 4: XZ Axis, 5: YZ Axis, 6: XYZ Axis).</param>
    /// <param name="rotation">Rotation.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBallGrid(double? gridSpacing, double? ballSize, int? coloring, double? shading, double? scatter, double? scatterMotion, double? displace, int? displaceProperty, double? twistAngle, int? twistProperty, int? rotationAxis, double? rotation) =>
        CreateBallGrid(new CreateBallGridOptions { GridSpacing = gridSpacing, BallSize = ballSize, Coloring = coloring, Shading = shading, Scatter = scatter, ScatterMotion = scatterMotion, Displace = displace, DisplaceProperty = displaceProperty, TwistAngle = twistAngle, TwistProperty = twistProperty, RotationAxis = rotationAxis, Rotation = rotation });

    /// <summary>
    /// Create a configured `Ball Grid` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Ball Grid` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBallGrid(CreateBallGridOptions options) => Api.CreateBallGrid(new Model.CreateBallGridRequest(ballSize: options.BallSize, coloring: options.Coloring, displace: options.Displace, displaceProperty: options.DisplaceProperty, gridSpacing: options.GridSpacing, rotation: options.Rotation, rotationAxis: options.RotationAxis, scatter: options.Scatter, scatterMotion: options.ScatterMotion, shading: options.Shading, twistAngle: options.TwistAngle, twistProperty: options.TwistProperty));

    /// <summary>
    /// Create a configured `Bubbles` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="bubbleAmount">Bubble Amount [range 0..10000].</param>
    /// <param name="bubbleSpeed">Bubble Speed [range -10..10].</param>
    /// <param name="wobbleAmplitude">Wobble Amplitude [range 0..500].</param>
    /// <param name="wobbleFrequency">Wobble Frequency [range 0..50].</param>
    /// <param name="bubbleSize">Bubble Size [range 0..20].</param>
    /// <param name="reflectionType">Reflection Type (0: Liquid, 1: Metal).</param>
    /// <param name="shadingType">Shading Type (0: None, 1: Lighten, 2: Darken, 3: Fade Inwards, 4: Fade Outwards).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBubbles(double? bubbleAmount, double? bubbleSpeed, double? wobbleAmplitude, double? wobbleFrequency, double? bubbleSize, int? reflectionType, int? shadingType) =>
        CreateBubbles(new CreateBubblesOptions { BubbleAmount = bubbleAmount, BubbleSpeed = bubbleSpeed, WobbleAmplitude = wobbleAmplitude, WobbleFrequency = wobbleFrequency, BubbleSize = bubbleSize, ReflectionType = reflectionType, ShadingType = shadingType });

    /// <summary>
    /// Create a configured `Bubbles` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Bubbles` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBubbles(CreateBubblesOptions options) => Api.CreateBubbles(new Model.CreateBubblesRequest(bubbleAmount: options.BubbleAmount, bubbleSize: options.BubbleSize, bubbleSpeed: options.BubbleSpeed, reflectionType: options.ReflectionType, shadingType: options.ShadingType, wobbleAmplitude: options.WobbleAmplitude, wobbleFrequency: options.WobbleFrequency));

    /// <summary>
    /// Create a configured `Card Dance` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="rowsColumns">Rows &amp; Columns (0: Independent, 1: Columns Follows Rows).</param>
    /// <param name="rows">Rows [range 1..1000].</param>
    /// <param name="columns">Columns [range 1..1000].</param>
    /// <param name="backLayer">Back Layer.</param>
    /// <param name="gradientLayer1">Gradient Layer 1.</param>
    /// <param name="gradientLayer2">Gradient Layer 2.</param>
    /// <param name="rotationOrder">Rotation Order (0: XYZ, 1: XZY, 2: YXZ, 3: YZX, 4: ZXY, 5: ZYX).</param>
    /// <param name="transformationOrder">Transformation Order (0: Scale, Rotate, Position, 1: Scale, Position, Rotate, 2: Rotate, Position, Scale, 3: Rotate, Scale, Position, 4: Position, Scale, Rotate, 5: Position, Rotate, Scale).</param>
    /// <param name="xPositionXPosSource">Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).</param>
    /// <param name="xPositionXPosMultiplier">Multiplier [range -100..100].</param>
    /// <param name="xPositionXPosOffset">Offset [range -100..100].</param>
    /// <param name="yPositionYPosSource">Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).</param>
    /// <param name="yPositionYPosMultiplier">Multiplier [range -100..100].</param>
    /// <param name="yPositionYPosOffset">Offset [range -100..100].</param>
    /// <param name="zPositionZPosSource">Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).</param>
    /// <param name="zPositionZPosMultiplier">Multiplier [range -100..100].</param>
    /// <param name="zPositionZPosOffset">Offset [range -100..100].</param>
    /// <param name="xRotationXRotSource">Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).</param>
    /// <param name="xRotationXRotMultiplier">Multiplier [range -3600..3600].</param>
    /// <param name="xRotationXRotOffset">Offset [range -3600..3600].</param>
    /// <param name="yRotationYRotSource">Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).</param>
    /// <param name="yRotationYRotMultiplier">Multiplier [range -3600..3600].</param>
    /// <param name="yRotationYRotOffset">Offset [range -3600..3600].</param>
    /// <param name="zRotationZRotSource">Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).</param>
    /// <param name="zRotationZRotMultiplier">Multiplier [range -3600..3600].</param>
    /// <param name="zRotationZRotOffset">Offset [range -3600..3600].</param>
    /// <param name="xScaleXScaleSource">Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).</param>
    /// <param name="xScaleXScaleMultiplier">Multiplier [range -100..100].</param>
    /// <param name="xScaleXScaleOffset">Offset [range -100..100].</param>
    /// <param name="yScaleYScaleSource">Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).</param>
    /// <param name="yScaleYScaleMultiplier">Multiplier [range -100..100].</param>
    /// <param name="yScaleYScaleOffset">Offset [range -100..100].</param>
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
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCardDance(int? rowsColumns, double? rows, double? columns, int? backLayer, int? gradientLayer1, int? gradientLayer2, int? rotationOrder, int? transformationOrder, int? xPositionXPosSource, double? xPositionXPosMultiplier, double? xPositionXPosOffset, int? yPositionYPosSource, double? yPositionYPosMultiplier, double? yPositionYPosOffset, int? zPositionZPosSource, double? zPositionZPosMultiplier, double? zPositionZPosOffset, int? xRotationXRotSource, double? xRotationXRotMultiplier, double? xRotationXRotOffset, int? yRotationYRotSource, double? yRotationYRotMultiplier, double? yRotationYRotOffset, int? zRotationZRotSource, double? zRotationZRotMultiplier, double? zRotationZRotOffset, int? xScaleXScaleSource, double? xScaleXScaleMultiplier, double? xScaleXScaleOffset, int? yScaleYScaleSource, double? yScaleYScaleMultiplier, double? yScaleYScaleOffset, int? cameraSystem, double? cameraPositionXRotation, double? cameraPositionYRotation, double? cameraPositionZRotation, Model.Vector2 cameraPositionXyPosition, double? cameraPositionCameraZ, double? cameraPositionFocalLength, int? cameraPositionTransformOrder, Model.Vector2 cornerPinsUpperLeftCorner, Model.Vector2 cornerPinsUpperRightCorner, Model.Vector2 cornerPinsLowerLeftCorner, Model.Vector2 cornerPinsLowerRightCorner, bool? cornerPinsAutoFocalLength, double? cornerPinsFocalLength, int? lightingLightType, double? lightingLightIntensity, Model.Color4 lightingLightColor, Model.Vector2 lightingLightPosition, double? lightingLightDepth, double? lightingAmbientLight, double? materialDiffuse, double? materialSpecular, double? materialHighlightSharpness) =>
        CreateCardDance(new CreateCardDanceOptions { RowsColumns = rowsColumns, Rows = rows, Columns = columns, BackLayer = backLayer, GradientLayer1 = gradientLayer1, GradientLayer2 = gradientLayer2, RotationOrder = rotationOrder, TransformationOrder = transformationOrder, XPositionXPosSource = xPositionXPosSource, XPositionXPosMultiplier = xPositionXPosMultiplier, XPositionXPosOffset = xPositionXPosOffset, YPositionYPosSource = yPositionYPosSource, YPositionYPosMultiplier = yPositionYPosMultiplier, YPositionYPosOffset = yPositionYPosOffset, ZPositionZPosSource = zPositionZPosSource, ZPositionZPosMultiplier = zPositionZPosMultiplier, ZPositionZPosOffset = zPositionZPosOffset, XRotationXRotSource = xRotationXRotSource, XRotationXRotMultiplier = xRotationXRotMultiplier, XRotationXRotOffset = xRotationXRotOffset, YRotationYRotSource = yRotationYRotSource, YRotationYRotMultiplier = yRotationYRotMultiplier, YRotationYRotOffset = yRotationYRotOffset, ZRotationZRotSource = zRotationZRotSource, ZRotationZRotMultiplier = zRotationZRotMultiplier, ZRotationZRotOffset = zRotationZRotOffset, XScaleXScaleSource = xScaleXScaleSource, XScaleXScaleMultiplier = xScaleXScaleMultiplier, XScaleXScaleOffset = xScaleXScaleOffset, YScaleYScaleSource = yScaleYScaleSource, YScaleYScaleMultiplier = yScaleYScaleMultiplier, YScaleYScaleOffset = yScaleYScaleOffset, CameraSystem = cameraSystem, CameraPositionXRotation = cameraPositionXRotation, CameraPositionYRotation = cameraPositionYRotation, CameraPositionZRotation = cameraPositionZRotation, CameraPositionXyPosition = cameraPositionXyPosition, CameraPositionCameraZ = cameraPositionCameraZ, CameraPositionFocalLength = cameraPositionFocalLength, CameraPositionTransformOrder = cameraPositionTransformOrder, CornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner, CornerPinsUpperRightCorner = cornerPinsUpperRightCorner, CornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner, CornerPinsLowerRightCorner = cornerPinsLowerRightCorner, CornerPinsAutoFocalLength = cornerPinsAutoFocalLength, CornerPinsFocalLength = cornerPinsFocalLength, LightingLightType = lightingLightType, LightingLightIntensity = lightingLightIntensity, LightingLightColor = lightingLightColor, LightingLightPosition = lightingLightPosition, LightingLightDepth = lightingLightDepth, LightingAmbientLight = lightingAmbientLight, MaterialDiffuse = materialDiffuse, MaterialSpecular = materialSpecular, MaterialHighlightSharpness = materialHighlightSharpness });

    /// <summary>
    /// Create a configured `Card Dance` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Card Dance` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCardDance(CreateCardDanceOptions options) => Api.CreateCardDance(new Model.CreateCardDanceRequest(backLayer: options.BackLayer, cameraPositionCameraZ: options.CameraPositionCameraZ, cameraPositionFocalLength: options.CameraPositionFocalLength, cameraPositionTransformOrder: options.CameraPositionTransformOrder, cameraPositionXRotation: options.CameraPositionXRotation, cameraPositionXyPosition: options.CameraPositionXyPosition, cameraPositionYRotation: options.CameraPositionYRotation, cameraPositionZRotation: options.CameraPositionZRotation, cameraSystem: options.CameraSystem, columns: options.Columns, cornerPinsAutoFocalLength: options.CornerPinsAutoFocalLength, cornerPinsFocalLength: options.CornerPinsFocalLength, cornerPinsLowerLeftCorner: options.CornerPinsLowerLeftCorner, cornerPinsLowerRightCorner: options.CornerPinsLowerRightCorner, cornerPinsUpperLeftCorner: options.CornerPinsUpperLeftCorner, cornerPinsUpperRightCorner: options.CornerPinsUpperRightCorner, gradientLayer1: options.GradientLayer1, gradientLayer2: options.GradientLayer2, lightingAmbientLight: options.LightingAmbientLight, lightingLightColor: options.LightingLightColor, lightingLightDepth: options.LightingLightDepth, lightingLightIntensity: options.LightingLightIntensity, lightingLightPosition: options.LightingLightPosition, lightingLightType: options.LightingLightType, materialDiffuse: options.MaterialDiffuse, materialHighlightSharpness: options.MaterialHighlightSharpness, materialSpecular: options.MaterialSpecular, rotationOrder: options.RotationOrder, rows: options.Rows, rowsColumns: options.RowsColumns, transformationOrder: options.TransformationOrder, xPositionXPosMultiplier: options.XPositionXPosMultiplier, xPositionXPosOffset: options.XPositionXPosOffset, xPositionXPosSource: options.XPositionXPosSource, xRotationXRotMultiplier: options.XRotationXRotMultiplier, xRotationXRotOffset: options.XRotationXRotOffset, xRotationXRotSource: options.XRotationXRotSource, xScaleXScaleMultiplier: options.XScaleXScaleMultiplier, xScaleXScaleOffset: options.XScaleXScaleOffset, xScaleXScaleSource: options.XScaleXScaleSource, yPositionYPosMultiplier: options.YPositionYPosMultiplier, yPositionYPosOffset: options.YPositionYPosOffset, yPositionYPosSource: options.YPositionYPosSource, yRotationYRotMultiplier: options.YRotationYRotMultiplier, yRotationYRotOffset: options.YRotationYRotOffset, yRotationYRotSource: options.YRotationYRotSource, yScaleYScaleMultiplier: options.YScaleYScaleMultiplier, yScaleYScaleOffset: options.YScaleYScaleOffset, yScaleYScaleSource: options.YScaleYScaleSource, zPositionZPosMultiplier: options.ZPositionZPosMultiplier, zPositionZPosOffset: options.ZPositionZPosOffset, zPositionZPosSource: options.ZPositionZPosSource, zRotationZRotMultiplier: options.ZRotationZRotMultiplier, zRotationZRotOffset: options.ZRotationZRotOffset, zRotationZRotSource: options.ZRotationZRotSource));

    /// <summary>
    /// Create a configured `Caustics` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="bottomBottom">Bottom.</param>
    /// <param name="bottomScaling">Scaling [range 0.01..10].</param>
    /// <param name="bottomRepeatMode">Repeat Mode (0: Once, 1: Tiled, 2: Reflected).</param>
    /// <param name="bottomBottomSizeDiffers">If Layer Size Differs (0: Center, 1: Stretch to Fit).</param>
    /// <param name="bottomBlur">Blur [range 0..100].</param>
    /// <param name="waterWaterSurface">Water Surface.</param>
    /// <param name="waterWaveHeight">Wave Height [range -1..1].</param>
    /// <param name="waterSmoothing">Smoothing [range 0..100].</param>
    /// <param name="waterWaterDepth">Water Depth [range 0..1].</param>
    /// <param name="waterRefractiveIndex">Refractive Index [range 1..3].</param>
    /// <param name="waterSurfaceColor">Surface Color.</param>
    /// <param name="waterSurfaceOpacity">Surface Opacity [range 0..1].</param>
    /// <param name="waterCausticsStrength">Caustics Strength [range 0..1].</param>
    /// <param name="skySky">Sky.</param>
    /// <param name="skyScaling">Scaling [range 0.01..10].</param>
    /// <param name="skyRepeatMode">Repeat Mode (0: Once, 1: Tiled, 2: Reflected).</param>
    /// <param name="skySkySizeDiffers">If Layer Size Differs (0: Center, 1: Stretch to Fit).</param>
    /// <param name="skyIntensity">Intensity [range 0..1].</param>
    /// <param name="skyConvergence">Convergence [range 0..1].</param>
    /// <param name="lightingLightType">Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).</param>
    /// <param name="lightingLightIntensity">Light Intensity [range 0..4].</param>
    /// <param name="lightingLightColor">Light Color.</param>
    /// <param name="lightingLightPosition">Light Position.</param>
    /// <param name="lightingLightHeight">Light Height [range 0..10].</param>
    /// <param name="lightingAmbientLight">Ambient Light [range 0..2].</param>
    /// <param name="materialDiffuse">Diffuse Reflection [range 0..2].</param>
    /// <param name="materialSpecular">Specular Reflection [range 0..2].</param>
    /// <param name="materialHighlightSharpness">Highlight Sharpness [range 1..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCaustics(int? bottomBottom, double? bottomScaling, int? bottomRepeatMode, int? bottomBottomSizeDiffers, double? bottomBlur, int? waterWaterSurface, double? waterWaveHeight, double? waterSmoothing, double? waterWaterDepth, double? waterRefractiveIndex, Model.Color4 waterSurfaceColor, double? waterSurfaceOpacity, double? waterCausticsStrength, int? skySky, double? skyScaling, int? skyRepeatMode, int? skySkySizeDiffers, double? skyIntensity, double? skyConvergence, int? lightingLightType, double? lightingLightIntensity, Model.Color4 lightingLightColor, Model.Vector2 lightingLightPosition, double? lightingLightHeight, double? lightingAmbientLight, double? materialDiffuse, double? materialSpecular, double? materialHighlightSharpness) =>
        CreateCaustics(new CreateCausticsOptions { BottomBottom = bottomBottom, BottomScaling = bottomScaling, BottomRepeatMode = bottomRepeatMode, BottomBottomSizeDiffers = bottomBottomSizeDiffers, BottomBlur = bottomBlur, WaterWaterSurface = waterWaterSurface, WaterWaveHeight = waterWaveHeight, WaterSmoothing = waterSmoothing, WaterWaterDepth = waterWaterDepth, WaterRefractiveIndex = waterRefractiveIndex, WaterSurfaceColor = waterSurfaceColor, WaterSurfaceOpacity = waterSurfaceOpacity, WaterCausticsStrength = waterCausticsStrength, SkySky = skySky, SkyScaling = skyScaling, SkyRepeatMode = skyRepeatMode, SkySkySizeDiffers = skySkySizeDiffers, SkyIntensity = skyIntensity, SkyConvergence = skyConvergence, LightingLightType = lightingLightType, LightingLightIntensity = lightingLightIntensity, LightingLightColor = lightingLightColor, LightingLightPosition = lightingLightPosition, LightingLightHeight = lightingLightHeight, LightingAmbientLight = lightingAmbientLight, MaterialDiffuse = materialDiffuse, MaterialSpecular = materialSpecular, MaterialHighlightSharpness = materialHighlightSharpness });

    /// <summary>
    /// Create a configured `Caustics` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Caustics` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCaustics(CreateCausticsOptions options) => Api.CreateCaustics(new Model.CreateCausticsRequest(bottomBlur: options.BottomBlur, bottomBottom: options.BottomBottom, bottomBottomSizeDiffers: options.BottomBottomSizeDiffers, bottomRepeatMode: options.BottomRepeatMode, bottomScaling: options.BottomScaling, lightingAmbientLight: options.LightingAmbientLight, lightingLightColor: options.LightingLightColor, lightingLightHeight: options.LightingLightHeight, lightingLightIntensity: options.LightingLightIntensity, lightingLightPosition: options.LightingLightPosition, lightingLightType: options.LightingLightType, materialDiffuse: options.MaterialDiffuse, materialHighlightSharpness: options.MaterialHighlightSharpness, materialSpecular: options.MaterialSpecular, skyConvergence: options.SkyConvergence, skyIntensity: options.SkyIntensity, skyRepeatMode: options.SkyRepeatMode, skyScaling: options.SkyScaling, skySky: options.SkySky, skySkySizeDiffers: options.SkySkySizeDiffers, waterCausticsStrength: options.WaterCausticsStrength, waterRefractiveIndex: options.WaterRefractiveIndex, waterSmoothing: options.WaterSmoothing, waterSurfaceColor: options.WaterSurfaceColor, waterSurfaceOpacity: options.WaterSurfaceOpacity, waterWaterDepth: options.WaterWaterDepth, waterWaterSurface: options.WaterWaterSurface, waterWaveHeight: options.WaterWaveHeight));

    /// <summary>
    /// Create a configured `Foam` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="view">View (0: Draft, 1: Draft + Flow Map, 2: Rendered).</param>
    /// <param name="producerProducerPoint">Producer Point.</param>
    /// <param name="producerProducerXSize">Producer X Size [range 0..2].</param>
    /// <param name="producerProducerYSize">Producer Y Size [range 0..2].</param>
    /// <param name="producerProducerOrientation">Producer Orientation.</param>
    /// <param name="producerZoomProducerPoint">Zoom Producer Point.</param>
    /// <param name="producerProductionRate">Production Rate [range 0..50].</param>
    /// <param name="bubblesSize">Size [range 0..10].</param>
    /// <param name="bubblesSizeVariance">Size Variance [range 0..1].</param>
    /// <param name="bubblesLifespan">Lifespan [range 1..30000].</param>
    /// <param name="bubblesGrowthSpeed">Bubble Growth Speed [range 0.0001..10].</param>
    /// <param name="bubblesStrength">Strength [range 0..100].</param>
    /// <param name="physicsInitialSpeed">Initial Speed [range -100..100].</param>
    /// <param name="physicsInitialDirection">Initial Direction.</param>
    /// <param name="physicsWindSpeed">Wind Speed [range -100..100].</param>
    /// <param name="physicsWindDirection">Wind Direction.</param>
    /// <param name="physicsTurbulence">Turbulence [range 0..10].</param>
    /// <param name="physicsWobbleAmount">Wobble Amount [range 0..10].</param>
    /// <param name="physicsRepulsion">Repulsion [range 0..10].</param>
    /// <param name="physicsPopVelocity">Pop Velocity [range -100..100].</param>
    /// <param name="physicsViscosity">Viscosity [range 0..1].</param>
    /// <param name="physicsStickiness">Stickiness [range 0..1].</param>
    /// <param name="zoom">Zoom [range 0.01..50].</param>
    /// <param name="universeSize">Universe Size [range 0.01..10].</param>
    /// <param name="renderingBlendMode">Blend Mode (0: Transparent, 1: Solid Old on Top, 2: Solid New on Top).</param>
    /// <param name="renderingBubbleTexture">Bubble Texture (0: Default Bubble, 1: Spit, 2: Bubblegum, 3: Dishwater, 4: Milky, 5: User Defined).</param>
    /// <param name="renderingBubbleTextureLayer">Bubble Texture Layer.</param>
    /// <param name="renderingBubbleOrientation">Bubble Orientation (0: Fixed, 1: Physical Orientation, 2: Bubble Velocity).</param>
    /// <param name="renderingEnvironmentMap">Environment Map.</param>
    /// <param name="renderingReflectionStrength">Reflection Strength [range 0..1].</param>
    /// <param name="renderingReflectionConvergence">Reflection Convergence [range 0..1].</param>
    /// <param name="flowMapFlowMap">Flow Map.</param>
    /// <param name="flowMapFlowMapSteepness">Flow Map Steepness [range -100..100].</param>
    /// <param name="flowMapFlowMapFits">Flow Map Fits (0: Background, 1: Universe).</param>
    /// <param name="flowMapSimulationQuality">Simulation Quality (0: Normal, 1: High, 2: Intense).</param>
    /// <param name="randomSeed">Random Seed [range 0..10000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFoam(int? view, Model.Vector2 producerProducerPoint, double? producerProducerXSize, double? producerProducerYSize, double? producerProducerOrientation, bool? producerZoomProducerPoint, double? producerProductionRate, double? bubblesSize, double? bubblesSizeVariance, double? bubblesLifespan, double? bubblesGrowthSpeed, double? bubblesStrength, double? physicsInitialSpeed, double? physicsInitialDirection, double? physicsWindSpeed, double? physicsWindDirection, double? physicsTurbulence, double? physicsWobbleAmount, double? physicsRepulsion, double? physicsPopVelocity, double? physicsViscosity, double? physicsStickiness, double? zoom, double? universeSize, int? renderingBlendMode, int? renderingBubbleTexture, int? renderingBubbleTextureLayer, int? renderingBubbleOrientation, int? renderingEnvironmentMap, double? renderingReflectionStrength, double? renderingReflectionConvergence, int? flowMapFlowMap, double? flowMapFlowMapSteepness, int? flowMapFlowMapFits, int? flowMapSimulationQuality, double? randomSeed) =>
        CreateFoam(new CreateFoamOptions { View = view, ProducerProducerPoint = producerProducerPoint, ProducerProducerXSize = producerProducerXSize, ProducerProducerYSize = producerProducerYSize, ProducerProducerOrientation = producerProducerOrientation, ProducerZoomProducerPoint = producerZoomProducerPoint, ProducerProductionRate = producerProductionRate, BubblesSize = bubblesSize, BubblesSizeVariance = bubblesSizeVariance, BubblesLifespan = bubblesLifespan, BubblesGrowthSpeed = bubblesGrowthSpeed, BubblesStrength = bubblesStrength, PhysicsInitialSpeed = physicsInitialSpeed, PhysicsInitialDirection = physicsInitialDirection, PhysicsWindSpeed = physicsWindSpeed, PhysicsWindDirection = physicsWindDirection, PhysicsTurbulence = physicsTurbulence, PhysicsWobbleAmount = physicsWobbleAmount, PhysicsRepulsion = physicsRepulsion, PhysicsPopVelocity = physicsPopVelocity, PhysicsViscosity = physicsViscosity, PhysicsStickiness = physicsStickiness, Zoom = zoom, UniverseSize = universeSize, RenderingBlendMode = renderingBlendMode, RenderingBubbleTexture = renderingBubbleTexture, RenderingBubbleTextureLayer = renderingBubbleTextureLayer, RenderingBubbleOrientation = renderingBubbleOrientation, RenderingEnvironmentMap = renderingEnvironmentMap, RenderingReflectionStrength = renderingReflectionStrength, RenderingReflectionConvergence = renderingReflectionConvergence, FlowMapFlowMap = flowMapFlowMap, FlowMapFlowMapSteepness = flowMapFlowMapSteepness, FlowMapFlowMapFits = flowMapFlowMapFits, FlowMapSimulationQuality = flowMapSimulationQuality, RandomSeed = randomSeed });

    /// <summary>
    /// Create a configured `Foam` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Foam` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFoam(CreateFoamOptions options) => Api.CreateFoam(new Model.CreateFoamRequest(bubblesGrowthSpeed: options.BubblesGrowthSpeed, bubblesLifespan: options.BubblesLifespan, bubblesSize: options.BubblesSize, bubblesSizeVariance: options.BubblesSizeVariance, bubblesStrength: options.BubblesStrength, flowMapFlowMap: options.FlowMapFlowMap, flowMapFlowMapFits: options.FlowMapFlowMapFits, flowMapFlowMapSteepness: options.FlowMapFlowMapSteepness, flowMapSimulationQuality: options.FlowMapSimulationQuality, physicsInitialDirection: options.PhysicsInitialDirection, physicsInitialSpeed: options.PhysicsInitialSpeed, physicsPopVelocity: options.PhysicsPopVelocity, physicsRepulsion: options.PhysicsRepulsion, physicsStickiness: options.PhysicsStickiness, physicsTurbulence: options.PhysicsTurbulence, physicsViscosity: options.PhysicsViscosity, physicsWindDirection: options.PhysicsWindDirection, physicsWindSpeed: options.PhysicsWindSpeed, physicsWobbleAmount: options.PhysicsWobbleAmount, producerProducerOrientation: options.ProducerProducerOrientation, producerProducerPoint: options.ProducerProducerPoint, producerProducerXSize: options.ProducerProducerXSize, producerProducerYSize: options.ProducerProducerYSize, producerProductionRate: options.ProducerProductionRate, producerZoomProducerPoint: options.ProducerZoomProducerPoint, randomSeed: options.RandomSeed, renderingBlendMode: options.RenderingBlendMode, renderingBubbleOrientation: options.RenderingBubbleOrientation, renderingBubbleTexture: options.RenderingBubbleTexture, renderingBubbleTextureLayer: options.RenderingBubbleTextureLayer, renderingEnvironmentMap: options.RenderingEnvironmentMap, renderingReflectionConvergence: options.RenderingReflectionConvergence, renderingReflectionStrength: options.RenderingReflectionStrength, universeSize: options.UniverseSize, view: options.View, zoom: options.Zoom));

    /// <summary>
    /// Create a configured `Liquid Particles` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="radiusX">Radius X [range 0..2000].</param>
    /// <param name="radiusY">Radius Y [range 0..2000].</param>
    /// <param name="producer">Producer.</param>
    /// <param name="direction">Direction.</param>
    /// <param name="velocity">Velocity [range -20..20].</param>
    /// <param name="birthRate">Birth Rate [range 0..20].</param>
    /// <param name="longevity">Longevity (sec) [range 0..100].</param>
    /// <param name="gravity">Gravity [range -20..20].</param>
    /// <param name="resistance">Resistance [range 0..20].</param>
    /// <param name="extra">Extra [range 0..10].</param>
    /// <param name="animation">Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).</param>
    /// <param name="blobInfluence">Blob Influence [range 0..400].</param>
    /// <param name="influenceMap">Influence Map (0: Constant Blobs, 1: Blob In, 2: Blob Out, 3: Blob In &amp; Out).</param>
    /// <param name="blobBirthSize">Blob Birth Size [range 0..10].</param>
    /// <param name="blobDeathSize">Blob Death Size [range 0..10].</param>
    /// <param name="lightUsing">Using (0: Effect Light, 1: Comp Lights).</param>
    /// <param name="lightLightIntensity">Light Intensity [range 0..400].</param>
    /// <param name="lightLightColor">Light Color.</param>
    /// <param name="lightLightType">Light Type (0: Distant Light, 1: Point Light).</param>
    /// <param name="lightLightHeight">Light Height [range -100..100].</param>
    /// <param name="lightLightPosition">Light Position.</param>
    /// <param name="lightLightDirection">Light Direction.</param>
    /// <param name="shadingAmbient">Ambient [range -200..200].</param>
    /// <param name="shadingDiffuse">Diffuse [range 0..200].</param>
    /// <param name="shadingSpecular">Specular [range 0..200].</param>
    /// <param name="shadingRoughness">Roughness [range 0.001..1].</param>
    /// <param name="shadingMetal">Metal [range 0..100].</param>
    /// <param name="shadingMaterialOpacity">Material Opacity [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLiquidParticles(double? radiusX, double? radiusY, Model.Vector2 producer, double? direction, double? velocity, double? birthRate, double? longevity, double? gravity, double? resistance, double? extra, int? animation, double? blobInfluence, int? influenceMap, double? blobBirthSize, double? blobDeathSize, int? lightUsing, double? lightLightIntensity, Model.Color4 lightLightColor, int? lightLightType, double? lightLightHeight, Model.Vector2 lightLightPosition, double? lightLightDirection, double? shadingAmbient, double? shadingDiffuse, double? shadingSpecular, double? shadingRoughness, double? shadingMetal, double? shadingMaterialOpacity) =>
        CreateLiquidParticles(new CreateLiquidParticlesOptions { RadiusX = radiusX, RadiusY = radiusY, Producer = producer, Direction = direction, Velocity = velocity, BirthRate = birthRate, Longevity = longevity, Gravity = gravity, Resistance = resistance, Extra = extra, Animation = animation, BlobInfluence = blobInfluence, InfluenceMap = influenceMap, BlobBirthSize = blobBirthSize, BlobDeathSize = blobDeathSize, LightUsing = lightUsing, LightLightIntensity = lightLightIntensity, LightLightColor = lightLightColor, LightLightType = lightLightType, LightLightHeight = lightLightHeight, LightLightPosition = lightLightPosition, LightLightDirection = lightLightDirection, ShadingAmbient = shadingAmbient, ShadingDiffuse = shadingDiffuse, ShadingSpecular = shadingSpecular, ShadingRoughness = shadingRoughness, ShadingMetal = shadingMetal, ShadingMaterialOpacity = shadingMaterialOpacity });

    /// <summary>
    /// Create a configured `Liquid Particles` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Liquid Particles` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLiquidParticles(CreateLiquidParticlesOptions options) => Api.CreateLiquidParticles(new Model.CreateLiquidParticlesRequest(animation: options.Animation, birthRate: options.BirthRate, blobBirthSize: options.BlobBirthSize, blobDeathSize: options.BlobDeathSize, blobInfluence: options.BlobInfluence, direction: options.Direction, extra: options.Extra, gravity: options.Gravity, influenceMap: options.InfluenceMap, lightLightColor: options.LightLightColor, lightLightDirection: options.LightLightDirection, lightLightHeight: options.LightLightHeight, lightLightIntensity: options.LightLightIntensity, lightLightPosition: options.LightLightPosition, lightLightType: options.LightLightType, lightUsing: options.LightUsing, longevity: options.Longevity, producer: options.Producer, radiusX: options.RadiusX, radiusY: options.RadiusY, resistance: options.Resistance, shadingAmbient: options.ShadingAmbient, shadingDiffuse: options.ShadingDiffuse, shadingMaterialOpacity: options.ShadingMaterialOpacity, shadingMetal: options.ShadingMetal, shadingRoughness: options.ShadingRoughness, shadingSpecular: options.ShadingSpecular, velocity: options.Velocity));

    /// <summary>
    /// Create a configured `Particle Emitter 2D` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="birthRate">Birth Rate [range 0..100].</param>
    /// <param name="longevity">Longevity (sec) [range 0..100].</param>
    /// <param name="producerPosition">Position.</param>
    /// <param name="producerRadiusX">Radius X [range 0..2000].</param>
    /// <param name="producerRadiusY">Radius Y [range 0..2000].</param>
    /// <param name="physicsAnimation">Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).</param>
    /// <param name="physicsVelocity">Velocity [range -20..20].</param>
    /// <param name="physicsInheritVelocity">Inherit Velocity % [range -100..100].</param>
    /// <param name="physicsGravity">Gravity [range -20..20].</param>
    /// <param name="physicsResistance">Resistance [range 0..20].</param>
    /// <param name="physicsDirection">Direction.</param>
    /// <param name="physicsExtra">Extra [range 0..10].</param>
    /// <param name="particleParticleType">Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).</param>
    /// <param name="particleBirthSize">Birth Size [range 0..20].</param>
    /// <param name="particleDeathSize">Death Size [range 0..20].</param>
    /// <param name="particleSizeVariation">Size Variation [range 0..100].</param>
    /// <param name="particleOpacityMap">Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).</param>
    /// <param name="particleMaxOpacity">Max Opacity [range 0..100].</param>
    /// <param name="particleSourceAlphaInheritance">Source Alpha Inheritance.</param>
    /// <param name="particleColorMap">Color Map (0: Birth to Death, 1: Origin to Death, 2: Origin Constant).</param>
    /// <param name="particleBirthColor">Birth Color.</param>
    /// <param name="particleDeathColor">Death Color.</param>
    /// <param name="particleTransferMode">Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).</param>
    /// <param name="randomSeed">Random Seed [range 0..10000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateParticleEmitter2D(double? birthRate, double? longevity, Model.Vector2 producerPosition, double? producerRadiusX, double? producerRadiusY, int? physicsAnimation, double? physicsVelocity, double? physicsInheritVelocity, double? physicsGravity, double? physicsResistance, double? physicsDirection, double? physicsExtra, int? particleParticleType, double? particleBirthSize, double? particleDeathSize, double? particleSizeVariation, int? particleOpacityMap, double? particleMaxOpacity, bool? particleSourceAlphaInheritance, int? particleColorMap, Model.Color4 particleBirthColor, Model.Color4 particleDeathColor, int? particleTransferMode, double? randomSeed) =>
        CreateParticleEmitter2D(new CreateParticleEmitter2DOptions { BirthRate = birthRate, Longevity = longevity, ProducerPosition = producerPosition, ProducerRadiusX = producerRadiusX, ProducerRadiusY = producerRadiusY, PhysicsAnimation = physicsAnimation, PhysicsVelocity = physicsVelocity, PhysicsInheritVelocity = physicsInheritVelocity, PhysicsGravity = physicsGravity, PhysicsResistance = physicsResistance, PhysicsDirection = physicsDirection, PhysicsExtra = physicsExtra, ParticleParticleType = particleParticleType, ParticleBirthSize = particleBirthSize, ParticleDeathSize = particleDeathSize, ParticleSizeVariation = particleSizeVariation, ParticleOpacityMap = particleOpacityMap, ParticleMaxOpacity = particleMaxOpacity, ParticleSourceAlphaInheritance = particleSourceAlphaInheritance, ParticleColorMap = particleColorMap, ParticleBirthColor = particleBirthColor, ParticleDeathColor = particleDeathColor, ParticleTransferMode = particleTransferMode, RandomSeed = randomSeed });

    /// <summary>
    /// Create a configured `Particle Emitter 2D` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Particle Emitter 2D` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateParticleEmitter2D(CreateParticleEmitter2DOptions options) => Api.CreateParticleEmitter2D(new Model.CreateParticleEmitter2DRequest(birthRate: options.BirthRate, longevity: options.Longevity, particleBirthColor: options.ParticleBirthColor, particleBirthSize: options.ParticleBirthSize, particleColorMap: options.ParticleColorMap, particleDeathColor: options.ParticleDeathColor, particleDeathSize: options.ParticleDeathSize, particleMaxOpacity: options.ParticleMaxOpacity, particleOpacityMap: options.ParticleOpacityMap, particleParticleType: options.ParticleParticleType, particleSizeVariation: options.ParticleSizeVariation, particleSourceAlphaInheritance: options.ParticleSourceAlphaInheritance, particleTransferMode: options.ParticleTransferMode, physicsAnimation: options.PhysicsAnimation, physicsDirection: options.PhysicsDirection, physicsExtra: options.PhysicsExtra, physicsGravity: options.PhysicsGravity, physicsInheritVelocity: options.PhysicsInheritVelocity, physicsResistance: options.PhysicsResistance, physicsVelocity: options.PhysicsVelocity, producerPosition: options.ProducerPosition, producerRadiusX: options.ProducerRadiusX, producerRadiusY: options.ProducerRadiusY, randomSeed: options.RandomSeed));

    /// <summary>
    /// Create a configured `Particle Emitter 3D` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="birthRate">Birth Rate [range 0..100].</param>
    /// <param name="longevity">Longevity (sec) [range 0..100].</param>
    /// <param name="producerProducerX">Position X [range -10..10].</param>
    /// <param name="producerProducerY">Position Y [range -10..10].</param>
    /// <param name="producerProducerZ">Position Z [range -10..10].</param>
    /// <param name="producerRadiusX">Radius X [range 0..10].</param>
    /// <param name="producerRadiusY">Radius Y [range 0..10].</param>
    /// <param name="producerRadiusZ">Radius Z [range 0..10].</param>
    /// <param name="physicsAnimation">Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).</param>
    /// <param name="physicsVelocity">Velocity [range -10..10].</param>
    /// <param name="physicsInheritVelocity">Inherit Velocity % [range -100..100].</param>
    /// <param name="physicsGravity">Gravity [range -10..10].</param>
    /// <param name="physicsResistance">Resistance [range 0..20].</param>
    /// <param name="physicsExtra">Extra [range 0..10].</param>
    /// <param name="physicsExtraAngle">Extra Angle.</param>
    /// <param name="physicsFloorFloorPosition">Floor Position [range -10..10].</param>
    /// <param name="physicsFloorParticleVisibility">Particle Visibility (0: All, 1: Above Floor, 2: Below Floor).</param>
    /// <param name="physicsFloorRenderAnimation">Render Animation.</param>
    /// <param name="physicsFloorFloorAction">Floor Action (0: None, 1: Bounce, 2: Stick).</param>
    /// <param name="physicsFloorBounciness">Bounciness [range 0..200].</param>
    /// <param name="physicsFloorRandomBounciness">Random Bounciness [range 0..100].</param>
    /// <param name="physicsFloorBounceSpread">Bounce Spread [range 0..100].</param>
    /// <param name="physicsDirectionAxisAxisX">Axis X [range -1..1].</param>
    /// <param name="physicsDirectionAxisAxisY">Axis Y [range -1..1].</param>
    /// <param name="physicsDirectionAxisAxisZ">Axis Z [range -1..1].</param>
    /// <param name="physicsGravityVectorGravityX">Gravity X [range -1..1].</param>
    /// <param name="physicsGravityVectorGravityY">Gravity Y [range -1..1].</param>
    /// <param name="physicsGravityVectorGravityZ">Gravity Z [range -1..1].</param>
    /// <param name="particleParticleType">Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).</param>
    /// <param name="particleTextureTextureLayer">Texture Layer.</param>
    /// <param name="particleTextureScatter">Scatter [range 0..100].</param>
    /// <param name="particleTextureTextureTime">Texture Time (0: Current, 1: Birth).</param>
    /// <param name="particleTextureAlignToDirection">Align To Direction.</param>
    /// <param name="particleRotationSpeed">Rotation Speed (°/s) [range -3600..3600].</param>
    /// <param name="particleRotationInitial">Initial Rotation.</param>
    /// <param name="particleRotationInitialVariation">Random Initial Rotation [range 0..360].</param>
    /// <param name="particleRotationSpeedVariation">Random Rotation Speed [range 0..100].</param>
    /// <param name="particleRotationAxis">Rotation Axis (0: Z Axis, 1: X Axis, 2: Y Axis, 3: Random Axis).</param>
    /// <param name="particleBirthSize">Birth Size [range 0..10].</param>
    /// <param name="particleDeathSize">Death Size [range 0..10].</param>
    /// <param name="particleSizeVariation">Size Variation [range 0..100].</param>
    /// <param name="particleMaxOpacity">Max Opacity [range 0..100].</param>
    /// <param name="particleOpacityMap">Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).</param>
    /// <param name="particleColorMap">Color Map (0: Birth to Death, 1: Custom).</param>
    /// <param name="particleBirthColor">Birth Color.</param>
    /// <param name="particleDeathColor">Death Color.</param>
    /// <param name="particleCustomColorMapColorAtBirth">Color At Birth.</param>
    /// <param name="particleCustomColorMapColorAt25">Color At 25%.</param>
    /// <param name="particleCustomColorMapColorAt50">Color At 50%.</param>
    /// <param name="particleCustomColorMapColorAt75">Color At 75%.</param>
    /// <param name="particleCustomColorMapColorAtDeath">Color At Death.</param>
    /// <param name="particleVolumeShade">Volume Shade (approx.) [range 0..100].</param>
    /// <param name="particleTransferMode">Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).</param>
    /// <param name="extrasEffectCameraDistance">Distance [range 0..100].</param>
    /// <param name="extrasEffectCameraRotationX">Rotation X.</param>
    /// <param name="extrasEffectCameraRotationY">Rotation Y.</param>
    /// <param name="extrasEffectCameraRotationZ">Rotation Z.</param>
    /// <param name="extrasEffectCameraFov">FOV [range 1..179].</param>
    /// <param name="extrasDepthCueType">Type (0: None, 1: Fade, 2: Fog).</param>
    /// <param name="extrasDepthCueDistance">Distance [range 0.01..100].</param>
    /// <param name="extrasDepthCueFogColor">Fog Color.</param>
    /// <param name="extrasLightDirectionLightX">Light X [range -1..1].</param>
    /// <param name="extrasLightDirectionLightY">Light Y [range -1..1].</param>
    /// <param name="extrasLightDirectionLightZ">Light Z [range -1..1].</param>
    /// <param name="extrasHoldParticleRelease">Hold Particle Release.</param>
    /// <param name="extrasCompositeWithOriginal">Composite With Original.</param>
    /// <param name="extrasRandomSeed">Random Seed [range 0..10000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateParticleEmitter3D(double? birthRate, double? longevity, double? producerProducerX, double? producerProducerY, double? producerProducerZ, double? producerRadiusX, double? producerRadiusY, double? producerRadiusZ, int? physicsAnimation, double? physicsVelocity, double? physicsInheritVelocity, double? physicsGravity, double? physicsResistance, double? physicsExtra, double? physicsExtraAngle, double? physicsFloorFloorPosition, int? physicsFloorParticleVisibility, bool? physicsFloorRenderAnimation, int? physicsFloorFloorAction, double? physicsFloorBounciness, double? physicsFloorRandomBounciness, double? physicsFloorBounceSpread, double? physicsDirectionAxisAxisX, double? physicsDirectionAxisAxisY, double? physicsDirectionAxisAxisZ, double? physicsGravityVectorGravityX, double? physicsGravityVectorGravityY, double? physicsGravityVectorGravityZ, int? particleParticleType, int? particleTextureTextureLayer, double? particleTextureScatter, int? particleTextureTextureTime, bool? particleTextureAlignToDirection, double? particleRotationSpeed, double? particleRotationInitial, double? particleRotationInitialVariation, double? particleRotationSpeedVariation, int? particleRotationAxis, double? particleBirthSize, double? particleDeathSize, double? particleSizeVariation, double? particleMaxOpacity, int? particleOpacityMap, int? particleColorMap, Model.Color4 particleBirthColor, Model.Color4 particleDeathColor, Model.Color4 particleCustomColorMapColorAtBirth, Model.Color4 particleCustomColorMapColorAt25, Model.Color4 particleCustomColorMapColorAt50, Model.Color4 particleCustomColorMapColorAt75, Model.Color4 particleCustomColorMapColorAtDeath, double? particleVolumeShade, int? particleTransferMode, double? extrasEffectCameraDistance, double? extrasEffectCameraRotationX, double? extrasEffectCameraRotationY, double? extrasEffectCameraRotationZ, double? extrasEffectCameraFov, int? extrasDepthCueType, double? extrasDepthCueDistance, Model.Color4 extrasDepthCueFogColor, double? extrasLightDirectionLightX, double? extrasLightDirectionLightY, double? extrasLightDirectionLightZ, bool? extrasHoldParticleRelease, bool? extrasCompositeWithOriginal, double? extrasRandomSeed) =>
        CreateParticleEmitter3D(new CreateParticleEmitter3DOptions { BirthRate = birthRate, Longevity = longevity, ProducerProducerX = producerProducerX, ProducerProducerY = producerProducerY, ProducerProducerZ = producerProducerZ, ProducerRadiusX = producerRadiusX, ProducerRadiusY = producerRadiusY, ProducerRadiusZ = producerRadiusZ, PhysicsAnimation = physicsAnimation, PhysicsVelocity = physicsVelocity, PhysicsInheritVelocity = physicsInheritVelocity, PhysicsGravity = physicsGravity, PhysicsResistance = physicsResistance, PhysicsExtra = physicsExtra, PhysicsExtraAngle = physicsExtraAngle, PhysicsFloorFloorPosition = physicsFloorFloorPosition, PhysicsFloorParticleVisibility = physicsFloorParticleVisibility, PhysicsFloorRenderAnimation = physicsFloorRenderAnimation, PhysicsFloorFloorAction = physicsFloorFloorAction, PhysicsFloorBounciness = physicsFloorBounciness, PhysicsFloorRandomBounciness = physicsFloorRandomBounciness, PhysicsFloorBounceSpread = physicsFloorBounceSpread, PhysicsDirectionAxisAxisX = physicsDirectionAxisAxisX, PhysicsDirectionAxisAxisY = physicsDirectionAxisAxisY, PhysicsDirectionAxisAxisZ = physicsDirectionAxisAxisZ, PhysicsGravityVectorGravityX = physicsGravityVectorGravityX, PhysicsGravityVectorGravityY = physicsGravityVectorGravityY, PhysicsGravityVectorGravityZ = physicsGravityVectorGravityZ, ParticleParticleType = particleParticleType, ParticleTextureTextureLayer = particleTextureTextureLayer, ParticleTextureScatter = particleTextureScatter, ParticleTextureTextureTime = particleTextureTextureTime, ParticleTextureAlignToDirection = particleTextureAlignToDirection, ParticleRotationSpeed = particleRotationSpeed, ParticleRotationInitial = particleRotationInitial, ParticleRotationInitialVariation = particleRotationInitialVariation, ParticleRotationSpeedVariation = particleRotationSpeedVariation, ParticleRotationAxis = particleRotationAxis, ParticleBirthSize = particleBirthSize, ParticleDeathSize = particleDeathSize, ParticleSizeVariation = particleSizeVariation, ParticleMaxOpacity = particleMaxOpacity, ParticleOpacityMap = particleOpacityMap, ParticleColorMap = particleColorMap, ParticleBirthColor = particleBirthColor, ParticleDeathColor = particleDeathColor, ParticleCustomColorMapColorAtBirth = particleCustomColorMapColorAtBirth, ParticleCustomColorMapColorAt25 = particleCustomColorMapColorAt25, ParticleCustomColorMapColorAt50 = particleCustomColorMapColorAt50, ParticleCustomColorMapColorAt75 = particleCustomColorMapColorAt75, ParticleCustomColorMapColorAtDeath = particleCustomColorMapColorAtDeath, ParticleVolumeShade = particleVolumeShade, ParticleTransferMode = particleTransferMode, ExtrasEffectCameraDistance = extrasEffectCameraDistance, ExtrasEffectCameraRotationX = extrasEffectCameraRotationX, ExtrasEffectCameraRotationY = extrasEffectCameraRotationY, ExtrasEffectCameraRotationZ = extrasEffectCameraRotationZ, ExtrasEffectCameraFov = extrasEffectCameraFov, ExtrasDepthCueType = extrasDepthCueType, ExtrasDepthCueDistance = extrasDepthCueDistance, ExtrasDepthCueFogColor = extrasDepthCueFogColor, ExtrasLightDirectionLightX = extrasLightDirectionLightX, ExtrasLightDirectionLightY = extrasLightDirectionLightY, ExtrasLightDirectionLightZ = extrasLightDirectionLightZ, ExtrasHoldParticleRelease = extrasHoldParticleRelease, ExtrasCompositeWithOriginal = extrasCompositeWithOriginal, ExtrasRandomSeed = extrasRandomSeed });

    /// <summary>
    /// Create a configured `Particle Emitter 3D` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Particle Emitter 3D` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateParticleEmitter3D(CreateParticleEmitter3DOptions options) => Api.CreateParticleEmitter3D(new Model.CreateParticleEmitter3DRequest(birthRate: options.BirthRate, extrasCompositeWithOriginal: options.ExtrasCompositeWithOriginal, extrasDepthCueDistance: options.ExtrasDepthCueDistance, extrasDepthCueFogColor: options.ExtrasDepthCueFogColor, extrasDepthCueType: options.ExtrasDepthCueType, extrasEffectCameraDistance: options.ExtrasEffectCameraDistance, extrasEffectCameraFov: options.ExtrasEffectCameraFov, extrasEffectCameraRotationX: options.ExtrasEffectCameraRotationX, extrasEffectCameraRotationY: options.ExtrasEffectCameraRotationY, extrasEffectCameraRotationZ: options.ExtrasEffectCameraRotationZ, extrasHoldParticleRelease: options.ExtrasHoldParticleRelease, extrasLightDirectionLightX: options.ExtrasLightDirectionLightX, extrasLightDirectionLightY: options.ExtrasLightDirectionLightY, extrasLightDirectionLightZ: options.ExtrasLightDirectionLightZ, extrasRandomSeed: options.ExtrasRandomSeed, longevity: options.Longevity, particleBirthColor: options.ParticleBirthColor, particleBirthSize: options.ParticleBirthSize, particleColorMap: options.ParticleColorMap, particleCustomColorMapColorAt25: options.ParticleCustomColorMapColorAt25, particleCustomColorMapColorAt50: options.ParticleCustomColorMapColorAt50, particleCustomColorMapColorAt75: options.ParticleCustomColorMapColorAt75, particleCustomColorMapColorAtBirth: options.ParticleCustomColorMapColorAtBirth, particleCustomColorMapColorAtDeath: options.ParticleCustomColorMapColorAtDeath, particleDeathColor: options.ParticleDeathColor, particleDeathSize: options.ParticleDeathSize, particleMaxOpacity: options.ParticleMaxOpacity, particleOpacityMap: options.ParticleOpacityMap, particleParticleType: options.ParticleParticleType, particleRotationAxis: options.ParticleRotationAxis, particleRotationInitial: options.ParticleRotationInitial, particleRotationInitialVariation: options.ParticleRotationInitialVariation, particleRotationSpeed: options.ParticleRotationSpeed, particleRotationSpeedVariation: options.ParticleRotationSpeedVariation, particleSizeVariation: options.ParticleSizeVariation, particleTextureAlignToDirection: options.ParticleTextureAlignToDirection, particleTextureScatter: options.ParticleTextureScatter, particleTextureTextureLayer: options.ParticleTextureTextureLayer, particleTextureTextureTime: options.ParticleTextureTextureTime, particleTransferMode: options.ParticleTransferMode, particleVolumeShade: options.ParticleVolumeShade, physicsAnimation: options.PhysicsAnimation, physicsDirectionAxisAxisX: options.PhysicsDirectionAxisAxisX, physicsDirectionAxisAxisY: options.PhysicsDirectionAxisAxisY, physicsDirectionAxisAxisZ: options.PhysicsDirectionAxisAxisZ, physicsExtra: options.PhysicsExtra, physicsExtraAngle: options.PhysicsExtraAngle, physicsFloorBounceSpread: options.PhysicsFloorBounceSpread, physicsFloorBounciness: options.PhysicsFloorBounciness, physicsFloorFloorAction: options.PhysicsFloorFloorAction, physicsFloorFloorPosition: options.PhysicsFloorFloorPosition, physicsFloorParticleVisibility: options.PhysicsFloorParticleVisibility, physicsFloorRandomBounciness: options.PhysicsFloorRandomBounciness, physicsFloorRenderAnimation: options.PhysicsFloorRenderAnimation, physicsGravity: options.PhysicsGravity, physicsGravityVectorGravityX: options.PhysicsGravityVectorGravityX, physicsGravityVectorGravityY: options.PhysicsGravityVectorGravityY, physicsGravityVectorGravityZ: options.PhysicsGravityVectorGravityZ, physicsInheritVelocity: options.PhysicsInheritVelocity, physicsResistance: options.PhysicsResistance, physicsVelocity: options.PhysicsVelocity, producerProducerX: options.ProducerProducerX, producerProducerY: options.ProducerProducerY, producerProducerZ: options.ProducerProducerZ, producerRadiusX: options.ProducerRadiusX, producerRadiusY: options.ProducerRadiusY, producerRadiusZ: options.ProducerRadiusZ));

    /// <summary>
    /// Create a configured `Particle Playground` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="optionsCannonText">Cannon Text.</param>
    /// <param name="optionsGridText">Grid Text.</param>
    /// <param name="optionsAutoOrientRotation">Auto-Orient Rotation.</param>
    /// <param name="cannonCannonPosition">Position.</param>
    /// <param name="cannonBarrelRadius">Barrel Radius [range -1000..1000].</param>
    /// <param name="cannonParticlesPerSecond">Particles Per Second [range 0..5000].</param>
    /// <param name="cannonBarrelAngle">Direction.</param>
    /// <param name="cannonDirectionRandomSpread">Direction Random Spread [range 0..3600].</param>
    /// <param name="cannonVelocity">Velocity [range 0..10000].</param>
    /// <param name="cannonVelocityRandomSpread">Velocity Random Spread [range 0..5000].</param>
    /// <param name="cannonCannonColor">Color.</param>
    /// <param name="cannonCannonParticleRadius">Particle Radius [range 0..500].</param>
    /// <param name="gridGridPosition">Position.</param>
    /// <param name="gridGridWidth">Width [range 0..20000].</param>
    /// <param name="gridGridHeight">Height [range 0..20000].</param>
    /// <param name="gridParticlesAcross">Particles Across [range 0..1000].</param>
    /// <param name="gridParticlesDown">Particles Down [range 0..1000].</param>
    /// <param name="gridGridColor">Color.</param>
    /// <param name="gridGridParticleRadius">Particle Radius [range 0..500].</param>
    /// <param name="layerExploderExplodeLayer">Explode Layer.</param>
    /// <param name="layerExploderRadiusOfNewParticles">Radius of New Particles [range 0..500].</param>
    /// <param name="layerExploderVelocityDispersion">Velocity Dispersion [range 0..5000].</param>
    /// <param name="particleExploderRadiusOfNewParticles">Radius of New Particles [range 0..500].</param>
    /// <param name="particleExploderVelocityDispersion">Velocity Dispersion [range 0..5000].</param>
    /// <param name="particleExploderAffectsParticlesFrom">Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid &amp; Layer Exploder, 6: Cannon &amp; Grid, 7: Cannon &amp; Particle Exploder).</param>
    /// <param name="particleExploderAffectsSelectionMap">Selection Map.</param>
    /// <param name="particleExploderAffectsCharacters">Characters.</param>
    /// <param name="particleExploderAffectsOlderYoungerThan">Older/Younger than [range -1000..1000].</param>
    /// <param name="particleExploderAffectsAgeFeather">Age Feather [range 0..1000].</param>
    /// <param name="layerMapLayerMapLayer">Use Layer.</param>
    /// <param name="layerMapTimeOffsetType">Time Offset Type (0: Relative, 1: Absolute, 2: Relative Random, 3: Absolute Random).</param>
    /// <param name="layerMapTimeOffset">Time Offset [range -1000..1000].</param>
    /// <param name="layerMapAffectsParticlesFrom">Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid &amp; Layer Exploder, 6: Cannon &amp; Grid, 7: Cannon &amp; Particle Exploder).</param>
    /// <param name="layerMapAffectsSelectionMap">Selection Map.</param>
    /// <param name="layerMapAffectsCharacters">Characters.</param>
    /// <param name="layerMapAffectsOlderYoungerThan">Older/Younger than [range -1000..1000].</param>
    /// <param name="layerMapAffectsAgeFeather">Age Feather [range 0..1000].</param>
    /// <param name="gravityGravityForce">Force [range 0..10000].</param>
    /// <param name="gravityGravityForceRandomSpread">Force Random Spread [range 0..1000].</param>
    /// <param name="gravityGravityDirection">Direction.</param>
    /// <param name="gravityAffectsParticlesFrom">Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid &amp; Layer Exploder, 6: Cannon &amp; Grid, 7: Cannon &amp; Particle Exploder).</param>
    /// <param name="gravityAffectsSelectionMap">Selection Map.</param>
    /// <param name="gravityAffectsCharacters">Characters.</param>
    /// <param name="gravityAffectsOlderYoungerThan">Older/Younger than [range -1000..1000].</param>
    /// <param name="gravityAffectsAgeFeather">Age Feather [range 0..1000].</param>
    /// <param name="repelRepelForce">Force [range -100..100].</param>
    /// <param name="repelRepelForceRadius">Force Radius [range 0..1000].</param>
    /// <param name="repelRepellerParticlesFrom">Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid &amp; Layer Exploder, 6: Cannon &amp; Grid, 7: Cannon &amp; Particle Exploder).</param>
    /// <param name="repelRepellerSelectionMap">Selection Map.</param>
    /// <param name="repelRepellerCharacters">Characters.</param>
    /// <param name="repelRepellerOlderYoungerThan">Older/Younger than [range -1000..1000].</param>
    /// <param name="repelRepellerAgeFeather">Age Feather [range 0..1000].</param>
    /// <param name="repelAffectsParticlesFrom">Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid &amp; Layer Exploder, 6: Cannon &amp; Grid, 7: Cannon &amp; Particle Exploder).</param>
    /// <param name="repelAffectsSelectionMap">Selection Map.</param>
    /// <param name="repelAffectsCharacters">Characters.</param>
    /// <param name="repelAffectsOlderYoungerThan">Older/Younger than [range -1000..1000].</param>
    /// <param name="repelAffectsAgeFeather">Age Feather [range 0..1000].</param>
    /// <param name="wallWallBoundary">Boundary.</param>
    /// <param name="wallAffectsParticlesFrom">Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid &amp; Layer Exploder, 6: Cannon &amp; Grid, 7: Cannon &amp; Particle Exploder).</param>
    /// <param name="wallAffectsSelectionMap">Selection Map.</param>
    /// <param name="wallAffectsCharacters">Characters.</param>
    /// <param name="wallAffectsOlderYoungerThan">Older/Younger than [range -1000..1000].</param>
    /// <param name="wallAffectsAgeFeather">Age Feather [range 0..1000].</param>
    /// <param name="persistentPropertyMapperUseLayerAsMap">Use Layer As Map.</param>
    /// <param name="persistentPropertyMapperMapRedTo">Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).</param>
    /// <param name="persistentPropertyMapperRedMin">Min [range -10000..10000].</param>
    /// <param name="persistentPropertyMapperRedMax">Max [range -10000..10000].</param>
    /// <param name="persistentPropertyMapperMapGreenTo">Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).</param>
    /// <param name="persistentPropertyMapperGreenMin">Min [range -10000..10000].</param>
    /// <param name="persistentPropertyMapperGreenMax">Max [range -10000..10000].</param>
    /// <param name="persistentPropertyMapperMapBlueTo">Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).</param>
    /// <param name="persistentPropertyMapperBlueMin">Min [range -10000..10000].</param>
    /// <param name="persistentPropertyMapperBlueMax">Max [range -10000..10000].</param>
    /// <param name="persistentPropertyMapperAffectsParticlesFrom">Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid &amp; Layer Exploder, 6: Cannon &amp; Grid, 7: Cannon &amp; Particle Exploder).</param>
    /// <param name="persistentPropertyMapperAffectsSelectionMap">Selection Map.</param>
    /// <param name="persistentPropertyMapperAffectsCharacters">Characters.</param>
    /// <param name="persistentPropertyMapperAffectsOlderYoungerThan">Older/Younger than [range -1000..1000].</param>
    /// <param name="persistentPropertyMapperAffectsAgeFeather">Age Feather [range 0..1000].</param>
    /// <param name="ephemeralPropertyMapperUseLayerAsMap">Use Layer As Map.</param>
    /// <param name="ephemeralPropertyMapperMapRedTo">Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).</param>
    /// <param name="ephemeralPropertyMapperRedOperator">Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).</param>
    /// <param name="ephemeralPropertyMapperRedMin">Min [range -10000..10000].</param>
    /// <param name="ephemeralPropertyMapperRedMax">Max [range -10000..10000].</param>
    /// <param name="ephemeralPropertyMapperMapGreenTo">Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).</param>
    /// <param name="ephemeralPropertyMapperGreenOperator">Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).</param>
    /// <param name="ephemeralPropertyMapperGreenMin">Min [range -10000..10000].</param>
    /// <param name="ephemeralPropertyMapperGreenMax">Max [range -10000..10000].</param>
    /// <param name="ephemeralPropertyMapperMapBlueTo">Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).</param>
    /// <param name="ephemeralPropertyMapperBlueOperator">Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).</param>
    /// <param name="ephemeralPropertyMapperBlueMin">Min [range -10000..10000].</param>
    /// <param name="ephemeralPropertyMapperBlueMax">Max [range -10000..10000].</param>
    /// <param name="ephemeralPropertyMapperAffectsParticlesFrom">Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid &amp; Layer Exploder, 6: Cannon &amp; Grid, 7: Cannon &amp; Particle Exploder).</param>
    /// <param name="ephemeralPropertyMapperAffectsSelectionMap">Selection Map.</param>
    /// <param name="ephemeralPropertyMapperAffectsCharacters">Characters.</param>
    /// <param name="ephemeralPropertyMapperAffectsOlderYoungerThan">Older/Younger than [range -1000..1000].</param>
    /// <param name="ephemeralPropertyMapperAffectsAgeFeather">Age Feather [range 0..1000].</param>
    /// <param name="randomSeed">Random Seed [range 0..10000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateParticlePlayground(string optionsCannonText, string optionsGridText, bool? optionsAutoOrientRotation, Model.Vector2 cannonCannonPosition, double? cannonBarrelRadius, double? cannonParticlesPerSecond, double? cannonBarrelAngle, double? cannonDirectionRandomSpread, double? cannonVelocity, double? cannonVelocityRandomSpread, Model.Color4 cannonCannonColor, double? cannonCannonParticleRadius, Model.Vector2 gridGridPosition, double? gridGridWidth, double? gridGridHeight, double? gridParticlesAcross, double? gridParticlesDown, Model.Color4 gridGridColor, double? gridGridParticleRadius, int? layerExploderExplodeLayer, double? layerExploderRadiusOfNewParticles, double? layerExploderVelocityDispersion, double? particleExploderRadiusOfNewParticles, double? particleExploderVelocityDispersion, int? particleExploderAffectsParticlesFrom, int? particleExploderAffectsSelectionMap, string particleExploderAffectsCharacters, double? particleExploderAffectsOlderYoungerThan, double? particleExploderAffectsAgeFeather, int? layerMapLayerMapLayer, int? layerMapTimeOffsetType, double? layerMapTimeOffset, int? layerMapAffectsParticlesFrom, int? layerMapAffectsSelectionMap, string layerMapAffectsCharacters, double? layerMapAffectsOlderYoungerThan, double? layerMapAffectsAgeFeather, double? gravityGravityForce, double? gravityGravityForceRandomSpread, double? gravityGravityDirection, int? gravityAffectsParticlesFrom, int? gravityAffectsSelectionMap, string gravityAffectsCharacters, double? gravityAffectsOlderYoungerThan, double? gravityAffectsAgeFeather, double? repelRepelForce, double? repelRepelForceRadius, int? repelRepellerParticlesFrom, int? repelRepellerSelectionMap, string repelRepellerCharacters, double? repelRepellerOlderYoungerThan, double? repelRepellerAgeFeather, int? repelAffectsParticlesFrom, int? repelAffectsSelectionMap, string repelAffectsCharacters, double? repelAffectsOlderYoungerThan, double? repelAffectsAgeFeather, double? wallWallBoundary, int? wallAffectsParticlesFrom, int? wallAffectsSelectionMap, string wallAffectsCharacters, double? wallAffectsOlderYoungerThan, double? wallAffectsAgeFeather, int? persistentPropertyMapperUseLayerAsMap, int? persistentPropertyMapperMapRedTo, double? persistentPropertyMapperRedMin, double? persistentPropertyMapperRedMax, int? persistentPropertyMapperMapGreenTo, double? persistentPropertyMapperGreenMin, double? persistentPropertyMapperGreenMax, int? persistentPropertyMapperMapBlueTo, double? persistentPropertyMapperBlueMin, double? persistentPropertyMapperBlueMax, int? persistentPropertyMapperAffectsParticlesFrom, int? persistentPropertyMapperAffectsSelectionMap, string persistentPropertyMapperAffectsCharacters, double? persistentPropertyMapperAffectsOlderYoungerThan, double? persistentPropertyMapperAffectsAgeFeather, int? ephemeralPropertyMapperUseLayerAsMap, int? ephemeralPropertyMapperMapRedTo, int? ephemeralPropertyMapperRedOperator, double? ephemeralPropertyMapperRedMin, double? ephemeralPropertyMapperRedMax, int? ephemeralPropertyMapperMapGreenTo, int? ephemeralPropertyMapperGreenOperator, double? ephemeralPropertyMapperGreenMin, double? ephemeralPropertyMapperGreenMax, int? ephemeralPropertyMapperMapBlueTo, int? ephemeralPropertyMapperBlueOperator, double? ephemeralPropertyMapperBlueMin, double? ephemeralPropertyMapperBlueMax, int? ephemeralPropertyMapperAffectsParticlesFrom, int? ephemeralPropertyMapperAffectsSelectionMap, string ephemeralPropertyMapperAffectsCharacters, double? ephemeralPropertyMapperAffectsOlderYoungerThan, double? ephemeralPropertyMapperAffectsAgeFeather, double? randomSeed) =>
        CreateParticlePlayground(new CreateParticlePlaygroundOptions { OptionsCannonText = optionsCannonText, OptionsGridText = optionsGridText, OptionsAutoOrientRotation = optionsAutoOrientRotation, CannonCannonPosition = cannonCannonPosition, CannonBarrelRadius = cannonBarrelRadius, CannonParticlesPerSecond = cannonParticlesPerSecond, CannonBarrelAngle = cannonBarrelAngle, CannonDirectionRandomSpread = cannonDirectionRandomSpread, CannonVelocity = cannonVelocity, CannonVelocityRandomSpread = cannonVelocityRandomSpread, CannonCannonColor = cannonCannonColor, CannonCannonParticleRadius = cannonCannonParticleRadius, GridGridPosition = gridGridPosition, GridGridWidth = gridGridWidth, GridGridHeight = gridGridHeight, GridParticlesAcross = gridParticlesAcross, GridParticlesDown = gridParticlesDown, GridGridColor = gridGridColor, GridGridParticleRadius = gridGridParticleRadius, LayerExploderExplodeLayer = layerExploderExplodeLayer, LayerExploderRadiusOfNewParticles = layerExploderRadiusOfNewParticles, LayerExploderVelocityDispersion = layerExploderVelocityDispersion, ParticleExploderRadiusOfNewParticles = particleExploderRadiusOfNewParticles, ParticleExploderVelocityDispersion = particleExploderVelocityDispersion, ParticleExploderAffectsParticlesFrom = particleExploderAffectsParticlesFrom, ParticleExploderAffectsSelectionMap = particleExploderAffectsSelectionMap, ParticleExploderAffectsCharacters = particleExploderAffectsCharacters, ParticleExploderAffectsOlderYoungerThan = particleExploderAffectsOlderYoungerThan, ParticleExploderAffectsAgeFeather = particleExploderAffectsAgeFeather, LayerMapLayerMapLayer = layerMapLayerMapLayer, LayerMapTimeOffsetType = layerMapTimeOffsetType, LayerMapTimeOffset = layerMapTimeOffset, LayerMapAffectsParticlesFrom = layerMapAffectsParticlesFrom, LayerMapAffectsSelectionMap = layerMapAffectsSelectionMap, LayerMapAffectsCharacters = layerMapAffectsCharacters, LayerMapAffectsOlderYoungerThan = layerMapAffectsOlderYoungerThan, LayerMapAffectsAgeFeather = layerMapAffectsAgeFeather, GravityGravityForce = gravityGravityForce, GravityGravityForceRandomSpread = gravityGravityForceRandomSpread, GravityGravityDirection = gravityGravityDirection, GravityAffectsParticlesFrom = gravityAffectsParticlesFrom, GravityAffectsSelectionMap = gravityAffectsSelectionMap, GravityAffectsCharacters = gravityAffectsCharacters, GravityAffectsOlderYoungerThan = gravityAffectsOlderYoungerThan, GravityAffectsAgeFeather = gravityAffectsAgeFeather, RepelRepelForce = repelRepelForce, RepelRepelForceRadius = repelRepelForceRadius, RepelRepellerParticlesFrom = repelRepellerParticlesFrom, RepelRepellerSelectionMap = repelRepellerSelectionMap, RepelRepellerCharacters = repelRepellerCharacters, RepelRepellerOlderYoungerThan = repelRepellerOlderYoungerThan, RepelRepellerAgeFeather = repelRepellerAgeFeather, RepelAffectsParticlesFrom = repelAffectsParticlesFrom, RepelAffectsSelectionMap = repelAffectsSelectionMap, RepelAffectsCharacters = repelAffectsCharacters, RepelAffectsOlderYoungerThan = repelAffectsOlderYoungerThan, RepelAffectsAgeFeather = repelAffectsAgeFeather, WallWallBoundary = wallWallBoundary, WallAffectsParticlesFrom = wallAffectsParticlesFrom, WallAffectsSelectionMap = wallAffectsSelectionMap, WallAffectsCharacters = wallAffectsCharacters, WallAffectsOlderYoungerThan = wallAffectsOlderYoungerThan, WallAffectsAgeFeather = wallAffectsAgeFeather, PersistentPropertyMapperUseLayerAsMap = persistentPropertyMapperUseLayerAsMap, PersistentPropertyMapperMapRedTo = persistentPropertyMapperMapRedTo, PersistentPropertyMapperRedMin = persistentPropertyMapperRedMin, PersistentPropertyMapperRedMax = persistentPropertyMapperRedMax, PersistentPropertyMapperMapGreenTo = persistentPropertyMapperMapGreenTo, PersistentPropertyMapperGreenMin = persistentPropertyMapperGreenMin, PersistentPropertyMapperGreenMax = persistentPropertyMapperGreenMax, PersistentPropertyMapperMapBlueTo = persistentPropertyMapperMapBlueTo, PersistentPropertyMapperBlueMin = persistentPropertyMapperBlueMin, PersistentPropertyMapperBlueMax = persistentPropertyMapperBlueMax, PersistentPropertyMapperAffectsParticlesFrom = persistentPropertyMapperAffectsParticlesFrom, PersistentPropertyMapperAffectsSelectionMap = persistentPropertyMapperAffectsSelectionMap, PersistentPropertyMapperAffectsCharacters = persistentPropertyMapperAffectsCharacters, PersistentPropertyMapperAffectsOlderYoungerThan = persistentPropertyMapperAffectsOlderYoungerThan, PersistentPropertyMapperAffectsAgeFeather = persistentPropertyMapperAffectsAgeFeather, EphemeralPropertyMapperUseLayerAsMap = ephemeralPropertyMapperUseLayerAsMap, EphemeralPropertyMapperMapRedTo = ephemeralPropertyMapperMapRedTo, EphemeralPropertyMapperRedOperator = ephemeralPropertyMapperRedOperator, EphemeralPropertyMapperRedMin = ephemeralPropertyMapperRedMin, EphemeralPropertyMapperRedMax = ephemeralPropertyMapperRedMax, EphemeralPropertyMapperMapGreenTo = ephemeralPropertyMapperMapGreenTo, EphemeralPropertyMapperGreenOperator = ephemeralPropertyMapperGreenOperator, EphemeralPropertyMapperGreenMin = ephemeralPropertyMapperGreenMin, EphemeralPropertyMapperGreenMax = ephemeralPropertyMapperGreenMax, EphemeralPropertyMapperMapBlueTo = ephemeralPropertyMapperMapBlueTo, EphemeralPropertyMapperBlueOperator = ephemeralPropertyMapperBlueOperator, EphemeralPropertyMapperBlueMin = ephemeralPropertyMapperBlueMin, EphemeralPropertyMapperBlueMax = ephemeralPropertyMapperBlueMax, EphemeralPropertyMapperAffectsParticlesFrom = ephemeralPropertyMapperAffectsParticlesFrom, EphemeralPropertyMapperAffectsSelectionMap = ephemeralPropertyMapperAffectsSelectionMap, EphemeralPropertyMapperAffectsCharacters = ephemeralPropertyMapperAffectsCharacters, EphemeralPropertyMapperAffectsOlderYoungerThan = ephemeralPropertyMapperAffectsOlderYoungerThan, EphemeralPropertyMapperAffectsAgeFeather = ephemeralPropertyMapperAffectsAgeFeather, RandomSeed = randomSeed });

    /// <summary>
    /// Create a configured `Particle Playground` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Particle Playground` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateParticlePlayground(CreateParticlePlaygroundOptions options) => Api.CreateParticlePlayground(new Model.CreateParticlePlaygroundRequest(cannonBarrelAngle: options.CannonBarrelAngle, cannonBarrelRadius: options.CannonBarrelRadius, cannonCannonColor: options.CannonCannonColor, cannonCannonParticleRadius: options.CannonCannonParticleRadius, cannonCannonPosition: options.CannonCannonPosition, cannonDirectionRandomSpread: options.CannonDirectionRandomSpread, cannonParticlesPerSecond: options.CannonParticlesPerSecond, cannonVelocity: options.CannonVelocity, cannonVelocityRandomSpread: options.CannonVelocityRandomSpread, ephemeralPropertyMapperAffectsAgeFeather: options.EphemeralPropertyMapperAffectsAgeFeather, ephemeralPropertyMapperAffectsCharacters: options.EphemeralPropertyMapperAffectsCharacters, ephemeralPropertyMapperAffectsOlderYoungerThan: options.EphemeralPropertyMapperAffectsOlderYoungerThan, ephemeralPropertyMapperAffectsParticlesFrom: options.EphemeralPropertyMapperAffectsParticlesFrom, ephemeralPropertyMapperAffectsSelectionMap: options.EphemeralPropertyMapperAffectsSelectionMap, ephemeralPropertyMapperBlueMax: options.EphemeralPropertyMapperBlueMax, ephemeralPropertyMapperBlueMin: options.EphemeralPropertyMapperBlueMin, ephemeralPropertyMapperBlueOperator: options.EphemeralPropertyMapperBlueOperator, ephemeralPropertyMapperGreenMax: options.EphemeralPropertyMapperGreenMax, ephemeralPropertyMapperGreenMin: options.EphemeralPropertyMapperGreenMin, ephemeralPropertyMapperGreenOperator: options.EphemeralPropertyMapperGreenOperator, ephemeralPropertyMapperMapBlueTo: options.EphemeralPropertyMapperMapBlueTo, ephemeralPropertyMapperMapGreenTo: options.EphemeralPropertyMapperMapGreenTo, ephemeralPropertyMapperMapRedTo: options.EphemeralPropertyMapperMapRedTo, ephemeralPropertyMapperRedMax: options.EphemeralPropertyMapperRedMax, ephemeralPropertyMapperRedMin: options.EphemeralPropertyMapperRedMin, ephemeralPropertyMapperRedOperator: options.EphemeralPropertyMapperRedOperator, ephemeralPropertyMapperUseLayerAsMap: options.EphemeralPropertyMapperUseLayerAsMap, gravityAffectsAgeFeather: options.GravityAffectsAgeFeather, gravityAffectsCharacters: options.GravityAffectsCharacters, gravityAffectsOlderYoungerThan: options.GravityAffectsOlderYoungerThan, gravityAffectsParticlesFrom: options.GravityAffectsParticlesFrom, gravityAffectsSelectionMap: options.GravityAffectsSelectionMap, gravityGravityDirection: options.GravityGravityDirection, gravityGravityForce: options.GravityGravityForce, gravityGravityForceRandomSpread: options.GravityGravityForceRandomSpread, gridGridColor: options.GridGridColor, gridGridHeight: options.GridGridHeight, gridGridParticleRadius: options.GridGridParticleRadius, gridGridPosition: options.GridGridPosition, gridGridWidth: options.GridGridWidth, gridParticlesAcross: options.GridParticlesAcross, gridParticlesDown: options.GridParticlesDown, layerExploderExplodeLayer: options.LayerExploderExplodeLayer, layerExploderRadiusOfNewParticles: options.LayerExploderRadiusOfNewParticles, layerExploderVelocityDispersion: options.LayerExploderVelocityDispersion, layerMapAffectsAgeFeather: options.LayerMapAffectsAgeFeather, layerMapAffectsCharacters: options.LayerMapAffectsCharacters, layerMapAffectsOlderYoungerThan: options.LayerMapAffectsOlderYoungerThan, layerMapAffectsParticlesFrom: options.LayerMapAffectsParticlesFrom, layerMapAffectsSelectionMap: options.LayerMapAffectsSelectionMap, layerMapLayerMapLayer: options.LayerMapLayerMapLayer, layerMapTimeOffset: options.LayerMapTimeOffset, layerMapTimeOffsetType: options.LayerMapTimeOffsetType, optionsAutoOrientRotation: options.OptionsAutoOrientRotation, optionsCannonText: options.OptionsCannonText, optionsGridText: options.OptionsGridText, particleExploderAffectsAgeFeather: options.ParticleExploderAffectsAgeFeather, particleExploderAffectsCharacters: options.ParticleExploderAffectsCharacters, particleExploderAffectsOlderYoungerThan: options.ParticleExploderAffectsOlderYoungerThan, particleExploderAffectsParticlesFrom: options.ParticleExploderAffectsParticlesFrom, particleExploderAffectsSelectionMap: options.ParticleExploderAffectsSelectionMap, particleExploderRadiusOfNewParticles: options.ParticleExploderRadiusOfNewParticles, particleExploderVelocityDispersion: options.ParticleExploderVelocityDispersion, persistentPropertyMapperAffectsAgeFeather: options.PersistentPropertyMapperAffectsAgeFeather, persistentPropertyMapperAffectsCharacters: options.PersistentPropertyMapperAffectsCharacters, persistentPropertyMapperAffectsOlderYoungerThan: options.PersistentPropertyMapperAffectsOlderYoungerThan, persistentPropertyMapperAffectsParticlesFrom: options.PersistentPropertyMapperAffectsParticlesFrom, persistentPropertyMapperAffectsSelectionMap: options.PersistentPropertyMapperAffectsSelectionMap, persistentPropertyMapperBlueMax: options.PersistentPropertyMapperBlueMax, persistentPropertyMapperBlueMin: options.PersistentPropertyMapperBlueMin, persistentPropertyMapperGreenMax: options.PersistentPropertyMapperGreenMax, persistentPropertyMapperGreenMin: options.PersistentPropertyMapperGreenMin, persistentPropertyMapperMapBlueTo: options.PersistentPropertyMapperMapBlueTo, persistentPropertyMapperMapGreenTo: options.PersistentPropertyMapperMapGreenTo, persistentPropertyMapperMapRedTo: options.PersistentPropertyMapperMapRedTo, persistentPropertyMapperRedMax: options.PersistentPropertyMapperRedMax, persistentPropertyMapperRedMin: options.PersistentPropertyMapperRedMin, persistentPropertyMapperUseLayerAsMap: options.PersistentPropertyMapperUseLayerAsMap, randomSeed: options.RandomSeed, repelAffectsAgeFeather: options.RepelAffectsAgeFeather, repelAffectsCharacters: options.RepelAffectsCharacters, repelAffectsOlderYoungerThan: options.RepelAffectsOlderYoungerThan, repelAffectsParticlesFrom: options.RepelAffectsParticlesFrom, repelAffectsSelectionMap: options.RepelAffectsSelectionMap, repelRepelForce: options.RepelRepelForce, repelRepelForceRadius: options.RepelRepelForceRadius, repelRepellerAgeFeather: options.RepelRepellerAgeFeather, repelRepellerCharacters: options.RepelRepellerCharacters, repelRepellerOlderYoungerThan: options.RepelRepellerOlderYoungerThan, repelRepellerParticlesFrom: options.RepelRepellerParticlesFrom, repelRepellerSelectionMap: options.RepelRepellerSelectionMap, wallAffectsAgeFeather: options.WallAffectsAgeFeather, wallAffectsCharacters: options.WallAffectsCharacters, wallAffectsOlderYoungerThan: options.WallAffectsOlderYoungerThan, wallAffectsParticlesFrom: options.WallAffectsParticlesFrom, wallAffectsSelectionMap: options.WallAffectsSelectionMap, wallWallBoundary: options.WallWallBoundary));

    /// <summary>
    /// Create a configured `Pixel Scatter` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="scatter">Scatter [range 0..1000].</param>
    /// <param name="rightTwist">Right Twist.</param>
    /// <param name="leftTwist">Left Twist.</param>
    /// <param name="transferMode">Transfer Mode (0: Composite, 1: Add).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePixelScatter(double? scatter, double? rightTwist, double? leftTwist, int? transferMode) =>
        CreatePixelScatter(new CreatePixelScatterOptions { Scatter = scatter, RightTwist = rightTwist, LeftTwist = leftTwist, TransferMode = transferMode });

    /// <summary>
    /// Create a configured `Pixel Scatter` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Pixel Scatter` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePixelScatter(CreatePixelScatterOptions options) => Api.CreatePixelScatter(new Model.CreatePixelScatterRequest(leftTwist: options.LeftTwist, rightTwist: options.RightTwist, scatter: options.Scatter, transferMode: options.TransferMode));

    /// <summary>
    /// Create a configured `Pixel Shatter` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="force">Force [range -1000..1000].</param>
    /// <param name="gravity">Gravity [range -20..20].</param>
    /// <param name="spinning">Spinning.</param>
    /// <param name="forceCenter">Force Center.</param>
    /// <param name="directionRandomness">Direction Randomness [range 0..100].</param>
    /// <param name="speedRandomness">Speed Randomness [range 0..100].</param>
    /// <param name="gridSpacing">Grid Spacing [range 1..500].</param>
    /// <param name="object">Object (0: Polygon, 1: Textured Polygon, 2: Square, 3: Textured Square).</param>
    /// <param name="enableDepthSort">Enable Depth Sort.</param>
    /// <param name="startTime">Start Time (sec) [range -1000..1000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePixelShatter(double? force, double? gravity, double? spinning, Model.Vector2 forceCenter, double? directionRandomness, double? speedRandomness, double? gridSpacing, int? @object, bool? enableDepthSort, double? startTime) =>
        CreatePixelShatter(new CreatePixelShatterOptions { Force = force, Gravity = gravity, Spinning = spinning, ForceCenter = forceCenter, DirectionRandomness = directionRandomness, SpeedRandomness = speedRandomness, GridSpacing = gridSpacing, Object = @object, EnableDepthSort = enableDepthSort, StartTime = startTime });

    /// <summary>
    /// Create a configured `Pixel Shatter` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Pixel Shatter` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePixelShatter(CreatePixelShatterOptions options) => Api.CreatePixelShatter(new Model.CreatePixelShatterRequest(directionRandomness: options.DirectionRandomness, enableDepthSort: options.EnableDepthSort, force: options.Force, forceCenter: options.ForceCenter, gravity: options.Gravity, gridSpacing: options.GridSpacing, varObject: options.Object, speedRandomness: options.SpeedRandomness, spinning: options.Spinning, startTime: options.StartTime));

    /// <summary>
    /// Create a configured `Rainfall` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="drops">Drops [range 0..100000].</param>
    /// <param name="size">Size [range 0..50].</param>
    /// <param name="sceneDepth">Scene Depth [range 0..20000].</param>
    /// <param name="speed">Speed [range 0..20000].</param>
    /// <param name="wind">Wind [range -10000..10000].</param>
    /// <param name="windVariation">Variation % (Wind) [range 0..100].</param>
    /// <param name="spread">Spread [range 0..1000].</param>
    /// <param name="color">Color.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="backgroundReflectionInfluence">Influence % [range 0..100].</param>
    /// <param name="backgroundReflectionSpreadWidth">Spread Width [range 0..1000].</param>
    /// <param name="backgroundReflectionSpreadHeight">Spread Height [range 0..1000].</param>
    /// <param name="transferMode">Transfer Mode (0: Composite, 1: Lighten).</param>
    /// <param name="compositeWithOriginal">Composite With Original.</param>
    /// <param name="extrasAppearance">Appearance (0: Refracting, 1: Soft Solid).</param>
    /// <param name="extrasOffset">Offset.</param>
    /// <param name="extrasGroundLevel">Ground Level % [range 0..100].</param>
    /// <param name="extrasEmbedDepth">Embed Depth % [range 0..100].</param>
    /// <param name="extrasRandomSeed">Random Seed [range 0..10000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRainfall(double? drops, double? size, double? sceneDepth, double? speed, double? wind, double? windVariation, double? spread, Model.Color4 color, double? opacity, double? backgroundReflectionInfluence, double? backgroundReflectionSpreadWidth, double? backgroundReflectionSpreadHeight, int? transferMode, bool? compositeWithOriginal, int? extrasAppearance, Model.Vector2 extrasOffset, double? extrasGroundLevel, double? extrasEmbedDepth, double? extrasRandomSeed) =>
        CreateRainfall(new CreateRainfallOptions { Drops = drops, Size = size, SceneDepth = sceneDepth, Speed = speed, Wind = wind, WindVariation = windVariation, Spread = spread, Color = color, Opacity = opacity, BackgroundReflectionInfluence = backgroundReflectionInfluence, BackgroundReflectionSpreadWidth = backgroundReflectionSpreadWidth, BackgroundReflectionSpreadHeight = backgroundReflectionSpreadHeight, TransferMode = transferMode, CompositeWithOriginal = compositeWithOriginal, ExtrasAppearance = extrasAppearance, ExtrasOffset = extrasOffset, ExtrasGroundLevel = extrasGroundLevel, ExtrasEmbedDepth = extrasEmbedDepth, ExtrasRandomSeed = extrasRandomSeed });

    /// <summary>
    /// Create a configured `Rainfall` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Rainfall` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRainfall(CreateRainfallOptions options) => Api.CreateRainfall(new Model.CreateRainfallRequest(backgroundReflectionInfluence: options.BackgroundReflectionInfluence, backgroundReflectionSpreadHeight: options.BackgroundReflectionSpreadHeight, backgroundReflectionSpreadWidth: options.BackgroundReflectionSpreadWidth, color: options.Color, compositeWithOriginal: options.CompositeWithOriginal, drops: options.Drops, extrasAppearance: options.ExtrasAppearance, extrasEmbedDepth: options.ExtrasEmbedDepth, extrasGroundLevel: options.ExtrasGroundLevel, extrasOffset: options.ExtrasOffset, extrasRandomSeed: options.ExtrasRandomSeed, opacity: options.Opacity, sceneDepth: options.SceneDepth, size: options.Size, speed: options.Speed, spread: options.Spread, transferMode: options.TransferMode, wind: options.Wind, windVariation: options.WindVariation));

    /// <summary>
    /// Create a configured `Shatter` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="view">View (0: Rendered, 1: Wireframe Front View, 2: Wireframe, 3: Wireframe Front View + Forces, 4: Wireframe + Forces).</param>
    /// <param name="render">Render (0: All, 1: Layer, 2: Pieces).</param>
    /// <param name="shapePattern">Pattern (0: Bricks, 1: Glass, 2: Hexagons, 3: Squares, 4: Triangles, 5: Custom).</param>
    /// <param name="shapeRepetitions">Repetitions [range 1..500].</param>
    /// <param name="shapeDirection">Direction.</param>
    /// <param name="shapeOrigin">Origin.</param>
    /// <param name="shapeCustomShatterMap">Custom Shatter Map.</param>
    /// <param name="shapeWhiteTilesFixed">White Tiles Fixed.</param>
    /// <param name="shapeExtrusionDepth">Extrusion Depth [range 0..1].</param>
    /// <param name="force1Force1Position">Position.</param>
    /// <param name="force1Force1Depth">Depth [range -1..1].</param>
    /// <param name="force1Force1Radius">Radius [range 0..4].</param>
    /// <param name="force1Force1Strength">Strength [range -20..20].</param>
    /// <param name="force2Force2Position">Position.</param>
    /// <param name="force2Force2Depth">Depth [range -1..1].</param>
    /// <param name="force2Force2Radius">Radius [range 0..4].</param>
    /// <param name="force2Force2Strength">Strength [range -20..20].</param>
    /// <param name="physicsRotationSpeed">Rotation Speed [range 0..5].</param>
    /// <param name="physicsTumbleAxis">Tumble Axis (0: Free, 1: None, 2: X, 3: Y, 4: Z, 5: XY, 6: XZ, 7: YZ).</param>
    /// <param name="physicsRandomness">Randomness [range 0..1].</param>
    /// <param name="physicsViscosity">Viscosity [range 0..1].</param>
    /// <param name="physicsMassVariance">Mass Variance [range 0..100].</param>
    /// <param name="physicsGravity">Gravity [range 0..100].</param>
    /// <param name="physicsGravityDirection">Gravity Direction.</param>
    /// <param name="physicsGravityInclination">Gravity Inclination [range -90..90].</param>
    /// <param name="gradientShatterThreshold">Shatter Threshold [range 0..100].</param>
    /// <param name="gradientGradientLayer">Gradient Layer.</param>
    /// <param name="gradientInvertGradient">Invert Gradient.</param>
    /// <param name="texturesColor">Color.</param>
    /// <param name="texturesOpacity">Opacity [range 0..1].</param>
    /// <param name="texturesFrontMode">Front Mode (0: Color, 1: Layer, 2: Tinted Layer).</param>
    /// <param name="texturesSideMode">Side Mode (0: Color, 1: Layer, 2: Tinted Layer).</param>
    /// <param name="texturesBackMode">Back Mode (0: Color, 1: Layer, 2: Tinted Layer).</param>
    /// <param name="texturesFrontLayer">Front Layer.</param>
    /// <param name="texturesSideLayer">Side Layer.</param>
    /// <param name="texturesBackLayer">Back Layer.</param>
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
    /// <param name="randomSeed">Random Seed [range 0..10000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateShatter(int? view, int? render, int? shapePattern, double? shapeRepetitions, double? shapeDirection, Model.Vector2 shapeOrigin, int? shapeCustomShatterMap, bool? shapeWhiteTilesFixed, double? shapeExtrusionDepth, Model.Vector2 force1Force1Position, double? force1Force1Depth, double? force1Force1Radius, double? force1Force1Strength, Model.Vector2 force2Force2Position, double? force2Force2Depth, double? force2Force2Radius, double? force2Force2Strength, double? physicsRotationSpeed, int? physicsTumbleAxis, double? physicsRandomness, double? physicsViscosity, double? physicsMassVariance, double? physicsGravity, double? physicsGravityDirection, double? physicsGravityInclination, double? gradientShatterThreshold, int? gradientGradientLayer, bool? gradientInvertGradient, Model.Color4 texturesColor, double? texturesOpacity, int? texturesFrontMode, int? texturesSideMode, int? texturesBackMode, int? texturesFrontLayer, int? texturesSideLayer, int? texturesBackLayer, int? cameraSystem, double? cameraPositionXRotation, double? cameraPositionYRotation, double? cameraPositionZRotation, Model.Vector2 cameraPositionXyPosition, double? cameraPositionCameraZ, double? cameraPositionFocalLength, int? cameraPositionTransformOrder, Model.Vector2 cornerPinsUpperLeftCorner, Model.Vector2 cornerPinsUpperRightCorner, Model.Vector2 cornerPinsLowerLeftCorner, Model.Vector2 cornerPinsLowerRightCorner, bool? cornerPinsAutoFocalLength, double? cornerPinsFocalLength, int? lightingLightType, double? lightingLightIntensity, Model.Color4 lightingLightColor, Model.Vector2 lightingLightPosition, double? lightingLightDepth, double? lightingAmbientLight, double? materialDiffuse, double? materialSpecular, double? materialHighlightSharpness, double? randomSeed) =>
        CreateShatter(new CreateShatterOptions { View = view, Render = render, ShapePattern = shapePattern, ShapeRepetitions = shapeRepetitions, ShapeDirection = shapeDirection, ShapeOrigin = shapeOrigin, ShapeCustomShatterMap = shapeCustomShatterMap, ShapeWhiteTilesFixed = shapeWhiteTilesFixed, ShapeExtrusionDepth = shapeExtrusionDepth, Force1Force1Position = force1Force1Position, Force1Force1Depth = force1Force1Depth, Force1Force1Radius = force1Force1Radius, Force1Force1Strength = force1Force1Strength, Force2Force2Position = force2Force2Position, Force2Force2Depth = force2Force2Depth, Force2Force2Radius = force2Force2Radius, Force2Force2Strength = force2Force2Strength, PhysicsRotationSpeed = physicsRotationSpeed, PhysicsTumbleAxis = physicsTumbleAxis, PhysicsRandomness = physicsRandomness, PhysicsViscosity = physicsViscosity, PhysicsMassVariance = physicsMassVariance, PhysicsGravity = physicsGravity, PhysicsGravityDirection = physicsGravityDirection, PhysicsGravityInclination = physicsGravityInclination, GradientShatterThreshold = gradientShatterThreshold, GradientGradientLayer = gradientGradientLayer, GradientInvertGradient = gradientInvertGradient, TexturesColor = texturesColor, TexturesOpacity = texturesOpacity, TexturesFrontMode = texturesFrontMode, TexturesSideMode = texturesSideMode, TexturesBackMode = texturesBackMode, TexturesFrontLayer = texturesFrontLayer, TexturesSideLayer = texturesSideLayer, TexturesBackLayer = texturesBackLayer, CameraSystem = cameraSystem, CameraPositionXRotation = cameraPositionXRotation, CameraPositionYRotation = cameraPositionYRotation, CameraPositionZRotation = cameraPositionZRotation, CameraPositionXyPosition = cameraPositionXyPosition, CameraPositionCameraZ = cameraPositionCameraZ, CameraPositionFocalLength = cameraPositionFocalLength, CameraPositionTransformOrder = cameraPositionTransformOrder, CornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner, CornerPinsUpperRightCorner = cornerPinsUpperRightCorner, CornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner, CornerPinsLowerRightCorner = cornerPinsLowerRightCorner, CornerPinsAutoFocalLength = cornerPinsAutoFocalLength, CornerPinsFocalLength = cornerPinsFocalLength, LightingLightType = lightingLightType, LightingLightIntensity = lightingLightIntensity, LightingLightColor = lightingLightColor, LightingLightPosition = lightingLightPosition, LightingLightDepth = lightingLightDepth, LightingAmbientLight = lightingAmbientLight, MaterialDiffuse = materialDiffuse, MaterialSpecular = materialSpecular, MaterialHighlightSharpness = materialHighlightSharpness, RandomSeed = randomSeed });

    /// <summary>
    /// Create a configured `Shatter` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Shatter` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateShatter(CreateShatterOptions options) => Api.CreateShatter(new Model.CreateShatterRequest(cameraPositionCameraZ: options.CameraPositionCameraZ, cameraPositionFocalLength: options.CameraPositionFocalLength, cameraPositionTransformOrder: options.CameraPositionTransformOrder, cameraPositionXRotation: options.CameraPositionXRotation, cameraPositionXyPosition: options.CameraPositionXyPosition, cameraPositionYRotation: options.CameraPositionYRotation, cameraPositionZRotation: options.CameraPositionZRotation, cameraSystem: options.CameraSystem, cornerPinsAutoFocalLength: options.CornerPinsAutoFocalLength, cornerPinsFocalLength: options.CornerPinsFocalLength, cornerPinsLowerLeftCorner: options.CornerPinsLowerLeftCorner, cornerPinsLowerRightCorner: options.CornerPinsLowerRightCorner, cornerPinsUpperLeftCorner: options.CornerPinsUpperLeftCorner, cornerPinsUpperRightCorner: options.CornerPinsUpperRightCorner, force1Force1Depth: options.Force1Force1Depth, force1Force1Position: options.Force1Force1Position, force1Force1Radius: options.Force1Force1Radius, force1Force1Strength: options.Force1Force1Strength, force2Force2Depth: options.Force2Force2Depth, force2Force2Position: options.Force2Force2Position, force2Force2Radius: options.Force2Force2Radius, force2Force2Strength: options.Force2Force2Strength, gradientGradientLayer: options.GradientGradientLayer, gradientInvertGradient: options.GradientInvertGradient, gradientShatterThreshold: options.GradientShatterThreshold, lightingAmbientLight: options.LightingAmbientLight, lightingLightColor: options.LightingLightColor, lightingLightDepth: options.LightingLightDepth, lightingLightIntensity: options.LightingLightIntensity, lightingLightPosition: options.LightingLightPosition, lightingLightType: options.LightingLightType, materialDiffuse: options.MaterialDiffuse, materialHighlightSharpness: options.MaterialHighlightSharpness, materialSpecular: options.MaterialSpecular, physicsGravity: options.PhysicsGravity, physicsGravityDirection: options.PhysicsGravityDirection, physicsGravityInclination: options.PhysicsGravityInclination, physicsMassVariance: options.PhysicsMassVariance, physicsRandomness: options.PhysicsRandomness, physicsRotationSpeed: options.PhysicsRotationSpeed, physicsTumbleAxis: options.PhysicsTumbleAxis, physicsViscosity: options.PhysicsViscosity, randomSeed: options.RandomSeed, render: options.Render, shapeCustomShatterMap: options.ShapeCustomShatterMap, shapeDirection: options.ShapeDirection, shapeExtrusionDepth: options.ShapeExtrusionDepth, shapeOrigin: options.ShapeOrigin, shapePattern: options.ShapePattern, shapeRepetitions: options.ShapeRepetitions, shapeWhiteTilesFixed: options.ShapeWhiteTilesFixed, texturesBackLayer: options.TexturesBackLayer, texturesBackMode: options.TexturesBackMode, texturesColor: options.TexturesColor, texturesFrontLayer: options.TexturesFrontLayer, texturesFrontMode: options.TexturesFrontMode, texturesOpacity: options.TexturesOpacity, texturesSideLayer: options.TexturesSideLayer, texturesSideMode: options.TexturesSideMode, view: options.View));

    /// <summary>
    /// Create a configured `Snowfall` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="flakes">Flakes [range 0..200000].</param>
    /// <param name="size">Size [range 0..50].</param>
    /// <param name="sizeVariation">Variation % (Size) [range 0..100].</param>
    /// <param name="sceneDepth">Scene Depth [range 0..20000].</param>
    /// <param name="speed">Speed [range 0..5000].</param>
    /// <param name="speedVariation">Variation % (Speed) [range 0..100].</param>
    /// <param name="wind">Wind [range -5000..5000].</param>
    /// <param name="windVariation">Variation % (Wind) [range 0..100].</param>
    /// <param name="spread">Spread [range 0..1000].</param>
    /// <param name="wiggleWiggleAmount">Amount [range 0..100].</param>
    /// <param name="wiggleWiggleAmountVariation">Variation % (Amount) [range 0..100].</param>
    /// <param name="wiggleWiggleFrequency">Frequency [range 0..20].</param>
    /// <param name="wiggleWiggleFrequencyVariation">Variation % (Frequency) [range 0..100].</param>
    /// <param name="wiggleStochasticWiggle">Stochastic Wiggle.</param>
    /// <param name="wiggleFlakeFlatness">Flake Flatness % [range 0..100].</param>
    /// <param name="color">Color.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="backgroundIlluminationInfluence">Influence % [range 0..100].</param>
    /// <param name="backgroundIlluminationSpreadWidth">Spread Width [range 0..1000].</param>
    /// <param name="backgroundIlluminationSpreadHeight">Spread Height [range 0..1000].</param>
    /// <param name="transferMode">Transfer Mode (0: Composite, 1: Lighten).</param>
    /// <param name="compositeWithOriginal">Composite With Original.</param>
    /// <param name="extrasOffset">Offset.</param>
    /// <param name="extrasGroundLevel">Ground Level % [range 0..100].</param>
    /// <param name="extrasEmbedDepth">Embed Depth % [range 0..100].</param>
    /// <param name="extrasRandomSeed">Random Seed [range 0..10000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSnowfall(double? flakes, double? size, double? sizeVariation, double? sceneDepth, double? speed, double? speedVariation, double? wind, double? windVariation, double? spread, double? wiggleWiggleAmount, double? wiggleWiggleAmountVariation, double? wiggleWiggleFrequency, double? wiggleWiggleFrequencyVariation, bool? wiggleStochasticWiggle, double? wiggleFlakeFlatness, Model.Color4 color, double? opacity, double? backgroundIlluminationInfluence, double? backgroundIlluminationSpreadWidth, double? backgroundIlluminationSpreadHeight, int? transferMode, bool? compositeWithOriginal, Model.Vector2 extrasOffset, double? extrasGroundLevel, double? extrasEmbedDepth, double? extrasRandomSeed) =>
        CreateSnowfall(new CreateSnowfallOptions { Flakes = flakes, Size = size, SizeVariation = sizeVariation, SceneDepth = sceneDepth, Speed = speed, SpeedVariation = speedVariation, Wind = wind, WindVariation = windVariation, Spread = spread, WiggleWiggleAmount = wiggleWiggleAmount, WiggleWiggleAmountVariation = wiggleWiggleAmountVariation, WiggleWiggleFrequency = wiggleWiggleFrequency, WiggleWiggleFrequencyVariation = wiggleWiggleFrequencyVariation, WiggleStochasticWiggle = wiggleStochasticWiggle, WiggleFlakeFlatness = wiggleFlakeFlatness, Color = color, Opacity = opacity, BackgroundIlluminationInfluence = backgroundIlluminationInfluence, BackgroundIlluminationSpreadWidth = backgroundIlluminationSpreadWidth, BackgroundIlluminationSpreadHeight = backgroundIlluminationSpreadHeight, TransferMode = transferMode, CompositeWithOriginal = compositeWithOriginal, ExtrasOffset = extrasOffset, ExtrasGroundLevel = extrasGroundLevel, ExtrasEmbedDepth = extrasEmbedDepth, ExtrasRandomSeed = extrasRandomSeed });

    /// <summary>
    /// Create a configured `Snowfall` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Snowfall` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSnowfall(CreateSnowfallOptions options) => Api.CreateSnowfall(new Model.CreateSnowfallRequest(backgroundIlluminationInfluence: options.BackgroundIlluminationInfluence, backgroundIlluminationSpreadHeight: options.BackgroundIlluminationSpreadHeight, backgroundIlluminationSpreadWidth: options.BackgroundIlluminationSpreadWidth, color: options.Color, compositeWithOriginal: options.CompositeWithOriginal, extrasEmbedDepth: options.ExtrasEmbedDepth, extrasGroundLevel: options.ExtrasGroundLevel, extrasOffset: options.ExtrasOffset, extrasRandomSeed: options.ExtrasRandomSeed, flakes: options.Flakes, opacity: options.Opacity, sceneDepth: options.SceneDepth, size: options.Size, sizeVariation: options.SizeVariation, speed: options.Speed, speedVariation: options.SpeedVariation, spread: options.Spread, transferMode: options.TransferMode, wiggleFlakeFlatness: options.WiggleFlakeFlatness, wiggleStochasticWiggle: options.WiggleStochasticWiggle, wiggleWiggleAmount: options.WiggleWiggleAmount, wiggleWiggleAmountVariation: options.WiggleWiggleAmountVariation, wiggleWiggleFrequency: options.WiggleWiggleFrequency, wiggleWiggleFrequencyVariation: options.WiggleWiggleFrequencyVariation, wind: options.Wind, windVariation: options.WindVariation));

    /// <summary>
    /// Create a configured `Starfield` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="gridSpacing">Grid Spacing [range 1..100].</param>
    /// <param name="size">Size [range 0..1000].</param>
    /// <param name="shading">Shading [range -100..100].</param>
    /// <param name="scatter">Scatter [range 0..1000].</param>
    /// <param name="speed">Speed [range -10..10].</param>
    /// <param name="phase">Phase.</param>
    /// <param name="blendWithOriginal">Blend w. Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateStarfield(double? gridSpacing, double? size, double? shading, double? scatter, double? speed, double? phase, double? blendWithOriginal) =>
        CreateStarfield(new CreateStarfieldOptions { GridSpacing = gridSpacing, Size = size, Shading = shading, Scatter = scatter, Speed = speed, Phase = phase, BlendWithOriginal = blendWithOriginal });

    /// <summary>
    /// Create a configured `Starfield` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Starfield` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateStarfield(CreateStarfieldOptions options) => Api.CreateStarfield(new Model.CreateStarfieldRequest(blendWithOriginal: options.BlendWithOriginal, gridSpacing: options.GridSpacing, phase: options.Phase, scatter: options.Scatter, shading: options.Shading, size: options.Size, speed: options.Speed));

    /// <summary>
    /// Create a configured `Surface Fibers` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="length">Length [range 0..2000].</param>
    /// <param name="thickness">Thickness [range 0.05..20].</param>
    /// <param name="weight">Weight [range -10..10].</param>
    /// <param name="constantMass">Constant Mass.</param>
    /// <param name="density">Density [range 0..10000].</param>
    /// <param name="hairfallMapMapStrength">Map Strength [range 0..100].</param>
    /// <param name="hairfallMapMapLayer">Map Layer.</param>
    /// <param name="hairfallMapMapProperty">Map Property (0: Length, 1: Thickness, 2: Density).</param>
    /// <param name="hairfallMapMapSoftness">Map Softness [range 0..1000].</param>
    /// <param name="hairfallMapAddNoise">Add Noise [range 0..100].</param>
    /// <param name="hairColorHairColor">Color.</param>
    /// <param name="hairColorBrightness">Brightness [range 0..4000].</param>
    /// <param name="hairColorOpacity">Opacity [range 0..100].</param>
    /// <param name="hairColorColorInheritance">Color Inheritance [range 0..100].</param>
    /// <param name="lightLightIntensity">Light Intensity [range 0..4000].</param>
    /// <param name="lightLightDirection">Light Direction.</param>
    /// <param name="shadingAmbient">Ambient [range 0..100].</param>
    /// <param name="shadingDiffuse">Diffuse [range 0..100].</param>
    /// <param name="shadingSpecular">Specular [range 0..100].</param>
    /// <param name="shadingRoughness">Roughness [range 0..100].</param>
    /// <param name="randomSeed">Random Seed [range 0..10000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSurfaceFibers(double? length, double? thickness, double? weight, bool? constantMass, double? density, double? hairfallMapMapStrength, int? hairfallMapMapLayer, int? hairfallMapMapProperty, double? hairfallMapMapSoftness, double? hairfallMapAddNoise, Model.Color4 hairColorHairColor, double? hairColorBrightness, double? hairColorOpacity, double? hairColorColorInheritance, double? lightLightIntensity, double? lightLightDirection, double? shadingAmbient, double? shadingDiffuse, double? shadingSpecular, double? shadingRoughness, double? randomSeed) =>
        CreateSurfaceFibers(new CreateSurfaceFibersOptions { Length = length, Thickness = thickness, Weight = weight, ConstantMass = constantMass, Density = density, HairfallMapMapStrength = hairfallMapMapStrength, HairfallMapMapLayer = hairfallMapMapLayer, HairfallMapMapProperty = hairfallMapMapProperty, HairfallMapMapSoftness = hairfallMapMapSoftness, HairfallMapAddNoise = hairfallMapAddNoise, HairColorHairColor = hairColorHairColor, HairColorBrightness = hairColorBrightness, HairColorOpacity = hairColorOpacity, HairColorColorInheritance = hairColorColorInheritance, LightLightIntensity = lightLightIntensity, LightLightDirection = lightLightDirection, ShadingAmbient = shadingAmbient, ShadingDiffuse = shadingDiffuse, ShadingSpecular = shadingSpecular, ShadingRoughness = shadingRoughness, RandomSeed = randomSeed });

    /// <summary>
    /// Create a configured `Surface Fibers` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Surface Fibers` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateSurfaceFibers(CreateSurfaceFibersOptions options) => Api.CreateSurfaceFibers(new Model.CreateSurfaceFibersRequest(constantMass: options.ConstantMass, density: options.Density, hairColorBrightness: options.HairColorBrightness, hairColorColorInheritance: options.HairColorColorInheritance, hairColorHairColor: options.HairColorHairColor, hairColorOpacity: options.HairColorOpacity, hairfallMapAddNoise: options.HairfallMapAddNoise, hairfallMapMapLayer: options.HairfallMapMapLayer, hairfallMapMapProperty: options.HairfallMapMapProperty, hairfallMapMapSoftness: options.HairfallMapMapSoftness, hairfallMapMapStrength: options.HairfallMapMapStrength, length: options.Length, lightLightDirection: options.LightLightDirection, lightLightIntensity: options.LightLightIntensity, randomSeed: options.RandomSeed, shadingAmbient: options.ShadingAmbient, shadingDiffuse: options.ShadingDiffuse, shadingRoughness: options.ShadingRoughness, shadingSpecular: options.ShadingSpecular, thickness: options.Thickness, weight: options.Weight));

    /// <summary>
    /// Create a configured `Water Ripples` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="dripRate">Drip Rate [range 0..200].</param>
    /// <param name="longevity">Longevity (sec) [range 0..30].</param>
    /// <param name="rippling">Rippling.</param>
    /// <param name="displacement">Displacement [range 0..100].</param>
    /// <param name="rippleHeight">Ripple Height [range 0..200].</param>
    /// <param name="spreading">Spreading [range 0..1000].</param>
    /// <param name="lightUsing">Using (0: Effect Light, 1: Comp Lights).</param>
    /// <param name="lightLightIntensity">Light Intensity [range 0..400].</param>
    /// <param name="lightLightColor">Light Color.</param>
    /// <param name="lightLightType">Light Type (0: Distant Light, 1: Point Light).</param>
    /// <param name="lightLightHeight">Light Height [range -100..100].</param>
    /// <param name="lightLightPosition">Light Position.</param>
    /// <param name="lightLightDirection">Light Direction.</param>
    /// <param name="shadingAmbient">Ambient [range -200..200].</param>
    /// <param name="shadingDiffuse">Diffuse [range 0..200].</param>
    /// <param name="shadingSpecular">Specular [range 0..200].</param>
    /// <param name="shadingRoughness">Roughness [range 0.001..1].</param>
    /// <param name="shadingMetal">Metal [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWaterRipples(double? dripRate, double? longevity, double? rippling, double? displacement, double? rippleHeight, double? spreading, int? lightUsing, double? lightLightIntensity, Model.Color4 lightLightColor, int? lightLightType, double? lightLightHeight, Model.Vector2 lightLightPosition, double? lightLightDirection, double? shadingAmbient, double? shadingDiffuse, double? shadingSpecular, double? shadingRoughness, double? shadingMetal) =>
        CreateWaterRipples(new CreateWaterRipplesOptions { DripRate = dripRate, Longevity = longevity, Rippling = rippling, Displacement = displacement, RippleHeight = rippleHeight, Spreading = spreading, LightUsing = lightUsing, LightLightIntensity = lightLightIntensity, LightLightColor = lightLightColor, LightLightType = lightLightType, LightLightHeight = lightLightHeight, LightLightPosition = lightLightPosition, LightLightDirection = lightLightDirection, ShadingAmbient = shadingAmbient, ShadingDiffuse = shadingDiffuse, ShadingSpecular = shadingSpecular, ShadingRoughness = shadingRoughness, ShadingMetal = shadingMetal });

    /// <summary>
    /// Create a configured `Water Ripples` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Water Ripples` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWaterRipples(CreateWaterRipplesOptions options) => Api.CreateWaterRipples(new Model.CreateWaterRipplesRequest(displacement: options.Displacement, dripRate: options.DripRate, lightLightColor: options.LightLightColor, lightLightDirection: options.LightLightDirection, lightLightHeight: options.LightLightHeight, lightLightIntensity: options.LightLightIntensity, lightLightPosition: options.LightLightPosition, lightLightType: options.LightLightType, lightUsing: options.LightUsing, longevity: options.Longevity, rippleHeight: options.RippleHeight, rippling: options.Rippling, shadingAmbient: options.ShadingAmbient, shadingDiffuse: options.ShadingDiffuse, shadingMetal: options.ShadingMetal, shadingRoughness: options.ShadingRoughness, shadingSpecular: options.ShadingSpecular, spreading: options.Spreading));

    /// <summary>
    /// Create a configured `Wave World` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="view">View (0: Wireframe Preview, 1: Height Map).</param>
    /// <param name="wireframeControlsHorizontalRotation">Horizontal Rotation.</param>
    /// <param name="wireframeControlsVerticalRotation">Vertical Rotation [range 0..90].</param>
    /// <param name="wireframeControlsVerticalScale">Vertical Scale [range 0..10].</param>
    /// <param name="heightMapControlsBrightness">Brightness [range -1..2].</param>
    /// <param name="heightMapControlsContrast">Contrast [range 0..4].</param>
    /// <param name="heightMapControlsGamma">Gamma Adjustment [range 0.01..10].</param>
    /// <param name="heightMapControlsRenderDryAreasAs">Render Dry Areas As (0: Solid, 1: Transparent).</param>
    /// <param name="heightMapControlsTransparency">Transparency [range 0..1].</param>
    /// <param name="simulationGridResolution">Grid Resolution [range 1..400].</param>
    /// <param name="simulationGridResDownsamples">Grid Res Downsamples.</param>
    /// <param name="simulationWaveSpeed">Wave Speed [range 0..5].</param>
    /// <param name="simulationDamping">Damping [range 0..5].</param>
    /// <param name="simulationReflectEdges">Reflect Edges (0: None, 1: Left, 2: Top, 3: Right, 4: Bottom, 5: All).</param>
    /// <param name="simulationPreRoll">Pre-roll (seconds) [range 0..30].</param>
    /// <param name="groundGround">Ground.</param>
    /// <param name="groundSteepness">Steepness [range 0..2].</param>
    /// <param name="groundHeight">Height [range 0..2].</param>
    /// <param name="groundWaveStrength">Wave Strength [range 0..1].</param>
    /// <param name="producer1Producer1Type">Type (0: Ring, 1: Line).</param>
    /// <param name="producer1Producer1Position">Position.</param>
    /// <param name="producer1Producer1Length">Height/Length [range 0..2].</param>
    /// <param name="producer1Producer1Width">Width [range 0..2].</param>
    /// <param name="producer1Producer1Angle">Angle.</param>
    /// <param name="producer1Producer1Amplitude">Amplitude [range -5..5].</param>
    /// <param name="producer1Producer1Frequency">Frequency [range 0..30].</param>
    /// <param name="producer1Producer1Phase">Phase.</param>
    /// <param name="producer2Producer2Type">Type (0: Ring, 1: Line).</param>
    /// <param name="producer2Producer2Position">Position.</param>
    /// <param name="producer2Producer2Length">Height/Length [range 0..2].</param>
    /// <param name="producer2Producer2Width">Width [range 0..2].</param>
    /// <param name="producer2Producer2Angle">Angle.</param>
    /// <param name="producer2Producer2Amplitude">Amplitude [range -5..5].</param>
    /// <param name="producer2Producer2Frequency">Frequency [range 0..30].</param>
    /// <param name="producer2Producer2Phase">Phase.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWaveWorld(int? view, double? wireframeControlsHorizontalRotation, double? wireframeControlsVerticalRotation, double? wireframeControlsVerticalScale, double? heightMapControlsBrightness, double? heightMapControlsContrast, double? heightMapControlsGamma, int? heightMapControlsRenderDryAreasAs, double? heightMapControlsTransparency, double? simulationGridResolution, bool? simulationGridResDownsamples, double? simulationWaveSpeed, double? simulationDamping, int? simulationReflectEdges, double? simulationPreRoll, int? groundGround, double? groundSteepness, double? groundHeight, double? groundWaveStrength, int? producer1Producer1Type, Model.Vector2 producer1Producer1Position, double? producer1Producer1Length, double? producer1Producer1Width, double? producer1Producer1Angle, double? producer1Producer1Amplitude, double? producer1Producer1Frequency, double? producer1Producer1Phase, int? producer2Producer2Type, Model.Vector2 producer2Producer2Position, double? producer2Producer2Length, double? producer2Producer2Width, double? producer2Producer2Angle, double? producer2Producer2Amplitude, double? producer2Producer2Frequency, double? producer2Producer2Phase) =>
        CreateWaveWorld(new CreateWaveWorldOptions { View = view, WireframeControlsHorizontalRotation = wireframeControlsHorizontalRotation, WireframeControlsVerticalRotation = wireframeControlsVerticalRotation, WireframeControlsVerticalScale = wireframeControlsVerticalScale, HeightMapControlsBrightness = heightMapControlsBrightness, HeightMapControlsContrast = heightMapControlsContrast, HeightMapControlsGamma = heightMapControlsGamma, HeightMapControlsRenderDryAreasAs = heightMapControlsRenderDryAreasAs, HeightMapControlsTransparency = heightMapControlsTransparency, SimulationGridResolution = simulationGridResolution, SimulationGridResDownsamples = simulationGridResDownsamples, SimulationWaveSpeed = simulationWaveSpeed, SimulationDamping = simulationDamping, SimulationReflectEdges = simulationReflectEdges, SimulationPreRoll = simulationPreRoll, GroundGround = groundGround, GroundSteepness = groundSteepness, GroundHeight = groundHeight, GroundWaveStrength = groundWaveStrength, Producer1Producer1Type = producer1Producer1Type, Producer1Producer1Position = producer1Producer1Position, Producer1Producer1Length = producer1Producer1Length, Producer1Producer1Width = producer1Producer1Width, Producer1Producer1Angle = producer1Producer1Angle, Producer1Producer1Amplitude = producer1Producer1Amplitude, Producer1Producer1Frequency = producer1Producer1Frequency, Producer1Producer1Phase = producer1Producer1Phase, Producer2Producer2Type = producer2Producer2Type, Producer2Producer2Position = producer2Producer2Position, Producer2Producer2Length = producer2Producer2Length, Producer2Producer2Width = producer2Producer2Width, Producer2Producer2Angle = producer2Producer2Angle, Producer2Producer2Amplitude = producer2Producer2Amplitude, Producer2Producer2Frequency = producer2Producer2Frequency, Producer2Producer2Phase = producer2Producer2Phase });

    /// <summary>
    /// Create a configured `Wave World` Simulation effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Wave World` Simulation effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateWaveWorld(CreateWaveWorldOptions options) => Api.CreateWaveWorld(new Model.CreateWaveWorldRequest(groundGround: options.GroundGround, groundHeight: options.GroundHeight, groundSteepness: options.GroundSteepness, groundWaveStrength: options.GroundWaveStrength, heightMapControlsBrightness: options.HeightMapControlsBrightness, heightMapControlsContrast: options.HeightMapControlsContrast, heightMapControlsGamma: options.HeightMapControlsGamma, heightMapControlsRenderDryAreasAs: options.HeightMapControlsRenderDryAreasAs, heightMapControlsTransparency: options.HeightMapControlsTransparency, producer1Producer1Amplitude: options.Producer1Producer1Amplitude, producer1Producer1Angle: options.Producer1Producer1Angle, producer1Producer1Frequency: options.Producer1Producer1Frequency, producer1Producer1Length: options.Producer1Producer1Length, producer1Producer1Phase: options.Producer1Producer1Phase, producer1Producer1Position: options.Producer1Producer1Position, producer1Producer1Type: options.Producer1Producer1Type, producer1Producer1Width: options.Producer1Producer1Width, producer2Producer2Amplitude: options.Producer2Producer2Amplitude, producer2Producer2Angle: options.Producer2Producer2Angle, producer2Producer2Frequency: options.Producer2Producer2Frequency, producer2Producer2Length: options.Producer2Producer2Length, producer2Producer2Phase: options.Producer2Producer2Phase, producer2Producer2Position: options.Producer2Producer2Position, producer2Producer2Type: options.Producer2Producer2Type, producer2Producer2Width: options.Producer2Producer2Width, simulationDamping: options.SimulationDamping, simulationGridResDownsamples: options.SimulationGridResDownsamples, simulationGridResolution: options.SimulationGridResolution, simulationPreRoll: options.SimulationPreRoll, simulationReflectEdges: options.SimulationReflectEdges, simulationWaveSpeed: options.SimulationWaveSpeed, view: options.View, wireframeControlsHorizontalRotation: options.WireframeControlsHorizontalRotation, wireframeControlsVerticalRotation: options.WireframeControlsVerticalRotation, wireframeControlsVerticalScale: options.WireframeControlsVerticalScale));
}
