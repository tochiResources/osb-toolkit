#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using TimelineBase = global::tochiRes.osbTK.Client.Base.Core.Timeline;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Timeline` client.
/// </summary>
public class Timeline : TimelineBase, IDisposable
{
    /// <summary>
    /// Creates a new `Timeline` client.
    /// </summary>
    public Timeline(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Timeline(ClientLease lease)
        : base(new TimelineAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Timeline` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Timeline;


}
