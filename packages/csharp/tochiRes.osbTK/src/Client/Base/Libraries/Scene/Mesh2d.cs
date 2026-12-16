#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Mesh2d` base client.
/// </summary>
public abstract class Mesh2d : Sprite2d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Mesh2d` API client bound to the stateless native bridge.</summary>
    protected static new Mesh2dAPI Api =>
        new Mesh2dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <returns>A new 2D mesh node</returns>
    public static Model.Node2d Create() =>
        Create(new Mesh2dCreateOptions {  });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 2D mesh node</returns>
    public static Model.Node2d Create(List<double> BitmapSize) =>
        Create(new Mesh2dCreateOptions { BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 2D mesh node</returns>
    public static Model.Node2d Create(List<double> BitmapSize, string Name) =>
        Create(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Origin">The texture anchor origin.</param>
    /// <returns>A new 2D mesh node</returns>
    public static Model.Node2d Create(List<double> BitmapSize, string Name, Model.OsbOrigin? Origin) =>
        Create(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Origin">The texture anchor origin.</param>
    /// <param name="TexturePath">The default texture path.</param>
    /// <returns>A new 2D mesh node</returns>
    public static Model.Node2d Create(List<double> BitmapSize, string Name, Model.OsbOrigin? Origin, string TexturePath) =>
        Create(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name, Origin = Origin, TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 2D mesh node with optional texture, origin and bitmap size.</param>
    /// <returns>A new 2D mesh node</returns>
    public static Model.Node2d Create(Mesh2dCreateOptions options) => Api.Create(new Model.Mesh2dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));
}
