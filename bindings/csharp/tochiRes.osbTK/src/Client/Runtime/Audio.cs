#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Audio` client.
/// </summary>
public sealed class Audio
{
    private readonly AudioAPI api;

    public Audio(AudioAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Audio;

    /// <summary>
    /// Calls the Audio.audioDuration bridge operation.
    /// </summary>
    /// <returns>The loaded audio duration</returns>
    public double AudioDuration() => api.AudioDuration().AudioDuration;

    /// <summary>
    /// An FFT request against a `.wav` file.
    /// </summary>
    /// <param name="Path">Path to the audio file.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(string Path) =>
        this.Fft(new FftOptions { Path = Path });

    /// <summary>
    /// An FFT request against a `.wav` file.
    /// </summary>
    /// <param name="Path">Path to the audio file.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(string Path, double? Cutoff) =>
        this.Fft(new FftOptions { Path = Path, Cutoff = Cutoff });

    /// <summary>
    /// An FFT request against a `.wav` file.
    /// </summary>
    /// <param name="Path">Path to the audio file.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(string Path, double? Cutoff, Model.Easing? Easing) =>
        this.Fft(new FftOptions { Path = Path, Cutoff = Cutoff, Easing = Easing });

    /// <summary>
    /// An FFT request against a `.wav` file.
    /// </summary>
    /// <param name="Path">Path to the audio file.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(string Path, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues) =>
        this.Fft(new FftOptions { Path = Path, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues });

    /// <summary>
    /// An FFT request against a `.wav` file.
    /// </summary>
    /// <param name="Path">Path to the audio file.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(string Path, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff) =>
        this.Fft(new FftOptions { Path = Path, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff });

    /// <summary>
    /// An FFT request against a `.wav` file.
    /// </summary>
    /// <param name="Path">Path to the audio file.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz.</param>
    /// <param name="LengthMultiplier">Output length multiplier (source default 10 for advanced sampling).</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(string Path, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier) =>
        this.Fft(new FftOptions { Path = Path, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff, LengthMultiplier = LengthMultiplier });

    /// <summary>
    /// An FFT request against a `.wav` file.
    /// </summary>
    /// <param name="Path">Path to the audio file.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz.</param>
    /// <param name="LengthMultiplier">Output length multiplier (source default 10 for advanced sampling).</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(string Path, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, int? Magnitudes) =>
        this.Fft(new FftOptions { Path = Path, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff, LengthMultiplier = LengthMultiplier, Magnitudes = Magnitudes });

    /// <summary>
    /// An FFT request against a `.wav` file.
    /// </summary>
    /// <param name="Path">Path to the audio file.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz.</param>
    /// <param name="LengthMultiplier">Output length multiplier (source default 10 for advanced sampling).</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="SplitChannels">Whether to duplicate each bin into separate channel values.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(string Path, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, int? Magnitudes, bool? SplitChannels) =>
        this.Fft(new FftOptions { Path = Path, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff, LengthMultiplier = LengthMultiplier, Magnitudes = Magnitudes, SplitChannels = SplitChannels });

    /// <summary>
    /// An FFT request against a `.wav` file.
    /// </summary>
    /// <param name="Path">Path to the audio file.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz.</param>
    /// <param name="LengthMultiplier">Output length multiplier (source default 10 for advanced sampling).</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="SplitChannels">Whether to duplicate each bin into separate channel values.</param>
    /// <param name="Stretch">Spectrum stretch factor (1.0 by default).</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(string Path, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, int? Magnitudes, bool? SplitChannels, double? Stretch) =>
        this.Fft(new FftOptions { Path = Path, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff, LengthMultiplier = LengthMultiplier, Magnitudes = Magnitudes, SplitChannels = SplitChannels, Stretch = Stretch });

    /// <summary>
    /// An FFT request against a `.wav` file.
    /// </summary>
    /// <param name="Path">Path to the audio file.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz.</param>
    /// <param name="LengthMultiplier">Output length multiplier (source default 10 for advanced sampling).</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="SplitChannels">Whether to duplicate each bin into separate channel values.</param>
    /// <param name="Stretch">Spectrum stretch factor (1.0 by default).</param>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(string Path, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, int? Magnitudes, bool? SplitChannels, double? Stretch, double? Time) =>
        this.Fft(new FftOptions { Path = Path, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff, LengthMultiplier = LengthMultiplier, Magnitudes = Magnitudes, SplitChannels = SplitChannels, Stretch = Stretch, Time = Time });

    /// <summary>
    /// An FFT request against a `.wav` file.
    /// </summary>
    /// <param name="options">An FFT request against a `.wav` file.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult Fft(FftOptions options) => api.Fft(new Model.FftRequest(options.Cutoff, options.Easing, options.FloatingPointValues, options.FrequencyCutoff, options.LengthMultiplier, options.Magnitudes, options.Path, options.SplitChannels, options.Stretch, options.Time));

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz (enables advanced spectrum sampling).</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz (enables advanced spectrum sampling).</param>
    /// <param name="LengthMultiplier">Output length multiplier (source default 10 for advanced sampling).</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff, LengthMultiplier = LengthMultiplier });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz (enables advanced spectrum sampling).</param>
    /// <param name="LengthMultiplier">Output length multiplier (source default 10 for advanced sampling).</param>
    /// <param name="Path">Optional audio path (relative to the mapset root) to sample instead of the loaded audio.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, string Path) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff, LengthMultiplier = LengthMultiplier, Path = Path });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz (enables advanced spectrum sampling).</param>
    /// <param name="LengthMultiplier">Output length multiplier (source default 10 for advanced sampling).</param>
    /// <param name="Path">Optional audio path (relative to the mapset root) to sample instead of the loaded audio.</param>
    /// <param name="SplitChannels">Whether to duplicate each bin into separate channel values.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, string Path, bool? SplitChannels) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff, LengthMultiplier = LengthMultiplier, Path = Path, SplitChannels = SplitChannels });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="Time">Sample time in milliseconds.</param>
    /// <param name="Magnitudes">Number of frequency bins.</param>
    /// <param name="Cutoff">A normalization cut-off fraction in `0..=1`.</param>
    /// <param name="Easing">The easing applied across the bins.</param>
    /// <param name="FloatingPointValues">Number of raw FFT floating-point values (default 1024).</param>
    /// <param name="FrequencyCutoff">A frequency cut-off in hertz (enables advanced spectrum sampling).</param>
    /// <param name="LengthMultiplier">Output length multiplier (source default 10 for advanced sampling).</param>
    /// <param name="Path">Optional audio path (relative to the mapset root) to sample instead of the loaded audio.</param>
    /// <param name="SplitChannels">Whether to duplicate each bin into separate channel values.</param>
    /// <param name="Stretch">Spectrum stretch factor (1.0 by default).</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(double Time, int Magnitudes, double? Cutoff, Model.Easing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, string Path, bool? SplitChannels, double? Stretch) =>
        this.GetFft(new GetFftOptions { Time = Time, Magnitudes = Magnitudes, Cutoff = Cutoff, Easing = Easing, FloatingPointValues = FloatingPointValues, FrequencyCutoff = FrequencyCutoff, LengthMultiplier = LengthMultiplier, Path = Path, SplitChannels = SplitChannels, Stretch = Stretch });

    /// <summary>
    /// An FFT request against the runtime's loaded audio.
    /// </summary>
    /// <param name="options">An FFT request against the runtime's loaded audio.</param>
    /// <returns>The FFT magnitudes</returns>
    public Model.FftResult GetFft(GetFftOptions options) => api.GetFft(new Model.GetFftRequest(options.Cutoff, options.Easing, options.FloatingPointValues, options.FrequencyCutoff, options.LengthMultiplier, options.Magnitudes, options.Path, options.SplitChannels, options.Stretch, options.Time));

    /// <summary>
    /// Query the FFT frequency for an audio path or custom override.
    /// </summary>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency() =>
        this.GetFftFrequency(new FftFrequencyOptions {  });

    /// <summary>
    /// Query the FFT frequency for an audio path or custom override.
    /// </summary>
    /// <param name="CustomFrequency">A positive custom frequency override in hertz.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(double? CustomFrequency) =>
        this.GetFftFrequency(new FftFrequencyOptions { CustomFrequency = CustomFrequency });

    /// <summary>
    /// Query the FFT frequency for an audio path or custom override.
    /// </summary>
    /// <param name="CustomFrequency">A positive custom frequency override in hertz.</param>
    /// <param name="Path">Optional audio path (relative to the mapset root) to inspect.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(double? CustomFrequency, string Path) =>
        this.GetFftFrequency(new FftFrequencyOptions { CustomFrequency = CustomFrequency, Path = Path });

    /// <summary>
    /// Query the FFT frequency for an audio path or custom override.
    /// </summary>
    /// <param name="options">Query the FFT frequency for an audio path or custom override.</param>
    /// <returns>The FFT frequency in hertz</returns>
    public double GetFftFrequency(FftFrequencyOptions options) => api.GetFftFrequency(new Model.FftFrequencyRequest(options.CustomFrequency, options.Path)).Value;
}
