package libraries

// PerspectiveEffects is the static stateless OsbClient client.
type PerspectiveEffects struct {
	perspectiveEffectsBase
}

// IsPerspectiveEffects reports whether `value` is a `*PerspectiveEffects` client.
func IsPerspectiveEffects(value any) bool {
	_, ok := value.(*PerspectiveEffects)
	return ok
}
