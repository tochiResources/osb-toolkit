#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The stateless OsbClient `Mesh3d` base client.
/// </summary>
public class Mesh3d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Mesh3d` API client bound to the stateless native bridge.</summary>
    protected static Mesh3dAPI Api =>
        new Mesh3dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a 3D mesh node with optional name, texture, origin and bitmap size.
    /// </summary>
    /// <returns>A new 3D mesh node</returns>
    public static Model.Node3dInput Create() =>
        Create(new Mesh3dCreateOptions {  });

    /// <summary>
    /// Create a 3D mesh node with optional name, texture, origin and bitmap size.
    /// </summary>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 3D mesh node</returns>
    public static Model.Node3dInput Create(string Name) =>
        Create(new Mesh3dCreateOptions { Name = Name });

    /// <summary>
    /// Create a 3D mesh node with optional name, texture, origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 3D mesh node with optional name, texture, origin and bitmap size.</param>
    /// <returns>A new 3D mesh node</returns>
    public static Model.Node3dInput Create(Mesh3dCreateOptions options) => Api.Create(new Model.Mesh3dCreateRequest(options.Name));
}
