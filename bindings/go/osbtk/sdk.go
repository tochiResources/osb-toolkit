// Package osbtk is the typed Go SDK over the osbTK native engine. The models and services in this package are generated from the
// OpenAPI contract in `crates/osb-api`; this file wraps the native C ABI with
// `purego` (no cgo) and holds the entry point, the runtime/generator and the
// layer/sprite facade. The per-library facades live in `library_*.go`; the
// composed OsbClient surface is the `clientkit` subpackage.
package osbtk

import (
	"context"
	"encoding/json"
	"fmt"
	"net/http"
	goruntime "runtime"
)

// Client builds the generated bridge client, wired to the native bridge.
func Client() (*ClientAPI, error) {
	library, err := loadNative()
	if err != nil {
		return nil, err
	}
	configuration := NewConfiguration()
	configuration.HTTPClient = &http.Client{Transport: bridgeTransport{exec: library.callExec}}
	return NewClientAPI(configuration), nil
}

// Disposable is implemented by SDK objects that own native resources and can
// release them with Close.
type Disposable interface {
	Close()
}

// OsbRuntime is a live storyboard runtime bound to a native handle.
type OsbRuntime struct {
	library *nativeLibrary
	handle  uintptr
	client  *ClientAPI
}

var _ Disposable = (*OsbRuntime)(nil)

// NewOsbRuntime creates a runtime of the given storyboard resolution.
func NewOsbRuntime(width, height float64) (*OsbRuntime, error) {
	library, err := loadNative()
	if err != nil {
		return nil, err
	}
	instance := &OsbRuntime{library: library, handle: library.runtimeNew(width, height)}
	configuration := NewConfiguration()
	configuration.HTTPClient = &http.Client{Transport: bridgeTransport{exec: instance.callExec}}
	instance.client = NewClientAPI(configuration)
	goruntime.SetFinalizer(instance, func(r *OsbRuntime) { r.Close() })
	return instance, nil
}

// Generator is the generated generator client bound to this runtime.
func (instance *OsbRuntime) Generator() *GeneratorService {
	return instance.client.GeneratorAPI
}

// LayerAPI is the generated layer client bound to this runtime.
func (instance *OsbRuntime) LayerAPI() *LayerService {
	return instance.client.LayerAPI
}

// GetLayer resolves (or creates) a layer by name, or looks one up by index.
func (instance *OsbRuntime) GetLayer(value any, osbLayer ...OsbLayer) (*Layer, error) {
	return getLayerFromBridge(sbBridge(instance), value, osbLayer...)
}

// Group is the generated group client bound to this runtime.
func (instance *OsbRuntime) Group() *GroupService {
	return instance.client.GroupAPI
}

// Group returns the generated group service sharing this layer client's transport.
func (a *LayerService) Group() *GroupService {
	return a.client.GroupAPI
}

// Sprite is the generated sprite client bound to this runtime.
func (instance *OsbRuntime) Sprite() *SpriteService {
	return instance.client.SpriteAPI
}

// Animation is the generated animation client bound to this runtime.
func (instance *OsbRuntime) Animation() *AnimationService {
	return instance.client.AnimationAPI
}

// Sample is the generated sample client bound to this runtime.
func (instance *OsbRuntime) Sample() *SampleService {
	return instance.client.SampleAPI
}

// Audio is the generated audio client bound to this runtime.
func (instance *OsbRuntime) Audio() *AudioService {
	return instance.client.AudioAPI
}

// BeginTransaction starts a transaction: changes can be rolled back or committed.
func (instance *OsbRuntime) BeginTransaction() error {
	_, err := instance.callExec(`{"op":"Generator.beginTransaction"}`)
	return err
}

// CommitTransaction accepts the most recent transaction.
func (instance *OsbRuntime) CommitTransaction() (bool, error) {
	return instance.transactionResult("Generator.commitTransaction")
}

// RollbackTransaction restores the storyboard to the most recent transaction's start.
func (instance *OsbRuntime) RollbackTransaction() (bool, error) {
	return instance.transactionResult("Generator.rollbackTransaction")
}

func (instance *OsbRuntime) transactionResult(op string) (bool, error) {
	text, err := instance.callExec(`{"op":"` + op + `"}`)
	if err != nil {
		return false, err
	}
	var result struct {
		Value bool   `json:"value"`
		Error string `json:"error"`
	}
	if err := json.Unmarshal([]byte(text), &result); err != nil {
		return false, err
	}
	if result.Error != "" {
		return false, fmt.Errorf("osbtk: %s", result.Error)
	}
	return result.Value, nil
}

