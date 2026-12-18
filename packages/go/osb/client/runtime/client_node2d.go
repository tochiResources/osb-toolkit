package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Node2d is the OsbClient high-level client.
type Node2d struct {
	*node2dBase
}

func newNode2dFromSession(session *osb.ClientSession, owns bool, values ...any) *Node2d {
	return &Node2d{node2dBase: newNode2dBase(session.API.Node2dAPI, session, owns, values...)}
}
func newNode2dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Node2d {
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
	return newNode2dFromSession(session, true, value)
}

// NewNode2d creates a Node2d client bound to a live native runtime.
func NewNode2d(options ...osbClientOptions.GeneratorOptions) *Node2d {
	return newNode2dWithValueOptions(nil, options...)
}

// NewNode2dWithValue creates a Node2d client bound to a runtime value.
func NewNode2dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Node2d {
	return newNode2dWithValueOptions(value, options...)
}

// NewNode2dWithSession creates a Node2d client sharing an existing bridge session.
func NewNode2dWithSession(session *osb.ClientSession, owns bool, values ...any) *Node2d {
	return newNode2dFromSession(session, owns, values...)
}

// IsNode2d reports whether `value` is a `*Node2d` client.
func IsNode2d(value any) bool {
	switch value.(type) {
	case *Node2d, *Sprite2d, *Line2d, *Triangle2d, *Mesh2d, *Animation2d, *Camera2d:
		return true
	default:
		return false
	}
}

// Value returns the bound runtime value model.
func (c *Node2d) Value() any {
	return c.value
}
