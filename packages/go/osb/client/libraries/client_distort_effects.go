package libraries

// DistortEffects is the static stateless OsbClient client.
type DistortEffects struct {
	distortEffectsBase
}

// IsDistortEffects reports whether `value` is a `*DistortEffects` client.
func IsDistortEffects(value any) bool {
	_, ok := value.(*DistortEffects)
	return ok
}
