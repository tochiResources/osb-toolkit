#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Object2dBase = global::tochiRes.osbTK.Client.Base.Runtime.Object2d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Object2d` client.
/// </summary>
public class Object2d : Object2dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Object2d` client.
    /// </summary>
    public Object2d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Object2d(ClientLease lease)
        : base(new Object2dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Object2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Object2d;


}
