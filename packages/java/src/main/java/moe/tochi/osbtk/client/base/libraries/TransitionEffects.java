package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.TransitionEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CreateBlockDissolveRequest;
import moe.tochi.osbtk.model.CreateCardWipeRequest;
import moe.tochi.osbtk.model.CreateGlassWipeRequest;
import moe.tochi.osbtk.model.CreateGradientWipeRequest;
import moe.tochi.osbtk.model.CreateGridWipeRequest;
import moe.tochi.osbtk.model.CreateIrisWipeRequest;
import moe.tochi.osbtk.model.CreateLightWipeRequest;
import moe.tochi.osbtk.model.CreateLineSweepRequest;
import moe.tochi.osbtk.model.CreateLinearWipeRequest;
import moe.tochi.osbtk.model.CreateLuminanceImageWipeRequest;
import moe.tochi.osbtk.model.CreateRadialScaleWipeRequest;
import moe.tochi.osbtk.model.CreateRadialWipeRequest;
import moe.tochi.osbtk.model.CreateScaleWipeRequest;
import moe.tochi.osbtk.model.CreateSerratedWipeRequest;
import moe.tochi.osbtk.model.CreateTwistWipeRequest;
import moe.tochi.osbtk.model.CreateVenetianBlindsRequest;
import moe.tochi.osbtk.model.CreateWarpDissolveRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateBlockDissolveOptions;
import moe.tochi.osbtk.client.CreateCardWipeOptions;
import moe.tochi.osbtk.client.CreateGlassWipeOptions;
import moe.tochi.osbtk.client.CreateGradientWipeOptions;
import moe.tochi.osbtk.client.CreateGridWipeOptions;
import moe.tochi.osbtk.client.CreateIrisWipeOptions;
import moe.tochi.osbtk.client.CreateLightWipeOptions;
import moe.tochi.osbtk.client.CreateLineSweepOptions;
import moe.tochi.osbtk.client.CreateLinearWipeOptions;
import moe.tochi.osbtk.client.CreateLuminanceImageWipeOptions;
import moe.tochi.osbtk.client.CreateRadialScaleWipeOptions;
import moe.tochi.osbtk.client.CreateRadialWipeOptions;
import moe.tochi.osbtk.client.CreateScaleWipeOptions;
import moe.tochi.osbtk.client.CreateSerratedWipeOptions;
import moe.tochi.osbtk.client.CreateTwistWipeOptions;
import moe.tochi.osbtk.client.CreateVenetianBlindsOptions;
import moe.tochi.osbtk.client.CreateWarpDissolveOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `TransitionEffects` base client.
 */
