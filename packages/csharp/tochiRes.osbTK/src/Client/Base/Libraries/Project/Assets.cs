#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Assets` base client.
/// </summary>
public abstract class Assets
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Assets` API client bound to the stateless native bridge.</summary>
    protected static AssetsAPI Api =>
        new AssetsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Run a copy plan, creating target folders. Returns the number of files copied.
    /// </summary>
    /// <param name="entries">The copies to run (from `Assets.copyPlan`).</param>
    /// <returns>The number of files copied</returns>
    public static Model.IntResult Copy(List<Model.AssetCopyEntry> entries) =>
        Copy(new AssetCopyOptions { Entries = entries });

    /// <summary>
    /// Run a copy plan, creating target folders. Returns the number of files copied.
    /// </summary>
    /// <param name="options">`Assets.copy`.</param>
    /// <returns>The number of files copied</returns>
    public static Model.IntResult Copy(AssetCopyOptions options) => Api.Copy(new Model.AssetCopyRequest(entries: options.Entries));

    /// <summary>
    /// Resolve a manifest into absolute copies from the project root to the mapset root.
    /// </summary>
    /// <param name="entries">The manifest entries.</param>
    /// <param name="projectRoot">The absolute project root.</param>
    /// <param name="mapsetRoot">The absolute mapset root.</param>
    /// <returns>The copies</returns>
    public static Model.AssetCopyPlan CopyPlan(List<Model.AssetManifestEntry> entries, string projectRoot, string mapsetRoot) =>
        CopyPlan(new AssetCopyPlanOptions { Entries = entries, ProjectRoot = projectRoot, MapsetRoot = mapsetRoot });

    /// <summary>
    /// Resolve a manifest into absolute copies from the project root to the mapset root.
    /// </summary>
    /// <param name="options">`Assets.copyPlan`.</param>
    /// <returns>The copies</returns>
    public static Model.AssetCopyPlan CopyPlan(AssetCopyPlanOptions options) => Api.CopyPlan(new Model.AssetCopyPlanRequest(entries: options.Entries, mapsetRoot: options.MapsetRoot, projectRoot: options.ProjectRoot));

    /// <summary>
    /// Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.
    /// </summary>
    /// <param name="assets">The project assets.</param>
    /// <returns>The manifest</returns>
    public static Model.AssetManifest Manifest(List<Model.AssetSource> assets) =>
        Manifest(new AssetManifestOptions { Assets = assets });

    /// <summary>
    /// Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.
    /// </summary>
    /// <param name="assets">The project assets.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The manifest</returns>
    public static Model.AssetManifest Manifest(List<Model.AssetSource> assets, AssetManifestOptions options)
    {
        options.Assets = assets;
        return Manifest(options);
    }

    /// <summary>
    /// Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.
    /// </summary>
    /// <param name="options">`Assets.manifest`.</param>
    /// <returns>The manifest</returns>
    public static Model.AssetManifest Manifest(AssetManifestOptions options) => Api.Manifest(new Model.AssetManifestRequest(assets: options.Assets, sbPrefix: options.SbPrefix));
}
