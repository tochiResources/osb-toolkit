#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using BeatmapBase = global::tochiRes.osbTK.Client.Base.Runtime.Beatmap;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Beatmap` runtime value client. Initialize it directly or obtain it from the `Generator` factories; remember to call `Dispose()` after use when initialized explicitly.
/// </summary>
public class Beatmap : BeatmapBase, IDisposable
{
    /// <summary>The bound runtime value model.</summary>
    public object Value => RawValue;

    /// <summary>Creates a new `Beatmap` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly.</summary>
    public Beatmap()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a new `Beatmap` client using the given generator options. Remember to dispose it after use when initialized explicitly.</summary>
    public Beatmap(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    /// <summary>Creates a new `Beatmap` client bound to the given value model. Remember to dispose it after use when initialized explicitly.</summary>
    public Beatmap(Model.Beatmap value, GeneratorOptions options = null)
        : this(value, ClientSessions.Runtime(
            (options ?? new GeneratorOptions()).Configuration,
            (options ?? new GeneratorOptions()).Width ?? 640,
            (options ?? new GeneratorOptions()).Height ?? 480,
            (options ?? new GeneratorOptions()).Filesystem))
    {
    }

    private Beatmap(object value, ClientLease lease)
        : this(lease.Configuration, new BeatmapAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
    {
    }

    private Beatmap(ClientLease lease)
        : this(lease.Configuration, new BeatmapAPI(lease.Transport, lease.Transport, lease.Configuration), lease)
    {
    }

    private Beatmap(Configuration configuration, BeatmapAPI api, ClientLease lease, object value = null)
        : base(configuration, api, value)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static Beatmap CreateClient(Configuration configuration = null, object value = null) =>
        new BeatmapImpl(ClientSessions.Runtime(configuration), value);

    /// <summary>
    /// Returns whether `value` is a `Beatmap` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is BeatmapBase;

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected override object CreateValueClient(string tag, object value)
    {
        switch (tag)
        {
            case "Beatmap":
                return Beatmap.CreateClient(ClientConfiguration, value);
            case "ControlPoint":
                return global::tochiRes.osbTK.Client.Runtime.ControlPoint.CreateClient(ClientConfiguration, value);
            default:
                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));
        }
    }

    private sealed class BeatmapImpl : Beatmap
    {
        internal BeatmapImpl(ClientLease lease, object value = null)
            : base(lease.Configuration, new BeatmapAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
        {
        }
    }
}
