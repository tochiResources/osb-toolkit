package libraries

// TextEffects is the static stateless OsbClient client.
type TextEffects struct {
	textEffectsBase
}

// IsTextEffects reports whether `value` is a `*TextEffects` client.
func IsTextEffects(value any) bool {
	_, ok := value.(*TextEffects)
	return ok
}
