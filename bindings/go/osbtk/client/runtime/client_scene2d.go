package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Scene2d is the OsbClient high-level client.
type Scene2d struct {
	*scene2dBase
}

func newScene2dFromSession(session *osbtk.ClientSession, owns bool) *Scene2d {
	return &Scene2d{scene2dBase: newScene2dBase(session.API.Scene2dAPI, session, owns)}
}

// NewScene2d creates a Scene2d client bound to the stateless native bridge.
func NewScene2d(configuration *osbtk.Configuration) *Scene2d {
	return NewScene2dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewScene2dWithSession creates a Scene2d client sharing an existing bridge session.
func NewScene2dWithSession(session *osbtk.ClientSession, owns bool) *Scene2d {
	return newScene2dFromSession(session, owns)
}

// IsScene2d reports whether `value` is a `*Scene2d` client.
func IsScene2d(value any) bool {
	_, ok := value.(*Scene2d)
	return ok
}
