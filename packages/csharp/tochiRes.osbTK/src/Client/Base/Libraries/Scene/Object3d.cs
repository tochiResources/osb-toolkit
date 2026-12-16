#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Object3d` base client.
/// </summary>
public abstract class Object3d
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Object3d` API client bound to the stateless native bridge.</summary>
    protected static Object3dAPI Api =>
        new Object3dAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.
    /// </summary>
    /// <param name="Child">The child node, storyboard sprite or storyboard layer/group to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 3D node</returns>
    public static Model.Node3d AddChild(Model.Node3dChild Child, Model.Node3d Node) =>
        AddChild(new Node3dAddChildOptions { Child = Child, Node = Node });

    /// <summary>
    /// Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.
    /// </summary>
    /// <param name="options">Append a child node, sprite or sprite group to a 3D group node and return the updated node.</param>
    /// <returns>The updated 3D node</returns>
    public static Model.Node3d AddChild(Node3dAddChildOptions options) => Api.AddChild(new Model.Node3dAddChildRequest(options.Child, options.Node));

    /// <summary>
    /// Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.
    /// </summary>
    /// <param name="Children">The child nodes, storyboard sprites and storyboard layers/groups to append.</param>
    /// <param name="Node">The node to update.</param>
    /// <returns>The updated 3D node with all children appended</returns>
    public static Model.Node3d AddChildren(List<Model.Node3dChild> Children, Model.Node3d Node) =>
        AddChildren(new Node3dAddChildrenOptions { Children = Children, Node = Node });

    /// <summary>
    /// Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.
    /// </summary>
    /// <param name="options">Append several child nodes, sprites and sprite groups to a 3D group node and return the updated node.</param>
    /// <returns>The updated 3D node with all children appended</returns>
    public static Model.Node3d AddChildren(Node3dAddChildrenOptions options) => Api.AddChildren(new Model.Node3dAddChildrenRequest(options.Children, options.Node));

    /// <summary>
    /// Parse a glTF binary or text mesh into a 3D mesh node.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseGltf(List<int> Bytes) =>
        ParseGltf(new ParseBytesOptions { Bytes = Bytes });

    /// <summary>
    /// Parse a glTF binary or text mesh into a 3D mesh node.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <param name="ParseOptions">Parsing/material options.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseGltf(List<int> Bytes, Model.ObjParseOptions ParseOptions) =>
        ParseGltf(new ParseBytesOptions { Bytes = Bytes, ParseOptions = ParseOptions });

    /// <summary>
    /// Parse a glTF binary or text mesh into a 3D mesh node.
    /// </summary>
    /// <param name="options">A binary STL/GLB parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseGltf(ParseBytesOptions options) => Api.ParseGltf(new Model.ParseBytesRequest(options.Bytes, options.ParseOptions));

    /// <summary>
    /// Parse Wavefront OBJ text into a 3D mesh node.
    /// </summary>
    /// <param name="Text">The OBJ text.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseObj(string Text) =>
        ParseObj(new ParseObjOptions { Text = Text });

    /// <summary>
    /// Parse Wavefront OBJ text into a 3D mesh node.
    /// </summary>
    /// <param name="Text">The OBJ text.</param>
    /// <param name="ParseOptions">Parsing/material options.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseObj(string Text, Model.ObjParseOptions ParseOptions) =>
        ParseObj(new ParseObjOptions { Text = Text, ParseOptions = ParseOptions });

    /// <summary>
    /// Parse Wavefront OBJ text into a 3D mesh node.
    /// </summary>
    /// <param name="options">A text-based OBJ parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseObj(ParseObjOptions options) => Api.ParseObj(new Model.ParseObjRequest(options.ParseOptions, options.Text));

    /// <summary>
    /// Parse binary or text STL mesh data into a 3D mesh node.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseStl(List<int> Bytes) =>
        ParseStl(new ParseBytesOptions { Bytes = Bytes });

    /// <summary>
    /// Parse binary or text STL mesh data into a 3D mesh node.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <param name="ParseOptions">Parsing/material options.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseStl(List<int> Bytes, Model.ObjParseOptions ParseOptions) =>
        ParseStl(new ParseBytesOptions { Bytes = Bytes, ParseOptions = ParseOptions });

    /// <summary>
    /// Parse binary or text STL mesh data into a 3D mesh node.
    /// </summary>
    /// <param name="options">A binary STL/GLB parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseStl(ParseBytesOptions options) => Api.ParseStl(new Model.ParseBytesRequest(options.Bytes, options.ParseOptions));

    /// <summary>
    /// Apply a rotation-flip operation to a sampled 3D object state.
    /// </summary>
    /// <param name="State">The state to update.</param>
    /// <returns>The updated 3D object state</returns>
    public static Model.Object3dState RotationFlip(Model.Object3dState State) =>
        RotationFlip(new Object3dRotationFlipOptions { State = State });

    /// <summary>
    /// Apply a rotation-flip operation to a sampled 3D object state.
    /// </summary>
    /// <param name="State">The state to update.</param>
    /// <param name="Flip">Whether to negate the rotation.</param>
    /// <returns>The updated 3D object state</returns>
    public static Model.Object3dState RotationFlip(Model.Object3dState State, bool? Flip) =>
        RotationFlip(new Object3dRotationFlipOptions { State = State, Flip = Flip });

    /// <summary>
    /// Apply a rotation-flip operation to a sampled 3D object state.
    /// </summary>
    /// <param name="options">An `Object3d.rotationFlip` request: optionally negates a state's rotation.</param>
    /// <returns>The updated 3D object state</returns>
    public static Model.Object3dState RotationFlip(Object3dRotationFlipOptions options) => Api.RotationFlip(new Model.Object3dRotationFlipRequest(options.Flip, options.State));

    /// <summary>
    /// Sample a 3D object node's world transform, opacity and depth state at a time.
    /// </summary>
    /// <param name="Node">The node to sample.</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled 3D object state</returns>
    public static Model.Object3dState StateAt(Model.Node3d Node, double Time) =>
        StateAt(new Object3dStateOptions { Node = Node, Time = Time });

    /// <summary>
    /// Sample a 3D object node's world transform, opacity and depth state at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>The sampled 3D object state</returns>
    public static Model.Object3dState StateAt(Object3dStateOptions options) => Api.StateAt(new Model.Object3dStateRequest(options.Node, options.Time));
}
