#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Triangle3d` client.
/// </summary>
public sealed class Triangle3d
{
    private readonly Triangle3dAPI api;

    /// <summary>
    /// Creates a new `Triangle3d` client.
    /// </summary>
    public Triangle3d(Triangle3dAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Triangle3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Triangle3d;

    /// <summary>
    /// Create a 3D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput Create(string TexturePath) =>
        this.Create(new Triangle3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 3D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput Create(string TexturePath, List<double> BitmapSize) =>
        this.Create(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 3D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional triangle node name for generator lookups.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput Create(string TexturePath, List<double> BitmapSize, string Name) =>
        this.Create(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name });

    /// <summary>
    /// Create a 3D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional triangle node name for generator lookups.</param>
    /// <param name="Origin">The triangle anchor origin id (`0..8`).</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput Create(string TexturePath, List<double> BitmapSize, string Name, int? Origin) =>
        this.Create(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a 3D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 3D triangle node with optional texture, origin and bitmap size.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput Create(Triangle3dCreateOptions options) => api.Create(new Model.Triangle3dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));
}
