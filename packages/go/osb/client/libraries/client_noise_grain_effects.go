package libraries

// NoiseGrainEffects is the static stateless OsbClient client.
type NoiseGrainEffects struct {
	noiseGrainEffectsBase
}

// IsNoiseGrainEffects reports whether `value` is a `*NoiseGrainEffects` client.
func IsNoiseGrainEffects(value any) bool {
	_, ok := value.(*NoiseGrainEffects)
	return ok
}
