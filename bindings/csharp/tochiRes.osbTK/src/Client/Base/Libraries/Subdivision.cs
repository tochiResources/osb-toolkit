#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract OsbClient `Subdivision` base client.
/// </summary>
public abstract class Subdivision : IDisposable
{
    private readonly SubdivisionAPI api;

    /// <summary>
    /// Creates a new abstract `Subdivision` base client.
    /// </summary>
    protected Subdivision(SubdivisionAPI api)
    {
        this.api = api;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; private set; }

    /// <summary>
    /// Whether <see cref="Dispose"/> has released this client's native bridge.
    /// </summary>
    public bool IsDisposed { get; private set; }

    /// <summary>
    /// Registers the bridge session owned by this client.
    /// </summary>
    protected void InitializeClient(Configuration configuration, IDisposable lifetime)
    {
        ClientConfiguration = configuration;
        _clientLifetime = lifetime;
    }

    /// <summary>
    /// Releases the client's native bridge.
    /// </summary>
    public void Dispose()
    {
        if (IsDisposed)
        {
            return;
        }
        IsDisposed = true;
        _clientLifetime?.Dispose();
        _clientLifetime = null!;
        GC.SuppressFinalize(this);
    }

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
