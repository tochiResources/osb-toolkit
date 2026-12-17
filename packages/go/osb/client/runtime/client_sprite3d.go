package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Sprite3d is the OsbClient high-level client.
type Sprite3d struct {
	*sprite3dBase
}

func newSprite3dFromSession(session *osb.ClientSession, owns bool, values ...any) *Sprite3d {
	return &Sprite3d{sprite3dBase: newSprite3dBase(session.API.Sprite3dAPI, session, owns, values...)}
}
func newSprite3dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Sprite3d {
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
	return newSprite3dFromSession(session, true, value)
}

// NewSprite3d creates a Sprite3d client bound to a live native runtime.
func NewSprite3d(options ...osbClientOptions.GeneratorOptions) *Sprite3d {
	return newSprite3dWithValueOptions(nil, options...)
}

// NewSprite3dWithValue creates a Sprite3d client bound to a runtime value.
func NewSprite3dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Sprite3d {
	return newSprite3dWithValueOptions(value, options...)
}

// NewSprite3dWithSession creates a Sprite3d client sharing an existing bridge session.
func NewSprite3dWithSession(session *osb.ClientSession, owns bool, values ...any) *Sprite3d {
	return newSprite3dFromSession(session, owns, values...)
}

// IsSprite3d reports whether `value` is a `*Sprite3d` client.
func IsSprite3d(value any) bool {
	switch value.(type) {
	case *Sprite3d, *Line3d, *Triangle3d, *Mesh3d, *Animation3d:
		return true
	default:
		return false
	}
}

// Value returns the bound runtime value model.
func (c *Sprite3d) Value() any {
	return c.value
}
