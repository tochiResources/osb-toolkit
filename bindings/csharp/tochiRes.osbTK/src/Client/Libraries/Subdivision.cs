#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Subdivision` client.
/// </summary>
public sealed class Subdivision
{
    private readonly SubdivisionAPI api;

    /// <summary>
    /// Creates a new `Subdivision` client.
    /// </summary>
    public Subdivision(SubdivisionAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Subdivision` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Subdivision;

    /// <summary>
    /// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
    /// </summary>
    /// <param name="Anchor">The sprite anchor in local `0..1` space.</param>
    /// <param name="BitmapSize">The source bitmap size.</param>
    /// <param name="Context">The projected sprite context.</param>
    /// <param name="Projection">The subdivision strategy.</param>
    /// <returns>The subdivision cells</returns>
    public Model.SubdivisionResult Sprite(List<double> Anchor, Model.Vector2 BitmapSize, Model.ProjectionContextInput Context, Model.SpriteProjectionInput Projection) =>
        this.Sprite(new SubdivisionOptions { Anchor = Anchor, BitmapSize = BitmapSize, Context = Context, Projection = Projection });

    /// <summary>
    /// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
    /// </summary>
    /// <param name="options">Subdivide a sprite into cells across a grid for rendering or spatial indexing.</param>
    /// <returns>The subdivision cells</returns>
    public Model.SubdivisionResult Sprite(SubdivisionOptions options) => api.Sprite(new Model.SubdivisionRequest(options.Anchor, options.BitmapSize, options.Context, options.Projection));
}
