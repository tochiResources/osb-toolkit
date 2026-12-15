#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Camera3dBase = global::tochiRes.osbTK.Client.Base.Runtime.Camera3d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Camera3d` client.
/// </summary>
public class Camera3d : Camera3dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Camera3d` client.
    /// </summary>
    public Camera3d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Camera3d(ClientLease lease)
        : base(new Camera3dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Camera3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Camera3d;


}
