#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using QuaternionBase = global::tochiRes.osbTK.Client.Base.Core.Quaternion;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `Quaternion` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Quaternion : QuaternionBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Quaternion` API client bound to the stateless native bridge.</summary>
    protected static new QuaternionAPI Api =>
        new QuaternionAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
