package core

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Core is the OsbClient high-level client.
type Core struct {
	*coreBase
}

func newCoreFromSession(session *osbtk.ClientSession, owns bool) *Core {
	return &Core{coreBase: newCoreBase(session.API.CoreAPI, session, owns)}
}

// NewCore creates a Core client bound to the stateless native bridge.
func NewCore(configuration *osbtk.Configuration) *Core {
	return NewCoreWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewCoreWithSession creates a Core client sharing an existing bridge session.
func NewCoreWithSession(session *osbtk.ClientSession, owns bool) *Core {
	return newCoreFromSession(session, owns)
}

// IsCore reports whether `value` is a `*Core` client.
func IsCore(value any) bool {
	_, ok := value.(*Core)
	return ok
}
