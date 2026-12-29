package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Beatmap is the OsbClient high-level client.
type Beatmap struct {
	*beatmapBase
}

func newBeatmapFromSession(session *osb.ClientSession, owns bool, values ...any) *Beatmap {
	return &Beatmap{beatmapBase: newBeatmapBase(session.API.BeatmapAPI, session, owns, values...)}
}
func newBeatmapWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Beatmap {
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
	return newBeatmapFromSession(session, true, value)
}

// NewBeatmap creates a Beatmap client bound to a live native runtime.
func NewBeatmap(options ...osbClientOptions.GeneratorOptions) *Beatmap {
	return newBeatmapWithValueOptions(nil, options...)
}

// NewBeatmapWithValue creates a Beatmap client bound to a runtime value.
func NewBeatmapWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Beatmap {
	return newBeatmapWithValueOptions(value, options...)
}

// NewBeatmapWithSession creates a Beatmap client sharing an existing bridge session.
func NewBeatmapWithSession(session *osb.ClientSession, owns bool, values ...any) *Beatmap {
	return newBeatmapFromSession(session, owns, values...)
}

// IsBeatmap reports whether `value` is a `*Beatmap` client.
func IsBeatmap(value any) bool {
	_, ok := value.(*Beatmap)
	return ok
}

// Value returns the bound runtime value model.
func (c *Beatmap) Value() any {
	return c.value
}
