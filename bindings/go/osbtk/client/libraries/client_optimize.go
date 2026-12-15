package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Optimize is the clean high-level client.
type Optimize struct {
	api *osbtk.OptimizeService
}

func NewOptimize(api *osbtk.OptimizeService) *Optimize {
	return &Optimize{api: api}
}

func IsOptimize(value any) bool {
	_, ok := value.(*Optimize)
	return ok
}

// ExportOsb: A direct `.osb` export request from raw text.
//
// ctx: The request context.
// options: A direct `.osb` export request from raw text.
//
// returns: The exported `.osb` text
func (c *Optimize) ExportOsb(ctx context.Context, options clean.ExportOsbOptions) (string, *http.Response, error) {
	body := osbtk.NewExportOsbRequest(options.Text)
	if options.Export != nil {
		body.SetExport(*options.Export)
	}
	value, resp, err := c.api.ExportOsb(ctx).ExportOsbRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// ExportStoryboard: A direct `.osb` export request from a storyboard model.
//
// ctx: The request context.
// options: A direct `.osb` export request from a storyboard model.
//
// returns: The exported `.osb` text
func (c *Optimize) ExportStoryboard(ctx context.Context, options clean.ExportStoryboardOptions) (string, *http.Response, error) {
	body := osbtk.NewExportStoryboardRequest(options.Storyboard)
	if options.Export != nil {
		body.SetExport(*options.Export)
	}
	value, resp, err := c.api.ExportStoryboard(ctx).ExportStoryboardRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// OptimizeOsb: An `.osb` optimization request.
//
// ctx: The request context.
// options: An `.osb` optimization request.
//
// returns: The optimized `.osb` text and stats
func (c *Optimize) OptimizeOsb(ctx context.Context, options clean.OptimizeOptions) (*osbtk.OptimizeResult, *http.Response, error) {
	body := osbtk.NewOptimizeRequest(options.Options, options.Text)
	if options.Export != nil {
		body.SetExport(*options.Export)
	}
	return c.api.OptimizeOsb(ctx).OptimizeRequest(*body).Execute()
}

// OptimizeOsu: An `.osu` optimization request.
//
// ctx: The request context.
// options: An `.osu` optimization request.
//
// returns: The optimized `.osu` text and stats
func (c *Optimize) OptimizeOsu(ctx context.Context, options clean.OptimizeOsuOptions) (*osbtk.OptimizeOsuResult, *http.Response, error) {
	body := osbtk.NewOptimizeOsuRequest(options.Text)
	return c.api.OptimizeOsu(ctx).OptimizeOsuRequest(*body).Execute()
}

// OptimizeStoryboard: A live-model optimization/export request.
//
// ctx: The request context.
// options: A live-model optimization/export request.
//
// returns: The optimized `.osb` text and stats
func (c *Optimize) OptimizeStoryboard(ctx context.Context, options clean.OptimizeStoryboardOptions) (*osbtk.OptimizeResult, *http.Response, error) {
	body := osbtk.NewOptimizeStoryboardRequest(options.Options, options.Storyboard)
	if options.Export != nil {
		body.SetExport(*options.Export)
	}
	return c.api.OptimizeStoryboard(ctx).OptimizeStoryboardRequest(*body).Execute()
}
