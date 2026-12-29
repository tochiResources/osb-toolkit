#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ProjectBase = global::tochiRes.osbTK.Client.Base.Libraries.Project;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Project` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Project : ProjectBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Project` API client bound to the stateless native bridge.</summary>
    protected static new ProjectAPI Api =>
        new ProjectAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
