#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Line3d` client.
/// </summary>
public sealed class Line3d
{
    private readonly Line3dAPI api;

    /// <summary>
    /// Creates a new `Line3d` client.
    /// </summary>
    public Line3d(Line3dAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Line3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Line3d;

    /// <summary>
    /// Create a 3D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput Create(string TexturePath) =>
        this.Create(new Line3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 3D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput Create(string TexturePath, List<double> BitmapSize) =>
        this.Create(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 3D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional line node name for generator lookups.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput Create(string TexturePath, List<double> BitmapSize, string Name) =>
        this.Create(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name });

    /// <summary>
    /// Create a 3D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">An optional line node name for generator lookups.</param>
    /// <param name="Origin">The line anchor origin id (`0..8`).</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput Create(string TexturePath, List<double> BitmapSize, string Name, int? Origin) =>
        this.Create(new Line3dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a 3D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 3D line node referencing a line texture with optional origin and bitmap size.</param>
    /// <returns>A new 3D line node</returns>
    public Model.Node3dInput Create(Line3dCreateOptions options) => api.Create(new Model.Line3dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));

    /// <summary>
    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    /// </summary>
    /// <param name="TexturePath">The body texture path.</param>
    /// <returns>A new extended 3D line node</returns>
    public Model.Node3dInput CreateEx(string TexturePath) =>
        this.CreateEx(new Line3dExCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    /// </summary>
    /// <param name="TexturePath">The body texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new extended 3D line node</returns>
    public Model.Node3dInput CreateEx(string TexturePath, List<double> BitmapSize) =>
        this.CreateEx(new Line3dExCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    /// </summary>
    /// <param name="TexturePath">The body texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="CapOverlap">Cap overlap distance.</param>
    /// <returns>A new extended 3D line node</returns>
    public Model.Node3dInput CreateEx(string TexturePath, List<double> BitmapSize, double? CapOverlap) =>
        this.CreateEx(new Line3dExCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, CapOverlap = CapOverlap });

    /// <summary>
    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    /// </summary>
    /// <param name="TexturePath">The body texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="CapOverlap">Cap overlap distance.</param>
    /// <param name="CapSprite">Optional cap texture path.</param>
    /// <returns>A new extended 3D line node</returns>
    public Model.Node3dInput CreateEx(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite) =>
        this.CreateEx(new Line3dExCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, CapOverlap = CapOverlap, CapSprite = CapSprite });

    /// <summary>
    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    /// </summary>
    /// <param name="TexturePath">The body texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="CapOverlap">Cap overlap distance.</param>
    /// <param name="CapSprite">Optional cap texture path.</param>
    /// <param name="EdgeOverlap">Minimum visible edge height.</param>
    /// <returns>A new extended 3D line node</returns>
    public Model.Node3dInput CreateEx(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap) =>
        this.CreateEx(new Line3dExCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, CapOverlap = CapOverlap, CapSprite = CapSprite, EdgeOverlap = EdgeOverlap });

    /// <summary>
    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    /// </summary>
    /// <param name="TexturePath">The body texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="CapOverlap">Cap overlap distance.</param>
    /// <param name="CapSprite">Optional cap texture path.</param>
    /// <param name="EdgeOverlap">Minimum visible edge height.</param>
    /// <param name="EdgeSprite">Optional edge texture path.</param>
    /// <returns>A new extended 3D line node</returns>
    public Model.Node3dInput CreateEx(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite) =>
        this.CreateEx(new Line3dExCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, CapOverlap = CapOverlap, CapSprite = CapSprite, EdgeOverlap = EdgeOverlap, EdgeSprite = EdgeSprite });

