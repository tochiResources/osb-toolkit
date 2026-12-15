#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ControlPointBase = global::tochiRes.osbTK.Client.Base.Runtime.ControlPoint;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `ControlPoint` client.
/// </summary>
public class ControlPoint : ControlPointBase, IDisposable
{
    /// <summary>
    /// Creates a new `ControlPoint` client.
    /// </summary>
    public ControlPoint(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private ControlPoint(ClientLease lease)
        : base(new ControlPointAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `ControlPoint` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is ControlPoint;


}
