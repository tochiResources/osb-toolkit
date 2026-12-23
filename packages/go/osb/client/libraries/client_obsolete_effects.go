package libraries

// ObsoleteEffects is the static stateless OsbClient client.
type ObsoleteEffects struct {
	obsoleteEffectsBase
}

// IsObsoleteEffects reports whether `value` is a `*ObsoleteEffects` client.
func IsObsoleteEffects(value any) bool {
	_, ok := value.(*ObsoleteEffects)
	return ok
}
