package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Camera3d is the OsbClient high-level client.
type Camera3d struct {
	*camera3dBase
}

func newCamera3dFromSession(session *osb.ClientSession, owns bool, values ...any) *Camera3d {
	return &Camera3d{camera3dBase: newCamera3dBase(session.API.Camera3dAPI, session, owns, values...)}
}
func newCamera3dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Camera3d {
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
	return newCamera3dFromSession(session, true, value)
}

// NewCamera3d creates a Camera3d client bound to a live native runtime.
func NewCamera3d(options ...osbClientOptions.GeneratorOptions) *Camera3d {
	return newCamera3dWithValueOptions(nil, options...)
}

// NewCamera3dWithValue creates a Camera3d client bound to a runtime value.
func NewCamera3dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Camera3d {
	return newCamera3dWithValueOptions(value, options...)
}

// NewCamera3dWithSession creates a Camera3d client sharing an existing bridge session.
func NewCamera3dWithSession(session *osb.ClientSession, owns bool, values ...any) *Camera3d {
	return newCamera3dFromSession(session, owns, values...)
}

// IsCamera3d reports whether `value` is a `*Camera3d` client.
func IsCamera3d(value any) bool {
	_, ok := value.(*Camera3d)
	return ok
}

// Value returns the bound runtime value model.
func (c *Camera3d) Value() any {
	return c.value
}
