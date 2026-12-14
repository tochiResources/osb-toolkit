package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Node3d is the clean high-level client.
type Node3d struct {
	api *osbtk.Node3dService
}

func NewNode3d(api *osbtk.Node3dService) *Node3d {
	return &Node3d{api: api}
}

func IsNode3d(value any) bool {
	_, ok := value.(*Node3d)
	return ok
}

// AddChild: A `Node3d.addChild` request.
//
// ctx: The request context.
// options: A `Node3d.addChild` request.
//
// returns: The updated 3D node
func (c *Node3d) AddChild(ctx context.Context, options clean.Node3dAddChildOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewNode3dAddChildRequest(options.Child, options.Node)
	return c.api.AddChild(ctx).Node3dAddChildRequest(*body).Execute()
}

// Create: A `Node3d.create` request: an empty group node.
//
// ctx: The request context.
// options: A `Node3d.create` request: an empty group node.
//
// returns: An empty 3D group node
func (c *Node3d) Create(ctx context.Context, options clean.Node3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewNode3dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.Create(ctx).Node3dCreateRequest(*body).Execute()
}

// TimeRange: A `Node3d.timeRange` request.
//
// ctx: The request context.
// options: A `Node3d.timeRange` request.
//
// returns: The node's keyframed span
func (c *Node3d) TimeRange(ctx context.Context, options clean.Node3dTimeRangeOptions) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewNode3dTimeRangeRequest(options.Node)
	return c.api.TimeRange(ctx).Node3dTimeRangeRequest(*body).Execute()
}
