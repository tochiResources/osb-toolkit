package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.GenerateEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Create4ColorGradientRequest;
import moe.tochi.osbtk.model.CreateAdvancedLightningRequest;
import moe.tochi.osbtk.model.CreateAudioSpectrumRequest;
import moe.tochi.osbtk.model.CreateAudioWaveformRequest;
import moe.tochi.osbtk.model.CreateBeamRequest;
import moe.tochi.osbtk.model.CreateCellPatternRequest;
import moe.tochi.osbtk.model.CreateCheckerboardRequest;
import moe.tochi.osbtk.model.CreateCircleRequest;
import moe.tochi.osbtk.model.CreateEllipseRequest;
import moe.tochi.osbtk.model.CreateEyedropperFillRequest;
import moe.tochi.osbtk.model.CreateFillRequest;
import moe.tochi.osbtk.model.CreateFractalRequest;
import moe.tochi.osbtk.model.CreateGradientRampRequest;
import moe.tochi.osbtk.model.CreateGridRequest;
import moe.tochi.osbtk.model.CreateLensFlareRequest;
import moe.tochi.osbtk.model.CreateLightRaysRequest;
import moe.tochi.osbtk.model.CreateLightSweepRequest;
import moe.tochi.osbtk.model.CreatePaintBeadsRequest;
import moe.tochi.osbtk.model.CreatePaintBucketRequest;
import moe.tochi.osbtk.model.CreateRadialLightBurstRequest;
import moe.tochi.osbtk.model.CreateRadioWavesRequest;
import moe.tochi.osbtk.model.CreateScribbleRequest;
import moe.tochi.osbtk.model.CreateStrokeRequest;
import moe.tochi.osbtk.model.CreateVegasRequest;
import moe.tochi.osbtk.model.CreateWovenThreadsRequest;
import moe.tochi.osbtk.model.CreateWriteOnRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.Create4ColorGradientOptions;
import moe.tochi.osbtk.client.CreateAdvancedLightningOptions;
import moe.tochi.osbtk.client.CreateAudioSpectrumOptions;
import moe.tochi.osbtk.client.CreateAudioWaveformOptions;
import moe.tochi.osbtk.client.CreateBeamOptions;
import moe.tochi.osbtk.client.CreateCellPatternOptions;
import moe.tochi.osbtk.client.CreateCheckerboardOptions;
import moe.tochi.osbtk.client.CreateCircleOptions;
import moe.tochi.osbtk.client.CreateEllipseOptions;
import moe.tochi.osbtk.client.CreateEyedropperFillOptions;
import moe.tochi.osbtk.client.CreateFillOptions;
import moe.tochi.osbtk.client.CreateFractalOptions;
import moe.tochi.osbtk.client.CreateGradientRampOptions;
import moe.tochi.osbtk.client.CreateGridOptions;
import moe.tochi.osbtk.client.CreateLensFlareOptions;
import moe.tochi.osbtk.client.CreateLightRaysOptions;
import moe.tochi.osbtk.client.CreateLightSweepOptions;
import moe.tochi.osbtk.client.CreatePaintBeadsOptions;
import moe.tochi.osbtk.client.CreatePaintBucketOptions;
import moe.tochi.osbtk.client.CreateRadialLightBurstOptions;
import moe.tochi.osbtk.client.CreateRadioWavesOptions;
import moe.tochi.osbtk.client.CreateScribbleOptions;
import moe.tochi.osbtk.client.CreateStrokeOptions;
import moe.tochi.osbtk.client.CreateVegasOptions;
import moe.tochi.osbtk.client.CreateWovenThreadsOptions;
import moe.tochi.osbtk.client.CreateWriteOnOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `GenerateEffects` base client.
 */
