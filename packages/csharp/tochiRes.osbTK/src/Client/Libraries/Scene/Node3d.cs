#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Node3dBase = global::tochiRes.osbTK.Client.Base.Libraries.Node3d;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Node3d` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Node3d : Node3dBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Node3d` API client bound to the stateless native bridge.</summary>
    protected static new Node3dAPI Api =>
        new Node3dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
