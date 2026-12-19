#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ParsingBase = global::tochiRes.osbTK.Client.Base.Core.Parsing;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `Parsing` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Parsing : ParsingBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Parsing` API client bound to the stateless native bridge.</summary>
    protected static new ParsingAPI Api =>
        new ParsingAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
