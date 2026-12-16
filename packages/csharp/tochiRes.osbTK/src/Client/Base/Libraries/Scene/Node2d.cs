#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Node2d` base client.
/// </summary>
public abstract class Node2d : Object2d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Node2d` API client bound to the stateless native bridge.</summary>
    protected static new Node2dAPI Api =>
        new Node2dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create an empty 2D group node with an optional name and layer.
    /// </summary>
    /// <returns>An empty 2D group node</returns>
    public static Model.Node2d Create() =>
        Create(new Node2dCreateOptions {  });

    /// <summary>
    /// Create an empty 2D group node with an optional name and layer.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>An empty 2D group node</returns>
    public static Model.Node2d Create(Model.OsbLayer? Layer) =>
        Create(new Node2dCreateOptions { Layer = Layer });

    /// <summary>
    /// Create an empty 2D group node with an optional name and layer.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>An empty 2D group node</returns>
    public static Model.Node2d Create(Model.OsbLayer? Layer, string Name) =>
        Create(new Node2dCreateOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// Create an empty 2D group node with an optional name and layer.
    /// </summary>
    /// <param name="options">Create an empty 2D group node with an optional name and layer.</param>
    /// <returns>An empty 2D group node</returns>
    public static Model.Node2d Create(Node2dCreateOptions options) => Api.Create(new Model.Node2dCreateRequest(options.Layer, null, options.Name));

    /// <summary>
    /// Return the 2D node subtree's keyframed time span.
    /// </summary>
    /// <param name="Node">The node to inspect.</param>
    /// <returns>The node's keyframed span</returns>
    public static Model.TimeRangeResult TimeRange(Model.Node2d Node) =>
        TimeRange(new Node2dTimeRangeOptions { Node = Node });

    /// <summary>
    /// Return the 2D node subtree's keyframed time span.
    /// </summary>
    /// <param name="options">Return the 2D node subtree's keyframed time span.</param>
    /// <returns>The node's keyframed span</returns>
    public static Model.TimeRangeResult TimeRange(Node2dTimeRangeOptions options) => Api.TimeRange(new Model.Node2dTimeRangeRequest(options.Node));
}
