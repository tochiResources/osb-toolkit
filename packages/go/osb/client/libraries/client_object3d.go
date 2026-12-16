package libraries

// Object3d is the static stateless OsbClient client.
type Object3d struct {
	object3dBase
}

// IsObject3d reports whether `value` is a `*Object3d` client.
func IsObject3d(value any) bool {
	_, ok := value.(*Object3d)
	return ok
}
