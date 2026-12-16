package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// controlPointBase is the stateless generated base client for ControlPoint.
type controlPointBase struct{}

// api returns the generated ControlPoint service bound to the shared stateless native bridge.
func (c controlPointBase) api() *osb.ControlPointService {
	return osb.StatelessAPI().ControlPointAPI
}

// Bpm: Return the control point's effective beats per minute.
//
// ctx: The request context.
// options: A property query against a control point.
//
// returns: The BPM for the control point
func (c controlPointBase) Bpm(ctx context.Context, options osbClient.ControlPointValueOptions) (float64, *http.Response, error) {
	body := osb.NewControlPointValueRequest(options.ControlPoint)
	value, resp, err := c.api().Bpm(ctx).ControlPointValueRequest(*body).Execute()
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
func (c controlPointBase) IsInherited(ctx context.Context, options osbClient.ControlPointValueOptions) (bool, *http.Response, error) {
	body := osb.NewControlPointValueRequest(options.ControlPoint)
	value, resp, err := c.api().IsInherited(ctx).ControlPointValueRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}
