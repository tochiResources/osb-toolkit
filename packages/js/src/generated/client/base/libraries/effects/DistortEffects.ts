import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { DistortEffectsAPI } from '../../../../api/effects/DistortEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CreateBezierWarpOptions, CreateBulgeOptions, CreateCornerPinOptions, CreateDetailPreservingUpscaleOptions, CreateDirectionalSmearOptions, CreateDisplacementMapOptions, CreateDualLensWarpOptions, CreateDualSplitWarpOptions, CreateFlexibleBendOptions, CreateLensDistortionOptions, CreateLiquifyOptions, CreateMagnifyOptions, CreateMeshWarpOptions, CreateMirrorOptions, CreateOffsetOptions, CreateOpticsCompensationOptions, CreateOrganicDisplacementOptions, CreatePageCurlOptions, CreatePerspectivePinOptions, CreatePolarCoordinatesOptions, CreatePulsedRippleOptions, CreatePuppetOptions, CreateReshapeOptions, CreateRippleOptions, CreateRollingShutterRepairOptions, CreateScaledTilesOptions, CreateSlantOptions, CreateSmearOptions, CreateSpherizeOptions, CreateSplitWarpOptions, CreateTileGridOptions, CreateTransformOptions, CreateTurbulentDisplaceOptions, CreateTwirlLegacyOptions, CreateTwirlOptions, CreateTwoPointBendOptions, CreateWarpOptions, CreateWarpStabilizerOptions, CreateWaveWarpOptions } from '../../../options';
import { isCreateBezierWarpOptions, isCreateBulgeOptions, isCreateCornerPinOptions, isCreateDetailPreservingUpscaleOptions, isCreateDirectionalSmearOptions, isCreateDisplacementMapOptions, isCreateDualLensWarpOptions, isCreateDualSplitWarpOptions, isCreateFlexibleBendOptions, isCreateLensDistortionOptions, isCreateLiquifyOptions, isCreateMagnifyOptions, isCreateMeshWarpOptions, isCreateMirrorOptions, isCreateOffsetOptions, isCreateOpticsCompensationOptions, isCreateOrganicDisplacementOptions, isCreatePageCurlOptions, isCreatePerspectivePinOptions, isCreatePolarCoordinatesOptions, isCreatePulsedRippleOptions, isCreatePuppetOptions, isCreateReshapeOptions, isCreateRippleOptions, isCreateRollingShutterRepairOptions, isCreateScaledTilesOptions, isCreateSlantOptions, isCreateSmearOptions, isCreateSpherizeOptions, isCreateSplitWarpOptions, isCreateTileGridOptions, isCreateTransformOptions, isCreateTurbulentDisplaceOptions, isCreateTwirlLegacyOptions, isCreateTwirlOptions, isCreateTwoPointBendOptions, isCreateWarpOptions, isCreateWarpStabilizerOptions, isCreateWaveWarpOptions } from '../../../options';

/**
 * The stateless osbClient `DistortEffects` base client.
 */
