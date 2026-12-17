package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.IOAPI;
import moe.tochi.osbtk.model.IoListResult;
import moe.tochi.osbtk.model.IoReadResult;
import moe.tochi.osbtk.model.IoTransferRequest;
import moe.tochi.osbtk.model.IoWriteRequest;
import moe.tochi.osbtk.model.IoWriteResult;
import moe.tochi.osbtk.model.IoWriteTextRequest;
import moe.tochi.osbtk.model.IoWriteTextResult;
import moe.tochi.osbtk.model.PathRequest;
import moe.tochi.osbtk.client.IoTransferOptions;
import moe.tochi.osbtk.client.IoWriteOptions;
import moe.tochi.osbtk.client.IoWriteTextOptions;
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
     * Write bytes to a file and return whether the content was written, the written content and resolved path.
     *
     * @param content The bytes to write.
     * @param path The destination file path.
     *
     * @return The written bytes, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteResult write(List<Integer> content, String path) throws ApiException {
        return write(IoWriteOptions.builder().content(content).path(path).build());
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
     * @param content The UTF-8 text to write.
     * @param path The destination file path.
     *
     * @return The written text, resolved file path and persisted flag
     */
    public static moe.tochi.osbtk.model.IoWriteTextResult writeString(String content, String path) throws ApiException {
        return writeString(IoWriteTextOptions.builder().content(content).path(path).build());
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
