#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract OsbClient `Procedural` base client.
/// </summary>
public abstract class Procedural : IDisposable
{
    private readonly ProceduralAPI api;

    /// <summary>
    /// Creates a new abstract `Procedural` base client.
    /// </summary>
    protected Procedural(ProceduralAPI api)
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
    /// Generate procedural sprite resources and return the manifest of written files.
    /// </summary>
    /// <param name="Anchor">The sprite anchor in local `0..1` space.</param>
    /// <param name="BitmapSize">The source bitmap size.</param>
    /// <param name="Context">The projected sprite context.</param>
    /// <param name="OutDir">The output directory.</param>
    /// <param name="Projection">The subdivision strategy.</param>
    /// <param name="SourcePath">The source sprite path.</param>
    /// <returns>The generated sprite manifest</returns>
    public Model.SpriteManifestResult Generate(List<double> Anchor, Model.Vector2 BitmapSize, Model.ProjectionContextInput Context, string OutDir, Model.SpriteProjectionInput Projection, string SourcePath) =>
        this.Generate(new SpriteGenerateOptions { Anchor = Anchor, BitmapSize = BitmapSize, Context = Context, OutDir = OutDir, Projection = Projection, SourcePath = SourcePath });

    /// <summary>
    /// Generate procedural sprite resources and return the manifest of written files.
    /// </summary>
    /// <param name="options">Generate procedural sprite resources and return the manifest of written files.</param>
    /// <returns>The generated sprite manifest</returns>
    public Model.SpriteManifestResult Generate(SpriteGenerateOptions options) => api.Generate(new Model.SpriteGenerateRequest(options.Anchor, options.BitmapSize, options.Context, options.OutDir, options.Projection, options.SourcePath));
}
