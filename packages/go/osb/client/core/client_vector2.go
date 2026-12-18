package core

// Vector2 is the static stateless OsbClient client.
type Vector2 struct {
	vector2Base
}

// IsVector2 reports whether `value` is a `*Vector2` client.
func IsVector2(value any) bool {
	_, ok := value.(*Vector2)
	return ok
}
