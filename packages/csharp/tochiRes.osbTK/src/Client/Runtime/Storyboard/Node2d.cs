#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Node2dBase = global::tochiRes.osbTK.Client.Base.Runtime.Node2d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Node2d` runtime value client. Initialize it directly or obtain it from the `Generator` factories; remember to call `Dispose()` after use when initialized explicitly.
/// </summary>
public class Node2d : Node2dBase, IDisposable
{
    /// <summary>The bound runtime value model.</summary>
    public object Value => RawValue;

    /// <summary>Creates a new `Node2d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly.</summary>
    public Node2d()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a new `Node2d` client using the given generator options. Remember to dispose it after use when initialized explicitly.</summary>
    public Node2d(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    /// <summary>Creates a new `Node2d` client bound to the given value model. Remember to dispose it after use when initialized explicitly.</summary>
    public Node2d(Model.Node2d value, GeneratorOptions options = null)
        : this(value, ClientSessions.Runtime(
            (options ?? new GeneratorOptions()).Configuration,
            (options ?? new GeneratorOptions()).Width ?? 640,
            (options ?? new GeneratorOptions()).Height ?? 480,
            (options ?? new GeneratorOptions()).Filesystem))
    {
    }

    private Node2d(object value, ClientLease lease)
        : this(lease.Configuration, new Node2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
    {
    }

    private Node2d(ClientLease lease)
        : this(lease.Configuration, new Node2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease)
    {
    }

    private Node2d(Configuration configuration, Node2dAPI api, ClientLease lease, object value = null)
        : base(configuration, api, value)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static Node2d CreateClient(Configuration configuration = null, object value = null) =>
        new Node2dImpl(ClientSessions.Runtime(configuration), value);

    /// <summary>
    /// Returns whether `value` is a `Node2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Node2dBase;

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected override object CreateValueClient(string tag, object value)
    {
        switch (tag)
        {
            case "Node2d":
                return Node2d.CreateClient(ClientConfiguration, value);
            case "Object2d":
                return global::tochiRes.osbTK.Client.Runtime.Object2d.CreateClient(ClientConfiguration, value);
            default:
                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));
        }
    }

    private sealed class Node2dImpl : Node2d
    {
        internal Node2dImpl(ClientLease lease, object value = null)
            : base(lease.Configuration, new Node2dAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
        {
        }
    }
}
