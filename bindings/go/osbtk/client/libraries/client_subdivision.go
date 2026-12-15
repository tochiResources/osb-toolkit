package libraries

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Subdivision is the OsbClient high-level client.
type Subdivision struct {
	*subdivisionBase
}

func newSubdivisionFromSession(session *osbtk.ClientSession, owns bool) *Subdivision {
	return &Subdivision{subdivisionBase: newSubdivisionBase(session.API.SubdivisionAPI, session, owns)}
}

// NewSubdivision creates a Subdivision client bound to the stateless native bridge.
func NewSubdivision(configuration *osbtk.Configuration) *Subdivision {
	return NewSubdivisionWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewSubdivisionWithSession creates a Subdivision client sharing an existing bridge session.
func NewSubdivisionWithSession(session *osbtk.ClientSession, owns bool) *Subdivision {
	return newSubdivisionFromSession(session, owns)
}

// IsSubdivision reports whether `value` is a `*Subdivision` client.
func IsSubdivision(value any) bool {
	_, ok := value.(*Subdivision)
	return ok
}
