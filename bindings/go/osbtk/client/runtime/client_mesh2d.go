package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Mesh2d is the OsbClient high-level client.
type Mesh2d struct {
	*mesh2dBase
}

func newMesh2dFromSession(session *osbtk.ClientSession, owns bool) *Mesh2d {
	return &Mesh2d{mesh2dBase: newMesh2dBase(session.API.Mesh2dAPI, session, owns)}
}

// NewMesh2d creates a Mesh2d client bound to the stateless native bridge.
func NewMesh2d(configuration *osbtk.Configuration) *Mesh2d {
	return NewMesh2dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewMesh2dWithSession creates a Mesh2d client sharing an existing bridge session.
func NewMesh2dWithSession(session *osbtk.ClientSession, owns bool) *Mesh2d {
	return newMesh2dFromSession(session, owns)
}

// IsMesh2d reports whether `value` is a `*Mesh2d` client.
func IsMesh2d(value any) bool {
	_, ok := value.(*Mesh2d)
	return ok
}
