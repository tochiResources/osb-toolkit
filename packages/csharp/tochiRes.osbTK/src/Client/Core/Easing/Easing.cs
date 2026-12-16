#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using EasingBase = global::tochiRes.osbTK.Client.Base.Core.Easing;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `Easing` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Easing : EasingBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Easing` API client bound to the stateless native bridge.</summary>
    protected static new EasingAPI Api =>
        new EasingAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
