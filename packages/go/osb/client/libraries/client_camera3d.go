package libraries

// Camera3d is the static stateless OsbClient client.
type Camera3d struct {
	camera3dBase
}

// IsCamera3d reports whether `value` is a `*Camera3d` client.
func IsCamera3d(value any) bool {
	_, ok := value.(*Camera3d)
	return ok
}
