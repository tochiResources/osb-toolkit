import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { StylizeEffectsAPI } from '../../../../api/effects/StylizeEffectsAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Effect } from '../../../../models/effects/Effect';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CreateBlockRevealOptions, CreateBrushStrokesOptions, CreateCartoonOptions, CreateChannelThresholdOptions, CreateColorEmbossOptions, CreateEdgeTileRepeatOptions, CreateEmbossOptions, CreateFilmBurnOptions, CreateFindEdgesOptions, CreateGlassReliefOptions, CreateGlowOptions, CreateHexagonalTilesOptions, CreateKaleidoscopeOptions, CreateMosaicOptions, CreateMotionTileOptions, CreatePaletteMapOptions, CreatePlasticShadingOptions, CreatePosterizeOptions, CreateRGBThresholdOptions, CreateRoughenEdgesOptions, CreateScatterOptions, CreateStrobeLightOptions, CreateTexturizeOptions, CreateThresholdOptions, CreateVignetteOptions } from '../../../options';
import { isCreateBlockRevealOptions, isCreateBrushStrokesOptions, isCreateCartoonOptions, isCreateChannelThresholdOptions, isCreateColorEmbossOptions, isCreateEdgeTileRepeatOptions, isCreateEmbossOptions, isCreateFilmBurnOptions, isCreateFindEdgesOptions, isCreateGlassReliefOptions, isCreateGlowOptions, isCreateHexagonalTilesOptions, isCreateKaleidoscopeOptions, isCreateMosaicOptions, isCreateMotionTileOptions, isCreatePaletteMapOptions, isCreatePlasticShadingOptions, isCreatePosterizeOptions, isCreateRGBThresholdOptions, isCreateRoughenEdgesOptions, isCreateScatterOptions, isCreateStrobeLightOptions, isCreateTexturizeOptions, isCreateThresholdOptions, isCreateVignetteOptions } from '../../../options';

/**
 * The stateless osbClient `StylizeEffects` base client.
 */
