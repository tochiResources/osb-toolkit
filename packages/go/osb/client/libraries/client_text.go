package libraries

// Text is the static stateless OsbClient client.
type Text struct {
	textBase
}

// IsText reports whether `value` is a `*Text` client.
func IsText(value any) bool {
	_, ok := value.(*Text)
	return ok
}