public abstract class TransitionEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `Block Dissolve` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Transition Completion [range 0..100].
     * @param blockWidth Block Width [range 1..4000].
     * @param blockHeight Block Height [range 1..4000].
     * @param feather Feather [range 0..400].
     * @param softEdges Soft Edges (Best Quality).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBlockDissolve(Double completion, Double blockWidth, Double blockHeight, Double feather, Boolean softEdges) throws ApiException {
        return createBlockDissolve(CreateBlockDissolveOptions.builder().completion(completion).blockWidth(blockWidth).blockHeight(blockHeight).feather(feather).softEdges(softEdges).build());
    }

    /**
     * Create a configured `Block Dissolve` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Block Dissolve` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBlockDissolve(CreateBlockDissolveOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createBlockDissolve(new CreateBlockDissolveRequest()
            .blockHeight(options.blockHeight)
            .blockWidth(options.blockWidth)
            .completion(options.completion)
            .feather(options.feather)
            .softEdges(options.softEdges));
    }

    /**
     * Create a configured `Card Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Transition Completion [range 0..100].
     * @param transitionWidth Transition Width [range 1..100].
     * @param backLayer Back Layer.
     * @param rowsAndColumns Rows & Columns (0: Independent, 1: Columns Follows Rows).
     * @param rows Rows [range 1..1000].
     * @param columns Columns [range 1..1000].
     * @param cardScale Card Scale [range 0.01..10].
     * @param flipAxis Flip Axis (0: X, 1: Y, 2: Random).
     * @param flipDirection Flip Direction (0: Positive, 1: Negative, 2: Random).
     * @param flipOrder Flip Order (0: Left to Right, 1: Right to Left, 2: Top to Bottom, 3: Bottom to Top, 4: Top Left to Bottom Right, 5: Top Right to Bottom Left, 6: Bottom Left to Top Right, 7: Bottom Right to Top Left, 8: Gradient).
     * @param gradientLayer Gradient Layer.
     * @param timingRandomness Timing Randomness [range 0..1].
     * @param randomSeed Random Seed [range 0..10000].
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
     * @param positionJitterXJitterAmount X Jitter Amount [range 0..100].
     * @param positionJitterJitterSpeed Jitter Speed [range 0..100].
     * @param positionJitterYJitterAmount Y Jitter Amount [range 0..100].
     * @param positionJitterYJitterSpeed Y Jitter Speed [range 0..100].
     * @param positionJitterZJitterAmount Z Jitter Amount [range 0..100].
     * @param positionJitterZJitterSpeed Z Jitter Speed [range 0..100].
     * @param rotationJitterXRotJitterAmount X Rot Jitter Amount [range 0..360].
     * @param rotationJitterRotJitterSpeed Rot Jitter Speed [range 0..100].
     * @param rotationJitterYRotJitterAmount Y Rot Jitter Amount [range 0..360].
     * @param rotationJitterYRotJitterSpeed Y Rot Jitter Speed [range 0..100].
     * @param rotationJitterZRotJitterAmount Z Rot Jitter Amount [range 0..360].
     * @param rotationJitterZRotJitterSpeed Z Rot Jitter Speed [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCardWipe(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double positionJitterXJitterAmount, Double positionJitterJitterSpeed, Double positionJitterYJitterAmount, Double positionJitterYJitterSpeed, Double positionJitterZJitterAmount, Double positionJitterZJitterSpeed, Double rotationJitterXRotJitterAmount, Double rotationJitterRotJitterSpeed, Double rotationJitterYRotJitterAmount, Double rotationJitterYRotJitterSpeed, Double rotationJitterZRotJitterAmount, Double rotationJitterZRotJitterSpeed) throws ApiException {
        return createCardWipe(CreateCardWipeOptions.builder().completion(completion).transitionWidth(transitionWidth).backLayer(backLayer).rowsAndColumns(rowsAndColumns).rows(rows).columns(columns).cardScale(cardScale).flipAxis(flipAxis).flipDirection(flipDirection).flipOrder(flipOrder).gradientLayer(gradientLayer).timingRandomness(timingRandomness).randomSeed(randomSeed).cameraSystem(cameraSystem).cameraPositionXRotation(cameraPositionXRotation).cameraPositionYRotation(cameraPositionYRotation).cameraPositionZRotation(cameraPositionZRotation).cameraPositionXyPosition(cameraPositionXyPosition).cameraPositionCameraZ(cameraPositionCameraZ).cameraPositionFocalLength(cameraPositionFocalLength).cameraPositionTransformOrder(cameraPositionTransformOrder).cornerPinsUpperLeftCorner(cornerPinsUpperLeftCorner).cornerPinsUpperRightCorner(cornerPinsUpperRightCorner).cornerPinsLowerLeftCorner(cornerPinsLowerLeftCorner).cornerPinsLowerRightCorner(cornerPinsLowerRightCorner).cornerPinsAutoFocalLength(cornerPinsAutoFocalLength).cornerPinsFocalLength(cornerPinsFocalLength).lightingLightType(lightingLightType).lightingLightIntensity(lightingLightIntensity).lightingLightColor(lightingLightColor).lightingLightPosition(lightingLightPosition).lightingLightDepth(lightingLightDepth).lightingAmbientLight(lightingAmbientLight).materialDiffuse(materialDiffuse).materialSpecular(materialSpecular).materialHighlightSharpness(materialHighlightSharpness).positionJitterXJitterAmount(positionJitterXJitterAmount).positionJitterJitterSpeed(positionJitterJitterSpeed).positionJitterYJitterAmount(positionJitterYJitterAmount).positionJitterYJitterSpeed(positionJitterYJitterSpeed).positionJitterZJitterAmount(positionJitterZJitterAmount).positionJitterZJitterSpeed(positionJitterZJitterSpeed).rotationJitterXRotJitterAmount(rotationJitterXRotJitterAmount).rotationJitterRotJitterSpeed(rotationJitterRotJitterSpeed).rotationJitterYRotJitterAmount(rotationJitterYRotJitterAmount).rotationJitterYRotJitterSpeed(rotationJitterYRotJitterSpeed).rotationJitterZRotJitterAmount(rotationJitterZRotJitterAmount).rotationJitterZRotJitterSpeed(rotationJitterZRotJitterSpeed).build());
    }

    /**
     * Create a configured `Card Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Card Wipe` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCardWipe(CreateCardWipeOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createCardWipe(new CreateCardWipeRequest()
            .backLayer(options.backLayer)
            .cameraPositionCameraZ(options.cameraPositionCameraZ)
            .cameraPositionFocalLength(options.cameraPositionFocalLength)
            .cameraPositionTransformOrder(options.cameraPositionTransformOrder)
            .cameraPositionXRotation(options.cameraPositionXRotation)
            .cameraPositionXyPosition(options.cameraPositionXyPosition)
            .cameraPositionYRotation(options.cameraPositionYRotation)
            .cameraPositionZRotation(options.cameraPositionZRotation)
            .cameraSystem(options.cameraSystem)
            .cardScale(options.cardScale)
            .columns(options.columns)
            .completion(options.completion)
            .cornerPinsAutoFocalLength(options.cornerPinsAutoFocalLength)
            .cornerPinsFocalLength(options.cornerPinsFocalLength)
            .cornerPinsLowerLeftCorner(options.cornerPinsLowerLeftCorner)
            .cornerPinsLowerRightCorner(options.cornerPinsLowerRightCorner)
            .cornerPinsUpperLeftCorner(options.cornerPinsUpperLeftCorner)
            .cornerPinsUpperRightCorner(options.cornerPinsUpperRightCorner)
            .flipAxis(options.flipAxis)
            .flipDirection(options.flipDirection)
            .flipOrder(options.flipOrder)
            .gradientLayer(options.gradientLayer)
            .lightingAmbientLight(options.lightingAmbientLight)
            .lightingLightColor(options.lightingLightColor)
            .lightingLightDepth(options.lightingLightDepth)
            .lightingLightIntensity(options.lightingLightIntensity)
            .lightingLightPosition(options.lightingLightPosition)
            .lightingLightType(options.lightingLightType)
            .materialDiffuse(options.materialDiffuse)
            .materialHighlightSharpness(options.materialHighlightSharpness)
            .materialSpecular(options.materialSpecular)
            .positionJitterJitterSpeed(options.positionJitterJitterSpeed)
            .positionJitterXJitterAmount(options.positionJitterXJitterAmount)
            .positionJitterYJitterAmount(options.positionJitterYJitterAmount)
            .positionJitterYJitterSpeed(options.positionJitterYJitterSpeed)
            .positionJitterZJitterAmount(options.positionJitterZJitterAmount)
            .positionJitterZJitterSpeed(options.positionJitterZJitterSpeed)
            .randomSeed(options.randomSeed)
            .rotationJitterRotJitterSpeed(options.rotationJitterRotJitterSpeed)
            .rotationJitterXRotJitterAmount(options.rotationJitterXRotJitterAmount)
            .rotationJitterYRotJitterAmount(options.rotationJitterYRotJitterAmount)
            .rotationJitterYRotJitterSpeed(options.rotationJitterYRotJitterSpeed)
            .rotationJitterZRotJitterAmount(options.rotationJitterZRotJitterAmount)
            .rotationJitterZRotJitterSpeed(options.rotationJitterZRotJitterSpeed)
            .rows(options.rows)
            .rowsAndColumns(options.rowsAndColumns)
            .timingRandomness(options.timingRandomness)
            .transitionWidth(options.transitionWidth));
    }

    /**
     * Create a configured `Glass Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Completion [range 0..100].
     * @param layerToReveal Layer to Reveal.
     * @param gradientLayer Gradient Layer.
     * @param softness Softness [range 0..100].
     * @param displacementAmount Displacement Amount [range -100..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGlassWipe(Double completion, Integer layerToReveal, Integer gradientLayer, Double softness, Double displacementAmount) throws ApiException {
        return createGlassWipe(CreateGlassWipeOptions.builder().completion(completion).layerToReveal(layerToReveal).gradientLayer(gradientLayer).softness(softness).displacementAmount(displacementAmount).build());
    }

    /**
     * Create a configured `Glass Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Glass Wipe` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGlassWipe(CreateGlassWipeOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createGlassWipe(new CreateGlassWipeRequest()
            .completion(options.completion)
            .displacementAmount(options.displacementAmount)
            .gradientLayer(options.gradientLayer)
            .layerToReveal(options.layerToReveal)
            .softness(options.softness));
    }

    /**
     * Create a configured `Gradient Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Transition Completion [range 0..100].
     * @param softness Transition Softness [range 0..100].
     * @param gradientLayer Gradient Layer.
     * @param gradientPlacement Gradient Placement (0: Tile Gradient, 1: Center Gradient, 2: Stretch Gradient to Fit).
     * @param invert Invert Gradient.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGradientWipe(Double completion, Double softness, Integer gradientLayer, Long gradientPlacement, Boolean invert) throws ApiException {
        return createGradientWipe(CreateGradientWipeOptions.builder().completion(completion).softness(softness).gradientLayer(gradientLayer).gradientPlacement(gradientPlacement).invert(invert).build());
    }

    /**
     * Create a configured `Gradient Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gradient Wipe` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGradientWipe(CreateGradientWipeOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createGradientWipe(new CreateGradientWipeRequest()
            .completion(options.completion)
            .gradientLayer(options.gradientLayer)
            .gradientPlacement(options.gradientPlacement)
            .invert(options.invert)
            .softness(options.softness));
    }

    /**
     * Create a configured `Grid Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Completion [range 0..100].
     * @param center Center.
     * @param rotation Rotation.
     * @param border Border [range 0..100].
     * @param tiles Tiles [range 1..500].
     * @param shape Shape (0: Doors, 1: Radial, 2: Rectangular).
     * @param reverse Reverse Transition.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGridWipe(Double completion, Vector2 center, Double rotation, Double border, Double tiles, Long shape, Boolean reverse) throws ApiException {
        return createGridWipe(CreateGridWipeOptions.builder().completion(completion).center(center).rotation(rotation).border(border).tiles(tiles).shape(shape).reverse(reverse).build());
    }

    /**
     * Create a configured `Grid Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Grid Wipe` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGridWipe(CreateGridWipeOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createGridWipe(new CreateGridWipeRequest()
            .border(options.border)
            .center(options.center)
            .completion(options.completion)
            .reverse(options.reverse)
            .rotation(options.rotation)
            .shape(options.shape)
            .tiles(options.tiles));
    }

    /**
     * Create a configured `Iris Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param center Iris Center.
     * @param points Iris Points [range 6..32].
     * @param outerRadius Outer Radius [range 0..32000].
     * @param useInnerRadius Use Inner Radius.
     * @param innerRadius Inner Radius [range 0..32000].
     * @param rotation Rotation.
     * @param feather Feather [range 0..1000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createIrisWipe(Vector2 center, Double points, Double outerRadius, Boolean useInnerRadius, Double innerRadius, Double rotation, Double feather) throws ApiException {
        return createIrisWipe(CreateIrisWipeOptions.builder().center(center).points(points).outerRadius(outerRadius).useInnerRadius(useInnerRadius).innerRadius(innerRadius).rotation(rotation).feather(feather).build());
    }

    /**
     * Create a configured `Iris Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Iris Wipe` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createIrisWipe(CreateIrisWipeOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createIrisWipe(new CreateIrisWipeRequest()
            .center(options.center)
            .feather(options.feather)
            .innerRadius(options.innerRadius)
            .outerRadius(options.outerRadius)
            .points(options.points)
            .rotation(options.rotation)
            .useInnerRadius(options.useInnerRadius));
    }

    /**
     * Create a configured `Light Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Completion [range 0..100].
     * @param center Center.
     * @param intensity Intensity [range 0..1000].
     * @param shape Shape (0: Doors, 1: Round, 2: Square).
     * @param direction Direction.
     * @param colorFromSource Color from Source.
     * @param color Color.
     * @param reverse Reverse Transition.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLightWipe(Double completion, Vector2 center, Double intensity, Long shape, Double direction, Boolean colorFromSource, Color4 color, Boolean reverse) throws ApiException {
        return createLightWipe(CreateLightWipeOptions.builder().completion(completion).center(center).intensity(intensity).shape(shape).direction(direction).colorFromSource(colorFromSource).color(color).reverse(reverse).build());
    }

    /**
     * Create a configured `Light Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Light Wipe` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLightWipe(CreateLightWipeOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createLightWipe(new CreateLightWipeRequest()
            .center(options.center)
            .color(options.color)
            .colorFromSource(options.colorFromSource)
            .completion(options.completion)
            .direction(options.direction)
            .intensity(options.intensity)
            .reverse(options.reverse)
            .shape(options.shape));
    }

    /**
     * Create a configured `Line Sweep` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Completion [range 0..100].
     * @param direction Direction.
     * @param thickness Thickness [range 1..500].
     * @param slant Slant [range -500..500].
     * @param flipDirection Flip Direction.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLineSweep(Double completion, Double direction, Double thickness, Double slant, Boolean flipDirection) throws ApiException {
        return createLineSweep(CreateLineSweepOptions.builder().completion(completion).direction(direction).thickness(thickness).slant(slant).flipDirection(flipDirection).build());
    }

    /**
     * Create a configured `Line Sweep` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Line Sweep` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLineSweep(CreateLineSweepOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createLineSweep(new CreateLineSweepRequest()
            .completion(options.completion)
            .direction(options.direction)
            .flipDirection(options.flipDirection)
            .slant(options.slant)
            .thickness(options.thickness));
    }

    /**
     * Create a configured `Linear Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Transition Completion [range 0..100].
     * @param angle Wipe Angle.
     * @param feather Feather [range 0..32000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLinearWipe(Double completion, Double angle, Double feather) throws ApiException {
        return createLinearWipe(CreateLinearWipeOptions.builder().completion(completion).angle(angle).feather(feather).build());
    }

    /**
     * Create a configured `Linear Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Linear Wipe` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLinearWipe(CreateLinearWipeOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createLinearWipe(new CreateLinearWipeRequest()
            .angle(options.angle)
            .completion(options.completion)
            .feather(options.feather));
    }

    /**
     * Create a configured `Luminance Image Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Completion [range 0..100].
     * @param borderSoftness Border Softness [range 0..100].
     * @param autoSoftness Auto Softness.
     * @param layer Layer.
     * @param property Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Saturation).
     * @param blur Blur [range 0..200].
     * @param inverseGradient Inverse Gradient.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLuminanceImageWipe(Double completion, Double borderSoftness, Boolean autoSoftness, Integer layer, Long property, Double blur, Boolean inverseGradient) throws ApiException {
        return createLuminanceImageWipe(CreateLuminanceImageWipeOptions.builder().completion(completion).borderSoftness(borderSoftness).autoSoftness(autoSoftness).layer(layer).property(property).blur(blur).inverseGradient(inverseGradient).build());
    }

    /**
     * Create a configured `Luminance Image Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Luminance Image Wipe` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLuminanceImageWipe(CreateLuminanceImageWipeOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createLuminanceImageWipe(new CreateLuminanceImageWipeRequest()
            .autoSoftness(options.autoSoftness)
            .blur(options.blur)
            .borderSoftness(options.borderSoftness)
            .completion(options.completion)
            .inverseGradient(options.inverseGradient)
            .layer(options.layer)
            .property(options.property));
    }

    /**
     * Create a configured `Radial Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Completion [range 0..100].
     * @param center Center.
     * @param reverse Reverse Transition.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRadialScaleWipe(Double completion, Vector2 center, Boolean reverse) throws ApiException {
        return createRadialScaleWipe(CreateRadialScaleWipeOptions.builder().completion(completion).center(center).reverse(reverse).build());
    }

    /**
     * Create a configured `Radial Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Scale Wipe` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRadialScaleWipe(CreateRadialScaleWipeOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createRadialScaleWipe(new CreateRadialScaleWipeRequest()
            .center(options.center)
            .completion(options.completion)
            .reverse(options.reverse));
    }

    /**
     * Create a configured `Radial Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Transition Completion [range 0..100].
     * @param startAngle Start Angle.
     * @param center Wipe Center.
     * @param wipe Wipe (0: Clockwise, 1: Counterclockwise, 2: Both).
     * @param feather Feather [range 0..32000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRadialWipe(Double completion, Double startAngle, Vector2 center, Long wipe, Double feather) throws ApiException {
        return createRadialWipe(CreateRadialWipeOptions.builder().completion(completion).startAngle(startAngle).center(center).wipe(wipe).feather(feather).build());
    }

    /**
     * Create a configured `Radial Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Wipe` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRadialWipe(CreateRadialWipeOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createRadialWipe(new CreateRadialWipeRequest()
            .center(options.center)
            .completion(options.completion)
            .feather(options.feather)
            .startAngle(options.startAngle)
            .wipe(options.wipe));
    }

    /**
     * Create a configured `Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param stretch Stretch [range 0..1000].
     * @param center Center.
     * @param direction Direction.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createScaleWipe(Double stretch, Vector2 center, Double direction) throws ApiException {
        return createScaleWipe(CreateScaleWipeOptions.builder().stretch(stretch).center(center).direction(direction).build());
    }

    /**
     * Create a configured `Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Scale Wipe` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createScaleWipe(CreateScaleWipeOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createScaleWipe(new CreateScaleWipeRequest()
            .center(options.center)
            .direction(options.direction)
            .stretch(options.stretch));
    }

    /**
     * Create a configured `Serrated Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Completion [range 0..100].
     * @param center Center.
     * @param direction Direction.
     * @param height Height [range 0..100].
     * @param width Width [range 1..1000].
     * @param shape Shape (0: Spikes, 1: RoboJaw, 2: Block, 3: Waves).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSerratedWipe(Double completion, Vector2 center, Double direction, Double height, Double width, Long shape) throws ApiException {
        return createSerratedWipe(CreateSerratedWipeOptions.builder().completion(completion).center(center).direction(direction).height(height).width(width).shape(shape).build());
    }

    /**
     * Create a configured `Serrated Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Serrated Wipe` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSerratedWipe(CreateSerratedWipeOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createSerratedWipe(new CreateSerratedWipeRequest()
            .center(options.center)
            .completion(options.completion)
            .direction(options.direction)
            .height(options.height)
            .shape(options.shape)
            .width(options.width));
    }

    /**
     * Create a configured `Twist Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Completion [range 0..100].
     * @param backside Backside.
     * @param shading Shading.
     * @param center Center.
     * @param axis Axis.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTwistWipe(Double completion, Integer backside, Boolean shading, Vector2 center, Double axis) throws ApiException {
        return createTwistWipe(CreateTwistWipeOptions.builder().completion(completion).backside(backside).shading(shading).center(center).axis(axis).build());
    }

    /**
     * Create a configured `Twist Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Twist Wipe` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTwistWipe(CreateTwistWipeOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createTwistWipe(new CreateTwistWipeRequest()
            .axis(options.axis)
            .backside(options.backside)
            .center(options.center)
            .completion(options.completion)
            .shading(options.shading));
    }

    /**
     * Create a configured `Venetian Blinds` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Transition Completion [range 0..100].
     * @param direction Direction.
     * @param width Width [range 1..32000].
     * @param feather Feather [range 0..32000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVenetianBlinds(Double completion, Double direction, Double width, Double feather) throws ApiException {
        return createVenetianBlinds(CreateVenetianBlindsOptions.builder().completion(completion).direction(direction).width(width).feather(feather).build());
    }

    /**
     * Create a configured `Venetian Blinds` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Venetian Blinds` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVenetianBlinds(CreateVenetianBlindsOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createVenetianBlinds(new CreateVenetianBlindsRequest()
            .completion(options.completion)
            .direction(options.direction)
            .feather(options.feather)
            .width(options.width));
    }

    /**
     * Create a configured `Warp Dissolve` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Completion [range 0..100].
     * @param layerToReveal Layer to Reveal.
     * @param reactorLayer Reactor Layer.
     * @param reactor Reactor (0: Brightness, 1: Contrast Differences, 2: Local Differences).
     * @param smoothness Smoothness [range 0..200].
     * @param warpAmount Warp Amount [range -1000..1000].
     * @param warpDirection Warp Direction (0: Joint, 1: Opposing, 2: Twisting).
     * @param blendSpan Blend Span [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWarpDissolve(Double completion, Integer layerToReveal, Integer reactorLayer, Long reactor, Double smoothness, Double warpAmount, Long warpDirection, Double blendSpan) throws ApiException {
        return createWarpDissolve(CreateWarpDissolveOptions.builder().completion(completion).layerToReveal(layerToReveal).reactorLayer(reactorLayer).reactor(reactor).smoothness(smoothness).warpAmount(warpAmount).warpDirection(warpDirection).blendSpan(blendSpan).build());
    }

    /**
     * Create a configured `Warp Dissolve` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Warp Dissolve` Transition effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWarpDissolve(CreateWarpDissolveOptions options) throws ApiException {
        return new TransitionEffectsAPI(configuration()).createWarpDissolve(new CreateWarpDissolveRequest()
            .blendSpan(options.blendSpan)
            .completion(options.completion)
            .layerToReveal(options.layerToReveal)
            .reactor(options.reactor)
            .reactorLayer(options.reactorLayer)
            .smoothness(options.smoothness)
            .warpAmount(options.warpAmount)
            .warpDirection(options.warpDirection));
    }
}
