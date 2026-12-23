package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// EffectLayer3d is the OsbClient high-level client.
type EffectLayer3d struct {
	*effectLayer3dBase
}

func newEffectLayer3dFromSession(session *osb.ClientSession, owns bool, values ...any) *EffectLayer3d {
	return &EffectLayer3d{effectLayer3dBase: newEffectLayer3dBase(session.API.EffectLayer3dAPI, session, owns, values...)}
}
func newEffectLayer3dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *EffectLayer3d {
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
	return newEffectLayer3dFromSession(session, true, value)
}

// NewEffectLayer3d creates a EffectLayer3d client bound to a live native runtime.
func NewEffectLayer3d(options ...osbClientOptions.GeneratorOptions) *EffectLayer3d {
	return newEffectLayer3dWithValueOptions(nil, options...)
}

// NewEffectLayer3dWithValue creates a EffectLayer3d client bound to a runtime value.
func NewEffectLayer3dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *EffectLayer3d {
	return newEffectLayer3dWithValueOptions(value, options...)
}

// NewEffectLayer3dWithSession creates a EffectLayer3d client sharing an existing bridge session.
func NewEffectLayer3dWithSession(session *osb.ClientSession, owns bool, values ...any) *EffectLayer3d {
	return newEffectLayer3dFromSession(session, owns, values...)
}

// IsEffectLayer3d reports whether `value` is a `*EffectLayer3d` client.
func IsEffectLayer3d(value any) bool {
	_, ok := value.(*EffectLayer3d)
	return ok
}

// Value returns the bound runtime value model.
func (c *EffectLayer3d) Value() any {
	return c.value
}
