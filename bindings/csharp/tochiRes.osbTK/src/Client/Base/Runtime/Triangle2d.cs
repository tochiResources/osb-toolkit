#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Triangle2d` base client.
/// </summary>
public abstract class Triangle2d : IDisposable
{
    private readonly Triangle2dAPI api;

    /// <summary>
    /// Creates a new abstract `Triangle2d` base client.
    /// </summary>
    protected Triangle2d(Triangle2dAPI api)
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
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <returns>A new 2D triangle node</returns>
    public Model.Node2dInput Create(string TexturePath) =>
        this.Create(new Triangle2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 2D triangle node</returns>
    public Model.Node2dInput Create(string TexturePath, List<double> BitmapSize) =>
        this.Create(new Triangle2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The triangle texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The triangle anchor origin.</param>
    /// <returns>A new 2D triangle node</returns>
    public Model.Node2dInput Create(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin) =>
        this.Create(new Triangle2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 2D triangle node with optional texture, origin and bitmap size.</param>
    /// <returns>A new 2D triangle node</returns>
    public Model.Node2dInput Create(Triangle2dCreateOptions options) => api.Create(new Model.Triangle2dCreateRequest(options.BitmapSize, options.Origin, options.TexturePath));
}
