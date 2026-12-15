package libraries

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// loopBase is the abstract generated base client for Loop.
type loopBase struct {
	api *osbtk.LoopService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newLoopBase(api *osbtk.LoopService, session *osbtk.ClientSession, owns bool) *loopBase {
	return &loopBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *loopBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *loopBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Detect: Detect a repeating loop period in a channel or sample sequence.
//
// ctx: The request context.
// options: Detect a repeating loop period in a channel or sample sequence.
//
// returns: The detected loop period, if any
func (c *loopBase) Detect(ctx context.Context, options osbClient.LoopDetectOptions) (*osbtk.LoopDetectResult, *http.Response, error) {
	body := osbtk.NewLoopDetectRequest(options.MaxPeriod, options.MinPeriod, options.Samples, options.Tolerance)
	return c.api.Detect(ctx).LoopDetectRequest(*body).Execute()
}
