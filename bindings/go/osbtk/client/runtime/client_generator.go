package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Generator is the runtime OsbClient client. Remember to close it after use when initialized explicitly.
type Generator struct {
	*generatorBase
}

func newGeneratorFromSession(session *osbtk.ClientSession, owns bool) *Generator {
	return &Generator{generatorBase: newGeneratorBase(session.API.GeneratorAPI, session, owns)}
}

// NewGenerator creates a Generator client bound to a live native runtime. Remember to close it after use when initialized explicitly.
func NewGenerator(configuration *osbtk.Configuration, size ...float64) (*Generator, error) {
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
	return NewGeneratorWithSession(session, true), nil
}

// NewGeneratorWithSession creates a Generator client sharing an existing bridge session.
func NewGeneratorWithSession(session *osbtk.ClientSession, owns bool) *Generator {
	return newGeneratorFromSession(session, owns)
}

// IsGenerator reports whether `value` is a `*Generator` client.
func IsGenerator(value any) bool {
	_, ok := value.(*Generator)
	return ok
}
