package libraries

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Procedural is the OsbClient high-level client.
type Procedural struct {
	*proceduralBase
}

func newProceduralFromSession(session *osbtk.ClientSession, owns bool) *Procedural {
	return &Procedural{proceduralBase: newProceduralBase(session.API.ProceduralAPI, session, owns)}
}

// NewProcedural creates a Procedural client bound to the stateless native bridge.
func NewProcedural(configuration *osbtk.Configuration) *Procedural {
	return NewProceduralWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewProceduralWithSession creates a Procedural client sharing an existing bridge session.
func NewProceduralWithSession(session *osbtk.ClientSession, owns bool) *Procedural {
	return newProceduralFromSession(session, owns)
}

// IsProcedural reports whether `value` is a `*Procedural` client.
func IsProcedural(value any) bool {
	_, ok := value.(*Procedural)
	return ok
}
