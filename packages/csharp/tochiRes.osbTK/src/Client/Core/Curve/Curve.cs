#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using CurveBase = global::tochiRes.osbTK.Client.Base.Core.Curve;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `Curve` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Curve : CurveBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Curve` API client bound to the stateless native bridge.</summary>
    protected static new CurveAPI Api =>
        new CurveAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
