#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Vector2Base = global::tochiRes.osbTK.Client.Base.Core.Vector2;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `Vector2` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Vector2 : Vector2Base
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Vector2` API client bound to the stateless native bridge.</summary>
    protected static new Vector2API Api =>
        new Vector2API(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
