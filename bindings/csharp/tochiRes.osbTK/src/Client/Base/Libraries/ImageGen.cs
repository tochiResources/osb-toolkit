#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract OsbClient `ImageGen` base client.
/// </summary>
public abstract class ImageGen : IDisposable
{
    private readonly ImageGenAPI api;

    /// <summary>
    /// Creates a new abstract `ImageGen` base client.
    /// </summary>
    protected ImageGen(ImageGenAPI api)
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
    /// Pack frame images into a sprite atlas and return its frames and output metadata.
    /// </summary>
    /// <param name="MaxWidth">The maximum atlas width in pixels.</param>
    /// <param name="Output">The atlas output path.</param>
    /// <param name="Paths">The frame image paths.</param>
    /// <returns>The packed atlas</returns>
    public Model.AtlasResult PackAtlas(int MaxWidth, string Output, List<string> Paths) =>
        this.PackAtlas(new AtlasOptions { MaxWidth = MaxWidth, Output = Output, Paths = Paths });

    /// <summary>
    /// Pack frame images into a sprite atlas and return its frames and output metadata.
    /// </summary>
    /// <param name="MaxWidth">The maximum atlas width in pixels.</param>
    /// <param name="Output">The atlas output path.</param>
    /// <param name="Paths">The frame image paths.</param>
    /// <param name="Padding">The padding between frames in pixels (default `0`).</param>
    /// <returns>The packed atlas</returns>
    public Model.AtlasResult PackAtlas(int MaxWidth, string Output, List<string> Paths, int? Padding) =>
        this.PackAtlas(new AtlasOptions { MaxWidth = MaxWidth, Output = Output, Paths = Paths, Padding = Padding });

    /// <summary>
    /// Pack frame images into a sprite atlas and return its frames and output metadata.
    /// </summary>
    /// <param name="options">A sprite-atlas packing request.</param>
    /// <returns>The packed atlas</returns>
    public Model.AtlasResult PackAtlas(AtlasOptions options) => api.PackAtlas(new Model.AtlasRequest(options.MaxWidth, options.Output, options.Padding, options.Paths));

    /// <summary>
    /// Render vector shapes into an image and return its dimensions and metadata.
    /// </summary>
    /// <param name="Width">The canvas width in pixels.</param>
    /// <param name="Height">The canvas height in pixels.</param>
    /// <param name="Shapes">The shapes to draw, in order.</param>
    /// <param name="Output">The output file path (its extension selects the format).</param>
    /// <returns>The rendered image's metadata</returns>
    public Model.ImageInfo RenderShapes(int Width, int Height, List<Model.Shape> Shapes, string Output) =>
        this.RenderShapes(new RenderShapesOptions { Width = Width, Height = Height, Shapes = Shapes, Output = Output });

    /// <summary>
    /// Render vector shapes into an image and return its dimensions and metadata.
    /// </summary>
    /// <param name="Width">The canvas width in pixels.</param>
    /// <param name="Height">The canvas height in pixels.</param>
    /// <param name="Shapes">The shapes to draw, in order.</param>
    /// <param name="Output">The output file path (its extension selects the format).</param>
    /// <param name="Background">The background colour (default transparent).</param>
    /// <returns>The rendered image's metadata</returns>
    public Model.ImageInfo RenderShapes(int Width, int Height, List<Model.Shape> Shapes, string Output, Model.RgbaColor Background) =>
        this.RenderShapes(new RenderShapesOptions { Width = Width, Height = Height, Shapes = Shapes, Output = Output, Background = Background });

    /// <summary>
    /// Render vector shapes into an image and return its dimensions and metadata.
    /// </summary>
    /// <param name="Width">The canvas width in pixels.</param>
    /// <param name="Height">The canvas height in pixels.</param>
    /// <param name="Shapes">The shapes to draw, in order.</param>
    /// <param name="Output">The output file path (its extension selects the format).</param>
    /// <param name="Background">The background colour (default transparent).</param>
    /// <param name="Supersample">Render at `n`x and downsample for anti-aliasing (default `1`).</param>
    /// <returns>The rendered image's metadata</returns>
    public Model.ImageInfo RenderShapes(int Width, int Height, List<Model.Shape> Shapes, string Output, Model.RgbaColor Background, int? Supersample) =>
        this.RenderShapes(new RenderShapesOptions { Width = Width, Height = Height, Shapes = Shapes, Output = Output, Background = Background, Supersample = Supersample });

    /// <summary>
    /// Render vector shapes into an image and return its dimensions and metadata.
    /// </summary>
    /// <param name="options">A shape-rendering request: a canvas, a background and a shape list.</param>
    /// <returns>The rendered image's metadata</returns>
    public Model.ImageInfo RenderShapes(RenderShapesOptions options) => api.RenderShapes(new Model.RenderShapesRequest(options.Background, options.Height, options.Output, options.Shapes, options.Supersample, options.Width));
}
