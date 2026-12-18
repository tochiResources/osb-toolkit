package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// optimizeBase is the stateless generated base client for Optimize.
type optimizeBase struct{}

// api returns the generated Optimize service bound to the shared stateless native bridge.
func (c optimizeBase) api() *osb.OptimizeService {
	return osb.StatelessAPI().OptimizeAPI
}

// OptimizeOsb: Optimize .osb storyboard text and return the rewritten text with statistics.
//
// ctx: The request context.
// options: An `.osb` optimization request.
//
// returns: The optimized `.osb` text and stats
func (c optimizeBase) OptimizeOsb(ctx context.Context, options osbClient.OptimizeRequestOptions) (*osb.OptimizeResult, *http.Response, error) {
	body := osb.NewOptimizeRequest(options.Options, options.Text)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	return c.api().OptimizeOsb(ctx).OptimizeRequest(*body).Execute()
}

// OptimizeOsu: Remove duplicate or unnecessary timing points from .osu text and return statistics.
//
// ctx: The request context.
// options: An `.osu` optimization request.
//
// returns: The optimized `.osu` text and stats
func (c optimizeBase) OptimizeOsu(ctx context.Context, options osbClient.OptimizeOsuOptions) (*osb.OptimizeOsuResult, *http.Response, error) {
	body := osb.NewOptimizeOsuRequest(options.Text)
	return c.api().OptimizeOsu(ctx).OptimizeOsuRequest(*body).Execute()
}

// OptimizeStoryboard: Optimize a storyboard model and return the rewritten .osb text with statistics.
//
// ctx: The request context.
// options: A live-model optimization/export request.
//
// returns: The optimized `.osb` text and stats
func (c optimizeBase) OptimizeStoryboard(ctx context.Context, options osbClient.OptimizeStoryboardOptions) (*osb.OptimizeResult, *http.Response, error) {
	body := osb.NewOptimizeStoryboardRequest(options.Options, options.Storyboard)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	return c.api().OptimizeStoryboard(ctx).OptimizeStoryboardRequest(*body).Execute()
}
