package libraries

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
)

// sprite3dBase is the stateless generated base client for Sprite3d.
type sprite3dBase struct {
	object3dBase
}

// api returns the generated Object3d service bound to the shared stateless native bridge.
func (c sprite3dBase) api() *osb.Object3dService {
	return osb.StatelessAPI().Object3dAPI
}
