import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { BlurSharpenEffectsAPI } from '../../../../api/effects/BlurSharpenEffectsAPI';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CreateBilateralBlurOptions, CreateCameraLensBlurOptions, CreateCameraShakeDeblurOptions, CreateChannelBlurOptions, CreateCompoundBlurOptions, CreateCrossBlurOptions, CreateDirectionalBlurOptions, CreateFastBoxBlurOptions, CreateFastRadialBlurOptions, CreateGaussianBlurOptions, CreateRadialBlurOptions, CreateSharpenOptions, CreateSmartBlurOptions, CreateUnsharpMaskOptions, CreateVariableRadialBlurOptions, CreateVectorBlurOptions } from '../../../options';
import { isCreateBilateralBlurOptions, isCreateCameraLensBlurOptions, isCreateCameraShakeDeblurOptions, isCreateChannelBlurOptions, isCreateCompoundBlurOptions, isCreateCrossBlurOptions, isCreateDirectionalBlurOptions, isCreateFastBoxBlurOptions, isCreateFastRadialBlurOptions, isCreateGaussianBlurOptions, isCreateRadialBlurOptions, isCreateSharpenOptions, isCreateSmartBlurOptions, isCreateUnsharpMaskOptions, isCreateVariableRadialBlurOptions, isCreateVectorBlurOptions } from '../../../options';

/**
 * The stateless osbClient `BlurSharpenEffects` base client.
 */
