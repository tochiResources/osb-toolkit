#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using LoopBase = global::tochiRes.osbTK.Client.Base.Libraries.Loop;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Loop` client.
/// </summary>
public class Loop : LoopBase, IDisposable
{
    /// <summary>
    /// Creates a new `Loop` client.
    /// </summary>
    public Loop(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Loop(ClientLease lease)
        : base(new LoopAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Loop` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Loop;


}
