#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Procedural` base client.
/// </summary>
public abstract class Procedural
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Procedural` API client bound to the stateless native bridge.</summary>
    protected static ProceduralAPI Api =>
        new ProceduralAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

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
    public static Model.SpriteManifestResult Generate(List<double> Anchor, Model.Vector2 BitmapSize, Model.ProjectionContext Context, string OutDir, Model.SpriteProjection Projection, string SourcePath) =>
        Generate(new SpriteGenerateOptions { Anchor = Anchor, BitmapSize = BitmapSize, Context = Context, OutDir = OutDir, Projection = Projection, SourcePath = SourcePath });

    /// <summary>
    /// Generate procedural sprite resources and return the manifest of written files.
    /// </summary>
    /// <param name="options">Generate procedural sprite resources and return the manifest of written files.</param>
    /// <returns>The generated sprite manifest</returns>
    public static Model.SpriteManifestResult Generate(SpriteGenerateOptions options) => Api.Generate(new Model.SpriteGenerateRequest(options.Anchor, options.BitmapSize, options.Context, options.OutDir, options.Projection, options.SourcePath));
}
