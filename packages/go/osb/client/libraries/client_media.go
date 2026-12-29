package libraries

// Media is the static stateless OsbClient client.
type Media struct {
	mediaBase
}

// IsMedia reports whether `value` is a `*Media` client.
func IsMedia(value any) bool {
	_, ok := value.(*Media)
	return ok
}
