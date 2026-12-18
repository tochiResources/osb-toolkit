package libraries

// Project is the static stateless OsbClient client.
type Project struct {
	projectBase
}

// IsProject reports whether `value` is a `*Project` client.
func IsProject(value any) bool {
	_, ok := value.(*Project)
	return ok
}
