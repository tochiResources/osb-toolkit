package libraries

// Object2d is the static stateless OsbClient client.
type Object2d struct {
	object2dBase
}

// IsObject2d reports whether `value` is a `*Object2d` client.
func IsObject2d(value any) bool {
	_, ok := value.(*Object2d)
	return ok
}
