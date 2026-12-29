package libraries

// Mask is the static stateless OsbClient client.
type Mask struct {
	maskBase
}

// IsMask reports whether `value` is a `*Mask` client.
func IsMask(value any) bool {
	_, ok := value.(*Mask)
	return ok
}
