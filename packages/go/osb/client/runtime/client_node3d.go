package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Node3d is the OsbClient high-level client.
type Node3d struct {
	*node3dBase
}

func newNode3dFromSession(session *osb.ClientSession, owns bool, values ...any) *Node3d {
	return &Node3d{node3dBase: newNode3dBase(session.API.Node3dAPI, session, owns, values...)}
}
func newNode3dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Node3d {
	var resolved osbClientOptions.GeneratorOptions
	if len(options) > 0 {
		resolved = options[0]
	}
	width, heightValue := 640.0, 480.0
	if resolved.Width != nil {
		width = *resolved.Width
	}
	if resolved.Height != nil {
		heightValue = *resolved.Height
	}
	session, _ := osb.NewRuntimeSession(resolved.Configuration, width, heightValue)
	if session == nil {
		return nil
	}
	return newNode3dFromSession(session, true, value)
}

// NewNode3d creates a Node3d client bound to a live native runtime.
func NewNode3d(options ...osbClientOptions.GeneratorOptions) *Node3d {
	return newNode3dWithValueOptions(nil, options...)
}

// NewNode3dWithValue creates a Node3d client bound to a runtime value.
func NewNode3dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Node3d {
	return newNode3dWithValueOptions(value, options...)
}

// NewNode3dWithSession creates a Node3d client sharing an existing bridge session.
func NewNode3dWithSession(session *osb.ClientSession, owns bool, values ...any) *Node3d {
	return newNode3dFromSession(session, owns, values...)
}

// IsNode3d reports whether `value` is a `*Node3d` client.
func IsNode3d(value any) bool {
	switch value.(type) {
	case *Node3d, *Sprite3d, *Line3d, *Triangle3d, *Mesh3d, *Animation3d, *Camera3d:
		return true
	default:
		return false
	}
}

// Value returns the bound runtime value model.
func (c *Node3d) Value() any {
	return c.value
}
