package libraries

// Optimize is the static stateless OsbClient client.
type Optimize struct {
	optimizeBase
}

// IsOptimize reports whether `value` is a `*Optimize` client.
func IsOptimize(value any) bool {
	_, ok := value.(*Optimize)
	return ok
}
