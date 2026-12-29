package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.UtilityEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CreateApplyColorLUTRequest;
import moe.tochi.osbtk.model.CreateCineonConverterRequest;
import moe.tochi.osbtk.model.CreateColorProfileConverterRequest;
import moe.tochi.osbtk.model.CreateFaceMeasurementsRequest;
import moe.tochi.osbtk.model.CreateFaceTrackPointsRequest;
import moe.tochi.osbtk.model.CreateGrowBoundsRequest;
import moe.tochi.osbtk.model.CreateHDRCompanderRequest;
import moe.tochi.osbtk.model.CreateHDRHighlightCompressionRequest;
import moe.tochi.osbtk.model.CreateOutOfRangeDisplayRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateApplyColorLUTOptions;
import moe.tochi.osbtk.client.CreateCineonConverterOptions;
import moe.tochi.osbtk.client.CreateColorProfileConverterOptions;
import moe.tochi.osbtk.client.CreateFaceMeasurementsOptions;
import moe.tochi.osbtk.client.CreateFaceTrackPointsOptions;
import moe.tochi.osbtk.client.CreateGrowBoundsOptions;
import moe.tochi.osbtk.client.CreateHDRCompanderOptions;
import moe.tochi.osbtk.client.CreateHDRHighlightCompressionOptions;
import moe.tochi.osbtk.client.CreateOutOfRangeDisplayOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `UtilityEffects` base client.
 */
