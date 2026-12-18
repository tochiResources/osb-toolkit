package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// ControlPoint is the OsbClient high-level client.
type ControlPoint struct {
	*controlPointBase
}

func newControlPointFromSession(session *osb.ClientSession, owns bool, values ...any) *ControlPoint {
	return &ControlPoint{controlPointBase: newControlPointBase(session.API.ControlPointAPI, session, owns, values...)}
}
func newControlPointWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *ControlPoint {
	var resolved osbClientOptions.GeneratorOptions
	if len(options) > 0 {
		resolved = options[0]
	}
	width, heightValue := 640.0, 480.0
	if resolved.Width != nil {
		width = *resolved.Width
	}
	if resolved.Height != nil {
		heightValue = *resolved.Height
	}
	session, _ := osb.NewRuntimeSession(resolved.Configuration, width, heightValue)
	if session == nil {
		return nil
	}
	return newControlPointFromSession(session, true, value)
}

// NewControlPoint creates a ControlPoint client bound to a live native runtime.
func NewControlPoint(options ...osbClientOptions.GeneratorOptions) *ControlPoint {
	return newControlPointWithValueOptions(nil, options...)
}

// NewControlPointWithValue creates a ControlPoint client bound to a runtime value.
func NewControlPointWithValue(value any, options ...osbClientOptions.GeneratorOptions) *ControlPoint {
	return newControlPointWithValueOptions(value, options...)
}

// NewControlPointWithSession creates a ControlPoint client sharing an existing bridge session.
func NewControlPointWithSession(session *osb.ClientSession, owns bool, values ...any) *ControlPoint {
	return newControlPointFromSession(session, owns, values...)
}

// IsControlPoint reports whether `value` is a `*ControlPoint` client.
func IsControlPoint(value any) bool {
	_, ok := value.(*ControlPoint)
	return ok
}

// Value returns the bound runtime value model.
func (c *ControlPoint) Value() any {
	return c.value
}
