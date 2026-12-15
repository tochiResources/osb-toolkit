#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ColorBase = global::tochiRes.osbTK.Client.Base.Core.Color;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Color` client.
/// </summary>
public class Color : ColorBase, IDisposable
{
    /// <summary>
    /// Creates a new `Color` client.
    /// </summary>
    public Color(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Color(ClientLease lease)
        : base(new ColorAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Color` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Color;


}
