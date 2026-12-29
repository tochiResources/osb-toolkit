package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// layer3dBase is the abstract generated base client for Layer3d.
type layer3dBase struct {
	api         *osb.Layer3dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newLayer3dBase(api *osb.Layer3dService, session *osb.ClientSession, owns bool, values ...any) *layer3dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &layer3dBase{api: api, session: session, ownsSession: owns, value: value}
}

// Close releases this client's native bridge if it owns one.
func (c *layer3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *layer3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// CreateAnimation: Create a 3D animation on the layer; the layer is assigned from this layer.
//
// ctx: The request context.
// options: Create a 3D sprite or animation on a layer.
//
// returns: Create a 3D animation on the layer; the layer is assigned from this layer.
func (c *layer3dBase) CreateAnimation(ctx context.Context, options osbClient.Layer3dSpriteCreateOptions) (*Animation3d, *http.Response, error) {
	body := osb.NewLayer3dSpriteCreateRequest(options.TexturePath, runtimeBindingValue[osb.Layer3d](c.value))
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.DofDisabled != nil {
		body.SetDofDisabled(*options.DofDisabled)
	}
	if options.DofLevel != nil {
		body.SetDofLevel(*options.DofLevel)
	}
	if options.DofSprites != nil {
		body.SetDofSprites(options.DofSprites)
	}
	if options.FrameDelay != nil {
		body.SetFrameDelay(*options.FrameDelay)
	}
	if options.Frames != nil {
		body.SetFrames(*options.Frames)
	}
	if options.LodDisabled != nil {
		body.SetLodDisabled(*options.LodDisabled)
	}
	if options.LodLevel != nil {
		body.SetLodLevel(*options.LodLevel)
	}
	if options.LodSprites != nil {
		body.SetLodSprites(options.LodSprites)
	}
	if options.LoopType != nil {
		body.SetLoopType(*options.LoopType)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	value, resp, err := c.api.CreateAnimation(ctx).Layer3dSpriteCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Animation3d", value).(*Animation3d), resp, nil
}

// CreateGameplayCursor3d: Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
//
// ctx: The request context.
// options: Create an autopilot/replay cursor on a 3D layer as one node of sprite children.
//
// returns: Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
func (c *layer3dBase) CreateGameplayCursor3d(ctx context.Context, options osbClient.Layer3dAutopilotCursorCreateOptions) (*Node3d, *http.Response, error) {
	body := osb.NewLayer3dAutopilotCursorCreateRequest(runtimeBindingValue[osb.Layer3d](c.value))
	if options.Beatmap != nil {
		body.SetBeatmap(*options.Beatmap)
	}
	if options.Directory != nil {
		body.SetDirectory(*options.Directory)
	}
	if options.Gameplay != nil {
		body.SetGameplay(*options.Gameplay)
	}
	if options.Mods != nil {
		body.SetMods(options.Mods)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.ReplayMode != nil {
		body.SetReplayMode(*options.ReplayMode)
	}
	if options.ReplayPath != nil {
		body.SetReplayPath(*options.ReplayPath)
	}
	if options.SkinPath != nil {
		body.SetSkinPath(*options.SkinPath)
	}
	value, resp, err := c.api.CreateGameplayCursor3d(ctx).Layer3dAutopilotCursorCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node3d", value).(*Node3d), resp, nil
}

// CreateGameplayHitobjects3d: Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
//
// ctx: The request context.
// options: Create the beatmap's hit objects on a 3D layer as one node of sprite children.
//
// returns: Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
func (c *layer3dBase) CreateGameplayHitobjects3d(ctx context.Context, options osbClient.Layer3dHitobjectsCreateOptions) (*Node3d, *http.Response, error) {
	body := osb.NewLayer3dHitobjectsCreateRequest(runtimeBindingValue[osb.Layer3d](c.value))
	if options.Beatmap != nil {
		body.SetBeatmap(*options.Beatmap)
	}
	if options.Directory != nil {
		body.SetDirectory(*options.Directory)
	}
	if options.Gameplay != nil {
		body.SetGameplay(*options.Gameplay)
	}
	if options.Mods != nil {
		body.SetMods(options.Mods)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.SkinPath != nil {
		body.SetSkinPath(*options.SkinPath)
	}
	value, resp, err := c.api.CreateGameplayHitobjects3d(ctx).Layer3dHitobjectsCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node3d", value).(*Node3d), resp, nil
}

// CreateGameplaySpinners3d: Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
//
// ctx: The request context.
// options: Create the beatmap's spinners on a 3D layer as one node of sprite children.
//
// returns: Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
func (c *layer3dBase) CreateGameplaySpinners3d(ctx context.Context, options osbClient.Layer3dSpinnerCreateOptions) (*Node3d, *http.Response, error) {
	body := osb.NewLayer3dSpinnerCreateRequest(runtimeBindingValue[osb.Layer3d](c.value))
	if options.Beatmap != nil {
		body.SetBeatmap(*options.Beatmap)
	}
	if options.Directory != nil {
		body.SetDirectory(*options.Directory)
	}
	if options.Gameplay != nil {
		body.SetGameplay(*options.Gameplay)
	}
	if options.Mods != nil {
		body.SetMods(options.Mods)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.SkinPath != nil {
		body.SetSkinPath(*options.SkinPath)
	}
	value, resp, err := c.api.CreateGameplaySpinners3d(ctx).Layer3dSpinnerCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node3d", value).(*Node3d), resp, nil
}

// CreateLine: Create a 3D line on the layer; the layer is assigned from this layer.
//
// ctx: The request context.
// options: Create a 3D line on a layer.
//
// returns: Create a 3D line on the layer; the layer is assigned from this layer.
func (c *layer3dBase) CreateLine(ctx context.Context, options osbClient.Layer3dLineCreateOptions) (*Line3d, *http.Response, error) {
	body := osb.NewLayer3dLineCreateRequest(options.TexturePath, runtimeBindingValue[osb.Layer3d](c.value))
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	value, resp, err := c.api.CreateLine(ctx).Layer3dLineCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Line3d", value).(*Line3d), resp, nil
}

// CreateLineEx: Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
//
// ctx: The request context.
// options: Create an extended 3D line (edge/cap sprites) on a layer.
//
// returns: Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
func (c *layer3dBase) CreateLineEx(ctx context.Context, options osbClient.Layer3dLineExCreateOptions) (*Line3d, *http.Response, error) {
	body := osb.NewLayer3dLineExCreateRequest(options.TexturePath, runtimeBindingValue[osb.Layer3d](c.value))
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.CapOverlap != nil {
		body.SetCapOverlap(*options.CapOverlap)
	}
	if options.CapSprite != nil {
		body.SetCapSprite(*options.CapSprite)
	}
	if options.EdgeOverlap != nil {
		body.SetEdgeOverlap(*options.EdgeOverlap)
	}
	if options.EdgeSprite != nil {
		body.SetEdgeSprite(*options.EdgeSprite)
	}
	if options.EnableEndCap != nil {
		body.SetEnableEndCap(*options.EnableEndCap)
	}
	if options.EnableStartCap != nil {
		body.SetEnableStartCap(*options.EnableStartCap)
	}
	if options.EndThickness != nil {
		body.SetEndThickness(*options.EndThickness)
	}
	if options.OrientedCaps != nil {
		body.SetOrientedCaps(*options.OrientedCaps)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.StartThickness != nil {
		body.SetStartThickness(*options.StartThickness)
	}
	value, resp, err := c.api.CreateLineEx(ctx).Layer3dLineExCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Line3d", value).(*Line3d), resp, nil
}

// CreateMesh: Create a 3D mesh on the layer; the layer is assigned from this layer.
//
// ctx: The request context.
// options: Create a 3D mesh on a layer.
//
// returns: Create a 3D mesh on the layer; the layer is assigned from this layer.
func (c *layer3dBase) CreateMesh(ctx context.Context, options osbClient.Layer3dMeshCreateOptions) (*Mesh3d, *http.Response, error) {
	body := osb.NewLayer3dMeshCreateRequest(runtimeBindingValue[osb.Layer3d](c.value))
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.CreateMesh(ctx).Layer3dMeshCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Mesh3d", value).(*Mesh3d), resp, nil
}

// CreateSprite: Create a 3D sprite on the layer; the layer is assigned from this layer.
//
// ctx: The request context.
// options: Create a 3D sprite or animation on a layer.
//
// returns: Create a 3D sprite on the layer; the layer is assigned from this layer.
func (c *layer3dBase) CreateSprite(ctx context.Context, options osbClient.Layer3dSpriteCreateOptions) (*Sprite3d, *http.Response, error) {
	body := osb.NewLayer3dSpriteCreateRequest(options.TexturePath, runtimeBindingValue[osb.Layer3d](c.value))
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.DofDisabled != nil {
		body.SetDofDisabled(*options.DofDisabled)
	}
	if options.DofLevel != nil {
		body.SetDofLevel(*options.DofLevel)
	}
	if options.DofSprites != nil {
		body.SetDofSprites(options.DofSprites)
	}
	if options.FrameDelay != nil {
		body.SetFrameDelay(*options.FrameDelay)
	}
	if options.Frames != nil {
		body.SetFrames(*options.Frames)
	}
	if options.LodDisabled != nil {
		body.SetLodDisabled(*options.LodDisabled)
	}
	if options.LodLevel != nil {
		body.SetLodLevel(*options.LodLevel)
	}
	if options.LodSprites != nil {
		body.SetLodSprites(options.LodSprites)
	}
	if options.LoopType != nil {
		body.SetLoopType(*options.LoopType)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	value, resp, err := c.api.CreateSprite(ctx).Layer3dSpriteCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Sprite3d", value).(*Sprite3d), resp, nil
}

// CreateText: Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
//
// ctx: The request context.
// options: Create a text on a 3D layer: a parent node at `position` holding one centred sprite child per letter, word, sentence, line or paragraph, in reading order, laid out on the node's XY plane.
//
// returns: Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
func (c *layer3dBase) CreateText(ctx context.Context, options osbClient.Layer3dTextCreateOptions) (*Node3d, *http.Response, error) {
	body := osb.NewLayer3dTextCreateRequest(runtimeBindingValue[osb.Layer3d](c.value), options.Text)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Directory != nil {
		body.SetDirectory(*options.Directory)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Style != nil {
		body.SetStyle(*options.Style)
	}
	if options.Unit != nil {
		body.SetUnit(*options.Unit)
	}
	value, resp, err := c.api.CreateText(ctx).Layer3dTextCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node3d", value).(*Node3d), resp, nil
}

// CreateTriangle: Create a 3D triangle on the layer; the layer is assigned from this layer.
//
// ctx: The request context.
// options: Create a 3D triangle on a layer.
//
// returns: Create a 3D triangle on the layer; the layer is assigned from this layer.
func (c *layer3dBase) CreateTriangle(ctx context.Context, options osbClient.Layer3dTriangleCreateOptions) (*Triangle3d, *http.Response, error) {
	body := osb.NewLayer3dTriangleCreateRequest(options.TexturePath, runtimeBindingValue[osb.Layer3d](c.value))
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	value, resp, err := c.api.CreateTriangle(ctx).Layer3dTriangleCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Triangle3d", value).(*Triangle3d), resp, nil
}

// GetAnimation: Look up a 3D animation created on the layer by index or name.
//
// ctx: The request context.
// options: Look up a 3D object created on a layer by index or name.
//
// returns: Look up a 3D animation created on the layer by index or name.
func (c *layer3dBase) GetAnimation(ctx context.Context, options osbClient.Layer3dObjectOptions) (*Animation3d, *http.Response, error) {
	body := osb.NewLayer3dObjectRequest(runtimeBindingValue[osb.Layer3d](c.value))
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.GetAnimation(ctx).Layer3dObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Animation3d", value).(*Animation3d), resp, nil
}

// GetLine: Look up a 3D line created on the layer by index or name.
//
// ctx: The request context.
// options: Look up a 3D object created on a layer by index or name.
//
// returns: Look up a 3D line created on the layer by index or name.
func (c *layer3dBase) GetLine(ctx context.Context, options osbClient.Layer3dObjectOptions) (*Line3d, *http.Response, error) {
	body := osb.NewLayer3dObjectRequest(runtimeBindingValue[osb.Layer3d](c.value))
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.GetLine(ctx).Layer3dObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Line3d", value).(*Line3d), resp, nil
}

// GetMesh: Look up a 3D mesh created on the layer by index or name.
//
// ctx: The request context.
// options: Look up a 3D object created on a layer by index or name.
//
// returns: Look up a 3D mesh created on the layer by index or name.
func (c *layer3dBase) GetMesh(ctx context.Context, options osbClient.Layer3dObjectOptions) (*Mesh3d, *http.Response, error) {
	body := osb.NewLayer3dObjectRequest(runtimeBindingValue[osb.Layer3d](c.value))
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.GetMesh(ctx).Layer3dObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Mesh3d", value).(*Mesh3d), resp, nil
}

// GetSprite: Look up a 3D sprite created on the layer by index or name.
//
// ctx: The request context.
// options: Look up a 3D object created on a layer by index or name.
//
// returns: Look up a 3D sprite created on the layer by index or name.
func (c *layer3dBase) GetSprite(ctx context.Context, options osbClient.Layer3dObjectOptions) (*Sprite3d, *http.Response, error) {
	body := osb.NewLayer3dObjectRequest(runtimeBindingValue[osb.Layer3d](c.value))
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.GetSprite(ctx).Layer3dObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Sprite3d", value).(*Sprite3d), resp, nil
}

// GetTriangle: Look up a 3D triangle created on the layer by index or name.
//
// ctx: The request context.
// options: Look up a 3D object created on a layer by index or name.
//
// returns: Look up a 3D triangle created on the layer by index or name.
func (c *layer3dBase) GetTriangle(ctx context.Context, options osbClient.Layer3dObjectOptions) (*Triangle3d, *http.Response, error) {
	body := osb.NewLayer3dObjectRequest(runtimeBindingValue[osb.Layer3d](c.value))
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.GetTriangle(ctx).Layer3dObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Triangle3d", value).(*Triangle3d), resp, nil
}
