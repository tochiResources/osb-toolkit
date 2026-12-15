#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract OsbClient `Image` base client.
/// </summary>
public abstract class Image : IDisposable
{
    private readonly ImageAPI api;

    /// <summary>
    /// Creates a new abstract `Image` base client.
    /// </summary>
    protected Image(ImageAPI api)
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
    /// Read an image's dimensions and format metadata from a file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The image's metadata</returns>
    public Model.ImageInfo Info(string Path) =>
        this.Info(new PathOptions { Path = Path });

    /// <summary>
    /// Read an image's dimensions and format metadata from a file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The image's metadata</returns>
    public Model.ImageInfo Info(PathOptions options) => api.Info(new Model.PathRequest(options.Path));

    /// <summary>
    /// Apply image filters, transforms and effects and write the result to an output path.
    /// </summary>
    /// <param name="Options">The processing options.</param>
    /// <param name="Output">The output file path (its extension selects the format).</param>
    /// <param name="Path">The input file path.</param>
    /// <returns>The processed image's metadata</returns>
    public Model.ImageInfo Process(Model.ImageOptions Options, string Output, string Path) =>
        this.Process(new ImageProcessOptions { Options = Options, Output = Output, Path = Path });

    /// <summary>
    /// Apply image filters, transforms and effects and write the result to an output path.
    /// </summary>
    /// <param name="options">An image processing request: read `path`, apply `options`, write `output`.</param>
    /// <returns>The processed image's metadata</returns>
    public Model.ImageInfo Process(ImageProcessOptions options) => api.Process(new Model.ImageProcessRequest(options.Options, options.Output, options.Path));
}
