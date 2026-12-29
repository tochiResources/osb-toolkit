#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using SimulationEffectsBase = global::tochiRes.osbTK.Client.Base.Libraries.SimulationEffects;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `SimulationEffects` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class SimulationEffects : SimulationEffectsBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `SimulationEffects` API client bound to the stateless native bridge.</summary>
    protected static new SimulationEffectsAPI Api =>
        new SimulationEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
