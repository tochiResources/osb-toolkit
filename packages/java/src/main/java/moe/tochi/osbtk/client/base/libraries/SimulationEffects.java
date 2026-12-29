package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.SimulationEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CreateBallGridRequest;
import moe.tochi.osbtk.model.CreateBubblesRequest;
import moe.tochi.osbtk.model.CreateCardDanceRequest;
import moe.tochi.osbtk.model.CreateCausticsRequest;
import moe.tochi.osbtk.model.CreateFoamRequest;
import moe.tochi.osbtk.model.CreateLiquidParticlesRequest;
import moe.tochi.osbtk.model.CreateParticleEmitter2DRequest;
import moe.tochi.osbtk.model.CreateParticleEmitter3DRequest;
import moe.tochi.osbtk.model.CreateParticlePlaygroundRequest;
import moe.tochi.osbtk.model.CreatePixelScatterRequest;
import moe.tochi.osbtk.model.CreatePixelShatterRequest;
import moe.tochi.osbtk.model.CreateRainfallRequest;
import moe.tochi.osbtk.model.CreateShatterRequest;
import moe.tochi.osbtk.model.CreateSnowfallRequest;
import moe.tochi.osbtk.model.CreateStarfieldRequest;
import moe.tochi.osbtk.model.CreateSurfaceFibersRequest;
import moe.tochi.osbtk.model.CreateWaterRipplesRequest;
import moe.tochi.osbtk.model.CreateWaveWorldRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateBallGridOptions;
import moe.tochi.osbtk.client.CreateBubblesOptions;
import moe.tochi.osbtk.client.CreateCardDanceOptions;
import moe.tochi.osbtk.client.CreateCausticsOptions;
import moe.tochi.osbtk.client.CreateFoamOptions;
import moe.tochi.osbtk.client.CreateLiquidParticlesOptions;
import moe.tochi.osbtk.client.CreateParticleEmitter2DOptions;
import moe.tochi.osbtk.client.CreateParticleEmitter3DOptions;
import moe.tochi.osbtk.client.CreateParticlePlaygroundOptions;
import moe.tochi.osbtk.client.CreatePixelScatterOptions;
import moe.tochi.osbtk.client.CreatePixelShatterOptions;
import moe.tochi.osbtk.client.CreateRainfallOptions;
import moe.tochi.osbtk.client.CreateShatterOptions;
import moe.tochi.osbtk.client.CreateSnowfallOptions;
import moe.tochi.osbtk.client.CreateStarfieldOptions;
import moe.tochi.osbtk.client.CreateSurfaceFibersOptions;
import moe.tochi.osbtk.client.CreateWaterRipplesOptions;
import moe.tochi.osbtk.client.CreateWaveWorldOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `SimulationEffects` base client.
 */
