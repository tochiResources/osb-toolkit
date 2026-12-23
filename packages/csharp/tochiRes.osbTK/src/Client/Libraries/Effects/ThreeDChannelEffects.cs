#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ThreeDChannelEffectsBase = global::tochiRes.osbTK.Client.Base.Libraries.ThreeDChannelEffects;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ThreeDChannelEffects` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class ThreeDChannelEffects : ThreeDChannelEffectsBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ThreeDChannelEffects` API client bound to the stateless native bridge.</summary>
    protected static new ThreeDChannelEffectsAPI Api =>
        new ThreeDChannelEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
