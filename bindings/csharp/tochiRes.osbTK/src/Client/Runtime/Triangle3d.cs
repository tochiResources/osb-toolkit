#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Triangle3dBase = global::tochiRes.osbTK.Client.Base.Runtime.Triangle3d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Triangle3d` client.
/// </summary>
public class Triangle3d : Triangle3dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Triangle3d` client.
    /// </summary>
    public Triangle3d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Triangle3d(ClientLease lease)
        : base(new Triangle3dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Triangle3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Triangle3d;


}
