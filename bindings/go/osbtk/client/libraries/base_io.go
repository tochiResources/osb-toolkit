package libraries

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// iOBase is the stateless generated base client for IO.
type iOBase struct{}

// api returns the generated IO service bound to the shared stateless native bridge.
func (c iOBase) api() *osbtk.IOService {
	return osbtk.StatelessAPI().IOAPI
}

// Copy: Copy a file from one path to another.
//
// ctx: The request context.
// options: A request to copy or rename a path.
//
// returns: The file was copied
func (c iOBase) Copy(ctx context.Context, options osbClient.IoTransferOptions) (*http.Response, error) {
	body := osbtk.NewIoTransferRequest(options.From, options.To)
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
	body := osbtk.NewPathRequest(options.Path)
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
	body := osbtk.NewPathRequest(options.Path)
	value, resp, err := c.api().Exists(ctx).PathRequest(*body).Execute()
	if err != nil {
		return false, resp, err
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
	body := osbtk.NewPathRequest(options.Path)
	value, resp, err := c.api().FileSize(ctx).PathRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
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
	body := osbtk.NewPathRequest(options.Path)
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
	body := osbtk.NewPathRequest(options.Path)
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
func (c iOBase) List(ctx context.Context, options osbClient.PathOptions) (*osbtk.IoListResult, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api().List(ctx).PathRequest(*body).Execute()
}

// Read: Read a file into a byte array.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file's bytes
func (c iOBase) Read(ctx context.Context, options osbClient.PathOptions) (*osbtk.IoReadResult, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api().Read(ctx).PathRequest(*body).Execute()
}

// ReadString: Read a file into a UTF-8 string.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The file's UTF-8 text
func (c iOBase) ReadString(ctx context.Context, options osbClient.PathOptions) (string, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	value, resp, err := c.api().ReadString(ctx).PathRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// RemoveDirAll: Remove a directory and everything inside it.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The directory was removed
func (c iOBase) RemoveDirAll(ctx context.Context, options osbClient.PathOptions) (*http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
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
	body := osbtk.NewPathRequest(options.Path)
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
	body := osbtk.NewIoTransferRequest(options.From, options.To)
	_, resp, err := c.api().Rename(ctx).IoTransferRequest(*body).Execute()
	return resp, err
}

// Write: Write bytes to a file and return whether the content was written, the written content and resolved path.
//
// ctx: The request context.
// options: A request to write raw bytes to a file.
//
// returns: The written bytes, resolved file path and persisted flag
func (c iOBase) Write(ctx context.Context, options osbClient.IoWriteOptions) (*osbtk.IoWriteResult, *http.Response, error) {
	body := osbtk.NewIoWriteRequest(options.Content, options.Path)
	return c.api().Write(ctx).IoWriteRequest(*body).Execute()
}

// WriteString: Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
//
// ctx: The request context.
// options: A request to write UTF-8 text to a file.
//
// returns: The written text, resolved file path and persisted flag
func (c iOBase) WriteString(ctx context.Context, options osbClient.IoWriteTextOptions) (*osbtk.IoWriteTextResult, *http.Response, error) {
	body := osbtk.NewIoWriteTextRequest(options.Content, options.Path)
	return c.api().WriteString(ctx).IoWriteTextRequest(*body).Execute()
}