export abstract class BlurSharpenEffects {
    /** The stateless native bridge configuration resolved by the `BlurSharpenEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `BlurSharpenEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `BlurSharpenEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `BlurSharpenEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `Bilateral Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..200].
     * @param threshold Threshold [range 0..100].
     * @param colorize Colorize.
     *
     * @returns The configured effect model
     */
    static createBilateralBlur(radius: number | null, threshold: number | null, colorize: boolean | null): Effect;
    /**
     * Create a configured `Bilateral Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bilateral Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createBilateralBlur(options: CreateBilateralBlurOptions): Effect;
    /**
     * Create a configured `Bilateral Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bilateral Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createBilateralBlur(...args: unknown[]): Effect {
        const options: CreateBilateralBlurOptions =
            args.length === 1 && isCreateBilateralBlurOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ radius: args[0], threshold: args[1], colorize: args[2] } as CreateBilateralBlurOptions)
            : (() => {
                  throw new TypeError(`createBilateralBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createBilateralBlur(options));
    }

    /**
     * Create a configured `Camera Lens Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param blurRadius Blur Radius [range 0..500].
     * @param irisPropertiesIrisShape Shape (0: Triangle, 1: Square, 2: Pentagon, 3: Hexagon, 4: Heptagon, 5: Octagon, 6: Nonagon, 7: Decagon, 8: Circle).
     * @param irisPropertiesIrisRoundness Roundness [range 0..100].
     * @param irisPropertiesIrisAspectRatio Aspect Ratio [range 0.01..100].
     * @param irisPropertiesIrisRotation Rotation.
     * @param irisPropertiesDiffractionFringe Diffraction Fringe [range 0..500].
     * @param blurMapBlurMapLayer Layer.
     * @param blurMapChannel Channel (0: Luminance, 1: Alpha, 2: Color).
     * @param blurMapPlacement Placement (0: Center, 1: Stretch).
     * @param blurMapBlurFocalDistance Blur Focal Distance [range 0..255].
     * @param blurMapInvertBlurMap Invert Blur Map.
     * @param highlightSpecularBrightness Gain [range 0..100].
     * @param highlightSpecularThreshold Threshold [range 0..255].
     * @param highlightHighlightSaturation Saturation [range 0..100].
     * @param repeatEdge Repeat Edge Pixels.
     * @param useLinear Use Linear Working Space.
     *
     * @returns The configured effect model
     */
    static createCameraLensBlur(blurRadius: number | null, irisPropertiesIrisShape: number | null, irisPropertiesIrisRoundness: number | null, irisPropertiesIrisAspectRatio: number | null, irisPropertiesIrisRotation: number | null, irisPropertiesDiffractionFringe: number | null, blurMapBlurMapLayer: number | null, blurMapChannel: number | null, blurMapPlacement: number | null, blurMapBlurFocalDistance: number | null, blurMapInvertBlurMap: boolean | null, highlightSpecularBrightness: number | null, highlightSpecularThreshold: number | null, highlightHighlightSaturation: number | null, repeatEdge: boolean | null, useLinear: boolean | null): Effect;
    /**
     * Create a configured `Camera Lens Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Camera Lens Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createCameraLensBlur(options: CreateCameraLensBlurOptions): Effect;
    /**
     * Create a configured `Camera Lens Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Camera Lens Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createCameraLensBlur(...args: unknown[]): Effect {
        const options: CreateCameraLensBlurOptions =
            args.length === 1 && isCreateCameraLensBlurOptions(args[0])
            ? args[0]
            : args.length === 16
            ? ({ blurRadius: args[0], irisPropertiesIrisShape: args[1], irisPropertiesIrisRoundness: args[2], irisPropertiesIrisAspectRatio: args[3], irisPropertiesIrisRotation: args[4], irisPropertiesDiffractionFringe: args[5], blurMapBlurMapLayer: args[6], blurMapChannel: args[7], blurMapPlacement: args[8], blurMapBlurFocalDistance: args[9], blurMapInvertBlurMap: args[10], highlightSpecularBrightness: args[11], highlightSpecularThreshold: args[12], highlightHighlightSaturation: args[13], repeatEdge: args[14], useLinear: args[15] } as CreateCameraLensBlurOptions)
            : (() => {
                  throw new TypeError(`createCameraLensBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createCameraLensBlur(options));
    }

    /**
     * Create a configured `Camera-Shake Deblur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param blurDuration Blur Duration [range 1..10].
     * @param deblurMethod Deblur Method (0: High Quality (slower), 1: Standard).
     * @param strength Strength [range 100..200].
     * @param shakeSensitivity Shake Sensitivity [range 0..100].
     * @param searchRange Search Range [range 0..64].
     * @param patchSize Patch Size [range 8..256].
     * @param threshold Threshold [range 0..500].
     * @param showBlurryFrames Show Blurry Frames.
     *
     * @returns The configured effect model
     */
    static createCameraShakeDeblur(blurDuration: number | null, deblurMethod: number | null, strength: number | null, shakeSensitivity: number | null, searchRange: number | null, patchSize: number | null, threshold: number | null, showBlurryFrames: boolean | null): Effect;
    /**
     * Create a configured `Camera-Shake Deblur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Camera-Shake Deblur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createCameraShakeDeblur(options: CreateCameraShakeDeblurOptions): Effect;
    /**
     * Create a configured `Camera-Shake Deblur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Camera-Shake Deblur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createCameraShakeDeblur(...args: unknown[]): Effect {
        const options: CreateCameraShakeDeblurOptions =
            args.length === 1 && isCreateCameraShakeDeblurOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ blurDuration: args[0], deblurMethod: args[1], strength: args[2], shakeSensitivity: args[3], searchRange: args[4], patchSize: args[5], threshold: args[6], showBlurryFrames: args[7] } as CreateCameraShakeDeblurOptions)
            : (() => {
                  throw new TypeError(`createCameraShakeDeblur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createCameraShakeDeblur(options));
    }

    /**
     * Create a configured `Channel Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param redBlurriness Red Blurriness [range 0..3000].
     * @param greenBlurriness Green Blurriness [range 0..3000].
     * @param blueBlurriness Blue Blurriness [range 0..3000].
     * @param alphaBlurriness Alpha Blurriness [range 0..3000].
     * @param repeatEdge Repeat Edge Pixels.
     * @param dimensions Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     *
     * @returns The configured effect model
     */
    static createChannelBlur(redBlurriness: number | null, greenBlurriness: number | null, blueBlurriness: number | null, alphaBlurriness: number | null, repeatEdge: boolean | null, dimensions: number | null): Effect;
    /**
     * Create a configured `Channel Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createChannelBlur(options: CreateChannelBlurOptions): Effect;
    /**
     * Create a configured `Channel Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createChannelBlur(...args: unknown[]): Effect {
        const options: CreateChannelBlurOptions =
            args.length === 1 && isCreateChannelBlurOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ redBlurriness: args[0], greenBlurriness: args[1], blueBlurriness: args[2], alphaBlurriness: args[3], repeatEdge: args[4], dimensions: args[5] } as CreateChannelBlurOptions)
            : (() => {
                  throw new TypeError(`createChannelBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createChannelBlur(options));
    }

    /**
     * Create a configured `Compound Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param blurLayer Blur Layer.
     * @param maximumBlur Maximum Blur [range 0..1000].
     * @param stretchMapToFit Stretch Map to Fit.
     * @param invertBlur Invert Blur.
     *
     * @returns The configured effect model
     */
    static createCompoundBlur(blurLayer: number | null, maximumBlur: number | null, stretchMapToFit: boolean | null, invertBlur: boolean | null): Effect;
    /**
     * Create a configured `Compound Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Compound Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createCompoundBlur(options: CreateCompoundBlurOptions): Effect;
    /**
     * Create a configured `Compound Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Compound Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createCompoundBlur(...args: unknown[]): Effect {
        const options: CreateCompoundBlurOptions =
            args.length === 1 && isCreateCompoundBlurOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ blurLayer: args[0], maximumBlur: args[1], stretchMapToFit: args[2], invertBlur: args[3] } as CreateCompoundBlurOptions)
            : (() => {
                  throw new TypeError(`createCompoundBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createCompoundBlur(options));
    }

    /**
     * Create a configured `Cross Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param radiusX Radius X [range 0..500].
     * @param radiusY Radius Y [range 0..500].
     * @param transferMode Transfer Mode (0: Blend, 1: Add, 2: Screen, 3: Lighten).
     * @param repeatEdge Repeat Edge Pixels.
     *
     * @returns The configured effect model
     */
    static createCrossBlur(radiusX: number | null, radiusY: number | null, transferMode: number | null, repeatEdge: boolean | null): Effect;
    /**
     * Create a configured `Cross Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cross Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createCrossBlur(options: CreateCrossBlurOptions): Effect;
    /**
     * Create a configured `Cross Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cross Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createCrossBlur(...args: unknown[]): Effect {
        const options: CreateCrossBlurOptions =
            args.length === 1 && isCreateCrossBlurOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ radiusX: args[0], radiusY: args[1], transferMode: args[2], repeatEdge: args[3] } as CreateCrossBlurOptions)
            : (() => {
                  throw new TypeError(`createCrossBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createCrossBlur(options));
    }

    /**
     * Create a configured `Directional Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param direction Direction.
     * @param length Blur Length [range 0..1000].
     *
     * @returns The configured effect model
     */
    static createDirectionalBlur(direction: number | null, length: number | null): Effect;
    /**
     * Create a configured `Directional Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Directional Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createDirectionalBlur(options: CreateDirectionalBlurOptions): Effect;
    /**
     * Create a configured `Directional Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Directional Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createDirectionalBlur(...args: unknown[]): Effect {
        const options: CreateDirectionalBlurOptions =
            args.length === 1 && isCreateDirectionalBlurOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ direction: args[0], length: args[1] } as CreateDirectionalBlurOptions)
            : (() => {
                  throw new TypeError(`createDirectionalBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createDirectionalBlur(options));
    }

    /**
     * Create a configured `Fast Box Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Blur Radius [range 0..3000].
     * @param iterations Iterations [range 1..50].
     * @param dimensions Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     * @param repeatEdge Repeat Edge Pixels.
     *
     * @returns The configured effect model
     */
    static createFastBoxBlur(radius: number | null, iterations: number | null, dimensions: number | null, repeatEdge: boolean | null): Effect;
    /**
     * Create a configured `Fast Box Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fast Box Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createFastBoxBlur(options: CreateFastBoxBlurOptions): Effect;
    /**
     * Create a configured `Fast Box Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fast Box Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createFastBoxBlur(...args: unknown[]): Effect {
        const options: CreateFastBoxBlurOptions =
            args.length === 1 && isCreateFastBoxBlurOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ radius: args[0], iterations: args[1], dimensions: args[2], repeatEdge: args[3] } as CreateFastBoxBlurOptions)
            : (() => {
                  throw new TypeError(`createFastBoxBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createFastBoxBlur(options));
    }

    /**
     * Create a configured `Fast Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param amount Amount [range 0..100].
     * @param zoom Zoom (0: Standard, 1: Brightest, 2: Darkest).
     *
     * @returns The configured effect model
     */
    static createFastRadialBlur(center: Vector2 | null, amount: number | null, zoom: number | null): Effect;
    /**
     * Create a configured `Fast Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fast Radial Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createFastRadialBlur(options: CreateFastRadialBlurOptions): Effect;
    /**
     * Create a configured `Fast Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fast Radial Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createFastRadialBlur(...args: unknown[]): Effect {
        const options: CreateFastRadialBlurOptions =
            args.length === 1 && isCreateFastRadialBlurOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ center: args[0], amount: args[1], zoom: args[2] } as CreateFastRadialBlurOptions)
            : (() => {
                  throw new TypeError(`createFastRadialBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createFastRadialBlur(options));
    }

    /**
     * Create a configured `Gaussian Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param blurriness Blurriness [range 0..30000].
     * @param dimensions Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     * @param repeatEdge Repeat Edge Pixels.
     *
     * @returns The configured effect model
     */
    static createGaussianBlur(blurriness: number | null, dimensions: number | null, repeatEdge: boolean | null): Effect;
    /**
     * Create a configured `Gaussian Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gaussian Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createGaussianBlur(options: CreateGaussianBlurOptions): Effect;
    /**
     * Create a configured `Gaussian Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gaussian Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createGaussianBlur(...args: unknown[]): Effect {
        const options: CreateGaussianBlurOptions =
            args.length === 1 && isCreateGaussianBlurOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ blurriness: args[0], dimensions: args[1], repeatEdge: args[2] } as CreateGaussianBlurOptions)
            : (() => {
                  throw new TypeError(`createGaussianBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createGaussianBlur(options));
    }

    /**
     * Create a configured `Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Amount [range 0..1000].
     * @param center Center.
     * @param type Type (0: Spin, 1: Zoom).
     * @param antialiasing Antialiasing (Best Quality) (0: Low, 1: High).
     * @param randomSeed Random Seed [range 0..100000].
     *
     * @returns The configured effect model
     */
    static createRadialBlur(amount: number | null, center: Vector2 | null, type: number | null, antialiasing: number | null, randomSeed: number | null): Effect;
    /**
     * Create a configured `Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createRadialBlur(options: CreateRadialBlurOptions): Effect;
    /**
     * Create a configured `Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createRadialBlur(...args: unknown[]): Effect {
        const options: CreateRadialBlurOptions =
            args.length === 1 && isCreateRadialBlurOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ amount: args[0], center: args[1], type: args[2], antialiasing: args[3], randomSeed: args[4] } as CreateRadialBlurOptions)
            : (() => {
                  throw new TypeError(`createRadialBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createRadialBlur(options));
    }

    /**
     * Create a configured `Sharpen` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Sharpen Amount [range 0..4000].
     *
     * @returns The configured effect model
     */
    static createSharpen(amount: number | null): Effect;
    /**
     * Create a configured `Sharpen` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Sharpen` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createSharpen(options: CreateSharpenOptions): Effect;
    /**
     * Create a configured `Sharpen` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Sharpen` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createSharpen(...args: unknown[]): Effect {
        const options: CreateSharpenOptions =
            args.length === 1 && isCreateSharpenOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ amount: args[0] } as CreateSharpenOptions)
            : (() => {
                  throw new TypeError(`createSharpen: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createSharpen(options));
    }

    /**
     * Create a configured `Smart Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..100].
     * @param threshold Threshold [range 0..100].
     * @param mode Mode (0: Normal, 1: Edge Only, 2: Overlay Edge).
     *
     * @returns The configured effect model
     */
    static createSmartBlur(radius: number | null, threshold: number | null, mode: number | null): Effect;
    /**
     * Create a configured `Smart Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Smart Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createSmartBlur(options: CreateSmartBlurOptions): Effect;
    /**
     * Create a configured `Smart Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Smart Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createSmartBlur(...args: unknown[]): Effect {
        const options: CreateSmartBlurOptions =
            args.length === 1 && isCreateSmartBlurOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ radius: args[0], threshold: args[1], mode: args[2] } as CreateSmartBlurOptions)
            : (() => {
                  throw new TypeError(`createSmartBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createSmartBlur(options));
    }

    /**
     * Create a configured `Unsharp Mask` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Amount [range 0..500].
     * @param radius Radius [range 0.1..500].
     * @param threshold Threshold [range 0..255].
     *
     * @returns The configured effect model
     */
    static createUnsharpMask(amount: number | null, radius: number | null, threshold: number | null): Effect;
    /**
     * Create a configured `Unsharp Mask` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Unsharp Mask` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createUnsharpMask(options: CreateUnsharpMaskOptions): Effect;
    /**
     * Create a configured `Unsharp Mask` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Unsharp Mask` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createUnsharpMask(...args: unknown[]): Effect {
        const options: CreateUnsharpMaskOptions =
            args.length === 1 && isCreateUnsharpMaskOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ amount: args[0], radius: args[1], threshold: args[2] } as CreateUnsharpMaskOptions)
            : (() => {
                  throw new TypeError(`createUnsharpMask: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createUnsharpMask(options));
    }

    /**
     * Create a configured `Variable Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param type Type (0: Straight Zoom, 1: Fading Zoom, 2: Centered, 3: Rotate, 4: Rotate Fading).
     * @param amount Amount [range -100..100].
     * @param quality Quality [range 1..100].
     * @param center Center.
     *
     * @returns The configured effect model
     */
    static createVariableRadialBlur(type: number | null, amount: number | null, quality: number | null, center: Vector2 | null): Effect;
    /**
     * Create a configured `Variable Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Variable Radial Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createVariableRadialBlur(options: CreateVariableRadialBlurOptions): Effect;
    /**
     * Create a configured `Variable Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Variable Radial Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createVariableRadialBlur(...args: unknown[]): Effect {
        const options: CreateVariableRadialBlurOptions =
            args.length === 1 && isCreateVariableRadialBlurOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ type: args[0], amount: args[1], quality: args[2], center: args[3] } as CreateVariableRadialBlurOptions)
            : (() => {
                  throw new TypeError(`createVariableRadialBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createVariableRadialBlur(options));
    }

    /**
     * Create a configured `Vector Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param type Type (0: Natural, 1: Constant Length, 2: Perpendicular, 3: Direction Center, 4: Direction Fading).
     * @param amount Amount [range 0..500].
     * @param angleOffset Angle Offset.
     * @param ridgeSmoothness Ridge Smoothness [range 0..100].
     * @param vectorMap Vector Map.
     * @param property Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
     * @param mapSoftness Map Softness [range 0..100].
     *
     * @returns The configured effect model
     */
    static createVectorBlur(type: number | null, amount: number | null, angleOffset: number | null, ridgeSmoothness: number | null, vectorMap: number | null, property: number | null, mapSoftness: number | null): Effect;
    /**
     * Create a configured `Vector Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Vector Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createVectorBlur(options: CreateVectorBlurOptions): Effect;
    /**
     * Create a configured `Vector Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Vector Blur` Blur & Sharpen effect.
     *
     * @returns The configured effect model
     */
    static createVectorBlur(...args: unknown[]): Effect {
        const options: CreateVectorBlurOptions =
            args.length === 1 && isCreateVectorBlurOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ type: args[0], amount: args[1], angleOffset: args[2], ridgeSmoothness: args[3], vectorMap: args[4], property: args[5], mapSoftness: args[6] } as CreateVectorBlurOptions)
            : (() => {
                  throw new TypeError(`createVectorBlur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BlurSharpenEffectsAPI(this.configuration).createVectorBlur(options));
    }
}
