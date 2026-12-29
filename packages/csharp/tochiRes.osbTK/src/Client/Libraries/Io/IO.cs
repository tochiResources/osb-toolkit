#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using IOBase = global::tochiRes.osbTK.Client.Base.Libraries.IO;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `IO` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class IO : IOBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `IO` API client bound to the stateless native bridge.</summary>
    protected static new IOAPI Api =>
        new IOAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
