package core

// Core is the static stateless OsbClient client.
type Core struct {
	coreBase
}

// IsCore reports whether `value` is a `*Core` client.
func IsCore(value any) bool {
	_, ok := value.(*Core)
	return ok
}
