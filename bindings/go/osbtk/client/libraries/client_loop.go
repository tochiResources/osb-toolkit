package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Loop is the OsbClient high-level client.
type Loop struct {
	api *osbtk.LoopService
}

// NewLoop creates a Loop OsbClient.
func NewLoop(api *osbtk.LoopService) *Loop {
	return &Loop{api: api}
}

// IsLoop reports whether `value` is a `*Loop` client.
func IsLoop(value any) bool {
	_, ok := value.(*Loop)
	return ok
}

// Detect: Detect a repeating loop period in a channel or sample sequence.
//
// ctx: The request context.
// options: Detect a repeating loop period in a channel or sample sequence.
//
// returns: The detected loop period, if any
func (c *Loop) Detect(ctx context.Context, options osbClient.LoopDetectOptions) (*osbtk.LoopDetectResult, *http.Response, error) {
	body := osbtk.NewLoopDetectRequest(options.MaxPeriod, options.MinPeriod, options.Samples, options.Tolerance)
	return c.api.Detect(ctx).LoopDetectRequest(*body).Execute()
}
