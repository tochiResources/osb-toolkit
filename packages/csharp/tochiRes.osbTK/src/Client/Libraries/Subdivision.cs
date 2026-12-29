#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using SubdivisionBase = global::tochiRes.osbTK.Client.Base.Libraries.Subdivision;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Subdivision` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Subdivision : SubdivisionBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Subdivision` API client bound to the stateless native bridge.</summary>
    protected static new SubdivisionAPI Api =>
        new SubdivisionAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
