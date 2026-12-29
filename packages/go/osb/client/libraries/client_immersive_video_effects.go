package libraries

// ImmersiveVideoEffects is the static stateless OsbClient client.
type ImmersiveVideoEffects struct {
	immersiveVideoEffectsBase
}

// IsImmersiveVideoEffects reports whether `value` is a `*ImmersiveVideoEffects` client.
func IsImmersiveVideoEffects(value any) bool {
	_, ok := value.(*ImmersiveVideoEffects)
	return ok
}
