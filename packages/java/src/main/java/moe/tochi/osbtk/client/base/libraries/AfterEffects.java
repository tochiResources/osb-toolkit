package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.AfterEffectsAPI;
import moe.tochi.osbtk.model.AeBuildAepFileRequest;
import moe.tochi.osbtk.model.AeBuildAepFileResult;
import moe.tochi.osbtk.model.AeBuildAepRequest;
import moe.tochi.osbtk.model.AeBuildOptions;
import moe.tochi.osbtk.model.AeDocument;
import moe.tochi.osbtk.model.AeDocumentFormat;
import moe.tochi.osbtk.model.AeDocumentParseRequest;
import moe.tochi.osbtk.model.AeLiveEnrichment;
import moe.tochi.osbtk.model.AeLiveSnapshot;
import moe.tochi.osbtk.model.AeLiveSnapshotExport;
import moe.tochi.osbtk.model.AeLiveSnapshotOptions;
import moe.tochi.osbtk.model.AeParseAepRequest;
import moe.tochi.osbtk.model.AeParseAepxRequest;
import moe.tochi.osbtk.model.AeParseLiveRequest;
import moe.tochi.osbtk.model.AeParseOptions;
import moe.tochi.osbtk.model.AeProject;
import moe.tochi.osbtk.model.AeToLiveSnapshotRequest;
import moe.tochi.osbtk.model.AeWriteDocumentRequest;
import moe.tochi.osbtk.model.AeWriteResult;
import moe.tochi.osbtk.model.ImportPlan;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.client.AeBuildAepFileOptions;
import moe.tochi.osbtk.client.AeBuildAepOptions;
import moe.tochi.osbtk.client.AeDocumentParseOptions;
import moe.tochi.osbtk.client.AeParseAepOptions;
import moe.tochi.osbtk.client.AeParseAepxOptions;
import moe.tochi.osbtk.client.AeParseLiveOptions;
import moe.tochi.osbtk.client.AeToLiveSnapshotOptions;
import moe.tochi.osbtk.client.AeWriteDocumentOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `AfterEffects` base client.
 */
