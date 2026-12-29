package libraries

// PaintEffects is the static stateless OsbClient client.
type PaintEffects struct {
	paintEffectsBase
}

// IsPaintEffects reports whether `value` is a `*PaintEffects` client.
func IsPaintEffects(value any) bool {
	_, ok := value.(*PaintEffects)
	return ok
}
