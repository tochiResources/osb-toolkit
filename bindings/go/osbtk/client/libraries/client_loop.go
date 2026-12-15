package libraries

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Loop is the OsbClient high-level client.
type Loop struct {
	*loopBase
}

func newLoopFromSession(session *osbtk.ClientSession, owns bool) *Loop {
	return &Loop{loopBase: newLoopBase(session.API.LoopAPI, session, owns)}
}

// NewLoop creates a Loop client bound to the stateless native bridge.
func NewLoop(configuration *osbtk.Configuration) *Loop {
	return NewLoopWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewLoopWithSession creates a Loop client sharing an existing bridge session.
func NewLoopWithSession(session *osbtk.ClientSession, owns bool) *Loop {
	return newLoopFromSession(session, owns)
}

// IsLoop reports whether `value` is a `*Loop` client.
func IsLoop(value any) bool {
	_, ok := value.(*Loop)
	return ok
}
