package libraries

// KeyingEffects is the static stateless OsbClient client.
type KeyingEffects struct {
	keyingEffectsBase
}

// IsKeyingEffects reports whether `value` is a `*KeyingEffects` client.
func IsKeyingEffects(value any) bool {
	_, ok := value.(*KeyingEffects)
	return ok
}
