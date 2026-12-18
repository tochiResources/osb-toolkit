package core

// Easing is the static stateless OsbClient client.
type Easing struct {
	easingBase
}

// IsEasing reports whether `value` is a `*Easing` client.
func IsEasing(value any) bool {
	_, ok := value.(*Easing)
	return ok
}
