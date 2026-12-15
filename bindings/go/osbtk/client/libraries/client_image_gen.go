package libraries

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// ImageGen is the OsbClient high-level client.
type ImageGen struct {
	*imageGenBase
}

func newImageGenFromSession(session *osbtk.ClientSession, owns bool) *ImageGen {
	return &ImageGen{imageGenBase: newImageGenBase(session.API.ImageGenAPI, session, owns)}
}

// NewImageGen creates a ImageGen client bound to the stateless native bridge.
func NewImageGen(configuration *osbtk.Configuration) *ImageGen {
	return NewImageGenWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewImageGenWithSession creates a ImageGen client sharing an existing bridge session.
func NewImageGenWithSession(session *osbtk.ClientSession, owns bool) *ImageGen {
	return newImageGenFromSession(session, owns)
}

// IsImageGen reports whether `value` is a `*ImageGen` client.
func IsImageGen(value any) bool {
	_, ok := value.(*ImageGen)
	return ok
}
