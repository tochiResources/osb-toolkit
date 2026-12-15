package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Camera3d is the OsbClient high-level client.
type Camera3d struct {
	*camera3dBase
}

func newCamera3dFromSession(session *osbtk.ClientSession, owns bool) *Camera3d {
	return &Camera3d{camera3dBase: newCamera3dBase(session.API.Camera3dAPI, session, owns)}
}

// NewCamera3d creates a Camera3d client bound to the stateless native bridge.
func NewCamera3d(configuration *osbtk.Configuration) *Camera3d {
	return NewCamera3dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewCamera3dWithSession creates a Camera3d client sharing an existing bridge session.
func NewCamera3dWithSession(session *osbtk.ClientSession, owns bool) *Camera3d {
	return newCamera3dFromSession(session, owns)
}

// IsCamera3d reports whether `value` is a `*Camera3d` client.
func IsCamera3d(value any) bool {
	_, ok := value.(*Camera3d)
	return ok
}
