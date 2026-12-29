package libraries

// MatteEffects is the static stateless OsbClient client.
type MatteEffects struct {
	matteEffectsBase
}

// IsMatteEffects reports whether `value` is a `*MatteEffects` client.
func IsMatteEffects(value any) bool {
	_, ok := value.(*MatteEffects)
	return ok
}
