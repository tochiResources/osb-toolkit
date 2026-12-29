package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Object2d is the OsbClient high-level client.
type Object2d struct {
	*object2dBase
}

func newObject2dFromSession(session *osb.ClientSession, owns bool, values ...any) *Object2d {
	return &Object2d{object2dBase: newObject2dBase(session.API.Object2dAPI, session, owns, values...)}
}
func newObject2dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Object2d {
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
	return newObject2dFromSession(session, true, value)
}

// NewObject2d creates a Object2d client bound to a live native runtime.
func NewObject2d(options ...osbClientOptions.GeneratorOptions) *Object2d {
	return newObject2dWithValueOptions(nil, options...)
}

// NewObject2dWithValue creates a Object2d client bound to a runtime value.
func NewObject2dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Object2d {
	return newObject2dWithValueOptions(value, options...)
}

// NewObject2dWithSession creates a Object2d client sharing an existing bridge session.
func NewObject2dWithSession(session *osb.ClientSession, owns bool, values ...any) *Object2d {
	return newObject2dFromSession(session, owns, values...)
}

// IsObject2d reports whether `value` is a `*Object2d` client.
func IsObject2d(value any) bool {
	switch value.(type) {
	case *Object2d, *StoryboardObjectScene2d, *Node2d, *Sprite2d, *Line2d, *Triangle2d, *Mesh2d, *Animation2d, *Camera2d, *Scene2d:
		return true
	default:
		return false
	}
}

// Value returns the bound runtime value model.
func (c *Object2d) Value() any {
	return c.value
}
