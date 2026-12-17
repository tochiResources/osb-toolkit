#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Scene3dBase = global::tochiRes.osbTK.Client.Base.Runtime.Scene3d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Scene3d` runtime value client. Initialize it directly or obtain it from the `Generator` factories; remember to call `Dispose()` after use when initialized explicitly.
/// </summary>
public class Scene3d : Scene3dBase, IDisposable
{
    /// <summary>The bound runtime value model.</summary>
    public object Value => RawValue;

    /// <summary>Creates a new `Scene3d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly.</summary>
    public Scene3d()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a new `Scene3d` client using the given generator options. Remember to dispose it after use when initialized explicitly.</summary>
    public Scene3d(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    /// <summary>Creates a new `Scene3d` client bound to the given value model. Remember to dispose it after use when initialized explicitly.</summary>
    public Scene3d(Model.Scene3d value, GeneratorOptions options = null)
        : this(value, ClientSessions.Runtime(
            (options ?? new GeneratorOptions()).Configuration,
            (options ?? new GeneratorOptions()).Width ?? 640,
            (options ?? new GeneratorOptions()).Height ?? 480,
            (options ?? new GeneratorOptions()).Filesystem))
    {
    }

    private Scene3d(object value, ClientLease lease)
        : this(lease.Configuration, new Scene3dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
    {
    }

    private Scene3d(ClientLease lease)
        : this(lease.Configuration, new Scene3dAPI(lease.Transport, lease.Transport, lease.Configuration), lease)
    {
    }

    private Scene3d(Configuration configuration, Scene3dAPI api, ClientLease lease, object value = null)
        : base(configuration, api, value)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static Scene3d CreateClient(Configuration configuration = null, object value = null) =>
        new Scene3dImpl(ClientSessions.Runtime(configuration), value);

    /// <summary>
    /// Returns whether `value` is a `Scene3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Scene3dBase;

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected override object CreateValueClient(string tag, object value)
    {
        switch (tag)
        {
            case "Animation3d":
                return global::tochiRes.osbTK.Client.Runtime.Animation3d.CreateClient(ClientConfiguration, value);
            case "Camera2d":
                return global::tochiRes.osbTK.Client.Runtime.Camera2d.CreateClient(ClientConfiguration, value);
            case "Camera3d":
                return global::tochiRes.osbTK.Client.Runtime.Camera3d.CreateClient(ClientConfiguration, value);
            case "Line3d":
                return global::tochiRes.osbTK.Client.Runtime.Line3d.CreateClient(ClientConfiguration, value);
            case "Mesh3d":
                return global::tochiRes.osbTK.Client.Runtime.Mesh3d.CreateClient(ClientConfiguration, value);
            case "Node3d":
                return global::tochiRes.osbTK.Client.Runtime.Node3d.CreateClient(ClientConfiguration, value);
            case "Object3d":
                return global::tochiRes.osbTK.Client.Runtime.Object3d.CreateClient(ClientConfiguration, value);
            case "Scene3d":
                return Scene3d.CreateClient(ClientConfiguration, value);
            case "Sprite3d":
                return global::tochiRes.osbTK.Client.Runtime.Sprite3d.CreateClient(ClientConfiguration, value);
            case "Triangle3d":
                return global::tochiRes.osbTK.Client.Runtime.Triangle3d.CreateClient(ClientConfiguration, value);
            default:
                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));
        }
    }

    private sealed class Scene3dImpl : Scene3d
    {
        internal Scene3dImpl(ClientLease lease, object value = null)
            : base(lease.Configuration, new Scene3dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
        {
        }
    }
}
