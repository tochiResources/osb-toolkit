#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Triangle2d` base client.
/// </summary>
public abstract class Triangle2d : Sprite2d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Triangle2d` API client bound to the stateless native bridge.</summary>
    protected static new Triangle2dAPI Api =>
        new Triangle2dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <returns>A new 2D triangle node</returns>
    public static Model.Node2d Create(string TexturePath) =>
        Create(new Triangle2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 2D triangle node</returns>
    public static Model.Node2d Create(string TexturePath, List<double> BitmapSize) =>
        Create(new Triangle2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The triangle anchor origin.</param>
    /// <returns>A new 2D triangle node</returns>
    public static Model.Node2d Create(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin) =>
        Create(new Triangle2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The triangle anchor origin.</param>
    /// <param name="Name">An optional triangle node name for generator lookups.</param>
    /// <returns>A new 2D triangle node</returns>
    public static Model.Node2d Create(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin, string Name) =>
        Create(new Triangle2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin, Name = Name });

    /// <summary>
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 2D triangle node with optional texture, origin and bitmap size.</param>
    /// <returns>A new 2D triangle node</returns>
    public static Model.Node2d Create(Triangle2dCreateOptions options) => Api.Create(new Model.Triangle2dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));
}
