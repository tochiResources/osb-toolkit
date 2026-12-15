package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Node3d is the OsbClient high-level client.
type Node3d struct {
	*node3dBase
}

func newNode3dFromSession(session *osbtk.ClientSession, owns bool) *Node3d {
	return &Node3d{node3dBase: newNode3dBase(session.API.Node3dAPI, session, owns)}
}

// NewNode3d creates a Node3d client bound to the stateless native bridge.
func NewNode3d(configuration *osbtk.Configuration) *Node3d {
	return NewNode3dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewNode3dWithSession creates a Node3d client sharing an existing bridge session.
func NewNode3dWithSession(session *osbtk.ClientSession, owns bool) *Node3d {
	return newNode3dFromSession(session, owns)
}

// IsNode3d reports whether `value` is a `*Node3d` client.
func IsNode3d(value any) bool {
	_, ok := value.(*Node3d)
	return ok
}
