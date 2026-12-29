#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using EffectLayer3dBase = global::tochiRes.osbTK.Client.Base.Runtime.EffectLayer3d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `EffectLayer3d` runtime value client. Initialize it directly or obtain it from the `Generator` factories; remember to call `Dispose()` after use when initialized explicitly.
/// </summary>
public class EffectLayer3d : EffectLayer3dBase, IDisposable
{
    /// <summary>The bound runtime value model.</summary>
    public object Value => RawValue;

    /// <summary>Creates a new `EffectLayer3d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly.</summary>
    public EffectLayer3d()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a new `EffectLayer3d` client using the given generator options. Remember to dispose it after use when initialized explicitly.</summary>
    public EffectLayer3d(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    /// <summary>Creates a new `EffectLayer3d` client bound to the given value model. Remember to dispose it after use when initialized explicitly.</summary>
    public EffectLayer3d(Model.Layer3d value, GeneratorOptions options = null)
        : this(value, ClientSessions.Runtime(
            (options ?? new GeneratorOptions()).Configuration,
            (options ?? new GeneratorOptions()).Width ?? 640,
            (options ?? new GeneratorOptions()).Height ?? 480,
            (options ?? new GeneratorOptions()).Filesystem))
    {
    }

    private EffectLayer3d(object value, ClientLease lease)
        : this(lease.Configuration, new EffectLayer3dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
    {
    }

    private EffectLayer3d(ClientLease lease)
        : this(lease.Configuration, new EffectLayer3dAPI(lease.Transport, lease.Transport, lease.Configuration), lease)
    {
    }

    private EffectLayer3d(Configuration configuration, EffectLayer3dAPI api, ClientLease lease, object value = null)
        : base(configuration, api, value)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static EffectLayer3d CreateClient(Configuration configuration = null, object value = null) =>
        new EffectLayer3dImpl(ClientSessions.Runtime(configuration), value);

    /// <summary>
    /// Returns whether `value` is a `EffectLayer3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is EffectLayer3dBase;

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected override object CreateValueClient(string tag, object value)
    {
        switch (tag)
        {
            case "Animation3d":
                return global::tochiRes.osbTK.Client.Runtime.Animation3d.CreateClient(ClientConfiguration, value);
            case "EffectLayer3d":
                return EffectLayer3d.CreateClient(ClientConfiguration, value);
            case "Line3d":
                return global::tochiRes.osbTK.Client.Runtime.Line3d.CreateClient(ClientConfiguration, value);
            case "Mesh3d":
                return global::tochiRes.osbTK.Client.Runtime.Mesh3d.CreateClient(ClientConfiguration, value);
            case "Node3d":
                return global::tochiRes.osbTK.Client.Runtime.Node3d.CreateClient(ClientConfiguration, value);
            case "Sprite3d":
                return global::tochiRes.osbTK.Client.Runtime.Sprite3d.CreateClient(ClientConfiguration, value);
            case "Triangle3d":
                return global::tochiRes.osbTK.Client.Runtime.Triangle3d.CreateClient(ClientConfiguration, value);
            default:
                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));
        }
    }

    private sealed class EffectLayer3dImpl : EffectLayer3d
    {
        internal EffectLayer3dImpl(ClientLease lease, object value = null)
            : base(lease.Configuration, new EffectLayer3dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
        {
        }
    }
}
