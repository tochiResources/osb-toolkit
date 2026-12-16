#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The stateless OsbClient `Node2d` base client.
/// </summary>
public class Node2d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Node2d` API client bound to the stateless native bridge.</summary>
    protected static Node2dAPI Api =>
        new Node2dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.
    /// </summary>
    /// <param name="Child">The child node, storyboard sprite or storyboard layer/group to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 2D node</returns>
    public static Model.Node2d AddChild(Model.Node2dChild Child, Model.Node2d Node) =>
        AddChild(new Node2dAddChildOptions { Child = Child, Node = Node });

    /// <summary>
    /// Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.
    /// </summary>
    /// <param name="options">Append a child node, sprite or sprite group to a 2D group node and return the updated node.</param>
    /// <returns>The updated 2D node</returns>
    public static Model.Node2d AddChild(Node2dAddChildOptions options) => Api.AddChild(new Model.Node2dAddChildRequest(options.Child, options.Node));

    /// <summary>
    /// Append several child nodes, storyboard sprites and sprite groups to a 2D group node in one call.
    /// </summary>
    /// <param name="Children">The child nodes, storyboard sprites and storyboard layers/groups to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 2D node with all children appended</returns>
    public static Model.Node2d AddChildren(List<Model.Node2dChild> Children, Model.Node2d Node) =>
        AddChildren(new Node2dAddChildrenOptions { Children = Children, Node = Node });

    /// <summary>
    /// Append several child nodes, storyboard sprites and sprite groups to a 2D group node in one call.
    /// </summary>
    /// <param name="options">Append several child nodes, sprites and sprite groups to a 2D group node and return the updated node.</param>
    /// <returns>The updated 2D node with all children appended</returns>
    public static Model.Node2d AddChildren(Node2dAddChildrenOptions options) => Api.AddChildren(new Model.Node2dAddChildrenRequest(options.Children, options.Node));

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