func (instance *OsbRuntime) callExec(request string) (string, error) {
	buffer := cString(request)
	result := instance.library.runtimeExec(instance.handle, &buffer[0])
	goruntime.KeepAlive(buffer)
	if result == nil {
		return "", fmt.Errorf("osbtk: null response")
	}
	text := goString(result)
	instance.library.stringFree(result)
	return text, nil
}

// Close frees the underlying native runtime. Safe to call more than once.
func (instance *OsbRuntime) Close() {
	if instance.handle != 0 {
		goruntime.SetFinalizer(instance, nil)
		instance.library.runtimeFree(instance.handle)
		instance.handle = 0
	}
}

// IsClosed reports whether Close has released the underlying native runtime.
func (instance *OsbRuntime) IsClosed() bool {
	return instance.handle == 0
}

// StoryboardOptions holds the global options for the runtime initialized by
// CreateStoryboard. Zero values use the defaults (640x480, Dispose true).
type StoryboardOptions struct {
	Width  float64
	Height float64
	// Dispose controls whether the runtime is closed after the callback
	// completes. Nil uses the default (true); set to false to keep the runtime
	// alive for the caller to close explicitly.
	Dispose *bool
}

// DefaultStoryboardOptions returns the default storyboard options (640x480).
func DefaultStoryboardOptions() StoryboardOptions {
	return StoryboardOptions{Width: 640, Height: 480}
}

// CreateStoryboard creates a runtime, runs callback with it and closes the
// runtime afterwards, including when callback returns an error or panics.
func CreateStoryboard(callback func(*OsbRuntime) error) error {
	return CreateStoryboardWithOptions(DefaultStoryboardOptions(), callback)
}

// CreateStoryboardWithOptions creates a runtime with options, runs callback
// with it and closes the runtime afterwards unless options.Dispose is false,
// including when callback returns an error or panics.
func CreateStoryboardWithOptions(options StoryboardOptions, callback func(*OsbRuntime) error) error {
	if callback == nil {
		return fmt.Errorf("osbtk: createStoryboard requires a callback")
	}
	width := options.Width
	if width == 0 {
		width = 640
	}
	height := options.Height
	if height == 0 {
		height = 480
	}
	instance, err := NewOsbRuntime(width, height)
	if err != nil {
		return err
	}
	if options.Dispose == nil || *options.Dispose {
		defer instance.Close()
	}
	return callback(instance)
}

// OsbGenerator is a storyboard generator (the StoryboardObjectGenerator
// equivalent). Set Generate and call it, or use the helpers.
type OsbGenerator struct {
	sb     *OsbRuntime
	bridge bridgeFunc
	// Generate builds the storyboard (`Generate`).
	Generate func(*OsbGenerator)
}

var _ Disposable = (*OsbGenerator)(nil)

// NewOsbGenerator creates a generator for a storyboard of the given resolution.
func NewOsbGenerator(width, height float64) (*OsbGenerator, error) {
	instance, err := NewOsbRuntime(width, height)
	if err != nil {
		return nil, err
	}
	return &OsbGenerator{sb: instance, bridge: sbBridge(instance)}, nil
}

func getLayerFromBridge(bridge bridgeFunc, value any, osbLayer ...OsbLayer) (*Layer, error) {
	request := map[string]any{"op": "Generator.getLayer"}
	name := ""
	switch typed := value.(type) {
	case string:
		request["name"] = typed
		name = typed
	case int:
		request["index"] = typed
	case int8:
		request["index"] = int(typed)
	case int16:
		request["index"] = int(typed)
	case int32:
		request["index"] = int(typed)
	case int64:
		request["index"] = int(typed)
	case uint:
		request["index"] = int(typed)
	case uint8:
		request["index"] = int(typed)
	case uint16:
		request["index"] = int(typed)
	case uint32:
		request["index"] = int(typed)
	case uint64:
		request["index"] = int(typed)
	default:
		return nil, fmt.Errorf("osbtk: layer name or index is required")
	}
	if len(osbLayer) > 0 {
		request["osbLayer"] = osbLayer[0]
	}
	response, err := bridge(request)
	if err != nil {
		return nil, err
	}
	return &Layer{bridge: bridge, name: name, handle: asInt(response["layer"])}, nil
}

