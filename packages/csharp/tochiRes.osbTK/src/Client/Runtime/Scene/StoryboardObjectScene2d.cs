#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using StoryboardObjectScene2dBase = global::tochiRes.osbTK.Client.Base.Runtime.StoryboardObjectScene2d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `StoryboardObjectScene2d` runtime value client. Initialize it directly or obtain it from the `Generator` factories; remember to call `Dispose()` after use when initialized explicitly.
/// </summary>
public class StoryboardObjectScene2d : StoryboardObjectScene2dBase, IDisposable
{
    /// <summary>The bound runtime value model.</summary>
    public object Value => RawValue;

    /// <summary>Creates a new `StoryboardObjectScene2d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly.</summary>
    public StoryboardObjectScene2d()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a new `StoryboardObjectScene2d` client using the given generator options. Remember to dispose it after use when initialized explicitly.</summary>
    public StoryboardObjectScene2d(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    /// <summary>Creates a new `StoryboardObjectScene2d` client bound to the given value model. Remember to dispose it after use when initialized explicitly.</summary>
    public StoryboardObjectScene2d(Model.Scene2d value, GeneratorOptions options = null)
        : this(value, ClientSessions.Runtime(
            (options ?? new GeneratorOptions()).Configuration,
            (options ?? new GeneratorOptions()).Width ?? 640,
            (options ?? new GeneratorOptions()).Height ?? 480,
            (options ?? new GeneratorOptions()).Filesystem))
    {
    }

    private StoryboardObjectScene2d(object value, ClientLease lease)
        : this(lease.Configuration, new StoryboardObjectScene2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
    {
    }

    private StoryboardObjectScene2d(ClientLease lease)
        : this(lease.Configuration, new StoryboardObjectScene2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease)
    {
    }

    private StoryboardObjectScene2d(Configuration configuration, StoryboardObjectScene2dAPI api, ClientLease lease, object value = null)
        : base(configuration, api, value)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static StoryboardObjectScene2d CreateClient(Configuration configuration = null, object value = null) =>
        new StoryboardObjectScene2dImpl(ClientSessions.Runtime(configuration), value);

    /// <summary>
    /// Returns whether `value` is a `StoryboardObjectScene2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is StoryboardObjectScene2dBase;

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected override object CreateValueClient(string tag, object value)
    {
        switch (tag)
        {
            case "Layer2d":
                return global::tochiRes.osbTK.Client.Runtime.Layer2d.CreateClient(ClientConfiguration, value);
            case "Layer3d":
                return global::tochiRes.osbTK.Client.Runtime.Layer3d.CreateClient(ClientConfiguration, value);
            case "Node2d":
                return global::tochiRes.osbTK.Client.Runtime.Node2d.CreateClient(ClientConfiguration, value);
            case "Object2d":
                return global::tochiRes.osbTK.Client.Runtime.Object2d.CreateClient(ClientConfiguration, value);
            case "StoryboardObjectScene2d":
                return StoryboardObjectScene2d.CreateClient(ClientConfiguration, value);
            default:
                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));
        }
    }

    private sealed class StoryboardObjectScene2dImpl : StoryboardObjectScene2d
    {
        internal StoryboardObjectScene2dImpl(ClientLease lease, object value = null)
            : base(lease.Configuration, new StoryboardObjectScene2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
        {
        }
    }
}
