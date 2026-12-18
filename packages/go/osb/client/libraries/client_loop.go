package libraries

// Loop is the static stateless OsbClient client.
type Loop struct {
	loopBase
}

// IsLoop reports whether `value` is a `*Loop` client.
func IsLoop(value any) bool {
	_, ok := value.(*Loop)
	return ok
}
