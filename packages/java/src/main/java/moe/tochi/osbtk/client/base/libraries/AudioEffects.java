package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.AudioEffectsAPI;
import moe.tochi.osbtk.model.CreateBackwardsRequest;
import moe.tochi.osbtk.model.CreateBassTrebleRequest;
import moe.tochi.osbtk.model.CreateCompressorRequest;
import moe.tochi.osbtk.model.CreateDelayRequest;
import moe.tochi.osbtk.model.CreateDistortionRequest;
import moe.tochi.osbtk.model.CreateFlangeChorusRequest;
import moe.tochi.osbtk.model.CreateGateRequest;
import moe.tochi.osbtk.model.CreateHighLowPassRequest;
import moe.tochi.osbtk.model.CreateModulatorRequest;
import moe.tochi.osbtk.model.CreateParametricEQRequest;
import moe.tochi.osbtk.model.CreateReverbRequest;
import moe.tochi.osbtk.model.CreateStereoMixerRequest;
import moe.tochi.osbtk.model.CreateToneRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.client.CreateBackwardsOptions;
import moe.tochi.osbtk.client.CreateBassTrebleOptions;
import moe.tochi.osbtk.client.CreateCompressorOptions;
import moe.tochi.osbtk.client.CreateDelayOptions;
import moe.tochi.osbtk.client.CreateDistortionOptions;
import moe.tochi.osbtk.client.CreateFlangeChorusOptions;
import moe.tochi.osbtk.client.CreateGateOptions;
import moe.tochi.osbtk.client.CreateHighLowPassOptions;
import moe.tochi.osbtk.client.CreateModulatorOptions;
import moe.tochi.osbtk.client.CreateParametricEQOptions;
import moe.tochi.osbtk.client.CreateReverbOptions;
import moe.tochi.osbtk.client.CreateStereoMixerOptions;
import moe.tochi.osbtk.client.CreateToneOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `AudioEffects` base client.
 */
