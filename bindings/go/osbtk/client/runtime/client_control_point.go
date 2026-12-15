package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// ControlPoint is the OsbClient high-level client.
type ControlPoint struct {
	*controlPointBase
}

func newControlPointFromSession(session *osbtk.ClientSession, owns bool) *ControlPoint {
	return &ControlPoint{controlPointBase: newControlPointBase(session.API.ControlPointAPI, session, owns)}
}

// NewControlPoint creates a ControlPoint client bound to the stateless native bridge.
func NewControlPoint(configuration *osbtk.Configuration) *ControlPoint {
	return NewControlPointWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewControlPointWithSession creates a ControlPoint client sharing an existing bridge session.
func NewControlPointWithSession(session *osbtk.ClientSession, owns bool) *ControlPoint {
	return newControlPointFromSession(session, owns)
}

// IsControlPoint reports whether `value` is a `*ControlPoint` client.
func IsControlPoint(value any) bool {
	_, ok := value.(*ControlPoint)
	return ok
}
