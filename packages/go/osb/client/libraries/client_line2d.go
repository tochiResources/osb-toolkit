package libraries

// Line2d is the static stateless OsbClient client.
type Line2d struct {
	line2dBase
}

// IsLine2d reports whether `value` is a `*Line2d` client.
func IsLine2d(value any) bool {
	_, ok := value.(*Line2d)
	return ok
}
