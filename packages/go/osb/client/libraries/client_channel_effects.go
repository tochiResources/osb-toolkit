package libraries

// ChannelEffects is the static stateless OsbClient client.
type ChannelEffects struct {
	channelEffectsBase
}

// IsChannelEffects reports whether `value` is a `*ChannelEffects` client.
func IsChannelEffects(value any) bool {
	_, ok := value.(*ChannelEffects)
	return ok
}
