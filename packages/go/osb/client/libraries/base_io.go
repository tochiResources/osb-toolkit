package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// iOBase is the stateless generated base client for IO.
type iOBase struct{}

// api returns the generated IO service bound to the shared stateless native bridge.
func (c iOBase) api() *osb.IOService {
	return osb.StatelessAPI().IOAPI
}

// Absolute: Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The absolute path
func (c iOBase) Absolute(ctx context.Context, options osbClient.PathOptions) (string, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().Absolute(ctx).PathRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// AbsoluteSync: Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The absolute path
func (c iOBase) AbsoluteSync(ctx context.Context, options osbClient.PathOptions) (string, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().AbsoluteSync(ctx).PathRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// Append: Append bytes to a file, creating it when missing.
//
// ctx: The request context.
// options: A request to write raw bytes to a file.
//
// returns: The bytes were appended
func (c iOBase) Append(ctx context.Context, options osbClient.IoWriteOptions) (*http.Response, error) {
	body := osb.NewIoWriteRequest(options.Content, options.Path)
	_, resp, err := c.api().Append(ctx).IoWriteRequest(*body).Execute()
	return resp, err
}

// AppendBlob: Append a binary payload to a file, creating it when missing.
//
// ctx: The request context.
// options: A request to write or append a blob to a file.
//
// returns: The blob was appended
func (c iOBase) AppendBlob(ctx context.Context, options osbClient.IoWriteBlobOptions) (*http.Response, error) {
	body := osb.NewIoWriteBlobRequest(options.Blob, options.Path)
	_, resp, err := c.api().AppendBlob(ctx).IoWriteBlobRequest(*body).Execute()
	return resp, err
}

// AppendBlobSync: Append a binary payload to a file, creating it when missing. Synchronous variant of `IO.appendBlob`.
//
// ctx: The request context.
// options: A request to write or append a blob to a file.
//
// returns: The blob was appended
func (c iOBase) AppendBlobSync(ctx context.Context, options osbClient.IoWriteBlobOptions) (*http.Response, error) {
	body := osb.NewIoWriteBlobRequest(options.Blob, options.Path)
	_, resp, err := c.api().AppendBlobSync(ctx).IoWriteBlobRequest(*body).Execute()
	return resp, err
}

// AppendBuffer: Append a byte buffer to a file, creating it when missing.
//
// ctx: The request context.
// options: A request to write or append a byte buffer to a file.
//
// returns: The buffer was appended
func (c iOBase) AppendBuffer(ctx context.Context, options osbClient.IoWriteBufferOptions) (*http.Response, error) {
	body := osb.NewIoWriteBufferRequest(options.Buffer, options.Path)
	_, resp, err := c.api().AppendBuffer(ctx).IoWriteBufferRequest(*body).Execute()
	return resp, err
}

// AppendBufferSync: Append a byte buffer to a file, creating it when missing. Synchronous variant of `IO.appendBuffer`.
//
// ctx: The request context.
// options: A request to write or append a byte buffer to a file.
//
// returns: The buffer was appended
func (c iOBase) AppendBufferSync(ctx context.Context, options osbClient.IoWriteBufferOptions) (*http.Response, error) {
	body := osb.NewIoWriteBufferRequest(options.Buffer, options.Path)
	_, resp, err := c.api().AppendBufferSync(ctx).IoWriteBufferRequest(*body).Execute()
	return resp, err
}

// AppendString: Append UTF-8 text to a file, creating it when missing.
//
// ctx: The request context.
// options: A request to write UTF-8 text to a file.
//
// returns: The text was appended
func (c iOBase) AppendString(ctx context.Context, options osbClient.IoWriteTextOptions) (*http.Response, error) {
	body := osb.NewIoWriteTextRequest(options.Content, options.Path)
	_, resp, err := c.api().AppendString(ctx).IoWriteTextRequest(*body).Execute()
	return resp, err
}

// AppendStringSync: Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.
//
// ctx: The request context.
// options: A request to write UTF-8 text to a file.
//
// returns: The text was appended
func (c iOBase) AppendStringSync(ctx context.Context, options osbClient.IoWriteTextOptions) (*http.Response, error) {
	body := osb.NewIoWriteTextRequest(options.Content, options.Path)
	_, resp, err := c.api().AppendStringSync(ctx).IoWriteTextRequest(*body).Execute()
	return resp, err
}

// AppendSync: Append bytes to a file, creating it when missing. Synchronous variant of `IO.append`.
//
// ctx: The request context.
// options: A request to write raw bytes to a file.
//
// returns: The bytes were appended
func (c iOBase) AppendSync(ctx context.Context, options osbClient.IoWriteOptions) (*http.Response, error) {
	body := osb.NewIoWriteRequest(options.Content, options.Path)
	_, resp, err := c.api().AppendSync(ctx).IoWriteRequest(*body).Execute()
	return resp, err
}

// CancelStream: Close and discard any open stream session without persisting a write stream's bytes.
//
// ctx: The request context.
// options: A request naming an open stream session.
//
// returns: The stream session was discarded
func (c iOBase) CancelStream(ctx context.Context, options osbClient.IoStreamIdOptions) (*http.Response, error) {
	body := osb.NewIoStreamIdRequest(options.Id)
	_, resp, err := c.api().CancelStream(ctx).IoStreamIdRequest(*body).Execute()
	return resp, err
}

// CancelStreamSync: Close and discard any open stream session without persisting a write stream's bytes. Synchronous variant of `IO.cancelStream`.
//
// ctx: The request context.
// options: A request naming an open stream session.
//
// returns: The stream session was discarded
func (c iOBase) CancelStreamSync(ctx context.Context, options osbClient.IoStreamIdOptions) (*http.Response, error) {
	body := osb.NewIoStreamIdRequest(options.Id)
	_, resp, err := c.api().CancelStreamSync(ctx).IoStreamIdRequest(*body).Execute()
	return resp, err
}

// CloseReadStream: Close and release an open read stream session.
//
// ctx: The request context.
// options: A request naming an open stream session.
//
// returns: The read stream was closed
func (c iOBase) CloseReadStream(ctx context.Context, options osbClient.IoStreamIdOptions) (*http.Response, error) {
	body := osb.NewIoStreamIdRequest(options.Id)
	_, resp, err := c.api().CloseReadStream(ctx).IoStreamIdRequest(*body).Execute()
	return resp, err
}

// CloseReadStreamSync: Close and release an open read stream session. Synchronous variant of `IO.closeReadStream`.
//
// ctx: The request context.
// options: A request naming an open stream session.
//
// returns: The read stream was closed
func (c iOBase) CloseReadStreamSync(ctx context.Context, options osbClient.IoStreamIdOptions) (*http.Response, error) {
	body := osb.NewIoStreamIdRequest(options.Id)
	_, resp, err := c.api().CloseReadStreamSync(ctx).IoStreamIdRequest(*body).Execute()
	return resp, err
}

// CloseWriteStream: Close an open write stream, persisting its bytes and returning the write result.
//
// ctx: The request context.
// options: A request naming an open stream session.
//
// returns: The written bytes, resolved file path and persisted flag
func (c iOBase) CloseWriteStream(ctx context.Context, options osbClient.IoStreamIdOptions) (*osb.IoWriteResult, *http.Response, error) {
	body := osb.NewIoStreamIdRequest(options.Id)
	return c.api().CloseWriteStream(ctx).IoStreamIdRequest(*body).Execute()
}

// CloseWriteStreamSync: Close an open write stream, persisting its bytes and returning the write result. Synchronous variant of `IO.closeWriteStream`.
//
// ctx: The request context.
// options: A request naming an open stream session.
//
// returns: The written bytes, resolved file path and persisted flag
func (c iOBase) CloseWriteStreamSync(ctx context.Context, options osbClient.IoStreamIdOptions) (*osb.IoWriteResult, *http.Response, error) {
	body := osb.NewIoStreamIdRequest(options.Id)
	return c.api().CloseWriteStreamSync(ctx).IoStreamIdRequest(*body).Execute()
}

// Copy: Copy a file from one path to another.
//
// ctx: The request context.
// options: A request to copy or rename a path.
//
// returns: The file was copied
func (c iOBase) Copy(ctx context.Context, options osbClient.IoTransferOptions) (*http.Response, error) {
	body := osb.NewIoTransferRequest(options.From, options.To)
	_, resp, err := c.api().Copy(ctx).IoTransferRequest(*body).Execute()
	return resp, err
}

// CopySync: Copy a file from one path to another. Synchronous variant of `IO.copy`.
//
// ctx: The request context.
// options: A request to copy or rename a path.
//
// returns: The file was copied
func (c iOBase) CopySync(ctx context.Context, options osbClient.IoTransferOptions) (*http.Response, error) {
	body := osb.NewIoTransferRequest(options.From, options.To)
	_, resp, err := c.api().CopySync(ctx).IoTransferRequest(*body).Execute()
	return resp, err
}

// CreateDirAll: Create a directory and any missing parents.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The directory was created
func (c iOBase) CreateDirAll(ctx context.Context, options osbClient.PathOptions) (*http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	_, resp, err := c.api().CreateDirAll(ctx).PathRequest(*body).Execute()
	return resp, err
}

// CreateDirAllSync: Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The directory was created
func (c iOBase) CreateDirAllSync(ctx context.Context, options osbClient.PathOptions) (*http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	_, resp, err := c.api().CreateDirAllSync(ctx).PathRequest(*body).Execute()
	return resp, err
}

// CreateTempDir: Create and return a unique temporary directory inside the temporary directory.
//
// ctx: The request context.
// options: A request to create a unique temporary directory.
//
// returns: The created temporary directory path
func (c iOBase) CreateTempDir(ctx context.Context, options osbClient.IoCreateTempDirOptions) (string, *http.Response, error) {
	body := osb.NewIoCreateTempDirRequest()
	if options.Prefix != nil {
		body.SetPrefix(*options.Prefix)
	}
	value, resp, err := c.api().CreateTempDir(ctx).IoCreateTempDirRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// CreateTempDirSync: Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.
//
// ctx: The request context.
// options: A request to create a unique temporary directory.
//
// returns: The created temporary directory path
func (c iOBase) CreateTempDirSync(ctx context.Context, options osbClient.IoCreateTempDirOptions) (string, *http.Response, error) {
	body := osb.NewIoCreateTempDirRequest()
	if options.Prefix != nil {
		body.SetPrefix(*options.Prefix)
	}
	value, resp, err := c.api().CreateTempDirSync(ctx).IoCreateTempDirRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// Environment: Detect the host environment the filesystem bridge is running in.
//
// ctx: The request context.
//
// returns: The detected host environment name
func (c iOBase) Environment(ctx context.Context) (string, *http.Response, error) {
	value, resp, err := c.api().Environment(ctx).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// EnvironmentSync: Detect the host environment the filesystem bridge is running in. Synchronous variant of `IO.environment`.
//
// ctx: The request context.
//
// returns: The detected host environment name
func (c iOBase) EnvironmentSync(ctx context.Context) (string, *http.Response, error) {
	value, resp, err := c.api().EnvironmentSync(ctx).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// Exists: Whether a path exists.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: Whether the path exists
func (c iOBase) Exists(ctx context.Context, options osbClient.PathOptions) (bool, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().Exists(ctx).PathRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// ExistsSync: Whether a path exists. Synchronous variant of `IO.exists`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: Whether the path exists
func (c iOBase) ExistsSync(ctx context.Context, options osbClient.PathOptions) (bool, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().ExistsSync(ctx).PathRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// ExportOsb: Re-export .osb storyboard text using the requested writer settings.
//
// ctx: The request context.
// options: A direct `.osb` export request from raw text.
//
// returns: The exported `.osb` text
func (c iOBase) ExportOsb(ctx context.Context, options osbClient.ExportOsbOptions) (string, *http.Response, error) {
	body := osb.NewExportOsbRequest(options.Text)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	value, resp, err := c.api().ExportOsb(ctx).ExportOsbRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// ExportOsu: Serialize a beatmap model back to .osu text.
//
// ctx: The request context.
// options: A request to export a beatmap as `.osu` text.
//
// returns: The serialized .osu text
func (c iOBase) ExportOsu(ctx context.Context, options osbClient.ExportOsuOptions) (*osb.ExportOsuResult, *http.Response, error) {
	body := osb.NewExportOsuRequest(options.Beatmap)
	return c.api().ExportOsu(ctx).ExportOsuRequest(*body).Execute()
}

// ExportOsz: Pack the listed files into an .osz archive and return its manifest.
//
// ctx: The request context.
// options: An `.osz` export request.
//
// returns: The written archive manifest
func (c iOBase) ExportOsz(ctx context.Context, options osbClient.OszExportOptions) (*osb.OszManifest, *http.Response, error) {
	body := osb.NewOszExportRequest(options.Files, options.Output)
	return c.api().ExportOsz(ctx).OszExportRequest(*body).Execute()
}

// ExportStoryboard: Export a storyboard model to .osb text using the requested writer settings.
//
// ctx: The request context.
// options: A direct `.osb` export request from a storyboard model.
//
// returns: The exported `.osb` text
func (c iOBase) ExportStoryboard(ctx context.Context, options osbClient.ExportStoryboardOptions) (string, *http.Response, error) {
	body := osb.NewExportStoryboardRequest(options.Storyboard)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	value, resp, err := c.api().ExportStoryboard(ctx).ExportStoryboardRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// FileSize: Return the size of a file in bytes.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file size in bytes
func (c iOBase) FileSize(ctx context.Context, options osbClient.PathOptions) (float64, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().FileSize(ctx).PathRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// FileSizeSync: Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file size in bytes
func (c iOBase) FileSizeSync(ctx context.Context, options osbClient.PathOptions) (float64, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().FileSizeSync(ctx).PathRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ImportOsb: Read a .osb storyboard file and parse it into the typed storyboard model.
//
// ctx: The request context.
// options: A request importing an `.osb` file from disk.
//
// returns: The parsed storyboard
func (c iOBase) ImportOsb(ctx context.Context, options osbClient.ImportOsbOptions) (*osb.Storyboard, *http.Response, error) {
	body := osb.NewImportOsbRequest(options.Path)
	if options.DetectLoops != nil {
		body.SetDetectLoops(*options.DetectLoops)
	}
	return c.api().ImportOsb(ctx).ImportOsbRequest(*body).Execute()
}

// ImportOsu: Read a .osu beatmap file and parse it into the typed beatmap model.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The parsed beatmap
func (c iOBase) ImportOsu(ctx context.Context, options osbClient.PathOptions) (*osb.Beatmap, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().ImportOsu(ctx).PathRequest(*body).Execute()
}

// ImportOsz: Extract an .osz archive into a directory and return its manifest.
//
// ctx: The request context.
// options: An `.osz` import request.
//
// returns: The extracted archive manifest
func (c iOBase) ImportOsz(ctx context.Context, options osbClient.OszImportOptions) (*osb.OszManifest, *http.Response, error) {
	body := osb.NewOszImportRequest(options.OutputDir, options.Path)
	return c.api().ImportOsz(ctx).OszImportRequest(*body).Execute()
}

// InjectOsuEvents: Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
//
// ctx: The request context.
// options: `IO.injectOsuEvents`: write a storyboard's events into a `.osu` file.
//
// returns: The `.osu` text with the storyboard events
func (c iOBase) InjectOsuEvents(ctx context.Context, options osbClient.InjectOsuEventsOptions) (string, *http.Response, error) {
	body := osb.NewInjectOsuEventsRequest(options.Osu, options.Storyboard)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	if options.Layers != nil {
		body.SetLayers(options.Layers)
	}
	value, resp, err := c.api().InjectOsuEvents(ctx).InjectOsuEventsRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// InstallGlobalHost: Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.
//
// ctx: The request context.
//
// returns: The detected host environment name
func (c iOBase) InstallGlobalHost(ctx context.Context) (string, *http.Response, error) {
	value, resp, err := c.api().InstallGlobalHost(ctx).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// InstallGlobalHostSync: Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment. Synchronous variant of `IO.installGlobalHost`.
//
// ctx: The request context.
//
// returns: The detected host environment name
func (c iOBase) InstallGlobalHostSync(ctx context.Context) (string, *http.Response, error) {
	value, resp, err := c.api().InstallGlobalHostSync(ctx).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// IsDir: Whether a path is a directory.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: Whether the path is a directory
func (c iOBase) IsDir(ctx context.Context, options osbClient.PathOptions) (bool, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().IsDir(ctx).PathRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// IsDirSync: Whether a path is a directory. Synchronous variant of `IO.isDir`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: Whether the path is a directory
func (c iOBase) IsDirSync(ctx context.Context, options osbClient.PathOptions) (bool, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().IsDirSync(ctx).PathRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// IsFile: Whether a path is a regular file.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: Whether the path is a file
func (c iOBase) IsFile(ctx context.Context, options osbClient.PathOptions) (bool, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().IsFile(ctx).PathRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// IsFileSync: Whether a path is a regular file. Synchronous variant of `IO.isFile`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: Whether the path is a file
func (c iOBase) IsFileSync(ctx context.Context, options osbClient.PathOptions) (bool, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().IsFileSync(ctx).PathRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// List: List a directory's entry names, sorted.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The sorted directory entry names
func (c iOBase) List(ctx context.Context, options osbClient.PathOptions) (*osb.IoListResult, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().List(ctx).PathRequest(*body).Execute()
}

// ListEntries: List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
//
// ctx: The request context.
// options: A request to list a directory's entries with their stats.
//
// returns: The directory entries with their stats
func (c iOBase) ListEntries(ctx context.Context, options osbClient.IoListEntriesOptions) (*osb.IoListEntriesResult, *http.Response, error) {
	body := osb.NewIoListEntriesRequest(options.Path)
	if options.Recursive != nil {
		body.SetRecursive(*options.Recursive)
	}
	return c.api().ListEntries(ctx).IoListEntriesRequest(*body).Execute()
}

// ListEntriesSync: List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.
//
// ctx: The request context.
// options: A request to list a directory's entries with their stats.
//
// returns: The directory entries with their stats
func (c iOBase) ListEntriesSync(ctx context.Context, options osbClient.IoListEntriesOptions) (*osb.IoListEntriesResult, *http.Response, error) {
	body := osb.NewIoListEntriesRequest(options.Path)
	if options.Recursive != nil {
		body.SetRecursive(*options.Recursive)
	}
	return c.api().ListEntriesSync(ctx).IoListEntriesRequest(*body).Execute()
}

// ListSync: List a directory's entry names, sorted. Synchronous variant of `IO.list`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The sorted directory entry names
func (c iOBase) ListSync(ctx context.Context, options osbClient.PathOptions) (*osb.IoListResult, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().ListSync(ctx).PathRequest(*body).Execute()
}

// ModifiedTime: Return when a file or directory was last modified, in milliseconds since the Unix epoch.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The modification time in milliseconds since the Unix epoch
func (c iOBase) ModifiedTime(ctx context.Context, options osbClient.PathOptions) (float64, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().ModifiedTime(ctx).PathRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ModifiedTimeSync: Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The modification time in milliseconds since the Unix epoch
func (c iOBase) ModifiedTimeSync(ctx context.Context, options osbClient.PathOptions) (float64, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().ModifiedTimeSync(ctx).PathRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// OpenReadStream: Open a chunked read stream over a file and return its session handle.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The opened stream session handle
func (c iOBase) OpenReadStream(ctx context.Context, options osbClient.PathOptions) (*osb.IoStreamHandle, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().OpenReadStream(ctx).PathRequest(*body).Execute()
}

// OpenReadStreamSync: Open a chunked read stream over a file and return its session handle. Synchronous variant of `IO.openReadStream`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The opened stream session handle
func (c iOBase) OpenReadStreamSync(ctx context.Context, options osbClient.PathOptions) (*osb.IoStreamHandle, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().OpenReadStreamSync(ctx).PathRequest(*body).Execute()
}

// OpenWriteStream: Open a chunked write stream targeting a file and return its session handle.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The opened stream session handle
func (c iOBase) OpenWriteStream(ctx context.Context, options osbClient.PathOptions) (*osb.IoStreamHandle, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().OpenWriteStream(ctx).PathRequest(*body).Execute()
}

// OpenWriteStreamSync: Open a chunked write stream targeting a file and return its session handle. Synchronous variant of `IO.openWriteStream`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The opened stream session handle
func (c iOBase) OpenWriteStreamSync(ctx context.Context, options osbClient.PathOptions) (*osb.IoStreamHandle, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().OpenWriteStreamSync(ctx).PathRequest(*body).Execute()
}

// PickFile: Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
//
// ctx: The request context.
// options: A request for a native file, folder or save picker dialog.
//
// returns: The chosen file paths (at most one)
func (c iOBase) PickFile(ctx context.Context, options osbClient.IoPickerOptions) (*osb.IoPickResult, *http.Response, error) {
	body := osb.NewIoPickerRequest()
	if options.Filters != nil {
		body.SetFilters(options.Filters)
	}
	if options.InitialDirectory != nil {
		body.SetInitialDirectory(*options.InitialDirectory)
	}
	if options.SuggestedName != nil {
		body.SetSuggestedName(*options.SuggestedName)
	}
	if options.Title != nil {
		body.SetTitle(*options.Title)
	}
	return c.api().PickFile(ctx).IoPickerRequest(*body).Execute()
}

// PickFileSync: Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.
//
// ctx: The request context.
// options: A request for a native file, folder or save picker dialog.
//
// returns: The chosen file paths (at most one)
func (c iOBase) PickFileSync(ctx context.Context, options osbClient.IoPickerOptions) (*osb.IoPickResult, *http.Response, error) {
	body := osb.NewIoPickerRequest()
	if options.Filters != nil {
		body.SetFilters(options.Filters)
	}
	if options.InitialDirectory != nil {
		body.SetInitialDirectory(*options.InitialDirectory)
	}
	if options.SuggestedName != nil {
		body.SetSuggestedName(*options.SuggestedName)
	}
	if options.Title != nil {
		body.SetTitle(*options.Title)
	}
	return c.api().PickFileSync(ctx).IoPickerRequest(*body).Execute()
}

// PickFiles: Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
//
// ctx: The request context.
// options: A request for a native file, folder or save picker dialog.
//
// returns: The chosen file paths
func (c iOBase) PickFiles(ctx context.Context, options osbClient.IoPickerOptions) (*osb.IoPickResult, *http.Response, error) {
	body := osb.NewIoPickerRequest()
	if options.Filters != nil {
		body.SetFilters(options.Filters)
	}
	if options.InitialDirectory != nil {
		body.SetInitialDirectory(*options.InitialDirectory)
	}
	if options.SuggestedName != nil {
		body.SetSuggestedName(*options.SuggestedName)
	}
	if options.Title != nil {
		body.SetTitle(*options.Title)
	}
	return c.api().PickFiles(ctx).IoPickerRequest(*body).Execute()
}

// PickFilesSync: Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.
//
// ctx: The request context.
// options: A request for a native file, folder or save picker dialog.
//
// returns: The chosen file paths
func (c iOBase) PickFilesSync(ctx context.Context, options osbClient.IoPickerOptions) (*osb.IoPickResult, *http.Response, error) {
	body := osb.NewIoPickerRequest()
	if options.Filters != nil {
		body.SetFilters(options.Filters)
	}
	if options.InitialDirectory != nil {
		body.SetInitialDirectory(*options.InitialDirectory)
	}
	if options.SuggestedName != nil {
		body.SetSuggestedName(*options.SuggestedName)
	}
	if options.Title != nil {
		body.SetTitle(*options.Title)
	}
	return c.api().PickFilesSync(ctx).IoPickerRequest(*body).Execute()
}

// PickFolder: Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
//
// ctx: The request context.
// options: A request for a native file, folder or save picker dialog.
//
// returns: The chosen folder paths (at most one)
func (c iOBase) PickFolder(ctx context.Context, options osbClient.IoPickerOptions) (*osb.IoPickResult, *http.Response, error) {
	body := osb.NewIoPickerRequest()
	if options.Filters != nil {
		body.SetFilters(options.Filters)
	}
	if options.InitialDirectory != nil {
		body.SetInitialDirectory(*options.InitialDirectory)
	}
	if options.SuggestedName != nil {
		body.SetSuggestedName(*options.SuggestedName)
	}
	if options.Title != nil {
		body.SetTitle(*options.Title)
	}
	return c.api().PickFolder(ctx).IoPickerRequest(*body).Execute()
}

// PickFolderSync: Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.
//
// ctx: The request context.
// options: A request for a native file, folder or save picker dialog.
//
// returns: The chosen folder paths (at most one)
func (c iOBase) PickFolderSync(ctx context.Context, options osbClient.IoPickerOptions) (*osb.IoPickResult, *http.Response, error) {
	body := osb.NewIoPickerRequest()
	if options.Filters != nil {
		body.SetFilters(options.Filters)
	}
	if options.InitialDirectory != nil {
		body.SetInitialDirectory(*options.InitialDirectory)
	}
	if options.SuggestedName != nil {
		body.SetSuggestedName(*options.SuggestedName)
	}
	if options.Title != nil {
		body.SetTitle(*options.Title)
	}
	return c.api().PickFolderSync(ctx).IoPickerRequest(*body).Execute()
}

// PickFolders: Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
//
// ctx: The request context.
// options: A request for a native file, folder or save picker dialog.
//
// returns: The chosen folder paths
func (c iOBase) PickFolders(ctx context.Context, options osbClient.IoPickerOptions) (*osb.IoPickResult, *http.Response, error) {
	body := osb.NewIoPickerRequest()
	if options.Filters != nil {
		body.SetFilters(options.Filters)
	}
	if options.InitialDirectory != nil {
		body.SetInitialDirectory(*options.InitialDirectory)
	}
	if options.SuggestedName != nil {
		body.SetSuggestedName(*options.SuggestedName)
	}
	if options.Title != nil {
		body.SetTitle(*options.Title)
	}
	return c.api().PickFolders(ctx).IoPickerRequest(*body).Execute()
}

// PickFoldersSync: Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.
//
// ctx: The request context.
// options: A request for a native file, folder or save picker dialog.
//
// returns: The chosen folder paths
func (c iOBase) PickFoldersSync(ctx context.Context, options osbClient.IoPickerOptions) (*osb.IoPickResult, *http.Response, error) {
	body := osb.NewIoPickerRequest()
	if options.Filters != nil {
		body.SetFilters(options.Filters)
	}
	if options.InitialDirectory != nil {
		body.SetInitialDirectory(*options.InitialDirectory)
	}
	if options.SuggestedName != nil {
		body.SetSuggestedName(*options.SuggestedName)
	}
	if options.Title != nil {
		body.SetTitle(*options.Title)
	}
	return c.api().PickFoldersSync(ctx).IoPickerRequest(*body).Execute()
}

// Read: Read a file into a byte array.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file's bytes
func (c iOBase) Read(ctx context.Context, options osbClient.PathOptions) (*osb.IoReadResult, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().Read(ctx).PathRequest(*body).Execute()
}

// ReadBlob: Read a file as a binary payload with a media type inferred from its extension.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file's bytes and media type
func (c iOBase) ReadBlob(ctx context.Context, options osbClient.PathOptions) (*osb.IoBlob, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().ReadBlob(ctx).PathRequest(*body).Execute()
}

// ReadBlobSync: Read a file as a binary payload with a media type inferred from its extension. Synchronous variant of `IO.readBlob`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file's bytes and media type
func (c iOBase) ReadBlobSync(ctx context.Context, options osbClient.PathOptions) (*osb.IoBlob, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().ReadBlobSync(ctx).PathRequest(*body).Execute()
}

// ReadBuffer: Read a file into an owned byte buffer.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file's bytes as a buffer
func (c iOBase) ReadBuffer(ctx context.Context, options osbClient.PathOptions) (*osb.IoBuffer, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().ReadBuffer(ctx).PathRequest(*body).Execute()
}

// ReadBufferSync: Read a file into an owned byte buffer. Synchronous variant of `IO.readBuffer`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file's bytes as a buffer
func (c iOBase) ReadBufferSync(ctx context.Context, options osbClient.PathOptions) (*osb.IoBuffer, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().ReadBufferSync(ctx).PathRequest(*body).Execute()
}

// ReadStreamChunk: Read the next chunk from an open read stream.
//
// ctx: The request context.
// options: A request to read the next chunk of an open read stream.
//
// returns: The next chunk and whether the stream ended
func (c iOBase) ReadStreamChunk(ctx context.Context, options osbClient.IoReadStreamChunkOptions) (*osb.IoStreamChunk, *http.Response, error) {
	body := osb.NewIoReadStreamChunkRequest(options.Id)
	if options.MaxBytes != nil {
		body.SetMaxBytes(*options.MaxBytes)
	}
	return c.api().ReadStreamChunk(ctx).IoReadStreamChunkRequest(*body).Execute()
}

// ReadStreamChunkSync: Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.
//
// ctx: The request context.
// options: A request to read the next chunk of an open read stream.
//
// returns: The next chunk and whether the stream ended
func (c iOBase) ReadStreamChunkSync(ctx context.Context, options osbClient.IoReadStreamChunkOptions) (*osb.IoStreamChunk, *http.Response, error) {
	body := osb.NewIoReadStreamChunkRequest(options.Id)
	if options.MaxBytes != nil {
		body.SetMaxBytes(*options.MaxBytes)
	}
	return c.api().ReadStreamChunkSync(ctx).IoReadStreamChunkRequest(*body).Execute()
}

// ReadString: Read a file into a UTF-8 string.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file's UTF-8 text
func (c iOBase) ReadString(ctx context.Context, options osbClient.PathOptions) (string, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().ReadString(ctx).PathRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// ReadStringSync: Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file's UTF-8 text
func (c iOBase) ReadStringSync(ctx context.Context, options osbClient.PathOptions) (string, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	value, resp, err := c.api().ReadStringSync(ctx).PathRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// ReadSync: Read a file into a byte array. Synchronous variant of `IO.read`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file's bytes
func (c iOBase) ReadSync(ctx context.Context, options osbClient.PathOptions) (*osb.IoReadResult, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().ReadSync(ctx).PathRequest(*body).Execute()
}

// RemoveDir: Remove an empty directory.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The directory was removed
func (c iOBase) RemoveDir(ctx context.Context, options osbClient.PathOptions) (*http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	_, resp, err := c.api().RemoveDir(ctx).PathRequest(*body).Execute()
	return resp, err
}

// RemoveDirAll: Remove a directory and everything inside it.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The directory was removed
func (c iOBase) RemoveDirAll(ctx context.Context, options osbClient.PathOptions) (*http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	_, resp, err := c.api().RemoveDirAll(ctx).PathRequest(*body).Execute()
	return resp, err
}

// RemoveDirAllSync: Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The directory was removed
func (c iOBase) RemoveDirAllSync(ctx context.Context, options osbClient.PathOptions) (*http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	_, resp, err := c.api().RemoveDirAllSync(ctx).PathRequest(*body).Execute()
	return resp, err
}

// RemoveDirSync: Remove an empty directory. Synchronous variant of `IO.removeDir`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The directory was removed
func (c iOBase) RemoveDirSync(ctx context.Context, options osbClient.PathOptions) (*http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	_, resp, err := c.api().RemoveDirSync(ctx).PathRequest(*body).Execute()
	return resp, err
}

// RemoveFile: Remove a file.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file was removed
func (c iOBase) RemoveFile(ctx context.Context, options osbClient.PathOptions) (*http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	_, resp, err := c.api().RemoveFile(ctx).PathRequest(*body).Execute()
	return resp, err
}

// RemoveFileSync: Remove a file. Synchronous variant of `IO.removeFile`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file was removed
func (c iOBase) RemoveFileSync(ctx context.Context, options osbClient.PathOptions) (*http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	_, resp, err := c.api().RemoveFileSync(ctx).PathRequest(*body).Execute()
	return resp, err
}

// Rename: Rename or move a file from one path to another.
//
// ctx: The request context.
// options: A request to copy or rename a path.
//
// returns: The file was renamed
func (c iOBase) Rename(ctx context.Context, options osbClient.IoTransferOptions) (*http.Response, error) {
	body := osb.NewIoTransferRequest(options.From, options.To)
	_, resp, err := c.api().Rename(ctx).IoTransferRequest(*body).Execute()
	return resp, err
}

// RenameSync: Rename or move a file from one path to another. Synchronous variant of `IO.rename`.
//
// ctx: The request context.
// options: A request to copy or rename a path.
//
// returns: The file was renamed
func (c iOBase) RenameSync(ctx context.Context, options osbClient.IoTransferOptions) (*http.Response, error) {
	body := osb.NewIoTransferRequest(options.From, options.To)
	_, resp, err := c.api().RenameSync(ctx).IoTransferRequest(*body).Execute()
	return resp, err
}

// SaveFile: Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.
//
// ctx: The request context.
// options: A request for a native file, folder or save picker dialog.
//
// returns: The chosen save file path (at most one)
func (c iOBase) SaveFile(ctx context.Context, options osbClient.IoPickerOptions) (*osb.IoPickResult, *http.Response, error) {
	body := osb.NewIoPickerRequest()
	if options.Filters != nil {
		body.SetFilters(options.Filters)
	}
	if options.InitialDirectory != nil {
		body.SetInitialDirectory(*options.InitialDirectory)
	}
	if options.SuggestedName != nil {
		body.SetSuggestedName(*options.SuggestedName)
	}
	if options.Title != nil {
		body.SetTitle(*options.Title)
	}
	return c.api().SaveFile(ctx).IoPickerRequest(*body).Execute()
}

// SaveFileSync: Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.
//
// ctx: The request context.
// options: A request for a native file, folder or save picker dialog.
//
// returns: The chosen save file path (at most one)
func (c iOBase) SaveFileSync(ctx context.Context, options osbClient.IoPickerOptions) (*osb.IoPickResult, *http.Response, error) {
	body := osb.NewIoPickerRequest()
	if options.Filters != nil {
		body.SetFilters(options.Filters)
	}
	if options.InitialDirectory != nil {
		body.SetInitialDirectory(*options.InitialDirectory)
	}
	if options.SuggestedName != nil {
		body.SetSuggestedName(*options.SuggestedName)
	}
	if options.Title != nil {
		body.SetTitle(*options.Title)
	}
	return c.api().SaveFileSync(ctx).IoPickerRequest(*body).Execute()
}

// SetModifiedTime: Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
//
// ctx: The request context.
// options: A request to set when a file was last modified.
//
// returns: The modification time was set
func (c iOBase) SetModifiedTime(ctx context.Context, options osbClient.IoSetModifiedOptions) (*http.Response, error) {
	body := osb.NewIoSetModifiedRequest(options.Path)
	if options.ModifiedMs != nil {
		body.SetModifiedMs(*options.ModifiedMs)
	}
	_, resp, err := c.api().SetModifiedTime(ctx).IoSetModifiedRequest(*body).Execute()
	return resp, err
}

// SetModifiedTimeSync: Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.
//
// ctx: The request context.
// options: A request to set when a file was last modified.
//
// returns: The modification time was set
func (c iOBase) SetModifiedTimeSync(ctx context.Context, options osbClient.IoSetModifiedOptions) (*http.Response, error) {
	body := osb.NewIoSetModifiedRequest(options.Path)
	if options.ModifiedMs != nil {
		body.SetModifiedMs(*options.ModifiedMs)
	}
	_, resp, err := c.api().SetModifiedTimeSync(ctx).IoSetModifiedRequest(*body).Execute()
	return resp, err
}

// Stat: Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The path stat
func (c iOBase) Stat(ctx context.Context, options osbClient.PathOptions) (*osb.IoStat, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().Stat(ctx).PathRequest(*body).Execute()
}

// StatSync: Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The path stat
func (c iOBase) StatSync(ctx context.Context, options osbClient.PathOptions) (*osb.IoStat, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().StatSync(ctx).PathRequest(*body).Execute()
}

// TempDir: Return the temporary directory used by the active filesystem context.
//
// ctx: The request context.
//
// returns: The temporary directory path
func (c iOBase) TempDir(ctx context.Context) (string, *http.Response, error) {
	value, resp, err := c.api().TempDir(ctx).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// TempDirSync: Return the temporary directory used by the active filesystem context. Synchronous variant of `IO.tempDir`.
//
// ctx: The request context.
//
// returns: The temporary directory path
func (c iOBase) TempDirSync(ctx context.Context) (string, *http.Response, error) {
	value, resp, err := c.api().TempDirSync(ctx).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// TempPath: Return a unique path inside the temporary directory (not created).
//
// ctx: The request context.
// options: A request for a unique path inside the temporary directory.
//
// returns: The unique temporary path
func (c iOBase) TempPath(ctx context.Context, options osbClient.IoTempPathOptions) (string, *http.Response, error) {
	body := osb.NewIoTempPathRequest()
	if options.Prefix != nil {
		body.SetPrefix(*options.Prefix)
	}
	value, resp, err := c.api().TempPath(ctx).IoTempPathRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// TempPathSync: Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.
//
// ctx: The request context.
// options: A request for a unique path inside the temporary directory.
//
// returns: The unique temporary path
func (c iOBase) TempPathSync(ctx context.Context, options osbClient.IoTempPathOptions) (string, *http.Response, error) {
	body := osb.NewIoTempPathRequest()
	if options.Prefix != nil {
		body.SetPrefix(*options.Prefix)
	}
	value, resp, err := c.api().TempPathSync(ctx).IoTempPathRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// Touch: Create a file when it is missing, then set its modification time to now.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file was touched
func (c iOBase) Touch(ctx context.Context, options osbClient.PathOptions) (*http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	_, resp, err := c.api().Touch(ctx).PathRequest(*body).Execute()
	return resp, err
}

// TouchSync: Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file was touched
func (c iOBase) TouchSync(ctx context.Context, options osbClient.PathOptions) (*http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	_, resp, err := c.api().TouchSync(ctx).PathRequest(*body).Execute()
	return resp, err
}

// Write: Write bytes to a file and return whether the content was written, the written content and resolved path.
//
// ctx: The request context.
// options: A request to write raw bytes to a file.
//
// returns: The written bytes, resolved file path and persisted flag
func (c iOBase) Write(ctx context.Context, options osbClient.IoWriteOptions) (*osb.IoWriteResult, *http.Response, error) {
	body := osb.NewIoWriteRequest(options.Content, options.Path)
	return c.api().Write(ctx).IoWriteRequest(*body).Execute()
}

// WriteBlob: Write a binary payload to a file and return the written bytes' write result.
//
// ctx: The request context.
// options: A request to write or append a blob to a file.
//
// returns: The written bytes, resolved file path and persisted flag
func (c iOBase) WriteBlob(ctx context.Context, options osbClient.IoWriteBlobOptions) (*osb.IoWriteResult, *http.Response, error) {
	body := osb.NewIoWriteBlobRequest(options.Blob, options.Path)
	return c.api().WriteBlob(ctx).IoWriteBlobRequest(*body).Execute()
}

// WriteBlobSync: Write a binary payload to a file and return the written bytes' write result. Synchronous variant of `IO.writeBlob`.
//
// ctx: The request context.
// options: A request to write or append a blob to a file.
//
// returns: The written bytes, resolved file path and persisted flag
func (c iOBase) WriteBlobSync(ctx context.Context, options osbClient.IoWriteBlobOptions) (*osb.IoWriteResult, *http.Response, error) {
	body := osb.NewIoWriteBlobRequest(options.Blob, options.Path)
	return c.api().WriteBlobSync(ctx).IoWriteBlobRequest(*body).Execute()
}

// WriteBuffer: Write a byte buffer to a file and return the written buffer's write result.
//
// ctx: The request context.
// options: A request to write or append a byte buffer to a file.
//
// returns: The written bytes, resolved file path and persisted flag
func (c iOBase) WriteBuffer(ctx context.Context, options osbClient.IoWriteBufferOptions) (*osb.IoWriteResult, *http.Response, error) {
	body := osb.NewIoWriteBufferRequest(options.Buffer, options.Path)
	return c.api().WriteBuffer(ctx).IoWriteBufferRequest(*body).Execute()
}

// WriteBufferSync: Write a byte buffer to a file and return the written buffer's write result. Synchronous variant of `IO.writeBuffer`.
//
// ctx: The request context.
// options: A request to write or append a byte buffer to a file.
//
// returns: The written bytes, resolved file path and persisted flag
func (c iOBase) WriteBufferSync(ctx context.Context, options osbClient.IoWriteBufferOptions) (*osb.IoWriteResult, *http.Response, error) {
	body := osb.NewIoWriteBufferRequest(options.Buffer, options.Path)
	return c.api().WriteBufferSync(ctx).IoWriteBufferRequest(*body).Execute()
}

// WriteStreamChunk: Append a chunk of bytes to an open write stream.
//
// ctx: The request context.
// options: A request to append a chunk to an open write stream.
//
// returns: The chunk was appended
func (c iOBase) WriteStreamChunk(ctx context.Context, options osbClient.IoWriteStreamChunkOptions) (*http.Response, error) {
	body := osb.NewIoWriteStreamChunkRequest(options.Content, options.Id)
	_, resp, err := c.api().WriteStreamChunk(ctx).IoWriteStreamChunkRequest(*body).Execute()
	return resp, err
}

// WriteStreamChunkSync: Append a chunk of bytes to an open write stream. Synchronous variant of `IO.writeStreamChunk`.
//
// ctx: The request context.
// options: A request to append a chunk to an open write stream.
//
// returns: The chunk was appended
func (c iOBase) WriteStreamChunkSync(ctx context.Context, options osbClient.IoWriteStreamChunkOptions) (*http.Response, error) {
	body := osb.NewIoWriteStreamChunkRequest(options.Content, options.Id)
	_, resp, err := c.api().WriteStreamChunkSync(ctx).IoWriteStreamChunkRequest(*body).Execute()
	return resp, err
}

// WriteString: Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
//
// ctx: The request context.
// options: A request to write UTF-8 text to a file.
//
// returns: The written text, resolved file path and persisted flag
func (c iOBase) WriteString(ctx context.Context, options osbClient.IoWriteTextOptions) (*osb.IoWriteTextResult, *http.Response, error) {
	body := osb.NewIoWriteTextRequest(options.Content, options.Path)
	return c.api().WriteString(ctx).IoWriteTextRequest(*body).Execute()
}

// WriteStringSync: Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.
//
// ctx: The request context.
// options: A request to write UTF-8 text to a file.
//
// returns: The written text, resolved file path and persisted flag
func (c iOBase) WriteStringSync(ctx context.Context, options osbClient.IoWriteTextOptions) (*osb.IoWriteTextResult, *http.Response, error) {
	body := osb.NewIoWriteTextRequest(options.Content, options.Path)
	return c.api().WriteStringSync(ctx).IoWriteTextRequest(*body).Execute()
}

// WriteSync: Write bytes to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.write`.
//
// ctx: The request context.
// options: A request to write raw bytes to a file.
//
// returns: The written bytes, resolved file path and persisted flag
func (c iOBase) WriteSync(ctx context.Context, options osbClient.IoWriteOptions) (*osb.IoWriteResult, *http.Response, error) {
	body := osb.NewIoWriteRequest(options.Content, options.Path)
	return c.api().WriteSync(ctx).IoWriteRequest(*body).Execute()
}
