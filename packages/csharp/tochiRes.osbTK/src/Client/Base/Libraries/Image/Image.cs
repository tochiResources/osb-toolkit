#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Image` base client.
/// </summary>
public abstract class Image
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Image` API client bound to the stateless native bridge.</summary>
    protected static ImageAPI Api =>
        new ImageAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Bevel an image's alpha edges and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="strength">The bevel strength in `0..=255`.</param>
    /// <param name="highlight">The highlight colour (lit from the top-left).</param>
    /// <param name="shadow">The shadow colour (away from the light).</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Bevel(string path, string output, int strength, Model.ImageColor highlight, Model.ImageColor shadow) =>
        Bevel(new ImageBevelOptions { Path = path, Output = output, Strength = strength, Highlight = highlight, Shadow = shadow });

    /// <summary>
    /// Bevel an image's alpha edges and write the result.
    /// </summary>
    /// <param name="options">A request to bevel an image's alpha edges.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Bevel(ImageBevelOptions options) => Api.Bevel(new Model.ImageBevelRequest(highlight: options.Highlight, output: options.Output, path: options.Path, shadow: options.Shadow, strength: options.Strength));

    /// <summary>
    /// Gaussian-blur an image by a sigma and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="amount">The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Blur(string path, string output, double amount) =>
        Blur(new ImageAdjustOptions { Path = path, Output = output, Amount = amount });

    /// <summary>
    /// Gaussian-blur an image by a sigma and write the result.
    /// </summary>
    /// <param name="options">A request to apply one scalar adjustment to an image.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Blur(ImageAdjustOptions options) => Api.Blur(new Model.ImageAdjustRequest(amount: options.Amount, output: options.Output, path: options.Path));

    /// <summary>
    /// Change an image's brightness (`-1..=1`) and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="amount">The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Brightness(string path, string output, double amount) =>
        Brightness(new ImageAdjustOptions { Path = path, Output = output, Amount = amount });

    /// <summary>
    /// Change an image's brightness (`-1..=1`) and write the result.
    /// </summary>
    /// <param name="options">A request to apply one scalar adjustment to an image.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Brightness(ImageAdjustOptions options) => Api.Brightness(new Model.ImageAdjustRequest(amount: options.Amount, output: options.Output, path: options.Path));

    /// <summary>
    /// Change an image's contrast (`-1..=1`) and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="amount">The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Contrast(string path, string output, double amount) =>
        Contrast(new ImageAdjustOptions { Path = path, Output = output, Amount = amount });

    /// <summary>
    /// Change an image's contrast (`-1..=1`) and write the result.
    /// </summary>
    /// <param name="options">A request to apply one scalar adjustment to an image.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Contrast(ImageAdjustOptions options) => Api.Contrast(new Model.ImageAdjustRequest(amount: options.Amount, output: options.Output, path: options.Path));

    /// <summary>
    /// Create a reusable bevel effect.
    /// </summary>
    /// <param name="strength">The bevel strength in `0..=255`.</param>
    /// <param name="highlight">The highlight colour (lit from the top-left).</param>
    /// <param name="shadow">The shadow colour (away from the light).</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImageBevel CreateBevel(int strength, Model.ImageColor highlight, Model.ImageColor shadow) =>
        CreateBevel(new ImageBevelCreateOptions { Strength = strength, Highlight = highlight, Shadow = shadow });

    /// <summary>
    /// Create a reusable bevel effect.
    /// </summary>
    /// <param name="options">A request to create a bevel effect.</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImageBevel CreateBevel(ImageBevelCreateOptions options) => Api.CreateBevel(new Model.ImageBevelCreateRequest(highlight: options.Highlight, shadow: options.Shadow, strength: options.Strength));

    /// <summary>
    /// Create an 8-bit RGBA image color.
    /// </summary>
    /// <param name="r">The red channel.</param>
    /// <param name="g">The green channel.</param>
    /// <param name="b">The blue channel.</param>
    /// <param name="a">The alpha channel.</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImageColor CreateColor(int r, int g, int b, int a) =>
        CreateColor(new ImageColorCreateOptions { R = r, G = g, B = b, A = a });

    /// <summary>
    /// Create an 8-bit RGBA image color.
    /// </summary>
    /// <param name="options">A request to create an 8-bit RGBA image color.</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImageColor CreateColor(ImageColorCreateOptions options) => Api.CreateColor(new Model.ImageColorCreateRequest(a: options.A, b: options.B, g: options.G, r: options.R));

    /// <summary>
    /// Create a reusable drop-shadow effect.
    /// </summary>
    /// <param name="offsetX">The horizontal offset in pixels.</param>
    /// <param name="offsetY">The vertical offset in pixels.</param>
    /// <param name="blur">The Gaussian blur radius.</param>
    /// <param name="color">The shadow colour.</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImageDropShadow CreateDropShadow(int offsetX, int offsetY, int blur, Model.ImageColor color) =>
        CreateDropShadow(new ImageDropShadowCreateOptions { OffsetX = offsetX, OffsetY = offsetY, Blur = blur, Color = color });

    /// <summary>
    /// Create a reusable drop-shadow effect.
    /// </summary>
    /// <param name="options">A request to create a drop-shadow effect.</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImageDropShadow CreateDropShadow(ImageDropShadowCreateOptions options) => Api.CreateDropShadow(new Model.ImageDropShadowCreateRequest(blur: options.Blur, color: options.Color, offsetX: options.OffsetX, offsetY: options.OffsetY));

    /// <summary>
    /// Create a reusable glow effect.
    /// </summary>
    /// <param name="radius">The Gaussian blur radius.</param>
    /// <param name="color">The glow colour.</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImageGlow CreateGlow(int radius, Model.ImageColor color) =>
        CreateGlow(new ImageGlowCreateOptions { Radius = radius, Color = color });

    /// <summary>
    /// Create a reusable glow effect.
    /// </summary>
    /// <param name="options">A request to create a glow effect.</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImageGlow CreateGlow(ImageGlowCreateOptions options) => Api.CreateGlow(new Model.ImageGlowCreateRequest(color: options.Color, radius: options.Radius));

    /// <summary>
    /// Create a reusable gradient-map effect.
    /// </summary>
    /// <param name="black">The colour mapped to black.</param>
    /// <param name="white">The colour mapped to white.</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImageGradientMap CreateGradientMap(Model.ImageColor black, Model.ImageColor white) =>
        CreateGradientMap(new ImageGradientMapCreateOptions { Black = black, White = white });

    /// <summary>
    /// Create a reusable gradient-map effect.
    /// </summary>
    /// <param name="options">A request to create a gradient-map effect.</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImageGradientMap CreateGradientMap(ImageGradientMapCreateOptions options) => Api.CreateGradientMap(new Model.ImageGradientMapCreateRequest(black: options.Black, white: options.White));

    /// <summary>
    /// Create a reusable outline effect.
    /// </summary>
    /// <param name="width">The outline width in pixels.</param>
    /// <param name="color">The outline colour.</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImageOutline CreateOutline(int width, Model.ImageColor color) =>
        CreateOutline(new ImageOutlineCreateOptions { Width = width, Color = color });

    /// <summary>
    /// Create a reusable outline effect.
    /// </summary>
    /// <param name="options">A request to create an outline effect.</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImageOutline CreateOutline(ImageOutlineCreateOptions options) => Api.CreateOutline(new Model.ImageOutlineCreateRequest(color: options.Color, width: options.Width));

    /// <summary>
    /// Create a reusable pattern effect.
    /// </summary>
    /// <param name="kind">The pattern kind.</param>
    /// <param name="size">The cell size in pixels.</param>
    /// <param name="color">The pattern colour.</param>
    /// <param name="opacity">The pattern opacity in `0.0..=1.0`.</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImagePattern CreatePattern(Model.ImagePatternKind kind, int size, Model.ImageColor color, double opacity) =>
        CreatePattern(new ImagePatternCreateOptions { Kind = kind, Size = size, Color = color, Opacity = opacity });

    /// <summary>
    /// Create a reusable pattern effect.
    /// </summary>
    /// <param name="options">A request to create a pattern effect.</param>
    /// <returns>The effect value, reusable in image and text options</returns>
    public static Model.ImagePattern CreatePattern(ImagePatternCreateOptions options) => Api.CreatePattern(new Model.ImagePatternCreateRequest(color: options.Color, kind: options.Kind, opacity: options.Opacity, size: options.Size));

    /// <summary>
    /// Draw a drop shadow behind an image and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="offsetX">The horizontal offset in pixels.</param>
    /// <param name="offsetY">The vertical offset in pixels.</param>
    /// <param name="blur">The Gaussian blur radius.</param>
    /// <param name="color">The shadow colour.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo DropShadow(string path, string output, int offsetX, int offsetY, int blur, Model.ImageColor color) =>
        DropShadow(new ImageDropShadowOptions { Path = path, Output = output, OffsetX = offsetX, OffsetY = offsetY, Blur = blur, Color = color });

    /// <summary>
    /// Draw a drop shadow behind an image and write the result.
    /// </summary>
    /// <param name="options">A request to draw a drop shadow behind an image.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo DropShadow(ImageDropShadowOptions options) => Api.DropShadow(new Model.ImageDropShadowRequest(blur: options.Blur, color: options.Color, offsetX: options.OffsetX, offsetY: options.OffsetY, output: options.Output, path: options.Path));

    /// <summary>
    /// Draw a glow behind an image and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="radius">The Gaussian blur radius.</param>
    /// <param name="color">The glow colour.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Glow(string path, string output, int radius, Model.ImageColor color) =>
        Glow(new ImageGlowOptions { Path = path, Output = output, Radius = radius, Color = color });

    /// <summary>
    /// Draw a glow behind an image and write the result.
    /// </summary>
    /// <param name="options">A request to draw a glow behind an image.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Glow(ImageGlowOptions options) => Api.Glow(new Model.ImageGlowRequest(color: options.Color, output: options.Output, path: options.Path, radius: options.Radius));

    /// <summary>
    /// Remap an image's luminance between two colors and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="black">The colour mapped to black.</param>
    /// <param name="white">The colour mapped to white.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo GradientMap(string path, string output, Model.ImageColor black, Model.ImageColor white) =>
        GradientMap(new ImageGradientMapOptions { Path = path, Output = output, Black = black, White = white });

    /// <summary>
    /// Remap an image's luminance between two colors and write the result.
    /// </summary>
    /// <param name="options">A request to remap an image's luminance between two colors.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo GradientMap(ImageGradientMapOptions options) => Api.GradientMap(new Model.ImageGradientMapRequest(black: options.Black, output: options.Output, path: options.Path, white: options.White));

    /// <summary>
    /// Convert an image to grayscale and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Grayscale(string path, string output) =>
        Grayscale(new ImageFilterOptions { Path = path, Output = output });

    /// <summary>
    /// Convert an image to grayscale and write the result.
    /// </summary>
    /// <param name="options">A request to apply a parameterless filter to an image.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Grayscale(ImageFilterOptions options) => Api.Grayscale(new Model.ImageFilterRequest(output: options.Output, path: options.Path));

    /// <summary>
    /// Read an image's dimensions and format metadata from a file path.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The image's metadata</returns>
    public static Model.ImageInfo Info(string path) =>
        Info(new PathOptions { Path = path });

    /// <summary>
    /// Read an image's dimensions and format metadata from a file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The image's metadata</returns>
    public static Model.ImageInfo Info(PathOptions options) => Api.Info(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Invert an image's colors and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Invert(string path, string output) =>
        Invert(new ImageFilterOptions { Path = path, Output = output });

    /// <summary>
    /// Invert an image's colors and write the result.
    /// </summary>
    /// <param name="options">A request to apply a parameterless filter to an image.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Invert(ImageFilterOptions options) => Api.Invert(new Model.ImageFilterRequest(output: options.Output, path: options.Path));

    /// <summary>
    /// Draw an outline behind an image and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="width">The outline width in pixels.</param>
    /// <param name="color">The outline colour.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Outline(string path, string output, int width, Model.ImageColor color) =>
        Outline(new ImageOutlineOptions { Path = path, Output = output, Width = width, Color = color });

    /// <summary>
    /// Draw an outline behind an image and write the result.
    /// </summary>
    /// <param name="options">A request to draw an outline behind an image.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Outline(ImageOutlineOptions options) => Api.Outline(new Model.ImageOutlineRequest(color: options.Color, output: options.Output, path: options.Path, width: options.Width));

    /// <summary>
    /// Overlay a repeating pattern on an image and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="kind">The pattern kind.</param>
    /// <param name="size">The cell size in pixels.</param>
    /// <param name="color">The pattern colour.</param>
    /// <param name="opacity">The pattern opacity in `0.0..=1.0`.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Pattern(string path, string output, Model.ImagePatternKind kind, int size, Model.ImageColor color, double opacity) =>
        Pattern(new ImagePatternOptions { Path = path, Output = output, Kind = kind, Size = size, Color = color, Opacity = opacity });

    /// <summary>
    /// Overlay a repeating pattern on an image and write the result.
    /// </summary>
    /// <param name="options">A request to overlay a repeating pattern on an image.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Pattern(ImagePatternOptions options) => Api.Pattern(new Model.ImagePatternRequest(color: options.Color, kind: options.Kind, opacity: options.Opacity, output: options.Output, path: options.Path, size: options.Size));

    /// <summary>
    /// Pixelate an image with a block size and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="amount">The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Pixelate(string path, string output, double amount) =>
        Pixelate(new ImageAdjustOptions { Path = path, Output = output, Amount = amount });

    /// <summary>
    /// Pixelate an image with a block size and write the result.
    /// </summary>
    /// <param name="options">A request to apply one scalar adjustment to an image.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Pixelate(ImageAdjustOptions options) => Api.Pixelate(new Model.ImageAdjustRequest(amount: options.Amount, output: options.Output, path: options.Path));

    /// <summary>
    /// Apply image filters, transforms and effects and write the result to an output path.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <param name="output">The output file path (its extension selects the format).</param>
    /// <param name="options">The processing options.</param>
    /// <returns>The processed image's metadata</returns>
    public static Model.ImageInfo Process(string path, string output, Model.ImageOptions options) =>
        Process(new ImageProcessOptions { Path = path, Output = output, Options = options });

    /// <summary>
    /// Apply image filters, transforms and effects and write the result to an output path.
    /// </summary>
    /// <param name="options">An image processing request: read `path`, apply `options`, write `output`.</param>
    /// <returns>The processed image's metadata</returns>
    public static Model.ImageInfo Process(ImageProcessOptions options) => Api.Process(new Model.ImageProcessRequest(options: options.Options, output: options.Output, path: options.Path));

    /// <summary>
    /// Resize an image and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Resize(string path, string output) =>
        Resize(new ImageResizeOptions { Path = path, Output = output });

    /// <summary>
    /// Resize an image and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="width">The target width in pixels.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Resize(string path, string output, int? width) =>
        Resize(new ImageResizeOptions { Path = path, Output = output, Width = width });

    /// <summary>
    /// Resize an image and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="width">The target width in pixels.</param>
    /// <param name="height">The target height in pixels.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Resize(string path, string output, int? width, int? height) =>
        Resize(new ImageResizeOptions { Path = path, Output = output, Width = width, Height = height });

    /// <summary>
    /// Resize an image and write the result.
    /// </summary>
    /// <param name="options">A request to resize an image (a missing side keeps the aspect ratio).</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Resize(ImageResizeOptions options) => Api.Resize(new Model.ImageResizeRequest(height: options.Height, output: options.Output, path: options.Path, width: options.Width));

    /// <summary>
    /// Unsharp-mask an image by a sigma and write the result.
    /// </summary>
    /// <param name="path">The input image path.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="amount">The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Sharpen(string path, string output, double amount) =>
        Sharpen(new ImageAdjustOptions { Path = path, Output = output, Amount = amount });

    /// <summary>
    /// Unsharp-mask an image by a sigma and write the result.
    /// </summary>
    /// <param name="options">A request to apply one scalar adjustment to an image.</param>
    /// <returns>The written image's metadata</returns>
    public static Model.ImageInfo Sharpen(ImageAdjustOptions options) => Api.Sharpen(new Model.ImageAdjustRequest(amount: options.Amount, output: options.Output, path: options.Path));
}
