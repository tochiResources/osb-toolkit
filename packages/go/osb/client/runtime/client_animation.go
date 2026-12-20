package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
)

// Animation is the OsbClient high-level client.
type Animation struct {
	*animationBase
}

func newAnimationFromSession(session *osb.ClientSession, layer, sprite int32, owns bool) *Animation {
	return &Animation{animationBase: newAnimationBase(session.API.AnimationAPI, session, owns, layer, sprite)}
}

// IsAnimation reports whether `value` is a `*Animation` client.
func IsAnimation(value any) bool {
	_, ok := value.(*Animation)
	return ok
}
