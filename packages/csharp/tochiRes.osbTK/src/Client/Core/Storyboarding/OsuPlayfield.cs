#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using OsuPlayfieldBase = global::tochiRes.osbTK.Client.Base.Core.OsuPlayfield;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `OsuPlayfield` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class OsuPlayfield : OsuPlayfieldBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `OsuPlayfield` API client bound to the stateless native bridge.</summary>
    protected static new OsuPlayfieldAPI Api =>
        new OsuPlayfieldAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
