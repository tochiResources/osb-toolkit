package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Camera2d is the OsbClient high-level client.
type Camera2d struct {
	*camera2dBase
}

func newCamera2dFromSession(session *osb.ClientSession, owns bool, values ...any) *Camera2d {
	return &Camera2d{camera2dBase: newCamera2dBase(session.API.Camera2dAPI, session, owns, values...)}
}
func newCamera2dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Camera2d {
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
	return newCamera2dFromSession(session, true, value)
}

// NewCamera2d creates a Camera2d client bound to a live native runtime.
func NewCamera2d(options ...osbClientOptions.GeneratorOptions) *Camera2d {
	return newCamera2dWithValueOptions(nil, options...)
}

// NewCamera2dWithValue creates a Camera2d client bound to a runtime value.
func NewCamera2dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Camera2d {
	return newCamera2dWithValueOptions(value, options...)
}

// NewCamera2dWithSession creates a Camera2d client sharing an existing bridge session.
func NewCamera2dWithSession(session *osb.ClientSession, owns bool, values ...any) *Camera2d {
	return newCamera2dFromSession(session, owns, values...)
}

// IsCamera2d reports whether `value` is a `*Camera2d` client.
func IsCamera2d(value any) bool {
	_, ok := value.(*Camera2d)
	return ok
}

// Value returns the bound runtime value model.
func (c *Camera2d) Value() any {
	return c.value
}
