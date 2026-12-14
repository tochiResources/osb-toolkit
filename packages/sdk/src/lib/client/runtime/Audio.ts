import { AudioAPI } from '../../api/AudioAPI';
import type { Easing } from '../../models/Easing';
import type { FftResult } from '../../models/FftResult';
import type { FftFrequencyOptions, FftOptions, GetFftOptions } from '../options';
import { isFftFrequencyOptions, isFftOptions, isGetFftOptions } from '../options';

/**
 * The clean `Audio` client.
 */
export class Audio {
    constructor(private readonly api: AudioAPI) {}

    static instanceOf(value: unknown): value is Audio {
        return value instanceof Audio;
    }

    /**
     * Calls the Audio.audioDuration bridge operation.
     *
     * @returns The loaded audio duration
     */
    async audioDuration(): Promise<number> {
        return (await this.api.audioDuration()).audioDuration;
    }

    /**
     * An FFT request against a `.wav` file.
     *
     * @param path Path to the audio file.
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string): Promise<FftResult>;
    /**
     * An FFT request against a `.wav` file.
     *
     * @param path Path to the audio file.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, cutoff: number | null): Promise<FftResult>;
    /**
     * An FFT request against a `.wav` file.
     *
     * @param path Path to the audio file.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, cutoff: number | null, easing: Easing | null): Promise<FftResult>;
    /**
     * An FFT request against a `.wav` file.
     *
     * @param path Path to the audio file.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null): Promise<FftResult>;
    /**
     * An FFT request against a `.wav` file.
     *
     * @param path Path to the audio file.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz.
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null): Promise<FftResult>;
    /**
     * An FFT request against a `.wav` file.
     *
     * @param path Path to the audio file.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz.
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null): Promise<FftResult>;
    /**
     * An FFT request against a `.wav` file.
     *
     * @param path Path to the audio file.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz.
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param magnitudes Number of frequency bins.
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, magnitudes: number | null): Promise<FftResult>;
    /**
     * An FFT request against a `.wav` file.
     *
     * @param path Path to the audio file.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz.
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param magnitudes Number of frequency bins.
     * @param splitChannels Whether to duplicate each bin into separate channel values.
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, magnitudes: number | null, splitChannels: boolean | null): Promise<FftResult>;
    /**
     * An FFT request against a `.wav` file.
     *
     * @param path Path to the audio file.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz.
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param magnitudes Number of frequency bins.
     * @param splitChannels Whether to duplicate each bin into separate channel values.
     * @param stretch Spectrum stretch factor (1.0 by default).
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, magnitudes: number | null, splitChannels: boolean | null, stretch: number | null): Promise<FftResult>;
    /**
     * An FFT request against a `.wav` file.
     *
     * @param path Path to the audio file.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz.
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param magnitudes Number of frequency bins.
     * @param splitChannels Whether to duplicate each bin into separate channel values.
     * @param stretch Spectrum stretch factor (1.0 by default).
     * @param time Sample time in milliseconds.
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, magnitudes: number | null, splitChannels: boolean | null, stretch: number | null, time: number | null): Promise<FftResult>;
    /**
     * An FFT request against a `.wav` file.
     *
     * @param options An FFT request against a `.wav` file.
     *
     * @returns The FFT magnitudes
     */
    async fft(options: FftOptions): Promise<FftResult>;
    async fft(optionsOrPath?: FftOptions | string, cutoff?: number | null, easing?: Easing | null, floatingPointValues?: number | null, frequencyCutoff?: number | null, lengthMultiplier?: number | null, magnitudes?: number | null, splitChannels?: boolean | null, stretch?: number | null, time?: number | null): Promise<FftResult> {
        const options: FftOptions = isFftOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath, cutoff: cutoff, easing: easing, floatingPointValues: floatingPointValues, frequencyCutoff: frequencyCutoff, lengthMultiplier: lengthMultiplier, magnitudes: magnitudes, splitChannels: splitChannels, stretch: stretch, time: time } as FftOptions);
        return this.api.fft(options);
    }

    /**
     * An FFT request against the runtime's loaded audio.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number): Promise<FftResult>;
    /**
     * An FFT request against the runtime's loaded audio.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null): Promise<FftResult>;
    /**
     * An FFT request against the runtime's loaded audio.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null): Promise<FftResult>;
    /**
     * An FFT request against the runtime's loaded audio.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null): Promise<FftResult>;
    /**
     * An FFT request against the runtime's loaded audio.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null): Promise<FftResult>;
    /**
     * An FFT request against the runtime's loaded audio.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null): Promise<FftResult>;
    /**
     * An FFT request against the runtime's loaded audio.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null): Promise<FftResult>;
    /**
     * An FFT request against the runtime's loaded audio.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     * @param splitChannels Whether to duplicate each bin into separate channel values.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null): Promise<FftResult>;
    /**
     * An FFT request against the runtime's loaded audio.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     * @param splitChannels Whether to duplicate each bin into separate channel values.
     * @param stretch Spectrum stretch factor (1.0 by default).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null, stretch: number | null): Promise<FftResult>;
    /**
     * An FFT request against the runtime's loaded audio.
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @returns The FFT magnitudes
     */
    async getFft(options: GetFftOptions): Promise<FftResult>;
    async getFft(optionsOrTime?: GetFftOptions | number, magnitudes?: number, cutoff?: number | null, easing?: Easing | null, floatingPointValues?: number | null, frequencyCutoff?: number | null, lengthMultiplier?: number | null, path?: string | null, splitChannels?: boolean | null, stretch?: number | null): Promise<FftResult> {
        const options: GetFftOptions = isGetFftOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime, magnitudes: magnitudes, cutoff: cutoff, easing: easing, floatingPointValues: floatingPointValues, frequencyCutoff: frequencyCutoff, lengthMultiplier: lengthMultiplier, path: path, splitChannels: splitChannels, stretch: stretch } as GetFftOptions);
        return this.api.getFft(options);
    }

    /**
     * Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(): Promise<number>;
    /**
     * Query the FFT frequency for an audio path or custom override.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(customFrequency: number | null): Promise<number>;
    /**
     * Query the FFT frequency for an audio path or custom override.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     * @param path Optional audio path (relative to the mapset root) to inspect.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(customFrequency: number | null, path: string | null): Promise<number>;
    /**
     * Query the FFT frequency for an audio path or custom override.
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(options: FftFrequencyOptions): Promise<number>;
    async getFftFrequency(optionsOrCustomFrequency?: FftFrequencyOptions | number | null, path?: string | null): Promise<number> {
        const options: FftFrequencyOptions = isFftFrequencyOptions(optionsOrCustomFrequency)
            ? optionsOrCustomFrequency
            : ({ customFrequency: optionsOrCustomFrequency, path: path } as FftFrequencyOptions);
        return (await this.api.getFftFrequency(options)).value;
    }
}
