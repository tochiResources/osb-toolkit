package core

// OsuPlayfield is the static stateless OsbClient client.
type OsuPlayfield struct {
	osuPlayfieldBase
}

// IsOsuPlayfield reports whether `value` is a `*OsuPlayfield` client.
func IsOsuPlayfield(value any) bool {
	_, ok := value.(*OsuPlayfield)
	return ok
}
