package core

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Origin is the OsbClient high-level client.
type Origin struct {
	*originBase
}

func newOriginFromSession(session *osbtk.ClientSession, owns bool) *Origin {
	return &Origin{originBase: newOriginBase(session.API.OriginAPI, session, owns)}
}

// NewOrigin creates a Origin client bound to the stateless native bridge.
func NewOrigin(configuration *osbtk.Configuration) *Origin {
	return NewOriginWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewOriginWithSession creates a Origin client sharing an existing bridge session.
func NewOriginWithSession(session *osbtk.ClientSession, owns bool) *Origin {
	return newOriginFromSession(session, owns)
}

// IsOrigin reports whether `value` is a `*Origin` client.
func IsOrigin(value any) bool {
	_, ok := value.(*Origin)
	return ok
}
