package libraries

// Mesh3d is the static stateless OsbClient client.
type Mesh3d struct {
	mesh3dBase
}

// IsMesh3d reports whether `value` is a `*Mesh3d` client.
func IsMesh3d(value any) bool {
	_, ok := value.(*Mesh3d)
	return ok
}
