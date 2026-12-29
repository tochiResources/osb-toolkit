package libraries

// TimelineContext is the static stateless OsbClient client.
type TimelineContext struct {
	timelineContextBase
}

// IsTimelineContext reports whether `value` is a `*TimelineContext` client.
func IsTimelineContext(value any) bool {
	_, ok := value.(*TimelineContext)
	return ok
}
