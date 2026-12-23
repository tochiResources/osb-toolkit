#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `UtilityEffects` base client.
/// </summary>
public abstract class UtilityEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `UtilityEffects` API client bound to the stateless native bridge.</summary>
    protected static UtilityEffectsAPI Api =>
        new UtilityEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Apply Color LUT` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="lut">LUT.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateApplyColorLUT(string lut) =>
        CreateApplyColorLUT(new CreateApplyColorLUTOptions { Lut = lut });

    /// <summary>
    /// Create a configured `Apply Color LUT` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Apply Color LUT` Utility effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateApplyColorLUT(CreateApplyColorLUTOptions options) => Api.CreateApplyColorLUT(new Model.CreateApplyColorLUTRequest(lut: options.Lut));

    /// <summary>
    /// Create a configured `Cineon Converter` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="conversionType">Conversion Type (0: Linear to Log, 1: Log to Linear, 2: Log to Log).</param>
    /// <param name="tenBitBlackPoint">10 Bit Black Point [range 0..1023].</param>
    /// <param name="internalBlackPoint">Internal Black Point [range -1..2].</param>
    /// <param name="tenBitWhitePoint">10 Bit White Point [range 0..1023].</param>
    /// <param name="internalWhitePoint">Internal White Point [range -1..2].</param>
    /// <param name="gamma">Gamma [range 0.05..5].</param>
    /// <param name="highlightRolloff">Highlight Rolloff [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCineonConverter(int? conversionType, double? tenBitBlackPoint, double? internalBlackPoint, double? tenBitWhitePoint, double? internalWhitePoint, double? gamma, double? highlightRolloff) =>
        CreateCineonConverter(new CreateCineonConverterOptions { ConversionType = conversionType, TenBitBlackPoint = tenBitBlackPoint, InternalBlackPoint = internalBlackPoint, TenBitWhitePoint = tenBitWhitePoint, InternalWhitePoint = internalWhitePoint, Gamma = gamma, HighlightRolloff = highlightRolloff });

    /// <summary>
    /// Create a configured `Cineon Converter` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Cineon Converter` Utility effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCineonConverter(CreateCineonConverterOptions options) => Api.CreateCineonConverter(new Model.CreateCineonConverterRequest(conversionType: options.ConversionType, gamma: options.Gamma, highlightRolloff: options.HighlightRolloff, internalBlackPoint: options.InternalBlackPoint, internalWhitePoint: options.InternalWhitePoint, tenBitBlackPoint: options.TenBitBlackPoint, tenBitWhitePoint: options.TenBitWhitePoint));

    /// <summary>
    /// Create a configured `Color Profile Converter` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="inputProfile">Input Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).</param>
    /// <param name="linearizeInputProfile">Linearize Input Profile.</param>
    /// <param name="outputProfile">Output Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).</param>
    /// <param name="linearizeOutputProfile">Linearize Output Profile.</param>
    /// <param name="intent">Intent (0: Perceptual, 1: Relative Colorimetric, 2: Saturation, 3: Absolute Colorimetric).</param>
    /// <param name="useBlackPointCompensation">Use Black Point Compensation.</param>
    /// <param name="sceneRefCompensation">Scene-ref. Profile Compensation (0: On, 1: Off, 2: Use Project Setting).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorProfileConverter(int? inputProfile, bool? linearizeInputProfile, int? outputProfile, bool? linearizeOutputProfile, int? intent, bool? useBlackPointCompensation, int? sceneRefCompensation) =>
        CreateColorProfileConverter(new CreateColorProfileConverterOptions { InputProfile = inputProfile, LinearizeInputProfile = linearizeInputProfile, OutputProfile = outputProfile, LinearizeOutputProfile = linearizeOutputProfile, Intent = intent, UseBlackPointCompensation = useBlackPointCompensation, SceneRefCompensation = sceneRefCompensation });

    /// <summary>
    /// Create a configured `Color Profile Converter` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Color Profile Converter` Utility effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorProfileConverter(CreateColorProfileConverterOptions options) => Api.CreateColorProfileConverter(new Model.CreateColorProfileConverterRequest(inputProfile: options.InputProfile, intent: options.Intent, linearizeInputProfile: options.LinearizeInputProfile, linearizeOutputProfile: options.LinearizeOutputProfile, outputProfile: options.OutputProfile, sceneRefCompensation: options.SceneRefCompensation, useBlackPointCompensation: options.UseBlackPointCompensation));

    /// <summary>
    /// Create a configured `Face Measurements` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="headPositionX">Head Position X [range -100000..100000].</param>
    /// <param name="headPositionY">Head Position Y [range -100000..100000].</param>
    /// <param name="headScale">Head Scale [range -100000..100000].</param>
    /// <param name="headOrientationX">Head Orientation X [range -180..180].</param>
    /// <param name="headOrientationY">Head Orientation Y [range -180..180].</param>
    /// <param name="headOrientationZ">Head Orientation Z [range -180..180].</param>
    /// <param name="leftEyeOpenness">Left Eye Openness [range -100000..100000].</param>
    /// <param name="rightEyeOpenness">Right Eye Openness [range -100000..100000].</param>
    /// <param name="leftEyebrowRaise">Left Eyebrow Distance from Eye [range -100000..100000].</param>
    /// <param name="rightEyebrowRaise">Right Eyebrow Distance from Eye [range -100000..100000].</param>
    /// <param name="mouthOpenness">Mouth Openness [range -100000..100000].</param>
    /// <param name="mouthWidth">Mouth Width [range -100000..100000].</param>
    /// <param name="mouthOffsetX">Mouth Offset X [range -100000..100000].</param>
    /// <param name="mouthOffsetY">Mouth Offset Y [range -100000..100000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFaceMeasurements(double? headPositionX, double? headPositionY, double? headScale, double? headOrientationX, double? headOrientationY, double? headOrientationZ, double? leftEyeOpenness, double? rightEyeOpenness, double? leftEyebrowRaise, double? rightEyebrowRaise, double? mouthOpenness, double? mouthWidth, double? mouthOffsetX, double? mouthOffsetY) =>
        CreateFaceMeasurements(new CreateFaceMeasurementsOptions { HeadPositionX = headPositionX, HeadPositionY = headPositionY, HeadScale = headScale, HeadOrientationX = headOrientationX, HeadOrientationY = headOrientationY, HeadOrientationZ = headOrientationZ, LeftEyeOpenness = leftEyeOpenness, RightEyeOpenness = rightEyeOpenness, LeftEyebrowRaise = leftEyebrowRaise, RightEyebrowRaise = rightEyebrowRaise, MouthOpenness = mouthOpenness, MouthWidth = mouthWidth, MouthOffsetX = mouthOffsetX, MouthOffsetY = mouthOffsetY });

    /// <summary>
    /// Create a configured `Face Measurements` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Face Measurements` Utility effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFaceMeasurements(CreateFaceMeasurementsOptions options) => Api.CreateFaceMeasurements(new Model.CreateFaceMeasurementsRequest(headOrientationX: options.HeadOrientationX, headOrientationY: options.HeadOrientationY, headOrientationZ: options.HeadOrientationZ, headPositionX: options.HeadPositionX, headPositionY: options.HeadPositionY, headScale: options.HeadScale, leftEyeOpenness: options.LeftEyeOpenness, leftEyebrowRaise: options.LeftEyebrowRaise, mouthOffsetX: options.MouthOffsetX, mouthOffsetY: options.MouthOffsetY, mouthOpenness: options.MouthOpenness, mouthWidth: options.MouthWidth, rightEyeOpenness: options.RightEyeOpenness, rightEyebrowRaise: options.RightEyebrowRaise));

    /// <summary>
    /// Create a configured `Face Track Points` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="leftEyebrowInner">Left Eyebrow Inner.</param>
    /// <param name="leftEyebrowMiddle">Left Eyebrow Middle.</param>
    /// <param name="leftEyebrowOuter">Left Eyebrow Outer.</param>
    /// <param name="rightEyebrowInner">Right Eyebrow Inner.</param>
    /// <param name="rightEyebrowMiddle">Right Eyebrow Middle.</param>
    /// <param name="rightEyebrowOuter">Right Eyebrow Outer.</param>
    /// <param name="leftEyeInner">Left Eye Inner.</param>
    /// <param name="leftEyeOuter">Left Eye Outer.</param>
    /// <param name="leftEyeTop">Left Eye Top.</param>
    /// <param name="leftEyeBottom">Left Eye Bottom.</param>
    /// <param name="leftPupil">Left Pupil.</param>
    /// <param name="rightEyeInner">Right Eye Inner.</param>
    /// <param name="rightEyeOuter">Right Eye Outer.</param>
    /// <param name="rightEyeTop">Right Eye Top.</param>
    /// <param name="rightEyeBottom">Right Eye Bottom.</param>
    /// <param name="rightPupil">Right Pupil.</param>
    /// <param name="noseTip">Nose Tip.</param>
    /// <param name="leftNostril">Left Nostril.</param>
    /// <param name="rightNostril">Right Nostril.</param>
    /// <param name="mouthLeft">Mouth Left.</param>
    /// <param name="mouthRight">Mouth Right.</param>
    /// <param name="mouthTop">Mouth Top.</param>
    /// <param name="mouthBottom">Mouth Bottom.</param>
    /// <param name="chin">Chin.</param>
    /// <param name="leftJaw">Left Jaw.</param>
    /// <param name="rightJaw">Right Jaw.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFaceTrackPoints(Model.Vector2 leftEyebrowInner, Model.Vector2 leftEyebrowMiddle, Model.Vector2 leftEyebrowOuter, Model.Vector2 rightEyebrowInner, Model.Vector2 rightEyebrowMiddle, Model.Vector2 rightEyebrowOuter, Model.Vector2 leftEyeInner, Model.Vector2 leftEyeOuter, Model.Vector2 leftEyeTop, Model.Vector2 leftEyeBottom, Model.Vector2 leftPupil, Model.Vector2 rightEyeInner, Model.Vector2 rightEyeOuter, Model.Vector2 rightEyeTop, Model.Vector2 rightEyeBottom, Model.Vector2 rightPupil, Model.Vector2 noseTip, Model.Vector2 leftNostril, Model.Vector2 rightNostril, Model.Vector2 mouthLeft, Model.Vector2 mouthRight, Model.Vector2 mouthTop, Model.Vector2 mouthBottom, Model.Vector2 chin, Model.Vector2 leftJaw, Model.Vector2 rightJaw) =>
        CreateFaceTrackPoints(new CreateFaceTrackPointsOptions { LeftEyebrowInner = leftEyebrowInner, LeftEyebrowMiddle = leftEyebrowMiddle, LeftEyebrowOuter = leftEyebrowOuter, RightEyebrowInner = rightEyebrowInner, RightEyebrowMiddle = rightEyebrowMiddle, RightEyebrowOuter = rightEyebrowOuter, LeftEyeInner = leftEyeInner, LeftEyeOuter = leftEyeOuter, LeftEyeTop = leftEyeTop, LeftEyeBottom = leftEyeBottom, LeftPupil = leftPupil, RightEyeInner = rightEyeInner, RightEyeOuter = rightEyeOuter, RightEyeTop = rightEyeTop, RightEyeBottom = rightEyeBottom, RightPupil = rightPupil, NoseTip = noseTip, LeftNostril = leftNostril, RightNostril = rightNostril, MouthLeft = mouthLeft, MouthRight = mouthRight, MouthTop = mouthTop, MouthBottom = mouthBottom, Chin = chin, LeftJaw = leftJaw, RightJaw = rightJaw });

    /// <summary>
    /// Create a configured `Face Track Points` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Face Track Points` Utility effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFaceTrackPoints(CreateFaceTrackPointsOptions options) => Api.CreateFaceTrackPoints(new Model.CreateFaceTrackPointsRequest(chin: options.Chin, leftEyeBottom: options.LeftEyeBottom, leftEyeInner: options.LeftEyeInner, leftEyeOuter: options.LeftEyeOuter, leftEyeTop: options.LeftEyeTop, leftEyebrowInner: options.LeftEyebrowInner, leftEyebrowMiddle: options.LeftEyebrowMiddle, leftEyebrowOuter: options.LeftEyebrowOuter, leftJaw: options.LeftJaw, leftNostril: options.LeftNostril, leftPupil: options.LeftPupil, mouthBottom: options.MouthBottom, mouthLeft: options.MouthLeft, mouthRight: options.MouthRight, mouthTop: options.MouthTop, noseTip: options.NoseTip, rightEyeBottom: options.RightEyeBottom, rightEyeInner: options.RightEyeInner, rightEyeOuter: options.RightEyeOuter, rightEyeTop: options.RightEyeTop, rightEyebrowInner: options.RightEyebrowInner, rightEyebrowMiddle: options.RightEyebrowMiddle, rightEyebrowOuter: options.RightEyebrowOuter, rightJaw: options.RightJaw, rightNostril: options.RightNostril, rightPupil: options.RightPupil));

    /// <summary>
    /// Create a configured `Grow Bounds` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="pixels">Pixels [range 0..4000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGrowBounds(double? pixels) =>
        CreateGrowBounds(new CreateGrowBoundsOptions { Pixels = pixels });

    /// <summary>
    /// Create a configured `Grow Bounds` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Grow Bounds` Utility effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGrowBounds(CreateGrowBoundsOptions options) => Api.CreateGrowBounds(new Model.CreateGrowBoundsRequest(pixels: options.Pixels));

    /// <summary>
    /// Create a configured `HDR Compander` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="mode">Mode (0: Compress Range, 1: Expand Range).</param>
    /// <param name="gain">Gain [range 1..100].</param>
    /// <param name="gamma">Gamma [range 0.1..10].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateHDRCompander(int? mode, double? gain, double? gamma) =>
        CreateHDRCompander(new CreateHDRCompanderOptions { Mode = mode, Gain = gain, Gamma = gamma });

    /// <summary>
    /// Create a configured `HDR Compander` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `HDR Compander` Utility effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateHDRCompander(CreateHDRCompanderOptions options) => Api.CreateHDRCompander(new Model.CreateHDRCompanderRequest(gain: options.Gain, gamma: options.Gamma, mode: options.Mode));

    /// <summary>
    /// Create a configured `HDR Highlight Compression` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="amount">Amount [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateHDRHighlightCompression(double? amount) =>
        CreateHDRHighlightCompression(new CreateHDRHighlightCompressionOptions { Amount = amount });

    /// <summary>
    /// Create a configured `HDR Highlight Compression` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `HDR Highlight Compression` Utility effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateHDRHighlightCompression(CreateHDRHighlightCompressionOptions options) => Api.CreateHDRHighlightCompression(new Model.CreateHDRHighlightCompressionRequest(amount: options.Amount));

    /// <summary>
    /// Create a configured `Out-of-Range Display` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="channel">Channel (0: Max RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha, 5: Luminance).</param>
    /// <param name="highlightColor">Highlight Color.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOutOfRangeDisplay(int? channel, Model.Color4 highlightColor) =>
        CreateOutOfRangeDisplay(new CreateOutOfRangeDisplayOptions { Channel = channel, HighlightColor = highlightColor });

    /// <summary>
    /// Create a configured `Out-of-Range Display` Utility effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Out-of-Range Display` Utility effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateOutOfRangeDisplay(CreateOutOfRangeDisplayOptions options) => Api.CreateOutOfRangeDisplay(new Model.CreateOutOfRangeDisplayRequest(channel: options.Channel, highlightColor: options.HighlightColor));
}
