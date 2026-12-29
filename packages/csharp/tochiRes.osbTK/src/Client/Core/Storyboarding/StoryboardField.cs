#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using StoryboardFieldBase = global::tochiRes.osbTK.Client.Base.Core.StoryboardField;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `StoryboardField` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class StoryboardField : StoryboardFieldBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `StoryboardField` API client bound to the stateless native bridge.</summary>
    protected static new StoryboardFieldAPI Api =>
        new StoryboardFieldAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
