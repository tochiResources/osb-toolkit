package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Scene2d is the clean high-level client.
type Scene2d struct {
	api *osbtk.Scene2dService
}

func NewScene2d(api *osbtk.Scene2dService) *Scene2d {
	return &Scene2d{api: api}
}

func IsScene2d(value any) bool {
	_, ok := value.(*Scene2d)
	return ok
}

// AddChild: A `Scene2d.addChild` request: append a node to a scene's root.
//
// ctx: The request context.
// options: A `Scene2d.addChild` request: append a node to a scene's root.
//
// returns: The updated scene
func (c *Scene2d) AddChild(ctx context.Context, options clean.Scene2dAddChildOptions) (*osbtk.Scene2dInput, *http.Response, error) {
	body := osbtk.NewScene2dAddChildRequest(options.Child, options.Scene)
	return c.api.AddChild(ctx).Scene2dAddChildRequest(*body).Execute()
}

// CreateCamera: Calls the Scene2d.createCamera bridge operation.
//
// ctx: The request context.
//
// returns: A new 2D camera value
func (c *Scene2d) CreateCamera(ctx context.Context) (*osbtk.Camera2dInput, *http.Response, error) {
	return c.api.CreateCamera(ctx).Execute()
}

// CreateNode: A `Scene2d.createNode` request: an empty group node.
//
// ctx: The request context.
// options: A `Scene2d.createNode` request: an empty group node.
//
// returns: A new group node
func (c *Scene2d) CreateNode(ctx context.Context, options clean.Scene2dCreateNodeOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewScene2dCreateNodeRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.CreateNode(ctx).Scene2dCreateNodeRequest(*body).Execute()
}

// CreateSprite: A `Scene2d.createSprite` request: a sprite leaf.
//
// ctx: The request context.
// options: A `Scene2d.createSprite` request: a sprite leaf.
//
// returns: A new sprite node
func (c *Scene2d) CreateSprite(ctx context.Context, options clean.Scene2dCreateSpriteOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewScene2dCreateSpriteRequest(options.Origin, options.TexturePath)
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	return c.api.CreateSprite(ctx).Scene2dCreateSpriteRequest(*body).Execute()
}

// Generate: A `Scene2d.generate` request: a plain 2D scene.
//
// ctx: The request context.
// options: A `Scene2d.generate` request: a plain 2D scene.
//
// returns: The baked 2D storyboard
func (c *Scene2d) Generate(ctx context.Context, options clean.Scene2dGenerateOptions) (*osbtk.Storyboard, *http.Response, error) {
	body := osbtk.NewScene2dGenerateRequest(options.Input)
	return c.api.Generate(ctx).Scene2dGenerateRequest(*body).Execute()
}

// TimeRange: A `Scene2d.timeRange` request: read a scene's keyframed span.
//
// ctx: The request context.
// options: A `Scene2d.timeRange` request: read a scene's keyframed span.
//
// returns: The scene's keyframed span
func (c *Scene2d) TimeRange(ctx context.Context, options clean.Scene2dTimeRangeOptions) (*osbtk.Scene2dTimeRangeResult, *http.Response, error) {
	body := osbtk.NewScene2dTimeRangeRequest(options.Scene)
	return c.api.TimeRange(ctx).Scene2dTimeRangeRequest(*body).Execute()
}
