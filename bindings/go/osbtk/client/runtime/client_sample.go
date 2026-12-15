package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Sample is the OsbClient high-level client.
type Sample struct {
	*sampleBase
}

func newSampleFromSession(session *osbtk.ClientSession, layer, sample int32, owns bool) *Sample {
	return &Sample{sampleBase: newSampleBase(session.API.SampleAPI, session, owns, layer, sample)}
}

// NewSample creates a Sample client bound to a live native runtime.
func NewSample(configuration *osbtk.Configuration, layer, sample int32) (*Sample, error) {
	session, err := osbtk.NewRuntimeSession(configuration, 640.0, 480.0)
	if err != nil {
		return nil, err
	}
	return NewSampleWithSession(session, layer, sample, true), nil
}

// NewSampleWithSession creates a Sample client sharing an existing bridge session.
func NewSampleWithSession(session *osbtk.ClientSession, layer, sample int32, owns bool) *Sample {
	return newSampleFromSession(session, layer, sample, owns)
}

// IsSample reports whether `value` is a `*Sample` client.
func IsSample(value any) bool {
	_, ok := value.(*Sample)
	return ok
}
