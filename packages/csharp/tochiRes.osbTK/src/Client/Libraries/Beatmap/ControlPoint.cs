#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ControlPointBase = global::tochiRes.osbTK.Client.Base.Libraries.ControlPoint;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ControlPoint` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class ControlPoint : ControlPointBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ControlPoint` API client bound to the stateless native bridge.</summary>
    protected static new ControlPointAPI Api =>
        new ControlPointAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
