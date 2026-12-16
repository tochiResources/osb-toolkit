package libraries

// ImageGen is the static stateless OsbClient client.
type ImageGen struct {
	imageGenBase
}

// IsImageGen reports whether `value` is a `*ImageGen` client.
func IsImageGen(value any) bool {
	_, ok := value.(*ImageGen)
	return ok
}