func objectRequest(kind string, value any) (map[string]any, error) {
	request := map[string]any{"op": "Generator." + kind}
	switch typed := value.(type) {
	case string:
		request["name"] = typed
	case int:
		request["index"] = typed
	case int8:
		request["index"] = int(typed)
	case int16:
		request["index"] = int(typed)
	case int32:
		request["index"] = int(typed)
	case int64:
		request["index"] = int(typed)
	case uint:
		request["index"] = int(typed)
	case uint8:
		request["index"] = int(typed)
	case uint16:
		request["index"] = int(typed)
	case uint32:
		request["index"] = int(typed)
	case uint64:
		request["index"] = int(typed)
	default:
		return nil, fmt.Errorf("osbtk: object index or name is required")
	}
	return request, nil
}

func decodeResponse(response map[string]any, target any) error {
	data, err := json.Marshal(response)
	if err != nil {
		return err
	}
	return json.Unmarshal(data, target)
}

// GetLayer returns a layer that creates sprites/animations/samples (`GetLayer`).
func (g *OsbGenerator) GetLayer(value any, osbLayer ...OsbLayer) (*Layer, error) {
	return getLayerFromBridge(g.bridge, value, osbLayer...)
}

// GetSprite finds a storyboard sprite by global index or name.
func (g *OsbGenerator) GetSprite(value any) (*Sprite, error) {
	request, err := objectRequest("getSprite", value)
	if err != nil {
		return nil, err
	}
	response, err := g.bridge(request)
	if err != nil {
		return nil, err
	}
	return &Sprite{
		bridge: g.bridge,
		layer:  asInt(response["layer"]),
		sprite: asInt(response["sprite"]),
	}, nil
}

// GetLine finds a generated line node by index or name.
func (g *OsbGenerator) GetLine(value any) (*Node3dInput, error) {
	request, err := objectRequest("getLine", value)
	if err != nil {
		return nil, err
	}
	response, err := g.bridge(request)
	if err != nil {
		return nil, err
	}
	var result Node3dInput
	if err := decodeResponse(response, &result); err != nil {
		return nil, err
	}
	return &result, nil
}

// GetTriangle finds a generated triangle node by index or name.
func (g *OsbGenerator) GetTriangle(value any) (*Node3dInput, error) {
	request, err := objectRequest("getTriangle", value)
	if err != nil {
		return nil, err
	}
	response, err := g.bridge(request)
	if err != nil {
		return nil, err
	}
	var result Node3dInput
	if err := decodeResponse(response, &result); err != nil {
		return nil, err
	}
	return &result, nil
}

// GetMesh finds a generated mesh node by index or name.
func (g *OsbGenerator) GetMesh(value any) (*Node3dInput, error) {
	request, err := objectRequest("getMesh", value)
	if err != nil {
		return nil, err
	}
	response, err := g.bridge(request)
	if err != nil {
		return nil, err
	}
	var result Node3dInput
	if err := decodeResponse(response, &result); err != nil {
		return nil, err
	}
	return &result, nil
}

// GetScene finds a generator scene by index or name.
func (g *OsbGenerator) GetScene(value any) (*SceneInput, error) {
	request, err := objectRequest("getScene", value)
	if err != nil {
		return nil, err
	}
	response, err := g.bridge(request)
	if err != nil {
		return nil, err
	}
	var result SceneInput
	if err := decodeResponse(response, &result); err != nil {
		return nil, err
	}
	return &result, nil
}

// GetCamera finds a generator or scene camera by index or name.
func (g *OsbGenerator) GetCamera(value any) (*SceneCameraValue, error) {
	request, err := objectRequest("getCamera", value)
	if err != nil {
		return nil, err
	}
	response, err := g.bridge(request)
	if err != nil {
		return nil, err
	}
	var result SceneCameraValue
	if err := decodeResponse(response, &result); err != nil {
		return nil, err
	}
	return &result, nil
}

// AudioDuration returns the loaded audio duration in milliseconds.
func (g *OsbGenerator) AudioDuration() (float64, error) {
	response, err := g.bridge(map[string]any{"op": "Generator.audioDuration"})
	if err != nil {
		return 0, err
	}
	if value, ok := response["audioDuration"].(float64); ok {
		return value, nil
	}
	return 0, nil
}

