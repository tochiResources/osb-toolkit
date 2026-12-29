package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// projectBase is the stateless generated base client for Project.
type projectBase struct{}

// api returns the generated Project service bound to the shared stateless native bridge.
func (c projectBase) api() *osb.ProjectService {
	return osb.StatelessAPI().ProjectAPI
}

// ClearData: Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.
//
// ctx: The request context.
// options: `Project.clearData`: a project folder and the tables whose rows stay.
//
// returns: What was removed
func (c projectBase) ClearData(ctx context.Context, options osbClient.ProjectClearDataOptions) (*osb.ProjectClearDataResult, *http.Response, error) {
	body := osb.NewProjectClearDataRequest(options.Root)
	if options.Keep != nil {
		body.SetKeep(options.Keep)
	}
	if options.ManifestFile != nil {
		body.SetManifestFile(*options.ManifestFile)
	}
	return c.api().ClearData(ctx).ProjectClearDataRequest(*body).Execute()
}

// List: List a project archive's entries without extracting them.
//
// ctx: The request context.
// options: An archive's bytes.
//
// returns: The entries
func (c projectBase) List(ctx context.Context, options osbClient.ProjectBytesOptions) (*osb.ProjectArchiveListing, *http.Response, error) {
	body := osb.NewProjectBytesRequest(options.Bytes)
	return c.api().List(ctx).ProjectBytesRequest(*body).Execute()
}

// Open: Open a project folder: its manifest, asset files and whether its database exists.
//
// ctx: The request context.
// options: A project folder.
//
// returns: The project
func (c projectBase) Open(ctx context.Context, options osbClient.ProjectFolderOptions) (*osb.ProjectInfo, *http.Response, error) {
	body := osb.NewProjectFolderRequest(options.Root)
	if options.ManifestFile != nil {
		body.SetManifestFile(*options.ManifestFile)
	}
	return c.api().Open(ctx).ProjectFolderRequest(*body).Execute()
}

// Pack: Pack files into a gzipped project archive.
//
// ctx: The request context.
// options: `Project.pack`: archive entries.
//
// returns: The archive
func (c projectBase) Pack(ctx context.Context, options osbClient.ProjectPackOptions) (*osb.ProjectArchive, *http.Response, error) {
	body := osb.NewProjectPackRequest(options.Entries)
	if options.Level != nil {
		body.SetLevel(*options.Level)
	}
	return c.api().Pack(ctx).ProjectPackRequest(*body).Execute()
}

// PackFolder: Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
//
// ctx: The request context.
// options: `Project.packFolder`.
//
// returns: The archive
func (c projectBase) PackFolder(ctx context.Context, options osbClient.ProjectPackFolderOptions) (*osb.ProjectArchive, *http.Response, error) {
	body := osb.NewProjectPackFolderRequest(options.Root)
	if options.ExtraEntries != nil {
		body.SetExtraEntries(options.ExtraEntries)
	}
	if options.ExtraFiles != nil {
		body.SetExtraFiles(options.ExtraFiles)
	}
	if options.Level != nil {
		body.SetLevel(*options.Level)
	}
	if options.ManifestFile != nil {
		body.SetManifestFile(*options.ManifestFile)
	}
	if options.Output != nil {
		body.SetOutput(*options.Output)
	}
	return c.api().PackFolder(ctx).ProjectPackFolderRequest(*body).Execute()
}

// ParseManifest: Parse project manifest YAML; unknown fields are kept verbatim.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The manifest
func (c projectBase) ParseManifest(ctx context.Context, options osbClient.TextRequestOptions) (*osb.ProjectManifest, *http.Response, error) {
	body := osb.NewTextRequest(options.Text)
	return c.api().ParseManifest(ctx).TextRequest(*body).Execute()
}

// SetExtension: Set (or with `null` remove) an adapter's data in a manifest's `extensions`.
//
// ctx: The request context.
// options: `Project.setExtension`.
//
// returns: The manifest
func (c projectBase) SetExtension(ctx context.Context, options osbClient.ProjectSetExtensionOptions) (*osb.ProjectManifest, *http.Response, error) {
	body := osb.NewProjectSetExtensionRequest(options.AdapterId, options.Manifest, options.Value)
	return c.api().SetExtension(ctx).ProjectSetExtensionRequest(*body).Execute()
}

// SnapshotAe: Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
//
// ctx: The request context.
// options: A project folder.
//
// returns: The rows
func (c projectBase) SnapshotAe(ctx context.Context, options osbClient.ProjectFolderOptions) (*osb.AeLiveSnapshot, *http.Response, error) {
	body := osb.NewProjectFolderRequest(options.Root)
	if options.ManifestFile != nil {
		body.SetManifestFile(*options.ManifestFile)
	}
	return c.api().SnapshotAe(ctx).ProjectFolderRequest(*body).Execute()
}

// Unpack: Unpack a project archive's files (unsafe paths are rejected).
//
// ctx: The request context.
// options: An archive's bytes.
//
// returns: The files
func (c projectBase) Unpack(ctx context.Context, options osbClient.ProjectBytesOptions) (*osb.ProjectArchiveEntries, *http.Response, error) {
	body := osb.NewProjectBytesRequest(options.Bytes)
	return c.api().Unpack(ctx).ProjectBytesRequest(*body).Execute()
}

// UnpackFolder: Extract a project archive (bytes or file) into a folder and return its manifest.
//
// ctx: The request context.
// options: `Project.unpackFolder`.
//
// returns: The manifest
func (c projectBase) UnpackFolder(ctx context.Context, options osbClient.ProjectUnpackFolderOptions) (*osb.ProjectManifest, *http.Response, error) {
	body := osb.NewProjectUnpackFolderRequest(options.Target)
	if options.Bytes != nil {
		body.SetBytes(options.Bytes)
	}
	if options.ManifestFile != nil {
		body.SetManifestFile(*options.ManifestFile)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	return c.api().UnpackFolder(ctx).ProjectUnpackFolderRequest(*body).Execute()
}

// WriteManifest: Write a project manifest as YAML.
//
// ctx: The request context.
// options: A manifest.
//
// returns: The YAML
func (c projectBase) WriteManifest(ctx context.Context, options osbClient.ProjectManifestOptions) (string, *http.Response, error) {
	body := osb.NewProjectManifestRequest(options.Manifest)
	value, resp, err := c.api().WriteManifest(ctx).ProjectManifestRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}
