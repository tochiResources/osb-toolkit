#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Orientation` client.
/// </summary>
public sealed class Orientation
{
    private readonly OrientationAPI api;

    /// <summary>
    /// Creates a new `Orientation` client.
    /// </summary>
    public Orientation(OrientationAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Orientation` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Orientation;

    /// <summary>
    /// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
    /// </summary>
    /// <param name="Context">The projected sprite context.</param>
    /// <param name="Orientation">The orientation algorithm.</param>
    /// <returns>The resolved screen rotation and scale</returns>
    public Model.ResolvedSpriteOutput Resolve(Model.ProjectionContextInput Context, Model.SpriteOrientationInput Orientation) =>
        this.Resolve(new OrientationResolveOptions { Context = Context, Orientation = Orientation });

    /// <summary>
    /// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
    /// </summary>
    /// <param name="options">Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.</param>
    /// <returns>The resolved screen rotation and scale</returns>
    public Model.ResolvedSpriteOutput Resolve(OrientationResolveOptions options) => api.Resolve(new Model.OrientationResolveRequest(options.Context, options.Orientation));
}
