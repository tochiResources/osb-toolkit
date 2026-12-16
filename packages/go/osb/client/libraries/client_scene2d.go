package libraries

// Scene2d is the static stateless OsbClient client.
type Scene2d struct {
	scene2dBase
}

// IsScene2d reports whether `value` is a `*Scene2d` client.
func IsScene2d(value any) bool {
	_, ok := value.(*Scene2d)
	return ok
}
