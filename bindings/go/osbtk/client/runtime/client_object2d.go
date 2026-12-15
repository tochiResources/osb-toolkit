package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Object2d is the OsbClient high-level client.
type Object2d struct {
	*object2dBase
}

func newObject2dFromSession(session *osbtk.ClientSession, owns bool) *Object2d {
	return &Object2d{object2dBase: newObject2dBase(session.API.Object2dAPI, session, owns)}
}

// NewObject2d creates a Object2d client bound to the stateless native bridge.
func NewObject2d(configuration *osbtk.Configuration) *Object2d {
	return NewObject2dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewObject2dWithSession creates a Object2d client sharing an existing bridge session.
func NewObject2dWithSession(session *osbtk.ClientSession, owns bool) *Object2d {
	return newObject2dFromSession(session, owns)
}

// IsObject2d reports whether `value` is a `*Object2d` client.
func IsObject2d(value any) bool {
	_, ok := value.(*Object2d)
	return ok
}
