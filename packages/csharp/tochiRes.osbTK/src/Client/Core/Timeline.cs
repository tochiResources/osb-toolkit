#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using TimelineBase = global::tochiRes.osbTK.Client.Base.Core.Timeline;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `Timeline` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Timeline : TimelineBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Timeline` API client bound to the stateless native bridge.</summary>
    protected static new TimelineAPI Api =>
        new TimelineAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
