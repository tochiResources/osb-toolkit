package libraries

// TransitionEffects is the static stateless OsbClient client.
type TransitionEffects struct {
	transitionEffectsBase
}

// IsTransitionEffects reports whether `value` is a `*TransitionEffects` client.
func IsTransitionEffects(value any) bool {
	_, ok := value.(*TransitionEffects)
	return ok
}
