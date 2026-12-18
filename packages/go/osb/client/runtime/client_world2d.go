package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// World2d is the OsbClient high-level client.
type World2d struct {
	*world2dBase
}

func newWorld2dFromSession(session *osb.ClientSession, owns bool, values ...any) *World2d {
	return &World2d{world2dBase: newWorld2dBase(session.API.World2dAPI, session, owns, values...)}
}
func newWorld2dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *World2d {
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
	return newWorld2dFromSession(session, true, value)
}

// NewWorld2d creates a World2d client bound to a live native runtime.
func NewWorld2d(options ...osbClientOptions.GeneratorOptions) *World2d {
	return newWorld2dWithValueOptions(nil, options...)
}

// NewWorld2dWithValue creates a World2d client bound to a runtime value.
func NewWorld2dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *World2d {
	return newWorld2dWithValueOptions(value, options...)
}

// NewWorld2dWithSession creates a World2d client sharing an existing bridge session.
func NewWorld2dWithSession(session *osb.ClientSession, owns bool, values ...any) *World2d {
	return newWorld2dFromSession(session, owns, values...)
}

// IsWorld2d reports whether `value` is a `*World2d` client.
func IsWorld2d(value any) bool {
	_, ok := value.(*World2d)
	return ok
}

// Value returns the bound runtime value model.
func (c *World2d) Value() any {
	return c.value
}
