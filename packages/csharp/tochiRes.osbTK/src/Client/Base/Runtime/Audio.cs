#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Audio` base client.
/// </summary>
public abstract class Audio : IDisposable
{
    private readonly AudioAPI api;

    /// <summary>
    /// Creates a new abstract `Audio` base client.
    /// </summary>
    protected Audio(Configuration configuration, AudioAPI api)
    {
        ClientConfiguration = configuration;
        this.api = api;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; set; }

    /// <summary>
    /// Whether <see cref="Dispose"/> has released this client's native bridge.
    /// </summary>
    public bool IsDisposed { get; private set; }

    /// <summary>
    /// Registers the bridge session owned by this client.
    /// </summary>
    protected void InitializeClient(Configuration configuration, IDisposable lifetime)
    {
        ClientConfiguration = configuration;
        _clientLifetime = lifetime;
    }

    /// <summary>
    /// Releases the client's native bridge.
    /// </summary>
    public virtual void Dispose()
    {
        if (IsDisposed)
        {
            return;
        }
        IsDisposed = true;
        _clientLifetime?.Dispose();
        _clientLifetime = null!;
        GC.SuppressFinalize(this);
    }

    /// <summary>
    /// Return the duration of the runtime's loaded audio in milliseconds.
    /// </summary>
    /// <returns>The loaded audio duration</returns>
    public double AudioDuration() => api.AudioDuration().AudioDuration;

    /// <summary>
    /// Sample FFT magnitudes from a WAV file at a time with the requested bin count.
    /// </summary>
    /// <param name="path">Path to the audio file.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(string path) =>
        this.Fft(new FftOptions { Path = path });

    /// <summary>
    /// Sample FFT magnitudes from a WAV file at a time with the requested bin count.
    /// </summary>
    /// <param name="path">Path to the audio file.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(string path, FftOptions options)
    {
        options.Path = path;
        return this.Fft(options);
    }

    /// <summary>
    /// Sample FFT magnitudes from a WAV file at a time with the requested bin count.
    /// </summary>
    /// <param name="options">An FFT request against a `.wav` file.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(FftOptions options) => api.Fft(new Model.FftRequest(cutoff: options.Cutoff, easing: options.Easing, floatingPointValues: options.FloatingPointValues, frequencyCutoff: options.FrequencyCutoff, lengthMultiplier: options.LengthMultiplier, magnitudes: options.Magnitudes, path: options.Path, splitChannels: options.SplitChannels, stretch: options.Stretch, time: options.Time));

    /// <summary>
    /// Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
    /// </summary>
    /// <param name="time">Sample time in milliseconds.</param>
    /// <param name="magnitudes">Number of frequency bins.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double time, int magnitudes) =>
        this.GetFft(new GetFftOptions { Time = time, Magnitudes = magnitudes });

    /// <summary>
    /// Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
    /// </summary>
    /// <param name="time">Sample time in milliseconds.</param>
    /// <param name="magnitudes">Number of frequency bins.</param>
    /// <param name="cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double time, int magnitudes, double? cutoff) =>
        this.GetFft(new GetFftOptions { Time = time, Magnitudes = magnitudes, Cutoff = cutoff });

    /// <summary>
    /// Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
    /// </summary>
    /// <param name="time">Sample time in milliseconds.</param>
    /// <param name="magnitudes">Number of frequency bins.</param>
    /// <param name="cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="easing">The easing applied across the bins.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double time, int magnitudes, double? cutoff, Model.OsbEasing? easing) =>
        this.GetFft(new GetFftOptions { Time = time, Magnitudes = magnitudes, Cutoff = cutoff, Easing = easing });

    /// <summary>
    /// Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
    /// </summary>
    /// <param name="time">Sample time in milliseconds.</param>
    /// <param name="magnitudes">Number of frequency bins.</param>
    /// <param name="cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="easing">The easing applied across the bins.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double time, int magnitudes, double? cutoff, Model.OsbEasing? easing, GetFftOptions options)
    {
        options.Time = time;
        options.Magnitudes = magnitudes;
        options.Cutoff = cutoff;
        options.Easing = easing;
        return this.GetFft(options);
    }

    /// <summary>
    /// Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
    /// </summary>
    /// <param name="options">An FFT request against the runtime's loaded audio.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(GetFftOptions options) => api.GetFft(new Model.GetFftRequest(cutoff: options.Cutoff, easing: options.Easing, floatingPointValues: options.FloatingPointValues, frequencyCutoff: options.FrequencyCutoff, lengthMultiplier: options.LengthMultiplier, magnitudes: options.Magnitudes, path: options.Path, splitChannels: options.SplitChannels, stretch: options.Stretch, time: options.Time));

    /// <summary>
    /// Return the dominant or custom FFT frequency in hertz.
    /// </summary>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency() =>
        this.GetFftFrequency(new FftFrequencyOptions {  });

    /// <summary>
    /// Return the dominant or custom FFT frequency in hertz.
    /// </summary>
    /// <param name="customFrequency">A positive custom frequency override in hertz.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(double? customFrequency) =>
        this.GetFftFrequency(new FftFrequencyOptions { CustomFrequency = customFrequency });

    /// <summary>
    /// Return the dominant or custom FFT frequency in hertz.
    /// </summary>
    /// <param name="customFrequency">A positive custom frequency override in hertz.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(double? customFrequency, FftFrequencyOptions options)
    {
        options.CustomFrequency = customFrequency;
        return this.GetFftFrequency(options);
    }

    /// <summary>
    /// Return the dominant or custom FFT frequency in hertz.
    /// </summary>
    /// <param name="options">Query the FFT frequency for an audio path or custom override.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(FftFrequencyOptions options) => api.GetFftFrequency(new Model.FftFrequencyRequest(customFrequency: options.CustomFrequency, path: options.Path)).Value;
}
