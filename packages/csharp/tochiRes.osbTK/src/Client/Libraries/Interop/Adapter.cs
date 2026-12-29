#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using AdapterBase = global::tochiRes.osbTK.Client.Base.Libraries.Adapter;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Adapter` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Adapter : AdapterBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Adapter` API client bound to the stateless native bridge.</summary>
    protected static new AdapterAPI Api =>
        new AdapterAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
