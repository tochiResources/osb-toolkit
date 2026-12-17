package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// scene3dBase is the abstract generated base client for Scene3d.
type scene3dBase struct {
	object3dBase
	api         *osb.Scene3dService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newScene3dBase(api *osb.Scene3dService, session *osb.ClientSession, owns bool, values ...any) *scene3dBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &scene3dBase{object3dBase: *newObject3dBase(session.API.Object3dAPI, session, false, values...),
		api: api, session: session, ownsSession: owns, value: value,
	}
}

// Close releases this client's native bridge if it owns one.
func (c *scene3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *scene3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AddTimeline: Add a timeline context to a 3D scene and return the updated scene.
//
// ctx: The request context.
// options: Wire request for `Scene3d.addTimeline` with its payload fields.
//
// returns: The scene with the timeline added
func (c *scene3dBase) AddTimeline(ctx context.Context, options osbClient.Scene3dAddTimelineOptions) (*Scene3d, *http.Response, error) {
	body := osb.NewScene3dAddTimelineRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Timeline)
	value, resp, err := c.api.AddTimeline(ctx).Scene3dAddTimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Scene3d", value).(*Scene3d), resp, nil
}

// ColorAt: Sample the 3d scene's color at a time.
//
// ctx: The request context.
// options: A 3D scene sampling request.
//
// returns: Sample the 3d scene's color at a time.
func (c *scene3dBase) ColorAt(ctx context.Context, options osbClient.Scene3dStateOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewScene3dStateRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Time)
	value, resp, err := c.api.ColorAt(ctx).Scene3dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Configure: Configure the 3d scene's state and return its information.
