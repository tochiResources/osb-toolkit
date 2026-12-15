#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Node2d` client.
/// </summary>
public sealed class Node2d
{
    private readonly Node2dAPI api;

    /// <summary>
    /// Creates a new `Node2d` client.
    /// </summary>
    public Node2d(Node2dAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Node2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Node2d;

    /// <summary>
    /// The updated 2D node
    /// </summary>
    /// <param name="Child">The child to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 2D node</returns>
    public Model.Node2dInput AddChild(Model.Node2dInput Child, Model.Node2dInput Node) =>
        this.AddChild(new Node2dAddChildOptions { Child = Child, Node = Node });

    /// <summary>
    /// The updated 2D node
    /// </summary>
    /// <param name="options">A `Node2d.addChild` request.</param>
    /// <returns>The updated 2D node</returns>
    public Model.Node2dInput AddChild(Node2dAddChildOptions options) => api.AddChild(new Model.Node2dAddChildRequest(options.Child, options.Node));

    /// <summary>
    /// An empty 2D group node
    /// </summary>
    /// <returns>An empty 2D group node</returns>
    public Model.Node2dInput Create() =>
        this.Create(new Node2dCreateOptions {  });

    /// <summary>
    /// An empty 2D group node
    /// </summary>
    /// <param name="Layer">The `layer` value.</param>
    /// <returns>An empty 2D group node</returns>
    public Model.Node2dInput Create(Model.OsbLayer? Layer) =>
        this.Create(new Node2dCreateOptions { Layer = Layer });

    /// <summary>
    /// An empty 2D group node
    /// </summary>
    /// <param name="Layer">The `layer` value.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>An empty 2D group node</returns>
    public Model.Node2dInput Create(Model.OsbLayer? Layer, string Name) =>
        this.Create(new Node2dCreateOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// An empty 2D group node
    /// </summary>
    /// <param name="options">A `Node2d.create` request.</param>
    /// <returns>An empty 2D group node</returns>
    public Model.Node2dInput Create(Node2dCreateOptions options) => api.Create(new Model.Node2dCreateRequest(options.Layer, options.Name));

    /// <summary>
    /// The node's keyframed span
    /// </summary>
    /// <param name="Node">The node to inspect.</param>
    /// <returns>The node's keyframed span</returns>
    public Model.TimeRangeResult TimeRange(Model.Node2dInput Node) =>
        this.TimeRange(new Node2dTimeRangeOptions { Node = Node });

    /// <summary>
    /// The node's keyframed span
    /// </summary>
    /// <param name="options">A `Node2d.timeRange` request.</param>
    /// <returns>The node's keyframed span</returns>
    public Model.TimeRangeResult TimeRange(Node2dTimeRangeOptions options) => api.TimeRange(new Model.Node2dTimeRangeRequest(options.Node));
}
