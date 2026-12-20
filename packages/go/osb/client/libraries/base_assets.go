package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// assetsBase is the stateless generated base client for Assets.
type assetsBase struct{}

// api returns the generated Assets service bound to the shared stateless native bridge.
func (c assetsBase) api() *osb.AssetsService {
	return osb.StatelessAPI().AssetsAPI
}

// Copy: Run a copy plan, creating target folders. Returns the number of files copied.
//
// ctx: The request context.
// options: `Assets.copy`.
//
// returns: The number of files copied
func (c assetsBase) Copy(ctx context.Context, options osbClient.AssetCopyOptions) (*osb.IntResult, *http.Response, error) {
	body := osb.NewAssetCopyRequest(options.Entries)
	return c.api().Copy(ctx).AssetCopyRequest(*body).Execute()
}

// CopyPlan: Resolve a manifest into absolute copies from the project root to the mapset root.
//
// ctx: The request context.
// options: `Assets.copyPlan`.
//
// returns: The copies
func (c assetsBase) CopyPlan(ctx context.Context, options osbClient.AssetCopyPlanOptions) (*osb.AssetCopyPlan, *http.Response, error) {
	body := osb.NewAssetCopyPlanRequest(options.Entries, options.MapsetRoot, options.ProjectRoot)
	return c.api().CopyPlan(ctx).AssetCopyPlanRequest(*body).Execute()
}

// Manifest: Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.
//
// ctx: The request context.
// options: `Assets.manifest`.
//
// returns: The manifest
func (c assetsBase) Manifest(ctx context.Context, options osbClient.AssetManifestOptions) (*osb.AssetManifest, *http.Response, error) {
	body := osb.NewAssetManifestRequest(options.Assets)
	if options.SbPrefix != nil {
		body.SetSbPrefix(*options.SbPrefix)
	}
	return c.api().Manifest(ctx).AssetManifestRequest(*body).Execute()
}
