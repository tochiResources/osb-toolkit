#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using LoopBase = global::tochiRes.osbTK.Client.Base.Libraries.Loop;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Loop` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Loop : LoopBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Loop` API client bound to the stateless native bridge.</summary>
    protected static new LoopAPI Api =>
        new LoopAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
