#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Line2d` base client.
/// </summary>
public abstract class Line2d : IDisposable
{
    private readonly Line2dAPI api;

    /// <summary>
    /// Creates a new abstract `Line2d` base client.
    /// </summary>
    protected Line2d(Line2dAPI api)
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
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <returns>A new 2D line node</returns>
    public Model.Node2dInput Create(string TexturePath) =>
        this.Create(new Line2dCreateOptions { TexturePath = TexturePath });

    /// <summary>
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <returns>A new 2D line node</returns>
    public Model.Node2dInput Create(string TexturePath, List<double> BitmapSize) =>
        this.Create(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize });

    /// <summary>
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="TexturePath">The line texture path.</param>
    /// <param name="BitmapSize">The texture size used for scale conversion.</param>
    /// <param name="Origin">The line anchor origin.</param>
    /// <returns>A new 2D line node</returns>
    public Model.Node2dInput Create(string TexturePath, List<double> BitmapSize, Model.OsbOrigin? Origin) =>
        this.Create(new Line2dCreateOptions { TexturePath = TexturePath, BitmapSize = BitmapSize, Origin = Origin });

    /// <summary>
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 2D line node referencing a line texture with optional origin and bitmap size.</param>
    /// <returns>A new 2D line node</returns>
    public Model.Node2dInput Create(Line2dCreateOptions options) => api.Create(new Model.Line2dCreateRequest(options.BitmapSize, options.Origin, options.TexturePath));
}
