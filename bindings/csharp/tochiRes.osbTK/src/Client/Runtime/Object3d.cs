#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Object3d` client.
/// </summary>
public sealed class Object3d
{
    private readonly Object3dAPI api;

    public Object3d(Object3dAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Object3d;

    /// <summary>
    /// A `Node3d.addChild` request.
    /// </summary>
    /// <param name="Child">The child to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 3D node</returns>
    public Model.Node3dInput AddChild(Model.Node3dInput Child, Model.Node3dInput Node) =>
        this.AddChild(new Node3dAddChildOptions { Child = Child, Node = Node });

    /// <summary>
    /// A `Node3d.addChild` request.
    /// </summary>
    /// <param name="options">A `Node3d.addChild` request.</param>
    /// <returns>The updated 3D node</returns>
    public Model.Node3dInput AddChild(Node3dAddChildOptions options) => api.AddChild(new Model.Node3dAddChildRequest(options.Child, options.Node));

    /// <summary>
    /// A binary STL/GLB parsing request.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseGltf(List<int> Bytes) =>
        this.ParseGltf(new ParseBytesOptions { Bytes = Bytes });

    /// <summary>
    /// A binary STL/GLB parsing request.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <param name="ParseOptions">Parsing/material options.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseGltf(List<int> Bytes, Model.ObjParseOptionsInput ParseOptions) =>
        this.ParseGltf(new ParseBytesOptions { Bytes = Bytes, ParseOptions = ParseOptions });

    /// <summary>
    /// A binary STL/GLB parsing request.
    /// </summary>
    /// <param name="options">A binary STL/GLB parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseGltf(ParseBytesOptions options) => api.ParseGltf(new Model.ParseBytesRequest(options.Bytes, options.ParseOptions));

    /// <summary>
    /// A text-based OBJ parsing request.
    /// </summary>
    /// <param name="Text">The OBJ text.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseObj(string Text) =>
        this.ParseObj(new ParseObjOptions { Text = Text });

    /// <summary>
    /// A text-based OBJ parsing request.
    /// </summary>
    /// <param name="Text">The OBJ text.</param>
    /// <param name="ParseOptions">Parsing/material options.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseObj(string Text, Model.ObjParseOptionsInput ParseOptions) =>
        this.ParseObj(new ParseObjOptions { Text = Text, ParseOptions = ParseOptions });

    /// <summary>
    /// A text-based OBJ parsing request.
    /// </summary>
    /// <param name="options">A text-based OBJ parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseObj(ParseObjOptions options) => api.ParseObj(new Model.ParseObjRequest(options.ParseOptions, options.Text));

    /// <summary>
    /// A binary STL/GLB parsing request.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseStl(List<int> Bytes) =>
        this.ParseStl(new ParseBytesOptions { Bytes = Bytes });

    /// <summary>
    /// A binary STL/GLB parsing request.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <param name="ParseOptions">Parsing/material options.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseStl(List<int> Bytes, Model.ObjParseOptionsInput ParseOptions) =>
        this.ParseStl(new ParseBytesOptions { Bytes = Bytes, ParseOptions = ParseOptions });

    /// <summary>
    /// A binary STL/GLB parsing request.
    /// </summary>
    /// <param name="options">A binary STL/GLB parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public Model.Node3dInput ParseStl(ParseBytesOptions options) => api.ParseStl(new Model.ParseBytesRequest(options.Bytes, options.ParseOptions));

    /// <summary>
    /// An `Object3d.rotationFlip` request: optionally negates a state's rotation.
    /// </summary>
    /// <param name="State">The state to update.</param>
    /// <returns>The updated 3D object state</returns>
    public Model.Object3dState RotationFlip(Model.Object3dState State) =>
        this.RotationFlip(new Object3dRotationFlipOptions { State = State });

    /// <summary>
    /// An `Object3d.rotationFlip` request: optionally negates a state's rotation.
    /// </summary>
    /// <param name="State">The state to update.</param>
    /// <param name="Flip">Whether to negate the rotation.</param>
    /// <returns>The updated 3D object state</returns>
    public Model.Object3dState RotationFlip(Model.Object3dState State, bool? Flip) =>
        this.RotationFlip(new Object3dRotationFlipOptions { State = State, Flip = Flip });

    /// <summary>
    /// An `Object3d.rotationFlip` request: optionally negates a state's rotation.
    /// </summary>
    /// <param name="options">An `Object3d.rotationFlip` request: optionally negates a state's rotation.</param>
    /// <returns>The updated 3D object state</returns>
    public Model.Object3dState RotationFlip(Object3dRotationFlipOptions options) => api.RotationFlip(new Model.Object3dRotationFlipRequest(options.Flip, options.State));

    /// <summary>
    /// A request to sample a 3D node.
    /// </summary>
    /// <param name="Node">The node to sample.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 3D object state</returns>
    public Model.Object3dState StateAt(Model.Node3dInput Node, double Time) =>
        this.StateAt(new Object3dStateOptions { Node = Node, Time = Time });

    /// <summary>
    /// A request to sample a 3D node.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>The sampled 3D object state</returns>
    public Model.Object3dState StateAt(Object3dStateOptions options) => api.StateAt(new Model.Object3dStateRequest(options.Node, options.Time));
}
