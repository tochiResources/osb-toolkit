#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract OsbClient `Core` base client.
/// </summary>
public abstract class Core : IDisposable
{
    private readonly CoreAPI api;

    /// <summary>
    /// Creates a new abstract `Core` base client.
    /// </summary>
    protected Core(CoreAPI api)
    {
        this.api = api;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; private set; }

    /// <summary>
    /// Whether <see cref="Dispose"/> has released this client's native bridge.
    /// </summary>
    public bool IsDisposed { get; private set; }

    /// <summary>
    /// Registers the bridge session owned by this client.
    /// </summary>
    protected void InitializeClient(Configuration configuration, IDisposable lifetime)
    {
        ClientConfiguration = configuration;
        _clientLifetime = lifetime;
    }

    /// <summary>
    /// Releases the client's native bridge.
    /// </summary>
    public void Dispose()
    {
        if (IsDisposed)
        {
            return;
        }
        IsDisposed = true;
        _clientLifetime?.Dispose();
        _clientLifetime = null!;
        GC.SuppressFinalize(this);
    }

    /// <summary>
    /// Evaluate a named easing function at a normalized time in 0..1.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time in `0.0..=1.0`.</param>
    /// <returns>The eased value at `t`</returns>
    public double ApplyEasing(Model.Easing Easing, double T) =>
        this.ApplyEasing(new ApplyEasingOptions { Easing = Easing, T = T });

    /// <summary>
    /// Evaluate a named easing function at a normalized time in 0..1.
    /// </summary>
    /// <param name="options">An easing evaluation request.</param>
    /// <returns>The eased value at `t`</returns>
    public double ApplyEasing(ApplyEasingOptions options) => api.ApplyEasing(new Model.ApplyEasingRequest(options.Easing, options.T)).Value;

    /// <summary>
    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    /// </summary>
    /// <param name="T">The normalized time in `0.0..=1.0`.</param>
    /// <returns>The eased value at `t` for the named or cubic-bezier easing</returns>
    public double EasingValue(double T) =>
        this.EasingValue(new EasingValueOptions { T = T });

    /// <summary>
    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    /// </summary>
    /// <param name="T">The normalized time in `0.0..=1.0`.</param>
    /// <param name="Easing">A named easing (used when `cubicBezier` is absent).</param>
    /// <returns>The eased value at `t` for the named or cubic-bezier easing</returns>
    public double EasingValue(double T, Model.Easing? Easing) =>
        this.EasingValue(new EasingValueOptions { T = T, Easing = Easing });

    /// <summary>
    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    /// </summary>
    /// <param name="T">The normalized time in `0.0..=1.0`.</param>
    /// <param name="Easing">A named easing (used when `cubicBezier` is absent).</param>
    /// <param name="CubicBezier">A CSS-style cubic-bezier easing.</param>
    /// <returns>The eased value at `t` for the named or cubic-bezier easing</returns>
    public double EasingValue(double T, Model.Easing? Easing, Model.CubicBezierEasing CubicBezier) =>
        this.EasingValue(new EasingValueOptions { T = T, Easing = Easing, CubicBezier = CubicBezier });

    /// <summary>
    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    /// </summary>
    /// <param name="options">A named-or-custom easing evaluation request.</param>
    /// <returns>The eased value at `t` for the named or cubic-bezier easing</returns>
    public double EasingValue(EasingValueOptions options) => api.EasingValue(new Model.EasingValueRequest(options.CubicBezier, options.Easing, options.T)).Value;

    /// <summary>
    /// Return the anchor offset vector for an osu! origin at the given image size.
    /// </summary>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Width">The sprite width.</param>
    /// <param name="Height">The sprite height.</param>
    /// <returns>The anchor offset for the origin</returns>
    public Model.Vector2 GetOriginVector(Model.OsbOrigin Origin, double Width, double Height) =>
        this.GetOriginVector(new GetOriginVectorOptions { Origin = Origin, Width = Width, Height = Height });

    /// <summary>
    /// Return the anchor offset vector for an osu! origin at the given image size.
    /// </summary>
    /// <param name="options">The anchor offset for an origin.</param>
    /// <returns>The anchor offset for the origin</returns>
    public Model.Vector2 GetOriginVector(GetOriginVectorOptions options) => api.GetOriginVector(new Model.GetOriginVectorRequest(options.Height, options.Origin, options.Width));

    /// <summary>
    /// Check whether a rotated sprite's bounds intersect the screen.
    /// </summary>
    /// <param name="Position">The sprite centre position.</param>
    /// <param name="Size">The sprite size.</param>
    /// <param name="Rotation">The rotation in radians.</param>
    /// <param name="Origin">The anchor offset (from `GetOriginVector`).</param>
    /// <returns>Whether the sprite's bounds intersect the screen</returns>
    public bool InScreenBounds(Model.Vector2 Position, Model.Vector2 Size, double Rotation, Model.Vector2 Origin) =>
        this.InScreenBounds(new InScreenBoundsOptions { Position = Position, Size = Size, Rotation = Rotation, Origin = Origin });

    /// <summary>
    /// Check whether a rotated sprite's bounds intersect the screen.
    /// </summary>
    /// <param name="options">Whether a rotated sprite's bounding box intersects the widescreen storyboard area.</param>
    /// <returns>Whether the sprite's bounds intersect the screen</returns>
    public bool InScreenBounds(InScreenBoundsOptions options) => api.InScreenBounds(new Model.InScreenBoundsRequest(options.Origin, options.Position, options.Rotation, options.Size)).Value;

    /// <summary>
    /// Evaluate a scalar or vector math operation through the stateless math surface.
    /// </summary>
    /// <param name="Name">The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.</param>
    /// <returns>The stateless math result</returns>
    public Model.MathResult Math(string Name) =>
        this.Math(new MathOptions { Name = Name });

    /// <summary>
    /// Evaluate a scalar or vector math operation through the stateless math surface.
    /// </summary>
    /// <param name="Name">The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.</param>
    /// <param name="Args">The positional arguments (numbers, vectors, matrices, quaternions, ...).</param>
    /// <returns>The stateless math result</returns>
    public Model.MathResult Math(string Name, List<object> Args) =>
        this.Math(new MathOptions { Name = Name, Args = Args });

    /// <summary>
    /// Evaluate a scalar or vector math operation through the stateless math surface.
    /// </summary>
    /// <param name="options">A stateless math operation: a function name plus its positional arguments.</param>
    /// <returns>The stateless math result</returns>
    public Model.MathResult Math(MathOptions options) => api.Math(new Model.MathRequest(options.Args, options.Name));

    /// <summary>
    /// Return the native osbTK engine version string.
    /// </summary>
    /// <returns>The runtime version</returns>
    public string Version() => api.Version().VarVersion;
}
