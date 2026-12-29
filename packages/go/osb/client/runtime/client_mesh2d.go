package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Mesh2d is the OsbClient high-level client.
type Mesh2d struct {
	*mesh2dBase
}

func newMesh2dFromSession(session *osb.ClientSession, owns bool, values ...any) *Mesh2d {
	return &Mesh2d{mesh2dBase: newMesh2dBase(session.API.Mesh2dAPI, session, owns, values...)}
}
func newMesh2dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Mesh2d {
	var resolved osbClientOptions.GeneratorOptions
	if len(options) > 0 {
		resolved = options[0]
	}
	width, heightValue := 640.0, 480.0
	if resolved.Width != nil {
		width = *resolved.Width
	}
	if resolved.Height != nil {
		heightValue = *resolved.Height
	}
	session, _ := osb.NewRuntimeSession(resolved.Configuration, width, heightValue)
	if session == nil {
		return nil
	}
	return newMesh2dFromSession(session, true, value)
}

// NewMesh2d creates a Mesh2d client bound to a live native runtime.
func NewMesh2d(options ...osbClientOptions.GeneratorOptions) *Mesh2d {
	return newMesh2dWithValueOptions(nil, options...)
}

// NewMesh2dWithValue creates a Mesh2d client bound to a runtime value.
func NewMesh2dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Mesh2d {
	return newMesh2dWithValueOptions(value, options...)
}

// NewMesh2dWithSession creates a Mesh2d client sharing an existing bridge session.
func NewMesh2dWithSession(session *osb.ClientSession, owns bool, values ...any) *Mesh2d {
	return newMesh2dFromSession(session, owns, values...)
}

// IsMesh2d reports whether `value` is a `*Mesh2d` client.
func IsMesh2d(value any) bool {
	_, ok := value.(*Mesh2d)
	return ok
}

// Value returns the bound runtime value model.
func (c *Mesh2d) Value() any {
	return c.value
}
