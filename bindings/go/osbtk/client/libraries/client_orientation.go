package libraries

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Orientation is the OsbClient high-level client.
type Orientation struct {
	*orientationBase
}

func newOrientationFromSession(session *osbtk.ClientSession, owns bool) *Orientation {
	return &Orientation{orientationBase: newOrientationBase(session.API.OrientationAPI, session, owns)}
}

// NewOrientation creates a Orientation client bound to the stateless native bridge.
func NewOrientation(configuration *osbtk.Configuration) *Orientation {
	return NewOrientationWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewOrientationWithSession creates a Orientation client sharing an existing bridge session.
func NewOrientationWithSession(session *osbtk.ClientSession, owns bool) *Orientation {
	return newOrientationFromSession(session, owns)
}

// IsOrientation reports whether `value` is a `*Orientation` client.
func IsOrientation(value any) bool {
	_, ok := value.(*Orientation)
	return ok
}
