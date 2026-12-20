package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Animation2d is the OsbClient high-level client.
type Animation2d struct {
	*animation2dBase
}

func newAnimation2dFromSession(session *osb.ClientSession, owns bool, values ...any) *Animation2d {
	return &Animation2d{animation2dBase: newAnimation2dBase(session.API.Animation2dAPI, session, owns, values...)}
}
func newAnimation2dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Animation2d {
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
	return newAnimation2dFromSession(session, true, value)
}

// NewAnimation2d creates a Animation2d client bound to a live native runtime.
func NewAnimation2d(options ...osbClientOptions.GeneratorOptions) *Animation2d {
	return newAnimation2dWithValueOptions(nil, options...)
}

// NewAnimation2dWithValue creates a Animation2d client bound to a runtime value.
func NewAnimation2dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Animation2d {
	return newAnimation2dWithValueOptions(value, options...)
}

// NewAnimation2dWithSession creates a Animation2d client sharing an existing bridge session.
func NewAnimation2dWithSession(session *osb.ClientSession, owns bool, values ...any) *Animation2d {
	return newAnimation2dFromSession(session, owns, values...)
}

// IsAnimation2d reports whether `value` is a `*Animation2d` client.
func IsAnimation2d(value any) bool {
	_, ok := value.(*Animation2d)
	return ok
}

// Value returns the bound runtime value model.
func (c *Animation2d) Value() any {
	return c.value
}
