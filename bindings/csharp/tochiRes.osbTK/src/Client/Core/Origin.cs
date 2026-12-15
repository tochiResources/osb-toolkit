#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Origin` client.
/// </summary>
public sealed class Origin
{
    private readonly OriginAPI api;

    /// <summary>
    /// Creates a new `Origin` client.
    /// </summary>
    public Origin(OriginAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Origin` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Origin;

    /// <summary>
    /// Dispatch a raw origin helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The origin helper result</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a raw origin helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The origin helper result</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a raw origin helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The origin helper result</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Return an anchor origin's offset vector for an image size.
    /// </summary>
    /// <param name="Height">The image height.</param>
    /// <param name="Origin">The anchor origin.</param>
    /// <param name="Width">The image width.</param>
    /// <returns>The Origin.getOriginVector helper result</returns>
    public Model.Vector2 GetOriginVector(double Height, Model.OsbOrigin Origin, double Width) =>
        this.GetOriginVector(new OriginGetOriginVectorOptions { Height = Height, Origin = Origin, Width = Width });

    /// <summary>
    /// Return an anchor origin's offset vector for an image size.
    /// </summary>
    /// <param name="options">An `Origin.getOriginVector` request.</param>
    /// <returns>The Origin.getOriginVector helper result</returns>
    public Model.Vector2 GetOriginVector(OriginGetOriginVectorOptions options) => api.GetOriginVector(new Model.OriginGetOriginVectorRequest(options.Height, options.Origin, options.Width)).Value;

    /// <summary>
    /// Check whether a rotated sprite's bounds intersect the screen.
    /// </summary>
    /// <param name="Origin">The resolved origin offset.</param>
    /// <param name="Position">The sprite centre.</param>
    /// <param name="Rotation">The rotation in radians.</param>
    /// <param name="Size">The sprite size.</param>
    /// <returns>The Origin.inScreenBounds helper result</returns>
    public bool InScreenBounds(Model.Vector2 Origin, Model.Vector2 Position, double Rotation, Model.Vector2 Size) =>
        this.InScreenBounds(new OriginInScreenBoundsOptions { Origin = Origin, Position = Position, Rotation = Rotation, Size = Size });

    /// <summary>
    /// Check whether a rotated sprite's bounds intersect the screen.
    /// </summary>
    /// <param name="options">An `Origin.inScreenBounds` request.</param>
    /// <returns>The Origin.inScreenBounds helper result</returns>
    public bool InScreenBounds(OriginInScreenBoundsOptions options) => api.InScreenBounds(new Model.OriginInScreenBoundsRequest(options.Origin, options.Position, options.Rotation, options.Size)).Value;

    /// <summary>
    /// Resolve a 2D anchor point relative to an image size and origin.
    /// </summary>
    /// <param name="Anchor">The anchor offset in texture pixels.</param>
    /// <param name="Height">The image height.</param>
    /// <param name="Origin">The anchor origin.</param>
    /// <param name="Width">The image width.</param>
    /// <returns>The Origin.resolveAnchor helper result</returns>
    public Model.Vector2 ResolveAnchor(Model.Vector2 Anchor, double Height, Model.OsbOrigin Origin, double Width) =>
        this.ResolveAnchor(new OriginResolveAnchorOptions { Anchor = Anchor, Height = Height, Origin = Origin, Width = Width });

    /// <summary>
    /// Resolve a 2D anchor point relative to an image size and origin.
    /// </summary>
    /// <param name="options">An `Origin.resolveAnchor` request.</param>
    /// <returns>The Origin.resolveAnchor helper result</returns>
    public Model.Vector2 ResolveAnchor(OriginResolveAnchorOptions options) => api.ResolveAnchor(new Model.OriginResolveAnchorRequest(options.Anchor, options.Height, options.Origin, options.Width)).Value;

    /// <summary>
    /// Resolve a 3D anchor point relative to an image size and origin.
    /// </summary>
    /// <param name="Anchor">The anchor offset in texture pixels.</param>
    /// <param name="Height">The image height.</param>
    /// <param name="Origin">The anchor origin.</param>
    /// <param name="Width">The image width.</param>
    /// <returns>The Origin.resolveAnchor3d helper result</returns>
    public Model.Vector3 ResolveAnchor3d(Model.Vector3 Anchor, double Height, Model.OsbOrigin Origin, double Width) =>
        this.ResolveAnchor3d(new OriginResolveAnchor3dOptions { Anchor = Anchor, Height = Height, Origin = Origin, Width = Width });

    /// <summary>
    /// Resolve a 3D anchor point relative to an image size and origin.
    /// </summary>
    /// <param name="options">An `Origin.resolveAnchor3d` request.</param>
    /// <returns>The Origin.resolveAnchor3d helper result</returns>
    public Model.Vector3 ResolveAnchor3d(OriginResolveAnchor3dOptions options) => api.ResolveAnchor3d(new Model.OriginResolveAnchor3dRequest(options.Anchor, options.Height, options.Origin, options.Width)).Value;
}
