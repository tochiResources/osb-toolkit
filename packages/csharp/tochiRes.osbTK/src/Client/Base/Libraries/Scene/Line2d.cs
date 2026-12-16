#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Line2d` base client.
/// </summary>
public abstract class Line2d : Sprite2d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Line2d` API client bound to the stateless native bridge.</summary>
    protected static new Line2dAPI Api =>
        new Line2dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <returns>A new 2D line node</returns>
    public static Model.Node2d Create(string TexturePath) =>
        Create(new Line2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 2D line node</returns>
    public static Model.Node2d Create(string TexturePath, List<double> BitmapSize) =>
        Create(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The line anchor origin.</param>
    /// <returns>A new 2D line node</returns>
    public static Model.Node2d Create(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin) =>
        Create(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The line anchor origin.</param>
    /// <param name="Name">An optional line node name for generator lookups.</param>
    /// <returns>A new 2D line node</returns>
    public static Model.Node2d Create(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin, string Name) =>
        Create(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin, Name = Name });

    /// <summary>
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 2D line node referencing a line texture with optional origin and bitmap size.</param>
    /// <returns>A new 2D line node</returns>
    public static Model.Node2d Create(Line2dCreateOptions options) => Api.Create(new Model.Line2dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));
}