// CreateSprite creates a sprite on a layer (`CreateSprite`).
func (g *OsbGenerator) CreateSprite(layer, path string, origin OsbOrigin) (*Handle, error) {
	request := CreateSpriteRequest{Path: path, Origin: origin}
	request.SetLayer(layer)
	handle, _, err := g.sb.LayerAPI().CreateSprite(context.Background()).
		CreateSpriteRequest(request).
		Execute()
	return handle, err
}

// CreateAnimation creates an animation sprite (`CreateAnimation`).
func (g *OsbGenerator) CreateAnimation(request CreateAnimationRequest) (*Handle, error) {
	handle, _, err := g.sb.LayerAPI().CreateAnimation(context.Background()).
		CreateAnimationRequest(request).
		Execute()
	return handle, err
}

// CreateSample adds a sound sample to a layer (`CreateSample`).
func (g *OsbGenerator) CreateSample(layer, path string, time, volume float64) error {
	request := CreateSampleRequest{
		Path:   path,
		Time:   time,
		Volume: *NewNullableFloat64(&volume),
	}
	request.SetLayer(layer)
	_, _, err := g.sb.LayerAPI().CreateSample(context.Background()).
		CreateSampleRequest(request).
		Execute()
	return err
}

// GetBeatmap returns the loaded beatmap (`GetBeatmap`).
func (g *OsbGenerator) GetBeatmap() (*Beatmap, error) {
	beatmap, _, err := g.sb.Generator().Beatmap(context.Background()).Execute()
	return beatmap, err
}

// GetFft returns the FFT magnitudes of the loaded audio (`GetFft`).
func (g *OsbGenerator) GetFft(time float64, magnitudes int32) (*FftResult, error) {
	result, _, err := g.sb.Audio().GetFft(context.Background()).
		GetFftRequest(GetFftRequest{Time: time, Magnitudes: magnitudes}).
		Execute()
	return result, err
}

// TimingPointAt returns the active red timing point (`GetTimingPointAt`).
func (g *OsbGenerator) TimingPointAt(time float64) (*ControlPoint, error) {
	point, _, err := g.sb.Generator().TimingPointAt(context.Background()).
		TimeRequest(TimeRequest{Time: time}).
		Execute()
	return point, err
}

// SpriteCount returns the number of sprites on the storyboard.
func (g *OsbGenerator) SpriteCount() (int32, error) {
	result, _, err := g.sb.Generator().SpriteCount(context.Background()).Execute()
	if err != nil {
		return 0, err
	}
	return result.SpriteCount, nil
}

// Storyboard returns the built storyboard model (`storyboard`).
func (g *OsbGenerator) Storyboard() (*Storyboard, error) {
	storyboard, _, err := g.sb.Generator().Storyboard(context.Background()).Execute()
	return storyboard, err
}

// Close frees the underlying runtime.
func (g *OsbGenerator) Close() {
	g.sb.Close()
}

// RunGenerator runs a generator's Generate (effect entry point).
func RunGenerator(g *OsbGenerator) {
	if g.Generate != nil {
		g.Generate(g)
	}
}

// bridgeFunc is a JSON-dict bridge over a runtime.
type bridgeFunc func(request map[string]any) (map[string]any, error)

func sbBridge(instance *OsbRuntime) bridgeFunc {
	return func(request map[string]any) (map[string]any, error) {
		text, err := json.Marshal(request)
		if err != nil {
			return nil, err
		}
		response, err := instance.callExec(string(text))
		if err != nil {
			return nil, err
		}
		var result map[string]any
		if err := json.Unmarshal([]byte(response), &result); err != nil {
			return nil, err
		}
		if message, ok := result["error"].(string); ok {
			return nil, fmt.Errorf("osbtk: %s", message)
		}
		return result, nil
	}
}

func asInt(value any) int {
	if number, ok := value.(float64); ok {
		return int(number)
	}
	return 0
}

// Layer is a storyboard layer or group handle container. The handle is implicit.
type Layer struct {
	bridge bridgeFunc
	name   string
	handle int
}

// CreateSprite creates a sprite on the layer or group (`CreateSprite`).
func (l *Layer) CreateSprite(texturePath string, origin OsbOrigin) (*Sprite, error) {
	response, err := l.bridge(map[string]any{
		"op": "Layer.createSprite", "layerHandle": l.handle, "path": texturePath, "origin": origin,
	})
	if err != nil {
		return nil, err
	}
	return &Sprite{
		bridge: l.bridge,
		layer:  asInt(response["layer"]),
		sprite: asInt(response["sprite"]),
	}, nil
}

