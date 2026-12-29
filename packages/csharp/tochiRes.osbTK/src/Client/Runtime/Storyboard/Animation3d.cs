#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Animation3dBase = global::tochiRes.osbTK.Client.Base.Runtime.Animation3d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Animation3d` runtime value client. Initialize it directly or obtain it from the `Generator` factories; remember to call `Dispose()` after use when initialized explicitly.
/// </summary>
public class Animation3d : Animation3dBase, IDisposable
{
    /// <summary>The bound runtime value model.</summary>
    public object Value => RawValue;

    /// <summary>Creates a new `Animation3d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly.</summary>
    public Animation3d()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a new `Animation3d` client using the given generator options. Remember to dispose it after use when initialized explicitly.</summary>
    public Animation3d(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    /// <summary>Creates a new `Animation3d` client bound to the given value model. Remember to dispose it after use when initialized explicitly.</summary>
    public Animation3d(Model.Node3d value, GeneratorOptions options = null)
        : this(value, ClientSessions.Runtime(
            (options ?? new GeneratorOptions()).Configuration,
            (options ?? new GeneratorOptions()).Width ?? 640,
            (options ?? new GeneratorOptions()).Height ?? 480,
            (options ?? new GeneratorOptions()).Filesystem))
    {
    }

    private Animation3d(object value, ClientLease lease)
        : this(lease.Configuration, new Animation3dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
    {
    }

    private Animation3d(ClientLease lease)
        : this(lease.Configuration, new Animation3dAPI(lease.Transport, lease.Transport, lease.Configuration), lease)
    {
    }

    private Animation3d(Configuration configuration, Animation3dAPI api, ClientLease lease, object value = null)
        : base(configuration, api, value)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static Animation3d CreateClient(Configuration configuration = null, object value = null) =>
        new Animation3dImpl(ClientSessions.Runtime(configuration), value);

    /// <summary>
    /// Returns whether `value` is a `Animation3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Animation3dBase;

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected override object CreateValueClient(string tag, object value)
    {
        switch (tag)
        {
            case "Animation3d":
                return Animation3d.CreateClient(ClientConfiguration, value);
            case "Node3d":
                return global::tochiRes.osbTK.Client.Runtime.Node3d.CreateClient(ClientConfiguration, value);
            case "Object3d":
                return global::tochiRes.osbTK.Client.Runtime.Object3d.CreateClient(ClientConfiguration, value);
            default:
                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));
        }
    }

    private sealed class Animation3dImpl : Animation3d
    {
        internal Animation3dImpl(ClientLease lease, object value = null)
            : base(lease.Configuration, new Animation3dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
        {
        }
    }
}
