#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ChannelEffectsBase = global::tochiRes.osbTK.Client.Base.Libraries.ChannelEffects;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ChannelEffects` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class ChannelEffects : ChannelEffectsBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ChannelEffects` API client bound to the stateless native bridge.</summary>
    protected static new ChannelEffectsAPI Api =>
        new ChannelEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
