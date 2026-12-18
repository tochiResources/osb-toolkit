package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Scene3d is the OsbClient high-level client.
type Scene3d struct {
	*scene3dBase
}

func newScene3dFromSession(session *osb.ClientSession, owns bool, values ...any) *Scene3d {
	return &Scene3d{scene3dBase: newScene3dBase(session.API.Scene3dAPI, session, owns, values...)}
}
func newScene3dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Scene3d {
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
	return newScene3dFromSession(session, true, value)
}

// NewScene3d creates a Scene3d client bound to a live native runtime.
func NewScene3d(options ...osbClientOptions.GeneratorOptions) *Scene3d {
	return newScene3dWithValueOptions(nil, options...)
}

// NewScene3dWithValue creates a Scene3d client bound to a runtime value.
func NewScene3dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Scene3d {
	return newScene3dWithValueOptions(value, options...)
}

// NewScene3dWithSession creates a Scene3d client sharing an existing bridge session.
func NewScene3dWithSession(session *osb.ClientSession, owns bool, values ...any) *Scene3d {
	return newScene3dFromSession(session, owns, values...)
}

// IsScene3d reports whether `value` is a `*Scene3d` client.
func IsScene3d(value any) bool {
	_, ok := value.(*Scene3d)
	return ok
}

// Value returns the bound runtime value model.
func (c *Scene3d) Value() any {
	return c.value
}
