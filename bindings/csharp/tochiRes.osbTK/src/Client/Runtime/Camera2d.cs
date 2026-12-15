#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Camera2dBase = global::tochiRes.osbTK.Client.Base.Runtime.Camera2d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Camera2d` client.
/// </summary>
public class Camera2d : Camera2dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Camera2d` client.
    /// </summary>
    public Camera2d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Camera2d(ClientLease lease)
        : base(new Camera2dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Camera2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Camera2d;


}
