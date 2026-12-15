#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ImageBase = global::tochiRes.osbTK.Client.Base.Libraries.Image;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Image` client.
/// </summary>
public class Image : ImageBase, IDisposable
{
    /// <summary>
    /// Creates a new `Image` client.
    /// </summary>
    public Image(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Image(ClientLease lease)
        : base(new ImageAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Image` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Image;


}
