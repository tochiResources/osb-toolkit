package libraries

// AfterEffects is the static stateless OsbClient client.
type AfterEffects struct {
	afterEffectsBase
}

// IsAfterEffects reports whether `value` is a `*AfterEffects` client.
func IsAfterEffects(value any) bool {
	_, ok := value.(*AfterEffects)
	return ok
}
