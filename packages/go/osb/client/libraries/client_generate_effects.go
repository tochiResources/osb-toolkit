package libraries

// GenerateEffects is the static stateless OsbClient client.
type GenerateEffects struct {
	generateEffectsBase
}

// IsGenerateEffects reports whether `value` is a `*GenerateEffects` client.
func IsGenerateEffects(value any) bool {
	_, ok := value.(*GenerateEffects)
	return ok
}
