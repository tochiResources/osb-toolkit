package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// StoryboardObjectScene2d is the OsbClient high-level client.
type StoryboardObjectScene2d struct {
	*storyboardObjectScene2dBase
}

func newStoryboardObjectScene2dFromSession(session *osb.ClientSession, owns bool, values ...any) *StoryboardObjectScene2d {
	return &StoryboardObjectScene2d{storyboardObjectScene2dBase: newStoryboardObjectScene2dBase(session.API.StoryboardObjectScene2dAPI, session, owns, values...)}
}
func newStoryboardObjectScene2dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *StoryboardObjectScene2d {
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
	return newStoryboardObjectScene2dFromSession(session, true, value)
}

// NewStoryboardObjectScene2d creates a StoryboardObjectScene2d client bound to a live native runtime.
func NewStoryboardObjectScene2d(options ...osbClientOptions.GeneratorOptions) *StoryboardObjectScene2d {
	return newStoryboardObjectScene2dWithValueOptions(nil, options...)
}

// NewStoryboardObjectScene2dWithValue creates a StoryboardObjectScene2d client bound to a runtime value.
func NewStoryboardObjectScene2dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *StoryboardObjectScene2d {
	return newStoryboardObjectScene2dWithValueOptions(value, options...)
}

// NewStoryboardObjectScene2dWithSession creates a StoryboardObjectScene2d client sharing an existing bridge session.
func NewStoryboardObjectScene2dWithSession(session *osb.ClientSession, owns bool, values ...any) *StoryboardObjectScene2d {
	return newStoryboardObjectScene2dFromSession(session, owns, values...)
}

// IsStoryboardObjectScene2d reports whether `value` is a `*StoryboardObjectScene2d` client.
func IsStoryboardObjectScene2d(value any) bool {
	switch value.(type) {
	case *StoryboardObjectScene2d, *Scene2d:
		return true
	default:
		return false
	}
}

// Value returns the bound runtime value model.
func (c *StoryboardObjectScene2d) Value() any {
	return c.value
}
