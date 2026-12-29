package libraries

// AudioEffects is the static stateless OsbClient client.
type AudioEffects struct {
	audioEffectsBase
}

// IsAudioEffects reports whether `value` is a `*AudioEffects` client.
func IsAudioEffects(value any) bool {
	_, ok := value.(*AudioEffects)
	return ok
}
