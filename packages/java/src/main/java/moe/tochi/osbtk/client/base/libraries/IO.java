package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.IOAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.ExportOsbRequest;
import moe.tochi.osbtk.model.ExportOsuRequest;
import moe.tochi.osbtk.model.ExportOsuResult;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.ExportStoryboardRequest;
import moe.tochi.osbtk.model.InjectOsuEventsRequest;
import moe.tochi.osbtk.model.IoListEntriesRequest;
import moe.tochi.osbtk.model.IoListEntriesResult;
import moe.tochi.osbtk.model.IoListResult;
import moe.tochi.osbtk.model.IoReadResult;
import moe.tochi.osbtk.model.IoSetModifiedRequest;
import moe.tochi.osbtk.model.IoStat;
import moe.tochi.osbtk.model.IoTransferRequest;
import moe.tochi.osbtk.model.IoWriteRequest;
import moe.tochi.osbtk.model.IoWriteResult;
import moe.tochi.osbtk.model.IoWriteTextRequest;
import moe.tochi.osbtk.model.IoWriteTextResult;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OszExportRequest;
import moe.tochi.osbtk.model.OszImportRequest;
import moe.tochi.osbtk.model.OszManifest;
import moe.tochi.osbtk.model.PathRequest;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.client.ExportOsbOptions;
import moe.tochi.osbtk.client.ExportOsuOptions;
import moe.tochi.osbtk.client.ExportStoryboardOptions;
import moe.tochi.osbtk.client.InjectOsuEventsOptions;
import moe.tochi.osbtk.client.IoListEntriesOptions;
import moe.tochi.osbtk.client.IoSetModifiedOptions;
import moe.tochi.osbtk.client.IoTransferOptions;
import moe.tochi.osbtk.client.IoWriteOptions;
import moe.tochi.osbtk.client.IoWriteTextOptions;
import moe.tochi.osbtk.client.OszExportOptions;
import moe.tochi.osbtk.client.OszImportOptions;
import moe.tochi.osbtk.client.PathOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `IO` base client.
 */
public abstract class IO {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.
     *
     * @param path The input file path.
     *
     * @return The absolute path
     */
    public static String absolute(String path) throws ApiException {
        return absolute(PathOptions.builder().path(path).build());
    }

