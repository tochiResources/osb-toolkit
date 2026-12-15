package libraries

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// optimizeBase is the stateless generated base client for Optimize.
type optimizeBase struct{}

// api returns the generated Optimize service bound to the shared stateless native bridge.
func (c optimizeBase) api() *osbtk.OptimizeService {
	return osbtk.StatelessAPI().OptimizeAPI
}

// ExportOsb: Re-export .osb storyboard text using the requested writer settings.
//
// ctx: The request context.
// options: A direct `.osb` export request from raw text.
//
// returns: The exported `.osb` text
func (c optimizeBase) ExportOsb(ctx context.Context, options osbClient.ExportOsbOptions) (string, *http.Response, error) {
	body := osbtk.NewExportOsbRequest(options.Text)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	value, resp, err := c.api().ExportOsb(ctx).ExportOsbRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// ExportStoryboard: Export a storyboard model to .osb text using the requested writer settings.
//
// ctx: The request context.
// options: A direct `.osb` export request from a storyboard model.
//
// returns: The exported `.osb` text
func (c optimizeBase) ExportStoryboard(ctx context.Context, options osbClient.ExportStoryboardOptions) (string, *http.Response, error) {
	body := osbtk.NewExportStoryboardRequest(options.Storyboard)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	value, resp, err := c.api().ExportStoryboard(ctx).ExportStoryboardRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// OptimizeOsb: Optimize .osb storyboard text and return the rewritten text with statistics.
//
// ctx: The request context.
// options: An `.osb` optimization request.
//
// returns: The optimized `.osb` text and stats
func (c optimizeBase) OptimizeOsb(ctx context.Context, options osbClient.OptimizeRequestOptions) (*osbtk.OptimizeResult, *http.Response, error) {
	body := osbtk.NewOptimizeRequest(options.Options, options.Text)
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
func (c optimizeBase) OptimizeOsu(ctx context.Context, options osbClient.OptimizeOsuOptions) (*osbtk.OptimizeOsuResult, *http.Response, error) {
	body := osbtk.NewOptimizeOsuRequest(options.Text)
	return c.api().OptimizeOsu(ctx).OptimizeOsuRequest(*body).Execute()
}

// OptimizeStoryboard: Optimize a storyboard model and return the rewritten .osb text with statistics.
//
// ctx: The request context.
// options: A live-model optimization/export request.
//
// returns: The optimized `.osb` text and stats
func (c optimizeBase) OptimizeStoryboard(ctx context.Context, options osbClient.OptimizeStoryboardOptions) (*osbtk.OptimizeResult, *http.Response, error) {
	body := osbtk.NewOptimizeStoryboardRequest(options.Options, options.Storyboard)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	return c.api().OptimizeStoryboard(ctx).OptimizeStoryboardRequest(*body).Execute()
}
