#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ImageGen` base client.
/// </summary>
public abstract class ImageGen
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ImageGen` API client bound to the stateless native bridge.</summary>
    protected static ImageGenAPI Api =>
        new ImageGenAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Pack frame images into a sprite atlas and return its frames and output metadata.
    /// </summary>
    /// <param name="MaxWidth">The maximum atlas width in pixels.</param>
    /// <param name="Output">The atlas output path.</param>
    /// <param name="Paths">The frame image paths.</param>
    /// <returns>The packed atlas</returns>
    public static Model.AtlasResult PackAtlas(int MaxWidth, string Output, List<string> Paths) =>
        PackAtlas(new AtlasOptions { MaxWidth = MaxWidth, Output = Output, Paths = Paths });

    /// <summary>
    /// Pack frame images into a sprite atlas and return its frames and output metadata.
    /// </summary>
    /// <param name="MaxWidth">The maximum atlas width in pixels.</param>
    /// <param name="Output">The atlas output path.</param>
    /// <param name="Paths">The frame image paths.</param>
    /// <param name="Padding">The padding between frames in pixels (default `0`).</param>
    /// <returns>The packed atlas</returns>
    public static Model.AtlasResult PackAtlas(int MaxWidth, string Output, List<string> Paths, int? Padding) =>
        PackAtlas(new AtlasOptions { MaxWidth = MaxWidth, Output = Output, Paths = Paths, Padding = Padding });

    /// <summary>
    /// Pack frame images into a sprite atlas and return its frames and output metadata.
    /// </summary>
    /// <param name="options">A sprite-atlas packing request.</param>
    /// <returns>The packed atlas</returns>
    public static Model.AtlasResult PackAtlas(AtlasOptions options) => Api.PackAtlas(new Model.AtlasRequest(options.MaxWidth, options.Output, options.Padding, options.Paths));

    /// <summary>
    /// Render vector shapes into an image and return its dimensions and metadata.
    /// </summary>
    /// <param name="Width">The canvas width in pixels.</param>
    /// <param name="Height">The canvas height in pixels.</param>
    /// <param name="Shapes">The shapes to draw, in order.</param>
    /// <param name="Output">The output file path (its extension selects the format).</param>
    /// <returns>The rendered image's metadata</returns>
    public static Model.ImageInfo RenderShapes(int Width, int Height, List<Model.Shape> Shapes, string Output) =>
        RenderShapes(new RenderShapesOptions { Width = Width, Height = Height, Shapes = Shapes, Output = Output });

    /// <summary>
    /// Render vector shapes into an image and return its dimensions and metadata.
    /// </summary>
    /// <param name="Width">The canvas width in pixels.</param>
    /// <param name="Height">The canvas height in pixels.</param>
    /// <param name="Shapes">The shapes to draw, in order.</param>
    /// <param name="Output">The output file path (its extension selects the format).</param>
    /// <param name="Background">The background colour (default transparent).</param>
    /// <returns>The rendered image's metadata</returns>
    public static Model.ImageInfo RenderShapes(int Width, int Height, List<Model.Shape> Shapes, string Output, Model.RgbaColor Background) =>
        RenderShapes(new RenderShapesOptions { Width = Width, Height = Height, Shapes = Shapes, Output = Output, Background = Background });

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
    public static Model.ImageInfo RenderShapes(int Width, int Height, List<Model.Shape> Shapes, string Output, Model.RgbaColor Background, int? Supersample) =>
        RenderShapes(new RenderShapesOptions { Width = Width, Height = Height, Shapes = Shapes, Output = Output, Background = Background, Supersample = Supersample });

    /// <summary>
    /// Render vector shapes into an image and return its dimensions and metadata.
    /// </summary>
    /// <param name="options">A shape-rendering request: a canvas, a background and a shape list.</param>
    /// <returns>The rendered image's metadata</returns>
    public static Model.ImageInfo RenderShapes(RenderShapesOptions options) => Api.RenderShapes(new Model.RenderShapesRequest(options.Background, options.Height, options.Output, options.Shapes, options.Supersample, options.Width));
}
