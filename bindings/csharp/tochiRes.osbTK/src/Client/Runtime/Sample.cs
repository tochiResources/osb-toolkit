#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Sample` client.
/// </summary>
public sealed class Sample
{
    private readonly SampleAPI api;
    private readonly int layer;
    private readonly int sample;

    public Sample(SampleAPI api, int layer = 0, int sample = 0)
    {
        this.api = api;
        this.layer = layer;
        this.sample = sample;
    }

    public static bool InstanceOf(object value) => value is Sample;

    /// <summary>
    /// Create a sound sample on a layer.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The new sample handle</returns>
    public Sample Create(string Path, double Time) =>
        this.Create(new CreateSampleOptions { Path = Path, Time = Time });

    /// <summary>
    /// Create a sound sample on a layer.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Volume">The sample volume (`0..=100`).</param>
    /// <returns>The new sample handle</returns>
    public Sample Create(string Path, double Time, double? Volume) =>
        this.Create(new CreateSampleOptions { Path = Path, Time = Time, Volume = Volume });

    /// <summary>
    /// Create a sound sample on a layer.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Volume">The sample volume (`0..=100`).</param>
    /// <param name="Layer">The target layer name (omitted when `layerHandle` is set).</param>
    /// <returns>The new sample handle</returns>
    public Sample Create(string Path, double Time, double? Volume, string Layer) =>
        this.Create(new CreateSampleOptions { Path = Path, Time = Time, Volume = Volume, Layer = Layer });

    /// <summary>
    /// Create a sound sample on a layer.
    /// </summary>
    /// <param name="options">Create a sound sample on a layer.</param>
    /// <returns>The new sample handle</returns>
    public Sample Create(CreateSampleOptions options)
    {
        var handle = api.Create(new Model.CreateSampleRequest(options.Layer, null, options.Path, options.Time, options.Volume));
        return new Sample(this.api, handle.Layer, handle.Sample);
    }

    /// <summary>
    /// A sound-sample handle pair.
    /// </summary>
    /// <returns>The sample's state and identity</returns>
    public Model.SampleInfo Info() => api.Info(new Model.SampleHandleRequest(this.layer, this.sample));

    /// <summary>
    /// Set a sample's excluded flag.
    /// </summary>
    /// <param name="Exclude">Whether the sample is excluded from output.</param>
    public void SetExclude(bool Exclude) =>
        this.SetExclude(new SampleExcludeOptions { Exclude = Exclude });

    /// <summary>
    /// Set a sample's excluded flag.
    /// </summary>
    /// <param name="options">Set a sample's excluded flag.</param>
    public void SetExclude(SampleExcludeOptions options)
    {
        api.SetExclude(new Model.SampleExcludeRequest(options.Exclude, this.layer, this.sample));
    }

    /// <summary>
    /// Write one sample to its `.osb` text line with writer settings.
    /// </summary>
    /// <returns>The sample's `.osb` line</returns>
    public string WriteOsb() =>
        this.WriteOsb(new SampleWriteOsbOptions {  });

    /// <summary>
    /// Write one sample to its `.osb` text line with writer settings.
    /// </summary>
    /// <param name="Export">Optional writer/export settings.</param>
    /// <returns>The sample's `.osb` line</returns>
    public string WriteOsb(Model.ExportSettingsInput Export) =>
        this.WriteOsb(new SampleWriteOsbOptions { Export = Export });

    /// <summary>
    /// Write one sample to its `.osb` text line with writer settings.
    /// </summary>
    /// <param name="options">Write one sample to its `.osb` text line with writer settings.</param>
    /// <returns>The sample's `.osb` line</returns>
    public string WriteOsb(SampleWriteOsbOptions options) => api.WriteOsb(new Model.SampleWriteOsbRequest(options.Export, this.layer, this.sample)).Value;
}
