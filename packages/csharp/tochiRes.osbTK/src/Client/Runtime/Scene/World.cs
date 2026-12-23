#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using WorldBase = global::tochiRes.osbTK.Client.Base.Runtime.World;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `World` runtime value client. Initialize it directly or obtain it from the `Generator` factories; remember to call `Dispose()` after use when initialized explicitly.
/// </summary>
public class World : WorldBase, IDisposable
{
    /// <summary>The bound runtime value model.</summary>
    public object Value => RawValue;

    /// <summary>Creates a new `World` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly.</summary>
    public World()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a new `World` client using the given generator options. Remember to dispose it after use when initialized explicitly.</summary>
    public World(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    /// <summary>Creates a new `World` client bound to the given value model. Remember to dispose it after use when initialized explicitly.</summary>
    public World(Model.World value, GeneratorOptions options = null)
        : this(value, ClientSessions.Runtime(
            (options ?? new GeneratorOptions()).Configuration,
            (options ?? new GeneratorOptions()).Width ?? 640,
            (options ?? new GeneratorOptions()).Height ?? 480,
            (options ?? new GeneratorOptions()).Filesystem))
    {
    }

    private World(object value, ClientLease lease)
        : this(lease.Configuration, new WorldAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
    {
    }

    private World(ClientLease lease)
        : this(lease.Configuration, new WorldAPI(lease.Transport, lease.Transport, lease.Configuration), lease)
    {
    }

    private World(Configuration configuration, WorldAPI api, ClientLease lease, object value = null)
        : base(configuration, api, value)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static World CreateClient(Configuration configuration = null, object value = null) =>
        new WorldImpl(ClientSessions.Runtime(configuration), value);

    /// <summary>
    /// Returns whether `value` is a `World` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is WorldBase;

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
                return World.CreateClient(ClientConfiguration, value);
            default:
                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));
        }
    }

    private sealed class WorldImpl : World
    {
        internal WorldImpl(ClientLease lease, object value = null)
            : base(lease.Configuration, new WorldAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
        {
        }
    }
}
