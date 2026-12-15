#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Scene2dBase = global::tochiRes.osbTK.Client.Base.Runtime.Scene2d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Scene2d` client.
/// </summary>
public class Scene2d : Scene2dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Scene2d` client.
    /// </summary>
    public Scene2d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Scene2d(ClientLease lease)
        : base(new Scene2dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Scene2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Scene2d;


}
