#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Line2d` client.
/// </summary>
public sealed class Line2d
{
    private readonly Line2dAPI api;

    /// <summary>
    /// Creates a new `Line2d` client.
    /// </summary>
    public Line2d(Line2dAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Line2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Line2d;

    /// <summary>
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <returns>A new 2D line node</returns>
    public Model.Node2dInput Create(string TexturePath) =>
        this.Create(new Line2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 2D line node</returns>
    public Model.Node2dInput Create(string TexturePath, List<double> BitmapSize) =>
        this.Create(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The line anchor origin.</param>
    /// <returns>A new 2D line node</returns>
    public Model.Node2dInput Create(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin) =>
        this.Create(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 2D line node referencing a line texture with optional origin and bitmap size.</param>
    /// <returns>A new 2D line node</returns>
    public Model.Node2dInput Create(Line2dCreateOptions options) => api.Create(new Model.Line2dCreateRequest(options.BitmapSize, options.Origin, options.TexturePath));
}
