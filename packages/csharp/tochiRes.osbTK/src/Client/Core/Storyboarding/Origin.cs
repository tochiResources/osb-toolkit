#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using OriginBase = global::tochiRes.osbTK.Client.Base.Core.Origin;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `Origin` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Origin : OriginBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Origin` API client bound to the stateless native bridge.</summary>
    protected static new OriginAPI Api =>
        new OriginAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
