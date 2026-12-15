#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Sprite2d` client.
/// </summary>
public sealed class Sprite2d
{
    private readonly Sprite2dAPI api;

    /// <summary>
    /// Creates a new `Sprite2d` client.
    /// </summary>
    public Sprite2d(Sprite2dAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Sprite2d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Sprite2d;

    /// <summary>
    /// Create a 2D sprite node with a texture path, origin and optional position.
    /// </summary>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="TexturePath">The texture path (relative to the mapset).</param>
    /// <returns>A new 2D sprite node</returns>
    public Model.Node2dInput Create(Model.OsbOrigin Origin, string TexturePath) =>
        this.Create(new Scene2dCreateSpriteOptions { Origin = Origin, TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D sprite node with a texture path, origin and optional position.
    /// </summary>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="TexturePath">The texture path (relative to the mapset).</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <returns>A new 2D sprite node</returns>
    public Model.Node2dInput Create(Model.OsbOrigin Origin, string TexturePath, bool? Additive) =>
        this.Create(new Scene2dCreateSpriteOptions { Origin = Origin, TexturePath = TexturePath, Additive = Additive });

    /// <summary>
    /// Create a 2D sprite node with a texture path, origin and optional position.
    /// </summary>
    /// <param name="options">A `Scene2d.createSprite` request: a sprite leaf.</param>
    /// <returns>A new 2D sprite node</returns>
    public Model.Node2dInput Create(Scene2dCreateSpriteOptions options) => api.Create(new Model.Scene2dCreateSpriteRequest(options.Additive, options.Origin, options.TexturePath));
}
