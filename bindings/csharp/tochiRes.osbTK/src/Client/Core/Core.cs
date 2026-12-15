#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using CoreBase = global::tochiRes.osbTK.Client.Base.Core.Core;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Core` client.
/// </summary>
public class Core : CoreBase, IDisposable
{
    /// <summary>
    /// Creates a new `Core` client.
    /// </summary>
    public Core(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Core(ClientLease lease)
        : base(new CoreAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Core` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Core;


}
