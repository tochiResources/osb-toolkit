#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Scene3dBase = global::tochiRes.osbTK.Client.Base.Runtime.Scene3d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Scene3d` client.
/// </summary>
public class Scene3d : Scene3dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Scene3d` client.
    /// </summary>
    public Scene3d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Scene3d(ClientLease lease)
        : base(new Scene3dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Scene3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Scene3d;


}
