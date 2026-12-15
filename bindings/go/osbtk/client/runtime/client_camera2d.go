package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Camera2d is the OsbClient high-level client.
type Camera2d struct {
	*camera2dBase
}

func newCamera2dFromSession(session *osbtk.ClientSession, owns bool) *Camera2d {
	return &Camera2d{camera2dBase: newCamera2dBase(session.API.Camera2dAPI, session, owns)}
}

// NewCamera2d creates a Camera2d client bound to the stateless native bridge.
func NewCamera2d(configuration *osbtk.Configuration) *Camera2d {
	return NewCamera2dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewCamera2dWithSession creates a Camera2d client sharing an existing bridge session.
func NewCamera2dWithSession(session *osbtk.ClientSession, owns bool) *Camera2d {
	return newCamera2dFromSession(session, owns)
}

// IsCamera2d reports whether `value` is a `*Camera2d` client.
func IsCamera2d(value any) bool {
	_, ok := value.(*Camera2d)
	return ok
}
