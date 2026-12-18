package core

// Vector4 is the static stateless OsbClient client.
type Vector4 struct {
	vector4Base
}

// IsVector4 reports whether `value` is a `*Vector4` client.
func IsVector4(value any) bool {
	_, ok := value.(*Vector4)
	return ok
}
