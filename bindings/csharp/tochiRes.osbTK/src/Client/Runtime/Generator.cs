#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using GeneratorBase = global::tochiRes.osbTK.Client.Base.Runtime.Generator;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Generator` client. This is the only runtime client initialized explicitly. Remember to call `Dispose()` after use to release its native runtime.
/// </summary>
public class Generator : GeneratorBase, IDisposable
{
    /// <summary>
    /// Creates a new `Generator` client bound to a live native runtime. Remember to dispose this generator after use when you initialize it explicitly.
    /// </summary>
    public Generator()
        : this(ClientSessions.Runtime(null, 640, 480))
    {
    }

    /// <summary>
    /// Creates a new `Generator` client using the given client configuration. Remember to dispose this generator after use when you initialize it explicitly.
    /// </summary>
    public Generator(Configuration configuration)
        : this(ClientSessions.Runtime(configuration, 640, 480))
    {
    }

    /// <summary>
    /// Creates a new `Generator` client with the given storyboard resolution. Remember to dispose this generator after use when you initialize it explicitly.
    /// </summary>
    public Generator(double width, double height)
        : this(ClientSessions.Runtime(null, width, height))
    {
    }

    private Generator(ClientLease lease)
        : base(new GeneratorAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Generator` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Generator;

    /// <summary>Creates the public layer client for a layer handle.</summary>
    protected override Layer CreateLayerClient(int handle) => Layer.CreateClient(ClientConfiguration, handle);

    /// <summary>Creates the public group client for a layer handle.</summary>
    protected override Group CreateGroupClient(int handle) => Group.CreateClient(ClientConfiguration, handle);

    /// <summary>Creates the public sprite client for a layer/sprite handle pair.</summary>
    protected override Sprite CreateSpriteClient(int layer, int sprite) => Sprite.CreateClient(ClientConfiguration, layer, sprite);

    /// <summary>Creates the public audio client sharing this generator runtime.</summary>
    protected override Audio CreateAudioClient() => Audio.CreateClient(ClientConfiguration);
}
