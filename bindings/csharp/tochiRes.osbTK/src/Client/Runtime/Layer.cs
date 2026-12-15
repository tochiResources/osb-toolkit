#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using LayerBase = global::tochiRes.osbTK.Client.Base.Runtime.Layer;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Layer` client.
/// </summary>
public class Layer : LayerBase, IDisposable
{
    /// <summary>
    /// Creates a new `Layer` client.
    /// </summary>
    public Layer(Configuration configuration = null, int handle = 0)
        : this(ClientSessions.Runtime(configuration), handle)
    {
    }

    private Layer(ClientLease lease, int handle)
        : base(new LayerAPI(lease.Transport, lease.Transport, lease.Configuration), handle)
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Layer` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Layer;

    /// <summary>Creates the public sprite client for a layer/sprite handle pair.</summary>
    protected override Sprite CreateSpriteClient(int layer, int sprite) => new Sprite(ClientConfiguration, layer, sprite);

    /// <summary>Creates the public animation client for a layer/sprite handle pair.</summary>
    protected override Animation CreateAnimationClient(int layer, int sprite) => new Animation(ClientConfiguration, layer, sprite);

    /// <summary>Creates the public sample client for a layer/sample handle pair.</summary>
    protected override Sample CreateSampleClient(int layer, int sample) => new Sample(ClientConfiguration, layer, sample);

    /// <summary>Creates the public group client for a child group handle.</summary>
    protected override Group CreateGroupClient(int handle) => new Group(ClientConfiguration, handle);
}
