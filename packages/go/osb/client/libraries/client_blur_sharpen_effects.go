package libraries

// BlurSharpenEffects is the static stateless OsbClient client.
type BlurSharpenEffects struct {
	blurSharpenEffectsBase
}

// IsBlurSharpenEffects reports whether `value` is a `*BlurSharpenEffects` client.
func IsBlurSharpenEffects(value any) bool {
	_, ok := value.(*BlurSharpenEffects)
	return ok
}
