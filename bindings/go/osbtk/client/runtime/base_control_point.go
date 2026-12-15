package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// controlPointBase is the abstract generated base client for ControlPoint.
type controlPointBase struct {
	api *osbtk.ControlPointService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newControlPointBase(api *osbtk.ControlPointService, session *osbtk.ClientSession, owns bool) *controlPointBase {
	return &controlPointBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *controlPointBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *controlPointBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Bpm: Return the control point's effective beats per minute.
//
// ctx: The request context.
// options: A property query against a control point.
//
// returns: The BPM for the control point
func (c *controlPointBase) Bpm(ctx context.Context, options osbClient.ControlPointValueOptions) (float64, *http.Response, error) {
	body := osbtk.NewControlPointValueRequest(options.ControlPoint)
	value, resp, err := c.api.Bpm(ctx).ControlPointValueRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// IsInherited: Return whether the control point is inherited rather than a red timing point.
//
// ctx: The request context.
// options: A property query against a control point.
//
// returns: Whether the control point is inherited
func (c *controlPointBase) IsInherited(ctx context.Context, options osbClient.ControlPointValueOptions) (bool, *http.Response, error) {
	body := osbtk.NewControlPointValueRequest(options.ControlPoint)
	value, resp, err := c.api.IsInherited(ctx).ControlPointValueRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}
