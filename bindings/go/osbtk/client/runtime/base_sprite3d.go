package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// sprite3dBase is the stateless generated base client for Sprite3d.
type sprite3dBase struct {
	object3dBase
}

// api returns the generated Object3d service bound to the shared stateless native bridge.
func (c sprite3dBase) api() *osbtk.Object3dService {
	return osbtk.StatelessAPI().Object3dAPI
}
