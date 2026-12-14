#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Line2d` client.
/// </summary>
public sealed class Line2d
{
    private readonly Line2dAPI api;

    public Line2d(Line2dAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Line2d;

    /// <summary>
    /// A `Line2d.create` request.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <returns>A new 2D line node</returns>
    public Model.Node2dInput Create(string TexturePath) =>
        this.Create(new Line2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// A `Line2d.create` request.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 2D line node</returns>
    public Model.Node2dInput Create(string TexturePath, List<double> BitmapSize) =>
        this.Create(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// A `Line2d.create` request.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The line anchor origin.</param>
    /// <returns>A new 2D line node</returns>
    public Model.Node2dInput Create(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin) =>
        this.Create(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// A `Line2d.create` request.
    /// </summary>
    /// <param name="options">A `Line2d.create` request.</param>
    /// <returns>A new 2D line node</returns>
    public Model.Node2dInput Create(Line2dCreateOptions options) => api.Create(new Model.Line2dCreateRequest(options.BitmapSize, options.Origin, options.TexturePath));
}
