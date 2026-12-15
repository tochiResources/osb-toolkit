#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Mesh2d` client.
/// </summary>
public sealed class Mesh2d
{
    private readonly Mesh2dAPI api;

    /// <summary>
    /// Creates a new `Mesh2d` client.
    /// </summary>
    public Mesh2d(Mesh2dAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Mesh2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Mesh2d;

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <returns>A new 2D mesh node</returns>
    public Model.Node2dInput Create() =>
        this.Create(new Mesh2dCreateOptions {  });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 2D mesh node</returns>
    public Model.Node2dInput Create(List<double> BitmapSize) =>
        this.Create(new Mesh2dCreateOptions { BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 2D mesh node</returns>
    public Model.Node2dInput Create(List<double> BitmapSize, string Name) =>
        this.Create(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Origin">The texture anchor origin.</param>
    /// <returns>A new 2D mesh node</returns>
    public Model.Node2dInput Create(List<double> BitmapSize, string Name, Model.OsbOrigin? Origin) =>
        this.Create(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Origin">The texture anchor origin.</param>
    /// <param name="TexturePath">The default texture path.</param>
    /// <returns>A new 2D mesh node</returns>
    public Model.Node2dInput Create(List<double> BitmapSize, string Name, Model.OsbOrigin? Origin, string TexturePath) =>
        this.Create(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name, Origin = Origin, TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 2D mesh node with optional texture, origin and bitmap size.</param>
    /// <returns>A new 2D mesh node</returns>
    public Model.Node2dInput Create(Mesh2dCreateOptions options) => api.Create(new Model.Mesh2dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));
}