//
// ctx: The request context.
// options: Update a 3D object's initial state and flags.
//
// returns: Configure the 3d scene's state and return its information.
func (c *scene3dBase) Configure(ctx context.Context, options osbClient.Object3dConfigureOptions) (*osb.Scene3dInfo, *http.Response, error) {
	body := osb.NewObject3dConfigureRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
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
	if options.Dimensions != nil {
		body.SetDimensions(*options.Dimensions)
	}
	if options.DofDisabled != nil {
		body.SetDofDisabled(*options.DofDisabled)
	}
	if options.DofLevel != nil {
		body.SetDofLevel(*options.DofLevel)
	}
	if options.End != nil {
		body.SetEnd(options.End)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.Faces != nil {
		body.SetFaces(options.Faces)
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
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Orientation != nil {
		body.SetOrientation(*options.Orientation)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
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
	if options.RotationX != nil {
		body.SetRotationX(*options.RotationX)
	}
	if options.RotationY != nil {
		body.SetRotationY(*options.RotationY)
	}
	if options.RotationZ != nil {
		body.SetRotationZ(*options.RotationZ)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Start != nil {
		body.SetStart(options.Start)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Thickness != nil {
		body.SetThickness(options.Thickness)
	}
	if options.Vertices != nil {
		body.SetVertices(options.Vertices)
	}
	if options.ZDepth != nil {
		body.SetZDepth(*options.ZDepth)
	}
	return c.api.Configure(ctx).Object3dConfigureRequest(*body).Execute()
}

// CreateAnimation: Create an animation object in the 3d scene.
//
// ctx: The request context.
// options: Create a 3D sprite node value.
//
// returns: Create an animation object in the 3d scene.
func (c *scene3dBase) CreateAnimation(ctx context.Context, options osbClient.Sprite3dCreateOptions) (*Animation3d, *http.Response, error) {
	body := osb.NewSprite3dCreateRequest(options.TexturePath)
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
	value, resp, err := c.api.CreateAnimation(ctx).Sprite3dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Animation3d", value).(*Animation3d), resp, nil
}

// CreateCamera2d: Create a 2D camera value for the 3d scene.
//
// ctx: The request context.
// options: A 2D scene camera factory request.
//
// returns: Create a 2D camera value for the 3d scene.
func (c *scene3dBase) CreateCamera2d(ctx context.Context, options osbClient.SceneCameraCreateOptions) (*Camera2d, *http.Response, error) {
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

// CreateCamera3d: Create a 3D camera value for the 3d scene.
//
// ctx: The request context.
// options: A 3D scene camera factory request.
//
// returns: Create a 3D camera value for the 3d scene.
func (c *scene3dBase) CreateCamera3d(ctx context.Context, options osbClient.SceneCamera3dCreateOptions) (*Camera3d, *http.Response, error) {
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

// CreateLine: Create a line object in the 3d scene.
//
// ctx: The request context.
// options: Create a 3D line node referencing a line texture with optional origin and bitmap size.
//
// returns: Create a line object in the 3d scene.
func (c *scene3dBase) CreateLine(ctx context.Context, options osbClient.Line3dCreateOptions) (*Line3d, *http.Response, error) {
	body := osb.NewLine3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	value, resp, err := c.api.CreateLine(ctx).Line3dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Line3d", value).(*Line3d), resp, nil
}

// CreateMesh: Create a mesh object in the 3d scene.
//
// ctx: The request context.
// options: Create a 3D mesh node with optional name, texture, origin and bitmap size.
//
// returns: Create a mesh object in the 3d scene.
func (c *scene3dBase) CreateMesh(ctx context.Context, options osbClient.Mesh3dCreateOptions) (*Mesh3d, *http.Response, error) {
	body := osb.NewMesh3dCreateRequest()
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.CreateMesh(ctx).Mesh3dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Mesh3d", value).(*Mesh3d), resp, nil
}

// CreateNode: Create a group node in the 3d scene.
//
// ctx: The request context.
// options: A `Node3d.create` request: an empty group node.
//
// returns: Create a group node in the 3d scene.
func (c *scene3dBase) CreateNode(ctx context.Context, options osbClient.Node3dCreateOptions) (*Node3d, *http.Response, error) {
	body := osb.NewNode3dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.CreateNode(ctx).Node3dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node3d", value).(*Node3d), resp, nil
}

// CreateSprite: Create a sprite object in the 3d scene.
//
// ctx: The request context.
// options: Create a 3D sprite node value.
//
// returns: Create a sprite object in the 3d scene.
func (c *scene3dBase) CreateSprite(ctx context.Context, options osbClient.Sprite3dCreateOptions) (*Sprite3d, *http.Response, error) {
	body := osb.NewSprite3dCreateRequest(options.TexturePath)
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
	value, resp, err := c.api.CreateSprite(ctx).Sprite3dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Sprite3d", value).(*Sprite3d), resp, nil
}

// CreateTriangle: Create a triangle object in the 3d scene.
//
// ctx: The request context.
// options: Create a 3D triangle node with optional texture, origin and bitmap size.
//
// returns: Create a triangle object in the 3d scene.
func (c *scene3dBase) CreateTriangle(ctx context.Context, options osbClient.Triangle3dCreateOptions) (*Triangle3d, *http.Response, error) {
	body := osb.NewTriangle3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	value, resp, err := c.api.CreateTriangle(ctx).Triangle3dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Triangle3d", value).(*Triangle3d), resp, nil
}

// GetAnimation: Find an animation node in the 3d scene by index or name.
//
// ctx: The request context.
// options: A generic object lookup request against a scene or the generator runtime.
//
// returns: Find an animation node in the 3d scene by index or name.
func (c *scene3dBase) GetAnimation(ctx context.Context, options osbClient.RuntimeObjectLookupOptions) (*Animation3d, *http.Response, error) {
	body := osb.NewRuntimeObjectLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene3d(runtimeBindingValue[osb.Scene3d](c.value))
	}
	value, resp, err := c.api.GetAnimation(ctx).RuntimeObjectLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Animation3d", value).(*Animation3d), resp, nil
}

// GetCamera: Find a camera attached to the 3d scene by index or name.
//
// ctx: The request context.
// options: A scene camera lookup request.
//
// returns: Find a camera attached to the 3d scene by index or name.
func (c *scene3dBase) GetCamera(ctx context.Context, options osbClient.SceneCameraLookupOptions) (any, *http.Response, error) {
	body := osb.NewSceneCameraLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene3d(runtimeBindingValue[osb.Scene3d](c.value))
	}
	value, resp, err := c.api.GetCamera(ctx).SceneCameraLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newSceneCameraClient(c.session, value), resp, nil
}

// GetCamera2d: Find a 2D camera attached to the 3d scene by index or name.
//
// ctx: The request context.
// options: A scene camera lookup request.
//
// returns: Find a 2D camera attached to the 3d scene by index or name.
func (c *scene3dBase) GetCamera2d(ctx context.Context, options osbClient.SceneCameraLookupOptions) (*Camera2d, *http.Response, error) {
	body := osb.NewSceneCameraLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene3d(runtimeBindingValue[osb.Scene3d](c.value))
	}
	value, resp, err := c.api.GetCamera2d(ctx).SceneCameraLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Camera2d", value).(*Camera2d), resp, nil
}

// GetCamera3d: Find a 3D camera attached to the 3d scene by index or name.
//
// ctx: The request context.
// options: A scene camera lookup request.
//
// returns: Find a 3D camera attached to the 3d scene by index or name.
func (c *scene3dBase) GetCamera3d(ctx context.Context, options osbClient.SceneCameraLookupOptions) (*Camera3d, *http.Response, error) {
	body := osb.NewSceneCameraLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene3d(runtimeBindingValue[osb.Scene3d](c.value))
	}
	value, resp, err := c.api.GetCamera3d(ctx).SceneCameraLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Camera3d", value).(*Camera3d), resp, nil
}

// GetLine: Find a line node in the 3d scene by index or name.
//
// ctx: The request context.
// options: A generic object lookup request against a scene or the generator runtime.
//
// returns: Find a line node in the 3d scene by index or name.
func (c *scene3dBase) GetLine(ctx context.Context, options osbClient.RuntimeObjectLookupOptions) (*Line3d, *http.Response, error) {
	body := osb.NewRuntimeObjectLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene3d(runtimeBindingValue[osb.Scene3d](c.value))
	}
	value, resp, err := c.api.GetLine(ctx).RuntimeObjectLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Line3d", value).(*Line3d), resp, nil
}

// GetMesh: Find a mesh node in the 3d scene by index or name.
//
// ctx: The request context.
// options: A generic object lookup request against a scene or the generator runtime.
//
// returns: Find a mesh node in the 3d scene by index or name.
func (c *scene3dBase) GetMesh(ctx context.Context, options osbClient.RuntimeObjectLookupOptions) (*Mesh3d, *http.Response, error) {
	body := osb.NewRuntimeObjectLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene3d(runtimeBindingValue[osb.Scene3d](c.value))
	}
	value, resp, err := c.api.GetMesh(ctx).RuntimeObjectLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Mesh3d", value).(*Mesh3d), resp, nil
}

// GetNode: Find a node in the 3d scene by index or name.
//
// ctx: The request context.
// options: A generic object lookup request against a scene or the generator runtime.
//
// returns: Find a node in the 3d scene by index or name.
func (c *scene3dBase) GetNode(ctx context.Context, options osbClient.RuntimeObjectLookupOptions) (*Node3d, *http.Response, error) {
	body := osb.NewRuntimeObjectLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene3d(runtimeBindingValue[osb.Scene3d](c.value))
	}
	value, resp, err := c.api.GetNode(ctx).RuntimeObjectLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node3d", value).(*Node3d), resp, nil
}