    /// <summary>
    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    /// </summary>
    /// <param name="TexturePath">The body texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="CapOverlap">Cap overlap distance.</param>
    /// <param name="CapSprite">Optional cap texture path.</param>
    /// <param name="EdgeOverlap">Minimum visible edge height.</param>
    /// <param name="EdgeSprite">Optional edge texture path.</param>
    /// <param name="EnableEndCap">Whether the end cap is enabled.</param>
    /// <returns>A new extended 3D line node</returns>
    public Model.Node3dInput CreateEx(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap) =>
        this.CreateEx(new Line3dExCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, CapOverlap = CapOverlap, CapSprite = CapSprite, EdgeOverlap = EdgeOverlap, EdgeSprite = EdgeSprite, EnableEndCap = EnableEndCap });

    /// <summary>
    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    /// </summary>
    /// <param name="TexturePath">The body texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="CapOverlap">Cap overlap distance.</param>
    /// <param name="CapSprite">Optional cap texture path.</param>
    /// <param name="EdgeOverlap">Minimum visible edge height.</param>
    /// <param name="EdgeSprite">Optional edge texture path.</param>
    /// <param name="EnableEndCap">Whether the end cap is enabled.</param>
    /// <param name="EnableStartCap">Whether the start cap is enabled.</param>
    /// <returns>A new extended 3D line node</returns>
    public Model.Node3dInput CreateEx(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap) =>
        this.CreateEx(new Line3dExCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, CapOverlap = CapOverlap, CapSprite = CapSprite, EdgeOverlap = EdgeOverlap, EdgeSprite = EdgeSprite, EnableEndCap = EnableEndCap, EnableStartCap = EnableStartCap });

    /// <summary>
    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    /// </summary>
    /// <param name="TexturePath">The body texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="CapOverlap">Cap overlap distance.</param>
    /// <param name="CapSprite">Optional cap texture path.</param>
    /// <param name="EdgeOverlap">Minimum visible edge height.</param>
    /// <param name="EdgeSprite">Optional edge texture path.</param>
    /// <param name="EnableEndCap">Whether the end cap is enabled.</param>
    /// <param name="EnableStartCap">Whether the start cap is enabled.</param>
    /// <param name="EndThickness">Initial end thickness multiplier.</param>
    /// <returns>A new extended 3D line node</returns>
    public Model.Node3dInput CreateEx(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, double? EndThickness) =>
        this.CreateEx(new Line3dExCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, CapOverlap = CapOverlap, CapSprite = CapSprite, EdgeOverlap = EdgeOverlap, EdgeSprite = EdgeSprite, EnableEndCap = EnableEndCap, EnableStartCap = EnableStartCap, EndThickness = EndThickness });

    /// <summary>
    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    /// </summary>
    /// <param name="TexturePath">The body texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="CapOverlap">Cap overlap distance.</param>
    /// <param name="CapSprite">Optional cap texture path.</param>
    /// <param name="EdgeOverlap">Minimum visible edge height.</param>
    /// <param name="EdgeSprite">Optional edge texture path.</param>
    /// <param name="EnableEndCap">Whether the end cap is enabled.</param>
    /// <param name="EnableStartCap">Whether the start cap is enabled.</param>
    /// <param name="EndThickness">Initial end thickness multiplier.</param>
    /// <param name="OrientedCaps">Whether caps rotate with the line direction.</param>
    /// <returns>A new extended 3D line node</returns>
    public Model.Node3dInput CreateEx(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, double? EndThickness, bool? OrientedCaps) =>
        this.CreateEx(new Line3dExCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, CapOverlap = CapOverlap, CapSprite = CapSprite, EdgeOverlap = EdgeOverlap, EdgeSprite = EdgeSprite, EnableEndCap = EnableEndCap, EnableStartCap = EnableStartCap, EndThickness = EndThickness, OrientedCaps = OrientedCaps });

    /// <summary>
    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    /// </summary>
    /// <param name="TexturePath">The body texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="CapOverlap">Cap overlap distance.</param>
    /// <param name="CapSprite">Optional cap texture path.</param>
    /// <param name="EdgeOverlap">Minimum visible edge height.</param>
    /// <param name="EdgeSprite">Optional edge texture path.</param>
    /// <param name="EnableEndCap">Whether the end cap is enabled.</param>
    /// <param name="EnableStartCap">Whether the start cap is enabled.</param>
    /// <param name="EndThickness">Initial end thickness multiplier.</param>
    /// <param name="OrientedCaps">Whether caps rotate with the line direction.</param>
    /// <param name="Origin">The line anchor origin id (`0..8`).</param>
    /// <returns>A new extended 3D line node</returns>
    public Model.Node3dInput CreateEx(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, double? EndThickness, bool? OrientedCaps, int? Origin) =>
        this.CreateEx(new Line3dExCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, CapOverlap = CapOverlap, CapSprite = CapSprite, EdgeOverlap = EdgeOverlap, EdgeSprite = EdgeSprite, EnableEndCap = EnableEndCap, EnableStartCap = EnableStartCap, EndThickness = EndThickness, OrientedCaps = OrientedCaps, Origin = Origin });

    /// <summary>
    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    /// </summary>
    /// <param name="TexturePath">The body texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="CapOverlap">Cap overlap distance.</param>
    /// <param name="CapSprite">Optional cap texture path.</param>
    /// <param name="EdgeOverlap">Minimum visible edge height.</param>
    /// <param name="EdgeSprite">Optional edge texture path.</param>
    /// <param name="EnableEndCap">Whether the end cap is enabled.</param>
    /// <param name="EnableStartCap">Whether the start cap is enabled.</param>
    /// <param name="EndThickness">Initial end thickness multiplier.</param>
    /// <param name="OrientedCaps">Whether caps rotate with the line direction.</param>
    /// <param name="Origin">The line anchor origin id (`0..8`).</param>
    /// <param name="StartThickness">Initial start thickness multiplier.</param>
    /// <returns>A new extended 3D line node</returns>
    public Model.Node3dInput CreateEx(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, double? EndThickness, bool? OrientedCaps, int? Origin, double? StartThickness) =>
        this.CreateEx(new Line3dExCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, CapOverlap = CapOverlap, CapSprite = CapSprite, EdgeOverlap = EdgeOverlap, EdgeSprite = EdgeSprite, EnableEndCap = EnableEndCap, EnableStartCap = EnableStartCap, EndThickness = EndThickness, OrientedCaps = OrientedCaps, Origin = Origin, StartThickness = StartThickness });

    /// <summary>
    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    /// </summary>
    /// <param name="options">A `Line3d.createEx` request (extended line with separate start/end thickness).</param>
    /// <returns>A new extended 3D line node</returns>
    public Model.Node3dInput CreateEx(Line3dExCreateOptions options) => api.CreateEx(new Model.Line3dExCreateRequest(options.BitmapSize, options.CapOverlap, options.CapSprite, options.EdgeOverlap, options.EdgeSprite, options.EnableEndCap, options.EnableStartCap, options.EndThickness, options.OrientedCaps, options.Origin, options.StartThickness, options.TexturePath));
}
