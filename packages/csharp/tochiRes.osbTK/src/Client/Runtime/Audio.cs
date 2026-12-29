#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using AudioBase = global::tochiRes.osbTK.Client.Base.Runtime.Audio;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The abstract OsbClient `Audio` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
/// </summary>
public abstract class Audio : AudioBase, IDisposable
{
    private Audio(Configuration configuration, AudioAPI api, ClientLease lease)
        : base(configuration, api)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static Audio CreateClient(Configuration configuration = null) =>
        new AudioImpl(ClientSessions.Runtime(configuration));

    /// <summary>
    /// Returns whether `value` is a `Audio` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is AudioBase;



    private sealed class AudioImpl : Audio
    {
        internal AudioImpl(ClientLease lease)
            : base(lease.Configuration, new AudioAPI(lease.Transport, lease.Transport, lease.Configuration), lease)
        {
        }
    }
}
