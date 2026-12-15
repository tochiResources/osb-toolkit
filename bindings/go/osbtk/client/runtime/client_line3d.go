package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Line3d is the OsbClient high-level client.
type Line3d struct {
	*line3dBase
}

func newLine3dFromSession(session *osbtk.ClientSession, owns bool) *Line3d {
	return &Line3d{line3dBase: newLine3dBase(session.API.Line3dAPI, session, owns)}
}

// NewLine3d creates a Line3d client bound to the stateless native bridge.
func NewLine3d(configuration *osbtk.Configuration) *Line3d {
	return NewLine3dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewLine3dWithSession creates a Line3d client sharing an existing bridge session.
func NewLine3dWithSession(session *osbtk.ClientSession, owns bool) *Line3d {
	return newLine3dFromSession(session, owns)
}

// IsLine3d reports whether `value` is a `*Line3d` client.
func IsLine3d(value any) bool {
	_, ok := value.(*Line3d)
	return ok
}
