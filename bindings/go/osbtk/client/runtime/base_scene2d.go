package runtime

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// scene2dBase is the stateless generated base client for Scene2d.
type scene2dBase struct{}

// api returns the generated Scene2d service bound to the shared stateless native bridge.
func (c scene2dBase) api() *osbtk.Scene2dService {
	return osbtk.StatelessAPI().Scene2dAPI
}

// ActiveCamera: Select a 2D scene's active camera: the active-command camera with the largest index.
//
// ctx: The request context.
// options: Wire request for `Scene2d.activeCamera` with its payload fields.
//
// returns: The active 2D scene camera selection
func (c scene2dBase) ActiveCamera(ctx context.Context, options osbClient.Scene2dActiveCameraOptions) (*osbtk.ActiveItemResult, *http.Response, error) {
	body := osbtk.NewScene2dActiveCameraRequest(options.Scene)
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	return c.api().ActiveCamera(ctx).Scene2dActiveCameraRequest(*body).Execute()
}

// AddCamera: Add a 2D camera node to a scene and return the updated scene.
//
// ctx: The request context.
// options: Wire request for `Scene2d.addCamera` with its payload fields.
//
// returns: The scene with the camera added
func (c scene2dBase) AddCamera(ctx context.Context, options osbClient.Scene2dAddCameraOptions) (*osbtk.Scene2d, *http.Response, error) {
	body := osbtk.NewScene2dAddCameraRequest(options.Camera, options.Scene)
	return c.api().AddCamera(ctx).Scene2dAddCameraRequest(*body).Execute()
}

// AddChild: Append a child node to a 2D scene and return the updated scene.
//
// ctx: The request context.
// options: A `Scene2d.addChild` request: append a node to a scene's root.
//
// returns: The updated scene
func (c scene2dBase) AddChild(ctx context.Context, options osbClient.Scene2dAddChildOptions) (*osbtk.Scene2d, *http.Response, error) {
	body := osbtk.NewScene2dAddChildRequest(options.Child, options.Scene)
	return c.api().AddChild(ctx).Scene2dAddChildRequest(*body).Execute()
}

// AddTimeline: Add a timeline context to a 2D scene and return the updated scene.
//
// ctx: The request context.
// options: Wire request for `Scene2d.addTimeline` with its payload fields.
//
// returns: The scene with the timeline added
func (c scene2dBase) AddTimeline(ctx context.Context, options osbClient.Scene2dAddTimelineOptions) (*osbtk.Scene2d, *http.Response, error) {
	body := osbtk.NewScene2dAddTimelineRequest(options.Scene, options.Timeline)
	return c.api().AddTimeline(ctx).Scene2dAddTimelineRequest(*body).Execute()
}

// CreateCamera: Create an empty 2D camera value for a 2D scene.
//
// ctx: The request context.
//
// returns: A new 2D camera value
func (c scene2dBase) CreateCamera(ctx context.Context) (*osbtk.Camera2d, *http.Response, error) {
	return c.api().CreateCamera(ctx).Execute()
}

// CreateLine: Create a 2D line node value referencing a line texture.
//
// ctx: The request context.
// options: Create a 2D line node referencing a line texture with optional origin and bitmap size.
//
// returns: A new 2D line node
func (c scene2dBase) CreateLine(ctx context.Context, options osbClient.Line2dCreateOptions) (*osbtk.Node2d, *http.Response, error) {
	body := osbtk.NewLine2dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api().CreateLine(ctx).Line2dCreateRequest(*body).Execute()
}

// CreateMesh: Create a 2D mesh node value with an optional texture, origin and bitmap size.
//
// ctx: The request context.
// options: Create a 2D mesh node with optional texture, origin and bitmap size.
//
// returns: A new 2D mesh node
func (c scene2dBase) CreateMesh(ctx context.Context, options osbClient.Mesh2dCreateOptions) (*osbtk.Node2d, *http.Response, error) {
	body := osbtk.NewMesh2dCreateRequest()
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
	return c.api().CreateMesh(ctx).Mesh2dCreateRequest(*body).Execute()
}

// CreateNode: Create a 2D group node for a scene with an optional layer and name.
//
// ctx: The request context.
// options: A `Scene2d.createNode` request: an empty group node.
//
// returns: A new group node
func (c scene2dBase) CreateNode(ctx context.Context, options osbClient.Scene2dCreateNodeOptions) (*osbtk.Node2d, *http.Response, error) {
	body := osbtk.NewScene2dCreateNodeRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api().CreateNode(ctx).Scene2dCreateNodeRequest(*body).Execute()
}

// CreateSprite: Create a 2D sprite node value with a texture path, origin and optional name.
//
// ctx: The request context.
// options: Create a 2D sprite node value.
//
// returns: A new 2D sprite node
func (c scene2dBase) CreateSprite(ctx context.Context, options osbClient.Sprite2dCreateOptions) (*osbtk.Node2d, *http.Response, error) {
	body := osbtk.NewSprite2dCreateRequest(options.TexturePath)
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api().CreateSprite(ctx).Sprite2dCreateRequest(*body).Execute()
}

// CreateTriangle: Create a 2D triangle node value referencing a triangle texture.
//
// ctx: The request context.
// options: Create a 2D triangle node with optional texture, origin and bitmap size.
//
// returns: A new 2D triangle node
func (c scene2dBase) CreateTriangle(ctx context.Context, options osbClient.Triangle2dCreateOptions) (*osbtk.Node2d, *http.Response, error) {
	body := osbtk.NewTriangle2dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api().CreateTriangle(ctx).Triangle2dCreateRequest(*body).Execute()
}

// Generate: Bake a 2D scene of animated nodes into a storyboard model.
//
// ctx: The request context.
// options: A `Scene2d.generate` request: a plain 2D scene.
//
// returns: The baked 2D storyboard
func (c scene2dBase) Generate(ctx context.Context, options osbClient.Scene2dGenerateOptions) (*osbtk.Storyboard, *http.Response, error) {
	body := osbtk.NewScene2dGenerateRequest(options.Input)
	return c.api().Generate(ctx).Scene2dGenerateRequest(*body).Execute()
}

// TimeRange: Return the 2D scene's keyframed time span.
//
// ctx: The request context.
// options: A `Scene2d.timeRange` request: read a scene's keyframed span.
//
// returns: The scene's keyframed span
func (c scene2dBase) TimeRange(ctx context.Context, options osbClient.Scene2dTimeRangeOptions) (*osbtk.Scene2dTimeRangeResult, *http.Response, error) {
	body := osbtk.NewScene2dTimeRangeRequest(options.Scene)
	return c.api().TimeRange(ctx).Scene2dTimeRangeRequest(*body).Execute()
}
