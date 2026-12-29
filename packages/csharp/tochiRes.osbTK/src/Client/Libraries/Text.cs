#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using TextBase = global::tochiRes.osbTK.Client.Base.Libraries.Text;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Text` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Text : TextBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Text` API client bound to the stateless native bridge.</summary>
    protected static new TextAPI Api =>
        new TextAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
