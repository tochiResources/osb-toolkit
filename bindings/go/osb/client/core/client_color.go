package core

// Color is the static stateless OsbClient client.
type Color struct {
	colorBase
}

// IsColor reports whether `value` is a `*Color` client.
func IsColor(value any) bool {
	_, ok := value.(*Color)
	return ok
}
