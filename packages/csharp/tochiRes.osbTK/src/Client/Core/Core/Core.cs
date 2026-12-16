#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using CoreBase = global::tochiRes.osbTK.Client.Base.Core.Core;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `Core` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Core : CoreBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Core` API client bound to the stateless native bridge.</summary>
    protected static new CoreAPI Api =>
        new CoreAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
