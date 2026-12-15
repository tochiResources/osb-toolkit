package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Triangle2d is the OsbClient high-level client.
type Triangle2d struct {
	*triangle2dBase
}

func newTriangle2dFromSession(session *osbtk.ClientSession, owns bool) *Triangle2d {
	return &Triangle2d{triangle2dBase: newTriangle2dBase(session.API.Triangle2dAPI, session, owns)}
}

// NewTriangle2d creates a Triangle2d client bound to the stateless native bridge.
func NewTriangle2d(configuration *osbtk.Configuration) *Triangle2d {
	return NewTriangle2dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewTriangle2dWithSession creates a Triangle2d client sharing an existing bridge session.
func NewTriangle2dWithSession(session *osbtk.ClientSession, owns bool) *Triangle2d {
	return newTriangle2dFromSession(session, owns)
}

// IsTriangle2d reports whether `value` is a `*Triangle2d` client.
func IsTriangle2d(value any) bool {
	_, ok := value.(*Triangle2d)
	return ok
}
