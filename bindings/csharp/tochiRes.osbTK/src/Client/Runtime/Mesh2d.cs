#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Mesh2dBase = global::tochiRes.osbTK.Client.Base.Runtime.Mesh2d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Mesh2d` client.
/// </summary>
public class Mesh2d : Mesh2dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Mesh2d` client.
    /// </summary>
    public Mesh2d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Mesh2d(ClientLease lease)
        : base(new Mesh2dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Mesh2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Mesh2d;


}
