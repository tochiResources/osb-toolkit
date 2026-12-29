package libraries

// Assets is the static stateless OsbClient client.
type Assets struct {
	assetsBase
}

// IsAssets reports whether `value` is a `*Assets` client.
func IsAssets(value any) bool {
	_, ok := value.(*Assets)
	return ok
}
