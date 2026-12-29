package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ObsoleteEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CreateBasic3DRequest;
import moe.tochi.osbtk.model.CreateBasicTextRequest;
import moe.tochi.osbtk.model.CreateColorKeyRequest;
import moe.tochi.osbtk.model.CreateGaussianBlurLegacyRequest;
import moe.tochi.osbtk.model.CreateLightningRequest;
import moe.tochi.osbtk.model.CreateLumaKeyRequest;
import moe.tochi.osbtk.model.CreatePathTextRequest;
import moe.tochi.osbtk.model.CreateReduceInterlaceFlickerRequest;
import moe.tochi.osbtk.model.CreateSpillSuppressorRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateBasic3DOptions;
import moe.tochi.osbtk.client.CreateBasicTextOptions;
import moe.tochi.osbtk.client.CreateColorKeyOptions;
import moe.tochi.osbtk.client.CreateGaussianBlurLegacyOptions;
import moe.tochi.osbtk.client.CreateLightningOptions;
import moe.tochi.osbtk.client.CreateLumaKeyOptions;
import moe.tochi.osbtk.client.CreatePathTextOptions;
import moe.tochi.osbtk.client.CreateReduceInterlaceFlickerOptions;
import moe.tochi.osbtk.client.CreateSpillSuppressorOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `ObsoleteEffects` base client.
 */
