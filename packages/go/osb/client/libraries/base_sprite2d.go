package libraries

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
)

// sprite2dBase is the stateless generated base client for Sprite2d.
type sprite2dBase struct {
	object2dBase
}

// api returns the generated Object2d service bound to the shared stateless native bridge.
func (c sprite2dBase) api() *osb.Object2dService {
	return osb.StatelessAPI().Object2dAPI
}
