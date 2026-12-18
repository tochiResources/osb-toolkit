package core

// Math is the static stateless OsbClient client.
type Math struct {
	mathBase
}

// IsMath reports whether `value` is a `*Math` client.
func IsMath(value any) bool {
	_, ok := value.(*Math)
	return ok
}
