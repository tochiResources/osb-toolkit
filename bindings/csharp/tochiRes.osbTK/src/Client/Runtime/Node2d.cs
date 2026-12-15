#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Node2dBase = global::tochiRes.osbTK.Client.Base.Runtime.Node2d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Node2d` client.
/// </summary>
public class Node2d : Node2dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Node2d` client.
    /// </summary>
    public Node2d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Node2d(ClientLease lease)
        : base(new Node2dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Node2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Node2d;


}
