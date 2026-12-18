package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// StoryboardObjectScene3d is the OsbClient high-level client.
type StoryboardObjectScene3d struct {
	*storyboardObjectScene3dBase
}

func newStoryboardObjectScene3dFromSession(session *osb.ClientSession, owns bool, values ...any) *StoryboardObjectScene3d {
	return &StoryboardObjectScene3d{storyboardObjectScene3dBase: newStoryboardObjectScene3dBase(session.API.StoryboardObjectScene3dAPI, session, owns, values...)}
}
func newStoryboardObjectScene3dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *StoryboardObjectScene3d {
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
	return newStoryboardObjectScene3dFromSession(session, true, value)
}

// NewStoryboardObjectScene3d creates a StoryboardObjectScene3d client bound to a live native runtime.
func NewStoryboardObjectScene3d(options ...osbClientOptions.GeneratorOptions) *StoryboardObjectScene3d {
	return newStoryboardObjectScene3dWithValueOptions(nil, options...)
}

// NewStoryboardObjectScene3dWithValue creates a StoryboardObjectScene3d client bound to a runtime value.
func NewStoryboardObjectScene3dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *StoryboardObjectScene3d {
	return newStoryboardObjectScene3dWithValueOptions(value, options...)
}

// NewStoryboardObjectScene3dWithSession creates a StoryboardObjectScene3d client sharing an existing bridge session.
func NewStoryboardObjectScene3dWithSession(session *osb.ClientSession, owns bool, values ...any) *StoryboardObjectScene3d {
	return newStoryboardObjectScene3dFromSession(session, owns, values...)
}

// IsStoryboardObjectScene3d reports whether `value` is a `*StoryboardObjectScene3d` client.
func IsStoryboardObjectScene3d(value any) bool {
	switch value.(type) {
	case *StoryboardObjectScene3d, *Scene3d:
		return true
	default:
		return false
	}
}

// Value returns the bound runtime value model.
func (c *StoryboardObjectScene3d) Value() any {
	return c.value
}
