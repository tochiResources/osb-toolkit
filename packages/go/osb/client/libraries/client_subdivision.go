package libraries

// Subdivision is the static stateless OsbClient client.
type Subdivision struct {
	subdivisionBase
}

// IsSubdivision reports whether `value` is a `*Subdivision` client.
func IsSubdivision(value any) bool {
	_, ok := value.(*Subdivision)
	return ok
}
