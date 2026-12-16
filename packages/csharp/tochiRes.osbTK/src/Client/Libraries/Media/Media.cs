#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using MediaBase = global::tochiRes.osbTK.Client.Base.Libraries.Media;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Media` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Media : MediaBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Media` API client bound to the stateless native bridge.</summary>
    protected static new MediaAPI Api =>
        new MediaAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
