package libraries

// Orientation is the static stateless OsbClient client.
type Orientation struct {
	orientationBase
}

// IsOrientation reports whether `value` is a `*Orientation` client.
func IsOrientation(value any) bool {
	_, ok := value.(*Orientation)
	return ok
}
