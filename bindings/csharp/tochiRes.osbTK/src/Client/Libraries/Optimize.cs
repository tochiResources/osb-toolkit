#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using OptimizeBase = global::tochiRes.osbTK.Client.Base.Libraries.Optimize;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Optimize` client.
/// </summary>
public class Optimize : OptimizeBase, IDisposable
{
    /// <summary>
    /// Creates a new `Optimize` client.
    /// </summary>
    public Optimize(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Optimize(ClientLease lease)
        : base(new OptimizeAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Optimize` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Optimize;


}
