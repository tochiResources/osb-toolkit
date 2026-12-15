#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract OsbClient `Orientation` base client.
/// </summary>
public abstract class Orientation : IDisposable
{
    private readonly OrientationAPI api;

    /// <summary>
    /// Creates a new abstract `Orientation` base client.
    /// </summary>
    protected Orientation(OrientationAPI api)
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
