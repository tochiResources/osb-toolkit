package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Sprite2d is the OsbClient high-level client.
type Sprite2d struct {
	*sprite2dBase
}

func newSprite2dFromSession(session *osb.ClientSession, owns bool, values ...any) *Sprite2d {
	return &Sprite2d{sprite2dBase: newSprite2dBase(session.API.Sprite2dAPI, session, owns, values...)}
}
func newSprite2dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Sprite2d {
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
	return newSprite2dFromSession(session, true, value)
}

// NewSprite2d creates a Sprite2d client bound to a live native runtime.
func NewSprite2d(options ...osbClientOptions.GeneratorOptions) *Sprite2d {
	return newSprite2dWithValueOptions(nil, options...)
}

// NewSprite2dWithValue creates a Sprite2d client bound to a runtime value.
func NewSprite2dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Sprite2d {
	return newSprite2dWithValueOptions(value, options...)
}

// NewSprite2dWithSession creates a Sprite2d client sharing an existing bridge session.
func NewSprite2dWithSession(session *osb.ClientSession, owns bool, values ...any) *Sprite2d {
	return newSprite2dFromSession(session, owns, values...)
}

// IsSprite2d reports whether `value` is a `*Sprite2d` client.
func IsSprite2d(value any) bool {
	switch value.(type) {
	case *Sprite2d, *Line2d, *Triangle2d, *Mesh2d, *Animation2d:
		return true
	default:
		return false
	}
}

// Value returns the bound runtime value model.
func (c *Sprite2d) Value() any {
	return c.value
}