// GetSprite: Find a sprite node in the 3d scene by index or name.
//
// ctx: The request context.
// options: A generic object lookup request against a scene or the generator runtime.
//
// returns: Find a sprite node in the 3d scene by index or name.
func (c *scene3dBase) GetSprite(ctx context.Context, options osbClient.RuntimeObjectLookupOptions) (*Sprite3d, *http.Response, error) {
	body := osb.NewRuntimeObjectLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene3d(runtimeBindingValue[osb.Scene3d](c.value))
	}
	value, resp, err := c.api.GetSprite(ctx).RuntimeObjectLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Sprite3d", value).(*Sprite3d), resp, nil
}

// GetTriangle: Find a triangle node in the 3d scene by index or name.
//
// ctx: The request context.
// options: A generic object lookup request against a scene or the generator runtime.
//
// returns: Find a triangle node in the 3d scene by index or name.
func (c *scene3dBase) GetTriangle(ctx context.Context, options osbClient.RuntimeObjectLookupOptions) (*Triangle3d, *http.Response, error) {
	body := osb.NewRuntimeObjectLookupRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene3d(runtimeBindingValue[osb.Scene3d](c.value))
	}
	value, resp, err := c.api.GetTriangle(ctx).RuntimeObjectLookupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Triangle3d", value).(*Triangle3d), resp, nil
}

