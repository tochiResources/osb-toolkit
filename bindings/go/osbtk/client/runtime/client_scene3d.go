package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Scene3d is the OsbClient high-level client.
type Scene3d struct {
	*scene3dBase
}

func newScene3dFromSession(session *osbtk.ClientSession, owns bool) *Scene3d {
	return &Scene3d{scene3dBase: newScene3dBase(session.API.Scene3dAPI, session, owns)}
}

// NewScene3d creates a Scene3d client bound to the stateless native bridge.
func NewScene3d(configuration *osbtk.Configuration) *Scene3d {
	return NewScene3dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewScene3dWithSession creates a Scene3d client sharing an existing bridge session.
func NewScene3dWithSession(session *osbtk.ClientSession, owns bool) *Scene3d {
	return newScene3dFromSession(session, owns)
}

// IsScene3d reports whether `value` is a `*Scene3d` client.
func IsScene3d(value any) bool {
	_, ok := value.(*Scene3d)
	return ok
}
