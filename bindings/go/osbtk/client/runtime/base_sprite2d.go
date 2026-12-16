package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// sprite2dBase is the stateless generated base client for Sprite2d.
type sprite2dBase struct {
	object2dBase
}

// api returns the generated Object2d service bound to the shared stateless native bridge.
func (c sprite2dBase) api() *osbtk.Object2dService {
	return osbtk.StatelessAPI().Object2dAPI
}
