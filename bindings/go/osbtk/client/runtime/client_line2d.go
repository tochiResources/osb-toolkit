package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Line2d is the OsbClient high-level client.
type Line2d struct {
	*line2dBase
}

func newLine2dFromSession(session *osbtk.ClientSession, owns bool) *Line2d {
	return &Line2d{line2dBase: newLine2dBase(session.API.Line2dAPI, session, owns)}
}

// NewLine2d creates a Line2d client bound to the stateless native bridge.
func NewLine2d(configuration *osbtk.Configuration) *Line2d {
	return NewLine2dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewLine2dWithSession creates a Line2d client sharing an existing bridge session.
func NewLine2dWithSession(session *osbtk.ClientSession, owns bool) *Line2d {
	return newLine2dFromSession(session, owns)
}

// IsLine2d reports whether `value` is a `*Line2d` client.
func IsLine2d(value any) bool {
	_, ok := value.(*Line2d)
	return ok
}
