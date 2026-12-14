#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Triangle3d` client.
/// </summary>
public sealed class Triangle3d
{
    private readonly Triangle3dAPI api;

    public Triangle3d(Triangle3dAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Triangle3d;

    /// <summary>
    /// A `Triangle3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput Create(string TexturePath) =>
        this.Create(new Triangle3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// A `Triangle3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput Create(string TexturePath, List<double> BitmapSize) =>
        this.Create(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// A `Triangle3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The triangle anchor origin id (`0..8`).</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput Create(string TexturePath, List<double> BitmapSize, int? Origin) =>
        this.Create(new Triangle3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// A `Triangle3d.create` request.
    /// </summary>
    /// <param name="options">A `Triangle3d.create` request.</param>
    /// <returns>A new 3D triangle node</returns>
    public Model.Node3dInput Create(Triangle3dCreateOptions options) => api.Create(new Model.Triangle3dCreateRequest(options.BitmapSize, options.Origin, options.TexturePath));
}
