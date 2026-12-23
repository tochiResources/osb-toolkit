package runtime

import (
	"encoding/json"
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

func runtimeBindingValue[T any](value any) T {
	var zero T
	if value == nil {
		return zero
	}
	if typed, ok := value.(T); ok {
		return typed
	}
	raw, err := json.Marshal(value)
	if err != nil {
		return zero
	}
	_ = json.Unmarshal(raw, &zero)
	return zero
}

func newRuntimeValueClient(session *osb.ClientSession, tag string, value any) any {
	switch tag {
	case "Animation2d":
		return newAnimation2dFromSession(session, false, value)
	case "Animation3d":
		return newAnimation3dFromSession(session, false, value)
	case "Beatmap":
		return newBeatmapFromSession(session, false, value)
	case "Camera2d":
		return newCamera2dFromSession(session, false, value)
	case "Camera3d":
		return newCamera3dFromSession(session, false, value)
	case "ControlPoint":
		return newControlPointFromSession(session, false, value)
	case "EffectLayer2d":
		return newEffectLayer2dFromSession(session, false, value)
	case "EffectLayer3d":
		return newEffectLayer3dFromSession(session, false, value)
	case "Layer2d":
		return newLayer2dFromSession(session, false, value)
	case "Layer3d":
		return newLayer3dFromSession(session, false, value)
	case "Line2d":
		return newLine2dFromSession(session, false, value)
	case "Line3d":
		return newLine3dFromSession(session, false, value)
	case "Mesh2d":
		return newMesh2dFromSession(session, false, value)
	case "Mesh3d":
		return newMesh3dFromSession(session, false, value)
	case "Node2d":
		return newNode2dFromSession(session, false, value)
	case "Node3d":
		return newNode3dFromSession(session, false, value)
	case "Object2d":
		return newObject2dFromSession(session, false, value)
	case "Object3d":
		return newObject3dFromSession(session, false, value)
	case "Scene2d":
		return newScene2dFromSession(session, false, value)
	case "Scene3d":
		return newScene3dFromSession(session, false, value)
	case "Sprite2d":
		return newSprite2dFromSession(session, false, value)
	case "Sprite3d":
		return newSprite3dFromSession(session, false, value)
	case "StoryboardObjectGenerator":
		return newStoryboardObjectGeneratorFromSession(session, false, value)
	case "StoryboardObjectScene2d":
		return newStoryboardObjectScene2dFromSession(session, false, value)
	case "StoryboardObjectScene3d":
		return newStoryboardObjectScene3dFromSession(session, false, value)
	case "Triangle2d":
		return newTriangle2dFromSession(session, false, value)
	case "Triangle3d":
		return newTriangle3dFromSession(session, false, value)
	case "World":
		return newWorldFromSession(session, false, value)
	case "World2d":
		return newWorld2dFromSession(session, false, value)
	case "World3d":
		return newWorld3dFromSession(session, false, value)
	default:
		return nil
	}
}

func newSceneCameraClient(session *osb.ClientSession, value any) any {
	wrapper, ok := value.(*osb.SceneCameraValue)
	if !ok || wrapper == nil {
		return nil
	}
	if camera, ok := wrapper.GetCamera2dOk(); ok && camera != nil {
		return newCamera2dFromSession(session, false, camera)
	}
	if camera, ok := wrapper.GetCamera3dOk(); ok && camera != nil {
		return newCamera3dFromSession(session, false, camera)
	}
	return nil
}
