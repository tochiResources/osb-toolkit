#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using AudioBase = global::tochiRes.osbTK.Client.Base.Runtime.Audio;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Audio` client.
/// </summary>
public class Audio : AudioBase, IDisposable
{
    /// <summary>
    /// Creates a new `Audio` client.
    /// </summary>
    public Audio(Configuration configuration = null)
        : this(ClientSessions.Runtime(configuration))
    {
    }

    private Audio(ClientLease lease)
        : base(new AudioAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Audio` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Audio;


}
