#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `TimeEffects` base client.
/// </summary>
public abstract class TimeEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `TimeEffects` API client bound to the stateless native bridge.</summary>
    protected static TimeEffectsAPI Api =>
        new TimeEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Echo` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="echoTime">Echo Time (seconds) [range -30..30].</param>
    /// <param name="numberOfEchoes">Number Of Echoes [range 0..255].</param>
    /// <param name="startingIntensity">Starting Intensity [range 0..1].</param>
    /// <param name="decay">Decay [range 0..1].</param>
    /// <param name="echoOperator">Echo Operator (0: Add, 1: Maximum, 2: Minimum, 3: Screen, 4: Composite In Back, 5: Composite In Front, 6: Blend).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEcho(double? echoTime, double? numberOfEchoes, double? startingIntensity, double? decay, int? echoOperator) =>
        CreateEcho(new CreateEchoOptions { EchoTime = echoTime, NumberOfEchoes = numberOfEchoes, StartingIntensity = startingIntensity, Decay = decay, EchoOperator = echoOperator });

    /// <summary>
    /// Create a configured `Echo` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Echo` Time effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateEcho(CreateEchoOptions options) => Api.CreateEcho(new Model.CreateEchoRequest(decay: options.Decay, echoOperator: options.EchoOperator, echoTime: options.EchoTime, numberOfEchoes: options.NumberOfEchoes, startingIntensity: options.StartingIntensity));

    /// <summary>
    /// Create a configured `Pixel Motion Blur` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="shutterControl">Shutter Control (0: Automatic, 1: Manual).</param>
    /// <param name="shutterAngle">Shutter Angle [range 0..720].</param>
    /// <param name="shutterSamples">Shutter Samples [range 1..64].</param>
    /// <param name="vectorDetail">Vector Detail [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePixelMotionBlur(int? shutterControl, double? shutterAngle, double? shutterSamples, double? vectorDetail) =>
        CreatePixelMotionBlur(new CreatePixelMotionBlurOptions { ShutterControl = shutterControl, ShutterAngle = shutterAngle, ShutterSamples = shutterSamples, VectorDetail = vectorDetail });

    /// <summary>
    /// Create a configured `Pixel Motion Blur` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Pixel Motion Blur` Time effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePixelMotionBlur(CreatePixelMotionBlurOptions options) => Api.CreatePixelMotionBlur(new Model.CreatePixelMotionBlurRequest(shutterAngle: options.ShutterAngle, shutterControl: options.ShutterControl, shutterSamples: options.ShutterSamples, vectorDetail: options.VectorDetail));

    /// <summary>
    /// Create a configured `Posterize Time` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="frameRate">Frame Rate [range 0.1..99].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePosterizeTime(double? frameRate) =>
        CreatePosterizeTime(new CreatePosterizeTimeOptions { FrameRate = frameRate });

    /// <summary>
    /// Create a configured `Posterize Time` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Posterize Time` Time effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePosterizeTime(CreatePosterizeTimeOptions options) => Api.CreatePosterizeTime(new Model.CreatePosterizeTimeRequest(frameRate: options.FrameRate));

    /// <summary>
    /// Create a configured `Temporal Blend` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="forwardSteps">Forward Steps [range 0..45].</param>
    /// <param name="backwardSteps">Backward Steps [range 0..45].</param>
    /// <param name="nativeMotionBlur">Native Motion Blur (0: Off, 1: On).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTemporalBlend(double? forwardSteps, double? backwardSteps, int? nativeMotionBlur) =>
        CreateTemporalBlend(new CreateTemporalBlendOptions { ForwardSteps = forwardSteps, BackwardSteps = backwardSteps, NativeMotionBlur = nativeMotionBlur });

    /// <summary>
    /// Create a configured `Temporal Blend` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Temporal Blend` Time effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTemporalBlend(CreateTemporalBlendOptions options) => Api.CreateTemporalBlend(new Model.CreateTemporalBlendRequest(backwardSteps: options.BackwardSteps, forwardSteps: options.ForwardSteps, nativeMotionBlur: options.NativeMotionBlur));

    /// <summary>
    /// Create a configured `Temporal Motion Blur` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="motionBlurLevels">Motion Blur Levels [range 2..64].</param>
    /// <param name="overrideShutterAngle">Override Shutter Angle.</param>
    /// <param name="shutterAngle">Shutter Angle [range 0..3600].</param>
    /// <param name="shutterPhase">Shutter Phase [range -3600..3600].</param>
    /// <param name="nativeMotionBlur">Native Motion Blur (0: Off, 1: On).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTemporalMotionBlur(double? motionBlurLevels, bool? overrideShutterAngle, double? shutterAngle, double? shutterPhase, int? nativeMotionBlur) =>
        CreateTemporalMotionBlur(new CreateTemporalMotionBlurOptions { MotionBlurLevels = motionBlurLevels, OverrideShutterAngle = overrideShutterAngle, ShutterAngle = shutterAngle, ShutterPhase = shutterPhase, NativeMotionBlur = nativeMotionBlur });

    /// <summary>
    /// Create a configured `Temporal Motion Blur` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Temporal Motion Blur` Time effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTemporalMotionBlur(CreateTemporalMotionBlurOptions options) => Api.CreateTemporalMotionBlur(new Model.CreateTemporalMotionBlurRequest(motionBlurLevels: options.MotionBlurLevels, nativeMotionBlur: options.NativeMotionBlur, overrideShutterAngle: options.OverrideShutterAngle, shutterAngle: options.ShutterAngle, shutterPhase: options.ShutterPhase));

    /// <summary>
    /// Create a configured `Time Difference` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="targetLayer">Target.</param>
    /// <param name="timeOffset">Time Offset (sec) [range -30..30].</param>
    /// <param name="contrast">Contrast [range 0..100].</param>
    /// <param name="absoluteDifference">Absolute Difference.</param>
    /// <param name="alphaChannel">Alpha Channel (0: Original, 1: Target, 2: Blend, 3: Max, 4: Full On, 5: Lightness Of Result, 6: Max Of Result, 7: Alpha Difference, 8: Alpha Difference Only).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTimeDifference(int? targetLayer, double? timeOffset, double? contrast, bool? absoluteDifference, int? alphaChannel) =>
        CreateTimeDifference(new CreateTimeDifferenceOptions { TargetLayer = targetLayer, TimeOffset = timeOffset, Contrast = contrast, AbsoluteDifference = absoluteDifference, AlphaChannel = alphaChannel });

    /// <summary>
    /// Create a configured `Time Difference` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Time Difference` Time effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTimeDifference(CreateTimeDifferenceOptions options) => Api.CreateTimeDifference(new Model.CreateTimeDifferenceRequest(absoluteDifference: options.AbsoluteDifference, alphaChannel: options.AlphaChannel, contrast: options.Contrast, targetLayer: options.TargetLayer, timeOffset: options.TimeOffset));

    /// <summary>
    /// Create a configured `Time Displacement` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="displacementMapLayer">Time Displacement Layer.</param>
    /// <param name="maxDisplacementTime">Max Displacement Time (sec) [range -30..30].</param>
    /// <param name="timeResolution">Time Resolution (fps) [range 1..999].</param>
    /// <param name="stretchMap">Stretch Map To Fit.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTimeDisplacement(int? displacementMapLayer, double? maxDisplacementTime, double? timeResolution, bool? stretchMap) =>
        CreateTimeDisplacement(new CreateTimeDisplacementOptions { DisplacementMapLayer = displacementMapLayer, MaxDisplacementTime = maxDisplacementTime, TimeResolution = timeResolution, StretchMap = stretchMap });

    /// <summary>
    /// Create a configured `Time Displacement` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Time Displacement` Time effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTimeDisplacement(CreateTimeDisplacementOptions options) => Api.CreateTimeDisplacement(new Model.CreateTimeDisplacementRequest(displacementMapLayer: options.DisplacementMapLayer, maxDisplacementTime: options.MaxDisplacementTime, stretchMap: options.StretchMap, timeResolution: options.TimeResolution));

    /// <summary>
    /// Create a configured `Timewarp` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="method">Method (0: Whole Frames, 1: Frame Mix, 2: Pixel Motion).</param>
    /// <param name="adjustTimeBy">Adjust Time By (0: Speed, 1: Source Frame).</param>
    /// <param name="speed">Speed [range -10000..10000].</param>
    /// <param name="sourceFrame">Source Frame [range -100000..100000].</param>
    /// <param name="tuningVectorDetail">Vector Detail [range 0..100].</param>
    /// <param name="tuningSmoothingGlobalSmoothness">Global Smoothness [range 0..1].</param>
    /// <param name="tuningSmoothingLocalSmoothness">Local Smoothness [range 0..1].</param>
    /// <param name="tuningSmoothingSmoothingIterations">Smoothing Iterations [range 0..200].</param>
    /// <param name="tuningBuildFromOneImage">Build From One Image.</param>
    /// <param name="tuningCorrectLuminanceChanges">Correct Luminance Changes.</param>
    /// <param name="tuningFiltering">Filtering (0: Normal, 1: Extreme).</param>
    /// <param name="tuningErrorThreshold">Error Threshold [range 0..100].</param>
    /// <param name="tuningBlockSize">Block Size [range 4..64].</param>
    /// <param name="tuningWeightingRedWeighting">Red Weighting [range 0..1].</param>
    /// <param name="tuningWeightingGreenWeighting">Green Weighting [range 0..1].</param>
    /// <param name="tuningWeightingBlueWeighting">Blue Weighting [range 0..1].</param>
    /// <param name="motionBlurEnableMotionBlur">Enable Motion Blur.</param>
    /// <param name="motionBlurShutterControl">Shutter Control (0: Automatic, 1: Manual).</param>
    /// <param name="motionBlurShutterAngle">Shutter Angle [range 0..720].</param>
    /// <param name="motionBlurShutterSamples">Shutter Samples [range 1..64].</param>
    /// <param name="matteLayer">Matte Layer.</param>
    /// <param name="matteChannel">Matte Channel (0: Alpha, 1: Inverted Alpha, 2: Luminance, 3: Inverted Luminance).</param>
    /// <param name="warpLayer">Warp Layer.</param>
    /// <param name="show">Show (0: Normal, 1: Foreground Only, 2: Background Only, 3: Matte).</param>
    /// <param name="sourceCropsLeftCrop">Left Crop [range 0..4000].</param>
    /// <param name="sourceCropsRightCrop">Right Crop [range 0..4000].</param>
    /// <param name="sourceCropsBottomCrop">Bottom Crop [range 0..4000].</param>
    /// <param name="sourceCropsTopCrop">Top Crop [range 0..4000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTimewarp(int? method, int? adjustTimeBy, double? speed, double? sourceFrame, double? tuningVectorDetail, double? tuningSmoothingGlobalSmoothness, double? tuningSmoothingLocalSmoothness, double? tuningSmoothingSmoothingIterations, bool? tuningBuildFromOneImage, bool? tuningCorrectLuminanceChanges, int? tuningFiltering, double? tuningErrorThreshold, double? tuningBlockSize, double? tuningWeightingRedWeighting, double? tuningWeightingGreenWeighting, double? tuningWeightingBlueWeighting, bool? motionBlurEnableMotionBlur, int? motionBlurShutterControl, double? motionBlurShutterAngle, double? motionBlurShutterSamples, int? matteLayer, int? matteChannel, int? warpLayer, int? show, double? sourceCropsLeftCrop, double? sourceCropsRightCrop, double? sourceCropsBottomCrop, double? sourceCropsTopCrop) =>
        CreateTimewarp(new CreateTimewarpOptions { Method = method, AdjustTimeBy = adjustTimeBy, Speed = speed, SourceFrame = sourceFrame, TuningVectorDetail = tuningVectorDetail, TuningSmoothingGlobalSmoothness = tuningSmoothingGlobalSmoothness, TuningSmoothingLocalSmoothness = tuningSmoothingLocalSmoothness, TuningSmoothingSmoothingIterations = tuningSmoothingSmoothingIterations, TuningBuildFromOneImage = tuningBuildFromOneImage, TuningCorrectLuminanceChanges = tuningCorrectLuminanceChanges, TuningFiltering = tuningFiltering, TuningErrorThreshold = tuningErrorThreshold, TuningBlockSize = tuningBlockSize, TuningWeightingRedWeighting = tuningWeightingRedWeighting, TuningWeightingGreenWeighting = tuningWeightingGreenWeighting, TuningWeightingBlueWeighting = tuningWeightingBlueWeighting, MotionBlurEnableMotionBlur = motionBlurEnableMotionBlur, MotionBlurShutterControl = motionBlurShutterControl, MotionBlurShutterAngle = motionBlurShutterAngle, MotionBlurShutterSamples = motionBlurShutterSamples, MatteLayer = matteLayer, MatteChannel = matteChannel, WarpLayer = warpLayer, Show = show, SourceCropsLeftCrop = sourceCropsLeftCrop, SourceCropsRightCrop = sourceCropsRightCrop, SourceCropsBottomCrop = sourceCropsBottomCrop, SourceCropsTopCrop = sourceCropsTopCrop });

    /// <summary>
    /// Create a configured `Timewarp` Time effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Timewarp` Time effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTimewarp(CreateTimewarpOptions options) => Api.CreateTimewarp(new Model.CreateTimewarpRequest(adjustTimeBy: options.AdjustTimeBy, matteChannel: options.MatteChannel, matteLayer: options.MatteLayer, method: options.Method, motionBlurEnableMotionBlur: options.MotionBlurEnableMotionBlur, motionBlurShutterAngle: options.MotionBlurShutterAngle, motionBlurShutterControl: options.MotionBlurShutterControl, motionBlurShutterSamples: options.MotionBlurShutterSamples, show: options.Show, sourceCropsBottomCrop: options.SourceCropsBottomCrop, sourceCropsLeftCrop: options.SourceCropsLeftCrop, sourceCropsRightCrop: options.SourceCropsRightCrop, sourceCropsTopCrop: options.SourceCropsTopCrop, sourceFrame: options.SourceFrame, speed: options.Speed, tuningBlockSize: options.TuningBlockSize, tuningBuildFromOneImage: options.TuningBuildFromOneImage, tuningCorrectLuminanceChanges: options.TuningCorrectLuminanceChanges, tuningErrorThreshold: options.TuningErrorThreshold, tuningFiltering: options.TuningFiltering, tuningSmoothingGlobalSmoothness: options.TuningSmoothingGlobalSmoothness, tuningSmoothingLocalSmoothness: options.TuningSmoothingLocalSmoothness, tuningSmoothingSmoothingIterations: options.TuningSmoothingSmoothingIterations, tuningVectorDetail: options.TuningVectorDetail, tuningWeightingBlueWeighting: options.TuningWeightingBlueWeighting, tuningWeightingGreenWeighting: options.TuningWeightingGreenWeighting, tuningWeightingRedWeighting: options.TuningWeightingRedWeighting, warpLayer: options.WarpLayer));
}
