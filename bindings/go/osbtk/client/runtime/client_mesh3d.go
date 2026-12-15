package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Mesh3d is the OsbClient high-level client.
type Mesh3d struct {
	*mesh3dBase
}

func newMesh3dFromSession(session *osbtk.ClientSession, owns bool) *Mesh3d {
	return &Mesh3d{mesh3dBase: newMesh3dBase(session.API.Mesh3dAPI, session, owns)}
}

// NewMesh3d creates a Mesh3d client bound to the stateless native bridge.
func NewMesh3d(configuration *osbtk.Configuration) *Mesh3d {
	return NewMesh3dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewMesh3dWithSession creates a Mesh3d client sharing an existing bridge session.
func NewMesh3dWithSession(session *osbtk.ClientSession, owns bool) *Mesh3d {
	return newMesh3dFromSession(session, owns)
}

// IsMesh3d reports whether `value` is a `*Mesh3d` client.
func IsMesh3d(value any) bool {
	_, ok := value.(*Mesh3d)
	return ok
}