    /**
     * Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.
     *
     * @param options A request carrying a single file path.
     *
     * @return The absolute path
     */
    public static String absolute(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).absolute(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * Append bytes to a file, creating it when missing.
     *
     * @param path The destination file path.
     * @param content The bytes to write.
     */
    public static void append(String path, List<Integer> content) throws ApiException {
        append(IoWriteOptions.builder().path(path).content(content).build());
    }

    /**
     * Append bytes to a file, creating it when missing.
     *
     * @param options A request to write raw bytes to a file.
     */
    public static void append(IoWriteOptions options) throws ApiException {
        new IOAPI(configuration()).append(new IoWriteRequest()
            .content(options.content)
            .path(options.path));
    }

    /**
     * Append UTF-8 text to a file, creating it when missing.
     *
     * @param path The destination file path.
     * @param content The UTF-8 text to write.
     */
    public static void appendString(String path, String content) throws ApiException {
        appendString(IoWriteTextOptions.builder().path(path).content(content).build());
    }

    /**
     * Append UTF-8 text to a file, creating it when missing.
     *
     * @param options A request to write UTF-8 text to a file.
     */
    public static void appendString(IoWriteTextOptions options) throws ApiException {
        new IOAPI(configuration()).appendString(new IoWriteTextRequest()
            .content(options.content)
            .path(options.path));
    }

    /**
     * Copy a file from one path to another.
     *
     * @param from The source path.
     * @param to The destination path.
     */
    public static void copy(String from, String to) throws ApiException {
        copy(IoTransferOptions.builder().from(from).to(to).build());
    }

    /**
     * Copy a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     */
    public static void copy(IoTransferOptions options) throws ApiException {
        new IOAPI(configuration()).copy(new IoTransferRequest()
            .from(options.from)
            .to(options.to));
    }

    /**
     * Create a directory and any missing parents.
     *
     * @param path The input file path.
     */
    public static void createDirAll(String path) throws ApiException {
        createDirAll(PathOptions.builder().path(path).build());
    }

    /**
     * Create a directory and any missing parents.
     *
     * @param options A request carrying a single file path.
     */
    public static void createDirAll(PathOptions options) throws ApiException {
        new IOAPI(configuration()).createDirAll(new PathRequest()
            .path(options.path));
    }

    /**
     * Detect the host environment the filesystem bridge is running in.
     *
     * @return The detected host environment name
     */
    public static String environment() throws ApiException {
        return new IOAPI(configuration()).environment().getValue();
    }

    /**
     * Whether a path exists.
     *
     * @param path The input file path.
     *
     * @return Whether the path exists
     */
    public static boolean exists(String path) throws ApiException {
        return exists(PathOptions.builder().path(path).build());
    }

    /**
     * Whether a path exists.
     *
     * @param options A request carrying a single file path.
     *
     * @return Whether the path exists
     */
    public static boolean exists(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).exists(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param text The `.osb` storyboard text to re-export.
     *
     * @return The exported `.osb` text
     */
    public static String exportOsb(String text) throws ApiException {
        return exportOsb(ExportOsbOptions.builder().text(text).build());
    }

    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param text The `.osb` storyboard text to re-export.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The exported `.osb` text
     */
    public static String exportOsb(String text, ExportOsbOptions.Builder options) throws ApiException {
        return exportOsb(options.text(text).build());
    }

    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from raw text.
     *
     * @return The exported `.osb` text
     */
    public static String exportOsb(ExportOsbOptions options) throws ApiException {
        return new IOAPI(configuration()).exportOsb(new ExportOsbRequest()
            .exportSettings(options.exportSettings)
            .text(options.text)).getValue();
    }

    /**
     * Serialize a beatmap model back to .osu text.
     *
     * @param beatmap The beatmap to serialize.
     *
     * @return The serialized .osu text
     */
    public static moe.tochi.osbtk.model.ExportOsuResult exportOsu(Beatmap beatmap) throws ApiException {
        return exportOsu(ExportOsuOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Serialize a beatmap model back to .osu text.
     *
     * @param options A request to export a beatmap as `.osu` text.
     *
     * @return The serialized .osu text
     */
    public static moe.tochi.osbtk.model.ExportOsuResult exportOsu(ExportOsuOptions options) throws ApiException {
        return new IOAPI(configuration()).exportOsu(new ExportOsuRequest()
            .beatmap(options.beatmap));
    }

    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param output The output `.osz` path.
     * @param files The files to pack (they are stored under their base names).
     *
     * @return The written archive manifest
     */
    public static moe.tochi.osbtk.model.OszManifest exportOsz(String output, List<String> files) throws ApiException {
        return exportOsz(OszExportOptions.builder().output(output).files(files).build());
    }

    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param options An `.osz` export request.
     *
     * @return The written archive manifest
     */
    public static moe.tochi.osbtk.model.OszManifest exportOsz(OszExportOptions options) throws ApiException {
        return new IOAPI(configuration()).exportOsz(new OszExportRequest()
            .files(options.files)
            .output(options.output));
    }

    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param storyboard The storyboard model to export.
     *
     * @return The exported `.osb` text
     */
    public static String exportStoryboard(Storyboard storyboard) throws ApiException {
        return exportStoryboard(ExportStoryboardOptions.builder().storyboard(storyboard).build());
    }

    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param storyboard The storyboard model to export.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The exported `.osb` text
     */
    public static String exportStoryboard(Storyboard storyboard, ExportStoryboardOptions.Builder options) throws ApiException {
        return exportStoryboard(options.storyboard(storyboard).build());
    }

    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from a storyboard model.
     *
     * @return The exported `.osb` text
     */
    public static String exportStoryboard(ExportStoryboardOptions options) throws ApiException {
        return new IOAPI(configuration()).exportStoryboard(new ExportStoryboardRequest()
            .exportSettings(options.exportSettings)
            .storyboard(options.storyboard)).getValue();
    }

    /**
     * Return the size of a file in bytes.
     *
     * @param path The input file path.
     *
     * @return The file size in bytes
     */
    public static double fileSize(String path) throws ApiException {
        return fileSize(PathOptions.builder().path(path).build());
    }

    /**
     * Return the size of a file in bytes.
     *
     * @param options A request carrying a single file path.
     *
     * @return The file size in bytes
     */
    public static double fileSize(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).fileSize(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * Read a .osb storyboard file and parse it into the typed storyboard model.
     *
     * @param path The input file path.
     *
     * @return The parsed storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard importOsb(String path) throws ApiException {
        return importOsb(PathOptions.builder().path(path).build());
    }

    /**
     * Read a .osb storyboard file and parse it into the typed storyboard model.
     *
     * @param options A request carrying a single file path.
     *
     * @return The parsed storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard importOsb(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).importOsb(new PathRequest()
            .path(options.path));
    }

    /**
     * Read a .osu beatmap file and parse it into the typed beatmap model.
     *
     * @param path The input file path.
     *
     * @return The parsed beatmap
     */
    public static moe.tochi.osbtk.model.Beatmap importOsu(String path) throws ApiException {
        return importOsu(PathOptions.builder().path(path).build());
    }

    /**
     * Read a .osu beatmap file and parse it into the typed beatmap model.
     *
     * @param options A request carrying a single file path.
     *
     * @return The parsed beatmap
     */
    public static moe.tochi.osbtk.model.Beatmap importOsu(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).importOsu(new PathRequest()
            .path(options.path));
    }

    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param path The `.osz` path.
     * @param outputDir The directory to extract into.
     *
     * @return The extracted archive manifest
     */
    public static moe.tochi.osbtk.model.OszManifest importOsz(String path, String outputDir) throws ApiException {
        return importOsz(OszImportOptions.builder().path(path).outputDir(outputDir).build());
    }

    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param options An `.osz` import request.
     *
     * @return The extracted archive manifest
     */
    public static moe.tochi.osbtk.model.OszManifest importOsz(OszImportOptions options) throws ApiException {
        return new IOAPI(configuration()).importOsz(new OszImportRequest()
            .outputDir(options.outputDir)
            .path(options.path));
    }

    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param osu The `.osu` file text.
     * @param storyboard The storyboard whose events are written.
     *
     * @return The `.osu` text with the storyboard events
     */
    public static String injectOsuEvents(String osu, Storyboard storyboard) throws ApiException {
        return injectOsuEvents(InjectOsuEventsOptions.builder().osu(osu).storyboard(storyboard).build());
    }

    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param osu The `.osu` file text.
     * @param storyboard The storyboard whose events are written.
     * @param layers Only the objects on these osu! layers (difficulty-specific layers); every layer when empty.
     *
     * @return The `.osu` text with the storyboard events
     */
    public static String injectOsuEvents(String osu, Storyboard storyboard, List<OsbLayer> layers) throws ApiException {
        return injectOsuEvents(InjectOsuEventsOptions.builder().osu(osu).storyboard(storyboard).layers(layers).build());
    }

    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param osu The `.osu` file text.
     * @param storyboard The storyboard whose events are written.
     * @param layers Only the objects on these osu! layers (difficulty-specific layers); every layer when empty.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The `.osu` text with the storyboard events
     */
    public static String injectOsuEvents(String osu, Storyboard storyboard, List<OsbLayer> layers, InjectOsuEventsOptions.Builder options) throws ApiException {
        return injectOsuEvents(options.osu(osu).storyboard(storyboard).layers(layers).build());
    }

    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param options `IO.injectOsuEvents`: write a storyboard's events into a `.osu` file.
     *
     * @return The `.osu` text with the storyboard events
     */
    public static String injectOsuEvents(InjectOsuEventsOptions options) throws ApiException {
        return new IOAPI(configuration()).injectOsuEvents(new InjectOsuEventsRequest()
            .exportSettings(options.exportSettings)
            .layers(options.layers)
            .osu(options.osu)
            .storyboard(options.storyboard)).getValue();
    }

    /**
     * Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.
     *
     * @return The detected host environment name
     */
    public static String installGlobalHost() throws ApiException {
        return new IOAPI(configuration()).installGlobalHost().getValue();
    }

    /**
     * Whether a path is a directory.
     *
     * @param path The input file path.
     *
     * @return Whether the path is a directory
     */
    public static boolean isDir(String path) throws ApiException {
        return isDir(PathOptions.builder().path(path).build());
    }

    /**
     * Whether a path is a directory.
     *
     * @param options A request carrying a single file path.
     *
     * @return Whether the path is a directory
     */
    public static boolean isDir(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).isDir(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * Whether a path is a regular file.
     *
     * @param path The input file path.
     *
     * @return Whether the path is a file
     */
    public static boolean isFile(String path) throws ApiException {
        return isFile(PathOptions.builder().path(path).build());
    }

    /**
     * Whether a path is a regular file.
     *
     * @param options A request carrying a single file path.
     *
     * @return Whether the path is a file
     */
    public static boolean isFile(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).isFile(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * List a directory's entry names, sorted.
     *
     * @param path The input file path.
     *
     * @return The sorted directory entry names
     */
    public static moe.tochi.osbtk.model.IoListResult list(String path) throws ApiException {
        return list(PathOptions.builder().path(path).build());
    }

    /**
     * List a directory's entry names, sorted.
     *
     * @param options A request carrying a single file path.
     *
     * @return The sorted directory entry names
     */
    public static moe.tochi.osbtk.model.IoListResult list(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).callList(new PathRequest()
            .path(options.path));
    }

    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
     *
     * @param path The directory path.
     *
     * @return The directory entries with their stats
     */
    public static moe.tochi.osbtk.model.IoListEntriesResult listEntries(String path) throws ApiException {
        return listEntries(IoListEntriesOptions.builder().path(path).build());
    }

    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
     *
     * @param path The directory path.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The directory entries with their stats
     */
    public static moe.tochi.osbtk.model.IoListEntriesResult listEntries(String path, IoListEntriesOptions.Builder options) throws ApiException {
        return listEntries(options.path(path).build());
    }

    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
     *
     * @param options A request to list a directory's entries with their stats.
     *
     * @return The directory entries with their stats
     */
    public static moe.tochi.osbtk.model.IoListEntriesResult listEntries(IoListEntriesOptions options) throws ApiException {
        return new IOAPI(configuration()).listEntries(new IoListEntriesRequest()
            .path(options.path)
            .recursive(options.recursive));
    }

    /**
     * Return when a file or directory was last modified, in milliseconds since the Unix epoch.
     *
     * @param path The input file path.
     *
     * @return The modification time in milliseconds since the Unix epoch
     */
    public static double modifiedTime(String path) throws ApiException {
        return modifiedTime(PathOptions.builder().path(path).build());
    }

    /**
     * Return when a file or directory was last modified, in milliseconds since the Unix epoch.
     *
     * @param options A request carrying a single file path.
     *
     * @return The modification time in milliseconds since the Unix epoch
     */
    public static double modifiedTime(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).modifiedTime(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * Read a file into a byte array.
     *
     * @param path The input file path.
     *
     * @return The file's bytes
     */
    public static moe.tochi.osbtk.model.IoReadResult read(String path) throws ApiException {
        return read(PathOptions.builder().path(path).build());
    }

    /**
     * Read a file into a byte array.
     *
     * @param options A request carrying a single file path.
     *
     * @return The file's bytes
     */
    public static moe.tochi.osbtk.model.IoReadResult read(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).read(new PathRequest()
            .path(options.path));
    }

    /**
     * Read a file into a UTF-8 string.
     *
     * @param path The input file path.
     *
     * @return The file's UTF-8 text
     */
    public static String readString(String path) throws ApiException {
        return readString(PathOptions.builder().path(path).build());
    }

    /**
     * Read a file into a UTF-8 string.
     *
     * @param options A request carrying a single file path.
     *
     * @return The file's UTF-8 text
     */
    public static String readString(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).readString(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * Remove an empty directory.
     *
     * @param path The input file path.
     */
    public static void removeDir(String path) throws ApiException {
        removeDir(PathOptions.builder().path(path).build());
    }

    /**
     * Remove an empty directory.
     *
     * @param options A request carrying a single file path.
     */
    public static void removeDir(PathOptions options) throws ApiException {
        new IOAPI(configuration()).removeDir(new PathRequest()
            .path(options.path));
    }

    /**
     * Remove a directory and everything inside it.
     *
     * @param path The input file path.
     */
    public static void removeDirAll(String path) throws ApiException {
        removeDirAll(PathOptions.builder().path(path).build());
    }

    /**
     * Remove a directory and everything inside it.
     *
     * @param options A request carrying a single file path.
     */
    public static void removeDirAll(PathOptions options) throws ApiException {
        new IOAPI(configuration()).removeDirAll(new PathRequest()
            .path(options.path));
    }

    /**
     * Remove a file.
     *
     * @param path The input file path.
     */
    public static void removeFile(String path) throws ApiException {
        removeFile(PathOptions.builder().path(path).build());
    }

    /**
     * Remove a file.
     *
     * @param options A request carrying a single file path.
     */
    public static void removeFile(PathOptions options) throws ApiException {
        new IOAPI(configuration()).removeFile(new PathRequest()
            .path(options.path));
    }

    /**
     * Rename or move a file from one path to another.
     *
     * @param from The source path.
     * @param to The destination path.
     */
    public static void rename(String from, String to) throws ApiException {
        rename(IoTransferOptions.builder().from(from).to(to).build());
    }

    /**
     * Rename or move a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     */
    public static void rename(IoTransferOptions options) throws ApiException {
        new IOAPI(configuration()).rename(new IoTransferRequest()
            .from(options.from)
            .to(options.to));
    }

    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
     *
     * @param path The file path.
     */
    public static void setModifiedTime(String path) throws ApiException {
        setModifiedTime(IoSetModifiedOptions.builder().path(path).build());
    }

    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
     *
     * @param path The file path.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public static void setModifiedTime(String path, IoSetModifiedOptions.Builder options) throws ApiException {
        setModifiedTime(options.path(path).build());
    }

    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
     *
     * @param options A request to set when a file was last modified.
     */
    public static void setModifiedTime(IoSetModifiedOptions options) throws ApiException {
        new IOAPI(configuration()).setModifiedTime(new IoSetModifiedRequest()
            .modifiedMs(options.modifiedMs)
            .path(options.path));
    }

    /**
     * Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.
     *
     * @param path The input file path.
     *
     * @return The path stat
     */
    public static moe.tochi.osbtk.model.IoStat stat(String path) throws ApiException {
        return stat(PathOptions.builder().path(path).build());
    }

    /**
     * Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.
     *
     * @param options A request carrying a single file path.
     *
     * @return The path stat
     */
    public static moe.tochi.osbtk.model.IoStat stat(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).stat(new PathRequest()
            .path(options.path));
    }

    /**
     * Create a file when it is missing, then set its modification time to now.
     *
     * @param path The input file path.
     */
    public static void touch(String path) throws ApiException {
        touch(PathOptions.builder().path(path).build());
    }

    /**
     * Create a file when it is missing, then set its modification time to now.
     *
     * @param options A request carrying a single file path.
     */
    public static void touch(PathOptions options) throws ApiException {
        new IOAPI(configuration()).touch(new PathRequest()
            .path(options.path));
    }

    /**
     * Write bytes to a file and return whether the content was written, the written content and resolved path.
     *
     * @param path The destination file path.
     * @param content The bytes to write.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult write(String path, List<Integer> content) throws ApiException {
        return write(IoWriteOptions.builder().path(path).content(content).build());
    }

    /**
     * Write bytes to a file and return whether the content was written, the written content and resolved path.
     *
     * @param options A request to write raw bytes to a file.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult write(IoWriteOptions options) throws ApiException {
        return new IOAPI(configuration()).write(new IoWriteRequest()
            .content(options.content)
            .path(options.path));
    }

    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
     *
     * @param path The destination file path.
     * @param content The UTF-8 text to write.
     *
     * @return The written text, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteTextResult writeString(String path, String content) throws ApiException {
        return writeString(IoWriteTextOptions.builder().path(path).content(content).build());
    }

    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @return The written text, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteTextResult writeString(IoWriteTextOptions options) throws ApiException {
        return new IOAPI(configuration()).writeString(new IoWriteTextRequest()
            .content(options.content)
            .path(options.path));
    }
}
