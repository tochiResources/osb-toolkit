#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using EffectLayerBase = global::tochiRes.osbTK.Client.Base.Runtime.EffectLayer;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The abstract OsbClient `EffectLayer` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
/// </summary>
public abstract class EffectLayer : EffectLayerBase, IDisposable
{
    private EffectLayer(Configuration configuration, EffectLayerAPI api, ClientLease lease, int handle)
        : base(configuration, api, handle)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static EffectLayer CreateClient(Configuration configuration, int handle) =>
        new EffectLayerImpl(ClientSessions.Runtime(configuration), handle);

    /// <summary>
    /// Returns whether `value` is a `EffectLayer` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is EffectLayerBase;

    /// <summary>Creates the public sprite client for a layer/sprite handle pair.</summary>
    protected override Sprite CreateSpriteClient(int layer, int sprite) => Sprite.CreateClient(ClientConfiguration, layer, sprite);

    /// <summary>Creates the public animation client for a layer/sprite handle pair.</summary>
    protected override Animation CreateAnimationClient(int layer, int sprite) => Animation.CreateClient(ClientConfiguration, layer, sprite);

    /// <summary>Creates the public sample client for a layer/sample handle pair.</summary>
    protected override Sample CreateSampleClient(int layer, int sample) => Sample.CreateClient(ClientConfiguration, layer, sample);

    /// <summary>Creates the public group client for a child group handle.</summary>
    protected override Group CreateGroupClient(int handle) => Group.CreateClient(ClientConfiguration, handle);

    private sealed class EffectLayerImpl : EffectLayer
    {
        internal EffectLayerImpl(ClientLease lease, int handle)
            : base(lease.Configuration, new EffectLayerAPI(lease.Transport, lease.Transport, lease.Configuration), lease, handle)
        {
        }
    }
}
