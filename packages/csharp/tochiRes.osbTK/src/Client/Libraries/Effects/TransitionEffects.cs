#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using TransitionEffectsBase = global::tochiRes.osbTK.Client.Base.Libraries.TransitionEffects;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `TransitionEffects` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class TransitionEffects : TransitionEffectsBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `TransitionEffects` API client bound to the stateless native bridge.</summary>
    protected static new TransitionEffectsAPI Api =>
        new TransitionEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
