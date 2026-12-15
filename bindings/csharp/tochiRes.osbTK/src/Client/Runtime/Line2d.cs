#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Line2dBase = global::tochiRes.osbTK.Client.Base.Runtime.Line2d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Line2d` client.
/// </summary>
public class Line2d : Line2dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Line2d` client.
    /// </summary>
    public Line2d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Line2d(ClientLease lease)
        : base(new Line2dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Line2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Line2d;


}
