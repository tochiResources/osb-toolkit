package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// scene3dBase is the abstract generated base client for Scene3d.
type scene3dBase struct {
	storyboardObjectScene3dBase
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
	return &scene3dBase{storyboardObjectScene3dBase: *newStoryboardObjectScene3dBase(session.API.StoryboardObjectScene3dAPI, session, false, values...),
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

// Configure: Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
//
// ctx: The request context.
// options: Set a 3D scene's static configuration and return its information.
//
// returns: Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
func (c *scene3dBase) Configure(ctx context.Context, options osbClient.Scene3dConfigureOptions) (*osb.Scene3dInfo, *http.Response, error) {
	body := osb.NewScene3dConfigureRequest()
	if options.ActiveSpans != nil {
		body.SetActiveSpans(options.ActiveSpans)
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
	if options.DofSprites != nil {
		body.SetDofSprites(options.DofSprites)
	}
	if options.Effects != nil {
		body.SetEffects(options.Effects)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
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
	if options.LodSprites != nil {
		body.SetLodSprites(options.LodSprites)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if c.value != nil {
		body.SetScene(runtimeBindingValue[osb.Scene3d](c.value))
	}
	return c.api.Configure(ctx).Scene3dConfigureRequest(*body).Execute()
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
	if options.Occlusion != nil {
		body.SetOcclusion(*options.Occlusion)
	}
	value, resp, err := c.api.CreateCamera3d(ctx).SceneCamera3dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Camera3d", value).(*Camera3d), resp, nil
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
func (c *scene3dBase) RotationAt(ctx context.Context, options osbClient.Scene3dStateOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewScene3dStateRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Time)
	value, resp, err := c.api.RotationAt(ctx).Scene3dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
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
func (c *scene3dBase) WorldRotationAt(ctx context.Context, options osbClient.Scene3dStateOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewScene3dStateRequest(runtimeBindingValue[osb.Scene3d](c.value), options.Time)
	value, resp, err := c.api.WorldRotationAt(ctx).Scene3dStateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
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
