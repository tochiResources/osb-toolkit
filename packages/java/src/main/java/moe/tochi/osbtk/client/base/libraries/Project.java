package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ProjectAPI;
import moe.tochi.osbtk.model.AeLiveSnapshot;
import moe.tochi.osbtk.model.ArchiveEntry;
import moe.tochi.osbtk.model.ArchiveFile;
import moe.tochi.osbtk.model.ProjectArchive;
import moe.tochi.osbtk.model.ProjectArchiveEntries;
import moe.tochi.osbtk.model.ProjectArchiveListing;
import moe.tochi.osbtk.model.ProjectBytesRequest;
import moe.tochi.osbtk.model.ProjectClearDataRequest;
import moe.tochi.osbtk.model.ProjectClearDataResult;
import moe.tochi.osbtk.model.ProjectFolderRequest;
import moe.tochi.osbtk.model.ProjectInfo;
import moe.tochi.osbtk.model.ProjectManifest;
import moe.tochi.osbtk.model.ProjectManifestRequest;
import moe.tochi.osbtk.model.ProjectPackFolderRequest;
import moe.tochi.osbtk.model.ProjectPackRequest;
import moe.tochi.osbtk.model.ProjectSetExtensionRequest;
import moe.tochi.osbtk.model.ProjectUnpackFolderRequest;
import moe.tochi.osbtk.model.TextRequest;
import moe.tochi.osbtk.client.ProjectBytesOptions;
import moe.tochi.osbtk.client.ProjectClearDataOptions;
import moe.tochi.osbtk.client.ProjectFolderOptions;
import moe.tochi.osbtk.client.ProjectManifestOptions;
import moe.tochi.osbtk.client.ProjectPackFolderOptions;
import moe.tochi.osbtk.client.ProjectPackOptions;
import moe.tochi.osbtk.client.ProjectSetExtensionOptions;
import moe.tochi.osbtk.client.ProjectUnpackFolderOptions;
import moe.tochi.osbtk.client.TextRequestOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Project` base client.
 */
public abstract class Project {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.
     *
     * @param root The project root.
     *
     * @return What was removed
     */
    public static moe.tochi.osbtk.model.ProjectClearDataResult clearData(String root) throws ApiException {
        return clearData(ProjectClearDataOptions.builder().root(root).build());
    }

    /**
     * Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.
     *
     * @param root The project root.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return What was removed
     */
    public static moe.tochi.osbtk.model.ProjectClearDataResult clearData(String root, ProjectClearDataOptions.Builder options) throws ApiException {
        return clearData(options.root(root).build());
    }

    /**
     * Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.
     *
     * @param options `Project.clearData`: a project folder and the tables whose rows stay.
     *
     * @return What was removed
     */
    public static moe.tochi.osbtk.model.ProjectClearDataResult clearData(ProjectClearDataOptions options) throws ApiException {
        return new ProjectAPI(configuration()).clearData(new ProjectClearDataRequest()
            .keep(options.keep)
            .manifestFile(options.manifestFile)
            .root(options.root));
    }

    /**
     * List a project archive's entries without extracting them.
     *
     * @param bytes The archive bytes.
     *
     * @return The entries
     */
    public static moe.tochi.osbtk.model.ProjectArchiveListing list(List<Integer> bytes) throws ApiException {
        return list(ProjectBytesOptions.builder().bytes(bytes).build());
    }

    /**
     * List a project archive's entries without extracting them.
     *
     * @param options An archive's bytes.
     *
     * @return The entries
     */
    public static moe.tochi.osbtk.model.ProjectArchiveListing list(ProjectBytesOptions options) throws ApiException {
        return new ProjectAPI(configuration()).callList(new ProjectBytesRequest()
            .bytes(options.bytes));
    }

    /**
     * Open a project folder: its manifest, asset files and whether its database exists.
     *
     * @param root The project root.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.ProjectInfo open(String root) throws ApiException {
        return open(ProjectFolderOptions.builder().root(root).build());
    }

    /**
     * Open a project folder: its manifest, asset files and whether its database exists.
     *
     * @param root The project root.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.ProjectInfo open(String root, ProjectFolderOptions.Builder options) throws ApiException {
        return open(options.root(root).build());
    }

    /**
     * Open a project folder: its manifest, asset files and whether its database exists.
     *
     * @param options A project folder.
     *
     * @return The project
     */
    public static moe.tochi.osbtk.model.ProjectInfo open(ProjectFolderOptions options) throws ApiException {
        return new ProjectAPI(configuration()).open(new ProjectFolderRequest()
            .manifestFile(options.manifestFile)
            .root(options.root));
    }

    /**
     * Pack files into a gzipped project archive.
     *
     * @param entries The files to archive.
     *
     * @return The archive
     */
    public static moe.tochi.osbtk.model.ProjectArchive pack(List<ArchiveEntry> entries) throws ApiException {
        return pack(ProjectPackOptions.builder().entries(entries).build());
    }

    /**
     * Pack files into a gzipped project archive.
     *
     * @param entries The files to archive.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The archive
     */
    public static moe.tochi.osbtk.model.ProjectArchive pack(List<ArchiveEntry> entries, ProjectPackOptions.Builder options) throws ApiException {
        return pack(options.entries(entries).build());
    }

    /**
     * Pack files into a gzipped project archive.
     *
     * @param options `Project.pack`: archive entries.
     *
     * @return The archive
     */
    public static moe.tochi.osbtk.model.ProjectArchive pack(ProjectPackOptions options) throws ApiException {
        return new ProjectAPI(configuration()).pack(new ProjectPackRequest()
            .entries(options.entries)
            .level(options.level));
    }

    /**
     * Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
     *
     * @param root The project root.
     *
     * @return The archive
     */
    public static moe.tochi.osbtk.model.ProjectArchive packFolder(String root) throws ApiException {
        return packFolder(ProjectPackFolderOptions.builder().root(root).build());
    }

    /**
     * Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
     *
     * @param root The project root.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The archive
     */
    public static moe.tochi.osbtk.model.ProjectArchive packFolder(String root, ProjectPackFolderOptions.Builder options) throws ApiException {
        return packFolder(options.root(root).build());
    }

    /**
     * Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
     *
     * @param options `Project.packFolder`.
     *
     * @return The archive
     */
    public static moe.tochi.osbtk.model.ProjectArchive packFolder(ProjectPackFolderOptions options) throws ApiException {
        return new ProjectAPI(configuration()).packFolder(new ProjectPackFolderRequest()
            .extraEntries(options.extraEntries)
            .extraFiles(options.extraFiles)
            .level(options.level)
            .manifestFile(options.manifestFile)
            .output(options.output)
            .root(options.root));
    }

    /**
     * Parse project manifest YAML; unknown fields are kept verbatim.
     *
     * @param text The text payload.
     *
     * @return The manifest
     */
    public static moe.tochi.osbtk.model.ProjectManifest parseManifest(String text) throws ApiException {
        return parseManifest(TextRequestOptions.builder().text(text).build());
    }

    /**
     * Parse project manifest YAML; unknown fields are kept verbatim.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @return The manifest
     */
    public static moe.tochi.osbtk.model.ProjectManifest parseManifest(TextRequestOptions options) throws ApiException {
        return new ProjectAPI(configuration()).parseManifest(new TextRequest()
            .text(options.text));
    }

    /**
     * Set (or with `null` remove) an adapter's data in a manifest's `extensions`.
     *
     * @param manifest The manifest.
     * @param adapterId The adapter id.
     * @param value The adapter's data (`null` removes it).
     *
     * @return The manifest
     */
    public static moe.tochi.osbtk.model.ProjectManifest setExtension(ProjectManifest manifest, String adapterId, Object value) throws ApiException {
        return setExtension(ProjectSetExtensionOptions.builder().manifest(manifest).adapterId(adapterId).value(value).build());
    }

    /**
     * Set (or with `null` remove) an adapter's data in a manifest's `extensions`.
     *
     * @param options `Project.setExtension`.
     *
     * @return The manifest
     */
    public static moe.tochi.osbtk.model.ProjectManifest setExtension(ProjectSetExtensionOptions options) throws ApiException {
        return new ProjectAPI(configuration()).setExtension(new ProjectSetExtensionRequest()
            .adapterId(options.adapterId)
            .manifest(options.manifest)
            .value(options.value));
    }

    /**
     * Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
     *
     * @param root The project root.
     *
     * @return The rows
     */
    public static moe.tochi.osbtk.model.AeLiveSnapshot snapshotAe(String root) throws ApiException {
        return snapshotAe(ProjectFolderOptions.builder().root(root).build());
    }

    /**
     * Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
     *
     * @param root The project root.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The rows
     */
    public static moe.tochi.osbtk.model.AeLiveSnapshot snapshotAe(String root, ProjectFolderOptions.Builder options) throws ApiException {
        return snapshotAe(options.root(root).build());
    }

    /**
     * Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
     *
     * @param options A project folder.
     *
     * @return The rows
     */
    public static moe.tochi.osbtk.model.AeLiveSnapshot snapshotAe(ProjectFolderOptions options) throws ApiException {
        return new ProjectAPI(configuration()).snapshotAe(new ProjectFolderRequest()
            .manifestFile(options.manifestFile)
            .root(options.root));
    }

    /**
     * Unpack a project archive's files (unsafe paths are rejected).
     *
     * @param bytes The archive bytes.
     *
     * @return The files
     */
    public static moe.tochi.osbtk.model.ProjectArchiveEntries unpack(List<Integer> bytes) throws ApiException {
        return unpack(ProjectBytesOptions.builder().bytes(bytes).build());
    }

    /**
     * Unpack a project archive's files (unsafe paths are rejected).
     *
     * @param options An archive's bytes.
     *
     * @return The files
     */
    public static moe.tochi.osbtk.model.ProjectArchiveEntries unpack(ProjectBytesOptions options) throws ApiException {
        return new ProjectAPI(configuration()).unpack(new ProjectBytesRequest()
            .bytes(options.bytes));
    }

    /**
     * Extract a project archive (bytes or file) into a folder and return its manifest.
     *
     * @param target The folder to extract into.
     *
     * @return The manifest
     */
    public static moe.tochi.osbtk.model.ProjectManifest unpackFolder(String target) throws ApiException {
        return unpackFolder(ProjectUnpackFolderOptions.builder().target(target).build());
    }

    /**
     * Extract a project archive (bytes or file) into a folder and return its manifest.
     *
     * @param target The folder to extract into.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The manifest
     */
    public static moe.tochi.osbtk.model.ProjectManifest unpackFolder(String target, ProjectUnpackFolderOptions.Builder options) throws ApiException {
        return unpackFolder(options.target(target).build());
    }

    /**
     * Extract a project archive (bytes or file) into a folder and return its manifest.
     *
     * @param options `Project.unpackFolder`.
     *
     * @return The manifest
     */
    public static moe.tochi.osbtk.model.ProjectManifest unpackFolder(ProjectUnpackFolderOptions options) throws ApiException {
        return new ProjectAPI(configuration()).unpackFolder(new ProjectUnpackFolderRequest()
            .bytes(options.bytes)
            .manifestFile(options.manifestFile)
            .path(options.path)
            .target(options.target));
    }

    /**
     * Write a project manifest as YAML.
     *
     * @param manifest The manifest.
     *
     * @return The YAML
     */
    public static String writeManifest(ProjectManifest manifest) throws ApiException {
        return writeManifest(ProjectManifestOptions.builder().manifest(manifest).build());
    }

    /**
     * Write a project manifest as YAML.
     *
     * @param options A manifest.
     *
     * @return The YAML
     */
    public static String writeManifest(ProjectManifestOptions options) throws ApiException {
        return new ProjectAPI(configuration()).writeManifest(new ProjectManifestRequest()
            .manifest(options.manifest)).getValue();
    }
}
