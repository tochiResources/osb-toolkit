#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Project` base client.
/// </summary>
public abstract class Project
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Project` API client bound to the stateless native bridge.</summary>
    protected static ProjectAPI Api =>
        new ProjectAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.
    /// </summary>
    /// <param name="root">The project root.</param>
    /// <returns>What was removed</returns>
    public static Model.ProjectClearDataResult ClearData(string root) =>
        ClearData(new ProjectClearDataOptions { Root = root });

    /// <summary>
    /// Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.
    /// </summary>
    /// <param name="root">The project root.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>What was removed</returns>
    public static Model.ProjectClearDataResult ClearData(string root, ProjectClearDataOptions options)
    {
        options.Root = root;
        return ClearData(options);
    }

    /// <summary>
    /// Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.
    /// </summary>
    /// <param name="options">`Project.clearData`: a project folder and the tables whose rows stay.</param>
    /// <returns>What was removed</returns>
    public static Model.ProjectClearDataResult ClearData(ProjectClearDataOptions options) => Api.ClearData(new Model.ProjectClearDataRequest(keep: options.Keep, manifestFile: options.ManifestFile, root: options.Root));

    /// <summary>
    /// List a project archive's entries without extracting them.
    /// </summary>
    /// <param name="bytes">The archive bytes.</param>
    /// <returns>The entries</returns>
    public static Model.ProjectArchiveListing List(List<int> bytes) =>
        List(new ProjectBytesOptions { Bytes = bytes });

    /// <summary>
    /// List a project archive's entries without extracting them.
    /// </summary>
    /// <param name="options">An archive's bytes.</param>
    /// <returns>The entries</returns>
    public static Model.ProjectArchiveListing List(ProjectBytesOptions options) => Api.List(new Model.ProjectBytesRequest(bytes: options.Bytes));

    /// <summary>
    /// Open a project folder: its manifest, asset files and whether its database exists.
    /// </summary>
    /// <param name="root">The project root.</param>
    /// <returns>The project</returns>
    public static Model.ProjectInfo Open(string root) =>
        Open(new ProjectFolderOptions { Root = root });

    /// <summary>
    /// Open a project folder: its manifest, asset files and whether its database exists.
    /// </summary>
    /// <param name="root">The project root.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The project</returns>
    public static Model.ProjectInfo Open(string root, ProjectFolderOptions options)
    {
        options.Root = root;
        return Open(options);
    }

    /// <summary>
    /// Open a project folder: its manifest, asset files and whether its database exists.
    /// </summary>
    /// <param name="options">A project folder.</param>
    /// <returns>The project</returns>
    public static Model.ProjectInfo Open(ProjectFolderOptions options) => Api.Open(new Model.ProjectFolderRequest(manifestFile: options.ManifestFile, root: options.Root));

    /// <summary>
    /// Pack files into a gzipped project archive.
    /// </summary>
    /// <param name="entries">The files to archive.</param>
    /// <returns>The archive</returns>
    public static Model.ProjectArchive Pack(List<Model.ArchiveEntry> entries) =>
        Pack(new ProjectPackOptions { Entries = entries });

    /// <summary>
    /// Pack files into a gzipped project archive.
    /// </summary>
    /// <param name="entries">The files to archive.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The archive</returns>
    public static Model.ProjectArchive Pack(List<Model.ArchiveEntry> entries, ProjectPackOptions options)
    {
        options.Entries = entries;
        return Pack(options);
    }

    /// <summary>
    /// Pack files into a gzipped project archive.
    /// </summary>
    /// <param name="options">`Project.pack`: archive entries.</param>
    /// <returns>The archive</returns>
    public static Model.ProjectArchive Pack(ProjectPackOptions options) => Api.Pack(new Model.ProjectPackRequest(entries: options.Entries, level: options.Level));

    /// <summary>
    /// Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
    /// </summary>
    /// <param name="root">The project root.</param>
    /// <returns>The archive</returns>
    public static Model.ProjectArchive PackFolder(string root) =>
        PackFolder(new ProjectPackFolderOptions { Root = root });

    /// <summary>
    /// Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
    /// </summary>
    /// <param name="root">The project root.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The archive</returns>
    public static Model.ProjectArchive PackFolder(string root, ProjectPackFolderOptions options)
    {
        options.Root = root;
        return PackFolder(options);
    }

    /// <summary>
    /// Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
    /// </summary>
    /// <param name="options">`Project.packFolder`.</param>
    /// <returns>The archive</returns>
    public static Model.ProjectArchive PackFolder(ProjectPackFolderOptions options) => Api.PackFolder(new Model.ProjectPackFolderRequest(extraEntries: options.ExtraEntries, extraFiles: options.ExtraFiles, level: options.Level, manifestFile: options.ManifestFile, output: options.Output, root: options.Root));

    /// <summary>
    /// Parse project manifest YAML; unknown fields are kept verbatim.
    /// </summary>
    /// <param name="text">The text payload.</param>
    /// <returns>The manifest</returns>
    public static Model.ProjectManifest ParseManifest(string text) =>
        ParseManifest(new TextRequestOptions { Text = text });

    /// <summary>
    /// Parse project manifest YAML; unknown fields are kept verbatim.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>The manifest</returns>
    public static Model.ProjectManifest ParseManifest(TextRequestOptions options) => Api.ParseManifest(new Model.TextRequest(text: options.Text));

    /// <summary>
    /// Set (or with `null` remove) an adapter's data in a manifest's `extensions`.
    /// </summary>
    /// <param name="manifest">The manifest.</param>
    /// <param name="adapterId">The adapter id.</param>
    /// <param name="value">The adapter's data (`null` removes it).</param>
    /// <returns>The manifest</returns>
    public static Model.ProjectManifest SetExtension(Model.ProjectManifest manifest, string adapterId, object value) =>
        SetExtension(new ProjectSetExtensionOptions { Manifest = manifest, AdapterId = adapterId, Value = value });

    /// <summary>
    /// Set (or with `null` remove) an adapter's data in a manifest's `extensions`.
    /// </summary>
    /// <param name="options">`Project.setExtension`.</param>
    /// <returns>The manifest</returns>
    public static Model.ProjectManifest SetExtension(ProjectSetExtensionOptions options) => Api.SetExtension(new Model.ProjectSetExtensionRequest(adapterId: options.AdapterId, manifest: options.Manifest, value: options.Value));

    /// <summary>
    /// Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
    /// </summary>
    /// <param name="root">The project root.</param>
    /// <returns>The rows</returns>
    public static Model.AeLiveSnapshot SnapshotAe(string root) =>
        SnapshotAe(new ProjectFolderOptions { Root = root });

    /// <summary>
    /// Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
    /// </summary>
    /// <param name="root">The project root.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The rows</returns>
    public static Model.AeLiveSnapshot SnapshotAe(string root, ProjectFolderOptions options)
    {
        options.Root = root;
        return SnapshotAe(options);
    }

    /// <summary>
    /// Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
    /// </summary>
    /// <param name="options">A project folder.</param>
    /// <returns>The rows</returns>
    public static Model.AeLiveSnapshot SnapshotAe(ProjectFolderOptions options) => Api.SnapshotAe(new Model.ProjectFolderRequest(manifestFile: options.ManifestFile, root: options.Root));

    /// <summary>
    /// Unpack a project archive's files (unsafe paths are rejected).
    /// </summary>
    /// <param name="bytes">The archive bytes.</param>
    /// <returns>The files</returns>
    public static Model.ProjectArchiveEntries Unpack(List<int> bytes) =>
        Unpack(new ProjectBytesOptions { Bytes = bytes });

    /// <summary>
    /// Unpack a project archive's files (unsafe paths are rejected).
    /// </summary>
    /// <param name="options">An archive's bytes.</param>
    /// <returns>The files</returns>
    public static Model.ProjectArchiveEntries Unpack(ProjectBytesOptions options) => Api.Unpack(new Model.ProjectBytesRequest(bytes: options.Bytes));

    /// <summary>
    /// Extract a project archive (bytes or file) into a folder and return its manifest.
    /// </summary>
    /// <param name="target">The folder to extract into.</param>
    /// <returns>The manifest</returns>
    public static Model.ProjectManifest UnpackFolder(string target) =>
        UnpackFolder(new ProjectUnpackFolderOptions { Target = target });

    /// <summary>
    /// Extract a project archive (bytes or file) into a folder and return its manifest.
    /// </summary>
    /// <param name="target">The folder to extract into.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The manifest</returns>
    public static Model.ProjectManifest UnpackFolder(string target, ProjectUnpackFolderOptions options)
    {
        options.Target = target;
        return UnpackFolder(options);
    }

    /// <summary>
    /// Extract a project archive (bytes or file) into a folder and return its manifest.
    /// </summary>
    /// <param name="options">`Project.unpackFolder`.</param>
    /// <returns>The manifest</returns>
    public static Model.ProjectManifest UnpackFolder(ProjectUnpackFolderOptions options) => Api.UnpackFolder(new Model.ProjectUnpackFolderRequest(bytes: options.Bytes, manifestFile: options.ManifestFile, path: options.Path, target: options.Target));

    /// <summary>
    /// Write a project manifest as YAML.
    /// </summary>
    /// <param name="manifest">The manifest.</param>
    /// <returns>The YAML</returns>
    public static string WriteManifest(Model.ProjectManifest manifest) =>
        WriteManifest(new ProjectManifestOptions { Manifest = manifest });

    /// <summary>
    /// Write a project manifest as YAML.
    /// </summary>
    /// <param name="options">A manifest.</param>
    /// <returns>The YAML</returns>
    public static string WriteManifest(ProjectManifestOptions options) => Api.WriteManifest(new Model.ProjectManifestRequest(manifest: options.Manifest)).Value;
}
