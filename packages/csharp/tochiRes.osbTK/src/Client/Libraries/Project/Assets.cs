#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using AssetsBase = global::tochiRes.osbTK.Client.Base.Libraries.Assets;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Assets` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Assets : AssetsBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Assets` API client bound to the stateless native bridge.</summary>
    protected static new AssetsAPI Api =>
        new AssetsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
