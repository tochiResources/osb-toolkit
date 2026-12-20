#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Box2Base = global::tochiRes.osbTK.Client.Base.Core.Box2;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `Box2` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Box2 : Box2Base
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Box2` API client bound to the stateless native bridge.</summary>
    protected static new Box2API Api =>
        new Box2API(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
