package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Loop is the clean high-level client.
type Loop struct {
	api *osbtk.LoopService
}

// NewLoop creates a Loop clean client.
func NewLoop(api *osbtk.LoopService) *Loop {
	return &Loop{api: api}
}

// IsLoop reports whether `value` is a `*Loop` client.
func IsLoop(value any) bool {
	_, ok := value.(*Loop)
	return ok
}

// Detect: The detected loop period, if any
//
// ctx: The request context.
// options: A `Loop.detect` request.
//
// returns: The detected loop period, if any
func (c *Loop) Detect(ctx context.Context, options clean.LoopDetectOptions) (*osbtk.LoopDetectResult, *http.Response, error) {
	body := osbtk.NewLoopDetectRequest(options.MaxPeriod, options.MinPeriod, options.Samples, options.Tolerance)
	return c.api.Detect(ctx).LoopDetectRequest(*body).Execute()
}
