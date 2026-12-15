package libraries

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Image is the OsbClient high-level client.
type Image struct {
	*imageBase
}

func newImageFromSession(session *osbtk.ClientSession, owns bool) *Image {
	return &Image{imageBase: newImageBase(session.API.ImageAPI, session, owns)}
}

// NewImage creates a Image client bound to the stateless native bridge.
func NewImage(configuration *osbtk.Configuration) *Image {
	return NewImageWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewImageWithSession creates a Image client sharing an existing bridge session.
func NewImageWithSession(session *osbtk.ClientSession, owns bool) *Image {
	return newImageFromSession(session, owns)
}

// IsImage reports whether `value` is a `*Image` client.
func IsImage(value any) bool {
	_, ok := value.(*Image)
	return ok
}
