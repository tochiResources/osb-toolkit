#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Sprite3d` client.
/// </summary>
public sealed class Sprite3d
{
    private readonly Sprite3dAPI api;

    public Sprite3d(Sprite3dAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Sprite3d;

    /// <summary>
    /// A `Sprite3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <returns>A new 3D sprite node</returns>
    public Model.Node3dInput Create(string TexturePath) =>
        this.Create(new Sprite3dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// A `Sprite3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <returns>A new 3D sprite node</returns>
    public Model.Node3dInput Create(string TexturePath, bool? Additive) =>
        this.Create(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive });

    /// <summary>
    /// A `Sprite3d.create` request.
    /// </summary>
    /// <param name="TexturePath">The sprite texture path.</param>
    /// <param name="Additive">Whether the sprite composites additively.</param>
    /// <param name="Origin">The sprite anchor origin id (`0..8`).</param>
    /// <returns>A new 3D sprite node</returns>
    public Model.Node3dInput Create(string TexturePath, bool? Additive, int? Origin) =>
        this.Create(new Sprite3dCreateOptions { TexturePath = TexturePath, Additive = Additive, Origin = Origin });

    /// <summary>
    /// A `Sprite3d.create` request.
    /// </summary>
    /// <param name="options">A `Sprite3d.create` request.</param>
    /// <returns>A new 3D sprite node</returns>
    public Model.Node3dInput Create(Sprite3dCreateOptions options) => api.Create(new Model.Sprite3dCreateRequest(options.Additive, options.Origin, options.TexturePath));
}
