#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using World3dBase = global::tochiRes.osbTK.Client.Base.Runtime.World3d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `World3d` runtime value client. Initialize it directly or obtain it from the `Generator` factories; remember to call `Dispose()` after use when initialized explicitly.
/// </summary>
public class World3d : World3dBase, IDisposable
{
    /// <summary>The bound runtime value model.</summary>
    public object Value => RawValue;

    /// <summary>Creates a new `World3d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly.</summary>
    public World3d()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a new `World3d` client using the given generator options. Remember to dispose it after use when initialized explicitly.</summary>
    public World3d(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    /// <summary>Creates a new `World3d` client bound to the given value model. Remember to dispose it after use when initialized explicitly.</summary>
    public World3d(Model.World value, GeneratorOptions options = null)
        : this(value, ClientSessions.Runtime(
            (options ?? new GeneratorOptions()).Configuration,
            (options ?? new GeneratorOptions()).Width ?? 640,
            (options ?? new GeneratorOptions()).Height ?? 480,
            (options ?? new GeneratorOptions()).Filesystem))
    {
    }

    private World3d(object value, ClientLease lease)
        : this(lease.Configuration, new World3dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
    {
    }

    private World3d(ClientLease lease)
        : this(lease.Configuration, new World3dAPI(lease.Transport, lease.Transport, lease.Configuration), lease)
    {
    }

    private World3d(Configuration configuration, World3dAPI api, ClientLease lease, object value = null)
        : base(configuration, api, value)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static World3d CreateClient(Configuration configuration = null, object value = null) =>
        new World3dImpl(ClientSessions.Runtime(configuration), value);

    /// <summary>
    /// Returns whether `value` is a `World3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is World3dBase;

    /// <summary>Creates the public effect-layer client for a layer handle.</summary>
    protected override EffectLayer CreateEffectLayerClient(int handle) => global::tochiRes.osbTK.Client.Runtime.EffectLayer.CreateClient(ClientConfiguration, handle);

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected override object CreateValueClient(string tag, object value)
    {
        switch (tag)
        {
            case "EffectLayer2d":
                return global::tochiRes.osbTK.Client.Runtime.EffectLayer2d.CreateClient(ClientConfiguration, value);
            case "EffectLayer3d":
                return global::tochiRes.osbTK.Client.Runtime.EffectLayer3d.CreateClient(ClientConfiguration, value);
            case "Layer2d":
                return global::tochiRes.osbTK.Client.Runtime.Layer2d.CreateClient(ClientConfiguration, value);
            case "Layer3d":
                return global::tochiRes.osbTK.Client.Runtime.Layer3d.CreateClient(ClientConfiguration, value);
            case "World":
                return global::tochiRes.osbTK.Client.Runtime.World.CreateClient(ClientConfiguration, value);
            case "World3d":
                return World3d.CreateClient(ClientConfiguration, value);
            default:
                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));
        }
    }

    private sealed class World3dImpl : World3d
    {
        internal World3dImpl(ClientLease lease, object value = null)
            : base(lease.Configuration, new World3dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
        {
        }
    }
}
