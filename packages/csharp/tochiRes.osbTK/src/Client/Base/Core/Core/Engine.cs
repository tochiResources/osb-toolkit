#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Engine` base client.
/// </summary>
public abstract class Engine
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Engine` API client bound to the stateless native bridge.</summary>
    protected static EngineAPI Api =>
        new EngineAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Return the native osbTK engine version string.
    /// </summary>
    /// <returns>The runtime version</returns>
    public static string Version() => Api.Version().VarVersion;
}
