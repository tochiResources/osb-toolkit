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
        : this(new GeneratorOptions())
    {
    }

    /// <summary>
    /// Creates a new `Generator` client with the given storyboard resolution. Remember to dispose this generator after use when you initialize it explicitly.
    /// </summary>
    public Generator(double width, double height = 480)
        : this(new GeneratorOptions { Width = width, Height = height })
    {
    }

    /// <summary>
    /// Creates a new `Generator` client using the given options. Remember to dispose this generator after use when you initialize it explicitly.
    /// </summary>
    public Generator(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    private Generator(ClientLease lease)
        : base(lease.Configuration, new GeneratorAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Generator` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is GeneratorBase;

    /// <summary>Creates the public layer client for a layer handle.</summary>
    protected override Layer CreateLayerClient(int handle) => Layer.CreateClient(ClientConfiguration, handle);

    /// <summary>Creates the public group client for a layer handle.</summary>
    protected override Group CreateGroupClient(int handle) => Group.CreateClient(ClientConfiguration, handle);

    /// <summary>Creates the public sprite client for a layer/sprite handle pair.</summary>
    protected override Sprite CreateSpriteClient(int layer, int sprite) => Sprite.CreateClient(ClientConfiguration, layer, sprite);

    /// <summary>Creates the public audio client sharing this generator runtime.</summary>
    protected override Audio CreateAudioClient() => Audio.CreateClient(ClientConfiguration);

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected override object CreateValueClient(string tag, object value)
    {
        switch (tag)
        {
            case "Animation2d":
                return global::tochiRes.osbTK.Client.Runtime.Animation2d.CreateClient(ClientConfiguration, value);
            case "Animation3d":
                return global::tochiRes.osbTK.Client.Runtime.Animation3d.CreateClient(ClientConfiguration, value);
            case "Beatmap":
                return global::tochiRes.osbTK.Client.Runtime.Beatmap.CreateClient(ClientConfiguration, value);
            case "Camera2d":
                return global::tochiRes.osbTK.Client.Runtime.Camera2d.CreateClient(ClientConfiguration, value);
            case "Camera3d":
                return global::tochiRes.osbTK.Client.Runtime.Camera3d.CreateClient(ClientConfiguration, value);
            case "ControlPoint":
                return global::tochiRes.osbTK.Client.Runtime.ControlPoint.CreateClient(ClientConfiguration, value);
            case "EffectLayer2d":
                return global::tochiRes.osbTK.Client.Runtime.EffectLayer2d.CreateClient(ClientConfiguration, value);
            case "EffectLayer3d":
                return global::tochiRes.osbTK.Client.Runtime.EffectLayer3d.CreateClient(ClientConfiguration, value);
            case "Layer2d":
                return global::tochiRes.osbTK.Client.Runtime.Layer2d.CreateClient(ClientConfiguration, value);
            case "Layer3d":
                return global::tochiRes.osbTK.Client.Runtime.Layer3d.CreateClient(ClientConfiguration, value);
            case "Line2d":
                return global::tochiRes.osbTK.Client.Runtime.Line2d.CreateClient(ClientConfiguration, value);
            case "Line3d":
                return global::tochiRes.osbTK.Client.Runtime.Line3d.CreateClient(ClientConfiguration, value);
            case "Mesh2d":
                return global::tochiRes.osbTK.Client.Runtime.Mesh2d.CreateClient(ClientConfiguration, value);
            case "Mesh3d":
                return global::tochiRes.osbTK.Client.Runtime.Mesh3d.CreateClient(ClientConfiguration, value);
            case "Node2d":
                return global::tochiRes.osbTK.Client.Runtime.Node2d.CreateClient(ClientConfiguration, value);
            case "Node3d":
                return global::tochiRes.osbTK.Client.Runtime.Node3d.CreateClient(ClientConfiguration, value);
            case "Object2d":
                return global::tochiRes.osbTK.Client.Runtime.Object2d.CreateClient(ClientConfiguration, value);
            case "Object3d":
                return global::tochiRes.osbTK.Client.Runtime.Object3d.CreateClient(ClientConfiguration, value);
            case "Scene2d":
                return global::tochiRes.osbTK.Client.Runtime.Scene2d.CreateClient(ClientConfiguration, value);
            case "Scene3d":
                return global::tochiRes.osbTK.Client.Runtime.Scene3d.CreateClient(ClientConfiguration, value);
            case "Sprite2d":
                return global::tochiRes.osbTK.Client.Runtime.Sprite2d.CreateClient(ClientConfiguration, value);
            case "Sprite3d":
                return global::tochiRes.osbTK.Client.Runtime.Sprite3d.CreateClient(ClientConfiguration, value);
            case "StoryboardObjectGenerator":
                return global::tochiRes.osbTK.Client.Runtime.StoryboardObjectGenerator.CreateClient(ClientConfiguration, value);
            case "StoryboardObjectScene2d":
                return global::tochiRes.osbTK.Client.Runtime.StoryboardObjectScene2d.CreateClient(ClientConfiguration, value);
            case "StoryboardObjectScene3d":
                return global::tochiRes.osbTK.Client.Runtime.StoryboardObjectScene3d.CreateClient(ClientConfiguration, value);
            case "Triangle2d":
                return global::tochiRes.osbTK.Client.Runtime.Triangle2d.CreateClient(ClientConfiguration, value);
            case "Triangle3d":
                return global::tochiRes.osbTK.Client.Runtime.Triangle3d.CreateClient(ClientConfiguration, value);
            case "World":
                return global::tochiRes.osbTK.Client.Runtime.World.CreateClient(ClientConfiguration, value);
            case "World2d":
                return global::tochiRes.osbTK.Client.Runtime.World2d.CreateClient(ClientConfiguration, value);
            case "World3d":
                return global::tochiRes.osbTK.Client.Runtime.World3d.CreateClient(ClientConfiguration, value);
            default:
                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));
        }
    }
}
