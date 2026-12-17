#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Scene2dBase = global::tochiRes.osbTK.Client.Base.Runtime.Scene2d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Scene2d` runtime value client. Initialize it directly or obtain it from the `Generator` factories; remember to call `Dispose()` after use when initialized explicitly.
/// </summary>
public class Scene2d : Scene2dBase, IDisposable
{
    /// <summary>The bound runtime value model.</summary>
    public object Value => RawValue;

    /// <summary>Creates a new `Scene2d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly.</summary>
    public Scene2d()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a new `Scene2d` client using the given generator options. Remember to dispose it after use when initialized explicitly.</summary>
    public Scene2d(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    /// <summary>Creates a new `Scene2d` client bound to the given value model. Remember to dispose it after use when initialized explicitly.</summary>
    public Scene2d(Model.Scene2d value, GeneratorOptions options = null)
        : this(value, ClientSessions.Runtime(
            (options ?? new GeneratorOptions()).Configuration,
            (options ?? new GeneratorOptions()).Width ?? 640,
            (options ?? new GeneratorOptions()).Height ?? 480,
            (options ?? new GeneratorOptions()).Filesystem))
    {
    }

    private Scene2d(object value, ClientLease lease)
        : this(lease.Configuration, new Scene2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
    {
    }

    private Scene2d(ClientLease lease)
        : this(lease.Configuration, new Scene2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease)
    {
    }

    private Scene2d(Configuration configuration, Scene2dAPI api, ClientLease lease, object value = null)
        : base(configuration, api, value)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static Scene2d CreateClient(Configuration configuration = null, object value = null) =>
        new Scene2dImpl(ClientSessions.Runtime(configuration), value);

    /// <summary>
    /// Returns whether `value` is a `Scene2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Scene2dBase;

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected override object CreateValueClient(string tag, object value)
    {
        switch (tag)
        {
            case "Animation2d":
                return global::tochiRes.osbTK.Client.Runtime.Animation2d.CreateClient(ClientConfiguration, value);
            case "Camera2d":
                return global::tochiRes.osbTK.Client.Runtime.Camera2d.CreateClient(ClientConfiguration, value);
            case "Camera3d":
                return global::tochiRes.osbTK.Client.Runtime.Camera3d.CreateClient(ClientConfiguration, value);
            case "Line2d":
                return global::tochiRes.osbTK.Client.Runtime.Line2d.CreateClient(ClientConfiguration, value);
            case "Mesh2d":
                return global::tochiRes.osbTK.Client.Runtime.Mesh2d.CreateClient(ClientConfiguration, value);
            case "Node2d":
                return global::tochiRes.osbTK.Client.Runtime.Node2d.CreateClient(ClientConfiguration, value);
            case "Object2d":
                return global::tochiRes.osbTK.Client.Runtime.Object2d.CreateClient(ClientConfiguration, value);
            case "Scene2d":
                return Scene2d.CreateClient(ClientConfiguration, value);
            case "Sprite2d":
                return global::tochiRes.osbTK.Client.Runtime.Sprite2d.CreateClient(ClientConfiguration, value);
            case "Triangle2d":
                return global::tochiRes.osbTK.Client.Runtime.Triangle2d.CreateClient(ClientConfiguration, value);
            default:
                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));
        }
    }

    private sealed class Scene2dImpl : Scene2d
    {
        internal Scene2dImpl(ClientLease lease, object value = null)
            : base(lease.Configuration, new Scene2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
        {
        }
    }
}
