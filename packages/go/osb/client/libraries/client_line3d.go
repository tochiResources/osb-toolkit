package libraries

// Line3d is the static stateless OsbClient client.
type Line3d struct {
	line3dBase
}

// IsLine3d reports whether `value` is a `*Line3d` client.
func IsLine3d(value any) bool {
	_, ok := value.(*Line3d)
	return ok
}