export abstract class StylizeEffects {
    /** The stateless native bridge configuration resolved by the `StylizeEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `StylizeEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `StylizeEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `StylizeEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `Block Reveal` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param completion Completion [range 0..100].
     * @param scans Scans [range 1..32].
     * @param scanlines Scanlines.
     * @param smoothing Smoothing.
     * @param startCleared Start Cleared.
     * @param bilinear Bilinear.
     *
     * @returns The configured effect model
     */
    static createBlockReveal(completion: number | null, scans: number | null, scanlines: boolean | null, smoothing: boolean | null, startCleared: boolean | null, bilinear: boolean | null): Effect;
    /**
     * Create a configured `Block Reveal` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Block Reveal` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createBlockReveal(options: CreateBlockRevealOptions): Effect;
    /**
     * Create a configured `Block Reveal` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Block Reveal` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createBlockReveal(...args: unknown[]): Effect {
        const options: CreateBlockRevealOptions =
            args.length === 1 && isCreateBlockRevealOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ completion: args[0], scans: args[1], scanlines: args[2], smoothing: args[3], startCleared: args[4], bilinear: args[5] } as CreateBlockRevealOptions)
            : (() => {
                  throw new TypeError(`createBlockReveal: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createBlockReveal(options));
    }

    /**
     * Create a configured `Brush Strokes` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param strokeAngle Stroke Angle.
     * @param brushSize Brush Size [range 0..5].
     * @param strokeLength Stroke Length [range 0..40].
     * @param strokeDensity Stroke Density [range 0..2].
     * @param strokeRandomness Stroke Randomness [range 0..2].
     * @param paintSurface Paint Surface (0: Paint On Original Image, 1: Paint On Transparent, 2: Paint On White, 3: Paint On Black).
     * @param blendWithOriginal Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createBrushStrokes(strokeAngle: number | null, brushSize: number | null, strokeLength: number | null, strokeDensity: number | null, strokeRandomness: number | null, paintSurface: number | null, blendWithOriginal: number | null): Effect;
    /**
     * Create a configured `Brush Strokes` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Brush Strokes` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createBrushStrokes(options: CreateBrushStrokesOptions): Effect;
    /**
     * Create a configured `Brush Strokes` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Brush Strokes` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createBrushStrokes(...args: unknown[]): Effect {
        const options: CreateBrushStrokesOptions =
            args.length === 1 && isCreateBrushStrokesOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ strokeAngle: args[0], brushSize: args[1], strokeLength: args[2], strokeDensity: args[3], strokeRandomness: args[4], paintSurface: args[5], blendWithOriginal: args[6] } as CreateBrushStrokesOptions)
            : (() => {
                  throw new TypeError(`createBrushStrokes: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createBrushStrokes(options));
    }

    /**
     * Create a configured `Cartoon` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param render Render (0: Fill, 1: Edges, 2: Fill & Edges).
     * @param detailRadius Detail Radius [range 0..50].
     * @param detailThreshold Detail Threshold [range 0..100].
     * @param fillShadingSteps Shading Steps [range 1..64].
     * @param fillShadingSmoothness Shading Smoothness [range 0..100].
     * @param edgeEdgeThreshold Threshold [range 0..5].
     * @param edgeEdgeWidth Width [range 0..10].
     * @param edgeEdgeSoftness Softness [range 0..100].
     * @param edgeEdgeOpacity Opacity [range 0..100].
     * @param advancedEdgeEnhancement Edge Enhancement [range -100..100].
     * @param advancedEdgeBlackLevel Edge Black Level [range 0..100].
     * @param advancedEdgeContrast Edge Contrast [range 0..1].
     *
     * @returns The configured effect model
     */
    static createCartoon(render: number | null, detailRadius: number | null, detailThreshold: number | null, fillShadingSteps: number | null, fillShadingSmoothness: number | null, edgeEdgeThreshold: number | null, edgeEdgeWidth: number | null, edgeEdgeSoftness: number | null, edgeEdgeOpacity: number | null, advancedEdgeEnhancement: number | null, advancedEdgeBlackLevel: number | null, advancedEdgeContrast: number | null): Effect;
    /**
     * Create a configured `Cartoon` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cartoon` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createCartoon(options: CreateCartoonOptions): Effect;
    /**
     * Create a configured `Cartoon` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cartoon` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createCartoon(...args: unknown[]): Effect {
        const options: CreateCartoonOptions =
            args.length === 1 && isCreateCartoonOptions(args[0])
            ? args[0]
            : args.length === 12
            ? ({ render: args[0], detailRadius: args[1], detailThreshold: args[2], fillShadingSteps: args[3], fillShadingSmoothness: args[4], edgeEdgeThreshold: args[5], edgeEdgeWidth: args[6], edgeEdgeSoftness: args[7], edgeEdgeOpacity: args[8], advancedEdgeEnhancement: args[9], advancedEdgeBlackLevel: args[10], advancedEdgeContrast: args[11] } as CreateCartoonOptions)
            : (() => {
                  throw new TypeError(`createCartoon: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createCartoon(options));
    }

    /**
     * Create a configured `Channel Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param threshold Threshold [range 0..255].
     * @param channel Channel (0: Luminance, 1: RGB, 2: Saturation, 3: Alpha).
     * @param invert Invert.
     * @param blend Blend w. Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createChannelThreshold(threshold: number | null, channel: number | null, invert: boolean | null, blend: number | null): Effect;
    /**
     * Create a configured `Channel Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Threshold` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createChannelThreshold(options: CreateChannelThresholdOptions): Effect;
    /**
     * Create a configured `Channel Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Threshold` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createChannelThreshold(...args: unknown[]): Effect {
        const options: CreateChannelThresholdOptions =
            args.length === 1 && isCreateChannelThresholdOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ threshold: args[0], channel: args[1], invert: args[2], blend: args[3] } as CreateChannelThresholdOptions)
            : (() => {
                  throw new TypeError(`createChannelThreshold: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createChannelThreshold(options));
    }

    /**
     * Create a configured `Color Emboss` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param direction Direction.
     * @param relief Relief [range 0..10].
     * @param contrast Contrast [range 0..500].
     * @param blend Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createColorEmboss(direction: number | null, relief: number | null, contrast: number | null, blend: number | null): Effect;
    /**
     * Create a configured `Color Emboss` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Emboss` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createColorEmboss(options: CreateColorEmbossOptions): Effect;
    /**
     * Create a configured `Color Emboss` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Emboss` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createColorEmboss(...args: unknown[]): Effect {
        const options: CreateColorEmbossOptions =
            args.length === 1 && isCreateColorEmbossOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ direction: args[0], relief: args[1], contrast: args[2], blend: args[3] } as CreateColorEmbossOptions)
            : (() => {
                  throw new TypeError(`createColorEmboss: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createColorEmboss(options));
    }

    /**
     * Create a configured `Edge Tile Repeat` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param expandRight Expand Right [range 0..4000].
     * @param expandLeft Expand Left [range 0..4000].
     * @param expandDown Expand Down [range 0..4000].
     * @param expandUp Expand Up [range 0..4000].
     * @param tiling Tiling (0: Repeat, 1: Unfold, 2: Checker Flip H, 3: Checker Flip V, 4: Checker Flip).
     * @param blendBorders Blend Borders [range 0..100].
     *
     * @returns The configured effect model
     */
    static createEdgeTileRepeat(expandRight: number | null, expandLeft: number | null, expandDown: number | null, expandUp: number | null, tiling: number | null, blendBorders: number | null): Effect;
    /**
     * Create a configured `Edge Tile Repeat` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Edge Tile Repeat` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createEdgeTileRepeat(options: CreateEdgeTileRepeatOptions): Effect;
    /**
     * Create a configured `Edge Tile Repeat` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Edge Tile Repeat` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createEdgeTileRepeat(...args: unknown[]): Effect {
        const options: CreateEdgeTileRepeatOptions =
            args.length === 1 && isCreateEdgeTileRepeatOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ expandRight: args[0], expandLeft: args[1], expandDown: args[2], expandUp: args[3], tiling: args[4], blendBorders: args[5] } as CreateEdgeTileRepeatOptions)
            : (() => {
                  throw new TypeError(`createEdgeTileRepeat: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createEdgeTileRepeat(options));
    }

    /**
     * Create a configured `Emboss` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param direction Direction.
     * @param relief Relief [range 0..10].
     * @param contrast Contrast [range 0..500].
     * @param blend Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createEmboss(direction: number | null, relief: number | null, contrast: number | null, blend: number | null): Effect;
    /**
     * Create a configured `Emboss` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Emboss` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createEmboss(options: CreateEmbossOptions): Effect;
    /**
     * Create a configured `Emboss` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Emboss` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createEmboss(...args: unknown[]): Effect {
        const options: CreateEmbossOptions =
            args.length === 1 && isCreateEmbossOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ direction: args[0], relief: args[1], contrast: args[2], blend: args[3] } as CreateEmbossOptions)
            : (() => {
                  throw new TypeError(`createEmboss: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createEmboss(options));
    }

    /**
     * Create a configured `Film Burn` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param burn Burn [range 0..100].
     * @param center Center.
     * @param randomSeed Random Seed [range 0..10000].
     *
     * @returns The configured effect model
     */
    static createFilmBurn(burn: number | null, center: Vector2 | null, randomSeed: number | null): Effect;
    /**
     * Create a configured `Film Burn` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Film Burn` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createFilmBurn(options: CreateFilmBurnOptions): Effect;
    /**
     * Create a configured `Film Burn` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Film Burn` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createFilmBurn(...args: unknown[]): Effect {
        const options: CreateFilmBurnOptions =
            args.length === 1 && isCreateFilmBurnOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ burn: args[0], center: args[1], randomSeed: args[2] } as CreateFilmBurnOptions)
            : (() => {
                  throw new TypeError(`createFilmBurn: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createFilmBurn(options));
    }

    /**
     * Create a configured `Find Edges` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param invert Invert.
     * @param blend Blend With Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createFindEdges(invert: boolean | null, blend: number | null): Effect;
    /**
     * Create a configured `Find Edges` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Find Edges` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createFindEdges(options: CreateFindEdgesOptions): Effect;
    /**
     * Create a configured `Find Edges` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Find Edges` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createFindEdges(...args: unknown[]): Effect {
        const options: CreateFindEdgesOptions =
            args.length === 1 && isCreateFindEdgesOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ invert: args[0], blend: args[1] } as CreateFindEdgesOptions)
            : (() => {
                  throw new TypeError(`createFindEdges: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createFindEdges(options));
    }

    /**
     * Create a configured `Glass Relief` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param bumpMap Bump Map.
     * @param property Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness).
     * @param softness Softness [range 0..200].
     * @param height Height [range -100..100].
     * @param displacement Displacement [range -500..500].
     * @param using Using (0: Effect Light, 1: AE Lights).
     * @param lightIntensity Light Intensity [range 0..400].
     * @param lightColor Light Color.
     * @param lightType Light Type (0: Distant Light, 1: Point Light).
     * @param lightHeight Light Height [range -100..100].
     * @param lightPosition Light Position.
     * @param lightDirection Light Direction.
     * @param ambient Ambient [range 0..200].
     * @param diffuse Diffuse [range 0..200].
     * @param specular Specular [range 0..200].
     * @param roughness Roughness [range 0.001..0.5].
     * @param metal Metal [range 0..100].
     *
     * @returns The configured effect model
     */
    static createGlassRelief(bumpMap: number | null, property: number | null, softness: number | null, height: number | null, displacement: number | null, using: number | null, lightIntensity: number | null, lightColor: Color4 | null, lightType: number | null, lightHeight: number | null, lightPosition: Vector2 | null, lightDirection: number | null, ambient: number | null, diffuse: number | null, specular: number | null, roughness: number | null, metal: number | null): Effect;
    /**
     * Create a configured `Glass Relief` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Glass Relief` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createGlassRelief(options: CreateGlassReliefOptions): Effect;
    /**
     * Create a configured `Glass Relief` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Glass Relief` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createGlassRelief(...args: unknown[]): Effect {
        const options: CreateGlassReliefOptions =
            args.length === 1 && isCreateGlassReliefOptions(args[0])
            ? args[0]
            : args.length === 17
            ? ({ bumpMap: args[0], property: args[1], softness: args[2], height: args[3], displacement: args[4], using: args[5], lightIntensity: args[6], lightColor: args[7], lightType: args[8], lightHeight: args[9], lightPosition: args[10], lightDirection: args[11], ambient: args[12], diffuse: args[13], specular: args[14], roughness: args[15], metal: args[16] } as CreateGlassReliefOptions)
            : (() => {
                  throw new TypeError(`createGlassRelief: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createGlassRelief(options));
    }

    /**
     * Create a configured `Glow` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param based Glow Based On (0: Alpha Channel, 1: Color Channels).
     * @param threshold Glow Threshold [range 0..100].
     * @param radius Glow Radius [range 0..1000].
     * @param intensity Glow Intensity [range 0..255].
     * @param operation Composite Original (0: On Top, 1: Behind, 2: None).
     * @param glowOperation Glow Operation (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Color Dodge, 8: Color Burn, 9: Darken, 10: Lighten, 11: Difference, 12: Exclusion, 13: Hue, 14: Saturation, 15: Color, 16: Luminosity).
     * @param colors Glow Colors (0: Original Colors, 1: A & B Colors, 2: Arbitrary Map).
     * @param colorLooping Color Looping (0: Sawtooth A>B, 1: Sawtooth B>A, 2: Triangle A>B>A, 3: Triangle B>A>B).
     * @param colorLoops Color Loops [range 1..127].
     * @param colorPhase Color Phase.
     * @param abMidpoint A & B Midpoint [range 0..100].
     * @param colorA Color A.
     * @param colorB Color B.
     * @param glowDimensions Glow Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     *
     * @returns The configured effect model
     */
    static createGlow(based: number | null, threshold: number | null, radius: number | null, intensity: number | null, operation: number | null, glowOperation: number | null, colors: number | null, colorLooping: number | null, colorLoops: number | null, colorPhase: number | null, abMidpoint: number | null, colorA: Color4 | null, colorB: Color4 | null, glowDimensions: number | null): Effect;
    /**
     * Create a configured `Glow` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Glow` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createGlow(options: CreateGlowOptions): Effect;
    /**
     * Create a configured `Glow` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Glow` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createGlow(...args: unknown[]): Effect {
        const options: CreateGlowOptions =
            args.length === 1 && isCreateGlowOptions(args[0])
            ? args[0]
            : args.length === 14
            ? ({ based: args[0], threshold: args[1], radius: args[2], intensity: args[3], operation: args[4], glowOperation: args[5], colors: args[6], colorLooping: args[7], colorLoops: args[8], colorPhase: args[9], abMidpoint: args[10], colorA: args[11], colorB: args[12], glowDimensions: args[13] } as CreateGlowOptions)
            : (() => {
                  throw new TypeError(`createGlow: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createGlow(options));
    }

    /**
     * Create a configured `Hexagonal Tiles` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param render Render (0: Normal, 1: Mirrored, 2: Rotated).
     * @param radius Radius [range 1..4000].
     * @param center Center.
     * @param lockCenterTile Lock Center Tile.
     * @param rotate Rotate.
     * @param smearing Smearing [range 0..100].
     *
     * @returns The configured effect model
     */
    static createHexagonalTiles(render: number | null, radius: number | null, center: Vector2 | null, lockCenterTile: boolean | null, rotate: number | null, smearing: number | null): Effect;
    /**
     * Create a configured `Hexagonal Tiles` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Hexagonal Tiles` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createHexagonalTiles(options: CreateHexagonalTilesOptions): Effect;
    /**
     * Create a configured `Hexagonal Tiles` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Hexagonal Tiles` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createHexagonalTiles(...args: unknown[]): Effect {
        const options: CreateHexagonalTilesOptions =
            args.length === 1 && isCreateHexagonalTilesOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ render: args[0], radius: args[1], center: args[2], lockCenterTile: args[3], rotate: args[4], smearing: args[5] } as CreateHexagonalTilesOptions)
            : (() => {
                  throw new TypeError(`createHexagonalTiles: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createHexagonalTiles(options));
    }

    /**
     * Create a configured `Kaleidoscope` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param size Size [range 1..1000].
     * @param mirroring Mirroring (0: Flower, 1: Starlish, 2: Unfold, 3: Wheel, 4: Triangles).
     * @param rotation Rotation.
     * @param floatingCenter Floating Center.
     *
     * @returns The configured effect model
     */
    static createKaleidoscope(center: Vector2 | null, size: number | null, mirroring: number | null, rotation: number | null, floatingCenter: boolean | null): Effect;
    /**
     * Create a configured `Kaleidoscope` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Kaleidoscope` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createKaleidoscope(options: CreateKaleidoscopeOptions): Effect;
    /**
     * Create a configured `Kaleidoscope` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Kaleidoscope` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createKaleidoscope(...args: unknown[]): Effect {
        const options: CreateKaleidoscopeOptions =
            args.length === 1 && isCreateKaleidoscopeOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ center: args[0], size: args[1], mirroring: args[2], rotation: args[3], floatingCenter: args[4] } as CreateKaleidoscopeOptions)
            : (() => {
                  throw new TypeError(`createKaleidoscope: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createKaleidoscope(options));
    }

    /**
     * Create a configured `Mosaic` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param horizontal Horizontal Blocks [range 1..4000].
     * @param vertical Vertical Blocks [range 1..4000].
     * @param sharpColors Sharp Colors.
     *
     * @returns The configured effect model
     */
    static createMosaic(horizontal: number | null, vertical: number | null, sharpColors: boolean | null): Effect;
    /**
     * Create a configured `Mosaic` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Mosaic` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createMosaic(options: CreateMosaicOptions): Effect;
    /**
     * Create a configured `Mosaic` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Mosaic` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createMosaic(...args: unknown[]): Effect {
        const options: CreateMosaicOptions =
            args.length === 1 && isCreateMosaicOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ horizontal: args[0], vertical: args[1], sharpColors: args[2] } as CreateMosaicOptions)
            : (() => {
                  throw new TypeError(`createMosaic: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createMosaic(options));
    }

    /**
     * Create a configured `Motion Tile` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param tileCenter Tile Center.
     * @param tileWidth Tile Width [range 1..1000].
     * @param tileHeight Tile Height [range 1..1000].
     * @param outputWidth Output Width [range 1..1000].
     * @param outputHeight Output Height [range 1..1000].
     * @param mirrorEdges Mirror Edges.
     * @param phase Phase.
     * @param horizontalPhaseShift Horizontal Phase Shift.
     *
     * @returns The configured effect model
     */
    static createMotionTile(tileCenter: Vector2 | null, tileWidth: number | null, tileHeight: number | null, outputWidth: number | null, outputHeight: number | null, mirrorEdges: boolean | null, phase: number | null, horizontalPhaseShift: boolean | null): Effect;
    /**
     * Create a configured `Motion Tile` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Motion Tile` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createMotionTile(options: CreateMotionTileOptions): Effect;
    /**
     * Create a configured `Motion Tile` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Motion Tile` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createMotionTile(...args: unknown[]): Effect {
        const options: CreateMotionTileOptions =
            args.length === 1 && isCreateMotionTileOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ tileCenter: args[0], tileWidth: args[1], tileHeight: args[2], outputWidth: args[3], outputHeight: args[4], mirrorEdges: args[5], phase: args[6], horizontalPhaseShift: args[7] } as CreateMotionTileOptions)
            : (() => {
                  throw new TypeError(`createMotionTile: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createMotionTile(options));
    }

    /**
     * Create a configured `Palette Map` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param flowLayer Flow Layer.
     * @param property Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Hue, 7: Saturation).
     * @param smoothness Smoothness [range 0..200].
     * @param sampleA Sample A.
     * @param sampleB Sample B.
     * @param phase Phase.
     * @param colorLoop Color Loop (0: 1x, 1: 2x, 2: 3x, 3: 4x).
     *
     * @returns The configured effect model
     */
    static createPaletteMap(flowLayer: number | null, property: number | null, smoothness: number | null, sampleA: Vector2 | null, sampleB: Vector2 | null, phase: number | null, colorLoop: number | null): Effect;
    /**
     * Create a configured `Palette Map` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Palette Map` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createPaletteMap(options: CreatePaletteMapOptions): Effect;
    /**
     * Create a configured `Palette Map` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Palette Map` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createPaletteMap(...args: unknown[]): Effect {
        const options: CreatePaletteMapOptions =
            args.length === 1 && isCreatePaletteMapOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ flowLayer: args[0], property: args[1], smoothness: args[2], sampleA: args[3], sampleB: args[4], phase: args[5], colorLoop: args[6] } as CreatePaletteMapOptions)
            : (() => {
                  throw new TypeError(`createPaletteMap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createPaletteMap(options));
    }

    /**
     * Create a configured `Plastic Shading` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param bumpLayer Bump Layer.
     * @param property Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness).
     * @param softness Softness [range 0..200].
     * @param height Height [range -100..100].
     * @param cutMin Cut Min [range 0..100].
     * @param cutMax Cut Max [range 0..100].
     * @param using Using (0: Effect Light, 1: AE Lights).
     * @param lightIntensity Light Intensity [range 0..400].
     * @param lightColor Light Color.
     * @param lightType Light Type (0: Distant Light, 1: Point Light).
     * @param lightHeight Light Height [range -100..100].
     * @param lightPosition Light Position.
     * @param lightDirection Light Direction.
     * @param ambientLightColor Ambient Light Color.
     * @param ambient Ambient [range 0..200].
     * @param diffuse Diffuse [range 0..200].
     * @param dust Dust [range 0..100].
     * @param specular Specular [range 0..200].
     * @param roughness Roughness [range 0.001..0.5].
     * @param metal Metal [range 0..100].
     *
     * @returns The configured effect model
     */
    static createPlasticShading(bumpLayer: number | null, property: number | null, softness: number | null, height: number | null, cutMin: number | null, cutMax: number | null, using: number | null, lightIntensity: number | null, lightColor: Color4 | null, lightType: number | null, lightHeight: number | null, lightPosition: Vector2 | null, lightDirection: number | null, ambientLightColor: Color4 | null, ambient: number | null, diffuse: number | null, dust: number | null, specular: number | null, roughness: number | null, metal: number | null): Effect;
    /**
     * Create a configured `Plastic Shading` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Plastic Shading` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createPlasticShading(options: CreatePlasticShadingOptions): Effect;
    /**
     * Create a configured `Plastic Shading` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Plastic Shading` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createPlasticShading(...args: unknown[]): Effect {
        const options: CreatePlasticShadingOptions =
            args.length === 1 && isCreatePlasticShadingOptions(args[0])
            ? args[0]
            : args.length === 20
            ? ({ bumpLayer: args[0], property: args[1], softness: args[2], height: args[3], cutMin: args[4], cutMax: args[5], using: args[6], lightIntensity: args[7], lightColor: args[8], lightType: args[9], lightHeight: args[10], lightPosition: args[11], lightDirection: args[12], ambientLightColor: args[13], ambient: args[14], diffuse: args[15], dust: args[16], specular: args[17], roughness: args[18], metal: args[19] } as CreatePlasticShadingOptions)
            : (() => {
                  throw new TypeError(`createPlasticShading: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createPlasticShading(options));
    }

    /**
     * Create a configured `Posterize` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param level Level [range 2..255].
     *
     * @returns The configured effect model
     */
    static createPosterize(level: number | null): Effect;
    /**
     * Create a configured `Posterize` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Posterize` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createPosterize(options: CreatePosterizeOptions): Effect;
    /**
     * Create a configured `Posterize` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Posterize` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createPosterize(...args: unknown[]): Effect {
        const options: CreatePosterizeOptions =
            args.length === 1 && isCreatePosterizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ level: args[0] } as CreatePosterizeOptions)
            : (() => {
                  throw new TypeError(`createPosterize: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createPosterize(options));
    }

    /**
     * Create a configured `RGB Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param redThreshold Red Threshold [range 0..255].
     * @param greenThreshold Green Threshold [range 0..255].
     * @param blueThreshold Blue Threshold [range 0..255].
     * @param invertRed Invert Red Channel.
     * @param invertGreen Invert Green Channel.
     * @param invertBlue Invert Blue Channel.
     * @param blend Blend w. Original [range 0..100].
     *
     * @returns The configured effect model
     */
    static createRGBThreshold(redThreshold: number | null, greenThreshold: number | null, blueThreshold: number | null, invertRed: boolean | null, invertGreen: boolean | null, invertBlue: boolean | null, blend: number | null): Effect;
    /**
     * Create a configured `RGB Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `RGB Threshold` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createRGBThreshold(options: CreateRGBThresholdOptions): Effect;
    /**
     * Create a configured `RGB Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `RGB Threshold` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createRGBThreshold(...args: unknown[]): Effect {
        const options: CreateRGBThresholdOptions =
            args.length === 1 && isCreateRGBThresholdOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ redThreshold: args[0], greenThreshold: args[1], blueThreshold: args[2], invertRed: args[3], invertGreen: args[4], invertBlue: args[5], blend: args[6] } as CreateRGBThresholdOptions)
            : (() => {
                  throw new TypeError(`createRGBThreshold: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createRGBThreshold(options));
    }

    /**
     * Create a configured `Roughen Edges` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param edgeType Edge Type (0: Roughen, 1: Roughen Color, 2: Cut, 3: Spiky, 4: Rusty, 5: Rusty Color, 6: Photocopy, 7: Photocopy Color).
     * @param edgeColor Edge Color.
     * @param border Border [range 0..500].
     * @param edgeSharpness Edge Sharpness [range 0..10].
     * @param fractalInfluence Fractal Influence [range 0..1].
     * @param scale Scale [range 10..1000].
     * @param stretch Stretch Width or Height [range -10..10].
     * @param offset Offset (Turbulence).
     * @param complexity Complexity [range 1..10].
     * @param evolution Evolution.
     * @param evolutionOptionsCycleEvolution Cycle Evolution.
     * @param evolutionOptionsCycle Cycle (in Revolutions) [range 1..1000].
     * @param evolutionOptionsRandomSeed Random Seed [range 0..10000].
     *
     * @returns The configured effect model
     */
    static createRoughenEdges(edgeType: number | null, edgeColor: Color4 | null, border: number | null, edgeSharpness: number | null, fractalInfluence: number | null, scale: number | null, stretch: number | null, offset: Vector2 | null, complexity: number | null, evolution: number | null, evolutionOptionsCycleEvolution: boolean | null, evolutionOptionsCycle: number | null, evolutionOptionsRandomSeed: number | null): Effect;
    /**
     * Create a configured `Roughen Edges` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Roughen Edges` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createRoughenEdges(options: CreateRoughenEdgesOptions): Effect;
    /**
     * Create a configured `Roughen Edges` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Roughen Edges` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createRoughenEdges(...args: unknown[]): Effect {
        const options: CreateRoughenEdgesOptions =
            args.length === 1 && isCreateRoughenEdgesOptions(args[0])
            ? args[0]
            : args.length === 13
            ? ({ edgeType: args[0], edgeColor: args[1], border: args[2], edgeSharpness: args[3], fractalInfluence: args[4], scale: args[5], stretch: args[6], offset: args[7], complexity: args[8], evolution: args[9], evolutionOptionsCycleEvolution: args[10], evolutionOptionsCycle: args[11], evolutionOptionsRandomSeed: args[12] } as CreateRoughenEdgesOptions)
            : (() => {
                  throw new TypeError(`createRoughenEdges: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createRoughenEdges(options));
    }

    /**
     * Create a configured `Scatter` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Scatter Amount [range 0..1000].
     * @param grain Grain (0: Both, 1: Horizontal, 2: Vertical).
     * @param randomizeEveryFrame Scatter Randomness.
     *
     * @returns The configured effect model
     */
    static createScatter(amount: number | null, grain: number | null, randomizeEveryFrame: boolean | null): Effect;
    /**
     * Create a configured `Scatter` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Scatter` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createScatter(options: CreateScatterOptions): Effect;
    /**
     * Create a configured `Scatter` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Scatter` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createScatter(...args: unknown[]): Effect {
        const options: CreateScatterOptions =
            args.length === 1 && isCreateScatterOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ amount: args[0], grain: args[1], randomizeEveryFrame: args[2] } as CreateScatterOptions)
            : (() => {
                  throw new TypeError(`createScatter: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createScatter(options));
    }

    /**
     * Create a configured `Strobe Light` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param strobeColor Strobe Color.
     * @param blendWithOriginal Blend With Original [range 0..100].
     * @param strobeDuration Strobe Duration (secs) [range 0..30].
     * @param strobePeriod Strobe Period (secs) [range 0..30].
     * @param randomStrobeProbability Random Strobe Probability [range 0..100].
     * @param strobe Strobe (0: Operates On Color Only, 1: Makes Layer Transparent).
     * @param strobeOperator Strobe Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: Screen, 6: Lighten, 7: Darken).
     * @param randomSeed Random Seed [range 0..100000].
     *
     * @returns The configured effect model
     */
    static createStrobeLight(strobeColor: Color4 | null, blendWithOriginal: number | null, strobeDuration: number | null, strobePeriod: number | null, randomStrobeProbability: number | null, strobe: number | null, strobeOperator: number | null, randomSeed: number | null): Effect;
    /**
     * Create a configured `Strobe Light` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Strobe Light` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createStrobeLight(options: CreateStrobeLightOptions): Effect;
    /**
     * Create a configured `Strobe Light` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Strobe Light` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createStrobeLight(...args: unknown[]): Effect {
        const options: CreateStrobeLightOptions =
            args.length === 1 && isCreateStrobeLightOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ strobeColor: args[0], blendWithOriginal: args[1], strobeDuration: args[2], strobePeriod: args[3], randomStrobeProbability: args[4], strobe: args[5], strobeOperator: args[6], randomSeed: args[7] } as CreateStrobeLightOptions)
            : (() => {
                  throw new TypeError(`createStrobeLight: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createStrobeLight(options));
    }

    /**
     * Create a configured `Texturize` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param textureLayer Texture Layer.
     * @param lightDirection Light Direction.
     * @param textureContrast Texture Contrast [range 0..2].
     * @param texturePlacement Texture Placement (0: Tile Texture, 1: Center Texture, 2: Stretch Texture to Fit).
     *
     * @returns The configured effect model
     */
    static createTexturize(textureLayer: number | null, lightDirection: number | null, textureContrast: number | null, texturePlacement: number | null): Effect;
    /**
     * Create a configured `Texturize` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Texturize` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createTexturize(options: CreateTexturizeOptions): Effect;
    /**
     * Create a configured `Texturize` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Texturize` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createTexturize(...args: unknown[]): Effect {
        const options: CreateTexturizeOptions =
            args.length === 1 && isCreateTexturizeOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ textureLayer: args[0], lightDirection: args[1], textureContrast: args[2], texturePlacement: args[3] } as CreateTexturizeOptions)
            : (() => {
                  throw new TypeError(`createTexturize: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createTexturize(options));
    }

    /**
     * Create a configured `Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param level Level [range 0..255].
     *
     * @returns The configured effect model
     */
    static createThreshold(level: number | null): Effect;
    /**
     * Create a configured `Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Threshold` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createThreshold(options: CreateThresholdOptions): Effect;
    /**
     * Create a configured `Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Threshold` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createThreshold(...args: unknown[]): Effect {
        const options: CreateThresholdOptions =
            args.length === 1 && isCreateThresholdOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ level: args[0] } as CreateThresholdOptions)
            : (() => {
                  throw new TypeError(`createThreshold: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createThreshold(options));
    }

    /**
     * Create a configured `Vignette` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Amount [range -100..100].
     * @param angleOfView Angle of View [range 0..179].
     * @param center Center.
     * @param pinHighlights Pin Highlights [range 0..100].
     *
     * @returns The configured effect model
     */
    static createVignette(amount: number | null, angleOfView: number | null, center: Vector2 | null, pinHighlights: number | null): Effect;
    /**
     * Create a configured `Vignette` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Vignette` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createVignette(options: CreateVignetteOptions): Effect;
    /**
     * Create a configured `Vignette` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Vignette` Stylize effect.
     *
     * @returns The configured effect model
     */
    static createVignette(...args: unknown[]): Effect {
        const options: CreateVignetteOptions =
            args.length === 1 && isCreateVignetteOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ amount: args[0], angleOfView: args[1], center: args[2], pinHighlights: args[3] } as CreateVignetteOptions)
            : (() => {
                  throw new TypeError(`createVignette: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new StylizeEffectsAPI(this.configuration).createVignette(options));
    }
}
