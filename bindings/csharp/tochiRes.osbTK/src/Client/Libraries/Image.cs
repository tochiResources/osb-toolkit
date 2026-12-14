#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The clean `Image` client.
/// </summary>
public sealed class Image
{
    private readonly ImageAPI api;

    public Image(ImageAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Image;

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The image's metadata</returns>
    public Model.ImageInfo Info(string Path) =>
        this.Info(new PathOptions { Path = Path });

    /// <summary>
    /// A request carrying a single file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The image's metadata</returns>
    public Model.ImageInfo Info(PathOptions options) => api.Info(new Model.PathRequest(options.Path));

    /// <summary>
    /// An image processing request: read `path`, apply `options`, write `output`.
    /// </summary>
    /// <param name="Options">The processing options.</param>
    /// <param name="Output">The output file path (its extension selects the format).</param>
    /// <param name="Path">The input file path.</param>
    /// <returns>The processed image's metadata</returns>
    public Model.ImageInfo Process(Model.ImageOptions Options, string Output, string Path) =>
        this.Process(new ImageProcessOptions { Options = Options, Output = Output, Path = Path });

    /// <summary>
    /// An image processing request: read `path`, apply `options`, write `output`.
    /// </summary>
    /// <param name="options">An image processing request: read `path`, apply `options`, write `output`.</param>
    /// <returns>The processed image's metadata</returns>
    public Model.ImageInfo Process(ImageProcessOptions options) => api.Process(new Model.ImageProcessRequest(options.Options, options.Output, options.Path));
}