export abstract class DistortEffects {
    /** The stateless native bridge configuration resolved by the `DistortEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `DistortEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `DistortEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `DistortEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `Bezier Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param topLeftVertex Top Left Vertex.
     * @param topLeftTangent Top Left Tangent.
     * @param topRightTangent Top Right Tangent.
     * @param rightTopVertex Right Top Vertex.
     * @param rightTopTangent Right Top Tangent.
     * @param rightBottomTangent Right Bottom Tangent.
     * @param bottomRightVertex Bottom Right Vertex.
     * @param bottomRightTangent Bottom Right Tangent.
     * @param bottomLeftTangent Bottom Left Tangent.
     * @param leftBottomVertex Left Bottom Vertex.
     * @param leftBottomTangent Left Bottom Tangent.
     * @param leftTopTangent Left Top Tangent.
     * @param quality Quality [range 1..10].
     *
     * @returns The configured effect model
     */
    static createBezierWarp(topLeftVertex: Vector2 | null, topLeftTangent: Vector2 | null, topRightTangent: Vector2 | null, rightTopVertex: Vector2 | null, rightTopTangent: Vector2 | null, rightBottomTangent: Vector2 | null, bottomRightVertex: Vector2 | null, bottomRightTangent: Vector2 | null, bottomLeftTangent: Vector2 | null, leftBottomVertex: Vector2 | null, leftBottomTangent: Vector2 | null, leftTopTangent: Vector2 | null, quality: number | null): Effect;
    /**
     * Create a configured `Bezier Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bezier Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createBezierWarp(options: CreateBezierWarpOptions): Effect;
    /**
     * Create a configured `Bezier Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bezier Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createBezierWarp(...args: unknown[]): Effect {
        const options: CreateBezierWarpOptions =
            args.length === 1 && isCreateBezierWarpOptions(args[0])
            ? args[0]
            : args.length === 13
            ? ({ topLeftVertex: args[0], topLeftTangent: args[1], topRightTangent: args[2], rightTopVertex: args[3], rightTopTangent: args[4], rightBottomTangent: args[5], bottomRightVertex: args[6], bottomRightTangent: args[7], bottomLeftTangent: args[8], leftBottomVertex: args[9], leftBottomTangent: args[10], leftTopTangent: args[11], quality: args[12] } as CreateBezierWarpOptions)
            : (() => {
                  throw new TypeError(`createBezierWarp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createBezierWarp(options));
    }

    /**
     * Create a configured `Bulge` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param hradius Horizontal Radius [range 0..4000].
     * @param vradius Vertical Radius [range 0..4000].
     * @param center Bulge Center.
     * @param height Bulge Height [range -4..4].
     * @param taperRadius Taper Radius [range 0..100].
     * @param antialiasing Antialiasing (Best Qual Only) (0: Low, 1: High).
     * @param pinAllEdges Pin All Edges.
     *
     * @returns The configured effect model
     */
    static createBulge(hradius: number | null, vradius: number | null, center: Vector2 | null, height: number | null, taperRadius: number | null, antialiasing: number | null, pinAllEdges: boolean | null): Effect;
    /**
     * Create a configured `Bulge` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bulge` Distort effect.
     *
     * @returns The configured effect model
     */
    static createBulge(options: CreateBulgeOptions): Effect;
    /**
     * Create a configured `Bulge` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bulge` Distort effect.
     *
     * @returns The configured effect model
     */
    static createBulge(...args: unknown[]): Effect {
        const options: CreateBulgeOptions =
            args.length === 1 && isCreateBulgeOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ hradius: args[0], vradius: args[1], center: args[2], height: args[3], taperRadius: args[4], antialiasing: args[5], pinAllEdges: args[6] } as CreateBulgeOptions)
            : (() => {
                  throw new TypeError(`createBulge: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createBulge(options));
    }

    /**
     * Create a configured `Corner Pin` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param ul Upper Left.
     * @param ur Upper Right.
     * @param ll Lower Left.
     * @param lr Lower Right.
     *
     * @returns The configured effect model
     */
    static createCornerPin(ul: Vector2 | null, ur: Vector2 | null, ll: Vector2 | null, lr: Vector2 | null): Effect;
    /**
     * Create a configured `Corner Pin` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Corner Pin` Distort effect.
     *
     * @returns The configured effect model
     */
    static createCornerPin(options: CreateCornerPinOptions): Effect;
    /**
     * Create a configured `Corner Pin` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Corner Pin` Distort effect.
     *
     * @returns The configured effect model
     */
    static createCornerPin(...args: unknown[]): Effect {
        const options: CreateCornerPinOptions =
            args.length === 1 && isCreateCornerPinOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ ul: args[0], ur: args[1], ll: args[2], lr: args[3] } as CreateCornerPinOptions)
            : (() => {
                  throw new TypeError(`createCornerPin: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createCornerPin(options));
    }

    /**
     * Create a configured `Detail-preserving Upscale` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param scale Scale [range 100..1000].
     * @param reduceNoise Reduce Noise [range 0..100].
     * @param detail Detail [range 0..100].
     * @param alpha Alpha (0: Bilinear, 1: Bicubic).
     *
     * @returns The configured effect model
     */
    static createDetailPreservingUpscale(scale: number | null, reduceNoise: number | null, detail: number | null, alpha: number | null): Effect;
    /**
     * Create a configured `Detail-preserving Upscale` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Detail-preserving Upscale` Distort effect.
     *
     * @returns The configured effect model
     */
    static createDetailPreservingUpscale(options: CreateDetailPreservingUpscaleOptions): Effect;
    /**
     * Create a configured `Detail-preserving Upscale` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Detail-preserving Upscale` Distort effect.
     *
     * @returns The configured effect model
     */
    static createDetailPreservingUpscale(...args: unknown[]): Effect {
        const options: CreateDetailPreservingUpscaleOptions =
            args.length === 1 && isCreateDetailPreservingUpscaleOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ scale: args[0], reduceNoise: args[1], detail: args[2], alpha: args[3] } as CreateDetailPreservingUpscaleOptions)
            : (() => {
                  throw new TypeError(`createDetailPreservingUpscale: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createDetailPreservingUpscale(options));
    }

    /**
     * Create a configured `Directional Smear` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param from From.
     * @param to To.
     * @param reach Reach [range -100..100].
     * @param radius Radius [range 0..4000].
     * @param tipType Tip Type (0: Rounded, 1: Flat).
     *
     * @returns The configured effect model
     */
    static createDirectionalSmear(from: Vector2 | null, to: Vector2 | null, reach: number | null, radius: number | null, tipType: number | null): Effect;
    /**
     * Create a configured `Directional Smear` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Directional Smear` Distort effect.
     *
     * @returns The configured effect model
     */
    static createDirectionalSmear(options: CreateDirectionalSmearOptions): Effect;
    /**
     * Create a configured `Directional Smear` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Directional Smear` Distort effect.
     *
     * @returns The configured effect model
     */
    static createDirectionalSmear(...args: unknown[]): Effect {
        const options: CreateDirectionalSmearOptions =
            args.length === 1 && isCreateDirectionalSmearOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ from: args[0], to: args[1], reach: args[2], radius: args[3], tipType: args[4] } as CreateDirectionalSmearOptions)
            : (() => {
                  throw new TypeError(`createDirectionalSmear: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createDirectionalSmear(options));
    }

    /**
     * Create a configured `Displacement Map` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param displacementMapLayer Displacement Map Layer.
     * @param useForHorizontal Use For Horizontal Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     * @param maxHorizontal Max Horizontal Displacement [range -32000..32000].
     * @param useForVertical Use For Vertical Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     * @param maxVertical Max Vertical Displacement [range -32000..32000].
     * @param displacementMapBehavior Displacement Map Behavior (0: Center Map, 1: Stretch Map to Fit, 2: Tile Map).
     * @param wrapPixelsAround Wrap Pixels Around.
     * @param expandOutput Expand Output.
     *
     * @returns The configured effect model
     */
    static createDisplacementMap(displacementMapLayer: number | null, useForHorizontal: number | null, maxHorizontal: number | null, useForVertical: number | null, maxVertical: number | null, displacementMapBehavior: number | null, wrapPixelsAround: boolean | null, expandOutput: boolean | null): Effect;
    /**
     * Create a configured `Displacement Map` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Displacement Map` Distort effect.
     *
     * @returns The configured effect model
     */
    static createDisplacementMap(options: CreateDisplacementMapOptions): Effect;
    /**
     * Create a configured `Displacement Map` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Displacement Map` Distort effect.
     *
     * @returns The configured effect model
     */
    static createDisplacementMap(...args: unknown[]): Effect {
        const options: CreateDisplacementMapOptions =
            args.length === 1 && isCreateDisplacementMapOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ displacementMapLayer: args[0], useForHorizontal: args[1], maxHorizontal: args[2], useForVertical: args[3], maxVertical: args[4], displacementMapBehavior: args[5], wrapPixelsAround: args[6], expandOutput: args[7] } as CreateDisplacementMapOptions)
            : (() => {
                  throw new TypeError(`createDisplacementMap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createDisplacementMap(options));
    }

    /**
     * Create a configured `Dual Lens Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param finerControls Finer Controls.
     * @param knot1 Knot 1.
     * @param amount1 Amount 1 [range -400..100].
     * @param knot2 Knot 2.
     * @param amount2 Amount 2 [range -400..100].
     * @param tileEdges Tile Edges.
     * @param antialiasing Antialiasing (0: Low, 1: Medium, 2: High).
     * @param falloff Falloff [range 0.01..10].
     *
     * @returns The configured effect model
     */
    static createDualLensWarp(finerControls: boolean | null, knot1: Vector2 | null, amount1: number | null, knot2: Vector2 | null, amount2: number | null, tileEdges: boolean | null, antialiasing: number | null, falloff: number | null): Effect;
    /**
     * Create a configured `Dual Lens Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Dual Lens Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createDualLensWarp(options: CreateDualLensWarpOptions): Effect;
    /**
     * Create a configured `Dual Lens Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Dual Lens Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createDualLensWarp(...args: unknown[]): Effect {
        const options: CreateDualLensWarpOptions =
            args.length === 1 && isCreateDualLensWarpOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ finerControls: args[0], knot1: args[1], amount1: args[2], knot2: args[3], amount2: args[4], tileEdges: args[5], antialiasing: args[6], falloff: args[7] } as CreateDualLensWarpOptions)
            : (() => {
                  throw new TypeError(`createDualLensWarp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createDualLensWarp(options));
    }

    /**
     * Create a configured `Dual Split Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param pointA Point A.
     * @param pointB Point B.
     * @param split1 Split 1 [range 0..1000].
     * @param split2 Split 2 [range 0..1000].
     *
     * @returns The configured effect model
     */
    static createDualSplitWarp(pointA: Vector2 | null, pointB: Vector2 | null, split1: number | null, split2: number | null): Effect;
    /**
     * Create a configured `Dual Split Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Dual Split Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createDualSplitWarp(options: CreateDualSplitWarpOptions): Effect;
    /**
     * Create a configured `Dual Split Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Dual Split Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createDualSplitWarp(...args: unknown[]): Effect {
        const options: CreateDualSplitWarpOptions =
            args.length === 1 && isCreateDualSplitWarpOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ pointA: args[0], pointB: args[1], split1: args[2], split2: args[3] } as CreateDualSplitWarpOptions)
            : (() => {
                  throw new TypeError(`createDualSplitWarp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createDualSplitWarp(options));
    }

    /**
     * Create a configured `Flexible Bend` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Amount [range -200..200].
     * @param style Style (0: Bend, 1: Marilyn, 2: Sharp, 3: Boxer).
     * @param adjustToDistance Adjust To Distance.
     * @param top Top.
     * @param base Base.
     *
     * @returns The configured effect model
     */
    static createFlexibleBend(amount: number | null, style: number | null, adjustToDistance: boolean | null, top: Vector2 | null, base: Vector2 | null): Effect;
    /**
     * Create a configured `Flexible Bend` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Flexible Bend` Distort effect.
     *
     * @returns The configured effect model
     */
    static createFlexibleBend(options: CreateFlexibleBendOptions): Effect;
    /**
     * Create a configured `Flexible Bend` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Flexible Bend` Distort effect.
     *
     * @returns The configured effect model
     */
    static createFlexibleBend(...args: unknown[]): Effect {
        const options: CreateFlexibleBendOptions =
            args.length === 1 && isCreateFlexibleBendOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ amount: args[0], style: args[1], adjustToDistance: args[2], top: args[3], base: args[4] } as CreateFlexibleBendOptions)
            : (() => {
                  throw new TypeError(`createFlexibleBend: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createFlexibleBend(options));
    }

    /**
     * Create a configured `Lens Distortion` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param size Size [range 0..400].
     * @param convergence Convergence [range -100..100].
     *
     * @returns The configured effect model
     */
    static createLensDistortion(center: Vector2 | null, size: number | null, convergence: number | null): Effect;
    /**
     * Create a configured `Lens Distortion` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Lens Distortion` Distort effect.
     *
     * @returns The configured effect model
     */
    static createLensDistortion(options: CreateLensDistortionOptions): Effect;
    /**
     * Create a configured `Lens Distortion` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Lens Distortion` Distort effect.
     *
     * @returns The configured effect model
     */
    static createLensDistortion(...args: unknown[]): Effect {
        const options: CreateLensDistortionOptions =
            args.length === 1 && isCreateLensDistortionOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ center: args[0], size: args[1], convergence: args[2] } as CreateLensDistortionOptions)
            : (() => {
                  throw new TypeError(`createLensDistortion: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createLensDistortion(options));
    }

    /**
     * Create a configured `Liquify` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param tool Tool (0: Warp, 1: Turbulence, 2: Twirl Clockwise, 3: Twirl Counterclockwise, 4: Pucker, 5: Bloat, 6: Shift Pixels, 7: Reflection, 8: Clone, 9: Reconstruction, 10: Freeze, 11: Thaw).
     * @param brushSize Brush Size [range 1..600].
     * @param brushPressure Brush Pressure [range 1..100].
     * @param freezeAreaMask Freeze Area Mask.
     * @param turbulentJitter Turbulent Jitter [range 1..100].
     * @param reconstructionMode Reconstruction Mode (0: Revert, 1: Displace, 2: Amplitwist, 3: Affine).
     * @param viewFreezeAreaMask View Freeze Area Mask.
     * @param viewMesh View Mesh.
     * @param meshSize Mesh Size (0: Small, 1: Medium, 2: Large).
     * @param meshColor Mesh Color.
     * @param distortionMeshOffset Distortion Mesh Offset.
     * @param distortionPercentage Distortion Percentage [range 0..200].
     * @param distortionDisplayQuality Distortion Display Quality (0: Draft, 1: Smooth).
     *
     * @returns The configured effect model
     */
    static createLiquify(tool: number | null, brushSize: number | null, brushPressure: number | null, freezeAreaMask: number | null, turbulentJitter: number | null, reconstructionMode: number | null, viewFreezeAreaMask: boolean | null, viewMesh: boolean | null, meshSize: number | null, meshColor: Color4 | null, distortionMeshOffset: Vector2 | null, distortionPercentage: number | null, distortionDisplayQuality: number | null): Effect;
    /**
     * Create a configured `Liquify` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Liquify` Distort effect.
     *
     * @returns The configured effect model
     */
    static createLiquify(options: CreateLiquifyOptions): Effect;
    /**
     * Create a configured `Liquify` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Liquify` Distort effect.
     *
     * @returns The configured effect model
     */
    static createLiquify(...args: unknown[]): Effect {
        const options: CreateLiquifyOptions =
            args.length === 1 && isCreateLiquifyOptions(args[0])
            ? args[0]
            : args.length === 13
            ? ({ tool: args[0], brushSize: args[1], brushPressure: args[2], freezeAreaMask: args[3], turbulentJitter: args[4], reconstructionMode: args[5], viewFreezeAreaMask: args[6], viewMesh: args[7], meshSize: args[8], meshColor: args[9], distortionMeshOffset: args[10], distortionPercentage: args[11], distortionDisplayQuality: args[12] } as CreateLiquifyOptions)
            : (() => {
                  throw new TypeError(`createLiquify: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createLiquify(options));
    }

    /**
     * Create a configured `Magnify` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param shape Shape (0: Circle, 1: Square).
     * @param center Center.
     * @param magnification Magnification [range 1..10000].
     * @param link Link (0: None, 1: Size To Magnification, 2: Size & Feather To Magnification).
     * @param size Size [range 0..4000].
     * @param feather Feather [range 0..4000].
     * @param opacity Opacity [range 0..100].
     * @param scaling Scaling (0: Standard, 1: Soft, 2: Scatter).
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).
     * @param resizeLayer Resize Layer.
     *
     * @returns The configured effect model
     */
    static createMagnify(shape: number | null, center: Vector2 | null, magnification: number | null, link: number | null, size: number | null, feather: number | null, opacity: number | null, scaling: number | null, blendingMode: number | null, resizeLayer: boolean | null): Effect;
    /**
     * Create a configured `Magnify` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Magnify` Distort effect.
     *
     * @returns The configured effect model
     */
    static createMagnify(options: CreateMagnifyOptions): Effect;
    /**
     * Create a configured `Magnify` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Magnify` Distort effect.
     *
     * @returns The configured effect model
     */
    static createMagnify(...args: unknown[]): Effect {
        const options: CreateMagnifyOptions =
            args.length === 1 && isCreateMagnifyOptions(args[0])
            ? args[0]
            : args.length === 10
            ? ({ shape: args[0], center: args[1], magnification: args[2], link: args[3], size: args[4], feather: args[5], opacity: args[6], scaling: args[7], blendingMode: args[8], resizeLayer: args[9] } as CreateMagnifyOptions)
            : (() => {
                  throw new TypeError(`createMagnify: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createMagnify(options));
    }

    /**
     * Create a configured `Mesh Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param rows Rows [range 1..31].
     * @param columns Columns [range 1..31].
     * @param quality Quality [range 1..10].
     *
     * @returns The configured effect model
     */
    static createMeshWarp(rows: number | null, columns: number | null, quality: number | null): Effect;
    /**
     * Create a configured `Mesh Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Mesh Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createMeshWarp(options: CreateMeshWarpOptions): Effect;
    /**
     * Create a configured `Mesh Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Mesh Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createMeshWarp(...args: unknown[]): Effect {
        const options: CreateMeshWarpOptions =
            args.length === 1 && isCreateMeshWarpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ rows: args[0], columns: args[1], quality: args[2] } as CreateMeshWarpOptions)
            : (() => {
                  throw new TypeError(`createMeshWarp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createMeshWarp(options));
    }

    /**
     * Create a configured `Mirror` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param center Reflection Center.
     * @param angle Reflection Angle.
     *
     * @returns The configured effect model
     */
    static createMirror(center: Vector2 | null, angle: number | null): Effect;
    /**
     * Create a configured `Mirror` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Mirror` Distort effect.
     *
     * @returns The configured effect model
     */
    static createMirror(options: CreateMirrorOptions): Effect;
    /**
     * Create a configured `Mirror` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Mirror` Distort effect.
     *
     * @returns The configured effect model
     */
    static createMirror(...args: unknown[]): Effect {
        const options: CreateMirrorOptions =
            args.length === 1 && isCreateMirrorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ center: args[0], angle: args[1] } as CreateMirrorOptions)
            : (() => {
                  throw new TypeError(`createMirror: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createMirror(options));
    }

    /**
     * Create a configured `Offset` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param shift Shift Center To.
     * @param blend Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createOffset(shift: Vector2 | null, blend: number | null): Effect;
    /**
     * Create a configured `Offset` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Offset` Distort effect.
     *
     * @returns The configured effect model
     */
    static createOffset(options: CreateOffsetOptions): Effect;
    /**
     * Create a configured `Offset` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Offset` Distort effect.
     *
     * @returns The configured effect model
     */
    static createOffset(...args: unknown[]): Effect {
        const options: CreateOffsetOptions =
            args.length === 1 && isCreateOffsetOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ shift: args[0], blend: args[1] } as CreateOffsetOptions)
            : (() => {
                  throw new TypeError(`createOffset: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createOffset(options));
    }

    /**
     * Create a configured `Optics Compensation` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param fieldOfView Field Of View (FOV) [range 0..180].
     * @param reverseLensDistortion Reverse Lens Distortion.
     * @param fovOrientation FOV Orientation (0: Horizontal, 1: Vertical, 2: Diagonal).
     * @param viewCenter View Center.
     * @param optimalPixels Optimal Pixels (Invalidates Resize).
     * @param resize Resize (0: Off, 1: Max 2X, 2: Max 4X, 3: Unlimited).
     *
     * @returns The configured effect model
     */
    static createOpticsCompensation(fieldOfView: number | null, reverseLensDistortion: boolean | null, fovOrientation: number | null, viewCenter: Vector2 | null, optimalPixels: boolean | null, resize: number | null): Effect;
    /**
     * Create a configured `Optics Compensation` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Optics Compensation` Distort effect.
     *
     * @returns The configured effect model
     */
    static createOpticsCompensation(options: CreateOpticsCompensationOptions): Effect;
    /**
     * Create a configured `Optics Compensation` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Optics Compensation` Distort effect.
     *
     * @returns The configured effect model
     */
    static createOpticsCompensation(...args: unknown[]): Effect {
        const options: CreateOpticsCompensationOptions =
            args.length === 1 && isCreateOpticsCompensationOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ fieldOfView: args[0], reverseLensDistortion: args[1], fovOrientation: args[2], viewCenter: args[3], optimalPixels: args[4], resize: args[5] } as CreateOpticsCompensationOptions)
            : (() => {
                  throw new TypeError(`createOpticsCompensation: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createOpticsCompensation(options));
    }

    /**
     * Create a configured `Organic Displacement` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param blobLayer Blob Layer.
     * @param property Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
     * @param softness Softness [range 0..500].
     * @param cutAway Cut Away [range 0..100].
     * @param using Using (0: Effect Light, 1: AE Lights).
     * @param lightIntensity Light Intensity [range 0..1000].
     * @param lightColor Light Color.
     * @param lightType Light Type (0: Distant Light, 1: Point Light).
     * @param lightHeight Light Height [range 0..100].
     * @param lightPosition Light Position.
     * @param lightDirection Light Direction.
     * @param ambient Ambient [range 0..200].
     * @param diffuse Diffuse [range 0..200].
     * @param specular Specular [range 0..200].
     * @param roughness Roughness [range 0.001..1].
     * @param metal Metal [range 0..100].
     *
     * @returns The configured effect model
     */
    static createOrganicDisplacement(blobLayer: number | null, property: number | null, softness: number | null, cutAway: number | null, using: number | null, lightIntensity: number | null, lightColor: Color4 | null, lightType: number | null, lightHeight: number | null, lightPosition: Vector2 | null, lightDirection: number | null, ambient: number | null, diffuse: number | null, specular: number | null, roughness: number | null, metal: number | null): Effect;
    /**
     * Create a configured `Organic Displacement` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Organic Displacement` Distort effect.
     *
     * @returns The configured effect model
     */
    static createOrganicDisplacement(options: CreateOrganicDisplacementOptions): Effect;
    /**
     * Create a configured `Organic Displacement` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Organic Displacement` Distort effect.
     *
     * @returns The configured effect model
     */
    static createOrganicDisplacement(...args: unknown[]): Effect {
        const options: CreateOrganicDisplacementOptions =
            args.length === 1 && isCreateOrganicDisplacementOptions(args[0])
            ? args[0]
            : args.length === 16
            ? ({ blobLayer: args[0], property: args[1], softness: args[2], cutAway: args[3], using: args[4], lightIntensity: args[5], lightColor: args[6], lightType: args[7], lightHeight: args[8], lightPosition: args[9], lightDirection: args[10], ambient: args[11], diffuse: args[12], specular: args[13], roughness: args[14], metal: args[15] } as CreateOrganicDisplacementOptions)
            : (() => {
                  throw new TypeError(`createOrganicDisplacement: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createOrganicDisplacement(options));
    }

    /**
     * Create a configured `Page Curl` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param controls Controls (0: Classic UI, 1: Top Left Corner, 2: Top Right Corner, 3: Bottom Left Corner, 4: Bottom Right Corner).
     * @param foldPosition Fold Position.
     * @param foldDirection Fold Direction.
     * @param foldRadius Fold Radius [range 0..1000].
     * @param lightDirection Light Direction.
     * @param render Render (0: Front & Back Page, 1: Back Page, 2: Front Page).
     * @param backPage Back Page.
     * @param backPageOpacity Back Opacity [range 0..100].
     * @param paperColor Paper Color.
     *
     * @returns The configured effect model
     */
    static createPageCurl(controls: number | null, foldPosition: Vector2 | null, foldDirection: number | null, foldRadius: number | null, lightDirection: number | null, render: number | null, backPage: number | null, backPageOpacity: number | null, paperColor: Color4 | null): Effect;
    /**
     * Create a configured `Page Curl` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Page Curl` Distort effect.
     *
     * @returns The configured effect model
     */
    static createPageCurl(options: CreatePageCurlOptions): Effect;
    /**
     * Create a configured `Page Curl` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Page Curl` Distort effect.
     *
     * @returns The configured effect model
     */
    static createPageCurl(...args: unknown[]): Effect {
        const options: CreatePageCurlOptions =
            args.length === 1 && isCreatePageCurlOptions(args[0])
            ? args[0]
            : args.length === 9
            ? ({ controls: args[0], foldPosition: args[1], foldDirection: args[2], foldRadius: args[3], lightDirection: args[4], render: args[5], backPage: args[6], backPageOpacity: args[7], paperColor: args[8] } as CreatePageCurlOptions)
            : (() => {
                  throw new TypeError(`createPageCurl: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createPageCurl(options));
    }

    /**
     * Create a configured `Perspective Pin` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param topLeft Top Left.
     * @param topRight Top Right.
     * @param bottomLeft Bottom Left.
     * @param bottomRight Bottom Right.
     * @param perspective Perspective [range 0..100].
     * @param unstretch Unstretch.
     * @param expandTop Top [range -200..1000].
     * @param expandLeft Left [range -200..1000].
     * @param expandRight Right [range -200..1000].
     * @param expandBottom Bottom [range -200..1000].
     *
     * @returns The configured effect model
     */
    static createPerspectivePin(topLeft: Vector2 | null, topRight: Vector2 | null, bottomLeft: Vector2 | null, bottomRight: Vector2 | null, perspective: number | null, unstretch: boolean | null, expandTop: number | null, expandLeft: number | null, expandRight: number | null, expandBottom: number | null): Effect;
    /**
     * Create a configured `Perspective Pin` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Perspective Pin` Distort effect.
     *
     * @returns The configured effect model
     */
    static createPerspectivePin(options: CreatePerspectivePinOptions): Effect;
    /**
     * Create a configured `Perspective Pin` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Perspective Pin` Distort effect.
     *
     * @returns The configured effect model
     */
    static createPerspectivePin(...args: unknown[]): Effect {
        const options: CreatePerspectivePinOptions =
            args.length === 1 && isCreatePerspectivePinOptions(args[0])
            ? args[0]
            : args.length === 10
            ? ({ topLeft: args[0], topRight: args[1], bottomLeft: args[2], bottomRight: args[3], perspective: args[4], unstretch: args[5], expandTop: args[6], expandLeft: args[7], expandRight: args[8], expandBottom: args[9] } as CreatePerspectivePinOptions)
            : (() => {
                  throw new TypeError(`createPerspectivePin: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createPerspectivePin(options));
    }

    /**
     * Create a configured `Polar Coordinates` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param interpolation Interpolation [range 0..100].
     * @param conversion Type of Conversion (0: Rect to Polar, 1: Polar to Rect).
     *
     * @returns The configured effect model
     */
    static createPolarCoordinates(interpolation: number | null, conversion: number | null): Effect;
    /**
     * Create a configured `Polar Coordinates` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Polar Coordinates` Distort effect.
     *
     * @returns The configured effect model
     */
    static createPolarCoordinates(options: CreatePolarCoordinatesOptions): Effect;
    /**
     * Create a configured `Polar Coordinates` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Polar Coordinates` Distort effect.
     *
     * @returns The configured effect model
     */
    static createPolarCoordinates(...args: unknown[]): Effect {
        const options: CreatePolarCoordinatesOptions =
            args.length === 1 && isCreatePolarCoordinatesOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ interpolation: args[0], conversion: args[1] } as CreatePolarCoordinatesOptions)
            : (() => {
                  throw new TypeError(`createPolarCoordinates: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createPolarCoordinates(options));
    }

    /**
     * Create a configured `Pulsed Ripple` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param pulseLevel Pulse Level (animate) [range -1000..1000].
     * @param timeSpan Time Span (sec) [range 0.01..100].
     * @param amplitude Amplitude [range -1000..1000].
     * @param renderBump Render Bump As Well.
     *
     * @returns The configured effect model
     */
    static createPulsedRipple(center: Vector2 | null, pulseLevel: number | null, timeSpan: number | null, amplitude: number | null, renderBump: boolean | null): Effect;
    /**
     * Create a configured `Pulsed Ripple` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Pulsed Ripple` Distort effect.
     *
     * @returns The configured effect model
     */
    static createPulsedRipple(options: CreatePulsedRippleOptions): Effect;
    /**
     * Create a configured `Pulsed Ripple` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Pulsed Ripple` Distort effect.
     *
     * @returns The configured effect model
     */
    static createPulsedRipple(...args: unknown[]): Effect {
        const options: CreatePulsedRippleOptions =
            args.length === 1 && isCreatePulsedRippleOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ center: args[0], pulseLevel: args[1], timeSpan: args[2], amplitude: args[3], renderBump: args[4] } as CreatePulsedRippleOptions)
            : (() => {
                  throw new TypeError(`createPulsedRipple: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createPulsedRipple(options));
    }

    /**
     * Create a configured `Puppet` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param refinement Mesh Rotation Refinement [range 0..100].
     *
     * @returns The configured effect model
     */
    static createPuppet(refinement: number | null): Effect;
    /**
     * Create a configured `Puppet` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Puppet` Distort effect.
     *
     * @returns The configured effect model
     */
    static createPuppet(options: CreatePuppetOptions): Effect;
    /**
     * Create a configured `Puppet` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Puppet` Distort effect.
     *
     * @returns The configured effect model
     */
    static createPuppet(...args: unknown[]): Effect {
        const options: CreatePuppetOptions =
            args.length === 1 && isCreatePuppetOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ refinement: args[0] } as CreatePuppetOptions)
            : (() => {
                  throw new TypeError(`createPuppet: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createPuppet(options));
    }

    /**
     * Create a configured `Reshape` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param sourceMask Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     * @param destinationMask Destination Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     * @param boundaryMask Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     * @param percent Percent [range 0..100].
     * @param elasticity Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).
     * @param interpolation Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).
     *
     * @returns The configured effect model
     */
    static createReshape(sourceMask: number | null, destinationMask: number | null, boundaryMask: number | null, percent: number | null, elasticity: number | null, interpolation: number | null): Effect;
    /**
     * Create a configured `Reshape` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Reshape` Distort effect.
     *
     * @returns The configured effect model
     */
    static createReshape(options: CreateReshapeOptions): Effect;
    /**
     * Create a configured `Reshape` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Reshape` Distort effect.
     *
     * @returns The configured effect model
     */
    static createReshape(...args: unknown[]): Effect {
        const options: CreateReshapeOptions =
            args.length === 1 && isCreateReshapeOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ sourceMask: args[0], destinationMask: args[1], boundaryMask: args[2], percent: args[3], elasticity: args[4], interpolation: args[5] } as CreateReshapeOptions)
            : (() => {
                  throw new TypeError(`createReshape: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createReshape(options));
    }

    /**
     * Create a configured `Ripple` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..100].
     * @param center Center of Ripple.
     * @param conversion Type of Conversion (0: Asymmetric, 1: Symmetric).
     * @param speed Wave Speed [range -15..15].
     * @param waveWidth Wave Width [range 1..1000].
     * @param waveHeight Wave Height [range 0..400].
     * @param phase Ripple Phase.
     *
     * @returns The configured effect model
     */
    static createRipple(radius: number | null, center: Vector2 | null, conversion: number | null, speed: number | null, waveWidth: number | null, waveHeight: number | null, phase: number | null): Effect;
    /**
     * Create a configured `Ripple` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Ripple` Distort effect.
     *
     * @returns The configured effect model
     */
    static createRipple(options: CreateRippleOptions): Effect;
    /**
     * Create a configured `Ripple` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Ripple` Distort effect.
     *
     * @returns The configured effect model
     */
    static createRipple(...args: unknown[]): Effect {
        const options: CreateRippleOptions =
            args.length === 1 && isCreateRippleOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ radius: args[0], center: args[1], conversion: args[2], speed: args[3], waveWidth: args[4], waveHeight: args[5], phase: args[6] } as CreateRippleOptions)
            : (() => {
                  throw new TypeError(`createRipple: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createRipple(options));
    }

    /**
     * Create a configured `Rolling Shutter Repair` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param rollingShutterRate Rolling Shutter Rate [range 0..100].
     * @param scanDirection Scan Direction (0: Top → Bottom, 1: Bottom → Top, 2: Left → Right, 3: Right → Left).
     * @param advancedMethod Method (0: Warp, 1: Pixel Motion).
     * @param advancedDetailedAnalysis Detailed Analysis.
     * @param advancedPixelMotionDetail Pixel Motion Detail [range 0..100].
     *
     * @returns The configured effect model
     */
    static createRollingShutterRepair(rollingShutterRate: number | null, scanDirection: number | null, advancedMethod: number | null, advancedDetailedAnalysis: boolean | null, advancedPixelMotionDetail: number | null): Effect;
    /**
     * Create a configured `Rolling Shutter Repair` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Rolling Shutter Repair` Distort effect.
     *
     * @returns The configured effect model
     */
    static createRollingShutterRepair(options: CreateRollingShutterRepairOptions): Effect;
    /**
     * Create a configured `Rolling Shutter Repair` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Rolling Shutter Repair` Distort effect.
     *
     * @returns The configured effect model
     */
    static createRollingShutterRepair(...args: unknown[]): Effect {
        const options: CreateRollingShutterRepairOptions =
            args.length === 1 && isCreateRollingShutterRepairOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ rollingShutterRate: args[0], scanDirection: args[1], advancedMethod: args[2], advancedDetailedAnalysis: args[3], advancedPixelMotionDetail: args[4] } as CreateRollingShutterRepairOptions)
            : (() => {
                  throw new TypeError(`createRollingShutterRepair: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createRollingShutterRepair(options));
    }

    /**
     * Create a configured `Scaled Tiles` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param scale Scale [range 1..10000].
     * @param center Center.
     * @param blendWithOriginal Blend w. Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createScaledTiles(scale: number | null, center: Vector2 | null, blendWithOriginal: number | null): Effect;
    /**
     * Create a configured `Scaled Tiles` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Scaled Tiles` Distort effect.
     *
     * @returns The configured effect model
     */
    static createScaledTiles(options: CreateScaledTilesOptions): Effect;
    /**
     * Create a configured `Scaled Tiles` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Scaled Tiles` Distort effect.
     *
     * @returns The configured effect model
     */
    static createScaledTiles(...args: unknown[]): Effect {
        const options: CreateScaledTilesOptions =
            args.length === 1 && isCreateScaledTilesOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ scale: args[0], center: args[1], blendWithOriginal: args[2] } as CreateScaledTilesOptions)
            : (() => {
                  throw new TypeError(`createScaledTiles: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createScaledTiles(options));
    }

    /**
     * Create a configured `Slant` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param slant Slant [range -1000..1000].
     * @param stretching Stretching.
     * @param height Height [range -1000..1000].
     * @param floor Floor.
     * @param setColor Set Color.
     * @param color Color.
     *
     * @returns The configured effect model
     */
    static createSlant(slant: number | null, stretching: boolean | null, height: number | null, floor: Vector2 | null, setColor: boolean | null, color: Color4 | null): Effect;
    /**
     * Create a configured `Slant` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Slant` Distort effect.
     *
     * @returns The configured effect model
     */
    static createSlant(options: CreateSlantOptions): Effect;
    /**
     * Create a configured `Slant` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Slant` Distort effect.
     *
     * @returns The configured effect model
     */
    static createSlant(...args: unknown[]): Effect {
        const options: CreateSlantOptions =
            args.length === 1 && isCreateSlantOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ slant: args[0], stretching: args[1], height: args[2], floor: args[3], setColor: args[4], color: args[5] } as CreateSlantOptions)
            : (() => {
                  throw new TypeError(`createSlant: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createSlant(options));
    }

    /**
     * Create a configured `Smear` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param sourceMask Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     * @param boundaryMask Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
     * @param maskOffset Mask Offset.
     * @param maskRotation Mask Rotation.
     * @param maskScale Mask Scale [range 1..1000].
     * @param percent Percent [range 0..100].
     * @param elasticity Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).
     * @param interpolation Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).
     *
     * @returns The configured effect model
     */
    static createSmear(sourceMask: number | null, boundaryMask: number | null, maskOffset: Vector2 | null, maskRotation: number | null, maskScale: number | null, percent: number | null, elasticity: number | null, interpolation: number | null): Effect;
    /**
     * Create a configured `Smear` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Smear` Distort effect.
     *
     * @returns The configured effect model
     */
    static createSmear(options: CreateSmearOptions): Effect;
    /**
     * Create a configured `Smear` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Smear` Distort effect.
     *
     * @returns The configured effect model
     */
    static createSmear(...args: unknown[]): Effect {
        const options: CreateSmearOptions =
            args.length === 1 && isCreateSmearOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ sourceMask: args[0], boundaryMask: args[1], maskOffset: args[2], maskRotation: args[3], maskScale: args[4], percent: args[5], elasticity: args[6], interpolation: args[7] } as CreateSmearOptions)
            : (() => {
                  throw new TypeError(`createSmear: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createSmear(options));
    }

    /**
     * Create a configured `Spherize` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param radius Radius [range 0..2500].
     * @param center Center of Sphere.
     *
     * @returns The configured effect model
     */
    static createSpherize(radius: number | null, center: Vector2 | null): Effect;
    /**
     * Create a configured `Spherize` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Spherize` Distort effect.
     *
     * @returns The configured effect model
     */
    static createSpherize(options: CreateSpherizeOptions): Effect;
    /**
     * Create a configured `Spherize` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Spherize` Distort effect.
     *
     * @returns The configured effect model
     */
    static createSpherize(...args: unknown[]): Effect {
        const options: CreateSpherizeOptions =
            args.length === 1 && isCreateSpherizeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ radius: args[0], center: args[1] } as CreateSpherizeOptions)
            : (() => {
                  throw new TypeError(`createSpherize: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createSpherize(options));
    }

    /**
     * Create a configured `Split Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param pointA Point A.
     * @param pointB Point B.
     * @param split Split [range 0..1000].
     *
     * @returns The configured effect model
     */
    static createSplitWarp(pointA: Vector2 | null, pointB: Vector2 | null, split: number | null): Effect;
    /**
     * Create a configured `Split Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Split Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createSplitWarp(options: CreateSplitWarpOptions): Effect;
    /**
     * Create a configured `Split Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Split Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createSplitWarp(...args: unknown[]): Effect {
        const options: CreateSplitWarpOptions =
            args.length === 1 && isCreateSplitWarpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ pointA: args[0], pointB: args[1], split: args[2] } as CreateSplitWarpOptions)
            : (() => {
                  throw new TypeError(`createSplitWarp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createSplitWarp(options));
    }

    /**
     * Create a configured `Tile Grid` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param horizontalScale Horizontal Scale [range 1..1000].
     * @param verticalScale Vertical Scale [range 1..1000].
     * @param tileSize Tile Size [range 0.5..100].
     * @param rotation Rotation.
     * @param cutTiles Cut Tiles.
     *
     * @returns The configured effect model
     */
    static createTileGrid(horizontalScale: number | null, verticalScale: number | null, tileSize: number | null, rotation: number | null, cutTiles: boolean | null): Effect;
    /**
     * Create a configured `Tile Grid` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tile Grid` Distort effect.
     *
     * @returns The configured effect model
     */
    static createTileGrid(options: CreateTileGridOptions): Effect;
    /**
     * Create a configured `Tile Grid` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tile Grid` Distort effect.
     *
     * @returns The configured effect model
     */
    static createTileGrid(...args: unknown[]): Effect {
        const options: CreateTileGridOptions =
            args.length === 1 && isCreateTileGridOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ horizontalScale: args[0], verticalScale: args[1], tileSize: args[2], rotation: args[3], cutTiles: args[4] } as CreateTileGridOptions)
            : (() => {
                  throw new TypeError(`createTileGrid: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createTileGrid(options));
    }

    /**
     * Create a configured `Transform` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param anchor Anchor Point.
     * @param position Position.
     * @param uniform Uniform Scale.
     * @param scaleHeight Scale Height [range -30000..30000].
     * @param scaleWidth Scale Width [range -30000..30000].
     * @param skew Skew [range -70..70].
     * @param skewAxis Skew Axis.
     * @param rotation Rotation.
     * @param opacity Opacity [range 0..100].
     * @param useCompositionShutterAngle Use Composition's Shutter Angle.
     * @param shutterAngle Shutter Angle [range 0..720].
     * @param sampling Sampling (0: Bilinear, 1: Bicubic).
     *
     * @returns The configured effect model
     */
    static createTransform(anchor: Vector2 | null, position: Vector2 | null, uniform: boolean | null, scaleHeight: number | null, scaleWidth: number | null, skew: number | null, skewAxis: number | null, rotation: number | null, opacity: number | null, useCompositionShutterAngle: boolean | null, shutterAngle: number | null, sampling: number | null): Effect;
    /**
     * Create a configured `Transform` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Transform` Distort effect.
     *
     * @returns The configured effect model
     */
    static createTransform(options: CreateTransformOptions): Effect;
    /**
     * Create a configured `Transform` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Transform` Distort effect.
     *
     * @returns The configured effect model
     */
    static createTransform(...args: unknown[]): Effect {
        const options: CreateTransformOptions =
            args.length === 1 && isCreateTransformOptions(args[0])
            ? args[0]
            : args.length === 12
            ? ({ anchor: args[0], position: args[1], uniform: args[2], scaleHeight: args[3], scaleWidth: args[4], skew: args[5], skewAxis: args[6], rotation: args[7], opacity: args[8], useCompositionShutterAngle: args[9], shutterAngle: args[10], sampling: args[11] } as CreateTransformOptions)
            : (() => {
                  throw new TypeError(`createTransform: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createTransform(options));
    }

    /**
     * Create a configured `Turbulent Displace` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param displacement Displacement (0: Turbulent, 1: Bulge, 2: Twist, 3: Turbulent Smoother, 4: Bulge Smoother, 5: Twist Smoother, 6: Vertical Displacement, 7: Horizontal Displacement, 8: Cross Displacement).
     * @param amount Amount [range -10000..10000].
     * @param size Size [range 2..4000].
     * @param offset Offset (Turbulence).
     * @param complexity Complexity [range 1..10].
     * @param evolution Evolution.
     * @param evolutionOptionsCycleEvolution Cycle Evolution.
     * @param evolutionOptionsCycle Cycle (in Revolutions) [range 1..1000].
     * @param evolutionOptionsRandomSeed Random Seed [range 0..100000].
     * @param pinning Pinning (0: None, 1: Pin All, 2: Pin Horizontal, 3: Pin Vertical, 4: Pin Left, 5: Pin Top, 6: Pin Right, 7: Pin Bottom, 8: Pin All Locked, 9: Pin Horizontal Locked, 10: Pin Vertical Locked, 11: Pin Left Locked, 12: Pin Top Locked, 13: Pin Right Locked, 14: Pin Bottom Locked).
     * @param resizeLayer Resize Layer.
     * @param antialiasing Antialiasing for Best Quality (0: Low, 1: High).
     *
     * @returns The configured effect model
     */
    static createTurbulentDisplace(displacement: number | null, amount: number | null, size: number | null, offset: Vector2 | null, complexity: number | null, evolution: number | null, evolutionOptionsCycleEvolution: boolean | null, evolutionOptionsCycle: number | null, evolutionOptionsRandomSeed: number | null, pinning: number | null, resizeLayer: boolean | null, antialiasing: number | null): Effect;
    /**
     * Create a configured `Turbulent Displace` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Turbulent Displace` Distort effect.
     *
     * @returns The configured effect model
     */
    static createTurbulentDisplace(options: CreateTurbulentDisplaceOptions): Effect;
    /**
     * Create a configured `Turbulent Displace` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Turbulent Displace` Distort effect.
     *
     * @returns The configured effect model
     */
    static createTurbulentDisplace(...args: unknown[]): Effect {
        const options: CreateTurbulentDisplaceOptions =
            args.length === 1 && isCreateTurbulentDisplaceOptions(args[0])
            ? args[0]
            : args.length === 12
            ? ({ displacement: args[0], amount: args[1], size: args[2], offset: args[3], complexity: args[4], evolution: args[5], evolutionOptionsCycleEvolution: args[6], evolutionOptionsCycle: args[7], evolutionOptionsRandomSeed: args[8], pinning: args[9], resizeLayer: args[10], antialiasing: args[11] } as CreateTurbulentDisplaceOptions)
            : (() => {
                  throw new TypeError(`createTurbulentDisplace: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createTurbulentDisplace(options));
    }

    /**
     * Create a configured `Twirl` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param angle Angle.
     * @param radius Twirl Radius [range 0..100].
     * @param center Twirl Center.
     *
     * @returns The configured effect model
     */
    static createTwirl(angle: number | null, radius: number | null, center: Vector2 | null): Effect;
    /**
     * Create a configured `Twirl` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Twirl` Distort effect.
     *
     * @returns The configured effect model
     */
    static createTwirl(options: CreateTwirlOptions): Effect;
    /**
     * Create a configured `Twirl` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Twirl` Distort effect.
     *
     * @returns The configured effect model
     */
    static createTwirl(...args: unknown[]): Effect {
        const options: CreateTwirlOptions =
            args.length === 1 && isCreateTwirlOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ angle: args[0], radius: args[1], center: args[2] } as CreateTwirlOptions)
            : (() => {
                  throw new TypeError(`createTwirl: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createTwirl(options));
    }

    /**
     * Create a configured `Twirl (Legacy)` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param angle Angle.
     * @param radius Twirl Radius [range 0..100].
     * @param center Twirl Center.
     *
     * @returns The configured effect model
     */
    static createTwirlLegacy(angle: number | null, radius: number | null, center: Vector2 | null): Effect;
    /**
     * Create a configured `Twirl (Legacy)` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Twirl (Legacy)` Distort effect.
     *
     * @returns The configured effect model
     */
    static createTwirlLegacy(options: CreateTwirlLegacyOptions): Effect;
    /**
     * Create a configured `Twirl (Legacy)` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Twirl (Legacy)` Distort effect.
     *
     * @returns The configured effect model
     */
    static createTwirlLegacy(...args: unknown[]): Effect {
        const options: CreateTwirlLegacyOptions =
            args.length === 1 && isCreateTwirlLegacyOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ angle: args[0], radius: args[1], center: args[2] } as CreateTwirlLegacyOptions)
            : (() => {
                  throw new TypeError(`createTwirlLegacy: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createTwirlLegacy(options));
    }

    /**
     * Create a configured `Two-Point Bend` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param bend Bend.
     * @param start Start.
     * @param end End.
     * @param renderPrestart Render Prestart (0: None, 1: Static).
     * @param distort Distort (0: Normal, 1: Preserve Length).
     *
     * @returns The configured effect model
     */
    static createTwoPointBend(bend: number | null, start: Vector2 | null, end: Vector2 | null, renderPrestart: number | null, distort: number | null): Effect;
    /**
     * Create a configured `Two-Point Bend` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Two-Point Bend` Distort effect.
     *
     * @returns The configured effect model
     */
    static createTwoPointBend(options: CreateTwoPointBendOptions): Effect;
    /**
     * Create a configured `Two-Point Bend` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Two-Point Bend` Distort effect.
     *
     * @returns The configured effect model
     */
    static createTwoPointBend(...args: unknown[]): Effect {
        const options: CreateTwoPointBendOptions =
            args.length === 1 && isCreateTwoPointBendOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ bend: args[0], start: args[1], end: args[2], renderPrestart: args[3], distort: args[4] } as CreateTwoPointBendOptions)
            : (() => {
                  throw new TypeError(`createTwoPointBend: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createTwoPointBend(options));
    }

    /**
     * Create a configured `Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param warpStyle Warp Style (0: Arc, 1: Arc Lower, 2: Arc Upper, 3: Arch, 4: Bulge, 5: Shell Lower, 6: Shell Upper, 7: Flag, 8: Wave, 9: Fish, 10: Rise, 11: Fisheye, 12: Inflate, 13: Squeeze, 14: Twist).
     * @param warpAxis Warp Axis (0: Horizontal, 1: Vertical).
     * @param bend Bend [range -100..100].
     * @param horizontalDistortion Horizontal Distortion [range -100..100].
     * @param verticalDistortion Vertical Distortion [range -100..100].
     *
     * @returns The configured effect model
     */
    static createWarp(warpStyle: number | null, warpAxis: number | null, bend: number | null, horizontalDistortion: number | null, verticalDistortion: number | null): Effect;
    /**
     * Create a configured `Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createWarp(options: CreateWarpOptions): Effect;
    /**
     * Create a configured `Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createWarp(...args: unknown[]): Effect {
        const options: CreateWarpOptions =
            args.length === 1 && isCreateWarpOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ warpStyle: args[0], warpAxis: args[1], bend: args[2], horizontalDistortion: args[3], verticalDistortion: args[4] } as CreateWarpOptions)
            : (() => {
                  throw new TypeError(`createWarp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createWarp(options));
    }

    /**
     * Create a configured `Warp Stabilizer` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param stabilizationResult Result (0: Smooth Motion, 1: No Motion).
     * @param stabilizationSmoothness Smoothness [range 0..1000].
     * @param stabilizationMethod Method (0: Position, 1: Position, Scale, Rotation, 2: Perspective, 3: Subspace Warp).
     * @param stabilizationPreserveScale Preserve Scale.
     * @param bordersFraming Framing (0: Stabilize Only, 1: Stabilize, Crop, 2: Stabilize, Crop, Auto-scale, 3: Stabilize, Synthesize Edges).
     * @param bordersAutoScaleMaximumScale Maximum Scale [range 100..1000].
     * @param bordersAutoScaleActionSafeMargin Action-safe Margin [range 0..45].
     * @param bordersAdditionalScale Additional Scale [range 1..1000].
     * @param advancedDetailedAnalysis Detailed Analysis.
     * @param advancedFastAnalysis Fast Analysis.
     * @param advancedRollingShutterRipple Rolling Shutter Ripple (0: Automatic Reduction, 1: Enhanced Reduction).
     * @param advancedCropLessSmoothMore Crop Less <-> Smooth More [range 0..100].
     * @param advancedSynthesizeInputRange Synthesis Input Range (seconds) [range 0..10].
     * @param advancedSynthesizeEdgeFeather Synthesis Edge Feather [range 0..100].
     * @param advancedEdgeCroppingLeft Left [range 0..1000].
     * @param advancedEdgeCroppingTop Top [range 0..1000].
     * @param advancedEdgeCroppingRight Right [range 0..1000].
     * @param advancedEdgeCroppingBottom Bottom [range 0..1000].
     * @param advancedObjective Objective (0: Stabilize This Layer, 1: Stabilize Target Layer).
     * @param advancedTargetLayer Target Layer.
     * @param advancedHideWarningBanner Hide Warning Banner.
     * @param advancedShowTrackPoints Show Track Points.
     * @param advancedTrackPointSize Track Point Size [range 0..1000].
     * @param advancedAutoDeletePoints Auto-delete Points Across Time.
     *
     * @returns The configured effect model
     */
    static createWarpStabilizer(stabilizationResult: number | null, stabilizationSmoothness: number | null, stabilizationMethod: number | null, stabilizationPreserveScale: boolean | null, bordersFraming: number | null, bordersAutoScaleMaximumScale: number | null, bordersAutoScaleActionSafeMargin: number | null, bordersAdditionalScale: number | null, advancedDetailedAnalysis: boolean | null, advancedFastAnalysis: boolean | null, advancedRollingShutterRipple: number | null, advancedCropLessSmoothMore: number | null, advancedSynthesizeInputRange: number | null, advancedSynthesizeEdgeFeather: number | null, advancedEdgeCroppingLeft: number | null, advancedEdgeCroppingTop: number | null, advancedEdgeCroppingRight: number | null, advancedEdgeCroppingBottom: number | null, advancedObjective: number | null, advancedTargetLayer: number | null, advancedHideWarningBanner: boolean | null, advancedShowTrackPoints: boolean | null, advancedTrackPointSize: number | null, advancedAutoDeletePoints: boolean | null): Effect;
    /**
     * Create a configured `Warp Stabilizer` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Warp Stabilizer` Distort effect.
     *
     * @returns The configured effect model
     */
    static createWarpStabilizer(options: CreateWarpStabilizerOptions): Effect;
    /**
     * Create a configured `Warp Stabilizer` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Warp Stabilizer` Distort effect.
     *
     * @returns The configured effect model
     */
    static createWarpStabilizer(...args: unknown[]): Effect {
        const options: CreateWarpStabilizerOptions =
            args.length === 1 && isCreateWarpStabilizerOptions(args[0])
            ? args[0]
            : args.length === 24
            ? ({ stabilizationResult: args[0], stabilizationSmoothness: args[1], stabilizationMethod: args[2], stabilizationPreserveScale: args[3], bordersFraming: args[4], bordersAutoScaleMaximumScale: args[5], bordersAutoScaleActionSafeMargin: args[6], bordersAdditionalScale: args[7], advancedDetailedAnalysis: args[8], advancedFastAnalysis: args[9], advancedRollingShutterRipple: args[10], advancedCropLessSmoothMore: args[11], advancedSynthesizeInputRange: args[12], advancedSynthesizeEdgeFeather: args[13], advancedEdgeCroppingLeft: args[14], advancedEdgeCroppingTop: args[15], advancedEdgeCroppingRight: args[16], advancedEdgeCroppingBottom: args[17], advancedObjective: args[18], advancedTargetLayer: args[19], advancedHideWarningBanner: args[20], advancedShowTrackPoints: args[21], advancedTrackPointSize: args[22], advancedAutoDeletePoints: args[23] } as CreateWarpStabilizerOptions)
            : (() => {
                  throw new TypeError(`createWarpStabilizer: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createWarpStabilizer(options));
    }

    /**
     * Create a configured `Wave Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param waveType Wave Type (0: Sine, 1: Square, 2: Triangle, 3: Sawtooth, 4: Circle, 5: Semicircle, 6: Uncircle, 7: Noise, 8: Smooth Noise).
     * @param height Wave Height [range -1000..1000].
     * @param width Wave Width [range 1..10000].
     * @param direction Direction.
     * @param speed Wave Speed [range -100..100].
     * @param pinning Pinning (0: None, 1: All Edges, 2: Center, 3: Left Edge, 4: Top Edge, 5: Right Edge, 6: Bottom Edge, 7: Horizontal Edges, 8: Vertical Edges).
     * @param phase Phase.
     * @param antialiasing Antialiasing (Best Quality) (0: Low, 1: High).
     *
     * @returns The configured effect model
     */
    static createWaveWarp(waveType: number | null, height: number | null, width: number | null, direction: number | null, speed: number | null, pinning: number | null, phase: number | null, antialiasing: number | null): Effect;
    /**
     * Create a configured `Wave Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Wave Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createWaveWarp(options: CreateWaveWarpOptions): Effect;
    /**
     * Create a configured `Wave Warp` Distort effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Wave Warp` Distort effect.
     *
     * @returns The configured effect model
     */
    static createWaveWarp(...args: unknown[]): Effect {
        const options: CreateWaveWarpOptions =
            args.length === 1 && isCreateWaveWarpOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ waveType: args[0], height: args[1], width: args[2], direction: args[3], speed: args[4], pinning: args[5], phase: args[6], antialiasing: args[7] } as CreateWaveWarpOptions)
            : (() => {
                  throw new TypeError(`createWaveWarp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DistortEffectsAPI(this.configuration).createWaveWarp(options));
    }
}
