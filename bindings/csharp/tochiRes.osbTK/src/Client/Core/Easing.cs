#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using EasingBase = global::tochiRes.osbTK.Client.Base.Core.Easing;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Easing` client.
/// </summary>
public class Easing : EasingBase, IDisposable
{
    /// <summary>
    /// Creates a new `Easing` client.
    /// </summary>
    public Easing(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Easing(ClientLease lease)
        : base(new EasingAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Easing` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Easing;


}
