import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { SimulationEffectsAPI } from '../../../../api/effects/SimulationEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CreateBallGridOptions, CreateBubblesOptions, CreateCardDanceOptions, CreateCausticsOptions, CreateFoamOptions, CreateLiquidParticlesOptions, CreateParticleEmitter2DOptions, CreateParticleEmitter3DOptions, CreateParticlePlaygroundOptions, CreatePixelScatterOptions, CreatePixelShatterOptions, CreateRainfallOptions, CreateShatterOptions, CreateSnowfallOptions, CreateStarfieldOptions, CreateSurfaceFibersOptions, CreateWaterRipplesOptions, CreateWaveWorldOptions } from '../../../options';
import { isCreateBallGridOptions, isCreateBubblesOptions, isCreateCardDanceOptions, isCreateCausticsOptions, isCreateFoamOptions, isCreateLiquidParticlesOptions, isCreateParticleEmitter2DOptions, isCreateParticleEmitter3DOptions, isCreateParticlePlaygroundOptions, isCreatePixelScatterOptions, isCreatePixelShatterOptions, isCreateRainfallOptions, isCreateShatterOptions, isCreateSnowfallOptions, isCreateStarfieldOptions, isCreateSurfaceFibersOptions, isCreateWaterRipplesOptions, isCreateWaveWorldOptions } from '../../../options';

/**
 * The stateless osbClient `SimulationEffects` base client.
 */
