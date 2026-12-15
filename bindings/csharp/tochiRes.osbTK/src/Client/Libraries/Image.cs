#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Image` client.
/// </summary>
public sealed class Image
{
    private readonly ImageAPI api;

    /// <summary>
    /// Creates a new `Image` client.
    /// </summary>
    public Image(ImageAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Image` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Image;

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
