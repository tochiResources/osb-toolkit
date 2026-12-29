#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ImageBase = global::tochiRes.osbTK.Client.Base.Libraries.Image;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Image` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Image : ImageBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Image` API client bound to the stateless native bridge.</summary>
    protected static new ImageAPI Api =>
        new ImageAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
