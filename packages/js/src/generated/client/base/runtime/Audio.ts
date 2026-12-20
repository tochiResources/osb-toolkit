import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../bridge';
import type { AudioAPI } from '../../../api/audio/AudioAPI';
import type { FftResult } from '../../../models/api/audio/FftResult';
import type { OsbEasing } from '../../../models/easing/OsbEasing';
import { AudioDurationResultFromJSON } from '../../../models/api/audio/AudioDurationResult';
import { FftFrequencyRequestToJSON } from '../../../models/api/audio/FftFrequencyRequest';
import { FftRequestToJSON } from '../../../models/api/audio/FftRequest';
import { FftResultFromJSON } from '../../../models/api/audio/FftResult';
import { GetFftRequestToJSON } from '../../../models/api/audio/GetFftRequest';
import { ScalarResultFromJSON } from '../../../models/api/core/ScalarResult';
import type { FftFrequencyOptions, FftOptions, GetFftOptions } from '../../options';
import { isFftFrequencyOptions, isFftOptions, isGetFftOptions } from '../../options';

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
     * Return the duration of the runtime's loaded audio in milliseconds.
     *
     * Synchronous variant of `audioDuration`.
     *
     * @returns The loaded audio duration
     */
    audioDurationSync(): number {
        return (syncBridgeCall(this.configuration, 'Audio.audioDuration', {}, AudioDurationResultFromJSON)).audioDuration;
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
     * @param options The remaining options (`cutoff`, `easing`, `floatingPointValues`, `frequencyCutoff`, `lengthMultiplier`, `magnitudes`, `splitChannels`, `stretch`, `time`).
     *
     * @returns The FFT magnitudes
     */
    async fft(path: string, options?: Omit<FftOptions, 'path'>): Promise<FftResult>;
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
    async fft(...args: unknown[]): Promise<FftResult> {
        const options: FftOptions =
            args.length === 1 && isFftOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as FftOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), path: args[0] } as FftOptions)
            : (() => {
                  throw new TypeError(`fft: unsupported arguments`);
              })();
        return this.api.fft(options);
    }

    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * Synchronous variant of `fft`.
     *
     * @param path Path to the audio file.
     *
     * @returns The FFT magnitudes
     */
    fftSync(path: string): FftResult;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * Synchronous variant of `fft`.
     *
     * @param path Path to the audio file.
     * @param options The remaining options (`cutoff`, `easing`, `floatingPointValues`, `frequencyCutoff`, `lengthMultiplier`, `magnitudes`, `splitChannels`, `stretch`, `time`).
     *
     * @returns The FFT magnitudes
     */
    fftSync(path: string, options?: Omit<FftOptions, 'path'>): FftResult;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * Synchronous variant of `fft`.
     *
     * @param options An FFT request against a `.wav` file.
     *
     * @returns The FFT magnitudes
     */
    fftSync(options: FftOptions): FftResult;
    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * Synchronous variant of `fft`.
     *
     * @param options An FFT request against a `.wav` file.
     *
     * @returns The FFT magnitudes
     */
    fftSync(...args: unknown[]): FftResult {
        const options: FftOptions =
            args.length === 1 && isFftOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as FftOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), path: args[0] } as FftOptions)
            : (() => {
                  throw new TypeError(`fft: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Audio.fft', FftRequestToJSON(options), FftResultFromJSON);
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
     * @param options The remaining options (`floatingPointValues`, `frequencyCutoff`, `lengthMultiplier`, `path`, `splitChannels`, `stretch`).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, options?: Omit<GetFftOptions, 'time' | 'magnitudes' | 'cutoff' | 'easing'>): Promise<FftResult>;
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
    async getFft(...args: unknown[]): Promise<FftResult> {
        const options: GetFftOptions =
            args.length === 1 && isGetFftOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ time: args[0], magnitudes: args[1] } as GetFftOptions)
            : args.length === 3
            ? ({ time: args[0], magnitudes: args[1], cutoff: args[2] } as GetFftOptions)
            : args.length === 4
            ? ({ time: args[0], magnitudes: args[1], cutoff: args[2], easing: args[3] } as GetFftOptions)
            : args.length === 5
            ? ({ ...(args[4] as object | undefined), time: args[0], magnitudes: args[1], cutoff: args[2], easing: args[3] } as GetFftOptions)
            : (() => {
                  throw new TypeError(`getFft: unsupported arguments`);
              })();
        return this.api.getFft(options);
    }

    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * Synchronous variant of `getFft`.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     *
     * @returns The FFT magnitudes
     */
    getFftSync(time: number, magnitudes: number): FftResult;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * Synchronous variant of `getFft`.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     *
     * @returns The FFT magnitudes
     */
    getFftSync(time: number, magnitudes: number, cutoff: number | null): FftResult;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * Synchronous variant of `getFft`.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     *
     * @returns The FFT magnitudes
     */
    getFftSync(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null): FftResult;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * Synchronous variant of `getFft`.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param options The remaining options (`floatingPointValues`, `frequencyCutoff`, `lengthMultiplier`, `path`, `splitChannels`, `stretch`).
     *
     * @returns The FFT magnitudes
     */
    getFftSync(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, options?: Omit<GetFftOptions, 'time' | 'magnitudes' | 'cutoff' | 'easing'>): FftResult;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * Synchronous variant of `getFft`.
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @returns The FFT magnitudes
     */
    getFftSync(options: GetFftOptions): FftResult;
    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * Synchronous variant of `getFft`.
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @returns The FFT magnitudes
     */
    getFftSync(...args: unknown[]): FftResult {
        const options: GetFftOptions =
            args.length === 1 && isGetFftOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ time: args[0], magnitudes: args[1] } as GetFftOptions)
            : args.length === 3
            ? ({ time: args[0], magnitudes: args[1], cutoff: args[2] } as GetFftOptions)
            : args.length === 4
            ? ({ time: args[0], magnitudes: args[1], cutoff: args[2], easing: args[3] } as GetFftOptions)
            : args.length === 5
            ? ({ ...(args[4] as object | undefined), time: args[0], magnitudes: args[1], cutoff: args[2], easing: args[3] } as GetFftOptions)
            : (() => {
                  throw new TypeError(`getFft: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Audio.getFft', GetFftRequestToJSON(options), FftResultFromJSON);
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
     * @param options The remaining options (`path`).
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(customFrequency: number | null, options?: Omit<FftFrequencyOptions, 'customFrequency'>): Promise<number>;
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
    async getFftFrequency(...args: unknown[]): Promise<number> {
        const options: FftFrequencyOptions =
            args.length === 1 && isFftFrequencyOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as FftFrequencyOptions)
            : args.length === 1
            ? ({ customFrequency: args[0] } as FftFrequencyOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), customFrequency: args[0] } as FftFrequencyOptions)
            : (() => {
                  throw new TypeError(`getFftFrequency: unsupported arguments`);
              })();
        return (await this.api.getFftFrequency(options)).value;
    }

    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * Synchronous variant of `getFftFrequency`.
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequencySync(): number;
    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * Synchronous variant of `getFftFrequency`.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequencySync(customFrequency: number | null): number;
    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * Synchronous variant of `getFftFrequency`.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     * @param options The remaining options (`path`).
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequencySync(customFrequency: number | null, options?: Omit<FftFrequencyOptions, 'customFrequency'>): number;
    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * Synchronous variant of `getFftFrequency`.
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequencySync(options: FftFrequencyOptions): number;
    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * Synchronous variant of `getFftFrequency`.
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @returns The FFT frequency in hertz
     */
    getFftFrequencySync(...args: unknown[]): number {
        const options: FftFrequencyOptions =
            args.length === 1 && isFftFrequencyOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as FftFrequencyOptions)
            : args.length === 1
            ? ({ customFrequency: args[0] } as FftFrequencyOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), customFrequency: args[0] } as FftFrequencyOptions)
            : (() => {
                  throw new TypeError(`getFftFrequency: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Audio.getFftFrequency', FftFrequencyRequestToJSON(options), ScalarResultFromJSON)).value;
    }
}
