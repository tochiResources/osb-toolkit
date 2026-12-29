#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Sprite2dBase = global::tochiRes.osbTK.Client.Base.Runtime.Sprite2d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Sprite2d` runtime value client. Initialize it directly or obtain it from the `Generator` factories; remember to call `Dispose()` after use when initialized explicitly.
/// </summary>
public class Sprite2d : Sprite2dBase, IDisposable
{
    /// <summary>The bound runtime value model.</summary>
    public object Value => RawValue;

    /// <summary>Creates a new `Sprite2d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly.</summary>
    public Sprite2d()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a new `Sprite2d` client using the given generator options. Remember to dispose it after use when initialized explicitly.</summary>
    public Sprite2d(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    /// <summary>Creates a new `Sprite2d` client bound to the given value model. Remember to dispose it after use when initialized explicitly.</summary>
    public Sprite2d(Model.Object2d value, GeneratorOptions options = null)
        : this(value, ClientSessions.Runtime(
            (options ?? new GeneratorOptions()).Configuration,
            (options ?? new GeneratorOptions()).Width ?? 640,
            (options ?? new GeneratorOptions()).Height ?? 480,
            (options ?? new GeneratorOptions()).Filesystem))
    {
    }

    private Sprite2d(object value, ClientLease lease)
        : this(lease.Configuration, new Sprite2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
    {
    }

    private Sprite2d(ClientLease lease)
        : this(lease.Configuration, new Sprite2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease)
    {
    }

    private Sprite2d(Configuration configuration, Sprite2dAPI api, ClientLease lease, object value = null)
        : base(configuration, api, value)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static Sprite2d CreateClient(Configuration configuration = null, object value = null) =>
        new Sprite2dImpl(ClientSessions.Runtime(configuration), value);

    /// <summary>
    /// Returns whether `value` is a `Sprite2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Sprite2dBase;

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected override object CreateValueClient(string tag, object value)
    {
        switch (tag)
        {
            case "Node2d":
                return global::tochiRes.osbTK.Client.Runtime.Node2d.CreateClient(ClientConfiguration, value);
            case "Object2d":
                return global::tochiRes.osbTK.Client.Runtime.Object2d.CreateClient(ClientConfiguration, value);
            case "Sprite2d":
                return Sprite2d.CreateClient(ClientConfiguration, value);
            default:
                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));
        }
    }

    private sealed class Sprite2dImpl : Sprite2d
    {
        internal Sprite2dImpl(ClientLease lease, object value = null)
            : base(lease.Configuration, new Sprite2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
        {
        }
    }
}
