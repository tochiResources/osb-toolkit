#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using BlurSharpenEffectsBase = global::tochiRes.osbTK.Client.Base.Libraries.BlurSharpenEffects;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `BlurSharpenEffects` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class BlurSharpenEffects : BlurSharpenEffectsBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `BlurSharpenEffects` API client bound to the stateless native bridge.</summary>
    protected static new BlurSharpenEffectsAPI Api =>
        new BlurSharpenEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
