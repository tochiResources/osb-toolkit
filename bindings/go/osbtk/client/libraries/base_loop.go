package libraries

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// loopBase is the stateless generated base client for Loop.
type loopBase struct{}

// api returns the generated Loop service bound to the shared stateless native bridge.
func (c loopBase) api() *osbtk.LoopService {
	return osbtk.StatelessAPI().LoopAPI
}

// Detect: Detect a repeating loop period in a channel or sample sequence.
//
// ctx: The request context.
// options: Detect a repeating loop period in a channel or sample sequence.
//
// returns: The detected loop period, if any
func (c loopBase) Detect(ctx context.Context, options osbClient.LoopDetectOptions) (*osbtk.LoopDetectResult, *http.Response, error) {
	body := osbtk.NewLoopDetectRequest(options.MaxPeriod, options.MinPeriod, options.Samples, options.Tolerance)
	return c.api().Detect(ctx).LoopDetectRequest(*body).Execute()
}
