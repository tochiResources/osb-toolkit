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
    /// <param name="paths">The frame image paths.</param>
    /// <param name="output">The atlas output path.</param>
    /// <param name="maxWidth">The maximum atlas width in pixels.</param>
    /// <returns>The packed atlas</returns>
    public static Model.AtlasResult PackAtlas(List<string> paths, string output, int maxWidth) =>
        PackAtlas(new AtlasOptions { Paths = paths, Output = output, MaxWidth = maxWidth });

    /// <summary>
    /// Pack frame images into a sprite atlas and return its frames and output metadata.
    /// </summary>
    /// <param name="paths">The frame image paths.</param>
    /// <param name="output">The atlas output path.</param>
    /// <param name="maxWidth">The maximum atlas width in pixels.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The packed atlas</returns>
    public static Model.AtlasResult PackAtlas(List<string> paths, string output, int maxWidth, AtlasOptions options)
    {
        options.Paths = paths;
        options.Output = output;
        options.MaxWidth = maxWidth;
        return PackAtlas(options);
    }

    /// <summary>
    /// Pack frame images into a sprite atlas and return its frames and output metadata.
    /// </summary>
    /// <param name="options">A sprite-atlas packing request.</param>
    /// <returns>The packed atlas</returns>
    public static Model.AtlasResult PackAtlas(AtlasOptions options) => Api.PackAtlas(new Model.AtlasRequest(maxWidth: options.MaxWidth, output: options.Output, padding: options.Padding, paths: options.Paths));

    /// <summary>
    /// Render vector shapes into an image and return its dimensions and metadata.
    /// </summary>
    /// <param name="width">The canvas width in pixels.</param>
    /// <param name="height">The canvas height in pixels.</param>
    /// <param name="shapes">The shapes to draw, in order.</param>
    /// <param name="output">The output file path (its extension selects the format).</param>
    /// <returns>The rendered image's metadata</returns>
    public static Model.ImageInfo RenderShapes(int width, int height, List<Model.Shape> shapes, string output) =>
        RenderShapes(new RenderShapesOptions { Width = width, Height = height, Shapes = shapes, Output = output });

    /// <summary>
    /// Render vector shapes into an image and return its dimensions and metadata.
    /// </summary>
    /// <param name="width">The canvas width in pixels.</param>
    /// <param name="height">The canvas height in pixels.</param>
    /// <param name="shapes">The shapes to draw, in order.</param>
    /// <param name="output">The output file path (its extension selects the format).</param>
    /// <param name="background">The background colour (default transparent).</param>
    /// <returns>The rendered image's metadata</returns>
    public static Model.ImageInfo RenderShapes(int width, int height, List<Model.Shape> shapes, string output, Model.RgbaColor background) =>
        RenderShapes(new RenderShapesOptions { Width = width, Height = height, Shapes = shapes, Output = output, Background = background });

    /// <summary>
    /// Render vector shapes into an image and return its dimensions and metadata.
    /// </summary>
    /// <param name="width">The canvas width in pixels.</param>
    /// <param name="height">The canvas height in pixels.</param>
    /// <param name="shapes">The shapes to draw, in order.</param>
    /// <param name="output">The output file path (its extension selects the format).</param>
    /// <param name="background">The background colour (default transparent).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The rendered image's metadata</returns>
    public static Model.ImageInfo RenderShapes(int width, int height, List<Model.Shape> shapes, string output, Model.RgbaColor background, RenderShapesOptions options)
    {
        options.Width = width;
        options.Height = height;
        options.Shapes = shapes;
        options.Output = output;
        options.Background = background;
        return RenderShapes(options);
    }

    /// <summary>
    /// Render vector shapes into an image and return its dimensions and metadata.
    /// </summary>
    /// <param name="options">A shape-rendering request: a canvas, a background and a shape list.</param>
    /// <returns>The rendered image's metadata</returns>
    public static Model.ImageInfo RenderShapes(RenderShapesOptions options) => Api.RenderShapes(new Model.RenderShapesRequest(background: options.Background, height: options.Height, output: options.Output, shapes: options.Shapes, supersample: options.Supersample, width: options.Width));
}
