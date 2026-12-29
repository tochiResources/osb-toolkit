#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Box2` base client.
/// </summary>
public abstract class Box2
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Box2` API client bound to the stateless native bridge.</summary>
    protected static Box2API Api =>
        new Box2API(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Return the center point of a 2D bounding box.
    /// </summary>
    /// <param name="value">The input box.</param>
    /// <returns>Return the center point of a 2D bounding box.</returns>
    public static Model.Vector2 Center(Model.Box2 value) =>
        Center(new Box2CenterOptions { Value = value });

    /// <summary>
    /// Return the center point of a 2D bounding box.
    /// </summary>
    /// <param name="options">Return the center point of a 2D bounding box.</param>
    /// <returns>Return the center point of a 2D bounding box.</returns>
    public static Model.Vector2 Center(Box2CenterOptions options) => Api.Center(new Model.Box2CenterRequest(value: options.Value)).Value;

    /// <summary>
    /// Return whether a point lies inside or on a 2D bounding box.
    /// </summary>
    /// <param name="point">The point to test.</param>
    /// <param name="value">The input box.</param>
    /// <returns>Return whether a point lies inside or on a 2D bounding box.</returns>
    public static bool Contains(Model.Vector2 point, Model.Box2 value) =>
        Contains(new Box2ContainsOptions { Point = point, Value = value });

    /// <summary>
    /// Return whether a point lies inside or on a 2D bounding box.
    /// </summary>
    /// <param name="options">Return whether a point lies inside or on a 2D bounding box.</param>
    /// <returns>Return whether a point lies inside or on a 2D bounding box.</returns>
    public static bool Contains(Box2ContainsOptions options) => Api.Contains(new Model.Box2ContainsRequest(point: options.Point, value: options.Value)).Value;

    /// <summary>
    /// Build a 2D bounding box from its center and size.
    /// </summary>
    /// <param name="center">The box center.</param>
    /// <param name="size">The box width and height.</param>
    /// <returns>Build a 2D bounding box from its center and size.</returns>
    public static Model.Box2 FromCenterSize(Model.Vector2 center, Model.Vector2 size) =>
        FromCenterSize(new Box2FromCenterSizeOptions { Center = center, Size = size });

    /// <summary>
    /// Build a 2D bounding box from its center and size.
    /// </summary>
    /// <param name="options">Build a 2D bounding box from its center and size.</param>
    /// <returns>Build a 2D bounding box from its center and size.</returns>
    public static Model.Box2 FromCenterSize(Box2FromCenterSizeOptions options) => Api.FromCenterSize(new Model.Box2FromCenterSizeRequest(center: options.Center, size: options.Size)).Value;

    /// <summary>
    /// Return the width and height of a 2D bounding box as a vector.
    /// </summary>
    /// <param name="value">The input box.</param>
    /// <returns>Return the width and height of a 2D bounding box as a vector.</returns>
    public static Model.Vector2 Size(Model.Box2 value) =>
        Size(new Box2SizeOptions { Value = value });

    /// <summary>
    /// Return the width and height of a 2D bounding box as a vector.
    /// </summary>
    /// <param name="options">Return the width and height of a 2D bounding box as a vector.</param>
    /// <returns>Return the width and height of a 2D bounding box as a vector.</returns>
    public static Model.Vector2 Size(Box2SizeOptions options) => Api.Size(new Model.Box2SizeRequest(value: options.Value)).Value;
}
