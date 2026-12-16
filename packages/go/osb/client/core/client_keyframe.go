package core

// Keyframe is the static stateless OsbClient client.
type Keyframe struct {
	keyframeBase
}

// IsKeyframe reports whether `value` is a `*Keyframe` client.
func IsKeyframe(value any) bool {
	_, ok := value.(*Keyframe)
	return ok
}
