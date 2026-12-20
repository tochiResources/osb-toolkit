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

// ImportOsb: Read a .osb storyboard file and parse it into the typed storyboard model.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The parsed storyboard
func (c iOBase) ImportOsb(ctx context.Context, options osbClient.PathOptions) (*osb.Storyboard, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().ImportOsb(ctx).PathRequest(*body).Execute()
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
