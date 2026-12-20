#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using MaskBase = global::tochiRes.osbTK.Client.Base.Libraries.Mask;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Mask` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Mask : MaskBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Mask` API client bound to the stateless native bridge.</summary>
    protected static new MaskAPI Api =>
        new MaskAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
