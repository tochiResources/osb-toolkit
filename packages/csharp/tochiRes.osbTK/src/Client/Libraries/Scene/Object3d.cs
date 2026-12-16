#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Object3dBase = global::tochiRes.osbTK.Client.Base.Libraries.Object3d;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Object3d` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Object3d : Object3dBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Object3d` API client bound to the stateless native bridge.</summary>
    protected static new Object3dAPI Api =>
        new Object3dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
