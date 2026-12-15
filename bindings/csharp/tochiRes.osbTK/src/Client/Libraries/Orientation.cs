#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using OrientationBase = global::tochiRes.osbTK.Client.Base.Libraries.Orientation;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Orientation` client.
/// </summary>
public class Orientation : OrientationBase, IDisposable
{
    /// <summary>
    /// Creates a new `Orientation` client.
    /// </summary>
    public Orientation(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Orientation(ClientLease lease)
        : base(new OrientationAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Orientation` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Orientation;


}
