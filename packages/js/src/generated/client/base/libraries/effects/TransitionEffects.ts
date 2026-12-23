import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { TransitionEffectsAPI } from '../../../../api/effects/TransitionEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CreateBlockDissolveOptions, CreateCardWipeOptions, CreateGlassWipeOptions, CreateGradientWipeOptions, CreateGridWipeOptions, CreateIrisWipeOptions, CreateLightWipeOptions, CreateLineSweepOptions, CreateLinearWipeOptions, CreateLuminanceImageWipeOptions, CreateRadialScaleWipeOptions, CreateRadialWipeOptions, CreateScaleWipeOptions, CreateSerratedWipeOptions, CreateTwistWipeOptions, CreateVenetianBlindsOptions, CreateWarpDissolveOptions } from '../../../options';
import { isCreateBlockDissolveOptions, isCreateCardWipeOptions, isCreateGlassWipeOptions, isCreateGradientWipeOptions, isCreateGridWipeOptions, isCreateIrisWipeOptions, isCreateLightWipeOptions, isCreateLineSweepOptions, isCreateLinearWipeOptions, isCreateLuminanceImageWipeOptions, isCreateRadialScaleWipeOptions, isCreateRadialWipeOptions, isCreateScaleWipeOptions, isCreateSerratedWipeOptions, isCreateTwistWipeOptions, isCreateVenetianBlindsOptions, isCreateWarpDissolveOptions } from '../../../options';

/**
 * The stateless osbClient `TransitionEffects` base client.
 */
