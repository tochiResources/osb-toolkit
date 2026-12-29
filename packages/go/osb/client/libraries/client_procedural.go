package libraries

// Procedural is the static stateless OsbClient client.
type Procedural struct {
	proceduralBase
}

// IsProcedural reports whether `value` is a `*Procedural` client.
func IsProcedural(value any) bool {
	_, ok := value.(*Procedural)
	return ok
}
