#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Camera3dBase = global::tochiRes.osbTK.Client.Base.Libraries.Camera3d;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Camera3d` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Camera3d : Camera3dBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Camera3d` API client bound to the stateless native bridge.</summary>
    protected static new Camera3dAPI Api =>
        new Camera3dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
