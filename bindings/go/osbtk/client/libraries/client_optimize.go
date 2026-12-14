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

// OptimizeOsb: An `.osb` optimization request.
//
// ctx: The request context.
// options: An `.osb` optimization request.
//
// returns: The optimized `.osb` text and stats
func (c *Optimize) OptimizeOsb(ctx context.Context, options clean.OptimizeOptions) (*osbtk.OptimizeResult, *http.Response, error) {
	body := osbtk.NewOptimizeRequest(options.Options, options.Text)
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
	return c.api.OptimizeStoryboard(ctx).OptimizeStoryboardRequest(*body).Execute()
}
