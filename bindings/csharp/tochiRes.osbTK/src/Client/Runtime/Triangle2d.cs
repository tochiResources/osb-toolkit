#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Triangle2d` client.
/// </summary>
public sealed class Triangle2d
{
    private readonly Triangle2dAPI api;

    /// <summary>
    /// Creates a new `Triangle2d` client.
    /// </summary>
    public Triangle2d(Triangle2dAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Triangle2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Triangle2d;

    /// <summary>
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <returns>A new 2D triangle node</returns>
    public Model.Node2dInput Create(string TexturePath) =>
        this.Create(new Triangle2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 2D triangle node</returns>
    public Model.Node2dInput Create(string TexturePath, List<double> BitmapSize) =>
        this.Create(new Triangle2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The triangle anchor origin.</param>
    /// <returns>A new 2D triangle node</returns>
    public Model.Node2dInput Create(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin) =>
        this.Create(new Triangle2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 2D triangle node with optional texture, origin and bitmap size.</param>
    /// <returns>A new 2D triangle node</returns>
    public Model.Node2dInput Create(Triangle2dCreateOptions options) => api.Create(new Model.Triangle2dCreateRequest(options.BitmapSize, options.Origin, options.TexturePath));
}
