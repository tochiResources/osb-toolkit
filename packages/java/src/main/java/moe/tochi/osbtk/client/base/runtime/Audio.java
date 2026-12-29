package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.AudioAPI;
import moe.tochi.osbtk.model.FftFrequencyRequest;
import moe.tochi.osbtk.model.FftRequest;
import moe.tochi.osbtk.model.FftResult;
import moe.tochi.osbtk.model.GetFftRequest;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.client.FftFrequencyOptions;
import moe.tochi.osbtk.client.FftOptions;
import moe.tochi.osbtk.client.GetFftOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Audio` base client.
 */
public abstract class Audio implements AutoCloseable {
    private final AudioAPI api;

    /**
     * Creates a Audio base client.
     *
     * @param configuration the client configuration
     * @param api the Audio API
     */
    protected Audio(ApiClient configuration, AudioAPI api) {
        this.clientConfiguration = configuration;
        this.api = api;
    }
    private ClientLease clientLease;
    private boolean clientClosed;

    /**
     * The API client used to construct child clients.
     */
    protected ApiClient clientConfiguration;

    /**
     * Registers the bridge session owned by this client.
     *
     * @param lease the client lease
     */
    protected void initializeClient(ClientLease lease) {
        this.clientLease = lease;
        this.clientConfiguration = lease.apiClient();
    }

    /**
     * Whether this client has been closed.
     *
     * @return true when closed
     */
    public boolean isClosed() {
        return clientClosed;
    }

    /**
     * Releases the native bridge session owned by this client.
     */
    @Override
    public void close() {
        if (clientClosed) {
            return;
        }
        clientClosed = true;
        if (clientLease != null) {
            clientLease.close();
        }
    }

    /**
     * Return the duration of the runtime's loaded audio in milliseconds.
     *
     * @return The loaded audio duration
     */
    public double audioDuration() throws ApiException {
        return api.audioDuration().getAudioDuration();
    }

    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * @param path Path to the audio file.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult fft(String path) throws ApiException {
        return fft(FftOptions.builder().path(path).build());
    }

    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * @param path Path to the audio file.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult fft(String path, FftOptions.Builder options) throws ApiException {
        return fft(options.path(path).build());
    }

    /**
     * Sample FFT magnitudes from a WAV file at a time with the requested bin count.
     *
     * @param options An FFT request against a `.wav` file.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult fft(FftOptions options) throws ApiException {
        return api.fft(new FftRequest()
            .cutoff(options.cutoff)
            .easing(options.easing)
            .floatingPointValues(options.floatingPointValues)
            .frequencyCutoff(options.frequencyCutoff)
            .lengthMultiplier(options.lengthMultiplier)
            .magnitudes(options.magnitudes)
            .path(options.path)
            .splitChannels(options.splitChannels)
            .stretch(options.stretch)
            .time(options.time));
    }

    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).build());
    }

    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).build());
    }

    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, OsbEasing easing) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).build());
    }

    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, GetFftOptions.Builder options) throws ApiException {
        return getFft(options.time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).build());
    }

    /**
     * Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(GetFftOptions options) throws ApiException {
        return api.getFft(new GetFftRequest()
            .cutoff(options.cutoff)
            .easing(options.easing)
            .floatingPointValues(options.floatingPointValues)
            .frequencyCutoff(options.frequencyCutoff)
            .lengthMultiplier(options.lengthMultiplier)
            .magnitudes(options.magnitudes)
            .path(options.path)
            .splitChannels(options.splitChannels)
            .stretch(options.stretch)
            .time(options.time));
    }

    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency() throws ApiException {
        return getFftFrequency(FftFrequencyOptions.builder().build());
    }

    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency(Double customFrequency) throws ApiException {
        return getFftFrequency(FftFrequencyOptions.builder().customFrequency(customFrequency).build());
    }

    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency(Double customFrequency, FftFrequencyOptions.Builder options) throws ApiException {
        return getFftFrequency(options.customFrequency(customFrequency).build());
    }

    /**
     * Return the dominant or custom FFT frequency in hertz.
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency(FftFrequencyOptions options) throws ApiException {
        return api.getFftFrequency(new FftFrequencyRequest()
            .customFrequency(options.customFrequency)
            .path(options.path)).getValue();
    }
}
