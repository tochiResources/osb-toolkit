import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { ThreeDChannelEffectsAPI } from '../../../../api/effects/ThreeDChannelEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Create3DChannelExtractOptions, Create3DLayerInstanceOptions, CreateCryptomatteOptions, CreateDepthMatteOptions, CreateDepthOfFieldOptions, CreateEXtractoROptions, CreateFog3DOptions, CreateIDMatteOptions, CreateIDentifierOptions } from '../../../options';
import { isCreate3DChannelExtractOptions, isCreate3DLayerInstanceOptions, isCreateCryptomatteOptions, isCreateDepthMatteOptions, isCreateDepthOfFieldOptions, isCreateEXtractoROptions, isCreateFog3DOptions, isCreateIDMatteOptions, isCreateIDentifierOptions } from '../../../options';

/**
 * The stateless osbClient `ThreeDChannelEffects` base client.
 */
export abstract class ThreeDChannelEffects {
    /** The stateless native bridge configuration resolved by the `ThreeDChannelEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `ThreeDChannelEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `ThreeDChannelEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `ThreeDChannelEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `3D Channel Extract` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param channel 3D Channel (0: Z-Depth, 1: Object ID, 2: Texture UV, 3: Surface Normals, 4: Coverage, 5: Background RGB, 6: Unclamped RGB, 7: Material ID).
     * @param blackPoint Black Point [range -1000000..1000000].
     * @param whitePoint White Point [range -1000000..1000000].
     * @param clampOutput Clamp Output.
     * @param invertDepthMap Invert Depth Map.
     * @param antialias Anti-alias.
     *
     * @returns The configured effect model
     */
    static create3DChannelExtract(channel: number | null, blackPoint: number | null, whitePoint: number | null, clampOutput: boolean | null, invertDepthMap: boolean | null, antialias: boolean | null): Effect;
    /**
     * Create a configured `3D Channel Extract` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Channel Extract` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static create3DChannelExtract(options: Create3DChannelExtractOptions): Effect;
    /**
     * Create a configured `3D Channel Extract` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Channel Extract` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static create3DChannelExtract(...args: unknown[]): Effect {
        const options: Create3DChannelExtractOptions =
            args.length === 1 && isCreate3DChannelExtractOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ channel: args[0], blackPoint: args[1], whitePoint: args[2], clampOutput: args[3], invertDepthMap: args[4], antialias: args[5] } as Create3DChannelExtractOptions)
            : (() => {
                  throw new TypeError(`create3DChannelExtract: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ThreeDChannelEffectsAPI(this.configuration).create3DChannelExtract(options));
    }

    /**
     * Create a configured `3D Layer Instance` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param layer Layer.
     *
     * @returns The configured effect model
     */
    static create3DLayerInstance(layer: number | null): Effect;
    /**
     * Create a configured `3D Layer Instance` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Layer Instance` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static create3DLayerInstance(options: Create3DLayerInstanceOptions): Effect;
    /**
     * Create a configured `3D Layer Instance` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `3D Layer Instance` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static create3DLayerInstance(...args: unknown[]): Effect {
        const options: Create3DLayerInstanceOptions =
            args.length === 1 && isCreate3DLayerInstanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ layer: args[0] } as Create3DLayerInstanceOptions)
            : (() => {
                  throw new TypeError(`create3DLayerInstance: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ThreeDChannelEffectsAPI(this.configuration).create3DLayerInstance(options));
    }

    /**
     * Create a configured `Cryptomatte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param layer Layer (0: CryptoObject, 1: CryptoMaterial, 2: CryptoAsset).
     * @param selection Selection.
     * @param display Display (0: Colors, 1: Matte, 2: Preview).
     * @param matteOnly Matte Only.
     * @param layerName Layer Name.
     *
     * @returns The configured effect model
     */
    static createCryptomatte(layer: number | null, selection: string | null, display: number | null, matteOnly: boolean | null, layerName: string | null): Effect;
    /**
     * Create a configured `Cryptomatte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cryptomatte` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createCryptomatte(options: CreateCryptomatteOptions): Effect;
    /**
     * Create a configured `Cryptomatte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cryptomatte` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createCryptomatte(...args: unknown[]): Effect {
        const options: CreateCryptomatteOptions =
            args.length === 1 && isCreateCryptomatteOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ layer: args[0], selection: args[1], display: args[2], matteOnly: args[3], layerName: args[4] } as CreateCryptomatteOptions)
            : (() => {
                  throw new TypeError(`createCryptomatte: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ThreeDChannelEffectsAPI(this.configuration).createCryptomatte(options));
    }

    /**
     * Create a configured `Depth Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param depth Depth [range -1000000..1000000].
     * @param feather Feather [range 0..1000000].
     * @param invert Invert.
     *
     * @returns The configured effect model
     */
    static createDepthMatte(depth: number | null, feather: number | null, invert: boolean | null): Effect;
    /**
     * Create a configured `Depth Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Depth Matte` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createDepthMatte(options: CreateDepthMatteOptions): Effect;
    /**
     * Create a configured `Depth Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Depth Matte` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createDepthMatte(...args: unknown[]): Effect {
        const options: CreateDepthMatteOptions =
            args.length === 1 && isCreateDepthMatteOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ depth: args[0], feather: args[1], invert: args[2] } as CreateDepthMatteOptions)
            : (() => {
                  throw new TypeError(`createDepthMatte: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ThreeDChannelEffectsAPI(this.configuration).createDepthMatte(options));
    }

    /**
     * Create a configured `Depth of Field` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param focalPlane Focal Plane [range -1000000..1000000].
     * @param maximumRadius Maximum Radius [range 0..500].
     * @param focalPlaneThickness Focal Plane Thickness [range 0..1000000].
     * @param focalBias Focal Bias [range 0..100].
     *
     * @returns The configured effect model
     */
    static createDepthOfField(focalPlane: number | null, maximumRadius: number | null, focalPlaneThickness: number | null, focalBias: number | null): Effect;
    /**
     * Create a configured `Depth of Field` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Depth of Field` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createDepthOfField(options: CreateDepthOfFieldOptions): Effect;
    /**
     * Create a configured `Depth of Field` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Depth of Field` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createDepthOfField(...args: unknown[]): Effect {
        const options: CreateDepthOfFieldOptions =
            args.length === 1 && isCreateDepthOfFieldOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ focalPlane: args[0], maximumRadius: args[1], focalPlaneThickness: args[2], focalBias: args[3] } as CreateDepthOfFieldOptions)
            : (() => {
                  throw new TypeError(`createDepthOfField: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ThreeDChannelEffectsAPI(this.configuration).createDepthOfField(options));
    }

    /**
     * Create a configured `EXtractoR` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param red Red.
     * @param green Green.
     * @param blue Blue.
     * @param alpha Alpha.
     * @param blackPoint Black Point [range -1000000..1000000].
     * @param whitePoint White Point [range -1000000..1000000].
     * @param unMult UnMult.
     * @param clip Clip.
     *
     * @returns The configured effect model
     */
    static createEXtractoR(red: string | null, green: string | null, blue: string | null, alpha: string | null, blackPoint: number | null, whitePoint: number | null, unMult: boolean | null, clip: boolean | null): Effect;
    /**
     * Create a configured `EXtractoR` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `EXtractoR` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createEXtractoR(options: CreateEXtractoROptions): Effect;
    /**
     * Create a configured `EXtractoR` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `EXtractoR` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createEXtractoR(...args: unknown[]): Effect {
        const options: CreateEXtractoROptions =
            args.length === 1 && isCreateEXtractoROptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ red: args[0], green: args[1], blue: args[2], alpha: args[3], blackPoint: args[4], whitePoint: args[5], unMult: args[6], clip: args[7] } as CreateEXtractoROptions)
            : (() => {
                  throw new TypeError(`createEXtractoR: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ThreeDChannelEffectsAPI(this.configuration).createEXtractoR(options));
    }

    /**
     * Create a configured `Fog 3D` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param fogColor Fog Color.
     * @param fogStartDepth Fog Start Depth [range -1000000..1000000].
     * @param fogEndDepth Fog End Depth [range -1000000..1000000].
     * @param fogOpacity Fog Opacity [range 0..100].
     * @param scatteringDensity Scattering Density [range 0..100].
     * @param foggyBackground Foggy Background.
     * @param gradientLayer Gradient Layer.
     * @param layerContribution Layer Contribution [range 0..100].
     *
     * @returns The configured effect model
     */
    static createFog3D(fogColor: Color4 | null, fogStartDepth: number | null, fogEndDepth: number | null, fogOpacity: number | null, scatteringDensity: number | null, foggyBackground: boolean | null, gradientLayer: number | null, layerContribution: number | null): Effect;
    /**
     * Create a configured `Fog 3D` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fog 3D` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createFog3D(options: CreateFog3DOptions): Effect;
    /**
     * Create a configured `Fog 3D` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fog 3D` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createFog3D(...args: unknown[]): Effect {
        const options: CreateFog3DOptions =
            args.length === 1 && isCreateFog3DOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ fogColor: args[0], fogStartDepth: args[1], fogEndDepth: args[2], fogOpacity: args[3], scatteringDensity: args[4], foggyBackground: args[5], gradientLayer: args[6], layerContribution: args[7] } as CreateFog3DOptions)
            : (() => {
                  throw new TypeError(`createFog3D: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ThreeDChannelEffectsAPI(this.configuration).createFog3D(options));
    }

    /**
     * Create a configured `ID Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param auxChannel Aux. Channel (0: Object ID, 1: Material ID).
     * @param idSelection ID Selection [range 0..65535].
     * @param feather Feather [range 0..100].
     * @param invert Invert.
     * @param useCoverage Use Coverage.
     *
     * @returns The configured effect model
     */
    static createIDMatte(auxChannel: number | null, idSelection: number | null, feather: number | null, invert: boolean | null, useCoverage: boolean | null): Effect;
    /**
     * Create a configured `ID Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `ID Matte` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createIDMatte(options: CreateIDMatteOptions): Effect;
    /**
     * Create a configured `ID Matte` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `ID Matte` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createIDMatte(...args: unknown[]): Effect {
        const options: CreateIDMatteOptions =
            args.length === 1 && isCreateIDMatteOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ auxChannel: args[0], idSelection: args[1], feather: args[2], invert: args[3], useCoverage: args[4] } as CreateIDMatteOptions)
            : (() => {
                  throw new TypeError(`createIDMatte: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ThreeDChannelEffectsAPI(this.configuration).createIDMatte(options));
    }

    /**
     * Create a configured `IDentifier` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param channelType Channel Type (0: Object ID, 1: Material ID).
     * @param display Display (0: Colors, 1: Luma Matte, 2: Alpha Matte, 3: Raw).
     * @param id ID [range 0..65535].
     *
     * @returns The configured effect model
     */
    static createIDentifier(channelType: number | null, display: number | null, id: number | null): Effect;
    /**
     * Create a configured `IDentifier` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `IDentifier` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createIDentifier(options: CreateIDentifierOptions): Effect;
    /**
     * Create a configured `IDentifier` 3D Channel effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `IDentifier` 3D Channel effect.
     *
     * @returns The configured effect model
     */
    static createIDentifier(...args: unknown[]): Effect {
        const options: CreateIDentifierOptions =
            args.length === 1 && isCreateIDentifierOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ channelType: args[0], display: args[1], id: args[2] } as CreateIDentifierOptions)
            : (() => {
                  throw new TypeError(`createIDentifier: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ThreeDChannelEffectsAPI(this.configuration).createIDentifier(options));
    }
}
