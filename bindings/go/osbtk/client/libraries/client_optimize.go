package libraries

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Optimize is the OsbClient high-level client.
type Optimize struct {
	*optimizeBase
}

func newOptimizeFromSession(session *osbtk.ClientSession, owns bool) *Optimize {
	return &Optimize{optimizeBase: newOptimizeBase(session.API.OptimizeAPI, session, owns)}
}

// NewOptimize creates a Optimize client bound to the stateless native bridge.
func NewOptimize(configuration *osbtk.Configuration) *Optimize {
	return NewOptimizeWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewOptimizeWithSession creates a Optimize client sharing an existing bridge session.
func NewOptimizeWithSession(session *osbtk.ClientSession, owns bool) *Optimize {
	return newOptimizeFromSession(session, owns)
}

// IsOptimize reports whether `value` is a `*Optimize` client.
func IsOptimize(value any) bool {
	_, ok := value.(*Optimize)
	return ok
}
