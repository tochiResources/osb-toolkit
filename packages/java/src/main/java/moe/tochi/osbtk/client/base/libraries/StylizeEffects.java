package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.StylizeEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CreateBlockRevealRequest;
import moe.tochi.osbtk.model.CreateBrushStrokesRequest;
import moe.tochi.osbtk.model.CreateCartoonRequest;
import moe.tochi.osbtk.model.CreateChannelThresholdRequest;
import moe.tochi.osbtk.model.CreateColorEmbossRequest;
import moe.tochi.osbtk.model.CreateEdgeTileRepeatRequest;
import moe.tochi.osbtk.model.CreateEmbossRequest;
import moe.tochi.osbtk.model.CreateFilmBurnRequest;
import moe.tochi.osbtk.model.CreateFindEdgesRequest;
import moe.tochi.osbtk.model.CreateGlassReliefRequest;
import moe.tochi.osbtk.model.CreateGlowRequest;
import moe.tochi.osbtk.model.CreateHexagonalTilesRequest;
import moe.tochi.osbtk.model.CreateKaleidoscopeRequest;
import moe.tochi.osbtk.model.CreateMosaicRequest;
import moe.tochi.osbtk.model.CreateMotionTileRequest;
import moe.tochi.osbtk.model.CreatePaletteMapRequest;
import moe.tochi.osbtk.model.CreatePlasticShadingRequest;
import moe.tochi.osbtk.model.CreatePosterizeRequest;
import moe.tochi.osbtk.model.CreateRGBThresholdRequest;
import moe.tochi.osbtk.model.CreateRoughenEdgesRequest;
import moe.tochi.osbtk.model.CreateScatterRequest;
import moe.tochi.osbtk.model.CreateStrobeLightRequest;
import moe.tochi.osbtk.model.CreateTexturizeRequest;
import moe.tochi.osbtk.model.CreateThresholdRequest;
import moe.tochi.osbtk.model.CreateVignetteRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateBlockRevealOptions;
import moe.tochi.osbtk.client.CreateBrushStrokesOptions;
import moe.tochi.osbtk.client.CreateCartoonOptions;
import moe.tochi.osbtk.client.CreateChannelThresholdOptions;
import moe.tochi.osbtk.client.CreateColorEmbossOptions;
import moe.tochi.osbtk.client.CreateEdgeTileRepeatOptions;
import moe.tochi.osbtk.client.CreateEmbossOptions;
import moe.tochi.osbtk.client.CreateFilmBurnOptions;
import moe.tochi.osbtk.client.CreateFindEdgesOptions;
import moe.tochi.osbtk.client.CreateGlassReliefOptions;
import moe.tochi.osbtk.client.CreateGlowOptions;
import moe.tochi.osbtk.client.CreateHexagonalTilesOptions;
import moe.tochi.osbtk.client.CreateKaleidoscopeOptions;
import moe.tochi.osbtk.client.CreateMosaicOptions;
import moe.tochi.osbtk.client.CreateMotionTileOptions;
import moe.tochi.osbtk.client.CreatePaletteMapOptions;
import moe.tochi.osbtk.client.CreatePlasticShadingOptions;
import moe.tochi.osbtk.client.CreatePosterizeOptions;
import moe.tochi.osbtk.client.CreateRGBThresholdOptions;
import moe.tochi.osbtk.client.CreateRoughenEdgesOptions;
import moe.tochi.osbtk.client.CreateScatterOptions;
import moe.tochi.osbtk.client.CreateStrobeLightOptions;
import moe.tochi.osbtk.client.CreateTexturizeOptions;
import moe.tochi.osbtk.client.CreateThresholdOptions;
import moe.tochi.osbtk.client.CreateVignetteOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `StylizeEffects` base client.
 */
