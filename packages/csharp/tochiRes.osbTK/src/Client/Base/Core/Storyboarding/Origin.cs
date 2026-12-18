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
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The vector or boolean returned by the invoked origin helper</returns>
    public static object Call(string name) =>
        Call(new HelperOptions { Name = name });

    /// <summary>
    /// Dispatch a raw origin helper by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The vector or boolean returned by the invoked origin helper</returns>
    public static object Call(string name, object input) =>
        Call(new HelperOptions { Name = name, Input = input });

    /// <summary>
    /// Dispatch a raw origin helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The vector or boolean returned by the invoked origin helper</returns>
    public static object Call(HelperOptions options) => Api.Call(new Model.HelperRequest(input: options.Input, name: options.Name)).Value;

    /// <summary>
    /// Return an anchor origin's offset vector for an image size.
    /// </summary>
    /// <param name="origin">The anchor origin.</param>
    /// <param name="width">The image width.</param>
    /// <param name="height">The image height.</param>
    /// <returns>The anchor offset vector for the origin</returns>
    public static Model.Vector2 GetOriginVector(Model.OsbOrigin origin, double width, double height) =>
        GetOriginVector(new OriginGetOriginVectorOptions { Origin = origin, Width = width, Height = height });

    /// <summary>
    /// Return an anchor origin's offset vector for an image size.
    /// </summary>
    /// <param name="options">Return an anchor origin's offset vector for an image size.</param>
    /// <returns>The anchor offset vector for the origin</returns>
    public static Model.Vector2 GetOriginVector(OriginGetOriginVectorOptions options) => Api.GetOriginVector(new Model.OriginGetOriginVectorRequest(height: options.Height, origin: options.Origin, width: options.Width)).Value;

    /// <summary>
    /// Check whether a rotated sprite's bounds intersect the screen.
    /// </summary>
    /// <param name="position">The sprite centre.</param>
    /// <param name="size">The sprite size.</param>
    /// <param name="rotation">The rotation in radians.</param>
    /// <param name="origin">The resolved origin offset.</param>
    /// <returns>Whether the sampled sprite bounds intersect the screen</returns>
    public static bool InScreenBounds(Model.Vector2 position, Model.Vector2 size, double rotation, Model.Vector2 origin) =>
        InScreenBounds(new OriginInScreenBoundsOptions { Position = position, Size = size, Rotation = rotation, Origin = origin });

    /// <summary>
    /// Check whether a rotated sprite's bounds intersect the screen.
    /// </summary>
    /// <param name="options">Check whether a rotated sprite's bounds intersect the screen.</param>
    /// <returns>Whether the sampled sprite bounds intersect the screen</returns>
    public static bool InScreenBounds(OriginInScreenBoundsOptions options) => Api.InScreenBounds(new Model.OriginInScreenBoundsRequest(origin: options.Origin, position: options.Position, rotation: options.Rotation, size: options.Size)).Value;

    /// <summary>
    /// Resolve a 2D anchor point relative to an image size and origin.
    /// </summary>
    /// <param name="origin">The anchor origin.</param>
    /// <param name="anchor">The anchor offset in texture pixels.</param>
    /// <param name="width">The image width.</param>
    /// <param name="height">The image height.</param>
    /// <returns>The resolved 2D anchor point</returns>
    public static Model.Vector2 ResolveAnchor(Model.OsbOrigin origin, Model.Vector2 anchor, double width, double height) =>
        ResolveAnchor(new OriginResolveAnchorOptions { Origin = origin, Anchor = anchor, Width = width, Height = height });

    /// <summary>
    /// Resolve a 2D anchor point relative to an image size and origin.
    /// </summary>
    /// <param name="options">Resolve a 2D anchor point relative to an image size and origin.</param>
    /// <returns>The resolved 2D anchor point</returns>
    public static Model.Vector2 ResolveAnchor(OriginResolveAnchorOptions options) => Api.ResolveAnchor(new Model.OriginResolveAnchorRequest(anchor: options.Anchor, height: options.Height, origin: options.Origin, width: options.Width)).Value;

    /// <summary>
    /// Resolve a 3D anchor point relative to an image size and origin.
    /// </summary>
    /// <param name="origin">The anchor origin.</param>
    /// <param name="anchor">The anchor offset in texture pixels.</param>
    /// <param name="width">The image width.</param>
    /// <param name="height">The image height.</param>
    /// <returns>The resolved 3D anchor point</returns>
    public static Model.Vector3 ResolveAnchor3d(Model.OsbOrigin origin, Model.Vector3 anchor, double width, double height) =>
        ResolveAnchor3d(new OriginResolveAnchor3dOptions { Origin = origin, Anchor = anchor, Width = width, Height = height });

    /// <summary>
    /// Resolve a 3D anchor point relative to an image size and origin.
    /// </summary>
    /// <param name="options">Resolve a 3D anchor point relative to an image size and origin.</param>
    /// <returns>The resolved 3D anchor point</returns>
    public static Model.Vector3 ResolveAnchor3d(OriginResolveAnchor3dOptions options) => Api.ResolveAnchor3d(new Model.OriginResolveAnchor3dRequest(anchor: options.Anchor, height: options.Height, origin: options.Origin, width: options.Width)).Value;
}
