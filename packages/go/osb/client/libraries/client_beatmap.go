package libraries

// Beatmap is the static stateless OsbClient client.
type Beatmap struct {
	beatmapBase
}

// IsBeatmap reports whether `value` is a `*Beatmap` client.
func IsBeatmap(value any) bool {
	_, ok := value.(*Beatmap)
	return ok
}
