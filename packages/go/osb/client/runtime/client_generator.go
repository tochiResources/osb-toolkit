package runtime

import (
	"fmt"

	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Generator is the runtime OsbClient client. Remember to close it after use when initialized explicitly.
type Generator struct {
	*generatorBase
}

func newGeneratorFromSession(session *osb.ClientSession, owns bool) *Generator {
	return &Generator{generatorBase: newGeneratorBase(session.API.GeneratorAPI, session, owns)}
}

// NewGenerator creates a Generator client bound to a live native runtime. Remember to close it after use when initialized explicitly.
//
// It accepts a GeneratorOptions value (or pointer) or a numeric width with an
// optional height (default 480).
func NewGenerator(optionsOrWidth any, height ...float64) (*Generator, error) {
	var options osbClientOptions.GeneratorOptions
	switch value := optionsOrWidth.(type) {
	case osbClientOptions.GeneratorOptions:
		options = value
	case *osbClientOptions.GeneratorOptions:
		if value != nil {
			options = *value
		}
	case float64:
		options.Width = &value
		if len(height) > 0 {
			options.Height = &height[0]
		}
	case int:
		width := float64(value)
		options.Width = &width
		if len(height) > 0 {
			options.Height = &height[0]
		}
	case nil:
	default:
		return nil, fmt.Errorf("osb: unsupported Generator options %T", optionsOrWidth)
	}
	width, heightValue := 640.0, 480.0
	if options.Width != nil {
		width = *options.Width
	}
	if options.Height != nil {
		heightValue = *options.Height
	}
	filesystem := "native"
	if options.Filesystem != nil {
		filesystem = string(*options.Filesystem)
	}
	osb.SetFilesystemContext(filesystem)
	session, err := osb.NewRuntimeSession(options.Configuration, width, heightValue)
	if err != nil {
		return nil, err
	}
	return NewGeneratorWithSession(session, true), nil
}

// NewGeneratorWithSession creates a Generator client sharing an existing bridge session.
func NewGeneratorWithSession(session *osb.ClientSession, owns bool) *Generator {
	return newGeneratorFromSession(session, owns)
}

// IsGenerator reports whether `value` is a `*Generator` client.
func IsGenerator(value any) bool {
	_, ok := value.(*Generator)
	return ok
}
