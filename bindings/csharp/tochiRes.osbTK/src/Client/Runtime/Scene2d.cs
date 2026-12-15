#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Scene2d` client.
/// </summary>
public sealed class Scene2d
{
    private readonly Scene2dAPI api;

    /// <summary>
    /// Creates a new `Scene2d` client.
    /// </summary>
    public Scene2d(Scene2dAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Scene2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Scene2d;

    /// <summary>
    /// The updated scene
    /// </summary>
    /// <param name="Child">The node to append.</param>
    /// <param name="Scene">The scene to update.</param>
    /// <returns>The updated scene</returns>
    public Model.Scene2dInput AddChild(Model.Node2dInput Child, Model.Scene2dInput Scene) =>
        this.AddChild(new Scene2dAddChildOptions { Child = Child, Scene = Scene });

    /// <summary>
    /// The updated scene
    /// </summary>
    /// <param name="options">A `Scene2d.addChild` request: append a node to a scene's root.</param>
    /// <returns>The updated scene</returns>
    public Model.Scene2dInput AddChild(Scene2dAddChildOptions options) => api.AddChild(new Model.Scene2dAddChildRequest(options.Child, options.Scene));

    /// <summary>
    /// A new 2D camera value
    /// </summary>
    /// <returns>A new 2D camera value</returns>
    public Model.Camera2dInput CreateCamera() => api.CreateCamera();

    /// <summary>
    /// A new group node
    /// </summary>
    /// <returns>A new group node</returns>
    public Model.Node2dInput CreateNode() =>
        this.CreateNode(new Scene2dCreateNodeOptions {  });

    /// <summary>
    /// A new group node
    /// </summary>
    /// <param name="Layer">The `layer` value.</param>
    /// <returns>A new group node</returns>
    public Model.Node2dInput CreateNode(Model.OsbLayer? Layer) =>
        this.CreateNode(new Scene2dCreateNodeOptions { Layer = Layer });

    /// <summary>
    /// A new group node
    /// </summary>
    /// <param name="Layer">The `layer` value.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new group node</returns>
    public Model.Node2dInput CreateNode(Model.OsbLayer? Layer, string Name) =>
        this.CreateNode(new Scene2dCreateNodeOptions { Layer = Layer, Name = Name });

    /// <summary>
    /// A new group node
    /// </summary>
    /// <param name="options">A `Scene2d.createNode` request: an empty group node.</param>
    /// <returns>A new group node</returns>
    public Model.Node2dInput CreateNode(Scene2dCreateNodeOptions options) => api.CreateNode(new Model.Scene2dCreateNodeRequest(options.Layer, options.Name));

    /// <summary>
    /// A new sprite node
    /// </summary>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="TexturePath">The texture path (relative to the mapset).</param>
    /// <returns>A new sprite node</returns>
    public Model.Node2dInput CreateSprite(Model.OsbOrigin Origin, string TexturePath) =>
        this.CreateSprite(new Scene2dCreateSpriteOptions { Origin = Origin, TexturePath = TexturePath });

    /// <summary>
    /// A new sprite node
    /// </summary>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="TexturePath">The texture path (relative to the mapset).</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <returns>A new sprite node</returns>
    public Model.Node2dInput CreateSprite(Model.OsbOrigin Origin, string TexturePath, bool? Additive) =>
        this.CreateSprite(new Scene2dCreateSpriteOptions { Origin = Origin, TexturePath = TexturePath, Additive = Additive });

    /// <summary>
    /// A new sprite node
    /// </summary>
    /// <param name="options">A `Scene2d.createSprite` request: a sprite leaf.</param>
    /// <returns>A new sprite node</returns>
    public Model.Node2dInput CreateSprite(Scene2dCreateSpriteOptions options) => api.CreateSprite(new Model.Scene2dCreateSpriteRequest(options.Additive, options.Origin, options.TexturePath));

    /// <summary>
    /// The baked 2D storyboard
    /// </summary>
    /// <param name="Input">The 2D scene.</param>
    /// <returns>The baked 2D storyboard</returns>
    public Model.Storyboard Generate(Model.Scene2dInput Input) =>
        this.Generate(new Scene2dGenerateOptions { Input = Input });

    /// <summary>
    /// The baked 2D storyboard
    /// </summary>
    /// <param name="options">A `Scene2d.generate` request: a plain 2D scene.</param>
    /// <returns>The baked 2D storyboard</returns>
    public Model.Storyboard Generate(Scene2dGenerateOptions options) => api.Generate(new Model.Scene2dGenerateRequest(options.Input));

    /// <summary>
    /// The scene's keyframed span
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <returns>The scene's keyframed span</returns>
    public Model.Scene2dTimeRangeResult TimeRange(Model.Scene2dInput Scene) =>
        this.TimeRange(new Scene2dTimeRangeOptions { Scene = Scene });

    /// <summary>
    /// The scene's keyframed span
    /// </summary>
    /// <param name="options">A `Scene2d.timeRange` request: read a scene's keyframed span.</param>
    /// <returns>The scene's keyframed span</returns>
    public Model.Scene2dTimeRangeResult TimeRange(Scene2dTimeRangeOptions options) => api.TimeRange(new Model.Scene2dTimeRangeRequest(options.Scene));
}
