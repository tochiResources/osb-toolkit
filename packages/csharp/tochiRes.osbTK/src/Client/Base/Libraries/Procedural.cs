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
    /// <param name="context">The projected sprite context.</param>
    /// <param name="sourcePath">The source sprite path.</param>
    /// <param name="outDir">The output directory.</param>
    /// <param name="anchor">The sprite anchor in local `0..1` space.</param>
    /// <param name="projection">The subdivision strategy.</param>
    /// <param name="bitmapSize">The source bitmap size.</param>
    /// <returns>The generated sprite manifest</returns>
    public static Model.SpriteManifestResult Generate(Model.ProjectionContext context, string sourcePath, string outDir, List<double> anchor, Model.SpriteProjection projection, Model.Vector2 bitmapSize) =>
        Generate(new SpriteGenerateOptions { Context = context, SourcePath = sourcePath, OutDir = outDir, Anchor = anchor, Projection = projection, BitmapSize = bitmapSize });

    /// <summary>
    /// Generate procedural sprite resources and return the manifest of written files.
    /// </summary>
    /// <param name="options">Generate procedural sprite resources and return the manifest of written files.</param>
    /// <returns>The generated sprite manifest</returns>
    public static Model.SpriteManifestResult Generate(SpriteGenerateOptions options) => Api.Generate(new Model.SpriteGenerateRequest(anchor: options.Anchor, bitmapSize: options.BitmapSize, context: options.Context, outDir: options.OutDir, projection: options.Projection, sourcePath: options.SourcePath));
}
