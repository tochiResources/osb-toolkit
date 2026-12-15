#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Object3dBase = global::tochiRes.osbTK.Client.Base.Runtime.Object3d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Object3d` client.
/// </summary>
public class Object3d : Object3dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Object3d` client.
    /// </summary>
    public Object3d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Object3d(ClientLease lease)
        : base(new Object3dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Object3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Object3d;


}
