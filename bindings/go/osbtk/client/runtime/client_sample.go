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

// IsSample reports whether `value` is a `*Sample` client.
func IsSample(value any) bool {
	_, ok := value.(*Sample)
	return ok
}
