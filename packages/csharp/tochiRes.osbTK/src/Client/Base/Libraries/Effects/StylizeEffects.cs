#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `StylizeEffects` base client.
/// </summary>
public abstract class StylizeEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `StylizeEffects` API client bound to the stateless native bridge.</summary>
    protected static StylizeEffectsAPI Api =>
        new StylizeEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Block Reveal` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="completion">Completion [range 0..100].</param>
    /// <param name="scans">Scans [range 1..32].</param>
    /// <param name="scanlines">Scanlines.</param>
    /// <param name="smoothing">Smoothing.</param>
    /// <param name="startCleared">Start Cleared.</param>
    /// <param name="bilinear">Bilinear.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBlockReveal(double? completion, double? scans, bool? scanlines, bool? smoothing, bool? startCleared, bool? bilinear) =>
        CreateBlockReveal(new CreateBlockRevealOptions { Completion = completion, Scans = scans, Scanlines = scanlines, Smoothing = smoothing, StartCleared = startCleared, Bilinear = bilinear });

    /// <summary>
    /// Create a configured `Block Reveal` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Block Reveal` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBlockReveal(CreateBlockRevealOptions options) => Api.CreateBlockReveal(new Model.CreateBlockRevealRequest(bilinear: options.Bilinear, completion: options.Completion, scanlines: options.Scanlines, scans: options.Scans, smoothing: options.Smoothing, startCleared: options.StartCleared));

    /// <summary>
    /// Create a configured `Brush Strokes` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="strokeAngle">Stroke Angle.</param>
    /// <param name="brushSize">Brush Size [range 0..5].</param>
    /// <param name="strokeLength">Stroke Length [range 0..40].</param>
    /// <param name="strokeDensity">Stroke Density [range 0..2].</param>
    /// <param name="strokeRandomness">Stroke Randomness [range 0..2].</param>
    /// <param name="paintSurface">Paint Surface (0: Paint On Original Image, 1: Paint On Transparent, 2: Paint On White, 3: Paint On Black).</param>
    /// <param name="blendWithOriginal">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBrushStrokes(double? strokeAngle, double? brushSize, double? strokeLength, double? strokeDensity, double? strokeRandomness, int? paintSurface, double? blendWithOriginal) =>
        CreateBrushStrokes(new CreateBrushStrokesOptions { StrokeAngle = strokeAngle, BrushSize = brushSize, StrokeLength = strokeLength, StrokeDensity = strokeDensity, StrokeRandomness = strokeRandomness, PaintSurface = paintSurface, BlendWithOriginal = blendWithOriginal });

    /// <summary>
    /// Create a configured `Brush Strokes` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Brush Strokes` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBrushStrokes(CreateBrushStrokesOptions options) => Api.CreateBrushStrokes(new Model.CreateBrushStrokesRequest(blendWithOriginal: options.BlendWithOriginal, brushSize: options.BrushSize, paintSurface: options.PaintSurface, strokeAngle: options.StrokeAngle, strokeDensity: options.StrokeDensity, strokeLength: options.StrokeLength, strokeRandomness: options.StrokeRandomness));

    /// <summary>
    /// Create a configured `Cartoon` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="render">Render (0: Fill, 1: Edges, 2: Fill &amp; Edges).</param>
    /// <param name="detailRadius">Detail Radius [range 0..50].</param>
    /// <param name="detailThreshold">Detail Threshold [range 0..100].</param>
    /// <param name="fillShadingSteps">Shading Steps [range 1..64].</param>
    /// <param name="fillShadingSmoothness">Shading Smoothness [range 0..100].</param>
    /// <param name="edgeEdgeThreshold">Threshold [range 0..5].</param>
    /// <param name="edgeEdgeWidth">Width [range 0..10].</param>
    /// <param name="edgeEdgeSoftness">Softness [range 0..100].</param>
    /// <param name="edgeEdgeOpacity">Opacity [range 0..100].</param>
    /// <param name="advancedEdgeEnhancement">Edge Enhancement [range -100..100].</param>
    /// <param name="advancedEdgeBlackLevel">Edge Black Level [range 0..100].</param>
    /// <param name="advancedEdgeContrast">Edge Contrast [range 0..1].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCartoon(int? render, double? detailRadius, double? detailThreshold, double? fillShadingSteps, double? fillShadingSmoothness, double? edgeEdgeThreshold, double? edgeEdgeWidth, double? edgeEdgeSoftness, double? edgeEdgeOpacity, double? advancedEdgeEnhancement, double? advancedEdgeBlackLevel, double? advancedEdgeContrast) =>
        CreateCartoon(new CreateCartoonOptions { Render = render, DetailRadius = detailRadius, DetailThreshold = detailThreshold, FillShadingSteps = fillShadingSteps, FillShadingSmoothness = fillShadingSmoothness, EdgeEdgeThreshold = edgeEdgeThreshold, EdgeEdgeWidth = edgeEdgeWidth, EdgeEdgeSoftness = edgeEdgeSoftness, EdgeEdgeOpacity = edgeEdgeOpacity, AdvancedEdgeEnhancement = advancedEdgeEnhancement, AdvancedEdgeBlackLevel = advancedEdgeBlackLevel, AdvancedEdgeContrast = advancedEdgeContrast });

    /// <summary>
    /// Create a configured `Cartoon` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Cartoon` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCartoon(CreateCartoonOptions options) => Api.CreateCartoon(new Model.CreateCartoonRequest(advancedEdgeBlackLevel: options.AdvancedEdgeBlackLevel, advancedEdgeContrast: options.AdvancedEdgeContrast, advancedEdgeEnhancement: options.AdvancedEdgeEnhancement, detailRadius: options.DetailRadius, detailThreshold: options.DetailThreshold, edgeEdgeOpacity: options.EdgeEdgeOpacity, edgeEdgeSoftness: options.EdgeEdgeSoftness, edgeEdgeThreshold: options.EdgeEdgeThreshold, edgeEdgeWidth: options.EdgeEdgeWidth, fillShadingSmoothness: options.FillShadingSmoothness, fillShadingSteps: options.FillShadingSteps, render: options.Render));

    /// <summary>
    /// Create a configured `Channel Threshold` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="threshold">Threshold [range 0..255].</param>
    /// <param name="channel">Channel (0: Luminance, 1: RGB, 2: Saturation, 3: Alpha).</param>
    /// <param name="invert">Invert.</param>
    /// <param name="blend">Blend w. Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChannelThreshold(double? threshold, int? channel, bool? invert, double? blend) =>
        CreateChannelThreshold(new CreateChannelThresholdOptions { Threshold = threshold, Channel = channel, Invert = invert, Blend = blend });

    /// <summary>
    /// Create a configured `Channel Threshold` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Channel Threshold` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateChannelThreshold(CreateChannelThresholdOptions options) => Api.CreateChannelThreshold(new Model.CreateChannelThresholdRequest(blend: options.Blend, channel: options.Channel, invert: options.Invert, threshold: options.Threshold));

    /// <summary>
    /// Create a configured `Color Emboss` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="direction">Direction.</param>
    /// <param name="relief">Relief [range 0..10].</param>
    /// <param name="contrast">Contrast [range 0..500].</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorEmboss(double? direction, double? relief, double? contrast, double? blend) =>
        CreateColorEmboss(new CreateColorEmbossOptions { Direction = direction, Relief = relief, Contrast = contrast, Blend = blend });

    /// <summary>
    /// Create a configured `Color Emboss` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Color Emboss` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorEmboss(CreateColorEmbossOptions options) => Api.CreateColorEmboss(new Model.CreateColorEmbossRequest(blend: options.Blend, contrast: options.Contrast, direction: options.Direction, relief: options.Relief));

    /// <summary>
    /// Create a configured `Edge Tile Repeat` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="expandRight">Expand Right [range 0..4000].</param>
    /// <param name="expandLeft">Expand Left [range 0..4000].</param>
    /// <param name="expandDown">Expand Down [range 0..4000].</param>
    /// <param name="expandUp">Expand Up [range 0..4000].</param>
    /// <param name="tiling">Tiling (0: Repeat, 1: Unfold, 2: Checker Flip H, 3: Checker Flip V, 4: Checker Flip).</param>
    /// <param name="blendBorders">Blend Borders [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEdgeTileRepeat(double? expandRight, double? expandLeft, double? expandDown, double? expandUp, int? tiling, double? blendBorders) =>
        CreateEdgeTileRepeat(new CreateEdgeTileRepeatOptions { ExpandRight = expandRight, ExpandLeft = expandLeft, ExpandDown = expandDown, ExpandUp = expandUp, Tiling = tiling, BlendBorders = blendBorders });

    /// <summary>
    /// Create a configured `Edge Tile Repeat` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Edge Tile Repeat` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEdgeTileRepeat(CreateEdgeTileRepeatOptions options) => Api.CreateEdgeTileRepeat(new Model.CreateEdgeTileRepeatRequest(blendBorders: options.BlendBorders, expandDown: options.ExpandDown, expandLeft: options.ExpandLeft, expandRight: options.ExpandRight, expandUp: options.ExpandUp, tiling: options.Tiling));

    /// <summary>
    /// Create a configured `Emboss` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="direction">Direction.</param>
    /// <param name="relief">Relief [range 0..10].</param>
    /// <param name="contrast">Contrast [range 0..500].</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEmboss(double? direction, double? relief, double? contrast, double? blend) =>
        CreateEmboss(new CreateEmbossOptions { Direction = direction, Relief = relief, Contrast = contrast, Blend = blend });

    /// <summary>
    /// Create a configured `Emboss` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Emboss` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEmboss(CreateEmbossOptions options) => Api.CreateEmboss(new Model.CreateEmbossRequest(blend: options.Blend, contrast: options.Contrast, direction: options.Direction, relief: options.Relief));

    /// <summary>
    /// Create a configured `Film Burn` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="burn">Burn [range 0..100].</param>
    /// <param name="center">Center.</param>
    /// <param name="randomSeed">Random Seed [range 0..10000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFilmBurn(double? burn, Model.Vector2 center, double? randomSeed) =>
        CreateFilmBurn(new CreateFilmBurnOptions { Burn = burn, Center = center, RandomSeed = randomSeed });

    /// <summary>
    /// Create a configured `Film Burn` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Film Burn` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFilmBurn(CreateFilmBurnOptions options) => Api.CreateFilmBurn(new Model.CreateFilmBurnRequest(burn: options.Burn, center: options.Center, randomSeed: options.RandomSeed));

    /// <summary>
    /// Create a configured `Find Edges` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="invert">Invert.</param>
    /// <param name="blend">Blend With Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFindEdges(bool? invert, double? blend) =>
        CreateFindEdges(new CreateFindEdgesOptions { Invert = invert, Blend = blend });

    /// <summary>
    /// Create a configured `Find Edges` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Find Edges` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFindEdges(CreateFindEdgesOptions options) => Api.CreateFindEdges(new Model.CreateFindEdgesRequest(blend: options.Blend, invert: options.Invert));

    /// <summary>
    /// Create a configured `Glass Relief` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="bumpMap">Bump Map.</param>
    /// <param name="property">Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness).</param>
    /// <param name="softness">Softness [range 0..200].</param>
    /// <param name="height">Height [range -100..100].</param>
    /// <param name="displacement">Displacement [range -500..500].</param>
    /// <param name="using">Using (0: Effect Light, 1: AE Lights).</param>
    /// <param name="lightIntensity">Light Intensity [range 0..400].</param>
    /// <param name="lightColor">Light Color.</param>
    /// <param name="lightType">Light Type (0: Distant Light, 1: Point Light).</param>
    /// <param name="lightHeight">Light Height [range -100..100].</param>
    /// <param name="lightPosition">Light Position.</param>
    /// <param name="lightDirection">Light Direction.</param>
    /// <param name="ambient">Ambient [range 0..200].</param>
    /// <param name="diffuse">Diffuse [range 0..200].</param>
    /// <param name="specular">Specular [range 0..200].</param>
    /// <param name="roughness">Roughness [range 0.001..0.5].</param>
    /// <param name="metal">Metal [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGlassRelief(int? bumpMap, int? property, double? softness, double? height, double? displacement, int? @using, double? lightIntensity, Model.Color4 lightColor, int? lightType, double? lightHeight, Model.Vector2 lightPosition, double? lightDirection, double? ambient, double? diffuse, double? specular, double? roughness, double? metal) =>
        CreateGlassRelief(new CreateGlassReliefOptions { BumpMap = bumpMap, Property = property, Softness = softness, Height = height, Displacement = displacement, Using = @using, LightIntensity = lightIntensity, LightColor = lightColor, LightType = lightType, LightHeight = lightHeight, LightPosition = lightPosition, LightDirection = lightDirection, Ambient = ambient, Diffuse = diffuse, Specular = specular, Roughness = roughness, Metal = metal });

    /// <summary>
    /// Create a configured `Glass Relief` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Glass Relief` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGlassRelief(CreateGlassReliefOptions options) => Api.CreateGlassRelief(new Model.CreateGlassReliefRequest(ambient: options.Ambient, bumpMap: options.BumpMap, diffuse: options.Diffuse, displacement: options.Displacement, height: options.Height, lightColor: options.LightColor, lightDirection: options.LightDirection, lightHeight: options.LightHeight, lightIntensity: options.LightIntensity, lightPosition: options.LightPosition, lightType: options.LightType, metal: options.Metal, property: options.Property, roughness: options.Roughness, softness: options.Softness, specular: options.Specular, varUsing: options.Using));

    /// <summary>
    /// Create a configured `Glow` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="based">Glow Based On (0: Alpha Channel, 1: Color Channels).</param>
    /// <param name="threshold">Glow Threshold [range 0..100].</param>
    /// <param name="radius">Glow Radius [range 0..1000].</param>
    /// <param name="intensity">Glow Intensity [range 0..255].</param>
    /// <param name="operation">Composite Original (0: On Top, 1: Behind, 2: None).</param>
    /// <param name="glowOperation">Glow Operation (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Color Dodge, 8: Color Burn, 9: Darken, 10: Lighten, 11: Difference, 12: Exclusion, 13: Hue, 14: Saturation, 15: Color, 16: Luminosity).</param>
    /// <param name="colors">Glow Colors (0: Original Colors, 1: A &amp; B Colors, 2: Arbitrary Map).</param>
    /// <param name="colorLooping">Color Looping (0: Sawtooth A&gt;B, 1: Sawtooth B&gt;A, 2: Triangle A&gt;B&gt;A, 3: Triangle B&gt;A&gt;B).</param>
    /// <param name="colorLoops">Color Loops [range 1..127].</param>
    /// <param name="colorPhase">Color Phase.</param>
    /// <param name="abMidpoint">A &amp; B Midpoint [range 0..100].</param>
    /// <param name="colorA">Color A.</param>
    /// <param name="colorB">Color B.</param>
    /// <param name="glowDimensions">Glow Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGlow(int? based, double? threshold, double? radius, double? intensity, int? operation, int? glowOperation, int? colors, int? colorLooping, double? colorLoops, double? colorPhase, double? abMidpoint, Model.Color4 colorA, Model.Color4 colorB, int? glowDimensions) =>
        CreateGlow(new CreateGlowOptions { Based = based, Threshold = threshold, Radius = radius, Intensity = intensity, Operation = operation, GlowOperation = glowOperation, Colors = colors, ColorLooping = colorLooping, ColorLoops = colorLoops, ColorPhase = colorPhase, AbMidpoint = abMidpoint, ColorA = colorA, ColorB = colorB, GlowDimensions = glowDimensions });

    /// <summary>
    /// Create a configured `Glow` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Glow` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGlow(CreateGlowOptions options) => Api.CreateGlow(new Model.CreateGlowRequest(abMidpoint: options.AbMidpoint, based: options.Based, colorA: options.ColorA, colorB: options.ColorB, colorLooping: options.ColorLooping, colorLoops: options.ColorLoops, colorPhase: options.ColorPhase, colors: options.Colors, glowDimensions: options.GlowDimensions, glowOperation: options.GlowOperation, intensity: options.Intensity, operation: options.Operation, radius: options.Radius, threshold: options.Threshold));

    /// <summary>
    /// Create a configured `Hexagonal Tiles` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="render">Render (0: Normal, 1: Mirrored, 2: Rotated).</param>
    /// <param name="radius">Radius [range 1..4000].</param>
    /// <param name="center">Center.</param>
    /// <param name="lockCenterTile">Lock Center Tile.</param>
    /// <param name="rotate">Rotate.</param>
    /// <param name="smearing">Smearing [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateHexagonalTiles(int? render, double? radius, Model.Vector2 center, bool? lockCenterTile, double? rotate, double? smearing) =>
        CreateHexagonalTiles(new CreateHexagonalTilesOptions { Render = render, Radius = radius, Center = center, LockCenterTile = lockCenterTile, Rotate = rotate, Smearing = smearing });

    /// <summary>
    /// Create a configured `Hexagonal Tiles` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Hexagonal Tiles` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateHexagonalTiles(CreateHexagonalTilesOptions options) => Api.CreateHexagonalTiles(new Model.CreateHexagonalTilesRequest(center: options.Center, lockCenterTile: options.LockCenterTile, radius: options.Radius, render: options.Render, rotate: options.Rotate, smearing: options.Smearing));

    /// <summary>
    /// Create a configured `Kaleidoscope` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="center">Center.</param>
    /// <param name="size">Size [range 1..1000].</param>
    /// <param name="mirroring">Mirroring (0: Flower, 1: Starlish, 2: Unfold, 3: Wheel, 4: Triangles).</param>
    /// <param name="rotation">Rotation.</param>
    /// <param name="floatingCenter">Floating Center.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateKaleidoscope(Model.Vector2 center, double? size, int? mirroring, double? rotation, bool? floatingCenter) =>
        CreateKaleidoscope(new CreateKaleidoscopeOptions { Center = center, Size = size, Mirroring = mirroring, Rotation = rotation, FloatingCenter = floatingCenter });

    /// <summary>
    /// Create a configured `Kaleidoscope` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Kaleidoscope` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateKaleidoscope(CreateKaleidoscopeOptions options) => Api.CreateKaleidoscope(new Model.CreateKaleidoscopeRequest(center: options.Center, floatingCenter: options.FloatingCenter, mirroring: options.Mirroring, rotation: options.Rotation, size: options.Size));

    /// <summary>
    /// Create a configured `Mosaic` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="horizontal">Horizontal Blocks [range 1..4000].</param>
    /// <param name="vertical">Vertical Blocks [range 1..4000].</param>
    /// <param name="sharpColors">Sharp Colors.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMosaic(double? horizontal, double? vertical, bool? sharpColors) =>
        CreateMosaic(new CreateMosaicOptions { Horizontal = horizontal, Vertical = vertical, SharpColors = sharpColors });

    /// <summary>
    /// Create a configured `Mosaic` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Mosaic` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMosaic(CreateMosaicOptions options) => Api.CreateMosaic(new Model.CreateMosaicRequest(horizontal: options.Horizontal, sharpColors: options.SharpColors, vertical: options.Vertical));

    /// <summary>
    /// Create a configured `Motion Tile` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="tileCenter">Tile Center.</param>
    /// <param name="tileWidth">Tile Width [range 1..1000].</param>
    /// <param name="tileHeight">Tile Height [range 1..1000].</param>
    /// <param name="outputWidth">Output Width [range 1..1000].</param>
    /// <param name="outputHeight">Output Height [range 1..1000].</param>
    /// <param name="mirrorEdges">Mirror Edges.</param>
    /// <param name="phase">Phase.</param>
    /// <param name="horizontalPhaseShift">Horizontal Phase Shift.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMotionTile(Model.Vector2 tileCenter, double? tileWidth, double? tileHeight, double? outputWidth, double? outputHeight, bool? mirrorEdges, double? phase, bool? horizontalPhaseShift) =>
        CreateMotionTile(new CreateMotionTileOptions { TileCenter = tileCenter, TileWidth = tileWidth, TileHeight = tileHeight, OutputWidth = outputWidth, OutputHeight = outputHeight, MirrorEdges = mirrorEdges, Phase = phase, HorizontalPhaseShift = horizontalPhaseShift });

    /// <summary>
    /// Create a configured `Motion Tile` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Motion Tile` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateMotionTile(CreateMotionTileOptions options) => Api.CreateMotionTile(new Model.CreateMotionTileRequest(horizontalPhaseShift: options.HorizontalPhaseShift, mirrorEdges: options.MirrorEdges, outputHeight: options.OutputHeight, outputWidth: options.OutputWidth, phase: options.Phase, tileCenter: options.TileCenter, tileHeight: options.TileHeight, tileWidth: options.TileWidth));

    /// <summary>
    /// Create a configured `Palette Map` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="flowLayer">Flow Layer.</param>
    /// <param name="property">Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Hue, 7: Saturation).</param>
    /// <param name="smoothness">Smoothness [range 0..200].</param>
    /// <param name="sampleA">Sample A.</param>
    /// <param name="sampleB">Sample B.</param>
    /// <param name="phase">Phase.</param>
    /// <param name="colorLoop">Color Loop (0: 1x, 1: 2x, 2: 3x, 3: 4x).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePaletteMap(int? flowLayer, int? property, double? smoothness, Model.Vector2 sampleA, Model.Vector2 sampleB, double? phase, int? colorLoop) =>
        CreatePaletteMap(new CreatePaletteMapOptions { FlowLayer = flowLayer, Property = property, Smoothness = smoothness, SampleA = sampleA, SampleB = sampleB, Phase = phase, ColorLoop = colorLoop });

    /// <summary>
    /// Create a configured `Palette Map` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Palette Map` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePaletteMap(CreatePaletteMapOptions options) => Api.CreatePaletteMap(new Model.CreatePaletteMapRequest(colorLoop: options.ColorLoop, flowLayer: options.FlowLayer, phase: options.Phase, property: options.Property, sampleA: options.SampleA, sampleB: options.SampleB, smoothness: options.Smoothness));

    /// <summary>
    /// Create a configured `Plastic Shading` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="bumpLayer">Bump Layer.</param>
    /// <param name="property">Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness).</param>
    /// <param name="softness">Softness [range 0..200].</param>
    /// <param name="height">Height [range -100..100].</param>
    /// <param name="cutMin">Cut Min [range 0..100].</param>
    /// <param name="cutMax">Cut Max [range 0..100].</param>
    /// <param name="using">Using (0: Effect Light, 1: AE Lights).</param>
    /// <param name="lightIntensity">Light Intensity [range 0..400].</param>
    /// <param name="lightColor">Light Color.</param>
    /// <param name="lightType">Light Type (0: Distant Light, 1: Point Light).</param>
    /// <param name="lightHeight">Light Height [range -100..100].</param>
    /// <param name="lightPosition">Light Position.</param>
    /// <param name="lightDirection">Light Direction.</param>
    /// <param name="ambientLightColor">Ambient Light Color.</param>
    /// <param name="ambient">Ambient [range 0..200].</param>
    /// <param name="diffuse">Diffuse [range 0..200].</param>
    /// <param name="dust">Dust [range 0..100].</param>
    /// <param name="specular">Specular [range 0..200].</param>
    /// <param name="roughness">Roughness [range 0.001..0.5].</param>
    /// <param name="metal">Metal [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePlasticShading(int? bumpLayer, int? property, double? softness, double? height, double? cutMin, double? cutMax, int? @using, double? lightIntensity, Model.Color4 lightColor, int? lightType, double? lightHeight, Model.Vector2 lightPosition, double? lightDirection, Model.Color4 ambientLightColor, double? ambient, double? diffuse, double? dust, double? specular, double? roughness, double? metal) =>
        CreatePlasticShading(new CreatePlasticShadingOptions { BumpLayer = bumpLayer, Property = property, Softness = softness, Height = height, CutMin = cutMin, CutMax = cutMax, Using = @using, LightIntensity = lightIntensity, LightColor = lightColor, LightType = lightType, LightHeight = lightHeight, LightPosition = lightPosition, LightDirection = lightDirection, AmbientLightColor = ambientLightColor, Ambient = ambient, Diffuse = diffuse, Dust = dust, Specular = specular, Roughness = roughness, Metal = metal });

    /// <summary>
    /// Create a configured `Plastic Shading` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Plastic Shading` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePlasticShading(CreatePlasticShadingOptions options) => Api.CreatePlasticShading(new Model.CreatePlasticShadingRequest(ambient: options.Ambient, ambientLightColor: options.AmbientLightColor, bumpLayer: options.BumpLayer, cutMax: options.CutMax, cutMin: options.CutMin, diffuse: options.Diffuse, dust: options.Dust, height: options.Height, lightColor: options.LightColor, lightDirection: options.LightDirection, lightHeight: options.LightHeight, lightIntensity: options.LightIntensity, lightPosition: options.LightPosition, lightType: options.LightType, metal: options.Metal, property: options.Property, roughness: options.Roughness, softness: options.Softness, specular: options.Specular, varUsing: options.Using));

    /// <summary>
    /// Create a configured `Posterize` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="level">Level [range 2..255].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePosterize(double? level) =>
        CreatePosterize(new CreatePosterizeOptions { Level = level });

    /// <summary>
    /// Create a configured `Posterize` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Posterize` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePosterize(CreatePosterizeOptions options) => Api.CreatePosterize(new Model.CreatePosterizeRequest(level: options.Level));

    /// <summary>
    /// Create a configured `RGB Threshold` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="redThreshold">Red Threshold [range 0..255].</param>
    /// <param name="greenThreshold">Green Threshold [range 0..255].</param>
    /// <param name="blueThreshold">Blue Threshold [range 0..255].</param>
    /// <param name="invertRed">Invert Red Channel.</param>
    /// <param name="invertGreen">Invert Green Channel.</param>
    /// <param name="invertBlue">Invert Blue Channel.</param>
    /// <param name="blend">Blend w. Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRGBThreshold(double? redThreshold, double? greenThreshold, double? blueThreshold, bool? invertRed, bool? invertGreen, bool? invertBlue, double? blend) =>
        CreateRGBThreshold(new CreateRGBThresholdOptions { RedThreshold = redThreshold, GreenThreshold = greenThreshold, BlueThreshold = blueThreshold, InvertRed = invertRed, InvertGreen = invertGreen, InvertBlue = invertBlue, Blend = blend });

    /// <summary>
    /// Create a configured `RGB Threshold` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `RGB Threshold` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRGBThreshold(CreateRGBThresholdOptions options) => Api.CreateRGBThreshold(new Model.CreateRGBThresholdRequest(blend: options.Blend, blueThreshold: options.BlueThreshold, greenThreshold: options.GreenThreshold, invertBlue: options.InvertBlue, invertGreen: options.InvertGreen, invertRed: options.InvertRed, redThreshold: options.RedThreshold));

    /// <summary>
    /// Create a configured `Roughen Edges` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="edgeType">Edge Type (0: Roughen, 1: Roughen Color, 2: Cut, 3: Spiky, 4: Rusty, 5: Rusty Color, 6: Photocopy, 7: Photocopy Color).</param>
    /// <param name="edgeColor">Edge Color.</param>
    /// <param name="border">Border [range 0..500].</param>
    /// <param name="edgeSharpness">Edge Sharpness [range 0..10].</param>
    /// <param name="fractalInfluence">Fractal Influence [range 0..1].</param>
    /// <param name="scale">Scale [range 10..1000].</param>
    /// <param name="stretch">Stretch Width or Height [range -10..10].</param>
    /// <param name="offset">Offset (Turbulence).</param>
    /// <param name="complexity">Complexity [range 1..10].</param>
    /// <param name="evolution">Evolution.</param>
    /// <param name="evolutionOptionsCycleEvolution">Cycle Evolution.</param>
    /// <param name="evolutionOptionsCycle">Cycle (in Revolutions) [range 1..1000].</param>
    /// <param name="evolutionOptionsRandomSeed">Random Seed [range 0..10000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRoughenEdges(int? edgeType, Model.Color4 edgeColor, double? border, double? edgeSharpness, double? fractalInfluence, double? scale, double? stretch, Model.Vector2 offset, double? complexity, double? evolution, bool? evolutionOptionsCycleEvolution, double? evolutionOptionsCycle, double? evolutionOptionsRandomSeed) =>
        CreateRoughenEdges(new CreateRoughenEdgesOptions { EdgeType = edgeType, EdgeColor = edgeColor, Border = border, EdgeSharpness = edgeSharpness, FractalInfluence = fractalInfluence, Scale = scale, Stretch = stretch, Offset = offset, Complexity = complexity, Evolution = evolution, EvolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution, EvolutionOptionsCycle = evolutionOptionsCycle, EvolutionOptionsRandomSeed = evolutionOptionsRandomSeed });

    /// <summary>
    /// Create a configured `Roughen Edges` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Roughen Edges` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateRoughenEdges(CreateRoughenEdgesOptions options) => Api.CreateRoughenEdges(new Model.CreateRoughenEdgesRequest(border: options.Border, complexity: options.Complexity, edgeColor: options.EdgeColor, edgeSharpness: options.EdgeSharpness, edgeType: options.EdgeType, evolution: options.Evolution, evolutionOptionsCycle: options.EvolutionOptionsCycle, evolutionOptionsCycleEvolution: options.EvolutionOptionsCycleEvolution, evolutionOptionsRandomSeed: options.EvolutionOptionsRandomSeed, fractalInfluence: options.FractalInfluence, offset: options.Offset, scale: options.Scale, stretch: options.Stretch));

    /// <summary>
    /// Create a configured `Scatter` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="amount">Scatter Amount [range 0..1000].</param>
    /// <param name="grain">Grain (0: Both, 1: Horizontal, 2: Vertical).</param>
    /// <param name="randomizeEveryFrame">Scatter Randomness.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateScatter(double? amount, int? grain, bool? randomizeEveryFrame) =>
        CreateScatter(new CreateScatterOptions { Amount = amount, Grain = grain, RandomizeEveryFrame = randomizeEveryFrame });

    /// <summary>
    /// Create a configured `Scatter` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Scatter` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateScatter(CreateScatterOptions options) => Api.CreateScatter(new Model.CreateScatterRequest(amount: options.Amount, grain: options.Grain, randomizeEveryFrame: options.RandomizeEveryFrame));

    /// <summary>
    /// Create a configured `Strobe Light` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="strobeColor">Strobe Color.</param>
    /// <param name="blendWithOriginal">Blend With Original [range 0..100].</param>
    /// <param name="strobeDuration">Strobe Duration (secs) [range 0..30].</param>
    /// <param name="strobePeriod">Strobe Period (secs) [range 0..30].</param>
    /// <param name="randomStrobeProbability">Random Strobe Probability [range 0..100].</param>
    /// <param name="strobe">Strobe (0: Operates On Color Only, 1: Makes Layer Transparent).</param>
    /// <param name="strobeOperator">Strobe Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: Screen, 6: Lighten, 7: Darken).</param>
    /// <param name="randomSeed">Random Seed [range 0..100000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateStrobeLight(Model.Color4 strobeColor, double? blendWithOriginal, double? strobeDuration, double? strobePeriod, double? randomStrobeProbability, int? strobe, int? strobeOperator, double? randomSeed) =>
        CreateStrobeLight(new CreateStrobeLightOptions { StrobeColor = strobeColor, BlendWithOriginal = blendWithOriginal, StrobeDuration = strobeDuration, StrobePeriod = strobePeriod, RandomStrobeProbability = randomStrobeProbability, Strobe = strobe, StrobeOperator = strobeOperator, RandomSeed = randomSeed });

    /// <summary>
    /// Create a configured `Strobe Light` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Strobe Light` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateStrobeLight(CreateStrobeLightOptions options) => Api.CreateStrobeLight(new Model.CreateStrobeLightRequest(blendWithOriginal: options.BlendWithOriginal, randomSeed: options.RandomSeed, randomStrobeProbability: options.RandomStrobeProbability, strobe: options.Strobe, strobeColor: options.StrobeColor, strobeDuration: options.StrobeDuration, strobeOperator: options.StrobeOperator, strobePeriod: options.StrobePeriod));

    /// <summary>
    /// Create a configured `Texturize` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="textureLayer">Texture Layer.</param>
    /// <param name="lightDirection">Light Direction.</param>
    /// <param name="textureContrast">Texture Contrast [range 0..2].</param>
    /// <param name="texturePlacement">Texture Placement (0: Tile Texture, 1: Center Texture, 2: Stretch Texture to Fit).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTexturize(int? textureLayer, double? lightDirection, double? textureContrast, int? texturePlacement) =>
        CreateTexturize(new CreateTexturizeOptions { TextureLayer = textureLayer, LightDirection = lightDirection, TextureContrast = textureContrast, TexturePlacement = texturePlacement });

    /// <summary>
    /// Create a configured `Texturize` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Texturize` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTexturize(CreateTexturizeOptions options) => Api.CreateTexturize(new Model.CreateTexturizeRequest(lightDirection: options.LightDirection, textureContrast: options.TextureContrast, textureLayer: options.TextureLayer, texturePlacement: options.TexturePlacement));

    /// <summary>
    /// Create a configured `Threshold` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="level">Level [range 0..255].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateThreshold(double? level) =>
        CreateThreshold(new CreateThresholdOptions { Level = level });

    /// <summary>
    /// Create a configured `Threshold` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Threshold` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateThreshold(CreateThresholdOptions options) => Api.CreateThreshold(new Model.CreateThresholdRequest(level: options.Level));

    /// <summary>
    /// Create a configured `Vignette` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="amount">Amount [range -100..100].</param>
    /// <param name="angleOfView">Angle of View [range 0..179].</param>
    /// <param name="center">Center.</param>
    /// <param name="pinHighlights">Pin Highlights [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVignette(double? amount, double? angleOfView, Model.Vector2 center, double? pinHighlights) =>
        CreateVignette(new CreateVignetteOptions { Amount = amount, AngleOfView = angleOfView, Center = center, PinHighlights = pinHighlights });

    /// <summary>
    /// Create a configured `Vignette` Stylize effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Vignette` Stylize effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateVignette(CreateVignetteOptions options) => Api.CreateVignette(new Model.CreateVignetteRequest(amount: options.Amount, angleOfView: options.AngleOfView, center: options.Center, pinHighlights: options.PinHighlights));
}
