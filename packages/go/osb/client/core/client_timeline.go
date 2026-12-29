package core

// Timeline is the static stateless OsbClient client.
type Timeline struct {
	timelineBase
}

// IsTimeline reports whether `value` is a `*Timeline` client.
func IsTimeline(value any) bool {
	_, ok := value.(*Timeline)
	return ok
}
