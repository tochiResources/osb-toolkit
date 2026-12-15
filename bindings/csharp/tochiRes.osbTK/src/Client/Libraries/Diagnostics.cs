#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using DiagnosticsBase = global::tochiRes.osbTK.Client.Base.Libraries.Diagnostics;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Diagnostics` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Diagnostics : DiagnosticsBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Diagnostics` API client bound to the stateless native bridge.</summary>
    protected static new DiagnosticsAPI Api =>
        new DiagnosticsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
