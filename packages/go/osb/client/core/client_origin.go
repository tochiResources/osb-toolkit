package core

// Origin is the static stateless OsbClient client.
type Origin struct {
	originBase
}

// IsOrigin reports whether `value` is a `*Origin` client.
func IsOrigin(value any) bool {
	_, ok := value.(*Origin)
	return ok
}
