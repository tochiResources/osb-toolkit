#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ImageGenBase = global::tochiRes.osbTK.Client.Base.Libraries.ImageGen;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `ImageGen` client.
/// </summary>
public class ImageGen : ImageGenBase, IDisposable
{
    /// <summary>
    /// Creates a new `ImageGen` client.
    /// </summary>
    public ImageGen(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private ImageGen(ClientLease lease)
        : base(new ImageGenAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `ImageGen` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is ImageGen;


}
