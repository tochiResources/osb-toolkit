#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `AfterEffects` base client.
/// </summary>
public abstract class AfterEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `AfterEffects` API client bound to the stateless native bridge.</summary>
    protected static AfterEffectsAPI Api =>
        new AfterEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
    /// </summary>
    /// <returns>The built lossless document</returns>
    public static Model.AeDocument BuildAep() =>
        BuildAep(new AeBuildAepOptions {  });

    /// <summary>
    /// Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
    /// </summary>
    /// <param name="options">Build options.</param>
    /// <returns>The built lossless document</returns>
    public static Model.AeDocument BuildAep(Model.AeBuildOptions options) =>
        BuildAep(new AeBuildAepOptions { Options = options });

    /// <summary>
    /// Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
    /// </summary>
    /// <param name="options">Build options.</param>
    /// <param name="moreOptions">The remaining options; the positional values above take precedence.</param>
    /// <returns>The built lossless document</returns>
    public static Model.AeDocument BuildAep(Model.AeBuildOptions options, AeBuildAepOptions moreOptions)
    {
        moreOptions.Options = options;
        return BuildAep(moreOptions);
    }

    /// <summary>
    /// Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
    /// </summary>
    /// <param name="options">`AfterEffects.buildAep`: build an executable `.aep` document from a storyboard or an import plan.</param>
    /// <returns>The built lossless document</returns>
    public static Model.AeDocument BuildAep(AeBuildAepOptions options) => Api.BuildAep(new Model.AeBuildAepRequest(options: options.Options, plan: options.Plan, storyboard: options.Storyboard));

    /// <summary>
    /// Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.
    /// </summary>
    /// <param name="path">The `.aep` file to write. Missing parent folders are created.</param>
    /// <returns>The written path, size and loss report</returns>
    public static Model.AeBuildAepFileResult BuildAepFile(string path) =>
        BuildAepFile(new AeBuildAepFileOptions { Path = path });

    /// <summary>
    /// Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.
    /// </summary>
    /// <param name="path">The `.aep` file to write. Missing parent folders are created.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The written path, size and loss report</returns>
    public static Model.AeBuildAepFileResult BuildAepFile(string path, AeBuildAepFileOptions options)
    {
        options.Path = path;
        return BuildAepFile(options);
    }

    /// <summary>
    /// Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.
    /// </summary>
    /// <param name="options">`AfterEffects.buildAepFile`: build an `.aep` from a storyboard or an import plan and write it to `path` in one call, without returning the document.</param>
    /// <returns>The written path, size and loss report</returns>
    public static Model.AeBuildAepFileResult BuildAepFile(AeBuildAepFileOptions options) => Api.BuildAepFile(new Model.AeBuildAepFileRequest(options: options.Options, path: options.Path, plan: options.Plan, storyboard: options.Storyboard));

    /// <summary>
    /// Clear the shared memory and disk cache used by After Effects baking and generator caching.
    /// </summary>
    public static void ClearCache()
    {
        Api.ClearCache();
    }

    /// <summary>
    /// Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
    /// </summary>
    /// <returns>The project</returns>
    public static Model.AeProject ParseAep() =>
        ParseAep(new AeParseAepOptions {  });

    /// <summary>
    /// Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
    /// </summary>
    /// <param name="bytes">The `.aep` file bytes.</param>
    /// <returns>The project</returns>
    public static Model.AeProject ParseAep(List<int> bytes) =>
        ParseAep(new AeParseAepOptions { Bytes = bytes });

    /// <summary>
    /// Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
    /// </summary>
    /// <param name="bytes">The `.aep` file bytes.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The project</returns>
    public static Model.AeProject ParseAep(List<int> bytes, AeParseAepOptions options)
    {
        options.Bytes = bytes;
        return ParseAep(options);
    }

    /// <summary>
    /// Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
    /// </summary>
    /// <param name="options">`AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.</param>
    /// <returns>The project</returns>
    public static Model.AeProject ParseAep(AeParseAepOptions options) => Api.ParseAep(new Model.AeParseAepRequest(bytes: options.Bytes, options: options.Options, path: options.Path));

    /// <summary>
    /// Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
    /// </summary>
    /// <returns>The project</returns>
    public static Model.AeProject ParseAepx() =>
        ParseAepx(new AeParseAepxOptions {  });

    /// <summary>
    /// Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
    /// </summary>
    /// <param name="options">How keyframes are parsed (custom easing intensity, ...).</param>
    /// <returns>The project</returns>
    public static Model.AeProject ParseAepx(Model.AeParseOptions options) =>
        ParseAepx(new AeParseAepxOptions { Options = options });

    /// <summary>
    /// Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
    /// </summary>
    /// <param name="options">How keyframes are parsed (custom easing intensity, ...).</param>
    /// <param name="moreOptions">The remaining options; the positional values above take precedence.</param>
    /// <returns>The project</returns>
    public static Model.AeProject ParseAepx(Model.AeParseOptions options, AeParseAepxOptions moreOptions)
    {
        moreOptions.Options = options;
        return ParseAepx(moreOptions);
    }

    /// <summary>
    /// Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
    /// </summary>
    /// <param name="options">`AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.</param>
    /// <returns>The project</returns>
    public static Model.AeProject ParseAepx(AeParseAepxOptions options) => Api.ParseAepx(new Model.AeParseAepxRequest(options: options.Options, path: options.Path, text: options.Text));

    /// <summary>
    /// Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
    /// </summary>
    /// <returns>The lossless document</returns>
    public static Model.AeDocument ParseDocument() =>
        ParseDocument(new AeDocumentParseOptions {  });

    /// <summary>
    /// Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
    /// </summary>
    /// <param name="bytes">The file bytes.</param>
    /// <returns>The lossless document</returns>
    public static Model.AeDocument ParseDocument(List<int> bytes) =>
        ParseDocument(new AeDocumentParseOptions { Bytes = bytes });

    /// <summary>
    /// Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
    /// </summary>
    /// <param name="bytes">The file bytes.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The lossless document</returns>
    public static Model.AeDocument ParseDocument(List<int> bytes, AeDocumentParseOptions options)
    {
        options.Bytes = bytes;
        return ParseDocument(options);
    }

    /// <summary>
    /// Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
    /// </summary>
    /// <param name="options">`AfterEffects.parseDocument`: parse a lossless `.aep`/`.aepx` chunk tree.</param>
    /// <returns>The lossless document</returns>
    public static Model.AeDocument ParseDocument(AeDocumentParseOptions options) => Api.ParseDocument(new Model.AeDocumentParseRequest(bytes: options.Bytes, format: options.Format, path: options.Path));

    /// <summary>
    /// Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
    /// </summary>
    /// <param name="snapshot">The rows (from `Project.snapshotAe` or a live extraction).</param>
    /// <returns>The project</returns>
    public static Model.AeProject ParseLive(Model.AeLiveSnapshot snapshot) =>
        ParseLive(new AeParseLiveOptions { Snapshot = snapshot });

    /// <summary>
    /// Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
    /// </summary>
    /// <param name="snapshot">The rows (from `Project.snapshotAe` or a live extraction).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The project</returns>
    public static Model.AeProject ParseLive(Model.AeLiveSnapshot snapshot, AeParseLiveOptions options)
    {
        options.Snapshot = snapshot;
        return ParseLive(options);
    }

    /// <summary>
    /// Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
    /// </summary>
    /// <param name="options">`AfterEffects.parseLive`: the live-extraction rows of a project database.</param>
    /// <returns>The project</returns>
    public static Model.AeProject ParseLive(AeParseLiveOptions options) => Api.ParseLive(new Model.AeParseLiveRequest(enrichment: options.Enrichment, options: options.Options, snapshot: options.Snapshot));

    /// <summary>
    /// Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.
    /// </summary>
    /// <returns>The rows, the written compositions and the left-out layers</returns>
    public static Model.AeLiveSnapshotExport ToLiveSnapshot() =>
        ToLiveSnapshot(new AeToLiveSnapshotOptions {  });

    /// <summary>
    /// Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.
    /// </summary>
    /// <param name="bytes">The `.aep` file bytes (used when `project` is absent).</param>
    /// <returns>The rows, the written compositions and the left-out layers</returns>
    public static Model.AeLiveSnapshotExport ToLiveSnapshot(List<int> bytes) =>
        ToLiveSnapshot(new AeToLiveSnapshotOptions { Bytes = bytes });

    /// <summary>
    /// Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.
    /// </summary>
    /// <param name="bytes">The `.aep` file bytes (used when `project` is absent).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The rows, the written compositions and the left-out layers</returns>
    public static Model.AeLiveSnapshotExport ToLiveSnapshot(List<int> bytes, AeToLiveSnapshotOptions options)
    {
        options.Bytes = bytes;
        return ToLiveSnapshot(options);
    }

    /// <summary>
    /// Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.
    /// </summary>
    /// <param name="options">`AfterEffects.toLiveSnapshot`: a project as live-extraction database rows.</param>
    /// <returns>The rows, the written compositions and the left-out layers</returns>
    public static Model.AeLiveSnapshotExport ToLiveSnapshot(AeToLiveSnapshotOptions options) => Api.ToLiveSnapshot(new Model.AeToLiveSnapshotRequest(bytes: options.Bytes, options: options.Options, path: options.Path, project: options.Project, snapshot: options.Snapshot));

    /// <summary>
    /// Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.
    /// </summary>
    /// <param name="document">The document to serialise.</param>
    /// <returns>The written bytes and loss report</returns>
    public static Model.AeWriteResult WriteAep(Model.AeDocument document) =>
        WriteAep(new AeWriteDocumentOptions { Document = document });

    /// <summary>
    /// Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.
    /// </summary>
    /// <param name="document">The document to serialise.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The written bytes and loss report</returns>
    public static Model.AeWriteResult WriteAep(Model.AeDocument document, AeWriteDocumentOptions options)
    {
        options.Document = document;
        return WriteAep(options);
    }

    /// <summary>
    /// Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.
    /// </summary>
    /// <param name="options">`AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.</param>
    /// <returns>The written bytes and loss report</returns>
    public static Model.AeWriteResult WriteAep(AeWriteDocumentOptions options) => Api.WriteAep(new Model.AeWriteDocumentRequest(allowLosses: options.AllowLosses, document: options.Document, path: options.Path));

    /// <summary>
    /// Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.
    /// </summary>
    /// <param name="document">The document to serialise.</param>
    /// <returns>The written bytes and loss report</returns>
    public static Model.AeWriteResult WriteAepx(Model.AeDocument document) =>
        WriteAepx(new AeWriteDocumentOptions { Document = document });

    /// <summary>
    /// Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.
    /// </summary>
    /// <param name="document">The document to serialise.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The written bytes and loss report</returns>
    public static Model.AeWriteResult WriteAepx(Model.AeDocument document, AeWriteDocumentOptions options)
    {
        options.Document = document;
        return WriteAepx(options);
    }

    /// <summary>
    /// Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.
    /// </summary>
    /// <param name="options">`AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.</param>
    /// <returns>The written bytes and loss report</returns>
    public static Model.AeWriteResult WriteAepx(AeWriteDocumentOptions options) => Api.WriteAepx(new Model.AeWriteDocumentRequest(allowLosses: options.AllowLosses, document: options.Document, path: options.Path));
}
