package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// scene2dBase is the abstract generated base client for Scene2d.
type scene2dBase struct {
	object2dBase
	api         *osb.Scene2dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newScene2dBase(api *osb.Scene2dService, session *osb.ClientSession, owns bool, values ...any) *scene2dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &scene2dBase{object2dBase: *newObject2dBase(session.API.Object2dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *scene2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *scene2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AddTimeline: Add a timeline context to a 2D scene and return the updated scene.
//
// ctx: The request context.
// options: Wire request for `Scene2d.addTimeline` with its payload fields.
//
// returns: The scene with the timeline added
func (c *scene2dBase) AddTimeline(ctx context.Context, options osbClient.Scene2dAddTimelineOptions) (*Scene2d, *http.Response, error) {
	body := osb.NewScene2dAddTimelineRequest(runtimeBindingValue[osb.Scene2d](c.value), options.Timeline)
	value, resp, err := c.api.AddTimeline(ctx).Scene2dAddTimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Scene2d", value).(*Scene2d), resp, nil
}

// ColorAt: Sample the 2d scene's color at a time.
//
// ctx: The request context.
// options: A 2D scene sampling request.
//
// returns: Sample the 2d scene's color at a time.
func (c *scene2dBase) ColorAt(ctx context.Context, options osbClient.Scene2dStateOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewScene2dStateRequest(runtimeBindingValue[osb.Scene2d](c.value), options.Time)
	value, resp, err := c.api.ColorAt(ctx).Scene2dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Configure: Configure the 2d scene's state and return its information.
//
// ctx: The request context.
// options: Update a 2D object's initial state and flags.
//
// returns: Configure the 2d scene's state and return its information.
func (c *scene2dBase) Configure(ctx context.Context, options osbClient.Object2dConfigureOptions) (*osb.Scene2dInfo, *http.Response, error) {
	body := osb.NewObject2dConfigureRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.CommandSplitThreshold != nil {
		body.SetCommandSplitThreshold(*options.CommandSplitThreshold)
	}
	if options.DofDisabled != nil {
		body.SetDofDisabled(*options.DofDisabled)
	}
	if options.DofLevel != nil {
		body.SetDofLevel(*options.DofLevel)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.Faces != nil {
		body.SetFaces(options.Faces)
	}
	if options.FlipH != nil {
		body.SetFlipH(*options.FlipH)
	}
	if options.FlipV != nil {
		body.SetFlipV(*options.FlipV)
	}
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.LodDisabled != nil {
		body.SetLodDisabled(*options.LodDisabled)
	}
	if options.LodLevel != nil {
		body.SetLodLevel(*options.LodLevel)
	}
	if options.Materials != nil {
		body.SetMaterials(options.Materials)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Points != nil {
		body.SetPoints(options.Points)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Thickness != nil {
		body.SetThickness(*options.Thickness)
	}
	if options.Vertices != nil {
		body.SetVertices(options.Vertices)
	}
	return c.api.Configure(ctx).Object2dConfigureRequest(*body).Execute()
}

// CreateAnimation: Create an animation object in the 2d scene.
//
// ctx: The request context.
// options: Create a 2D sprite node value.
//
// returns: Create an animation object in the 2d scene.
func (c *scene2dBase) CreateAnimation(ctx context.Context, options osbClient.Sprite2dCreateOptions) (*Animation2d, *http.Response, error) {
	body := osb.NewSprite2dCreateRequest(options.TexturePath)
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.FrameDelay != nil {
		body.SetFrameDelay(*options.FrameDelay)
	}
	if options.Frames != nil {
		body.SetFrames(*options.Frames)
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
	value, resp, err := c.api.CreateAnimation(ctx).Sprite2dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Animation2d", value).(*Animation2d), resp, nil
}

// CreateCamera2d: Create a 2D camera value for the 2d scene.
//
// ctx: The request context.
// options: A 2D scene camera factory request.
//
// returns: Create a 2D camera value for the 2d scene.
func (c *scene2dBase) CreateCamera2d(ctx context.Context, options osbClient.SceneCameraCreateOptions) (*Camera2d, *http.Response, error) {
	body := osb.NewSceneCameraCreateRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.CreateCamera2d(ctx).SceneCameraCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Camera2d", value).(*Camera2d), resp, nil
}

// CreateCamera3d: Create a 3D camera value for the 2d scene.
//
// ctx: The request context.
// options: A 3D scene camera factory request.
//
// returns: Create a 3D camera value for the 2d scene.
func (c *scene2dBase) CreateCamera3d(ctx context.Context, options osbClient.SceneCamera3dCreateOptions) (*Camera3d, *http.Response, error) {
	body := osb.NewSceneCamera3dCreateRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.CreateCamera3d(ctx).SceneCamera3dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Camera3d", value).(*Camera3d), resp, nil
}

// CreateLine: Create a line object in the 2d scene.
//
// ctx: The request context.
// options: Create a 2D line node referencing a line texture with optional origin and bitmap size.
//
// returns: Create a line object in the 2d scene.
func (c *scene2dBase) CreateLine(ctx context.Context, options osbClient.Line2dCreateOptions) (*Line2d, *http.Response, error) {
	body := osb.NewLine2dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	value, resp, err := c.api.CreateLine(ctx).Line2dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Line2d", value).(*Line2d), resp, nil
}

// CreateMesh: Create a mesh object in the 2d scene.
//
// ctx: The request context.
// options: Create a 2D mesh node with optional texture, origin and bitmap size.
//
// returns: Create a mesh object in the 2d scene.
func (c *scene2dBase) CreateMesh(ctx context.Context, options osbClient.Mesh2dCreateOptions) (*Mesh2d, *http.Response, error) {
	body := osb.NewMesh2dCreateRequest()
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
	value, resp, err := c.api.CreateMesh(ctx).Mesh2dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Mesh2d", value).(*Mesh2d), resp, nil
}

// CreateNode: Create a group node in the 2d scene.
//
// ctx: The request context.
// options: Create an empty 2D group node with an optional name and layer.
//
// returns: Create a group node in the 2d scene.
func (c *scene2dBase) CreateNode(ctx context.Context, options osbClient.Node2dCreateOptions) (*Node2d, *http.Response, error) {
	body := osb.NewNode2dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.CreateNode(ctx).Node2dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node2d", value).(*Node2d), resp, nil
}

// CreateSprite: Create a sprite object in the 2d scene.
//
// ctx: The request context.
// options: Create a 2D sprite node value.
//
// returns: Create a sprite object in the 2d scene.
func (c *scene2dBase) CreateSprite(ctx context.Context, options osbClient.Sprite2dCreateOptions) (*Sprite2d, *http.Response, error) {
	body := osb.NewSprite2dCreateRequest(options.TexturePath)
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.FrameDelay != nil {
		body.SetFrameDelay(*options.FrameDelay)
	}
	if options.Frames != nil {
		body.SetFrames(*options.Frames)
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
	value, resp, err := c.api.CreateSprite(ctx).Sprite2dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Sprite2d", value).(*Sprite2d), resp, nil
}

// CreateTriangle: Create a triangle object in the 2d scene.
//
// ctx: The request context.
// options: Create a 2D triangle node with optional texture, origin and bitmap size.
//
// returns: Create a triangle object in the 2d scene.
func (c *scene2dBase) CreateTriangle(ctx context.Context, options osbClient.Triangle2dCreateOptions) (*Triangle2d, *http.Response, error) {
	body := osb.NewTriangle2dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	value, resp, err := c.api.CreateTriangle(ctx).Triangle2dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Triangle2d", value).(*Triangle2d), resp, nil
}

// GetAnimation: Find an animation node in the 2d scene by index or name.
//
// ctx: The request context.
// options: A generic object lookup request against a scene or the generator runtime.
//
// returns: Find an animation node in the 2d scene by index or name.
func (c *scene2dBase) GetAnimation(ctx context.Context, options osbClient.RuntimeObjectLookupOptions) (*Animation2d, *http.Response, error) {
	body := osb.NewRuntimeObjectLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene(runtimeBindingValue[osb.Scene2d](c.value))
	}
	value, resp, err := c.api.GetAnimation(ctx).RuntimeObjectLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Animation2d", value).(*Animation2d), resp, nil
}

// GetCamera: Find a camera attached to the 2d scene by index or name.
//
// ctx: The request context.
// options: A scene camera lookup request.
//
// returns: Find a camera attached to the 2d scene by index or name.
func (c *scene2dBase) GetCamera(ctx context.Context, options osbClient.SceneCameraLookupOptions) (any, *http.Response, error) {
	body := osb.NewSceneCameraLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene(runtimeBindingValue[osb.Scene2d](c.value))
	}
	value, resp, err := c.api.GetCamera(ctx).SceneCameraLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newSceneCameraClient(c.session, value), resp, nil
}

// GetCamera2d: Find a 2D camera attached to the 2d scene by index or name.
//
// ctx: The request context.
// options: A scene camera lookup request.
//
// returns: Find a 2D camera attached to the 2d scene by index or name.
func (c *scene2dBase) GetCamera2d(ctx context.Context, options osbClient.SceneCameraLookupOptions) (*Camera2d, *http.Response, error) {
	body := osb.NewSceneCameraLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene(runtimeBindingValue[osb.Scene2d](c.value))
	}
	value, resp, err := c.api.GetCamera2d(ctx).SceneCameraLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Camera2d", value).(*Camera2d), resp, nil
}

// GetCamera3d: Find a 3D camera attached to the 2d scene by index or name.
//
// ctx: The request context.
// options: A scene camera lookup request.
//
// returns: Find a 3D camera attached to the 2d scene by index or name.
func (c *scene2dBase) GetCamera3d(ctx context.Context, options osbClient.SceneCameraLookupOptions) (*Camera3d, *http.Response, error) {
	body := osb.NewSceneCameraLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene(runtimeBindingValue[osb.Scene2d](c.value))
	}
	value, resp, err := c.api.GetCamera3d(ctx).SceneCameraLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Camera3d", value).(*Camera3d), resp, nil
}

// GetLine: Find a line node in the 2d scene by index or name.
//
// ctx: The request context.
// options: A generic object lookup request against a scene or the generator runtime.
//
// returns: Find a line node in the 2d scene by index or name.
func (c *scene2dBase) GetLine(ctx context.Context, options osbClient.RuntimeObjectLookupOptions) (*Line2d, *http.Response, error) {
	body := osb.NewRuntimeObjectLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene(runtimeBindingValue[osb.Scene2d](c.value))
	}
	value, resp, err := c.api.GetLine(ctx).RuntimeObjectLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Line2d", value).(*Line2d), resp, nil
}

// GetMesh: Find a mesh node in the 2d scene by index or name.
//
// ctx: The request context.
// options: A generic object lookup request against a scene or the generator runtime.
//
// returns: Find a mesh node in the 2d scene by index or name.
func (c *scene2dBase) GetMesh(ctx context.Context, options osbClient.RuntimeObjectLookupOptions) (*Mesh2d, *http.Response, error) {
	body := osb.NewRuntimeObjectLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene(runtimeBindingValue[osb.Scene2d](c.value))
	}
	value, resp, err := c.api.GetMesh(ctx).RuntimeObjectLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Mesh2d", value).(*Mesh2d), resp, nil
}

// GetNode: Find a node in the 2d scene by index or name.
//
// ctx: The request context.
// options: A generic object lookup request against a scene or the generator runtime.
//
// returns: Find a node in the 2d scene by index or name.
func (c *scene2dBase) GetNode(ctx context.Context, options osbClient.RuntimeObjectLookupOptions) (*Node2d, *http.Response, error) {
	body := osb.NewRuntimeObjectLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene(runtimeBindingValue[osb.Scene2d](c.value))
	}
	value, resp, err := c.api.GetNode(ctx).RuntimeObjectLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node2d", value).(*Node2d), resp, nil
}

// GetSprite: Find a sprite node in the 2d scene by index or name.
//
// ctx: The request context.
// options: A generic object lookup request against a scene or the generator runtime.
//
// returns: Find a sprite node in the 2d scene by index or name.
func (c *scene2dBase) GetSprite(ctx context.Context, options osbClient.RuntimeObjectLookupOptions) (*Sprite2d, *http.Response, error) {
	body := osb.NewRuntimeObjectLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene(runtimeBindingValue[osb.Scene2d](c.value))
	}
	value, resp, err := c.api.GetSprite(ctx).RuntimeObjectLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Sprite2d", value).(*Sprite2d), resp, nil
}

// GetTriangle: Find a triangle node in the 2d scene by index or name.
//
// ctx: The request context.
// options: A generic object lookup request against a scene or the generator runtime.
//
// returns: Find a triangle node in the 2d scene by index or name.
func (c *scene2dBase) GetTriangle(ctx context.Context, options osbClient.RuntimeObjectLookupOptions) (*Triangle2d, *http.Response, error) {
	body := osb.NewRuntimeObjectLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene(runtimeBindingValue[osb.Scene2d](c.value))
	}
	value, resp, err := c.api.GetTriangle(ctx).RuntimeObjectLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Triangle2d", value).(*Triangle2d), resp, nil
}