public abstract class StylizeEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBlockReveal(Double completion, Double scans, Boolean scanlines, Boolean smoothing, Boolean startCleared, Boolean bilinear) throws ApiException {
        return createBlockReveal(CreateBlockRevealOptions.builder().completion(completion).scans(scans).scanlines(scanlines).smoothing(smoothing).startCleared(startCleared).bilinear(bilinear).build());
    }

    /**
     * Create a configured `Block Reveal` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Block Reveal` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBlockReveal(CreateBlockRevealOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createBlockReveal(new CreateBlockRevealRequest()
            .bilinear(options.bilinear)
            .completion(options.completion)
            .scanlines(options.scanlines)
            .scans(options.scans)
            .smoothing(options.smoothing)
            .startCleared(options.startCleared));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBrushStrokes(Double strokeAngle, Double brushSize, Double strokeLength, Double strokeDensity, Double strokeRandomness, Long paintSurface, Double blendWithOriginal) throws ApiException {
        return createBrushStrokes(CreateBrushStrokesOptions.builder().strokeAngle(strokeAngle).brushSize(brushSize).strokeLength(strokeLength).strokeDensity(strokeDensity).strokeRandomness(strokeRandomness).paintSurface(paintSurface).blendWithOriginal(blendWithOriginal).build());
    }

    /**
     * Create a configured `Brush Strokes` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Brush Strokes` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBrushStrokes(CreateBrushStrokesOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createBrushStrokes(new CreateBrushStrokesRequest()
            .blendWithOriginal(options.blendWithOriginal)
            .brushSize(options.brushSize)
            .paintSurface(options.paintSurface)
            .strokeAngle(options.strokeAngle)
            .strokeDensity(options.strokeDensity)
            .strokeLength(options.strokeLength)
            .strokeRandomness(options.strokeRandomness));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCartoon(Long render, Double detailRadius, Double detailThreshold, Double fillShadingSteps, Double fillShadingSmoothness, Double edgeEdgeThreshold, Double edgeEdgeWidth, Double edgeEdgeSoftness, Double edgeEdgeOpacity, Double advancedEdgeEnhancement, Double advancedEdgeBlackLevel, Double advancedEdgeContrast) throws ApiException {
        return createCartoon(CreateCartoonOptions.builder().render(render).detailRadius(detailRadius).detailThreshold(detailThreshold).fillShadingSteps(fillShadingSteps).fillShadingSmoothness(fillShadingSmoothness).edgeEdgeThreshold(edgeEdgeThreshold).edgeEdgeWidth(edgeEdgeWidth).edgeEdgeSoftness(edgeEdgeSoftness).edgeEdgeOpacity(edgeEdgeOpacity).advancedEdgeEnhancement(advancedEdgeEnhancement).advancedEdgeBlackLevel(advancedEdgeBlackLevel).advancedEdgeContrast(advancedEdgeContrast).build());
    }

    /**
     * Create a configured `Cartoon` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cartoon` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCartoon(CreateCartoonOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createCartoon(new CreateCartoonRequest()
            .advancedEdgeBlackLevel(options.advancedEdgeBlackLevel)
            .advancedEdgeContrast(options.advancedEdgeContrast)
            .advancedEdgeEnhancement(options.advancedEdgeEnhancement)
            .detailRadius(options.detailRadius)
            .detailThreshold(options.detailThreshold)
            .edgeEdgeOpacity(options.edgeEdgeOpacity)
            .edgeEdgeSoftness(options.edgeEdgeSoftness)
            .edgeEdgeThreshold(options.edgeEdgeThreshold)
            .edgeEdgeWidth(options.edgeEdgeWidth)
            .fillShadingSmoothness(options.fillShadingSmoothness)
            .fillShadingSteps(options.fillShadingSteps)
            .render(options.render));
    }

    /**
     * Create a configured `Channel Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param threshold Threshold [range 0..255].
     * @param channel Channel (0: Luminance, 1: RGB, 2: Saturation, 3: Alpha).
     * @param invert Invert.
     * @param blend Blend w. Original [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChannelThreshold(Double threshold, Long channel, Boolean invert, Double blend) throws ApiException {
        return createChannelThreshold(CreateChannelThresholdOptions.builder().threshold(threshold).channel(channel).invert(invert).blend(blend).build());
    }

    /**
     * Create a configured `Channel Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Channel Threshold` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createChannelThreshold(CreateChannelThresholdOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createChannelThreshold(new CreateChannelThresholdRequest()
            .blend(options.blend)
            .channel(options.channel)
            .invert(options.invert)
            .threshold(options.threshold));
    }

    /**
     * Create a configured `Color Emboss` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param direction Direction.
     * @param relief Relief [range 0..10].
     * @param contrast Contrast [range 0..500].
     * @param blend Blend With Original [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorEmboss(Double direction, Double relief, Double contrast, Double blend) throws ApiException {
        return createColorEmboss(CreateColorEmbossOptions.builder().direction(direction).relief(relief).contrast(contrast).blend(blend).build());
    }

    /**
     * Create a configured `Color Emboss` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Emboss` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorEmboss(CreateColorEmbossOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createColorEmboss(new CreateColorEmbossRequest()
            .blend(options.blend)
            .contrast(options.contrast)
            .direction(options.direction)
            .relief(options.relief));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEdgeTileRepeat(Double expandRight, Double expandLeft, Double expandDown, Double expandUp, Long tiling, Double blendBorders) throws ApiException {
        return createEdgeTileRepeat(CreateEdgeTileRepeatOptions.builder().expandRight(expandRight).expandLeft(expandLeft).expandDown(expandDown).expandUp(expandUp).tiling(tiling).blendBorders(blendBorders).build());
    }

    /**
     * Create a configured `Edge Tile Repeat` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Edge Tile Repeat` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEdgeTileRepeat(CreateEdgeTileRepeatOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createEdgeTileRepeat(new CreateEdgeTileRepeatRequest()
            .blendBorders(options.blendBorders)
            .expandDown(options.expandDown)
            .expandLeft(options.expandLeft)
            .expandRight(options.expandRight)
            .expandUp(options.expandUp)
            .tiling(options.tiling));
    }

    /**
     * Create a configured `Emboss` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param direction Direction.
     * @param relief Relief [range 0..10].
     * @param contrast Contrast [range 0..500].
     * @param blend Blend With Original [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEmboss(Double direction, Double relief, Double contrast, Double blend) throws ApiException {
        return createEmboss(CreateEmbossOptions.builder().direction(direction).relief(relief).contrast(contrast).blend(blend).build());
    }

    /**
     * Create a configured `Emboss` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Emboss` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEmboss(CreateEmbossOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createEmboss(new CreateEmbossRequest()
            .blend(options.blend)
            .contrast(options.contrast)
            .direction(options.direction)
            .relief(options.relief));
    }

    /**
     * Create a configured `Film Burn` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param burn Burn [range 0..100].
     * @param center Center.
     * @param randomSeed Random Seed [range 0..10000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFilmBurn(Double burn, Vector2 center, Double randomSeed) throws ApiException {
        return createFilmBurn(CreateFilmBurnOptions.builder().burn(burn).center(center).randomSeed(randomSeed).build());
    }

    /**
     * Create a configured `Film Burn` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Film Burn` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFilmBurn(CreateFilmBurnOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createFilmBurn(new CreateFilmBurnRequest()
            .burn(options.burn)
            .center(options.center)
            .randomSeed(options.randomSeed));
    }

    /**
     * Create a configured `Find Edges` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param invert Invert.
     * @param blend Blend With Original [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFindEdges(Boolean invert, Double blend) throws ApiException {
        return createFindEdges(CreateFindEdgesOptions.builder().invert(invert).blend(blend).build());
    }

    /**
     * Create a configured `Find Edges` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Find Edges` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFindEdges(CreateFindEdgesOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createFindEdges(new CreateFindEdgesRequest()
            .blend(options.blend)
            .invert(options.invert));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGlassRelief(Integer bumpMap, Long property, Double softness, Double height, Double displacement, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness, Double metal) throws ApiException {
        return createGlassRelief(CreateGlassReliefOptions.builder().bumpMap(bumpMap).property(property).softness(softness).height(height).displacement(displacement).using(using).lightIntensity(lightIntensity).lightColor(lightColor).lightType(lightType).lightHeight(lightHeight).lightPosition(lightPosition).lightDirection(lightDirection).ambient(ambient).diffuse(diffuse).specular(specular).roughness(roughness).metal(metal).build());
    }

    /**
     * Create a configured `Glass Relief` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Glass Relief` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGlassRelief(CreateGlassReliefOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createGlassRelief(new CreateGlassReliefRequest()
            .ambient(options.ambient)
            .bumpMap(options.bumpMap)
            .diffuse(options.diffuse)
            .displacement(options.displacement)
            .height(options.height)
            .lightColor(options.lightColor)
            .lightDirection(options.lightDirection)
            .lightHeight(options.lightHeight)
            .lightIntensity(options.lightIntensity)
            .lightPosition(options.lightPosition)
            .lightType(options.lightType)
            .metal(options.metal)
            .property(options.property)
            .roughness(options.roughness)
            .softness(options.softness)
            .specular(options.specular)
            .using(options.using));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGlow(Long based, Double threshold, Double radius, Double intensity, Long operation, Long glowOperation, Long colors, Long colorLooping, Double colorLoops, Double colorPhase, Double abMidpoint, Color4 colorA, Color4 colorB, Long glowDimensions) throws ApiException {
        return createGlow(CreateGlowOptions.builder().based(based).threshold(threshold).radius(radius).intensity(intensity).operation(operation).glowOperation(glowOperation).colors(colors).colorLooping(colorLooping).colorLoops(colorLoops).colorPhase(colorPhase).abMidpoint(abMidpoint).colorA(colorA).colorB(colorB).glowDimensions(glowDimensions).build());
    }

    /**
     * Create a configured `Glow` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Glow` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGlow(CreateGlowOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createGlow(new CreateGlowRequest()
            .abMidpoint(options.abMidpoint)
            .based(options.based)
            .colorA(options.colorA)
            .colorB(options.colorB)
            .colorLooping(options.colorLooping)
            .colorLoops(options.colorLoops)
            .colorPhase(options.colorPhase)
            .colors(options.colors)
            .glowDimensions(options.glowDimensions)
            .glowOperation(options.glowOperation)
            .intensity(options.intensity)
            .operation(options.operation)
            .radius(options.radius)
            .threshold(options.threshold));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createHexagonalTiles(Long render, Double radius, Vector2 center, Boolean lockCenterTile, Double rotate, Double smearing) throws ApiException {
        return createHexagonalTiles(CreateHexagonalTilesOptions.builder().render(render).radius(radius).center(center).lockCenterTile(lockCenterTile).rotate(rotate).smearing(smearing).build());
    }

    /**
     * Create a configured `Hexagonal Tiles` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Hexagonal Tiles` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createHexagonalTiles(CreateHexagonalTilesOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createHexagonalTiles(new CreateHexagonalTilesRequest()
            .center(options.center)
            .lockCenterTile(options.lockCenterTile)
            .radius(options.radius)
            .render(options.render)
            .rotate(options.rotate)
            .smearing(options.smearing));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createKaleidoscope(Vector2 center, Double size, Long mirroring, Double rotation, Boolean floatingCenter) throws ApiException {
        return createKaleidoscope(CreateKaleidoscopeOptions.builder().center(center).size(size).mirroring(mirroring).rotation(rotation).floatingCenter(floatingCenter).build());
    }

    /**
     * Create a configured `Kaleidoscope` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Kaleidoscope` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createKaleidoscope(CreateKaleidoscopeOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createKaleidoscope(new CreateKaleidoscopeRequest()
            .center(options.center)
            .floatingCenter(options.floatingCenter)
            .mirroring(options.mirroring)
            .rotation(options.rotation)
            .size(options.size));
    }

    /**
     * Create a configured `Mosaic` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param horizontal Horizontal Blocks [range 1..4000].
     * @param vertical Vertical Blocks [range 1..4000].
     * @param sharpColors Sharp Colors.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMosaic(Double horizontal, Double vertical, Boolean sharpColors) throws ApiException {
        return createMosaic(CreateMosaicOptions.builder().horizontal(horizontal).vertical(vertical).sharpColors(sharpColors).build());
    }

    /**
     * Create a configured `Mosaic` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Mosaic` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMosaic(CreateMosaicOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createMosaic(new CreateMosaicRequest()
            .horizontal(options.horizontal)
            .sharpColors(options.sharpColors)
            .vertical(options.vertical));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMotionTile(Vector2 tileCenter, Double tileWidth, Double tileHeight, Double outputWidth, Double outputHeight, Boolean mirrorEdges, Double phase, Boolean horizontalPhaseShift) throws ApiException {
        return createMotionTile(CreateMotionTileOptions.builder().tileCenter(tileCenter).tileWidth(tileWidth).tileHeight(tileHeight).outputWidth(outputWidth).outputHeight(outputHeight).mirrorEdges(mirrorEdges).phase(phase).horizontalPhaseShift(horizontalPhaseShift).build());
    }

    /**
     * Create a configured `Motion Tile` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Motion Tile` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createMotionTile(CreateMotionTileOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createMotionTile(new CreateMotionTileRequest()
            .horizontalPhaseShift(options.horizontalPhaseShift)
            .mirrorEdges(options.mirrorEdges)
            .outputHeight(options.outputHeight)
            .outputWidth(options.outputWidth)
            .phase(options.phase)
            .tileCenter(options.tileCenter)
            .tileHeight(options.tileHeight)
            .tileWidth(options.tileWidth));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPaletteMap(Integer flowLayer, Long property, Double smoothness, Vector2 sampleA, Vector2 sampleB, Double phase, Long colorLoop) throws ApiException {
        return createPaletteMap(CreatePaletteMapOptions.builder().flowLayer(flowLayer).property(property).smoothness(smoothness).sampleA(sampleA).sampleB(sampleB).phase(phase).colorLoop(colorLoop).build());
    }

    /**
     * Create a configured `Palette Map` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Palette Map` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPaletteMap(CreatePaletteMapOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createPaletteMap(new CreatePaletteMapRequest()
            .colorLoop(options.colorLoop)
            .flowLayer(options.flowLayer)
            .phase(options.phase)
            .property(options.property)
            .sampleA(options.sampleA)
            .sampleB(options.sampleB)
            .smoothness(options.smoothness));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPlasticShading(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Color4 ambientLightColor, Double ambient, Double diffuse, Double dust, Double specular, Double roughness, Double metal) throws ApiException {
        return createPlasticShading(CreatePlasticShadingOptions.builder().bumpLayer(bumpLayer).property(property).softness(softness).height(height).cutMin(cutMin).cutMax(cutMax).using(using).lightIntensity(lightIntensity).lightColor(lightColor).lightType(lightType).lightHeight(lightHeight).lightPosition(lightPosition).lightDirection(lightDirection).ambientLightColor(ambientLightColor).ambient(ambient).diffuse(diffuse).dust(dust).specular(specular).roughness(roughness).metal(metal).build());
    }

    /**
     * Create a configured `Plastic Shading` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Plastic Shading` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPlasticShading(CreatePlasticShadingOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createPlasticShading(new CreatePlasticShadingRequest()
            .ambient(options.ambient)
            .ambientLightColor(options.ambientLightColor)
            .bumpLayer(options.bumpLayer)
            .cutMax(options.cutMax)
            .cutMin(options.cutMin)
            .diffuse(options.diffuse)
            .dust(options.dust)
            .height(options.height)
            .lightColor(options.lightColor)
            .lightDirection(options.lightDirection)
            .lightHeight(options.lightHeight)
            .lightIntensity(options.lightIntensity)
            .lightPosition(options.lightPosition)
            .lightType(options.lightType)
            .metal(options.metal)
            .property(options.property)
            .roughness(options.roughness)
            .softness(options.softness)
            .specular(options.specular)
            .using(options.using));
    }

    /**
     * Create a configured `Posterize` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param level Level [range 2..255].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPosterize(Double level) throws ApiException {
        return createPosterize(CreatePosterizeOptions.builder().level(level).build());
    }

    /**
     * Create a configured `Posterize` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Posterize` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPosterize(CreatePosterizeOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createPosterize(new CreatePosterizeRequest()
            .level(options.level));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRGBThreshold(Double redThreshold, Double greenThreshold, Double blueThreshold, Boolean invertRed, Boolean invertGreen, Boolean invertBlue, Double blend) throws ApiException {
        return createRGBThreshold(CreateRGBThresholdOptions.builder().redThreshold(redThreshold).greenThreshold(greenThreshold).blueThreshold(blueThreshold).invertRed(invertRed).invertGreen(invertGreen).invertBlue(invertBlue).blend(blend).build());
    }

    /**
     * Create a configured `RGB Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `RGB Threshold` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRGBThreshold(CreateRGBThresholdOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createRGBThreshold(new CreateRGBThresholdRequest()
            .blend(options.blend)
            .blueThreshold(options.blueThreshold)
            .greenThreshold(options.greenThreshold)
            .invertBlue(options.invertBlue)
            .invertGreen(options.invertGreen)
            .invertRed(options.invertRed)
            .redThreshold(options.redThreshold));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRoughenEdges(Long edgeType, Color4 edgeColor, Double border, Double edgeSharpness, Double fractalInfluence, Double scale, Double stretch, Vector2 offset, Double complexity, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsRandomSeed) throws ApiException {
        return createRoughenEdges(CreateRoughenEdgesOptions.builder().edgeType(edgeType).edgeColor(edgeColor).border(border).edgeSharpness(edgeSharpness).fractalInfluence(fractalInfluence).scale(scale).stretch(stretch).offset(offset).complexity(complexity).evolution(evolution).evolutionOptionsCycleEvolution(evolutionOptionsCycleEvolution).evolutionOptionsCycle(evolutionOptionsCycle).evolutionOptionsRandomSeed(evolutionOptionsRandomSeed).build());
    }

    /**
     * Create a configured `Roughen Edges` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Roughen Edges` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRoughenEdges(CreateRoughenEdgesOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createRoughenEdges(new CreateRoughenEdgesRequest()
            .border(options.border)
            .complexity(options.complexity)
            .edgeColor(options.edgeColor)
            .edgeSharpness(options.edgeSharpness)
            .edgeType(options.edgeType)
            .evolution(options.evolution)
            .evolutionOptionsCycle(options.evolutionOptionsCycle)
            .evolutionOptionsCycleEvolution(options.evolutionOptionsCycleEvolution)
            .evolutionOptionsRandomSeed(options.evolutionOptionsRandomSeed)
            .fractalInfluence(options.fractalInfluence)
            .offset(options.offset)
            .scale(options.scale)
            .stretch(options.stretch));
    }

    /**
     * Create a configured `Scatter` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Scatter Amount [range 0..1000].
     * @param grain Grain (0: Both, 1: Horizontal, 2: Vertical).
     * @param randomizeEveryFrame Scatter Randomness.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createScatter(Double amount, Long grain, Boolean randomizeEveryFrame) throws ApiException {
        return createScatter(CreateScatterOptions.builder().amount(amount).grain(grain).randomizeEveryFrame(randomizeEveryFrame).build());
    }

    /**
     * Create a configured `Scatter` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Scatter` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createScatter(CreateScatterOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createScatter(new CreateScatterRequest()
            .amount(options.amount)
            .grain(options.grain)
            .randomizeEveryFrame(options.randomizeEveryFrame));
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
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createStrobeLight(Color4 strobeColor, Double blendWithOriginal, Double strobeDuration, Double strobePeriod, Double randomStrobeProbability, Long strobe, Long strobeOperator, Double randomSeed) throws ApiException {
        return createStrobeLight(CreateStrobeLightOptions.builder().strobeColor(strobeColor).blendWithOriginal(blendWithOriginal).strobeDuration(strobeDuration).strobePeriod(strobePeriod).randomStrobeProbability(randomStrobeProbability).strobe(strobe).strobeOperator(strobeOperator).randomSeed(randomSeed).build());
    }

    /**
     * Create a configured `Strobe Light` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Strobe Light` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createStrobeLight(CreateStrobeLightOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createStrobeLight(new CreateStrobeLightRequest()
            .blendWithOriginal(options.blendWithOriginal)
            .randomSeed(options.randomSeed)
            .randomStrobeProbability(options.randomStrobeProbability)
            .strobe(options.strobe)
            .strobeColor(options.strobeColor)
            .strobeDuration(options.strobeDuration)
            .strobeOperator(options.strobeOperator)
            .strobePeriod(options.strobePeriod));
    }

    /**
     * Create a configured `Texturize` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param textureLayer Texture Layer.
     * @param lightDirection Light Direction.
     * @param textureContrast Texture Contrast [range 0..2].
     * @param texturePlacement Texture Placement (0: Tile Texture, 1: Center Texture, 2: Stretch Texture to Fit).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTexturize(Integer textureLayer, Double lightDirection, Double textureContrast, Long texturePlacement) throws ApiException {
        return createTexturize(CreateTexturizeOptions.builder().textureLayer(textureLayer).lightDirection(lightDirection).textureContrast(textureContrast).texturePlacement(texturePlacement).build());
    }

    /**
     * Create a configured `Texturize` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Texturize` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTexturize(CreateTexturizeOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createTexturize(new CreateTexturizeRequest()
            .lightDirection(options.lightDirection)
            .textureContrast(options.textureContrast)
            .textureLayer(options.textureLayer)
            .texturePlacement(options.texturePlacement));
    }

    /**
     * Create a configured `Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param level Level [range 0..255].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createThreshold(Double level) throws ApiException {
        return createThreshold(CreateThresholdOptions.builder().level(level).build());
    }

    /**
     * Create a configured `Threshold` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Threshold` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createThreshold(CreateThresholdOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createThreshold(new CreateThresholdRequest()
            .level(options.level));
    }

    /**
     * Create a configured `Vignette` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Amount [range -100..100].
     * @param angleOfView Angle of View [range 0..179].
     * @param center Center.
     * @param pinHighlights Pin Highlights [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVignette(Double amount, Double angleOfView, Vector2 center, Double pinHighlights) throws ApiException {
        return createVignette(CreateVignetteOptions.builder().amount(amount).angleOfView(angleOfView).center(center).pinHighlights(pinHighlights).build());
    }

    /**
     * Create a configured `Vignette` Stylize effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Vignette` Stylize effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVignette(CreateVignetteOptions options) throws ApiException {
        return new StylizeEffectsAPI(configuration()).createVignette(new CreateVignetteRequest()
            .amount(options.amount)
            .angleOfView(options.angleOfView)
            .center(options.center)
            .pinHighlights(options.pinHighlights));
    }
}
