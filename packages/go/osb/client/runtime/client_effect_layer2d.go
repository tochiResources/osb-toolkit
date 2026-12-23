package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// EffectLayer2d is the OsbClient high-level client.
type EffectLayer2d struct {
	*effectLayer2dBase
}

func newEffectLayer2dFromSession(session *osb.ClientSession, owns bool, values ...any) *EffectLayer2d {
	return &EffectLayer2d{effectLayer2dBase: newEffectLayer2dBase(session.API.EffectLayer2dAPI, session, owns, values...)}
}
func newEffectLayer2dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *EffectLayer2d {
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
	return newEffectLayer2dFromSession(session, true, value)
}

// NewEffectLayer2d creates a EffectLayer2d client bound to a live native runtime.
func NewEffectLayer2d(options ...osbClientOptions.GeneratorOptions) *EffectLayer2d {
	return newEffectLayer2dWithValueOptions(nil, options...)
}

// NewEffectLayer2dWithValue creates a EffectLayer2d client bound to a runtime value.
func NewEffectLayer2dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *EffectLayer2d {
	return newEffectLayer2dWithValueOptions(value, options...)
}

// NewEffectLayer2dWithSession creates a EffectLayer2d client sharing an existing bridge session.
func NewEffectLayer2dWithSession(session *osb.ClientSession, owns bool, values ...any) *EffectLayer2d {
	return newEffectLayer2dFromSession(session, owns, values...)
}

// IsEffectLayer2d reports whether `value` is a `*EffectLayer2d` client.
func IsEffectLayer2d(value any) bool {
	_, ok := value.(*EffectLayer2d)
	return ok
}

// Value returns the bound runtime value model.
func (c *EffectLayer2d) Value() any {
	return c.value
}
