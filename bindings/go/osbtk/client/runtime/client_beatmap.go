package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Beatmap is the OsbClient high-level client.
type Beatmap struct {
	*beatmapBase
}

func newBeatmapFromSession(session *osbtk.ClientSession, owns bool) *Beatmap {
	return &Beatmap{beatmapBase: newBeatmapBase(session.API.BeatmapAPI, session, owns)}
}

// NewBeatmap creates a Beatmap client bound to the stateless native bridge.
func NewBeatmap(configuration *osbtk.Configuration) *Beatmap {
	return NewBeatmapWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewBeatmapWithSession creates a Beatmap client sharing an existing bridge session.
func NewBeatmapWithSession(session *osbtk.ClientSession, owns bool) *Beatmap {
	return newBeatmapFromSession(session, owns)
}

// IsBeatmap reports whether `value` is a `*Beatmap` client.
func IsBeatmap(value any) bool {
	_, ok := value.(*Beatmap)
	return ok
}
