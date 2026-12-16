#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Sprite3d` base client.
/// </summary>
public abstract class Sprite3d : Object3d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Object3d` API client bound to the stateless native bridge.</summary>
    protected static new Object3dAPI Api =>
        new Object3dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);


}