// CreateSample adds a sound sample (`CreateSample`).
func (l *Layer) CreateSample(samplePath string, time, volume float64) (*Layer, error) {
	if _, err := l.bridge(map[string]any{
		"op": "Layer.createSample", "layerHandle": l.handle, "path": samplePath, "time": time, "volume": volume,
	}); err != nil {
		return nil, err
	}
	return l, nil
}

// Group is a storyboard group handle container.
type Group = Layer

// CreateGroup creates a nested group inside this layer or group (`CreateGroup`).
func (l *Layer) CreateGroup() (*Group, error) {
	response, err := l.bridge(map[string]any{"op": "Layer.createGroup", "layer": l.handle})
	if err != nil {
		return nil, err
	}
	return &Group{bridge: l.bridge, handle: asInt(response["layer"])}, nil
}

// SetReverseDepth sets the reverse-depth flag (`ReverseDepth`).
func (l *Layer) SetReverseDepth(value bool) (*Layer, error) {
	if _, err := l.bridge(map[string]any{
		"op": "Layer.reverseDepth", "layer": l.handle, "value": value,
	}); err != nil {
		return nil, err
	}
	return l, nil
}

// AddIndex records a depth index (`AddIndex`).
func (l *Layer) AddIndex(index float64) (*Layer, error) {
	if _, err := l.bridge(map[string]any{
		"op": "Layer.addIndex", "layer": l.handle, "index": index,
	}); err != nil {
		return nil, err
	}
	return l, nil
}

// Indexes returns the depth indexes and bounds.
func (l *Layer) Indexes() (map[string]any, error) {
	return l.bridge(map[string]any{"op": "Layer.indexes", "layer": l.handle})
}

// ChangePosition moves the layer or group to another osu! layer (`ChangePosition`).
func (l *Layer) ChangePosition(osbLayer OsbLayer) (*Layer, error) {
	if _, err := l.bridge(map[string]any{
		"op": "Layer.changePosition", "layer": l.handle, "osbLayer": osbLayer,
	}); err != nil {
		return nil, err
	}
	return l, nil
}

// MoveToTop moves the layer or group on top of its siblings (`MoveToTop`).
func (l *Layer) MoveToTop() (*Layer, error) {
	if _, err := l.bridge(map[string]any{"op": "Layer.moveToTop", "layer": l.handle}); err != nil {
		return nil, err
	}
	return l, nil
}

// MoveToBottom moves the layer or group below its siblings (`MoveToBottom`).
func (l *Layer) MoveToBottom() (*Layer, error) {
	if _, err := l.bridge(map[string]any{"op": "Layer.moveToBottom", "layer": l.handle}); err != nil {
		return nil, err
	}
	return l, nil
}

// Flush removes zero-duration sprites (`Flush`).
func (l *Layer) Flush() (map[string]any, error) {
	return l.bridge(map[string]any{"op": "Layer.flush", "layer": l.handle})
}

// Discard removes the layer or group (`Discard`).
func (l *Layer) Discard() (map[string]any, error) {
	return l.bridge(map[string]any{"op": "Layer.discard", "layer": l.handle})
}

// DiscardSprite removes a sprite from output (`DiscardSprite`).
func (l *Layer) DiscardSprite(sprite *Sprite) (*Layer, error) {
	if _, err := l.bridge(map[string]any{
		"op": "Layer.discardSprite", "layer": l.handle, "sprite": sprite.sprite,
	}); err != nil {
		return nil, err
	}
	return l, nil
}

// Sprite is a storyboard sprite (OsbSprite).
type Sprite struct {
	bridge bridgeFunc
	layer  int
	sprite int
}

// Info returns the sprite's initial state and metadata.
func (s *Sprite) Info() (map[string]any, error) {
	return s.bridge(map[string]any{"op": "Sprite.info", "layer": s.layer, "sprite": s.sprite})
}

// Move adds a move command (`Move`).
func (s *Sprite) Move(startTime, endTime float64, start, end Vector2, easing any) (*Sprite, error) {
	return s.add("move", startTime, endTime, easing, start, end, "")
}

