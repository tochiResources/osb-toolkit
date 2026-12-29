#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using Vector3Base = global::tochiRes.osbTK.Client.Base.Core.Vector3;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `Vector3` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Vector3 : Vector3Base
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Vector3` API client bound to the stateless native bridge.</summary>
    protected static new Vector3API Api =>
        new Vector3API(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
