package core

// Box2 is the static stateless OsbClient client.
type Box2 struct {
	box2Base
}

// IsBox2 reports whether `value` is a `*Box2` client.
func IsBox2(value any) bool {
	_, ok := value.(*Box2)
	return ok
}
