#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using KeyframeBase = global::tochiRes.osbTK.Client.Base.Core.Keyframe;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Keyframe` client.
/// </summary>
public class Keyframe : KeyframeBase, IDisposable
{
    /// <summary>
    /// Creates a new `Keyframe` client.
    /// </summary>
    public Keyframe(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Keyframe(ClientLease lease)
        : base(new KeyframeAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Keyframe` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Keyframe;


}