public abstract class SimulationEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `Ball Grid` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param gridSpacing Grid Spacing [range 1..200].
     * @param ballSize Ball Size [range 0..400].
     * @param coloring Coloring (0: Crisp, 1: Medium, 2: Smooth).
     * @param shading Shading [range -100..100].
     * @param scatter Scatter [range 0..2000].
     * @param scatterMotion Scatter Motion.
     * @param displace Displace [range -1000..1000].
     * @param displaceProperty Displace Property (0: Red, 1: Green, 2: Blue, 3: Brightness, 4: Saturation, 5: RGB, 6: Radius, 7: Diamond, 8: Spherize).
     * @param twistAngle Twist Angle.
     * @param twistProperty Twist Property (0: X Axis, 1: Y Axis, 2: Radius, 3: Brightness).
     * @param rotationAxis Rotation Axis (0: X Axis, 1: Y Axis, 2: Z Axis, 3: XY Axis, 4: XZ Axis, 5: YZ Axis, 6: XYZ Axis).
     * @param rotation Rotation.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBallGrid(Double gridSpacing, Double ballSize, Long coloring, Double shading, Double scatter, Double scatterMotion, Double displace, Long displaceProperty, Double twistAngle, Long twistProperty, Long rotationAxis, Double rotation) throws ApiException {
        return createBallGrid(CreateBallGridOptions.builder().gridSpacing(gridSpacing).ballSize(ballSize).coloring(coloring).shading(shading).scatter(scatter).scatterMotion(scatterMotion).displace(displace).displaceProperty(displaceProperty).twistAngle(twistAngle).twistProperty(twistProperty).rotationAxis(rotationAxis).rotation(rotation).build());
    }

    /**
     * Create a configured `Ball Grid` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Ball Grid` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBallGrid(CreateBallGridOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createBallGrid(new CreateBallGridRequest()
            .ballSize(options.ballSize)
            .coloring(options.coloring)
            .displace(options.displace)
            .displaceProperty(options.displaceProperty)
            .gridSpacing(options.gridSpacing)
            .rotation(options.rotation)
            .rotationAxis(options.rotationAxis)
            .scatter(options.scatter)
            .scatterMotion(options.scatterMotion)
            .shading(options.shading)
            .twistAngle(options.twistAngle)
            .twistProperty(options.twistProperty));
    }

    /**
     * Create a configured `Bubbles` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param bubbleAmount Bubble Amount [range 0..10000].
     * @param bubbleSpeed Bubble Speed [range -10..10].
     * @param wobbleAmplitude Wobble Amplitude [range 0..500].
     * @param wobbleFrequency Wobble Frequency [range 0..50].
     * @param bubbleSize Bubble Size [range 0..20].
     * @param reflectionType Reflection Type (0: Liquid, 1: Metal).
     * @param shadingType Shading Type (0: None, 1: Lighten, 2: Darken, 3: Fade Inwards, 4: Fade Outwards).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBubbles(Double bubbleAmount, Double bubbleSpeed, Double wobbleAmplitude, Double wobbleFrequency, Double bubbleSize, Long reflectionType, Long shadingType) throws ApiException {
        return createBubbles(CreateBubblesOptions.builder().bubbleAmount(bubbleAmount).bubbleSpeed(bubbleSpeed).wobbleAmplitude(wobbleAmplitude).wobbleFrequency(wobbleFrequency).bubbleSize(bubbleSize).reflectionType(reflectionType).shadingType(shadingType).build());
    }

    /**
     * Create a configured `Bubbles` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bubbles` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBubbles(CreateBubblesOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createBubbles(new CreateBubblesRequest()
            .bubbleAmount(options.bubbleAmount)
            .bubbleSize(options.bubbleSize)
            .bubbleSpeed(options.bubbleSpeed)
            .reflectionType(options.reflectionType)
            .shadingType(options.shadingType)
            .wobbleAmplitude(options.wobbleAmplitude)
            .wobbleFrequency(options.wobbleFrequency));
    }

    /**
     * Create a configured `Card Dance` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param rowsColumns Rows & Columns (0: Independent, 1: Columns Follows Rows).
     * @param rows Rows [range 1..1000].
     * @param columns Columns [range 1..1000].
     * @param backLayer Back Layer.
     * @param gradientLayer1 Gradient Layer 1.
     * @param gradientLayer2 Gradient Layer 2.
     * @param rotationOrder Rotation Order (0: XYZ, 1: XZY, 2: YXZ, 3: YZX, 4: ZXY, 5: ZYX).
     * @param transformationOrder Transformation Order (0: Scale, Rotate, Position, 1: Scale, Position, Rotate, 2: Rotate, Position, Scale, 3: Rotate, Scale, Position, 4: Position, Scale, Rotate, 5: Position, Rotate, Scale).
     * @param xPositionXPosSource Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     * @param xPositionXPosMultiplier Multiplier [range -100..100].
     * @param xPositionXPosOffset Offset [range -100..100].
     * @param yPositionYPosSource Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     * @param yPositionYPosMultiplier Multiplier [range -100..100].
     * @param yPositionYPosOffset Offset [range -100..100].
     * @param zPositionZPosSource Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     * @param zPositionZPosMultiplier Multiplier [range -100..100].
     * @param zPositionZPosOffset Offset [range -100..100].
     * @param xRotationXRotSource Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     * @param xRotationXRotMultiplier Multiplier [range -3600..3600].
     * @param xRotationXRotOffset Offset [range -3600..3600].
     * @param yRotationYRotSource Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     * @param yRotationYRotMultiplier Multiplier [range -3600..3600].
     * @param yRotationYRotOffset Offset [range -3600..3600].
     * @param zRotationZRotSource Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     * @param zRotationZRotMultiplier Multiplier [range -3600..3600].
     * @param zRotationZRotOffset Offset [range -3600..3600].
     * @param xScaleXScaleSource Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     * @param xScaleXScaleMultiplier Multiplier [range -100..100].
     * @param xScaleXScaleOffset Offset [range -100..100].
     * @param yScaleYScaleSource Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     * @param yScaleYScaleMultiplier Multiplier [range -100..100].
     * @param yScaleYScaleOffset Offset [range -100..100].
     * @param cameraSystem Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).
     * @param cameraPositionXRotation X Rotation.
     * @param cameraPositionYRotation Y Rotation.
     * @param cameraPositionZRotation Z Rotation.
     * @param cameraPositionXyPosition X, Y Position.
     * @param cameraPositionCameraZ Z Position [range 0.05..10].
     * @param cameraPositionFocalLength Focal Length [range 1..500].
     * @param cameraPositionTransformOrder Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX).
     * @param cornerPinsUpperLeftCorner Upper Left Corner.
     * @param cornerPinsUpperRightCorner Upper Right Corner.
     * @param cornerPinsLowerLeftCorner Lower Left Corner.
     * @param cornerPinsLowerRightCorner Lower Right Corner.
     * @param cornerPinsAutoFocalLength Auto Focal Length.
     * @param cornerPinsFocalLength Focal Length [range 1..500].
     * @param lightingLightType Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
     * @param lightingLightIntensity Light Intensity [range 0..4].
     * @param lightingLightColor Light Color.
     * @param lightingLightPosition Light Position.
     * @param lightingLightDepth Light Depth [range -10..10].
     * @param lightingAmbientLight Ambient Light [range 0..2].
     * @param materialDiffuse Diffuse Reflection [range 0..2].
     * @param materialSpecular Specular Reflection [range 0..2].
     * @param materialHighlightSharpness Highlight Sharpness [range 1..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCardDance(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness) throws ApiException {
        return createCardDance(CreateCardDanceOptions.builder().rowsColumns(rowsColumns).rows(rows).columns(columns).backLayer(backLayer).gradientLayer1(gradientLayer1).gradientLayer2(gradientLayer2).rotationOrder(rotationOrder).transformationOrder(transformationOrder).xPositionXPosSource(xPositionXPosSource).xPositionXPosMultiplier(xPositionXPosMultiplier).xPositionXPosOffset(xPositionXPosOffset).yPositionYPosSource(yPositionYPosSource).yPositionYPosMultiplier(yPositionYPosMultiplier).yPositionYPosOffset(yPositionYPosOffset).zPositionZPosSource(zPositionZPosSource).zPositionZPosMultiplier(zPositionZPosMultiplier).zPositionZPosOffset(zPositionZPosOffset).xRotationXRotSource(xRotationXRotSource).xRotationXRotMultiplier(xRotationXRotMultiplier).xRotationXRotOffset(xRotationXRotOffset).yRotationYRotSource(yRotationYRotSource).yRotationYRotMultiplier(yRotationYRotMultiplier).yRotationYRotOffset(yRotationYRotOffset).zRotationZRotSource(zRotationZRotSource).zRotationZRotMultiplier(zRotationZRotMultiplier).zRotationZRotOffset(zRotationZRotOffset).xScaleXScaleSource(xScaleXScaleSource).xScaleXScaleMultiplier(xScaleXScaleMultiplier).xScaleXScaleOffset(xScaleXScaleOffset).yScaleYScaleSource(yScaleYScaleSource).yScaleYScaleMultiplier(yScaleYScaleMultiplier).yScaleYScaleOffset(yScaleYScaleOffset).cameraSystem(cameraSystem).cameraPositionXRotation(cameraPositionXRotation).cameraPositionYRotation(cameraPositionYRotation).cameraPositionZRotation(cameraPositionZRotation).cameraPositionXyPosition(cameraPositionXyPosition).cameraPositionCameraZ(cameraPositionCameraZ).cameraPositionFocalLength(cameraPositionFocalLength).cameraPositionTransformOrder(cameraPositionTransformOrder).cornerPinsUpperLeftCorner(cornerPinsUpperLeftCorner).cornerPinsUpperRightCorner(cornerPinsUpperRightCorner).cornerPinsLowerLeftCorner(cornerPinsLowerLeftCorner).cornerPinsLowerRightCorner(cornerPinsLowerRightCorner).cornerPinsAutoFocalLength(cornerPinsAutoFocalLength).cornerPinsFocalLength(cornerPinsFocalLength).lightingLightType(lightingLightType).lightingLightIntensity(lightingLightIntensity).lightingLightColor(lightingLightColor).lightingLightPosition(lightingLightPosition).lightingLightDepth(lightingLightDepth).lightingAmbientLight(lightingAmbientLight).materialDiffuse(materialDiffuse).materialSpecular(materialSpecular).materialHighlightSharpness(materialHighlightSharpness).build());
    }

    /**
     * Create a configured `Card Dance` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Card Dance` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCardDance(CreateCardDanceOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createCardDance(new CreateCardDanceRequest()
            .backLayer(options.backLayer)
            .cameraPositionCameraZ(options.cameraPositionCameraZ)
            .cameraPositionFocalLength(options.cameraPositionFocalLength)
            .cameraPositionTransformOrder(options.cameraPositionTransformOrder)
            .cameraPositionXRotation(options.cameraPositionXRotation)
            .cameraPositionXyPosition(options.cameraPositionXyPosition)
            .cameraPositionYRotation(options.cameraPositionYRotation)
            .cameraPositionZRotation(options.cameraPositionZRotation)
            .cameraSystem(options.cameraSystem)
            .columns(options.columns)
            .cornerPinsAutoFocalLength(options.cornerPinsAutoFocalLength)
            .cornerPinsFocalLength(options.cornerPinsFocalLength)
            .cornerPinsLowerLeftCorner(options.cornerPinsLowerLeftCorner)
            .cornerPinsLowerRightCorner(options.cornerPinsLowerRightCorner)
            .cornerPinsUpperLeftCorner(options.cornerPinsUpperLeftCorner)
            .cornerPinsUpperRightCorner(options.cornerPinsUpperRightCorner)
            .gradientLayer1(options.gradientLayer1)
            .gradientLayer2(options.gradientLayer2)
            .lightingAmbientLight(options.lightingAmbientLight)
            .lightingLightColor(options.lightingLightColor)
            .lightingLightDepth(options.lightingLightDepth)
            .lightingLightIntensity(options.lightingLightIntensity)
            .lightingLightPosition(options.lightingLightPosition)
            .lightingLightType(options.lightingLightType)
            .materialDiffuse(options.materialDiffuse)
            .materialHighlightSharpness(options.materialHighlightSharpness)
            .materialSpecular(options.materialSpecular)
            .rotationOrder(options.rotationOrder)
            .rows(options.rows)
            .rowsColumns(options.rowsColumns)
            .transformationOrder(options.transformationOrder)
            .xPositionXPosMultiplier(options.xPositionXPosMultiplier)
            .xPositionXPosOffset(options.xPositionXPosOffset)
            .xPositionXPosSource(options.xPositionXPosSource)
            .xRotationXRotMultiplier(options.xRotationXRotMultiplier)
            .xRotationXRotOffset(options.xRotationXRotOffset)
            .xRotationXRotSource(options.xRotationXRotSource)
            .xScaleXScaleMultiplier(options.xScaleXScaleMultiplier)
            .xScaleXScaleOffset(options.xScaleXScaleOffset)
            .xScaleXScaleSource(options.xScaleXScaleSource)
            .yPositionYPosMultiplier(options.yPositionYPosMultiplier)
            .yPositionYPosOffset(options.yPositionYPosOffset)
            .yPositionYPosSource(options.yPositionYPosSource)
            .yRotationYRotMultiplier(options.yRotationYRotMultiplier)
            .yRotationYRotOffset(options.yRotationYRotOffset)
            .yRotationYRotSource(options.yRotationYRotSource)
            .yScaleYScaleMultiplier(options.yScaleYScaleMultiplier)
            .yScaleYScaleOffset(options.yScaleYScaleOffset)
            .yScaleYScaleSource(options.yScaleYScaleSource)
            .zPositionZPosMultiplier(options.zPositionZPosMultiplier)
            .zPositionZPosOffset(options.zPositionZPosOffset)
            .zPositionZPosSource(options.zPositionZPosSource)
            .zRotationZRotMultiplier(options.zRotationZRotMultiplier)
            .zRotationZRotOffset(options.zRotationZRotOffset)
            .zRotationZRotSource(options.zRotationZRotSource));
    }

    /**
     * Create a configured `Caustics` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param bottomBottom Bottom.
     * @param bottomScaling Scaling [range 0.01..10].
     * @param bottomRepeatMode Repeat Mode (0: Once, 1: Tiled, 2: Reflected).
     * @param bottomBottomSizeDiffers If Layer Size Differs (0: Center, 1: Stretch to Fit).
     * @param bottomBlur Blur [range 0..100].
     * @param waterWaterSurface Water Surface.
     * @param waterWaveHeight Wave Height [range -1..1].
     * @param waterSmoothing Smoothing [range 0..100].
     * @param waterWaterDepth Water Depth [range 0..1].
     * @param waterRefractiveIndex Refractive Index [range 1..3].
     * @param waterSurfaceColor Surface Color.
     * @param waterSurfaceOpacity Surface Opacity [range 0..1].
     * @param waterCausticsStrength Caustics Strength [range 0..1].
     * @param skySky Sky.
     * @param skyScaling Scaling [range 0.01..10].
     * @param skyRepeatMode Repeat Mode (0: Once, 1: Tiled, 2: Reflected).
     * @param skySkySizeDiffers If Layer Size Differs (0: Center, 1: Stretch to Fit).
     * @param skyIntensity Intensity [range 0..1].
     * @param skyConvergence Convergence [range 0..1].
     * @param lightingLightType Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
     * @param lightingLightIntensity Light Intensity [range 0..4].
     * @param lightingLightColor Light Color.
     * @param lightingLightPosition Light Position.
     * @param lightingLightHeight Light Height [range 0..10].
     * @param lightingAmbientLight Ambient Light [range 0..2].
     * @param materialDiffuse Diffuse Reflection [range 0..2].
     * @param materialSpecular Specular Reflection [range 0..2].
     * @param materialHighlightSharpness Highlight Sharpness [range 1..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCaustics(Integer bottomBottom, Double bottomScaling, Long bottomRepeatMode, Long bottomBottomSizeDiffers, Double bottomBlur, Integer waterWaterSurface, Double waterWaveHeight, Double waterSmoothing, Double waterWaterDepth, Double waterRefractiveIndex, Color4 waterSurfaceColor, Double waterSurfaceOpacity, Double waterCausticsStrength, Integer skySky, Double skyScaling, Long skyRepeatMode, Long skySkySizeDiffers, Double skyIntensity, Double skyConvergence, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightHeight, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness) throws ApiException {
        return createCaustics(CreateCausticsOptions.builder().bottomBottom(bottomBottom).bottomScaling(bottomScaling).bottomRepeatMode(bottomRepeatMode).bottomBottomSizeDiffers(bottomBottomSizeDiffers).bottomBlur(bottomBlur).waterWaterSurface(waterWaterSurface).waterWaveHeight(waterWaveHeight).waterSmoothing(waterSmoothing).waterWaterDepth(waterWaterDepth).waterRefractiveIndex(waterRefractiveIndex).waterSurfaceColor(waterSurfaceColor).waterSurfaceOpacity(waterSurfaceOpacity).waterCausticsStrength(waterCausticsStrength).skySky(skySky).skyScaling(skyScaling).skyRepeatMode(skyRepeatMode).skySkySizeDiffers(skySkySizeDiffers).skyIntensity(skyIntensity).skyConvergence(skyConvergence).lightingLightType(lightingLightType).lightingLightIntensity(lightingLightIntensity).lightingLightColor(lightingLightColor).lightingLightPosition(lightingLightPosition).lightingLightHeight(lightingLightHeight).lightingAmbientLight(lightingAmbientLight).materialDiffuse(materialDiffuse).materialSpecular(materialSpecular).materialHighlightSharpness(materialHighlightSharpness).build());
    }

    /**
     * Create a configured `Caustics` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Caustics` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCaustics(CreateCausticsOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createCaustics(new CreateCausticsRequest()
            .bottomBlur(options.bottomBlur)
            .bottomBottom(options.bottomBottom)
            .bottomBottomSizeDiffers(options.bottomBottomSizeDiffers)
            .bottomRepeatMode(options.bottomRepeatMode)
            .bottomScaling(options.bottomScaling)
            .lightingAmbientLight(options.lightingAmbientLight)
            .lightingLightColor(options.lightingLightColor)
            .lightingLightHeight(options.lightingLightHeight)
            .lightingLightIntensity(options.lightingLightIntensity)
            .lightingLightPosition(options.lightingLightPosition)
            .lightingLightType(options.lightingLightType)
            .materialDiffuse(options.materialDiffuse)
            .materialHighlightSharpness(options.materialHighlightSharpness)
            .materialSpecular(options.materialSpecular)
            .skyConvergence(options.skyConvergence)
            .skyIntensity(options.skyIntensity)
            .skyRepeatMode(options.skyRepeatMode)
            .skyScaling(options.skyScaling)
            .skySky(options.skySky)
            .skySkySizeDiffers(options.skySkySizeDiffers)
            .waterCausticsStrength(options.waterCausticsStrength)
            .waterRefractiveIndex(options.waterRefractiveIndex)
            .waterSmoothing(options.waterSmoothing)
            .waterSurfaceColor(options.waterSurfaceColor)
            .waterSurfaceOpacity(options.waterSurfaceOpacity)
            .waterWaterDepth(options.waterWaterDepth)
            .waterWaterSurface(options.waterWaterSurface)
            .waterWaveHeight(options.waterWaveHeight));
    }

    /**
     * Create a configured `Foam` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param view View (0: Draft, 1: Draft + Flow Map, 2: Rendered).
     * @param producerProducerPoint Producer Point.
     * @param producerProducerXSize Producer X Size [range 0..2].
     * @param producerProducerYSize Producer Y Size [range 0..2].
     * @param producerProducerOrientation Producer Orientation.
     * @param producerZoomProducerPoint Zoom Producer Point.
     * @param producerProductionRate Production Rate [range 0..50].
     * @param bubblesSize Size [range 0..10].
     * @param bubblesSizeVariance Size Variance [range 0..1].
     * @param bubblesLifespan Lifespan [range 1..30000].
     * @param bubblesGrowthSpeed Bubble Growth Speed [range 0.0001..10].
     * @param bubblesStrength Strength [range 0..100].
     * @param physicsInitialSpeed Initial Speed [range -100..100].
     * @param physicsInitialDirection Initial Direction.
     * @param physicsWindSpeed Wind Speed [range -100..100].
     * @param physicsWindDirection Wind Direction.
     * @param physicsTurbulence Turbulence [range 0..10].
     * @param physicsWobbleAmount Wobble Amount [range 0..10].
     * @param physicsRepulsion Repulsion [range 0..10].
     * @param physicsPopVelocity Pop Velocity [range -100..100].
     * @param physicsViscosity Viscosity [range 0..1].
     * @param physicsStickiness Stickiness [range 0..1].
     * @param zoom Zoom [range 0.01..50].
     * @param universeSize Universe Size [range 0.01..10].
     * @param renderingBlendMode Blend Mode (0: Transparent, 1: Solid Old on Top, 2: Solid New on Top).
     * @param renderingBubbleTexture Bubble Texture (0: Default Bubble, 1: Spit, 2: Bubblegum, 3: Dishwater, 4: Milky, 5: User Defined).
     * @param renderingBubbleTextureLayer Bubble Texture Layer.
     * @param renderingBubbleOrientation Bubble Orientation (0: Fixed, 1: Physical Orientation, 2: Bubble Velocity).
     * @param renderingEnvironmentMap Environment Map.
     * @param renderingReflectionStrength Reflection Strength [range 0..1].
     * @param renderingReflectionConvergence Reflection Convergence [range 0..1].
     * @param flowMapFlowMap Flow Map.
     * @param flowMapFlowMapSteepness Flow Map Steepness [range -100..100].
     * @param flowMapFlowMapFits Flow Map Fits (0: Background, 1: Universe).
     * @param flowMapSimulationQuality Simulation Quality (0: Normal, 1: High, 2: Intense).
     * @param randomSeed Random Seed [range 0..10000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFoam(Long view, Vector2 producerProducerPoint, Double producerProducerXSize, Double producerProducerYSize, Double producerProducerOrientation, Boolean producerZoomProducerPoint, Double producerProductionRate, Double bubblesSize, Double bubblesSizeVariance, Double bubblesLifespan, Double bubblesGrowthSpeed, Double bubblesStrength, Double physicsInitialSpeed, Double physicsInitialDirection, Double physicsWindSpeed, Double physicsWindDirection, Double physicsTurbulence, Double physicsWobbleAmount, Double physicsRepulsion, Double physicsPopVelocity, Double physicsViscosity, Double physicsStickiness, Double zoom, Double universeSize, Long renderingBlendMode, Long renderingBubbleTexture, Integer renderingBubbleTextureLayer, Long renderingBubbleOrientation, Integer renderingEnvironmentMap, Double renderingReflectionStrength, Double renderingReflectionConvergence, Integer flowMapFlowMap, Double flowMapFlowMapSteepness, Long flowMapFlowMapFits, Long flowMapSimulationQuality, Double randomSeed) throws ApiException {
        return createFoam(CreateFoamOptions.builder().view(view).producerProducerPoint(producerProducerPoint).producerProducerXSize(producerProducerXSize).producerProducerYSize(producerProducerYSize).producerProducerOrientation(producerProducerOrientation).producerZoomProducerPoint(producerZoomProducerPoint).producerProductionRate(producerProductionRate).bubblesSize(bubblesSize).bubblesSizeVariance(bubblesSizeVariance).bubblesLifespan(bubblesLifespan).bubblesGrowthSpeed(bubblesGrowthSpeed).bubblesStrength(bubblesStrength).physicsInitialSpeed(physicsInitialSpeed).physicsInitialDirection(physicsInitialDirection).physicsWindSpeed(physicsWindSpeed).physicsWindDirection(physicsWindDirection).physicsTurbulence(physicsTurbulence).physicsWobbleAmount(physicsWobbleAmount).physicsRepulsion(physicsRepulsion).physicsPopVelocity(physicsPopVelocity).physicsViscosity(physicsViscosity).physicsStickiness(physicsStickiness).zoom(zoom).universeSize(universeSize).renderingBlendMode(renderingBlendMode).renderingBubbleTexture(renderingBubbleTexture).renderingBubbleTextureLayer(renderingBubbleTextureLayer).renderingBubbleOrientation(renderingBubbleOrientation).renderingEnvironmentMap(renderingEnvironmentMap).renderingReflectionStrength(renderingReflectionStrength).renderingReflectionConvergence(renderingReflectionConvergence).flowMapFlowMap(flowMapFlowMap).flowMapFlowMapSteepness(flowMapFlowMapSteepness).flowMapFlowMapFits(flowMapFlowMapFits).flowMapSimulationQuality(flowMapSimulationQuality).randomSeed(randomSeed).build());
    }

    /**
     * Create a configured `Foam` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Foam` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFoam(CreateFoamOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createFoam(new CreateFoamRequest()
            .bubblesGrowthSpeed(options.bubblesGrowthSpeed)
            .bubblesLifespan(options.bubblesLifespan)
            .bubblesSize(options.bubblesSize)
            .bubblesSizeVariance(options.bubblesSizeVariance)
            .bubblesStrength(options.bubblesStrength)
            .flowMapFlowMap(options.flowMapFlowMap)
            .flowMapFlowMapFits(options.flowMapFlowMapFits)
            .flowMapFlowMapSteepness(options.flowMapFlowMapSteepness)
            .flowMapSimulationQuality(options.flowMapSimulationQuality)
            .physicsInitialDirection(options.physicsInitialDirection)
            .physicsInitialSpeed(options.physicsInitialSpeed)
            .physicsPopVelocity(options.physicsPopVelocity)
            .physicsRepulsion(options.physicsRepulsion)
            .physicsStickiness(options.physicsStickiness)
            .physicsTurbulence(options.physicsTurbulence)
            .physicsViscosity(options.physicsViscosity)
            .physicsWindDirection(options.physicsWindDirection)
            .physicsWindSpeed(options.physicsWindSpeed)
            .physicsWobbleAmount(options.physicsWobbleAmount)
            .producerProducerOrientation(options.producerProducerOrientation)
            .producerProducerPoint(options.producerProducerPoint)
            .producerProducerXSize(options.producerProducerXSize)
            .producerProducerYSize(options.producerProducerYSize)
            .producerProductionRate(options.producerProductionRate)
            .producerZoomProducerPoint(options.producerZoomProducerPoint)
            .randomSeed(options.randomSeed)
            .renderingBlendMode(options.renderingBlendMode)
            .renderingBubbleOrientation(options.renderingBubbleOrientation)
            .renderingBubbleTexture(options.renderingBubbleTexture)
            .renderingBubbleTextureLayer(options.renderingBubbleTextureLayer)
            .renderingEnvironmentMap(options.renderingEnvironmentMap)
            .renderingReflectionConvergence(options.renderingReflectionConvergence)
            .renderingReflectionStrength(options.renderingReflectionStrength)
            .universeSize(options.universeSize)
            .view(options.view)
            .zoom(options.zoom));
    }

    /**
     * Create a configured `Liquid Particles` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param radiusX Radius X [range 0..2000].
     * @param radiusY Radius Y [range 0..2000].
     * @param producer Producer.
     * @param direction Direction.
     * @param velocity Velocity [range -20..20].
     * @param birthRate Birth Rate [range 0..20].
     * @param longevity Longevity (sec) [range 0..100].
     * @param gravity Gravity [range -20..20].
     * @param resistance Resistance [range 0..20].
     * @param extra Extra [range 0..10].
     * @param animation Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
     * @param blobInfluence Blob Influence [range 0..400].
     * @param influenceMap Influence Map (0: Constant Blobs, 1: Blob In, 2: Blob Out, 3: Blob In & Out).
     * @param blobBirthSize Blob Birth Size [range 0..10].
     * @param blobDeathSize Blob Death Size [range 0..10].
     * @param lightUsing Using (0: Effect Light, 1: Comp Lights).
     * @param lightLightIntensity Light Intensity [range 0..400].
     * @param lightLightColor Light Color.
     * @param lightLightType Light Type (0: Distant Light, 1: Point Light).
     * @param lightLightHeight Light Height [range -100..100].
     * @param lightLightPosition Light Position.
     * @param lightLightDirection Light Direction.
     * @param shadingAmbient Ambient [range -200..200].
     * @param shadingDiffuse Diffuse [range 0..200].
     * @param shadingSpecular Specular [range 0..200].
     * @param shadingRoughness Roughness [range 0.001..1].
     * @param shadingMetal Metal [range 0..100].
     * @param shadingMaterialOpacity Material Opacity [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLiquidParticles(Double radiusX, Double radiusY, Vector2 producer, Double direction, Double velocity, Double birthRate, Double longevity, Double gravity, Double resistance, Double extra, Long animation, Double blobInfluence, Long influenceMap, Double blobBirthSize, Double blobDeathSize, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular, Double shadingRoughness, Double shadingMetal, Double shadingMaterialOpacity) throws ApiException {
        return createLiquidParticles(CreateLiquidParticlesOptions.builder().radiusX(radiusX).radiusY(radiusY).producer(producer).direction(direction).velocity(velocity).birthRate(birthRate).longevity(longevity).gravity(gravity).resistance(resistance).extra(extra).animation(animation).blobInfluence(blobInfluence).influenceMap(influenceMap).blobBirthSize(blobBirthSize).blobDeathSize(blobDeathSize).lightUsing(lightUsing).lightLightIntensity(lightLightIntensity).lightLightColor(lightLightColor).lightLightType(lightLightType).lightLightHeight(lightLightHeight).lightLightPosition(lightLightPosition).lightLightDirection(lightLightDirection).shadingAmbient(shadingAmbient).shadingDiffuse(shadingDiffuse).shadingSpecular(shadingSpecular).shadingRoughness(shadingRoughness).shadingMetal(shadingMetal).shadingMaterialOpacity(shadingMaterialOpacity).build());
    }

    /**
     * Create a configured `Liquid Particles` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Liquid Particles` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLiquidParticles(CreateLiquidParticlesOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createLiquidParticles(new CreateLiquidParticlesRequest()
            .animation(options.animation)
            .birthRate(options.birthRate)
            .blobBirthSize(options.blobBirthSize)
            .blobDeathSize(options.blobDeathSize)
            .blobInfluence(options.blobInfluence)
            .direction(options.direction)
            .extra(options.extra)
            .gravity(options.gravity)
            .influenceMap(options.influenceMap)
            .lightLightColor(options.lightLightColor)
            .lightLightDirection(options.lightLightDirection)
            .lightLightHeight(options.lightLightHeight)
            .lightLightIntensity(options.lightLightIntensity)
            .lightLightPosition(options.lightLightPosition)
            .lightLightType(options.lightLightType)
            .lightUsing(options.lightUsing)
            .longevity(options.longevity)
            .producer(options.producer)
            .radiusX(options.radiusX)
            .radiusY(options.radiusY)
            .resistance(options.resistance)
            .shadingAmbient(options.shadingAmbient)
            .shadingDiffuse(options.shadingDiffuse)
            .shadingMaterialOpacity(options.shadingMaterialOpacity)
            .shadingMetal(options.shadingMetal)
            .shadingRoughness(options.shadingRoughness)
            .shadingSpecular(options.shadingSpecular)
            .velocity(options.velocity));
    }

    /**
     * Create a configured `Particle Emitter 2D` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param birthRate Birth Rate [range 0..100].
     * @param longevity Longevity (sec) [range 0..100].
     * @param producerPosition Position.
     * @param producerRadiusX Radius X [range 0..2000].
     * @param producerRadiusY Radius Y [range 0..2000].
     * @param physicsAnimation Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
     * @param physicsVelocity Velocity [range -20..20].
     * @param physicsInheritVelocity Inherit Velocity % [range -100..100].
     * @param physicsGravity Gravity [range -20..20].
     * @param physicsResistance Resistance [range 0..20].
     * @param physicsDirection Direction.
     * @param physicsExtra Extra [range 0..10].
     * @param particleParticleType Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).
     * @param particleBirthSize Birth Size [range 0..20].
     * @param particleDeathSize Death Size [range 0..20].
     * @param particleSizeVariation Size Variation [range 0..100].
     * @param particleOpacityMap Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).
     * @param particleMaxOpacity Max Opacity [range 0..100].
     * @param particleSourceAlphaInheritance Source Alpha Inheritance.
     * @param particleColorMap Color Map (0: Birth to Death, 1: Origin to Death, 2: Origin Constant).
     * @param particleBirthColor Birth Color.
     * @param particleDeathColor Death Color.
     * @param particleTransferMode Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).
     * @param randomSeed Random Seed [range 0..10000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createParticleEmitter2D(Double birthRate, Double longevity, Vector2 producerPosition, Double producerRadiusX, Double producerRadiusY, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsDirection, Double physicsExtra, Long particleParticleType, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Long particleOpacityMap, Double particleMaxOpacity, Boolean particleSourceAlphaInheritance, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Long particleTransferMode, Double randomSeed) throws ApiException {
        return createParticleEmitter2D(CreateParticleEmitter2DOptions.builder().birthRate(birthRate).longevity(longevity).producerPosition(producerPosition).producerRadiusX(producerRadiusX).producerRadiusY(producerRadiusY).physicsAnimation(physicsAnimation).physicsVelocity(physicsVelocity).physicsInheritVelocity(physicsInheritVelocity).physicsGravity(physicsGravity).physicsResistance(physicsResistance).physicsDirection(physicsDirection).physicsExtra(physicsExtra).particleParticleType(particleParticleType).particleBirthSize(particleBirthSize).particleDeathSize(particleDeathSize).particleSizeVariation(particleSizeVariation).particleOpacityMap(particleOpacityMap).particleMaxOpacity(particleMaxOpacity).particleSourceAlphaInheritance(particleSourceAlphaInheritance).particleColorMap(particleColorMap).particleBirthColor(particleBirthColor).particleDeathColor(particleDeathColor).particleTransferMode(particleTransferMode).randomSeed(randomSeed).build());
    }

    /**
     * Create a configured `Particle Emitter 2D` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Particle Emitter 2D` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createParticleEmitter2D(CreateParticleEmitter2DOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createParticleEmitter2D(new CreateParticleEmitter2DRequest()
            .birthRate(options.birthRate)
            .longevity(options.longevity)
            .particleBirthColor(options.particleBirthColor)
            .particleBirthSize(options.particleBirthSize)
            .particleColorMap(options.particleColorMap)
            .particleDeathColor(options.particleDeathColor)
            .particleDeathSize(options.particleDeathSize)
            .particleMaxOpacity(options.particleMaxOpacity)
            .particleOpacityMap(options.particleOpacityMap)
            .particleParticleType(options.particleParticleType)
            .particleSizeVariation(options.particleSizeVariation)
            .particleSourceAlphaInheritance(options.particleSourceAlphaInheritance)
            .particleTransferMode(options.particleTransferMode)
            .physicsAnimation(options.physicsAnimation)
            .physicsDirection(options.physicsDirection)
            .physicsExtra(options.physicsExtra)
            .physicsGravity(options.physicsGravity)
            .physicsInheritVelocity(options.physicsInheritVelocity)
            .physicsResistance(options.physicsResistance)
            .physicsVelocity(options.physicsVelocity)
            .producerPosition(options.producerPosition)
            .producerRadiusX(options.producerRadiusX)
            .producerRadiusY(options.producerRadiusY)
            .randomSeed(options.randomSeed));
    }

    /**
     * Create a configured `Particle Emitter 3D` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param birthRate Birth Rate [range 0..100].
     * @param longevity Longevity (sec) [range 0..100].
     * @param producerProducerX Position X [range -10..10].
     * @param producerProducerY Position Y [range -10..10].
     * @param producerProducerZ Position Z [range -10..10].
     * @param producerRadiusX Radius X [range 0..10].
     * @param producerRadiusY Radius Y [range 0..10].
     * @param producerRadiusZ Radius Z [range 0..10].
     * @param physicsAnimation Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
     * @param physicsVelocity Velocity [range -10..10].
     * @param physicsInheritVelocity Inherit Velocity % [range -100..100].
     * @param physicsGravity Gravity [range -10..10].
     * @param physicsResistance Resistance [range 0..20].
     * @param physicsExtra Extra [range 0..10].
     * @param physicsExtraAngle Extra Angle.
     * @param physicsFloorFloorPosition Floor Position [range -10..10].
     * @param physicsFloorParticleVisibility Particle Visibility (0: All, 1: Above Floor, 2: Below Floor).
     * @param physicsFloorRenderAnimation Render Animation.
     * @param physicsFloorFloorAction Floor Action (0: None, 1: Bounce, 2: Stick).
     * @param physicsFloorBounciness Bounciness [range 0..200].
     * @param physicsFloorRandomBounciness Random Bounciness [range 0..100].
     * @param physicsFloorBounceSpread Bounce Spread [range 0..100].
     * @param physicsDirectionAxisAxisX Axis X [range -1..1].
     * @param physicsDirectionAxisAxisY Axis Y [range -1..1].
     * @param physicsDirectionAxisAxisZ Axis Z [range -1..1].
     * @param physicsGravityVectorGravityX Gravity X [range -1..1].
     * @param physicsGravityVectorGravityY Gravity Y [range -1..1].
     * @param physicsGravityVectorGravityZ Gravity Z [range -1..1].
     * @param particleParticleType Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).
     * @param particleTextureTextureLayer Texture Layer.
     * @param particleTextureScatter Scatter [range 0..100].
     * @param particleTextureTextureTime Texture Time (0: Current, 1: Birth).
     * @param particleTextureAlignToDirection Align To Direction.
     * @param particleRotationSpeed Rotation Speed (°/s) [range -3600..3600].
     * @param particleRotationInitial Initial Rotation.
     * @param particleRotationInitialVariation Random Initial Rotation [range 0..360].
     * @param particleRotationSpeedVariation Random Rotation Speed [range 0..100].
     * @param particleRotationAxis Rotation Axis (0: Z Axis, 1: X Axis, 2: Y Axis, 3: Random Axis).
     * @param particleBirthSize Birth Size [range 0..10].
     * @param particleDeathSize Death Size [range 0..10].
     * @param particleSizeVariation Size Variation [range 0..100].
     * @param particleMaxOpacity Max Opacity [range 0..100].
     * @param particleOpacityMap Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).
     * @param particleColorMap Color Map (0: Birth to Death, 1: Custom).
     * @param particleBirthColor Birth Color.
     * @param particleDeathColor Death Color.
     * @param particleCustomColorMapColorAtBirth Color At Birth.
     * @param particleCustomColorMapColorAt25 Color At 25%.
     * @param particleCustomColorMapColorAt50 Color At 50%.
     * @param particleCustomColorMapColorAt75 Color At 75%.
     * @param particleCustomColorMapColorAtDeath Color At Death.
     * @param particleVolumeShade Volume Shade (approx.) [range 0..100].
     * @param particleTransferMode Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).
     * @param extrasEffectCameraDistance Distance [range 0..100].
     * @param extrasEffectCameraRotationX Rotation X.
     * @param extrasEffectCameraRotationY Rotation Y.
     * @param extrasEffectCameraRotationZ Rotation Z.
     * @param extrasEffectCameraFov FOV [range 1..179].
     * @param extrasDepthCueType Type (0: None, 1: Fade, 2: Fog).
     * @param extrasDepthCueDistance Distance [range 0.01..100].
     * @param extrasDepthCueFogColor Fog Color.
     * @param extrasLightDirectionLightX Light X [range -1..1].
     * @param extrasLightDirectionLightY Light Y [range -1..1].
     * @param extrasLightDirectionLightZ Light Z [range -1..1].
     * @param extrasHoldParticleRelease Hold Particle Release.
     * @param extrasCompositeWithOriginal Composite With Original.
     * @param extrasRandomSeed Random Seed [range 0..10000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createParticleEmitter3D(Double birthRate, Double longevity, Double producerProducerX, Double producerProducerY, Double producerProducerZ, Double producerRadiusX, Double producerRadiusY, Double producerRadiusZ, Long physicsAnimation, Double physicsVelocity, Double physicsInheritVelocity, Double physicsGravity, Double physicsResistance, Double physicsExtra, Double physicsExtraAngle, Double physicsFloorFloorPosition, Long physicsFloorParticleVisibility, Boolean physicsFloorRenderAnimation, Long physicsFloorFloorAction, Double physicsFloorBounciness, Double physicsFloorRandomBounciness, Double physicsFloorBounceSpread, Double physicsDirectionAxisAxisX, Double physicsDirectionAxisAxisY, Double physicsDirectionAxisAxisZ, Double physicsGravityVectorGravityX, Double physicsGravityVectorGravityY, Double physicsGravityVectorGravityZ, Long particleParticleType, Integer particleTextureTextureLayer, Double particleTextureScatter, Long particleTextureTextureTime, Boolean particleTextureAlignToDirection, Double particleRotationSpeed, Double particleRotationInitial, Double particleRotationInitialVariation, Double particleRotationSpeedVariation, Long particleRotationAxis, Double particleBirthSize, Double particleDeathSize, Double particleSizeVariation, Double particleMaxOpacity, Long particleOpacityMap, Long particleColorMap, Color4 particleBirthColor, Color4 particleDeathColor, Color4 particleCustomColorMapColorAtBirth, Color4 particleCustomColorMapColorAt25, Color4 particleCustomColorMapColorAt50, Color4 particleCustomColorMapColorAt75, Color4 particleCustomColorMapColorAtDeath, Double particleVolumeShade, Long particleTransferMode, Double extrasEffectCameraDistance, Double extrasEffectCameraRotationX, Double extrasEffectCameraRotationY, Double extrasEffectCameraRotationZ, Double extrasEffectCameraFov, Long extrasDepthCueType, Double extrasDepthCueDistance, Color4 extrasDepthCueFogColor, Double extrasLightDirectionLightX, Double extrasLightDirectionLightY, Double extrasLightDirectionLightZ, Boolean extrasHoldParticleRelease, Boolean extrasCompositeWithOriginal, Double extrasRandomSeed) throws ApiException {
        return createParticleEmitter3D(CreateParticleEmitter3DOptions.builder().birthRate(birthRate).longevity(longevity).producerProducerX(producerProducerX).producerProducerY(producerProducerY).producerProducerZ(producerProducerZ).producerRadiusX(producerRadiusX).producerRadiusY(producerRadiusY).producerRadiusZ(producerRadiusZ).physicsAnimation(physicsAnimation).physicsVelocity(physicsVelocity).physicsInheritVelocity(physicsInheritVelocity).physicsGravity(physicsGravity).physicsResistance(physicsResistance).physicsExtra(physicsExtra).physicsExtraAngle(physicsExtraAngle).physicsFloorFloorPosition(physicsFloorFloorPosition).physicsFloorParticleVisibility(physicsFloorParticleVisibility).physicsFloorRenderAnimation(physicsFloorRenderAnimation).physicsFloorFloorAction(physicsFloorFloorAction).physicsFloorBounciness(physicsFloorBounciness).physicsFloorRandomBounciness(physicsFloorRandomBounciness).physicsFloorBounceSpread(physicsFloorBounceSpread).physicsDirectionAxisAxisX(physicsDirectionAxisAxisX).physicsDirectionAxisAxisY(physicsDirectionAxisAxisY).physicsDirectionAxisAxisZ(physicsDirectionAxisAxisZ).physicsGravityVectorGravityX(physicsGravityVectorGravityX).physicsGravityVectorGravityY(physicsGravityVectorGravityY).physicsGravityVectorGravityZ(physicsGravityVectorGravityZ).particleParticleType(particleParticleType).particleTextureTextureLayer(particleTextureTextureLayer).particleTextureScatter(particleTextureScatter).particleTextureTextureTime(particleTextureTextureTime).particleTextureAlignToDirection(particleTextureAlignToDirection).particleRotationSpeed(particleRotationSpeed).particleRotationInitial(particleRotationInitial).particleRotationInitialVariation(particleRotationInitialVariation).particleRotationSpeedVariation(particleRotationSpeedVariation).particleRotationAxis(particleRotationAxis).particleBirthSize(particleBirthSize).particleDeathSize(particleDeathSize).particleSizeVariation(particleSizeVariation).particleMaxOpacity(particleMaxOpacity).particleOpacityMap(particleOpacityMap).particleColorMap(particleColorMap).particleBirthColor(particleBirthColor).particleDeathColor(particleDeathColor).particleCustomColorMapColorAtBirth(particleCustomColorMapColorAtBirth).particleCustomColorMapColorAt25(particleCustomColorMapColorAt25).particleCustomColorMapColorAt50(particleCustomColorMapColorAt50).particleCustomColorMapColorAt75(particleCustomColorMapColorAt75).particleCustomColorMapColorAtDeath(particleCustomColorMapColorAtDeath).particleVolumeShade(particleVolumeShade).particleTransferMode(particleTransferMode).extrasEffectCameraDistance(extrasEffectCameraDistance).extrasEffectCameraRotationX(extrasEffectCameraRotationX).extrasEffectCameraRotationY(extrasEffectCameraRotationY).extrasEffectCameraRotationZ(extrasEffectCameraRotationZ).extrasEffectCameraFov(extrasEffectCameraFov).extrasDepthCueType(extrasDepthCueType).extrasDepthCueDistance(extrasDepthCueDistance).extrasDepthCueFogColor(extrasDepthCueFogColor).extrasLightDirectionLightX(extrasLightDirectionLightX).extrasLightDirectionLightY(extrasLightDirectionLightY).extrasLightDirectionLightZ(extrasLightDirectionLightZ).extrasHoldParticleRelease(extrasHoldParticleRelease).extrasCompositeWithOriginal(extrasCompositeWithOriginal).extrasRandomSeed(extrasRandomSeed).build());
    }

    /**
     * Create a configured `Particle Emitter 3D` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Particle Emitter 3D` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createParticleEmitter3D(CreateParticleEmitter3DOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createParticleEmitter3D(new CreateParticleEmitter3DRequest()
            .birthRate(options.birthRate)
            .extrasCompositeWithOriginal(options.extrasCompositeWithOriginal)
            .extrasDepthCueDistance(options.extrasDepthCueDistance)
            .extrasDepthCueFogColor(options.extrasDepthCueFogColor)
            .extrasDepthCueType(options.extrasDepthCueType)
            .extrasEffectCameraDistance(options.extrasEffectCameraDistance)
            .extrasEffectCameraFov(options.extrasEffectCameraFov)
            .extrasEffectCameraRotationX(options.extrasEffectCameraRotationX)
            .extrasEffectCameraRotationY(options.extrasEffectCameraRotationY)
            .extrasEffectCameraRotationZ(options.extrasEffectCameraRotationZ)
            .extrasHoldParticleRelease(options.extrasHoldParticleRelease)
            .extrasLightDirectionLightX(options.extrasLightDirectionLightX)
            .extrasLightDirectionLightY(options.extrasLightDirectionLightY)
            .extrasLightDirectionLightZ(options.extrasLightDirectionLightZ)
            .extrasRandomSeed(options.extrasRandomSeed)
            .longevity(options.longevity)
            .particleBirthColor(options.particleBirthColor)
            .particleBirthSize(options.particleBirthSize)
            .particleColorMap(options.particleColorMap)
            .particleCustomColorMapColorAt25(options.particleCustomColorMapColorAt25)
            .particleCustomColorMapColorAt50(options.particleCustomColorMapColorAt50)
            .particleCustomColorMapColorAt75(options.particleCustomColorMapColorAt75)
            .particleCustomColorMapColorAtBirth(options.particleCustomColorMapColorAtBirth)
            .particleCustomColorMapColorAtDeath(options.particleCustomColorMapColorAtDeath)
            .particleDeathColor(options.particleDeathColor)
            .particleDeathSize(options.particleDeathSize)
            .particleMaxOpacity(options.particleMaxOpacity)
            .particleOpacityMap(options.particleOpacityMap)
            .particleParticleType(options.particleParticleType)
            .particleRotationAxis(options.particleRotationAxis)
            .particleRotationInitial(options.particleRotationInitial)
            .particleRotationInitialVariation(options.particleRotationInitialVariation)
            .particleRotationSpeed(options.particleRotationSpeed)
            .particleRotationSpeedVariation(options.particleRotationSpeedVariation)
            .particleSizeVariation(options.particleSizeVariation)
            .particleTextureAlignToDirection(options.particleTextureAlignToDirection)
            .particleTextureScatter(options.particleTextureScatter)
            .particleTextureTextureLayer(options.particleTextureTextureLayer)
            .particleTextureTextureTime(options.particleTextureTextureTime)
            .particleTransferMode(options.particleTransferMode)
            .particleVolumeShade(options.particleVolumeShade)
            .physicsAnimation(options.physicsAnimation)
            .physicsDirectionAxisAxisX(options.physicsDirectionAxisAxisX)
            .physicsDirectionAxisAxisY(options.physicsDirectionAxisAxisY)
            .physicsDirectionAxisAxisZ(options.physicsDirectionAxisAxisZ)
            .physicsExtra(options.physicsExtra)
            .physicsExtraAngle(options.physicsExtraAngle)
            .physicsFloorBounceSpread(options.physicsFloorBounceSpread)
            .physicsFloorBounciness(options.physicsFloorBounciness)
            .physicsFloorFloorAction(options.physicsFloorFloorAction)
            .physicsFloorFloorPosition(options.physicsFloorFloorPosition)
            .physicsFloorParticleVisibility(options.physicsFloorParticleVisibility)
            .physicsFloorRandomBounciness(options.physicsFloorRandomBounciness)
            .physicsFloorRenderAnimation(options.physicsFloorRenderAnimation)
            .physicsGravity(options.physicsGravity)
            .physicsGravityVectorGravityX(options.physicsGravityVectorGravityX)
            .physicsGravityVectorGravityY(options.physicsGravityVectorGravityY)
            .physicsGravityVectorGravityZ(options.physicsGravityVectorGravityZ)
            .physicsInheritVelocity(options.physicsInheritVelocity)
            .physicsResistance(options.physicsResistance)
            .physicsVelocity(options.physicsVelocity)
            .producerProducerX(options.producerProducerX)
            .producerProducerY(options.producerProducerY)
            .producerProducerZ(options.producerProducerZ)
            .producerRadiusX(options.producerRadiusX)
            .producerRadiusY(options.producerRadiusY)
            .producerRadiusZ(options.producerRadiusZ));
    }

    /**
     * Create a configured `Particle Playground` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param optionsCannonText Cannon Text.
     * @param optionsGridText Grid Text.
     * @param optionsAutoOrientRotation Auto-Orient Rotation.
     * @param cannonCannonPosition Position.
     * @param cannonBarrelRadius Barrel Radius [range -1000..1000].
     * @param cannonParticlesPerSecond Particles Per Second [range 0..5000].
     * @param cannonBarrelAngle Direction.
     * @param cannonDirectionRandomSpread Direction Random Spread [range 0..3600].
     * @param cannonVelocity Velocity [range 0..10000].
     * @param cannonVelocityRandomSpread Velocity Random Spread [range 0..5000].
     * @param cannonCannonColor Color.
     * @param cannonCannonParticleRadius Particle Radius [range 0..500].
     * @param gridGridPosition Position.
     * @param gridGridWidth Width [range 0..20000].
     * @param gridGridHeight Height [range 0..20000].
     * @param gridParticlesAcross Particles Across [range 0..1000].
     * @param gridParticlesDown Particles Down [range 0..1000].
     * @param gridGridColor Color.
     * @param gridGridParticleRadius Particle Radius [range 0..500].
     * @param layerExploderExplodeLayer Explode Layer.
     * @param layerExploderRadiusOfNewParticles Radius of New Particles [range 0..500].
     * @param layerExploderVelocityDispersion Velocity Dispersion [range 0..5000].
     * @param particleExploderRadiusOfNewParticles Radius of New Particles [range 0..500].
     * @param particleExploderVelocityDispersion Velocity Dispersion [range 0..5000].
     * @param particleExploderAffectsParticlesFrom Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     * @param particleExploderAffectsSelectionMap Selection Map.
     * @param particleExploderAffectsCharacters Characters.
     * @param particleExploderAffectsOlderYoungerThan Older/Younger than [range -1000..1000].
     * @param particleExploderAffectsAgeFeather Age Feather [range 0..1000].
     * @param layerMapLayerMapLayer Use Layer.
     * @param layerMapTimeOffsetType Time Offset Type (0: Relative, 1: Absolute, 2: Relative Random, 3: Absolute Random).
     * @param layerMapTimeOffset Time Offset [range -1000..1000].
     * @param layerMapAffectsParticlesFrom Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     * @param layerMapAffectsSelectionMap Selection Map.
     * @param layerMapAffectsCharacters Characters.
     * @param layerMapAffectsOlderYoungerThan Older/Younger than [range -1000..1000].
     * @param layerMapAffectsAgeFeather Age Feather [range 0..1000].
     * @param gravityGravityForce Force [range 0..10000].
     * @param gravityGravityForceRandomSpread Force Random Spread [range 0..1000].
     * @param gravityGravityDirection Direction.
     * @param gravityAffectsParticlesFrom Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     * @param gravityAffectsSelectionMap Selection Map.
     * @param gravityAffectsCharacters Characters.
     * @param gravityAffectsOlderYoungerThan Older/Younger than [range -1000..1000].
     * @param gravityAffectsAgeFeather Age Feather [range 0..1000].
     * @param repelRepelForce Force [range -100..100].
     * @param repelRepelForceRadius Force Radius [range 0..1000].
     * @param repelRepellerParticlesFrom Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     * @param repelRepellerSelectionMap Selection Map.
     * @param repelRepellerCharacters Characters.
     * @param repelRepellerOlderYoungerThan Older/Younger than [range -1000..1000].
     * @param repelRepellerAgeFeather Age Feather [range 0..1000].
     * @param repelAffectsParticlesFrom Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     * @param repelAffectsSelectionMap Selection Map.
     * @param repelAffectsCharacters Characters.
     * @param repelAffectsOlderYoungerThan Older/Younger than [range -1000..1000].
     * @param repelAffectsAgeFeather Age Feather [range 0..1000].
     * @param wallWallBoundary Boundary.
     * @param wallAffectsParticlesFrom Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     * @param wallAffectsSelectionMap Selection Map.
     * @param wallAffectsCharacters Characters.
     * @param wallAffectsOlderYoungerThan Older/Younger than [range -1000..1000].
     * @param wallAffectsAgeFeather Age Feather [range 0..1000].
     * @param persistentPropertyMapperUseLayerAsMap Use Layer As Map.
     * @param persistentPropertyMapperMapRedTo Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
     * @param persistentPropertyMapperRedMin Min [range -10000..10000].
     * @param persistentPropertyMapperRedMax Max [range -10000..10000].
     * @param persistentPropertyMapperMapGreenTo Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
     * @param persistentPropertyMapperGreenMin Min [range -10000..10000].
     * @param persistentPropertyMapperGreenMax Max [range -10000..10000].
     * @param persistentPropertyMapperMapBlueTo Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
     * @param persistentPropertyMapperBlueMin Min [range -10000..10000].
     * @param persistentPropertyMapperBlueMax Max [range -10000..10000].
     * @param persistentPropertyMapperAffectsParticlesFrom Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     * @param persistentPropertyMapperAffectsSelectionMap Selection Map.
     * @param persistentPropertyMapperAffectsCharacters Characters.
     * @param persistentPropertyMapperAffectsOlderYoungerThan Older/Younger than [range -1000..1000].
     * @param persistentPropertyMapperAffectsAgeFeather Age Feather [range 0..1000].
     * @param ephemeralPropertyMapperUseLayerAsMap Use Layer As Map.
     * @param ephemeralPropertyMapperMapRedTo Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
     * @param ephemeralPropertyMapperRedOperator Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
     * @param ephemeralPropertyMapperRedMin Min [range -10000..10000].
     * @param ephemeralPropertyMapperRedMax Max [range -10000..10000].
     * @param ephemeralPropertyMapperMapGreenTo Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
     * @param ephemeralPropertyMapperGreenOperator Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
     * @param ephemeralPropertyMapperGreenMin Min [range -10000..10000].
     * @param ephemeralPropertyMapperGreenMax Max [range -10000..10000].
     * @param ephemeralPropertyMapperMapBlueTo Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
     * @param ephemeralPropertyMapperBlueOperator Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
     * @param ephemeralPropertyMapperBlueMin Min [range -10000..10000].
     * @param ephemeralPropertyMapperBlueMax Max [range -10000..10000].
     * @param ephemeralPropertyMapperAffectsParticlesFrom Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
     * @param ephemeralPropertyMapperAffectsSelectionMap Selection Map.
     * @param ephemeralPropertyMapperAffectsCharacters Characters.
     * @param ephemeralPropertyMapperAffectsOlderYoungerThan Older/Younger than [range -1000..1000].
     * @param ephemeralPropertyMapperAffectsAgeFeather Age Feather [range 0..1000].
     * @param randomSeed Random Seed [range 0..10000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createParticlePlayground(String optionsCannonText, String optionsGridText, Boolean optionsAutoOrientRotation, Vector2 cannonCannonPosition, Double cannonBarrelRadius, Double cannonParticlesPerSecond, Double cannonBarrelAngle, Double cannonDirectionRandomSpread, Double cannonVelocity, Double cannonVelocityRandomSpread, Color4 cannonCannonColor, Double cannonCannonParticleRadius, Vector2 gridGridPosition, Double gridGridWidth, Double gridGridHeight, Double gridParticlesAcross, Double gridParticlesDown, Color4 gridGridColor, Double gridGridParticleRadius, Integer layerExploderExplodeLayer, Double layerExploderRadiusOfNewParticles, Double layerExploderVelocityDispersion, Double particleExploderRadiusOfNewParticles, Double particleExploderVelocityDispersion, Long particleExploderAffectsParticlesFrom, Integer particleExploderAffectsSelectionMap, String particleExploderAffectsCharacters, Double particleExploderAffectsOlderYoungerThan, Double particleExploderAffectsAgeFeather, Integer layerMapLayerMapLayer, Long layerMapTimeOffsetType, Double layerMapTimeOffset, Long layerMapAffectsParticlesFrom, Integer layerMapAffectsSelectionMap, String layerMapAffectsCharacters, Double layerMapAffectsOlderYoungerThan, Double layerMapAffectsAgeFeather, Double gravityGravityForce, Double gravityGravityForceRandomSpread, Double gravityGravityDirection, Long gravityAffectsParticlesFrom, Integer gravityAffectsSelectionMap, String gravityAffectsCharacters, Double gravityAffectsOlderYoungerThan, Double gravityAffectsAgeFeather, Double repelRepelForce, Double repelRepelForceRadius, Long repelRepellerParticlesFrom, Integer repelRepellerSelectionMap, String repelRepellerCharacters, Double repelRepellerOlderYoungerThan, Double repelRepellerAgeFeather, Long repelAffectsParticlesFrom, Integer repelAffectsSelectionMap, String repelAffectsCharacters, Double repelAffectsOlderYoungerThan, Double repelAffectsAgeFeather, Double wallWallBoundary, Long wallAffectsParticlesFrom, Integer wallAffectsSelectionMap, String wallAffectsCharacters, Double wallAffectsOlderYoungerThan, Double wallAffectsAgeFeather, Integer persistentPropertyMapperUseLayerAsMap, Long persistentPropertyMapperMapRedTo, Double persistentPropertyMapperRedMin, Double persistentPropertyMapperRedMax, Long persistentPropertyMapperMapGreenTo, Double persistentPropertyMapperGreenMin, Double persistentPropertyMapperGreenMax, Long persistentPropertyMapperMapBlueTo, Double persistentPropertyMapperBlueMin, Double persistentPropertyMapperBlueMax, Long persistentPropertyMapperAffectsParticlesFrom, Integer persistentPropertyMapperAffectsSelectionMap, String persistentPropertyMapperAffectsCharacters, Double persistentPropertyMapperAffectsOlderYoungerThan, Double persistentPropertyMapperAffectsAgeFeather, Integer ephemeralPropertyMapperUseLayerAsMap, Long ephemeralPropertyMapperMapRedTo, Long ephemeralPropertyMapperRedOperator, Double ephemeralPropertyMapperRedMin, Double ephemeralPropertyMapperRedMax, Long ephemeralPropertyMapperMapGreenTo, Long ephemeralPropertyMapperGreenOperator, Double ephemeralPropertyMapperGreenMin, Double ephemeralPropertyMapperGreenMax, Long ephemeralPropertyMapperMapBlueTo, Long ephemeralPropertyMapperBlueOperator, Double ephemeralPropertyMapperBlueMin, Double ephemeralPropertyMapperBlueMax, Long ephemeralPropertyMapperAffectsParticlesFrom, Integer ephemeralPropertyMapperAffectsSelectionMap, String ephemeralPropertyMapperAffectsCharacters, Double ephemeralPropertyMapperAffectsOlderYoungerThan, Double ephemeralPropertyMapperAffectsAgeFeather, Double randomSeed) throws ApiException {
        return createParticlePlayground(CreateParticlePlaygroundOptions.builder().optionsCannonText(optionsCannonText).optionsGridText(optionsGridText).optionsAutoOrientRotation(optionsAutoOrientRotation).cannonCannonPosition(cannonCannonPosition).cannonBarrelRadius(cannonBarrelRadius).cannonParticlesPerSecond(cannonParticlesPerSecond).cannonBarrelAngle(cannonBarrelAngle).cannonDirectionRandomSpread(cannonDirectionRandomSpread).cannonVelocity(cannonVelocity).cannonVelocityRandomSpread(cannonVelocityRandomSpread).cannonCannonColor(cannonCannonColor).cannonCannonParticleRadius(cannonCannonParticleRadius).gridGridPosition(gridGridPosition).gridGridWidth(gridGridWidth).gridGridHeight(gridGridHeight).gridParticlesAcross(gridParticlesAcross).gridParticlesDown(gridParticlesDown).gridGridColor(gridGridColor).gridGridParticleRadius(gridGridParticleRadius).layerExploderExplodeLayer(layerExploderExplodeLayer).layerExploderRadiusOfNewParticles(layerExploderRadiusOfNewParticles).layerExploderVelocityDispersion(layerExploderVelocityDispersion).particleExploderRadiusOfNewParticles(particleExploderRadiusOfNewParticles).particleExploderVelocityDispersion(particleExploderVelocityDispersion).particleExploderAffectsParticlesFrom(particleExploderAffectsParticlesFrom).particleExploderAffectsSelectionMap(particleExploderAffectsSelectionMap).particleExploderAffectsCharacters(particleExploderAffectsCharacters).particleExploderAffectsOlderYoungerThan(particleExploderAffectsOlderYoungerThan).particleExploderAffectsAgeFeather(particleExploderAffectsAgeFeather).layerMapLayerMapLayer(layerMapLayerMapLayer).layerMapTimeOffsetType(layerMapTimeOffsetType).layerMapTimeOffset(layerMapTimeOffset).layerMapAffectsParticlesFrom(layerMapAffectsParticlesFrom).layerMapAffectsSelectionMap(layerMapAffectsSelectionMap).layerMapAffectsCharacters(layerMapAffectsCharacters).layerMapAffectsOlderYoungerThan(layerMapAffectsOlderYoungerThan).layerMapAffectsAgeFeather(layerMapAffectsAgeFeather).gravityGravityForce(gravityGravityForce).gravityGravityForceRandomSpread(gravityGravityForceRandomSpread).gravityGravityDirection(gravityGravityDirection).gravityAffectsParticlesFrom(gravityAffectsParticlesFrom).gravityAffectsSelectionMap(gravityAffectsSelectionMap).gravityAffectsCharacters(gravityAffectsCharacters).gravityAffectsOlderYoungerThan(gravityAffectsOlderYoungerThan).gravityAffectsAgeFeather(gravityAffectsAgeFeather).repelRepelForce(repelRepelForce).repelRepelForceRadius(repelRepelForceRadius).repelRepellerParticlesFrom(repelRepellerParticlesFrom).repelRepellerSelectionMap(repelRepellerSelectionMap).repelRepellerCharacters(repelRepellerCharacters).repelRepellerOlderYoungerThan(repelRepellerOlderYoungerThan).repelRepellerAgeFeather(repelRepellerAgeFeather).repelAffectsParticlesFrom(repelAffectsParticlesFrom).repelAffectsSelectionMap(repelAffectsSelectionMap).repelAffectsCharacters(repelAffectsCharacters).repelAffectsOlderYoungerThan(repelAffectsOlderYoungerThan).repelAffectsAgeFeather(repelAffectsAgeFeather).wallWallBoundary(wallWallBoundary).wallAffectsParticlesFrom(wallAffectsParticlesFrom).wallAffectsSelectionMap(wallAffectsSelectionMap).wallAffectsCharacters(wallAffectsCharacters).wallAffectsOlderYoungerThan(wallAffectsOlderYoungerThan).wallAffectsAgeFeather(wallAffectsAgeFeather).persistentPropertyMapperUseLayerAsMap(persistentPropertyMapperUseLayerAsMap).persistentPropertyMapperMapRedTo(persistentPropertyMapperMapRedTo).persistentPropertyMapperRedMin(persistentPropertyMapperRedMin).persistentPropertyMapperRedMax(persistentPropertyMapperRedMax).persistentPropertyMapperMapGreenTo(persistentPropertyMapperMapGreenTo).persistentPropertyMapperGreenMin(persistentPropertyMapperGreenMin).persistentPropertyMapperGreenMax(persistentPropertyMapperGreenMax).persistentPropertyMapperMapBlueTo(persistentPropertyMapperMapBlueTo).persistentPropertyMapperBlueMin(persistentPropertyMapperBlueMin).persistentPropertyMapperBlueMax(persistentPropertyMapperBlueMax).persistentPropertyMapperAffectsParticlesFrom(persistentPropertyMapperAffectsParticlesFrom).persistentPropertyMapperAffectsSelectionMap(persistentPropertyMapperAffectsSelectionMap).persistentPropertyMapperAffectsCharacters(persistentPropertyMapperAffectsCharacters).persistentPropertyMapperAffectsOlderYoungerThan(persistentPropertyMapperAffectsOlderYoungerThan).persistentPropertyMapperAffectsAgeFeather(persistentPropertyMapperAffectsAgeFeather).ephemeralPropertyMapperUseLayerAsMap(ephemeralPropertyMapperUseLayerAsMap).ephemeralPropertyMapperMapRedTo(ephemeralPropertyMapperMapRedTo).ephemeralPropertyMapperRedOperator(ephemeralPropertyMapperRedOperator).ephemeralPropertyMapperRedMin(ephemeralPropertyMapperRedMin).ephemeralPropertyMapperRedMax(ephemeralPropertyMapperRedMax).ephemeralPropertyMapperMapGreenTo(ephemeralPropertyMapperMapGreenTo).ephemeralPropertyMapperGreenOperator(ephemeralPropertyMapperGreenOperator).ephemeralPropertyMapperGreenMin(ephemeralPropertyMapperGreenMin).ephemeralPropertyMapperGreenMax(ephemeralPropertyMapperGreenMax).ephemeralPropertyMapperMapBlueTo(ephemeralPropertyMapperMapBlueTo).ephemeralPropertyMapperBlueOperator(ephemeralPropertyMapperBlueOperator).ephemeralPropertyMapperBlueMin(ephemeralPropertyMapperBlueMin).ephemeralPropertyMapperBlueMax(ephemeralPropertyMapperBlueMax).ephemeralPropertyMapperAffectsParticlesFrom(ephemeralPropertyMapperAffectsParticlesFrom).ephemeralPropertyMapperAffectsSelectionMap(ephemeralPropertyMapperAffectsSelectionMap).ephemeralPropertyMapperAffectsCharacters(ephemeralPropertyMapperAffectsCharacters).ephemeralPropertyMapperAffectsOlderYoungerThan(ephemeralPropertyMapperAffectsOlderYoungerThan).ephemeralPropertyMapperAffectsAgeFeather(ephemeralPropertyMapperAffectsAgeFeather).randomSeed(randomSeed).build());
    }

    /**
     * Create a configured `Particle Playground` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Particle Playground` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createParticlePlayground(CreateParticlePlaygroundOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createParticlePlayground(new CreateParticlePlaygroundRequest()
            .cannonBarrelAngle(options.cannonBarrelAngle)
            .cannonBarrelRadius(options.cannonBarrelRadius)
            .cannonCannonColor(options.cannonCannonColor)
            .cannonCannonParticleRadius(options.cannonCannonParticleRadius)
            .cannonCannonPosition(options.cannonCannonPosition)
            .cannonDirectionRandomSpread(options.cannonDirectionRandomSpread)
            .cannonParticlesPerSecond(options.cannonParticlesPerSecond)
            .cannonVelocity(options.cannonVelocity)
            .cannonVelocityRandomSpread(options.cannonVelocityRandomSpread)
            .ephemeralPropertyMapperAffectsAgeFeather(options.ephemeralPropertyMapperAffectsAgeFeather)
            .ephemeralPropertyMapperAffectsCharacters(options.ephemeralPropertyMapperAffectsCharacters)
            .ephemeralPropertyMapperAffectsOlderYoungerThan(options.ephemeralPropertyMapperAffectsOlderYoungerThan)
            .ephemeralPropertyMapperAffectsParticlesFrom(options.ephemeralPropertyMapperAffectsParticlesFrom)
            .ephemeralPropertyMapperAffectsSelectionMap(options.ephemeralPropertyMapperAffectsSelectionMap)
            .ephemeralPropertyMapperBlueMax(options.ephemeralPropertyMapperBlueMax)
            .ephemeralPropertyMapperBlueMin(options.ephemeralPropertyMapperBlueMin)
            .ephemeralPropertyMapperBlueOperator(options.ephemeralPropertyMapperBlueOperator)
            .ephemeralPropertyMapperGreenMax(options.ephemeralPropertyMapperGreenMax)
            .ephemeralPropertyMapperGreenMin(options.ephemeralPropertyMapperGreenMin)
            .ephemeralPropertyMapperGreenOperator(options.ephemeralPropertyMapperGreenOperator)
            .ephemeralPropertyMapperMapBlueTo(options.ephemeralPropertyMapperMapBlueTo)
            .ephemeralPropertyMapperMapGreenTo(options.ephemeralPropertyMapperMapGreenTo)
            .ephemeralPropertyMapperMapRedTo(options.ephemeralPropertyMapperMapRedTo)
            .ephemeralPropertyMapperRedMax(options.ephemeralPropertyMapperRedMax)
            .ephemeralPropertyMapperRedMin(options.ephemeralPropertyMapperRedMin)
            .ephemeralPropertyMapperRedOperator(options.ephemeralPropertyMapperRedOperator)
            .ephemeralPropertyMapperUseLayerAsMap(options.ephemeralPropertyMapperUseLayerAsMap)
            .gravityAffectsAgeFeather(options.gravityAffectsAgeFeather)
            .gravityAffectsCharacters(options.gravityAffectsCharacters)
            .gravityAffectsOlderYoungerThan(options.gravityAffectsOlderYoungerThan)
            .gravityAffectsParticlesFrom(options.gravityAffectsParticlesFrom)
            .gravityAffectsSelectionMap(options.gravityAffectsSelectionMap)
            .gravityGravityDirection(options.gravityGravityDirection)
            .gravityGravityForce(options.gravityGravityForce)
            .gravityGravityForceRandomSpread(options.gravityGravityForceRandomSpread)
            .gridGridColor(options.gridGridColor)
            .gridGridHeight(options.gridGridHeight)
            .gridGridParticleRadius(options.gridGridParticleRadius)
            .gridGridPosition(options.gridGridPosition)
            .gridGridWidth(options.gridGridWidth)
            .gridParticlesAcross(options.gridParticlesAcross)
            .gridParticlesDown(options.gridParticlesDown)
            .layerExploderExplodeLayer(options.layerExploderExplodeLayer)
            .layerExploderRadiusOfNewParticles(options.layerExploderRadiusOfNewParticles)
            .layerExploderVelocityDispersion(options.layerExploderVelocityDispersion)
            .layerMapAffectsAgeFeather(options.layerMapAffectsAgeFeather)
            .layerMapAffectsCharacters(options.layerMapAffectsCharacters)
            .layerMapAffectsOlderYoungerThan(options.layerMapAffectsOlderYoungerThan)
            .layerMapAffectsParticlesFrom(options.layerMapAffectsParticlesFrom)
            .layerMapAffectsSelectionMap(options.layerMapAffectsSelectionMap)
            .layerMapLayerMapLayer(options.layerMapLayerMapLayer)
            .layerMapTimeOffset(options.layerMapTimeOffset)
            .layerMapTimeOffsetType(options.layerMapTimeOffsetType)
            .optionsAutoOrientRotation(options.optionsAutoOrientRotation)
            .optionsCannonText(options.optionsCannonText)
            .optionsGridText(options.optionsGridText)
            .particleExploderAffectsAgeFeather(options.particleExploderAffectsAgeFeather)
            .particleExploderAffectsCharacters(options.particleExploderAffectsCharacters)
            .particleExploderAffectsOlderYoungerThan(options.particleExploderAffectsOlderYoungerThan)
            .particleExploderAffectsParticlesFrom(options.particleExploderAffectsParticlesFrom)
            .particleExploderAffectsSelectionMap(options.particleExploderAffectsSelectionMap)
            .particleExploderRadiusOfNewParticles(options.particleExploderRadiusOfNewParticles)
            .particleExploderVelocityDispersion(options.particleExploderVelocityDispersion)
            .persistentPropertyMapperAffectsAgeFeather(options.persistentPropertyMapperAffectsAgeFeather)
            .persistentPropertyMapperAffectsCharacters(options.persistentPropertyMapperAffectsCharacters)
            .persistentPropertyMapperAffectsOlderYoungerThan(options.persistentPropertyMapperAffectsOlderYoungerThan)
            .persistentPropertyMapperAffectsParticlesFrom(options.persistentPropertyMapperAffectsParticlesFrom)
            .persistentPropertyMapperAffectsSelectionMap(options.persistentPropertyMapperAffectsSelectionMap)
            .persistentPropertyMapperBlueMax(options.persistentPropertyMapperBlueMax)
            .persistentPropertyMapperBlueMin(options.persistentPropertyMapperBlueMin)
            .persistentPropertyMapperGreenMax(options.persistentPropertyMapperGreenMax)
            .persistentPropertyMapperGreenMin(options.persistentPropertyMapperGreenMin)
            .persistentPropertyMapperMapBlueTo(options.persistentPropertyMapperMapBlueTo)
            .persistentPropertyMapperMapGreenTo(options.persistentPropertyMapperMapGreenTo)
            .persistentPropertyMapperMapRedTo(options.persistentPropertyMapperMapRedTo)
            .persistentPropertyMapperRedMax(options.persistentPropertyMapperRedMax)
            .persistentPropertyMapperRedMin(options.persistentPropertyMapperRedMin)
            .persistentPropertyMapperUseLayerAsMap(options.persistentPropertyMapperUseLayerAsMap)
            .randomSeed(options.randomSeed)
            .repelAffectsAgeFeather(options.repelAffectsAgeFeather)
            .repelAffectsCharacters(options.repelAffectsCharacters)
            .repelAffectsOlderYoungerThan(options.repelAffectsOlderYoungerThan)
            .repelAffectsParticlesFrom(options.repelAffectsParticlesFrom)
            .repelAffectsSelectionMap(options.repelAffectsSelectionMap)
            .repelRepelForce(options.repelRepelForce)
            .repelRepelForceRadius(options.repelRepelForceRadius)
            .repelRepellerAgeFeather(options.repelRepellerAgeFeather)
            .repelRepellerCharacters(options.repelRepellerCharacters)
            .repelRepellerOlderYoungerThan(options.repelRepellerOlderYoungerThan)
            .repelRepellerParticlesFrom(options.repelRepellerParticlesFrom)
            .repelRepellerSelectionMap(options.repelRepellerSelectionMap)
            .wallAffectsAgeFeather(options.wallAffectsAgeFeather)
            .wallAffectsCharacters(options.wallAffectsCharacters)
            .wallAffectsOlderYoungerThan(options.wallAffectsOlderYoungerThan)
            .wallAffectsParticlesFrom(options.wallAffectsParticlesFrom)
            .wallAffectsSelectionMap(options.wallAffectsSelectionMap)
            .wallWallBoundary(options.wallWallBoundary));
    }

    /**
     * Create a configured `Pixel Scatter` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param scatter Scatter [range 0..1000].
     * @param rightTwist Right Twist.
     * @param leftTwist Left Twist.
     * @param transferMode Transfer Mode (0: Composite, 1: Add).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPixelScatter(Double scatter, Double rightTwist, Double leftTwist, Long transferMode) throws ApiException {
        return createPixelScatter(CreatePixelScatterOptions.builder().scatter(scatter).rightTwist(rightTwist).leftTwist(leftTwist).transferMode(transferMode).build());
    }

    /**
     * Create a configured `Pixel Scatter` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Pixel Scatter` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPixelScatter(CreatePixelScatterOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createPixelScatter(new CreatePixelScatterRequest()
            .leftTwist(options.leftTwist)
            .rightTwist(options.rightTwist)
            .scatter(options.scatter)
            .transferMode(options.transferMode));
    }

    /**
     * Create a configured `Pixel Shatter` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param force Force [range -1000..1000].
     * @param gravity Gravity [range -20..20].
     * @param spinning Spinning.
     * @param forceCenter Force Center.
     * @param directionRandomness Direction Randomness [range 0..100].
     * @param speedRandomness Speed Randomness [range 0..100].
     * @param gridSpacing Grid Spacing [range 1..500].
     * @param object Object (0: Polygon, 1: Textured Polygon, 2: Square, 3: Textured Square).
     * @param enableDepthSort Enable Depth Sort.
     * @param startTime Start Time (sec) [range -1000..1000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPixelShatter(Double force, Double gravity, Double spinning, Vector2 forceCenter, Double directionRandomness, Double speedRandomness, Double gridSpacing, Long object, Boolean enableDepthSort, Double startTime) throws ApiException {
        return createPixelShatter(CreatePixelShatterOptions.builder().force(force).gravity(gravity).spinning(spinning).forceCenter(forceCenter).directionRandomness(directionRandomness).speedRandomness(speedRandomness).gridSpacing(gridSpacing).object(object).enableDepthSort(enableDepthSort).startTime(startTime).build());
    }

    /**
     * Create a configured `Pixel Shatter` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Pixel Shatter` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPixelShatter(CreatePixelShatterOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createPixelShatter(new CreatePixelShatterRequest()
            .directionRandomness(options.directionRandomness)
            .enableDepthSort(options.enableDepthSort)
            .force(options.force)
            .forceCenter(options.forceCenter)
            .gravity(options.gravity)
            .gridSpacing(options.gridSpacing)
            ._object(options.object)
            .speedRandomness(options.speedRandomness)
            .spinning(options.spinning)
            .startTime(options.startTime));
    }

    /**
     * Create a configured `Rainfall` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param drops Drops [range 0..100000].
     * @param size Size [range 0..50].
     * @param sceneDepth Scene Depth [range 0..20000].
     * @param speed Speed [range 0..20000].
     * @param wind Wind [range -10000..10000].
     * @param windVariation Variation % (Wind) [range 0..100].
     * @param spread Spread [range 0..1000].
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param backgroundReflectionInfluence Influence % [range 0..100].
     * @param backgroundReflectionSpreadWidth Spread Width [range 0..1000].
     * @param backgroundReflectionSpreadHeight Spread Height [range 0..1000].
     * @param transferMode Transfer Mode (0: Composite, 1: Lighten).
     * @param compositeWithOriginal Composite With Original.
     * @param extrasAppearance Appearance (0: Refracting, 1: Soft Solid).
     * @param extrasOffset Offset.
     * @param extrasGroundLevel Ground Level % [range 0..100].
     * @param extrasEmbedDepth Embed Depth % [range 0..100].
     * @param extrasRandomSeed Random Seed [range 0..10000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRainfall(Double drops, Double size, Double sceneDepth, Double speed, Double wind, Double windVariation, Double spread, Color4 color, Double opacity, Double backgroundReflectionInfluence, Double backgroundReflectionSpreadWidth, Double backgroundReflectionSpreadHeight, Long transferMode, Boolean compositeWithOriginal, Long extrasAppearance, Vector2 extrasOffset, Double extrasGroundLevel, Double extrasEmbedDepth, Double extrasRandomSeed) throws ApiException {
        return createRainfall(CreateRainfallOptions.builder().drops(drops).size(size).sceneDepth(sceneDepth).speed(speed).wind(wind).windVariation(windVariation).spread(spread).color(color).opacity(opacity).backgroundReflectionInfluence(backgroundReflectionInfluence).backgroundReflectionSpreadWidth(backgroundReflectionSpreadWidth).backgroundReflectionSpreadHeight(backgroundReflectionSpreadHeight).transferMode(transferMode).compositeWithOriginal(compositeWithOriginal).extrasAppearance(extrasAppearance).extrasOffset(extrasOffset).extrasGroundLevel(extrasGroundLevel).extrasEmbedDepth(extrasEmbedDepth).extrasRandomSeed(extrasRandomSeed).build());
    }

    /**
     * Create a configured `Rainfall` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Rainfall` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRainfall(CreateRainfallOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createRainfall(new CreateRainfallRequest()
            .backgroundReflectionInfluence(options.backgroundReflectionInfluence)
            .backgroundReflectionSpreadHeight(options.backgroundReflectionSpreadHeight)
            .backgroundReflectionSpreadWidth(options.backgroundReflectionSpreadWidth)
            .color(options.color)
            .compositeWithOriginal(options.compositeWithOriginal)
            .drops(options.drops)
            .extrasAppearance(options.extrasAppearance)
            .extrasEmbedDepth(options.extrasEmbedDepth)
            .extrasGroundLevel(options.extrasGroundLevel)
            .extrasOffset(options.extrasOffset)
            .extrasRandomSeed(options.extrasRandomSeed)
            .opacity(options.opacity)
            .sceneDepth(options.sceneDepth)
            .size(options.size)
            .speed(options.speed)
            .spread(options.spread)
            .transferMode(options.transferMode)
            .wind(options.wind)
            .windVariation(options.windVariation));
    }

    /**
     * Create a configured `Shatter` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param view View (0: Rendered, 1: Wireframe Front View, 2: Wireframe, 3: Wireframe Front View + Forces, 4: Wireframe + Forces).
     * @param render Render (0: All, 1: Layer, 2: Pieces).
     * @param shapePattern Pattern (0: Bricks, 1: Glass, 2: Hexagons, 3: Squares, 4: Triangles, 5: Custom).
     * @param shapeRepetitions Repetitions [range 1..500].
     * @param shapeDirection Direction.
     * @param shapeOrigin Origin.
     * @param shapeCustomShatterMap Custom Shatter Map.
     * @param shapeWhiteTilesFixed White Tiles Fixed.
     * @param shapeExtrusionDepth Extrusion Depth [range 0..1].
     * @param force1Force1Position Position.
     * @param force1Force1Depth Depth [range -1..1].
     * @param force1Force1Radius Radius [range 0..4].
     * @param force1Force1Strength Strength [range -20..20].
     * @param force2Force2Position Position.
     * @param force2Force2Depth Depth [range -1..1].
     * @param force2Force2Radius Radius [range 0..4].
     * @param force2Force2Strength Strength [range -20..20].
     * @param physicsRotationSpeed Rotation Speed [range 0..5].
     * @param physicsTumbleAxis Tumble Axis (0: Free, 1: None, 2: X, 3: Y, 4: Z, 5: XY, 6: XZ, 7: YZ).
     * @param physicsRandomness Randomness [range 0..1].
     * @param physicsViscosity Viscosity [range 0..1].
     * @param physicsMassVariance Mass Variance [range 0..100].
     * @param physicsGravity Gravity [range 0..100].
     * @param physicsGravityDirection Gravity Direction.
     * @param physicsGravityInclination Gravity Inclination [range -90..90].
     * @param gradientShatterThreshold Shatter Threshold [range 0..100].
     * @param gradientGradientLayer Gradient Layer.
     * @param gradientInvertGradient Invert Gradient.
     * @param texturesColor Color.
     * @param texturesOpacity Opacity [range 0..1].
     * @param texturesFrontMode Front Mode (0: Color, 1: Layer, 2: Tinted Layer).
     * @param texturesSideMode Side Mode (0: Color, 1: Layer, 2: Tinted Layer).
     * @param texturesBackMode Back Mode (0: Color, 1: Layer, 2: Tinted Layer).
     * @param texturesFrontLayer Front Layer.
     * @param texturesSideLayer Side Layer.
     * @param texturesBackLayer Back Layer.
     * @param cameraSystem Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).
     * @param cameraPositionXRotation X Rotation.
     * @param cameraPositionYRotation Y Rotation.
     * @param cameraPositionZRotation Z Rotation.
     * @param cameraPositionXyPosition X, Y Position.
     * @param cameraPositionCameraZ Z Position [range 0.05..10].
     * @param cameraPositionFocalLength Focal Length [range 1..500].
     * @param cameraPositionTransformOrder Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX).
     * @param cornerPinsUpperLeftCorner Upper Left Corner.
     * @param cornerPinsUpperRightCorner Upper Right Corner.
     * @param cornerPinsLowerLeftCorner Lower Left Corner.
     * @param cornerPinsLowerRightCorner Lower Right Corner.
     * @param cornerPinsAutoFocalLength Auto Focal Length.
     * @param cornerPinsFocalLength Focal Length [range 1..500].
     * @param lightingLightType Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
     * @param lightingLightIntensity Light Intensity [range 0..4].
     * @param lightingLightColor Light Color.
     * @param lightingLightPosition Light Position.
     * @param lightingLightDepth Light Depth [range -10..10].
     * @param lightingAmbientLight Ambient Light [range 0..2].
     * @param materialDiffuse Diffuse Reflection [range 0..2].
     * @param materialSpecular Specular Reflection [range 0..2].
     * @param materialHighlightSharpness Highlight Sharpness [range 1..100].
     * @param randomSeed Random Seed [range 0..10000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createShatter(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double randomSeed) throws ApiException {
        return createShatter(CreateShatterOptions.builder().view(view).render(render).shapePattern(shapePattern).shapeRepetitions(shapeRepetitions).shapeDirection(shapeDirection).shapeOrigin(shapeOrigin).shapeCustomShatterMap(shapeCustomShatterMap).shapeWhiteTilesFixed(shapeWhiteTilesFixed).shapeExtrusionDepth(shapeExtrusionDepth).force1Force1Position(force1Force1Position).force1Force1Depth(force1Force1Depth).force1Force1Radius(force1Force1Radius).force1Force1Strength(force1Force1Strength).force2Force2Position(force2Force2Position).force2Force2Depth(force2Force2Depth).force2Force2Radius(force2Force2Radius).force2Force2Strength(force2Force2Strength).physicsRotationSpeed(physicsRotationSpeed).physicsTumbleAxis(physicsTumbleAxis).physicsRandomness(physicsRandomness).physicsViscosity(physicsViscosity).physicsMassVariance(physicsMassVariance).physicsGravity(physicsGravity).physicsGravityDirection(physicsGravityDirection).physicsGravityInclination(physicsGravityInclination).gradientShatterThreshold(gradientShatterThreshold).gradientGradientLayer(gradientGradientLayer).gradientInvertGradient(gradientInvertGradient).texturesColor(texturesColor).texturesOpacity(texturesOpacity).texturesFrontMode(texturesFrontMode).texturesSideMode(texturesSideMode).texturesBackMode(texturesBackMode).texturesFrontLayer(texturesFrontLayer).texturesSideLayer(texturesSideLayer).texturesBackLayer(texturesBackLayer).cameraSystem(cameraSystem).cameraPositionXRotation(cameraPositionXRotation).cameraPositionYRotation(cameraPositionYRotation).cameraPositionZRotation(cameraPositionZRotation).cameraPositionXyPosition(cameraPositionXyPosition).cameraPositionCameraZ(cameraPositionCameraZ).cameraPositionFocalLength(cameraPositionFocalLength).cameraPositionTransformOrder(cameraPositionTransformOrder).cornerPinsUpperLeftCorner(cornerPinsUpperLeftCorner).cornerPinsUpperRightCorner(cornerPinsUpperRightCorner).cornerPinsLowerLeftCorner(cornerPinsLowerLeftCorner).cornerPinsLowerRightCorner(cornerPinsLowerRightCorner).cornerPinsAutoFocalLength(cornerPinsAutoFocalLength).cornerPinsFocalLength(cornerPinsFocalLength).lightingLightType(lightingLightType).lightingLightIntensity(lightingLightIntensity).lightingLightColor(lightingLightColor).lightingLightPosition(lightingLightPosition).lightingLightDepth(lightingLightDepth).lightingAmbientLight(lightingAmbientLight).materialDiffuse(materialDiffuse).materialSpecular(materialSpecular).materialHighlightSharpness(materialHighlightSharpness).randomSeed(randomSeed).build());
    }

    /**
     * Create a configured `Shatter` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Shatter` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createShatter(CreateShatterOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createShatter(new CreateShatterRequest()
            .cameraPositionCameraZ(options.cameraPositionCameraZ)
            .cameraPositionFocalLength(options.cameraPositionFocalLength)
            .cameraPositionTransformOrder(options.cameraPositionTransformOrder)
            .cameraPositionXRotation(options.cameraPositionXRotation)
            .cameraPositionXyPosition(options.cameraPositionXyPosition)
            .cameraPositionYRotation(options.cameraPositionYRotation)
            .cameraPositionZRotation(options.cameraPositionZRotation)
            .cameraSystem(options.cameraSystem)
            .cornerPinsAutoFocalLength(options.cornerPinsAutoFocalLength)
            .cornerPinsFocalLength(options.cornerPinsFocalLength)
            .cornerPinsLowerLeftCorner(options.cornerPinsLowerLeftCorner)
            .cornerPinsLowerRightCorner(options.cornerPinsLowerRightCorner)
            .cornerPinsUpperLeftCorner(options.cornerPinsUpperLeftCorner)
            .cornerPinsUpperRightCorner(options.cornerPinsUpperRightCorner)
            .force1Force1Depth(options.force1Force1Depth)
            .force1Force1Position(options.force1Force1Position)
            .force1Force1Radius(options.force1Force1Radius)
            .force1Force1Strength(options.force1Force1Strength)
            .force2Force2Depth(options.force2Force2Depth)
            .force2Force2Position(options.force2Force2Position)
            .force2Force2Radius(options.force2Force2Radius)
            .force2Force2Strength(options.force2Force2Strength)
            .gradientGradientLayer(options.gradientGradientLayer)
            .gradientInvertGradient(options.gradientInvertGradient)
            .gradientShatterThreshold(options.gradientShatterThreshold)
            .lightingAmbientLight(options.lightingAmbientLight)
            .lightingLightColor(options.lightingLightColor)
            .lightingLightDepth(options.lightingLightDepth)
            .lightingLightIntensity(options.lightingLightIntensity)
            .lightingLightPosition(options.lightingLightPosition)
            .lightingLightType(options.lightingLightType)
            .materialDiffuse(options.materialDiffuse)
            .materialHighlightSharpness(options.materialHighlightSharpness)
            .materialSpecular(options.materialSpecular)
            .physicsGravity(options.physicsGravity)
            .physicsGravityDirection(options.physicsGravityDirection)
            .physicsGravityInclination(options.physicsGravityInclination)
            .physicsMassVariance(options.physicsMassVariance)
            .physicsRandomness(options.physicsRandomness)
            .physicsRotationSpeed(options.physicsRotationSpeed)
            .physicsTumbleAxis(options.physicsTumbleAxis)
            .physicsViscosity(options.physicsViscosity)
            .randomSeed(options.randomSeed)
            .render(options.render)
            .shapeCustomShatterMap(options.shapeCustomShatterMap)
            .shapeDirection(options.shapeDirection)
            .shapeExtrusionDepth(options.shapeExtrusionDepth)
            .shapeOrigin(options.shapeOrigin)
            .shapePattern(options.shapePattern)
            .shapeRepetitions(options.shapeRepetitions)
            .shapeWhiteTilesFixed(options.shapeWhiteTilesFixed)
            .texturesBackLayer(options.texturesBackLayer)
            .texturesBackMode(options.texturesBackMode)
            .texturesColor(options.texturesColor)
            .texturesFrontLayer(options.texturesFrontLayer)
            .texturesFrontMode(options.texturesFrontMode)
            .texturesOpacity(options.texturesOpacity)
            .texturesSideLayer(options.texturesSideLayer)
            .texturesSideMode(options.texturesSideMode)
            .view(options.view));
    }

    /**
     * Create a configured `Snowfall` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param flakes Flakes [range 0..200000].
     * @param size Size [range 0..50].
     * @param sizeVariation Variation % (Size) [range 0..100].
     * @param sceneDepth Scene Depth [range 0..20000].
     * @param speed Speed [range 0..5000].
     * @param speedVariation Variation % (Speed) [range 0..100].
     * @param wind Wind [range -5000..5000].
     * @param windVariation Variation % (Wind) [range 0..100].
     * @param spread Spread [range 0..1000].
     * @param wiggleWiggleAmount Amount [range 0..100].
     * @param wiggleWiggleAmountVariation Variation % (Amount) [range 0..100].
     * @param wiggleWiggleFrequency Frequency [range 0..20].
     * @param wiggleWiggleFrequencyVariation Variation % (Frequency) [range 0..100].
     * @param wiggleStochasticWiggle Stochastic Wiggle.
     * @param wiggleFlakeFlatness Flake Flatness % [range 0..100].
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param backgroundIlluminationInfluence Influence % [range 0..100].
     * @param backgroundIlluminationSpreadWidth Spread Width [range 0..1000].
     * @param backgroundIlluminationSpreadHeight Spread Height [range 0..1000].
     * @param transferMode Transfer Mode (0: Composite, 1: Lighten).
     * @param compositeWithOriginal Composite With Original.
     * @param extrasOffset Offset.
     * @param extrasGroundLevel Ground Level % [range 0..100].
     * @param extrasEmbedDepth Embed Depth % [range 0..100].
     * @param extrasRandomSeed Random Seed [range 0..10000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSnowfall(Double flakes, Double size, Double sizeVariation, Double sceneDepth, Double speed, Double speedVariation, Double wind, Double windVariation, Double spread, Double wiggleWiggleAmount, Double wiggleWiggleAmountVariation, Double wiggleWiggleFrequency, Double wiggleWiggleFrequencyVariation, Boolean wiggleStochasticWiggle, Double wiggleFlakeFlatness, Color4 color, Double opacity, Double backgroundIlluminationInfluence, Double backgroundIlluminationSpreadWidth, Double backgroundIlluminationSpreadHeight, Long transferMode, Boolean compositeWithOriginal, Vector2 extrasOffset, Double extrasGroundLevel, Double extrasEmbedDepth, Double extrasRandomSeed) throws ApiException {
        return createSnowfall(CreateSnowfallOptions.builder().flakes(flakes).size(size).sizeVariation(sizeVariation).sceneDepth(sceneDepth).speed(speed).speedVariation(speedVariation).wind(wind).windVariation(windVariation).spread(spread).wiggleWiggleAmount(wiggleWiggleAmount).wiggleWiggleAmountVariation(wiggleWiggleAmountVariation).wiggleWiggleFrequency(wiggleWiggleFrequency).wiggleWiggleFrequencyVariation(wiggleWiggleFrequencyVariation).wiggleStochasticWiggle(wiggleStochasticWiggle).wiggleFlakeFlatness(wiggleFlakeFlatness).color(color).opacity(opacity).backgroundIlluminationInfluence(backgroundIlluminationInfluence).backgroundIlluminationSpreadWidth(backgroundIlluminationSpreadWidth).backgroundIlluminationSpreadHeight(backgroundIlluminationSpreadHeight).transferMode(transferMode).compositeWithOriginal(compositeWithOriginal).extrasOffset(extrasOffset).extrasGroundLevel(extrasGroundLevel).extrasEmbedDepth(extrasEmbedDepth).extrasRandomSeed(extrasRandomSeed).build());
    }

    /**
     * Create a configured `Snowfall` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Snowfall` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSnowfall(CreateSnowfallOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createSnowfall(new CreateSnowfallRequest()
            .backgroundIlluminationInfluence(options.backgroundIlluminationInfluence)
            .backgroundIlluminationSpreadHeight(options.backgroundIlluminationSpreadHeight)
            .backgroundIlluminationSpreadWidth(options.backgroundIlluminationSpreadWidth)
            .color(options.color)
            .compositeWithOriginal(options.compositeWithOriginal)
            .extrasEmbedDepth(options.extrasEmbedDepth)
            .extrasGroundLevel(options.extrasGroundLevel)
            .extrasOffset(options.extrasOffset)
            .extrasRandomSeed(options.extrasRandomSeed)
            .flakes(options.flakes)
            .opacity(options.opacity)
            .sceneDepth(options.sceneDepth)
            .size(options.size)
            .sizeVariation(options.sizeVariation)
            .speed(options.speed)
            .speedVariation(options.speedVariation)
            .spread(options.spread)
            .transferMode(options.transferMode)
            .wiggleFlakeFlatness(options.wiggleFlakeFlatness)
            .wiggleStochasticWiggle(options.wiggleStochasticWiggle)
            .wiggleWiggleAmount(options.wiggleWiggleAmount)
            .wiggleWiggleAmountVariation(options.wiggleWiggleAmountVariation)
            .wiggleWiggleFrequency(options.wiggleWiggleFrequency)
            .wiggleWiggleFrequencyVariation(options.wiggleWiggleFrequencyVariation)
            .wind(options.wind)
            .windVariation(options.windVariation));
    }

    /**
     * Create a configured `Starfield` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param gridSpacing Grid Spacing [range 1..100].
     * @param size Size [range 0..1000].
     * @param shading Shading [range -100..100].
     * @param scatter Scatter [range 0..1000].
     * @param speed Speed [range -10..10].
     * @param phase Phase.
     * @param blendWithOriginal Blend w. Original [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createStarfield(Double gridSpacing, Double size, Double shading, Double scatter, Double speed, Double phase, Double blendWithOriginal) throws ApiException {
        return createStarfield(CreateStarfieldOptions.builder().gridSpacing(gridSpacing).size(size).shading(shading).scatter(scatter).speed(speed).phase(phase).blendWithOriginal(blendWithOriginal).build());
    }

    /**
     * Create a configured `Starfield` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Starfield` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createStarfield(CreateStarfieldOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createStarfield(new CreateStarfieldRequest()
            .blendWithOriginal(options.blendWithOriginal)
            .gridSpacing(options.gridSpacing)
            .phase(options.phase)
            .scatter(options.scatter)
            .shading(options.shading)
            .size(options.size)
            .speed(options.speed));
    }

    /**
     * Create a configured `Surface Fibers` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param length Length [range 0..2000].
     * @param thickness Thickness [range 0.05..20].
     * @param weight Weight [range -10..10].
     * @param constantMass Constant Mass.
     * @param density Density [range 0..10000].
     * @param hairfallMapMapStrength Map Strength [range 0..100].
     * @param hairfallMapMapLayer Map Layer.
     * @param hairfallMapMapProperty Map Property (0: Length, 1: Thickness, 2: Density).
     * @param hairfallMapMapSoftness Map Softness [range 0..1000].
     * @param hairfallMapAddNoise Add Noise [range 0..100].
     * @param hairColorHairColor Color.
     * @param hairColorBrightness Brightness [range 0..4000].
     * @param hairColorOpacity Opacity [range 0..100].
     * @param hairColorColorInheritance Color Inheritance [range 0..100].
     * @param lightLightIntensity Light Intensity [range 0..4000].
     * @param lightLightDirection Light Direction.
     * @param shadingAmbient Ambient [range 0..100].
     * @param shadingDiffuse Diffuse [range 0..100].
     * @param shadingSpecular Specular [range 0..100].
     * @param shadingRoughness Roughness [range 0..100].
     * @param randomSeed Random Seed [range 0..10000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSurfaceFibers(Double length, Double thickness, Double weight, Boolean constantMass, Double density, Double hairfallMapMapStrength, Integer hairfallMapMapLayer, Long hairfallMapMapProperty, Double hairfallMapMapSoftness, Double hairfallMapAddNoise, Color4 hairColorHairColor, Double hairColorBrightness, Double hairColorOpacity, Double hairColorColorInheritance, Double lightLightIntensity, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular, Double shadingRoughness, Double randomSeed) throws ApiException {
        return createSurfaceFibers(CreateSurfaceFibersOptions.builder().length(length).thickness(thickness).weight(weight).constantMass(constantMass).density(density).hairfallMapMapStrength(hairfallMapMapStrength).hairfallMapMapLayer(hairfallMapMapLayer).hairfallMapMapProperty(hairfallMapMapProperty).hairfallMapMapSoftness(hairfallMapMapSoftness).hairfallMapAddNoise(hairfallMapAddNoise).hairColorHairColor(hairColorHairColor).hairColorBrightness(hairColorBrightness).hairColorOpacity(hairColorOpacity).hairColorColorInheritance(hairColorColorInheritance).lightLightIntensity(lightLightIntensity).lightLightDirection(lightLightDirection).shadingAmbient(shadingAmbient).shadingDiffuse(shadingDiffuse).shadingSpecular(shadingSpecular).shadingRoughness(shadingRoughness).randomSeed(randomSeed).build());
    }

    /**
     * Create a configured `Surface Fibers` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Surface Fibers` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSurfaceFibers(CreateSurfaceFibersOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createSurfaceFibers(new CreateSurfaceFibersRequest()
            .constantMass(options.constantMass)
            .density(options.density)
            .hairColorBrightness(options.hairColorBrightness)
            .hairColorColorInheritance(options.hairColorColorInheritance)
            .hairColorHairColor(options.hairColorHairColor)
            .hairColorOpacity(options.hairColorOpacity)
            .hairfallMapAddNoise(options.hairfallMapAddNoise)
            .hairfallMapMapLayer(options.hairfallMapMapLayer)
            .hairfallMapMapProperty(options.hairfallMapMapProperty)
            .hairfallMapMapSoftness(options.hairfallMapMapSoftness)
            .hairfallMapMapStrength(options.hairfallMapMapStrength)
            .length(options.length)
            .lightLightDirection(options.lightLightDirection)
            .lightLightIntensity(options.lightLightIntensity)
            .randomSeed(options.randomSeed)
            .shadingAmbient(options.shadingAmbient)
            .shadingDiffuse(options.shadingDiffuse)
            .shadingRoughness(options.shadingRoughness)
            .shadingSpecular(options.shadingSpecular)
            .thickness(options.thickness)
            .weight(options.weight));
    }

    /**
     * Create a configured `Water Ripples` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param dripRate Drip Rate [range 0..200].
     * @param longevity Longevity (sec) [range 0..30].
     * @param rippling Rippling.
     * @param displacement Displacement [range 0..100].
     * @param rippleHeight Ripple Height [range 0..200].
     * @param spreading Spreading [range 0..1000].
     * @param lightUsing Using (0: Effect Light, 1: Comp Lights).
     * @param lightLightIntensity Light Intensity [range 0..400].
     * @param lightLightColor Light Color.
     * @param lightLightType Light Type (0: Distant Light, 1: Point Light).
     * @param lightLightHeight Light Height [range -100..100].
     * @param lightLightPosition Light Position.
     * @param lightLightDirection Light Direction.
     * @param shadingAmbient Ambient [range -200..200].
     * @param shadingDiffuse Diffuse [range 0..200].
     * @param shadingSpecular Specular [range 0..200].
     * @param shadingRoughness Roughness [range 0.001..1].
     * @param shadingMetal Metal [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWaterRipples(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular, Double shadingRoughness, Double shadingMetal) throws ApiException {
        return createWaterRipples(CreateWaterRipplesOptions.builder().dripRate(dripRate).longevity(longevity).rippling(rippling).displacement(displacement).rippleHeight(rippleHeight).spreading(spreading).lightUsing(lightUsing).lightLightIntensity(lightLightIntensity).lightLightColor(lightLightColor).lightLightType(lightLightType).lightLightHeight(lightLightHeight).lightLightPosition(lightLightPosition).lightLightDirection(lightLightDirection).shadingAmbient(shadingAmbient).shadingDiffuse(shadingDiffuse).shadingSpecular(shadingSpecular).shadingRoughness(shadingRoughness).shadingMetal(shadingMetal).build());
    }

    /**
     * Create a configured `Water Ripples` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Water Ripples` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWaterRipples(CreateWaterRipplesOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createWaterRipples(new CreateWaterRipplesRequest()
            .displacement(options.displacement)
            .dripRate(options.dripRate)
            .lightLightColor(options.lightLightColor)
            .lightLightDirection(options.lightLightDirection)
            .lightLightHeight(options.lightLightHeight)
            .lightLightIntensity(options.lightLightIntensity)
            .lightLightPosition(options.lightLightPosition)
            .lightLightType(options.lightLightType)
            .lightUsing(options.lightUsing)
            .longevity(options.longevity)
            .rippleHeight(options.rippleHeight)
            .rippling(options.rippling)
            .shadingAmbient(options.shadingAmbient)
            .shadingDiffuse(options.shadingDiffuse)
            .shadingMetal(options.shadingMetal)
            .shadingRoughness(options.shadingRoughness)
            .shadingSpecular(options.shadingSpecular)
            .spreading(options.spreading));
    }

    /**
     * Create a configured `Wave World` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param view View (0: Wireframe Preview, 1: Height Map).
     * @param wireframeControlsHorizontalRotation Horizontal Rotation.
     * @param wireframeControlsVerticalRotation Vertical Rotation [range 0..90].
     * @param wireframeControlsVerticalScale Vertical Scale [range 0..10].
     * @param heightMapControlsBrightness Brightness [range -1..2].
     * @param heightMapControlsContrast Contrast [range 0..4].
     * @param heightMapControlsGamma Gamma Adjustment [range 0.01..10].
     * @param heightMapControlsRenderDryAreasAs Render Dry Areas As (0: Solid, 1: Transparent).
     * @param heightMapControlsTransparency Transparency [range 0..1].
     * @param simulationGridResolution Grid Resolution [range 1..400].
     * @param simulationGridResDownsamples Grid Res Downsamples.
     * @param simulationWaveSpeed Wave Speed [range 0..5].
     * @param simulationDamping Damping [range 0..5].
     * @param simulationReflectEdges Reflect Edges (0: None, 1: Left, 2: Top, 3: Right, 4: Bottom, 5: All).
     * @param simulationPreRoll Pre-roll (seconds) [range 0..30].
     * @param groundGround Ground.
     * @param groundSteepness Steepness [range 0..2].
     * @param groundHeight Height [range 0..2].
     * @param groundWaveStrength Wave Strength [range 0..1].
     * @param producer1Producer1Type Type (0: Ring, 1: Line).
     * @param producer1Producer1Position Position.
     * @param producer1Producer1Length Height/Length [range 0..2].
     * @param producer1Producer1Width Width [range 0..2].
     * @param producer1Producer1Angle Angle.
     * @param producer1Producer1Amplitude Amplitude [range -5..5].
     * @param producer1Producer1Frequency Frequency [range 0..30].
     * @param producer1Producer1Phase Phase.
     * @param producer2Producer2Type Type (0: Ring, 1: Line).
     * @param producer2Producer2Position Position.
     * @param producer2Producer2Length Height/Length [range 0..2].
     * @param producer2Producer2Width Width [range 0..2].
     * @param producer2Producer2Angle Angle.
     * @param producer2Producer2Amplitude Amplitude [range -5..5].
     * @param producer2Producer2Frequency Frequency [range 0..30].
     * @param producer2Producer2Phase Phase.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWaveWorld(Long view, Double wireframeControlsHorizontalRotation, Double wireframeControlsVerticalRotation, Double wireframeControlsVerticalScale, Double heightMapControlsBrightness, Double heightMapControlsContrast, Double heightMapControlsGamma, Long heightMapControlsRenderDryAreasAs, Double heightMapControlsTransparency, Double simulationGridResolution, Boolean simulationGridResDownsamples, Double simulationWaveSpeed, Double simulationDamping, Long simulationReflectEdges, Double simulationPreRoll, Integer groundGround, Double groundSteepness, Double groundHeight, Double groundWaveStrength, Long producer1Producer1Type, Vector2 producer1Producer1Position, Double producer1Producer1Length, Double producer1Producer1Width, Double producer1Producer1Angle, Double producer1Producer1Amplitude, Double producer1Producer1Frequency, Double producer1Producer1Phase, Long producer2Producer2Type, Vector2 producer2Producer2Position, Double producer2Producer2Length, Double producer2Producer2Width, Double producer2Producer2Angle, Double producer2Producer2Amplitude, Double producer2Producer2Frequency, Double producer2Producer2Phase) throws ApiException {
        return createWaveWorld(CreateWaveWorldOptions.builder().view(view).wireframeControlsHorizontalRotation(wireframeControlsHorizontalRotation).wireframeControlsVerticalRotation(wireframeControlsVerticalRotation).wireframeControlsVerticalScale(wireframeControlsVerticalScale).heightMapControlsBrightness(heightMapControlsBrightness).heightMapControlsContrast(heightMapControlsContrast).heightMapControlsGamma(heightMapControlsGamma).heightMapControlsRenderDryAreasAs(heightMapControlsRenderDryAreasAs).heightMapControlsTransparency(heightMapControlsTransparency).simulationGridResolution(simulationGridResolution).simulationGridResDownsamples(simulationGridResDownsamples).simulationWaveSpeed(simulationWaveSpeed).simulationDamping(simulationDamping).simulationReflectEdges(simulationReflectEdges).simulationPreRoll(simulationPreRoll).groundGround(groundGround).groundSteepness(groundSteepness).groundHeight(groundHeight).groundWaveStrength(groundWaveStrength).producer1Producer1Type(producer1Producer1Type).producer1Producer1Position(producer1Producer1Position).producer1Producer1Length(producer1Producer1Length).producer1Producer1Width(producer1Producer1Width).producer1Producer1Angle(producer1Producer1Angle).producer1Producer1Amplitude(producer1Producer1Amplitude).producer1Producer1Frequency(producer1Producer1Frequency).producer1Producer1Phase(producer1Producer1Phase).producer2Producer2Type(producer2Producer2Type).producer2Producer2Position(producer2Producer2Position).producer2Producer2Length(producer2Producer2Length).producer2Producer2Width(producer2Producer2Width).producer2Producer2Angle(producer2Producer2Angle).producer2Producer2Amplitude(producer2Producer2Amplitude).producer2Producer2Frequency(producer2Producer2Frequency).producer2Producer2Phase(producer2Producer2Phase).build());
    }

    /**
     * Create a configured `Wave World` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Wave World` Simulation effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWaveWorld(CreateWaveWorldOptions options) throws ApiException {
        return new SimulationEffectsAPI(configuration()).createWaveWorld(new CreateWaveWorldRequest()
            .groundGround(options.groundGround)
            .groundHeight(options.groundHeight)
            .groundSteepness(options.groundSteepness)
            .groundWaveStrength(options.groundWaveStrength)
            .heightMapControlsBrightness(options.heightMapControlsBrightness)
            .heightMapControlsContrast(options.heightMapControlsContrast)
            .heightMapControlsGamma(options.heightMapControlsGamma)
            .heightMapControlsRenderDryAreasAs(options.heightMapControlsRenderDryAreasAs)
            .heightMapControlsTransparency(options.heightMapControlsTransparency)
            .producer1Producer1Amplitude(options.producer1Producer1Amplitude)
            .producer1Producer1Angle(options.producer1Producer1Angle)
            .producer1Producer1Frequency(options.producer1Producer1Frequency)
            .producer1Producer1Length(options.producer1Producer1Length)
            .producer1Producer1Phase(options.producer1Producer1Phase)
            .producer1Producer1Position(options.producer1Producer1Position)
            .producer1Producer1Type(options.producer1Producer1Type)
            .producer1Producer1Width(options.producer1Producer1Width)
            .producer2Producer2Amplitude(options.producer2Producer2Amplitude)
            .producer2Producer2Angle(options.producer2Producer2Angle)
            .producer2Producer2Frequency(options.producer2Producer2Frequency)
            .producer2Producer2Length(options.producer2Producer2Length)
            .producer2Producer2Phase(options.producer2Producer2Phase)
            .producer2Producer2Position(options.producer2Producer2Position)
            .producer2Producer2Type(options.producer2Producer2Type)
            .producer2Producer2Width(options.producer2Producer2Width)
            .simulationDamping(options.simulationDamping)
            .simulationGridResDownsamples(options.simulationGridResDownsamples)
            .simulationGridResolution(options.simulationGridResolution)
            .simulationPreRoll(options.simulationPreRoll)
            .simulationReflectEdges(options.simulationReflectEdges)
            .simulationWaveSpeed(options.simulationWaveSpeed)
            .view(options.view)
            .wireframeControlsHorizontalRotation(options.wireframeControlsHorizontalRotation)
            .wireframeControlsVerticalRotation(options.wireframeControlsVerticalRotation)
            .wireframeControlsVerticalScale(options.wireframeControlsVerticalScale));
    }
}
