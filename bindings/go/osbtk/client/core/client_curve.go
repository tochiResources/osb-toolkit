package core

// Curve is the static stateless OsbClient client.
type Curve struct {
	curveBase
}

// IsCurve reports whether `value` is a `*Curve` client.
func IsCurve(value any) bool {
	_, ok := value.(*Curve)
	return ok
}
