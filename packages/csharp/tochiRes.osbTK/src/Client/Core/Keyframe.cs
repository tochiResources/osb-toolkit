#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using KeyframeBase = global::tochiRes.osbTK.Client.Base.Core.Keyframe;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The abstract stateless OsbClient `Keyframe` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Keyframe : KeyframeBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Keyframe` API client bound to the stateless native bridge.</summary>
    protected static new KeyframeAPI Api =>
        new KeyframeAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
