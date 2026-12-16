package libraries

// Node2d is the static stateless OsbClient client.
type Node2d struct {
	node2dBase
}

// IsNode2d reports whether `value` is a `*Node2d` client.
func IsNode2d(value any) bool {
	_, ok := value.(*Node2d)
	return ok
}
