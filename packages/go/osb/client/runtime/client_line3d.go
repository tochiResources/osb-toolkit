package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Line3d is the OsbClient high-level client.
type Line3d struct {
	*line3dBase
}

func newLine3dFromSession(session *osb.ClientSession, owns bool, values ...any) *Line3d {
	return &Line3d{line3dBase: newLine3dBase(session.API.Line3dAPI, session, owns, values...)}
}
func newLine3dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Line3d {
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
	return newLine3dFromSession(session, true, value)
}

// NewLine3d creates a Line3d client bound to a live native runtime.
func NewLine3d(options ...osbClientOptions.GeneratorOptions) *Line3d {
	return newLine3dWithValueOptions(nil, options...)
}

// NewLine3dWithValue creates a Line3d client bound to a runtime value.
func NewLine3dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Line3d {
	return newLine3dWithValueOptions(value, options...)
}

// NewLine3dWithSession creates a Line3d client sharing an existing bridge session.
func NewLine3dWithSession(session *osb.ClientSession, owns bool, values ...any) *Line3d {
	return newLine3dFromSession(session, owns, values...)
}

// IsLine3d reports whether `value` is a `*Line3d` client.
func IsLine3d(value any) bool {
	_, ok := value.(*Line3d)
	return ok
}

// Value returns the bound runtime value model.
func (c *Line3d) Value() any {
	return c.value
}
