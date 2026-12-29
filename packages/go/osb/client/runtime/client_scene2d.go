package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Scene2d is the OsbClient high-level client.
type Scene2d struct {
	*scene2dBase
}

func newScene2dFromSession(session *osb.ClientSession, owns bool, values ...any) *Scene2d {
	return &Scene2d{scene2dBase: newScene2dBase(session.API.Scene2dAPI, session, owns, values...)}
}
func newScene2dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Scene2d {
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
	return newScene2dFromSession(session, true, value)
}

// NewScene2d creates a Scene2d client bound to a live native runtime.
func NewScene2d(options ...osbClientOptions.GeneratorOptions) *Scene2d {
	return newScene2dWithValueOptions(nil, options...)
}

// NewScene2dWithValue creates a Scene2d client bound to a runtime value.
func NewScene2dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Scene2d {
	return newScene2dWithValueOptions(value, options...)
}

// NewScene2dWithSession creates a Scene2d client sharing an existing bridge session.
func NewScene2dWithSession(session *osb.ClientSession, owns bool, values ...any) *Scene2d {
	return newScene2dFromSession(session, owns, values...)
}

// IsScene2d reports whether `value` is a `*Scene2d` client.
func IsScene2d(value any) bool {
	_, ok := value.(*Scene2d)
	return ok
}

// Value returns the bound runtime value model.
func (c *Scene2d) Value() any {
	return c.value
}
