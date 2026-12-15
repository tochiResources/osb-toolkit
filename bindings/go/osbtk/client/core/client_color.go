package core

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Color is the OsbClient high-level client.
type Color struct {
	*colorBase
}

func newColorFromSession(session *osbtk.ClientSession, owns bool) *Color {
	return &Color{colorBase: newColorBase(session.API.ColorAPI, session, owns)}
}

// NewColor creates a Color client bound to the stateless native bridge.
func NewColor(configuration *osbtk.Configuration) *Color {
	return NewColorWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewColorWithSession creates a Color client sharing an existing bridge session.
func NewColorWithSession(session *osbtk.ClientSession, owns bool) *Color {
	return newColorFromSession(session, owns)
}

// IsColor reports whether `value` is a `*Color` client.
func IsColor(value any) bool {
	_, ok := value.(*Color)
	return ok
}