public abstract class AfterEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
     *
     * @return The built lossless document
     */
    public static moe.tochi.osbtk.model.AeDocument buildAep() throws ApiException {
        return buildAep(AeBuildAepOptions.builder().build());
    }

    /**
     * Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
     *
     * @param options Build options.
     *
     * @return The built lossless document
     */
    public static moe.tochi.osbtk.model.AeDocument buildAep(AeBuildOptions options) throws ApiException {
        return buildAep(AeBuildAepOptions.builder().options(options).build());
    }

    /**
     * Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
     *
     * @param options Build options.
     * @param moreOptions A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The built lossless document
     */
    public static moe.tochi.osbtk.model.AeDocument buildAep(AeBuildOptions options, AeBuildAepOptions.Builder moreOptions) throws ApiException {
        return buildAep(moreOptions.options(options).build());
    }

    /**
     * Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
     *
     * @param options `AfterEffects.buildAep`: build an executable `.aep` document from a storyboard or an import plan.
     *
     * @return The built lossless document
     */
    public static moe.tochi.osbtk.model.AeDocument buildAep(AeBuildAepOptions options) throws ApiException {
        return new AfterEffectsAPI(configuration()).buildAep(new AeBuildAepRequest()
            .options(options.options)
            .plan(options.plan)
            .storyboard(options.storyboard));
    }

    /**
     * Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.
     *
     * @param path The `.aep` file to write. Missing parent folders are created.
     *
     * @return The written path, size and loss report
     */
    public static moe.tochi.osbtk.model.AeBuildAepFileResult buildAepFile(String path) throws ApiException {
        return buildAepFile(AeBuildAepFileOptions.builder().path(path).build());
    }

    /**
     * Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.
     *
     * @param path The `.aep` file to write. Missing parent folders are created.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The written path, size and loss report
     */
    public static moe.tochi.osbtk.model.AeBuildAepFileResult buildAepFile(String path, AeBuildAepFileOptions.Builder options) throws ApiException {
        return buildAepFile(options.path(path).build());
    }

    /**
     * Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.
     *
     * @param options `AfterEffects.buildAepFile`: build an `.aep` from a storyboard or an import plan and write it to `path` in one call, without returning the document.
     *
     * @return The written path, size and loss report
     */
    public static moe.tochi.osbtk.model.AeBuildAepFileResult buildAepFile(AeBuildAepFileOptions options) throws ApiException {
        return new AfterEffectsAPI(configuration()).buildAepFile(new AeBuildAepFileRequest()
            .options(options.options)
            .path(options.path)
            .plan(options.plan)
            .storyboard(options.storyboard));
    }

    /**
     * Clear the shared memory and disk cache used by After Effects baking and generator caching.
     */
    public static void clearCache() throws ApiException {
        new AfterEffectsAPI(configuration()).clearCache();
    }

    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAep() throws ApiException {
        return parseAep(AeParseAepOptions.builder().build());
    }

    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param bytes The `.aep` file bytes.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAep(List<Integer> bytes) throws ApiException {
        return parseAep(AeParseAepOptions.builder().bytes(bytes).build());
    }

    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param bytes The `.aep` file bytes.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAep(List<Integer> bytes, AeParseAepOptions.Builder options) throws ApiException {
        return parseAep(options.bytes(bytes).build());
    }

    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param options `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAep(AeParseAepOptions options) throws ApiException {
        return new AfterEffectsAPI(configuration()).parseAep(new AeParseAepRequest()
            .bytes(options.bytes)
            .options(options.options)
            .path(options.path));
    }

    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAepx() throws ApiException {
        return parseAepx(AeParseAepxOptions.builder().build());
    }

    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options How keyframes are parsed (custom easing intensity, ...).
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAepx(AeParseOptions options) throws ApiException {
        return parseAepx(AeParseAepxOptions.builder().options(options).build());
    }

    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options How keyframes are parsed (custom easing intensity, ...).
     * @param moreOptions A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAepx(AeParseOptions options, AeParseAepxOptions.Builder moreOptions) throws ApiException {
        return parseAepx(moreOptions.options(options).build());
    }

    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseAepx(AeParseAepxOptions options) throws ApiException {
        return new AfterEffectsAPI(configuration()).parseAepx(new AeParseAepxRequest()
            .options(options.options)
            .path(options.path)
            .text(options.text));
    }

    /**
     * Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
     *
     * @return The lossless document
     */
    public static moe.tochi.osbtk.model.AeDocument parseDocument() throws ApiException {
        return parseDocument(AeDocumentParseOptions.builder().build());
    }

    /**
     * Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
     *
     * @param bytes The file bytes.
     *
     * @return The lossless document
     */
    public static moe.tochi.osbtk.model.AeDocument parseDocument(List<Integer> bytes) throws ApiException {
        return parseDocument(AeDocumentParseOptions.builder().bytes(bytes).build());
    }

    /**
     * Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
     *
     * @param bytes The file bytes.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The lossless document
     */
    public static moe.tochi.osbtk.model.AeDocument parseDocument(List<Integer> bytes, AeDocumentParseOptions.Builder options) throws ApiException {
        return parseDocument(options.bytes(bytes).build());
    }

    /**
     * Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
     *
     * @param options `AfterEffects.parseDocument`: parse a lossless `.aep`/`.aepx` chunk tree.
     *
     * @return The lossless document
     */
    public static moe.tochi.osbtk.model.AeDocument parseDocument(AeDocumentParseOptions options) throws ApiException {
        return new AfterEffectsAPI(configuration()).parseDocument(new AeDocumentParseRequest()
            .bytes(options.bytes)
            .format(options.format)
            .path(options.path));
    }

    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param snapshot The rows (from `Project.snapshotAe` or a live extraction).
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseLive(AeLiveSnapshot snapshot) throws ApiException {
        return parseLive(AeParseLiveOptions.builder().snapshot(snapshot).build());
    }

    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param snapshot The rows (from `Project.snapshotAe` or a live extraction).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseLive(AeLiveSnapshot snapshot, AeParseLiveOptions.Builder options) throws ApiException {
        return parseLive(options.snapshot(snapshot).build());
    }

    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param options `AfterEffects.parseLive`: the live-extraction rows of a project database.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.AeProject parseLive(AeParseLiveOptions options) throws ApiException {
        return new AfterEffectsAPI(configuration()).parseLive(new AeParseLiveRequest()
            .enrichment(options.enrichment)
            .options(options.options)
            .snapshot(options.snapshot));
    }

    /**
     * Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.
     *
     * @return The rows, the written compositions and the left-out layers
     */
    public static moe.tochi.osbtk.model.AeLiveSnapshotExport toLiveSnapshot() throws ApiException {
        return toLiveSnapshot(AeToLiveSnapshotOptions.builder().build());
    }

    /**
     * Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.
     *
     * @param bytes The `.aep` file bytes (used when `project` is absent).
     *
     * @return The rows, the written compositions and the left-out layers
     */
    public static moe.tochi.osbtk.model.AeLiveSnapshotExport toLiveSnapshot(List<Integer> bytes) throws ApiException {
        return toLiveSnapshot(AeToLiveSnapshotOptions.builder().bytes(bytes).build());
    }

    /**
     * Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.
     *
     * @param bytes The `.aep` file bytes (used when `project` is absent).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The rows, the written compositions and the left-out layers
     */
    public static moe.tochi.osbtk.model.AeLiveSnapshotExport toLiveSnapshot(List<Integer> bytes, AeToLiveSnapshotOptions.Builder options) throws ApiException {
        return toLiveSnapshot(options.bytes(bytes).build());
    }

    /**
     * Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.
     *
     * @param options `AfterEffects.toLiveSnapshot`: a project as live-extraction database rows.
     *
     * @return The rows, the written compositions and the left-out layers
     */
    public static moe.tochi.osbtk.model.AeLiveSnapshotExport toLiveSnapshot(AeToLiveSnapshotOptions options) throws ApiException {
        return new AfterEffectsAPI(configuration()).toLiveSnapshot(new AeToLiveSnapshotRequest()
            .bytes(options.bytes)
            .options(options.options)
            .path(options.path)
            .project(options.project)
            .snapshot(options.snapshot));
    }

    /**
     * Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.
     *
     * @param document The document to serialise.
     *
     * @return The written bytes and loss report
     */
    public static moe.tochi.osbtk.model.AeWriteResult writeAep(AeDocument document) throws ApiException {
        return writeAep(AeWriteDocumentOptions.builder().document(document).build());
    }

    /**
     * Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.
     *
     * @param document The document to serialise.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The written bytes and loss report
     */
    public static moe.tochi.osbtk.model.AeWriteResult writeAep(AeDocument document, AeWriteDocumentOptions.Builder options) throws ApiException {
        return writeAep(options.document(document).build());
    }

    /**
     * Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.
     *
     * @param options `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.
     *
     * @return The written bytes and loss report
     */
    public static moe.tochi.osbtk.model.AeWriteResult writeAep(AeWriteDocumentOptions options) throws ApiException {
        return new AfterEffectsAPI(configuration()).writeAep(new AeWriteDocumentRequest()
            .allowLosses(options.allowLosses)
            .document(options.document)
            .path(options.path));
    }

    /**
     * Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.
     *
     * @param document The document to serialise.
     *
     * @return The written bytes and loss report
     */
    public static moe.tochi.osbtk.model.AeWriteResult writeAepx(AeDocument document) throws ApiException {
        return writeAepx(AeWriteDocumentOptions.builder().document(document).build());
    }

    /**
     * Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.
     *
     * @param document The document to serialise.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The written bytes and loss report
     */
    public static moe.tochi.osbtk.model.AeWriteResult writeAepx(AeDocument document, AeWriteDocumentOptions.Builder options) throws ApiException {
        return writeAepx(options.document(document).build());
    }

    /**
     * Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.
     *
     * @param options `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.
     *
     * @return The written bytes and loss report
     */
    public static moe.tochi.osbtk.model.AeWriteResult writeAepx(AeWriteDocumentOptions options) throws ApiException {
        return new AfterEffectsAPI(configuration()).writeAepx(new AeWriteDocumentRequest()
            .allowLosses(options.allowLosses)
            .document(options.document)
            .path(options.path));
    }
}
