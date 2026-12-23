#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `AudioEffects` base client.
/// </summary>
public abstract class AudioEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `AudioEffects` API client bound to the stateless native bridge.</summary>
    protected static AudioEffectsAPI Api =>
        new AudioEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Backwards` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="swapChannels">Swap Channels.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBackwards(bool? swapChannels) =>
        CreateBackwards(new CreateBackwardsOptions { SwapChannels = swapChannels });

    /// <summary>
    /// Create a configured `Backwards` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Backwards` Audio effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBackwards(CreateBackwardsOptions options) => Api.CreateBackwards(new Model.CreateBackwardsRequest(swapChannels: options.SwapChannels));

    /// <summary>
    /// Create a configured `Bass &amp; Treble` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="bass">Bass [range -100..100].</param>
    /// <param name="treble">Treble [range -100..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBassTreble(double? bass, double? treble) =>
        CreateBassTreble(new CreateBassTrebleOptions { Bass = bass, Treble = treble });

    /// <summary>
    /// Create a configured `Bass &amp; Treble` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Bass &amp; Treble` Audio effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateBassTreble(CreateBassTrebleOptions options) => Api.CreateBassTreble(new Model.CreateBassTrebleRequest(bass: options.Bass, treble: options.Treble));

    /// <summary>
    /// Create a configured `Compressor` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="threshold">Threshold (dB) [range -60..0].</param>
    /// <param name="ratio">Ratio (x:1) [range 0.4..30].</param>
    /// <param name="knee">Knee (dB) [range 0..30].</param>
    /// <param name="attack">Attack (ms) [range 0..400].</param>
    /// <param name="release">Release (ms) [range 1..4000].</param>
    /// <param name="autoRelease">Auto Release.</param>
    /// <param name="makeupGain">Makeup Gain (dB) [range -30..30].</param>
    /// <param name="outputLimit">Output Limit (dB) [range -30..0].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCompressor(double? threshold, double? ratio, double? knee, double? attack, double? release, bool? autoRelease, double? makeupGain, double? outputLimit) =>
        CreateCompressor(new CreateCompressorOptions { Threshold = threshold, Ratio = ratio, Knee = knee, Attack = attack, Release = release, AutoRelease = autoRelease, MakeupGain = makeupGain, OutputLimit = outputLimit });

    /// <summary>
    /// Create a configured `Compressor` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Compressor` Audio effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateCompressor(CreateCompressorOptions options) => Api.CreateCompressor(new Model.CreateCompressorRequest(attack: options.Attack, autoRelease: options.AutoRelease, knee: options.Knee, makeupGain: options.MakeupGain, outputLimit: options.OutputLimit, ratio: options.Ratio, release: options.Release, threshold: options.Threshold));

    /// <summary>
    /// Create a configured `Delay` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="delayTime">Delay Time (milliseconds) [range 1..10000].</param>
    /// <param name="delayAmount">Delay Amount [range 0..100].</param>
    /// <param name="feedback">Feedback [range 0..100].</param>
    /// <param name="dryOut">Dry Out [range 0..100].</param>
    /// <param name="wetOut">Wet Out [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDelay(double? delayTime, double? delayAmount, double? feedback, double? dryOut, double? wetOut) =>
        CreateDelay(new CreateDelayOptions { DelayTime = delayTime, DelayAmount = delayAmount, Feedback = feedback, DryOut = dryOut, WetOut = wetOut });

    /// <summary>
    /// Create a configured `Delay` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Delay` Audio effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDelay(CreateDelayOptions options) => Api.CreateDelay(new Model.CreateDelayRequest(delayAmount: options.DelayAmount, delayTime: options.DelayTime, dryOut: options.DryOut, feedback: options.Feedback, wetOut: options.WetOut));

    /// <summary>
    /// Create a configured `Distortion` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="distortionType">Type (0: Soft Clip, 1: Hard Clip, 2: Saturation 1, 3: Saturation 2, 4: Tube, 5: Fuzz).</param>
    /// <param name="drive">Drive [range 0..100].</param>
    /// <param name="gain">Gain [range 0..300].</param>
    /// <param name="mix">Mix [range 0..100].</param>
    /// <param name="volume">Volume [range 0..100].</param>
    /// <param name="bitDepth">Resolution (bit) [range 1..24].</param>
    /// <param name="downsample">Downsample (x) [range 1..64].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDistortion(int? distortionType, double? drive, double? gain, double? mix, double? volume, double? bitDepth, double? downsample) =>
        CreateDistortion(new CreateDistortionOptions { DistortionType = distortionType, Drive = drive, Gain = gain, Mix = mix, Volume = volume, BitDepth = bitDepth, Downsample = downsample });

    /// <summary>
    /// Create a configured `Distortion` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Distortion` Audio effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDistortion(CreateDistortionOptions options) => Api.CreateDistortion(new Model.CreateDistortionRequest(bitDepth: options.BitDepth, distortionType: options.DistortionType, downsample: options.Downsample, drive: options.Drive, gain: options.Gain, mix: options.Mix, volume: options.Volume));

    /// <summary>
    /// Create a configured `Flange &amp; Chorus` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="voiceSeparationTime">Voice Separation Time (ms) [range 0..100].</param>
    /// <param name="voices">Voices [range 1..8].</param>
    /// <param name="modulationRate">Modulation Rate [range 0..10].</param>
    /// <param name="modulationDepth">Modulation Depth [range 0..100].</param>
    /// <param name="voicePhaseChange">Voice Phase Change.</param>
    /// <param name="invertPhase">Invert Phase.</param>
    /// <param name="stereoVoices">Stereo Voices.</param>
    /// <param name="dryOut">Dry Out [range 0..100].</param>
    /// <param name="wetOut">Wet Out [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFlangeChorus(double? voiceSeparationTime, double? voices, double? modulationRate, double? modulationDepth, double? voicePhaseChange, bool? invertPhase, bool? stereoVoices, double? dryOut, double? wetOut) =>
        CreateFlangeChorus(new CreateFlangeChorusOptions { VoiceSeparationTime = voiceSeparationTime, Voices = voices, ModulationRate = modulationRate, ModulationDepth = modulationDepth, VoicePhaseChange = voicePhaseChange, InvertPhase = invertPhase, StereoVoices = stereoVoices, DryOut = dryOut, WetOut = wetOut });

    /// <summary>
    /// Create a configured `Flange &amp; Chorus` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Flange &amp; Chorus` Audio effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateFlangeChorus(CreateFlangeChorusOptions options) => Api.CreateFlangeChorus(new Model.CreateFlangeChorusRequest(dryOut: options.DryOut, invertPhase: options.InvertPhase, modulationDepth: options.ModulationDepth, modulationRate: options.ModulationRate, stereoVoices: options.StereoVoices, voicePhaseChange: options.VoicePhaseChange, voiceSeparationTime: options.VoiceSeparationTime, voices: options.Voices, wetOut: options.WetOut));

    /// <summary>
    /// Create a configured `Gate` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="threshold">Threshold (dB) [range -60..0].</param>
    /// <param name="attack">Attack (ms) [range 0..1000].</param>
    /// <param name="hold">Hold (ms) [range 0..2500].</param>
    /// <param name="release">Release (ms) [range 5..4000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGate(double? threshold, double? attack, double? hold, double? release) =>
        CreateGate(new CreateGateOptions { Threshold = threshold, Attack = attack, Hold = hold, Release = release });

    /// <summary>
    /// Create a configured `Gate` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Gate` Audio effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateGate(CreateGateOptions options) => Api.CreateGate(new Model.CreateGateRequest(attack: options.Attack, hold: options.Hold, release: options.Release, threshold: options.Threshold));

    /// <summary>
    /// Create a configured `High-Low Pass` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="filterOptions">Filter Options (0: High Pass, 1: Low Pass).</param>
    /// <param name="cutoffFrequency">Cutoff Frequency [range 20..20000].</param>
    /// <param name="dryOut">Dry Out [range 0..100].</param>
    /// <param name="wetOut">Wet Out [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateHighLowPass(int? filterOptions, double? cutoffFrequency, double? dryOut, double? wetOut) =>
        CreateHighLowPass(new CreateHighLowPassOptions { FilterOptions = filterOptions, CutoffFrequency = cutoffFrequency, DryOut = dryOut, WetOut = wetOut });

    /// <summary>
    /// Create a configured `High-Low Pass` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `High-Low Pass` Audio effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateHighLowPass(CreateHighLowPassOptions options) => Api.CreateHighLowPass(new Model.CreateHighLowPassRequest(cutoffFrequency: options.CutoffFrequency, dryOut: options.DryOut, filterOptions: options.FilterOptions, wetOut: options.WetOut));

    /// <summary>
    /// Create a configured `Modulator` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="modulationType">Modulation Type (0: Sine, 1: Triangle).</param>
    /// <param name="modulationRate">Modulation Rate [range 0..100].</param>
    /// <param name="modulationDepth">Modulation Depth [range 0..100].</param>
    /// <param name="amplitudeModulation">Amplitude Modulation [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateModulator(int? modulationType, double? modulationRate, double? modulationDepth, double? amplitudeModulation) =>
        CreateModulator(new CreateModulatorOptions { ModulationType = modulationType, ModulationRate = modulationRate, ModulationDepth = modulationDepth, AmplitudeModulation = amplitudeModulation });

    /// <summary>
    /// Create a configured `Modulator` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Modulator` Audio effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateModulator(CreateModulatorOptions options) => Api.CreateModulator(new Model.CreateModulatorRequest(amplitudeModulation: options.AmplitudeModulation, modulationDepth: options.ModulationDepth, modulationRate: options.ModulationRate, modulationType: options.ModulationType));

    /// <summary>
    /// Create a configured `Parametric EQ` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="band1Enable">Band 1 Enabled.</param>
    /// <param name="band1Frequency">Band 1 Frequency [range 20..20000].</param>
    /// <param name="band1Bandwidth">Band 1 Bandwidth [range 1..100].</param>
    /// <param name="band1BoostCut">Band 1 Boost/Cut [range -24..24].</param>
    /// <param name="band2Enable">Band 2 Enabled.</param>
    /// <param name="band2Frequency">Band 2 Frequency [range 20..20000].</param>
    /// <param name="band2Bandwidth">Band 2 Bandwidth [range 1..100].</param>
    /// <param name="band2BoostCut">Band 2 Boost/Cut [range -24..24].</param>
    /// <param name="band3Enable">Band 3 Enabled.</param>
    /// <param name="band3Frequency">Band 3 Frequency [range 20..20000].</param>
    /// <param name="band3Bandwidth">Band 3 Bandwidth [range 1..100].</param>
    /// <param name="band3BoostCut">Band 3 Boost/Cut [range -24..24].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateParametricEQ(bool? band1Enable, double? band1Frequency, double? band1Bandwidth, double? band1BoostCut, bool? band2Enable, double? band2Frequency, double? band2Bandwidth, double? band2BoostCut, bool? band3Enable, double? band3Frequency, double? band3Bandwidth, double? band3BoostCut) =>
        CreateParametricEQ(new CreateParametricEQOptions { Band1Enable = band1Enable, Band1Frequency = band1Frequency, Band1Bandwidth = band1Bandwidth, Band1BoostCut = band1BoostCut, Band2Enable = band2Enable, Band2Frequency = band2Frequency, Band2Bandwidth = band2Bandwidth, Band2BoostCut = band2BoostCut, Band3Enable = band3Enable, Band3Frequency = band3Frequency, Band3Bandwidth = band3Bandwidth, Band3BoostCut = band3BoostCut });

    /// <summary>
    /// Create a configured `Parametric EQ` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Parametric EQ` Audio effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateParametricEQ(CreateParametricEQOptions options) => Api.CreateParametricEQ(new Model.CreateParametricEQRequest(band1Bandwidth: options.Band1Bandwidth, band1BoostCut: options.Band1BoostCut, band1Enable: options.Band1Enable, band1Frequency: options.Band1Frequency, band2Bandwidth: options.Band2Bandwidth, band2BoostCut: options.Band2BoostCut, band2Enable: options.Band2Enable, band2Frequency: options.Band2Frequency, band3Bandwidth: options.Band3Bandwidth, band3BoostCut: options.Band3BoostCut, band3Enable: options.Band3Enable, band3Frequency: options.Band3Frequency));

    /// <summary>
    /// Create a configured `Reverb` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="reverbTime">Reverb Time (milliseconds) [range 1..5000].</param>
    /// <param name="diffusion">Diffusion [range 0..100].</param>
    /// <param name="decay">Decay [range 0..100].</param>
    /// <param name="brightness">Brightness [range 0..100].</param>
    /// <param name="dryOut">Dry Out [range 0..100].</param>
    /// <param name="wetOut">Wet Out [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateReverb(double? reverbTime, double? diffusion, double? decay, double? brightness, double? dryOut, double? wetOut) =>
        CreateReverb(new CreateReverbOptions { ReverbTime = reverbTime, Diffusion = diffusion, Decay = decay, Brightness = brightness, DryOut = dryOut, WetOut = wetOut });

    /// <summary>
    /// Create a configured `Reverb` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Reverb` Audio effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateReverb(CreateReverbOptions options) => Api.CreateReverb(new Model.CreateReverbRequest(brightness: options.Brightness, decay: options.Decay, diffusion: options.Diffusion, dryOut: options.DryOut, reverbTime: options.ReverbTime, wetOut: options.WetOut));

    /// <summary>
    /// Create a configured `Stereo Mixer` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="leftLevel">Left Level [range 0..400].</param>
    /// <param name="rightLevel">Right Level [range 0..400].</param>
    /// <param name="leftPan">Left Pan [range -100..100].</param>
    /// <param name="rightPan">Right Pan [range -100..100].</param>
    /// <param name="invertPhase">Invert Phase.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateStereoMixer(double? leftLevel, double? rightLevel, double? leftPan, double? rightPan, bool? invertPhase) =>
        CreateStereoMixer(new CreateStereoMixerOptions { LeftLevel = leftLevel, RightLevel = rightLevel, LeftPan = leftPan, RightPan = rightPan, InvertPhase = invertPhase });

    /// <summary>
    /// Create a configured `Stereo Mixer` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Stereo Mixer` Audio effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateStereoMixer(CreateStereoMixerOptions options) => Api.CreateStereoMixer(new Model.CreateStereoMixerRequest(invertPhase: options.InvertPhase, leftLevel: options.LeftLevel, leftPan: options.LeftPan, rightLevel: options.RightLevel, rightPan: options.RightPan));

    /// <summary>
    /// Create a configured `Tone` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="waveformOptions">Waveform Options (0: Sine, 1: Triangle, 2: Saw, 3: Square, 4: White Noise).</param>
    /// <param name="frequency1">Frequency 1 [range 0..22000].</param>
    /// <param name="frequency2">Frequency 2 [range 0..22000].</param>
    /// <param name="frequency3">Frequency 3 [range 0..22000].</param>
    /// <param name="frequency4">Frequency 4 [range 0..22000].</param>
    /// <param name="frequency5">Frequency 5 [range 0..22000].</param>
    /// <param name="level">Level [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTone(int? waveformOptions, double? frequency1, double? frequency2, double? frequency3, double? frequency4, double? frequency5, double? level) =>
        CreateTone(new CreateToneOptions { WaveformOptions = waveformOptions, Frequency1 = frequency1, Frequency2 = frequency2, Frequency3 = frequency3, Frequency4 = frequency4, Frequency5 = frequency5, Level = level });

    /// <summary>
    /// Create a configured `Tone` Audio effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Tone` Audio effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTone(CreateToneOptions options) => Api.CreateTone(new Model.CreateToneRequest(frequency1: options.Frequency1, frequency2: options.Frequency2, frequency3: options.Frequency3, frequency4: options.Frequency4, frequency5: options.Frequency5, level: options.Level, waveformOptions: options.WaveformOptions));
}
