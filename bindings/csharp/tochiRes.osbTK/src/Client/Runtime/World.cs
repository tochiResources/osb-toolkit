#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using WorldBase = global::tochiRes.osbTK.Client.Base.Runtime.World;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `World` client.
/// </summary>
public class World : WorldBase, IDisposable
{
    /// <summary>
    /// Creates a new `World` client.
    /// </summary>
    public World(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private World(ClientLease lease)
        : base(new WorldAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `World` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is World;


}
