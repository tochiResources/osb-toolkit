package core

// Parsing is the static stateless OsbClient client.
type Parsing struct {
	parsingBase
}

// IsParsing reports whether `value` is a `*Parsing` client.
func IsParsing(value any) bool {
	_, ok := value.(*Parsing)
	return ok
}
