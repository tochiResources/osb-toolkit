package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Mesh3d is the OsbClient high-level client.
type Mesh3d struct {
	*mesh3dBase
}

func newMesh3dFromSession(session *osb.ClientSession, owns bool, values ...any) *Mesh3d {
	return &Mesh3d{mesh3dBase: newMesh3dBase(session.API.Mesh3dAPI, session, owns, values...)}
}
func newMesh3dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Mesh3d {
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
	return newMesh3dFromSession(session, true, value)
}

// NewMesh3d creates a Mesh3d client bound to a live native runtime.
func NewMesh3d(options ...osbClientOptions.GeneratorOptions) *Mesh3d {
	return newMesh3dWithValueOptions(nil, options...)
}

// NewMesh3dWithValue creates a Mesh3d client bound to a runtime value.
func NewMesh3dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Mesh3d {
	return newMesh3dWithValueOptions(value, options...)
}

// NewMesh3dWithSession creates a Mesh3d client sharing an existing bridge session.
func NewMesh3dWithSession(session *osb.ClientSession, owns bool, values ...any) *Mesh3d {
	return newMesh3dFromSession(session, owns, values...)
}

// IsMesh3d reports whether `value` is a `*Mesh3d` client.
func IsMesh3d(value any) bool {
	_, ok := value.(*Mesh3d)
	return ok
}

// Value returns the bound runtime value model.
func (c *Mesh3d) Value() any {
	return c.value
}
