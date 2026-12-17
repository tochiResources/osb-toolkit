#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Origin` base client.
/// </summary>
public abstract class Origin
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Origin` API client bound to the stateless native bridge.</summary>
    protected static OriginAPI Api =>
        new OriginAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Dispatch a raw origin helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The vector or boolean returned by the invoked origin helper</returns>
    public static object Call(string Name) =>
        Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a raw origin helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The vector or boolean returned by the invoked origin helper</returns>
    public static object Call(string Name, object Input) =>
        Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a raw origin helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The vector or boolean returned by the invoked origin helper</returns>
    public static object Call(HelperOptions options) => Api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Return an anchor origin's offset vector for an image size.
    /// </summary>
    /// <param name="Height">The image height.</param>
    /// <param name="Origin">The anchor origin.</param>
    /// <param name="Width">The image width.</param>
    /// <returns>The anchor offset vector for the origin</returns>
    public static Model.Vector2 GetOriginVector(double Height, Model.OsbOrigin Origin, double Width) =>
        GetOriginVector(new OriginGetOriginVectorOptions { Height = Height, Origin = Origin, Width = Width });

    /// <summary>
    /// Return an anchor origin's offset vector for an image size.
    /// </summary>
    /// <param name="options">Return an anchor origin's offset vector for an image size.</param>
    /// <returns>The anchor offset vector for the origin</returns>
    public static Model.Vector2 GetOriginVector(OriginGetOriginVectorOptions options) => Api.GetOriginVector(new Model.OriginGetOriginVectorRequest(options.Height, options.Origin, options.Width)).Value;

    /// <summary>
    /// Check whether a rotated sprite's bounds intersect the screen.
    /// </summary>
    /// <param name="Origin">The resolved origin offset.</param>
    /// <param name="Position">The sprite centre.</param>
    /// <param name="Rotation">The rotation in radians.</param>
    /// <param name="Size">The sprite size.</param>
    /// <returns>Whether the sampled sprite bounds intersect the screen</returns>
    public static bool InScreenBounds(Model.Vector2 Origin, Model.Vector2 Position, double Rotation, Model.Vector2 Size) =>
        InScreenBounds(new OriginInScreenBoundsOptions { Origin = Origin, Position = Position, Rotation = Rotation, Size = Size });

    /// <summary>
    /// Check whether a rotated sprite's bounds intersect the screen.
    /// </summary>
    /// <param name="options">Check whether a rotated sprite's bounds intersect the screen.</param>
    /// <returns>Whether the sampled sprite bounds intersect the screen</returns>
    public static bool InScreenBounds(OriginInScreenBoundsOptions options) => Api.InScreenBounds(new Model.OriginInScreenBoundsRequest(options.Origin, options.Position, options.Rotation, options.Size)).Value;

    /// <summary>
    /// Resolve a 2D anchor point relative to an image size and origin.
    /// </summary>
    /// <param name="Anchor">The anchor offset in texture pixels.</param>
    /// <param name="Height">The image height.</param>
    /// <param name="Origin">The anchor origin.</param>
    /// <param name="Width">The image width.</param>
    /// <returns>The resolved 2D anchor point</returns>
    public static Model.Vector2 ResolveAnchor(Model.Vector2 Anchor, double Height, Model.OsbOrigin Origin, double Width) =>
        ResolveAnchor(new OriginResolveAnchorOptions { Anchor = Anchor, Height = Height, Origin = Origin, Width = Width });

    /// <summary>
    /// Resolve a 2D anchor point relative to an image size and origin.
    /// </summary>
    /// <param name="options">Resolve a 2D anchor point relative to an image size and origin.</param>
    /// <returns>The resolved 2D anchor point</returns>
    public static Model.Vector2 ResolveAnchor(OriginResolveAnchorOptions options) => Api.ResolveAnchor(new Model.OriginResolveAnchorRequest(options.Anchor, options.Height, options.Origin, options.Width)).Value;

    /// <summary>
    /// Resolve a 3D anchor point relative to an image size and origin.
    /// </summary>
    /// <param name="Anchor">The anchor offset in texture pixels.</param>
    /// <param name="Height">The image height.</param>
    /// <param name="Origin">The anchor origin.</param>
    /// <param name="Width">The image width.</param>
    /// <returns>The resolved 3D anchor point</returns>
    public static Model.Vector3 ResolveAnchor3d(Model.Vector3 Anchor, double Height, Model.OsbOrigin Origin, double Width) =>
        ResolveAnchor3d(new OriginResolveAnchor3dOptions { Anchor = Anchor, Height = Height, Origin = Origin, Width = Width });

    /// <summary>
    /// Resolve a 3D anchor point relative to an image size and origin.
    /// </summary>
    /// <param name="options">Resolve a 3D anchor point relative to an image size and origin.</param>
    /// <returns>The resolved 3D anchor point</returns>
    public static Model.Vector3 ResolveAnchor3d(OriginResolveAnchor3dOptions options) => Api.ResolveAnchor3d(new Model.OriginResolveAnchor3dRequest(options.Anchor, options.Height, options.Origin, options.Width)).Value;
}
