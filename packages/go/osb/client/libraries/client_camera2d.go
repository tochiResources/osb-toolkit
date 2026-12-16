package libraries

// Camera2d is the static stateless OsbClient client.
type Camera2d struct {
	camera2dBase
}

// IsCamera2d reports whether `value` is a `*Camera2d` client.
func IsCamera2d(value any) bool {
	_, ok := value.(*Camera2d)
	return ok
}
