package libraries

// Mesh2d is the static stateless OsbClient client.
type Mesh2d struct {
	mesh2dBase
}

// IsMesh2d reports whether `value` is a `*Mesh2d` client.
func IsMesh2d(value any) bool {
	_, ok := value.(*Mesh2d)
	return ok
}
