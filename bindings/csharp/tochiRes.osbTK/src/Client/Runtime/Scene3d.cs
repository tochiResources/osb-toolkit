#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Scene3d` client.
/// </summary>
public sealed class Scene3d
{
    private readonly Scene3dAPI api;

    public Scene3d(Scene3dAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Scene3d;

    /// <summary>
    /// A `Scene3d.addChild` request: append a node to a scene's root list.
    /// </summary>
    /// <param name="Child">The node to append.</param>
    /// <param name="Scene">The scene to update.</param>
    /// <returns>The updated scene</returns>
    public Scene3dInput AddChild(Node3dInput Child, Scene3dInput Scene) =>
        AddChild(new Scene3dAddChildOptions { Child = Child, Scene = Scene });

    /// <summary>
    /// A `Scene3d.addChild` request: append a node to a scene's root list.
    /// </summary>
    /// <param name="options">A `Scene3d.addChild` request: append a node to a scene's root list.</param>
    /// <returns>The updated scene</returns>
    public Scene3dInput AddChild(Scene3dAddChildOptions options) => api.AddChild(new Scene3dAddChildRequest(options.Child, options.Scene));

    /// <summary>
    /// Calls the Scene3d.createNode bridge operation.
    /// </summary>
    /// <returns>A new 3D node</returns>
    public Node3dInput CreateNode() => api.CreateNode();

    /// <summary>
    /// A `Scene3d.createSprite` request: a sprite node.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <returns>A new 3D sprite node</returns>
    public Node3dInput CreateSprite(string TexturePath) =>
        CreateSprite(new Scene3dCreateSpriteOptions { TexturePath = TexturePath });

    /// <summary>
    /// A `Scene3d.createSprite` request: a sprite node.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <returns>A new 3D sprite node</returns>
    public Node3dInput CreateSprite(string TexturePath, bool? Additive) =>
        CreateSprite(new Scene3dCreateSpriteOptions { TexturePath = TexturePath, Additive = Additive });

    /// <summary>
    /// A `Scene3d.createSprite` request: a sprite node.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <returns>A new 3D sprite node</returns>
    public Node3dInput CreateSprite(string TexturePath, bool? Additive, int? Origin) =>
        CreateSprite(new Scene3dCreateSpriteOptions { TexturePath = TexturePath, Additive = Additive, Origin = Origin });

    /// <summary>
    /// A `Scene3d.createSprite` request: a sprite node.
    /// </summary>
    /// <param name="options">A `Scene3d.createSprite` request: a sprite node.</param>
    /// <returns>A new 3D sprite node</returns>
    public Node3dInput CreateSprite(Scene3dCreateSpriteOptions options) => api.CreateSprite(new Scene3dCreateSpriteRequest(options.Additive, options.Origin, options.TexturePath));

    /// <summary>
    /// A `Scene3d.generate` request: a plain 3D scene.
    /// </summary>
    /// <param name="Input">The 3D scene.</param>
    /// <returns>Baked command spans</returns>
    public BakedStoryboard Generate(Scene3dInput Input) =>
        Generate(new Scene3dGenerateOptions { Input = Input });

    /// <summary>
    /// A `Scene3d.generate` request: a plain 3D scene.
    /// </summary>
    /// <param name="options">A `Scene3d.generate` request: a plain 3D scene.</param>
    /// <returns>Baked command spans</returns>
    public BakedStoryboard Generate(Scene3dGenerateOptions options) => api.Generate(new Scene3dGenerateRequest(options.Input));

    /// <summary>
    /// A `Scene3d.timeRange` request: read a scene's keyframed span.
    /// </summary>
    /// <param name="Scene">The scene to inspect.</param>
    /// <returns>The scene's keyframed span</returns>
    public Scene3dTimeRangeResult TimeRange(Scene3dInput Scene) =>
        TimeRange(new Scene3dTimeRangeOptions { Scene = Scene });

    /// <summary>
    /// A `Scene3d.timeRange` request: read a scene's keyframed span.
    /// </summary>
    /// <param name="options">A `Scene3d.timeRange` request: read a scene's keyframed span.</param>
    /// <returns>The scene's keyframed span</returns>
    public Scene3dTimeRangeResult TimeRange(Scene3dTimeRangeOptions options) => api.TimeRange(new Scene3dTimeRangeRequest(options.Scene));
}
