package libraries

// Triangle2d is the static stateless OsbClient client.
type Triangle2d struct {
	triangle2dBase
}

// IsTriangle2d reports whether `value` is a `*Triangle2d` client.
func IsTriangle2d(value any) bool {
	_, ok := value.(*Triangle2d)
	return ok
}
