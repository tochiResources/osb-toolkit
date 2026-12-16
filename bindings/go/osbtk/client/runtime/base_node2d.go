package runtime

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// node2dBase is the stateless generated base client for Node2d.
type node2dBase struct{}

// api returns the generated Node2d service bound to the shared stateless native bridge.
func (c node2dBase) api() *osbtk.Node2dService {
	return osbtk.StatelessAPI().Node2dAPI
}

// AddChild: Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.
//
// ctx: The request context.
// options: Append a child node, sprite or sprite group to a 2D group node and return the updated node.
//
// returns: The updated 2D node
func (c node2dBase) AddChild(ctx context.Context, options osbClient.Node2dAddChildOptions) (*osbtk.Node2d, *http.Response, error) {
	body := osbtk.NewNode2dAddChildRequest(options.Child, options.Node)
	return c.api().AddChild(ctx).Node2dAddChildRequest(*body).Execute()
}

// AddChildren: Append several child nodes, storyboard sprites and sprite groups to a 2D group node in one call.
//
// ctx: The request context.
// options: Append several child nodes, sprites and sprite groups to a 2D group node and return the updated node.
//
// returns: The updated 2D node with all children appended
func (c node2dBase) AddChildren(ctx context.Context, options osbClient.Node2dAddChildrenOptions) (*osbtk.Node2d, *http.Response, error) {
	body := osbtk.NewNode2dAddChildrenRequest(options.Children, options.Node)
	return c.api().AddChildren(ctx).Node2dAddChildrenRequest(*body).Execute()
}

// Create: Create an empty 2D group node with an optional name and layer.
//
// ctx: The request context.
// options: Create an empty 2D group node with an optional name and layer.
//
// returns: An empty 2D group node
func (c node2dBase) Create(ctx context.Context, options osbClient.Node2dCreateOptions) (*osbtk.Node2d, *http.Response, error) {
	body := osbtk.NewNode2dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api().Create(ctx).Node2dCreateRequest(*body).Execute()
}

// TimeRange: Return the 2D node subtree's keyframed time span.
//
// ctx: The request context.
// options: Return the 2D node subtree's keyframed time span.
//
// returns: The node's keyframed span
func (c node2dBase) TimeRange(ctx context.Context, options osbClient.Node2dTimeRangeOptions) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewNode2dTimeRangeRequest(options.Node)
	return c.api().TimeRange(ctx).Node2dTimeRangeRequest(*body).Execute()
}
