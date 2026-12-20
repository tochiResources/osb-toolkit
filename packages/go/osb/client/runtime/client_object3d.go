package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClientOptions "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
)

// Object3d is the OsbClient high-level client.
type Object3d struct {
	*object3dBase
}

func newObject3dFromSession(session *osb.ClientSession, owns bool, values ...any) *Object3d {
	return &Object3d{object3dBase: newObject3dBase(session.API.Object3dAPI, session, owns, values...)}
}
func newObject3dWithValueOptions(value any, options ...osbClientOptions.GeneratorOptions) *Object3d {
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
	return newObject3dFromSession(session, true, value)
}

// NewObject3d creates a Object3d client bound to a live native runtime.
func NewObject3d(options ...osbClientOptions.GeneratorOptions) *Object3d {
	return newObject3dWithValueOptions(nil, options...)
}

// NewObject3dWithValue creates a Object3d client bound to a runtime value.
func NewObject3dWithValue(value any, options ...osbClientOptions.GeneratorOptions) *Object3d {
	return newObject3dWithValueOptions(value, options...)
}

// NewObject3dWithSession creates a Object3d client sharing an existing bridge session.
func NewObject3dWithSession(session *osb.ClientSession, owns bool, values ...any) *Object3d {
	return newObject3dFromSession(session, owns, values...)
}

// IsObject3d reports whether `value` is a `*Object3d` client.
func IsObject3d(value any) bool {
	switch value.(type) {
	case *Object3d, *StoryboardObjectScene3d, *Node3d, *Sprite3d, *Line3d, *Triangle3d, *Mesh3d, *Animation3d, *Camera3d, *Scene3d:
		return true
	default:
		return false
	}
}

// Value returns the bound runtime value model.
func (c *Object3d) Value() any {
	return c.value
}