export abstract class SimulationEffects {
    /** The stateless native bridge configuration resolved by the `SimulationEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `SimulationEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `SimulationEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `SimulationEffects` must be bound to a stateless native bridge.');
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
     * @returns The configured effect model
     */
    static createBallGrid(gridSpacing: number | null, ballSize: number | null, coloring: number | null, shading: number | null, scatter: number | null, scatterMotion: number | null, displace: number | null, displaceProperty: number | null, twistAngle: number | null, twistProperty: number | null, rotationAxis: number | null, rotation: number | null): Effect;
    /**
     * Create a configured `Ball Grid` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Ball Grid` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createBallGrid(options: CreateBallGridOptions): Effect;
    /**
     * Create a configured `Ball Grid` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Ball Grid` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createBallGrid(...args: unknown[]): Effect {
        const options: CreateBallGridOptions =
            args.length === 1 && isCreateBallGridOptions(args[0])
            ? args[0]
            : args.length === 12
            ? ({ gridSpacing: args[0], ballSize: args[1], coloring: args[2], shading: args[3], scatter: args[4], scatterMotion: args[5], displace: args[6], displaceProperty: args[7], twistAngle: args[8], twistProperty: args[9], rotationAxis: args[10], rotation: args[11] } as CreateBallGridOptions)
            : (() => {
                  throw new TypeError(`createBallGrid: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createBallGrid(options));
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
     * @returns The configured effect model
     */
    static createBubbles(bubbleAmount: number | null, bubbleSpeed: number | null, wobbleAmplitude: number | null, wobbleFrequency: number | null, bubbleSize: number | null, reflectionType: number | null, shadingType: number | null): Effect;
    /**
     * Create a configured `Bubbles` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bubbles` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createBubbles(options: CreateBubblesOptions): Effect;
    /**
     * Create a configured `Bubbles` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bubbles` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createBubbles(...args: unknown[]): Effect {
        const options: CreateBubblesOptions =
            args.length === 1 && isCreateBubblesOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ bubbleAmount: args[0], bubbleSpeed: args[1], wobbleAmplitude: args[2], wobbleFrequency: args[3], bubbleSize: args[4], reflectionType: args[5], shadingType: args[6] } as CreateBubblesOptions)
            : (() => {
                  throw new TypeError(`createBubbles: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createBubbles(options));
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
     * @returns The configured effect model
     */
    static createCardDance(rowsColumns: number | null, rows: number | null, columns: number | null, backLayer: number | null, gradientLayer1: number | null, gradientLayer2: number | null, rotationOrder: number | null, transformationOrder: number | null, xPositionXPosSource: number | null, xPositionXPosMultiplier: number | null, xPositionXPosOffset: number | null, yPositionYPosSource: number | null, yPositionYPosMultiplier: number | null, yPositionYPosOffset: number | null, zPositionZPosSource: number | null, zPositionZPosMultiplier: number | null, zPositionZPosOffset: number | null, xRotationXRotSource: number | null, xRotationXRotMultiplier: number | null, xRotationXRotOffset: number | null, yRotationYRotSource: number | null, yRotationYRotMultiplier: number | null, yRotationYRotOffset: number | null, zRotationZRotSource: number | null, zRotationZRotMultiplier: number | null, zRotationZRotOffset: number | null, xScaleXScaleSource: number | null, xScaleXScaleMultiplier: number | null, xScaleXScaleOffset: number | null, yScaleYScaleSource: number | null, yScaleYScaleMultiplier: number | null, yScaleYScaleOffset: number | null, cameraSystem: number | null, cameraPositionXRotation: number | null, cameraPositionYRotation: number | null, cameraPositionZRotation: number | null, cameraPositionXyPosition: Vector2 | null, cameraPositionCameraZ: number | null, cameraPositionFocalLength: number | null, cameraPositionTransformOrder: number | null, cornerPinsUpperLeftCorner: Vector2 | null, cornerPinsUpperRightCorner: Vector2 | null, cornerPinsLowerLeftCorner: Vector2 | null, cornerPinsLowerRightCorner: Vector2 | null, cornerPinsAutoFocalLength: boolean | null, cornerPinsFocalLength: number | null, lightingLightType: number | null, lightingLightIntensity: number | null, lightingLightColor: Color4 | null, lightingLightPosition: Vector2 | null, lightingLightDepth: number | null, lightingAmbientLight: number | null, materialDiffuse: number | null, materialSpecular: number | null, materialHighlightSharpness: number | null): Effect;
    /**
     * Create a configured `Card Dance` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Card Dance` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createCardDance(options: CreateCardDanceOptions): Effect;
    /**
     * Create a configured `Card Dance` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Card Dance` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createCardDance(...args: unknown[]): Effect {
        const options: CreateCardDanceOptions =
            args.length === 1 && isCreateCardDanceOptions(args[0])
            ? args[0]
            : args.length === 55
            ? ({ rowsColumns: args[0], rows: args[1], columns: args[2], backLayer: args[3], gradientLayer1: args[4], gradientLayer2: args[5], rotationOrder: args[6], transformationOrder: args[7], xPositionXPosSource: args[8], xPositionXPosMultiplier: args[9], xPositionXPosOffset: args[10], yPositionYPosSource: args[11], yPositionYPosMultiplier: args[12], yPositionYPosOffset: args[13], zPositionZPosSource: args[14], zPositionZPosMultiplier: args[15], zPositionZPosOffset: args[16], xRotationXRotSource: args[17], xRotationXRotMultiplier: args[18], xRotationXRotOffset: args[19], yRotationYRotSource: args[20], yRotationYRotMultiplier: args[21], yRotationYRotOffset: args[22], zRotationZRotSource: args[23], zRotationZRotMultiplier: args[24], zRotationZRotOffset: args[25], xScaleXScaleSource: args[26], xScaleXScaleMultiplier: args[27], xScaleXScaleOffset: args[28], yScaleYScaleSource: args[29], yScaleYScaleMultiplier: args[30], yScaleYScaleOffset: args[31], cameraSystem: args[32], cameraPositionXRotation: args[33], cameraPositionYRotation: args[34], cameraPositionZRotation: args[35], cameraPositionXyPosition: args[36], cameraPositionCameraZ: args[37], cameraPositionFocalLength: args[38], cameraPositionTransformOrder: args[39], cornerPinsUpperLeftCorner: args[40], cornerPinsUpperRightCorner: args[41], cornerPinsLowerLeftCorner: args[42], cornerPinsLowerRightCorner: args[43], cornerPinsAutoFocalLength: args[44], cornerPinsFocalLength: args[45], lightingLightType: args[46], lightingLightIntensity: args[47], lightingLightColor: args[48], lightingLightPosition: args[49], lightingLightDepth: args[50], lightingAmbientLight: args[51], materialDiffuse: args[52], materialSpecular: args[53], materialHighlightSharpness: args[54] } as CreateCardDanceOptions)
            : (() => {
                  throw new TypeError(`createCardDance: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createCardDance(options));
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
     * @returns The configured effect model
     */
    static createCaustics(bottomBottom: number | null, bottomScaling: number | null, bottomRepeatMode: number | null, bottomBottomSizeDiffers: number | null, bottomBlur: number | null, waterWaterSurface: number | null, waterWaveHeight: number | null, waterSmoothing: number | null, waterWaterDepth: number | null, waterRefractiveIndex: number | null, waterSurfaceColor: Color4 | null, waterSurfaceOpacity: number | null, waterCausticsStrength: number | null, skySky: number | null, skyScaling: number | null, skyRepeatMode: number | null, skySkySizeDiffers: number | null, skyIntensity: number | null, skyConvergence: number | null, lightingLightType: number | null, lightingLightIntensity: number | null, lightingLightColor: Color4 | null, lightingLightPosition: Vector2 | null, lightingLightHeight: number | null, lightingAmbientLight: number | null, materialDiffuse: number | null, materialSpecular: number | null, materialHighlightSharpness: number | null): Effect;
    /**
     * Create a configured `Caustics` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Caustics` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createCaustics(options: CreateCausticsOptions): Effect;
    /**
     * Create a configured `Caustics` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Caustics` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createCaustics(...args: unknown[]): Effect {
        const options: CreateCausticsOptions =
            args.length === 1 && isCreateCausticsOptions(args[0])
            ? args[0]
            : args.length === 28
            ? ({ bottomBottom: args[0], bottomScaling: args[1], bottomRepeatMode: args[2], bottomBottomSizeDiffers: args[3], bottomBlur: args[4], waterWaterSurface: args[5], waterWaveHeight: args[6], waterSmoothing: args[7], waterWaterDepth: args[8], waterRefractiveIndex: args[9], waterSurfaceColor: args[10], waterSurfaceOpacity: args[11], waterCausticsStrength: args[12], skySky: args[13], skyScaling: args[14], skyRepeatMode: args[15], skySkySizeDiffers: args[16], skyIntensity: args[17], skyConvergence: args[18], lightingLightType: args[19], lightingLightIntensity: args[20], lightingLightColor: args[21], lightingLightPosition: args[22], lightingLightHeight: args[23], lightingAmbientLight: args[24], materialDiffuse: args[25], materialSpecular: args[26], materialHighlightSharpness: args[27] } as CreateCausticsOptions)
            : (() => {
                  throw new TypeError(`createCaustics: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createCaustics(options));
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
     * @returns The configured effect model
     */
    static createFoam(view: number | null, producerProducerPoint: Vector2 | null, producerProducerXSize: number | null, producerProducerYSize: number | null, producerProducerOrientation: number | null, producerZoomProducerPoint: boolean | null, producerProductionRate: number | null, bubblesSize: number | null, bubblesSizeVariance: number | null, bubblesLifespan: number | null, bubblesGrowthSpeed: number | null, bubblesStrength: number | null, physicsInitialSpeed: number | null, physicsInitialDirection: number | null, physicsWindSpeed: number | null, physicsWindDirection: number | null, physicsTurbulence: number | null, physicsWobbleAmount: number | null, physicsRepulsion: number | null, physicsPopVelocity: number | null, physicsViscosity: number | null, physicsStickiness: number | null, zoom: number | null, universeSize: number | null, renderingBlendMode: number | null, renderingBubbleTexture: number | null, renderingBubbleTextureLayer: number | null, renderingBubbleOrientation: number | null, renderingEnvironmentMap: number | null, renderingReflectionStrength: number | null, renderingReflectionConvergence: number | null, flowMapFlowMap: number | null, flowMapFlowMapSteepness: number | null, flowMapFlowMapFits: number | null, flowMapSimulationQuality: number | null, randomSeed: number | null): Effect;
    /**
     * Create a configured `Foam` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Foam` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createFoam(options: CreateFoamOptions): Effect;
    /**
     * Create a configured `Foam` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Foam` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createFoam(...args: unknown[]): Effect {
        const options: CreateFoamOptions =
            args.length === 1 && isCreateFoamOptions(args[0])
            ? args[0]
            : args.length === 36
            ? ({ view: args[0], producerProducerPoint: args[1], producerProducerXSize: args[2], producerProducerYSize: args[3], producerProducerOrientation: args[4], producerZoomProducerPoint: args[5], producerProductionRate: args[6], bubblesSize: args[7], bubblesSizeVariance: args[8], bubblesLifespan: args[9], bubblesGrowthSpeed: args[10], bubblesStrength: args[11], physicsInitialSpeed: args[12], physicsInitialDirection: args[13], physicsWindSpeed: args[14], physicsWindDirection: args[15], physicsTurbulence: args[16], physicsWobbleAmount: args[17], physicsRepulsion: args[18], physicsPopVelocity: args[19], physicsViscosity: args[20], physicsStickiness: args[21], zoom: args[22], universeSize: args[23], renderingBlendMode: args[24], renderingBubbleTexture: args[25], renderingBubbleTextureLayer: args[26], renderingBubbleOrientation: args[27], renderingEnvironmentMap: args[28], renderingReflectionStrength: args[29], renderingReflectionConvergence: args[30], flowMapFlowMap: args[31], flowMapFlowMapSteepness: args[32], flowMapFlowMapFits: args[33], flowMapSimulationQuality: args[34], randomSeed: args[35] } as CreateFoamOptions)
            : (() => {
                  throw new TypeError(`createFoam: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createFoam(options));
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
     * @returns The configured effect model
     */
    static createLiquidParticles(radiusX: number | null, radiusY: number | null, producer: Vector2 | null, direction: number | null, velocity: number | null, birthRate: number | null, longevity: number | null, gravity: number | null, resistance: number | null, extra: number | null, animation: number | null, blobInfluence: number | null, influenceMap: number | null, blobBirthSize: number | null, blobDeathSize: number | null, lightUsing: number | null, lightLightIntensity: number | null, lightLightColor: Color4 | null, lightLightType: number | null, lightLightHeight: number | null, lightLightPosition: Vector2 | null, lightLightDirection: number | null, shadingAmbient: number | null, shadingDiffuse: number | null, shadingSpecular: number | null, shadingRoughness: number | null, shadingMetal: number | null, shadingMaterialOpacity: number | null): Effect;
    /**
     * Create a configured `Liquid Particles` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Liquid Particles` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createLiquidParticles(options: CreateLiquidParticlesOptions): Effect;
    /**
     * Create a configured `Liquid Particles` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Liquid Particles` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createLiquidParticles(...args: unknown[]): Effect {
        const options: CreateLiquidParticlesOptions =
            args.length === 1 && isCreateLiquidParticlesOptions(args[0])
            ? args[0]
            : args.length === 28
            ? ({ radiusX: args[0], radiusY: args[1], producer: args[2], direction: args[3], velocity: args[4], birthRate: args[5], longevity: args[6], gravity: args[7], resistance: args[8], extra: args[9], animation: args[10], blobInfluence: args[11], influenceMap: args[12], blobBirthSize: args[13], blobDeathSize: args[14], lightUsing: args[15], lightLightIntensity: args[16], lightLightColor: args[17], lightLightType: args[18], lightLightHeight: args[19], lightLightPosition: args[20], lightLightDirection: args[21], shadingAmbient: args[22], shadingDiffuse: args[23], shadingSpecular: args[24], shadingRoughness: args[25], shadingMetal: args[26], shadingMaterialOpacity: args[27] } as CreateLiquidParticlesOptions)
            : (() => {
                  throw new TypeError(`createLiquidParticles: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createLiquidParticles(options));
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
     * @returns The configured effect model
     */
    static createParticleEmitter2D(birthRate: number | null, longevity: number | null, producerPosition: Vector2 | null, producerRadiusX: number | null, producerRadiusY: number | null, physicsAnimation: number | null, physicsVelocity: number | null, physicsInheritVelocity: number | null, physicsGravity: number | null, physicsResistance: number | null, physicsDirection: number | null, physicsExtra: number | null, particleParticleType: number | null, particleBirthSize: number | null, particleDeathSize: number | null, particleSizeVariation: number | null, particleOpacityMap: number | null, particleMaxOpacity: number | null, particleSourceAlphaInheritance: boolean | null, particleColorMap: number | null, particleBirthColor: Color4 | null, particleDeathColor: Color4 | null, particleTransferMode: number | null, randomSeed: number | null): Effect;
    /**
     * Create a configured `Particle Emitter 2D` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Particle Emitter 2D` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createParticleEmitter2D(options: CreateParticleEmitter2DOptions): Effect;
    /**
     * Create a configured `Particle Emitter 2D` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Particle Emitter 2D` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createParticleEmitter2D(...args: unknown[]): Effect {
        const options: CreateParticleEmitter2DOptions =
            args.length === 1 && isCreateParticleEmitter2DOptions(args[0])
            ? args[0]
            : args.length === 24
            ? ({ birthRate: args[0], longevity: args[1], producerPosition: args[2], producerRadiusX: args[3], producerRadiusY: args[4], physicsAnimation: args[5], physicsVelocity: args[6], physicsInheritVelocity: args[7], physicsGravity: args[8], physicsResistance: args[9], physicsDirection: args[10], physicsExtra: args[11], particleParticleType: args[12], particleBirthSize: args[13], particleDeathSize: args[14], particleSizeVariation: args[15], particleOpacityMap: args[16], particleMaxOpacity: args[17], particleSourceAlphaInheritance: args[18], particleColorMap: args[19], particleBirthColor: args[20], particleDeathColor: args[21], particleTransferMode: args[22], randomSeed: args[23] } as CreateParticleEmitter2DOptions)
            : (() => {
                  throw new TypeError(`createParticleEmitter2D: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createParticleEmitter2D(options));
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
     * @returns The configured effect model
     */
    static createParticleEmitter3D(birthRate: number | null, longevity: number | null, producerProducerX: number | null, producerProducerY: number | null, producerProducerZ: number | null, producerRadiusX: number | null, producerRadiusY: number | null, producerRadiusZ: number | null, physicsAnimation: number | null, physicsVelocity: number | null, physicsInheritVelocity: number | null, physicsGravity: number | null, physicsResistance: number | null, physicsExtra: number | null, physicsExtraAngle: number | null, physicsFloorFloorPosition: number | null, physicsFloorParticleVisibility: number | null, physicsFloorRenderAnimation: boolean | null, physicsFloorFloorAction: number | null, physicsFloorBounciness: number | null, physicsFloorRandomBounciness: number | null, physicsFloorBounceSpread: number | null, physicsDirectionAxisAxisX: number | null, physicsDirectionAxisAxisY: number | null, physicsDirectionAxisAxisZ: number | null, physicsGravityVectorGravityX: number | null, physicsGravityVectorGravityY: number | null, physicsGravityVectorGravityZ: number | null, particleParticleType: number | null, particleTextureTextureLayer: number | null, particleTextureScatter: number | null, particleTextureTextureTime: number | null, particleTextureAlignToDirection: boolean | null, particleRotationSpeed: number | null, particleRotationInitial: number | null, particleRotationInitialVariation: number | null, particleRotationSpeedVariation: number | null, particleRotationAxis: number | null, particleBirthSize: number | null, particleDeathSize: number | null, particleSizeVariation: number | null, particleMaxOpacity: number | null, particleOpacityMap: number | null, particleColorMap: number | null, particleBirthColor: Color4 | null, particleDeathColor: Color4 | null, particleCustomColorMapColorAtBirth: Color4 | null, particleCustomColorMapColorAt25: Color4 | null, particleCustomColorMapColorAt50: Color4 | null, particleCustomColorMapColorAt75: Color4 | null, particleCustomColorMapColorAtDeath: Color4 | null, particleVolumeShade: number | null, particleTransferMode: number | null, extrasEffectCameraDistance: number | null, extrasEffectCameraRotationX: number | null, extrasEffectCameraRotationY: number | null, extrasEffectCameraRotationZ: number | null, extrasEffectCameraFov: number | null, extrasDepthCueType: number | null, extrasDepthCueDistance: number | null, extrasDepthCueFogColor: Color4 | null, extrasLightDirectionLightX: number | null, extrasLightDirectionLightY: number | null, extrasLightDirectionLightZ: number | null, extrasHoldParticleRelease: boolean | null, extrasCompositeWithOriginal: boolean | null, extrasRandomSeed: number | null): Effect;
    /**
     * Create a configured `Particle Emitter 3D` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Particle Emitter 3D` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createParticleEmitter3D(options: CreateParticleEmitter3DOptions): Effect;
    /**
     * Create a configured `Particle Emitter 3D` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Particle Emitter 3D` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createParticleEmitter3D(...args: unknown[]): Effect {
        const options: CreateParticleEmitter3DOptions =
            args.length === 1 && isCreateParticleEmitter3DOptions(args[0])
            ? args[0]
            : args.length === 67
            ? ({ birthRate: args[0], longevity: args[1], producerProducerX: args[2], producerProducerY: args[3], producerProducerZ: args[4], producerRadiusX: args[5], producerRadiusY: args[6], producerRadiusZ: args[7], physicsAnimation: args[8], physicsVelocity: args[9], physicsInheritVelocity: args[10], physicsGravity: args[11], physicsResistance: args[12], physicsExtra: args[13], physicsExtraAngle: args[14], physicsFloorFloorPosition: args[15], physicsFloorParticleVisibility: args[16], physicsFloorRenderAnimation: args[17], physicsFloorFloorAction: args[18], physicsFloorBounciness: args[19], physicsFloorRandomBounciness: args[20], physicsFloorBounceSpread: args[21], physicsDirectionAxisAxisX: args[22], physicsDirectionAxisAxisY: args[23], physicsDirectionAxisAxisZ: args[24], physicsGravityVectorGravityX: args[25], physicsGravityVectorGravityY: args[26], physicsGravityVectorGravityZ: args[27], particleParticleType: args[28], particleTextureTextureLayer: args[29], particleTextureScatter: args[30], particleTextureTextureTime: args[31], particleTextureAlignToDirection: args[32], particleRotationSpeed: args[33], particleRotationInitial: args[34], particleRotationInitialVariation: args[35], particleRotationSpeedVariation: args[36], particleRotationAxis: args[37], particleBirthSize: args[38], particleDeathSize: args[39], particleSizeVariation: args[40], particleMaxOpacity: args[41], particleOpacityMap: args[42], particleColorMap: args[43], particleBirthColor: args[44], particleDeathColor: args[45], particleCustomColorMapColorAtBirth: args[46], particleCustomColorMapColorAt25: args[47], particleCustomColorMapColorAt50: args[48], particleCustomColorMapColorAt75: args[49], particleCustomColorMapColorAtDeath: args[50], particleVolumeShade: args[51], particleTransferMode: args[52], extrasEffectCameraDistance: args[53], extrasEffectCameraRotationX: args[54], extrasEffectCameraRotationY: args[55], extrasEffectCameraRotationZ: args[56], extrasEffectCameraFov: args[57], extrasDepthCueType: args[58], extrasDepthCueDistance: args[59], extrasDepthCueFogColor: args[60], extrasLightDirectionLightX: args[61], extrasLightDirectionLightY: args[62], extrasLightDirectionLightZ: args[63], extrasHoldParticleRelease: args[64], extrasCompositeWithOriginal: args[65], extrasRandomSeed: args[66] } as CreateParticleEmitter3DOptions)
            : (() => {
                  throw new TypeError(`createParticleEmitter3D: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createParticleEmitter3D(options));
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
     * @returns The configured effect model
     */
    static createParticlePlayground(optionsCannonText: string | null, optionsGridText: string | null, optionsAutoOrientRotation: boolean | null, cannonCannonPosition: Vector2 | null, cannonBarrelRadius: number | null, cannonParticlesPerSecond: number | null, cannonBarrelAngle: number | null, cannonDirectionRandomSpread: number | null, cannonVelocity: number | null, cannonVelocityRandomSpread: number | null, cannonCannonColor: Color4 | null, cannonCannonParticleRadius: number | null, gridGridPosition: Vector2 | null, gridGridWidth: number | null, gridGridHeight: number | null, gridParticlesAcross: number | null, gridParticlesDown: number | null, gridGridColor: Color4 | null, gridGridParticleRadius: number | null, layerExploderExplodeLayer: number | null, layerExploderRadiusOfNewParticles: number | null, layerExploderVelocityDispersion: number | null, particleExploderRadiusOfNewParticles: number | null, particleExploderVelocityDispersion: number | null, particleExploderAffectsParticlesFrom: number | null, particleExploderAffectsSelectionMap: number | null, particleExploderAffectsCharacters: string | null, particleExploderAffectsOlderYoungerThan: number | null, particleExploderAffectsAgeFeather: number | null, layerMapLayerMapLayer: number | null, layerMapTimeOffsetType: number | null, layerMapTimeOffset: number | null, layerMapAffectsParticlesFrom: number | null, layerMapAffectsSelectionMap: number | null, layerMapAffectsCharacters: string | null, layerMapAffectsOlderYoungerThan: number | null, layerMapAffectsAgeFeather: number | null, gravityGravityForce: number | null, gravityGravityForceRandomSpread: number | null, gravityGravityDirection: number | null, gravityAffectsParticlesFrom: number | null, gravityAffectsSelectionMap: number | null, gravityAffectsCharacters: string | null, gravityAffectsOlderYoungerThan: number | null, gravityAffectsAgeFeather: number | null, repelRepelForce: number | null, repelRepelForceRadius: number | null, repelRepellerParticlesFrom: number | null, repelRepellerSelectionMap: number | null, repelRepellerCharacters: string | null, repelRepellerOlderYoungerThan: number | null, repelRepellerAgeFeather: number | null, repelAffectsParticlesFrom: number | null, repelAffectsSelectionMap: number | null, repelAffectsCharacters: string | null, repelAffectsOlderYoungerThan: number | null, repelAffectsAgeFeather: number | null, wallWallBoundary: number | null, wallAffectsParticlesFrom: number | null, wallAffectsSelectionMap: number | null, wallAffectsCharacters: string | null, wallAffectsOlderYoungerThan: number | null, wallAffectsAgeFeather: number | null, persistentPropertyMapperUseLayerAsMap: number | null, persistentPropertyMapperMapRedTo: number | null, persistentPropertyMapperRedMin: number | null, persistentPropertyMapperRedMax: number | null, persistentPropertyMapperMapGreenTo: number | null, persistentPropertyMapperGreenMin: number | null, persistentPropertyMapperGreenMax: number | null, persistentPropertyMapperMapBlueTo: number | null, persistentPropertyMapperBlueMin: number | null, persistentPropertyMapperBlueMax: number | null, persistentPropertyMapperAffectsParticlesFrom: number | null, persistentPropertyMapperAffectsSelectionMap: number | null, persistentPropertyMapperAffectsCharacters: string | null, persistentPropertyMapperAffectsOlderYoungerThan: number | null, persistentPropertyMapperAffectsAgeFeather: number | null, ephemeralPropertyMapperUseLayerAsMap: number | null, ephemeralPropertyMapperMapRedTo: number | null, ephemeralPropertyMapperRedOperator: number | null, ephemeralPropertyMapperRedMin: number | null, ephemeralPropertyMapperRedMax: number | null, ephemeralPropertyMapperMapGreenTo: number | null, ephemeralPropertyMapperGreenOperator: number | null, ephemeralPropertyMapperGreenMin: number | null, ephemeralPropertyMapperGreenMax: number | null, ephemeralPropertyMapperMapBlueTo: number | null, ephemeralPropertyMapperBlueOperator: number | null, ephemeralPropertyMapperBlueMin: number | null, ephemeralPropertyMapperBlueMax: number | null, ephemeralPropertyMapperAffectsParticlesFrom: number | null, ephemeralPropertyMapperAffectsSelectionMap: number | null, ephemeralPropertyMapperAffectsCharacters: string | null, ephemeralPropertyMapperAffectsOlderYoungerThan: number | null, ephemeralPropertyMapperAffectsAgeFeather: number | null, randomSeed: number | null): Effect;
    /**
     * Create a configured `Particle Playground` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Particle Playground` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createParticlePlayground(options: CreateParticlePlaygroundOptions): Effect;
    /**
     * Create a configured `Particle Playground` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Particle Playground` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createParticlePlayground(...args: unknown[]): Effect {
        const options: CreateParticlePlaygroundOptions =
            args.length === 1 && isCreateParticlePlaygroundOptions(args[0])
            ? args[0]
            : args.length === 97
            ? ({ optionsCannonText: args[0], optionsGridText: args[1], optionsAutoOrientRotation: args[2], cannonCannonPosition: args[3], cannonBarrelRadius: args[4], cannonParticlesPerSecond: args[5], cannonBarrelAngle: args[6], cannonDirectionRandomSpread: args[7], cannonVelocity: args[8], cannonVelocityRandomSpread: args[9], cannonCannonColor: args[10], cannonCannonParticleRadius: args[11], gridGridPosition: args[12], gridGridWidth: args[13], gridGridHeight: args[14], gridParticlesAcross: args[15], gridParticlesDown: args[16], gridGridColor: args[17], gridGridParticleRadius: args[18], layerExploderExplodeLayer: args[19], layerExploderRadiusOfNewParticles: args[20], layerExploderVelocityDispersion: args[21], particleExploderRadiusOfNewParticles: args[22], particleExploderVelocityDispersion: args[23], particleExploderAffectsParticlesFrom: args[24], particleExploderAffectsSelectionMap: args[25], particleExploderAffectsCharacters: args[26], particleExploderAffectsOlderYoungerThan: args[27], particleExploderAffectsAgeFeather: args[28], layerMapLayerMapLayer: args[29], layerMapTimeOffsetType: args[30], layerMapTimeOffset: args[31], layerMapAffectsParticlesFrom: args[32], layerMapAffectsSelectionMap: args[33], layerMapAffectsCharacters: args[34], layerMapAffectsOlderYoungerThan: args[35], layerMapAffectsAgeFeather: args[36], gravityGravityForce: args[37], gravityGravityForceRandomSpread: args[38], gravityGravityDirection: args[39], gravityAffectsParticlesFrom: args[40], gravityAffectsSelectionMap: args[41], gravityAffectsCharacters: args[42], gravityAffectsOlderYoungerThan: args[43], gravityAffectsAgeFeather: args[44], repelRepelForce: args[45], repelRepelForceRadius: args[46], repelRepellerParticlesFrom: args[47], repelRepellerSelectionMap: args[48], repelRepellerCharacters: args[49], repelRepellerOlderYoungerThan: args[50], repelRepellerAgeFeather: args[51], repelAffectsParticlesFrom: args[52], repelAffectsSelectionMap: args[53], repelAffectsCharacters: args[54], repelAffectsOlderYoungerThan: args[55], repelAffectsAgeFeather: args[56], wallWallBoundary: args[57], wallAffectsParticlesFrom: args[58], wallAffectsSelectionMap: args[59], wallAffectsCharacters: args[60], wallAffectsOlderYoungerThan: args[61], wallAffectsAgeFeather: args[62], persistentPropertyMapperUseLayerAsMap: args[63], persistentPropertyMapperMapRedTo: args[64], persistentPropertyMapperRedMin: args[65], persistentPropertyMapperRedMax: args[66], persistentPropertyMapperMapGreenTo: args[67], persistentPropertyMapperGreenMin: args[68], persistentPropertyMapperGreenMax: args[69], persistentPropertyMapperMapBlueTo: args[70], persistentPropertyMapperBlueMin: args[71], persistentPropertyMapperBlueMax: args[72], persistentPropertyMapperAffectsParticlesFrom: args[73], persistentPropertyMapperAffectsSelectionMap: args[74], persistentPropertyMapperAffectsCharacters: args[75], persistentPropertyMapperAffectsOlderYoungerThan: args[76], persistentPropertyMapperAffectsAgeFeather: args[77], ephemeralPropertyMapperUseLayerAsMap: args[78], ephemeralPropertyMapperMapRedTo: args[79], ephemeralPropertyMapperRedOperator: args[80], ephemeralPropertyMapperRedMin: args[81], ephemeralPropertyMapperRedMax: args[82], ephemeralPropertyMapperMapGreenTo: args[83], ephemeralPropertyMapperGreenOperator: args[84], ephemeralPropertyMapperGreenMin: args[85], ephemeralPropertyMapperGreenMax: args[86], ephemeralPropertyMapperMapBlueTo: args[87], ephemeralPropertyMapperBlueOperator: args[88], ephemeralPropertyMapperBlueMin: args[89], ephemeralPropertyMapperBlueMax: args[90], ephemeralPropertyMapperAffectsParticlesFrom: args[91], ephemeralPropertyMapperAffectsSelectionMap: args[92], ephemeralPropertyMapperAffectsCharacters: args[93], ephemeralPropertyMapperAffectsOlderYoungerThan: args[94], ephemeralPropertyMapperAffectsAgeFeather: args[95], randomSeed: args[96] } as CreateParticlePlaygroundOptions)
            : (() => {
                  throw new TypeError(`createParticlePlayground: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createParticlePlayground(options));
    }

    /**
     * Create a configured `Pixel Scatter` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param scatter Scatter [range 0..1000].
     * @param rightTwist Right Twist.
     * @param leftTwist Left Twist.
     * @param transferMode Transfer Mode (0: Composite, 1: Add).
     *
     * @returns The configured effect model
     */
    static createPixelScatter(scatter: number | null, rightTwist: number | null, leftTwist: number | null, transferMode: number | null): Effect;
    /**
     * Create a configured `Pixel Scatter` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Pixel Scatter` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createPixelScatter(options: CreatePixelScatterOptions): Effect;
    /**
     * Create a configured `Pixel Scatter` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Pixel Scatter` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createPixelScatter(...args: unknown[]): Effect {
        const options: CreatePixelScatterOptions =
            args.length === 1 && isCreatePixelScatterOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ scatter: args[0], rightTwist: args[1], leftTwist: args[2], transferMode: args[3] } as CreatePixelScatterOptions)
            : (() => {
                  throw new TypeError(`createPixelScatter: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createPixelScatter(options));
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
     * @returns The configured effect model
     */
    static createPixelShatter(force: number | null, gravity: number | null, spinning: number | null, forceCenter: Vector2 | null, directionRandomness: number | null, speedRandomness: number | null, gridSpacing: number | null, object: number | null, enableDepthSort: boolean | null, startTime: number | null): Effect;
    /**
     * Create a configured `Pixel Shatter` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Pixel Shatter` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createPixelShatter(options: CreatePixelShatterOptions): Effect;
    /**
     * Create a configured `Pixel Shatter` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Pixel Shatter` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createPixelShatter(...args: unknown[]): Effect {
        const options: CreatePixelShatterOptions =
            args.length === 1 && isCreatePixelShatterOptions(args[0])
            ? args[0]
            : args.length === 10
            ? ({ force: args[0], gravity: args[1], spinning: args[2], forceCenter: args[3], directionRandomness: args[4], speedRandomness: args[5], gridSpacing: args[6], object: args[7], enableDepthSort: args[8], startTime: args[9] } as CreatePixelShatterOptions)
            : (() => {
                  throw new TypeError(`createPixelShatter: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createPixelShatter(options));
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
     * @returns The configured effect model
     */
    static createRainfall(drops: number | null, size: number | null, sceneDepth: number | null, speed: number | null, wind: number | null, windVariation: number | null, spread: number | null, color: Color4 | null, opacity: number | null, backgroundReflectionInfluence: number | null, backgroundReflectionSpreadWidth: number | null, backgroundReflectionSpreadHeight: number | null, transferMode: number | null, compositeWithOriginal: boolean | null, extrasAppearance: number | null, extrasOffset: Vector2 | null, extrasGroundLevel: number | null, extrasEmbedDepth: number | null, extrasRandomSeed: number | null): Effect;
    /**
     * Create a configured `Rainfall` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Rainfall` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createRainfall(options: CreateRainfallOptions): Effect;
    /**
     * Create a configured `Rainfall` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Rainfall` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createRainfall(...args: unknown[]): Effect {
        const options: CreateRainfallOptions =
            args.length === 1 && isCreateRainfallOptions(args[0])
            ? args[0]
            : args.length === 19
            ? ({ drops: args[0], size: args[1], sceneDepth: args[2], speed: args[3], wind: args[4], windVariation: args[5], spread: args[6], color: args[7], opacity: args[8], backgroundReflectionInfluence: args[9], backgroundReflectionSpreadWidth: args[10], backgroundReflectionSpreadHeight: args[11], transferMode: args[12], compositeWithOriginal: args[13], extrasAppearance: args[14], extrasOffset: args[15], extrasGroundLevel: args[16], extrasEmbedDepth: args[17], extrasRandomSeed: args[18] } as CreateRainfallOptions)
            : (() => {
                  throw new TypeError(`createRainfall: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createRainfall(options));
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
     * @returns The configured effect model
     */
    static createShatter(view: number | null, render: number | null, shapePattern: number | null, shapeRepetitions: number | null, shapeDirection: number | null, shapeOrigin: Vector2 | null, shapeCustomShatterMap: number | null, shapeWhiteTilesFixed: boolean | null, shapeExtrusionDepth: number | null, force1Force1Position: Vector2 | null, force1Force1Depth: number | null, force1Force1Radius: number | null, force1Force1Strength: number | null, force2Force2Position: Vector2 | null, force2Force2Depth: number | null, force2Force2Radius: number | null, force2Force2Strength: number | null, physicsRotationSpeed: number | null, physicsTumbleAxis: number | null, physicsRandomness: number | null, physicsViscosity: number | null, physicsMassVariance: number | null, physicsGravity: number | null, physicsGravityDirection: number | null, physicsGravityInclination: number | null, gradientShatterThreshold: number | null, gradientGradientLayer: number | null, gradientInvertGradient: boolean | null, texturesColor: Color4 | null, texturesOpacity: number | null, texturesFrontMode: number | null, texturesSideMode: number | null, texturesBackMode: number | null, texturesFrontLayer: number | null, texturesSideLayer: number | null, texturesBackLayer: number | null, cameraSystem: number | null, cameraPositionXRotation: number | null, cameraPositionYRotation: number | null, cameraPositionZRotation: number | null, cameraPositionXyPosition: Vector2 | null, cameraPositionCameraZ: number | null, cameraPositionFocalLength: number | null, cameraPositionTransformOrder: number | null, cornerPinsUpperLeftCorner: Vector2 | null, cornerPinsUpperRightCorner: Vector2 | null, cornerPinsLowerLeftCorner: Vector2 | null, cornerPinsLowerRightCorner: Vector2 | null, cornerPinsAutoFocalLength: boolean | null, cornerPinsFocalLength: number | null, lightingLightType: number | null, lightingLightIntensity: number | null, lightingLightColor: Color4 | null, lightingLightPosition: Vector2 | null, lightingLightDepth: number | null, lightingAmbientLight: number | null, materialDiffuse: number | null, materialSpecular: number | null, materialHighlightSharpness: number | null, randomSeed: number | null): Effect;
    /**
     * Create a configured `Shatter` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Shatter` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createShatter(options: CreateShatterOptions): Effect;
    /**
     * Create a configured `Shatter` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Shatter` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createShatter(...args: unknown[]): Effect {
        const options: CreateShatterOptions =
            args.length === 1 && isCreateShatterOptions(args[0])
            ? args[0]
            : args.length === 60
            ? ({ view: args[0], render: args[1], shapePattern: args[2], shapeRepetitions: args[3], shapeDirection: args[4], shapeOrigin: args[5], shapeCustomShatterMap: args[6], shapeWhiteTilesFixed: args[7], shapeExtrusionDepth: args[8], force1Force1Position: args[9], force1Force1Depth: args[10], force1Force1Radius: args[11], force1Force1Strength: args[12], force2Force2Position: args[13], force2Force2Depth: args[14], force2Force2Radius: args[15], force2Force2Strength: args[16], physicsRotationSpeed: args[17], physicsTumbleAxis: args[18], physicsRandomness: args[19], physicsViscosity: args[20], physicsMassVariance: args[21], physicsGravity: args[22], physicsGravityDirection: args[23], physicsGravityInclination: args[24], gradientShatterThreshold: args[25], gradientGradientLayer: args[26], gradientInvertGradient: args[27], texturesColor: args[28], texturesOpacity: args[29], texturesFrontMode: args[30], texturesSideMode: args[31], texturesBackMode: args[32], texturesFrontLayer: args[33], texturesSideLayer: args[34], texturesBackLayer: args[35], cameraSystem: args[36], cameraPositionXRotation: args[37], cameraPositionYRotation: args[38], cameraPositionZRotation: args[39], cameraPositionXyPosition: args[40], cameraPositionCameraZ: args[41], cameraPositionFocalLength: args[42], cameraPositionTransformOrder: args[43], cornerPinsUpperLeftCorner: args[44], cornerPinsUpperRightCorner: args[45], cornerPinsLowerLeftCorner: args[46], cornerPinsLowerRightCorner: args[47], cornerPinsAutoFocalLength: args[48], cornerPinsFocalLength: args[49], lightingLightType: args[50], lightingLightIntensity: args[51], lightingLightColor: args[52], lightingLightPosition: args[53], lightingLightDepth: args[54], lightingAmbientLight: args[55], materialDiffuse: args[56], materialSpecular: args[57], materialHighlightSharpness: args[58], randomSeed: args[59] } as CreateShatterOptions)
            : (() => {
                  throw new TypeError(`createShatter: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createShatter(options));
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
     * @returns The configured effect model
     */
    static createSnowfall(flakes: number | null, size: number | null, sizeVariation: number | null, sceneDepth: number | null, speed: number | null, speedVariation: number | null, wind: number | null, windVariation: number | null, spread: number | null, wiggleWiggleAmount: number | null, wiggleWiggleAmountVariation: number | null, wiggleWiggleFrequency: number | null, wiggleWiggleFrequencyVariation: number | null, wiggleStochasticWiggle: boolean | null, wiggleFlakeFlatness: number | null, color: Color4 | null, opacity: number | null, backgroundIlluminationInfluence: number | null, backgroundIlluminationSpreadWidth: number | null, backgroundIlluminationSpreadHeight: number | null, transferMode: number | null, compositeWithOriginal: boolean | null, extrasOffset: Vector2 | null, extrasGroundLevel: number | null, extrasEmbedDepth: number | null, extrasRandomSeed: number | null): Effect;
    /**
     * Create a configured `Snowfall` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Snowfall` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createSnowfall(options: CreateSnowfallOptions): Effect;
    /**
     * Create a configured `Snowfall` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Snowfall` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createSnowfall(...args: unknown[]): Effect {
        const options: CreateSnowfallOptions =
            args.length === 1 && isCreateSnowfallOptions(args[0])
            ? args[0]
            : args.length === 26
            ? ({ flakes: args[0], size: args[1], sizeVariation: args[2], sceneDepth: args[3], speed: args[4], speedVariation: args[5], wind: args[6], windVariation: args[7], spread: args[8], wiggleWiggleAmount: args[9], wiggleWiggleAmountVariation: args[10], wiggleWiggleFrequency: args[11], wiggleWiggleFrequencyVariation: args[12], wiggleStochasticWiggle: args[13], wiggleFlakeFlatness: args[14], color: args[15], opacity: args[16], backgroundIlluminationInfluence: args[17], backgroundIlluminationSpreadWidth: args[18], backgroundIlluminationSpreadHeight: args[19], transferMode: args[20], compositeWithOriginal: args[21], extrasOffset: args[22], extrasGroundLevel: args[23], extrasEmbedDepth: args[24], extrasRandomSeed: args[25] } as CreateSnowfallOptions)
            : (() => {
                  throw new TypeError(`createSnowfall: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createSnowfall(options));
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
     * @returns The configured effect model
     */
    static createStarfield(gridSpacing: number | null, size: number | null, shading: number | null, scatter: number | null, speed: number | null, phase: number | null, blendWithOriginal: number | null): Effect;
    /**
     * Create a configured `Starfield` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Starfield` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createStarfield(options: CreateStarfieldOptions): Effect;
    /**
     * Create a configured `Starfield` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Starfield` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createStarfield(...args: unknown[]): Effect {
        const options: CreateStarfieldOptions =
            args.length === 1 && isCreateStarfieldOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ gridSpacing: args[0], size: args[1], shading: args[2], scatter: args[3], speed: args[4], phase: args[5], blendWithOriginal: args[6] } as CreateStarfieldOptions)
            : (() => {
                  throw new TypeError(`createStarfield: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createStarfield(options));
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
     * @returns The configured effect model
     */
    static createSurfaceFibers(length: number | null, thickness: number | null, weight: number | null, constantMass: boolean | null, density: number | null, hairfallMapMapStrength: number | null, hairfallMapMapLayer: number | null, hairfallMapMapProperty: number | null, hairfallMapMapSoftness: number | null, hairfallMapAddNoise: number | null, hairColorHairColor: Color4 | null, hairColorBrightness: number | null, hairColorOpacity: number | null, hairColorColorInheritance: number | null, lightLightIntensity: number | null, lightLightDirection: number | null, shadingAmbient: number | null, shadingDiffuse: number | null, shadingSpecular: number | null, shadingRoughness: number | null, randomSeed: number | null): Effect;
    /**
     * Create a configured `Surface Fibers` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Surface Fibers` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createSurfaceFibers(options: CreateSurfaceFibersOptions): Effect;
    /**
     * Create a configured `Surface Fibers` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Surface Fibers` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createSurfaceFibers(...args: unknown[]): Effect {
        const options: CreateSurfaceFibersOptions =
            args.length === 1 && isCreateSurfaceFibersOptions(args[0])
            ? args[0]
            : args.length === 21
            ? ({ length: args[0], thickness: args[1], weight: args[2], constantMass: args[3], density: args[4], hairfallMapMapStrength: args[5], hairfallMapMapLayer: args[6], hairfallMapMapProperty: args[7], hairfallMapMapSoftness: args[8], hairfallMapAddNoise: args[9], hairColorHairColor: args[10], hairColorBrightness: args[11], hairColorOpacity: args[12], hairColorColorInheritance: args[13], lightLightIntensity: args[14], lightLightDirection: args[15], shadingAmbient: args[16], shadingDiffuse: args[17], shadingSpecular: args[18], shadingRoughness: args[19], randomSeed: args[20] } as CreateSurfaceFibersOptions)
            : (() => {
                  throw new TypeError(`createSurfaceFibers: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createSurfaceFibers(options));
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
     * @returns The configured effect model
     */
    static createWaterRipples(dripRate: number | null, longevity: number | null, rippling: number | null, displacement: number | null, rippleHeight: number | null, spreading: number | null, lightUsing: number | null, lightLightIntensity: number | null, lightLightColor: Color4 | null, lightLightType: number | null, lightLightHeight: number | null, lightLightPosition: Vector2 | null, lightLightDirection: number | null, shadingAmbient: number | null, shadingDiffuse: number | null, shadingSpecular: number | null, shadingRoughness: number | null, shadingMetal: number | null): Effect;
    /**
     * Create a configured `Water Ripples` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Water Ripples` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createWaterRipples(options: CreateWaterRipplesOptions): Effect;
    /**
     * Create a configured `Water Ripples` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Water Ripples` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createWaterRipples(...args: unknown[]): Effect {
        const options: CreateWaterRipplesOptions =
            args.length === 1 && isCreateWaterRipplesOptions(args[0])
            ? args[0]
            : args.length === 18
            ? ({ dripRate: args[0], longevity: args[1], rippling: args[2], displacement: args[3], rippleHeight: args[4], spreading: args[5], lightUsing: args[6], lightLightIntensity: args[7], lightLightColor: args[8], lightLightType: args[9], lightLightHeight: args[10], lightLightPosition: args[11], lightLightDirection: args[12], shadingAmbient: args[13], shadingDiffuse: args[14], shadingSpecular: args[15], shadingRoughness: args[16], shadingMetal: args[17] } as CreateWaterRipplesOptions)
            : (() => {
                  throw new TypeError(`createWaterRipples: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createWaterRipples(options));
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
     * @returns The configured effect model
     */
    static createWaveWorld(view: number | null, wireframeControlsHorizontalRotation: number | null, wireframeControlsVerticalRotation: number | null, wireframeControlsVerticalScale: number | null, heightMapControlsBrightness: number | null, heightMapControlsContrast: number | null, heightMapControlsGamma: number | null, heightMapControlsRenderDryAreasAs: number | null, heightMapControlsTransparency: number | null, simulationGridResolution: number | null, simulationGridResDownsamples: boolean | null, simulationWaveSpeed: number | null, simulationDamping: number | null, simulationReflectEdges: number | null, simulationPreRoll: number | null, groundGround: number | null, groundSteepness: number | null, groundHeight: number | null, groundWaveStrength: number | null, producer1Producer1Type: number | null, producer1Producer1Position: Vector2 | null, producer1Producer1Length: number | null, producer1Producer1Width: number | null, producer1Producer1Angle: number | null, producer1Producer1Amplitude: number | null, producer1Producer1Frequency: number | null, producer1Producer1Phase: number | null, producer2Producer2Type: number | null, producer2Producer2Position: Vector2 | null, producer2Producer2Length: number | null, producer2Producer2Width: number | null, producer2Producer2Angle: number | null, producer2Producer2Amplitude: number | null, producer2Producer2Frequency: number | null, producer2Producer2Phase: number | null): Effect;
    /**
     * Create a configured `Wave World` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Wave World` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createWaveWorld(options: CreateWaveWorldOptions): Effect;
    /**
     * Create a configured `Wave World` Simulation effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Wave World` Simulation effect.
     *
     * @returns The configured effect model
     */
    static createWaveWorld(...args: unknown[]): Effect {
        const options: CreateWaveWorldOptions =
            args.length === 1 && isCreateWaveWorldOptions(args[0])
            ? args[0]
            : args.length === 35
            ? ({ view: args[0], wireframeControlsHorizontalRotation: args[1], wireframeControlsVerticalRotation: args[2], wireframeControlsVerticalScale: args[3], heightMapControlsBrightness: args[4], heightMapControlsContrast: args[5], heightMapControlsGamma: args[6], heightMapControlsRenderDryAreasAs: args[7], heightMapControlsTransparency: args[8], simulationGridResolution: args[9], simulationGridResDownsamples: args[10], simulationWaveSpeed: args[11], simulationDamping: args[12], simulationReflectEdges: args[13], simulationPreRoll: args[14], groundGround: args[15], groundSteepness: args[16], groundHeight: args[17], groundWaveStrength: args[18], producer1Producer1Type: args[19], producer1Producer1Position: args[20], producer1Producer1Length: args[21], producer1Producer1Width: args[22], producer1Producer1Angle: args[23], producer1Producer1Amplitude: args[24], producer1Producer1Frequency: args[25], producer1Producer1Phase: args[26], producer2Producer2Type: args[27], producer2Producer2Position: args[28], producer2Producer2Length: args[29], producer2Producer2Width: args[30], producer2Producer2Angle: args[31], producer2Producer2Amplitude: args[32], producer2Producer2Frequency: args[33], producer2Producer2Phase: args[34] } as CreateWaveWorldOptions)
            : (() => {
                  throw new TypeError(`createWaveWorld: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new SimulationEffectsAPI(this.configuration).createWaveWorld(options));
    }
}
