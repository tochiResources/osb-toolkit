#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Object2d` base client.
/// </summary>
public abstract class Object2d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Object2d` API client bound to the stateless native bridge.</summary>
    protected static Object2dAPI Api =>
        new Object2dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
    /// </summary>
    /// <param name="Child">The child node, storyboard sprite or storyboard layer/group to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 2D node</returns>
    public static Model.Node2d AddChild(Model.Node2dChild Child, Model.Node2d Node) =>
        AddChild(new Node2dAddChildOptions { Child = Child, Node = Node });

    /// <summary>
    /// Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
    /// </summary>
    /// <param name="options">Append a child node, sprite or sprite group to a 2D group node and return the updated node.</param>
    /// <returns>The updated 2D node</returns>
    public static Model.Node2d AddChild(Node2dAddChildOptions options) => Api.AddChild(new Model.Node2dAddChildRequest(options.Child, options.Node));

    /// <summary>
    /// Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
    /// </summary>
    /// <param name="Children">The child nodes, storyboard sprites and storyboard layers/groups to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 2D node with all children appended</returns>
    public static Model.Node2d AddChildren(List<Model.Node2dChild> Children, Model.Node2d Node) =>
        AddChildren(new Node2dAddChildrenOptions { Children = Children, Node = Node });

    /// <summary>
    /// Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
    /// </summary>
    /// <param name="options">Append several child nodes, sprites and sprite groups to a 2D group node and return the updated node.</param>
    /// <returns>The updated 2D node with all children appended</returns>
    public static Model.Node2d AddChildren(Node2dAddChildrenOptions options) => Api.AddChildren(new Model.Node2dAddChildrenRequest(options.Children, options.Node));

    /// <summary>
    /// Sample a 2D object node's transform, opacity and color state at a time.
    /// </summary>
    /// <param name="Node">The node to sample.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 2D object state</returns>
    public static Model.Object2dState StateAt(Model.Node2d Node, double Time) =>
        StateAt(new Object2dStateOptions { Node = Node, Time = Time });

    /// <summary>
    /// Sample a 2D object node's transform, opacity and color state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>The sampled 2D object state</returns>
    public static Model.Object2dState StateAt(Object2dStateOptions options) => Api.StateAt(new Model.Object2dStateRequest(options.Node, options.Time));
}
