#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ImportPlanBase = global::tochiRes.osbTK.Client.Base.Libraries.ImportPlan;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ImportPlan` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class ImportPlan : ImportPlanBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ImportPlan` API client bound to the stateless native bridge.</summary>
    protected static new ImportPlanAPI Api =>
        new ImportPlanAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
