package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// World is the OsbClient high-level client.
type World struct {
	*worldBase
}

func newWorldFromSession(session *osbtk.ClientSession, owns bool) *World {
	return &World{worldBase: newWorldBase(session.API.WorldAPI, session, owns)}
}

// NewWorld creates a World client bound to the stateless native bridge.
func NewWorld(configuration *osbtk.Configuration) *World {
	return NewWorldWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewWorldWithSession creates a World client sharing an existing bridge session.
func NewWorldWithSession(session *osbtk.ClientSession, owns bool) *World {
	return newWorldFromSession(session, owns)
}

// IsWorld reports whether `value` is a `*World` client.
func IsWorld(value any) bool {
	_, ok := value.(*World)
	return ok
}
