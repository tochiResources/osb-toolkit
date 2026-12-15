#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Object3d` base client.
/// </summary>
public abstract class Object3d : IDisposable
{
    private readonly Object3dAPI api;

    /// <summary>
    /// Creates a new abstract `Object3d` base client.
    /// </summary>
    protected Object3d(Object3dAPI api)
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
    /// Append a child to a 3D object node and return the updated node.
    /// </summary>
    /// <param name="Child">The child to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 3D node</returns>
    public Model.Node3dInput AddChild(Model.Node3dInput Child, Model.Node3dInput Node) =>
        this.AddChild(new Node3dAddChildOptions { Child = Child, Node = Node });

    /// <summary>
    /// Append a child to a 3D object node and return the updated node.
    /// </summary>
    /// <param name="options">Append a child node to a 3D group node and return the updated node.</param>
    /// <returns>The updated 3D node</returns>
    public Model.Node3dInput AddChild(Node3dAddChildOptions options) => api.AddChild(new Model.Node3dAddChildRequest(options.Child, options.Node));

    /// <summary>
    /// Parse a glTF binary or text mesh into a 3D mesh node.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseGltf(List<int> Bytes) =>
        this.ParseGltf(new ParseBytesOptions { Bytes = Bytes });

    /// <summary>
    /// Parse a glTF binary or text mesh into a 3D mesh node.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <param name="ParseOptions">Parsing/material options.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseGltf(List<int> Bytes, Model.ObjParseOptionsInput ParseOptions) =>
        this.ParseGltf(new ParseBytesOptions { Bytes = Bytes, ParseOptions = ParseOptions });

    /// <summary>
    /// Parse a glTF binary or text mesh into a 3D mesh node.
    /// </summary>
    /// <param name="options">A binary STL/GLB parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseGltf(ParseBytesOptions options) => api.ParseGltf(new Model.ParseBytesRequest(options.Bytes, options.ParseOptions));

    /// <summary>
    /// Parse Wavefront OBJ text into a 3D mesh node.
    /// </summary>
    /// <param name="Text">The OBJ text.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseObj(string Text) =>
        this.ParseObj(new ParseObjOptions { Text = Text });

    /// <summary>
    /// Parse Wavefront OBJ text into a 3D mesh node.
    /// </summary>
    /// <param name="Text">The OBJ text.</param>
    /// <param name="ParseOptions">Parsing/material options.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseObj(string Text, Model.ObjParseOptionsInput ParseOptions) =>
        this.ParseObj(new ParseObjOptions { Text = Text, ParseOptions = ParseOptions });

    /// <summary>
    /// Parse Wavefront OBJ text into a 3D mesh node.
    /// </summary>
    /// <param name="options">A text-based OBJ parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseObj(ParseObjOptions options) => api.ParseObj(new Model.ParseObjRequest(options.ParseOptions, options.Text));

    /// <summary>
    /// Parse binary or text STL mesh data into a 3D mesh node.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseStl(List<int> Bytes) =>
        this.ParseStl(new ParseBytesOptions { Bytes = Bytes });

    /// <summary>
    /// Parse binary or text STL mesh data into a 3D mesh node.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <param name="ParseOptions">Parsing/material options.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseStl(List<int> Bytes, Model.ObjParseOptionsInput ParseOptions) =>
        this.ParseStl(new ParseBytesOptions { Bytes = Bytes, ParseOptions = ParseOptions });

    /// <summary>
    /// Parse binary or text STL mesh data into a 3D mesh node.
    /// </summary>
    /// <param name="options">A binary STL/GLB parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseStl(ParseBytesOptions options) => api.ParseStl(new Model.ParseBytesRequest(options.Bytes, options.ParseOptions));

    /// <summary>
    /// Apply a rotation-flip operation to a sampled 3D object state.
    /// </summary>
    /// <param name="State">The state to update.</param>
    /// <returns>The updated 3D object state</returns>
    public Model.Object3dState RotationFlip(Model.Object3dState State) =>
        this.RotationFlip(new Object3dRotationFlipOptions { State = State });

    /// <summary>
    /// Apply a rotation-flip operation to a sampled 3D object state.
    /// </summary>
    /// <param name="State">The state to update.</param>
    /// <param name="Flip">Whether to negate the rotation.</param>
    /// <returns>The updated 3D object state</returns>
    public Model.Object3dState RotationFlip(Model.Object3dState State, bool? Flip) =>
        this.RotationFlip(new Object3dRotationFlipOptions { State = State, Flip = Flip });

    /// <summary>
    /// Apply a rotation-flip operation to a sampled 3D object state.
    /// </summary>
    /// <param name="options">An `Object3d.rotationFlip` request: optionally negates a state's rotation.</param>
    /// <returns>The updated 3D object state</returns>
    public Model.Object3dState RotationFlip(Object3dRotationFlipOptions options) => api.RotationFlip(new Model.Object3dRotationFlipRequest(options.Flip, options.State));

    /// <summary>
    /// Sample a 3D object node's world transform, opacity and depth state at a time.
    /// </summary>
    /// <param name="Node">The node to sample.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 3D object state</returns>
    public Model.Object3dState StateAt(Model.Node3dInput Node, double Time) =>
        this.StateAt(new Object3dStateOptions { Node = Node, Time = Time });

    /// <summary>
    /// Sample a 3D object node's world transform, opacity and depth state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>The sampled 3D object state</returns>
    public Model.Object3dState StateAt(Object3dStateOptions options) => api.StateAt(new Model.Object3dStateRequest(options.Node, options.Time));
}