public abstract class UtilityEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `Apply Color LUT` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param lut LUT.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createApplyColorLUT(String lut) throws ApiException {
        return createApplyColorLUT(CreateApplyColorLUTOptions.builder().lut(lut).build());
    }

    /**
     * Create a configured `Apply Color LUT` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Apply Color LUT` Utility effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createApplyColorLUT(CreateApplyColorLUTOptions options) throws ApiException {
        return new UtilityEffectsAPI(configuration()).createApplyColorLUT(new CreateApplyColorLUTRequest()
            .lut(options.lut));
    }

    /**
     * Create a configured `Cineon Converter` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param conversionType Conversion Type (0: Linear to Log, 1: Log to Linear, 2: Log to Log).
     * @param tenBitBlackPoint 10 Bit Black Point [range 0..1023].
     * @param internalBlackPoint Internal Black Point [range -1..2].
     * @param tenBitWhitePoint 10 Bit White Point [range 0..1023].
     * @param internalWhitePoint Internal White Point [range -1..2].
     * @param gamma Gamma [range 0.05..5].
     * @param highlightRolloff Highlight Rolloff [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCineonConverter(Long conversionType, Double tenBitBlackPoint, Double internalBlackPoint, Double tenBitWhitePoint, Double internalWhitePoint, Double gamma, Double highlightRolloff) throws ApiException {
        return createCineonConverter(CreateCineonConverterOptions.builder().conversionType(conversionType).tenBitBlackPoint(tenBitBlackPoint).internalBlackPoint(internalBlackPoint).tenBitWhitePoint(tenBitWhitePoint).internalWhitePoint(internalWhitePoint).gamma(gamma).highlightRolloff(highlightRolloff).build());
    }

    /**
     * Create a configured `Cineon Converter` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Cineon Converter` Utility effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCineonConverter(CreateCineonConverterOptions options) throws ApiException {
        return new UtilityEffectsAPI(configuration()).createCineonConverter(new CreateCineonConverterRequest()
            .conversionType(options.conversionType)
            .gamma(options.gamma)
            .highlightRolloff(options.highlightRolloff)
            .internalBlackPoint(options.internalBlackPoint)
            .internalWhitePoint(options.internalWhitePoint)
            .tenBitBlackPoint(options.tenBitBlackPoint)
            .tenBitWhitePoint(options.tenBitWhitePoint));
    }

    /**
     * Create a configured `Color Profile Converter` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param inputProfile Input Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
     * @param linearizeInputProfile Linearize Input Profile.
     * @param outputProfile Output Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
     * @param linearizeOutputProfile Linearize Output Profile.
     * @param intent Intent (0: Perceptual, 1: Relative Colorimetric, 2: Saturation, 3: Absolute Colorimetric).
     * @param useBlackPointCompensation Use Black Point Compensation.
     * @param sceneRefCompensation Scene-ref. Profile Compensation (0: On, 1: Off, 2: Use Project Setting).
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorProfileConverter(Long inputProfile, Boolean linearizeInputProfile, Long outputProfile, Boolean linearizeOutputProfile, Long intent, Boolean useBlackPointCompensation, Long sceneRefCompensation) throws ApiException {
        return createColorProfileConverter(CreateColorProfileConverterOptions.builder().inputProfile(inputProfile).linearizeInputProfile(linearizeInputProfile).outputProfile(outputProfile).linearizeOutputProfile(linearizeOutputProfile).intent(intent).useBlackPointCompensation(useBlackPointCompensation).sceneRefCompensation(sceneRefCompensation).build());
    }

    /**
     * Create a configured `Color Profile Converter` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Color Profile Converter` Utility effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createColorProfileConverter(CreateColorProfileConverterOptions options) throws ApiException {
        return new UtilityEffectsAPI(configuration()).createColorProfileConverter(new CreateColorProfileConverterRequest()
            .inputProfile(options.inputProfile)
            .intent(options.intent)
            .linearizeInputProfile(options.linearizeInputProfile)
            .linearizeOutputProfile(options.linearizeOutputProfile)
            .outputProfile(options.outputProfile)
            .sceneRefCompensation(options.sceneRefCompensation)
            .useBlackPointCompensation(options.useBlackPointCompensation));
    }

    /**
     * Create a configured `Face Measurements` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param headPositionX Head Position X [range -100000..100000].
     * @param headPositionY Head Position Y [range -100000..100000].
     * @param headScale Head Scale [range -100000..100000].
     * @param headOrientationX Head Orientation X [range -180..180].
     * @param headOrientationY Head Orientation Y [range -180..180].
     * @param headOrientationZ Head Orientation Z [range -180..180].
     * @param leftEyeOpenness Left Eye Openness [range -100000..100000].
     * @param rightEyeOpenness Right Eye Openness [range -100000..100000].
     * @param leftEyebrowRaise Left Eyebrow Distance from Eye [range -100000..100000].
     * @param rightEyebrowRaise Right Eyebrow Distance from Eye [range -100000..100000].
     * @param mouthOpenness Mouth Openness [range -100000..100000].
     * @param mouthWidth Mouth Width [range -100000..100000].
     * @param mouthOffsetX Mouth Offset X [range -100000..100000].
     * @param mouthOffsetY Mouth Offset Y [range -100000..100000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFaceMeasurements(Double headPositionX, Double headPositionY, Double headScale, Double headOrientationX, Double headOrientationY, Double headOrientationZ, Double leftEyeOpenness, Double rightEyeOpenness, Double leftEyebrowRaise, Double rightEyebrowRaise, Double mouthOpenness, Double mouthWidth, Double mouthOffsetX, Double mouthOffsetY) throws ApiException {
        return createFaceMeasurements(CreateFaceMeasurementsOptions.builder().headPositionX(headPositionX).headPositionY(headPositionY).headScale(headScale).headOrientationX(headOrientationX).headOrientationY(headOrientationY).headOrientationZ(headOrientationZ).leftEyeOpenness(leftEyeOpenness).rightEyeOpenness(rightEyeOpenness).leftEyebrowRaise(leftEyebrowRaise).rightEyebrowRaise(rightEyebrowRaise).mouthOpenness(mouthOpenness).mouthWidth(mouthWidth).mouthOffsetX(mouthOffsetX).mouthOffsetY(mouthOffsetY).build());
    }

    /**
     * Create a configured `Face Measurements` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Face Measurements` Utility effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFaceMeasurements(CreateFaceMeasurementsOptions options) throws ApiException {
        return new UtilityEffectsAPI(configuration()).createFaceMeasurements(new CreateFaceMeasurementsRequest()
            .headOrientationX(options.headOrientationX)
            .headOrientationY(options.headOrientationY)
            .headOrientationZ(options.headOrientationZ)
            .headPositionX(options.headPositionX)
            .headPositionY(options.headPositionY)
            .headScale(options.headScale)
            .leftEyeOpenness(options.leftEyeOpenness)
            .leftEyebrowRaise(options.leftEyebrowRaise)
            .mouthOffsetX(options.mouthOffsetX)
            .mouthOffsetY(options.mouthOffsetY)
            .mouthOpenness(options.mouthOpenness)
            .mouthWidth(options.mouthWidth)
            .rightEyeOpenness(options.rightEyeOpenness)
            .rightEyebrowRaise(options.rightEyebrowRaise));
    }

    /**
     * Create a configured `Face Track Points` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param leftEyebrowInner Left Eyebrow Inner.
     * @param leftEyebrowMiddle Left Eyebrow Middle.
     * @param leftEyebrowOuter Left Eyebrow Outer.
     * @param rightEyebrowInner Right Eyebrow Inner.
     * @param rightEyebrowMiddle Right Eyebrow Middle.
     * @param rightEyebrowOuter Right Eyebrow Outer.
     * @param leftEyeInner Left Eye Inner.
     * @param leftEyeOuter Left Eye Outer.
     * @param leftEyeTop Left Eye Top.
     * @param leftEyeBottom Left Eye Bottom.
     * @param leftPupil Left Pupil.
     * @param rightEyeInner Right Eye Inner.
     * @param rightEyeOuter Right Eye Outer.
     * @param rightEyeTop Right Eye Top.
     * @param rightEyeBottom Right Eye Bottom.
     * @param rightPupil Right Pupil.
     * @param noseTip Nose Tip.
     * @param leftNostril Left Nostril.
     * @param rightNostril Right Nostril.
     * @param mouthLeft Mouth Left.
     * @param mouthRight Mouth Right.
     * @param mouthTop Mouth Top.
     * @param mouthBottom Mouth Bottom.
     * @param chin Chin.
     * @param leftJaw Left Jaw.
     * @param rightJaw Right Jaw.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFaceTrackPoints(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop, Vector2 rightEyeBottom, Vector2 rightPupil, Vector2 noseTip, Vector2 leftNostril, Vector2 rightNostril, Vector2 mouthLeft, Vector2 mouthRight, Vector2 mouthTop, Vector2 mouthBottom, Vector2 chin, Vector2 leftJaw, Vector2 rightJaw) throws ApiException {
        return createFaceTrackPoints(CreateFaceTrackPointsOptions.builder().leftEyebrowInner(leftEyebrowInner).leftEyebrowMiddle(leftEyebrowMiddle).leftEyebrowOuter(leftEyebrowOuter).rightEyebrowInner(rightEyebrowInner).rightEyebrowMiddle(rightEyebrowMiddle).rightEyebrowOuter(rightEyebrowOuter).leftEyeInner(leftEyeInner).leftEyeOuter(leftEyeOuter).leftEyeTop(leftEyeTop).leftEyeBottom(leftEyeBottom).leftPupil(leftPupil).rightEyeInner(rightEyeInner).rightEyeOuter(rightEyeOuter).rightEyeTop(rightEyeTop).rightEyeBottom(rightEyeBottom).rightPupil(rightPupil).noseTip(noseTip).leftNostril(leftNostril).rightNostril(rightNostril).mouthLeft(mouthLeft).mouthRight(mouthRight).mouthTop(mouthTop).mouthBottom(mouthBottom).chin(chin).leftJaw(leftJaw).rightJaw(rightJaw).build());
    }

    /**
     * Create a configured `Face Track Points` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Face Track Points` Utility effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFaceTrackPoints(CreateFaceTrackPointsOptions options) throws ApiException {
        return new UtilityEffectsAPI(configuration()).createFaceTrackPoints(new CreateFaceTrackPointsRequest()
            .chin(options.chin)
            .leftEyeBottom(options.leftEyeBottom)
            .leftEyeInner(options.leftEyeInner)
            .leftEyeOuter(options.leftEyeOuter)
            .leftEyeTop(options.leftEyeTop)
            .leftEyebrowInner(options.leftEyebrowInner)
            .leftEyebrowMiddle(options.leftEyebrowMiddle)
            .leftEyebrowOuter(options.leftEyebrowOuter)
            .leftJaw(options.leftJaw)
            .leftNostril(options.leftNostril)
            .leftPupil(options.leftPupil)
            .mouthBottom(options.mouthBottom)
            .mouthLeft(options.mouthLeft)
            .mouthRight(options.mouthRight)
            .mouthTop(options.mouthTop)
            .noseTip(options.noseTip)
            .rightEyeBottom(options.rightEyeBottom)
            .rightEyeInner(options.rightEyeInner)
            .rightEyeOuter(options.rightEyeOuter)
            .rightEyeTop(options.rightEyeTop)
            .rightEyebrowInner(options.rightEyebrowInner)
            .rightEyebrowMiddle(options.rightEyebrowMiddle)
            .rightEyebrowOuter(options.rightEyebrowOuter)
            .rightJaw(options.rightJaw)
            .rightNostril(options.rightNostril)
            .rightPupil(options.rightPupil));
    }

    /**
     * Create a configured `Grow Bounds` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param pixels Pixels [range 0..4000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGrowBounds(Double pixels) throws ApiException {
        return createGrowBounds(CreateGrowBoundsOptions.builder().pixels(pixels).build());
    }

    /**
     * Create a configured `Grow Bounds` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Grow Bounds` Utility effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGrowBounds(CreateGrowBoundsOptions options) throws ApiException {
        return new UtilityEffectsAPI(configuration()).createGrowBounds(new CreateGrowBoundsRequest()
            .pixels(options.pixels));
    }

    /**
     * Create a configured `HDR Compander` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param mode Mode (0: Compress Range, 1: Expand Range).
     * @param gain Gain [range 1..100].
     * @param gamma Gamma [range 0.1..10].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createHDRCompander(Long mode, Double gain, Double gamma) throws ApiException {
        return createHDRCompander(CreateHDRCompanderOptions.builder().mode(mode).gain(gain).gamma(gamma).build());
    }

    /**
     * Create a configured `HDR Compander` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `HDR Compander` Utility effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createHDRCompander(CreateHDRCompanderOptions options) throws ApiException {
        return new UtilityEffectsAPI(configuration()).createHDRCompander(new CreateHDRCompanderRequest()
            .gain(options.gain)
            .gamma(options.gamma)
            .mode(options.mode));
    }

    /**
     * Create a configured `HDR Highlight Compression` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param amount Amount [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createHDRHighlightCompression(Double amount) throws ApiException {
        return createHDRHighlightCompression(CreateHDRHighlightCompressionOptions.builder().amount(amount).build());
    }

    /**
     * Create a configured `HDR Highlight Compression` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `HDR Highlight Compression` Utility effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createHDRHighlightCompression(CreateHDRHighlightCompressionOptions options) throws ApiException {
        return new UtilityEffectsAPI(configuration()).createHDRHighlightCompression(new CreateHDRHighlightCompressionRequest()
            .amount(options.amount));
    }

    /**
     * Create a configured `Out-of-Range Display` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param channel Channel (0: Max RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha, 5: Luminance).
     * @param highlightColor Highlight Color.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOutOfRangeDisplay(Long channel, Color4 highlightColor) throws ApiException {
        return createOutOfRangeDisplay(CreateOutOfRangeDisplayOptions.builder().channel(channel).highlightColor(highlightColor).build());
    }

    /**
     * Create a configured `Out-of-Range Display` Utility effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Out-of-Range Display` Utility effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createOutOfRangeDisplay(CreateOutOfRangeDisplayOptions options) throws ApiException {
        return new UtilityEffectsAPI(configuration()).createOutOfRangeDisplay(new CreateOutOfRangeDisplayRequest()
            .channel(options.channel)
            .highlightColor(options.highlightColor));
    }
}
