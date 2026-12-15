package core

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Keyframe is the OsbClient high-level client.
type Keyframe struct {
	*keyframeBase
}

func newKeyframeFromSession(session *osbtk.ClientSession, owns bool) *Keyframe {
	return &Keyframe{keyframeBase: newKeyframeBase(session.API.KeyframeAPI, session, owns)}
}

// NewKeyframe creates a Keyframe client bound to the stateless native bridge.
func NewKeyframe(configuration *osbtk.Configuration) *Keyframe {
	return NewKeyframeWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewKeyframeWithSession creates a Keyframe client sharing an existing bridge session.
func NewKeyframeWithSession(session *osbtk.ClientSession, owns bool) *Keyframe {
	return newKeyframeFromSession(session, owns)
}

// IsKeyframe reports whether `value` is a `*Keyframe` client.
func IsKeyframe(value any) bool {
	_, ok := value.(*Keyframe)
	return ok
}