// Scale adds a uniform scale command (`Scale`).
func (s *Sprite) Scale(startTime, endTime, start, end float64, easing any) (*Sprite, error) {
	return s.add("scale", startTime, endTime, easing, start, end, "")
}

// Rotate adds a rotation command (`Rotate`).
func (s *Sprite) Rotate(startTime, endTime, start, end float64, easing any) (*Sprite, error) {
	return s.add("rotate", startTime, endTime, easing, start, end, "")
}

// Fade adds a fade command (`Fade`).
func (s *Sprite) Fade(startTime, endTime, start, end float64, easing any) (*Sprite, error) {
	return s.add("fade", startTime, endTime, easing, start, end, "")
}

// Color adds a color command (`Color`).
func (s *Sprite) Color(startTime, endTime float64, start, end Color4, easing any) (*Sprite, error) {
	return s.add("color", startTime, endTime, easing, start, end, "")
}

// MoveX adds a horizontal move command (`MoveX`).
func (s *Sprite) MoveX(startTime, endTime, start, end float64, easing any) (*Sprite, error) {
	return s.add("moveX", startTime, endTime, easing, start, end, "")
}

// MoveY adds a vertical move command (`MoveY`).
func (s *Sprite) MoveY(startTime, endTime, start, end float64, easing any) (*Sprite, error) {
	return s.add("moveY", startTime, endTime, easing, start, end, "")
}

// ScaleVec adds a per-axis scale command (`ScaleVec`).
func (s *Sprite) ScaleVec(startTime, endTime float64, start, end Vector2, easing any) (*Sprite, error) {
	return s.add("scaleVec", startTime, endTime, easing, start, end, "")
}

// ColorHsb adds a hue/saturation/brightness color command (`ColorHsb`).
func (s *Sprite) ColorHsb(startTime, endTime float64, start, end Color4, easing any) (*Sprite, error) {
	return s.add("colorHsb", startTime, endTime, easing, start, end, "")
}

// Parameter adds a parameter command (`Parameter`).
func (s *Sprite) Parameter(parameter ParameterType, startTime, endTime, start, end float64, easing any) (*Sprite, error) {
	return s.add("parameter", startTime, endTime, easing, start, end, parameter)
}

// FlipH adds a horizontal-flip command (`FlipH`).
func (s *Sprite) FlipH(startTime, endTime float64) (*Sprite, error) {
	return s.add("flipH", startTime, endTime, EASING_NONE, 1, 1, "")
}

// FlipV adds a vertical-flip command (`FlipV`).
func (s *Sprite) FlipV(startTime, endTime float64) (*Sprite, error) {
	return s.add("flipV", startTime, endTime, EASING_NONE, 1, 1, "")
}

// Additive adds an additive-blend command (`Additive`).
func (s *Sprite) Additive(startTime, endTime float64) (*Sprite, error) {
	return s.add("additive", startTime, endTime, EASING_NONE, 1, 1, "")
}

// Anchor adds an animatable origin-offset command (`Anchor`). The offset is in
// texture pixels and is added to the sprite's enum origin.
func (s *Sprite) Anchor(startTime, endTime float64, start, end Vector2, easing any) (*Sprite, error) {
	return s.add("anchor", startTime, endTime, easing, start, end, "")
}

// SetAnchor sets a constant origin offset (a zero-length `Anchor`).
func (s *Sprite) SetAnchor(point Vector2) (*Sprite, error) {
	return s.add("anchor", 0, 0, EASING_NONE, point, point, "")
}

// MoveTo moves the sprite to a position at a time (instant `Move`).
func (s *Sprite) MoveTo(time float64, position Vector2) (*Sprite, error) {
	return s.add("move", time, time, EASING_NONE, position, position, "")
}

// FadeTo sets the opacity at a time (instant `Fade`).
func (s *Sprite) FadeTo(time, opacity float64) (*Sprite, error) {
	return s.add("fade", time, time, EASING_NONE, opacity, opacity, "")
}

// ScaleTo sets the uniform scale at a time (instant `Scale`).
func (s *Sprite) ScaleTo(time, scale float64) (*Sprite, error) {
	return s.add("scale", time, time, EASING_NONE, scale, scale, "")
}

// RotateTo sets the rotation at a time (instant `Rotate`).
func (s *Sprite) RotateTo(time, rotation float64) (*Sprite, error) {
	return s.add("rotate", time, time, EASING_NONE, rotation, rotation, "")
}

