#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Subdivision` base client.
/// </summary>
public abstract class Subdivision
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Subdivision` API client bound to the stateless native bridge.</summary>
    protected static SubdivisionAPI Api =>
        new SubdivisionAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
    /// </summary>
    /// <param name="Anchor">The sprite anchor in local `0..1` space.</param>
    /// <param name="BitmapSize">The source bitmap size.</param>
    /// <param name="Context">The projected sprite context.</param>
    /// <param name="Projection">The subdivision strategy.</param>
    /// <returns>The subdivision cells</returns>
    public static Model.SubdivisionResult Sprite(List<double> Anchor, Model.Vector2 BitmapSize, Model.ProjectionContext Context, Model.SpriteProjection Projection) =>
        Sprite(new SubdivisionOptions { Anchor = Anchor, BitmapSize = BitmapSize, Context = Context, Projection = Projection });

    /// <summary>
    /// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
    /// </summary>
    /// <param name="options">Subdivide a sprite into cells across a grid for rendering or spatial indexing.</param>
    /// <returns>The subdivision cells</returns>
    public static Model.SubdivisionResult Sprite(SubdivisionOptions options) => Api.Sprite(new Model.SubdivisionRequest(options.Anchor, options.BitmapSize, options.Context, options.Projection));
}
