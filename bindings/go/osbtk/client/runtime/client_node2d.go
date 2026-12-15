package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Node2d is the OsbClient high-level client.
type Node2d struct {
	api *osbtk.Node2dService
}

// NewNode2d creates a Node2d OsbClient.
func NewNode2d(api *osbtk.Node2dService) *Node2d {
	return &Node2d{api: api}
}

// IsNode2d reports whether `value` is a `*Node2d` client.
func IsNode2d(value any) bool {
	_, ok := value.(*Node2d)
	return ok
}

// AddChild: The updated 2D node
//
// ctx: The request context.
// options: A `Node2d.addChild` request.
//
// returns: The updated 2D node
func (c *Node2d) AddChild(ctx context.Context, options osbClient.Node2dAddChildOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewNode2dAddChildRequest(options.Child, options.Node)
	return c.api.AddChild(ctx).Node2dAddChildRequest(*body).Execute()
}

// Create: An empty 2D group node
//
// ctx: The request context.
// options: A `Node2d.create` request.
//
// returns: An empty 2D group node
func (c *Node2d) Create(ctx context.Context, options osbClient.Node2dCreateOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewNode2dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.Create(ctx).Node2dCreateRequest(*body).Execute()
}

// TimeRange: The node's keyframed span
//
// ctx: The request context.
// options: A `Node2d.timeRange` request.
//
// returns: The node's keyframed span
func (c *Node2d) TimeRange(ctx context.Context, options osbClient.Node2dTimeRangeOptions) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewNode2dTimeRangeRequest(options.Node)
	return c.api.TimeRange(ctx).Node2dTimeRangeRequest(*body).Execute()
}
