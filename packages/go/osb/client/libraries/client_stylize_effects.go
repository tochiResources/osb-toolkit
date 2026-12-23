package libraries

// StylizeEffects is the static stateless OsbClient client.
type StylizeEffects struct {
	stylizeEffectsBase
}

// IsStylizeEffects reports whether `value` is a `*StylizeEffects` client.
func IsStylizeEffects(value any) bool {
	_, ok := value.(*StylizeEffects)
	return ok
}
