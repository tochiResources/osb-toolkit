package libraries

// Diagnostics is the static stateless OsbClient client.
type Diagnostics struct {
	diagnosticsBase
}

// IsDiagnostics reports whether `value` is a `*Diagnostics` client.
func IsDiagnostics(value any) bool {
	_, ok := value.(*Diagnostics)
	return ok
}
