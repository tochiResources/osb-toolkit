#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Object2d` base client.
/// </summary>
public abstract class Object2d : IDisposable
{
    private readonly Object2dAPI api;

    /// <summary>
    /// Creates a new abstract `Object2d` base client.
    /// </summary>
    protected Object2d(Object2dAPI api)
    {
        this.api = api;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; private set; }

    /// <summary>
    /// Whether <see cref="Dispose"/> has released this client's native bridge.
    /// </summary>
    public bool IsDisposed { get; private set; }

    /// <summary>
    /// Registers the bridge session owned by this client.
    /// </summary>
    protected void InitializeClient(Configuration configuration, IDisposable lifetime)
    {
        ClientConfiguration = configuration;
        _clientLifetime = lifetime;
    }

    /// <summary>
    /// Releases the client's native bridge.
    /// </summary>
    public void Dispose()
    {
        if (IsDisposed)
        {
            return;
        }
        IsDisposed = true;
        _clientLifetime?.Dispose();
        _clientLifetime = null!;
        GC.SuppressFinalize(this);
    }

    /// <summary>
    /// Append a child to a 2D object node and return the updated node.
    /// </summary>
    /// <param name="Child">The child to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 2D node</returns>
    public Model.Node2dInput AddChild(Model.Node2dInput Child, Model.Node2dInput Node) =>
        this.AddChild(new Node2dAddChildOptions { Child = Child, Node = Node });

    /// <summary>
    /// Append a child to a 2D object node and return the updated node.
    /// </summary>
    /// <param name="options">Append a child node to a 2D group node and return the updated node.</param>
    /// <returns>The updated 2D node</returns>
    public Model.Node2dInput AddChild(Node2dAddChildOptions options) => api.AddChild(new Model.Node2dAddChildRequest(options.Child, options.Node));

    /// <summary>
    /// Sample a 2D object node's transform, opacity and color state at a time.
    /// </summary>
    /// <param name="Node">The node to sample.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 2D object state</returns>
    public Model.Object2dState StateAt(Model.Node2dInput Node, double Time) =>
        this.StateAt(new Object2dStateOptions { Node = Node, Time = Time });

    /// <summary>
    /// Sample a 2D object node's transform, opacity and color state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>The sampled 2D object state</returns>
    public Model.Object2dState StateAt(Object2dStateOptions options) => api.StateAt(new Model.Object2dStateRequest(options.Node, options.Time));
}
