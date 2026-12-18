package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// controlPointBase is the abstract generated base client for ControlPoint.
type controlPointBase struct {
	api         *osb.ControlPointService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newControlPointBase(api *osb.ControlPointService, session *osb.ClientSession, owns bool, values ...any) *controlPointBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &controlPointBase{api: api, session: session, ownsSession: owns, value: value}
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
//
// returns: The BPM for the control point
func (c *controlPointBase) Bpm(ctx context.Context) (float64, *http.Response, error) {
	body := osb.NewControlPointValueRequest(runtimeBindingValue[osb.ControlPoint](c.value))
	value, resp, err := c.api.Bpm(ctx).ControlPointValueRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// IsInherited: Return whether the control point is inherited rather than a red timing point.
//
// ctx: The request context.
//
// returns: Whether the control point is inherited
func (c *controlPointBase) IsInherited(ctx context.Context) (bool, *http.Response, error) {
	body := osb.NewControlPointValueRequest(runtimeBindingValue[osb.ControlPoint](c.value))
	value, resp, err := c.api.IsInherited(ctx).ControlPointValueRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Configure: Update the control point runtime value's fields and return it.
//
// ctx: The request context.
// options: A control-point update request.
//
// returns: Update the control point runtime value's fields and return it.
func (c *controlPointBase) Configure(ctx context.Context, options osbClient.ControlPointConfigureOptions) (*ControlPoint, *http.Response, error) {
	body := osb.NewControlPointConfigureRequest()
	if c.value != nil {
		body.SetControlPoint(runtimeBindingValue[osb.ControlPoint](c.value))
	}
	if options.IsKiai != nil {
		body.SetIsKiai(*options.IsKiai)
	}
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	if options.Volume != nil {
		body.SetVolume(*options.Volume)
	}
	value, resp, err := c.api.Configure(ctx).ControlPointConfigureRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "ControlPoint", value).(*ControlPoint), resp, nil
}
