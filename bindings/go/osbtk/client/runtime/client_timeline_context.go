package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// TimelineContext is the OsbClient high-level client.
type TimelineContext struct {
	*timelineContextBase
}

func newTimelineContextFromSession(session *osbtk.ClientSession, owns bool) *TimelineContext {
	return &TimelineContext{timelineContextBase: newTimelineContextBase(session.API.TimelineContextAPI, session, owns)}
}

// NewTimelineContext creates a TimelineContext client bound to the stateless native bridge.
func NewTimelineContext(configuration *osbtk.Configuration) *TimelineContext {
	return NewTimelineContextWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewTimelineContextWithSession creates a TimelineContext client sharing an existing bridge session.
func NewTimelineContextWithSession(session *osbtk.ClientSession, owns bool) *TimelineContext {
	return newTimelineContextFromSession(session, owns)
}

// IsTimelineContext reports whether `value` is a `*TimelineContext` client.
func IsTimelineContext(value any) bool {
	_, ok := value.(*TimelineContext)
	return ok
}
