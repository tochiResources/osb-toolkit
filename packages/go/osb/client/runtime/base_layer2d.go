package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// layer2dBase is the abstract generated base client for Layer2d.
type layer2dBase struct {
	api         *osb.Layer2dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newLayer2dBase(api *osb.Layer2dService, session *osb.ClientSession, owns bool, values ...any) *layer2dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &layer2dBase{api: api, session: session, ownsSession: owns, value: value}
}

// Close releases this client's native bridge if it owns one.
func (c *layer2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *layer2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// CreateAnimation: Create a 2D animation on the layer; the layer is assigned from this layer.
//
// ctx: The request context.
// options: Create a 2D sprite or animation on a layer.
//
// returns: Create a 2D animation on the layer; the layer is assigned from this layer.
func (c *layer2dBase) CreateAnimation(ctx context.Context, options osbClient.Layer2dSpriteCreateOptions) (*Animation2d, *http.Response, error) {
	body := osb.NewLayer2dSpriteCreateRequest(options.TexturePath, runtimeBindingValue[osb.Layer2d](c.value))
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
	value, resp, err := c.api.CreateAnimation(ctx).Layer2dSpriteCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Animation2d", value).(*Animation2d), resp, nil
}

// CreateGameplayCursor2d: Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
//
// ctx: The request context.
// options: Create an autopilot/replay cursor on a 2D layer as one node of sprite children.
//
// returns: Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
func (c *layer2dBase) CreateGameplayCursor2d(ctx context.Context, options osbClient.Layer2dAutopilotCursorCreateOptions) (*Node2d, *http.Response, error) {
	body := osb.NewLayer2dAutopilotCursorCreateRequest(runtimeBindingValue[osb.Layer2d](c.value))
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
	value, resp, err := c.api.CreateGameplayCursor2d(ctx).Layer2dAutopilotCursorCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node2d", value).(*Node2d), resp, nil
}

// CreateGameplayHitobjects2d: Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
//
// ctx: The request context.
// options: Create the beatmap's hit objects on a 2D layer as one node of sprite children.
//
// returns: Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
func (c *layer2dBase) CreateGameplayHitobjects2d(ctx context.Context, options osbClient.Layer2dHitobjectsCreateOptions) (*Node2d, *http.Response, error) {
	body := osb.NewLayer2dHitobjectsCreateRequest(runtimeBindingValue[osb.Layer2d](c.value))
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
	value, resp, err := c.api.CreateGameplayHitobjects2d(ctx).Layer2dHitobjectsCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node2d", value).(*Node2d), resp, nil
}

// CreateGameplaySpinners2d: Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
//
// ctx: The request context.
// options: Create the beatmap's spinners on a 2D layer as one node of sprite children.
//
// returns: Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
func (c *layer2dBase) CreateGameplaySpinners2d(ctx context.Context, options osbClient.Layer2dSpinnerCreateOptions) (*Node2d, *http.Response, error) {
	body := osb.NewLayer2dSpinnerCreateRequest(runtimeBindingValue[osb.Layer2d](c.value))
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
	value, resp, err := c.api.CreateGameplaySpinners2d(ctx).Layer2dSpinnerCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node2d", value).(*Node2d), resp, nil
}

// CreateLine: Create a 2D line on the layer; the layer is assigned from this layer.
//
// ctx: The request context.
// options: Create a 2D line on a layer.
//
// returns: Create a 2D line on the layer; the layer is assigned from this layer.
func (c *layer2dBase) CreateLine(ctx context.Context, options osbClient.Layer2dLineCreateOptions) (*Line2d, *http.Response, error) {
	body := osb.NewLayer2dLineCreateRequest(options.TexturePath, runtimeBindingValue[osb.Layer2d](c.value))
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	value, resp, err := c.api.CreateLine(ctx).Layer2dLineCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Line2d", value).(*Line2d), resp, nil
}

// CreateMesh: Create a 2D mesh on the layer; the layer is assigned from this layer.
//
// ctx: The request context.
// options: Create a 2D mesh on a layer.
//
// returns: Create a 2D mesh on the layer; the layer is assigned from this layer.
func (c *layer2dBase) CreateMesh(ctx context.Context, options osbClient.Layer2dMeshCreateOptions) (*Mesh2d, *http.Response, error) {
	body := osb.NewLayer2dMeshCreateRequest(runtimeBindingValue[osb.Layer2d](c.value))
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	value, resp, err := c.api.CreateMesh(ctx).Layer2dMeshCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Mesh2d", value).(*Mesh2d), resp, nil
}

// CreateSprite: Create a 2D sprite on the layer; the layer is assigned from this layer.
//
// ctx: The request context.
// options: Create a 2D sprite or animation on a layer.
//
// returns: Create a 2D sprite on the layer; the layer is assigned from this layer.
func (c *layer2dBase) CreateSprite(ctx context.Context, options osbClient.Layer2dSpriteCreateOptions) (*Sprite2d, *http.Response, error) {
	body := osb.NewLayer2dSpriteCreateRequest(options.TexturePath, runtimeBindingValue[osb.Layer2d](c.value))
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
	value, resp, err := c.api.CreateSprite(ctx).Layer2dSpriteCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Sprite2d", value).(*Sprite2d), resp, nil
}

// CreateText: Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
//
// ctx: The request context.
// options: Create a text on a 2D layer: a parent node at `position` holding one centred sprite child per letter, word, sentence, line or paragraph, in reading order.
//
// returns: Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
func (c *layer2dBase) CreateText(ctx context.Context, options osbClient.Layer2dTextCreateOptions) (*Node2d, *http.Response, error) {
	body := osb.NewLayer2dTextCreateRequest(runtimeBindingValue[osb.Layer2d](c.value), options.Text)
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
	value, resp, err := c.api.CreateText(ctx).Layer2dTextCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node2d", value).(*Node2d), resp, nil
}

// CreateTriangle: Create a 2D triangle on the layer; the layer is assigned from this layer.
//
// ctx: The request context.
// options: Create a 2D triangle on a layer.
//
// returns: Create a 2D triangle on the layer; the layer is assigned from this layer.
func (c *layer2dBase) CreateTriangle(ctx context.Context, options osbClient.Layer2dTriangleCreateOptions) (*Triangle2d, *http.Response, error) {
	body := osb.NewLayer2dTriangleCreateRequest(options.TexturePath, runtimeBindingValue[osb.Layer2d](c.value))
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	value, resp, err := c.api.CreateTriangle(ctx).Layer2dTriangleCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Triangle2d", value).(*Triangle2d), resp, nil
}

// GetAnimation: Look up a 2D animation created on the layer by index or name.
//
// ctx: The request context.
// options: Look up a 2D object created on a layer by index or name.
//
// returns: Look up a 2D animation created on the layer by index or name.
func (c *layer2dBase) GetAnimation(ctx context.Context, options osbClient.Layer2dObjectOptions) (*Animation2d, *http.Response, error) {
	body := osb.NewLayer2dObjectRequest(runtimeBindingValue[osb.Layer2d](c.value))
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.GetAnimation(ctx).Layer2dObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Animation2d", value).(*Animation2d), resp, nil
}

// GetLine: Look up a 2D line created on the layer by index or name.
//
// ctx: The request context.
// options: Look up a 2D object created on a layer by index or name.
//
// returns: Look up a 2D line created on the layer by index or name.
func (c *layer2dBase) GetLine(ctx context.Context, options osbClient.Layer2dObjectOptions) (*Line2d, *http.Response, error) {
	body := osb.NewLayer2dObjectRequest(runtimeBindingValue[osb.Layer2d](c.value))
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.GetLine(ctx).Layer2dObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Line2d", value).(*Line2d), resp, nil
}

// GetMesh: Look up a 2D mesh created on the layer by index or name.
//
// ctx: The request context.
// options: Look up a 2D object created on a layer by index or name.
//
// returns: Look up a 2D mesh created on the layer by index or name.
func (c *layer2dBase) GetMesh(ctx context.Context, options osbClient.Layer2dObjectOptions) (*Mesh2d, *http.Response, error) {
	body := osb.NewLayer2dObjectRequest(runtimeBindingValue[osb.Layer2d](c.value))
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.GetMesh(ctx).Layer2dObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Mesh2d", value).(*Mesh2d), resp, nil
}

// GetSprite: Look up a 2D sprite created on the layer by index or name.
//
// ctx: The request context.
// options: Look up a 2D object created on a layer by index or name.
//
// returns: Look up a 2D sprite created on the layer by index or name.
func (c *layer2dBase) GetSprite(ctx context.Context, options osbClient.Layer2dObjectOptions) (*Sprite2d, *http.Response, error) {
	body := osb.NewLayer2dObjectRequest(runtimeBindingValue[osb.Layer2d](c.value))
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.GetSprite(ctx).Layer2dObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Sprite2d", value).(*Sprite2d), resp, nil
}

// GetTriangle: Look up a 2D triangle created on the layer by index or name.
//
// ctx: The request context.
// options: Look up a 2D object created on a layer by index or name.
//
// returns: Look up a 2D triangle created on the layer by index or name.
func (c *layer2dBase) GetTriangle(ctx context.Context, options osbClient.Layer2dObjectOptions) (*Triangle2d, *http.Response, error) {
	body := osb.NewLayer2dObjectRequest(runtimeBindingValue[osb.Layer2d](c.value))
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.GetTriangle(ctx).Layer2dObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Triangle2d", value).(*Triangle2d), resp, nil
}
