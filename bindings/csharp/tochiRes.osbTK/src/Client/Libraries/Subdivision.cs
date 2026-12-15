#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using SubdivisionBase = global::tochiRes.osbTK.Client.Base.Libraries.Subdivision;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Subdivision` client.
/// </summary>
public class Subdivision : SubdivisionBase, IDisposable
{
    /// <summary>
    /// Creates a new `Subdivision` client.
    /// </summary>
    public Subdivision(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Subdivision(ClientLease lease)
        : base(new SubdivisionAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Subdivision` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Subdivision;


}
