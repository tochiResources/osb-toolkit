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

    public Sample(SampleAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Sample;

    /// <summary>
    /// Create a sound sample on a layer.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    public void Create(string Path, double Time) =>
        Create(new CreateSampleOptions { Path = Path, Time = Time });

    /// <summary>
    /// Create a sound sample on a layer.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Volume">The sample volume (`0..=100`).</param>
    public void Create(string Path, double Time, double? Volume) =>
        Create(new CreateSampleOptions { Path = Path, Time = Time, Volume = Volume });

    /// <summary>
    /// Create a sound sample on a layer.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Volume">The sample volume (`0..=100`).</param>
    /// <param name="Layer">The target layer name (omitted when `layerHandle` is set).</param>
    public void Create(string Path, double Time, double? Volume, string Layer) =>
        Create(new CreateSampleOptions { Path = Path, Time = Time, Volume = Volume, Layer = Layer });

    /// <summary>
    /// Create a sound sample on a layer.
    /// </summary>
    /// <param name="options">Create a sound sample on a layer.</param>
    public void Create(CreateSampleOptions options)
    {
        api.Create(new Model.CreateSampleRequest(options.Layer, null, options.Path, options.Time, options.Volume));
    }
}
