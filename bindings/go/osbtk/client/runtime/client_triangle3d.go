package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Triangle3d is the OsbClient high-level client.
type Triangle3d struct {
	*triangle3dBase
}

func newTriangle3dFromSession(session *osbtk.ClientSession, owns bool) *Triangle3d {
	return &Triangle3d{triangle3dBase: newTriangle3dBase(session.API.Triangle3dAPI, session, owns)}
}

// NewTriangle3d creates a Triangle3d client bound to the stateless native bridge.
func NewTriangle3d(configuration *osbtk.Configuration) *Triangle3d {
	return NewTriangle3dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewTriangle3dWithSession creates a Triangle3d client sharing an existing bridge session.
func NewTriangle3dWithSession(session *osbtk.ClientSession, owns bool) *Triangle3d {
	return newTriangle3dFromSession(session, owns)
}

// IsTriangle3d reports whether `value` is a `*Triangle3d` client.
func IsTriangle3d(value any) bool {
	_, ok := value.(*Triangle3d)
	return ok
}