// Info: Return the 2d scene's identity, root, timeline and bake information.
//
// ctx: The request context.
//
// returns: Return the 2d scene's identity, root, timeline and bake information.
func (c *scene2dBase) Info(ctx context.Context) (*osb.Scene2dInfo, *http.Response, error) {
	body := osb.NewScene2dRequest(runtimeBindingValue[osb.Scene2d](c.value))
	return c.api.Info(ctx).Scene2dRequest(*body).Execute()
}

// OpacityAt: Sample the 2d scene's opacity at a time.
//
// ctx: The request context.
// options: A 2D scene sampling request.
//
// returns: Sample the 2d scene's opacity at a time.
func (c *scene2dBase) OpacityAt(ctx context.Context, options osbClient.Scene2dStateOptions) (float64, *http.Response, error) {
	body := osb.NewScene2dStateRequest(runtimeBindingValue[osb.Scene2d](c.value), options.Time)
	value, resp, err := c.api.OpacityAt(ctx).Scene2dStateRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// PositionAt: Sample the 2d scene's position at a time.
//
// ctx: The request context.
// options: A 2D scene sampling request.
//
// returns: Sample the 2d scene's position at a time.
func (c *scene2dBase) PositionAt(ctx context.Context, options osbClient.Scene2dStateOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewScene2dStateRequest(runtimeBindingValue[osb.Scene2d](c.value), options.Time)
	value, resp, err := c.api.PositionAt(ctx).Scene2dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// RotationAt: Sample the 2d scene's rotation at a time.
//
// ctx: The request context.
// options: A 2D scene sampling request.
//
// returns: Sample the 2d scene's rotation at a time.
func (c *scene2dBase) RotationAt(ctx context.Context, options osbClient.Scene2dStateOptions) (float64, *http.Response, error) {
	body := osb.NewScene2dStateRequest(runtimeBindingValue[osb.Scene2d](c.value), options.Time)
	value, resp, err := c.api.RotationAt(ctx).Scene2dStateRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleAt: Sample the 2d scene's scale at a time.
//
// ctx: The request context.
// options: A 2D scene sampling request.
//
// returns: Sample the 2d scene's scale at a time.
func (c *scene2dBase) ScaleAt(ctx context.Context, options osbClient.Scene2dStateOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewScene2dStateRequest(runtimeBindingValue[osb.Scene2d](c.value), options.Time)
	value, resp, err := c.api.ScaleAt(ctx).Scene2dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// SetInitialState: Update the 2d scene's initial state and return its information.
//
// ctx: The request context.
// options: Update a 2D object's initial state and flags.
//
// returns: Update the 2d scene's initial state and return its information.
func (c *scene2dBase) SetInitialState(ctx context.Context, options osbClient.Object2dConfigureOptions) (*osb.Scene2dInfo, *http.Response, error) {
	body := osb.NewObject2dConfigureRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.CommandSplitThreshold != nil {
		body.SetCommandSplitThreshold(*options.CommandSplitThreshold)
	}
	if options.DofDisabled != nil {
		body.SetDofDisabled(*options.DofDisabled)
	}
	if options.DofLevel != nil {
		body.SetDofLevel(*options.DofLevel)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.Faces != nil {
		body.SetFaces(options.Faces)
	}
	if options.FlipH != nil {
		body.SetFlipH(*options.FlipH)
	}
	if options.FlipV != nil {
		body.SetFlipV(*options.FlipV)
	}
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.LodDisabled != nil {
		body.SetLodDisabled(*options.LodDisabled)
	}
	if options.LodLevel != nil {
		body.SetLodLevel(*options.LodLevel)
	}
	if options.Materials != nil {
		body.SetMaterials(options.Materials)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetObject(runtimeBindingValue[osb.Object2d](c.value))
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Points != nil {
		body.SetPoints(options.Points)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Thickness != nil {
		body.SetThickness(*options.Thickness)
	}
	if options.Vertices != nil {
		body.SetVertices(options.Vertices)
	}
	return c.api.SetInitialState(ctx).Object2dConfigureRequest(*body).Execute()
}

// StateAt: Sample the 2d scene's state at a time.
//
// ctx: The request context.
// options: A 2D scene sampling request.
//
// returns: Sample the 2d scene's state at a time.
func (c *scene2dBase) StateAt(ctx context.Context, options osbClient.Scene2dStateOptions) (*osb.Scene2dState, *http.Response, error) {
	body := osb.NewScene2dStateRequest(runtimeBindingValue[osb.Scene2d](c.value), options.Time)
	return c.api.StateAt(ctx).Scene2dStateRequest(*body).Execute()
}

// WorldColorAt: Sample the 2d scene's world color at a time.
//
// ctx: The request context.
// options: A 2D scene sampling request.
//
// returns: Sample the 2d scene's world color at a time.
func (c *scene2dBase) WorldColorAt(ctx context.Context, options osbClient.Scene2dStateOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewScene2dStateRequest(runtimeBindingValue[osb.Scene2d](c.value), options.Time)
	value, resp, err := c.api.WorldColorAt(ctx).Scene2dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldOpacityAt: Sample the 2d scene's world opacity at a time.
//
// ctx: The request context.
// options: A 2D scene sampling request.
//
// returns: Sample the 2d scene's world opacity at a time.
func (c *scene2dBase) WorldOpacityAt(ctx context.Context, options osbClient.Scene2dStateOptions) (float64, *http.Response, error) {
	body := osb.NewScene2dStateRequest(runtimeBindingValue[osb.Scene2d](c.value), options.Time)
	value, resp, err := c.api.WorldOpacityAt(ctx).Scene2dStateRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// WorldPositionAt: Sample the 2d scene's world position at a time.
//
// ctx: The request context.
// options: A 2D scene sampling request.
//
// returns: Sample the 2d scene's world position at a time.
func (c *scene2dBase) WorldPositionAt(ctx context.Context, options osbClient.Scene2dStateOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewScene2dStateRequest(runtimeBindingValue[osb.Scene2d](c.value), options.Time)
	value, resp, err := c.api.WorldPositionAt(ctx).Scene2dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldRotationAt: Sample the 2d scene's world rotation at a time.
//
// ctx: The request context.
// options: A 2D scene sampling request.
//
// returns: Sample the 2d scene's world rotation at a time.
func (c *scene2dBase) WorldRotationAt(ctx context.Context, options osbClient.Scene2dStateOptions) (float64, *http.Response, error) {
	body := osb.NewScene2dStateRequest(runtimeBindingValue[osb.Scene2d](c.value), options.Time)
	value, resp, err := c.api.WorldRotationAt(ctx).Scene2dStateRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// WorldScaleAt: Sample the 2d scene's world scale at a time.
//
// ctx: The request context.
// options: A 2D scene sampling request.
//
// returns: Sample the 2d scene's world scale at a time.
func (c *scene2dBase) WorldScaleAt(ctx context.Context, options osbClient.Scene2dStateOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewScene2dStateRequest(runtimeBindingValue[osb.Scene2d](c.value), options.Time)
	value, resp, err := c.api.WorldScaleAt(ctx).Scene2dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
