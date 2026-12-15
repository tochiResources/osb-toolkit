#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using BeatmapBase = global::tochiRes.osbTK.Client.Base.Runtime.Beatmap;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Beatmap` client.
/// </summary>
public class Beatmap : BeatmapBase, IDisposable
{
    /// <summary>
    /// Creates a new `Beatmap` client.
    /// </summary>
    public Beatmap(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Beatmap(ClientLease lease)
        : base(new BeatmapAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Beatmap` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Beatmap;


}