public abstract class ObsoleteEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `Basic 3D` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param swivel Swivel.
     * @param tilt Tilt.
     * @param distanceToImage Distance to Image [range -1000..30000].
     * @param specularHighlight Specular Highlight.
     * @param previewDrawPreviewWireframe Draw Preview Wireframe.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBasic3D(Double swivel, Double tilt, Double distanceToImage, Boolean specularHighlight, Boolean previewDrawPreviewWireframe) throws ApiException {
        return createBasic3D(CreateBasic3DOptions.builder().swivel(swivel).tilt(tilt).distanceToImage(distanceToImage).specularHighlight(specularHighlight).previewDrawPreviewWireframe(previewDrawPreviewWireframe).build());
    }

    /**
     * Create a configured `Basic 3D` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Basic 3D` Obsolete effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBasic3D(CreateBasic3DOptions options) throws ApiException {
        return new ObsoleteEffectsAPI(configuration()).createBasic3D(new CreateBasic3DRequest()
            .distanceToImage(options.distanceToImage)
            .previewDrawPreviewWireframe(options.previewDrawPreviewWireframe)
            .specularHighlight(options.specularHighlight)
            .swivel(options.swivel)
            .tilt(options.tilt));
    }

    /**
     * Create a configured `Basic Text` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param text Text.
     * @param alignment Alignment (0: Left, 1: Center, 2: Right).
     * @param position Position.
     * @param fillAndStrokeDisplayOptions Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
     * @param fillAndStrokeFillColor Fill Color.
     * @param fillAndStrokeStrokeColor Stroke Color.
     * @param fillAndStrokeStrokeWidth Stroke Width [range 0..50].
     * @param size Size [range 0..512].
     * @param tracking Tracking [range -100..100].
     * @param lineSpacing Line Spacing [range 0..1000].
     * @param compositeOnOriginal Composite On Original.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBasicText(String text, Long alignment, Vector2 position, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double size, Double tracking, Double lineSpacing, Boolean compositeOnOriginal) throws ApiException {
        return createBasicText(CreateBasicTextOptions.builder().text(text).alignment(alignment).position(position).fillAndStrokeDisplayOptions(fillAndStrokeDisplayOptions).fillAndStrokeFillColor(fillAndStrokeFillColor).fillAndStrokeStrokeColor(fillAndStrokeStrokeColor).fillAndStrokeStrokeWidth(fillAndStrokeStrokeWidth).size(size).tracking(tracking).lineSpacing(lineSpacing).compositeOnOriginal(compositeOnOriginal).build());
    }

    /**
     * Create a configured `Basic Text` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Basic Text` Obsolete effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBasicText(CreateBasicTextOptions options) throws ApiException {
        return new ObsoleteEffectsAPI(configuration()).createBasicText(new CreateBasicTextRequest()
            .alignment(options.alignment)
            .compositeOnOriginal(options.compositeOnOriginal)
            .fillAndStrokeDisplayOptions(options.fillAndStrokeDisplayOptions)
            .fillAndStrokeFillColor(options.fillAndStrokeFillColor)
            .fillAndStrokeStrokeColor(options.fillAndStrokeStrokeColor)
            .fillAndStrokeStrokeWidth(options.fillAndStrokeStrokeWidth)
            .lineSpacing(options.lineSpacing)
            .position(options.position)
            .size(options.size)
            .text(options.text)
            .tracking(options.tracking));
    }

    /**
     * Create a configured `Color Key` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param keyColor Key Color.
     * @param colorTolerance Color Tolerance [range 0..255].
     * @param edgeThin Edge Thin [range -5..5].
     * @param edgeFeather Edge Feather [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorKey(Color4 keyColor, Double colorTolerance, Double edgeThin, Double edgeFeather) throws ApiException {
        return createColorKey(CreateColorKeyOptions.builder().keyColor(keyColor).colorTolerance(colorTolerance).edgeThin(edgeThin).edgeFeather(edgeFeather).build());
    }

    /**
     * Create a configured `Color Key` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Key` Obsolete effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorKey(CreateColorKeyOptions options) throws ApiException {
        return new ObsoleteEffectsAPI(configuration()).createColorKey(new CreateColorKeyRequest()
            .colorTolerance(options.colorTolerance)
            .edgeFeather(options.edgeFeather)
            .edgeThin(options.edgeThin)
            .keyColor(options.keyColor));
    }

    /**
     * Create a configured `Gaussian Blur (Legacy)` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param blurriness Blurriness [range 0..1000].
     * @param blurDimensions Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGaussianBlurLegacy(Double blurriness, Long blurDimensions) throws ApiException {
        return createGaussianBlurLegacy(CreateGaussianBlurLegacyOptions.builder().blurriness(blurriness).blurDimensions(blurDimensions).build());
    }

    /**
     * Create a configured `Gaussian Blur (Legacy)` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gaussian Blur (Legacy)` Obsolete effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGaussianBlurLegacy(CreateGaussianBlurLegacyOptions options) throws ApiException {
        return new ObsoleteEffectsAPI(configuration()).createGaussianBlurLegacy(new CreateGaussianBlurLegacyRequest()
            .blurDimensions(options.blurDimensions)
            .blurriness(options.blurriness));
    }

    /**
     * Create a configured `Lightning` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param startPoint Start Point.
     * @param endPoint End Point.
     * @param segments Segments [range 1..64].
     * @param amplitude Amplitude [range 0..1000].
     * @param detailLevel Detail Level [range 0..6].
     * @param detailAmplitude Detail Amplitude [range 0..1].
     * @param branching Branching [range 0..1].
     * @param rebranching Rebranching [range 0..1].
     * @param branchAngle Branch Angle.
     * @param branchSegLength Branch Seg. Length [range 0..2].
     * @param branchSegments Branch Segments [range 1..32].
     * @param branchWidth Branch Width [range 0..1].
     * @param speed Speed [range -100..100].
     * @param stability Stability [range 0..1].
     * @param fixedEndpoint Fixed Endpoint.
     * @param width Width [range 0..100].
     * @param widthVariation Width Variation [range 0..1].
     * @param coreWidth Core Width [range 0..1].
     * @param outsideColor Outside Color.
     * @param insideColor Inside Color.
     * @param pullForce Pull Force [range -100..100].
     * @param pullDirection Pull Direction.
     * @param randomSeed Random Seed [range 0..10000].
     * @param blendingMode Blending Mode (0: Normal, 1: Add, 2: Screen).
     * @param rerunAtEachFrame Rerun At Each Frame.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLightning(Vector2 startPoint, Vector2 endPoint, Double segments, Double amplitude, Double detailLevel, Double detailAmplitude, Double branching, Double rebranching, Double branchAngle, Double branchSegLength, Double branchSegments, Double branchWidth, Double speed, Double stability, Boolean fixedEndpoint, Double width, Double widthVariation, Double coreWidth, Color4 outsideColor, Color4 insideColor, Double pullForce, Double pullDirection, Double randomSeed, Long blendingMode, Boolean rerunAtEachFrame) throws ApiException {
        return createLightning(CreateLightningOptions.builder().startPoint(startPoint).endPoint(endPoint).segments(segments).amplitude(amplitude).detailLevel(detailLevel).detailAmplitude(detailAmplitude).branching(branching).rebranching(rebranching).branchAngle(branchAngle).branchSegLength(branchSegLength).branchSegments(branchSegments).branchWidth(branchWidth).speed(speed).stability(stability).fixedEndpoint(fixedEndpoint).width(width).widthVariation(widthVariation).coreWidth(coreWidth).outsideColor(outsideColor).insideColor(insideColor).pullForce(pullForce).pullDirection(pullDirection).randomSeed(randomSeed).blendingMode(blendingMode).rerunAtEachFrame(rerunAtEachFrame).build());
    }

    /**
     * Create a configured `Lightning` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Lightning` Obsolete effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLightning(CreateLightningOptions options) throws ApiException {
        return new ObsoleteEffectsAPI(configuration()).createLightning(new CreateLightningRequest()
            .amplitude(options.amplitude)
            .blendingMode(options.blendingMode)
            .branchAngle(options.branchAngle)
            .branchSegLength(options.branchSegLength)
            .branchSegments(options.branchSegments)
            .branchWidth(options.branchWidth)
            .branching(options.branching)
            .coreWidth(options.coreWidth)
            .detailAmplitude(options.detailAmplitude)
            .detailLevel(options.detailLevel)
            .endPoint(options.endPoint)
            .fixedEndpoint(options.fixedEndpoint)
            .insideColor(options.insideColor)
            .outsideColor(options.outsideColor)
            .pullDirection(options.pullDirection)
            .pullForce(options.pullForce)
            .randomSeed(options.randomSeed)
            .rebranching(options.rebranching)
            .rerunAtEachFrame(options.rerunAtEachFrame)
            .segments(options.segments)
            .speed(options.speed)
            .stability(options.stability)
            .startPoint(options.startPoint)
            .width(options.width)
            .widthVariation(options.widthVariation));
    }

    /**
     * Create a configured `Luma Key` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param keyType Key Type (0: Key Out Brighter, 1: Key Out Darker, 2: Key Out Similar, 3: Key Out Dissimilar).
     * @param threshold Threshold [range 0..255].
     * @param tolerance Tolerance [range 0..255].
     * @param edgeThin Edge Thin [range -5..5].
     * @param edgeFeather Edge Feather [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLumaKey(Long keyType, Double threshold, Double tolerance, Double edgeThin, Double edgeFeather) throws ApiException {
        return createLumaKey(CreateLumaKeyOptions.builder().keyType(keyType).threshold(threshold).tolerance(tolerance).edgeThin(edgeThin).edgeFeather(edgeFeather).build());
    }

    /**
     * Create a configured `Luma Key` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Luma Key` Obsolete effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createLumaKey(CreateLumaKeyOptions options) throws ApiException {
        return new ObsoleteEffectsAPI(configuration()).createLumaKey(new CreateLumaKeyRequest()
            .edgeFeather(options.edgeFeather)
            .edgeThin(options.edgeThin)
            .keyType(options.keyType)
            .threshold(options.threshold)
            .tolerance(options.tolerance));
    }

    /**
     * Create a configured `Path Text` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param text Text.
     * @param pathOptionsShapeType Shape Type (0: Bezier, 1: Circle, 2: Loop, 3: Line).
     * @param pathOptionsControlPointsTangent1 Tangent 1/Circle Point.
     * @param pathOptionsControlPointsVertex1 Vertex 1/Circle Center.
     * @param pathOptionsControlPointsTangent2 Tangent 2.
     * @param pathOptionsControlPointsVertex2 Vertex 2/Line Right.
     * @param pathOptionsCustomPath Custom Path [range 0..32].
     * @param pathOptionsReversePath Reverse Path.
     * @param fillAndStrokeDisplayOptions Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
     * @param fillAndStrokeFillColor Fill Color.
     * @param fillAndStrokeStrokeColor Stroke Color.
     * @param fillAndStrokeStrokeWidth Stroke Width [range 0..50].
     * @param characterSize Size [range 0..512].
     * @param characterTracking Tracking [range -100..100].
     * @param characterKerning Kerning.
     * @param characterOrientationCharacterRotation Character Rotation.
     * @param characterOrientationCharacterShear Character Shear [range -70..70].
     * @param characterHorizontalShear Horizontal Shear [range -70..70].
     * @param characterHorizontalScale Horizontal Scale [range 1..1000].
     * @param characterVerticalScale Vertical Scale [range 1..1000].
     * @param paragraphAlignment Alignment (0: Left, 1: Right, 2: Center, 3: Force).
     * @param paragraphLeftMargin Left Margin [range -10000..10000].
     * @param paragraphRightMargin Right Margin [range -10000..10000].
     * @param paragraphLineSpacing Line Spacing [range -1000..1000].
     * @param paragraphBaselineShift Baseline Shift [range -1000..1000].
     * @param advancedVisibleCharacters Visible Characters [range 0..1024].
     * @param advancedFadeTime Fade Time [range 0..100].
     * @param advancedJitterSettingsBaselineJitterMax Baseline Jitter Max [range 0..1000].
     * @param advancedJitterSettingsKerningJitterMax Kerning Jitter Max [range 0..1000].
     * @param advancedJitterSettingsRotationJitterMax Rotation Jitter Max [range 0..360].
     * @param advancedJitterSettingsScaleJitterMax Scale Jitter Max [range 0..1000].
     * @param compositeOnOriginal Composite On Original.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPathText(String text, Long pathOptionsShapeType, Vector2 pathOptionsControlPointsTangent1, Vector2 pathOptionsControlPointsVertex1, Vector2 pathOptionsControlPointsTangent2, Vector2 pathOptionsControlPointsVertex2, Double pathOptionsCustomPath, Boolean pathOptionsReversePath, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double characterSize, Double characterTracking, String characterKerning, Double characterOrientationCharacterRotation, Double characterOrientationCharacterShear, Double characterHorizontalShear, Double characterHorizontalScale, Double characterVerticalScale, Long paragraphAlignment, Double paragraphLeftMargin, Double paragraphRightMargin, Double paragraphLineSpacing, Double paragraphBaselineShift, Double advancedVisibleCharacters, Double advancedFadeTime, Double advancedJitterSettingsBaselineJitterMax, Double advancedJitterSettingsKerningJitterMax, Double advancedJitterSettingsRotationJitterMax, Double advancedJitterSettingsScaleJitterMax, Boolean compositeOnOriginal) throws ApiException {
        return createPathText(CreatePathTextOptions.builder().text(text).pathOptionsShapeType(pathOptionsShapeType).pathOptionsControlPointsTangent1(pathOptionsControlPointsTangent1).pathOptionsControlPointsVertex1(pathOptionsControlPointsVertex1).pathOptionsControlPointsTangent2(pathOptionsControlPointsTangent2).pathOptionsControlPointsVertex2(pathOptionsControlPointsVertex2).pathOptionsCustomPath(pathOptionsCustomPath).pathOptionsReversePath(pathOptionsReversePath).fillAndStrokeDisplayOptions(fillAndStrokeDisplayOptions).fillAndStrokeFillColor(fillAndStrokeFillColor).fillAndStrokeStrokeColor(fillAndStrokeStrokeColor).fillAndStrokeStrokeWidth(fillAndStrokeStrokeWidth).characterSize(characterSize).characterTracking(characterTracking).characterKerning(characterKerning).characterOrientationCharacterRotation(characterOrientationCharacterRotation).characterOrientationCharacterShear(characterOrientationCharacterShear).characterHorizontalShear(characterHorizontalShear).characterHorizontalScale(characterHorizontalScale).characterVerticalScale(characterVerticalScale).paragraphAlignment(paragraphAlignment).paragraphLeftMargin(paragraphLeftMargin).paragraphRightMargin(paragraphRightMargin).paragraphLineSpacing(paragraphLineSpacing).paragraphBaselineShift(paragraphBaselineShift).advancedVisibleCharacters(advancedVisibleCharacters).advancedFadeTime(advancedFadeTime).advancedJitterSettingsBaselineJitterMax(advancedJitterSettingsBaselineJitterMax).advancedJitterSettingsKerningJitterMax(advancedJitterSettingsKerningJitterMax).advancedJitterSettingsRotationJitterMax(advancedJitterSettingsRotationJitterMax).advancedJitterSettingsScaleJitterMax(advancedJitterSettingsScaleJitterMax).compositeOnOriginal(compositeOnOriginal).build());
    }

    /**
     * Create a configured `Path Text` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Path Text` Obsolete effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createPathText(CreatePathTextOptions options) throws ApiException {
        return new ObsoleteEffectsAPI(configuration()).createPathText(new CreatePathTextRequest()
            .advancedFadeTime(options.advancedFadeTime)
            .advancedJitterSettingsBaselineJitterMax(options.advancedJitterSettingsBaselineJitterMax)
            .advancedJitterSettingsKerningJitterMax(options.advancedJitterSettingsKerningJitterMax)
            .advancedJitterSettingsRotationJitterMax(options.advancedJitterSettingsRotationJitterMax)
            .advancedJitterSettingsScaleJitterMax(options.advancedJitterSettingsScaleJitterMax)
            .advancedVisibleCharacters(options.advancedVisibleCharacters)
            .characterHorizontalScale(options.characterHorizontalScale)
            .characterHorizontalShear(options.characterHorizontalShear)
            .characterKerning(options.characterKerning)
            .characterOrientationCharacterRotation(options.characterOrientationCharacterRotation)
            .characterOrientationCharacterShear(options.characterOrientationCharacterShear)
            .characterSize(options.characterSize)
            .characterTracking(options.characterTracking)
            .characterVerticalScale(options.characterVerticalScale)
            .compositeOnOriginal(options.compositeOnOriginal)
            .fillAndStrokeDisplayOptions(options.fillAndStrokeDisplayOptions)
            .fillAndStrokeFillColor(options.fillAndStrokeFillColor)
            .fillAndStrokeStrokeColor(options.fillAndStrokeStrokeColor)
            .fillAndStrokeStrokeWidth(options.fillAndStrokeStrokeWidth)
            .paragraphAlignment(options.paragraphAlignment)
            .paragraphBaselineShift(options.paragraphBaselineShift)
            .paragraphLeftMargin(options.paragraphLeftMargin)
            .paragraphLineSpacing(options.paragraphLineSpacing)
            .paragraphRightMargin(options.paragraphRightMargin)
            .pathOptionsControlPointsTangent1(options.pathOptionsControlPointsTangent1)
            .pathOptionsControlPointsTangent2(options.pathOptionsControlPointsTangent2)
            .pathOptionsControlPointsVertex1(options.pathOptionsControlPointsVertex1)
            .pathOptionsControlPointsVertex2(options.pathOptionsControlPointsVertex2)
            .pathOptionsCustomPath(options.pathOptionsCustomPath)
            .pathOptionsReversePath(options.pathOptionsReversePath)
            .pathOptionsShapeType(options.pathOptionsShapeType)
            .text(options.text));
    }

    /**
     * Create a configured `Reduce Interlace Flicker` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param softness Softness [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createReduceInterlaceFlicker(Double softness) throws ApiException {
        return createReduceInterlaceFlicker(CreateReduceInterlaceFlickerOptions.builder().softness(softness).build());
    }

    /**
     * Create a configured `Reduce Interlace Flicker` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Reduce Interlace Flicker` Obsolete effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createReduceInterlaceFlicker(CreateReduceInterlaceFlickerOptions options) throws ApiException {
        return new ObsoleteEffectsAPI(configuration()).createReduceInterlaceFlicker(new CreateReduceInterlaceFlickerRequest()
            .softness(options.softness));
    }

    /**
     * Create a configured `Spill Suppressor` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param colorToSuppress Color To Suppress.
     * @param colorAccuracy Color Accuracy (0: Faster, 1: Better).
     * @param suppression Suppression [range 0..200].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSpillSuppressor(Color4 colorToSuppress, Long colorAccuracy, Double suppression) throws ApiException {
        return createSpillSuppressor(CreateSpillSuppressorOptions.builder().colorToSuppress(colorToSuppress).colorAccuracy(colorAccuracy).suppression(suppression).build());
    }

    /**
     * Create a configured `Spill Suppressor` Obsolete effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Spill Suppressor` Obsolete effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createSpillSuppressor(CreateSpillSuppressorOptions options) throws ApiException {
        return new ObsoleteEffectsAPI(configuration()).createSpillSuppressor(new CreateSpillSuppressorRequest()
            .colorAccuracy(options.colorAccuracy)
            .colorToSuppress(options.colorToSuppress)
            .suppression(options.suppression));
    }
}
