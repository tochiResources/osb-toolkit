package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Node2d is the OsbClient high-level client.
type Node2d struct {
	*node2dBase
}

func newNode2dFromSession(session *osbtk.ClientSession, owns bool) *Node2d {
	return &Node2d{node2dBase: newNode2dBase(session.API.Node2dAPI, session, owns)}
}

// NewNode2d creates a Node2d client bound to the stateless native bridge.
func NewNode2d(configuration *osbtk.Configuration) *Node2d {
	return NewNode2dWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewNode2dWithSession creates a Node2d client sharing an existing bridge session.
func NewNode2dWithSession(session *osbtk.ClientSession, owns bool) *Node2d {
	return newNode2dFromSession(session, owns)
}

// IsNode2d reports whether `value` is a `*Node2d` client.
func IsNode2d(value any) bool {
	_, ok := value.(*Node2d)
	return ok
}
