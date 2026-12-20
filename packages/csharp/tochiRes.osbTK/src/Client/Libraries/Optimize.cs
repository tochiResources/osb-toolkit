#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using OptimizeBase = global::tochiRes.osbTK.Client.Base.Libraries.Optimize;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Optimize` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Optimize : OptimizeBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Optimize` API client bound to the stateless native bridge.</summary>
    protected static new OptimizeAPI Api =>
        new OptimizeAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
