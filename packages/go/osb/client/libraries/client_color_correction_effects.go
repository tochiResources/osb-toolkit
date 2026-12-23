package libraries

// ColorCorrectionEffects is the static stateless OsbClient client.
type ColorCorrectionEffects struct {
	colorCorrectionEffectsBase
}

// IsColorCorrectionEffects reports whether `value` is a `*ColorCorrectionEffects` client.
func IsColorCorrectionEffects(value any) bool {
	_, ok := value.(*ColorCorrectionEffects)
	return ok
}
