import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import type { AudioAPI } from '../../../../api/audio/AudioAPI';
import type { FftResult } from '../../../../models/api/audio/FftResult';
import type { OsbEasing } from '../../../../models/easing/OsbEasing';
import type { FftFrequencyOptions, FftOptions, GetFftOptions } from '../../../options';
import { isFftFrequencyOptions, isFftOptions, isGetFftOptions } from '../../../options';

/**
 * The abstract osbClient `Audio` base client.
 */
export abstract class Audio implements Disposable {
    /** Creates a new `Audio` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: AudioAPI
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /**
     * Return the duration of the runtime's loaded audio in milliseconds.
     *
     * @returns The loaded audio duration
     */
    async audioDuration(): Promise<number> {
        return (await this.api.audioDuration()).audioDuration;
    }

    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * @param path Path to the audio file.
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * @param path Path to the audio file.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, cutoff: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * @param path Path to the audio file.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, cutoff: number | null, easing: OsbEasing | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * @param path Path to the audio file.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * @param path Path to the audio file.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz.
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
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
    async fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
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
    async fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, magnitudes: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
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
    async fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, magnitudes: number | null, splitChannels: boolean | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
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
    async fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, magnitudes: number | null, splitChannels: boolean | null, stretch: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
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
    async fft(path: string, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, magnitudes: number | null, splitChannels: boolean | null, stretch: number | null, time: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * @param options An FFT request against a `.wav` file.
     *
     * @returns The FFT magnitudes
     */
    async fft(options: FftOptions): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * @param options An FFT request against a `.wav` file.
     *
     * @returns The FFT magnitudes
     */
    async fft(optionsOrPath?: FftOptions | string, cutoff?: number | null, easing?: OsbEasing | null, floatingPointValues?: number | null, frequencyCutoff?: number | null, lengthMultiplier?: number | null, magnitudes?: number | null, splitChannels?: boolean | null, stretch?: number | null, time?: number | null): Promise<FftResult> {
        const options: FftOptions = isFftOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath, cutoff: cutoff, easing: easing, floatingPointValues: floatingPointValues, frequencyCutoff: frequencyCutoff, lengthMultiplier: lengthMultiplier, magnitudes: magnitudes, splitChannels: splitChannels, stretch: stretch, time: time } as FftOptions);
        return this.api.fft(options);
    }

    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null, stretch: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @returns The FFT magnitudes
     */
    async getFft(options: GetFftOptions): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @returns The FFT magnitudes
     */
    async getFft(optionsOrTime?: GetFftOptions | number, magnitudes?: number, cutoff?: number | null, easing?: OsbEasing | null, floatingPointValues?: number | null, frequencyCutoff?: number | null, lengthMultiplier?: number | null, path?: string | null, splitChannels?: boolean | null, stretch?: number | null): Promise<FftResult> {
        const options: GetFftOptions = isGetFftOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime, magnitudes: magnitudes, cutoff: cutoff, easing: easing, floatingPointValues: floatingPointValues, frequencyCutoff: frequencyCutoff, lengthMultiplier: lengthMultiplier, path: path, splitChannels: splitChannels, stretch: stretch } as GetFftOptions);
        return this.api.getFft(options);
    }

    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(): Promise<number>;
    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(customFrequency: number | null): Promise<number>;
    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     * @param path Optional audio path (relative to the mapset root) to inspect.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(customFrequency: number | null, path: string | null): Promise<number>;
    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(options: FftFrequencyOptions): Promise<number>;
    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(optionsOrCustomFrequency?: FftFrequencyOptions | number | null, path?: string | null): Promise<number> {
        const options: FftFrequencyOptions = isFftFrequencyOptions(optionsOrCustomFrequency)
            ? optionsOrCustomFrequency
            : ({ customFrequency: optionsOrCustomFrequency, path: path } as FftFrequencyOptions);
        return (await this.api.getFftFrequency(options)).value;
    }
}
