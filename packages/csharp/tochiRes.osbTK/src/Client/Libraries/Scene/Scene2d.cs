#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Scene2dBase = global::tochiRes.osbTK.Client.Base.Libraries.Scene2d;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Scene2d` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Scene2d : Scene2dBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Scene2d` API client bound to the stateless native bridge.</summary>
    protected static new Scene2dAPI Api =>
        new Scene2dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
