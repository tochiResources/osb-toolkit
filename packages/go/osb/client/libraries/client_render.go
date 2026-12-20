package libraries

// Render is the static stateless OsbClient client.
type Render struct {
	renderBase
}

// IsRender reports whether `value` is a `*Render` client.
func IsRender(value any) bool {
	_, ok := value.(*Render)
	return ok
}