public abstract class GenerateEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `4-Color Gradient` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param positionsColorsPoint1 Point 1.
     * @param positionsColorsColor1 Color 1.
     * @param positionsColorsPoint2 Point 2.
     * @param positionsColorsColor2 Color 2.
     * @param positionsColorsPoint3 Point 3.
     * @param positionsColorsColor3 Color 3.
     * @param positionsColorsPoint4 Point 4.
     * @param positionsColorsColor4 Color 4.
     * @param blend Blend [range 1..10000].
     * @param jitter Jitter [range 0..500].
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect create4ColorGradient(Vector2 positionsColorsPoint1, Color4 positionsColorsColor1, Vector2 positionsColorsPoint2, Color4 positionsColorsColor2, Vector2 positionsColorsPoint3, Color4 positionsColorsColor3, Vector2 positionsColorsPoint4, Color4 positionsColorsColor4, Double blend, Double jitter, Double opacity, Long blendingMode) throws ApiException {
        return create4ColorGradient(Create4ColorGradientOptions.builder().positionsColorsPoint1(positionsColorsPoint1).positionsColorsColor1(positionsColorsColor1).positionsColorsPoint2(positionsColorsPoint2).positionsColorsColor2(positionsColorsColor2).positionsColorsPoint3(positionsColorsPoint3).positionsColorsColor3(positionsColorsColor3).positionsColorsPoint4(positionsColorsPoint4).positionsColorsColor4(positionsColorsColor4).blend(blend).jitter(jitter).opacity(opacity).blendingMode(blendingMode).build());
    }

    /**
     * Create a configured `4-Color Gradient` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `4-Color Gradient` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect create4ColorGradient(Create4ColorGradientOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).create4ColorGradient(new Create4ColorGradientRequest()
            .blend(options.blend)
            .blendingMode(options.blendingMode)
            .jitter(options.jitter)
            .opacity(options.opacity)
            .positionsColorsColor1(options.positionsColorsColor1)
            .positionsColorsColor2(options.positionsColorsColor2)
            .positionsColorsColor3(options.positionsColorsColor3)
            .positionsColorsColor4(options.positionsColorsColor4)
            .positionsColorsPoint1(options.positionsColorsPoint1)
            .positionsColorsPoint2(options.positionsColorsPoint2)
            .positionsColorsPoint3(options.positionsColorsPoint3)
            .positionsColorsPoint4(options.positionsColorsPoint4));
    }

    /**
     * Create a configured `Advanced Lightning` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param lightningType Lightning Type (0: Direction, 1: Strike, 2: Breaking, 3: Bouncy, 4: Omni, 5: Anywhere, 6: Vertical, 7: Two-Way Strike).
     * @param origin Origin.
     * @param direction Direction.
     * @param conductivityState Conductivity State [range 0..100000].
     * @param coreSettingsCoreRadius Core Radius [range 0..100].
     * @param coreSettingsCoreOpacity Core Opacity [range 0..100].
     * @param coreSettingsCoreColor Core Color.
     * @param glowSettingsGlowRadius Glow Radius [range 0..1000].
     * @param glowSettingsGlowOpacity Glow Opacity [range 0..100].
     * @param glowSettingsGlowColor Glow Color.
     * @param turbulence Turbulence [range 0..10].
     * @param forking Forking [range 0..100].
     * @param decay Decay [range 0..1].
     * @param decayMainCore Decay Main Core.
     * @param alphaObstacle Alpha Obstacle [range -10..10].
     * @param compositeOnOriginal Composite On Original.
     * @param expertSettingsComplexity Complexity [range 1..12].
     * @param expertSettingsMinForkDistance Min Fork Distance [range 0..1000].
     * @param expertSettingsTerminationThreshold Termination Threshold [range 0..100].
     * @param expertSettingsMainCoreCollisionOnly Main Core Collision Only.
     * @param expertSettingsFractalType Fractal Type (0: Linear, 1: Semi-Linear, 2: Spline).
     * @param expertSettingsCoreDrain Core Drain [range 0..100].
     * @param expertSettingsForkStrength Fork Strength [range 0..100].
     * @param expertSettingsForkVariation Fork Variation [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAdvancedLightning(Long lightningType, Vector2 origin, Vector2 direction, Double conductivityState, Double coreSettingsCoreRadius, Double coreSettingsCoreOpacity, Color4 coreSettingsCoreColor, Double glowSettingsGlowRadius, Double glowSettingsGlowOpacity, Color4 glowSettingsGlowColor, Double turbulence, Double forking, Double decay, Boolean decayMainCore, Double alphaObstacle, Boolean compositeOnOriginal, Double expertSettingsComplexity, Double expertSettingsMinForkDistance, Double expertSettingsTerminationThreshold, Boolean expertSettingsMainCoreCollisionOnly, Long expertSettingsFractalType, Double expertSettingsCoreDrain, Double expertSettingsForkStrength, Double expertSettingsForkVariation) throws ApiException {
        return createAdvancedLightning(CreateAdvancedLightningOptions.builder().lightningType(lightningType).origin(origin).direction(direction).conductivityState(conductivityState).coreSettingsCoreRadius(coreSettingsCoreRadius).coreSettingsCoreOpacity(coreSettingsCoreOpacity).coreSettingsCoreColor(coreSettingsCoreColor).glowSettingsGlowRadius(glowSettingsGlowRadius).glowSettingsGlowOpacity(glowSettingsGlowOpacity).glowSettingsGlowColor(glowSettingsGlowColor).turbulence(turbulence).forking(forking).decay(decay).decayMainCore(decayMainCore).alphaObstacle(alphaObstacle).compositeOnOriginal(compositeOnOriginal).expertSettingsComplexity(expertSettingsComplexity).expertSettingsMinForkDistance(expertSettingsMinForkDistance).expertSettingsTerminationThreshold(expertSettingsTerminationThreshold).expertSettingsMainCoreCollisionOnly(expertSettingsMainCoreCollisionOnly).expertSettingsFractalType(expertSettingsFractalType).expertSettingsCoreDrain(expertSettingsCoreDrain).expertSettingsForkStrength(expertSettingsForkStrength).expertSettingsForkVariation(expertSettingsForkVariation).build());
    }

    /**
     * Create a configured `Advanced Lightning` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Advanced Lightning` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAdvancedLightning(CreateAdvancedLightningOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createAdvancedLightning(new CreateAdvancedLightningRequest()
            .alphaObstacle(options.alphaObstacle)
            .compositeOnOriginal(options.compositeOnOriginal)
            .conductivityState(options.conductivityState)
            .coreSettingsCoreColor(options.coreSettingsCoreColor)
            .coreSettingsCoreOpacity(options.coreSettingsCoreOpacity)
            .coreSettingsCoreRadius(options.coreSettingsCoreRadius)
            .decay(options.decay)
            .decayMainCore(options.decayMainCore)
            .direction(options.direction)
            .expertSettingsComplexity(options.expertSettingsComplexity)
            .expertSettingsCoreDrain(options.expertSettingsCoreDrain)
            .expertSettingsForkStrength(options.expertSettingsForkStrength)
            .expertSettingsForkVariation(options.expertSettingsForkVariation)
            .expertSettingsFractalType(options.expertSettingsFractalType)
            .expertSettingsMainCoreCollisionOnly(options.expertSettingsMainCoreCollisionOnly)
            .expertSettingsMinForkDistance(options.expertSettingsMinForkDistance)
            .expertSettingsTerminationThreshold(options.expertSettingsTerminationThreshold)
            .forking(options.forking)
            .glowSettingsGlowColor(options.glowSettingsGlowColor)
            .glowSettingsGlowOpacity(options.glowSettingsGlowOpacity)
            .glowSettingsGlowRadius(options.glowSettingsGlowRadius)
            .lightningType(options.lightningType)
            .origin(options.origin)
            .turbulence(options.turbulence));
    }

    /**
     * Create a configured `Audio Spectrum` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param audioLayer Audio Layer.
     * @param startPoint Start Point.
     * @param endPoint End Point.
     * @param path Path.
     * @param usePolarPath Use Polar Path.
     * @param startFrequency Start Frequency [range 1..20000].
     * @param endFrequency End Frequency [range 1..20000].
     * @param frequencyBands Frequency bands [range 1..4096].
     * @param maximumHeight Maximum Height [range 0..10000].
     * @param audioDuration Audio Duration (milliseconds) [range 1..30000].
     * @param audioOffset Audio Offset (milliseconds) [range -30000..30000].
     * @param thickness Thickness [range 0..1000].
     * @param softness Softness [range 0..100].
     * @param insideColor Inside Color.
     * @param outsideColor Outside Color.
     * @param blendOverlappingColors Blend Overlapping Colors.
     * @param hueInterpolation Hue Interpolation.
     * @param dynamicHuePhase Dynamic Hue Phase.
     * @param colorSymmetry Color Symmetry.
     * @param displayOptions Display Options (0: Digital, 1: Analog lines, 2: Analog dots).
     * @param sideOptions Side Options (0: Side A, 1: Side B, 2: Side A & B).
     * @param durationAveraging Duration Averaging.
     * @param compositeOnOriginal Composite On Original.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAudioSpectrum(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double startFrequency, Double endFrequency, Double frequencyBands, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean blendOverlappingColors, Double hueInterpolation, Boolean dynamicHuePhase, Boolean colorSymmetry, Long displayOptions, Long sideOptions, Boolean durationAveraging, Boolean compositeOnOriginal) throws ApiException {
        return createAudioSpectrum(CreateAudioSpectrumOptions.builder().audioLayer(audioLayer).startPoint(startPoint).endPoint(endPoint).path(path).usePolarPath(usePolarPath).startFrequency(startFrequency).endFrequency(endFrequency).frequencyBands(frequencyBands).maximumHeight(maximumHeight).audioDuration(audioDuration).audioOffset(audioOffset).thickness(thickness).softness(softness).insideColor(insideColor).outsideColor(outsideColor).blendOverlappingColors(blendOverlappingColors).hueInterpolation(hueInterpolation).dynamicHuePhase(dynamicHuePhase).colorSymmetry(colorSymmetry).displayOptions(displayOptions).sideOptions(sideOptions).durationAveraging(durationAveraging).compositeOnOriginal(compositeOnOriginal).build());
    }

    /**
     * Create a configured `Audio Spectrum` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Audio Spectrum` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAudioSpectrum(CreateAudioSpectrumOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createAudioSpectrum(new CreateAudioSpectrumRequest()
            .audioDuration(options.audioDuration)
            .audioLayer(options.audioLayer)
            .audioOffset(options.audioOffset)
            .blendOverlappingColors(options.blendOverlappingColors)
            .colorSymmetry(options.colorSymmetry)
            .compositeOnOriginal(options.compositeOnOriginal)
            .displayOptions(options.displayOptions)
            .durationAveraging(options.durationAveraging)
            .dynamicHuePhase(options.dynamicHuePhase)
            .endFrequency(options.endFrequency)
            .endPoint(options.endPoint)
            .frequencyBands(options.frequencyBands)
            .hueInterpolation(options.hueInterpolation)
            .insideColor(options.insideColor)
            .maximumHeight(options.maximumHeight)
            .outsideColor(options.outsideColor)
            .path(options.path)
            .sideOptions(options.sideOptions)
            .softness(options.softness)
            .startFrequency(options.startFrequency)
            .startPoint(options.startPoint)
            .thickness(options.thickness)
            .usePolarPath(options.usePolarPath));
    }

    /**
     * Create a configured `Audio Waveform` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param audioLayer Audio Layer.
     * @param startPoint Start Point.
     * @param endPoint End Point.
     * @param path Path.
     * @param usePolarPath Use Polar Path.
     * @param displayedSamples Displayed Samples [range 2..4096].
     * @param maximumHeight Maximum Height [range 0..10000].
     * @param audioDuration Audio Duration (milliseconds) [range 1..30000].
     * @param audioOffset Audio Offset (milliseconds) [range -30000..30000].
     * @param thickness Thickness [range 0..1000].
     * @param softness Softness [range 0..100].
     * @param randomSeed Random Seed (Analog) [range 1..10000].
     * @param insideColor Inside Color.
     * @param outsideColor Outside Color.
     * @param waveformOptions Waveform Options (0: Mono, 1: Left, 2: Right).
     * @param displayOptions Display Options (0: Digital, 1: Analog lines, 2: Analog dots).
     * @param compositeOnOriginal Composite On Original.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAudioWaveform(Integer audioLayer, Vector2 startPoint, Vector2 endPoint, Double path, Boolean usePolarPath, Double displayedSamples, Double maximumHeight, Double audioDuration, Double audioOffset, Double thickness, Double softness, Double randomSeed, Color4 insideColor, Color4 outsideColor, Long waveformOptions, Long displayOptions, Boolean compositeOnOriginal) throws ApiException {
        return createAudioWaveform(CreateAudioWaveformOptions.builder().audioLayer(audioLayer).startPoint(startPoint).endPoint(endPoint).path(path).usePolarPath(usePolarPath).displayedSamples(displayedSamples).maximumHeight(maximumHeight).audioDuration(audioDuration).audioOffset(audioOffset).thickness(thickness).softness(softness).randomSeed(randomSeed).insideColor(insideColor).outsideColor(outsideColor).waveformOptions(waveformOptions).displayOptions(displayOptions).compositeOnOriginal(compositeOnOriginal).build());
    }

    /**
     * Create a configured `Audio Waveform` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Audio Waveform` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createAudioWaveform(CreateAudioWaveformOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createAudioWaveform(new CreateAudioWaveformRequest()
            .audioDuration(options.audioDuration)
            .audioLayer(options.audioLayer)
            .audioOffset(options.audioOffset)
            .compositeOnOriginal(options.compositeOnOriginal)
            .displayOptions(options.displayOptions)
            .displayedSamples(options.displayedSamples)
            .endPoint(options.endPoint)
            .insideColor(options.insideColor)
            .maximumHeight(options.maximumHeight)
            .outsideColor(options.outsideColor)
            .path(options.path)
            .randomSeed(options.randomSeed)
            .softness(options.softness)
            .startPoint(options.startPoint)
            .thickness(options.thickness)
            .usePolarPath(options.usePolarPath)
            .waveformOptions(options.waveformOptions));
    }

    /**
     * Create a configured `Beam` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param startPoint Starting Point.
     * @param endPoint Ending Point.
     * @param length Length [range 0..100].
     * @param time Time [range 0..100].
     * @param startThickness Starting Thickness [range 0..4000].
     * @param endThickness Ending Thickness [range 0..4000].
     * @param softness Softness [range 0..100].
     * @param insideColor Inside Color.
     * @param outsideColor Outside Color.
     * @param perspective3d 3D Perspective.
     * @param compositeOnOriginal Composite On Original.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBeam(Vector2 startPoint, Vector2 endPoint, Double length, Double time, Double startThickness, Double endThickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean perspective3d, Boolean compositeOnOriginal) throws ApiException {
        return createBeam(CreateBeamOptions.builder().startPoint(startPoint).endPoint(endPoint).length(length).time(time).startThickness(startThickness).endThickness(endThickness).softness(softness).insideColor(insideColor).outsideColor(outsideColor).perspective3d(perspective3d).compositeOnOriginal(compositeOnOriginal).build());
    }

    /**
     * Create a configured `Beam` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Beam` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBeam(CreateBeamOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createBeam(new CreateBeamRequest()
            .compositeOnOriginal(options.compositeOnOriginal)
            .endPoint(options.endPoint)
            .endThickness(options.endThickness)
            .insideColor(options.insideColor)
            .length(options.length)
            .outsideColor(options.outsideColor)
            .perspective3d(options.perspective3d)
            .softness(options.softness)
            .startPoint(options.startPoint)
            .startThickness(options.startThickness)
            .time(options.time));
    }

    /**
     * Create a configured `Cell Pattern` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param cellPattern Cell Pattern (0: Bubbles, 1: Crystals, 2: Plates, 3: Static Plates, 4: Crystallize, 5: Pillow, 6: Crystals HQ, 7: Plates HQ, 8: Static Plates HQ, 9: Crystallize HQ, 10: Mixed Crystals HQ, 11: Tubular).
     * @param invert Invert.
     * @param contrast Contrast [range 0..10000].
     * @param overflow Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back).
     * @param disperse Disperse [range 0..1.5].
     * @param size Size [range 2..4000].
     * @param offset Offset.
     * @param tilingOptionsEnableTiling Enable Tiling.
     * @param tilingOptionsCellsHorizontal Cells Horizontal [range 1..1000].
     * @param tilingOptionsCellsVertical Cells Vertical [range 1..1000].
     * @param evolution Evolution.
     * @param evolutionOptionsCycleEvolution Cycle Evolution.
     * @param evolutionOptionsCycle Cycle (in Revolutions) [range 1..1000].
     * @param evolutionOptionsRandomSeed Random Seed [range 0..100000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCellPattern(Long cellPattern, Boolean invert, Double contrast, Long overflow, Double disperse, Double size, Vector2 offset, Boolean tilingOptionsEnableTiling, Double tilingOptionsCellsHorizontal, Double tilingOptionsCellsVertical, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsRandomSeed) throws ApiException {
        return createCellPattern(CreateCellPatternOptions.builder().cellPattern(cellPattern).invert(invert).contrast(contrast).overflow(overflow).disperse(disperse).size(size).offset(offset).tilingOptionsEnableTiling(tilingOptionsEnableTiling).tilingOptionsCellsHorizontal(tilingOptionsCellsHorizontal).tilingOptionsCellsVertical(tilingOptionsCellsVertical).evolution(evolution).evolutionOptionsCycleEvolution(evolutionOptionsCycleEvolution).evolutionOptionsCycle(evolutionOptionsCycle).evolutionOptionsRandomSeed(evolutionOptionsRandomSeed).build());
    }

    /**
     * Create a configured `Cell Pattern` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cell Pattern` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCellPattern(CreateCellPatternOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createCellPattern(new CreateCellPatternRequest()
            .cellPattern(options.cellPattern)
            .contrast(options.contrast)
            .disperse(options.disperse)
            .evolution(options.evolution)
            .evolutionOptionsCycle(options.evolutionOptionsCycle)
            .evolutionOptionsCycleEvolution(options.evolutionOptionsCycleEvolution)
            .evolutionOptionsRandomSeed(options.evolutionOptionsRandomSeed)
            .invert(options.invert)
            .offset(options.offset)
            .overflow(options.overflow)
            .size(options.size)
            .tilingOptionsCellsHorizontal(options.tilingOptionsCellsHorizontal)
            .tilingOptionsCellsVertical(options.tilingOptionsCellsVertical)
            .tilingOptionsEnableTiling(options.tilingOptionsEnableTiling));
    }

    /**
     * Create a configured `Checkerboard` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param anchor Anchor.
     * @param sizeFrom Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).
     * @param corner Corner.
     * @param width Width [range 1..4000].
     * @param height Height [range 1..4000].
     * @param featherFeatherWidth Width [range 0..1000].
     * @param featherFeatherHeight Height [range 0..1000].
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCheckerboard(Vector2 anchor, Long sizeFrom, Vector2 corner, Double width, Double height, Double featherFeatherWidth, Double featherFeatherHeight, Color4 color, Double opacity, Long blendingMode) throws ApiException {
        return createCheckerboard(CreateCheckerboardOptions.builder().anchor(anchor).sizeFrom(sizeFrom).corner(corner).width(width).height(height).featherFeatherWidth(featherFeatherWidth).featherFeatherHeight(featherFeatherHeight).color(color).opacity(opacity).blendingMode(blendingMode).build());
    }

    /**
     * Create a configured `Checkerboard` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Checkerboard` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCheckerboard(CreateCheckerboardOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createCheckerboard(new CreateCheckerboardRequest()
            .anchor(options.anchor)
            .blendingMode(options.blendingMode)
            .color(options.color)
            .corner(options.corner)
            .featherFeatherHeight(options.featherFeatherHeight)
            .featherFeatherWidth(options.featherFeatherWidth)
            .height(options.height)
            .opacity(options.opacity)
            .sizeFrom(options.sizeFrom)
            .width(options.width));
    }

    /**
     * Create a configured `Circle` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param radius Radius [range 0..4000].
     * @param edge Edge (0: None, 1: Edge Radius, 2: Thickness, 3: Thickness * Radius, 4: Thickness & Feather * Radius).
     * @param edgeRadius Edge Radius [range 0..4000].
     * @param thickness Thickness [range 0..4000].
     * @param featherFeather Feather Outer Edge [range 0..1000].
     * @param featherFeatherInner Feather Inner Edge [range 0..1000].
     * @param invert Invert Circle.
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCircle(Vector2 center, Double radius, Long edge, Double edgeRadius, Double thickness, Double featherFeather, Double featherFeatherInner, Boolean invert, Color4 color, Double opacity, Long blendingMode) throws ApiException {
        return createCircle(CreateCircleOptions.builder().center(center).radius(radius).edge(edge).edgeRadius(edgeRadius).thickness(thickness).featherFeather(featherFeather).featherFeatherInner(featherFeatherInner).invert(invert).color(color).opacity(opacity).blendingMode(blendingMode).build());
    }

    /**
     * Create a configured `Circle` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Circle` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCircle(CreateCircleOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createCircle(new CreateCircleRequest()
            .blendingMode(options.blendingMode)
            .center(options.center)
            .color(options.color)
            .edge(options.edge)
            .edgeRadius(options.edgeRadius)
            .featherFeather(options.featherFeather)
            .featherFeatherInner(options.featherFeatherInner)
            .invert(options.invert)
            .opacity(options.opacity)
            .radius(options.radius)
            .thickness(options.thickness));
    }

    /**
     * Create a configured `Ellipse` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param width Width [range 0..30000].
     * @param height Height [range 0..30000].
     * @param thickness Thickness [range 0..3000].
     * @param softness Softness [range 0..100].
     * @param insideColor Inside Color.
     * @param outsideColor Outside Color.
     * @param compositeOnOriginal Composite On Original.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEllipse(Vector2 center, Double width, Double height, Double thickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean compositeOnOriginal) throws ApiException {
        return createEllipse(CreateEllipseOptions.builder().center(center).width(width).height(height).thickness(thickness).softness(softness).insideColor(insideColor).outsideColor(outsideColor).compositeOnOriginal(compositeOnOriginal).build());
    }

    /**
     * Create a configured `Ellipse` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Ellipse` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEllipse(CreateEllipseOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createEllipse(new CreateEllipseRequest()
            .center(options.center)
            .compositeOnOriginal(options.compositeOnOriginal)
            .height(options.height)
            .insideColor(options.insideColor)
            .outsideColor(options.outsideColor)
            .softness(options.softness)
            .thickness(options.thickness)
            .width(options.width));
    }

    /**
     * Create a configured `Eyedropper Fill` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param samplePoint Sample Point.
     * @param sampleRadius Sample Radius [range 0..1000].
     * @param averagePixelColors Average Pixel Colors (0: Skip Empty, 1: All, 2: All Premultiplied, 3: Including Alpha).
     * @param maintainOriginalAlpha Maintain Original Alpha.
     * @param blendWithOriginal Blend With Original [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEyedropperFill(Vector2 samplePoint, Double sampleRadius, Long averagePixelColors, Boolean maintainOriginalAlpha, Double blendWithOriginal) throws ApiException {
        return createEyedropperFill(CreateEyedropperFillOptions.builder().samplePoint(samplePoint).sampleRadius(sampleRadius).averagePixelColors(averagePixelColors).maintainOriginalAlpha(maintainOriginalAlpha).blendWithOriginal(blendWithOriginal).build());
    }

    /**
     * Create a configured `Eyedropper Fill` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Eyedropper Fill` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createEyedropperFill(CreateEyedropperFillOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createEyedropperFill(new CreateEyedropperFillRequest()
            .averagePixelColors(options.averagePixelColors)
            .blendWithOriginal(options.blendWithOriginal)
            .maintainOriginalAlpha(options.maintainOriginalAlpha)
            .samplePoint(options.samplePoint)
            .sampleRadius(options.sampleRadius));
    }

    /**
     * Create a configured `Fill` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param fillMask Fill Mask.
     * @param allMasks All Masks.
     * @param color Color.
     * @param invert Invert.
     * @param horizontalFeather Horizontal Feather [range 0..5000].
     * @param verticalFeather Vertical Feather [range 0..5000].
     * @param opacity Opacity [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFill(Double fillMask, Boolean allMasks, Color4 color, Boolean invert, Double horizontalFeather, Double verticalFeather, Double opacity) throws ApiException {
        return createFill(CreateFillOptions.builder().fillMask(fillMask).allMasks(allMasks).color(color).invert(invert).horizontalFeather(horizontalFeather).verticalFeather(verticalFeather).opacity(opacity).build());
    }

    /**
     * Create a configured `Fill` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fill` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFill(CreateFillOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createFill(new CreateFillRequest()
            .allMasks(options.allMasks)
            .color(options.color)
            .fillMask(options.fillMask)
            .horizontalFeather(options.horizontalFeather)
            .invert(options.invert)
            .opacity(options.opacity)
            .verticalFeather(options.verticalFeather));
    }

    /**
     * Create a configured `Fractal` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param setChoice Set Choice (0: Mandelbrot, 1: Mandelbrot Inverse, 2: Mandelbrot Over Julia, 3: Mandelbrot Inverse Over Julia, 4: Julia, 5: Julia Inverse).
     * @param equation Equation (0: z = z^2 + c, 1: z = z^3 + c, 2: z = z^4 + c).
     * @param mandelbrotMandelbrotX X (Real) [range -2..2].
     * @param mandelbrotMandelbrotY Y (Imaginary) [range -2..2].
     * @param mandelbrotMandelbrotMagnification Magnification [range -5..30].
     * @param mandelbrotMandelbrotEscapeLimit Escape Limit [range 1..1000].
     * @param juliaJuliaX X (Real) [range -2..2].
     * @param juliaJuliaY Y (Imaginary) [range -2..2].
     * @param juliaJuliaMagnification Magnification [range -5..30].
     * @param juliaJuliaEscapeLimit Escape Limit [range 1..1000].
     * @param postInversionOffsetPostInversionX X Offset [range -2..2].
     * @param postInversionOffsetPostInversionY Y Offset [range -2..2].
     * @param fractalColorOverlay Overlay.
     * @param fractalColorTransparency Transparency.
     * @param fractalColorPalette Palette (0: Lightness Gradient, 1: Hue Wheel, 2: Black And White, 3: Solid Color).
     * @param fractalColorHue Hue.
     * @param fractalColorCycleSteps Cycle Steps [range 1..1000].
     * @param fractalColorCycleOffset Cycle Offset.
     * @param fractalColorEdgeHighlight Edge Highlight.
     * @param highQualitySettingsSamplingMethod Oversample Method (0: Edge Detect-Fast-May Miss Pixels, 1: Brute Force-Slow-Every Pixel).
     * @param highQualitySettingsSamplingFactor Oversample Factor [range 1..9].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFractal(Long setChoice, Long equation, Double mandelbrotMandelbrotX, Double mandelbrotMandelbrotY, Double mandelbrotMandelbrotMagnification, Double mandelbrotMandelbrotEscapeLimit, Double juliaJuliaX, Double juliaJuliaY, Double juliaJuliaMagnification, Double juliaJuliaEscapeLimit, Double postInversionOffsetPostInversionX, Double postInversionOffsetPostInversionY, Boolean fractalColorOverlay, Boolean fractalColorTransparency, Long fractalColorPalette, Double fractalColorHue, Double fractalColorCycleSteps, Double fractalColorCycleOffset, Boolean fractalColorEdgeHighlight, Long highQualitySettingsSamplingMethod, Double highQualitySettingsSamplingFactor) throws ApiException {
        return createFractal(CreateFractalOptions.builder().setChoice(setChoice).equation(equation).mandelbrotMandelbrotX(mandelbrotMandelbrotX).mandelbrotMandelbrotY(mandelbrotMandelbrotY).mandelbrotMandelbrotMagnification(mandelbrotMandelbrotMagnification).mandelbrotMandelbrotEscapeLimit(mandelbrotMandelbrotEscapeLimit).juliaJuliaX(juliaJuliaX).juliaJuliaY(juliaJuliaY).juliaJuliaMagnification(juliaJuliaMagnification).juliaJuliaEscapeLimit(juliaJuliaEscapeLimit).postInversionOffsetPostInversionX(postInversionOffsetPostInversionX).postInversionOffsetPostInversionY(postInversionOffsetPostInversionY).fractalColorOverlay(fractalColorOverlay).fractalColorTransparency(fractalColorTransparency).fractalColorPalette(fractalColorPalette).fractalColorHue(fractalColorHue).fractalColorCycleSteps(fractalColorCycleSteps).fractalColorCycleOffset(fractalColorCycleOffset).fractalColorEdgeHighlight(fractalColorEdgeHighlight).highQualitySettingsSamplingMethod(highQualitySettingsSamplingMethod).highQualitySettingsSamplingFactor(highQualitySettingsSamplingFactor).build());
    }

    /**
     * Create a configured `Fractal` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Fractal` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFractal(CreateFractalOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createFractal(new CreateFractalRequest()
            .equation(options.equation)
            .fractalColorCycleOffset(options.fractalColorCycleOffset)
            .fractalColorCycleSteps(options.fractalColorCycleSteps)
            .fractalColorEdgeHighlight(options.fractalColorEdgeHighlight)
            .fractalColorHue(options.fractalColorHue)
            .fractalColorOverlay(options.fractalColorOverlay)
            .fractalColorPalette(options.fractalColorPalette)
            .fractalColorTransparency(options.fractalColorTransparency)
            .highQualitySettingsSamplingFactor(options.highQualitySettingsSamplingFactor)
            .highQualitySettingsSamplingMethod(options.highQualitySettingsSamplingMethod)
            .juliaJuliaEscapeLimit(options.juliaJuliaEscapeLimit)
            .juliaJuliaMagnification(options.juliaJuliaMagnification)
            .juliaJuliaX(options.juliaJuliaX)
            .juliaJuliaY(options.juliaJuliaY)
            .mandelbrotMandelbrotEscapeLimit(options.mandelbrotMandelbrotEscapeLimit)
            .mandelbrotMandelbrotMagnification(options.mandelbrotMandelbrotMagnification)
            .mandelbrotMandelbrotX(options.mandelbrotMandelbrotX)
            .mandelbrotMandelbrotY(options.mandelbrotMandelbrotY)
            .postInversionOffsetPostInversionX(options.postInversionOffsetPostInversionX)
            .postInversionOffsetPostInversionY(options.postInversionOffsetPostInversionY)
            .setChoice(options.setChoice));
    }

    /**
     * Create a configured `Gradient Ramp` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param start Start of Ramp.
     * @param startColor Start Color.
     * @param end End of Ramp.
     * @param endColor End Color.
     * @param shape Ramp Shape (0: Linear Ramp, 1: Radial Ramp).
     * @param scatter Ramp Scatter [range 0..512].
     * @param blend Blend With Original [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGradientRamp(Vector2 start, Color4 startColor, Vector2 end, Color4 endColor, Long shape, Double scatter, Double blend) throws ApiException {
        return createGradientRamp(CreateGradientRampOptions.builder().start(start).startColor(startColor).end(end).endColor(endColor).shape(shape).scatter(scatter).blend(blend).build());
    }

    /**
     * Create a configured `Gradient Ramp` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gradient Ramp` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGradientRamp(CreateGradientRampOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createGradientRamp(new CreateGradientRampRequest()
            .blend(options.blend)
            .end(options.end)
            .endColor(options.endColor)
            .scatter(options.scatter)
            .shape(options.shape)
            .start(options.start)
            .startColor(options.startColor));
    }

    /**
     * Create a configured `Grid` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param anchor Anchor.
     * @param sizeFrom Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).
     * @param corner Corner.
     * @param width Width [range 1..4000].
     * @param height Height [range 1..4000].
     * @param border Border [range 0..2000].
     * @param featherFeatherWidth Width [range 0..1000].
     * @param featherFeatherHeight Height [range 0..1000].
     * @param invertGrid Invert Grid.
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGrid(Vector2 anchor, Long sizeFrom, Vector2 corner, Double width, Double height, Double border, Double featherFeatherWidth, Double featherFeatherHeight, Boolean invertGrid, Color4 color, Double opacity, Long blendingMode) throws ApiException {
        return createGrid(CreateGridOptions.builder().anchor(anchor).sizeFrom(sizeFrom).corner(corner).width(width).height(height).border(border).featherFeatherWidth(featherFeatherWidth).featherFeatherHeight(featherFeatherHeight).invertGrid(invertGrid).color(color).opacity(opacity).blendingMode(blendingMode).build());
    }

    /**
     * Create a configured `Grid` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Grid` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGrid(CreateGridOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createGrid(new CreateGridRequest()
            .anchor(options.anchor)
            .blendingMode(options.blendingMode)
            .border(options.border)
            .color(options.color)
            .corner(options.corner)
            .featherFeatherHeight(options.featherFeatherHeight)
            .featherFeatherWidth(options.featherFeatherWidth)
            .height(options.height)
            .invertGrid(options.invertGrid)
            .opacity(options.opacity)
            .sizeFrom(options.sizeFrom)
            .width(options.width));
    }

    /**
     * Create a configured `Lens Flare` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param flareCenter Flare Center.
     * @param flareBrightness Flare Brightness [range 0..300].
     * @param lensType Lens Type (0: 50-300mm Zoom, 1: 35mm Prime, 2: 105mm Prime).
     * @param blendWithOriginal Blend With Original [range 0..100].
     * @param spikeRotation Spike Rotation.
     * @param spikeLength Spike Length [range 0..400].
     * @param flareColor Flare Color.
     * @param spikeColor Spike Color.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLensFlare(Vector2 flareCenter, Double flareBrightness, Long lensType, Double blendWithOriginal, Double spikeRotation, Double spikeLength, Color4 flareColor, Color4 spikeColor) throws ApiException {
        return createLensFlare(CreateLensFlareOptions.builder().flareCenter(flareCenter).flareBrightness(flareBrightness).lensType(lensType).blendWithOriginal(blendWithOriginal).spikeRotation(spikeRotation).spikeLength(spikeLength).flareColor(flareColor).spikeColor(spikeColor).build());
    }

    /**
     * Create a configured `Lens Flare` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Lens Flare` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLensFlare(CreateLensFlareOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createLensFlare(new CreateLensFlareRequest()
            .blendWithOriginal(options.blendWithOriginal)
            .flareBrightness(options.flareBrightness)
            .flareCenter(options.flareCenter)
            .flareColor(options.flareColor)
            .lensType(options.lensType)
            .spikeColor(options.spikeColor)
            .spikeLength(options.spikeLength)
            .spikeRotation(options.spikeRotation));
    }

    /**
     * Create a configured `Light Rays` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param intensity Intensity [range 0..600].
     * @param center Center.
     * @param radius Radius [range 0..4000].
     * @param warpSoftness Warp Softness [range 0..400].
     * @param shape Shape (0: Round, 1: Square).
     * @param direction Direction (0: Away From Center, 1: Toward Center).
     * @param colorFromSource Color from Source.
     * @param allowBrightening Allow Brightening.
     * @param color Color.
     * @param transferMode Transfer Mode (0: Add, 1: Lighten, 2: Screen, 3: None).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLightRays(Double intensity, Vector2 center, Double radius, Double warpSoftness, Long shape, Long direction, Boolean colorFromSource, Boolean allowBrightening, Color4 color, Long transferMode) throws ApiException {
        return createLightRays(CreateLightRaysOptions.builder().intensity(intensity).center(center).radius(radius).warpSoftness(warpSoftness).shape(shape).direction(direction).colorFromSource(colorFromSource).allowBrightening(allowBrightening).color(color).transferMode(transferMode).build());
    }

    /**
     * Create a configured `Light Rays` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Light Rays` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLightRays(CreateLightRaysOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createLightRays(new CreateLightRaysRequest()
            .allowBrightening(options.allowBrightening)
            .center(options.center)
            .color(options.color)
            .colorFromSource(options.colorFromSource)
            .direction(options.direction)
            .intensity(options.intensity)
            .radius(options.radius)
            .shape(options.shape)
            .transferMode(options.transferMode)
            .warpSoftness(options.warpSoftness));
    }

    /**
     * Create a configured `Light Sweep` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param direction Direction.
     * @param shape Shape (0: Linear, 1: Smooth, 2: Sharp).
     * @param width Width [range 0..4000].
     * @param sweepIntensity Sweep Intensity [range 0..500].
     * @param edgeIntensity Edge Intensity [range 0..500].
     * @param edgeThickness Edge Thickness [range 0..100].
     * @param lightColor Light Color.
     * @param lightReceptionMode Light Reception (0: Add, 1: Composite, 2: Cutout).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLightSweep(Vector2 center, Double direction, Long shape, Double width, Double sweepIntensity, Double edgeIntensity, Double edgeThickness, Color4 lightColor, Long lightReceptionMode) throws ApiException {
        return createLightSweep(CreateLightSweepOptions.builder().center(center).direction(direction).shape(shape).width(width).sweepIntensity(sweepIntensity).edgeIntensity(edgeIntensity).edgeThickness(edgeThickness).lightColor(lightColor).lightReceptionMode(lightReceptionMode).build());
    }

    /**
     * Create a configured `Light Sweep` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Light Sweep` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLightSweep(CreateLightSweepOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createLightSweep(new CreateLightSweepRequest()
            .center(options.center)
            .direction(options.direction)
            .edgeIntensity(options.edgeIntensity)
            .edgeThickness(options.edgeThickness)
            .lightColor(options.lightColor)
            .lightReceptionMode(options.lightReceptionMode)
            .shape(options.shape)
            .sweepIntensity(options.sweepIntensity)
            .width(options.width));
    }

    /**
     * Create a configured `Paint Beads` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param brushPosition Brush Position.
     * @param strokeWidth Stroke Width [range 0..500].
     * @param density Density [range 0..32].
     * @param timeSpan Time Span (sec) [range 0..60].
     * @param reflection Reflection.
     * @param strength Strength [range 0..100].
     * @param style Style (0: Over Layer, 1: Glue Only).
     * @param wobbleWidth Wobble Width [range 0..1000].
     * @param wobbleHeight Wobble Height [range 0..1000].
     * @param wobbleSpeed Wobble Speed [range -100..100].
     * @param lightUsing Using (0: Effect Light, 1: AE Lights).
     * @param lightLightIntensity Light Intensity [range 0..1000].
     * @param lightLightColor Light Color.
     * @param lightLightType Light Type (0: Distant Light, 1: Point Light).
     * @param lightLightHeight Light Height [range -100..100].
     * @param lightLightPosition Light Position.
     * @param lightLightDirection Light Direction.
     * @param shadingAmbient Ambient [range 0..200].
     * @param shadingDiffuse Diffuse [range 0..200].
     * @param shadingSpecular Specular [range 0..200].
     * @param shadingRoughness Roughness [range 0.001..1].
     * @param shadingMetal Metal [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPaintBeads(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular, Double shadingRoughness, Double shadingMetal) throws ApiException {
        return createPaintBeads(CreatePaintBeadsOptions.builder().brushPosition(brushPosition).strokeWidth(strokeWidth).density(density).timeSpan(timeSpan).reflection(reflection).strength(strength).style(style).wobbleWidth(wobbleWidth).wobbleHeight(wobbleHeight).wobbleSpeed(wobbleSpeed).lightUsing(lightUsing).lightLightIntensity(lightLightIntensity).lightLightColor(lightLightColor).lightLightType(lightLightType).lightLightHeight(lightLightHeight).lightLightPosition(lightLightPosition).lightLightDirection(lightLightDirection).shadingAmbient(shadingAmbient).shadingDiffuse(shadingDiffuse).shadingSpecular(shadingSpecular).shadingRoughness(shadingRoughness).shadingMetal(shadingMetal).build());
    }

    /**
     * Create a configured `Paint Beads` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Paint Beads` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPaintBeads(CreatePaintBeadsOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createPaintBeads(new CreatePaintBeadsRequest()
            .brushPosition(options.brushPosition)
            .density(options.density)
            .lightLightColor(options.lightLightColor)
            .lightLightDirection(options.lightLightDirection)
            .lightLightHeight(options.lightLightHeight)
            .lightLightIntensity(options.lightLightIntensity)
            .lightLightPosition(options.lightLightPosition)
            .lightLightType(options.lightLightType)
            .lightUsing(options.lightUsing)
            .reflection(options.reflection)
            .shadingAmbient(options.shadingAmbient)
            .shadingDiffuse(options.shadingDiffuse)
            .shadingMetal(options.shadingMetal)
            .shadingRoughness(options.shadingRoughness)
            .shadingSpecular(options.shadingSpecular)
            .strength(options.strength)
            .strokeWidth(options.strokeWidth)
            .style(options.style)
            .timeSpan(options.timeSpan)
            .wobbleHeight(options.wobbleHeight)
            .wobbleSpeed(options.wobbleSpeed)
            .wobbleWidth(options.wobbleWidth));
    }

    /**
     * Create a configured `Paint Bucket` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param fillPoint Fill Point.
     * @param fillSelector Fill Selector (0: Color & Alpha, 1: Straight Color, 2: Transparency, 3: Opacity, 4: Alpha Channel).
     * @param tolerance Tolerance [range 0..255].
     * @param viewThreshold View Threshold.
     * @param stroke Stroke (0: Antialias, 1: Feather, 2: Spread, 3: Choke, 4: Stroke).
     * @param featherSoftness Feather Softness [range 0..100].
     * @param spreadRadius Spread Radius [range 0..100].
     * @param strokeWidth Stroke Width [range 0..100].
     * @param invertFill Invert Fill.
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param blendingMode Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Hue, 5: Saturation, 6: Color, 7: Luminosity, 8: Behind, 9: Fill Only).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPaintBucket(Vector2 fillPoint, Long fillSelector, Double tolerance, Boolean viewThreshold, Long stroke, Double featherSoftness, Double spreadRadius, Double strokeWidth, Boolean invertFill, Color4 color, Double opacity, Long blendingMode) throws ApiException {
        return createPaintBucket(CreatePaintBucketOptions.builder().fillPoint(fillPoint).fillSelector(fillSelector).tolerance(tolerance).viewThreshold(viewThreshold).stroke(stroke).featherSoftness(featherSoftness).spreadRadius(spreadRadius).strokeWidth(strokeWidth).invertFill(invertFill).color(color).opacity(opacity).blendingMode(blendingMode).build());
    }

    /**
     * Create a configured `Paint Bucket` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Paint Bucket` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPaintBucket(CreatePaintBucketOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createPaintBucket(new CreatePaintBucketRequest()
            .blendingMode(options.blendingMode)
            .color(options.color)
            .featherSoftness(options.featherSoftness)
            .fillPoint(options.fillPoint)
            .fillSelector(options.fillSelector)
            .invertFill(options.invertFill)
            .opacity(options.opacity)
            .spreadRadius(options.spreadRadius)
            .stroke(options.stroke)
            .strokeWidth(options.strokeWidth)
            .tolerance(options.tolerance)
            .viewThreshold(options.viewThreshold));
    }

    /**
     * Create a configured `Radial Light Burst` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param center Center.
     * @param intensity Intensity [range 0..600].
     * @param rayLength Ray Length [range 0..100].
     * @param burst Burst (0: Straight, 1: Fade, 2: Center).
     * @param haloAlpha Halo Alpha.
     * @param setColor Set Color.
     * @param color Color.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRadialLightBurst(Vector2 center, Double intensity, Double rayLength, Long burst, Boolean haloAlpha, Boolean setColor, Color4 color) throws ApiException {
        return createRadialLightBurst(CreateRadialLightBurstOptions.builder().center(center).intensity(intensity).rayLength(rayLength).burst(burst).haloAlpha(haloAlpha).setColor(setColor).color(color).build());
    }

    /**
     * Create a configured `Radial Light Burst` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radial Light Burst` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRadialLightBurst(CreateRadialLightBurstOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createRadialLightBurst(new CreateRadialLightBurstRequest()
            .burst(options.burst)
            .center(options.center)
            .color(options.color)
            .haloAlpha(options.haloAlpha)
            .intensity(options.intensity)
            .rayLength(options.rayLength)
            .setColor(options.setColor));
    }

    /**
     * Create a configured `Radio Waves` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param producerPoint Producer Point.
     * @param parametersAreSetAt Parameters Are Set At (0: Birth, 1: Each Frame).
     * @param renderQuality Render Quality [range 1..10].
     * @param waveType Wave Type (0: Polygon, 1: Image Contours, 2: Mask).
     * @param polygonSides Sides [range 3..64].
     * @param polygonCurveSize Curve Size [range 0..100].
     * @param polygonCurvyness Curvyness [range -100..100].
     * @param polygonStar Star.
     * @param polygonStarDepth Star Depth [range -1..1].
     * @param imageContourSourceLayer Source Layer.
     * @param imageContourSourceCenter Source Center.
     * @param imageContourValueChannel Value Channel (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
     * @param imageContourInvertInput Invert Input.
     * @param imageContourValueThreshold Value Threshold [range 0..255].
     * @param imageContourPreBlur Pre-Blur [range 0..100].
     * @param imageContourTolerance Tolerance [range 0..100].
     * @param imageContourContour Contour [range 0..100].
     * @param waveMaskMask Mask.
     * @param waveMotionFrequency Frequency [range 0.01..100].
     * @param waveMotionExpansion Expansion [range 0..10000].
     * @param waveMotionOrientation Orientation.
     * @param waveMotionDirection Direction.
     * @param waveMotionVelocity Velocity [range 0..10000].
     * @param waveMotionSpin Spin [range -3600..3600].
     * @param waveMotionLifespan Lifespan (sec) [range 0.01..100].
     * @param waveMotionReflection Reflection.
     * @param waveStrokeProfile Profile (0: Square, 1: Taper Front, 2: Taper Back, 3: Taper Both, 4: Sine, 5: Sawtooth Out, 6: Sawtooth In).
     * @param waveStrokeColor Color.
     * @param waveStrokeOpacity Opacity [range 0..100].
     * @param waveStrokeFadeInTime Fade-in Time [range 0..100].
     * @param waveStrokeFadeOutTime Fade-out Time [range 0..100].
     * @param waveStrokeStartWidth Start Width [range 0..1000].
     * @param waveStrokeEndWidth End Width [range 0..1000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRadioWaves(Vector2 producerPoint, Long parametersAreSetAt, Double renderQuality, Long waveType, Double polygonSides, Double polygonCurveSize, Double polygonCurvyness, Boolean polygonStar, Double polygonStarDepth, Integer imageContourSourceLayer, Vector2 imageContourSourceCenter, Long imageContourValueChannel, Boolean imageContourInvertInput, Double imageContourValueThreshold, Double imageContourPreBlur, Double imageContourTolerance, Double imageContourContour, Double waveMaskMask, Double waveMotionFrequency, Double waveMotionExpansion, Double waveMotionOrientation, Double waveMotionDirection, Double waveMotionVelocity, Double waveMotionSpin, Double waveMotionLifespan, Boolean waveMotionReflection, Long waveStrokeProfile, Color4 waveStrokeColor, Double waveStrokeOpacity, Double waveStrokeFadeInTime, Double waveStrokeFadeOutTime, Double waveStrokeStartWidth, Double waveStrokeEndWidth) throws ApiException {
        return createRadioWaves(CreateRadioWavesOptions.builder().producerPoint(producerPoint).parametersAreSetAt(parametersAreSetAt).renderQuality(renderQuality).waveType(waveType).polygonSides(polygonSides).polygonCurveSize(polygonCurveSize).polygonCurvyness(polygonCurvyness).polygonStar(polygonStar).polygonStarDepth(polygonStarDepth).imageContourSourceLayer(imageContourSourceLayer).imageContourSourceCenter(imageContourSourceCenter).imageContourValueChannel(imageContourValueChannel).imageContourInvertInput(imageContourInvertInput).imageContourValueThreshold(imageContourValueThreshold).imageContourPreBlur(imageContourPreBlur).imageContourTolerance(imageContourTolerance).imageContourContour(imageContourContour).waveMaskMask(waveMaskMask).waveMotionFrequency(waveMotionFrequency).waveMotionExpansion(waveMotionExpansion).waveMotionOrientation(waveMotionOrientation).waveMotionDirection(waveMotionDirection).waveMotionVelocity(waveMotionVelocity).waveMotionSpin(waveMotionSpin).waveMotionLifespan(waveMotionLifespan).waveMotionReflection(waveMotionReflection).waveStrokeProfile(waveStrokeProfile).waveStrokeColor(waveStrokeColor).waveStrokeOpacity(waveStrokeOpacity).waveStrokeFadeInTime(waveStrokeFadeInTime).waveStrokeFadeOutTime(waveStrokeFadeOutTime).waveStrokeStartWidth(waveStrokeStartWidth).waveStrokeEndWidth(waveStrokeEndWidth).build());
    }

    /**
     * Create a configured `Radio Waves` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Radio Waves` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createRadioWaves(CreateRadioWavesOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createRadioWaves(new CreateRadioWavesRequest()
            .imageContourContour(options.imageContourContour)
            .imageContourInvertInput(options.imageContourInvertInput)
            .imageContourPreBlur(options.imageContourPreBlur)
            .imageContourSourceCenter(options.imageContourSourceCenter)
            .imageContourSourceLayer(options.imageContourSourceLayer)
            .imageContourTolerance(options.imageContourTolerance)
            .imageContourValueChannel(options.imageContourValueChannel)
            .imageContourValueThreshold(options.imageContourValueThreshold)
            .parametersAreSetAt(options.parametersAreSetAt)
            .polygonCurveSize(options.polygonCurveSize)
            .polygonCurvyness(options.polygonCurvyness)
            .polygonSides(options.polygonSides)
            .polygonStar(options.polygonStar)
            .polygonStarDepth(options.polygonStarDepth)
            .producerPoint(options.producerPoint)
            .renderQuality(options.renderQuality)
            .waveMaskMask(options.waveMaskMask)
            .waveMotionDirection(options.waveMotionDirection)
            .waveMotionExpansion(options.waveMotionExpansion)
            .waveMotionFrequency(options.waveMotionFrequency)
            .waveMotionLifespan(options.waveMotionLifespan)
            .waveMotionOrientation(options.waveMotionOrientation)
            .waveMotionReflection(options.waveMotionReflection)
            .waveMotionSpin(options.waveMotionSpin)
            .waveMotionVelocity(options.waveMotionVelocity)
            .waveStrokeColor(options.waveStrokeColor)
            .waveStrokeEndWidth(options.waveStrokeEndWidth)
            .waveStrokeFadeInTime(options.waveStrokeFadeInTime)
            .waveStrokeFadeOutTime(options.waveStrokeFadeOutTime)
            .waveStrokeOpacity(options.waveStrokeOpacity)
            .waveStrokeProfile(options.waveStrokeProfile)
            .waveStrokeStartWidth(options.waveStrokeStartWidth)
            .waveType(options.waveType));
    }

    /**
     * Create a configured `Scribble` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param scribble Scribble (0: Single Mask, 1: All Masks, 2: All Masks Using Modes).
     * @param mask Mask.
     * @param fillType Fill Type (0: Inside, 1: Centered Edge, 2: Inside Edge, 3: Outside Edge, 4: Left Edge, 5: Right Edge).
     * @param edgeOptionsEdgeWidth Edge Width [range 0..1000].
     * @param edgeOptionsEndCap End Cap (0: Round, 1: Butt, 2: Projecting).
     * @param edgeOptionsJoin Join (0: Round, 1: Miter, 2: Bevel).
     * @param edgeOptionsMiterLimit Miter Limit [range 1..100].
     * @param color Color.
     * @param opacity Opacity [range 0..100].
     * @param angle Angle.
     * @param strokeWidth Stroke Width [range 0.1..50].
     * @param strokeOptionsCurviness Curviness [range 0..100].
     * @param strokeOptionsCurvinessVariation Curviness Variation [range 0..100].
     * @param strokeOptionsSpacing Spacing [range 0.1..100].
     * @param strokeOptionsSpacingVariation Spacing Variation [range 0..100].
     * @param strokeOptionsPathOverlap Path Overlap [range -100..100].
     * @param strokeOptionsPathOverlapVariation Path Overlap Variation [range 0..100].
     * @param start Start [range 0..100].
     * @param end End [range 0..100].
     * @param startEndApplyTo Start/End Apply To (0: All Strokes, 1: Each Stroke).
     * @param fillPathsSequentially Fill Paths Sequentially.
     * @param wiggleType Wiggle Type (0: Static, 1: Jumpy, 2: Smooth).
     * @param wigglesPerSecond Wiggles/Second [range 0..100].
     * @param randomSeed Random Seed [range 0..10000].
     * @param composite Composite (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createScribble(Long scribble, Double mask, Long fillType, Double edgeOptionsEdgeWidth, Long edgeOptionsEndCap, Long edgeOptionsJoin, Double edgeOptionsMiterLimit, Color4 color, Double opacity, Double angle, Double strokeWidth, Double strokeOptionsCurviness, Double strokeOptionsCurvinessVariation, Double strokeOptionsSpacing, Double strokeOptionsSpacingVariation, Double strokeOptionsPathOverlap, Double strokeOptionsPathOverlapVariation, Double start, Double end, Long startEndApplyTo, Boolean fillPathsSequentially, Long wiggleType, Double wigglesPerSecond, Double randomSeed, Long composite) throws ApiException {
        return createScribble(CreateScribbleOptions.builder().scribble(scribble).mask(mask).fillType(fillType).edgeOptionsEdgeWidth(edgeOptionsEdgeWidth).edgeOptionsEndCap(edgeOptionsEndCap).edgeOptionsJoin(edgeOptionsJoin).edgeOptionsMiterLimit(edgeOptionsMiterLimit).color(color).opacity(opacity).angle(angle).strokeWidth(strokeWidth).strokeOptionsCurviness(strokeOptionsCurviness).strokeOptionsCurvinessVariation(strokeOptionsCurvinessVariation).strokeOptionsSpacing(strokeOptionsSpacing).strokeOptionsSpacingVariation(strokeOptionsSpacingVariation).strokeOptionsPathOverlap(strokeOptionsPathOverlap).strokeOptionsPathOverlapVariation(strokeOptionsPathOverlapVariation).start(start).end(end).startEndApplyTo(startEndApplyTo).fillPathsSequentially(fillPathsSequentially).wiggleType(wiggleType).wigglesPerSecond(wigglesPerSecond).randomSeed(randomSeed).composite(composite).build());
    }

    /**
     * Create a configured `Scribble` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Scribble` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createScribble(CreateScribbleOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createScribble(new CreateScribbleRequest()
            .angle(options.angle)
            .color(options.color)
            .composite(options.composite)
            .edgeOptionsEdgeWidth(options.edgeOptionsEdgeWidth)
            .edgeOptionsEndCap(options.edgeOptionsEndCap)
            .edgeOptionsJoin(options.edgeOptionsJoin)
            .edgeOptionsMiterLimit(options.edgeOptionsMiterLimit)
            .end(options.end)
            .fillPathsSequentially(options.fillPathsSequentially)
            .fillType(options.fillType)
            .mask(options.mask)
            .opacity(options.opacity)
            .randomSeed(options.randomSeed)
            .scribble(options.scribble)
            .start(options.start)
            .startEndApplyTo(options.startEndApplyTo)
            .strokeOptionsCurviness(options.strokeOptionsCurviness)
            .strokeOptionsCurvinessVariation(options.strokeOptionsCurvinessVariation)
            .strokeOptionsPathOverlap(options.strokeOptionsPathOverlap)
            .strokeOptionsPathOverlapVariation(options.strokeOptionsPathOverlapVariation)
            .strokeOptionsSpacing(options.strokeOptionsSpacing)
            .strokeOptionsSpacingVariation(options.strokeOptionsSpacingVariation)
            .strokeWidth(options.strokeWidth)
            .wiggleType(options.wiggleType)
            .wigglesPerSecond(options.wigglesPerSecond));
    }

    /**
     * Create a configured `Stroke` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param path Path.
     * @param allMasks All Masks.
     * @param strokeSequentially Stroke Sequentially.
     * @param color Color.
     * @param brushSize Brush Size [range 0..200].
     * @param brushHardness Brush Hardness [range 0..100].
     * @param opacity Opacity [range 0..100].
     * @param start Start [range 0..100].
     * @param end End [range 0..100].
     * @param spacing Spacing [range 0..100].
     * @param paintStyle Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createStroke(Double path, Boolean allMasks, Boolean strokeSequentially, Color4 color, Double brushSize, Double brushHardness, Double opacity, Double start, Double end, Double spacing, Long paintStyle) throws ApiException {
        return createStroke(CreateStrokeOptions.builder().path(path).allMasks(allMasks).strokeSequentially(strokeSequentially).color(color).brushSize(brushSize).brushHardness(brushHardness).opacity(opacity).start(start).end(end).spacing(spacing).paintStyle(paintStyle).build());
    }

    /**
     * Create a configured `Stroke` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Stroke` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createStroke(CreateStrokeOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createStroke(new CreateStrokeRequest()
            .allMasks(options.allMasks)
            .brushHardness(options.brushHardness)
            .brushSize(options.brushSize)
            .color(options.color)
            .end(options.end)
            .opacity(options.opacity)
            .paintStyle(options.paintStyle)
            .path(options.path)
            .spacing(options.spacing)
            .start(options.start)
            .strokeSequentially(options.strokeSequentially));
    }

    /**
     * Create a configured `Vegas` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param stroke Stroke (0: Image Contours, 1: Mask/Path).
     * @param inputLayer Image Contours: Input Layer.
     * @param invertInput Image Contours: Invert Input.
     * @param ifLayerSizesDiffer Image Contours: If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
     * @param channel Image Contours: Channel (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Alpha).
     * @param threshold Image Contours: Threshold [range 0..100].
     * @param preBlur Image Contours: Pre-Blur [range 0..100].
     * @param tolerance Image Contours: Tolerance [range 0..1].
     * @param renderMode Image Contours: Render (0: All Contours, 1: Selected Contour).
     * @param selectedContour Image Contours: Selected Contour [range 1..1000].
     * @param shorterContoursHave Image Contours: Shorter Contours Have (0: Same Number of Segments, 1: Fewer Segments).
     * @param path Mask/Path: Path.
     * @param segments Segments: Segments [range 1..1000].
     * @param length Segments: Length [range 0..1].
     * @param segmentDistribution Segments: Segment Distribution (0: Bunched, 1: Even).
     * @param rotation Segments: Rotation.
     * @param randomPhase Segments: Random Phase.
     * @param randomSeed Segments: Random Seed [range 1..10000].
     * @param blendMode Rendering: Blend Mode (0: Transparent, 1: Over, 2: Under, 3: Stencil).
     * @param color Rendering: Color.
     * @param width Rendering: Width [range 0..100].
     * @param hardness Rendering: Hardness [range 0..1].
     * @param startOpacity Rendering: Start Opacity [range 0..1].
     * @param midpointOpacity Rendering: Mid-point Opacity [range 0..1].
     * @param midpointPosition Rendering: Mid-point Position [range 0..1].
     * @param endOpacity Rendering: End Opacity [range 0..1].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVegas(Long stroke, Integer inputLayer, Boolean invertInput, Long ifLayerSizesDiffer, Long channel, Double threshold, Double preBlur, Double tolerance, Long renderMode, Double selectedContour, Long shorterContoursHave, Double path, Double segments, Double length, Long segmentDistribution, Double rotation, Boolean randomPhase, Double randomSeed, Long blendMode, Color4 color, Double width, Double hardness, Double startOpacity, Double midpointOpacity, Double midpointPosition, Double endOpacity) throws ApiException {
        return createVegas(CreateVegasOptions.builder().stroke(stroke).inputLayer(inputLayer).invertInput(invertInput).ifLayerSizesDiffer(ifLayerSizesDiffer).channel(channel).threshold(threshold).preBlur(preBlur).tolerance(tolerance).renderMode(renderMode).selectedContour(selectedContour).shorterContoursHave(shorterContoursHave).path(path).segments(segments).length(length).segmentDistribution(segmentDistribution).rotation(rotation).randomPhase(randomPhase).randomSeed(randomSeed).blendMode(blendMode).color(color).width(width).hardness(hardness).startOpacity(startOpacity).midpointOpacity(midpointOpacity).midpointPosition(midpointPosition).endOpacity(endOpacity).build());
    }

    /**
     * Create a configured `Vegas` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Vegas` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createVegas(CreateVegasOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createVegas(new CreateVegasRequest()
            .blendMode(options.blendMode)
            .channel(options.channel)
            .color(options.color)
            .endOpacity(options.endOpacity)
            .hardness(options.hardness)
            .ifLayerSizesDiffer(options.ifLayerSizesDiffer)
            .inputLayer(options.inputLayer)
            .invertInput(options.invertInput)
            .length(options.length)
            .midpointOpacity(options.midpointOpacity)
            .midpointPosition(options.midpointPosition)
            .path(options.path)
            .preBlur(options.preBlur)
            .randomPhase(options.randomPhase)
            .randomSeed(options.randomSeed)
            .renderMode(options.renderMode)
            .rotation(options.rotation)
            .segmentDistribution(options.segmentDistribution)
            .segments(options.segments)
            .selectedContour(options.selectedContour)
            .shorterContoursHave(options.shorterContoursHave)
            .startOpacity(options.startOpacity)
            .stroke(options.stroke)
            .threshold(options.threshold)
            .tolerance(options.tolerance)
            .width(options.width));
    }

    /**
     * Create a configured `Woven Threads` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param width Width [range 1..1000].
     * @param height Height [range 1..1000].
     * @param overlaps Overlaps [range 1..20].
     * @param direction Direction.
     * @param center Center.
     * @param coverage Coverage [range 0..100].
     * @param shadowing Shadowing [range 0..100].
     * @param texture Texture [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWovenThreads(Double width, Double height, Double overlaps, Double direction, Vector2 center, Double coverage, Double shadowing, Double texture) throws ApiException {
        return createWovenThreads(CreateWovenThreadsOptions.builder().width(width).height(height).overlaps(overlaps).direction(direction).center(center).coverage(coverage).shadowing(shadowing).texture(texture).build());
    }

    /**
     * Create a configured `Woven Threads` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Woven Threads` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWovenThreads(CreateWovenThreadsOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createWovenThreads(new CreateWovenThreadsRequest()
            .center(options.center)
            .coverage(options.coverage)
            .direction(options.direction)
            .height(options.height)
            .overlaps(options.overlaps)
            .shadowing(options.shadowing)
            .texture(options.texture)
            .width(options.width));
    }

    /**
     * Create a configured `Write-on` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param brushPosition Brush Position.
     * @param color Color.
     * @param brushSize Brush Size [range 0..200].
     * @param brushHardness Brush Hardness [range 0..100].
     * @param brushOpacity Brush Opacity [range 0..100].
     * @param strokeLength Stroke Length (secs) [range 0..30].
     * @param brushSpacing Brush Spacing (secs) [range 0.001..5].
     * @param paintTimeProperties Paint Time Properties (0: None, 1: Opacity, 2: Color).
     * @param brushTimeProperties Brush Time Properties (0: None, 1: Size, 2: Hardness, 3: Size & Hardness).
     * @param paintStyle Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWriteOn(Vector2 brushPosition, Color4 color, Double brushSize, Double brushHardness, Double brushOpacity, Double strokeLength, Double brushSpacing, Long paintTimeProperties, Long brushTimeProperties, Long paintStyle) throws ApiException {
        return createWriteOn(CreateWriteOnOptions.builder().brushPosition(brushPosition).color(color).brushSize(brushSize).brushHardness(brushHardness).brushOpacity(brushOpacity).strokeLength(strokeLength).brushSpacing(brushSpacing).paintTimeProperties(paintTimeProperties).brushTimeProperties(brushTimeProperties).paintStyle(paintStyle).build());
    }

    /**
     * Create a configured `Write-on` Generate effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Write-on` Generate effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createWriteOn(CreateWriteOnOptions options) throws ApiException {
        return new GenerateEffectsAPI(configuration()).createWriteOn(new CreateWriteOnRequest()
            .brushHardness(options.brushHardness)
            .brushOpacity(options.brushOpacity)
            .brushPosition(options.brushPosition)
            .brushSize(options.brushSize)
            .brushSpacing(options.brushSpacing)
            .brushTimeProperties(options.brushTimeProperties)
            .color(options.color)
            .paintStyle(options.paintStyle)
            .paintTimeProperties(options.paintTimeProperties)
            .strokeLength(options.strokeLength));
    }
}
