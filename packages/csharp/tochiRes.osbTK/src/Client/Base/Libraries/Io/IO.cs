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
    /// Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The absolute path</returns>
    public static string Absolute(string path) =>
        Absolute(new PathOptions { Path = path });

    /// <summary>
    /// Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The absolute path</returns>
    public static string Absolute(PathOptions options) => Api.Absolute(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The absolute path</returns>
    public static string AbsoluteSync(string path) =>
        AbsoluteSync(new PathOptions { Path = path });

    /// <summary>
    /// Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The absolute path</returns>
    public static string AbsoluteSync(PathOptions options) => Api.AbsoluteSync(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Append bytes to a file, creating it when missing.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="content">The bytes to write.</param>
    public static void Append(string path, List<int> content) =>
        Append(new IoWriteOptions { Path = path, Content = content });

    /// <summary>
    /// Append bytes to a file, creating it when missing.
    /// </summary>
    /// <param name="options">A request to write raw bytes to a file.</param>
    public static void Append(IoWriteOptions options)
    {
        Api.Append(new Model.IoWriteRequest(content: options.Content, path: options.Path));
    }

    /// <summary>
    /// Append a binary payload to a file, creating it when missing.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="blob">The blob to write.</param>
    public static void AppendBlob(string path, Model.IoBlob blob) =>
        AppendBlob(new IoWriteBlobOptions { Path = path, Blob = blob });

    /// <summary>
    /// Append a binary payload to a file, creating it when missing.
    /// </summary>
    /// <param name="options">A request to write or append a blob to a file.</param>
    public static void AppendBlob(IoWriteBlobOptions options)
    {
        Api.AppendBlob(new Model.IoWriteBlobRequest(blob: options.Blob, path: options.Path));
    }

    /// <summary>
    /// Append a binary payload to a file, creating it when missing. Synchronous variant of `IO.appendBlob`.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="blob">The blob to write.</param>
    public static void AppendBlobSync(string path, Model.IoBlob blob) =>
        AppendBlobSync(new IoWriteBlobOptions { Path = path, Blob = blob });

    /// <summary>
    /// Append a binary payload to a file, creating it when missing. Synchronous variant of `IO.appendBlob`.
    /// </summary>
    /// <param name="options">A request to write or append a blob to a file.</param>
    public static void AppendBlobSync(IoWriteBlobOptions options)
    {
        Api.AppendBlobSync(new Model.IoWriteBlobRequest(blob: options.Blob, path: options.Path));
    }

    /// <summary>
    /// Append a byte buffer to a file, creating it when missing.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="buffer">The buffer to write.</param>
    public static void AppendBuffer(string path, Model.IoBuffer buffer) =>
        AppendBuffer(new IoWriteBufferOptions { Path = path, Buffer = buffer });

    /// <summary>
    /// Append a byte buffer to a file, creating it when missing.
    /// </summary>
    /// <param name="options">A request to write or append a byte buffer to a file.</param>
    public static void AppendBuffer(IoWriteBufferOptions options)
    {
        Api.AppendBuffer(new Model.IoWriteBufferRequest(buffer: options.Buffer, path: options.Path));
    }

    /// <summary>
    /// Append a byte buffer to a file, creating it when missing. Synchronous variant of `IO.appendBuffer`.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="buffer">The buffer to write.</param>
    public static void AppendBufferSync(string path, Model.IoBuffer buffer) =>
        AppendBufferSync(new IoWriteBufferOptions { Path = path, Buffer = buffer });

    /// <summary>
    /// Append a byte buffer to a file, creating it when missing. Synchronous variant of `IO.appendBuffer`.
    /// </summary>
    /// <param name="options">A request to write or append a byte buffer to a file.</param>
    public static void AppendBufferSync(IoWriteBufferOptions options)
    {
        Api.AppendBufferSync(new Model.IoWriteBufferRequest(buffer: options.Buffer, path: options.Path));
    }

    /// <summary>
    /// Append UTF-8 text to a file, creating it when missing.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="content">The UTF-8 text to write.</param>
    public static void AppendString(string path, string content) =>
        AppendString(new IoWriteTextOptions { Path = path, Content = content });

    /// <summary>
    /// Append UTF-8 text to a file, creating it when missing.
    /// </summary>
    /// <param name="options">A request to write UTF-8 text to a file.</param>
    public static void AppendString(IoWriteTextOptions options)
    {
        Api.AppendString(new Model.IoWriteTextRequest(content: options.Content, path: options.Path));
    }

    /// <summary>
    /// Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="content">The UTF-8 text to write.</param>
    public static void AppendStringSync(string path, string content) =>
        AppendStringSync(new IoWriteTextOptions { Path = path, Content = content });

    /// <summary>
    /// Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.
    /// </summary>
    /// <param name="options">A request to write UTF-8 text to a file.</param>
    public static void AppendStringSync(IoWriteTextOptions options)
    {
        Api.AppendStringSync(new Model.IoWriteTextRequest(content: options.Content, path: options.Path));
    }

    /// <summary>
    /// Append bytes to a file, creating it when missing. Synchronous variant of `IO.append`.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="content">The bytes to write.</param>
    public static void AppendSync(string path, List<int> content) =>
        AppendSync(new IoWriteOptions { Path = path, Content = content });

    /// <summary>
    /// Append bytes to a file, creating it when missing. Synchronous variant of `IO.append`.
    /// </summary>
    /// <param name="options">A request to write raw bytes to a file.</param>
    public static void AppendSync(IoWriteOptions options)
    {
        Api.AppendSync(new Model.IoWriteRequest(content: options.Content, path: options.Path));
    }

    /// <summary>
    /// Close and discard any open stream session without persisting a write stream's bytes.
    /// </summary>
    /// <param name="id">The stream session id.</param>
    public static void CancelStream(string id) =>
        CancelStream(new IoStreamIdOptions { Id = id });

    /// <summary>
    /// Close and discard any open stream session without persisting a write stream's bytes.
    /// </summary>
    /// <param name="options">A request naming an open stream session.</param>
    public static void CancelStream(IoStreamIdOptions options)
    {
        Api.CancelStream(new Model.IoStreamIdRequest(id: options.Id));
    }

    /// <summary>
    /// Close and discard any open stream session without persisting a write stream's bytes. Synchronous variant of `IO.cancelStream`.
    /// </summary>
    /// <param name="id">The stream session id.</param>
    public static void CancelStreamSync(string id) =>
        CancelStreamSync(new IoStreamIdOptions { Id = id });

    /// <summary>
    /// Close and discard any open stream session without persisting a write stream's bytes. Synchronous variant of `IO.cancelStream`.
    /// </summary>
    /// <param name="options">A request naming an open stream session.</param>
    public static void CancelStreamSync(IoStreamIdOptions options)
    {
        Api.CancelStreamSync(new Model.IoStreamIdRequest(id: options.Id));
    }

    /// <summary>
    /// Close and release an open read stream session.
    /// </summary>
    /// <param name="id">The stream session id.</param>
    public static void CloseReadStream(string id) =>
        CloseReadStream(new IoStreamIdOptions { Id = id });

    /// <summary>
    /// Close and release an open read stream session.
    /// </summary>
    /// <param name="options">A request naming an open stream session.</param>
    public static void CloseReadStream(IoStreamIdOptions options)
    {
        Api.CloseReadStream(new Model.IoStreamIdRequest(id: options.Id));
    }

    /// <summary>
    /// Close and release an open read stream session. Synchronous variant of `IO.closeReadStream`.
    /// </summary>
    /// <param name="id">The stream session id.</param>
    public static void CloseReadStreamSync(string id) =>
        CloseReadStreamSync(new IoStreamIdOptions { Id = id });

    /// <summary>
    /// Close and release an open read stream session. Synchronous variant of `IO.closeReadStream`.
    /// </summary>
    /// <param name="options">A request naming an open stream session.</param>
    public static void CloseReadStreamSync(IoStreamIdOptions options)
    {
        Api.CloseReadStreamSync(new Model.IoStreamIdRequest(id: options.Id));
    }

    /// <summary>
    /// Close an open write stream, persisting its bytes and returning the write result.
    /// </summary>
    /// <param name="id">The stream session id.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult CloseWriteStream(string id) =>
        CloseWriteStream(new IoStreamIdOptions { Id = id });

    /// <summary>
    /// Close an open write stream, persisting its bytes and returning the write result.
    /// </summary>
    /// <param name="options">A request naming an open stream session.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult CloseWriteStream(IoStreamIdOptions options) => Api.CloseWriteStream(new Model.IoStreamIdRequest(id: options.Id));

    /// <summary>
    /// Close an open write stream, persisting its bytes and returning the write result. Synchronous variant of `IO.closeWriteStream`.
    /// </summary>
    /// <param name="id">The stream session id.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult CloseWriteStreamSync(string id) =>
        CloseWriteStreamSync(new IoStreamIdOptions { Id = id });

    /// <summary>
    /// Close an open write stream, persisting its bytes and returning the write result. Synchronous variant of `IO.closeWriteStream`.
    /// </summary>
    /// <param name="options">A request naming an open stream session.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult CloseWriteStreamSync(IoStreamIdOptions options) => Api.CloseWriteStreamSync(new Model.IoStreamIdRequest(id: options.Id));

    /// <summary>
    /// Copy a file from one path to another.
    /// </summary>
    /// <param name="from">The source path.</param>
    /// <param name="to">The destination path.</param>
    public static void Copy(string from, string to) =>
        Copy(new IoTransferOptions { From = from, To = to });

    /// <summary>
    /// Copy a file from one path to another.
    /// </summary>
    /// <param name="options">A request to copy or rename a path.</param>
    public static void Copy(IoTransferOptions options)
    {
        Api.Copy(new Model.IoTransferRequest(from: options.From, to: options.To));
    }

    /// <summary>
    /// Copy a file from one path to another. Synchronous variant of `IO.copy`.
    /// </summary>
    /// <param name="from">The source path.</param>
    /// <param name="to">The destination path.</param>
    public static void CopySync(string from, string to) =>
        CopySync(new IoTransferOptions { From = from, To = to });

    /// <summary>
    /// Copy a file from one path to another. Synchronous variant of `IO.copy`.
    /// </summary>
    /// <param name="options">A request to copy or rename a path.</param>
    public static void CopySync(IoTransferOptions options)
    {
        Api.CopySync(new Model.IoTransferRequest(from: options.From, to: options.To));
    }

    /// <summary>
    /// Create a directory and any missing parents.
    /// </summary>
    /// <param name="path">The input file path.</param>
    public static void CreateDirAll(string path) =>
        CreateDirAll(new PathOptions { Path = path });

    /// <summary>
    /// Create a directory and any missing parents.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public static void CreateDirAll(PathOptions options)
    {
        Api.CreateDirAll(new Model.PathRequest(path: options.Path));
    }

    /// <summary>
    /// Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    public static void CreateDirAllSync(string path) =>
        CreateDirAllSync(new PathOptions { Path = path });

    /// <summary>
    /// Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public static void CreateDirAllSync(PathOptions options)
    {
        Api.CreateDirAllSync(new Model.PathRequest(path: options.Path));
    }

    /// <summary>
    /// Create and return a unique temporary directory inside the temporary directory.
    /// </summary>
    /// <returns>The created temporary directory path</returns>
    public static string CreateTempDir() =>
        CreateTempDir(new IoCreateTempDirOptions {  });

    /// <summary>
    /// Create and return a unique temporary directory inside the temporary directory.
    /// </summary>
    /// <param name="prefix">The directory-name prefix (default `osbtk`).</param>
    /// <returns>The created temporary directory path</returns>
    public static string CreateTempDir(string prefix) =>
        CreateTempDir(new IoCreateTempDirOptions { Prefix = prefix });

    /// <summary>
    /// Create and return a unique temporary directory inside the temporary directory.
    /// </summary>
    /// <param name="options">A request to create a unique temporary directory.</param>
    /// <returns>The created temporary directory path</returns>
    public static string CreateTempDir(IoCreateTempDirOptions options) => Api.CreateTempDir(new Model.IoCreateTempDirRequest(prefix: options.Prefix)).Value;

    /// <summary>
    /// Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.
    /// </summary>
    /// <returns>The created temporary directory path</returns>
    public static string CreateTempDirSync() =>
        CreateTempDirSync(new IoCreateTempDirOptions {  });

    /// <summary>
    /// Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.
    /// </summary>
    /// <param name="prefix">The directory-name prefix (default `osbtk`).</param>
    /// <returns>The created temporary directory path</returns>
    public static string CreateTempDirSync(string prefix) =>
        CreateTempDirSync(new IoCreateTempDirOptions { Prefix = prefix });

    /// <summary>
    /// Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.
    /// </summary>
    /// <param name="options">A request to create a unique temporary directory.</param>
    /// <returns>The created temporary directory path</returns>
    public static string CreateTempDirSync(IoCreateTempDirOptions options) => Api.CreateTempDirSync(new Model.IoCreateTempDirRequest(prefix: options.Prefix)).Value;

    /// <summary>
    /// Detect the host environment the filesystem bridge is running in.
    /// </summary>
    /// <returns>The detected host environment name</returns>
    public static string Environment() => Api.Environment().Value;

    /// <summary>
    /// Detect the host environment the filesystem bridge is running in. Synchronous variant of `IO.environment`.
    /// </summary>
    /// <returns>The detected host environment name</returns>
    public static string EnvironmentSync() => Api.EnvironmentSync().Value;

    /// <summary>
    /// Whether a path exists.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>Whether the path exists</returns>
    public static bool Exists(string path) =>
        Exists(new PathOptions { Path = path });

    /// <summary>
    /// Whether a path exists.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>Whether the path exists</returns>
    public static bool Exists(PathOptions options) => Api.Exists(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Whether a path exists. Synchronous variant of `IO.exists`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>Whether the path exists</returns>
    public static bool ExistsSync(string path) =>
        ExistsSync(new PathOptions { Path = path });

    /// <summary>
    /// Whether a path exists. Synchronous variant of `IO.exists`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>Whether the path exists</returns>
    public static bool ExistsSync(PathOptions options) => Api.ExistsSync(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Re-export .osb storyboard text using the requested writer settings.
    /// </summary>
    /// <param name="text">The `.osb` storyboard text to re-export.</param>
    /// <returns>The exported `.osb` text</returns>
    public static string ExportOsb(string text) =>
        ExportOsb(new ExportOsbOptions { Text = text });

    /// <summary>
    /// Re-export .osb storyboard text using the requested writer settings.
    /// </summary>
    /// <param name="text">The `.osb` storyboard text to re-export.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The exported `.osb` text</returns>
    public static string ExportOsb(string text, ExportOsbOptions options)
    {
        options.Text = text;
        return ExportOsb(options);
    }

    /// <summary>
    /// Re-export .osb storyboard text using the requested writer settings.
    /// </summary>
    /// <param name="options">A direct `.osb` export request from raw text.</param>
    /// <returns>The exported `.osb` text</returns>
    public static string ExportOsb(ExportOsbOptions options) => Api.ExportOsb(new Model.ExportOsbRequest(exportSettings: options.ExportSettings, text: options.Text)).Value;

    /// <summary>
    /// Serialize a beatmap model back to .osu text.
    /// </summary>
    /// <param name="beatmap">The beatmap to serialize.</param>
    /// <returns>The serialized .osu text</returns>
    public static Model.ExportOsuResult ExportOsu(Model.Beatmap beatmap) =>
        ExportOsu(new ExportOsuOptions { Beatmap = beatmap });

    /// <summary>
    /// Serialize a beatmap model back to .osu text.
    /// </summary>
    /// <param name="options">A request to export a beatmap as `.osu` text.</param>
    /// <returns>The serialized .osu text</returns>
    public static Model.ExportOsuResult ExportOsu(ExportOsuOptions options) => Api.ExportOsu(new Model.ExportOsuRequest(beatmap: options.Beatmap));

    /// <summary>
    /// Pack the listed files into an .osz archive and return its manifest.
    /// </summary>
    /// <param name="output">The output `.osz` path.</param>
    /// <param name="files">The files to pack (they are stored under their base names).</param>
    /// <returns>The written archive manifest</returns>
    public static Model.OszManifest ExportOsz(string output, List<string> files) =>
        ExportOsz(new OszExportOptions { Output = output, Files = files });

    /// <summary>
    /// Pack the listed files into an .osz archive and return its manifest.
    /// </summary>
    /// <param name="options">An `.osz` export request.</param>
    /// <returns>The written archive manifest</returns>
    public static Model.OszManifest ExportOsz(OszExportOptions options) => Api.ExportOsz(new Model.OszExportRequest(files: options.Files, output: options.Output));

    /// <summary>
    /// Export a storyboard model to .osb text using the requested writer settings.
    /// </summary>
    /// <param name="storyboard">The storyboard model to export.</param>
    /// <returns>The exported `.osb` text</returns>
    public static string ExportStoryboard(Model.Storyboard storyboard) =>
        ExportStoryboard(new ExportStoryboardOptions { Storyboard = storyboard });

    /// <summary>
    /// Export a storyboard model to .osb text using the requested writer settings.
    /// </summary>
    /// <param name="storyboard">The storyboard model to export.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The exported `.osb` text</returns>
    public static string ExportStoryboard(Model.Storyboard storyboard, ExportStoryboardOptions options)
    {
        options.Storyboard = storyboard;
        return ExportStoryboard(options);
    }

    /// <summary>
    /// Export a storyboard model to .osb text using the requested writer settings.
    /// </summary>
    /// <param name="options">A direct `.osb` export request from a storyboard model.</param>
    /// <returns>The exported `.osb` text</returns>
    public static string ExportStoryboard(ExportStoryboardOptions options) => Api.ExportStoryboard(new Model.ExportStoryboardRequest(exportSettings: options.ExportSettings, storyboard: options.Storyboard)).Value;

    /// <summary>
    /// Return the size of a file in bytes.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The file size in bytes</returns>
    public static double FileSize(string path) =>
        FileSize(new PathOptions { Path = path });

    /// <summary>
    /// Return the size of a file in bytes.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The file size in bytes</returns>
    public static double FileSize(PathOptions options) => Api.FileSize(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The file size in bytes</returns>
    public static double FileSizeSync(string path) =>
        FileSizeSync(new PathOptions { Path = path });

    /// <summary>
    /// Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The file size in bytes</returns>
    public static double FileSizeSync(PathOptions options) => Api.FileSizeSync(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Read a .osb storyboard file and parse it into the typed storyboard model.
    /// </summary>
    /// <param name="path">The `.osb` file path.</param>
    /// <returns>The parsed storyboard</returns>
    public static Model.Storyboard ImportOsb(string path) =>
        ImportOsb(new ImportOsbOptions { Path = path });

    /// <summary>
    /// Read a .osb storyboard file and parse it into the typed storyboard model.
    /// </summary>
    /// <param name="path">The `.osb` file path.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The parsed storyboard</returns>
    public static Model.Storyboard ImportOsb(string path, ImportOsbOptions options)
    {
        options.Path = path;
        return ImportOsb(options);
    }

    /// <summary>
    /// Read a .osb storyboard file and parse it into the typed storyboard model.
    /// </summary>
    /// <param name="options">A request importing an `.osb` file from disk.</param>
    /// <returns>The parsed storyboard</returns>
    public static Model.Storyboard ImportOsb(ImportOsbOptions options) => Api.ImportOsb(new Model.ImportOsbRequest(detectLoops: options.DetectLoops, path: options.Path));

    /// <summary>
    /// Read a .osu beatmap file and parse it into the typed beatmap model.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The parsed beatmap</returns>
    public static Model.Beatmap ImportOsu(string path) =>
        ImportOsu(new PathOptions { Path = path });

    /// <summary>
    /// Read a .osu beatmap file and parse it into the typed beatmap model.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The parsed beatmap</returns>
    public static Model.Beatmap ImportOsu(PathOptions options) => Api.ImportOsu(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Extract an .osz archive into a directory and return its manifest.
    /// </summary>
    /// <param name="path">The `.osz` path.</param>
    /// <param name="outputDir">The directory to extract into.</param>
    /// <returns>The extracted archive manifest</returns>
    public static Model.OszManifest ImportOsz(string path, string outputDir) =>
        ImportOsz(new OszImportOptions { Path = path, OutputDir = outputDir });

    /// <summary>
    /// Extract an .osz archive into a directory and return its manifest.
    /// </summary>
    /// <param name="options">An `.osz` import request.</param>
    /// <returns>The extracted archive manifest</returns>
    public static Model.OszManifest ImportOsz(OszImportOptions options) => Api.ImportOsz(new Model.OszImportRequest(outputDir: options.OutputDir, path: options.Path));

    /// <summary>
    /// Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
    /// </summary>
    /// <param name="osu">The `.osu` file text.</param>
    /// <param name="storyboard">The storyboard whose events are written.</param>
    /// <returns>The `.osu` text with the storyboard events</returns>
    public static string InjectOsuEvents(string osu, Model.Storyboard storyboard) =>
        InjectOsuEvents(new InjectOsuEventsOptions { Osu = osu, Storyboard = storyboard });

    /// <summary>
    /// Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
    /// </summary>
    /// <param name="osu">The `.osu` file text.</param>
    /// <param name="storyboard">The storyboard whose events are written.</param>
    /// <param name="layers">Only the objects on these osu! layers (difficulty-specific layers); every layer when empty.</param>
    /// <returns>The `.osu` text with the storyboard events</returns>
    public static string InjectOsuEvents(string osu, Model.Storyboard storyboard, List<Model.OsbLayer> layers) =>
        InjectOsuEvents(new InjectOsuEventsOptions { Osu = osu, Storyboard = storyboard, Layers = layers });

    /// <summary>
    /// Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
    /// </summary>
    /// <param name="osu">The `.osu` file text.</param>
    /// <param name="storyboard">The storyboard whose events are written.</param>
    /// <param name="layers">Only the objects on these osu! layers (difficulty-specific layers); every layer when empty.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The `.osu` text with the storyboard events</returns>
    public static string InjectOsuEvents(string osu, Model.Storyboard storyboard, List<Model.OsbLayer> layers, InjectOsuEventsOptions options)
    {
        options.Osu = osu;
        options.Storyboard = storyboard;
        options.Layers = layers;
        return InjectOsuEvents(options);
    }

    /// <summary>
    /// Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
    /// </summary>
    /// <param name="options">`IO.injectOsuEvents`: write a storyboard's events into a `.osu` file.</param>
    /// <returns>The `.osu` text with the storyboard events</returns>
    public static string InjectOsuEvents(InjectOsuEventsOptions options) => Api.InjectOsuEvents(new Model.InjectOsuEventsRequest(exportSettings: options.ExportSettings, layers: options.Layers, osu: options.Osu, storyboard: options.Storyboard)).Value;

    /// <summary>
    /// Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.
    /// </summary>
    /// <returns>The detected host environment name</returns>
    public static string InstallGlobalHost() => Api.InstallGlobalHost().Value;

    /// <summary>
    /// Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment. Synchronous variant of `IO.installGlobalHost`.
    /// </summary>
    /// <returns>The detected host environment name</returns>
    public static string InstallGlobalHostSync() => Api.InstallGlobalHostSync().Value;

    /// <summary>
    /// Whether a path is a directory.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>Whether the path is a directory</returns>
    public static bool IsDir(string path) =>
        IsDir(new PathOptions { Path = path });

    /// <summary>
    /// Whether a path is a directory.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>Whether the path is a directory</returns>
    public static bool IsDir(PathOptions options) => Api.IsDir(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Whether a path is a directory. Synchronous variant of `IO.isDir`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>Whether the path is a directory</returns>
    public static bool IsDirSync(string path) =>
        IsDirSync(new PathOptions { Path = path });

    /// <summary>
    /// Whether a path is a directory. Synchronous variant of `IO.isDir`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>Whether the path is a directory</returns>
    public static bool IsDirSync(PathOptions options) => Api.IsDirSync(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Whether a path is a regular file.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>Whether the path is a file</returns>
    public static bool IsFile(string path) =>
        IsFile(new PathOptions { Path = path });

    /// <summary>
    /// Whether a path is a regular file.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>Whether the path is a file</returns>
    public static bool IsFile(PathOptions options) => Api.IsFile(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Whether a path is a regular file. Synchronous variant of `IO.isFile`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>Whether the path is a file</returns>
    public static bool IsFileSync(string path) =>
        IsFileSync(new PathOptions { Path = path });

    /// <summary>
    /// Whether a path is a regular file. Synchronous variant of `IO.isFile`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>Whether the path is a file</returns>
    public static bool IsFileSync(PathOptions options) => Api.IsFileSync(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// List a directory's entry names, sorted.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The sorted directory entry names</returns>
    public static Model.IoListResult List(string path) =>
        List(new PathOptions { Path = path });

    /// <summary>
    /// List a directory's entry names, sorted.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The sorted directory entry names</returns>
    public static Model.IoListResult List(PathOptions options) => Api.List(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
    /// </summary>
    /// <param name="path">The directory path.</param>
    /// <returns>The directory entries with their stats</returns>
    public static Model.IoListEntriesResult ListEntries(string path) =>
        ListEntries(new IoListEntriesOptions { Path = path });

    /// <summary>
    /// List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
    /// </summary>
    /// <param name="path">The directory path.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The directory entries with their stats</returns>
    public static Model.IoListEntriesResult ListEntries(string path, IoListEntriesOptions options)
    {
        options.Path = path;
        return ListEntries(options);
    }

    /// <summary>
    /// List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
    /// </summary>
    /// <param name="options">A request to list a directory's entries with their stats.</param>
    /// <returns>The directory entries with their stats</returns>
    public static Model.IoListEntriesResult ListEntries(IoListEntriesOptions options) => Api.ListEntries(new Model.IoListEntriesRequest(path: options.Path, recursive: options.Recursive));

    /// <summary>
    /// List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.
    /// </summary>
    /// <param name="path">The directory path.</param>
    /// <returns>The directory entries with their stats</returns>
    public static Model.IoListEntriesResult ListEntriesSync(string path) =>
        ListEntriesSync(new IoListEntriesOptions { Path = path });

    /// <summary>
    /// List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.
    /// </summary>
    /// <param name="path">The directory path.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The directory entries with their stats</returns>
    public static Model.IoListEntriesResult ListEntriesSync(string path, IoListEntriesOptions options)
    {
        options.Path = path;
        return ListEntriesSync(options);
    }

    /// <summary>
    /// List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.
    /// </summary>
    /// <param name="options">A request to list a directory's entries with their stats.</param>
    /// <returns>The directory entries with their stats</returns>
    public static Model.IoListEntriesResult ListEntriesSync(IoListEntriesOptions options) => Api.ListEntriesSync(new Model.IoListEntriesRequest(path: options.Path, recursive: options.Recursive));

    /// <summary>
    /// List a directory's entry names, sorted. Synchronous variant of `IO.list`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The sorted directory entry names</returns>
    public static Model.IoListResult ListSync(string path) =>
        ListSync(new PathOptions { Path = path });

    /// <summary>
    /// List a directory's entry names, sorted. Synchronous variant of `IO.list`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The sorted directory entry names</returns>
    public static Model.IoListResult ListSync(PathOptions options) => Api.ListSync(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Return when a file or directory was last modified, in milliseconds since the Unix epoch.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The modification time in milliseconds since the Unix epoch</returns>
    public static double ModifiedTime(string path) =>
        ModifiedTime(new PathOptions { Path = path });

    /// <summary>
    /// Return when a file or directory was last modified, in milliseconds since the Unix epoch.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The modification time in milliseconds since the Unix epoch</returns>
    public static double ModifiedTime(PathOptions options) => Api.ModifiedTime(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The modification time in milliseconds since the Unix epoch</returns>
    public static double ModifiedTimeSync(string path) =>
        ModifiedTimeSync(new PathOptions { Path = path });

    /// <summary>
    /// Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The modification time in milliseconds since the Unix epoch</returns>
    public static double ModifiedTimeSync(PathOptions options) => Api.ModifiedTimeSync(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Open a chunked read stream over a file and return its session handle.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The opened stream session handle</returns>
    public static Model.IoStreamHandle OpenReadStream(string path) =>
        OpenReadStream(new PathOptions { Path = path });

    /// <summary>
    /// Open a chunked read stream over a file and return its session handle.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The opened stream session handle</returns>
    public static Model.IoStreamHandle OpenReadStream(PathOptions options) => Api.OpenReadStream(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Open a chunked read stream over a file and return its session handle. Synchronous variant of `IO.openReadStream`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The opened stream session handle</returns>
    public static Model.IoStreamHandle OpenReadStreamSync(string path) =>
        OpenReadStreamSync(new PathOptions { Path = path });

    /// <summary>
    /// Open a chunked read stream over a file and return its session handle. Synchronous variant of `IO.openReadStream`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The opened stream session handle</returns>
    public static Model.IoStreamHandle OpenReadStreamSync(PathOptions options) => Api.OpenReadStreamSync(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Open a chunked write stream targeting a file and return its session handle.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The opened stream session handle</returns>
    public static Model.IoStreamHandle OpenWriteStream(string path) =>
        OpenWriteStream(new PathOptions { Path = path });

    /// <summary>
    /// Open a chunked write stream targeting a file and return its session handle.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The opened stream session handle</returns>
    public static Model.IoStreamHandle OpenWriteStream(PathOptions options) => Api.OpenWriteStream(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Open a chunked write stream targeting a file and return its session handle. Synchronous variant of `IO.openWriteStream`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The opened stream session handle</returns>
    public static Model.IoStreamHandle OpenWriteStreamSync(string path) =>
        OpenWriteStreamSync(new PathOptions { Path = path });

    /// <summary>
    /// Open a chunked write stream targeting a file and return its session handle. Synchronous variant of `IO.openWriteStream`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The opened stream session handle</returns>
    public static Model.IoStreamHandle OpenWriteStreamSync(PathOptions options) => Api.OpenWriteStreamSync(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <returns>The chosen file paths (at most one)</returns>
    public static Model.IoPickResult PickFile() =>
        PickFile(new IoPickerOptions {  });

    /// <summary>
    /// Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <returns>The chosen file paths (at most one)</returns>
    public static Model.IoPickResult PickFile(List<Model.IoPickerFilter> filters) =>
        PickFile(new IoPickerOptions { Filters = filters });

    /// <summary>
    /// Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The chosen file paths (at most one)</returns>
    public static Model.IoPickResult PickFile(List<Model.IoPickerFilter> filters, IoPickerOptions options)
    {
        options.Filters = filters;
        return PickFile(options);
    }

    /// <summary>
    /// Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="options">A request for a native file, folder or save picker dialog.</param>
    /// <returns>The chosen file paths (at most one)</returns>
    public static Model.IoPickResult PickFile(IoPickerOptions options) => Api.PickFile(new Model.IoPickerRequest(filters: options.Filters, initialDirectory: options.InitialDirectory, suggestedName: options.SuggestedName, title: options.Title));

    /// <summary>
    /// Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
    /// </summary>
    /// <returns>The chosen file paths (at most one)</returns>
    public static Model.IoPickResult PickFileSync() =>
        PickFileSync(new IoPickerOptions {  });

    /// <summary>
    /// Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <returns>The chosen file paths (at most one)</returns>
    public static Model.IoPickResult PickFileSync(List<Model.IoPickerFilter> filters) =>
        PickFileSync(new IoPickerOptions { Filters = filters });

    /// <summary>
    /// Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The chosen file paths (at most one)</returns>
    public static Model.IoPickResult PickFileSync(List<Model.IoPickerFilter> filters, IoPickerOptions options)
    {
        options.Filters = filters;
        return PickFileSync(options);
    }

    /// <summary>
    /// Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
    /// </summary>
    /// <param name="options">A request for a native file, folder or save picker dialog.</param>
    /// <returns>The chosen file paths (at most one)</returns>
    public static Model.IoPickResult PickFileSync(IoPickerOptions options) => Api.PickFileSync(new Model.IoPickerRequest(filters: options.Filters, initialDirectory: options.InitialDirectory, suggestedName: options.SuggestedName, title: options.Title));

    /// <summary>
    /// Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <returns>The chosen file paths</returns>
    public static Model.IoPickResult PickFiles() =>
        PickFiles(new IoPickerOptions {  });

    /// <summary>
    /// Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <returns>The chosen file paths</returns>
    public static Model.IoPickResult PickFiles(List<Model.IoPickerFilter> filters) =>
        PickFiles(new IoPickerOptions { Filters = filters });

    /// <summary>
    /// Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The chosen file paths</returns>
    public static Model.IoPickResult PickFiles(List<Model.IoPickerFilter> filters, IoPickerOptions options)
    {
        options.Filters = filters;
        return PickFiles(options);
    }

    /// <summary>
    /// Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="options">A request for a native file, folder or save picker dialog.</param>
    /// <returns>The chosen file paths</returns>
    public static Model.IoPickResult PickFiles(IoPickerOptions options) => Api.PickFiles(new Model.IoPickerRequest(filters: options.Filters, initialDirectory: options.InitialDirectory, suggestedName: options.SuggestedName, title: options.Title));

    /// <summary>
    /// Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
    /// </summary>
    /// <returns>The chosen file paths</returns>
    public static Model.IoPickResult PickFilesSync() =>
        PickFilesSync(new IoPickerOptions {  });

    /// <summary>
    /// Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <returns>The chosen file paths</returns>
    public static Model.IoPickResult PickFilesSync(List<Model.IoPickerFilter> filters) =>
        PickFilesSync(new IoPickerOptions { Filters = filters });

    /// <summary>
    /// Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The chosen file paths</returns>
    public static Model.IoPickResult PickFilesSync(List<Model.IoPickerFilter> filters, IoPickerOptions options)
    {
        options.Filters = filters;
        return PickFilesSync(options);
    }

    /// <summary>
    /// Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
    /// </summary>
    /// <param name="options">A request for a native file, folder or save picker dialog.</param>
    /// <returns>The chosen file paths</returns>
    public static Model.IoPickResult PickFilesSync(IoPickerOptions options) => Api.PickFilesSync(new Model.IoPickerRequest(filters: options.Filters, initialDirectory: options.InitialDirectory, suggestedName: options.SuggestedName, title: options.Title));

    /// <summary>
    /// Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <returns>The chosen folder paths (at most one)</returns>
    public static Model.IoPickResult PickFolder() =>
        PickFolder(new IoPickerOptions {  });

    /// <summary>
    /// Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <returns>The chosen folder paths (at most one)</returns>
    public static Model.IoPickResult PickFolder(List<Model.IoPickerFilter> filters) =>
        PickFolder(new IoPickerOptions { Filters = filters });

    /// <summary>
    /// Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The chosen folder paths (at most one)</returns>
    public static Model.IoPickResult PickFolder(List<Model.IoPickerFilter> filters, IoPickerOptions options)
    {
        options.Filters = filters;
        return PickFolder(options);
    }

    /// <summary>
    /// Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="options">A request for a native file, folder or save picker dialog.</param>
    /// <returns>The chosen folder paths (at most one)</returns>
    public static Model.IoPickResult PickFolder(IoPickerOptions options) => Api.PickFolder(new Model.IoPickerRequest(filters: options.Filters, initialDirectory: options.InitialDirectory, suggestedName: options.SuggestedName, title: options.Title));

    /// <summary>
    /// Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
    /// </summary>
    /// <returns>The chosen folder paths (at most one)</returns>
    public static Model.IoPickResult PickFolderSync() =>
        PickFolderSync(new IoPickerOptions {  });

    /// <summary>
    /// Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <returns>The chosen folder paths (at most one)</returns>
    public static Model.IoPickResult PickFolderSync(List<Model.IoPickerFilter> filters) =>
        PickFolderSync(new IoPickerOptions { Filters = filters });

    /// <summary>
    /// Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The chosen folder paths (at most one)</returns>
    public static Model.IoPickResult PickFolderSync(List<Model.IoPickerFilter> filters, IoPickerOptions options)
    {
        options.Filters = filters;
        return PickFolderSync(options);
    }

    /// <summary>
    /// Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
    /// </summary>
    /// <param name="options">A request for a native file, folder or save picker dialog.</param>
    /// <returns>The chosen folder paths (at most one)</returns>
    public static Model.IoPickResult PickFolderSync(IoPickerOptions options) => Api.PickFolderSync(new Model.IoPickerRequest(filters: options.Filters, initialDirectory: options.InitialDirectory, suggestedName: options.SuggestedName, title: options.Title));

    /// <summary>
    /// Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <returns>The chosen folder paths</returns>
    public static Model.IoPickResult PickFolders() =>
        PickFolders(new IoPickerOptions {  });

    /// <summary>
    /// Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <returns>The chosen folder paths</returns>
    public static Model.IoPickResult PickFolders(List<Model.IoPickerFilter> filters) =>
        PickFolders(new IoPickerOptions { Filters = filters });

    /// <summary>
    /// Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The chosen folder paths</returns>
    public static Model.IoPickResult PickFolders(List<Model.IoPickerFilter> filters, IoPickerOptions options)
    {
        options.Filters = filters;
        return PickFolders(options);
    }

    /// <summary>
    /// Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="options">A request for a native file, folder or save picker dialog.</param>
    /// <returns>The chosen folder paths</returns>
    public static Model.IoPickResult PickFolders(IoPickerOptions options) => Api.PickFolders(new Model.IoPickerRequest(filters: options.Filters, initialDirectory: options.InitialDirectory, suggestedName: options.SuggestedName, title: options.Title));

    /// <summary>
    /// Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
    /// </summary>
    /// <returns>The chosen folder paths</returns>
    public static Model.IoPickResult PickFoldersSync() =>
        PickFoldersSync(new IoPickerOptions {  });

    /// <summary>
    /// Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <returns>The chosen folder paths</returns>
    public static Model.IoPickResult PickFoldersSync(List<Model.IoPickerFilter> filters) =>
        PickFoldersSync(new IoPickerOptions { Filters = filters });

    /// <summary>
    /// Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The chosen folder paths</returns>
    public static Model.IoPickResult PickFoldersSync(List<Model.IoPickerFilter> filters, IoPickerOptions options)
    {
        options.Filters = filters;
        return PickFoldersSync(options);
    }

    /// <summary>
    /// Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
    /// </summary>
    /// <param name="options">A request for a native file, folder or save picker dialog.</param>
    /// <returns>The chosen folder paths</returns>
    public static Model.IoPickResult PickFoldersSync(IoPickerOptions options) => Api.PickFoldersSync(new Model.IoPickerRequest(filters: options.Filters, initialDirectory: options.InitialDirectory, suggestedName: options.SuggestedName, title: options.Title));

    /// <summary>
    /// Read a file into a byte array.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The file's bytes</returns>
    public static Model.IoReadResult Read(string path) =>
        Read(new PathOptions { Path = path });

    /// <summary>
    /// Read a file into a byte array.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The file's bytes</returns>
    public static Model.IoReadResult Read(PathOptions options) => Api.Read(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Read a file as a binary payload with a media type inferred from its extension.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The file's bytes and media type</returns>
    public static Model.IoBlob ReadBlob(string path) =>
        ReadBlob(new PathOptions { Path = path });

    /// <summary>
    /// Read a file as a binary payload with a media type inferred from its extension.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The file's bytes and media type</returns>
    public static Model.IoBlob ReadBlob(PathOptions options) => Api.ReadBlob(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Read a file as a binary payload with a media type inferred from its extension. Synchronous variant of `IO.readBlob`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The file's bytes and media type</returns>
    public static Model.IoBlob ReadBlobSync(string path) =>
        ReadBlobSync(new PathOptions { Path = path });

    /// <summary>
    /// Read a file as a binary payload with a media type inferred from its extension. Synchronous variant of `IO.readBlob`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The file's bytes and media type</returns>
    public static Model.IoBlob ReadBlobSync(PathOptions options) => Api.ReadBlobSync(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Read a file into an owned byte buffer.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The file's bytes as a buffer</returns>
    public static Model.IoBuffer ReadBuffer(string path) =>
        ReadBuffer(new PathOptions { Path = path });

    /// <summary>
    /// Read a file into an owned byte buffer.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The file's bytes as a buffer</returns>
    public static Model.IoBuffer ReadBuffer(PathOptions options) => Api.ReadBuffer(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Read a file into an owned byte buffer. Synchronous variant of `IO.readBuffer`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The file's bytes as a buffer</returns>
    public static Model.IoBuffer ReadBufferSync(string path) =>
        ReadBufferSync(new PathOptions { Path = path });

    /// <summary>
    /// Read a file into an owned byte buffer. Synchronous variant of `IO.readBuffer`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The file's bytes as a buffer</returns>
    public static Model.IoBuffer ReadBufferSync(PathOptions options) => Api.ReadBufferSync(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Read the next chunk from an open read stream.
    /// </summary>
    /// <param name="id">The stream session id returned by `IO.openReadStream`.</param>
    /// <returns>The next chunk and whether the stream ended</returns>
    public static Model.IoStreamChunk ReadStreamChunk(string id) =>
        ReadStreamChunk(new IoReadStreamChunkOptions { Id = id });

    /// <summary>
    /// Read the next chunk from an open read stream.
    /// </summary>
    /// <param name="id">The stream session id returned by `IO.openReadStream`.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The next chunk and whether the stream ended</returns>
    public static Model.IoStreamChunk ReadStreamChunk(string id, IoReadStreamChunkOptions options)
    {
        options.Id = id;
        return ReadStreamChunk(options);
    }

    /// <summary>
    /// Read the next chunk from an open read stream.
    /// </summary>
    /// <param name="options">A request to read the next chunk of an open read stream.</param>
    /// <returns>The next chunk and whether the stream ended</returns>
    public static Model.IoStreamChunk ReadStreamChunk(IoReadStreamChunkOptions options) => Api.ReadStreamChunk(new Model.IoReadStreamChunkRequest(id: options.Id, maxBytes: options.MaxBytes));

    /// <summary>
    /// Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.
    /// </summary>
    /// <param name="id">The stream session id returned by `IO.openReadStream`.</param>
    /// <returns>The next chunk and whether the stream ended</returns>
    public static Model.IoStreamChunk ReadStreamChunkSync(string id) =>
        ReadStreamChunkSync(new IoReadStreamChunkOptions { Id = id });

    /// <summary>
    /// Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.
    /// </summary>
    /// <param name="id">The stream session id returned by `IO.openReadStream`.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The next chunk and whether the stream ended</returns>
    public static Model.IoStreamChunk ReadStreamChunkSync(string id, IoReadStreamChunkOptions options)
    {
        options.Id = id;
        return ReadStreamChunkSync(options);
    }

    /// <summary>
    /// Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.
    /// </summary>
    /// <param name="options">A request to read the next chunk of an open read stream.</param>
    /// <returns>The next chunk and whether the stream ended</returns>
    public static Model.IoStreamChunk ReadStreamChunkSync(IoReadStreamChunkOptions options) => Api.ReadStreamChunkSync(new Model.IoReadStreamChunkRequest(id: options.Id, maxBytes: options.MaxBytes));

    /// <summary>
    /// Read a file into a UTF-8 string.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The file's UTF-8 text</returns>
    public static string ReadString(string path) =>
        ReadString(new PathOptions { Path = path });

    /// <summary>
    /// Read a file into a UTF-8 string.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The file's UTF-8 text</returns>
    public static string ReadString(PathOptions options) => Api.ReadString(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The file's UTF-8 text</returns>
    public static string ReadStringSync(string path) =>
        ReadStringSync(new PathOptions { Path = path });

    /// <summary>
    /// Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The file's UTF-8 text</returns>
    public static string ReadStringSync(PathOptions options) => Api.ReadStringSync(new Model.PathRequest(path: options.Path)).Value;

    /// <summary>
    /// Read a file into a byte array. Synchronous variant of `IO.read`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The file's bytes</returns>
    public static Model.IoReadResult ReadSync(string path) =>
        ReadSync(new PathOptions { Path = path });

    /// <summary>
    /// Read a file into a byte array. Synchronous variant of `IO.read`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The file's bytes</returns>
    public static Model.IoReadResult ReadSync(PathOptions options) => Api.ReadSync(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Remove an empty directory.
    /// </summary>
    /// <param name="path">The input file path.</param>
    public static void RemoveDir(string path) =>
        RemoveDir(new PathOptions { Path = path });

    /// <summary>
    /// Remove an empty directory.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public static void RemoveDir(PathOptions options)
    {
        Api.RemoveDir(new Model.PathRequest(path: options.Path));
    }

    /// <summary>
    /// Remove a directory and everything inside it.
    /// </summary>
    /// <param name="path">The input file path.</param>
    public static void RemoveDirAll(string path) =>
        RemoveDirAll(new PathOptions { Path = path });

    /// <summary>
    /// Remove a directory and everything inside it.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public static void RemoveDirAll(PathOptions options)
    {
        Api.RemoveDirAll(new Model.PathRequest(path: options.Path));
    }

    /// <summary>
    /// Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    public static void RemoveDirAllSync(string path) =>
        RemoveDirAllSync(new PathOptions { Path = path });

    /// <summary>
    /// Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public static void RemoveDirAllSync(PathOptions options)
    {
        Api.RemoveDirAllSync(new Model.PathRequest(path: options.Path));
    }

    /// <summary>
    /// Remove an empty directory. Synchronous variant of `IO.removeDir`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    public static void RemoveDirSync(string path) =>
        RemoveDirSync(new PathOptions { Path = path });

    /// <summary>
    /// Remove an empty directory. Synchronous variant of `IO.removeDir`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public static void RemoveDirSync(PathOptions options)
    {
        Api.RemoveDirSync(new Model.PathRequest(path: options.Path));
    }

    /// <summary>
    /// Remove a file.
    /// </summary>
    /// <param name="path">The input file path.</param>
    public static void RemoveFile(string path) =>
        RemoveFile(new PathOptions { Path = path });

    /// <summary>
    /// Remove a file.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public static void RemoveFile(PathOptions options)
    {
        Api.RemoveFile(new Model.PathRequest(path: options.Path));
    }

    /// <summary>
    /// Remove a file. Synchronous variant of `IO.removeFile`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    public static void RemoveFileSync(string path) =>
        RemoveFileSync(new PathOptions { Path = path });

    /// <summary>
    /// Remove a file. Synchronous variant of `IO.removeFile`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public static void RemoveFileSync(PathOptions options)
    {
        Api.RemoveFileSync(new Model.PathRequest(path: options.Path));
    }

    /// <summary>
    /// Rename or move a file from one path to another.
    /// </summary>
    /// <param name="from">The source path.</param>
    /// <param name="to">The destination path.</param>
    public static void Rename(string from, string to) =>
        Rename(new IoTransferOptions { From = from, To = to });

    /// <summary>
    /// Rename or move a file from one path to another.
    /// </summary>
    /// <param name="options">A request to copy or rename a path.</param>
    public static void Rename(IoTransferOptions options)
    {
        Api.Rename(new Model.IoTransferRequest(from: options.From, to: options.To));
    }

    /// <summary>
    /// Rename or move a file from one path to another. Synchronous variant of `IO.rename`.
    /// </summary>
    /// <param name="from">The source path.</param>
    /// <param name="to">The destination path.</param>
    public static void RenameSync(string from, string to) =>
        RenameSync(new IoTransferOptions { From = from, To = to });

    /// <summary>
    /// Rename or move a file from one path to another. Synchronous variant of `IO.rename`.
    /// </summary>
    /// <param name="options">A request to copy or rename a path.</param>
    public static void RenameSync(IoTransferOptions options)
    {
        Api.RenameSync(new Model.IoTransferRequest(from: options.From, to: options.To));
    }

    /// <summary>
    /// Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <returns>The chosen save file path (at most one)</returns>
    public static Model.IoPickResult SaveFile() =>
        SaveFile(new IoPickerOptions {  });

    /// <summary>
    /// Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <returns>The chosen save file path (at most one)</returns>
    public static Model.IoPickResult SaveFile(List<Model.IoPickerFilter> filters) =>
        SaveFile(new IoPickerOptions { Filters = filters });

    /// <summary>
    /// Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The chosen save file path (at most one)</returns>
    public static Model.IoPickResult SaveFile(List<Model.IoPickerFilter> filters, IoPickerOptions options)
    {
        options.Filters = filters;
        return SaveFile(options);
    }

    /// <summary>
    /// Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
    /// </summary>
    /// <param name="options">A request for a native file, folder or save picker dialog.</param>
    /// <returns>The chosen save file path (at most one)</returns>
    public static Model.IoPickResult SaveFile(IoPickerOptions options) => Api.SaveFile(new Model.IoPickerRequest(filters: options.Filters, initialDirectory: options.InitialDirectory, suggestedName: options.SuggestedName, title: options.Title));

    /// <summary>
    /// Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
    /// </summary>
    /// <returns>The chosen save file path (at most one)</returns>
    public static Model.IoPickResult SaveFileSync() =>
        SaveFileSync(new IoPickerOptions {  });

    /// <summary>
    /// Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <returns>The chosen save file path (at most one)</returns>
    public static Model.IoPickResult SaveFileSync(List<Model.IoPickerFilter> filters) =>
        SaveFileSync(new IoPickerOptions { Filters = filters });

    /// <summary>
    /// Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
    /// </summary>
    /// <param name="filters">File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The chosen save file path (at most one)</returns>
    public static Model.IoPickResult SaveFileSync(List<Model.IoPickerFilter> filters, IoPickerOptions options)
    {
        options.Filters = filters;
        return SaveFileSync(options);
    }

    /// <summary>
    /// Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
    /// </summary>
    /// <param name="options">A request for a native file, folder or save picker dialog.</param>
    /// <returns>The chosen save file path (at most one)</returns>
    public static Model.IoPickResult SaveFileSync(IoPickerOptions options) => Api.SaveFileSync(new Model.IoPickerRequest(filters: options.Filters, initialDirectory: options.InitialDirectory, suggestedName: options.SuggestedName, title: options.Title));

    /// <summary>
    /// Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
    /// </summary>
    /// <param name="path">The file path.</param>
    public static void SetModifiedTime(string path) =>
        SetModifiedTime(new IoSetModifiedOptions { Path = path });

    /// <summary>
    /// Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
    /// </summary>
    /// <param name="path">The file path.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public static void SetModifiedTime(string path, IoSetModifiedOptions options)
    {
        options.Path = path;
        SetModifiedTime(options);
    }

    /// <summary>
    /// Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
    /// </summary>
    /// <param name="options">A request to set when a file was last modified.</param>
    public static void SetModifiedTime(IoSetModifiedOptions options)
    {
        Api.SetModifiedTime(new Model.IoSetModifiedRequest(modifiedMs: options.ModifiedMs, path: options.Path));
    }

    /// <summary>
    /// Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.
    /// </summary>
    /// <param name="path">The file path.</param>
    public static void SetModifiedTimeSync(string path) =>
        SetModifiedTimeSync(new IoSetModifiedOptions { Path = path });

    /// <summary>
    /// Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.
    /// </summary>
    /// <param name="path">The file path.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public static void SetModifiedTimeSync(string path, IoSetModifiedOptions options)
    {
        options.Path = path;
        SetModifiedTimeSync(options);
    }

    /// <summary>
    /// Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.
    /// </summary>
    /// <param name="options">A request to set when a file was last modified.</param>
    public static void SetModifiedTimeSync(IoSetModifiedOptions options)
    {
        Api.SetModifiedTimeSync(new Model.IoSetModifiedRequest(modifiedMs: options.ModifiedMs, path: options.Path));
    }

    /// <summary>
    /// Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The path stat</returns>
    public static Model.IoStat Stat(string path) =>
        Stat(new PathOptions { Path = path });

    /// <summary>
    /// Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The path stat</returns>
    public static Model.IoStat Stat(PathOptions options) => Api.Stat(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The path stat</returns>
    public static Model.IoStat StatSync(string path) =>
        StatSync(new PathOptions { Path = path });

    /// <summary>
    /// Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The path stat</returns>
    public static Model.IoStat StatSync(PathOptions options) => Api.StatSync(new Model.PathRequest(path: options.Path));

    /// <summary>
    /// Return the temporary directory used by the active filesystem context.
    /// </summary>
    /// <returns>The temporary directory path</returns>
    public static string TempDir() => Api.TempDir().Value;

    /// <summary>
    /// Return the temporary directory used by the active filesystem context. Synchronous variant of `IO.tempDir`.
    /// </summary>
    /// <returns>The temporary directory path</returns>
    public static string TempDirSync() => Api.TempDirSync().Value;

    /// <summary>
    /// Return a unique path inside the temporary directory (not created).
    /// </summary>
    /// <returns>The unique temporary path</returns>
    public static string TempPath() =>
        TempPath(new IoTempPathOptions {  });

    /// <summary>
    /// Return a unique path inside the temporary directory (not created).
    /// </summary>
    /// <param name="prefix">The file-name prefix (default `osbtk`).</param>
    /// <returns>The unique temporary path</returns>
    public static string TempPath(string prefix) =>
        TempPath(new IoTempPathOptions { Prefix = prefix });

    /// <summary>
    /// Return a unique path inside the temporary directory (not created).
    /// </summary>
    /// <param name="options">A request for a unique path inside the temporary directory.</param>
    /// <returns>The unique temporary path</returns>
    public static string TempPath(IoTempPathOptions options) => Api.TempPath(new Model.IoTempPathRequest(prefix: options.Prefix)).Value;

    /// <summary>
    /// Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.
    /// </summary>
    /// <returns>The unique temporary path</returns>
    public static string TempPathSync() =>
        TempPathSync(new IoTempPathOptions {  });

    /// <summary>
    /// Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.
    /// </summary>
    /// <param name="prefix">The file-name prefix (default `osbtk`).</param>
    /// <returns>The unique temporary path</returns>
    public static string TempPathSync(string prefix) =>
        TempPathSync(new IoTempPathOptions { Prefix = prefix });

    /// <summary>
    /// Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.
    /// </summary>
    /// <param name="options">A request for a unique path inside the temporary directory.</param>
    /// <returns>The unique temporary path</returns>
    public static string TempPathSync(IoTempPathOptions options) => Api.TempPathSync(new Model.IoTempPathRequest(prefix: options.Prefix)).Value;

    /// <summary>
    /// Create a file when it is missing, then set its modification time to now.
    /// </summary>
    /// <param name="path">The input file path.</param>
    public static void Touch(string path) =>
        Touch(new PathOptions { Path = path });

    /// <summary>
    /// Create a file when it is missing, then set its modification time to now.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public static void Touch(PathOptions options)
    {
        Api.Touch(new Model.PathRequest(path: options.Path));
    }

    /// <summary>
    /// Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.
    /// </summary>
    /// <param name="path">The input file path.</param>
    public static void TouchSync(string path) =>
        TouchSync(new PathOptions { Path = path });

    /// <summary>
    /// Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    public static void TouchSync(PathOptions options)
    {
        Api.TouchSync(new Model.PathRequest(path: options.Path));
    }

    /// <summary>
    /// Write bytes to a file and return whether the content was written, the written content and resolved path.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="content">The bytes to write.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult Write(string path, List<int> content) =>
        Write(new IoWriteOptions { Path = path, Content = content });

    /// <summary>
    /// Write bytes to a file and return whether the content was written, the written content and resolved path.
    /// </summary>
    /// <param name="options">A request to write raw bytes to a file.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult Write(IoWriteOptions options) => Api.Write(new Model.IoWriteRequest(content: options.Content, path: options.Path));

    /// <summary>
    /// Write a binary payload to a file and return the written bytes' write result.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="blob">The blob to write.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult WriteBlob(string path, Model.IoBlob blob) =>
        WriteBlob(new IoWriteBlobOptions { Path = path, Blob = blob });

    /// <summary>
    /// Write a binary payload to a file and return the written bytes' write result.
    /// </summary>
    /// <param name="options">A request to write or append a blob to a file.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult WriteBlob(IoWriteBlobOptions options) => Api.WriteBlob(new Model.IoWriteBlobRequest(blob: options.Blob, path: options.Path));

    /// <summary>
    /// Write a binary payload to a file and return the written bytes' write result. Synchronous variant of `IO.writeBlob`.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="blob">The blob to write.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult WriteBlobSync(string path, Model.IoBlob blob) =>
        WriteBlobSync(new IoWriteBlobOptions { Path = path, Blob = blob });

    /// <summary>
    /// Write a binary payload to a file and return the written bytes' write result. Synchronous variant of `IO.writeBlob`.
    /// </summary>
    /// <param name="options">A request to write or append a blob to a file.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult WriteBlobSync(IoWriteBlobOptions options) => Api.WriteBlobSync(new Model.IoWriteBlobRequest(blob: options.Blob, path: options.Path));

    /// <summary>
    /// Write a byte buffer to a file and return the written buffer's write result.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="buffer">The buffer to write.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult WriteBuffer(string path, Model.IoBuffer buffer) =>
        WriteBuffer(new IoWriteBufferOptions { Path = path, Buffer = buffer });

    /// <summary>
    /// Write a byte buffer to a file and return the written buffer's write result.
    /// </summary>
    /// <param name="options">A request to write or append a byte buffer to a file.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult WriteBuffer(IoWriteBufferOptions options) => Api.WriteBuffer(new Model.IoWriteBufferRequest(buffer: options.Buffer, path: options.Path));

    /// <summary>
    /// Write a byte buffer to a file and return the written buffer's write result. Synchronous variant of `IO.writeBuffer`.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="buffer">The buffer to write.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult WriteBufferSync(string path, Model.IoBuffer buffer) =>
        WriteBufferSync(new IoWriteBufferOptions { Path = path, Buffer = buffer });

    /// <summary>
    /// Write a byte buffer to a file and return the written buffer's write result. Synchronous variant of `IO.writeBuffer`.
    /// </summary>
    /// <param name="options">A request to write or append a byte buffer to a file.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult WriteBufferSync(IoWriteBufferOptions options) => Api.WriteBufferSync(new Model.IoWriteBufferRequest(buffer: options.Buffer, path: options.Path));

    /// <summary>
    /// Append a chunk of bytes to an open write stream.
    /// </summary>
    /// <param name="id">The stream session id returned by `IO.openWriteStream`.</param>
    /// <param name="content">The bytes to append to the stream.</param>
    public static void WriteStreamChunk(string id, List<int> content) =>
        WriteStreamChunk(new IoWriteStreamChunkOptions { Id = id, Content = content });

    /// <summary>
    /// Append a chunk of bytes to an open write stream.
    /// </summary>
    /// <param name="options">A request to append a chunk to an open write stream.</param>
    public static void WriteStreamChunk(IoWriteStreamChunkOptions options)
    {
        Api.WriteStreamChunk(new Model.IoWriteStreamChunkRequest(content: options.Content, id: options.Id));
    }

    /// <summary>
    /// Append a chunk of bytes to an open write stream. Synchronous variant of `IO.writeStreamChunk`.
    /// </summary>
    /// <param name="id">The stream session id returned by `IO.openWriteStream`.</param>
    /// <param name="content">The bytes to append to the stream.</param>
    public static void WriteStreamChunkSync(string id, List<int> content) =>
        WriteStreamChunkSync(new IoWriteStreamChunkOptions { Id = id, Content = content });

    /// <summary>
    /// Append a chunk of bytes to an open write stream. Synchronous variant of `IO.writeStreamChunk`.
    /// </summary>
    /// <param name="options">A request to append a chunk to an open write stream.</param>
    public static void WriteStreamChunkSync(IoWriteStreamChunkOptions options)
    {
        Api.WriteStreamChunkSync(new Model.IoWriteStreamChunkRequest(content: options.Content, id: options.Id));
    }

    /// <summary>
    /// Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="content">The UTF-8 text to write.</param>
    /// <returns>The written text, resolved file path and persisted flag</returns>
    public static Model.IoWriteTextResult WriteString(string path, string content) =>
        WriteString(new IoWriteTextOptions { Path = path, Content = content });

    /// <summary>
    /// Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
    /// </summary>
    /// <param name="options">A request to write UTF-8 text to a file.</param>
    /// <returns>The written text, resolved file path and persisted flag</returns>
    public static Model.IoWriteTextResult WriteString(IoWriteTextOptions options) => Api.WriteString(new Model.IoWriteTextRequest(content: options.Content, path: options.Path));

    /// <summary>
    /// Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="content">The UTF-8 text to write.</param>
    /// <returns>The written text, resolved file path and persisted flag</returns>
    public static Model.IoWriteTextResult WriteStringSync(string path, string content) =>
        WriteStringSync(new IoWriteTextOptions { Path = path, Content = content });

    /// <summary>
    /// Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.
    /// </summary>
    /// <param name="options">A request to write UTF-8 text to a file.</param>
    /// <returns>The written text, resolved file path and persisted flag</returns>
    public static Model.IoWriteTextResult WriteStringSync(IoWriteTextOptions options) => Api.WriteStringSync(new Model.IoWriteTextRequest(content: options.Content, path: options.Path));

    /// <summary>
    /// Write bytes to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.write`.
    /// </summary>
    /// <param name="path">The destination file path.</param>
    /// <param name="content">The bytes to write.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult WriteSync(string path, List<int> content) =>
        WriteSync(new IoWriteOptions { Path = path, Content = content });

    /// <summary>
    /// Write bytes to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.write`.
    /// </summary>
    /// <param name="options">A request to write raw bytes to a file.</param>
    /// <returns>The written bytes, resolved file path and persisted flag</returns>
    public static Model.IoWriteResult WriteSync(IoWriteOptions options) => Api.WriteSync(new Model.IoWriteRequest(content: options.Content, path: options.Path));
}
