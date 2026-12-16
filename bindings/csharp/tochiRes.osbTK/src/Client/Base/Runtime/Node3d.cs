#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The stateless OsbClient `Node3d` base client.
/// </summary>
public class Node3d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Node3d` API client bound to the stateless native bridge.</summary>
    protected static Node3dAPI Api =>
        new Node3dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.
    /// </summary>
    /// <param name="Child">The child node, storyboard sprite or storyboard layer/group to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 3D node</returns>
    public static Model.Node3d AddChild(Model.Node3dChild Child, Model.Node3d Node) =>
        AddChild(new Node3dAddChildOptions { Child = Child, Node = Node });

    /// <summary>
    /// Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.
    /// </summary>
    /// <param name="options">Append a child node, sprite or sprite group to a 3D group node and return the updated node.</param>
    /// <returns>The updated 3D node</returns>
    public static Model.Node3d AddChild(Node3dAddChildOptions options) => Api.AddChild(new Model.Node3dAddChildRequest(options.Child, options.Node));

    /// <summary>
    /// Append several child nodes, storyboard sprites and sprite groups to a 3D group node in one call.
    /// </summary>
    /// <param name="Children">The child nodes, storyboard sprites and storyboard layers/groups to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 3D node with all children appended</returns>
    public static Model.Node3d AddChildren(List<Model.Node3dChild> Children, Model.Node3d Node) =>
        AddChildren(new Node3dAddChildrenOptions { Children = Children, Node = Node });

    /// <summary>
    /// Append several child nodes, storyboard sprites and sprite groups to a 3D group node in one call.
    /// </summary>
    /// <param name="options">Append several child nodes, sprites and sprite groups to a 3D group node and return the updated node.</param>
    /// <returns>The updated 3D node with all children appended</returns>
    public static Model.Node3d AddChildren(Node3dAddChildrenOptions options) => Api.AddChildren(new Model.Node3dAddChildrenRequest(options.Children, options.Node));

    /// <summary>
    /// Create an empty 3D group node with an optional name and layer.
    /// </summary>
    /// <returns>An empty 3D group node</returns>
    public static Model.Node3d Create() =>
        Create(new Node3dCreateOptions {  });

    /// <summary>
    /// Create an empty 3D group node with an optional name and layer.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <returns>An empty 3D group node</returns>
    public static Model.Node3d Create(Model.OsbLayer? Layer) =>
        Create(new Node3dCreateOptions { Layer = Layer });

    /// <summary>
    /// Create an empty 3D group node with an optional name and layer.
    /// </summary>
    /// <param name="Layer">The target layer: an osu! layer assignment or a storyboard layer handle.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>An empty 3D group node</returns>
    public static Model.Node3d Create(Model.OsbLayer? Layer, string Name) =>
        Create(new Node3dCreateOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// Create an empty 3D group node with an optional name and layer.
    /// </summary>
    /// <param name="options">A `Node3d.create` request: an empty group node.</param>
    /// <returns>An empty 3D group node</returns>
    public static Model.Node3d Create(Node3dCreateOptions options) => Api.Create(new Model.Node3dCreateRequest(options.Layer, null, options.Name));

    /// <summary>
    /// Return the 3D node subtree's keyframed time span.
    /// </summary>
    /// <param name="Node">The node to inspect.</param>
    /// <returns>The node's keyframed span</returns>
    public static Model.TimeRangeResult TimeRange(Model.Node3d Node) =>
        TimeRange(new Node3dTimeRangeOptions { Node = Node });

    /// <summary>
    /// Return the 3D node subtree's keyframed time span.
    /// </summary>
    /// <param name="options">Return the 3D node subtree's keyframed time span.</param>
    /// <returns>The node's keyframed span</returns>
    public static Model.TimeRangeResult TimeRange(Node3dTimeRangeOptions options) => Api.TimeRange(new Model.Node3dTimeRangeRequest(options.Node));
}
