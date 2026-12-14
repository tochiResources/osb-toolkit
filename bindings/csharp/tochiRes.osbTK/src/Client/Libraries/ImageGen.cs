#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The clean `ImageGen` client.
/// </summary>
public sealed class ImageGen
{
    private readonly ImageGenAPI api;

    public ImageGen(ImageGenAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is ImageGen;

    /// <summary>
    /// A sprite-atlas packing request.
    /// </summary>
    /// <param name="MaxWidth">The maximum atlas width in pixels.</param>
    /// <param name="Output">The atlas output path.</param>
    /// <param name="Paths">The frame image paths.</param>
    /// <returns>The packed atlas</returns>
    public Model.AtlasResult PackAtlas(int MaxWidth, string Output, List<string> Paths) =>
        this.PackAtlas(new AtlasOptions { MaxWidth = MaxWidth, Output = Output, Paths = Paths });

    /// <summary>
    /// A sprite-atlas packing request.
    /// </summary>
    /// <param name="MaxWidth">The maximum atlas width in pixels.</param>
    /// <param name="Output">The atlas output path.</param>
    /// <param name="Paths">The frame image paths.</param>
    /// <param name="Padding">The padding between frames in pixels (default `0`).</param>
    /// <returns>The packed atlas</returns>
    public Model.AtlasResult PackAtlas(int MaxWidth, string Output, List<string> Paths, int? Padding) =>
        this.PackAtlas(new AtlasOptions { MaxWidth = MaxWidth, Output = Output, Paths = Paths, Padding = Padding });

    /// <summary>
    /// A sprite-atlas packing request.
    /// </summary>
    /// <param name="options">A sprite-atlas packing request.</param>
    /// <returns>The packed atlas</returns>
    public Model.AtlasResult PackAtlas(AtlasOptions options) => api.PackAtlas(new Model.AtlasRequest(options.MaxWidth, options.Output, options.Padding, options.Paths));

    /// <summary>
    /// A shape-rendering request: a canvas, a background and a shape list.
    /// </summary>
    /// <param name="Width">The canvas width in pixels.</param>
    /// <param name="Height">The canvas height in pixels.</param>
    /// <param name="Shapes">The shapes to draw, in order.</param>
    /// <param name="Output">The output file path (its extension selects the format).</param>
    /// <returns>The rendered image's metadata</returns>
    public Model.ImageInfo RenderShapes(int Width, int Height, List<Model.Shape> Shapes, string Output) =>
        this.RenderShapes(new RenderShapesOptions { Width = Width, Height = Height, Shapes = Shapes, Output = Output });

    /// <summary>
    /// A shape-rendering request: a canvas, a background and a shape list.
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
    /// A shape-rendering request: a canvas, a background and a shape list.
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
    /// A shape-rendering request: a canvas, a background and a shape list.
    /// </summary>
    /// <param name="options">A shape-rendering request: a canvas, a background and a shape list.</param>
    /// <returns>The rendered image's metadata</returns>
    public Model.ImageInfo RenderShapes(RenderShapesOptions options) => api.RenderShapes(new Model.RenderShapesRequest(options.Background, options.Height, options.Output, options.Shapes, options.Supersample, options.Width));
}
