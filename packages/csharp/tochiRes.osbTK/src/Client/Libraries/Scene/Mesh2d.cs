#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Mesh2dBase = global::tochiRes.osbTK.Client.Base.Libraries.Mesh2d;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Mesh2d` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Mesh2d : Mesh2dBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Mesh2d` API client bound to the stateless native bridge.</summary>
    protected static new Mesh2dAPI Api =>
        new Mesh2dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
