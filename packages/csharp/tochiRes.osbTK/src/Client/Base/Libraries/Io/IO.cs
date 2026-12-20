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
    /// Detect the host environment the filesystem bridge is running in.
    /// </summary>
    /// <returns>The detected host environment name</returns>
    public static string Environment() => Api.Environment().Value;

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
    /// Read a .osb storyboard file and parse it into the typed storyboard model.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The parsed storyboard</returns>
    public static Model.Storyboard ImportOsb(string path) =>
        ImportOsb(new PathOptions { Path = path });

    /// <summary>
    /// Read a .osb storyboard file and parse it into the typed storyboard model.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The parsed storyboard</returns>
    public static Model.Storyboard ImportOsb(PathOptions options) => Api.ImportOsb(new Model.PathRequest(path: options.Path));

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
}
