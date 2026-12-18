#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Mesh2dBase = global::tochiRes.osbTK.Client.Base.Runtime.Mesh2d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Mesh2d` runtime value client. Initialize it directly or obtain it from the `Generator` factories; remember to call `Dispose()` after use when initialized explicitly.
/// </summary>
public class Mesh2d : Mesh2dBase, IDisposable
{
    /// <summary>The bound runtime value model.</summary>
    public object Value => RawValue;

    /// <summary>Creates a new `Mesh2d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly.</summary>
    public Mesh2d()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a new `Mesh2d` client using the given generator options. Remember to dispose it after use when initialized explicitly.</summary>
    public Mesh2d(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    /// <summary>Creates a new `Mesh2d` client bound to the given value model. Remember to dispose it after use when initialized explicitly.</summary>
    public Mesh2d(Model.Object2d value, GeneratorOptions options = null)
        : this(value, ClientSessions.Runtime(
            (options ?? new GeneratorOptions()).Configuration,
            (options ?? new GeneratorOptions()).Width ?? 640,
            (options ?? new GeneratorOptions()).Height ?? 480,
            (options ?? new GeneratorOptions()).Filesystem))
    {
    }

    private Mesh2d(object value, ClientLease lease)
        : this(lease.Configuration, new Mesh2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
    {
    }

    private Mesh2d(ClientLease lease)
        : this(lease.Configuration, new Mesh2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease)
    {
    }

    private Mesh2d(Configuration configuration, Mesh2dAPI api, ClientLease lease, object value = null)
        : base(configuration, api, value)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static Mesh2d CreateClient(Configuration configuration = null, object value = null) =>
        new Mesh2dImpl(ClientSessions.Runtime(configuration), value);

    /// <summary>
    /// Returns whether `value` is a `Mesh2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Mesh2dBase;

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected override object CreateValueClient(string tag, object value)
    {
        switch (tag)
        {
            case "Mesh2d":
                return Mesh2d.CreateClient(ClientConfiguration, value);
            case "Node2d":
                return global::tochiRes.osbTK.Client.Runtime.Node2d.CreateClient(ClientConfiguration, value);
            case "Object2d":
                return global::tochiRes.osbTK.Client.Runtime.Object2d.CreateClient(ClientConfiguration, value);
            default:
                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));
        }
    }

    private sealed class Mesh2dImpl : Mesh2d
    {
        internal Mesh2dImpl(ClientLease lease, object value = null)
            : base(lease.Configuration, new Mesh2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
        {
        }
    }
}
