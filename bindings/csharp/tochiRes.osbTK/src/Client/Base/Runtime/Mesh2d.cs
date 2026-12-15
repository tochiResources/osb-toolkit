#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Mesh2d` base client.
/// </summary>
public abstract class Mesh2d : IDisposable
{
    private readonly Mesh2dAPI api;

    /// <summary>
    /// Creates a new abstract `Mesh2d` base client.
    /// </summary>
    protected Mesh2d(Mesh2dAPI api)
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
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <returns>A new 2D mesh node</returns>
    public Model.Node2dInput Create() =>
        this.Create(new Mesh2dCreateOptions {  });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 2D mesh node</returns>
    public Model.Node2dInput Create(List<double> BitmapSize) =>
        this.Create(new Mesh2dCreateOptions { BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 2D mesh node</returns>
    public Model.Node2dInput Create(List<double> BitmapSize, string Name) =>
        this.Create(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Origin">The texture anchor origin.</param>
    /// <returns>A new 2D mesh node</returns>
    public Model.Node2dInput Create(List<double> BitmapSize, string Name, Model.OsbOrigin? Origin) =>
        this.Create(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name, Origin = Origin });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Name">A label for debugging.</param>
    /// <param name="Origin">The texture anchor origin.</param>
    /// <param name="TexturePath">The default texture path.</param>
    /// <returns>A new 2D mesh node</returns>
    public Model.Node2dInput Create(List<double> BitmapSize, string Name, Model.OsbOrigin? Origin, string TexturePath) =>
        this.Create(new Mesh2dCreateOptions { BitmapSize = BitmapSize, Name = Name, Origin = Origin, TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 2D mesh node with optional texture, origin and bitmap size.</param>
    /// <returns>A new 2D mesh node</returns>
    public Model.Node2dInput Create(Mesh2dCreateOptions options) => api.Create(new Model.Mesh2dCreateRequest(options.BitmapSize, options.Name, options.Origin, options.TexturePath));
}
