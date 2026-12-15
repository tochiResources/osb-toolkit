#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Triangle2dBase = global::tochiRes.osbTK.Client.Base.Runtime.Triangle2d;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Triangle2d` client.
/// </summary>
public class Triangle2d : Triangle2dBase, IDisposable
{
    /// <summary>
    /// Creates a new `Triangle2d` client.
    /// </summary>
    public Triangle2d(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Triangle2d(ClientLease lease)
        : base(new Triangle2dAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Triangle2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Triangle2d;


}
