package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Line2d is the OsbClient high-level client.
type Line2d struct {
	*line2dBase
}

func newLine2dFromSession(session *osb.ClientSession, owns bool, values ...any) *Line2d {
	return &Line2d{line2dBase: newLine2dBase(session.API.Line2dAPI, session, owns, values...)}
}
func newLine2dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Line2d {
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
	return newLine2dFromSession(session, true, value)
}

// NewLine2d creates a Line2d client bound to a live native runtime.
func NewLine2d(options ...osbClientOptions.GeneratorOptions) *Line2d {
	return newLine2dWithValueOptions(nil, options...)
}

// NewLine2dWithValue creates a Line2d client bound to a runtime value.
func NewLine2dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Line2d {
	return newLine2dWithValueOptions(value, options...)
}

// NewLine2dWithSession creates a Line2d client sharing an existing bridge session.
func NewLine2dWithSession(session *osb.ClientSession, owns bool, values ...any) *Line2d {
	return newLine2dFromSession(session, owns, values...)
}

// IsLine2d reports whether `value` is a `*Line2d` client.
func IsLine2d(value any) bool {
	_, ok := value.(*Line2d)
	return ok
}

// Value returns the bound runtime value model.
func (c *Line2d) Value() any {
	return c.value
}
