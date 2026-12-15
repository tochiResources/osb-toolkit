#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Node3d` client.
/// </summary>
public sealed class Node3d
{
    private readonly Node3dAPI api;

    /// <summary>
    /// Creates a new `Node3d` client.
    /// </summary>
    public Node3d(Node3dAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Node3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Node3d;

    /// <summary>
    /// Append a child node to a 3D group node and return the updated node.
    /// </summary>
    /// <param name="Child">The child to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 3D node</returns>
    public Model.Node3dInput AddChild(Model.Node3dInput Child, Model.Node3dInput Node) =>
        this.AddChild(new Node3dAddChildOptions { Child = Child, Node = Node });

    /// <summary>
    /// Append a child node to a 3D group node and return the updated node.
    /// </summary>
    /// <param name="options">Append a child node to a 3D group node and return the updated node.</param>
    /// <returns>The updated 3D node</returns>
    public Model.Node3dInput AddChild(Node3dAddChildOptions options) => api.AddChild(new Model.Node3dAddChildRequest(options.Child, options.Node));

    /// <summary>
    /// Create an empty 3D group node with an optional name and layer.
    /// </summary>
    /// <returns>An empty 3D group node</returns>
    public Model.Node3dInput Create() =>
        this.Create(new Node3dCreateOptions {  });

    /// <summary>
    /// Create an empty 3D group node with an optional name and layer.
    /// </summary>
    /// <param name="Layer">The osu! layer this node writes to.</param>
    /// <returns>An empty 3D group node</returns>
    public Model.Node3dInput Create(Model.OsbLayer? Layer) =>
        this.Create(new Node3dCreateOptions { Layer = Layer });

    /// <summary>
    /// Create an empty 3D group node with an optional name and layer.
    /// </summary>
    /// <param name="Layer">The osu! layer this node writes to.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>An empty 3D group node</returns>
    public Model.Node3dInput Create(Model.OsbLayer? Layer, string Name) =>
        this.Create(new Node3dCreateOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// Create an empty 3D group node with an optional name and layer.
    /// </summary>
    /// <param name="options">A `Node3d.create` request: an empty group node.</param>
    /// <returns>An empty 3D group node</returns>
    public Model.Node3dInput Create(Node3dCreateOptions options) => api.Create(new Model.Node3dCreateRequest(options.Layer, options.Name));

    /// <summary>
    /// Return the 3D node subtree's keyframed time span.
    /// </summary>
    /// <param name="Node">The node to inspect.</param>
    /// <returns>The node's keyframed span</returns>
    public Model.TimeRangeResult TimeRange(Model.Node3dInput Node) =>
        this.TimeRange(new Node3dTimeRangeOptions { Node = Node });

    /// <summary>
    /// Return the 3D node subtree's keyframed time span.
    /// </summary>
    /// <param name="options">Return the 3D node subtree's keyframed time span.</param>
    /// <returns>The node's keyframed span</returns>
    public Model.TimeRangeResult TimeRange(Node3dTimeRangeOptions options) => api.TimeRange(new Model.Node3dTimeRangeRequest(options.Node));
}
