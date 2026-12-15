#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using HelpersBase = global::tochiRes.osbTK.Client.Base.Runtime.Helpers;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Helpers` client.
/// </summary>
public class Helpers : HelpersBase, IDisposable
{
    /// <summary>
    /// Creates a new `Helpers` client.
    /// </summary>
    public Helpers(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Helpers(ClientLease lease)
        : base(new HelpersAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Helpers` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Helpers;


}
