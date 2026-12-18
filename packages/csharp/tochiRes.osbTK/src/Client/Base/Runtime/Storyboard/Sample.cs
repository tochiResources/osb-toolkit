#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using SampleRuntime = global::tochiRes.osbTK.Client.Runtime.Sample;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Sample` base client.
/// </summary>
public abstract class Sample : IDisposable
{
    private readonly SampleAPI api;
    private readonly int layer;
    private readonly int sample;

    /// <summary>
    /// Creates a new abstract `Sample` base client.
    /// </summary>
    protected Sample(Configuration configuration, SampleAPI api, int layer, int sample)
    {
        ClientConfiguration = configuration;
        this.api = api;
        this.layer = layer;
        this.sample = sample;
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
    /// The layer handle.
    /// </summary>
    public int LayerIndex => layer;

    /// <summary>
    /// The sample handle.
    /// </summary>
    public int SampleIndex => sample;

    /// <summary>Creates the public sample client for a layer/sample handle pair.</summary>
    protected abstract SampleRuntime CreateSampleClient(int layer, int sample);

    /// <summary>
    /// Set the sample's static configuration (export flag and in/out points; a sample playing outside them is dropped from output) and return its information.
    /// </summary>
    /// <param name="options">Set a sample's static configuration: export flag and in/out points (a sample playing outside them is dropped from output).</param>
    /// <returns>The configured sample information</returns>
    public Model.SampleInfo Configure(SampleConfigureOptions options) => api.Configure(new Model.SampleConfigureRequest(exclude: options.Exclude, inPoint: options.InPoint, layer: this.layer, outPoint: options.OutPoint, sample: this.sample));

    /// <summary>
    /// Create a sound sample on a target layer and return its handle.
    /// </summary>
    /// <param name="path">The sample path (relative to the mapset).</param>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The created sample handle</returns>
    public SampleRuntime Create(string path, double time) =>
        this.Create(new CreateSampleOptions { Path = path, Time = time });

    /// <summary>
    /// Create a sound sample on a target layer and return its handle.
    /// </summary>
    /// <param name="path">The sample path (relative to the mapset).</param>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="volume">The sample volume (`0..=100`).</param>
    /// <returns>The created sample handle</returns>
    public SampleRuntime Create(string path, double time, double? volume) =>
        this.Create(new CreateSampleOptions { Path = path, Time = time, Volume = volume });

    /// <summary>
    /// Create a sound sample on a target layer and return its handle.
    /// </summary>
    /// <param name="path">The sample path (relative to the mapset).</param>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <param name="volume">The sample volume (`0..=100`).</param>
    /// <param name="layer">The target layer name.</param>
    /// <returns>The created sample handle</returns>
    public SampleRuntime Create(string path, double time, double? volume, string layer) =>
        this.Create(new CreateSampleOptions { Path = path, Time = time, Volume = volume, Layer = layer });

    /// <summary>
    /// Create a sound sample on a target layer and return its handle.
    /// </summary>
    /// <param name="options">Create a sound sample on a layer.</param>
    /// <returns>The created sample handle</returns>
    public SampleRuntime Create(CreateSampleOptions options)
    {
        var handle = api.Create(new Model.CreateSampleRequest(layer: options.Layer, layerHandle: null, path: options.Path, time: options.Time, volume: options.Volume));
        return CreateSampleClient(handle.Layer, handle.Sample);
    }

    /// <summary>
    /// Return a sample's path, time, volume and exclusion state.
    /// </summary>
    /// <returns>The sample's state and identity</returns>
    public Model.SampleInfo Info() => api.Info(new Model.SampleHandleRequest(layer: this.layer, sample: this.sample));

    /// <summary>
    /// Set whether a sample is excluded from storyboard output.
    /// </summary>
    /// <param name="exclude">Whether the sample is excluded from output.</param>
    public void SetExclude(bool exclude) =>
        this.SetExclude(new SampleExcludeOptions { Exclude = exclude });

    /// <summary>
    /// Set whether a sample is excluded from storyboard output.
    /// </summary>
    /// <param name="options">Set a sample's excluded flag.</param>
    public void SetExclude(SampleExcludeOptions options)
    {
        api.SetExclude(new Model.SampleExcludeRequest(exclude: options.Exclude, layer: this.layer, sample: this.sample));
    }

    /// <summary>
    /// Write a sample as its .osb line with optional export settings.
    /// </summary>
    /// <returns>The sample's `.osb` line</returns>
    public string WriteOsb() =>
        this.WriteOsb(new SampleWriteOsbOptions {  });

    /// <summary>
    /// Write a sample as its .osb line with optional export settings.
    /// </summary>
    /// <param name="exportSettings">Optional writer/export settings.</param>
    /// <returns>The sample's `.osb` line</returns>
    public string WriteOsb(Model.ExportSettings exportSettings) =>
        this.WriteOsb(new SampleWriteOsbOptions { ExportSettings = exportSettings });

    /// <summary>
    /// Write a sample as its .osb line with optional export settings.
    /// </summary>
    /// <param name="options">Write one sample to its `.osb` text line with writer settings.</param>
    /// <returns>The sample's `.osb` line</returns>
    public string WriteOsb(SampleWriteOsbOptions options) => api.WriteOsb(new Model.SampleWriteOsbRequest(exportSettings: options.ExportSettings, layer: this.layer, sample: this.sample)).Value;
}
