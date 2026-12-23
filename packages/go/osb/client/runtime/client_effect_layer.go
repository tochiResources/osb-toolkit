package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
)

// EffectLayer is the OsbClient high-level client.
type EffectLayer struct {
	*effectLayerBase
}

func newEffectLayerFromSession(session *osb.ClientSession, handle int32, owns bool) *EffectLayer {
	return &EffectLayer{effectLayerBase: newEffectLayerBase(session.API.EffectLayerAPI, session, owns, handle)}
}

// IsEffectLayer reports whether `value` is a `*EffectLayer` client.
func IsEffectLayer(value any) bool {
	_, ok := value.(*EffectLayer)
	return ok
}
