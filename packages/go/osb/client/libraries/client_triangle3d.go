package libraries

// Triangle3d is the static stateless OsbClient client.
type Triangle3d struct {
	triangle3dBase
}

// IsTriangle3d reports whether `value` is a `*Triangle3d` client.
func IsTriangle3d(value any) bool {
	_, ok := value.(*Triangle3d)
	return ok
}
