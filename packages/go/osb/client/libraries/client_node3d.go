package libraries

// Node3d is the static stateless OsbClient client.
type Node3d struct {
	node3dBase
}

// IsNode3d reports whether `value` is a `*Node3d` client.
func IsNode3d(value any) bool {
	_, ok := value.(*Node3d)
	return ok
}
