package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
)

// Sample is the OsbClient high-level client.
type Sample struct {
	*sampleBase
}

func newSampleFromSession(session *osb.ClientSession, layer, sample int32, owns bool) *Sample {
	return &Sample{sampleBase: newSampleBase(session.API.SampleAPI, session, owns, layer, sample)}
}

// IsSample reports whether `value` is a `*Sample` client.
func IsSample(value any) bool {
	_, ok := value.(*Sample)
	return ok
}
