package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// scene3dBase is the abstract generated base client for Scene3d.
type scene3dBase struct {
	api *osbtk.Scene3dService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newScene3dBase(api *osbtk.Scene3dService, session *osbtk.ClientSession, owns bool) *scene3dBase {
	return &scene3dBase{api: api, session: session, ownsSession: owns}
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

// ActiveCamera: Select a 3D scene's active camera: the active-command camera with the largest index.
//
// ctx: The request context.
// options: Wire request for `Scene3d.activeCamera` with its payload fields.
//
// returns: The active 3D scene camera selection
func (c *scene3dBase) ActiveCamera(ctx context.Context, options osbClient.Scene3dActiveCameraOptions) (*osbtk.ActiveItemResult, *http.Response, error) {
	body := osbtk.NewScene3dActiveCameraRequest(options.Scene)
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	return c.api.ActiveCamera(ctx).Scene3dActiveCameraRequest(*body).Execute()
}

// AddCamera: Add a 3D camera node to a scene and return the updated scene.
//
// ctx: The request context.
// options: Wire request for `Scene3d.addCamera` with its payload fields.
//
// returns: The scene with the camera added
func (c *scene3dBase) AddCamera(ctx context.Context, options osbClient.Scene3dAddCameraOptions) (*osbtk.Scene3dInput, *http.Response, error) {
	body := osbtk.NewScene3dAddCameraRequest(options.Camera, options.Scene)
	return c.api.AddCamera(ctx).Scene3dAddCameraRequest(*body).Execute()
}

// AddChild: Append a child node to a 3D scene and return the updated scene.
//
// ctx: The request context.
// options: A `Scene3d.addChild` request: append a node to a scene's root list.
//
// returns: The updated scene
func (c *scene3dBase) AddChild(ctx context.Context, options osbClient.Scene3dAddChildOptions) (*osbtk.Scene3dInput, *http.Response, error) {
	body := osbtk.NewScene3dAddChildRequest(options.Child, options.Scene)
	return c.api.AddChild(ctx).Scene3dAddChildRequest(*body).Execute()
}

// AddTimeline: Add a timeline context to a 3D scene and return the updated scene.
//
// ctx: The request context.
// options: Wire request for `Scene3d.addTimeline` with its payload fields.
//
// returns: The scene with the timeline added
func (c *scene3dBase) AddTimeline(ctx context.Context, options osbClient.Scene3dAddTimelineOptions) (*osbtk.Scene3dInput, *http.Response, error) {
	body := osbtk.NewScene3dAddTimelineRequest(options.Scene, options.Timeline)
	return c.api.AddTimeline(ctx).Scene3dAddTimelineRequest(*body).Execute()
}

// CreateCamera: Create an empty 3D camera value of the requested kind.
//
// ctx: The request context.
// options: Create an empty 3D camera value of the requested kind.
//
// returns: A new 3D camera value
func (c *scene3dBase) CreateCamera(ctx context.Context, options osbClient.Camera3dCreateOptions) (*osbtk.Camera3dInput, *http.Response, error) {
	body := osbtk.NewCamera3dCreateRequest()
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	return c.api.CreateCamera(ctx).Camera3dCreateRequest(*body).Execute()
}

// CreateLine: Create a 3D line node for a scene with optional thickness and bitmap size.
//
// ctx: The request context.
// options: Create a 3D line node referencing a line texture with optional origin and bitmap size.
//
// returns: A new 3D line node
func (c *scene3dBase) CreateLine(ctx context.Context, options osbClient.Line3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewLine3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.CreateLine(ctx).Line3dCreateRequest(*body).Execute()
}

// CreateMesh: Create a 3D mesh node for a scene with optional texture and bitmap size.
//
// ctx: The request context.
// options: Create a 3D mesh node with optional name, texture, origin and bitmap size.
//
// returns: A new 3D mesh node
func (c *scene3dBase) CreateMesh(ctx context.Context, options osbClient.Mesh3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewMesh3dCreateRequest()
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.CreateMesh(ctx).Mesh3dCreateRequest(*body).Execute()
}

// CreateNode: Create an empty 3D group node for a scene with optional layer and name.
//
// ctx: The request context.
// options: A `Node3d.create` request: an empty group node.
//
// returns: A new 3D node
func (c *scene3dBase) CreateNode(ctx context.Context, options osbClient.Node3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewNode3dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.CreateNode(ctx).Node3dCreateRequest(*body).Execute()
}

// CreateTriangle: Create a 3D triangle node for a scene with a texture path and optional origin.
//
// ctx: The request context.
// options: Create a 3D triangle node with optional texture, origin and bitmap size.
//
// returns: A new 3D triangle node
func (c *scene3dBase) CreateTriangle(ctx context.Context, options osbClient.Triangle3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewTriangle3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.CreateTriangle(ctx).Triangle3dCreateRequest(*body).Execute()
}

// Generate: Bake a 3D scene into a storyboard model with resolved command spans.
//
// ctx: The request context.
// options: A `Scene3d.generate` request: a plain 3D scene.
//
// returns: Baked command spans
func (c *scene3dBase) Generate(ctx context.Context, options osbClient.Scene3dGenerateOptions) (*osbtk.BakedStoryboard, *http.Response, error) {
	body := osbtk.NewScene3dGenerateRequest(options.Input)
	return c.api.Generate(ctx).Scene3dGenerateRequest(*body).Execute()
}

// TimeRange: Return the 3D scene's keyframed time span.
//
// ctx: The request context.
// options: A `Scene3d.timeRange` request: read a scene's keyframed span.
//
// returns: The scene's keyframed span
func (c *scene3dBase) TimeRange(ctx context.Context, options osbClient.Scene3dTimeRangeOptions) (*osbtk.Scene3dTimeRangeResult, *http.Response, error) {
	body := osbtk.NewScene3dTimeRangeRequest(options.Scene)
	return c.api.TimeRange(ctx).Scene3dTimeRangeRequest(*body).Execute()
}
