package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// ControlPoint is the OsbClient high-level client.
type ControlPoint struct {
	api *osbtk.ControlPointService
}

// NewControlPoint creates a ControlPoint OsbClient.
func NewControlPoint(api *osbtk.ControlPointService) *ControlPoint {
	return &ControlPoint{api: api}
}

// IsControlPoint reports whether `value` is a `*ControlPoint` client.
func IsControlPoint(value any) bool {
	_, ok := value.(*ControlPoint)
	return ok
}

// Bpm: Return the control point's effective beats per minute.
//
// ctx: The request context.
// options: A property query against a control point.
//
// returns: The BPM for the control point
func (c *ControlPoint) Bpm(ctx context.Context, options osbClient.ControlPointValueOptions) (float64, *http.Response, error) {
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
func (c *ControlPoint) IsInherited(ctx context.Context, options osbClient.ControlPointValueOptions) (bool, *http.Response, error) {
	body := osbtk.NewControlPointValueRequest(options.ControlPoint)
	value, resp, err := c.api.IsInherited(ctx).ControlPointValueRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}
