package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// World is the OsbClient high-level client.
type World struct {
	*worldBase
}

func newWorldFromSession(session *osb.ClientSession, owns bool, values ...any) *World {
	return &World{worldBase: newWorldBase(session.API.WorldAPI, session, owns, values...)}
}
func newWorldWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *World {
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
	return newWorldFromSession(session, true, value)
}

// NewWorld creates a World client bound to a live native runtime.
func NewWorld(options ...osbClientOptions.GeneratorOptions) *World {
	return newWorldWithValueOptions(nil, options...)
}

// NewWorldWithValue creates a World client bound to a runtime value.
func NewWorldWithValue(value any, options ...osbClientOptions.GeneratorOptions) *World {
	return newWorldWithValueOptions(value, options...)
}

// NewWorldWithSession creates a World client sharing an existing bridge session.
func NewWorldWithSession(session *osb.ClientSession, owns bool, values ...any) *World {
	return newWorldFromSession(session, owns, values...)
}

// IsWorld reports whether `value` is a `*World` client.
func IsWorld(value any) bool {
	switch value.(type) {
	case *World, *World2d, *World3d:
		return true
	default:
		return false
	}
}

// Value returns the bound runtime value model.
func (c *World) Value() any {
	return c.value
}
