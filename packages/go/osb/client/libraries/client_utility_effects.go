package libraries

// UtilityEffects is the static stateless OsbClient client.
type UtilityEffects struct {
	utilityEffectsBase
}

// IsUtilityEffects reports whether `value` is a `*UtilityEffects` client.
func IsUtilityEffects(value any) bool {
	_, ok := value.(*UtilityEffects)
	return ok
}
