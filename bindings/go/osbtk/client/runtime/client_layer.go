package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Layer is the OsbClient high-level client.
type Layer struct {
	*layerBase
}

func newLayerFromSession(session *osbtk.ClientSession, handle int32, owns bool) *Layer {
	return &Layer{layerBase: newLayerBase(session.API.LayerAPI, session, owns, handle)}
}

// NewLayer creates a Layer client bound to a live native runtime.
func NewLayer(configuration *osbtk.Configuration, handle int32) (*Layer, error) {
	session, err := osbtk.NewRuntimeSession(configuration, 640.0, 480.0)
	if err != nil {
		return nil, err
	}
	return NewLayerWithSession(session, handle, true), nil
}

// NewLayerWithSession creates a Layer client sharing an existing bridge session.
func NewLayerWithSession(session *osbtk.ClientSession, handle int32, owns bool) *Layer {
	return newLayerFromSession(session, handle, owns)
}

// IsLayer reports whether `value` is a `*Layer` client.
func IsLayer(value any) bool {
	_, ok := value.(*Layer)
	return ok
}
