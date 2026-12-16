package libraries

// Sprite2d is the static stateless OsbClient client.
type Sprite2d struct {
	sprite2dBase
}

// IsSprite2d reports whether `value` is a `*Sprite2d` client.
func IsSprite2d(value any) bool {
	_, ok := value.(*Sprite2d)
	return ok
}
