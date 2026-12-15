package core

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Easing is the OsbClient high-level client.
type Easing struct {
	*easingBase
}

func newEasingFromSession(session *osbtk.ClientSession, owns bool) *Easing {
	return &Easing{easingBase: newEasingBase(session.API.EasingAPI, session, owns)}
}

// NewEasing creates a Easing client bound to the stateless native bridge.
func NewEasing(configuration *osbtk.Configuration) *Easing {
	return NewEasingWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewEasingWithSession creates a Easing client sharing an existing bridge session.
func NewEasingWithSession(session *osbtk.ClientSession, owns bool) *Easing {
	return newEasingFromSession(session, owns)
}

// IsEasing reports whether `value` is a `*Easing` client.
func IsEasing(value any) bool {
	_, ok := value.(*Easing)
	return ok
}
