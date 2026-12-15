#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Node3dBase = global::tochiRes.osbTK.Client.Base.Runtime.Node3d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Node3d` client.
/// </summary>
public class Node3d : Node3dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Node3d` client.
    /// </summary>
    public Node3d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Node3d(ClientLease lease)
        : base(new Node3dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Node3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Node3d;


}
