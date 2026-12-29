package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Triangle3d is the OsbClient high-level client.
type Triangle3d struct {
	*triangle3dBase
}

func newTriangle3dFromSession(session *osb.ClientSession, owns bool, values ...any) *Triangle3d {
	return &Triangle3d{triangle3dBase: newTriangle3dBase(session.API.Triangle3dAPI, session, owns, values...)}
}
func newTriangle3dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Triangle3d {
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
	return newTriangle3dFromSession(session, true, value)
}

// NewTriangle3d creates a Triangle3d client bound to a live native runtime.
func NewTriangle3d(options ...osbClientOptions.GeneratorOptions) *Triangle3d {
	return newTriangle3dWithValueOptions(nil, options...)
}

// NewTriangle3dWithValue creates a Triangle3d client bound to a runtime value.
func NewTriangle3dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Triangle3d {
	return newTriangle3dWithValueOptions(value, options...)
}

// NewTriangle3dWithSession creates a Triangle3d client sharing an existing bridge session.
func NewTriangle3dWithSession(session *osb.ClientSession, owns bool, values ...any) *Triangle3d {
	return newTriangle3dFromSession(session, owns, values...)
}

// IsTriangle3d reports whether `value` is a `*Triangle3d` client.
func IsTriangle3d(value any) bool {
	_, ok := value.(*Triangle3d)
	return ok
}

// Value returns the bound runtime value model.
func (c *Triangle3d) Value() any {
	return c.value
}
