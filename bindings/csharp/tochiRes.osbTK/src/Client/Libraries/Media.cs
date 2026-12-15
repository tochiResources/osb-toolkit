#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using MediaBase = global::tochiRes.osbTK.Client.Base.Libraries.Media;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Media` client.
/// </summary>
public class Media : MediaBase, IDisposable
{
    /// <summary>
    /// Creates a new `Media` client.
    /// </summary>
    public Media(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Media(ClientLease lease)
        : base(new MediaAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Media` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Media;


}
