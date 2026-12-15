package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Animation is the OsbClient high-level client.
type Animation struct {
	*animationBase
}

func newAnimationFromSession(session *osbtk.ClientSession, layer, sprite int32, owns bool) *Animation {
	return &Animation{animationBase: newAnimationBase(session.API.AnimationAPI, session, owns, layer, sprite)}
}

// NewAnimation creates a Animation client bound to a live native runtime.
func NewAnimation(configuration *osbtk.Configuration, layer, sprite int32) (*Animation, error) {
	session, err := osbtk.NewRuntimeSession(configuration, 640.0, 480.0)
	if err != nil {
		return nil, err
	}
	return NewAnimationWithSession(session, layer, sprite, true), nil
}

// NewAnimationWithSession creates a Animation client sharing an existing bridge session.
func NewAnimationWithSession(session *osbtk.ClientSession, layer, sprite int32, owns bool) *Animation {
	return newAnimationFromSession(session, layer, sprite, owns)
}

// IsAnimation reports whether `value` is a `*Animation` client.
func IsAnimation(value any) bool {
	_, ok := value.(*Animation)
	return ok
}
