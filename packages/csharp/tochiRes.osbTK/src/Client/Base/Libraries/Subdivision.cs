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
    /// <param name="context">The projected sprite context.</param>
    /// <param name="anchor">The sprite anchor in local `0..1` space.</param>
    /// <param name="projection">The subdivision strategy.</param>
    /// <param name="bitmapSize">The source bitmap size.</param>
    /// <returns>The subdivision cells</returns>
    public static Model.SubdivisionResult Sprite(Model.ProjectionContext context, List<double> anchor, Model.SpriteProjection projection, Model.Vector2 bitmapSize) =>
        Sprite(new SubdivisionOptions { Context = context, Anchor = anchor, Projection = projection, BitmapSize = bitmapSize });

    /// <summary>
    /// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
    /// </summary>
    /// <param name="options">Subdivide a sprite into cells across a grid for rendering or spatial indexing.</param>
    /// <returns>The subdivision cells</returns>
    public static Model.SubdivisionResult Sprite(SubdivisionOptions options) => Api.Sprite(new Model.SubdivisionRequest(anchor: options.Anchor, bitmapSize: options.BitmapSize, context: options.Context, projection: options.Projection));
}
