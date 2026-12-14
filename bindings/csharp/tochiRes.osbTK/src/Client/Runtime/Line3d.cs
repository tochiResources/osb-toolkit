#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Line3d` client.
/// </summary>
public sealed class Line3d
{
    private readonly Line3dAPI api;

    public Line3d(Line3dAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Line3d;

    /// <summary>
    /// A `Line3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput Create(string TexturePath) =>
        this.Create(new Line3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// A `Line3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput Create(string TexturePath, List<double> BitmapSize) =>
        this.Create(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// A `Line3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The line anchor origin id (`0..8`).</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput Create(string TexturePath, List<double> BitmapSize, int? Origin) =>
        this.Create(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// A `Line3d.create` request.
    /// </summary>
    /// <param name="options">A `Line3d.create` request.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput Create(Line3dCreateOptions options) => api.Create(new Model.Line3dCreateRequest(options.BitmapSize, options.Origin, options.TexturePath));
}
