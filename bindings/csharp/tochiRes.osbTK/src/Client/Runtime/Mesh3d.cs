#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Mesh3dBase = global::tochiRes.osbTK.Client.Base.Runtime.Mesh3d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Mesh3d` client.
/// </summary>
public class Mesh3d : Mesh3dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Mesh3d` client.
    /// </summary>
    public Mesh3d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Mesh3d(ClientLease lease)
        : base(new Mesh3dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Mesh3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Mesh3d;


}
