package libraries

// Image is the static stateless OsbClient client.
type Image struct {
	imageBase
}

// IsImage reports whether `value` is a `*Image` client.
func IsImage(value any) bool {
	_, ok := value.(*Image)
	return ok
}
