#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ExpressionControlsEffectsBase = global::tochiRes.osbTK.Client.Base.Libraries.ExpressionControlsEffects;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ExpressionControlsEffects` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class ExpressionControlsEffects : ExpressionControlsEffectsBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ExpressionControlsEffects` API client bound to the stateless native bridge.</summary>
    protected static new ExpressionControlsEffectsAPI Api =>
        new ExpressionControlsEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
