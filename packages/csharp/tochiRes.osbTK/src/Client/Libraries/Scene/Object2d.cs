#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Object2dBase = global::tochiRes.osbTK.Client.Base.Libraries.Object2d;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Object2d` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Object2d : Object2dBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Object2d` API client bound to the stateless native bridge.</summary>
    protected static new Object2dAPI Api =>
        new Object2dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
