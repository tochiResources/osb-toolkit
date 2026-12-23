package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Layer3d is the OsbClient high-level client.
type Layer3d struct {
	*layer3dBase
}

func newLayer3dFromSession(session *osb.ClientSession, owns bool, values ...any) *Layer3d {
	return &Layer3d{layer3dBase: newLayer3dBase(session.API.Layer3dAPI, session, owns, values...)}
}
func newLayer3dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Layer3d {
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
	return newLayer3dFromSession(session, true, value)
}

// NewLayer3d creates a Layer3d client bound to a live native runtime.
func NewLayer3d(options ...osbClientOptions.GeneratorOptions) *Layer3d {
	return newLayer3dWithValueOptions(nil, options...)
}

// NewLayer3dWithValue creates a Layer3d client bound to a runtime value.
func NewLayer3dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Layer3d {
	return newLayer3dWithValueOptions(value, options...)
}

// NewLayer3dWithSession creates a Layer3d client sharing an existing bridge session.
func NewLayer3dWithSession(session *osb.ClientSession, owns bool, values ...any) *Layer3d {
	return newLayer3dFromSession(session, owns, values...)
}

// IsLayer3d reports whether `value` is a `*Layer3d` client.
func IsLayer3d(value any) bool {
	switch value.(type) {
	case *Layer3d, *EffectLayer3d:
		return true
	default:
		return false
	}
}

// Value returns the bound runtime value model.
func (c *Layer3d) Value() any {
	return c.value
}
