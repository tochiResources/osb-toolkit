package core

// Matrix4 is the static stateless OsbClient client.
type Matrix4 struct {
	matrix4Base
}

// IsMatrix4 reports whether `value` is a `*Matrix4` client.
func IsMatrix4(value any) bool {
	_, ok := value.(*Matrix4)
	return ok
}
