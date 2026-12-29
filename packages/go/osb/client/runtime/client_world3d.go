package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// World3d is the OsbClient high-level client.
type World3d struct {
	*world3dBase
}

func newWorld3dFromSession(session *osb.ClientSession, owns bool, values ...any) *World3d {
	return &World3d{world3dBase: newWorld3dBase(session.API.World3dAPI, session, owns, values...)}
}
func newWorld3dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *World3d {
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
	return newWorld3dFromSession(session, true, value)
}

// NewWorld3d creates a World3d client bound to a live native runtime.
func NewWorld3d(options ...osbClientOptions.GeneratorOptions) *World3d {
	return newWorld3dWithValueOptions(nil, options...)
}

// NewWorld3dWithValue creates a World3d client bound to a runtime value.
func NewWorld3dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *World3d {
	return newWorld3dWithValueOptions(value, options...)
}

// NewWorld3dWithSession creates a World3d client sharing an existing bridge session.
func NewWorld3dWithSession(session *osb.ClientSession, owns bool, values ...any) *World3d {
	return newWorld3dFromSession(session, owns, values...)
}

// IsWorld3d reports whether `value` is a `*World3d` client.
func IsWorld3d(value any) bool {
	_, ok := value.(*World3d)
	return ok
}

// Value returns the bound runtime value model.
func (c *World3d) Value() any {
	return c.value
}
