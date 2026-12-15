#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Procedural` client.
/// </summary>
public sealed class Procedural
{
    private readonly ProceduralAPI api;

    /// <summary>
    /// Creates a new `Procedural` client.
    /// </summary>
    public Procedural(ProceduralAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Procedural` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Procedural;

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
