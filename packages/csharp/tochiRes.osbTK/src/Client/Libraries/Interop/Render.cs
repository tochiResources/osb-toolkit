#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using RenderBase = global::tochiRes.osbTK.Client.Base.Libraries.Render;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Render` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Render : RenderBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Render` API client bound to the stateless native bridge.</summary>
    protected static new RenderAPI Api =>
        new RenderAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
