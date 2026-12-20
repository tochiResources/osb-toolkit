package core

// Vector3 is the static stateless OsbClient client.
type Vector3 struct {
	vector3Base
}

// IsVector3 reports whether `value` is a `*Vector3` client.
func IsVector3(value any) bool {
	_, ok := value.(*Vector3)
	return ok
}