public abstract class AudioEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `Backwards` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param swapChannels Swap Channels.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBackwards(Boolean swapChannels) throws ApiException {
        return createBackwards(CreateBackwardsOptions.builder().swapChannels(swapChannels).build());
    }

    /**
     * Create a configured `Backwards` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Backwards` Audio effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBackwards(CreateBackwardsOptions options) throws ApiException {
        return new AudioEffectsAPI(configuration()).createBackwards(new CreateBackwardsRequest()
            .swapChannels(options.swapChannels));
    }

    /**
     * Create a configured `Bass & Treble` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param bass Bass [range -100..100].
     * @param treble Treble [range -100..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBassTreble(Double bass, Double treble) throws ApiException {
        return createBassTreble(CreateBassTrebleOptions.builder().bass(bass).treble(treble).build());
    }

    /**
     * Create a configured `Bass & Treble` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bass & Treble` Audio effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createBassTreble(CreateBassTrebleOptions options) throws ApiException {
        return new AudioEffectsAPI(configuration()).createBassTreble(new CreateBassTrebleRequest()
            .bass(options.bass)
            .treble(options.treble));
    }

    /**
     * Create a configured `Compressor` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param threshold Threshold (dB) [range -60..0].
     * @param ratio Ratio (x:1) [range 0.4..30].
     * @param knee Knee (dB) [range 0..30].
     * @param attack Attack (ms) [range 0..400].
     * @param release Release (ms) [range 1..4000].
     * @param autoRelease Auto Release.
     * @param makeupGain Makeup Gain (dB) [range -30..30].
     * @param outputLimit Output Limit (dB) [range -30..0].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCompressor(Double threshold, Double ratio, Double knee, Double attack, Double release, Boolean autoRelease, Double makeupGain, Double outputLimit) throws ApiException {
        return createCompressor(CreateCompressorOptions.builder().threshold(threshold).ratio(ratio).knee(knee).attack(attack).release(release).autoRelease(autoRelease).makeupGain(makeupGain).outputLimit(outputLimit).build());
    }

    /**
     * Create a configured `Compressor` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Compressor` Audio effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createCompressor(CreateCompressorOptions options) throws ApiException {
        return new AudioEffectsAPI(configuration()).createCompressor(new CreateCompressorRequest()
            .attack(options.attack)
            .autoRelease(options.autoRelease)
            .knee(options.knee)
            .makeupGain(options.makeupGain)
            .outputLimit(options.outputLimit)
            .ratio(options.ratio)
            .release(options.release)
            .threshold(options.threshold));
    }

    /**
     * Create a configured `Delay` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param delayTime Delay Time (milliseconds) [range 1..10000].
     * @param delayAmount Delay Amount [range 0..100].
     * @param feedback Feedback [range 0..100].
     * @param dryOut Dry Out [range 0..100].
     * @param wetOut Wet Out [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDelay(Double delayTime, Double delayAmount, Double feedback, Double dryOut, Double wetOut) throws ApiException {
        return createDelay(CreateDelayOptions.builder().delayTime(delayTime).delayAmount(delayAmount).feedback(feedback).dryOut(dryOut).wetOut(wetOut).build());
    }

    /**
     * Create a configured `Delay` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Delay` Audio effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDelay(CreateDelayOptions options) throws ApiException {
        return new AudioEffectsAPI(configuration()).createDelay(new CreateDelayRequest()
            .delayAmount(options.delayAmount)
            .delayTime(options.delayTime)
            .dryOut(options.dryOut)
            .feedback(options.feedback)
            .wetOut(options.wetOut));
    }

    /**
     * Create a configured `Distortion` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param distortionType Type (0: Soft Clip, 1: Hard Clip, 2: Saturation 1, 3: Saturation 2, 4: Tube, 5: Fuzz).
     * @param drive Drive [range 0..100].
     * @param gain Gain [range 0..300].
     * @param mix Mix [range 0..100].
     * @param volume Volume [range 0..100].
     * @param bitDepth Resolution (bit) [range 1..24].
     * @param downsample Downsample (x) [range 1..64].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDistortion(Long distortionType, Double drive, Double gain, Double mix, Double volume, Double bitDepth, Double downsample) throws ApiException {
        return createDistortion(CreateDistortionOptions.builder().distortionType(distortionType).drive(drive).gain(gain).mix(mix).volume(volume).bitDepth(bitDepth).downsample(downsample).build());
    }

    /**
     * Create a configured `Distortion` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Distortion` Audio effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createDistortion(CreateDistortionOptions options) throws ApiException {
        return new AudioEffectsAPI(configuration()).createDistortion(new CreateDistortionRequest()
            .bitDepth(options.bitDepth)
            .distortionType(options.distortionType)
            .downsample(options.downsample)
            .drive(options.drive)
            .gain(options.gain)
            .mix(options.mix)
            .volume(options.volume));
    }

    /**
     * Create a configured `Flange & Chorus` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param voiceSeparationTime Voice Separation Time (ms) [range 0..100].
     * @param voices Voices [range 1..8].
     * @param modulationRate Modulation Rate [range 0..10].
     * @param modulationDepth Modulation Depth [range 0..100].
     * @param voicePhaseChange Voice Phase Change.
     * @param invertPhase Invert Phase.
     * @param stereoVoices Stereo Voices.
     * @param dryOut Dry Out [range 0..100].
     * @param wetOut Wet Out [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFlangeChorus(Double voiceSeparationTime, Double voices, Double modulationRate, Double modulationDepth, Double voicePhaseChange, Boolean invertPhase, Boolean stereoVoices, Double dryOut, Double wetOut) throws ApiException {
        return createFlangeChorus(CreateFlangeChorusOptions.builder().voiceSeparationTime(voiceSeparationTime).voices(voices).modulationRate(modulationRate).modulationDepth(modulationDepth).voicePhaseChange(voicePhaseChange).invertPhase(invertPhase).stereoVoices(stereoVoices).dryOut(dryOut).wetOut(wetOut).build());
    }

    /**
     * Create a configured `Flange & Chorus` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Flange & Chorus` Audio effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createFlangeChorus(CreateFlangeChorusOptions options) throws ApiException {
        return new AudioEffectsAPI(configuration()).createFlangeChorus(new CreateFlangeChorusRequest()
            .dryOut(options.dryOut)
            .invertPhase(options.invertPhase)
            .modulationDepth(options.modulationDepth)
            .modulationRate(options.modulationRate)
            .stereoVoices(options.stereoVoices)
            .voicePhaseChange(options.voicePhaseChange)
            .voiceSeparationTime(options.voiceSeparationTime)
            .voices(options.voices)
            .wetOut(options.wetOut));
    }

    /**
     * Create a configured `Gate` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param threshold Threshold (dB) [range -60..0].
     * @param attack Attack (ms) [range 0..1000].
     * @param hold Hold (ms) [range 0..2500].
     * @param release Release (ms) [range 5..4000].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGate(Double threshold, Double attack, Double hold, Double release) throws ApiException {
        return createGate(CreateGateOptions.builder().threshold(threshold).attack(attack).hold(hold).release(release).build());
    }

    /**
     * Create a configured `Gate` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gate` Audio effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createGate(CreateGateOptions options) throws ApiException {
        return new AudioEffectsAPI(configuration()).createGate(new CreateGateRequest()
            .attack(options.attack)
            .hold(options.hold)
            .release(options.release)
            .threshold(options.threshold));
    }

    /**
     * Create a configured `High-Low Pass` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param filterOptions Filter Options (0: High Pass, 1: Low Pass).
     * @param cutoffFrequency Cutoff Frequency [range 20..20000].
     * @param dryOut Dry Out [range 0..100].
     * @param wetOut Wet Out [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createHighLowPass(Long filterOptions, Double cutoffFrequency, Double dryOut, Double wetOut) throws ApiException {
        return createHighLowPass(CreateHighLowPassOptions.builder().filterOptions(filterOptions).cutoffFrequency(cutoffFrequency).dryOut(dryOut).wetOut(wetOut).build());
    }

    /**
     * Create a configured `High-Low Pass` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `High-Low Pass` Audio effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createHighLowPass(CreateHighLowPassOptions options) throws ApiException {
        return new AudioEffectsAPI(configuration()).createHighLowPass(new CreateHighLowPassRequest()
            .cutoffFrequency(options.cutoffFrequency)
            .dryOut(options.dryOut)
            .filterOptions(options.filterOptions)
            .wetOut(options.wetOut));
    }

    /**
     * Create a configured `Modulator` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param modulationType Modulation Type (0: Sine, 1: Triangle).
     * @param modulationRate Modulation Rate [range 0..100].
     * @param modulationDepth Modulation Depth [range 0..100].
     * @param amplitudeModulation Amplitude Modulation [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createModulator(Long modulationType, Double modulationRate, Double modulationDepth, Double amplitudeModulation) throws ApiException {
        return createModulator(CreateModulatorOptions.builder().modulationType(modulationType).modulationRate(modulationRate).modulationDepth(modulationDepth).amplitudeModulation(amplitudeModulation).build());
    }

    /**
     * Create a configured `Modulator` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Modulator` Audio effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createModulator(CreateModulatorOptions options) throws ApiException {
        return new AudioEffectsAPI(configuration()).createModulator(new CreateModulatorRequest()
            .amplitudeModulation(options.amplitudeModulation)
            .modulationDepth(options.modulationDepth)
            .modulationRate(options.modulationRate)
            .modulationType(options.modulationType));
    }

    /**
     * Create a configured `Parametric EQ` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param band1Enable Band 1 Enabled.
     * @param band1Frequency Band 1 Frequency [range 20..20000].
     * @param band1Bandwidth Band 1 Bandwidth [range 1..100].
     * @param band1BoostCut Band 1 Boost/Cut [range -24..24].
     * @param band2Enable Band 2 Enabled.
     * @param band2Frequency Band 2 Frequency [range 20..20000].
     * @param band2Bandwidth Band 2 Bandwidth [range 1..100].
     * @param band2BoostCut Band 2 Boost/Cut [range -24..24].
     * @param band3Enable Band 3 Enabled.
     * @param band3Frequency Band 3 Frequency [range 20..20000].
     * @param band3Bandwidth Band 3 Bandwidth [range 1..100].
     * @param band3BoostCut Band 3 Boost/Cut [range -24..24].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createParametricEQ(Boolean band1Enable, Double band1Frequency, Double band1Bandwidth, Double band1BoostCut, Boolean band2Enable, Double band2Frequency, Double band2Bandwidth, Double band2BoostCut, Boolean band3Enable, Double band3Frequency, Double band3Bandwidth, Double band3BoostCut) throws ApiException {
        return createParametricEQ(CreateParametricEQOptions.builder().band1Enable(band1Enable).band1Frequency(band1Frequency).band1Bandwidth(band1Bandwidth).band1BoostCut(band1BoostCut).band2Enable(band2Enable).band2Frequency(band2Frequency).band2Bandwidth(band2Bandwidth).band2BoostCut(band2BoostCut).band3Enable(band3Enable).band3Frequency(band3Frequency).band3Bandwidth(band3Bandwidth).band3BoostCut(band3BoostCut).build());
    }

    /**
     * Create a configured `Parametric EQ` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Parametric EQ` Audio effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createParametricEQ(CreateParametricEQOptions options) throws ApiException {
        return new AudioEffectsAPI(configuration()).createParametricEQ(new CreateParametricEQRequest()
            .band1Bandwidth(options.band1Bandwidth)
            .band1BoostCut(options.band1BoostCut)
            .band1Enable(options.band1Enable)
            .band1Frequency(options.band1Frequency)
            .band2Bandwidth(options.band2Bandwidth)
            .band2BoostCut(options.band2BoostCut)
            .band2Enable(options.band2Enable)
            .band2Frequency(options.band2Frequency)
            .band3Bandwidth(options.band3Bandwidth)
            .band3BoostCut(options.band3BoostCut)
            .band3Enable(options.band3Enable)
            .band3Frequency(options.band3Frequency));
    }

    /**
     * Create a configured `Reverb` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param reverbTime Reverb Time (milliseconds) [range 1..5000].
     * @param diffusion Diffusion [range 0..100].
     * @param decay Decay [range 0..100].
     * @param brightness Brightness [range 0..100].
     * @param dryOut Dry Out [range 0..100].
     * @param wetOut Wet Out [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createReverb(Double reverbTime, Double diffusion, Double decay, Double brightness, Double dryOut, Double wetOut) throws ApiException {
        return createReverb(CreateReverbOptions.builder().reverbTime(reverbTime).diffusion(diffusion).decay(decay).brightness(brightness).dryOut(dryOut).wetOut(wetOut).build());
    }

    /**
     * Create a configured `Reverb` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Reverb` Audio effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createReverb(CreateReverbOptions options) throws ApiException {
        return new AudioEffectsAPI(configuration()).createReverb(new CreateReverbRequest()
            .brightness(options.brightness)
            .decay(options.decay)
            .diffusion(options.diffusion)
            .dryOut(options.dryOut)
            .reverbTime(options.reverbTime)
            .wetOut(options.wetOut));
    }

    /**
     * Create a configured `Stereo Mixer` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param leftLevel Left Level [range 0..400].
     * @param rightLevel Right Level [range 0..400].
     * @param leftPan Left Pan [range -100..100].
     * @param rightPan Right Pan [range -100..100].
     * @param invertPhase Invert Phase.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createStereoMixer(Double leftLevel, Double rightLevel, Double leftPan, Double rightPan, Boolean invertPhase) throws ApiException {
        return createStereoMixer(CreateStereoMixerOptions.builder().leftLevel(leftLevel).rightLevel(rightLevel).leftPan(leftPan).rightPan(rightPan).invertPhase(invertPhase).build());
    }

    /**
     * Create a configured `Stereo Mixer` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Stereo Mixer` Audio effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createStereoMixer(CreateStereoMixerOptions options) throws ApiException {
        return new AudioEffectsAPI(configuration()).createStereoMixer(new CreateStereoMixerRequest()
            .invertPhase(options.invertPhase)
            .leftLevel(options.leftLevel)
            .leftPan(options.leftPan)
            .rightLevel(options.rightLevel)
            .rightPan(options.rightPan));
    }

    /**
     * Create a configured `Tone` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param waveformOptions Waveform Options (0: Sine, 1: Triangle, 2: Saw, 3: Square, 4: White Noise).
     * @param frequency1 Frequency 1 [range 0..22000].
     * @param frequency2 Frequency 2 [range 0..22000].
     * @param frequency3 Frequency 3 [range 0..22000].
     * @param frequency4 Frequency 4 [range 0..22000].
     * @param frequency5 Frequency 5 [range 0..22000].
     * @param level Level [range 0..100].
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTone(Long waveformOptions, Double frequency1, Double frequency2, Double frequency3, Double frequency4, Double frequency5, Double level) throws ApiException {
        return createTone(CreateToneOptions.builder().waveformOptions(waveformOptions).frequency1(frequency1).frequency2(frequency2).frequency3(frequency3).frequency4(frequency4).frequency5(frequency5).level(level).build());
    }

    /**
     * Create a configured `Tone` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tone` Audio effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTone(CreateToneOptions options) throws ApiException {
        return new AudioEffectsAPI(configuration()).createTone(new CreateToneRequest()
            .frequency1(options.frequency1)
            .frequency2(options.frequency2)
            .frequency3(options.frequency3)
            .frequency4(options.frequency4)
            .frequency5(options.frequency5)
            .level(options.level)
            .waveformOptions(options.waveformOptions));
    }
}