// Info: Return the 3d scene's identity, root, timeline and bake information.
//
// ctx: The request context.
//
// returns: Return the 3d scene's identity, root, timeline and bake information.
func (c *scene3dBase) Info(ctx context.Context) (*osb.Scene3dInfo, *http.Response, error) {
	body := osb.NewScene3dRequest(runtimeBindingValue[osb.Scene3d](c.value))
	return c.api.Info(ctx).Scene3dRequest(*body).Execute()
}

// OpacityAt: Sample the 3d scene's opacity at a time.
//
// ctx: The request context.
// options: A 3D scene sampling request.
//
// returns: Sample the 3d scene's opacity at a time.
func (c *scene3dBase) OpacityAt(ctx context.Context, options osbClient.Scene3dStateOptions) (float64, *http.Response, error) {
	body := osb.NewScene3dStateRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Time)
	value, resp, err := c.api.OpacityAt(ctx).Scene3dStateRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// PositionAt: Sample the 3d scene's position at a time.
//
// ctx: The request context.
// options: A 3D scene sampling request.
//
// returns: Sample the 3d scene's position at a time.
func (c *scene3dBase) PositionAt(ctx context.Context, options osbClient.Scene3dStateOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewScene3dStateRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Time)
	value, resp, err := c.api.PositionAt(ctx).Scene3dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// RotationAt: Sample the 3d scene's rotation at a time.
//
// ctx: The request context.
// options: A 3D scene sampling request.
//
// returns: Sample the 3d scene's rotation at a time.
func (c *scene3dBase) RotationAt(ctx context.Context, options osbClient.Scene3dStateOptions) (float64, *http.Response, error) {
	body := osb.NewScene3dStateRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Time)
	value, resp, err := c.api.RotationAt(ctx).Scene3dStateRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ScaleAt: Sample the 3d scene's scale at a time.
//
// ctx: The request context.
// options: A 3D scene sampling request.
//
// returns: Sample the 3d scene's scale at a time.
func (c *scene3dBase) ScaleAt(ctx context.Context, options osbClient.Scene3dStateOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewScene3dStateRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Time)
	value, resp, err := c.api.ScaleAt(ctx).Scene3dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// SetInitialState: Update the 3d scene's initial state and return its information.
