#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Line3dBase = global::tochiRes.osbTK.Client.Base.Runtime.Line3d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Line3d` client.
/// </summary>
public class Line3d : Line3dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Line3d` client.
    /// </summary>
    public Line3d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Line3d(ClientLease lease)
        : base(new Line3dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Line3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Line3d;


}
