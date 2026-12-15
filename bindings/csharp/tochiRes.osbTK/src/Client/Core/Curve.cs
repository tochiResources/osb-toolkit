#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using CurveBase = global::tochiRes.osbTK.Client.Base.Core.Curve;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Curve` client.
/// </summary>
public class Curve : CurveBase, IDisposable
{
    /// <summary>
    /// Creates a new `Curve` client.
    /// </summary>
    public Curve(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Curve(ClientLease lease)
        : base(new CurveAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Curve` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Curve;


}
