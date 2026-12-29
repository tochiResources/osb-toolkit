package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Animation3d is the OsbClient high-level client.
type Animation3d struct {
	*animation3dBase
}

func newAnimation3dFromSession(session *osb.ClientSession, owns bool, values ...any) *Animation3d {
	return &Animation3d{animation3dBase: newAnimation3dBase(session.API.Animation3dAPI, session, owns, values...)}
}
func newAnimation3dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Animation3d {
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
	return newAnimation3dFromSession(session, true, value)
}

// NewAnimation3d creates a Animation3d client bound to a live native runtime.
func NewAnimation3d(options ...osbClientOptions.GeneratorOptions) *Animation3d {
	return newAnimation3dWithValueOptions(nil, options...)
}

// NewAnimation3dWithValue creates a Animation3d client bound to a runtime value.
func NewAnimation3dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Animation3d {
	return newAnimation3dWithValueOptions(value, options...)
}

// NewAnimation3dWithSession creates a Animation3d client sharing an existing bridge session.
func NewAnimation3dWithSession(session *osb.ClientSession, owns bool, values ...any) *Animation3d {
	return newAnimation3dFromSession(session, owns, values...)
}

// IsAnimation3d reports whether `value` is a `*Animation3d` client.
func IsAnimation3d(value any) bool {
	_, ok := value.(*Animation3d)
	return ok
}

// Value returns the bound runtime value model.
func (c *Animation3d) Value() any {
	return c.value
}
