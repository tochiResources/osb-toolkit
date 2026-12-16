#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using BeatmapBase = global::tochiRes.osbTK.Client.Base.Libraries.Beatmap;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Beatmap` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Beatmap : BeatmapBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Beatmap` API client bound to the stateless native bridge.</summary>
    protected static new BeatmapAPI Api =>
        new BeatmapAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
