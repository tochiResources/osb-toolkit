package libraries

// World is the static stateless OsbClient client.
type World struct {
	worldBase
}

// IsWorld reports whether `value` is a `*World` client.
func IsWorld(value any) bool {
	_, ok := value.(*World)
	return ok
}
