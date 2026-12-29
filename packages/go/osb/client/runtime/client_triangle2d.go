package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Triangle2d is the OsbClient high-level client.
type Triangle2d struct {
	*triangle2dBase
}

func newTriangle2dFromSession(session *osb.ClientSession, owns bool, values ...any) *Triangle2d {
	return &Triangle2d{triangle2dBase: newTriangle2dBase(session.API.Triangle2dAPI, session, owns, values...)}
}
func newTriangle2dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Triangle2d {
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
	return newTriangle2dFromSession(session, true, value)
}

// NewTriangle2d creates a Triangle2d client bound to a live native runtime.
func NewTriangle2d(options ...osbClientOptions.GeneratorOptions) *Triangle2d {
	return newTriangle2dWithValueOptions(nil, options...)
}

// NewTriangle2dWithValue creates a Triangle2d client bound to a runtime value.
func NewTriangle2dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Triangle2d {
	return newTriangle2dWithValueOptions(value, options...)
}

// NewTriangle2dWithSession creates a Triangle2d client sharing an existing bridge session.
func NewTriangle2dWithSession(session *osb.ClientSession, owns bool, values ...any) *Triangle2d {
	return newTriangle2dFromSession(session, owns, values...)
}

// IsTriangle2d reports whether `value` is a `*Triangle2d` client.
func IsTriangle2d(value any) bool {
	_, ok := value.(*Triangle2d)
	return ok
}

// Value returns the bound runtime value model.
func (c *Triangle2d) Value() any {
	return c.value
}
