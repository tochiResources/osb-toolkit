package core

// Engine is the static stateless OsbClient client.
type Engine struct {
	engineBase
}

// IsEngine reports whether `value` is a `*Engine` client.
func IsEngine(value any) bool {
	_, ok := value.(*Engine)
	return ok
}
