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
    /// Read an image's dimensions and format metadata from a file path.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The image's metadata</returns>
    public static Model.ImageInfo Info(string Path) =>
        Info(new PathOptions { Path = Path });

    /// <summary>
    /// Read an image's dimensions and format metadata from a file path.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The image's metadata</returns>
    public static Model.ImageInfo Info(PathOptions options) => Api.Info(new Model.PathRequest(options.Path));

    /// <summary>
    /// Apply image filters, transforms and effects and write the result to an output path.
    /// </summary>
    /// <param name="Options">The processing options.</param>
    /// <param name="Output">The output file path (its extension selects the format).</param>
    /// <param name="Path">The input file path.</param>
    /// <returns>The processed image's metadata</returns>
    public static Model.ImageInfo Process(Model.ImageOptions Options, string Output, string Path) =>
        Process(new ImageProcessOptions { Options = Options, Output = Output, Path = Path });

    /// <summary>
    /// Apply image filters, transforms and effects and write the result to an output path.
    /// </summary>
    /// <param name="options">An image processing request: read `path`, apply `options`, write `output`.</param>
    /// <returns>The processed image's metadata</returns>
    public static Model.ImageInfo Process(ImageProcessOptions options) => Api.Process(new Model.ImageProcessRequest(options.Options, options.Output, options.Path));
}