// StartLoopGroup opens a loop group (`StartLoopGroup`).
func (s *Sprite) StartLoopGroup(startTime, count float64) (*Sprite, error) {
	if _, err := s.bridge(map[string]any{
		"op": "Sprite.startLoopGroup", "layer": s.layer, "sprite": s.sprite, "startTime": startTime, "count": count,
	}); err != nil {
		return nil, err
	}
	return s, nil
}

// EndGroup closes the active loop/trigger group (`EndGroup`).
func (s *Sprite) EndGroup() (*Sprite, error) {
	if _, err := s.bridge(map[string]any{
		"op": "Sprite.endGroup", "layer": s.layer, "sprite": s.sprite,
	}); err != nil {
		return nil, err
	}
	return s, nil
}

// PositionAt samples the position at a time (`PositionAt`).
func (s *Sprite) PositionAt(time float64) (Vector2, error) {
	state, err := s.stateAt(time)
	if err != nil {
		return Vector2{}, err
	}
	return decodeVector(state["position"]), nil
}

// OpacityAt samples the opacity at a time (`OpacityAt`).
func (s *Sprite) OpacityAt(time float64) (float64, error) {
	state, err := s.stateAt(time)
	if err != nil {
		return 0, err
	}
	if value, ok := state["opacity"].(float64); ok {
		return value, nil
	}
	return 0, nil
}

// AnchorAt samples the origin offset at a time (`AnchorAt`).
func (s *Sprite) AnchorAt(time float64) (Vector2, error) {
	state, err := s.stateAt(time)
	if err != nil {
		return Vector2{}, err
	}
	return decodeVector(state["anchor"]), nil
}

// FlipHAt samples the horizontal flip state at a time (`FlipHAt`).
func (s *Sprite) FlipHAt(time float64) (bool, error) {
	state, err := s.stateAt(time)
	if err != nil {
		return false, err
	}
	value, _ := state["flipH"].(bool)
	return value, nil
}

// FlipVAt samples the vertical flip state at a time (`FlipVAt`).
func (s *Sprite) FlipVAt(time float64) (bool, error) {
	state, err := s.stateAt(time)
	if err != nil {
		return false, err
	}
	value, _ := state["flipV"].(bool)
	return value, nil
}

func (s *Sprite) stateAt(time float64) (map[string]any, error) {
	return s.bridge(map[string]any{
		"op": "Sprite.stateAt", "layer": s.layer, "sprite": s.sprite, "time": time,
	})
}

func decodeVector(value any) Vector2 {
	if object, ok := value.(map[string]any); ok {
		return Vector2{X: asFloat(object["x"]), Y: asFloat(object["y"])}
	}
	return Vector2{}
}

func asFloat(value any) float64 {
	if number, ok := value.(float64); ok {
		return number
	}
	return 0
}

func commandEasingFields(easing any) (Easing, any) {
	switch value := easing.(type) {
	case Easing:
		return value, nil
	case string:
		return Easing(value), nil
	case CubicBezierEasing:
		return EASING_NONE, value
	case *CubicBezierEasing:
		if value != nil {
			return EASING_NONE, *value
		}
		return EASING_NONE, nil
	case []float64:
		if len(value) == 4 {
			return EASING_NONE, map[string]any{
				"x1": value[0], "y1": value[1], "x2": value[2], "y2": value[3],
			}
		}
	case [4]float64:
		return EASING_NONE, map[string]any{
			"x1": value[0], "y1": value[1], "x2": value[2], "y2": value[3],
		}
	}
	return EASING_NONE, nil
}

func (s *Sprite) add(
	kind string,
	startTime, endTime float64,
	easing any,
	start, end any,
	parameter ParameterType,
) (*Sprite, error) {
	easingValue, cubicBezier := commandEasingFields(easing)
	request := map[string]any{
		"op":        "Sprite.command",
		"kind":      kind,
		"layer":     s.layer,
		"sprite":    s.sprite,
		"startTime": startTime,
		"endTime":   endTime,
		"easing":    easingValue,
		"start":     start,
		"end":       end,
	}
	if cubicBezier != nil {
		request["cubicBezier"] = cubicBezier
	}
	if parameter != "" {
		request["parameter"] = parameter
	}
	if _, err := s.bridge(request); err != nil {
		return nil, err
	}
	return s, nil
}
