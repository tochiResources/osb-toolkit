package libraries

// ControlPoint is the static stateless OsbClient client.
type ControlPoint struct {
	controlPointBase
}

// IsControlPoint reports whether `value` is a `*ControlPoint` client.
func IsControlPoint(value any) bool {
	_, ok := value.(*ControlPoint)
	return ok
}
