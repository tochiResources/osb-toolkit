#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using GeneratorBase = global::tochiRes.osbTK.Client.Base.Runtime.Generator;

namespace tochiRes.osbTK;

/// <summary>
/// The abstract storyboard effect generator. Subclass it, override
/// <see cref="Generate"/> and drive the storyboard through the generated
/// effect-script surface. It mirrors the concrete
/// <see cref="Client.Runtime.Generator"/> while inheriting the generated
/// abstract base generator.
/// </summary>
public abstract class Generator : GeneratorBase, IGenerator
{
    /// <summary>Creates a generator for a storyboard with the default 640x480 resolution.</summary>
    protected Generator()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a generator for a storyboard of the given resolution.</summary>
    protected Generator(double width, double height = 480)
        : this(new GeneratorOptions { Width = width, Height = height })
    {
    }

    /// <summary>Creates a generator using the given generator options.</summary>
    protected Generator(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480))
    {
    }

    private Generator(ClientLease lease)
        : base(lease.Configuration, new GeneratorAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>Creates the public layer client for a layer handle.</summary>
    protected override Client.Runtime.Layer CreateLayerClient(int handle) =>
        Client.Runtime.Layer.CreateClient(ClientConfiguration, handle);

    /// <summary>Creates the public group client for a layer handle.</summary>
    protected override Client.Runtime.Group CreateGroupClient(int handle) =>
        Client.Runtime.Group.CreateClient(ClientConfiguration, handle);

    /// <summary>Creates the public sprite client for a layer/sprite handle pair.</summary>
    protected override Client.Runtime.Sprite CreateSpriteClient(int layer, int sprite) =>
        Client.Runtime.Sprite.CreateClient(ClientConfiguration, layer, sprite);

    /// <summary>Creates the public audio client sharing this generator runtime.</summary>
    protected override Client.Runtime.Audio CreateAudioClient() =>
        Client.Runtime.Audio.CreateClient(ClientConfiguration);
}
