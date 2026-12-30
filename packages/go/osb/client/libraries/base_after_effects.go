package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// afterEffectsBase is the stateless generated base client for AfterEffects.
type afterEffectsBase struct{}

// api returns the generated AfterEffects service bound to the shared stateless native bridge.
func (c afterEffectsBase) api() *osb.AfterEffectsService {
	return osb.StatelessAPI().AfterEffectsAPI
}

// BuildAep: Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
//
// ctx: The request context.
// options: `AfterEffects.buildAep`: build an executable `.aep` document from a storyboard or an import plan.
//
// returns: The built lossless document
func (c afterEffectsBase) BuildAep(ctx context.Context, options osbClient.AeBuildAepOptions) (*osb.AeDocument, *http.Response, error) {
	body := osb.NewAeBuildAepRequest()
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	if options.Plan != nil {
		body.SetPlan(*options.Plan)
	}
	if options.Storyboard != nil {
		body.SetStoryboard(*options.Storyboard)
	}
	return c.api().BuildAep(ctx).AeBuildAepRequest(*body).Execute()
}

// BuildAepFile: Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.
//
// ctx: The request context.
// options: `AfterEffects.buildAepFile`: build an `.aep` from a storyboard or an import plan and write it to `path` in one call, without returning the document.
//
// returns: The written path, size and loss report
func (c afterEffectsBase) BuildAepFile(ctx context.Context, options osbClient.AeBuildAepFileOptions) (*osb.AeBuildAepFileResult, *http.Response, error) {
	body := osb.NewAeBuildAepFileRequest(options.Path)
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	if options.Plan != nil {
		body.SetPlan(*options.Plan)
	}
	if options.Storyboard != nil {
		body.SetStoryboard(*options.Storyboard)
	}
	return c.api().BuildAepFile(ctx).AeBuildAepFileRequest(*body).Execute()
}

// ClearCache: Clear the shared memory and disk cache used by After Effects baking and generator caching.
//
// ctx: The request context.
//
// returns: The cache was cleared
func (c afterEffectsBase) ClearCache(ctx context.Context) (*http.Response, error) {
	_, resp, err := c.api().ClearCache(ctx).Execute()
	return resp, err
}

// ParseAep: Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
//
// ctx: The request context.
// options: `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
//
// returns: The project
func (c afterEffectsBase) ParseAep(ctx context.Context, options osbClient.AeParseAepOptions) (*osb.AeProject, *http.Response, error) {
	body := osb.NewAeParseAepRequest()
	if options.Bytes != nil {
		body.SetBytes(options.Bytes)
	}
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	return c.api().ParseAep(ctx).AeParseAepRequest(*body).Execute()
}

// ParseAepx: Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
//
// ctx: The request context.
// options: `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
//
// returns: The project
func (c afterEffectsBase) ParseAepx(ctx context.Context, options osbClient.AeParseAepxOptions) (*osb.AeProject, *http.Response, error) {
	body := osb.NewAeParseAepxRequest()
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	if options.Text != nil {
		body.SetText(*options.Text)
	}
	return c.api().ParseAepx(ctx).AeParseAepxRequest(*body).Execute()
}

// ParseDocument: Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
//
// ctx: The request context.
// options: `AfterEffects.parseDocument`: parse a lossless `.aep`/`.aepx` chunk tree.
//
// returns: The lossless document
func (c afterEffectsBase) ParseDocument(ctx context.Context, options osbClient.AeDocumentParseOptions) (*osb.AeDocument, *http.Response, error) {
	body := osb.NewAeDocumentParseRequest()
	if options.Bytes != nil {
		body.SetBytes(options.Bytes)
	}
	if options.Format != nil {
		body.SetFormat(*options.Format)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	return c.api().ParseDocument(ctx).AeDocumentParseRequest(*body).Execute()
}

// ParseLive: Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
//
// ctx: The request context.
// options: `AfterEffects.parseLive`: the live-extraction rows of a project database.
//
// returns: The project
func (c afterEffectsBase) ParseLive(ctx context.Context, options osbClient.AeParseLiveOptions) (*osb.AeProject, *http.Response, error) {
	body := osb.NewAeParseLiveRequest(options.Snapshot)
	if options.Enrichment != nil {
		body.SetEnrichment(*options.Enrichment)
	}
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	return c.api().ParseLive(ctx).AeParseLiveRequest(*body).Execute()
}

// ToLiveSnapshot: Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.
//
// ctx: The request context.
// options: `AfterEffects.toLiveSnapshot`: a project as live-extraction database rows.
//
// returns: The rows, the written compositions and the left-out layers
func (c afterEffectsBase) ToLiveSnapshot(ctx context.Context, options osbClient.AeToLiveSnapshotOptions) (*osb.AeLiveSnapshotExport, *http.Response, error) {
	body := osb.NewAeToLiveSnapshotRequest()
	if options.Bytes != nil {
		body.SetBytes(options.Bytes)
	}
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	if options.Project != nil {
		body.SetProject(*options.Project)
	}
	if options.Snapshot != nil {
		body.SetSnapshot(*options.Snapshot)
	}
	return c.api().ToLiveSnapshot(ctx).AeToLiveSnapshotRequest(*body).Execute()
}

// WriteAep: Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.
//
// ctx: The request context.
// options: `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.
//
// returns: The written bytes and loss report
func (c afterEffectsBase) WriteAep(ctx context.Context, options osbClient.AeWriteDocumentOptions) (*osb.AeWriteResult, *http.Response, error) {
	body := osb.NewAeWriteDocumentRequest(options.Document)
	if options.AllowLosses != nil {
		body.SetAllowLosses(*options.AllowLosses)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	return c.api().WriteAep(ctx).AeWriteDocumentRequest(*body).Execute()
}

// WriteAepx: Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.
//
// ctx: The request context.
// options: `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.
//
// returns: The written bytes and loss report
func (c afterEffectsBase) WriteAepx(ctx context.Context, options osbClient.AeWriteDocumentOptions) (*osb.AeWriteResult, *http.Response, error) {
	body := osb.NewAeWriteDocumentRequest(options.Document)
	if options.AllowLosses != nil {
		body.SetAllowLosses(*options.AllowLosses)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	return c.api().WriteAepx(ctx).AeWriteDocumentRequest(*body).Execute()
}