//
// ctx: The request context.
// options: Update a 3D object's initial state and flags.
//
// returns: Update the 3d scene's initial state and return its information.
func (c *scene3dBase) SetInitialState(ctx context.Context, options osbClient.Object3dConfigureOptions) (*osb.Scene3dInfo, *http.Response, error) {
	body := osb.NewObject3dConfigureRequest()
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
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
	if options.Dimensions != nil {
		body.SetDimensions(*options.Dimensions)
	}
	if options.DofDisabled != nil {
		body.SetDofDisabled(*options.DofDisabled)
	}
	if options.DofLevel != nil {
		body.SetDofLevel(*options.DofLevel)
	}
	if options.End != nil {
		body.SetEnd(options.End)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.Faces != nil {
		body.SetFaces(options.Faces)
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
		body.SetObject(runtimeBindingValue[osb.Object3d](c.value))
	}
	if options.Opacity != nil {
		body.SetOpacity(*options.Opacity)
	}
	if options.Orientation != nil {
		body.SetOrientation(*options.Orientation)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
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
	if options.RotationX != nil {
		body.SetRotationX(*options.RotationX)
	}
	if options.RotationY != nil {
		body.SetRotationY(*options.RotationY)
	}
	if options.RotationZ != nil {
		body.SetRotationZ(*options.RotationZ)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.Start != nil {
		body.SetStart(options.Start)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	if options.Thickness != nil {
		body.SetThickness(options.Thickness)
	}
	if options.Vertices != nil {
		body.SetVertices(options.Vertices)
	}
	if options.ZDepth != nil {
		body.SetZDepth(*options.ZDepth)
	}
	return c.api.SetInitialState(ctx).Object3dConfigureRequest(*body).Execute()
}

// StateAt: Sample the 3d scene's state at a time.
//
// ctx: The request context.
// options: A 3D scene sampling request.
//
// returns: Sample the 3d scene's state at a time.
func (c *scene3dBase) StateAt(ctx context.Context, options osbClient.Scene3dStateOptions) (*osb.Scene3dState, *http.Response, error) {
	body := osb.NewScene3dStateRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Time)
	return c.api.StateAt(ctx).Scene3dStateRequest(*body).Execute()
}

// WorldColorAt: Sample the 3d scene's world color at a time.
//
// ctx: The request context.
// options: A 3D scene sampling request.
//
// returns: Sample the 3d scene's world color at a time.
func (c *scene3dBase) WorldColorAt(ctx context.Context, options osbClient.Scene3dStateOptions) (*osb.Color4, *http.Response, error) {
	body := osb.NewScene3dStateRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Time)
	value, resp, err := c.api.WorldColorAt(ctx).Scene3dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldOpacityAt: Sample the 3d scene's world opacity at a time.
//
// ctx: The request context.
// options: A 3D scene sampling request.
//
// returns: Sample the 3d scene's world opacity at a time.
func (c *scene3dBase) WorldOpacityAt(ctx context.Context, options osbClient.Scene3dStateOptions) (float64, *http.Response, error) {
	body := osb.NewScene3dStateRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Time)
	value, resp, err := c.api.WorldOpacityAt(ctx).Scene3dStateRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// WorldPositionAt: Sample the 3d scene's world position at a time.
//
// ctx: The request context.
// options: A 3D scene sampling request.
//
// returns: Sample the 3d scene's world position at a time.
func (c *scene3dBase) WorldPositionAt(ctx context.Context, options osbClient.Scene3dStateOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewScene3dStateRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Time)
	value, resp, err := c.api.WorldPositionAt(ctx).Scene3dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WorldRotationAt: Sample the 3d scene's world rotation at a time.
//
// ctx: The request context.
// options: A 3D scene sampling request.
//
// returns: Sample the 3d scene's world rotation at a time.
func (c *scene3dBase) WorldRotationAt(ctx context.Context, options osbClient.Scene3dStateOptions) (float64, *http.Response, error) {
	body := osb.NewScene3dStateRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Time)
	value, resp, err := c.api.WorldRotationAt(ctx).Scene3dStateRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// WorldScaleAt: Sample the 3d scene's world scale at a time.
//
// ctx: The request context.
// options: A 3D scene sampling request.
//
// returns: Sample the 3d scene's world scale at a time.
func (c *scene3dBase) WorldScaleAt(ctx context.Context, options osbClient.Scene3dStateOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewScene3dStateRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Time)
	value, resp, err := c.api.WorldScaleAt(ctx).Scene3dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
