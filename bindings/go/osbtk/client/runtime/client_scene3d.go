package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Scene3d is the clean high-level client.
type Scene3d struct {
	api *osbtk.Scene3dService
}

func NewScene3d(api *osbtk.Scene3dService) *Scene3d {
	return &Scene3d{api: api}
}

func IsScene3d(value any) bool {
	_, ok := value.(*Scene3d)
	return ok
}

// AddChild: A `Scene3d.addChild` request: append a node to a scene's root list.
//
// ctx: The request context.
// options: A `Scene3d.addChild` request: append a node to a scene's root list.
//
// returns: The updated scene
func (c *Scene3d) AddChild(ctx context.Context, options clean.Scene3dAddChildOptions) (*osbtk.Scene3dInput, *http.Response, error) {
	body := osbtk.NewScene3dAddChildRequest(options.Child, options.Scene)
	return c.api.AddChild(ctx).Scene3dAddChildRequest(*body).Execute()
}

// CreateCamera: A `Camera3d.create` request.
//
// ctx: The request context.
// options: A `Camera3d.create` request.
//
// returns: A new 3D camera value
func (c *Scene3d) CreateCamera(ctx context.Context, options clean.Camera3dCreateOptions) (*osbtk.Camera3dInput, *http.Response, error) {
	body := osbtk.NewCamera3dCreateRequest()
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	return c.api.CreateCamera(ctx).Camera3dCreateRequest(*body).Execute()
}

// CreateLine: A `Line3d.create` request.
//
// ctx: The request context.
// options: A `Line3d.create` request.
//
// returns: A new 3D line node
func (c *Scene3d) CreateLine(ctx context.Context, options clean.Line3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewLine3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.CreateLine(ctx).Line3dCreateRequest(*body).Execute()
}

// CreateMesh: A `Mesh3d.create` request.
//
// ctx: The request context.
// options: A `Mesh3d.create` request.
//
// returns: A new 3D mesh node
func (c *Scene3d) CreateMesh(ctx context.Context, options clean.Mesh3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewMesh3dCreateRequest()
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.CreateMesh(ctx).Mesh3dCreateRequest(*body).Execute()
}

// CreateNode: A `Node3d.create` request: an empty group node.
//
// ctx: The request context.
// options: A `Node3d.create` request: an empty group node.
//
// returns: A new 3D node
func (c *Scene3d) CreateNode(ctx context.Context, options clean.Node3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewNode3dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.CreateNode(ctx).Node3dCreateRequest(*body).Execute()
}

// CreateSprite: A `Scene3d.createSprite` request: a sprite node.
//
// ctx: The request context.
// options: A `Scene3d.createSprite` request: a sprite node.
//
// returns: A new 3D sprite node
func (c *Scene3d) CreateSprite(ctx context.Context, options clean.Scene3dCreateSpriteOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewScene3dCreateSpriteRequest(options.TexturePath)
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.CreateSprite(ctx).Scene3dCreateSpriteRequest(*body).Execute()
}

// CreateTriangle: A `Triangle3d.create` request.
//
// ctx: The request context.
// options: A `Triangle3d.create` request.
//
// returns: A new 3D triangle node
func (c *Scene3d) CreateTriangle(ctx context.Context, options clean.Triangle3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewTriangle3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.CreateTriangle(ctx).Triangle3dCreateRequest(*body).Execute()
}

// Generate: A `Scene3d.generate` request: a plain 3D scene.
//
// ctx: The request context.
// options: A `Scene3d.generate` request: a plain 3D scene.
//
// returns: Baked command spans
func (c *Scene3d) Generate(ctx context.Context, options clean.Scene3dGenerateOptions) (*osbtk.BakedStoryboard, *http.Response, error) {
	body := osbtk.NewScene3dGenerateRequest(options.Input)
	return c.api.Generate(ctx).Scene3dGenerateRequest(*body).Execute()
}

// TimeRange: A `Scene3d.timeRange` request: read a scene's keyframed span.
//
// ctx: The request context.
// options: A `Scene3d.timeRange` request: read a scene's keyframed span.
//
// returns: The scene's keyframed span
func (c *Scene3d) TimeRange(ctx context.Context, options clean.Scene3dTimeRangeOptions) (*osbtk.Scene3dTimeRangeResult, *http.Response, error) {
	body := osbtk.NewScene3dTimeRangeRequest(options.Scene)
	return c.api.TimeRange(ctx).Scene3dTimeRangeRequest(*body).Execute()
}
