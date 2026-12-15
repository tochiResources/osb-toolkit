package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Node3d is the OsbClient high-level client.
type Node3d struct {
	api *osbtk.Node3dService
}

// NewNode3d creates a Node3d OsbClient.
func NewNode3d(api *osbtk.Node3dService) *Node3d {
	return &Node3d{api: api}
}

// IsNode3d reports whether `value` is a `*Node3d` client.
func IsNode3d(value any) bool {
	_, ok := value.(*Node3d)
	return ok
}

// AddChild: The updated 3D node
//
// ctx: The request context.
// options: A `Node3d.addChild` request.
//
// returns: The updated 3D node
func (c *Node3d) AddChild(ctx context.Context, options osbClient.Node3dAddChildOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewNode3dAddChildRequest(options.Child, options.Node)
	return c.api.AddChild(ctx).Node3dAddChildRequest(*body).Execute()
}

// Create: An empty 3D group node
//
// ctx: The request context.
// options: A `Node3d.create` request: an empty group node.
//
// returns: An empty 3D group node
func (c *Node3d) Create(ctx context.Context, options osbClient.Node3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewNode3dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.Create(ctx).Node3dCreateRequest(*body).Execute()
}

// TimeRange: The node's keyframed span
//
// ctx: The request context.
// options: A `Node3d.timeRange` request.
//
// returns: The node's keyframed span
func (c *Node3d) TimeRange(ctx context.Context, options osbClient.Node3dTimeRangeOptions) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewNode3dTimeRangeRequest(options.Node)
	return c.api.TimeRange(ctx).Node3dTimeRangeRequest(*body).Execute()
}
