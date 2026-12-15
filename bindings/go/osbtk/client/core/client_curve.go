package core

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Curve is the OsbClient high-level client.
type Curve struct {
	*curveBase
}

func newCurveFromSession(session *osbtk.ClientSession, owns bool) *Curve {
	return &Curve{curveBase: newCurveBase(session.API.CurveAPI, session, owns)}
}

// NewCurve creates a Curve client bound to the stateless native bridge.
func NewCurve(configuration *osbtk.Configuration) *Curve {
	return NewCurveWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewCurveWithSession creates a Curve client sharing an existing bridge session.
func NewCurveWithSession(session *osbtk.ClientSession, owns bool) *Curve {
	return newCurveFromSession(session, owns)
}

// IsCurve reports whether `value` is a `*Curve` client.
func IsCurve(value any) bool {
	_, ok := value.(*Curve)
	return ok
}
