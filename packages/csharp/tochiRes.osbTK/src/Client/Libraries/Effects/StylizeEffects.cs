#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using StylizeEffectsBase = global::tochiRes.osbTK.Client.Base.Libraries.StylizeEffects;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `StylizeEffects` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class StylizeEffects : StylizeEffectsBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `StylizeEffects` API client bound to the stateless native bridge.</summary>
    protected static new StylizeEffectsAPI Api =>
        new StylizeEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
