package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// StoryboardObjectGenerator is the OsbClient high-level client.
type StoryboardObjectGenerator struct {
	*storyboardObjectGeneratorBase
}

func newStoryboardObjectGeneratorFromSession(session *osb.ClientSession, owns bool, values ...any) *StoryboardObjectGenerator {
	return &StoryboardObjectGenerator{storyboardObjectGeneratorBase: newStoryboardObjectGeneratorBase(session.API.StoryboardObjectGeneratorAPI, session, owns, values...)}
}
func newStoryboardObjectGeneratorWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *StoryboardObjectGenerator {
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
	return newStoryboardObjectGeneratorFromSession(session, true, value)
}

// NewStoryboardObjectGenerator creates a StoryboardObjectGenerator client bound to a live native runtime.
func NewStoryboardObjectGenerator(options ...osbClientOptions.GeneratorOptions) *StoryboardObjectGenerator {
	return newStoryboardObjectGeneratorWithValueOptions(nil, options...)
}

// NewStoryboardObjectGeneratorWithValue creates a StoryboardObjectGenerator client bound to a runtime value.
func NewStoryboardObjectGeneratorWithValue(value any, options ...osbClientOptions.GeneratorOptions) *StoryboardObjectGenerator {
	return newStoryboardObjectGeneratorWithValueOptions(value, options...)
}

// NewStoryboardObjectGeneratorWithSession creates a StoryboardObjectGenerator client sharing an existing bridge session.
func NewStoryboardObjectGeneratorWithSession(session *osb.ClientSession, owns bool, values ...any) *StoryboardObjectGenerator {
	return newStoryboardObjectGeneratorFromSession(session, owns, values...)
}

// IsStoryboardObjectGenerator reports whether `value` is a `*StoryboardObjectGenerator` client.
func IsStoryboardObjectGenerator(value any) bool {
	switch value.(type) {
	case *StoryboardObjectGenerator, *World, *World2d, *World3d:
		return true
	default:
		return false
	}
}

// Value returns the bound runtime value model.
func (c *StoryboardObjectGenerator) Value() any {
	return c.value
}
