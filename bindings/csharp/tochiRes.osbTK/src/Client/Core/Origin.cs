#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using OriginBase = global::tochiRes.osbTK.Client.Base.Core.Origin;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Origin` client.
/// </summary>
public class Origin : OriginBase, IDisposable
{
    /// <summary>
    /// Creates a new `Origin` client.
    /// </summary>
    public Origin(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Origin(ClientLease lease)
        : base(new OriginAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Origin` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Origin;


}
