#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Triangle3dBase = global::tochiRes.osbTK.Client.Base.Libraries.Triangle3d;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Triangle3d` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Triangle3d : Triangle3dBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Triangle3d` API client bound to the stateless native bridge.</summary>
    protected static new Triangle3dAPI Api =>
        new Triangle3dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
