package libraries

// Scriptgen is the static stateless OsbClient client.
type Scriptgen struct {
	scriptgenBase
}

// IsScriptgen reports whether `value` is a `*Scriptgen` client.
func IsScriptgen(value any) bool {
	_, ok := value.(*Scriptgen)
	return ok
}