export abstract class TransitionEffects {
    /** The stateless native bridge configuration resolved by the `TransitionEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `TransitionEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `TransitionEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `TransitionEffects` must be bound to a stateless native bridge.');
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
     * @returns The configured effect model
     */
    static createBlockDissolve(completion: number | null, blockWidth: number | null, blockHeight: number | null, feather: number | null, softEdges: boolean | null): Effect;
    /**
     * Create a configured `Block Dissolve` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Block Dissolve` Transition effect.
     *
     * @returns The configured effect model
     */
    static createBlockDissolve(options: CreateBlockDissolveOptions): Effect;
    /**
     * Create a configured `Block Dissolve` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Block Dissolve` Transition effect.
     *
     * @returns The configured effect model
     */
    static createBlockDissolve(...args: unknown[]): Effect {
        const options: CreateBlockDissolveOptions =
            args.length === 1 && isCreateBlockDissolveOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ completion: args[0], blockWidth: args[1], blockHeight: args[2], feather: args[3], softEdges: args[4] } as CreateBlockDissolveOptions)
            : (() => {
                  throw new TypeError(`createBlockDissolve: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createBlockDissolve(options));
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
     * @returns The configured effect model
     */
    static createCardWipe(completion: number | null, transitionWidth: number | null, backLayer: number | null, rowsAndColumns: number | null, rows: number | null, columns: number | null, cardScale: number | null, flipAxis: number | null, flipDirection: number | null, flipOrder: number | null, gradientLayer: number | null, timingRandomness: number | null, randomSeed: number | null, cameraSystem: number | null, cameraPositionXRotation: number | null, cameraPositionYRotation: number | null, cameraPositionZRotation: number | null, cameraPositionXyPosition: Vector2 | null, cameraPositionCameraZ: number | null, cameraPositionFocalLength: number | null, cameraPositionTransformOrder: number | null, cornerPinsUpperLeftCorner: Vector2 | null, cornerPinsUpperRightCorner: Vector2 | null, cornerPinsLowerLeftCorner: Vector2 | null, cornerPinsLowerRightCorner: Vector2 | null, cornerPinsAutoFocalLength: boolean | null, cornerPinsFocalLength: number | null, lightingLightType: number | null, lightingLightIntensity: number | null, lightingLightColor: Color4 | null, lightingLightPosition: Vector2 | null, lightingLightDepth: number | null, lightingAmbientLight: number | null, materialDiffuse: number | null, materialSpecular: number | null, materialHighlightSharpness: number | null, positionJitterXJitterAmount: number | null, positionJitterJitterSpeed: number | null, positionJitterYJitterAmount: number | null, positionJitterYJitterSpeed: number | null, positionJitterZJitterAmount: number | null, positionJitterZJitterSpeed: number | null, rotationJitterXRotJitterAmount: number | null, rotationJitterRotJitterSpeed: number | null, rotationJitterYRotJitterAmount: number | null, rotationJitterYRotJitterSpeed: number | null, rotationJitterZRotJitterAmount: number | null, rotationJitterZRotJitterSpeed: number | null): Effect;
    /**
     * Create a configured `Card Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Card Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createCardWipe(options: CreateCardWipeOptions): Effect;
    /**
     * Create a configured `Card Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Card Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createCardWipe(...args: unknown[]): Effect {
        const options: CreateCardWipeOptions =
            args.length === 1 && isCreateCardWipeOptions(args[0])
            ? args[0]
            : args.length === 48
            ? ({ completion: args[0], transitionWidth: args[1], backLayer: args[2], rowsAndColumns: args[3], rows: args[4], columns: args[5], cardScale: args[6], flipAxis: args[7], flipDirection: args[8], flipOrder: args[9], gradientLayer: args[10], timingRandomness: args[11], randomSeed: args[12], cameraSystem: args[13], cameraPositionXRotation: args[14], cameraPositionYRotation: args[15], cameraPositionZRotation: args[16], cameraPositionXyPosition: args[17], cameraPositionCameraZ: args[18], cameraPositionFocalLength: args[19], cameraPositionTransformOrder: args[20], cornerPinsUpperLeftCorner: args[21], cornerPinsUpperRightCorner: args[22], cornerPinsLowerLeftCorner: args[23], cornerPinsLowerRightCorner: args[24], cornerPinsAutoFocalLength: args[25], cornerPinsFocalLength: args[26], lightingLightType: args[27], lightingLightIntensity: args[28], lightingLightColor: args[29], lightingLightPosition: args[30], lightingLightDepth: args[31], lightingAmbientLight: args[32], materialDiffuse: args[33], materialSpecular: args[34], materialHighlightSharpness: args[35], positionJitterXJitterAmount: args[36], positionJitterJitterSpeed: args[37], positionJitterYJitterAmount: args[38], positionJitterYJitterSpeed: args[39], positionJitterZJitterAmount: args[40], positionJitterZJitterSpeed: args[41], rotationJitterXRotJitterAmount: args[42], rotationJitterRotJitterSpeed: args[43], rotationJitterYRotJitterAmount: args[44], rotationJitterYRotJitterSpeed: args[45], rotationJitterZRotJitterAmount: args[46], rotationJitterZRotJitterSpeed: args[47] } as CreateCardWipeOptions)
            : (() => {
                  throw new TypeError(`createCardWipe: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createCardWipe(options));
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
     * @returns The configured effect model
     */
    static createGlassWipe(completion: number | null, layerToReveal: number | null, gradientLayer: number | null, softness: number | null, displacementAmount: number | null): Effect;
    /**
     * Create a configured `Glass Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Glass Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createGlassWipe(options: CreateGlassWipeOptions): Effect;
    /**
     * Create a configured `Glass Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Glass Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createGlassWipe(...args: unknown[]): Effect {
        const options: CreateGlassWipeOptions =
            args.length === 1 && isCreateGlassWipeOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ completion: args[0], layerToReveal: args[1], gradientLayer: args[2], softness: args[3], displacementAmount: args[4] } as CreateGlassWipeOptions)
            : (() => {
                  throw new TypeError(`createGlassWipe: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createGlassWipe(options));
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
     * @returns The configured effect model
     */
    static createGradientWipe(completion: number | null, softness: number | null, gradientLayer: number | null, gradientPlacement: number | null, invert: boolean | null): Effect;
    /**
     * Create a configured `Gradient Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gradient Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createGradientWipe(options: CreateGradientWipeOptions): Effect;
    /**
     * Create a configured `Gradient Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gradient Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createGradientWipe(...args: unknown[]): Effect {
        const options: CreateGradientWipeOptions =
            args.length === 1 && isCreateGradientWipeOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ completion: args[0], softness: args[1], gradientLayer: args[2], gradientPlacement: args[3], invert: args[4] } as CreateGradientWipeOptions)
            : (() => {
                  throw new TypeError(`createGradientWipe: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createGradientWipe(options));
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
     * @returns The configured effect model
     */
    static createGridWipe(completion: number | null, center: Vector2 | null, rotation: number | null, border: number | null, tiles: number | null, shape: number | null, reverse: boolean | null): Effect;
    /**
     * Create a configured `Grid Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Grid Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createGridWipe(options: CreateGridWipeOptions): Effect;
    /**
     * Create a configured `Grid Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Grid Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createGridWipe(...args: unknown[]): Effect {
        const options: CreateGridWipeOptions =
            args.length === 1 && isCreateGridWipeOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ completion: args[0], center: args[1], rotation: args[2], border: args[3], tiles: args[4], shape: args[5], reverse: args[6] } as CreateGridWipeOptions)
            : (() => {
                  throw new TypeError(`createGridWipe: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createGridWipe(options));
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
     * @returns The configured effect model
     */
    static createIrisWipe(center: Vector2 | null, points: number | null, outerRadius: number | null, useInnerRadius: boolean | null, innerRadius: number | null, rotation: number | null, feather: number | null): Effect;
    /**
     * Create a configured `Iris Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Iris Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createIrisWipe(options: CreateIrisWipeOptions): Effect;
    /**
     * Create a configured `Iris Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Iris Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createIrisWipe(...args: unknown[]): Effect {
        const options: CreateIrisWipeOptions =
            args.length === 1 && isCreateIrisWipeOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ center: args[0], points: args[1], outerRadius: args[2], useInnerRadius: args[3], innerRadius: args[4], rotation: args[5], feather: args[6] } as CreateIrisWipeOptions)
            : (() => {
                  throw new TypeError(`createIrisWipe: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createIrisWipe(options));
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
     * @returns The configured effect model
     */
    static createLightWipe(completion: number | null, center: Vector2 | null, intensity: number | null, shape: number | null, direction: number | null, colorFromSource: boolean | null, color: Color4 | null, reverse: boolean | null): Effect;
    /**
     * Create a configured `Light Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Light Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createLightWipe(options: CreateLightWipeOptions): Effect;
    /**
     * Create a configured `Light Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Light Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createLightWipe(...args: unknown[]): Effect {
        const options: CreateLightWipeOptions =
            args.length === 1 && isCreateLightWipeOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ completion: args[0], center: args[1], intensity: args[2], shape: args[3], direction: args[4], colorFromSource: args[5], color: args[6], reverse: args[7] } as CreateLightWipeOptions)
            : (() => {
                  throw new TypeError(`createLightWipe: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createLightWipe(options));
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
     * @returns The configured effect model
     */
    static createLineSweep(completion: number | null, direction: number | null, thickness: number | null, slant: number | null, flipDirection: boolean | null): Effect;
    /**
     * Create a configured `Line Sweep` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Line Sweep` Transition effect.
     *
     * @returns The configured effect model
     */
    static createLineSweep(options: CreateLineSweepOptions): Effect;
    /**
     * Create a configured `Line Sweep` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Line Sweep` Transition effect.
     *
     * @returns The configured effect model
     */
    static createLineSweep(...args: unknown[]): Effect {
        const options: CreateLineSweepOptions =
            args.length === 1 && isCreateLineSweepOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ completion: args[0], direction: args[1], thickness: args[2], slant: args[3], flipDirection: args[4] } as CreateLineSweepOptions)
            : (() => {
                  throw new TypeError(`createLineSweep: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createLineSweep(options));
    }

    /**
     * Create a configured `Linear Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Transition Completion [range 0..100].
     * @param angle Wipe Angle.
     * @param feather Feather [range 0..32000].
     *
     * @returns The configured effect model
     */
    static createLinearWipe(completion: number | null, angle: number | null, feather: number | null): Effect;
    /**
     * Create a configured `Linear Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Linear Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createLinearWipe(options: CreateLinearWipeOptions): Effect;
    /**
     * Create a configured `Linear Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Linear Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createLinearWipe(...args: unknown[]): Effect {
        const options: CreateLinearWipeOptions =
            args.length === 1 && isCreateLinearWipeOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ completion: args[0], angle: args[1], feather: args[2] } as CreateLinearWipeOptions)
            : (() => {
                  throw new TypeError(`createLinearWipe: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createLinearWipe(options));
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
     * @returns The configured effect model
     */
    static createLuminanceImageWipe(completion: number | null, borderSoftness: number | null, autoSoftness: boolean | null, layer: number | null, property: number | null, blur: number | null, inverseGradient: boolean | null): Effect;
    /**
     * Create a configured `Luminance Image Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Luminance Image Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createLuminanceImageWipe(options: CreateLuminanceImageWipeOptions): Effect;
    /**
     * Create a configured `Luminance Image Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Luminance Image Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createLuminanceImageWipe(...args: unknown[]): Effect {
        const options: CreateLuminanceImageWipeOptions =
            args.length === 1 && isCreateLuminanceImageWipeOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ completion: args[0], borderSoftness: args[1], autoSoftness: args[2], layer: args[3], property: args[4], blur: args[5], inverseGradient: args[6] } as CreateLuminanceImageWipeOptions)
            : (() => {
                  throw new TypeError(`createLuminanceImageWipe: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createLuminanceImageWipe(options));
    }

    /**
     * Create a configured `Radial Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Completion [range 0..100].
     * @param center Center.
     * @param reverse Reverse Transition.
     *
     * @returns The configured effect model
     */
    static createRadialScaleWipe(completion: number | null, center: Vector2 | null, reverse: boolean | null): Effect;
    /**
     * Create a configured `Radial Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Scale Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createRadialScaleWipe(options: CreateRadialScaleWipeOptions): Effect;
    /**
     * Create a configured `Radial Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Scale Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createRadialScaleWipe(...args: unknown[]): Effect {
        const options: CreateRadialScaleWipeOptions =
            args.length === 1 && isCreateRadialScaleWipeOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ completion: args[0], center: args[1], reverse: args[2] } as CreateRadialScaleWipeOptions)
            : (() => {
                  throw new TypeError(`createRadialScaleWipe: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createRadialScaleWipe(options));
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
     * @returns The configured effect model
     */
    static createRadialWipe(completion: number | null, startAngle: number | null, center: Vector2 | null, wipe: number | null, feather: number | null): Effect;
    /**
     * Create a configured `Radial Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createRadialWipe(options: CreateRadialWipeOptions): Effect;
    /**
     * Create a configured `Radial Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createRadialWipe(...args: unknown[]): Effect {
        const options: CreateRadialWipeOptions =
            args.length === 1 && isCreateRadialWipeOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ completion: args[0], startAngle: args[1], center: args[2], wipe: args[3], feather: args[4] } as CreateRadialWipeOptions)
            : (() => {
                  throw new TypeError(`createRadialWipe: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createRadialWipe(options));
    }

    /**
     * Create a configured `Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param stretch Stretch [range 0..1000].
     * @param center Center.
     * @param direction Direction.
     *
     * @returns The configured effect model
     */
    static createScaleWipe(stretch: number | null, center: Vector2 | null, direction: number | null): Effect;
    /**
     * Create a configured `Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Scale Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createScaleWipe(options: CreateScaleWipeOptions): Effect;
    /**
     * Create a configured `Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Scale Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createScaleWipe(...args: unknown[]): Effect {
        const options: CreateScaleWipeOptions =
            args.length === 1 && isCreateScaleWipeOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ stretch: args[0], center: args[1], direction: args[2] } as CreateScaleWipeOptions)
            : (() => {
                  throw new TypeError(`createScaleWipe: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createScaleWipe(options));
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
     * @returns The configured effect model
     */
    static createSerratedWipe(completion: number | null, center: Vector2 | null, direction: number | null, height: number | null, width: number | null, shape: number | null): Effect;
    /**
     * Create a configured `Serrated Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Serrated Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createSerratedWipe(options: CreateSerratedWipeOptions): Effect;
    /**
     * Create a configured `Serrated Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Serrated Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createSerratedWipe(...args: unknown[]): Effect {
        const options: CreateSerratedWipeOptions =
            args.length === 1 && isCreateSerratedWipeOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ completion: args[0], center: args[1], direction: args[2], height: args[3], width: args[4], shape: args[5] } as CreateSerratedWipeOptions)
            : (() => {
                  throw new TypeError(`createSerratedWipe: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createSerratedWipe(options));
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
     * @returns The configured effect model
     */
    static createTwistWipe(completion: number | null, backside: number | null, shading: boolean | null, center: Vector2 | null, axis: number | null): Effect;
    /**
     * Create a configured `Twist Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Twist Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createTwistWipe(options: CreateTwistWipeOptions): Effect;
    /**
     * Create a configured `Twist Wipe` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Twist Wipe` Transition effect.
     *
     * @returns The configured effect model
     */
    static createTwistWipe(...args: unknown[]): Effect {
        const options: CreateTwistWipeOptions =
            args.length === 1 && isCreateTwistWipeOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ completion: args[0], backside: args[1], shading: args[2], center: args[3], axis: args[4] } as CreateTwistWipeOptions)
            : (() => {
                  throw new TypeError(`createTwistWipe: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createTwistWipe(options));
    }

    /**
     * Create a configured `Venetian Blinds` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Transition Completion [range 0..100].
     * @param direction Direction.
     * @param width Width [range 1..32000].
     * @param feather Feather [range 0..32000].
     *
     * @returns The configured effect model
     */
    static createVenetianBlinds(completion: number | null, direction: number | null, width: number | null, feather: number | null): Effect;
    /**
     * Create a configured `Venetian Blinds` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Venetian Blinds` Transition effect.
     *
     * @returns The configured effect model
     */
    static createVenetianBlinds(options: CreateVenetianBlindsOptions): Effect;
    /**
     * Create a configured `Venetian Blinds` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Venetian Blinds` Transition effect.
     *
     * @returns The configured effect model
     */
    static createVenetianBlinds(...args: unknown[]): Effect {
        const options: CreateVenetianBlindsOptions =
            args.length === 1 && isCreateVenetianBlindsOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ completion: args[0], direction: args[1], width: args[2], feather: args[3] } as CreateVenetianBlindsOptions)
            : (() => {
                  throw new TypeError(`createVenetianBlinds: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createVenetianBlinds(options));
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
     * @returns The configured effect model
     */
    static createWarpDissolve(completion: number | null, layerToReveal: number | null, reactorLayer: number | null, reactor: number | null, smoothness: number | null, warpAmount: number | null, warpDirection: number | null, blendSpan: number | null): Effect;
    /**
     * Create a configured `Warp Dissolve` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Warp Dissolve` Transition effect.
     *
     * @returns The configured effect model
     */
    static createWarpDissolve(options: CreateWarpDissolveOptions): Effect;
    /**
     * Create a configured `Warp Dissolve` Transition effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Warp Dissolve` Transition effect.
     *
     * @returns The configured effect model
     */
    static createWarpDissolve(...args: unknown[]): Effect {
        const options: CreateWarpDissolveOptions =
            args.length === 1 && isCreateWarpDissolveOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ completion: args[0], layerToReveal: args[1], reactorLayer: args[2], reactor: args[3], smoothness: args[4], warpAmount: args[5], warpDirection: args[6], blendSpan: args[7] } as CreateWarpDissolveOptions)
            : (() => {
                  throw new TypeError(`createWarpDissolve: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TransitionEffectsAPI(this.configuration).createWarpDissolve(options));
    }
}
