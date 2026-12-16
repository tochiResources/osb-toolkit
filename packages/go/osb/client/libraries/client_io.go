package libraries

// IO is the static stateless OsbClient client.
type IO struct {
	iOBase
}

// IsIO reports whether `value` is a `*IO` client.
func IsIO(value any) bool {
	_, ok := value.(*IO)
	return ok
}
