#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ProceduralBase = global::tochiRes.osbTK.Client.Base.Libraries.Procedural;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Procedural` client.
/// </summary>
public class Procedural : ProceduralBase, IDisposable
{
    /// <summary>
    /// Creates a new `Procedural` client.
    /// </summary>
    public Procedural(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Procedural(ClientLease lease)
        : base(new ProceduralAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Procedural` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Procedural;


}
