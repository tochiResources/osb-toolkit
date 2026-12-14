#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The clean `Core` client.
/// </summary>
public sealed class Core
{
    private readonly CoreAPI api;

    public Core(CoreAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Core;

    /// <summary>
    /// An easing evaluation request.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time in `0.0..=1.0`.</param>
    /// <returns>The eased value</returns>
    public double ApplyEasing(Model.Easing Easing, double T) =>
        this.ApplyEasing(new ApplyEasingOptions { Easing = Easing, T = T });

    /// <summary>
    /// An easing evaluation request.
    /// </summary>
    /// <param name="options">An easing evaluation request.</param>
    /// <returns>The eased value</returns>
    public double ApplyEasing(ApplyEasingOptions options) => api.ApplyEasing(new Model.ApplyEasingRequest(options.Easing, options.T)).Value;

    /// <summary>
    /// A named-or-custom easing evaluation request.
    /// </summary>
    /// <param name="T">The normalized time in `0.0..=1.0`.</param>
    /// <returns>The eased value (named easing or cubic-bezier)</returns>
    public double EasingValue(double T) =>
        this.EasingValue(new EasingValueOptions { T = T });

    /// <summary>
    /// A named-or-custom easing evaluation request.
    /// </summary>
    /// <param name="T">The normalized time in `0.0..=1.0`.</param>
    /// <param name="Easing">A named easing (used when `cubicBezier` is absent).</param>
    /// <returns>The eased value (named easing or cubic-bezier)</returns>
    public double EasingValue(double T, Model.Easing? Easing) =>
        this.EasingValue(new EasingValueOptions { T = T, Easing = Easing });

    /// <summary>
    /// A named-or-custom easing evaluation request.
    /// </summary>
    /// <param name="T">The normalized time in `0.0..=1.0`.</param>
    /// <param name="Easing">A named easing (used when `cubicBezier` is absent).</param>
    /// <param name="CubicBezier">A CSS-style cubic-bezier's control points `[x1, y1, x2, y2]`.</param>
    /// <returns>The eased value (named easing or cubic-bezier)</returns>
    public double EasingValue(double T, Model.Easing? Easing, List<double> CubicBezier) =>
        this.EasingValue(new EasingValueOptions { T = T, Easing = Easing, CubicBezier = CubicBezier });

    /// <summary>
    /// A named-or-custom easing evaluation request.
    /// </summary>
    /// <param name="options">A named-or-custom easing evaluation request.</param>
    /// <returns>The eased value (named easing or cubic-bezier)</returns>
    public double EasingValue(EasingValueOptions options) => api.EasingValue(new Model.EasingValueRequest(options.CubicBezier, options.Easing, options.T)).Value;

    /// <summary>
    /// The anchor offset for an origin.
    /// </summary>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Width">The sprite width.</param>
    /// <param name="Height">The sprite height.</param>
    /// <returns>The anchor offset for the origin</returns>
    public Model.Vector2 GetOriginVector(Model.OsbOrigin Origin, double Width, double Height) =>
        this.GetOriginVector(new GetOriginVectorOptions { Origin = Origin, Width = Width, Height = Height });

    /// <summary>
    /// The anchor offset for an origin.
    /// </summary>
    /// <param name="options">The anchor offset for an origin.</param>
    /// <returns>The anchor offset for the origin</returns>
    public Model.Vector2 GetOriginVector(GetOriginVectorOptions options) => api.GetOriginVector(new Model.GetOriginVectorRequest(options.Height, options.Origin, options.Width));

    /// <summary>
    /// Whether a rotated sprite's bounding box intersects the widescreen storyboard area.
    /// </summary>
    /// <param name="Position">The sprite centre position.</param>
    /// <param name="Size">The sprite size.</param>
    /// <param name="Rotation">The rotation in radians.</param>
    /// <param name="Origin">The anchor offset (from `GetOriginVector`).</param>
    /// <returns>Whether the sprite's bounds intersect the screen</returns>
    public bool InScreenBounds(Model.Vector2 Position, Model.Vector2 Size, double Rotation, Model.Vector2 Origin) =>
        this.InScreenBounds(new InScreenBoundsOptions { Position = Position, Size = Size, Rotation = Rotation, Origin = Origin });

    /// <summary>
    /// Whether a rotated sprite's bounding box intersects the widescreen storyboard area.
    /// </summary>
    /// <param name="options">Whether a rotated sprite's bounding box intersects the widescreen storyboard area.</param>
    /// <returns>Whether the sprite's bounds intersect the screen</returns>
    public bool InScreenBounds(InScreenBoundsOptions options) => api.InScreenBounds(new Model.InScreenBoundsRequest(options.Origin, options.Position, options.Rotation, options.Size)).Value;

    /// <summary>
    /// A stateless math operation: a function name plus its positional arguments.
    /// </summary>
    /// <param name="Name">The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.</param>
    /// <returns>The stateless math result</returns>
    public Model.MathResult Math(string Name) =>
        this.Math(new MathOptions { Name = Name });

    /// <summary>
    /// A stateless math operation: a function name plus its positional arguments.
    /// </summary>
    /// <param name="Name">The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.</param>
    /// <param name="Args">The positional arguments (numbers, vectors, matrices, quaternions, ...).</param>
    /// <returns>The stateless math result</returns>
    public Model.MathResult Math(string Name, List<object> Args) =>
        this.Math(new MathOptions { Name = Name, Args = Args });

    /// <summary>
    /// A stateless math operation: a function name plus its positional arguments.
    /// </summary>
    /// <param name="options">A stateless math operation: a function name plus its positional arguments.</param>
    /// <returns>The stateless math result</returns>
    public Model.MathResult Math(MathOptions options) => api.Math(new Model.MathRequest(options.Args, options.Name));

    /// <summary>
    /// Calls the Core.version bridge operation.
    /// </summary>
    /// <returns>The runtime version</returns>
    public string Version() => api.Version().VarVersion;
}
