package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Object3d is the OsbClient high-level client.
type Object3d struct {
	*object3dBase
}

func newObject3dFromSession(session *osbtk.ClientSession, owns bool) *Object3d {
	return &Object3d{object3dBase: newObject3dBase(session.API.Object3dAPI, session, owns)}
}

// NewObject3d creates a Object3d client bound to the stateless native bridge.
func NewObject3d(configuration *osbtk.Configuration) *Object3d {
	return NewObject3dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewObject3dWithSession creates a Object3d client sharing an existing bridge session.
func NewObject3dWithSession(session *osbtk.ClientSession, owns bool) *Object3d {
	return newObject3dFromSession(session, owns)
}

// IsObject3d reports whether `value` is a `*Object3d` client.
func IsObject3d(value any) bool {
	_, ok := value.(*Object3d)
	return ok
}
