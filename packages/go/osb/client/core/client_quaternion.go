package core

// Quaternion is the static stateless OsbClient client.
type Quaternion struct {
	quaternionBase
}

// IsQuaternion reports whether `value` is a `*Quaternion` client.
func IsQuaternion(value any) bool {
	_, ok := value.(*Quaternion)
	return ok
}
