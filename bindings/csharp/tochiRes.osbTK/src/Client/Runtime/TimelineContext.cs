#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using TimelineContextBase = global::tochiRes.osbTK.Client.Base.Runtime.TimelineContext;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `TimelineContext` client.
/// </summary>
public class TimelineContext : TimelineContextBase, IDisposable
{
    /// <summary>
    /// Creates a new `TimelineContext` client.
    /// </summary>
    public TimelineContext(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private TimelineContext(ClientLease lease)
        : base(new TimelineContextAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `TimelineContext` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is TimelineContext;


}
