#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using CommandBase = global::tochiRes.osbTK.Client.Base.Core.Command;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `Command` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Command : CommandBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Command` API client bound to the stateless native bridge.</summary>
    protected static new CommandAPI Api =>
        new CommandAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
