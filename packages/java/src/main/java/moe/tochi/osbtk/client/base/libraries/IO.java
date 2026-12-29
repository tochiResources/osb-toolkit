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
import moe.tochi.osbtk.model.ImportOsbRequest;
import moe.tochi.osbtk.model.InjectOsuEventsRequest;
import moe.tochi.osbtk.model.IoBlob;
import moe.tochi.osbtk.model.IoBuffer;
import moe.tochi.osbtk.model.IoCreateTempDirRequest;
import moe.tochi.osbtk.model.IoListEntriesRequest;
import moe.tochi.osbtk.model.IoListEntriesResult;
import moe.tochi.osbtk.model.IoListResult;
import moe.tochi.osbtk.model.IoPickResult;
import moe.tochi.osbtk.model.IoPickerFilter;
import moe.tochi.osbtk.model.IoPickerRequest;
import moe.tochi.osbtk.model.IoReadResult;
import moe.tochi.osbtk.model.IoReadStreamChunkRequest;
import moe.tochi.osbtk.model.IoSetModifiedRequest;
import moe.tochi.osbtk.model.IoStat;
import moe.tochi.osbtk.model.IoStreamChunk;
import moe.tochi.osbtk.model.IoStreamHandle;
import moe.tochi.osbtk.model.IoStreamIdRequest;
import moe.tochi.osbtk.model.IoTempPathRequest;
import moe.tochi.osbtk.model.IoTransferRequest;
import moe.tochi.osbtk.model.IoWriteBlobRequest;
import moe.tochi.osbtk.model.IoWriteBufferRequest;
import moe.tochi.osbtk.model.IoWriteRequest;
import moe.tochi.osbtk.model.IoWriteResult;
import moe.tochi.osbtk.model.IoWriteStreamChunkRequest;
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
import moe.tochi.osbtk.client.ImportOsbOptions;
import moe.tochi.osbtk.client.InjectOsuEventsOptions;
import moe.tochi.osbtk.client.IoCreateTempDirOptions;
import moe.tochi.osbtk.client.IoListEntriesOptions;
import moe.tochi.osbtk.client.IoPickerOptions;
import moe.tochi.osbtk.client.IoReadStreamChunkOptions;
import moe.tochi.osbtk.client.IoSetModifiedOptions;
import moe.tochi.osbtk.client.IoStreamIdOptions;
import moe.tochi.osbtk.client.IoTempPathOptions;
import moe.tochi.osbtk.client.IoTransferOptions;
import moe.tochi.osbtk.client.IoWriteBlobOptions;
import moe.tochi.osbtk.client.IoWriteBufferOptions;
import moe.tochi.osbtk.client.IoWriteOptions;
import moe.tochi.osbtk.client.IoWriteStreamChunkOptions;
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
     * Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.
     *
     * @param path The input file path.
     *
     * @return The absolute path
     */
    public static String absoluteSync(String path) throws ApiException {
        return absoluteSync(PathOptions.builder().path(path).build());
    }

    /**
     * Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.
     *
     * @param options A request carrying a single file path.
     *
     * @return The absolute path
     */
    public static String absoluteSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).absoluteSync(new PathRequest()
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
     * Append a binary payload to a file, creating it when missing.
     *
     * @param path The destination file path.
     * @param blob The blob to write.
     */
    public static void appendBlob(String path, IoBlob blob) throws ApiException {
        appendBlob(IoWriteBlobOptions.builder().path(path).blob(blob).build());
    }

    /**
     * Append a binary payload to a file, creating it when missing.
     *
     * @param options A request to write or append a blob to a file.
     */
    public static void appendBlob(IoWriteBlobOptions options) throws ApiException {
        new IOAPI(configuration()).appendBlob(new IoWriteBlobRequest()
            .blob(options.blob)
            .path(options.path));
    }

    /**
     * Append a binary payload to a file, creating it when missing. Synchronous variant of `IO.appendBlob`.
     *
     * @param path The destination file path.
     * @param blob The blob to write.
     */
    public static void appendBlobSync(String path, IoBlob blob) throws ApiException {
        appendBlobSync(IoWriteBlobOptions.builder().path(path).blob(blob).build());
    }

    /**
     * Append a binary payload to a file, creating it when missing. Synchronous variant of `IO.appendBlob`.
     *
     * @param options A request to write or append a blob to a file.
     */
    public static void appendBlobSync(IoWriteBlobOptions options) throws ApiException {
        new IOAPI(configuration()).appendBlobSync(new IoWriteBlobRequest()
            .blob(options.blob)
            .path(options.path));
    }

    /**
     * Append a byte buffer to a file, creating it when missing.
     *
     * @param path The destination file path.
     * @param buffer The buffer to write.
     */
    public static void appendBuffer(String path, IoBuffer buffer) throws ApiException {
        appendBuffer(IoWriteBufferOptions.builder().path(path).buffer(buffer).build());
    }

    /**
     * Append a byte buffer to a file, creating it when missing.
     *
     * @param options A request to write or append a byte buffer to a file.
     */
    public static void appendBuffer(IoWriteBufferOptions options) throws ApiException {
        new IOAPI(configuration()).appendBuffer(new IoWriteBufferRequest()
            .buffer(options.buffer)
            .path(options.path));
    }

    /**
     * Append a byte buffer to a file, creating it when missing. Synchronous variant of `IO.appendBuffer`.
     *
     * @param path The destination file path.
     * @param buffer The buffer to write.
     */
    public static void appendBufferSync(String path, IoBuffer buffer) throws ApiException {
        appendBufferSync(IoWriteBufferOptions.builder().path(path).buffer(buffer).build());
    }

    /**
     * Append a byte buffer to a file, creating it when missing. Synchronous variant of `IO.appendBuffer`.
     *
     * @param options A request to write or append a byte buffer to a file.
     */
    public static void appendBufferSync(IoWriteBufferOptions options) throws ApiException {
        new IOAPI(configuration()).appendBufferSync(new IoWriteBufferRequest()
            .buffer(options.buffer)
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
     * Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.
     *
     * @param path The destination file path.
     * @param content The UTF-8 text to write.
     */
    public static void appendStringSync(String path, String content) throws ApiException {
        appendStringSync(IoWriteTextOptions.builder().path(path).content(content).build());
    }

    /**
     * Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.
     *
     * @param options A request to write UTF-8 text to a file.
     */
    public static void appendStringSync(IoWriteTextOptions options) throws ApiException {
        new IOAPI(configuration()).appendStringSync(new IoWriteTextRequest()
            .content(options.content)
            .path(options.path));
    }

    /**
     * Append bytes to a file, creating it when missing. Synchronous variant of `IO.append`.
     *
     * @param path The destination file path.
     * @param content The bytes to write.
     */
    public static void appendSync(String path, List<Integer> content) throws ApiException {
        appendSync(IoWriteOptions.builder().path(path).content(content).build());
    }

    /**
     * Append bytes to a file, creating it when missing. Synchronous variant of `IO.append`.
     *
     * @param options A request to write raw bytes to a file.
     */
    public static void appendSync(IoWriteOptions options) throws ApiException {
        new IOAPI(configuration()).appendSync(new IoWriteRequest()
            .content(options.content)
            .path(options.path));
    }

    /**
     * Close and discard any open stream session without persisting a write stream's bytes.
     *
     * @param id The stream session id.
     */
    public static void cancelStream(String id) throws ApiException {
        cancelStream(IoStreamIdOptions.builder().id(id).build());
    }

    /**
     * Close and discard any open stream session without persisting a write stream's bytes.
     *
     * @param options A request naming an open stream session.
     */
    public static void cancelStream(IoStreamIdOptions options) throws ApiException {
        new IOAPI(configuration()).cancelStream(new IoStreamIdRequest()
            .id(options.id));
    }

    /**
     * Close and discard any open stream session without persisting a write stream's bytes. Synchronous variant of `IO.cancelStream`.
     *
     * @param id The stream session id.
     */
    public static void cancelStreamSync(String id) throws ApiException {
        cancelStreamSync(IoStreamIdOptions.builder().id(id).build());
    }

    /**
     * Close and discard any open stream session without persisting a write stream's bytes. Synchronous variant of `IO.cancelStream`.
     *
     * @param options A request naming an open stream session.
     */
    public static void cancelStreamSync(IoStreamIdOptions options) throws ApiException {
        new IOAPI(configuration()).cancelStreamSync(new IoStreamIdRequest()
            .id(options.id));
    }

    /**
     * Close and release an open read stream session.
     *
     * @param id The stream session id.
     */
    public static void closeReadStream(String id) throws ApiException {
        closeReadStream(IoStreamIdOptions.builder().id(id).build());
    }

    /**
     * Close and release an open read stream session.
     *
     * @param options A request naming an open stream session.
     */
    public static void closeReadStream(IoStreamIdOptions options) throws ApiException {
        new IOAPI(configuration()).closeReadStream(new IoStreamIdRequest()
            .id(options.id));
    }

    /**
     * Close and release an open read stream session. Synchronous variant of `IO.closeReadStream`.
     *
     * @param id The stream session id.
     */
    public static void closeReadStreamSync(String id) throws ApiException {
        closeReadStreamSync(IoStreamIdOptions.builder().id(id).build());
    }

    /**
     * Close and release an open read stream session. Synchronous variant of `IO.closeReadStream`.
     *
     * @param options A request naming an open stream session.
     */
    public static void closeReadStreamSync(IoStreamIdOptions options) throws ApiException {
        new IOAPI(configuration()).closeReadStreamSync(new IoStreamIdRequest()
            .id(options.id));
    }

    /**
     * Close an open write stream, persisting its bytes and returning the write result.
     *
     * @param id The stream session id.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult closeWriteStream(String id) throws ApiException {
        return closeWriteStream(IoStreamIdOptions.builder().id(id).build());
    }

    /**
     * Close an open write stream, persisting its bytes and returning the write result.
     *
     * @param options A request naming an open stream session.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult closeWriteStream(IoStreamIdOptions options) throws ApiException {
        return new IOAPI(configuration()).closeWriteStream(new IoStreamIdRequest()
            .id(options.id));
    }

    /**
     * Close an open write stream, persisting its bytes and returning the write result. Synchronous variant of `IO.closeWriteStream`.
     *
     * @param id The stream session id.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult closeWriteStreamSync(String id) throws ApiException {
        return closeWriteStreamSync(IoStreamIdOptions.builder().id(id).build());
    }

    /**
     * Close an open write stream, persisting its bytes and returning the write result. Synchronous variant of `IO.closeWriteStream`.
     *
     * @param options A request naming an open stream session.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult closeWriteStreamSync(IoStreamIdOptions options) throws ApiException {
        return new IOAPI(configuration()).closeWriteStreamSync(new IoStreamIdRequest()
            .id(options.id));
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
     * Copy a file from one path to another. Synchronous variant of `IO.copy`.
     *
     * @param from The source path.
     * @param to The destination path.
     */
    public static void copySync(String from, String to) throws ApiException {
        copySync(IoTransferOptions.builder().from(from).to(to).build());
    }

    /**
     * Copy a file from one path to another. Synchronous variant of `IO.copy`.
     *
     * @param options A request to copy or rename a path.
     */
    public static void copySync(IoTransferOptions options) throws ApiException {
        new IOAPI(configuration()).copySync(new IoTransferRequest()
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
     * Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.
     *
     * @param path The input file path.
     */
    public static void createDirAllSync(String path) throws ApiException {
        createDirAllSync(PathOptions.builder().path(path).build());
    }

    /**
     * Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.
     *
     * @param options A request carrying a single file path.
     */
    public static void createDirAllSync(PathOptions options) throws ApiException {
        new IOAPI(configuration()).createDirAllSync(new PathRequest()
            .path(options.path));
    }

    /**
     * Create and return a unique temporary directory inside the temporary directory.
     *
     * @return The created temporary directory path
     */
    public static String createTempDir() throws ApiException {
        return createTempDir(IoCreateTempDirOptions.builder().build());
    }

    /**
     * Create and return a unique temporary directory inside the temporary directory.
     *
     * @param prefix The directory-name prefix (default `osbtk`).
     *
     * @return The created temporary directory path
     */
    public static String createTempDir(String prefix) throws ApiException {
        return createTempDir(IoCreateTempDirOptions.builder().prefix(prefix).build());
    }

    /**
     * Create and return a unique temporary directory inside the temporary directory.
     *
     * @param options A request to create a unique temporary directory.
     *
     * @return The created temporary directory path
     */
    public static String createTempDir(IoCreateTempDirOptions options) throws ApiException {
        return new IOAPI(configuration()).createTempDir(new IoCreateTempDirRequest()
            .prefix(options.prefix)).getValue();
    }

    /**
     * Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.
     *
     * @return The created temporary directory path
     */
    public static String createTempDirSync() throws ApiException {
        return createTempDirSync(IoCreateTempDirOptions.builder().build());
    }

    /**
     * Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.
     *
     * @param prefix The directory-name prefix (default `osbtk`).
     *
     * @return The created temporary directory path
     */
    public static String createTempDirSync(String prefix) throws ApiException {
        return createTempDirSync(IoCreateTempDirOptions.builder().prefix(prefix).build());
    }

    /**
     * Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.
     *
     * @param options A request to create a unique temporary directory.
     *
     * @return The created temporary directory path
     */
    public static String createTempDirSync(IoCreateTempDirOptions options) throws ApiException {
        return new IOAPI(configuration()).createTempDirSync(new IoCreateTempDirRequest()
            .prefix(options.prefix)).getValue();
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
     * Detect the host environment the filesystem bridge is running in. Synchronous variant of `IO.environment`.
     *
     * @return The detected host environment name
     */
    public static String environmentSync() throws ApiException {
        return new IOAPI(configuration()).environmentSync().getValue();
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
     * Whether a path exists. Synchronous variant of `IO.exists`.
     *
     * @param path The input file path.
     *
     * @return Whether the path exists
     */
    public static boolean existsSync(String path) throws ApiException {
        return existsSync(PathOptions.builder().path(path).build());
    }

    /**
     * Whether a path exists. Synchronous variant of `IO.exists`.
     *
     * @param options A request carrying a single file path.
     *
     * @return Whether the path exists
     */
    public static boolean existsSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).existsSync(new PathRequest()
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
     * Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.
     *
     * @param path The input file path.
     *
     * @return The file size in bytes
     */
    public static double fileSizeSync(String path) throws ApiException {
        return fileSizeSync(PathOptions.builder().path(path).build());
    }

    /**
     * Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.
     *
     * @param options A request carrying a single file path.
     *
     * @return The file size in bytes
     */
    public static double fileSizeSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).fileSizeSync(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * Read a .osb storyboard file and parse it into the typed storyboard model.
     *
     * @param path The `.osb` file path.
     *
     * @return The parsed storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard importOsb(String path) throws ApiException {
        return importOsb(ImportOsbOptions.builder().path(path).build());
    }

    /**
     * Read a .osb storyboard file and parse it into the typed storyboard model.
     *
     * @param path The `.osb` file path.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The parsed storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard importOsb(String path, ImportOsbOptions.Builder options) throws ApiException {
        return importOsb(options.path(path).build());
    }

    /**
     * Read a .osb storyboard file and parse it into the typed storyboard model.
     *
     * @param options A request importing an `.osb` file from disk.
     *
     * @return The parsed storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard importOsb(ImportOsbOptions options) throws ApiException {
        return new IOAPI(configuration()).importOsb(new ImportOsbRequest()
            .detectLoops(options.detectLoops)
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
     * Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment. Synchronous variant of `IO.installGlobalHost`.
     *
     * @return The detected host environment name
     */
    public static String installGlobalHostSync() throws ApiException {
        return new IOAPI(configuration()).installGlobalHostSync().getValue();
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
     * Whether a path is a directory. Synchronous variant of `IO.isDir`.
     *
     * @param path The input file path.
     *
     * @return Whether the path is a directory
     */
    public static boolean isDirSync(String path) throws ApiException {
        return isDirSync(PathOptions.builder().path(path).build());
    }

    /**
     * Whether a path is a directory. Synchronous variant of `IO.isDir`.
     *
     * @param options A request carrying a single file path.
     *
     * @return Whether the path is a directory
     */
    public static boolean isDirSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).isDirSync(new PathRequest()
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
     * Whether a path is a regular file. Synchronous variant of `IO.isFile`.
     *
     * @param path The input file path.
     *
     * @return Whether the path is a file
     */
    public static boolean isFileSync(String path) throws ApiException {
        return isFileSync(PathOptions.builder().path(path).build());
    }

    /**
     * Whether a path is a regular file. Synchronous variant of `IO.isFile`.
     *
     * @param options A request carrying a single file path.
     *
     * @return Whether the path is a file
     */
    public static boolean isFileSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).isFileSync(new PathRequest()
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
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.
     *
     * @param path The directory path.
     *
     * @return The directory entries with their stats
     */
    public static moe.tochi.osbtk.model.IoListEntriesResult listEntriesSync(String path) throws ApiException {
        return listEntriesSync(IoListEntriesOptions.builder().path(path).build());
    }

    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.
     *
     * @param path The directory path.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The directory entries with their stats
     */
    public static moe.tochi.osbtk.model.IoListEntriesResult listEntriesSync(String path, IoListEntriesOptions.Builder options) throws ApiException {
        return listEntriesSync(options.path(path).build());
    }

    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.
     *
     * @param options A request to list a directory's entries with their stats.
     *
     * @return The directory entries with their stats
     */
    public static moe.tochi.osbtk.model.IoListEntriesResult listEntriesSync(IoListEntriesOptions options) throws ApiException {
        return new IOAPI(configuration()).listEntriesSync(new IoListEntriesRequest()
            .path(options.path)
            .recursive(options.recursive));
    }

    /**
     * List a directory's entry names, sorted. Synchronous variant of `IO.list`.
     *
     * @param path The input file path.
     *
     * @return The sorted directory entry names
     */
    public static moe.tochi.osbtk.model.IoListResult listSync(String path) throws ApiException {
        return listSync(PathOptions.builder().path(path).build());
    }

    /**
     * List a directory's entry names, sorted. Synchronous variant of `IO.list`.
     *
     * @param options A request carrying a single file path.
     *
     * @return The sorted directory entry names
     */
    public static moe.tochi.osbtk.model.IoListResult listSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).listSync(new PathRequest()
            .path(options.path));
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
     * Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.
     *
     * @param path The input file path.
     *
     * @return The modification time in milliseconds since the Unix epoch
     */
    public static double modifiedTimeSync(String path) throws ApiException {
        return modifiedTimeSync(PathOptions.builder().path(path).build());
    }

    /**
     * Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.
     *
     * @param options A request carrying a single file path.
     *
     * @return The modification time in milliseconds since the Unix epoch
     */
    public static double modifiedTimeSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).modifiedTimeSync(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * Open a chunked read stream over a file and return its session handle.
     *
     * @param path The input file path.
     *
     * @return The opened stream session handle
     */
    public static moe.tochi.osbtk.model.IoStreamHandle openReadStream(String path) throws ApiException {
        return openReadStream(PathOptions.builder().path(path).build());
    }

    /**
     * Open a chunked read stream over a file and return its session handle.
     *
     * @param options A request carrying a single file path.
     *
     * @return The opened stream session handle
     */
    public static moe.tochi.osbtk.model.IoStreamHandle openReadStream(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).openReadStream(new PathRequest()
            .path(options.path));
    }

    /**
     * Open a chunked read stream over a file and return its session handle. Synchronous variant of `IO.openReadStream`.
     *
     * @param path The input file path.
     *
     * @return The opened stream session handle
     */
    public static moe.tochi.osbtk.model.IoStreamHandle openReadStreamSync(String path) throws ApiException {
        return openReadStreamSync(PathOptions.builder().path(path).build());
    }

    /**
     * Open a chunked read stream over a file and return its session handle. Synchronous variant of `IO.openReadStream`.
     *
     * @param options A request carrying a single file path.
     *
     * @return The opened stream session handle
     */
    public static moe.tochi.osbtk.model.IoStreamHandle openReadStreamSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).openReadStreamSync(new PathRequest()
            .path(options.path));
    }

    /**
     * Open a chunked write stream targeting a file and return its session handle.
     *
     * @param path The input file path.
     *
     * @return The opened stream session handle
     */
    public static moe.tochi.osbtk.model.IoStreamHandle openWriteStream(String path) throws ApiException {
        return openWriteStream(PathOptions.builder().path(path).build());
    }

    /**
     * Open a chunked write stream targeting a file and return its session handle.
     *
     * @param options A request carrying a single file path.
     *
     * @return The opened stream session handle
     */
    public static moe.tochi.osbtk.model.IoStreamHandle openWriteStream(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).openWriteStream(new PathRequest()
            .path(options.path));
    }

    /**
     * Open a chunked write stream targeting a file and return its session handle. Synchronous variant of `IO.openWriteStream`.
     *
     * @param path The input file path.
     *
     * @return The opened stream session handle
     */
    public static moe.tochi.osbtk.model.IoStreamHandle openWriteStreamSync(String path) throws ApiException {
        return openWriteStreamSync(PathOptions.builder().path(path).build());
    }

    /**
     * Open a chunked write stream targeting a file and return its session handle. Synchronous variant of `IO.openWriteStream`.
     *
     * @param options A request carrying a single file path.
     *
     * @return The opened stream session handle
     */
    public static moe.tochi.osbtk.model.IoStreamHandle openWriteStreamSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).openWriteStreamSync(new PathRequest()
            .path(options.path));
    }

    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @return The chosen file paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFile() throws ApiException {
        return pickFile(IoPickerOptions.builder().build());
    }

    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @return The chosen file paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFile(List<IoPickerFilter> filters) throws ApiException {
        return pickFile(IoPickerOptions.builder().filters(filters).build());
    }

    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The chosen file paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFile(List<IoPickerFilter> filters, IoPickerOptions.Builder options) throws ApiException {
        return pickFile(options.filters(filters).build());
    }

    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @return The chosen file paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFile(IoPickerOptions options) throws ApiException {
        return new IOAPI(configuration()).pickFile(new IoPickerRequest()
            .filters(options.filters)
            .initialDirectory(options.initialDirectory)
            .suggestedName(options.suggestedName)
            .title(options.title));
    }

    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
     *
     * @return The chosen file paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFileSync() throws ApiException {
        return pickFileSync(IoPickerOptions.builder().build());
    }

    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @return The chosen file paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFileSync(List<IoPickerFilter> filters) throws ApiException {
        return pickFileSync(IoPickerOptions.builder().filters(filters).build());
    }

    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The chosen file paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFileSync(List<IoPickerFilter> filters, IoPickerOptions.Builder options) throws ApiException {
        return pickFileSync(options.filters(filters).build());
    }

    /**
     * Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @return The chosen file paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFileSync(IoPickerOptions options) throws ApiException {
        return new IOAPI(configuration()).pickFileSync(new IoPickerRequest()
            .filters(options.filters)
            .initialDirectory(options.initialDirectory)
            .suggestedName(options.suggestedName)
            .title(options.title));
    }

    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @return The chosen file paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFiles() throws ApiException {
        return pickFiles(IoPickerOptions.builder().build());
    }

    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @return The chosen file paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFiles(List<IoPickerFilter> filters) throws ApiException {
        return pickFiles(IoPickerOptions.builder().filters(filters).build());
    }

    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The chosen file paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFiles(List<IoPickerFilter> filters, IoPickerOptions.Builder options) throws ApiException {
        return pickFiles(options.filters(filters).build());
    }

    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @return The chosen file paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFiles(IoPickerOptions options) throws ApiException {
        return new IOAPI(configuration()).pickFiles(new IoPickerRequest()
            .filters(options.filters)
            .initialDirectory(options.initialDirectory)
            .suggestedName(options.suggestedName)
            .title(options.title));
    }

    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
     *
     * @return The chosen file paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFilesSync() throws ApiException {
        return pickFilesSync(IoPickerOptions.builder().build());
    }

    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @return The chosen file paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFilesSync(List<IoPickerFilter> filters) throws ApiException {
        return pickFilesSync(IoPickerOptions.builder().filters(filters).build());
    }

    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The chosen file paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFilesSync(List<IoPickerFilter> filters, IoPickerOptions.Builder options) throws ApiException {
        return pickFilesSync(options.filters(filters).build());
    }

    /**
     * Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @return The chosen file paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFilesSync(IoPickerOptions options) throws ApiException {
        return new IOAPI(configuration()).pickFilesSync(new IoPickerRequest()
            .filters(options.filters)
            .initialDirectory(options.initialDirectory)
            .suggestedName(options.suggestedName)
            .title(options.title));
    }

    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @return The chosen folder paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFolder() throws ApiException {
        return pickFolder(IoPickerOptions.builder().build());
    }

    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @return The chosen folder paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFolder(List<IoPickerFilter> filters) throws ApiException {
        return pickFolder(IoPickerOptions.builder().filters(filters).build());
    }

    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The chosen folder paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFolder(List<IoPickerFilter> filters, IoPickerOptions.Builder options) throws ApiException {
        return pickFolder(options.filters(filters).build());
    }

    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @return The chosen folder paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFolder(IoPickerOptions options) throws ApiException {
        return new IOAPI(configuration()).pickFolder(new IoPickerRequest()
            .filters(options.filters)
            .initialDirectory(options.initialDirectory)
            .suggestedName(options.suggestedName)
            .title(options.title));
    }

    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
     *
     * @return The chosen folder paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFolderSync() throws ApiException {
        return pickFolderSync(IoPickerOptions.builder().build());
    }

    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @return The chosen folder paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFolderSync(List<IoPickerFilter> filters) throws ApiException {
        return pickFolderSync(IoPickerOptions.builder().filters(filters).build());
    }

    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The chosen folder paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFolderSync(List<IoPickerFilter> filters, IoPickerOptions.Builder options) throws ApiException {
        return pickFolderSync(options.filters(filters).build());
    }

    /**
     * Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @return The chosen folder paths (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFolderSync(IoPickerOptions options) throws ApiException {
        return new IOAPI(configuration()).pickFolderSync(new IoPickerRequest()
            .filters(options.filters)
            .initialDirectory(options.initialDirectory)
            .suggestedName(options.suggestedName)
            .title(options.title));
    }

    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @return The chosen folder paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFolders() throws ApiException {
        return pickFolders(IoPickerOptions.builder().build());
    }

    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @return The chosen folder paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFolders(List<IoPickerFilter> filters) throws ApiException {
        return pickFolders(IoPickerOptions.builder().filters(filters).build());
    }

    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The chosen folder paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFolders(List<IoPickerFilter> filters, IoPickerOptions.Builder options) throws ApiException {
        return pickFolders(options.filters(filters).build());
    }

    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @return The chosen folder paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFolders(IoPickerOptions options) throws ApiException {
        return new IOAPI(configuration()).pickFolders(new IoPickerRequest()
            .filters(options.filters)
            .initialDirectory(options.initialDirectory)
            .suggestedName(options.suggestedName)
            .title(options.title));
    }

    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
     *
     * @return The chosen folder paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFoldersSync() throws ApiException {
        return pickFoldersSync(IoPickerOptions.builder().build());
    }

    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @return The chosen folder paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFoldersSync(List<IoPickerFilter> filters) throws ApiException {
        return pickFoldersSync(IoPickerOptions.builder().filters(filters).build());
    }

    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The chosen folder paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFoldersSync(List<IoPickerFilter> filters, IoPickerOptions.Builder options) throws ApiException {
        return pickFoldersSync(options.filters(filters).build());
    }

    /**
     * Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @return The chosen folder paths
     */
    public static moe.tochi.osbtk.model.IoPickResult pickFoldersSync(IoPickerOptions options) throws ApiException {
        return new IOAPI(configuration()).pickFoldersSync(new IoPickerRequest()
            .filters(options.filters)
            .initialDirectory(options.initialDirectory)
            .suggestedName(options.suggestedName)
            .title(options.title));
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
     * Read a file as a binary payload with a media type inferred from its extension.
     *
     * @param path The input file path.
     *
     * @return The file's bytes and media type
     */
    public static moe.tochi.osbtk.model.IoBlob readBlob(String path) throws ApiException {
        return readBlob(PathOptions.builder().path(path).build());
    }

    /**
     * Read a file as a binary payload with a media type inferred from its extension.
     *
     * @param options A request carrying a single file path.
     *
     * @return The file's bytes and media type
     */
    public static moe.tochi.osbtk.model.IoBlob readBlob(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).readBlob(new PathRequest()
            .path(options.path));
    }

    /**
     * Read a file as a binary payload with a media type inferred from its extension. Synchronous variant of `IO.readBlob`.
     *
     * @param path The input file path.
     *
     * @return The file's bytes and media type
     */
    public static moe.tochi.osbtk.model.IoBlob readBlobSync(String path) throws ApiException {
        return readBlobSync(PathOptions.builder().path(path).build());
    }

    /**
     * Read a file as a binary payload with a media type inferred from its extension. Synchronous variant of `IO.readBlob`.
     *
     * @param options A request carrying a single file path.
     *
     * @return The file's bytes and media type
     */
    public static moe.tochi.osbtk.model.IoBlob readBlobSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).readBlobSync(new PathRequest()
            .path(options.path));
    }

    /**
     * Read a file into an owned byte buffer.
     *
     * @param path The input file path.
     *
     * @return The file's bytes as a buffer
     */
    public static moe.tochi.osbtk.model.IoBuffer readBuffer(String path) throws ApiException {
        return readBuffer(PathOptions.builder().path(path).build());
    }

    /**
     * Read a file into an owned byte buffer.
     *
     * @param options A request carrying a single file path.
     *
     * @return The file's bytes as a buffer
     */
    public static moe.tochi.osbtk.model.IoBuffer readBuffer(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).readBuffer(new PathRequest()
            .path(options.path));
    }

    /**
     * Read a file into an owned byte buffer. Synchronous variant of `IO.readBuffer`.
     *
     * @param path The input file path.
     *
     * @return The file's bytes as a buffer
     */
    public static moe.tochi.osbtk.model.IoBuffer readBufferSync(String path) throws ApiException {
        return readBufferSync(PathOptions.builder().path(path).build());
    }

    /**
     * Read a file into an owned byte buffer. Synchronous variant of `IO.readBuffer`.
     *
     * @param options A request carrying a single file path.
     *
     * @return The file's bytes as a buffer
     */
    public static moe.tochi.osbtk.model.IoBuffer readBufferSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).readBufferSync(new PathRequest()
            .path(options.path));
    }

    /**
     * Read the next chunk from an open read stream.
     *
     * @param id The stream session id returned by `IO.openReadStream`.
     *
     * @return The next chunk and whether the stream ended
     */
    public static moe.tochi.osbtk.model.IoStreamChunk readStreamChunk(String id) throws ApiException {
        return readStreamChunk(IoReadStreamChunkOptions.builder().id(id).build());
    }

    /**
     * Read the next chunk from an open read stream.
     *
     * @param id The stream session id returned by `IO.openReadStream`.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The next chunk and whether the stream ended
     */
    public static moe.tochi.osbtk.model.IoStreamChunk readStreamChunk(String id, IoReadStreamChunkOptions.Builder options) throws ApiException {
        return readStreamChunk(options.id(id).build());
    }

    /**
     * Read the next chunk from an open read stream.
     *
     * @param options A request to read the next chunk of an open read stream.
     *
     * @return The next chunk and whether the stream ended
     */
    public static moe.tochi.osbtk.model.IoStreamChunk readStreamChunk(IoReadStreamChunkOptions options) throws ApiException {
        return new IOAPI(configuration()).readStreamChunk(new IoReadStreamChunkRequest()
            .id(options.id)
            .maxBytes(options.maxBytes));
    }

    /**
     * Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.
     *
     * @param id The stream session id returned by `IO.openReadStream`.
     *
     * @return The next chunk and whether the stream ended
     */
    public static moe.tochi.osbtk.model.IoStreamChunk readStreamChunkSync(String id) throws ApiException {
        return readStreamChunkSync(IoReadStreamChunkOptions.builder().id(id).build());
    }

    /**
     * Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.
     *
     * @param id The stream session id returned by `IO.openReadStream`.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The next chunk and whether the stream ended
     */
    public static moe.tochi.osbtk.model.IoStreamChunk readStreamChunkSync(String id, IoReadStreamChunkOptions.Builder options) throws ApiException {
        return readStreamChunkSync(options.id(id).build());
    }

    /**
     * Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.
     *
     * @param options A request to read the next chunk of an open read stream.
     *
     * @return The next chunk and whether the stream ended
     */
    public static moe.tochi.osbtk.model.IoStreamChunk readStreamChunkSync(IoReadStreamChunkOptions options) throws ApiException {
        return new IOAPI(configuration()).readStreamChunkSync(new IoReadStreamChunkRequest()
            .id(options.id)
            .maxBytes(options.maxBytes));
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
     * Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.
     *
     * @param path The input file path.
     *
     * @return The file's UTF-8 text
     */
    public static String readStringSync(String path) throws ApiException {
        return readStringSync(PathOptions.builder().path(path).build());
    }

    /**
     * Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.
     *
     * @param options A request carrying a single file path.
     *
     * @return The file's UTF-8 text
     */
    public static String readStringSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).readStringSync(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * Read a file into a byte array. Synchronous variant of `IO.read`.
     *
     * @param path The input file path.
     *
     * @return The file's bytes
     */
    public static moe.tochi.osbtk.model.IoReadResult readSync(String path) throws ApiException {
        return readSync(PathOptions.builder().path(path).build());
    }

    /**
     * Read a file into a byte array. Synchronous variant of `IO.read`.
     *
     * @param options A request carrying a single file path.
     *
     * @return The file's bytes
     */
    public static moe.tochi.osbtk.model.IoReadResult readSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).readSync(new PathRequest()
            .path(options.path));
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
     * Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.
     *
     * @param path The input file path.
     */
    public static void removeDirAllSync(String path) throws ApiException {
        removeDirAllSync(PathOptions.builder().path(path).build());
    }

    /**
     * Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.
     *
     * @param options A request carrying a single file path.
     */
    public static void removeDirAllSync(PathOptions options) throws ApiException {
        new IOAPI(configuration()).removeDirAllSync(new PathRequest()
            .path(options.path));
    }

    /**
     * Remove an empty directory. Synchronous variant of `IO.removeDir`.
     *
     * @param path The input file path.
     */
    public static void removeDirSync(String path) throws ApiException {
        removeDirSync(PathOptions.builder().path(path).build());
    }

    /**
     * Remove an empty directory. Synchronous variant of `IO.removeDir`.
     *
     * @param options A request carrying a single file path.
     */
    public static void removeDirSync(PathOptions options) throws ApiException {
        new IOAPI(configuration()).removeDirSync(new PathRequest()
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
     * Remove a file. Synchronous variant of `IO.removeFile`.
     *
     * @param path The input file path.
     */
    public static void removeFileSync(String path) throws ApiException {
        removeFileSync(PathOptions.builder().path(path).build());
    }

    /**
     * Remove a file. Synchronous variant of `IO.removeFile`.
     *
     * @param options A request carrying a single file path.
     */
    public static void removeFileSync(PathOptions options) throws ApiException {
        new IOAPI(configuration()).removeFileSync(new PathRequest()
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
     * Rename or move a file from one path to another. Synchronous variant of `IO.rename`.
     *
     * @param from The source path.
     * @param to The destination path.
     */
    public static void renameSync(String from, String to) throws ApiException {
        renameSync(IoTransferOptions.builder().from(from).to(to).build());
    }

    /**
     * Rename or move a file from one path to another. Synchronous variant of `IO.rename`.
     *
     * @param options A request to copy or rename a path.
     */
    public static void renameSync(IoTransferOptions options) throws ApiException {
        new IOAPI(configuration()).renameSync(new IoTransferRequest()
            .from(options.from)
            .to(options.to));
    }

    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @return The chosen save file path (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult saveFile() throws ApiException {
        return saveFile(IoPickerOptions.builder().build());
    }

    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @return The chosen save file path (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult saveFile(List<IoPickerFilter> filters) throws ApiException {
        return saveFile(IoPickerOptions.builder().filters(filters).build());
    }

    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The chosen save file path (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult saveFile(List<IoPickerFilter> filters, IoPickerOptions.Builder options) throws ApiException {
        return saveFile(options.filters(filters).build());
    }

    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @return The chosen save file path (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult saveFile(IoPickerOptions options) throws ApiException {
        return new IOAPI(configuration()).saveFile(new IoPickerRequest()
            .filters(options.filters)
            .initialDirectory(options.initialDirectory)
            .suggestedName(options.suggestedName)
            .title(options.title));
    }

    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
     *
     * @return The chosen save file path (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult saveFileSync() throws ApiException {
        return saveFileSync(IoPickerOptions.builder().build());
    }

    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     *
     * @return The chosen save file path (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult saveFileSync(List<IoPickerFilter> filters) throws ApiException {
        return saveFileSync(IoPickerOptions.builder().filters(filters).build());
    }

    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
     *
     * @param filters File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The chosen save file path (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult saveFileSync(List<IoPickerFilter> filters, IoPickerOptions.Builder options) throws ApiException {
        return saveFileSync(options.filters(filters).build());
    }

    /**
     * Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
     *
     * @param options A request for a native file, folder or save picker dialog.
     *
     * @return The chosen save file path (at most one)
     */
    public static moe.tochi.osbtk.model.IoPickResult saveFileSync(IoPickerOptions options) throws ApiException {
        return new IOAPI(configuration()).saveFileSync(new IoPickerRequest()
            .filters(options.filters)
            .initialDirectory(options.initialDirectory)
            .suggestedName(options.suggestedName)
            .title(options.title));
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
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.
     *
     * @param path The file path.
     */
    public static void setModifiedTimeSync(String path) throws ApiException {
        setModifiedTimeSync(IoSetModifiedOptions.builder().path(path).build());
    }

    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.
     *
     * @param path The file path.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public static void setModifiedTimeSync(String path, IoSetModifiedOptions.Builder options) throws ApiException {
        setModifiedTimeSync(options.path(path).build());
    }

    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.
     *
     * @param options A request to set when a file was last modified.
     */
    public static void setModifiedTimeSync(IoSetModifiedOptions options) throws ApiException {
        new IOAPI(configuration()).setModifiedTimeSync(new IoSetModifiedRequest()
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
     * Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`.
     *
     * @param path The input file path.
     *
     * @return The path stat
     */
    public static moe.tochi.osbtk.model.IoStat statSync(String path) throws ApiException {
        return statSync(PathOptions.builder().path(path).build());
    }

    /**
     * Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`.
     *
     * @param options A request carrying a single file path.
     *
     * @return The path stat
     */
    public static moe.tochi.osbtk.model.IoStat statSync(PathOptions options) throws ApiException {
        return new IOAPI(configuration()).statSync(new PathRequest()
            .path(options.path));
    }

    /**
     * Return the temporary directory used by the active filesystem context.
     *
     * @return The temporary directory path
     */
    public static String tempDir() throws ApiException {
        return new IOAPI(configuration()).tempDir().getValue();
    }

    /**
     * Return the temporary directory used by the active filesystem context. Synchronous variant of `IO.tempDir`.
     *
     * @return The temporary directory path
     */
    public static String tempDirSync() throws ApiException {
        return new IOAPI(configuration()).tempDirSync().getValue();
    }

    /**
     * Return a unique path inside the temporary directory (not created).
     *
     * @return The unique temporary path
     */
    public static String tempPath() throws ApiException {
        return tempPath(IoTempPathOptions.builder().build());
    }

    /**
     * Return a unique path inside the temporary directory (not created).
     *
     * @param prefix The file-name prefix (default `osbtk`).
     *
     * @return The unique temporary path
     */
    public static String tempPath(String prefix) throws ApiException {
        return tempPath(IoTempPathOptions.builder().prefix(prefix).build());
    }

    /**
     * Return a unique path inside the temporary directory (not created).
     *
     * @param options A request for a unique path inside the temporary directory.
     *
     * @return The unique temporary path
     */
    public static String tempPath(IoTempPathOptions options) throws ApiException {
        return new IOAPI(configuration()).tempPath(new IoTempPathRequest()
            .prefix(options.prefix)).getValue();
    }

    /**
     * Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.
     *
     * @return The unique temporary path
     */
    public static String tempPathSync() throws ApiException {
        return tempPathSync(IoTempPathOptions.builder().build());
    }

    /**
     * Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.
     *
     * @param prefix The file-name prefix (default `osbtk`).
     *
     * @return The unique temporary path
     */
    public static String tempPathSync(String prefix) throws ApiException {
        return tempPathSync(IoTempPathOptions.builder().prefix(prefix).build());
    }

    /**
     * Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.
     *
     * @param options A request for a unique path inside the temporary directory.
     *
     * @return The unique temporary path
     */
    public static String tempPathSync(IoTempPathOptions options) throws ApiException {
        return new IOAPI(configuration()).tempPathSync(new IoTempPathRequest()
            .prefix(options.prefix)).getValue();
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
     * Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.
     *
     * @param path The input file path.
     */
    public static void touchSync(String path) throws ApiException {
        touchSync(PathOptions.builder().path(path).build());
    }

    /**
     * Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.
     *
     * @param options A request carrying a single file path.
     */
    public static void touchSync(PathOptions options) throws ApiException {
        new IOAPI(configuration()).touchSync(new PathRequest()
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
     * Write a binary payload to a file and return the written bytes' write result.
     *
     * @param path The destination file path.
     * @param blob The blob to write.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult writeBlob(String path, IoBlob blob) throws ApiException {
        return writeBlob(IoWriteBlobOptions.builder().path(path).blob(blob).build());
    }

    /**
     * Write a binary payload to a file and return the written bytes' write result.
     *
     * @param options A request to write or append a blob to a file.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult writeBlob(IoWriteBlobOptions options) throws ApiException {
        return new IOAPI(configuration()).writeBlob(new IoWriteBlobRequest()
            .blob(options.blob)
            .path(options.path));
    }

    /**
     * Write a binary payload to a file and return the written bytes' write result. Synchronous variant of `IO.writeBlob`.
     *
     * @param path The destination file path.
     * @param blob The blob to write.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult writeBlobSync(String path, IoBlob blob) throws ApiException {
        return writeBlobSync(IoWriteBlobOptions.builder().path(path).blob(blob).build());
    }

    /**
     * Write a binary payload to a file and return the written bytes' write result. Synchronous variant of `IO.writeBlob`.
     *
     * @param options A request to write or append a blob to a file.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult writeBlobSync(IoWriteBlobOptions options) throws ApiException {
        return new IOAPI(configuration()).writeBlobSync(new IoWriteBlobRequest()
            .blob(options.blob)
            .path(options.path));
    }

    /**
     * Write a byte buffer to a file and return the written buffer's write result.
     *
     * @param path The destination file path.
     * @param buffer The buffer to write.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult writeBuffer(String path, IoBuffer buffer) throws ApiException {
        return writeBuffer(IoWriteBufferOptions.builder().path(path).buffer(buffer).build());
    }

    /**
     * Write a byte buffer to a file and return the written buffer's write result.
     *
     * @param options A request to write or append a byte buffer to a file.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult writeBuffer(IoWriteBufferOptions options) throws ApiException {
        return new IOAPI(configuration()).writeBuffer(new IoWriteBufferRequest()
            .buffer(options.buffer)
            .path(options.path));
    }

    /**
     * Write a byte buffer to a file and return the written buffer's write result. Synchronous variant of `IO.writeBuffer`.
     *
     * @param path The destination file path.
     * @param buffer The buffer to write.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult writeBufferSync(String path, IoBuffer buffer) throws ApiException {
        return writeBufferSync(IoWriteBufferOptions.builder().path(path).buffer(buffer).build());
    }

    /**
     * Write a byte buffer to a file and return the written buffer's write result. Synchronous variant of `IO.writeBuffer`.
     *
     * @param options A request to write or append a byte buffer to a file.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult writeBufferSync(IoWriteBufferOptions options) throws ApiException {
        return new IOAPI(configuration()).writeBufferSync(new IoWriteBufferRequest()
            .buffer(options.buffer)
            .path(options.path));
    }

    /**
     * Append a chunk of bytes to an open write stream.
     *
     * @param id The stream session id returned by `IO.openWriteStream`.
     * @param content The bytes to append to the stream.
     */
    public static void writeStreamChunk(String id, List<Integer> content) throws ApiException {
        writeStreamChunk(IoWriteStreamChunkOptions.builder().id(id).content(content).build());
    }

    /**
     * Append a chunk of bytes to an open write stream.
     *
     * @param options A request to append a chunk to an open write stream.
     */
    public static void writeStreamChunk(IoWriteStreamChunkOptions options) throws ApiException {
        new IOAPI(configuration()).writeStreamChunk(new IoWriteStreamChunkRequest()
            .content(options.content)
            .id(options.id));
    }

    /**
     * Append a chunk of bytes to an open write stream. Synchronous variant of `IO.writeStreamChunk`.
     *
     * @param id The stream session id returned by `IO.openWriteStream`.
     * @param content The bytes to append to the stream.
     */
    public static void writeStreamChunkSync(String id, List<Integer> content) throws ApiException {
        writeStreamChunkSync(IoWriteStreamChunkOptions.builder().id(id).content(content).build());
    }

    /**
     * Append a chunk of bytes to an open write stream. Synchronous variant of `IO.writeStreamChunk`.
     *
     * @param options A request to append a chunk to an open write stream.
     */
    public static void writeStreamChunkSync(IoWriteStreamChunkOptions options) throws ApiException {
        new IOAPI(configuration()).writeStreamChunkSync(new IoWriteStreamChunkRequest()
            .content(options.content)
            .id(options.id));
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

    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.
     *
     * @param path The destination file path.
     * @param content The UTF-8 text to write.
     *
     * @return The written text, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteTextResult writeStringSync(String path, String content) throws ApiException {
        return writeStringSync(IoWriteTextOptions.builder().path(path).content(content).build());
    }

    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @return The written text, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteTextResult writeStringSync(IoWriteTextOptions options) throws ApiException {
        return new IOAPI(configuration()).writeStringSync(new IoWriteTextRequest()
            .content(options.content)
            .path(options.path));
    }

    /**
     * Write bytes to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.write`.
     *
     * @param path The destination file path.
     * @param content The bytes to write.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult writeSync(String path, List<Integer> content) throws ApiException {
        return writeSync(IoWriteOptions.builder().path(path).content(content).build());
    }

    /**
     * Write bytes to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.write`.
     *
     * @param options A request to write raw bytes to a file.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult writeSync(IoWriteOptions options) throws ApiException {
        return new IOAPI(configuration()).writeSync(new IoWriteRequest()
            .content(options.content)
            .path(options.path));
    }
}
