package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Layer2d is the OsbClient high-level client.
type Layer2d struct {
	*layer2dBase
}

func newLayer2dFromSession(session *osb.ClientSession, owns bool, values ...any) *Layer2d {
	return &Layer2d{layer2dBase: newLayer2dBase(session.API.Layer2dAPI, session, owns, values...)}
}
func newLayer2dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Layer2d {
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
	return newLayer2dFromSession(session, true, value)
}

// NewLayer2d creates a Layer2d client bound to a live native runtime.
func NewLayer2d(options ...osbClientOptions.GeneratorOptions) *Layer2d {
	return newLayer2dWithValueOptions(nil, options...)
}

// NewLayer2dWithValue creates a Layer2d client bound to a runtime value.
func NewLayer2dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Layer2d {
	return newLayer2dWithValueOptions(value, options...)
}

// NewLayer2dWithSession creates a Layer2d client sharing an existing bridge session.
func NewLayer2dWithSession(session *osb.ClientSession, owns bool, values ...any) *Layer2d {
	return newLayer2dFromSession(session, owns, values...)
}

// IsLayer2d reports whether `value` is a `*Layer2d` client.
func IsLayer2d(value any) bool {
	switch value.(type) {
	case *Layer2d, *EffectLayer2d:
		return true
	default:
		return false
	}
}

// Value returns the bound runtime value model.
func (c *Layer2d) Value() any {
	return c.value
}
