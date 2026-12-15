#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using OrientationBase = global::tochiRes.osbTK.Client.Base.Libraries.Orientation;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Orientation` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Orientation : OrientationBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Orientation` API client bound to the stateless native bridge.</summary>
    protected static new OrientationAPI Api =>
        new OrientationAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
