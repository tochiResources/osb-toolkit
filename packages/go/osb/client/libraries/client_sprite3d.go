package libraries

// Sprite3d is the static stateless OsbClient client.
type Sprite3d struct {
	sprite3dBase
}

// IsSprite3d reports whether `value` is a `*Sprite3d` client.
func IsSprite3d(value any) bool {
	_, ok := value.(*Sprite3d)
	return ok
}
