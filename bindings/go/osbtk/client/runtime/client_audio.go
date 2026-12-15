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

// NewAudio creates a Audio client bound to a live native runtime.
func NewAudio(configuration *osbtk.Configuration, size ...float64) (*Audio, error) {
	width, height := 640.0, 480.0
	if len(size) > 0 {
		width = size[0]
	}
	if len(size) > 1 {
		height = size[1]
	}
	session, err := osbtk.NewRuntimeSession(configuration, width, height)
	if err != nil {
		return nil, err
	}
	return NewAudioWithSession(session, true), nil
}

// NewAudioWithSession creates a Audio client sharing an existing bridge session.
func NewAudioWithSession(session *osbtk.ClientSession, owns bool) *Audio {
	return newAudioFromSession(session, owns)
}

// IsAudio reports whether `value` is a `*Audio` client.
func IsAudio(value any) bool {
	_, ok := value.(*Audio)
	return ok
}
