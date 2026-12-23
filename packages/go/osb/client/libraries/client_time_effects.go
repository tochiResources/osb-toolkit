package libraries

// TimeEffects is the static stateless OsbClient client.
type TimeEffects struct {
	timeEffectsBase
}

// IsTimeEffects reports whether `value` is a `*TimeEffects` client.
func IsTimeEffects(value any) bool {
	_, ok := value.(*TimeEffects)
	return ok
}
