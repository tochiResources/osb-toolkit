#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ColorCorrectionEffectsBase = global::tochiRes.osbTK.Client.Base.Libraries.ColorCorrectionEffects;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ColorCorrectionEffects` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class ColorCorrectionEffects : ColorCorrectionEffectsBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ColorCorrectionEffects` API client bound to the stateless native bridge.</summary>
    protected static new ColorCorrectionEffectsAPI Api =>
        new ColorCorrectionEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
