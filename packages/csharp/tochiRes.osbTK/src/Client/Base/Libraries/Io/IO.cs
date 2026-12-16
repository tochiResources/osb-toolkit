#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `IO` base client.
/// </summary>
public abstract class IO
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `IO` API client bound to the stateless native bridge.</summary>
    protected static IOAPI Api =>
        new IOAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Copy a file from one path to another.
    /// </summary>
    /// <param name="From">The source path.</param>
    /// <param name="To">The destination path.</param>
    public static void Copy(string From, string To) =>
        Copy(new IoTransferOptions { From = From, To = To });

    /// <summary>
    /// Copy a file from one path to another.
    /// </summary>
    /// <param name="options">A request to copy or rename a path.</param>
    public static void Copy(IoTransferOptions options)
    {
        Api.Copy(new Model.IoTransferRequest(options.From, options.To));
    }

    /// <summary>
    /// Create a directory and any missing parents.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    public static void CreateDirAll(string Path) =>
        CreateDirAll(new PathOptions { Path = Path });

    /// <summary>
    /// Create a directory and any missing parents.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public static void CreateDirAll(PathOptions options)
    {
        Api.CreateDirAll(new Model.PathRequest(options.Path));
    }

    /// <summary>
    /// Detect the host environment the filesystem bridge is running in.
    /// </summary>
    /// <returns>The detected host environment name</returns>
    public static string Environment() => Api.Environment().Value;

    /// <summary>
    /// Whether a path exists.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>Whether the path exists</returns>
    public static bool Exists(string Path) =>
        Exists(new PathOptions { Path = Path });

    /// <summary>
    /// Whether a path exists.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>Whether the path exists</returns>
    public static bool Exists(PathOptions options) => Api.Exists(new Model.PathRequest(options.Path)).Value;

    /// <summary>
    /// Return the size of a file in bytes.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The file size in bytes</returns>
    public static double FileSize(string Path) =>
        FileSize(new PathOptions { Path = Path });

    /// <summary>
    /// Return the size of a file in bytes.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The file size in bytes</returns>
    public static double FileSize(PathOptions options) => Api.FileSize(new Model.PathRequest(options.Path)).Value;

    /// <summary>
    /// Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.
    /// </summary>
    /// <returns>The detected host environment name</returns>
    public static string InstallGlobalHost() => Api.InstallGlobalHost().Value;

    /// <summary>
    /// Whether a path is a directory.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>Whether the path is a directory</returns>
    public static bool IsDir(string Path) =>
        IsDir(new PathOptions { Path = Path });

    /// <summary>
    /// Whether a path is a directory.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>Whether the path is a directory</returns>
    public static bool IsDir(PathOptions options) => Api.IsDir(new Model.PathRequest(options.Path)).Value;

    /// <summary>
    /// Whether a path is a regular file.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>Whether the path is a file</returns>
    public static bool IsFile(string Path) =>
        IsFile(new PathOptions { Path = Path });

    /// <summary>
    /// Whether a path is a regular file.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>Whether the path is a file</returns>
    public static bool IsFile(PathOptions options) => Api.IsFile(new Model.PathRequest(options.Path)).Value;

    /// <summary>
    /// List a directory's entry names, sorted.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The sorted directory entry names</returns>
    public static Model.IoListResult List(string Path) =>
        List(new PathOptions { Path = Path });

    /// <summary>
    /// List a directory's entry names, sorted.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The sorted directory entry names</returns>
    public static Model.IoListResult List(PathOptions options) => Api.List(new Model.PathRequest(options.Path));

    /// <summary>
    /// Read a file into a byte array.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The file's bytes</returns>
    public static Model.IoReadResult Read(string Path) =>
        Read(new PathOptions { Path = Path });

    /// <summary>
    /// Read a file into a byte array.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The file's bytes</returns>
    public static Model.IoReadResult Read(PathOptions options) => Api.Read(new Model.PathRequest(options.Path));

    /// <summary>
    /// Read a file into a UTF-8 string.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The file's UTF-8 text</returns>
    public static string ReadString(string Path) =>
        ReadString(new PathOptions { Path = Path });

    /// <summary>
    /// Read a file into a UTF-8 string.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The file's UTF-8 text</returns>
    public static string ReadString(PathOptions options) => Api.ReadString(new Model.PathRequest(options.Path)).Value;

    /// <summary>
    /// Remove a directory and everything inside it.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    public static void RemoveDirAll(string Path) =>
        RemoveDirAll(new PathOptions { Path = Path });

    /// <summary>
    /// Remove a directory and everything inside it.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public static void RemoveDirAll(PathOptions options)
    {
        Api.RemoveDirAll(new Model.PathRequest(options.Path));
    }

    /// <summary>
    /// Remove a file.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    public static void RemoveFile(string Path) =>
        RemoveFile(new PathOptions { Path = Path });

    /// <summary>
    /// Remove a file.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public static void RemoveFile(PathOptions options)
    {
        Api.RemoveFile(new Model.PathRequest(options.Path));
    }

    /// <summary>
    /// Rename or move a file from one path to another.
    /// </summary>
    /// <param name="From">The source path.</param>
    /// <param name="To">The destination path.</param>
    public static void Rename(string From, string To) =>
        Rename(new IoTransferOptions { From = From, To = To });

    /// <summary>
    /// Rename or move a file from one path to another.
    /// </summary>
    /// <param name="options">A request to copy or rename a path.</param>
    public static void Rename(IoTransferOptions options)
    {
        Api.Rename(new Model.IoTransferRequest(options.From, options.To));
    }

    /// <summary>
    /// Write bytes to a file and return whether the content was written, the written content and resolved path.
    /// </summary>
    /// <param name="Content">The bytes to write.</param>
    /// <param name="Path">The destination file path.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult Write(List<int> Content, string Path) =>
        Write(new IoWriteOptions { Content = Content, Path = Path });

    /// <summary>
    /// Write bytes to a file and return whether the content was written, the written content and resolved path.
    /// </summary>
    /// <param name="options">A request to write raw bytes to a file.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult Write(IoWriteOptions options) => Api.Write(new Model.IoWriteRequest(options.Content, options.Path));

    /// <summary>
    /// Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
    /// </summary>
    /// <param name="Content">The UTF-8 text to write.</param>
    /// <param name="Path">The destination file path.</param>
    /// <returns>The written text, resolved file path and persisted flag</returns>
    public static Model.IoWriteTextResult WriteString(string Content, string Path) =>
        WriteString(new IoWriteTextOptions { Content = Content, Path = Path });

    /// <summary>
    /// Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
    /// </summary>
    /// <param name="options">A request to write UTF-8 text to a file.</param>
    /// <returns>The written text, resolved file path and persisted flag</returns>
    public static Model.IoWriteTextResult WriteString(IoWriteTextOptions options) => Api.WriteString(new Model.IoWriteTextRequest(options.Content, options.Path));
}
