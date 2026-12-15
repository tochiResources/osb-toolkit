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

// IsLayer reports whether `value` is a `*Layer` client.
func IsLayer(value any) bool {
	_, ok := value.(*Layer)
	return ok
}
