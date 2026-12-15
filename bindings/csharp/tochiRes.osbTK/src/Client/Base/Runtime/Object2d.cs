#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The stateless OsbClient `Object2d` base client.
/// </summary>
public class Object2d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Object2d` API client bound to the stateless native bridge.</summary>
    protected static Object2dAPI Api =>
        new Object2dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Append a child to a 2D object node and return the updated node.
    /// </summary>
    /// <param name="Child">The child to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 2D node</returns>
    public static Model.Node2dInput AddChild(Model.Node2dInput Child, Model.Node2dInput Node) =>
        AddChild(new Node2dAddChildOptions { Child = Child, Node = Node });

    /// <summary>
    /// Append a child to a 2D object node and return the updated node.
    /// </summary>
    /// <param name="options">Append a child node to a 2D group node and return the updated node.</param>
    /// <returns>The updated 2D node</returns>
    public static Model.Node2dInput AddChild(Node2dAddChildOptions options) => Api.AddChild(new Model.Node2dAddChildRequest(options.Child, options.Node));

    /// <summary>
    /// Sample a 2D object node's transform, opacity and color state at a time.
    /// </summary>
    /// <param name="Node">The node to sample.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 2D object state</returns>
    public static Model.Object2dState StateAt(Model.Node2dInput Node, double Time) =>
        StateAt(new Object2dStateOptions { Node = Node, Time = Time });

    /// <summary>
    /// Sample a 2D object node's transform, opacity and color state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>The sampled 2D object state</returns>
    public static Model.Object2dState StateAt(Object2dStateOptions options) => Api.StateAt(new Model.Object2dStateRequest(options.Node, options.Time));
}
