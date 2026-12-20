package libraries

// Adapter is the static stateless OsbClient client.
type Adapter struct {
	adapterBase
}

// IsAdapter reports whether `value` is a `*Adapter` client.
func IsAdapter(value any) bool {
	_, ok := value.(*Adapter)
	return ok
}
