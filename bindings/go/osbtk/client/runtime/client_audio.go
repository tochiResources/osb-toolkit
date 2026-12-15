package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Audio is the OsbClient high-level client.
type Audio struct {
	*audioBase
}

func newAudioFromSession(session *osbtk.ClientSession, owns bool) *Audio {
	return &Audio{audioBase: newAudioBase(session.API.AudioAPI, session, owns)}
}

// IsAudio reports whether `value` is a `*Audio` client.
func IsAudio(value any) bool {
	_, ok := value.(*Audio)
	return ok
}
