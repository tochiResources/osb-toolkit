package libraries

// ThreeDChannelEffects is the static stateless OsbClient client.
type ThreeDChannelEffects struct {
	threeDChannelEffectsBase
}

// IsThreeDChannelEffects reports whether `value` is a `*ThreeDChannelEffects` client.
func IsThreeDChannelEffects(value any) bool {
	_, ok := value.(*ThreeDChannelEffects)
	return ok
}
