package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// loopBase is the stateless generated base client for Loop.
type loopBase struct{}

// api returns the generated Loop service bound to the shared stateless native bridge.
func (c loopBase) api() *osb.LoopService {
	return osb.StatelessAPI().LoopAPI
}

// Detect: Detect a repeating loop period in a channel or sample sequence.
//
// ctx: The request context.
// options: Detect a repeating loop period in a channel or sample sequence.
//
// returns: The detected loop period, if any
func (c loopBase) Detect(ctx context.Context, options osbClient.LoopDetectOptions) (*osb.LoopDetectResult, *http.Response, error) {
	body := osb.NewLoopDetectRequest(options.MaxPeriod, options.MinPeriod, options.Samples, options.Tolerance)
	return c.api().Detect(ctx).LoopDetectRequest(*body).Execute()
}
