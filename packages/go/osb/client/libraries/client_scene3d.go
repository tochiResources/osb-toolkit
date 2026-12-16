package libraries

// Scene3d is the static stateless OsbClient client.
type Scene3d struct {
	scene3dBase
}

// IsScene3d reports whether `value` is a `*Scene3d` client.
func IsScene3d(value any) bool {
	_, ok := value.(*Scene3d)
	return ok
}
