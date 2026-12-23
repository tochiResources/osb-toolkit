#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ImmersiveVideoEffectsBase = global::tochiRes.osbTK.Client.Base.Libraries.ImmersiveVideoEffects;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ImmersiveVideoEffects` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class ImmersiveVideoEffects : ImmersiveVideoEffectsBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ImmersiveVideoEffects` API client bound to the stateless native bridge.</summary>
    protected static new ImmersiveVideoEffectsAPI Api =>
        new ImmersiveVideoEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
