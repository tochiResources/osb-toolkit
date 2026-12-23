import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { AudioEffectsAPI } from '../../../../api/effects/AudioEffectsAPI';
import type { Effect } from '../../../../models/effects/Effect';
import type { CreateBackwardsOptions, CreateBassTrebleOptions, CreateCompressorOptions, CreateDelayOptions, CreateDistortionOptions, CreateFlangeChorusOptions, CreateGateOptions, CreateHighLowPassOptions, CreateModulatorOptions, CreateParametricEQOptions, CreateReverbOptions, CreateStereoMixerOptions, CreateToneOptions } from '../../../options';
import { isCreateBackwardsOptions, isCreateBassTrebleOptions, isCreateCompressorOptions, isCreateDelayOptions, isCreateDistortionOptions, isCreateFlangeChorusOptions, isCreateGateOptions, isCreateHighLowPassOptions, isCreateModulatorOptions, isCreateParametricEQOptions, isCreateReverbOptions, isCreateStereoMixerOptions, isCreateToneOptions } from '../../../options';

/**
 * The stateless osbClient `AudioEffects` base client.
 */
export abstract class AudioEffects {
    /** The stateless native bridge configuration resolved by the `AudioEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `AudioEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `AudioEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `AudioEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Create a configured `Backwards` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param swapChannels Swap Channels.
     *
     * @returns The configured effect model
     */
    static createBackwards(swapChannels: boolean | null): Effect;
    /**
     * Create a configured `Backwards` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Backwards` Audio effect.
     *
     * @returns The configured effect model
     */
    static createBackwards(options: CreateBackwardsOptions): Effect;
    /**
     * Create a configured `Backwards` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Backwards` Audio effect.
     *
     * @returns The configured effect model
     */
    static createBackwards(...args: unknown[]): Effect {
        const options: CreateBackwardsOptions =
            args.length === 1 && isCreateBackwardsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ swapChannels: args[0] } as CreateBackwardsOptions)
            : (() => {
                  throw new TypeError(`createBackwards: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AudioEffectsAPI(this.configuration).createBackwards(options));
    }

    /**
     * Create a configured `Bass & Treble` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param bass Bass [range -100..100].
     * @param treble Treble [range -100..100].
     *
     * @returns The configured effect model
     */
    static createBassTreble(bass: number | null, treble: number | null): Effect;
    /**
     * Create a configured `Bass & Treble` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bass & Treble` Audio effect.
     *
     * @returns The configured effect model
     */
    static createBassTreble(options: CreateBassTrebleOptions): Effect;
    /**
     * Create a configured `Bass & Treble` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Bass & Treble` Audio effect.
     *
     * @returns The configured effect model
     */
    static createBassTreble(...args: unknown[]): Effect {
        const options: CreateBassTrebleOptions =
            args.length === 1 && isCreateBassTrebleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ bass: args[0], treble: args[1] } as CreateBassTrebleOptions)
            : (() => {
                  throw new TypeError(`createBassTreble: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AudioEffectsAPI(this.configuration).createBassTreble(options));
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
     * @returns The configured effect model
     */
    static createCompressor(threshold: number | null, ratio: number | null, knee: number | null, attack: number | null, release: number | null, autoRelease: boolean | null, makeupGain: number | null, outputLimit: number | null): Effect;
    /**
     * Create a configured `Compressor` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Compressor` Audio effect.
     *
     * @returns The configured effect model
     */
    static createCompressor(options: CreateCompressorOptions): Effect;
    /**
     * Create a configured `Compressor` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Compressor` Audio effect.
     *
     * @returns The configured effect model
     */
    static createCompressor(...args: unknown[]): Effect {
        const options: CreateCompressorOptions =
            args.length === 1 && isCreateCompressorOptions(args[0])
            ? args[0]
            : args.length === 8
            ? ({ threshold: args[0], ratio: args[1], knee: args[2], attack: args[3], release: args[4], autoRelease: args[5], makeupGain: args[6], outputLimit: args[7] } as CreateCompressorOptions)
            : (() => {
                  throw new TypeError(`createCompressor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AudioEffectsAPI(this.configuration).createCompressor(options));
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
     * @returns The configured effect model
     */
    static createDelay(delayTime: number | null, delayAmount: number | null, feedback: number | null, dryOut: number | null, wetOut: number | null): Effect;
    /**
     * Create a configured `Delay` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Delay` Audio effect.
     *
     * @returns The configured effect model
     */
    static createDelay(options: CreateDelayOptions): Effect;
    /**
     * Create a configured `Delay` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Delay` Audio effect.
     *
     * @returns The configured effect model
     */
    static createDelay(...args: unknown[]): Effect {
        const options: CreateDelayOptions =
            args.length === 1 && isCreateDelayOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ delayTime: args[0], delayAmount: args[1], feedback: args[2], dryOut: args[3], wetOut: args[4] } as CreateDelayOptions)
            : (() => {
                  throw new TypeError(`createDelay: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AudioEffectsAPI(this.configuration).createDelay(options));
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
     * @returns The configured effect model
     */
    static createDistortion(distortionType: number | null, drive: number | null, gain: number | null, mix: number | null, volume: number | null, bitDepth: number | null, downsample: number | null): Effect;
    /**
     * Create a configured `Distortion` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Distortion` Audio effect.
     *
     * @returns The configured effect model
     */
    static createDistortion(options: CreateDistortionOptions): Effect;
    /**
     * Create a configured `Distortion` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Distortion` Audio effect.
     *
     * @returns The configured effect model
     */
    static createDistortion(...args: unknown[]): Effect {
        const options: CreateDistortionOptions =
            args.length === 1 && isCreateDistortionOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ distortionType: args[0], drive: args[1], gain: args[2], mix: args[3], volume: args[4], bitDepth: args[5], downsample: args[6] } as CreateDistortionOptions)
            : (() => {
                  throw new TypeError(`createDistortion: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AudioEffectsAPI(this.configuration).createDistortion(options));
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
     * @returns The configured effect model
     */
    static createFlangeChorus(voiceSeparationTime: number | null, voices: number | null, modulationRate: number | null, modulationDepth: number | null, voicePhaseChange: number | null, invertPhase: boolean | null, stereoVoices: boolean | null, dryOut: number | null, wetOut: number | null): Effect;
    /**
     * Create a configured `Flange & Chorus` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Flange & Chorus` Audio effect.
     *
     * @returns The configured effect model
     */
    static createFlangeChorus(options: CreateFlangeChorusOptions): Effect;
    /**
     * Create a configured `Flange & Chorus` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Flange & Chorus` Audio effect.
     *
     * @returns The configured effect model
     */
    static createFlangeChorus(...args: unknown[]): Effect {
        const options: CreateFlangeChorusOptions =
            args.length === 1 && isCreateFlangeChorusOptions(args[0])
            ? args[0]
            : args.length === 9
            ? ({ voiceSeparationTime: args[0], voices: args[1], modulationRate: args[2], modulationDepth: args[3], voicePhaseChange: args[4], invertPhase: args[5], stereoVoices: args[6], dryOut: args[7], wetOut: args[8] } as CreateFlangeChorusOptions)
            : (() => {
                  throw new TypeError(`createFlangeChorus: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AudioEffectsAPI(this.configuration).createFlangeChorus(options));
    }

    /**
     * Create a configured `Gate` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param threshold Threshold (dB) [range -60..0].
     * @param attack Attack (ms) [range 0..1000].
     * @param hold Hold (ms) [range 0..2500].
     * @param release Release (ms) [range 5..4000].
     *
     * @returns The configured effect model
     */
    static createGate(threshold: number | null, attack: number | null, hold: number | null, release: number | null): Effect;
    /**
     * Create a configured `Gate` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gate` Audio effect.
     *
     * @returns The configured effect model
     */
    static createGate(options: CreateGateOptions): Effect;
    /**
     * Create a configured `Gate` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Gate` Audio effect.
     *
     * @returns The configured effect model
     */
    static createGate(...args: unknown[]): Effect {
        const options: CreateGateOptions =
            args.length === 1 && isCreateGateOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ threshold: args[0], attack: args[1], hold: args[2], release: args[3] } as CreateGateOptions)
            : (() => {
                  throw new TypeError(`createGate: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AudioEffectsAPI(this.configuration).createGate(options));
    }

    /**
     * Create a configured `High-Low Pass` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param filterOptions Filter Options (0: High Pass, 1: Low Pass).
     * @param cutoffFrequency Cutoff Frequency [range 20..20000].
     * @param dryOut Dry Out [range 0..100].
     * @param wetOut Wet Out [range 0..100].
     *
     * @returns The configured effect model
     */
    static createHighLowPass(filterOptions: number | null, cutoffFrequency: number | null, dryOut: number | null, wetOut: number | null): Effect;
    /**
     * Create a configured `High-Low Pass` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `High-Low Pass` Audio effect.
     *
     * @returns The configured effect model
     */
    static createHighLowPass(options: CreateHighLowPassOptions): Effect;
    /**
     * Create a configured `High-Low Pass` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `High-Low Pass` Audio effect.
     *
     * @returns The configured effect model
     */
    static createHighLowPass(...args: unknown[]): Effect {
        const options: CreateHighLowPassOptions =
            args.length === 1 && isCreateHighLowPassOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ filterOptions: args[0], cutoffFrequency: args[1], dryOut: args[2], wetOut: args[3] } as CreateHighLowPassOptions)
            : (() => {
                  throw new TypeError(`createHighLowPass: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AudioEffectsAPI(this.configuration).createHighLowPass(options));
    }

    /**
     * Create a configured `Modulator` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param modulationType Modulation Type (0: Sine, 1: Triangle).
     * @param modulationRate Modulation Rate [range 0..100].
     * @param modulationDepth Modulation Depth [range 0..100].
     * @param amplitudeModulation Amplitude Modulation [range 0..100].
     *
     * @returns The configured effect model
     */
    static createModulator(modulationType: number | null, modulationRate: number | null, modulationDepth: number | null, amplitudeModulation: number | null): Effect;
    /**
     * Create a configured `Modulator` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Modulator` Audio effect.
     *
     * @returns The configured effect model
     */
    static createModulator(options: CreateModulatorOptions): Effect;
    /**
     * Create a configured `Modulator` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Modulator` Audio effect.
     *
     * @returns The configured effect model
     */
    static createModulator(...args: unknown[]): Effect {
        const options: CreateModulatorOptions =
            args.length === 1 && isCreateModulatorOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ modulationType: args[0], modulationRate: args[1], modulationDepth: args[2], amplitudeModulation: args[3] } as CreateModulatorOptions)
            : (() => {
                  throw new TypeError(`createModulator: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AudioEffectsAPI(this.configuration).createModulator(options));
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
     * @returns The configured effect model
     */
    static createParametricEQ(band1Enable: boolean | null, band1Frequency: number | null, band1Bandwidth: number | null, band1BoostCut: number | null, band2Enable: boolean | null, band2Frequency: number | null, band2Bandwidth: number | null, band2BoostCut: number | null, band3Enable: boolean | null, band3Frequency: number | null, band3Bandwidth: number | null, band3BoostCut: number | null): Effect;
    /**
     * Create a configured `Parametric EQ` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Parametric EQ` Audio effect.
     *
     * @returns The configured effect model
     */
    static createParametricEQ(options: CreateParametricEQOptions): Effect;
    /**
     * Create a configured `Parametric EQ` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Parametric EQ` Audio effect.
     *
     * @returns The configured effect model
     */
    static createParametricEQ(...args: unknown[]): Effect {
        const options: CreateParametricEQOptions =
            args.length === 1 && isCreateParametricEQOptions(args[0])
            ? args[0]
            : args.length === 12
            ? ({ band1Enable: args[0], band1Frequency: args[1], band1Bandwidth: args[2], band1BoostCut: args[3], band2Enable: args[4], band2Frequency: args[5], band2Bandwidth: args[6], band2BoostCut: args[7], band3Enable: args[8], band3Frequency: args[9], band3Bandwidth: args[10], band3BoostCut: args[11] } as CreateParametricEQOptions)
            : (() => {
                  throw new TypeError(`createParametricEQ: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AudioEffectsAPI(this.configuration).createParametricEQ(options));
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
     * @returns The configured effect model
     */
    static createReverb(reverbTime: number | null, diffusion: number | null, decay: number | null, brightness: number | null, dryOut: number | null, wetOut: number | null): Effect;
    /**
     * Create a configured `Reverb` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Reverb` Audio effect.
     *
     * @returns The configured effect model
     */
    static createReverb(options: CreateReverbOptions): Effect;
    /**
     * Create a configured `Reverb` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Reverb` Audio effect.
     *
     * @returns The configured effect model
     */
    static createReverb(...args: unknown[]): Effect {
        const options: CreateReverbOptions =
            args.length === 1 && isCreateReverbOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ reverbTime: args[0], diffusion: args[1], decay: args[2], brightness: args[3], dryOut: args[4], wetOut: args[5] } as CreateReverbOptions)
            : (() => {
                  throw new TypeError(`createReverb: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AudioEffectsAPI(this.configuration).createReverb(options));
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
     * @returns The configured effect model
     */
    static createStereoMixer(leftLevel: number | null, rightLevel: number | null, leftPan: number | null, rightPan: number | null, invertPhase: boolean | null): Effect;
    /**
     * Create a configured `Stereo Mixer` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Stereo Mixer` Audio effect.
     *
     * @returns The configured effect model
     */
    static createStereoMixer(options: CreateStereoMixerOptions): Effect;
    /**
     * Create a configured `Stereo Mixer` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Stereo Mixer` Audio effect.
     *
     * @returns The configured effect model
     */
    static createStereoMixer(...args: unknown[]): Effect {
        const options: CreateStereoMixerOptions =
            args.length === 1 && isCreateStereoMixerOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ leftLevel: args[0], rightLevel: args[1], leftPan: args[2], rightPan: args[3], invertPhase: args[4] } as CreateStereoMixerOptions)
            : (() => {
                  throw new TypeError(`createStereoMixer: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AudioEffectsAPI(this.configuration).createStereoMixer(options));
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
     * @returns The configured effect model
     */
    static createTone(waveformOptions: number | null, frequency1: number | null, frequency2: number | null, frequency3: number | null, frequency4: number | null, frequency5: number | null, level: number | null): Effect;
    /**
     * Create a configured `Tone` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tone` Audio effect.
     *
     * @returns The configured effect model
     */
    static createTone(options: CreateToneOptions): Effect;
    /**
     * Create a configured `Tone` Audio effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Tone` Audio effect.
     *
     * @returns The configured effect model
     */
    static createTone(...args: unknown[]): Effect {
        const options: CreateToneOptions =
            args.length === 1 && isCreateToneOptions(args[0])
            ? args[0]
            : args.length === 7
            ? ({ waveformOptions: args[0], frequency1: args[1], frequency2: args[2], frequency3: args[3], frequency4: args[4], frequency5: args[5], level: args[6] } as CreateToneOptions)
            : (() => {
                  throw new TypeError(`createTone: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AudioEffectsAPI(this.configuration).createTone(options));
    }
}
