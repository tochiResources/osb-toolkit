package libraries

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Media is the OsbClient high-level client.
type Media struct {
	*mediaBase
}

func newMediaFromSession(session *osbtk.ClientSession, owns bool) *Media {
	return &Media{mediaBase: newMediaBase(session.API.MediaAPI, session, owns)}
}

// NewMedia creates a Media client bound to the stateless native bridge.
func NewMedia(configuration *osbtk.Configuration) *Media {
	return NewMediaWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewMediaWithSession creates a Media client sharing an existing bridge session.
func NewMediaWithSession(session *osbtk.ClientSession, owns bool) *Media {
	return newMediaFromSession(session, owns)
}

// IsMedia reports whether `value` is a `*Media` client.
func IsMedia(value any) bool {
	_, ok := value.(*Media)
	return ok
}
