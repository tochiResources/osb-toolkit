package core

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Timeline is the OsbClient high-level client.
type Timeline struct {
	*timelineBase
}

func newTimelineFromSession(session *osbtk.ClientSession, owns bool) *Timeline {
	return &Timeline{timelineBase: newTimelineBase(session.API.TimelineAPI, session, owns)}
}

// NewTimeline creates a Timeline client bound to the stateless native bridge.
func NewTimeline(configuration *osbtk.Configuration) *Timeline {
	return NewTimelineWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewTimelineWithSession creates a Timeline client sharing an existing bridge session.
func NewTimelineWithSession(session *osbtk.ClientSession, owns bool) *Timeline {
	return newTimelineFromSession(session, owns)
}

// IsTimeline reports whether `value` is a `*Timeline` client.
func IsTimeline(value any) bool {
	_, ok := value.(*Timeline)
	return ok
}
